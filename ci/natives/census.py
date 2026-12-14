"""Native library census: which .so files do Android apps ship, and how often?

Reads an F-Droid style repository index (index-v2.json), takes each app's newest version that has native
code, and reads only the APK's zip directory with HTTP range requests (a few KB per app, not the whole APK).
Counts every library by file name across apps, with its size, and names the engine or SDK it belongs to.

Usage: python3 -I ci/natives/census.py OUTDIR REPO_URL [REPO_URL...]
       (REPO_URL like https://f-droid.org/repo ; MAX_APPS env caps the apps per repo, 0 = all)
Writes OUTDIR/census.json (per app) and OUTDIR/census.md (ranked).
"""
import json, os, struct, sys, time, urllib.request, collections, concurrent.futures as cf, re

UA = {"User-Agent": "apk-to-ipa-lab-census/1.0"}

# library file name pattern -> (what it is, how the translator handles it). Kept in one place so the
# converter's build report and this census agree.
KNOWN = [
    (r"^libc\+\+_shared\.so$", "C++ runtime (NDK)", "comes with the translated library"),
    (r"^libdatastore_shared_counter\.so$", "AndroidX DataStore multi-process counter", "Java stand-in"),
    (r"^libandroidx\.graphics\.path\.so$", "AndroidX graphics path iterator (Compose)", "Java stand-in"),
    (r"^libsurface_util_jni\.so$", "AndroidX graphics surface helper", "Java stand-in"),
    (r"^libsqlcipher\.so$|^libsqlcipher_android\.so$", "SQLCipher encrypted database", "translate"),
    (r"^libsqliteJni\.so$|^libsqlite3x\.so$|^libsqlite\.so$", "SQLite build (AndroidX bundled / requery)", "Java stand-in over iPhone's SQLite"),
    (r"^librealm-jni\.so$", "Realm database", "translate"),
    (r"^libobjectbox-jni\.so$", "ObjectBox database", "translate"),
    (r"^libmmkv\.so$", "Tencent MMKV key-value store", "translate"),
    (r"^libjnidispatch\.so$", "JNA (Java Native Access)", "translate"),
    (r"^libconscrypt_jni\.so$|^libconscrypt_openjdk_jni.*\.so$", "Conscrypt TLS", "Java stand-in (iPhone TLS)"),
    (r"^libpl_droidsonroids_gif\.so$", "android-gif-drawable", "Java stand-in (ImageIO GIF)"),
    (r"^libgifimage\.so$|^libimagepipeline\.so$|^libnative-imagetranscoder\.so$|^libnative-filters\.so$|^libstatic-webp\.so$|^libfb\w*\.so$", "Fresco image pipeline", "Java stand-in"),
    (r"^libglide-webp\.so$|^libwebp\w*\.so$", "WebP codec", "Java stand-in (ImageIO WebP)"),
    (r"^libsentry\w*\.so$", "Sentry crash reporter (NDK)", "no-op stand-in"),
    (r"^libcrashlytics\w*\.so$", "Firebase Crashlytics NDK", "no-op stand-in"),
    (r"^libbugsnag\w*\.so$", "Bugsnag NDK", "no-op stand-in"),
    (r"^libtensorflowlite\w*\.so$|^libtflite\w*\.so$", "TensorFlow Lite", "translate"),
    (r"^libbarhopper\w*\.so$", "ML Kit barcode scanning", "Apple Vision"),
    (r"^libmlkit\w*\.so$|^libface_detector\w*\.so$", "ML Kit (text, faces)", "Apple Vision"),
    (r"^libzxing\w*\.so$|^libzbar\w*\.so$|^libiconv\.so$", "barcode decoder", "translate"),
    (r"^libav(codec|format|util|filter|device)\w*\.so$|^libsw(scale|resample)\w*\.so$|^libffmpeg\w*\.so$|^libpostproc\w*\.so$", "FFmpeg", "translate"),
    (r"^libvlc\w*\.so$|^libvlcjni\.so$", "VLC", "translate"),
    (r"^libmpv\.so$|^libplayer\.so$", "mpv player", "translate"),
    (r"^libopus\w*\.so$|^libvorbis\w*\.so$|^libogg\w*\.so$|^libflac\w*\.so$|^libmp3lame\.so$|^liblame\.so$", "audio codec", "translate"),
    (r"^libyuv\w*\.so$|^libjpeg\w*\.so$|^libturbojpeg\.so$|^libpng\w*\.so$", "image codec", "translate"),
    (r"^libsodium\w*\.so$|^libcrypto\w*\.so$|^libssl\w*\.so$|^libargon2\w*\.so$|^libscrypt\w*\.so$|^libsecp256k1\w*\.so$", "crypto", "translate"),
    (r"^libzstd\w*\.so$|^libbrotli\w*\.so$|^liblz4\w*\.so$|^libz\.so$|^libbz2\.so$|^liblzma\.so$|^lib7z\w*\.so$|^libarchive\w*\.so$", "compression", "translate"),
    (r"^libopencv\w*\.so$", "OpenCV", "translate"),
    (r"^libtesseract\w*\.so$|^liblept\w*\.so$", "Tesseract OCR", "translate"),
    (r"^libicu\w*\.so$", "ICU", "translate"),
    (r"^libcurl\w*\.so$", "curl", "translate"),
    (r"^librive\w*\.so$", "Rive animations", "translate"),
    (r"^liblottie\w*\.so$|^librlottie\w*\.so$", "Lottie", "translate"),
    (r"^libsignal_jni\w*\.so$|^libringrtc\w*\.so$", "Signal protocol / calls", "translate"),
    (r"^libjingle_peerconnection_so\.so$|^libwebrtc\w*\.so$", "WebRTC", "translate"),
    (r"^libtermux\w*\.so$|^libtermux-bootstrap\.so$", "Termux", "rewrite (runs Linux programs)"),
    (r"^libgojni\.so$", "Go (gomobile)", "translate"),
    (r"^libuniffi\w*\.so$|^libmegazord\.so$|^lib\w*_ffi\.so$|^lib\w*rust\w*\.so$", "Rust library (uniffi etc.)", "translate"),
    (r"^libunity\.so$|^libmain\.so$|^libil2cpp\.so$|^libmonobdwgc-2\.0\.so$|^libmono\.so$|^libburst_generated\.so$", "Unity engine", "engine"),
    (r"^libUE4\.so$|^libUnreal\.so$", "Unreal engine", "engine"),
    (r"^libgodot\w*\.so$", "Godot engine", "engine"),
    (r"^libyoyo\.so$", "GameMaker", "engine"),
    (r"^liblove\.so$|^libluajit\w*\.so$|^liblua\w*\.so$", "LOVE / Lua", "engine"),
    (r"^libSDL2\w*\.so$|^libSDL3\w*\.so$|^libhidapi\.so$", "SDL", "translate"),
    (r"^libflutter\.so$|^libapp\.so$", "Flutter", "engine"),
    (r"^libhermes\w*\.so$|^libjsc\w*\.so$|^libreactnative\w*\.so$|^libfbjni\.so$|^libyoga\.so$|^libfolly\w*\.so$|^libreact\w*\.so$|^libjsi\w*\.so$|^libturbomodule\w*\.so$|^libglog\w*\.so$|^libexpo\w*\.so$", "React Native", "engine"),
    (r"^libcocos\w*\.so$", "Cocos", "engine"),
    (r"^libmonodroid\.so$|^libmonosgen\w*\.so$|^libxamarin\w*\.so$|^libSystem\.\w+\.so$|^libassemblies\.\w+\.blob\.so$|^libaot-\w+\.so$", "Xamarin / .NET", "engine"),
    (r"^libpython\w*\.so$|^libpybundle\.so$|^libmain\.so$|^libchaquopy\w*\.so$", "Python", "engine"),
    (r"^libQt\w*\.so$|^libplugins_\w+\.so$", "Qt", "engine"),
    (r"^libpairipcore\.so$", "Google Play app protection (pairip)", "flag: Play-only check"),
    (r"^libnative-lib\.so$|^libnative\.so$", "app's own C/C++ (default NDK name)", "translate"),
]
KNOWN_RE = [(re.compile(p, re.I), what, how) for p, what, how in KNOWN]


def kind(lib):
    for r, what, how in KNOWN_RE:
        if r.search(lib):
            return what, how
    return None, None


def get(url, rng=None, tries=4):
    for i in range(tries):
        h = dict(UA)
        if rng:
            h["Range"] = rng
        try:
            with urllib.request.urlopen(urllib.request.Request(url, headers=h), timeout=60) as r:
                return r.read(), r.headers.get("Content-Range"), r.status
        except Exception as e:  # noqa: BLE001 (network: retry, then give up on this app)
            err = e
            time.sleep(1.5 * (i + 1))
    raise err


def zip_names(url, size):
    """File names and uncompressed sizes in a remote zip, read from its central directory only."""
    tail = min(size, 65557 + 22)
    data, _, st = get(url, f"bytes={size - tail}-{size - 1}")
    if st != 206 and len(data) == size:   # server ignored Range: we got the whole file
        tail, data = size, data
    i = data.rfind(b"PK\x05\x06")
    if i < 0:
        raise ValueError("no end of central directory")
    n, cd_size, cd_off = struct.unpack("<HII", data[i + 10:i + 20])
    if cd_off == 0xFFFFFFFF or cd_size == 0xFFFFFFFF:   # zip64
        j = data.rfind(b"PK\x06\x06")
        cd_size, cd_off = struct.unpack("<QQ", data[j + 40:j + 56])
    start = size - tail
    if cd_off >= start:
        cd = data[cd_off - start:cd_off - start + cd_size]
    else:
        cd, _, _ = get(url, f"bytes={cd_off}-{cd_off + cd_size - 1}")
    out, p = [], 0
    while p + 46 <= len(cd) and cd[p:p + 4] == b"PK\x01\x02":
        usize = struct.unpack("<I", cd[p + 24:p + 28])[0]
        ln, le, lc = struct.unpack("<HHH", cd[p + 28:p + 34])
        out.append((cd[p + 46:p + 46 + ln].decode("utf-8", "replace"), usize))
        p += 46 + ln + le + lc
    return out


def newest_native(index):
    for pkg, p in index.get("packages", {}).items():
        best = None
        for v in p.get("versions", {}).values():
            m = v.get("manifest", {})
            if not m.get("nativecode"):
                continue
            if best is None or m.get("versionCode", 0) > best["manifest"].get("versionCode", 0):
                best = v
        if best:
            name = p.get("metadata", {}).get("name", {})
            name = name.get("en-US") or next(iter(name.values()), pkg) if isinstance(name, dict) else pkg
            yield pkg, name, best


def scan(repo, pkg, name, v):
    f = v["file"]
    url = repo.rstrip("/") + "/" + f["name"].lstrip("/")
    names = zip_names(url, f["size"])
    libs = {}
    for n, us in names:
        m = re.match(r"lib/([^/]+)/([^/]+\.so)$", n)
        if m:
            abi, lib = m.groups()
            if abi == "arm64-v8a" or lib not in libs:
                libs[lib] = {"abi": abi, "size": us}
    dex = sum(1 for n, _ in names if re.match(r"classes\d*\.dex$", n))
    return {"pkg": pkg, "name": name, "repo": repo, "apk": url, "size": f["size"], "nativecode": v["manifest"].get("nativecode"),
            "libs": libs, "dex": dex, "assets": [n for n, _ in names if n.startswith("assets/") and n.count("/") <= 2][:40]}


def main():
    out = sys.argv[1]
    os.makedirs(out, exist_ok=True)
    cap = int(os.environ.get("MAX_APPS", "0"))
    jobs, apps, fails = [], [], []
    for repo in sys.argv[2:]:
        idx = json.loads(get(repo.rstrip("/") + "/index-v2.json")[0])
        todo = list(newest_native(idx))
        print(f"{repo}: {len(idx.get('packages', {}))} apps, {len(todo)} with native code", flush=True)
        jobs += [(repo,) + t for t in (todo[:cap] if cap else todo)]
    seen = set()
    deadline = time.time() + 60 * float(os.environ.get("MINUTES", "40"))   # stop in time to publish what was read
    ex = cf.ThreadPoolExecutor(int(os.environ.get("THREADS", "32")))
    futs = {ex.submit(scan, *j): j for j in jobs if j[1] not in seen and not seen.add(j[1])}
    try:
        for k, fu in enumerate(cf.as_completed(futs, timeout=max(1, deadline - time.time()))):
            try:
                apps.append(fu.result())
            except Exception as e:  # noqa: BLE001
                fails.append(f"{futs[fu][1]}: {e}")
            if k % 200 == 0:
                print(f"  {k}/{len(futs)}", flush=True)
                json.dump({"apps": apps, "fails": fails}, open(os.path.join(out, "census.json"), "w"), indent=0)
    except cf.TimeoutError:
        print(f"time is up: {len(apps)} of {len(futs)} apps read", flush=True)
    ex.shutdown(wait=False, cancel_futures=True)
    json.dump({"apps": apps, "fails": fails}, open(os.path.join(out, "census.json"), "w"), indent=0)
    report(apps, fails, out)


def report(apps, fails, out):
    n = len(apps) or 1
    cnt, sizes, who = collections.Counter(), collections.defaultdict(list), collections.defaultdict(list)
    groups = collections.Counter()
    for a in apps:
        gs = set()
        for lib, d in a["libs"].items():
            cnt[lib] += 1
            sizes[lib].append(d["size"])
            if len(who[lib]) < 4:
                who[lib].append(a["name"])
            w, _ = kind(lib)
            gs.add(w or "other / app's own")
        for g in gs:
            groups[g] += 1
    md = ["# Native library census", "",
          f"{len(apps)} apps with native code scanned (newest version of each), {len(fails)} could not be read.", "",
          "## By library family (apps that ship at least one)", "", "| family | apps | share | translator plan |", "|---|---|---|---|"]
    plan = {}
    for _, what, how in KNOWN:
        plan.setdefault(what, how)
    for g, c in groups.most_common(45):
        md.append(f"| {g} | {c} | {100 * c / n:.1f}% | {plan.get(g, 'translate')} |")
    md += ["", "## Top libraries by file name", "", "| # | library | apps | share | median size | what | examples |", "|---|---|---|---|---|---|---|"]
    for i, (lib, c) in enumerate(cnt.most_common(150), 1):
        s = sorted(sizes[lib])[len(sizes[lib]) // 2]
        w, _ = kind(lib)
        md.append(f"| {i} | {lib} | {c} | {100 * c / n:.1f}% | {s / 1048576:.1f} MB | {w or ''} | {', '.join(who[lib])} |")
    md += ["", "## Apps whose libraries are all known families", ""]
    own = sum(1 for a in apps if any(kind(l)[0] is None for l in a["libs"]))
    md.append(f"{n - own} of {n} apps ship only libraries from known families; {own} ship at least one library of their own (or an unlisted SDK).")
    if fails:
        md += ["", "## Not read", ""] + [f"- {f}" for f in fails[:50]]
    open(os.path.join(out, "census.md"), "w").write("\n".join(md) + "\n")
    print("\n".join(md[:80]))


if __name__ == "__main__":
    if sys.argv[1] == "--report":
        d = json.load(open(sys.argv[2]))
        report(d["apps"], d["fails"], os.path.dirname(sys.argv[2]))
    else:
        main()
