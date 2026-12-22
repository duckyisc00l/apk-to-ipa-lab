#!/usr/bin/env python3
"""The app's iPhone extensions, made from its Android components (build.sh, after MobiVM's builds).

  appex.py kinds    RES_JSON                    -> what the app offers: keyboard (an input method service), widgets
  appex.py plistfix RES_JSON INFO_PLIST BID     -> the app's own Info.plist: its app group, and the link its widgets open
  appex.py inject   RES_JSON TARGET BID ENT     -> add the extensions to an .app folder (Simulator) or an .ipa file

An Android keyboard becomes an iPhone keyboard extension (PlugIns/Keyboard.appex). The extension carries a copy of the
app's own program and MobiVM's lib/ folder; lab.droid.ios.Main sees that it runs inside an .appex and starts Apple's
extension main, which makes LabKeyboard (lab.droid.ios.KeyboardVC). The Android files (droid/) stay in the app.

Android home screen widgets become one iPhone widget each (PlugIns/Widgets.appex, WidgetKit, written in Swift here and
built with Xcode's swiftc, so only on a Mac). The app draws its widgets as pictures into the app group
(lab.droid.Widgets); the extension shows them, with links to the places to tap. Frameworks/libLabWidgets.dylib lets the
app ask WidgetKit to show a new picture at once.

ENT is an entitlements file to sign with (the app group), written here; the caller signs where codesign is real.
"""
import json, os, plistlib, re, shutil, subprocess, sys, tempfile, zipfile


def manifest(res_json):
    return json.load(open(res_json, encoding="utf-8")).get("manifest", {})


def kinds(m):
    out = []
    comps = m.get("components") or {}
    if any(c.get("kind") == "service" and "android.view.InputMethod" in (c.get("actions") or []) and c.get("enabled") != "false"
           for c in comps.values()):
        out.append("keyboard")
    if widget_providers(m):
        out.append("widgets")
    if share_targets(m):
        out.append("share")
    return out


def share_targets(m):
    """the app's activities that take ACTION_SEND / SEND_MULTIPLE, with their mime types"""
    out = []
    for l in m.get("links") or []:
        a = l.get("actions") or []
        if "android.intent.action.SEND" in a or "android.intent.action.SEND_MULTIPLE" in a:
            out.append((l.get("activity"), "android.intent.action.SEND_MULTIPLE" in a,
                        [d.get("mimeType") for d in l.get("data") or [] if d.get("mimeType")] or ["*/*"]))
    return out


def activation_rule(m):
    """which shares the iPhone share sheet offers the app for (NSExtensionActivationRule), from its filters' mime types"""
    rule = {}
    for _, many, mimes in share_targets(m):
        n = 20 if many else 1
        for t in mimes:
            top = t.split("/")[0]
            if top in ("text", "*"):
                rule["NSExtensionActivationSupportsText"] = True
                rule["NSExtensionActivationSupportsWebURLWithMaxCount"] = 1
            if top in ("image", "*"):
                rule["NSExtensionActivationSupportsImageWithMaxCount"] = max(n, rule.get("NSExtensionActivationSupportsImageWithMaxCount", 0))
            if top in ("video", "*"):
                rule["NSExtensionActivationSupportsMovieWithMaxCount"] = max(n, rule.get("NSExtensionActivationSupportsMovieWithMaxCount", 0))
            if top in ("application", "audio", "*") or t in ("text/*",):
                rule["NSExtensionActivationSupportsFileWithMaxCount"] = max(n, rule.get("NSExtensionActivationSupportsFileWithMaxCount", 0))
    return rule


def widget_providers(m):
    """the app's widget providers, in the order lab.droid.Widgets numbers them"""
    out = []
    for cls, c in (m.get("components") or {}).items():
        if c.get("kind") == "receiver" and "android.appwidget.action.APPWIDGET_UPDATE" in (c.get("actions") or []) \
                and isinstance((c.get("metaData") or {}).get("android.appwidget.provider"), dict):
            out.append((cls, c.get("label")))
    return out


def key_of(cls):
    return re.sub(r"[^A-Za-z0-9]", "_", cls)


def group(bid):
    return "group." + bid


def plistfix(m, path, bid):
    """the app's Info.plist (before MobiVM's build): the app group, and its own link scheme for widget taps"""
    k = kinds(m)
    if not k:
        return
    with open(path, "rb") as f:
        p = plistlib.load(f)
    p["LabAppGroup"] = group(bid)
    if "widgets" in k:
        p["LabAppScheme"] = bid
        types = p.setdefault("CFBundleURLTypes", [])
        if not any(bid in (t.get("CFBundleURLSchemes") or []) for t in types):
            types.append({"CFBundleURLName": bid + ".widgets", "CFBundleURLSchemes": [bid]})
    with open(path, "wb") as f:
        plistlib.dump(p, f)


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


def resolve(res, s, depth=0):
    if not s or depth > 5:
        return s
    mm = re.match(r"@(?:\+)?string/(.+)", s)
    return resolve(res, res.get("values", {}).get("string", {}).get(mm.group(1), s), depth + 1) if mm else s


def swift_str(s):
    return '"' + str(s).replace("\\", "\\\\").replace('"', '\\"').replace("\n", " ") + '"'


WIDGET_SWIFT = r'''
import WidgetKit
import SwiftUI

// The app's Android widgets, as pictures the app draws into the app group (lab.droid.Widgets, droid-widgets/).
let labInfo = Bundle.main.infoDictionary ?? [:]
let labGroup: String? = (labInfo["ALTAppGroups"] as? [String])?.first ?? (labInfo["LabAppGroup"] as? String)
let labScheme: String = (labInfo["LabAppScheme"] as? String) ?? "lab"
func labFolder() -> URL? {
    guard let g = labGroup, let u = FileManager.default.containerURL(forSecurityApplicationGroupIdentifier: g) else { return nil }
    return u.appendingPathComponent("droid-widgets", isDirectory: true)
}
func labFamily(_ f: WidgetFamily) -> String {
    switch f { case .systemSmall: return "small"; case .systemMedium: return "medium"; default: return "large" }
}
struct LabPlace: Identifiable { let id: Int; let rect: CGRect }
struct LabEntry: TimelineEntry { let date: Date; let image: UIImage?; let places: [LabPlace]; let widgetId: Int; let label: String }

func labLoad(_ key: String, _ label: String, _ c: TimelineProviderContext) -> LabEntry {
    var img: UIImage? = nil; var places: [LabPlace] = []; var wid = 0
    if let dir = labFolder() {
        try? FileManager.default.createDirectory(at: dir, withIntermediateDirectories: true)
        // the size this phone shows the widget at: the app draws at it next time
        let sizesURL = dir.appendingPathComponent("sizes.json")
        var sizes = ((try? JSONSerialization.jsonObject(with: Data(contentsOf: sizesURL))) as? [String: [Double]]) ?? [:]
        let mine = [Double(c.displaySize.width), Double(c.displaySize.height)]
        if mine[0] > 0 && sizes[labFamily(c.family)] != mine {
            sizes[labFamily(c.family)] = mine
            if let d = try? JSONSerialization.data(withJSONObject: sizes) { try? d.write(to: sizesURL, options: .atomic) }
        }
        let base = key + "-" + labFamily(c.family)
        img = UIImage(contentsOfFile: dir.appendingPathComponent(base + ".png").path)
        if let d = try? Data(contentsOf: dir.appendingPathComponent(base + ".json")),
           let j = (try? JSONSerialization.jsonObject(with: d)) as? [String: Any] {
            wid = (j["id"] as? Int) ?? 0
            for p in (j["places"] as? [[String: Any]]) ?? [] {
                if let n = p["n"] as? Int, let x = p["x"] as? Double, let y = p["y"] as? Double, let w = p["w"] as? Double, let h = p["h"] as? Double {
                    places.append(LabPlace(id: n, rect: CGRect(x: x, y: y, width: w, height: h)))
                }
            }
        }
    }
    return LabEntry(date: Date(), image: img, places: places, widgetId: wid, label: label)
}

struct LabInner: View {
    let entry: LabEntry
    let family: WidgetFamily
    func link(_ n: Int) -> URL { URL(string: "\(labScheme)://lab-widget?id=\(entry.widgetId)&n=\(n)")! }
    var body: some View {
        GeometryReader { g in
            ZStack(alignment: .topLeading) {
                if let i = entry.image {
                    Image(uiImage: i).resizable().frame(width: g.size.width, height: g.size.height)
                } else {
                    VStack(spacing: 6) {
                        Text(entry.label).font(.headline)
                        Text("Open the app once to show this widget").font(.caption).multilineTextAlignment(.center)
                    }.padding(8).frame(width: g.size.width, height: g.size.height)
                }
                if family != .systemSmall && entry.widgetId > 0 {
                    ForEach(entry.places) { p in
                        Link(destination: link(p.id)) { Color.clear.contentShape(Rectangle()) }
                            .frame(width: p.rect.width * g.size.width, height: p.rect.height * g.size.height)
                            .position(x: p.rect.midX * g.size.width, y: p.rect.midY * g.size.height)
                    }
                }
            }
        }
        .widgetURL(entry.widgetId > 0 ? link(-1) : URL(string: "\(labScheme)://")!)
    }
}

// iOS 17 puts widgets on a background and insets them: the app's picture fills the widget as on Android
@available(iOSApplicationExtension 17.0, *)
struct LabFill: ViewModifier {
    @Environment(\.widgetContentMargins) var m
    func body(content: Content) -> some View {
        content.padding(EdgeInsets(top: -m.top, leading: -m.leading, bottom: -m.bottom, trailing: -m.trailing))
            .containerBackground(for: .widget) { Color.clear }
    }
}
struct LabView: View {
    let entry: LabEntry
    @Environment(\.widgetFamily) var family
    @ViewBuilder var body: some View {
        if #available(iOSApplicationExtension 17.0, *) { LabInner(entry: entry, family: family).modifier(LabFill()) }
        else { LabInner(entry: entry, family: family) }
    }
}
'''

WIDGET_ONE = r'''
struct LabProvider%(i)d: TimelineProvider {
    func placeholder(in c: Context) -> LabEntry { labLoad(%(key)s, %(label)s, c) }
    func getSnapshot(in c: Context, completion: @escaping (LabEntry) -> ()) { completion(labLoad(%(key)s, %(label)s, c)) }
    func getTimeline(in c: Context, completion: @escaping (Timeline<LabEntry>) -> ()) {
        completion(Timeline(entries: [labLoad(%(key)s, %(label)s, c)], policy: .after(Date().addingTimeInterval(15 * 60))))
    }
}
struct LabWidget%(i)d: Widget {
    var body: some WidgetConfiguration {
        StaticConfiguration(kind: %(key)s, provider: LabProvider%(i)d()) { e in LabView(entry: e) }
            .configurationDisplayName(%(label)s)
            .description(%(desc)s)
            .supportedFamilies([.systemSmall, .systemMedium, .systemLarge])
    }
}
'''

RELOAD_SWIFT = r'''
import WidgetKit
// lab.droid.ios.IosWidgets calls this when the app has drawn a widget afresh
@_cdecl("lab_widgets_reload")
public func labWidgetsReload() {
    if #available(iOS 14.0, *) { WidgetCenter.shared.reloadAllTimelines() }
}
'''


EXT_SWIFT = r'''
import UIKit
// The view controllers iOS makes for the app's keyboard and share sheet entry (NSExtensionPrincipalClass). They are
// ordinary UIKit classes, so UIKit sets them up as it expects; each event goes on to the app's Java side
// (lab.droid.ios.Ext.hook), after UIKit's own handling.
public typealias LabHook = @convention(c) (Int32, UnsafeMutableRawPointer?) -> Void
var labHook: LabHook? = nil
@_cdecl("lab_ext_set_hook") public func labExtSetHook(_ h: LabHook?) { labHook = h }
func labCall(_ e: Int32, _ o: AnyObject) { labHook?(e, Unmanaged.passUnretained(o).toOpaque()) }

@objc(LabKeyboard) class LabKeyboard: UIInputViewController {
    override func viewDidLoad() { super.viewDidLoad(); labCall(0, self) }
    override func viewDidLayoutSubviews() { super.viewDidLayoutSubviews(); labCall(1, self) }
    override func viewWillAppear(_ a: Bool) { super.viewWillAppear(a); labCall(2, self) }
    override func viewDidDisappear(_ a: Bool) { super.viewDidDisappear(a); labCall(3, self) }
    override func textDidChange(_ t: UITextInput?) { super.textDidChange(t); labCall(4, self) }
    override func selectionDidChange(_ t: UITextInput?) { super.selectionDidChange(t); labCall(5, self) }
    override func didReceiveMemoryWarning() { super.didReceiveMemoryWarning(); labCall(6, self) }
}
@objc(LabShare) class LabShare: UIViewController {
    override func viewDidLoad() { super.viewDidLoad(); labCall(0, self) }
    override func viewDidLayoutSubviews() { super.viewDidLayoutSubviews(); labCall(1, self) }
    override func viewWillAppear(_ a: Bool) { super.viewWillAppear(a); labCall(2, self) }
    override func viewDidDisappear(_ a: Bool) { super.viewDidDisappear(a); labCall(3, self) }
    override func didReceiveMemoryWarning() { super.didReceiveMemoryWarning(); labCall(6, self) }
}
'''


def ext_dylib(sim, out):
    """libLabExt.dylib, the Swift view controllers of the keyboard and share extensions"""
    tmp = tempfile.mkdtemp(prefix="labext-")
    try:
        src = os.path.join(tmp, "ext.swift"); open(src, "w").write(EXT_SWIFT)
        return swiftc(sim, "-emit-library", "-application-extension", "-module-name", "LabExt", "-Xlinker", "-install_name",
                      "-Xlinker", "@rpath/libLabExt.dylib", "-o", out, src)
    finally:
        shutil.rmtree(tmp, ignore_errors=True)


def widget_source(res, m, app_label):
    parts = [WIDGET_SWIFT]
    names = []
    for i, (cls, lab) in enumerate(widget_providers(m)):
        label = resolve(res, lab) or app_label
        if label.startswith("@"):
            label = app_label
        parts.append(WIDGET_ONE % {"i": i, "key": swift_str(key_of(cls)), "label": swift_str(label),
                                    "desc": swift_str(f"{app_label}: {label}" if label != app_label else app_label)})
        names.append(f"LabWidget{i}()")
    body = "\n        ".join(names)
    parts.append("@main\nstruct LabWidgets: WidgetBundle {\n    @WidgetBundleBuilder\n    var body: some Widget {\n        " + body + "\n    }\n}\n")
    return "".join(parts)


def swiftc(sim, *args, ent=None):
    sdk = "iphonesimulator" if sim else "iphoneos"
    if sim:
        arch = "arm64" if os.uname().machine == "arm64" else "x86_64"
        target = f"{arch}-apple-ios14.0-simulator"
    else:
        target = "arm64-apple-ios14.0"
    cmd = ["xcrun", "-sdk", sdk, "swiftc", "-target", target, "-O", *args]
    if sim and ent:   # the Simulator reads entitlements (the app group) from the program itself, not from its signature
        cmd += ["-Xlinker", "-sectcreate", "-Xlinker", "__TEXT", "-Xlinker", "__entitlements", "-Xlinker", ent]
    r = subprocess.run(cmd, capture_output=True, text=True)
    if r.returncode != 0:
        print("appex: swiftc failed: " + (r.stderr or r.stdout)[-1500:])
    return r.returncode == 0


def share_plist(app, bid, label, rule):
    p = {k: app[k] for k in COPY if k in app}
    p.update({
        "CFBundleDisplayName": label, "CFBundleName": label, "CFBundleExecutable": app["CFBundleExecutable"],
        "CFBundleIdentifier": bid + ".share", "CFBundleInfoDictionaryVersion": "6.0", "CFBundlePackageType": "XPC!",
        "LabAppGroup": group(bid),
        "NSExtension": {
            "NSExtensionPointIdentifier": "com.apple.share-services",
            "NSExtensionPrincipalClass": "LabShare",
            "NSExtensionAttributes": {"NSExtensionActivationRule": rule or {"NSExtensionActivationSupportsText": True}},
        },
    })
    return p


def entitlements(bid):
    return {"com.apple.security.application-groups": [group(bid)]}


def add_to_app(app_dir, m, bid, res=None, sim=False):
    """add the extensions to an .app folder; returns their folders"""
    info_path = os.path.join(app_dir, "Info.plist")
    with open(info_path, "rb") as f:
        info = plistlib.load(f)
    exe = info["CFBundleExecutable"]
    label = info.get("CFBundleDisplayName") or info.get("CFBundleName") or exe
    made = []
    for k in kinds(m):
        if k == "widgets":
            made += add_widgets(app_dir, info, m, bid, res or {}, label, sim)
        if k in ("keyboard", "share") and not shutil.which("xcrun"):
            print(f"appex: the {k} extension needs Xcode's Swift compiler (a Mac): this build has none, so it stays inside the app")
            continue
        if k == "keyboard":
            e = java_appex(app_dir, info, "Keyboard", keyboard_plist(info, bid, label), sim)
            if e:
                made.append(e); print(f"appex: keyboard extension {bid}.keyboard added ({mb(e)} MB, a copy of the app's program)")
        if k == "share":
            sl = label
            for act, _, _ in share_targets(m):
                c = (m.get("components") or {}).get(act) or {}
                v = resolve(res or {}, c.get("label"))
                if v and not v.startswith("@"):
                    sl = v; break
            e = java_appex(app_dir, info, "Share", share_plist(info, bid, sl, activation_rule(m)), sim)
            if e:
                made.append(e); print(f"appex: share sheet entry {bid}.share \"{sl}\" added ({mb(e)} MB, a copy of the app's program)")
    return made


def mb(d):
    return sum(os.path.getsize(os.path.join(a, x)) for a, _, fs in os.walk(d) for x in fs) // 1048576


def java_appex(app_dir, info, name, plist, sim):
    """an extension that runs the app's own program (lab.droid.ios.Ext starts it as the extension)"""
    exe = info["CFBundleExecutable"]
    ext = os.path.join(app_dir, "PlugIns", name + ".appex")
    if os.path.exists(ext):
        shutil.rmtree(ext)
    os.makedirs(ext)
    if not ext_dylib(sim, os.path.join(ext, "libLabExt.dylib")):
        shutil.rmtree(ext, ignore_errors=True)
        return None
    shutil.copy2(os.path.join(app_dir, exe), os.path.join(ext, exe))
    if os.path.isdir(os.path.join(app_dir, "lib")):   # MobiVM's class path (its resources) sits beside the program
        shutil.copytree(os.path.join(app_dir, "lib"), os.path.join(ext, "lib"))
    for font in info.get("UIAppFonts") or []:
        if os.path.isfile(os.path.join(app_dir, font)):
            shutil.copy2(os.path.join(app_dir, font), os.path.join(ext, font))
    with open(os.path.join(ext, "Info.plist"), "wb") as f:
        plistlib.dump(plist, f)
    return ext


def add_widgets(app_dir, info, m, bid, res, label, sim):
    if not shutil.which("xcrun"):
        print("appex: widgets need Xcode's Swift compiler (a Mac): this build has none, so the app's widgets stay inside the app")
        return []
    tmp = tempfile.mkdtemp(prefix="widgets-")
    try:
        src = os.path.join(tmp, "widgets.swift")
        open(src, "w").write(widget_source(res, m, label))
        ext = os.path.join(app_dir, "PlugIns", "Widgets.appex")
        if os.path.exists(ext):
            shutil.rmtree(ext)
        os.makedirs(ext)
        ent = os.path.join(tmp, "ent.plist")
        with open(ent, "wb") as f:
            plistlib.dump(entitlements(bid), f)
        if not swiftc(sim, "-parse-as-library", "-application-extension", "-module-name", "LabWidgets", "-o", os.path.join(ext, "LabWidgets"), src, ent=ent):
            shutil.rmtree(ext, ignore_errors=True); return []
        p = {k: info[k] for k in COPY if k in info and k != "UIAppFonts"}
        p.update({"CFBundleDisplayName": label, "CFBundleName": label, "CFBundleExecutable": "LabWidgets",
                  "CFBundleIdentifier": bid + ".widgets", "CFBundleInfoDictionaryVersion": "6.0", "CFBundlePackageType": "XPC!",
                  "LabAppGroup": group(bid), "LabAppScheme": bid,
                  "NSExtension": {"NSExtensionPointIdentifier": "com.apple.widgetkit-extension"}})
        with open(os.path.join(ext, "Info.plist"), "wb") as f:
            plistlib.dump(p, f)
        # the app's way to tell WidgetKit at once that a picture is new
        fw = os.path.join(app_dir, "Frameworks"); os.makedirs(fw, exist_ok=True)
        rsrc = os.path.join(tmp, "reload.swift"); open(rsrc, "w").write(RELOAD_SWIFT)
        if not swiftc(sim, "-emit-library", "-module-name", "LabWidgetsReload", "-Xlinker", "-install_name", "-Xlinker", "@rpath/libLabWidgets.dylib",
                      "-o", os.path.join(fw, "libLabWidgets.dylib"), rsrc):
            print("appex: the reload library didn't build; iPhone widgets then refresh every 15 minutes")
        n = len(widget_providers(m))
        print(f"appex: widget extension {bid}.widgets added ({n} widget{'s' if n != 1 else ''}, small, medium and large)")
        return [ext]
    finally:
        shutil.rmtree(tmp, ignore_errors=True)


def inject(res_json, target, bid, ent_path):
    res = json.load(open(res_json, encoding="utf-8"))
    m = res.get("manifest", {})
    if not kinds(m):
        print("appex: no keyboard, widget or share target in this app")
        return 0
    with open(ent_path, "wb") as f:
        plistlib.dump(entitlements(bid), f)
    if os.path.isdir(target):
        add_to_app(target, m, bid, res, sim=True)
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
        add_to_app(app_dir, m, bid, res, sim=False)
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
    elif cmd == "plistfix":
        plistfix(manifest(sys.argv[2]), sys.argv[3], sys.argv[4])
    elif cmd == "inject":
        sys.exit(inject(sys.argv[2], sys.argv[3], sys.argv[4], sys.argv[5]))
    else:
        sys.exit("usage: appex.py kinds|plistfix|inject ...")
