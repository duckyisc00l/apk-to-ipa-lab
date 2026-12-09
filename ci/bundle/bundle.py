#!/usr/bin/env python3
"""Turn any Android package into ONE APK for the routes, plus its OBB game data.

Usage: python3 ci/bundle/bundle.py <input file> <out dir>
Writes <out>/app.apk, <out>/obb/*.obb (if any), <out>/bundle.json, and prints a short Markdown report.

The format is read from the file's contents, never only from its name:
  APK   AndroidManifest.xml at the zip's root                         -> copied as is
  XAPK  manifest.json + inner APKs (+ Android/obb/<pkg>/*.obb)         -> splits merged, OBB pulled out
  APKM  info.json + inner APKs (APKMirror)                             -> splits merged
  APKS  toc.pb or splits/*.apk (bundletool, SAI)                       -> universal.apk if there, else splits merged
  AAB   base/manifest/AndroidManifest.xml (Play app bundle)            -> bundletool universal APK
  any other zip holding APKs (a folder of splits zipped up)           -> splits merged
Splits kept: base, every feature/asset split, every density and language split (like a universal APK), and ONE
native-code split: arm64-v8a if there, else the closest. Merging is APKEditor's (REAndroid) "m" command, which joins
the resource tables and manifests properly; if it is missing or fails, the base APK gets the splits' files added
(lib/, assets/, dex) and the report says the resource tables were not joined.
"""
import json, os, re, shutil, subprocess, sys, tempfile, zipfile

ABIS = ["arm64_v8a", "armeabi_v7a", "armeabi", "x86_64", "x86", "mips64", "mips"]
DENSITIES = {"ldpi", "mdpi", "tvdpi", "hdpi", "xhdpi", "xxhdpi", "xxxhdpi", "nodpi", "anydpi"}
TOOLS = os.environ.get("BUNDLE_TOOLS", "/tmp/bundle-tools")


def log(*a):
    print(*a, file=sys.stderr)


def sniff(path):
    """(format, zip names) from the file's contents."""
    with open(path, "rb") as f:
        if f.read(4) != b"PK\x03\x04":
            return "not-a-zip", []
    try:
        with zipfile.ZipFile(path) as z:
            infos = z.infolist()
    except zipfile.BadZipFile:
        return "broken-zip", []
    names = [i.filename for i in infos]
    if any(i.flag_bits & 0x1 for i in infos):
        return "encrypted", names
    apks = [n for n in names if n.lower().endswith(".apk")]
    if "AndroidManifest.xml" in names:
        return "apk", names
    if "base/manifest/AndroidManifest.xml" in names:
        return "aab", names
    if "toc.pb" in names or any(n.startswith(("splits/", "standalones/")) for n in apks):
        return "apks", names
    if "info.json" in names and apks:
        return "apkm", names
    if "manifest.json" in names and apks:
        return "xapk", names
    if apks:
        return "split-zip", names
    return "unknown-zip", names


def split_id(filename, xapk_ids):
    """'base', or the split's name without its 'config.' prefix ('arm64_v8a', 'xxhdpi', 'fr', 'feature_x')."""
    b = os.path.basename(filename)
    if b in xapk_ids:  # XAPK manifest.json: {"file": "config.arm64_v8a.apk", "id": "config.arm64_v8a"}
        s = xapk_ids[b]
    else:
        s = b[:-4]
    s = re.sub(r"^(split_)?config\.", "", s)
    if s in ("base", "master") or re.fullmatch(r"base-master(_\d+)?", s) or b == "base.apk":
        return "base"
    s = re.sub(r"^base-", "", s)  # bundletool: base-arm64_v8a.apk, base-xxhdpi.apk, base-fr.apk
    s = re.sub(r"_\d+$", "", s) if b.startswith("base-") else s  # variant number (one_variant kept one set)
    return s.replace("-", "_")


def kind_of(sid):
    if sid == "base":
        return "base"
    if sid in ABIS:
        return "abi"
    if sid in DENSITIES:
        return "density"
    if re.fullmatch(r"[a-z]{2,3}(_r?[a-z0-9]{2,4})?", sid, re.I):
        return "language"
    return "feature"  # dynamic feature or asset-pack split: keep it


def tool(name):
    """Path to apkeditor.jar / bundletool.jar (fetched by ci/bundle/tools.sh), or None."""
    p = os.path.join(TOOLS, name)
    return p if os.path.isfile(p) else None


def java_ok():
    return shutil.which("java") is not None


def merge(split_dir, out_apk, report):
    ed = tool("apkeditor.jar")
    if ed and java_ok():
        r = subprocess.run(["java", "-jar", ed, "m", "-i", split_dir, "-o", out_apk, "-f"], capture_output=True, text=True)
        tail = (r.stdout + r.stderr).strip().splitlines()[-6:]
        if r.returncode == 0 and os.path.isfile(out_apk) and zipfile.is_zipfile(out_apk):
            with zipfile.ZipFile(out_apk) as z:
                if "AndroidManifest.xml" in z.namelist():
                    report["merge"] = "APKEditor (resource tables and manifests joined)"
                    return
        report["merge_error"] = "\n".join(tail)
        log("APKEditor merge failed:\n" + "\n".join(tail))
    else:
        report["merge_error"] = "APKEditor not found (run ci/bundle/tools.sh) or no Java"
    # fallback: base APK + the splits' code, native libs and assets (resource tables stay the base's)
    base = os.path.join(split_dir, "base.apk")
    shutil.copy(base, out_apk)
    seen = set(zipfile.ZipFile(base).namelist())
    n_dex = sum(1 for n in seen if re.fullmatch(r"classes\d*\.dex", n))
    with zipfile.ZipFile(out_apk, "a") as zo:
        for f in sorted(os.listdir(split_dir)):
            if f == "base.apk":
                continue
            with zipfile.ZipFile(os.path.join(split_dir, f)) as zi:
                for n in zi.namelist():
                    target = n
                    if re.fullmatch(r"classes\d*\.dex", n):  # a feature split's code: next free classesN.dex
                        n_dex += 1
                        target = f"classes{n_dex}.dex"
                    elif not n.startswith(("lib/", "assets/", "res/")) or n in seen:
                        continue
                    zo.writestr(target, zi.read(n))
                    seen.add(target)
    report["merge"] = "fallback: base APK plus the splits' files (resource tables NOT joined, split strings/images may be missing)"


def one_variant(apk_files, report):
    """bundletool's split sets hold one full set per Android-version variant (base-master.apk, base-master_2.apk...,
    base-xxhdpi_2.apk...). Keep only the newest variant's files, so one consistent set is merged."""
    names = {os.path.basename(f): f for f in apk_files}
    vs = [int(m.group(1) or 1) for n in names for m in [re.fullmatch(r"base-master(?:_(\d+))?\.apk", n)] if m]
    if len(vs) < 2:
        return apk_files
    v = max(vs)
    keep = []
    for n, f in names.items():
        m = re.fullmatch(r"(.+?)(?:_(\d+))?\.apk", n)
        if int(m.group(2) or 1) == v:
            keep.append(f)
    report["variant"] = f"bundletool variant {v} of {len(vs)} (each variant is a full set for a range of Android versions)"
    return keep


def pick_splits(apk_files, xapk_ids, report):
    """Choose which inner APKs to merge. Returns {split id: path}, base under 'base'."""
    apk_files = one_variant(apk_files, report)
    by_id = {}
    for f in apk_files:
        sid = split_id(f, xapk_ids)
        if sid in by_id and sid != "base":
            continue
        if sid == "base" and "base" in by_id:  # two candidates for base: the bigger one
            if os.path.getsize(f) <= os.path.getsize(by_id["base"]):
                continue
        by_id[sid] = f
    if "base" not in by_id:  # no file called base: the biggest APK that is not a config split
        cands = [f for s, f in by_id.items() if kind_of(s) == "feature"] or list(by_id.values())
        big = max(cands, key=os.path.getsize)
        sid = [s for s, f in by_id.items() if f == big][0]
        by_id["base"] = by_id.pop(sid)
    abis = [s for s in by_id if kind_of(s) == "abi"]
    keep_abi = next((a for a in ABIS if a in abis), None)
    chosen, skipped = {}, []
    for s, f in by_id.items():
        k = kind_of(s)
        if k == "abi" and s != keep_abi:
            skipped.append(f"{s} (native code for another CPU)")
            continue
        chosen[s] = f
    report["splits"] = {s: kind_of(s) for s in sorted(chosen, key=lambda x: (x != "base", kind_of(x), x))}
    report["skipped"] = skipped
    return chosen


def from_bundle(path, fmt, names, work, out, report):
    xapk_ids, pkg = {}, None
    with zipfile.ZipFile(path) as z:
        if fmt == "xapk":
            try:
                m = json.loads(z.read("manifest.json"))
                pkg = m.get("package_name")
                report["label"] = m.get("name")
                report["version"] = m.get("version_name")
                for s in m.get("split_apks", []) or []:
                    xapk_ids[os.path.basename(s.get("file", ""))] = s.get("id", "")
            except (KeyError, ValueError):
                pass
        if fmt == "apkm":
            try:
                m = json.loads(z.read("info.json"))
                pkg = m.get("pname") or m.get("package")
                report["label"] = m.get("app_name")
                report["version"] = m.get("versionname") or m.get("release_version")
            except (KeyError, ValueError):
                pass
        report["package"] = pkg
        inner = os.path.join(work, "inner")
        os.makedirs(inner, exist_ok=True)
        apk_files = []
        universal = None
        for n in names:
            low = n.lower()
            if low.endswith(".obb"):
                os.makedirs(os.path.join(out, "obb"), exist_ok=True)
                dst = os.path.join(out, "obb", os.path.basename(n))
                with z.open(n) as src, open(dst, "wb") as d:
                    shutil.copyfileobj(src, d)
                report.setdefault("obb", []).append({"file": os.path.basename(n), "bytes": os.path.getsize(dst)})
            elif low.endswith(".apk"):
                if fmt == "apks" and n.startswith("standalones/"):
                    continue  # whole-APK variants for old Android; the splits are the real thing
                dst = os.path.join(inner, os.path.basename(n))
                k = 0
                while os.path.exists(dst):  # same name in two folders: keep both, under numbered folders
                    k += 1
                    dst = os.path.join(inner, str(k), os.path.basename(n))
                os.makedirs(os.path.dirname(dst), exist_ok=True)
                with z.open(n) as src, open(dst, "wb") as d:
                    shutil.copyfileobj(src, d)
                if os.path.basename(n) == "universal.apk":
                    universal = dst
                elif zipfile.is_zipfile(dst) and "AndroidManifest.xml" in zipfile.ZipFile(dst).namelist():
                    apk_files.append(dst)
    out_apk = os.path.join(out, "app.apk")
    if universal:
        shutil.copy(universal, out_apk)
        report["merge"] = "the bundle's own universal.apk"
        return
    if not apk_files:
        raise SystemExit("no usable APK inside the bundle")
    chosen = pick_splits(apk_files, xapk_ids, report)
    sd = os.path.join(work, "splits")
    os.makedirs(sd, exist_ok=True)
    for s, f in chosen.items():
        shutil.copy(f, os.path.join(sd, "base.apk" if s == "base" else f"split_config.{s}.apk"))
    if len(chosen) == 1:
        shutil.copy(os.path.join(sd, "base.apk"), out_apk)
        report["merge"] = "single APK, nothing to merge"
        return
    merge(sd, out_apk, report)


def from_aab(path, work, out, report):
    bt = tool("bundletool.jar")
    if not (bt and java_ok()):
        raise SystemExit("AAB needs bundletool and Java (run ci/bundle/tools.sh)")
    ks = os.path.join(work, "k.jks")
    subprocess.run(["keytool", "-genkeypair", "-keystore", ks, "-storepass", "android", "-keypass", "android", "-alias", "lab",
                    "-keyalg", "RSA", "-keysize", "2048", "-validity", "3650", "-dname", "CN=Lab"], capture_output=True, check=True)
    apks = os.path.join(work, "u.apks")
    r = subprocess.run(["java", "-jar", bt, "build-apks", f"--bundle={path}", f"--output={apks}", "--mode=universal",
                        f"--ks={ks}", "--ks-pass=pass:android", "--ks-key-alias=lab", "--key-pass=pass:android"],
                       capture_output=True, text=True)
    if r.returncode != 0:
        raise SystemExit("bundletool failed:\n" + (r.stdout + r.stderr)[-1500:])
    with zipfile.ZipFile(apks) as z:
        with z.open("universal.apk") as s, open(os.path.join(out, "app.apk"), "wb") as d:
            shutil.copyfileobj(s, d)
    report["merge"] = "bundletool universal APK from the app bundle"
    ed = tool("apkeditor.jar")
    if ed:  # bundletool leaves split bookkeeping in the manifest; APKEditor's merge of the one APK clears it
        d = os.path.join(work, "u")
        os.makedirs(d, exist_ok=True)
        shutil.copy(os.path.join(out, "app.apk"), os.path.join(d, "base.apk"))
        r = subprocess.run(["java", "-jar", ed, "m", "-i", d, "-o", os.path.join(work, "clean.apk"), "-f"], capture_output=True, text=True)
        if r.returncode == 0 and zipfile.is_zipfile(os.path.join(work, "clean.apk")):
            shutil.copy(os.path.join(work, "clean.apk"), os.path.join(out, "app.apk"))
            report["merge"] += ", manifest cleaned by APKEditor"


def mb(n):
    return f"{n / 1048576:.1f} MB" if n >= 104858 else f"{max(1, n // 1024)} KB"


def main():
    src, out = sys.argv[1], sys.argv[2]
    os.makedirs(out, exist_ok=True)
    work = tempfile.mkdtemp(prefix="bundle-")
    fmt, names = sniff(src)
    report = {"input": os.path.basename(src), "format": fmt, "bytes": os.path.getsize(src)}
    ext = os.path.splitext(src)[1].lower().lstrip(".")
    if ext and fmt in ("apk", "xapk", "apkm", "apks", "aab") and ext != fmt:
        report["note"] = f"named .{ext} but it is really {fmt.upper()}"
    if fmt in ("not-a-zip", "broken-zip", "unknown-zip"):
        raise SystemExit(f"{src}: not an Android package ({fmt})")
    if fmt == "encrypted":
        raise SystemExit(f"{src}: the files inside are encrypted (an old APKMirror .apkm is only readable by APKMirror's"
                         " installer); get the APK, XAPK or a newer APKM instead")
    if fmt == "apk":
        shutil.copy(src, os.path.join(out, "app.apk"))
        report["merge"] = "plain APK"
    elif fmt == "aab":
        from_aab(src, work, out, report)
    else:
        from_bundle(src, fmt, names, work, out, report)
    report["app_bytes"] = os.path.getsize(os.path.join(out, "app.apk"))
    json.dump(report, open(os.path.join(out, "bundle.json"), "w"), indent=1)
    # report
    lines = [f"- **Package format:** {fmt.upper()}" + (f" ({report['note']})" if report.get("note") else "")]
    if report.get("splits"):
        parts = [f"{s} ({k})" if k != "base" else "base" for s, k in report["splits"].items()]
        lines.append(f"- **Splits merged:** {len(parts)}: " + ", ".join(parts))
    if report.get("variant"):
        lines.append(f"- **Variant:** {report['variant']}")
    if report.get("skipped"):
        lines.append("- **Splits left out:** " + ", ".join(report["skipped"]))
    lines.append(f"- **Merge:** {report['merge']}")
    if report.get("merge_error"):
        lines.append(f"- **Merge problem:** {report['merge_error'].splitlines()[-1][:200]}")
    if report.get("obb"):
        lines.append("- **OBB game data:** " + ", ".join(f"{o['file']} ({mb(o['bytes'])})" for o in report["obb"]))
    print("\n".join(lines))
    shutil.rmtree(work, ignore_errors=True)


if __name__ == "__main__":
    main()
