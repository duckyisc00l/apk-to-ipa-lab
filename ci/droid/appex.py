#!/usr/bin/env python3
"""The app's iPhone extensions, made from its Android components (build.sh, after MobiVM's builds).

  appex.py kinds  RES_JSON                    -> what the app offers: "keyboard" (an input method service)
  appex.py plist  RES_JSON BID                -> extra Info.plist keys for the app itself (its app group)
  appex.py inject RES_JSON TARGET BID ENT     -> add the extensions to an .app folder or an .ipa file

An Android keyboard becomes an iPhone keyboard extension (PlugIns/Keyboard.appex). The extension carries a copy of the
app's own program and MobiVM's lib/ folder; lab.droid.ios.Main sees that it runs inside an .appex and starts Apple's
extension main, which makes LabKeyboard (lab.droid.ios.KeyboardVC). The Android files (droid/) stay in the app.

ENT is an entitlements file to sign with (the app group), written here; the caller signs where codesign is real.
"""
import json, os, plistlib, shutil, sys, tempfile, zipfile


def manifest(res_json):
    return json.load(open(res_json, encoding="utf-8")).get("manifest", {})


def kinds(m):
    out = []
    comps = m.get("components") or {}
    if any(c.get("kind") == "service" and "android.view.InputMethod" in (c.get("actions") or []) and c.get("enabled") != "false"
           for c in comps.values()):
        out.append("keyboard")
    return out


def group(bid):
    return "group." + bid


def app_keys(m, bid):
    if not kinds(m):
        return ""
    return f"<key>LabAppGroup</key><string>{group(bid)}</string>"


# the keys an extension's Info.plist takes over from the app's (platform, SDK, versions)
COPY = ("CFBundleDevelopmentRegion", "CFBundleShortVersionString", "CFBundleVersion", "CFBundleSupportedPlatforms",
        "DTPlatformName", "DTPlatformVersion", "DTSDKName", "DTSDKBuild", "DTCompiler", "DTPlatformBuild", "DTXcode", "DTXcodeBuild",
        "MinimumOSVersion", "UIDeviceFamily", "UIAppFonts", "LabFlatViews", "NSAppTransportSecurity")


def keyboard_plist(app, bid, label):
    p = {k: app[k] for k in COPY if k in app}
    p.update({
        "CFBundleDisplayName": label,
        "CFBundleName": label,
        "CFBundleExecutable": app["CFBundleExecutable"],
        "CFBundleIdentifier": bid + ".keyboard",
        "CFBundleInfoDictionaryVersion": "6.0",
        "CFBundlePackageType": "XPC!",
        "LabAppGroup": group(bid),
        "NSExtension": {
            "NSExtensionPointIdentifier": "com.apple.keyboard-service",
            "NSExtensionPrincipalClass": "LabKeyboard",
            "NSExtensionAttributes": {
                "IsASCIICapable": False,
                "PrefersRightToLeft": False,
                "PrimaryLanguage": "en-US",
                # the app's own settings (theme, layout) live in the app group, which a keyboard reaches only with Full Access
                "RequestsOpenAccess": True,
            },
        },
    })
    return p


def entitlements(bid):
    return {"com.apple.security.application-groups": [group(bid)]}


def add_to_app(app_dir, m, bid):
    """add the extensions to an .app folder; returns their folders"""
    info_path = os.path.join(app_dir, "Info.plist")
    with open(info_path, "rb") as f:
        info = plistlib.load(f)
    exe = info["CFBundleExecutable"]
    label = info.get("CFBundleDisplayName") or info.get("CFBundleName") or exe
    made = []
    for k in kinds(m):
        if k != "keyboard":
            continue
        ext = os.path.join(app_dir, "PlugIns", "Keyboard.appex")
        if os.path.exists(ext):
            shutil.rmtree(ext)
        os.makedirs(ext)
        shutil.copy2(os.path.join(app_dir, exe), os.path.join(ext, exe))
        if os.path.isdir(os.path.join(app_dir, "lib")):   # MobiVM's class path (its resources) sits beside the program
            shutil.copytree(os.path.join(app_dir, "lib"), os.path.join(ext, "lib"))
        for font in info.get("UIAppFonts") or []:
            if os.path.isfile(os.path.join(app_dir, font)):
                shutil.copy2(os.path.join(app_dir, font), os.path.join(ext, font))
        with open(os.path.join(ext, "Info.plist"), "wb") as f:
            plistlib.dump(keyboard_plist(info, bid, label), f)
        made.append(ext)
        size = sum(os.path.getsize(os.path.join(d, x)) for d, _, fs in os.walk(ext) for x in fs)
        print(f"appex: keyboard extension {bid}.keyboard added ({size // 1048576} MB, a copy of the app's program)")
    return made


def inject(res_json, target, bid, ent_path):
    m = manifest(res_json)
    if not kinds(m):
        print("appex: no keyboard, widget or share target in this app")
        return 0
    with open(ent_path, "wb") as f:
        plistlib.dump(entitlements(bid), f)
    if os.path.isdir(target):
        add_to_app(target, m, bid)
        return 0
    # an .ipa: unpack, add, pack again (the program inside is the big part; it is stored compressed as MobiVM did)
    tmp = tempfile.mkdtemp(prefix="appex-")
    try:
        with zipfile.ZipFile(target) as z:
            z.extractall(tmp)
            modes = {i.filename: (i.external_attr >> 16) for i in z.infolist()}
        apps = [d for d in os.listdir(os.path.join(tmp, "Payload")) if d.endswith(".app")]
        if not apps:
            print("appex: no app inside the IPA"); return 1
        app_dir = os.path.join(tmp, "Payload", apps[0])
        for p, mode in modes.items():   # zipfile drops the executable bit on extract
            if mode & 0o111:
                fp = os.path.join(tmp, p)
                if os.path.isfile(fp):
                    os.chmod(fp, 0o755)
        add_to_app(app_dir, m, bid)
        sign = os.environ.get("APPEX_SIGN")   # a script that signs (codesign on a Mac): called with the .app folder
        if sign:
            os.system(f'"{sign}" "{app_dir}" "{ent_path}"')
        out = target + ".new"
        with zipfile.ZipFile(out, "w", zipfile.ZIP_DEFLATED) as z:
            for d, dirs, fs in os.walk(tmp):
                dirs.sort()
                rel = os.path.relpath(d, tmp)
                if rel != ".":
                    zi = zipfile.ZipInfo(rel + "/"); zi.external_attr = (0o40755 << 16) | 0x10; z.writestr(zi, "")
                for x in sorted(fs):
                    fp = os.path.join(d, x); arc = os.path.relpath(fp, tmp)
                    zi = zipfile.ZipInfo.from_file(fp, arc); zi.compress_type = zipfile.ZIP_DEFLATED
                    with open(fp, "rb") as f:
                        z.writestr(zi, f.read())
        os.replace(out, target)
    finally:
        shutil.rmtree(tmp, ignore_errors=True)
    return 0


if __name__ == "__main__":
    cmd = sys.argv[1]
    if cmd == "kinds":
        print(" ".join(kinds(manifest(sys.argv[2]))))
    elif cmd == "plist":
        print(app_keys(manifest(sys.argv[2]), sys.argv[3]))
    elif cmd == "inject":
        sys.exit(inject(sys.argv[2], sys.argv[3], sys.argv[4], sys.argv[5]))
    else:
        sys.exit("usage: appex.py kinds|plist|inject ...")
