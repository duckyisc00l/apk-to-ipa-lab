"""Find real games to test with, from the people who made them: public GitHub projects that publish their own APK.

Some download sites refuse GitHub's machines; a project's own release files never do. This searches GitHub for Unity,
Unreal, Godot and other engine projects, looks at each one's newest releases for an APK, and reads only the APK's table of
contents (a few hundred KB, not the whole file) to tell the engine, its version, and whether it has 64-bit ARM code.
Usage: python3 -I ci/natives/games.py OUTDIR [most projects to look at, default 600]      env: GH_TOKEN
Writes OUTDIR/games.md and games.json; every line's source works as an app source for natives-batch / natives-bench.
"""
import collections, json, os, re, struct, sys, time, urllib.error, urllib.parse, urllib.request, zlib

OUT, MOST = sys.argv[1], int(sys.argv[2]) if len(sys.argv) > 2 else 600
TOK = os.environ.get("GH_TOKEN", ""); UA = {"User-Agent": "apk-to-ipa-lab"}
QUERIES = [("unity", q) for q in ("topic:unity topic:android", "topic:unity3d topic:android", "topic:unity-game topic:android", "topic:unity topic:mobile-game",
                                  "topic:unity2d topic:android", "topic:unity3d-games topic:android", "topic:unity topic:apk", "unity android game apk in:description,readme language:C#",
                                  "made with unity android release apk in:readme language:C#", "topic:unity-2d topic:mobile", "topic:hyper-casual topic:unity", "topic:unity6 android")] + \
          [("unreal", q) for q in ("topic:unreal-engine topic:android", "topic:unreal-engine-5 android", "topic:ue5 android", "topic:ue4 android", "topic:unreal-engine-4 android",
                                   "unreal engine android apk in:readme,description", "topic:unreal topic:mobile", "ue5 mobile game apk in:readme")] + \
          [("other", q) for q in ("topic:godot topic:android", "topic:godot-game android", "topic:gamemaker android", "topic:defold android", "topic:cocos2d-x topic:android", "topic:cocos2dx android",
                                  "topic:sdl2 topic:android topic:game", "topic:monogame android", "topic:raylib android", "topic:flame-engine", "topic:love2d android", "topic:libgdx topic:android topic:game")]

OTHERS = re.compile(r"\bmod(s|ded|ding|menu)?\b|mod-?menu|un-?official|неофициал|\bport(s)? (of|modular)|vr-?порт|launcher|启动器|loader|frida|cheat|hack|patch|汉化|translat|gacha|hybrid|emulat|emulador|inject|bridge|revival|brotato|plants[- ]vs|slay-the|"
                    r"modkit|toolkit|toolsbox|extract|explorer|analyzer|decompil|disassembl|rewrite of the original|europa universalis|diabolik|umamusume|仙剑|直装", re.I)


def get(url, headers=None, raw=False, tries=3):
    h = dict(UA); h.update(headers or {})
    if "api.github.com" in url: h["Authorization"] = "Bearer " + TOK; h["Accept"] = "application/vnd.github+json"
    for t in range(tries):
        try:
            with urllib.request.urlopen(urllib.request.Request(url, headers=h), timeout=40) as r:
                b = r.read(); return b if raw else json.loads(b)
        except urllib.error.HTTPError as e:
            if e.code in (403, 429) and "api.github.com" in url:
                w = int(e.headers.get("retry-after") or 0) or max(5, int(e.headers.get("x-ratelimit-reset") or 0) - int(time.time()))
                if w > 90: raise
                time.sleep(min(w, 90)); continue
            raise
        except Exception:
            if t == tries - 1: raise
            time.sleep(2)


def part(url, a, b):
    return get(url, {"Range": f"bytes={a}-{b}"}, raw=True)


def contents(url, size):
    """the zip's names -> (method, compressed size, size, header offset), from its last bytes"""
    n = min(size, 1 << 17); tail = part(url, size - n, size - 1); i = tail.rfind(b"PK\x05\x06")
    if i < 0: return None
    cnt, cs, co = struct.unpack("<HII", tail[i + 10:i + 20])
    cd = tail[len(tail) - (size - co):][:cs] if size - co <= n else part(url, co, co + cs - 1)
    out, p = {}, 0
    while p + 46 <= len(cd) and cd[p:p + 4] == b"PK\x01\x02":
        m, = struct.unpack("<H", cd[p + 10:p + 12]); c, u = struct.unpack("<II", cd[p + 20:p + 28]); nl, el, kl = struct.unpack("<HHH", cd[p + 28:p + 34]); off, = struct.unpack("<I", cd[p + 42:p + 46])
        out[cd[p + 46:p + 46 + nl].decode("utf-8", "replace")] = (m, c, u, off); p += 46 + nl + el + kl
    return out


def head(url, e, n=4096):
    """the first bytes of one file in the zip"""
    m, c, u, off = e; b = part(url, off, off + 30 + 512 + min(c, n)); nl, el = struct.unpack("<HH", b[26:30]); d = b[30 + nl + el:]
    return d[:n] if m == 0 else zlib.decompressobj(-15).decompress(d, n)


def engine(z, url):
    L = {n.rsplit("/", 1)[1] for n in z if n.startswith("lib/arm64-v8a/")}; allso = {n.rsplit("/", 1)[1] for n in z if n.startswith("lib/") and n.count("/") == 2}
    abi = "arm64" if L else ("other processors only" if allso else "no native code"); S = L or allso; ver = ""
    if "libunity.so" in S:
        kind = "Unity " + ("il2cpp" if "libil2cpp.so" in S else "mono")
        for f in ("assets/bin/Data/globalgamemanagers", "assets/bin/Data/data.unity3d", "assets/bin/Data/mainData"):
            if f in z:
                try:
                    v = re.search(rb"(20\d\d|6000|5|4)\.\d+\.\d+[abfp]\d+", head(url, z[f]))
                    if v: ver = v.group(0).decode(); break
                except Exception: pass   # noqa: E701
        if "libgame.so" in S: kind += " GameActivity"
        return kind, ver, abi
    for so, k in (("libUnreal.so", "Unreal 5"), ("libUE4.so", "Unreal 4"), ("libgodot_android.so", "Godot"), ("libyoyo.so", "GameMaker"), ("libgdx.so", "libGDX"), ("libflutter.so", "Flutter"),
                  ("libmonodroid.so", ".NET"), ("libmonogame.so", "MonoGame"), ("libSDL2.so", "SDL2"), ("libSDL3.so", "SDL3"), ("libraylib.so", "raylib"), ("liblove.so", "LÖVE")):
        if so in S: return k, ver, abi
    for n in S:
        if "cocos" in n.lower(): return "Cocos", ver, abi
        if "defold" in n.lower() or "dmengine" in n.lower(): return "Defold", ver, abi
    return ("native: " + ", ".join(sorted(S)[:3]) if S else "Java/Kotlin"), ver, abi


def main():
    os.makedirs(OUT, exist_ok=True); seen, repos = set(), []
    per = collections.defaultdict(list)
    for fam, q in QUERIES:
        for page in (1, 2):
            try: r = get("https://api.github.com/search/repositories?" + urllib.parse.urlencode({"q": q + " fork:false", "sort": "updated", "per_page": 100, "page": page}))
            except Exception as e: print("search", q, e); break   # noqa: E701
            for x in r.get("items", []):
                if x["full_name"] not in seen and not x.get("archived_"): seen.add(x["full_name"]); per[fam].append(x)
            time.sleep(2.2)
            if len(r.get("items", [])) < 100: break
    for i in range(max((len(v) for v in per.values()), default=0)):   # a few of each family in turn
        for fam, k in (("unity", 2), ("unreal", 1), ("other", 1)): repos += per[fam][i * k:(i + 1) * k]
    print("projects:", {k: len(v) for k, v in per.items()}); found, looked, t0 = [], 0, time.time()
    for x in repos[:MOST]:
        if time.time() - t0 > 3000: break
        looked += 1
        try: rel = get(f"https://api.github.com/repos/{x['full_name']}/releases?per_page=4")
        except Exception as e:   # noqa: BLE001
            if "403" in str(e) or "429" in str(e): print("GitHub's hourly limit reached after", looked); break
            continue
        a = next((a for r in rel for a in r["assets"] if a["name"].lower().endswith(".apk") and 1 << 20 < a["size"] < 400 << 20), None)
        if not a: continue
        try: z = contents(a["browser_download_url"], a["size"]); k, v, abi = engine(z, a["browser_download_url"])
        except Exception as e: print(x["full_name"], "unreadable:", e); continue   # noqa: E701
        lic = (x.get("license") or {}).get("spdx_id") or "none stated"
        found.append({"repo": x["full_name"], "asset": a["name"], "url": a["browser_download_url"], "mb": round(a["size"] / 1048576, 1), "engine": k, "version": v, "abi": abi, "license": lic, "stars": x["stargazers_count"], "about": (x.get("description") or "")[:100], "downloads": a["download_count"]})
        print(f"{x['full_name']}: {k} {v} {abi} {found[-1]['mb']} MB")
    # mods, loaders, translations and ports of other people's games are not test games
    other = [f for f in found if OTHERS.search(" ".join((f["repo"], f["asset"], f["about"])))]; found = [f for f in found if f not in other]
    order = lambda f: (f["abi"] != "arm64", f["engine"].split()[0] not in ("Unity", "Unreal"), f["engine"], f["version"], f["mb"])   # noqa: E731
    found.sort(key=order); json.dump(found, open(os.path.join(OUT, "games.json"), "w"), indent=1)
    with open(os.path.join(OUT, "games.md"), "w") as o:
        o.write(f"# Games whose makers publish the APK themselves on GitHub\n\n{len(found)} found in {looked} projects. The source column goes straight into natives-bench or natives-batch.\n\n| engine | version | 64-bit ARM | MB | source | licence | about |\n|---|---|---|---|---|---|---|\n")
        for f in found: o.write(f"| {f['engine']} | {f['version']} | {'yes' if f['abi'] == 'arm64' else f['abi']} | {f['mb']} | `gh:{f['repo']}:{f['asset']}` | {f['license']} | {f['about'].replace('|', '/')} |\n")
        o.write("\n## Left out: mods, loaders, translations and ports of other people's games\n\n" + ", ".join(sorted(f["repo"] for f in other)) + "\n")
    # one small game for each engine and version line, first one with a stated licence: a round of these covers them all
    best = {}
    for f in sorted((f for f in found if f["abi"] == "arm64" and not f["engine"].startswith("native")), key=lambda f: (f["license"] in ("none stated", "NOASSERTION"), f["mb"])):
        best.setdefault((f["engine"].replace(" GameActivity", ""), ".".join(f["version"].split(".")[:2])), f)
    with open(os.path.join(OUT, "picks.txt"), "w") as o:
        for (k, v), f in sorted(best.items()): o.write(f"{re.sub(r'[^A-Za-z0-9]+', '', f['repo'].split('/')[1].title())} gh:{f['repo']}:{f['asset']}  # {f['engine']} {f['version']}, {f['mb']} MB, {f['license']}\n")
    print(collections.Counter(f["engine"] for f in found if f["abi"] == "arm64").most_common())


main()
