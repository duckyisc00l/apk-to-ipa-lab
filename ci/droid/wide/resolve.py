#!/usr/bin/env python3
"""Find the download link of every app in a wide-survey list (see apps.txt for the source kinds).

    resolve.py <apps.txt> <resolved.json> <resolve.md> [names...]

Only the maker's own site, F-Droid, IzzyOnDroid or the app's GitHub releases are asked. Nothing is downloaded here
except small index files; the bench downloads each APK itself."""
import fnmatch, io, json, os, re, subprocess, sys, time, urllib.error, urllib.parse, urllib.request, zipfile

UA = "Mozilla/5.0 (X11; Linux x86_64) apk-to-ipa-lab-survey"


def get(url, timeout=60):
    for i in range(4):
        try:
            req = urllib.request.Request(url, headers={"User-Agent": UA})
            with urllib.request.urlopen(req, timeout=timeout) as r:
                return r.read()
        except Exception as e:  # noqa: BLE001 - retried, then reported
            err = e
            if getattr(e, "code", 0) == 404:
                break
            time.sleep(3 * (i + 1))
    raise RuntimeError(f"{url}: {err}")


def vkey(s):
    return [int(x) if x.isdigit() else x for x in re.split(r"(\d+)", s)]


_izzy = None


def izzy(pkg):
    global _izzy
    if _izzy is None:
        z = zipfile.ZipFile(io.BytesIO(get("https://apt.izzysoft.de/fdroid/repo/index-v1.jar", 300)))
        _izzy = json.loads(z.read("index-v1.json"))["packages"]
    vs = _izzy.get(pkg)
    if not vs:
        raise RuntimeError(f"{pkg} not in the IzzyOnDroid repo")
    best = max(vs, key=lambda v: v.get("versionCode", 0))
    return "https://apt.izzysoft.de/fdroid/repo/" + best["apkName"]


def zip_names(url):
    """File names in a remote zip, from two small range requests (its end record, then its central directory)."""
    def rng(a, b):
        req = urllib.request.Request(url, headers={"User-Agent": UA, "Range": f"bytes={a}-{b}"})
        with urllib.request.urlopen(req, timeout=60) as r:
            size = int((r.headers.get("Content-Range") or "/0").rsplit("/", 1)[1] or 0)
            return r.read(), size
    tail, size = rng(0, 0)
    tail, _ = rng(max(0, size - 65558), size - 1)
    e = tail.rfind(b"PK\x05\x06")
    if e < 0:
        return []
    cd_size, cd_off = int.from_bytes(tail[e + 12:e + 16], "little"), int.from_bytes(tail[e + 16:e + 20], "little")
    cd, _ = rng(cd_off, cd_off + cd_size - 1)
    names, i = [], 0
    while i + 46 <= len(cd) and cd[i:i + 4] == b"PK\x01\x02":
        n, x, c = (int.from_bytes(cd[i + k:i + k + 2], "little") for k in (28, 30, 32))
        names.append(cd[i + 46:i + 46 + n].decode("utf-8", "replace")); i += 46 + n + x + c
    return names


def fdroid(pkg):
    d = json.loads(get(f"https://f-droid.org/api/v1/packages/{pkg}"))
    vc = d.get("suggestedVersionCode") or d["packages"][0]["versionCode"]
    # some apps (VLC) publish one APK per processor under the same version name, and the suggested one can be the
    # x86_64 build, whose native code can't be translated: take the one with 64-bit ARM code (or none at all)
    vn = next((p.get("versionName") for p in d.get("packages", []) if p.get("versionCode") == vc), None)
    same = [p["versionCode"] for p in d.get("packages", []) if vn and p.get("versionName") == vn]
    if len(same) > 1:
        for c in [vc] + [x for x in same if x != vc]:
            url = f"https://f-droid.org/repo/{pkg}_{c}.apk"
            try:
                libs = {n.split("/")[1] for n in zip_names(url) if n.startswith("lib/") and n.count("/") >= 2}
            except Exception:  # noqa: BLE001 - fall back to the suggested build
                break
            if not libs or "arm64-v8a" in libs:
                return url
    return f"https://f-droid.org/repo/{pkg}_{vc}.apk"


def github(spec):
    repo, _, glob = spec.partition(":")
    rels = json.loads(subprocess.run(["gh", "api", f"repos/{repo}/releases?per_page=20"], capture_output=True, text=True, check=True).stdout)
    rels = [r for r in rels if not r.get("draft")]
    rels.sort(key=lambda r: bool(r.get("prerelease")))   # stable releases first, newest first within each
    for r in rels:
        apks = [a for a in r.get("assets", []) if a["name"].lower().endswith(".apk")]
        if glob:
            apks = [a for a in apks if fnmatch.fnmatch(a["name"], glob)]
        else:
            apks = [a for a in apks if not re.search(r"x86|debug|armeabi-v7a", a["name"], re.I)] or apks
        if apks:
            a = max(apks, key=lambda a: a["size"]) if not glob else apks[0]
            return a["browser_download_url"]
    raise RuntimeError(f"no release of {repo} has an APK" + (f" matching {glob}" if glob else ""))


def page(spec):
    url, _, rx = spec.partition("|")
    html = get(url).decode("utf-8", "replace")
    found = sorted(set(re.findall(rx, html)), key=vkey)
    if not found:
        raise RuntimeError(f"no link matching {rx} on {url}")
    return urllib.parse.urljoin(url, found[-1])


def special(what):
    if what in ("firefox", "focus"):
        v = json.loads(get("https://product-details.mozilla.org/1.0/mobile_versions.json"))["version"]
        p = "fenix" if what == "firefox" else "focus"
        return f"https://archive.mozilla.org/pub/{p}/releases/{v}/android/{p}-{v}-android-arm64-v8a/{p}-{v}.multi.android-arm64-v8a.apk"
    if what == "torbrowser":
        v = json.loads(get("https://aus1.torproject.org/torbrowser/update_3/release/downloads.json"))["version"]
        return f"https://dist.torproject.org/torbrowser/{v}/tor-browser-android-aarch64-{v}.apk"
    if what == "signal":
        return json.loads(get("https://updates.signal.org/android/latest.json"))["url"]
    raise RuntimeError(f"unknown special source {what}")


def itch(rest):
    """itch:<creator>/<game>[:<file glob>]: a free game's Android file on its developer's itch.io page. The page's own
    download button asks itch.io for a short-lived link (POST /file/<upload id> with the page's token and cookie);
    this does the same. Only games whose downloads show on the page (free, no "name your own price" step) work."""
    import http.cookiejar, html
    who, _, glob = rest.partition(":")
    creator, game = who.split("/", 1)
    base = f"https://{creator}.itch.io/{game}"
    jar = http.cookiejar.CookieJar()
    op = urllib.request.build_opener(urllib.request.HTTPCookieProcessor(jar))
    op.addheaders = [("User-Agent", UA)]
    def fetch(req):   # itch.io answers 429 (too many requests) or 52x now and then: wait and ask again, a few times
        for i in range(4):
            try:
                return op.open(req, timeout=60).read()
            except urllib.error.HTTPError as e:
                if e.code not in (429, 502, 503, 520, 521, 522, 524) or i == 3:
                    raise RuntimeError(f"itch.io answered {e.code} for {getattr(req, 'full_url', req)}")
                time.sleep(int(e.headers.get("Retry-After") or 0) or 20 * (i + 1))
    page_html = fetch(base).decode("utf-8", "replace")
    tok = re.search(r'name="csrf_token"\s+value="([^"]+)"', page_html)
    ups = re.findall(r'data-upload_id="(\d+)".{0,1500}?class="name"[^>]*title="([^"]+)"', page_html, re.S)
    if not ups:
        ups = [(u, n) for n, u in re.findall(r'title="([^"]+\.apk)".{0,1500}?data-upload_id="(\d+)"', page_html, re.S)]
    want = [(u, html.unescape(n)) for u, n in ups if fnmatch.fnmatch(html.unescape(n).lower(), (glob or "*.apk").lower())]
    if not want:
        raise RuntimeError(f"no matching download on {base} (files: {', '.join(html.unescape(n) for _, n in ups)[:200] or 'none shown'})")
    uid, name = want[0]
    data = urllib.parse.urlencode({"csrf_token": tok.group(1) if tok else ""}).encode()
    req = urllib.request.Request(f"{base}/file/{uid}?source=view_game&as_props=1&after_download_lightbox=true", data=data,
                                 headers={"X-Requested-With": "XMLHttpRequest", "Referer": base})
    j = json.loads(fetch(req))
    if not j.get("url", "").startswith("https://"):
        raise RuntimeError(f"itch.io gave no download link for {name}: {str(j)[:200]}")
    print(f"itch.io: {name} (upload {uid}) from {base}", file=sys.stderr)
    return j["url"]


def resolve(src):
    kind, _, rest = src.partition(":")
    if kind == "fdroid": return fdroid(rest)
    if kind == "izzy": return izzy(rest)
    if kind == "gh": return github(rest)
    if kind == "itch": return itch(rest)
    if kind == "url": return rest
    if kind == "page": return page(rest)
    if kind == "special": return special(rest)
    raise RuntimeError(f"unknown source kind {kind}")


def main():
    lst, out, md = sys.argv[1:4]
    only = set(sys.argv[4:])
    rows = []
    for l in open(lst, encoding="utf-8"):
        l = l.strip()
        if not l or l.startswith("#"):
            continue
        name, src = l.split(None, 1)
        if only and name not in only:
            continue
        rows.append((name, src))
    ok, bad = [], []

    def one(row):
        name, src = row
        t0 = time.time()
        try:
            u = resolve(src)
            if not u.startswith("https://"):
                raise RuntimeError(f"not an https link: {u}")
            r = ("ok", {"name": name, "src": src, "url": u})
        except Exception as e:  # noqa: BLE001 - one app's failure is a result, not a stop
            r = ("bad", {"name": name, "src": src, "why": str(e)[:300]})
        print(f"resolve: {name} {r[0]} in {time.time() - t0:.0f} s", file=sys.stderr, flush=True)
        return r

    # a few at a time (one by one took 21 minutes for 206 apps, Dec 21, and longer when F-Droid's API was slow);
    # the results keep the list's order. Itch.io and IzzyOnDroid lookups share state, so they stay one by one.
    import concurrent.futures
    par = [r for r in rows if r[1].split(":", 1)[0] in ("fdroid", "gh", "url", "page")]
    seq = [r for r in rows if r not in par]
    done = {}
    with concurrent.futures.ThreadPoolExecutor(int(os.environ.get("RESOLVE_THREADS", "6"))) as ex:
        for row, r in zip(par, ex.map(one, par)):
            done[row] = r
    for row in seq:
        done[row] = one(row)
        time.sleep(0.3)
    for row in rows:
        kind, item = done[row]
        (ok if kind == "ok" else bad).append(item)
    json.dump({"ok": ok, "bad": bad}, open(out, "w"), indent=1)
    L = [f"# Wide survey: {len(ok)} of {len(rows)} apps found", ""]
    if bad:
        L += ["## Could not find a download", ""] + [f"- {b['name']} ({b['src'].split('|')[0]}): {b['why']}" for b in bad]
    open(md, "w").write("\n".join(L) + "\n")
    print("\n".join(L))


if __name__ == "__main__":
    main()
