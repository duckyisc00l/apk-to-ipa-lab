"""Turn a ci/web/make.py project into an unsigned IPA WITHOUT Xcode.

Usage: python3 ci/fast/inject.py <shell zip or App.app> <proj dir from make.py> <out.ipa>

The shell is ci/web/template compiled once by fast-shell.yml (AppConfig reads Info.plist
at runtime instead of being compiled in). This copies proj/App/www into it, sets the
name, bundle ID, version, orientation and kind in Info.plist, adds loose PNG icons
(no asset catalogue is needed for that) and zips Payload/. Runs on Linux in seconds.
"""
import os, plistlib, re, shutil, sys, tempfile, zipfile
from pathlib import Path


def safe_extract(zf, dest):
    dest = Path(dest).resolve()
    for m in zf.infolist():
        t = (dest / m.filename).resolve()
        if t != dest and not str(t).startswith(str(dest) + os.sep):
            sys.exit(f"unsafe path in shell zip: {m.filename}")
    zf.extractall(dest)


def main():
    shell, proj, out = Path(sys.argv[1]), Path(sys.argv[2]), Path(sys.argv[3])
    with tempfile.TemporaryDirectory() as t:
        work = Path(t)
        app = work / "Payload" / "App.app"
        if shell.is_dir():
            shutil.copytree(shell, app, symlinks=True)
        else:
            with zipfile.ZipFile(shell) as z:
                safe_extract(z, work / "s")
            found = next((work / "s").rglob("App.app"), None) or sys.exit("no App.app in shell")
            app.parent.mkdir(parents=True)
            shutil.move(str(found), app)

        # --- web files
        shutil.rmtree(app / "www", ignore_errors=True)
        shutil.copytree(proj / "App" / "www", app / "www")

        # --- facts make.py wrote into the project
        yml = (proj / "project.yml").read_text()
        def y(key, default):
            m = re.search(rf"{key}:\s*\"?([^\"\n]+)\"?", yml)
            return m.group(1).strip() if m else default
        src = plistlib.loads((proj / "App" / "Info.plist").read_bytes())
        cfg = (proj / "App" / "AppConfig.swift").read_text() if (proj / "App" / "AppConfig.swift").exists() else ""
        start = (re.search(r'startPage = "([^"]+)"', cfg) or [None, "index.html"])[1]
        kind = (re.search(r'kind = "([^"]+)"', cfg) or [None, "web"])[1]

        info_path = app / "Info.plist"
        info = plistlib.loads(info_path.read_bytes())
        info.update({
            "CFBundleIdentifier": y("PRODUCT_BUNDLE_IDENTIFIER", "com.duckyisc00l.app"),
            "CFBundleShortVersionString": y("MARKETING_VERSION", "1.0"),
            "CFBundleVersion": y("CURRENT_PROJECT_VERSION", "1"),
            "CFBundleDisplayName": src.get("CFBundleDisplayName", "App"),
            "CFBundleName": src.get("CFBundleName", "App")[:15],
            "UISupportedInterfaceOrientations": src["UISupportedInterfaceOrientations"],
            "UISupportedInterfaceOrientations~ipad": src["UISupportedInterfaceOrientations~ipad"],
            "AppStartPage": start,
            "AppKind": kind,
        })
        # the converter's offline setting (OFFLINE=1): the shell blocks everything from the internet, as airplane mode
        if os.environ.get("OFFLINE", "").lower() in ("1", "true", "on", "yes"):
            info["LabOffline"] = True

        # --- icon: loose PNGs listed in CFBundleIconFiles
        icon = proj / "App" / "Assets.xcassets" / "AppIcon.appiconset" / "icon-1024.png"
        for k in ("CFBundleIcons", "CFBundleIcons~ipad", "CFBundleIconName"):
            info.pop(k, None)
        if icon.exists():
            from PIL import Image
            img = Image.open(icon).convert("RGB")
            for name, px in {"AppIcon60x60@2x.png": 120, "AppIcon60x60@3x.png": 180,
                             "AppIcon76x76~ipad.png": 76, "AppIcon76x76@2x~ipad.png": 152,
                             "AppIcon83.5x83.5@2x~ipad.png": 167}.items():
                img.resize((px, px), Image.LANCZOS).save(app / name)
            info["CFBundleIcons"] = {"CFBundlePrimaryIcon": {"CFBundleIconFiles": ["AppIcon60x60"]}}
            info["CFBundleIcons~ipad"] = {"CFBundlePrimaryIcon": {
                "CFBundleIconFiles": ["AppIcon60x60", "AppIcon76x76", "AppIcon83.5x83.5"]}}

        info_path.write_bytes(plistlib.dumps(info, fmt=plistlib.FMT_BINARY))
        shutil.rmtree(app / "_CodeSignature", ignore_errors=True)   # stale; sideloaders re-sign
        (app / "embedded.mobileprovision").unlink(missing_ok=True)

        exe = app / info["CFBundleExecutable"]
        out.parent.mkdir(parents=True, exist_ok=True)
        with zipfile.ZipFile(out, "w", zipfile.ZIP_DEFLATED, compresslevel=6) as z:
            for p in sorted((work / "Payload").rglob("*")):
                if p.is_dir():
                    continue
                zi = zipfile.ZipInfo.from_file(p, p.relative_to(work).as_posix())
                zi.external_attr = (0o100000 | (0o755 if p == exe else 0o644)) << 16
                zi.compress_type = zipfile.ZIP_DEFLATED
                z.writestr(zi, p.read_bytes())
    print(f"- fast IPA: {out.name} ({out.stat().st_size / 1e6:.1f} MB), id {info['CFBundleIdentifier']}, kind {kind}")


if __name__ == "__main__":
    main()
