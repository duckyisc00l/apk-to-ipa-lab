#!/bin/bash
# Android-lite route: run a native Android app (Java/Kotlin, Android views) on iPhone with its own code, no rewrite.
#   ci/droid/build.sh <apk> <name> <out dir> [prep|headless|ios|all] [steps file]
# prep     (any OS)  apktool decode -> res.json bundle (res.py); classes.dex -> app.jar (dex2jar); JDK compat rewrite;
#                    coverage report (which Android features the app uses that the runtime lacks)
# headless (Linux)   run it on the lab's headless Android-lite backend: screenshots, a tap script, crash log
# ios      (Mac)     runtime + UIKit backend + app.jar compiled ahead of time by MobiVM: Simulator app + unsigned IPA
# all      prep + headless + ios. Each stage reuses <out>/work from the stage before (CI passes it between jobs).
# Writes <out>/droid.md (summary), coverage.md, headless/ (screenshots, headless.md), sim-app/<Name>.app, ipa/<Name>.ipa
set -euo pipefail
APK="$1"; NAME="$2"; OUT="$3"; MODE="${4:-all}"; STEPS="${5:-}"
HERE="$(cd "$(dirname "$0")" && pwd)"; ROOT="$(cd "$HERE/../.." && pwd)"
mkdir -p "$OUT"; OUT="$(cd "$OUT" && pwd)"; W="$OUT/work"; MD="$OUT/droid.md"; mkdir -p "$W"
[ -n "$APK" ] && APK="$(cd "$(dirname "$APK")" && pwd)/$(basename "$APK")"
RVM_VERSION="${RVM_VERSION:-2.3.24}"; MAVEN=https://repo1.maven.org/maven2
# Maven Central rate-limits busy CI (HTTP 429): every Maven download falls back to Google's mirror of it
MIRROR=https://maven-central.storage-download.googleapis.com/maven2
mvn_get() {   # mvn_get <path under maven2> [curl -o file]: stdout or the file
  local p="$1"; shift
  curl -sSfL --retry 3 --retry-delay 5 --retry-all-errors "$@" "$MAVEN/$p" || { echo "maven: Central refused $p, using the mirror" >&2; curl -sSfL --retry 5 --retry-delay 10 --retry-all-errors "$@" "$MIRROR/$p"; }
}
say() { echo "$*" | tee -a "$MD"; }
jc() { javac -nowarn -encoding UTF-8 "$@" 2>&1 | grep -vE "^Picked up|^Note:|warning" || true; }

robovm() {   # MobiVM compiler + runtime jars (cached in /tmp)
  RVM=/tmp/rvm/robovm-$RVM_VERSION
  [ -d "$RVM" ] || { mkdir -p /tmp/rvm; mvn_get "com/mobidevelop/robovm/robovm-dist/$RVM_VERSION/robovm-dist-$RVM_VERSION.tar.gz" | tar xz -C /tmp/rvm; }
  RL="$RVM/lib"
}
sqlitejdbc() {   # SQLite for the Linux test bench (on iPhone the app uses the system's libsqlite3)
  SQLJ=/tmp/sqlite-jdbc-3.47.1.0.jar; SLF=/tmp/slf4j-api-2.0.16.jar
  [ -f $SQLJ ] || mvn_get "org/xerial/sqlite-jdbc/3.47.1.0/sqlite-jdbc-3.47.1.0.jar" -o $SQLJ
  [ -f $SLF ] || mvn_get "org/slf4j/slf4j-api/2.0.16/slf4j-api-2.0.16.jar" -o $SLF
}
asm() { ASM=/tmp/asm-9.7.jar; [ -f $ASM ] || mvn_get "org/ow2/asm/asm/9.7/asm-9.7.jar" -o $ASM; }
asmx() {   # ASM's tree, analysis and text modules, for the bytecode check
  asm; ASMX="$ASM"; local m
  for m in asm-tree asm-analysis asm-util; do [ -f /tmp/$m-9.7.jar ] || mvn_get "org/ow2/asm/$m/9.7/$m-9.7.jar" -o /tmp/$m-9.7.jar; ASMX="$ASMX:/tmp/$m-9.7.jar"; done
}
android_jar() {   # the newest android.jar of the machine's Android SDK; else API 34's from Sable/android-platforms
  local j; j=$(ls -d "${ANDROID_HOME:-${ANDROID_SDK_ROOT:-$HOME/Library/Android/sdk}}"/platforms/android-*/android.jar 2>/dev/null | sort -V | tail -1 || true)
  if [ -z "$j" ]; then j=/tmp/android-34.jar; [ -f $j ] || curl -sSfL --retry 3 -o $j https://raw.githubusercontent.com/Sable/android-platforms/master/android-34/android.jar || j=""; fi
  echo "$j"
}
tools() {   # the lab's bytecode tools (ASM): coverage, auto-stubs, constructor fix
  asm; mkdir -p "$W/tools"
  { [ -f "$W/tools/AutoStub.class" ] && [ "$W/tools/AutoStub.class" -nt "$HERE/AutoStub.java" ] && [ "$W/tools/AutoStub.class" -nt "$HERE/Coverage.java" ] && [ "$W/tools/AutoStub.class" -nt "$HERE/CtorFix.java" ]; } || jc -cp "$ASM" -d "$W/tools" "$HERE/Coverage.java" "$HERE/AutoStub.java" "$HERE/CtorFix.java"
}
autostub() {   # give a compiled runtime every Android member the app reaches (stand-ins that log "droid-missing")
  local AJ; AJ=$(android_jar); robovm; tools
  [ -n "$AJ" ] || { say "autostub: no android.jar, skipped"; return 0; }
  java -cp "$ASM:$W/tools" AutoStub "$1" "$W/app.jar" "$AJ" "$RL/robovm-rt.jar" "$OUT/autostub.md" 2>&1 | grep -v "^Picked up" | tee -a "$MD"
}

prep() {
  : > "$MD"; say "# Android-lite: $NAME"; say ""
  # 1. resources and manifest, back to source XML (apktool), then the runtime's bundle
  AT=/tmp/apktool.jar
  [ -f $AT ] || gh release download -R iBotPeaches/Apktool -p 'apktool_*.jar' -O $AT --clobber
  rm -rf "$W/dec"; java -jar $AT d -s -f -o "$W/dec" "$APK" 2>&1 | grep -v "^Picked up" | tail -3
  AJ=$(android_jar); say "android.jar: ${AJ:-none}"
  python3 "$HERE/res.py" "$W/dec" "$W/bundle" ${AJ:+--android-jar "$AJ"} | tee "$W/res.json.txt" | head -12
  mkdir -p "$W/bundle/fonts"; cp "$HERE/runtime/fonts/"*.ttf "$W/bundle/fonts/"
  # apps with native code often read their own APK as a zip (SDL, game engines: assets by path inside it), so keep a
  # copy as droid/base.apk, without its libraries and Java (both are already in the app another way)
  if ls "$W/dec/lib/arm64-v8a/"*.so > /dev/null 2>&1; then
    python3 - "$APK" "$W/bundle/base.apk" <<'PYAPK' && say "own APK kept for native code: $(du -h "$W/bundle/base.apk" | cut -f1)"
import sys, zipfile
src, dst = sys.argv[1:3]
with zipfile.ZipFile(src) as a, zipfile.ZipFile(dst, "w") as b:
    for i in a.infolist():
        if i.filename.startswith(("lib/", "META-INF/")) or (i.filename.endswith(".dex") and "/" not in i.filename): continue
        b.writestr(i, a.read(i), compress_type=i.compress_type)
PYAPK
  fi
  # 2. the app's own Java, back from classes*.dex
  D2J_PATCH="$HERE/d2j/NewTransformer.java" "$ROOT/ci/libgdx/dex2jar.sh" "$W/dec" "$W/app-d2j.jar" | tee -a "$MD"
  # libGDX inside an ordinary Android app (a game board, effects): on iPhone its native code comes from libGDX's own
  # iOS libraries, linked in at the same version (ios stage); the note says which
  rm -f "$W/gdx.txt"
  GLIBS=$(find "$W/dec/lib" -name 'libgdx*.so' -exec basename {} \; 2>/dev/null | sort -u | tr '\n' ' ' || true)   # no lib/ folder is the usual case
  if [ -n "$GLIBS" ]; then
    python3 "$ROOT/ci/libgdx/split.py" report "$W/app-d2j.jar" "$W/gdx-split.md" > /dev/null 2>&1 || true
    GV=$(sed -n 's/.*com.badlogic.gdx.Version): //p' "$W/gdx-split.md" 2>/dev/null | head -1 || true)
    case "$GV" in [0-9]*) ;; *) GV=1.12.1;; esac
    echo "$GV $GLIBS" > "$W/gdx.txt"; say "libGDX natives: $GLIBS(iOS libraries $GV linked in the iPhone build)"
  fi
  # constructors R8 removed (subclass ctors that only called super): put back
  tools; java -cp "$ASM:$W/tools" CtorFix "$W/app-d2j.jar" "$W/app-raw.jar" 2>&1 | grep -v "^Picked up" | tee -a "$MD"
  jc -cp "$ASM" -d "$W/tools" "$HERE/AnnTry.java" && java -cp "$ASM:$W/tools" AnnTry "$W/app-raw.jar" "$W/app-ann.jar" 2>&1 | grep -v "^Picked up" | tee -a "$MD" && mv "$W/app-ann.jar" "$W/app-raw.jar"   # TEST ONLY
  # 3. drop classes the runtime itself provides (some apps bundle copies of framework classes)
  robovm; asm
  rm -rf "$W/rt-plain"; mkdir -p "$W/rt-plain"
  jc -source 8 -target 8 -bootclasspath "$RL/robovm-rt.jar" -d "$W/rt-plain" $(find "$HERE/runtime/src" -name '*.java')
  python3 - "$W/app-raw.jar" "$W/rt-plain" "$W/app-own.jar" <<'PY' | tee -a "$MD"
import sys, os, zipfile
src, rt, out = sys.argv[1:4]
have = set()
for d, _, fs in os.walk(rt):
    for f in fs:
        if f.endswith(".class"): have.add(os.path.relpath(os.path.join(d, f), rt))
zi = zipfile.ZipFile(src); zo = zipfile.ZipFile(out, "w", zipfile.ZIP_DEFLATED); dropped = 0; kept = 0
for n in zi.namelist():
    if n in have:
        dropped += 1; continue
    zo.writestr(n, zi.read(n)); kept += n.endswith(".class")
zo.close(); print(f"app classes: {kept} (dropped {dropped} that the runtime provides)")
PY
  # 4. Java library methods MobiVM's runtime lacks: point them at lab.Compat stand-ins (shared with the libGDX route)
  mkdir -p "$W/compat"; jc --release 8 -d "$W/compat" $(find "$ROOT/ci/libgdx/compat/lab" -name "*.java")
  jc -cp "$ASM:$W/compat" -d "$W/compat" "$ROOT/ci/libgdx/compat/Rewrite.java"
  java -cp "$ASM:$W/compat" Rewrite "$RL/robovm-rt.jar" "$W/app-own.jar" "$OUT/compat.md" "$W/jdkrefs.txt" "$W/app.jar" 2>&1 | grep -v "^Picked up" | tail -3 | tee -a "$MD"
  (cd "$W/compat" && zip -qr "$W/app.jar" lab)
  # 4b. the APK's Java resources (files beside classes.dex: SQL migrations, META-INF/services for ServiceLoader such as
  #     kotlinx.coroutines' Main dispatcher, properties files): getResourceAsStream and ServiceLoader read them from app.jar
  python3 - "$APK" "$W/app.jar" <<'PY2' | tee -a "$MD"
import re, sys, zipfile
apk, jar = sys.argv[1:3]
skip = re.compile(r"^(classes\d*\.dex|AndroidManifest\.xml|resources\.arsc|res/|assets/|lib/|r/|META-INF/[^/]+\.(SF|RSA|DSA|EC|MF)$|META-INF/com/android/|stamp-cert-sha256$)")
have = set(zipfile.ZipFile(jar).namelist()); n = 0
with zipfile.ZipFile(apk) as z, zipfile.ZipFile(jar, "a", zipfile.ZIP_DEFLATED) as o:
    for e in z.infolist():
        if e.is_dir() or skip.match(e.filename) or e.filename in have: continue
        o.writestr(e.filename, z.read(e.filename)); n += 1
print(f"java resources: {n} files from the APK added to app.jar")
PY2
  # 5. coverage: which Android features the app uses that the runtime lacks
  java -cp "$ASM:$W/tools" Coverage "$W/rt-plain" "$W/app.jar" "$OUT/coverage.md" "${AJ:-none}" "$RL/robovm-rt.jar" 2>&1 | grep -v "^Picked up" | tee -a "$MD"
  sed -n '3,25p' "$OUT/coverage.md" >> "$MD"
  # 6. bytecode check: methods the JVM's reference map (garbage collection) would reject; the bench runs unverified
  asmx; { [ -f "$W/tools/Verify.class" ] && [ "$W/tools/Verify.class" -nt "$HERE/Verify.java" ]; } || jc -cp "$ASMX" -d "$W/tools" "$HERE/Verify.java"
  java -cp "$ASMX:$W/tools" Verify "$W/app.jar" "$OUT/verify.md" 2>&1 | grep -v "^Picked up" | tee -a "$MD" || true
}

headless() {
  sqlitejdbc
  rm -rf "$W/rt-headless"; mkdir -p "$W/rt-headless"
  jc -source 8 -target 8 -d "$W/rt-headless" $(find "$HERE/runtime/src" "$HERE/runtime/headless" "$HERE/runtime/jdkstubs" -name '*.java')
  autostub "$W/rt-headless"
  # Android's org.json is part of the platform; the iPhone build gets it from robovm-rt, the Linux bench needs a copy
  robovm; (cd "$W/rt-headless" && unzip -qo "$RL/robovm-rt.jar" 'org/json/*' 2>/dev/null) || true
  S="$STEPS"; if [ -z "$S" ]; then S="$W/steps-default.txt"; printf 'wait 3000\nshot 01-launch\ndump 01-launch\nwait 3000\nshot 02-later\n' > "$S"; fi
  set +e
  GCP=""   # libGDX's desktop native libraries for the bench (libGDX unpacks them from the class path)
  if [ -f "$W/gdx.txt" ]; then
    read -r GV GLIBS < "$W/gdx.txt"; mkdir -p "$W/gdx"
    for lib in $GLIBS; do
      case "$lib" in libgdx.so) a=gdx-platform;; libgdx-*.so) e=${lib#libgdx-}; a=gdx-${e%.so}-platform;; *) continue;; esac
      j="$W/gdx/$a-$GV-natives-desktop.jar"
      [ -f "$j" ] || mvn_get "com/badlogicgames/gdx/$a/$GV/$a-$GV-natives-desktop.jar" -o "$j" || { rm -f "$j"; continue; }
      GCP="$GCP:$j"
    done
  fi
  rm -f "$OUT/threads-stuck.txt"
  # On a hang the JVM gets SIGQUIT at 290 s (it prints every thread's stack into the console log), then SIGKILL 10 s later.
  timeout -s QUIT -k 10 290 java -Xmx2g -Xlog:gc:file="$OUT/jvm.log":uptime -XX:+UnlockDiagnosticVMOptions -XX:+SafepointTimeout -XX:SafepointTimeoutDelay=20000 -XX:+AbortVMOnSafepointTimeout -XX:ErrorFile="$OUT/hs_err_pid%p.log" -XX:-BytecodeVerificationRemote -XX:-BytecodeVerificationLocal -Djava.awt.headless=true -Dlab.fonts="$HERE/runtime/fonts" -cp "$W/rt-headless:$W/app.jar:$SQLJ:$SLF$GCP" \
    lab.droid.headless.Main "$W/bundle" "$OUT/headless" "$S" > "$OUT/headless-console.log" 2>&1
  rc=$?; set -e
  say ""; say "## Linux test run (headless Android-lite)"; say "exit $rc"
  if [ "$rc" = 124 ] || [ "$rc" = 137 ]; then say "timed out: the main thread's stack at 150 s"; awk '/^"main"/{f=1} f&&/^$/{exit} f' "$OUT/threads-stuck.txt" 2>/dev/null | head -50 | tee -a "$MD" || true; tail -5 "$OUT/jvm.log" 2>/dev/null | tee -a "$MD" || true; fi
  head -60 "$OUT/headless/headless.md" 2>/dev/null >> "$MD" || tail -40 "$OUT/headless-console.log" | tee -a "$MD"
  grep -h "droid-missing\|droid-crash" "$OUT/headless-console.log" | sort | uniq -c | sort -rn | head -40 | tee -a "$MD" || true
}

ios() {
  robovm
  B="$W/ios"; rm -rf "$B"; mkdir -p "$B/classes" "$B/res"
  jc -source 8 -target 8 -bootclasspath "$RL/robovm-rt.jar" -cp "$RL/robovm-objc.jar:$RL/robovm-cocoatouch.jar" -d "$B/classes" \
     $(find "$HERE/runtime/src" "$HERE/runtime/ios" -name '*.java')
  [ -f "$B/classes/lab/droid/ios/Main.class" ] || { say "runtime didn't compile"; exit 1; }
  autostub "$B/classes"
  # app files: the bundle (res.json, images, assets) under droid/, Roboto at the top (UIAppFonts)
  mkdir -p "$B/res/droid"; cp -R "$W/bundle/." "$B/res/droid/"; cp "$HERE/runtime/fonts/"*.ttf "$B/res/"
  cp "$W/jdkrefs.txt" "$B/res/droid/lab-jdkrefs.txt" 2>/dev/null || true
  python3 "$HERE/appinfo.py" "$W/bundle/res.json" > "$W/appinfo.txt"
  IFS=$'\t' read -r LABEL VNAME VCODE ORIENT ICON USES < "$W/appinfo.txt"
  # iOS stops an app that opens the camera or microphone without saying why in Info.plist
  PRIV=""
  case ",$USES," in *,camera,*) PRIV="$PRIV<key>NSCameraUsageDescription</key><string>$LABEL uses the camera.</string>";; esac
  case ",$USES," in *,mic,*) PRIV="$PRIV<key>NSMicrophoneUsageDescription</key><string>$LABEL records sound.</string>";; esac
  say "app: $LABEL $VNAME ($VCODE), orientation $ORIENT"
  # home screen icon: every iPhone and iPad size, plus an asset catalog (Assets.car) where Xcode's actool is here.
  # iOS icons can't be see-through, so the picture is flattened on white (res.py already did for lab-appicon.png).
  ICONS=""
  if [ "$ICON" != "-" ] && [ -f "$W/bundle/$ICON" ]; then
    rm -rf "$W/icon"; mkdir -p "$W/icon/Assets.xcassets/AppIcon.appiconset"
    if python3 - "$W/bundle/$ICON" "$B/res" "$W/icon/Assets.xcassets" <<'PY'
import json, sys
from PIL import Image
src, res, cat = sys.argv[1:4]
im = Image.open(src).convert("RGBA"); bg = Image.new("RGBA", im.size, "white"); bg.alpha_composite(im); im = bg.convert("RGB")
def png(px, path): im.resize((px, px), Image.LANCZOS).save(path)
# loose files (what older iOS and some installers read), named the way Xcode names them
for base, pt, scales in (("AppIcon60x60", 60, (2, 3)), ("AppIcon76x76", 76, (1, 2)), ("AppIcon83.5x83.5", 83.5, (2,))):
    for s in scales: png(round(pt * s), f"{res}/{base}{'' if s == 1 else f'@{s}x'}.png")
# the asset catalog, every slot filled
slots = [("iphone", 20, (2, 3)), ("iphone", 29, (2, 3)), ("iphone", 40, (2, 3)), ("iphone", 60, (2, 3)),
         ("ipad", 20, (1, 2)), ("ipad", 29, (1, 2)), ("ipad", 40, (1, 2)), ("ipad", 76, (1, 2)), ("ipad", 83.5, (2,)), ("ios-marketing", 1024, (1,))]
images = []
for idiom, pt, scales in slots:
    for s in scales:
        f = f"icon-{idiom}-{pt}@{s}x.png"; png(round(pt * s), f"{cat}/AppIcon.appiconset/{f}")
        images.append({"idiom": idiom, "size": f"{pt:g}x{pt:g}", "scale": f"{s}x", "filename": f})
json.dump({"images": images, "info": {"version": 1, "author": "xcode"}}, open(f"{cat}/AppIcon.appiconset/Contents.json", "w"))
json.dump({"info": {"version": 1, "author": "xcode"}}, open(f"{cat}/Contents.json", "w"))
PY
    then
      NAMEKEY=""
      if command -v xcrun > /dev/null && xcrun --find actool > /dev/null 2>&1 && \
         xcrun actool "$W/icon/Assets.xcassets" --compile "$B/res" --platform iphoneos --minimum-deployment-target 14.0 \
           --app-icon AppIcon --output-partial-info-plist "$W/icon/partial.plist" --target-device iphone --target-device ipad \
           --output-format human-readable-text > "$W/icon/actool.log" 2>&1 && [ -f "$B/res/Assets.car" ]; then
        NAMEKEY='<key>CFBundleIconName</key><string>AppIcon</string>'; say "icon: $ICON, with an asset catalog"
      else
        say "icon: $ICON (loose files; no asset catalog: $(tail -2 "$W/icon/actool.log" 2>/dev/null | tr '\n' ' '))"
      fi
      ICONS="<key>CFBundleIcons</key><dict><key>CFBundlePrimaryIcon</key><dict><key>CFBundleIconFiles</key><array><string>AppIcon60x60</string></array>$NAMEKEY</dict></dict>"
      ICONS="$ICONS<key>CFBundleIcons~ipad</key><dict><key>CFBundlePrimaryIcon</key><dict><key>CFBundleIconFiles</key><array><string>AppIcon60x60</string><string>AppIcon76x76</string><string>AppIcon83.5x83.5</string></array>$NAMEKEY</dict></dict>"
    fi
  else
    say "icon: none (the app has no launcher icon this could draw)"
  fi
  case "$ORIENT" in
    portrait) OR='<string>UIInterfaceOrientationPortrait</string>';;
    landscape) OR='<string>UIInterfaceOrientationLandscapeLeft</string><string>UIInterfaceOrientationLandscapeRight</string>';;
    *) OR='<string>UIInterfaceOrientationPortrait</string><string>UIInterfaceOrientationLandscapeLeft</string><string>UIInterfaceOrientationLandscapeRight</string>';;
  esac
  cat > "$B/Info.plist.xml" <<X
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
<key>CFBundleDevelopmentRegion</key><string>en</string>
<key>CFBundleDisplayName</key><string>$LABEL</string>
<key>CFBundleExecutable</key><string>\${app.executable}</string>
<key>CFBundleIdentifier</key><string>\${app.id}</string>
<key>CFBundleInfoDictionaryVersion</key><string>6.0</string>
<key>CFBundleName</key><string>$LABEL</string>
<key>CFBundlePackageType</key><string>APPL</string>
<key>CFBundleShortVersionString</key><string>$VNAME</string>
<key>CFBundleVersion</key><string>$VCODE</string>
<key>LSRequiresIPhoneOS</key><true/>
<key>MinimumOSVersion</key><string>14.0</string>
<key>UIDeviceFamily</key><array><integer>1</integer><integer>2</integer></array>
<key>UIRequiredDeviceCapabilities</key><array><string>arm64</string></array>
<key>UISupportedInterfaceOrientations</key><array>$OR</array>
<key>UISupportedInterfaceOrientations~ipad</key><array>$OR</array>
<key>UILaunchScreen</key><dict/>
<key>CADisableMinimumFrameDurationOnPhone</key><true/>
<key>UIViewControllerBasedStatusBarAppearance</key><true/>
<key>UIAppFonts</key><array><string>Roboto-Regular.ttf</string><string>Roboto-Medium.ttf</string><string>Roboto-Bold.ttf</string></array>
<key>NSAppTransportSecurity</key><dict><key>NSAllowsArbitraryLoads</key><true/></dict>
<key>ITSAppUsesNonExemptEncryption</key><false/>
$ICONS
$PRIV
</dict></plist>
X
  # everything the app might create by name (activities, views in layouts, reflection) must survive the tree shaker
  PKGS=$(python3 - "$W/app.jar" <<'P'
import sys, zipfile
s = set()
for n in zipfile.ZipFile(sys.argv[1]).namelist():
    if n.endswith(".class") and "/" in n:
        p = n.split("/"); s.add(".".join(p[:min(2, len(p) - 1)]))
print("".join(f"<pattern>{p}.**</pattern>" for p in sorted(s)))
P
)
  # the app's own native code (lib/arm64-v8a/*.so): translated by ci/natives/lx and linked in, for the iPhone build
  # and, on an Apple-silicon Mac, the Simulator build. lab.natives.Lx runs their JNI_OnLoad before the app starts.
  LXLIBS=""; SIMARCH=x86_64-simulator; SIMLX=""; [ "$(uname -m)" = arm64 ] && SIMARCH=arm64-simulator
  if ls "$W/dec/lib/arm64-v8a/"*.so > /dev/null 2>&1; then
    if "$ROOT/ci/natives/lx/robovm.sh" "$W/lx" "$W/dec/lib/arm64-v8a/"*.so 2>&1 | tail -3 | tee -a "$MD"; then
      LXLIBS="<lib>z</lib><lib>c++</lib>$(tr -d '\n' < "$W/lx/libs.xml")"; sed 's/^/    /' "$W/lx/translate.txt" >> "$MD"   # zlib, libc++: names translated code binds straight to iOS
      if [ "$SIMARCH" = arm64-simulator ]; then SIMLX=1; else say "native libraries: in the iPhone build only (this Mac's Simulator is Intel)"; fi
    else say "native libraries: translation failed, the app is built without them"; fi
  fi
  cat > "$B/robovm.xml" <<X
<config>
  <executableName>\${app.executable}</executableName>
  <mainClass>lab.droid.ios.Main</mainClass>
  <os>ios</os><target>ios</target>
  <iosInfoPList>Info.plist.xml</iosInfoPList>
  <treeShaker>${TREESHAKER:-conservative}</treeShaker>
  <resources><resource><directory>res</directory><skipPngCrush>true</skipPngCrush></resource></resources>
  <forceLinkClasses>
    <pattern>android.**</pattern><pattern>javax.microedition.khronos.**</pattern><pattern>lab.droid.**</pattern><pattern>lab.Compat</pattern>
    $PKGS
    <pattern>com.android.okhttp.HttpHandler</pattern><pattern>com.android.okhttp.HttpsHandler</pattern><pattern>com.android.org.conscrypt.**</pattern>
    <!-- the default KeyStore type is BKS (an empty one backs every TLS context): its provider is found by name -->
    <pattern>com.android.org.bouncycastle.jcajce.provider.keystore.**</pattern>
    <!-- certificate checks (CertPathValidator/CertPathBuilder PKIX, CertStore Collection) are also found by name -->
    <pattern>com.android.org.bouncycastle.jce.provider.*</pattern>
  </forceLinkClasses>
  <frameworks>
    <framework>UIKit</framework><framework>QuartzCore</framework><framework>CoreGraphics</framework><framework>CoreText</framework>
    <framework>UserNotifications</framework><framework>AVFoundation</framework><framework>AudioToolbox</framework><framework>OpenGLES</framework>
  </frameworks>
  <libs><lib>sqlite3</lib><!--lx--></libs>
</config>
X
  BID="com.duckyisc00l.$(echo "$NAME" | tr -cd 'A-Za-z0-9' | tr A-Z a-z)"
  printf 'app.version=%s\napp.id=%s\napp.mainclass=lab.droid.ios.Main\napp.executable=%s\napp.build=%s\napp.name=%s\n' "$VNAME" "$BID" "$NAME" "$VCODE" "$NAME" > "$B/robovm.properties"
  cd "$B"
  RCP="classes:$W/app.jar:$RL/robovm-objc.jar:$RL/robovm-cocoatouch.jar"
  if [ -f "$W/gdx.txt" ]; then   # libGDX's iOS native libraries (their jars carry the .a files and link settings)
    read -r GV GLIBS < "$W/gdx.txt"; mkdir -p "$W/gdx"
    for lib in $GLIBS; do
      case "$lib" in libgdx.so) a=gdx-platform;; libgdx-*.so) e=${lib#libgdx-}; a=gdx-${e%.so}-platform;; *) continue;; esac
      j="$W/gdx/$a-$GV-natives-ios.jar"
      [ -f "$j" ] || mvn_get "com/badlogicgames/gdx/$a/$GV/$a-$GV-natives-ios.jar" -o "$j" || { say "libGDX: no iOS library $a $GV"; rm -f "$j"; continue; }
      RCP="$RCP:$j"; say "libGDX: linked $a $GV (iOS)"
    done
  fi
  set +e
  t0=$(date +%s)
  sed "s|<!--lx-->|${SIMLX:+$LXLIBS}|" robovm.xml > robovm-sim.xml; sed "s|<!--lx-->|$LXLIBS|" robovm.xml > robovm-ipa.xml
  [ -n "$LXLIBS" ] && ln -sfn arm64-simulator "$W/lx/current"
  "$RVM/bin/robovm" -properties robovm.properties -config robovm-sim.xml -os ios -arch $SIMARCH -cp "$RCP" -d "$OUT/sim-app/$NAME.app" > "$OUT/robovm-sim.log" 2>&1
  rc=$?; say "Simulator build: exit $rc in $(( $(date +%s) - t0 )) s"
  grep -E "ERROR|error:" "$OUT/robovm-sim.log" | head -20 | tee -a "$MD"
  if [ $rc -ne 0 ] && grep -q "^Usage: robovm" "$OUT/robovm-sim.log"; then   # it stopped while setting up: the stack trace says where
    # every exception the JVM throws is logged (an IllegalArgumentException prints no stack trace even with -verbose)
    JVM_OPTS="-Xlog:exceptions=info:file=$OUT/robovm-sim-exceptions.log" "$RVM/bin/robovm" -verbose -properties robovm.properties -config robovm.xml -os ios -arch x86_64-simulator -cp "$RCP" -d "$OUT/sim-app/$NAME.app" > "$OUT/robovm-sim-verbose.log" 2>&1
    grep -vE "phantom|^\[DEBUG\]" "$OUT/robovm-sim-verbose.log" | grep -B2 -A14 -E "Exception|Error" | head -40 | tee -a "$MD"
    grep -F -A12 -e ": $(sed -n 's/^robovm: //p' "$OUT/robovm-sim.log" | head -1)>" "$OUT/robovm-sim-exceptions.log" 2>/dev/null | head -40 | tee -a "$MD"
  fi
  t0=$(date +%s)
  [ -n "$LXLIBS" ] && ln -sfn arm64 "$W/lx/current"
  "$RVM/bin/robovm" -properties robovm.properties -config robovm-ipa.xml -os ios -arch arm64 -skipsign -createipa -cp "$RCP" -d "$OUT/ipa" > "$OUT/robovm-ipa.log" 2>&1
  rc2=$?; say "iPhone build: exit $rc2 in $(( $(date +%s) - t0 )) s"
  grep -E "ERROR|error:" "$OUT/robovm-ipa.log" | head -20 | tee -a "$MD"
  set -e
  ls -la "$OUT/ipa" 2>/dev/null | tee -a "$MD" || true
  [ "$rc" = 0 ] && [ "$rc2" = 0 ]
}

case "$MODE" in
  prep) prep;; headless) headless;; ios) ios;;
  all) prep; headless; ios;;
  *) echo "mode: prep|headless|ios|all"; exit 2;;
esac
