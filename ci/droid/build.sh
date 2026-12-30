#!/bin/bash
# Android-lite route: run a native Android app (Java/Kotlin, Android views) on iPhone with its own code, no rewrite.
#   ci/droid/build.sh <apk> <name> <out dir> [prep|headless|ios|all] [steps file]
# aifill   (any OS)  optional, after headless: AI-written stand-ins for missing members (aifill.py; off unless AI_SPEC)
# gaps     (any OS)  missing-parts report gaps.md/gaps.json (gaps-ios after the Mac stage)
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
# Maven Central rate-limits busy CI (429); Google's mirror of it is the fallback. mget <path under maven2> <out|->
mget() { local u; for u in "$MAVEN" https://maven-central.storage-download.googleapis.com/maven2; do
    if [ "$2" = - ]; then curl -sSfL --retry 3 --retry-delay 10 --retry-all-errors "$u/$1" && return 0
    else curl -sSfL --retry 3 --retry-delay 10 --retry-all-errors -o "$2" "$u/$1" && return 0; fi; done; return 1; }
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
  [ -d "$RVM" ] || { mkdir -p /tmp/rvm; mget "com/mobidevelop/robovm/robovm-dist/$RVM_VERSION/robovm-dist-$RVM_VERSION.tar.gz" /tmp/rvm/dist.tgz && tar xzf /tmp/rvm/dist.tgz -C /tmp/rvm && rm -f /tmp/rvm/dist.tgz; }
  RL="$RVM/lib"; rtadd
  python3 "$HERE/rvmbox.py" "$RVM"/lib/vm/ios/{arm64,arm64-simulator,x86_64-simulator}/librobovm-core.a 2>&1 | tee -a "$MD" || true   # the VM's boxing of numbers near Integer.MAX_VALUE
  python3 "$HERE/rvmargs.py" "$RVM"/lib/vm/ios/{arm64,arm64-simulator}/librobovm-core.a 2>&1 | tee -a "$MD" || true   # stack arguments of reflective and JNI calls
  python3 "$HERE/rvmgc.py" "$RVM"/lib/vm/ios/{arm64,arm64-simulator}/libgc.a 2>&1 | tee -a "$MD" || true   # the collector's table of threads: 8192, not 1024 (games that make hundreds at once)
}
rtadd() {   # members Android's Java library has and MobiVM's lacks, added to its classes so native code finds them by name (RtAdd.java)
  # (the note names the patched jar's own checksum: a restored cache can put an older jar back beside a newer note)
  local k j="$RL/robovm-rt.jar" t="$W/rtadd" n="$RL/lab-rtadd.txt"; k=$(cat "$HERE/RtAdd.java" $(find "$HERE/rtadd" -name '*.java' | LC_ALL=C sort) | cksum | tr ' ' '-')
  if [ "$(cat "$n" 2>/dev/null)" != "$k $(cksum < "$j" | tr ' ' '-')" ]; then
    asm; rm -rf "$t"; mkdir -p "$t/tool" "$t/add"
    jc -cp "$ASM" -d "$t/tool" "$HERE/RtAdd.java"; jc -source 8 -target 8 -bootclasspath "$RL/robovm-rt.jar" -d "$t/add" $(find "$HERE/rtadd" -name '*.java')
    if java -cp "$ASM:$t/tool" RtAdd "$j" "$t/add" > "$t/log" 2>&1; then echo "$k $(cksum < "$j" | tr ' ' '-')" > "$n"; else say "java library: left as it is"; fi
    grep -v "^Picked up" "$t/log" | tee -a "$MD" || true
  fi
  # compiled copies of these classes from before that (a restored cache) are made again
  [ -d ~/.robovm/cache ] && [ -f "$n" ] && (cd "$HERE/rtadd" && find . -name 'Lab*.java' | sed 's|^\./||; s|\.java$||') | while read -r c; do
    find ~/.robovm/cache \( -path "*/$c.class*" -o -path "*/$(dirname "$c")/$(basename "$c" | sed 's/^Lab//').class*" \) ! -newer "$n" -delete 2>/dev/null || true; done
  [ -d ~/.robovm/cache ] && [ -f "$n" ] && { find ~/.robovm/cache \( -path "*/org/robovm/rt/bro/Runtime.class*" -o -path "*/com/android/org/conscrypt/OpenSSLSocketImpl.class*" \) ! -newer "$n" -delete 2>/dev/null || true; }   # changed by RtAdd (lock, sni)
  return 0
}
sqlitejdbc() {   # SQLite for the Linux test bench (on iPhone the app uses the system's libsqlite3)
  SQLJ=/tmp/sqlite-jdbc-3.47.1.0.jar; SLF=/tmp/slf4j-api-2.0.16.jar
  [ -f $SQLJ ] || mget org/xerial/sqlite-jdbc/3.47.1.0/sqlite-jdbc-3.47.1.0.jar $SQLJ
  [ -f $SLF ] || mget org/slf4j/slf4j-api/2.0.16/slf4j-api-2.0.16.jar $SLF
  # Android and MobiVM both ship Bouncy Castle as the "BC" security provider; the JDK has none, so the bench adds one
  # Android's SQLite has REGEXP; sqlite-jdbc's hasn't, so the bench registers it (runtime/sqljdbc), loaded next to the driver
  SQLFN=/tmp/lab-sqlfn; { [ -f $SQLFN/lab/sqlfn/LabSqlFn.class ] && [ $SQLFN/lab/sqlfn/LabSqlFn.class -nt "$HERE/runtime/sqljdbc/lab/sqlfn/LabSqlFn.java" ]; } || { mkdir -p $SQLFN; jc -source 8 -target 8 -cp $SQLJ -d $SQLFN "$HERE/runtime/sqljdbc/lab/sqlfn/LabSqlFn.java"; }
  SLF="$SLF:$SQLFN"
  BCP=/tmp/bcprov-jdk18on-1.79.jar; [ -f $BCP ] || mget org/bouncycastle/bcprov-jdk18on/1.79/bcprov-jdk18on-1.79.jar $BCP || BCP=""
  # the iPhone reads WebP images itself (ImageIO); the bench JDK has no WebP reader, so it gets TwelveMonkeys' (pure Java)
  WEBP=""; local a n
  for a in imageio/imageio-webp imageio/imageio-core imageio/imageio-metadata common/common-lang common/common-io common/common-image; do
    n=${a#*/}; [ -f /tmp/tm-$n-3.12.0.jar ] || mget com/twelvemonkeys/$a/3.12.0/$n-3.12.0.jar /tmp/tm-$n-3.12.0.jar || { rm -f /tmp/tm-$n-3.12.0.jar; WEBP=""; break; }
    WEBP="$WEBP:/tmp/tm-$n-3.12.0.jar"
  done
}
asm() {   # ASM core, tree and analysis (TypeFix)
  local a; for a in asm asm-tree asm-analysis; do [ -f /tmp/$a-9.7.jar ] || mget org/ow2/asm/$a/9.7/$a-9.7.jar /tmp/$a-9.7.jar; done
  ASM=/tmp/asm-9.7.jar:/tmp/asm-tree-9.7.jar:/tmp/asm-analysis-9.7.jar; }
asmx() {   # ASM's tree, analysis and text modules, for the bytecode check
  asm; ASMX="$ASM"; local m
  [ -f /tmp/asm-util-9.7.jar ] || mget org/ow2/asm/asm-util/9.7/asm-util-9.7.jar /tmp/asm-util-9.7.jar; ASMX="$ASMX:/tmp/asm-util-9.7.jar"
}
android_jar() {   # the newest android.jar of the machine's Android SDK; else API 34's from Sable/android-platforms
  local j; j=$(ls -d "${ANDROID_HOME:-${ANDROID_SDK_ROOT:-$HOME/Library/Android/sdk}}"/platforms/android-*/android.jar 2>/dev/null | sort -V | tail -1 || true)
  if [ -z "$j" ]; then j=/tmp/android-34.jar; [ -f $j ] || curl -sSfL --retry 3 -o $j https://raw.githubusercontent.com/Sable/android-platforms/master/android-34/android.jar || j=""; fi
  echo "$j"
}
tools() {   # the lab's bytecode tools (ASM): coverage, auto-stubs, constructor fix
  asm; mkdir -p "$W/tools"
  { [ -f "$W/tools/AutoStub.class" ] && [ "$W/tools/AutoStub.class" -nt "$HERE/AutoStub.java" ] && [ "$W/tools/AutoStub.class" -nt "$HERE/Coverage.java" ] && [ "$W/tools/AutoStub.class" -nt "$HERE/CtorFix.java" ] && [ "$W/tools/AutoStub.class" -nt "$HERE/TypeFix.java" ] && [ -f "$W/tools/NativeFix.class" ] && [ "$W/tools/AutoStub.class" -nt "$HERE/NativeFix.java" ] && [ "$W/tools/AutoStub.class" -nt "$HERE/TailFix.java" ] && [ "$W/tools/AutoStub.class" -nt "$HERE/BypassFix.java" ]; } || jc -cp "$ASM" -d "$W/tools" "$HERE/Coverage.java" "$HERE/AutoStub.java" "$HERE/CtorFix.java" "$HERE/TypeFix.java" "$HERE/NativeFix.java" "$HERE/TailFix.java" "$HERE/BypassFix.java"
}
fills() {   # the AI fill-in classes (aifill.py), when this build has them: before autostub, which delegates to them
  [ -d "$W/fill/classes/lab" ] || return 0
  cp -R "$W/fill/classes/." "$1/"; say "AI fill-in: $(find "$W/fill/classes" -name 'F_*.class' | wc -l | tr -d ' ') AI-generated classes added (ai-fill.md)"
}
autostub() {   # give a compiled runtime every Android member the app reaches (stand-ins that log "droid-missing")
  local AJ; AJ=$(android_jar); robovm; tools
  [ -n "$AJ" ] || { say "autostub: no android.jar, skipped"; return 0; }
  java -cp "$ASM:$W/tools" AutoStub "$1" "$W/app.jar" "$AJ" "$RL/robovm-rt.jar" "$OUT/autostub.md" 2>&1 | grep -v "^Picked up" | tee -a "$MD"
}

# ---- Google's ads (play-services-ads) -> Google's iPhone ads kit (runtime/ads, ci/ads) ----
# When the app uses Google's ads, prep writes bundle/lab-ads.properties (the developer's iPhone ad codes, from the ADS
# setting) and every runtime build adds runtime/ads, compiled against runtime/adsapi (stand-ins for Google's classes
# the app keeps: AdRequest, AdSize, listeners), whose own classes are then deleted again.
ads_on() { [ -f "$W/bundle/lab-ads.properties" ]; }
# runtime/adsengine (Google's engine seam, lab.droid.gms.AdsEngine) goes in always: native ads, and every ad of an app
# whose shrinker (R8) renamed Google's classes (shrunk=1), go through it; such an app gets nothing else, since its kept
# names (AdView, MobileAds) no longer match the rest of its renamed kit.
ads_shrunk() { grep -q '^shrunk=1' "$W/bundle/lab-ads.properties" 2>/dev/null; }
ads_src() {
  ads_on || return 0
  if ads_shrunk; then find "$HERE/runtime/adsengine" -name '*.java'
  else find "$HERE/runtime/ads" "$HERE/runtime/adsapi" "$HERE/runtime/adsengine" -name '*.java'; fi
}
ads_strip() {   # $1 = compiled runtime: drop the stand-ins so the app's own copies run
  ads_on || return 0
  ads_shrunk && return 0
  local f c j l=""
  for j in "$W/app.jar" "$W/app-own.jar" "$W/app-raw.jar"; do [ -f "$j" ] && { l=$(unzip -Z1 "$j" 2>/dev/null | grep -E '^com/google/android/(gms/ads|ump)/' || true); break; }; done
  for f in $(cd "$HERE/runtime/adsapi" && find . -name '*.java'); do
    c="${f#./}"; c="${c%.java}"
    # an older version of Google's kit lacks some of them (Jump Ball's has VersionInfo elsewhere, and Unity's plugin then
    # couldn't read MobileAds' methods at all): the stand-in stays
    [ -n "$l" ] && ! grep -qxF "$c.class" <<< "$l" && continue
    rm -f "$1/$c.class" "$1/$c"\$*.class
  done
}
ads_prep() {   # after step 2: does the app use Google's ads, and with which iPhone ad codes ($ADS)?
  rm -f "$W/bundle/lab-ads.properties"
  python3 -I "$ROOT/ci/ads/config.py" "$W/app-raw.jar" "$W/dec/AndroidManifest.xml" "${ADS:-}" "$W/bundle/lab-ads.properties" 2>&1 | tee -a "$MD" || true
}

lap() {   # how long each prep step took, in prep-times.txt (a big app's prep can run past the survey's 25 minutes)
  local now; now=$(date +%s); echo "$1 $((now - ${LAP:-$now}))s" >> "$OUT/prep-times.txt"; LAP=$now; }
prep() {
  : > "$MD"; say "# Android-lite: $NAME"; say ""
  mkdir -p "$OUT"; : > "$OUT/prep-times.txt"; LAP=$(date +%s)
  # 1. resources and manifest, back to source XML (apktool), then the runtime's bundle
  AT=/tmp/apktool.jar
  [ -f $AT ] || gh release download -R iBotPeaches/Apktool -p 'apktool_*.jar' -O $AT --clobber
  rm -rf "$W/dec"; java -jar $AT d -s -f -o "$W/dec" "$APK" 2>&1 | grep -v "^Picked up" | tail -3
  lap apktool; AJ=$(android_jar); say "android.jar: ${AJ:-none}"
  python3 "$HERE/res.py" "$W/dec" "$W/bundle" ${AJ:+--android-jar "$AJ"} | tee "$W/res.json.txt" | head -12
  mkdir -p "$W/bundle/fonts"; cp "$HERE/runtime/fonts/"*.ttf "$HERE/runtime/fonts/fonts.xml" "$W/bundle/fonts/"
  # the converter's offline setting (OFFLINE=1): the app runs as a phone in airplane mode (runtime: lab.droid.Offline)
  rm -f "$W/bundle/lab-offline.txt"
  case "${OFFLINE:-}" in 1|true|on|yes) echo "on" > "$W/bundle/lab-offline.txt"; say "offline: on (no network, as in airplane mode; licence and sign-in checks still fail as they would offline)";; esac
  # every asset straight from the APK too: apktool's decode can leave some out (Godot's assets/.godot/ folder, which holds
  # its exported scenes and script list, went missing and the game showed a blank screen)
  python3 -I - "$APK" "$W/bundle/assets" <<'PYAS' | tee -a "$MD"
import os, sys, zipfile
src, out = sys.argv[1:3]
n = 0
with zipfile.ZipFile(src) as z:
    for i in z.infolist():
        f = i.filename
        if not f.startswith("assets/") or f.endswith("/") or ".." in f.split("/"): continue
        t = os.path.join(out, f[len("assets/"):])
        if os.path.exists(t): continue
        os.makedirs(os.path.dirname(t), exist_ok=True)
        with open(t, "wb") as w: w.write(z.read(i))
        n += 1
    names = [i.filename for i in z.infolist() if i.filename.startswith("assets/") and not i.filename.endswith("/")]
dots = [f for f in names if any(p.startswith(".") for p in f.split("/")[1:])]
print(f"assets: {len(names)} files in the APK, {len(dots)} under names that start with a dot"
      + (f" (e.g. {dots[0]})" if dots else "") + (f", {n} apktool left out, taken from the APK" if n else ""))
pck = [f for f in z.namelist() if f.endswith((".pck", ".scn", ".remap"))][:3]
if pck: print("  game data files: " + ", ".join(pck))
PYAS
  # apps with native code often read their own APK as a zip (SDL, game engines: assets by path inside it), so keep a
  # copy as droid/base.apk, without its libraries and Java (both are already in the app another way)
  if ls "$W/dec/lib/arm64-v8a/"*.so > /dev/null 2>&1 || ls "$W/dec/lib/armeabi-v7a/"*.so > /dev/null 2>&1; then
    python3 - "$APK" "$W/bundle/base.apk" <<'PYAPK' && say "own APK kept for native code: $(du -h "$W/bundle/base.apk" | cut -f1)"
import sys, zipfile
src, dst = sys.argv[1:3]
import os
with zipfile.ZipFile(src) as a, zipfile.ZipFile(dst, "w") as b:
    for i in a.infolist():
        if i.filename.startswith(("lib/arm64-v8a/", "lib/armeabi-v7a/")) and i.filename.endswith(".so"):
            # the library's first 4 KB (its ELF header): engines check the file is there before they load it (Unity 6:
            # "Failed to load Il2CPP"); the code itself is translated into the app. Also beside base.apk, where the
            # app's nativeLibraryDir points
            head = a.read(i)[:4096]
            b.writestr(zipfile.ZipInfo(i.filename, i.date_time), head, compress_type=zipfile.ZIP_STORED)
            open(os.path.join(os.path.dirname(dst), os.path.basename(i.filename)), "wb").write(head)
            continue
        if i.filename.startswith(("lib/", "META-INF/")) or (i.filename.endswith(".dex") and "/" not in i.filename): continue
        b.writestr(i, a.read(i), compress_type=i.compress_type)
PYAPK
  fi
  # 2. the app's own Java, back from classes*.dex
  D2J_PATCH="$HERE/d2j/NewTransformer.java" "$ROOT/ci/libgdx/dex2jar.sh" "$W/dec" "$W/app-d2j.jar" | tee -a "$MD"
  # classes the runtime stands in for, which an app may carry only as a shell its shrinker emptied (Unity 2022 keeps
  # Swappy's display helper with no methods; Swappy then found none and stopped drawing after one frame, Beltz Dec 22)
  python3 - "$W/app-d2j.jar" <<'PYDROP' | tee -a "$MD"
import sys, zipfile, os
jar = sys.argv[1]; drop = ("com/google/androidgamesdk/SwappyDisplayManager",)
with zipfile.ZipFile(jar) as z: names = z.namelist()
gone = [n for n in names if n.endswith(".class") and n.split("$")[0].removesuffix(".class") in drop]
# only an emptied shell: a copy that still has Swappy's natives is the real helper (Unity 2020 and 2021 carry it whole)
with zipfile.ZipFile(jar) as z:
    whole = any(z.read(n).find(k) >= 0 for n in gone if "$" not in n for k in (b"nSetSupportedRefresh", b"nOnRefresh"))
if whole: gone = []
if gone:
    tmp = jar + ".tmp"
    with zipfile.ZipFile(jar) as a, zipfile.ZipFile(tmp, "w", zipfile.ZIP_DEFLATED) as b:
        for i in a.infolist():
            if i.filename not in gone: b.writestr(i, a.read(i))
    os.replace(tmp, jar)
    print(f"app classes the runtime stands in for, left out: {len(gone)} ({', '.join(gone)})")
PYDROP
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
  lap resources-and-dex2jar
  tools; java -cp "$ASM:$W/tools" CtorFix "$W/app-d2j.jar" "$W/app-raw.jar" 2>&1 | grep -v "^Picked up" | tee -a "$MD"; lap ctorfix
  # 3. drop classes the runtime itself provides (some apps bundle copies of framework classes)
  robovm; asm
  ads_prep
  rm -rf "$W/rt-plain"; mkdir -p "$W/rt-plain"
  jc -source 8 -target 8 -bootclasspath "$RL/robovm-rt.jar" -d "$W/rt-plain" $(find "$HERE/runtime/src" -name '*.java') $(ads_src)
  ads_strip "$W/rt-plain"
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
  ads_on && { python3 -I "$ROOT/ci/ads/cut.py" "$W/app-own.jar" "$W/rt-plain" 2>&1 | tee -a "$MD" || true; }
  # 3b. JNI methods whose library the runtime stands in for (lab.natives): Java bodies; System.loadLibrary skips those libraries
  java -cp "$ASM:$W/tools" NativeFix "$W/app-own.jar" "$W/rt-plain" "$W/app-own.jar" 2>&1 | grep -v "^Picked up" | tee -a "$MD"
  # 4. Java library methods MobiVM's runtime lacks: point them at lab.Compat stand-ins (shared with the libGDX route)
  # java.time: the ThreeTen backport (same API, org.threeten.bp, BSD licence) goes in when the app uses java.time
  TTBP=/tmp/threetenbp-1.7.5.jar; [ -f $TTBP ] || mget org/threeten/threetenbp/1.7.5/threetenbp-1.7.5.jar $TTBP
  mkdir -p "$W/compat/backports"; cp "$TTBP" "$W/compat/backports/threetenbp.jar"
  jc --release 8 -cp "$TTBP" -d "$W/compat" $(find "$ROOT/ci/libgdx/compat/lab" -name "*.java")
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
  lap runtime-compile-nativefix-compat
  java -cp "$ASM:$W/tools" Coverage "$W/rt-plain" "$W/app.jar" "$OUT/coverage.md" "${AJ:-none}" "$RL/robovm-rt.jar" 2>&1 | grep -v "^Picked up" | tee -a "$MD"; lap coverage
  # 5a. methods MobiVM's compiler (Soot) can't read: MobiVM stops the whole build on the first one, printing only its
  #     usage text (CPU Info, Dec 15), so find them here, on any OS, with their bytecode (sootcheck.md)
  # SOOTCHECK=later (route-droid build=linux): left out here, as the Linux IPA build starts a minute later and finds the
  # same faults; it runs there only if MobiVM stops while setting up (Amethyst: 263 to 307 s saved from the prep)
  if [ -z "${PREP_BENCH:-}" ] && [ "${SOOTCHECK:-}" != later ]; then   # (PREP_BENCH=1: only what a test bench run needs)
  typelimit   # the read check uses MobiVM's compiler as the iPhone build will
  asmx; mkdir -p "$W/sootcheck"
  jc -cp "$ASMX:$RL/robovm-dist-compiler.jar" -d "$W/sootcheck" "$HERE/SootCheck.java"
  # SOOTCHECK_JVMS=n shares the classes out between n JVMs (Soot is one per JVM) and merges their parts. Not the
  # default: on GitHub's 4-core Linux machines four were slower than one (AntennaPod 46 -> 94 s, Amethyst 263 -> 307 s,
  # Dec 28), as each JVM loads most of the class path again
  SCP="$RL/robovm-rt.jar:$W/rt-plain:$W/app.jar:$RL/robovm-objc.jar:$RL/robovm-cocoatouch.jar"
  SCJ() { local x=$1; shift; java -Xss16m "$x" -cp "$ASMX:$RL/robovm-dist-compiler.jar:$W/sootcheck" SootCheck "$@"; }   # SCJ -XmxN args...
  ncpu=$(nproc 2>/dev/null || sysctl -n hw.ncpu 2>/dev/null || echo 1); memk=$(awk '/MemTotal/ {print $2}' /proc/meminfo 2>/dev/null || echo $(( $(sysctl -n hw.memsize 2>/dev/null || echo 4294967296) / 1024 )))
  n=${SOOTCHECK_JVMS:-1}; [ "$n" -gt "$ncpu" ] && n=$ncpu; [ "$n" -gt 4 ] && n=4; [ "$n" -lt 1 ] && n=1
  mx=$(( memk * 3 / 4 / n / 1024 )); [ "$mx" -gt 4096 ] && mx=4096; [ "$mx" -lt 1536 ] && n=1 && mx=4096
  if [ "$n" -gt 1 ]; then
    rm -f "$W/sootcheck/part"* "$W/sootcheck/shards.txt"
    pids=""; for i in $(seq 0 $((n - 1))); do SOOTCHECK_SHARD=$i/$n SCJ -Xmx${mx}m "$W/app.jar" "$SCP" "$W/sootcheck/part$i" > "$W/sootcheck/log$i" 2>&1 & pids="$pids $!"; done
    for p in $pids; do wait "$p" || true; done
    grep -hE "^sootcheck" "$W/sootcheck/log"* | grep -v phantom | tee -a "$W/sootcheck/shards.txt" > /dev/null || true
    if [ "$(ls "$W/sootcheck/part"[0-9]* 2>/dev/null | wc -l)" = "$n" ]; then
      SCJ -Xmx1g merge "$OUT/sootcheck.md" $(ls "$W/sootcheck/part"[0-9]*) 2>&1 | grep -vE "^Picked up" | sed "s/^sootcheck: /sootcheck ($n side by side): /" | tail -3 | tee -a "$MD" || true
    else n=1; say "sootcheck: a part stopped early (memory?), read again in one"; fi
  fi
  if [ "$n" = 1 ]; then
    SCJ -Xmx4g "$W/app.jar" "$SCP" "$OUT/sootcheck.md" 2>&1 | grep -vE "^Picked up|phantom class" | tail -3 | tee -a "$MD" || true
  fi
  fi; lap sootcheck
  sed -n '3,25p' "$OUT/coverage.md" | sed "s/^## Missing Android classes (uses)/## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)/" >> "$MD"
  python3 "$HERE/gmsreport.py" "$W/app.jar" "$W/bundle/res.json" > "$OUT/gms.md" 2>/dev/null && cat "$OUT/gms.md" >> "$MD" || true   # Play services -> Apple services
  # Android key store: say plainly where the app's keys live on iPhone
  if unzip -p "$W/app.jar" '*.class' 2>/dev/null | grep -aq 'AndroidKeyStore'; then
    say ""; say "## Android key store"; say ""
    say "The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced."
  fi
  # 6. bytecode check: methods the JVM's reference map (garbage collection) would reject; the bench runs unverified
  asmx; { [ -f "$W/tools/Verify.class" ] && [ "$W/tools/Verify.class" -nt "$HERE/Verify.java" ]; } || jc -cp "$ASMX" -d "$W/tools" "$HERE/Verify.java"
  java -cp "$ASMX:$W/tools" Verify "$W/app.jar" "$OUT/verify.md" 2>&1 | grep -v "^Picked up" | tee -a "$MD" || true; lap verify
  # Unreal's memory allocator reserves 48 GB of addresses at once, nearly all a new iPhone gives an app and far more than an
  # older one does: made to fit, before the library is translated and before the bench runs it
  for l in "$W/dec/lib/arm64-v8a/libUnreal.so" "$W/dec/lib/arm64-v8a/libUE4.so"; do
    [ ! -f "$l" ] || python3 -I "$ROOT/ci/natives/lx/unreal.py" "$l" 2>&1 | tee -a "$MD" || true
  done
  # 7. the app's native code (lib/arm64-v8a/*.so) translated and assembled here, on Linux, where there is memory to
  # spare: a Unity game's 60 MB il2cpp took 3 GB to assemble, more than a 7 GB Apple-chip Mac can give beside MobiVM
  # (Dec 21). The Mac (ci/natives/lx/robovm.sh) then compiles only the small shim and links.
  if [ -z "${PREP_BENCH:-}" ] && ls "$W/dec/lib/arm64-v8a/"*.so > /dev/null 2>&1 && command -v clang > /dev/null; then
    # each .incbin keeps a file mapping open: a big engine has hundreds of thousands
    [ "$(uname)" = Linux ] && sudo -n sysctl -qw vm.max_map_count=4194304 2>/dev/null || true
    if LX_JAR="$W/app.jar" LX_ASSEMBLE_ONLY=1 "$ROOT/ci/natives/lx/robovm.sh" "$W/lx" "$W/dec/lib/arm64-v8a/"*.so > "$W/lx-prep.log" 2>&1; then
      say "lx: translated and assembled on Linux ($(du -sh "$W/lx" | cut -f1) for both iPhone and Simulator)"
    else say "lx: assembling on Linux failed (the Mac tries again): $(tail -2 "$W/lx-prep.log" | tr '\n' ' ' | cut -c1-300)"
      # (|| true: no error lines, or no translate.txt, must not end the whole prep under set -e and pipefail)
      { grep -m4 -E 'error:' "$W/lx-prep.log" || true; } | cut -c1-300 | sed 's/^/lx-error: /' | while read -r l; do say "$l"; done
      { grep -E '^lib[^ ]*\.so:|^  note:' "$W/lx/translate.txt" 2>/dev/null || true; } | cut -c1-300 | sed 's/^/lx-lib: /' | while read -r l; do say "$l"; done
      rm -rf "$W/lx"; fi
    lap lx-native-code
  fi
  # 7b. only 32-bit ARM libraries (lib/armeabi-v7a, older and hobby Unity games): recompiled to 64-bit ahead of time by
  # ci/natives/a32 and assembled here too (Jordan's go-ahead, Dec 22); the 64-bit path's shim serves them on iPhone
  if [ -z "${PREP_BENCH:-}" ] && ! ls "$W/dec/lib/arm64-v8a/"*.so > /dev/null 2>&1 && ls "$W/dec/lib/armeabi-v7a/"*.so > /dev/null 2>&1 && command -v clang > /dev/null; then
    [ "$(uname)" = Linux ] && sudo -n sysctl -qw vm.max_map_count=4194304 2>/dev/null || true
    if A32_JAR="$W/app.jar" A32_ASSEMBLE_ONLY=1 "$ROOT/ci/natives/a32/robovm.sh" "$W/a32" "$W/dec/lib/armeabi-v7a/"*.so > "$W/a32-prep.log" 2>&1; then
      say "a32: 32-bit libraries recompiled and assembled on Linux ($(du -sh "$W/a32" | cut -f1) for both iPhone and Simulator)"
      { grep -E '^a32(java)?:|^not translated' "$W/a32/a32.txt" 2>/dev/null || true; } | cut -c1-300 | while read -r l; do say "$l"; done
    else say "a32: recompiling the 32-bit libraries failed: $(tail -2 "$W/a32-prep.log" | tr '\n' ' ' | cut -c1-300)"
      { grep -m4 -iE 'error' "$W/a32-prep.log" || true; } | cut -c1-300 | sed 's/^/a32-error: /' | while read -r l; do say "$l"; done
      rm -rf "$W/a32"; fi
    lap a32-native-code
  fi
}

headless() {
  sqlitejdbc
  rm -rf "$W/rt-headless"; mkdir -p "$W/rt-headless"
  jc -source 8 -target 8 -d "$W/rt-headless" $(find "$HERE/runtime/src" "$HERE/runtime/headless" "$HERE/runtime/jdkstubs" -name '*.java') $(ads_src)
  ads_strip "$W/rt-headless"
  fills "$W/rt-headless"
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
  # MobiVM has no modules, so reflection into java.* works there (Android libraries such as desugar rely on it); the
  # bench JVM opens the same packages so it fails no more than the iPhone would
  OPENS="--add-opens java.base/java.lang=ALL-UNNAMED --add-opens java.base/java.lang.reflect=ALL-UNNAMED --add-opens java.base/java.util=ALL-UNNAMED --add-opens java.base/java.util.concurrent=ALL-UNNAMED --add-opens java.base/java.util.concurrent.atomic=ALL-UNNAMED --add-opens java.base/java.io=ALL-UNNAMED --add-opens java.base/java.net=ALL-UNNAMED --add-opens java.base/java.nio=ALL-UNNAMED --add-opens java.base/java.text=ALL-UNNAMED --add-opens java.base/java.math=ALL-UNNAMED --add-opens java.base/java.security=ALL-UNNAMED --add-opens java.base/sun.nio.ch=ALL-UNNAMED --add-opens java.base/javax.crypto.spec=ALL-UNNAMED --add-opens java.base/java.security.spec=ALL-UNNAMED"
  # the bench's SQLite driver and its logger first: apps that bundle a trimmed slf4j would otherwise break the driver
  # On a hang the JVM gets SIGQUIT at 290 s (it prints every thread's stack into the console log), then SIGKILL 10 s later.
  # A watcher asks for thread stacks at 200 s, in case the run hangs (jcmd answers even where SIGQUIT output is lost).
  rm -f "$OUT/threads-stuck.txt"
  # on an arm64 Linux machine the app's own native code runs too (ci/natives/bench): real game code, no Mac
  NB=""; NBP=""
  # libGDX's own libraries are left to its desktop build here, as the iPhone build links libGDX's iOS ones in their place
  NBL="$W/dec/lib/arm64-v8a"
  if [ -f "$W/gdx.txt" ] && ls "$NBL/"*.so > /dev/null 2>&1; then
    rm -rf "$W/benchlibs"; mkdir -p "$W/benchlibs"
    for l in "$NBL/"*.so; do case "$(basename "$l")" in libgdx*.so) ;; *) ln -s "$l" "$W/benchlibs/";; esac; done
    NBL="$W/benchlibs"
  fi
  if [ "$(uname)-$(uname -m)" = Linux-aarch64 ] && ls "$NBL/"*.so > /dev/null 2>&1; then
    if "$ROOT/ci/natives/bench/build.sh" "$W/bench" > "$OUT/bench-build.log" 2>&1; then
      mkdir -p "$W/bb"; ln -sfn "$W/bundle" "$W/bb/droid"; cp "$HERE/runtime/fonts/"*.ttf "$W/bb/"
      if sh "$ROOT/ci/natives/lx/wants-vulkan.sh" "$NBL/"*.so; then echo "Vulkan 1.2 on MoltenVK" > "$W/bundle/lab-vulkan.txt"; else rm -f "$W/bundle/lab-vulkan.txt"; export BENCH_VULKAN=0; fi
      export BENCH_BUNDLE="$W/bb"; NBP="$W/bench/libbenchtls.so"; NB="-Dlab.bench.so=$W/bench/libbench.so -Dlab.bench.libs=$NBL -Djava.system.class.loader=lab.droid.headless.BenchLoader -Djava.library.path=$W/bench/jl"
      # System.loadLibrary called through reflection (Unity's C#) looks here: an empty library by each name, since the real ones run already
      rm -rf "$W/bench/jl"; mkdir -p "$W/bench/jl"; echo > "$W/bench/none.c"; gcc -shared -o "$W/bench/none.so" "$W/bench/none.c" && for l in "$NBL/"*.so; do cp "$W/bench/none.so" "$W/bench/jl/$(basename "$l")"; done
    else say "the app's native code isn't run here: the bench didn't compile"; tail -20 "$OUT/bench-build.log" | tee -a "$MD"; fi
  elif [ "$(uname)-$(uname -m)" = Linux-aarch64 ] && [ ! -f "$W/gdx.txt" ] && ! ls "$W/dec/lib/arm64-v8a/"*.so > /dev/null 2>&1 && ls "$W/dec/lib/armeabi-v7a/"*.so > /dev/null 2>&1; then
    # 32-bit ARM libraries only: recompiled as for the iPhone (ci/natives/a32) into one Linux library beside the bench's
    if "$ROOT/ci/natives/bench/build.sh" "$W/bench" > "$OUT/bench-build.log" 2>&1 && \
       A32_JAR="$W/app.jar" "$ROOT/ci/natives/a32/bench.sh" "$W/a32b" "$W/bench" "$W/dec/lib/armeabi-v7a/"*.so > "$OUT/a32-bench.log" 2>&1; then
      mkdir -p "$W/bb"; ln -sfn "$W/bundle" "$W/bb/droid"; cp "$HERE/runtime/fonts/"*.ttf "$W/bb/"; rm -f "$W/bundle/lab-vulkan.txt"; export BENCH_VULKAN=0
      export BENCH_BUNDLE="$W/bb"; NBP="$W/bench/libbenchtls.so"
      NB="-Dlab.bench.so=$W/bench/libbench.so -Dlab.bench.a32=$W/a32b/liba32bench.so -Dlab.bench.libs=$W/dec/lib/armeabi-v7a -Djava.system.class.loader=lab.droid.headless.BenchLoader -Djava.library.path=$W/bench/jl"
      rm -rf "$W/bench/jl"; mkdir -p "$W/bench/jl"; echo > "$W/bench/none.c"; gcc -shared -o "$W/bench/none.so" "$W/bench/none.c" && for l in "$W/dec/lib/armeabi-v7a/"*.so; do cp "$W/bench/none.so" "$W/bench/jl/$(basename "$l")"; done
      say "$(tail -1 "$OUT/a32-bench.log")"; { grep -E '^a32(java)?:' "$OUT/a32-bench.log" || true; } | cut -c1-300 | while read -r l; do say "$l"; done
    else say "the app's 32-bit native code isn't run here: $(tail -3 "$OUT/a32-bench.log" "$OUT/bench-build.log" 2>/dev/null | tr '\n' ' ' | cut -c1-400)"; fi
  fi
  ( sleep 200; p=$(pgrep -f "lab.droid.headless.Main $W/bundle" | head -1); [ -n "$p" ] && timeout 30 jcmd "$p" Thread.print > "$OUT/threads-at-200s.txt" 2>&1; [ -n "$p" ] && timeout 20 jcmd "$p" GC.heap_info >> "$OUT/threads-at-200s.txt" 2>&1 ) &
  WATCH=$!
  timeout --signal=QUIT --kill-after=15 ${BENCH_LIMIT:-300} env ${NBP:+LD_PRELOAD=$NBP} java $NB $OPENS -Xmx2g -Xlog:gc,safepoint:file="$OUT/jvm.log":uptime -XX:+UnlockDiagnosticVMOptions -XX:+SafepointTimeout -XX:SafepointTimeoutDelay=20000 -XX:+AbortVMOnSafepointTimeout -XX:-BytecodeVerificationRemote -XX:-BytecodeVerificationLocal -XX:ErrorFile="$OUT/hs_err.log" -Xlog:class+resolve=debug:file="$W/resolve.log":tags:filecount=0 -Djava.awt.headless=true -Dlab.fonts="$HERE/runtime/fonts" -Dlab.sqljdbc="$SQLJ:$SLF" -Dlab.bcprov="$BCP" -cp "$W/rt-headless:$W/app.jar$GCP$WEBP" \
    lab.droid.headless.Main "$W/bundle" "$OUT/headless" "$S" > "$OUT/headless-console.log" 2>&1
  rc=$?; kill $WATCH 2>/dev/null; set -e
  # the bench runs on a full JDK: list the Java classes the app's own code used that the iPhone's runtime lacks
  if [ -f "$W/resolve.log" ]; then
    # BENCH_CLASSES (a regex, in the app's settings after "|"): which of those classes the run resolved, by whom
    [ -n "${BENCH_CLASSES:-}" ] && { grep -E -- "$BENCH_CLASSES" "$W/resolve.log" | sed -E 's/^\[[^]]*\]//' | sort | uniq -c | sort -rn | head -300 > "$OUT/classes-seen.txt" || true; }
    python3 -I "$HERE/wide/jdkuse.py" "$W/resolve.log" "$W/app.jar" "$RL/robovm-rt.jar" "$OUT/headless/jdk-use.txt" 2>&1 | tee -a "$MD" || true
    rm -f "$W/resolve.log"
  fi
  # still running after 5 minutes: SIGQUIT printed every thread's stack to the log; keep the main thread's for the report
  if grep -q '^Full thread dump' "$OUT/headless-console.log" 2>/dev/null; then
    awk '/^Full thread dump/ {d=1} d && /^"main"/ {p=1} p {print} p && /^$/ {exit}' "$OUT/headless-console.log" > "$OUT/hang-main.txt"
    say ""; say "## Hung: the main thread after 5 minutes"; head -30 "$OUT/hang-main.txt" | sed 's/^/    /' | tee -a "$MD"
  fi
  # the bench's own watchdog: where the main thread sat while a step was stuck (the last report is the latest)
  if [ ! -f "$OUT/hang-main.txt" ] && grep -q '^droid-watch: ' "$OUT/headless-console.log" 2>/dev/null; then
    awk '/^droid-watch: / {buf=$0 "\n"; on=1; next} on && /^\tat / {buf=buf $0 "\n"; next} {on=0} END {printf "%s", buf}' "$OUT/headless-console.log" > "$OUT/hang-main.txt"
    say ""; say "## Hung: where the main thread was stuck"; head -30 "$OUT/hang-main.txt" | sed 's/^/    /' | tee -a "$MD"
  fi
  # a hang: what filled the heap (the watchdog's class histogram and other busy threads) and the app's last log lines,
  # since the console log itself isn't kept by the survey
  if [ -f "$OUT/hang-main.txt" ]; then
    { awk '/^droid-watch: (heap by class|thread |no class histogram)/ {on=1; print; next} on && /^\t/ {print; next} {on=0}' "$OUT/headless-console.log"
      echo "--- the app's last log lines before the hang"
      awk '/^Full thread dump/ || /^"/ {exit} /^droid-watch: / || /^\t/ || /^Picked up / {next} {print}' "$OUT/headless-console.log" | tail -120 | cut -c1-400
    } > "$OUT/hang-log.txt" 2>/dev/null || true
  fi
  # the JVM died mapping a method's frame (bad bytecode): keep the bytecode of the app methods named in the report
  if [ -f "$OUT/hs_err.log" ]; then
    m=$(grep -o "in method [A-Za-z0-9_\$<>]*" "$OUT/hs_err.log" | head -1 | awk '{print $3}')
    grep -oE "^j  [^ ]+\.$m\(" "$OUT/hs_err.log" | sed -E "s/^j  //; s/\.$m\($//" | grep -vE "^(java|jdk|sun|android|lab)\." | sort -u | head -5 | while read -r c; do
      unzip -p "$W/app.jar" "$(echo "$c" | tr . /).class" 2>/dev/null | base64 -w0 > "$OUT/hs-class-$c.txt"
      echo "== $c.$m"; javap -c -p -v -cp "$W/app.jar" "$c" 2>/dev/null | awk -v m=" $m(" 'index($0, m) && /\(/ {p=1} p && /^  [a-zA-Z].*\(/ && !index($0, m) {p=0} p'
    done > "$OUT/hs-methods.txt" 2>&1 || true
  fi
  # a bad cast or verify error inside app code can be a translation fault: keep the bytecode of the first app method it names
  grep -A3 -E "^(java\.lang\.ClassCastException|java\.lang\.VerifyError|java\.lang\.IncompatibleClassChangeError)" "$OUT/headless-console.log" 2>/dev/null \
    | grep -oE "^\s+at [A-Za-z0-9_.\$]+\(" | sed -E 's/^\s+at //; s/\($//' | grep -vE "^(java|jdk|sun|android|lab|kotlin)\." | sort -u | head -4 | while read -r cm; do
      c="${cm%.*}"; m="${cm##*.}"
      unzip -p "$W/app.jar" "$(echo "$c" | tr . /).class" 2>/dev/null | base64 -w0 > "$OUT/cast-class-$c.txt"
      echo "== $c.$m"; javap -c -p -cp "$W/app.jar" "$c" 2>/dev/null | awk -v m=" $m(" 'index($0, m) && /\(/ {p=1} p && /^  [a-zA-Z].*\(/ && !index($0, m) {p=0} p' | tee "$W/cast-m.txt"
      # the classes whose fields that method reads: their whole class files, so who fills a field (constructors,
      # merged classes) can be read too
      grep -oE "// Field [A-Za-z0-9_/\$]+\." "$W/cast-m.txt" | sed -E 's|// Field ||; s|\.$||' | grep -vE "^(java|android|kotlin)/" | sort -u | head -8 | while read -r fo; do
        unzip -p "$W/app.jar" "$fo.class" 2>/dev/null | base64 -w0 > "$OUT/cast-class-$(echo "$fo" | tr / .).txt"
      done
    done > "$OUT/cast-methods.txt" 2>&1 || true
  # the root cause of the first crash ("Caused by" at the bottom of its chain): keep the bytecode of the first app
  # methods it names, so a fault in the translation can be read without the APK
  awk '/^Caused by: / {c=NR} {l[NR]=$0} END {if (c) for (i=c; i<=c+6 && i in l; i++) print l[i]}' "$OUT/headless-console.log" 2>/dev/null \
    | grep -oE "^\s+at [A-Za-z0-9_.\$<>]+\(" | sed -E 's/^\s+at //; s/\($//' | grep -vE "^(java|jdk|sun|android|lab|kotlin)\." | head -3 | while read -r cm; do
      c="${cm%.*}"; m="${cm##*.}"; [ "$m" = "<init>" ] && m="$c"
      echo "== $cm"; javap -c -p -cp "$W/app.jar" "$c" 2>/dev/null | awk -v m=" $m(" 'index($0, m) && /\(/ {p=1} p && /^  [a-zA-Z].*\(/ && !index($0, m) {p=0} p' | head -120
    done > "$OUT/crash-methods.txt" 2>&1 || true
  # a native library the app loads that doesn't exist here: list the native methods its package declares, which is
  # what a runtime stand-in has to provide
  grep -A1 -h "System.loadLibrary" "$OUT/headless-console.log" 2>/dev/null | grep -oE "^\s+at [A-Za-z0-9_.\$]+" | sed -E 's/^\s+at //' \
    | grep -vE "^(java|jdk|sun)\." | sed -E 's/\.[^.]+$//; s/\$.*$//; s/\.[^.]+$//' | sort -u | head -3 | while read -r pk; do
      for c in $(unzip -Z1 "$W/app.jar" "$(echo "$pk" | tr . /)/*.class" 2>/dev/null | sed 's/\.class$//' | tr / .); do
        javap -p -cp "$W/app.jar" "$c" 2>/dev/null | grep -q " native " && { echo "== $c"; javap -p -cp "$W/app.jar" "$c" | grep -E " native |^(public |final |abstract )*class "; }
      done
    done > "$OUT/native-methods.txt" 2>&1 || true
  # when the app crashed, hung or is on the keep list: keep the translated jar itself, so any class can be read with
  # javap later without fetching the APK again (one file, only for these apps)
  if [ -s "$OUT/crash-methods.txt" ] || [ -s "$OUT/cast-methods.txt" ] || [ -f "$OUT/hang-main.txt" ] \
     || grep -qx "$NAME" "$HERE/survey/keep-jar.txt" 2>/dev/null; then cp "$W/app.jar" "$OUT/app.jar"; fi
  # on the keep list: the prepared bundle too (resources, manifest, assets), so the headless run can be repeated
  # locally against a changed runtime without the APK
  if grep -qx "$NAME" "$HERE/survey/keep-jar.txt" 2>/dev/null && [ -d "$W/bundle" ]; then
    (cd "$W" && zip -qr "$OUT/bundle.zip" bundle) || true
  fi
  say ""; say "## Linux test run (headless Android-lite)"; say "exit $rc"
  if [ "$rc" = 124 ] || [ "$rc" = 137 ]; then say "timed out: the main thread's stack at 150 s"; awk '/^"main"/{f=1} f&&/^$/{exit} f' "$OUT/threads-stuck.txt" 2>/dev/null | head -50 | tee -a "$MD" || true; tail -5 "$OUT/jvm.log" 2>/dev/null | tee -a "$MD" || true; fi
  head -60 "$OUT/headless/headless.md" 2>/dev/null >> "$MD" || tail -40 "$OUT/headless-console.log" | tee -a "$MD"
  # what a developer most needs: the Android parts this app really called that the runtime doesn't cover yet
  say ""; say "## Not covered yet: Android parts the app called while running (calls)"
  if grep -q "droid-missing: " "$OUT/headless-console.log" 2>/dev/null; then
    grep -h "droid-missing: " "$OUT/headless-console.log" | sed 's/^.*droid-missing: //' | sort | uniq -c | sort -rn | head -40 \
      | awk '{c=$1; $1=""; sub(/^ /, ""); print "- " $0 " (" c ")"}' | tee -a "$MD"
  else say "- none: everything it called on the test run is covered"; fi
  if grep -q "droid-crash: " "$OUT/headless-console.log" 2>/dev/null; then
    say ""; say "## Errors the runtime caught (the app kept going)"
    grep -h "droid-crash: " "$OUT/headless-console.log" | sed 's/^.*droid-crash: //' | cut -c1-200 | sort | uniq -c | sort -rn | head -15 \
      | awk '{c=$1; $1=""; sub(/^ /, ""); print "- " $0 " (" c ")"}' | tee -a "$MD"
  fi
}

abclimit() {   # MobiVM's array-bounds analysis skips methods too big for it (AbcLimit.java: it ran for hours on some)
  asm; mkdir -p "$W/abc"
  if jc -cp "$ASM" -d "$W/abc" "$HERE/AbcLimit.java" && jc -source 8 -target 8 -cp "$RL/robovm-dist-compiler.jar" -d "$W/abc" "$HERE/abc/LabAbcGuard.java" \
     && java -cp "$ASM:$W/abc" AbcLimit "$RL/robovm-dist-compiler.jar" "$W/abc/soot/jimple/toolkits/annotation/arraycheck/LabAbcGuard.class" 2>&1 | grep -v "^Picked up" | tee -a "$MD"; then :
  else say "abc limit: not added (MobiVM's compiler left as it is)"; fi
}
typelimit() {   # big methods are typed with Soot's older type assigner when it can (TypeLimit.java: the newer one ran 20+ minutes on some)
  asm; mkdir -p "$W/typing"
  if jc -cp "$ASM" -d "$W/typing" "$HERE/AbcLimit.java" "$HERE/TypeLimit.java" && jc -source 8 -target 8 -cp "$RL/robovm-dist-compiler.jar" -d "$W/typing" "$HERE/typing/LabTypeGuard.java" \
     && java -cp "$ASM:$W/typing" TypeLimit "$RL/robovm-dist-compiler.jar" "$W/typing/soot/jimple/toolkits/typing/LabTypeGuard.class" 2>&1 | grep -v "^Picked up" | tee -a "$MD"; then :
  else say "type limit: not added (MobiVM's compiler left as it is)"; fi
}
ios() {
  robovm; abclimit; typelimit
  B="$W/ios"; rm -rf "$B"; mkdir -p "$B/classes" "$B/res"
  # IosGlM: the Java side's GL calls to ANGLE (Frameworks/libLabGL.dylib, OpenGL ES through Metal): IosGl and IosGlBase
  # again, bound to that library instead of Apple's OpenGLES (lab.droid.ios.IosAngle picks one when the app starts)
  GLM="$W/glm/lab/droid/ios"; rm -rf "$W/glm"; mkdir -p "$GLM"; IG="$HERE/runtime/ios/lab/droid/ios"
  # perl, not sed: macOS's sed has no \b, so the copies kept their old names and the iPhone build stopped (Dec 29)
  perl -pe 's/\bIosGlBase\b/IosGlBaseM/g; s/\@Library\("OpenGLES"\)/\@Library("LabGL")/' "$IG/IosGlBase.java" > "$GLM/IosGlBaseM.java"
  perl -pe 's/\bIosGlBase\b/IosGlBaseM/g; s/\bIosGl\b/IosGlM/g; s/\@Library\("OpenGLES"\)/\@Library("LabGL")/' "$IG/IosGl.java" > "$GLM/IosGlM.java"
  grep -q "class IosGlM " "$GLM/IosGlM.java" || { say "IosGlM: the renamed copy didn't come out"; exit 1; }
  jc -source 8 -target 8 -bootclasspath "$RL/robovm-rt.jar" -cp "$RL/robovm-objc.jar:$RL/robovm-cocoatouch.jar" -d "$B/classes" \
     $(find "$HERE/runtime/src" "$HERE/runtime/ios" "$W/glm" -name '*.java') $(ads_src) > "$W/ios-javac.txt"
  cat "$W/ios-javac.txt"
  # the compiler's first errors go in the report, which the results branch keeps (the run's own log is out of reach)
  [ -f "$B/classes/lab/droid/ios/Main.class" ] || { say "runtime didn't compile:"; grep -A3 "error:" "$W/ios-javac.txt" | head -40 | tee -a "$MD"; exit 1; }
  ads_strip "$B/classes"
  fills "$B/classes"
  autostub "$B/classes"
  # app files: the bundle (res.json, images, assets) under droid/, Roboto at the top (UIAppFonts)
  mkdir -p "$B/res/droid"; cp -R "$W/bundle/." "$B/res/droid/"; cp "$HERE/runtime/fonts/"*.ttf "$B/res/"
  cp "$W/jdkrefs.txt" "$B/res/droid/lab-jdkrefs.txt" 2>/dev/null || true
  # HEALTH=1: a test build with the phone check (heat, battery, smoothness, touch delay; Health.java), shown on a screenshot
  case "${HEALTH:-}" in 1|true|on|yes) echo on > "$B/res/droid/lab-health.txt"; say "phone check: on (play, then take a screenshot to see the report)";; esac
  python3 "$HERE/appinfo.py" "$W/bundle/res.json" > "$W/appinfo.txt"
  IFS=$'\t' read -r LABEL VNAME VCODE ORIENT ICON USES < "$W/appinfo.txt"
  # iOS stops an app that opens the camera or microphone without saying why in Info.plist
  PRIV=""
  case ",$USES," in *,camera,*) PRIV="$PRIV<key>NSCameraUsageDescription</key><string>$LABEL uses the camera.</string>";; esac
  case ",$USES," in *,mic,*) PRIV="$PRIV<key>NSMicrophoneUsageDescription</key><string>$LABEL records sound.</string>";; esac
  # Google's iPhone ads kit: its app ID (the SDK stops the app without one), Google's SKAdNetwork ID, the tracking prompt's
  # reason when the developer asked for the prompt. The kit has Swift in it built for iOS 15 and up.
  MINOS=14.0; ADSFW=""; ADSWEAK=""; ADSLIBS=""
  if ads_on; then
    APPID=$(sed -n 's/^app=//p' "$W/bundle/lab-ads.properties")
    PRIV="$PRIV<key>GADApplicationIdentifier</key><string>$APPID</string><key>SKAdNetworkItems</key><array><dict><key>SKAdNetworkIdentifier</key><string>cstr6suwn9.skadnetwork</string></dict></array>"
    grep -q '^att=ask' "$W/bundle/lab-ads.properties" && PRIV="$PRIV<key>NSUserTrackingUsageDescription</key><string>$LABEL uses this to show ads that suit you better.</string>"
    MINOS=15.0
  fi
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
      elif ! command -v actool > /dev/null && python3 "$ROOT/ci/nomac/carwriter.py" "$W/icon/Assets.xcassets/AppIcon.appiconset" "$B/res/Assets.car" > "$W/icon/actool.log" 2>&1; then
        # no Xcode (Linux, Windows through WSL): the same icon pack, written by ci/nomac/carwriter.py
        NAMEKEY='<key>CFBundleIconName</key><string>AppIcon</string>'; say "icon: $ICON, with an asset catalog (written without Xcode)"
      else
        say "icon: $ICON (loose files; no asset catalog: $(tail -2 "$W/icon/actool.log" 2>/dev/null | tr '\n' ' '))"
      fi
      ICONS="<key>CFBundleIcons</key><dict><key>CFBundlePrimaryIcon</key><dict><key>CFBundleIconFiles</key><array><string>AppIcon60x60</string></array>$NAMEKEY</dict></dict>"
      ICONS="$ICONS<key>CFBundleIcons~ipad</key><dict><key>CFBundlePrimaryIcon</key><dict><key>CFBundleIconFiles</key><array><string>AppIcon60x60</string><string>AppIcon76x76</string><string>AppIcon83.5x83.5</string></array>$NAMEKEY</dict></dict>"
    fi
  else
    say "icon: none (the app has no launcher icon this could draw)"
  fi
  EXTRA_PLIST=$(python3 "$HERE/plistextra.py" "$W/bundle/res.json" "$W/dec/AndroidManifest.xml" 2>/dev/null || true)   # privacy prompts, link schemes, file types
  # the camera and microphone reasons from appinfo only where plistextra.py gave none (a key twice breaks the plist)
  for K in NSCameraUsageDescription NSMicrophoneUsageDescription; do
    case "$EXTRA_PLIST" in *"<key>$K</key>"*) PRIV=$(printf '%s' "$PRIV" | sed "s#<key>$K</key><string>[^<]*</string>##");; esac
  done
  case "$ORIENT" in
    portrait) OR='<string>UIInterfaceOrientationPortrait</string>';;
    landscape) OR='<string>UIInterfaceOrientationLandscapeLeft</string><string>UIInterfaceOrientationLandscapeRight</string>';;
    *) OR='<string>UIInterfaceOrientationPortrait</string><string>UIInterfaceOrientationLandscapeLeft</string><string>UIInterfaceOrientationLandscapeRight</string>';;
  esac
  # background modes (audio for media players, push, alarms and jobs) come in one list from plistextra.py
  BG=""
  BID="com.duckyisc00l.$(echo "$NAME" | tr -cd 'A-Za-z0-9' | tr A-Z a-z)"
  # an Android keyboard becomes an iPhone keyboard extension (appex.py, after the builds); the app and its extensions share an app group
  APPEX_KINDS=$(python3 -I "$HERE/appex.py" kinds "$W/bundle/res.json" 2>/dev/null || true)
  [ -n "$APPEX_KINDS" ] && say "iPhone extensions: $APPEX_KINDS"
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
<key>MinimumOSVersion</key><string>$MINOS</string>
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
$BG
$ICONS
$PRIV
$EXTRA_PLIST
</dict></plist>
X
  # the app group the app shares with its extensions, and the link its iPhone widgets open it with
  [ -n "$APPEX_KINDS" ] && { python3 -I "$HERE/appex.py" plistfix "$W/bundle/res.json" "$B/Info.plist.xml" "$BID" || say "extensions: Info.plist not updated"; }
  # a very large app (REACH_ABOVE methods, default 60,000) leaves out the classes that can never run, so MobiVM compiles
  # less: reach.py keeps every class named anywhere the app or the runtime may look one up by name (manifest, layouts and
  # other resources, META-INF/services, string constants, JNI names in native libraries, generated _Impl companions)
  # and everything those reach. Package Manager (Dec 16): 119,000 methods, mostly Google's ads library; both builds
  # were still compiling when the 40-minute limit stopped them
  AJAR="$W/app.jar"
  rr=0; python3 -I "$HERE/reach.py" "$W/app.jar" "$W/reach" --above "${REACH_ABOVE:-60000}" --jar "$W/app-reach.jar" \
    "$W/bundle" "$W/dec" "$HERE/runtime" > "$W/reach.txt" 2>&1 || rr=$?
  tail -3 "$W/reach.txt" | tee -a "$MD"   # exit 3: under the size, nothing left out; anything else: the whole app is built
  if [ $rr = 0 ] && [ -s "$W/app-reach.jar" ]; then AJAR="$W/app-reach.jar"; cp "$W/reach/roots.txt" "$OUT/reach-roots.txt"; fi
  # class names that differ only in case (j$/time/A and j$/time/a) overwrite each other in MobiVM's cache on a Mac's disk,
  # and the link fails (Package Manager, Dec 21): CaseFix renames one of each pair
  asm; [ -f /tmp/asm-commons-9.7.jar ] || mget org/ow2/asm/asm-commons/9.7/asm-commons-9.7.jar /tmp/asm-commons-9.7.jar || true
  mkdir -p "$W/casefix"; jc -cp "$ASM:/tmp/asm-commons-9.7.jar" -d "$W/casefix" "$HERE/CaseFix.java"
  rc=0; java -cp "$ASM:/tmp/asm-commons-9.7.jar:$W/casefix" CaseFix "$AJAR" "$W/app-case.jar" > "$W/casefix.txt" 2>&1 || rc=$?
  grep -v "^Picked up" "$W/casefix.txt" | tee -a "$MD"
  if [ $rc = 0 ] && [ -s "$W/app-case.jar" ]; then AJAR="$W/app-case.jar"; fi
  # everything the app might create by name (activities, views in layouts, reflection) must survive the tree shaker
  PKGS=$(python3 - "$AJAR" <<'P'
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
  # Metal for the translated code: MoltenVK (Vulkan) and ANGLE (OpenGL ES), each with its licence in the app
  lxfw() { [ -f "$W/lx/frameworks.xml" ] && LXFW=$(tr -d '\n' < "$W/lx/frameworks.xml")
    if [ -f "$W/lx/vulkan-on" ]; then echo "Vulkan 1.2 on MoltenVK" > "$B/res/droid/lab-vulkan.txt"; cp "$W/lx/MoltenVK-LICENSE.txt" "$B/res/droid/" 2>/dev/null || true; fi
    if [ -f "$W/lx/angle-on" ]; then cp "$W/lx/ANGLE-LICENSE.txt" "$B/res/droid/" 2>/dev/null || true; fi; return 0; }
  LXLIBS=""; SIMARCH=x86_64-simulator; SIMLX=""; [ "$(uname -m)" = arm64 ] && SIMARCH=arm64-simulator
  # on Linux (ci/nomac's tools) the Simulator app is made for Apple-chip Macs, where the translated code runs too; SIM_ARCH picks another
  [ "$(uname)" = Linux ] && SIMARCH=arm64-simulator; [ -n "${SIM_ARCH:-}" ] && SIMARCH=$SIM_ARCH
  if ls "$W/dec/lib/arm64-v8a/"*.so > /dev/null 2>&1; then
    if LX_JAR="$W/app.jar" "$ROOT/ci/natives/lx/robovm.sh" "$W/lx" "$W/dec/lib/arm64-v8a/"*.so 2>&1 | tail -3 | tee -a "$MD"; then
      LXLIBS="<lib>z</lib><lib>c++</lib>$(tr -d '\n' < "$W/lx/libs.xml")"; lxfw; sed 's/^/    /' "$W/lx/translate.txt" >> "$MD"   # zlib, libc++: names translated code binds straight to iOS
      if [ "$SIMARCH" = arm64-simulator ]; then SIMLX=1; else say "native libraries: in the iPhone build only (this Mac's Simulator is Intel)"; fi
    else say "native libraries: translation failed, the app is built without them"; fi
  elif ls "$W/dec/lib/armeabi-v7a/"*.so > /dev/null 2>&1; then
    # 32-bit only: the shim on its own (no 64-bit libraries) plus the recompiled 32-bit libraries
    if LX_GL_SCAN="$(ls "$W/dec/lib/armeabi-v7a/"*.so | tr '\n' ' ')" "$ROOT/ci/natives/lx/robovm.sh" "$W/lx" 2>&1 | tail -3 | tee -a "$MD" && A32_JAR="$W/app.jar" "$ROOT/ci/natives/a32/robovm.sh" "$W/a32" "$W/dec/lib/armeabi-v7a/"*.so 2>&1 | tail -3 | tee -a "$MD"; then
      LXLIBS="<lib>z</lib><lib>c++</lib>$(tr -d '\n' < "$W/lx/libs.xml")$(tr -d '\n' < "$W/a32/libs.xml")"; lxfw; sed 's/^/    /' "$W/a32/a32.txt" >> "$MD" 2>/dev/null || true
      if [ "$SIMARCH" = arm64-simulator ]; then SIMLX=1; else say "native libraries: in the iPhone build only (this Mac's Simulator is Intel)"; fi
    else say "32-bit native libraries: recompiling failed, the app is built without them"; fi
  fi
  # an app whose own Java code draws with OpenGL ES (GLSurfaceView, EGL14) and has no native code: ANGLE all the same
  if [ ! -f "$W/lx/angle-on" ] && [ "${LX_ANGLE:-}" != 0 ] && unzip -p "$W/app.jar" 2>/dev/null | grep -aqE 'android/opengl/(GLSurfaceView|EGL14|GLES[0-9]+)|javax/microedition/khronos/egl'; then
    ANG="${LX_ANGLE_DIR:-$HOME/.cache/lx-angle}"
    bash "$ROOT/ci/natives/lx/angle/fetch.sh" "$ANG" 2>&1 | tail -1 | tee -a "$MD" || true
    if [ -f "$ANG/arm64/libLabGL.dylib" ] && [ -f "$ANG/arm64-simulator/libLabGL.dylib" ]; then
      for a in arm64 arm64-simulator; do mkdir -p "$W/lx/$a"; cp "$ANG/$a/libLabGL.dylib" "$W/lx/$a/"; done
      touch "$W/lx/angle-on"; cp "$ANG/LICENSE-ANGLE.txt" "$W/lx/ANGLE-LICENSE.txt"; lxfw; say "the app's Java side draws with OpenGL ES: through Metal (ANGLE)"
    fi
  fi
  if ads_on; then
    if bash "$ROOT/ci/ads/ios.sh" "$W/gma" > "$OUT/ads-ios.log" 2>&1 && [ -f "$W/gma/libs.xml" ]; then
      tail -1 "$OUT/ads-ios.log" | tee -a "$MD"; echo "kit=1" >> "$B/res/droid/lab-ads.properties"
      ADSLIBS=$(tr -d '\n' < "$W/gma/libs.xml"); ADSFW=$(tr -d '\n' < "$W/gma/frameworks.xml"); ADSWEAK=$(tr -d '\n' < "$W/gma/weak.xml")
      [ -f "$W/gma/PrivacyInfo.xcprivacy" ] && [ ! -f "$B/res/PrivacyInfo.xcprivacy" ] && cp "$W/gma/PrivacyInfo.xcprivacy" "$B/res/"
      say "ads: Google's iPhone ads kit $(cat "$W/gma/version" 2>/dev/null) linked in"
    else say "ads: Google's iPhone ads kit couldn't be prepared, so the app is built without it (its ads won't show)"
      grep -E "error|Error|fatal" "$OUT/ads-ios.log" | head -15 | tee -a "$MD"; fi
  fi
  # licences of what goes into the app besides the app itself: the runtime (MIT), MobiVM's libraries and Roboto
  # (Apache 2.0, with their NOTICE files), and when used the ThreeTen backport, Google's ads kit and MoltenVK
  NOTES=(lab="$ROOT/LICENSE" roboto mobivm="$RVM")
  unzip -Z1 "$W/app.jar" 2>/dev/null | grep -q '^org/threeten/bp/' && NOTES+=(threetenbp)
  ads_on && NOTES+=(gma="$W/gma/Licenses")
  [ -f "$B/res/droid/MoltenVK-LICENSE.txt" ] && { NOTES+=(moltenvk="$B/res/droid/MoltenVK-LICENSE.txt"); }
  python3 -I "$ROOT/ci/notices/notices.py" "$B/res/droid/licenses" "${NOTES[@]}" 2>&1 | tee -a "$MD" || true
  rm -f "$B/res/droid/MoltenVK-LICENSE.txt"
  # aggressive tree shaker by default (Dec 22): the test app 23.2 -> 17.5 MB and AntennaPod 48.2 -> 42.4 MB, both
  # passing every Simulator step; TREESHAKER=conservative (route-droid input treeshaker) keeps more code
  # but conservative for apps with translated native code: that code finds Java classes, methods and fields by name
  # (JNI FindClass / GetMethodID), which the aggressive shaker can't see (Unity lost java.util.Scanner, Dec 22)
  TS="${TREESHAKER:-aggressive}"; if [ -z "${TREESHAKER:-}" ] && [ -n "$LXLIBS" ]; then TS=none; say "tree shaker: off (native code looks Java up by name)"; fi
  # (conservative wasn't enough: it still drops methods nothing in Java calls, and Unity's C# reached
  # Locale.toLanguageTag and Locale.getScript by name through JNI, Dec 22; force-linking a class keeps the class only)
  # native code (Unity's C# through AndroidJavaObject) also calls everyday Java classes by name, so for those apps they
  # are kept whole (Capybara, Dec 22: Locale.toLanguageTag was gone, and the game's language lookup failed)
  # each tree-shaker mode gets its own compiled-class cache: a class compiled while the shaker cut methods from it
  # came back from the cache without them when the shaker was off (Bouncing Orb, Dec 22: Locale.getScript missing)
  RVMCACHE="$HOME/.robovm/cache"; [ "$TS" != aggressive ] && RVMCACHE="$HOME/.robovm/cache/ts-$TS"; mkdir -p "$RVMCACHE"
  # the cache keeps app classes compiled against the runtime's classes as they were: when a runtime class gains or loses
  # a field or a method, those places move, and a cached class reads the wrong field (Horse Poker, Dec 28: a String
  # where its Map was, "String does not implement Map" at start-up). The shape of the runtime's classes (LayoutPrint.java)
  # is kept beside the cache, and a new shape empties it (this mode's part only; method bodies don't count)
  asm; mkdir -p "$W/layout"; jc -cp "$ASM" -d "$W/layout" "$HERE/LayoutPrint.java"
  LAYOUT=$(java -cp "$ASM:$W/layout" LayoutPrint "$B/classes" "$RL/robovm-rt.jar" 2>/dev/null | grep -v "^Picked up" | cut -d' ' -f1)
  if [ -n "$LAYOUT" ] && [ "$(cat "$RVMCACHE/lab-layout.txt" 2>/dev/null)" != "$LAYOUT" ]; then
    [ -f "$RVMCACHE/lab-layout.txt" ] && say "compiled-class cache: the runtime's classes changed shape, so every class is compiled anew"
    find "$RVMCACHE" -mindepth 1 -maxdepth 1 ! -name 'ts-*' -exec rm -rf {} + 2>/dev/null || true
    echo "$LAYOUT" > "$RVMCACHE/lab-layout.txt"
  fi
  JKEEP=""; [ -n "$LXLIBS" ] && JKEEP="<pattern>java.lang.*</pattern><pattern>java.util.*</pattern><pattern>java.io.*</pattern><pattern>java.text.*</pattern><pattern>java.nio.*</pattern><pattern>java.net.*</pattern><pattern>com.google.androidgamesdk.SwappyDisplayManager</pattern>"
  cat > "$B/robovm.xml" <<X
<config>
  <executableName>\${app.executable}</executableName>
  <mainClass>lab.droid.ios.Main</mainClass>
  <os>ios</os><target>ios</target>
  <iosInfoPList>Info.plist.xml</iosInfoPList>
  <treeShaker>$TS</treeShaker>
  <resources><resource><directory>res</directory><skipPngCrush>true</skipPngCrush></resource></resources>
  <forceLinkClasses>
    <pattern>android.**</pattern><pattern>dalvik.**</pattern><pattern>java.util.Scanner</pattern><pattern>javax.microedition.khronos.**</pattern><pattern>lab.droid.**</pattern><pattern>lab.Compat</pattern>
    $PKGS $JKEEP
    <!-- Android's XML pull parser and writer are found by name (android.util.Xml) -->
    <pattern>org.kxml2.io.**</pattern>
    <!-- AndroidX WebKit finds the web view's support hook by name -->
    <pattern>org.chromium.support_lib_glue.**</pattern>
    <pattern>com.android.okhttp.HttpHandler</pattern><pattern>com.android.okhttp.HttpsHandler</pattern><pattern>com.android.org.conscrypt.**</pattern>
    <!-- the default KeyStore type is BKS (an empty one backs every TLS context): its provider is found by name -->
    <pattern>com.android.org.bouncycastle.jcajce.provider.keystore.**</pattern>
    <!-- Bouncy Castle's ciphers, digests, MACs and key factories (password-based AES, PKCS12, ...) are also found by name,
         as Android's built-in "BC" provider has them -->
    <pattern>com.android.org.bouncycastle.jcajce.provider.symmetric.**</pattern><pattern>com.android.org.bouncycastle.jcajce.provider.digest.**</pattern>
    <pattern>com.android.org.bouncycastle.jcajce.provider.asymmetric.**</pattern>
    <!-- certificate checks (CertPathValidator/CertPathBuilder PKIX, CertStore Collection) are also found by name -->
    <pattern>com.android.org.bouncycastle.jce.provider.*</pattern>
    <!-- the certificate check's blacklist test hashes keys through a digest factory it also finds by name (without it
         every HTTPS connection that Java code makes fails its certificate check) -->
    <pattern>com.android.org.bouncycastle.crypto.digests.AndroidDigestFactory*</pattern>
  </forceLinkClasses>
  <frameworks>
    <framework>UIKit</framework><framework>QuartzCore</framework><framework>CoreGraphics</framework><framework>CoreText</framework>
    <framework>UserNotifications</framework><framework>AVFoundation</framework><framework>AudioToolbox</framework><framework>MediaPlayer</framework>
    <framework>OpenGLES</framework><framework>CoreLocation</framework><framework>CoreMotion</framework><framework>SafariServices</framework><framework>StoreKit</framework><framework>MapKit</framework><framework>Photos</framework>$ADSFW${LXFW:-}
  </frameworks>
  <weakFrameworks><framework>PhotosUI</framework><framework>AuthenticationServices</framework><framework>LocalAuthentication</framework><framework>MessageUI</framework><framework>Contacts</framework><framework>ContactsUI</framework><framework>EventKit</framework><framework>EventKitUI</framework><framework>Speech</framework><framework>BackgroundTasks</framework><framework>CoreHaptics</framework>$ADSWEAK</weakFrameworks>
  <libs><lib>sqlite3</lib><!--lx-->$ADSLIBS</libs>
</config>
X
  BID="com.duckyisc00l.$(echo "$NAME" | tr -cd 'A-Za-z0-9' | tr A-Z a-z)"
  printf 'app.version=%s\napp.id=%s\napp.mainclass=lab.droid.ios.Main\napp.executable=%s\napp.build=%s\napp.name=%s\n' "$VNAME" "$BID" "$NAME" "$VCODE" "$NAME" > "$B/robovm.properties"
  cd "$B"
  RCP="classes:$AJAR:$RL/robovm-objc.jar:$RL/robovm-cocoatouch.jar"
  # libGDX's own native code, already translated by lx above, does the same job as libGDX's iOS libraries; those old
  # .a files have no Apple-chip Simulator slice and pull in ObjectAL (OpenAL, gone from current iOS SDKs), so they're
  # left out when the translated ones are there (Pixel Wheels, libGDX 1.9.14: both builds failed to link)
  if [ -f "$W/gdx.txt" ] && [ -n "$SIMLX" ] && grep -q "libgdx" "$W/lx/translate.txt" 2>/dev/null; then
    say "libGDX: its native code is the app's own, translated (libGDX's iOS libraries not needed)"; rm -f "$W/gdx.txt"
  fi
  if [ -f "$W/gdx.txt" ]; then   # libGDX's iOS native libraries (their jars carry the .a files and link settings)
    read -r GV GLIBS < "$W/gdx.txt"; mkdir -p "$W/gdx"
    for lib in $GLIBS; do
      case "$lib" in libgdx.so) a=gdx-platform;; libgdx-*.so) e=${lib#libgdx-}; a=gdx-${e%.so}-platform;; *) continue;; esac
      j="$W/gdx/$a-$GV-natives-ios.jar"
      [ -f "$j" ] || mvn_get "com/badlogicgames/gdx/$a/$GV/$a-$GV-natives-ios.jar" -o "$j" || { say "libGDX: no iOS library $a $GV"; rm -f "$j"; continue; }
      RCP="$RCP:$j"; say "libGDX: linked $a $GV (iOS)"
    done
  fi
  # a MobiVM build gets RVM_LIMIT seconds (default 40 min). Near the end, what it is busy with (linker, compiler, dsymutil)
  # goes to robovm-slow-WHICH.txt with a 5-second sample of the busiest one; then it is stopped. EVMap (MapLibre) took 111
  # min for the Simulator build and then sat in dsymutil until the batch's Mac job was cancelled (Dec 15)
  # MobiVM's own default heap is 2 GB. Package Manager's builds (Dec 16) sat at that ceiling for 100 minutes each with
  # one core busy out of three, the sign of a compiler spending its time collecting garbage: give it 60% of the Mac's
  # memory (an Apple-chip runner has 7 GB, an Intel one 14). The GC log and a count of compiled classes every 10
  # minutes (robovm-progress-WHICH.txt) show how a long build is going
  if [ -z "${JVM_MX:-}" ]; then
    mem=$(sysctl -n hw.memsize 2>/dev/null || awk '/MemTotal/ {print $2 * 1024}' /proc/meminfo 2>/dev/null || echo 0)
    # but on a 7 GB Apple-chip runner that left too little beside the Simulator and the linker: twice (LibreOffice
    # Viewer, Capybara Adventure, Dec 16 and 21) the runner was killed mid-build with nothing saved, so 45% there
    pct=60; [ "$mem" -lt 10737418240 ] && pct=45
    mx=$(( mem * pct / 100 / 1048576 )); [ "$mx" -lt 2048 ] && mx=2048; export JVM_MX="${mx}m"
  fi
  say "MobiVM heap: $JVM_MX"
  rvm_timed() {
    local which=$1 lim=${RVM_LIMIT:-2400}; shift
    touch "$W/rvm-start-$which"
    JVM_OPTS="${JVM_OPTS:-} -Xlog:gc:file=$OUT/robovm-gc-$which.log:uptime" "$@" & local p=$!
    ( while sleep 600; do
        # what MobiVM's main thread is doing (its top frames), for a build that runs long with nothing compiling
        jp=$(pgrep -P "$p" java 2>/dev/null | head -1); [ -n "$jp" ] && { echo "== $(date -u +%H:%M) main thread"; jcmd "$jp" Thread.print 2>/dev/null | awk '/^"main"/{f=1} f&&/^$/{exit} f' | head -14; } >> "$OUT/robovm-progress-$which.txt"
        echo "$(date -u +%H:%M) $(find "$RVMCACHE" -name '*.class.o' -newer "$W/rvm-start-$which" 2>/dev/null | wc -l | tr -d ' ') classes compiled; java heap after the last collection: $(tail -1 "$OUT/robovm-gc-$which.log" 2>/dev/null | grep -oE '[0-9]+M->[0-9]+M\([0-9]+M\)' | tail -1)"; done >> "$OUT/robovm-progress-$which.txt" ) & local pg=$!
    ( sleep "$lim"; { date; ps -axo pid,ppid,etime,pcpu,rss,command | grep -E 'ld|clang|dsymutil|llc|opt|java|lipo|ar ' | grep -v grep | cut -c1-260
        b=$(ps -axo pid,pcpu,command | grep -E '/ld |ld64|dsymutil|clang|llc' | grep -v grep | sort -k2 -nr | awk 'NR==1{print $1}')
        [ -n "$b" ] && sample "$b" 5 -mayDie 2>/dev/null | awk '/Sort by top of stack/{f=1} f' | head -30
        jp=$(pgrep -P "$p" java 2>/dev/null | head -1); [ -n "$jp" ] && { echo "== MobiVM's Java threads"; jcmd "$jp" Thread.print 2>/dev/null | grep -vE '^\s+- (locked|waiting|parking)' | head -250; }; } > "$OUT/robovm-slow-$which.txt" 2>&1
      say "MobiVM $which build: still going after $lim s, stopped (see robovm-slow-$which.txt)"
      pkill -TERM -P "$p" 2>/dev/null; kill -TERM "$p" 2>/dev/null; sleep 20
      pkill -KILL -P "$p" 2>/dev/null; kill -KILL "$p" 2>/dev/null; pkill -KILL -x dsymutil 2>/dev/null; pkill -KILL -x ld 2>/dev/null
      # files MobiVM was writing when stopped may be cut short: drop the last few minutes' worth, so a later run (which
      # gets this cache back) compiles those classes again and keeps the rest
      find "$RVMCACHE" -type f -mmin -4 -delete 2>/dev/null ) &
    local w=$!; wait "$p"; local r=$?; kill "$w" "$pg" 2>/dev/null; wait "$w" "$pg" 2>/dev/null; return $r
  }
  # without a Mac, a class newer than the SDK stubs here (iOS 16.5) stops the link: name it in the stubs and link again
  newer() { [ "$(uname)" = Linux ] && grep -q 'undefined symbol: _\?OBJC_CLASS_' "$2" && python3 -I "$ROOT/ci/nomac/newer.py" "$(xcrun -sdk "$1" --show-sdk-path)" "$2" | tee -a "$MD"; return ${PIPESTATUS[0]}; }
  set +e
  t0=$(date +%s)
  sed "s|<!--lx-->|${SIMLX:+$LXLIBS}|" robovm.xml > robovm-sim.xml; sed "s|<!--lx-->|$LXLIBS|" robovm.xml > robovm-ipa.xml
  # an app with extensions: the Simulator build carries the app group in the program (the Simulator reads it there)
  if [ -n "$APPEX_KINDS" ]; then
    python3 -I -c "import plistlib,sys; plistlib.dump({'com.apple.security.application-groups': ['group.' + sys.argv[2]]}, open(sys.argv[1], 'wb'))" Entitlements.plist "$BID"
    sed -i.bak "s|<iosInfoPList>Info.plist.xml</iosInfoPList>|<iosInfoPList>Info.plist.xml</iosInfoPList><iosEntitlementsPList>Entitlements.plist</iosEntitlementsPList>|" robovm-sim.xml
  fi
  [ -n "$LXLIBS" ] && ln -sfn arm64-simulator "$W/lx/current"; [ -n "$LXLIBS" ] && [ -d "$W/a32/arm64" ] && ln -sfn arm64-simulator "$W/a32/current"
  [ -n "$ADSLIBS" ] && ln -sfn simulator "$W/gma/current"
  # the ads kit's Swift parts link against the Swift libraries of Xcode's toolchain and the SDK (clang reads LIBRARY_PATH)
  ADSLP_SIM=""; ADSLP_IPA=""; [ -n "$ADSLIBS" ] && { ADSLP_SIM=$(cat "$W/gma/simulator/swiftpath"); ADSLP_IPA=$(cat "$W/gma/arm64/swiftpath"); }
  if [ -n "${NOSIM:-}" ]; then   # no Mac (Linux, or Windows through WSL): there is no Simulator to build for
    rc=0; : > "$OUT/robovm-sim.log"; say "Simulator build: skipped (no Mac here; the iPhone build is the one that matters)"
  else
  LP0="${LIBRARY_PATH:-}"; [ -n "$ADSLP_SIM" ] && export LIBRARY_PATH="$ADSLP_SIM${LP0:+:$LP0}"
  python3 -I "$HERE/keepclasses.py" before "$RVMCACHE" "$SIMARCH" classes "$AJAR" | tee -a "$MD" || true
  rvm_timed sim "$RVM/bin/robovm" -cache "$RVMCACHE" -properties robovm.properties -config robovm-sim.xml -os ios -arch $SIMARCH -cp "$RCP" -d "$OUT/sim-app/$NAME.app" > "$OUT/robovm-sim.log" 2>&1
  rc=$?
  if [ $rc != 0 ] && newer iphonesimulator "$OUT/robovm-sim.log"; then rvm_timed sim "$RVM/bin/robovm" -cache "$RVMCACHE" -properties robovm.properties -config robovm-sim.xml -os ios -arch $SIMARCH -cp "$RCP" -d "$OUT/sim-app/$NAME.app" > "$OUT/robovm-sim.log" 2>&1; rc=$?; fi
  # MobiVM's compiler sometimes crashes inside its LLVM binding (SIGSEGV in LLVMJNI LongArray_get, exit 134: Unity Horse
  # Poker, Horus, LabCheck Dec 28); what it compiled is in the cache, so a second try carries on from there
  if [ $rc = 134 ] || grep -q "A fatal error has been detected by the Java Runtime" "$OUT/robovm-sim.log" 2>/dev/null; then say "sim build: MobiVM crashed (exit $rc), trying again"; cp "$OUT/robovm-sim.log" "$OUT/robovm-sim.log.crash" 2>/dev/null; find "$RVMCACHE" -type f -mmin -2 -delete 2>/dev/null   # (files it was writing may be cut short)
    rvm_timed sim "$RVM/bin/robovm" -cache "$RVMCACHE" -properties robovm.properties -config robovm-sim.xml -os ios -arch $SIMARCH -cp "$RCP" -d "$OUT/sim-app/$NAME.app" > "$OUT/robovm-sim.log" 2>&1; rc=$?; fi
  say "Simulator build: exit $rc in $(( $(date +%s) - t0 )) s"
  # (a link that failed comes after all the compiling, so the next try needn't compile again)
  { [ $rc = 0 ] || grep -q "linker command failed" "$OUT/robovm-sim.log"; } && ! grep -q "^Usage: robovm" "$OUT/robovm-sim.log" && python3 -I "$HERE/keepclasses.py" after "$RVMCACHE" "$SIMARCH" classes "$AJAR"
  fi
  [ -d "$OUT/sim-app/$NAME.app" ] && dotfiles "$OUT/sim-app/$NAME.app"
  [ -d "$OUT/sim-app/$NAME.app" ] && labgl "$OUT/sim-app/$NAME.app" "$SIMARCH"
  [ -n "$APPEX_KINDS" ] && [ -d "$OUT/sim-app/$NAME.app" ] && python3 -I "$HERE/appex.py" inject "$W/bundle/res.json" "$OUT/sim-app/$NAME.app" "$BID" "$W/appex.entitlements" 2>&1 | tee -a "$MD" \
    && [ -f "$W/appex.entitlements" ] && "$HERE/appex-sign.sh" "$OUT/sim-app/$NAME.app" "$W/appex.entitlements" > /dev/null 2>&1
  grep -E "ERROR|error:" "$OUT/robovm-sim.log" | head -20 | tee -a "$MD"
  # it stopped while setting up: the stack trace says where. An exception with no message (a NullPointerException) prints
  # the usage text with NO "robovm:" line and exit 0 (CPU Info, Dec 15), so the usage text alone is the sign
  # (the prep's read check, left out with SOOTCHECK=later: run now that it is wanted, on the iPhone runtime's classes)
  late_sootcheck() {
    [ -f "$OUT/sootcheck.md" ] && return 0; asmx; mkdir -p "$W/sootcheck"
    jc -cp "$ASMX:$RL/robovm-dist-compiler.jar" -d "$W/sootcheck" "$HERE/SootCheck.java"
    java -Xss16m -Xmx4g -cp "$ASMX:$RL/robovm-dist-compiler.jar:$W/sootcheck" SootCheck "$W/app.jar" \
      "$RL/robovm-rt.jar:$B/classes:$W/app.jar:$RL/robovm-objc.jar:$RL/robovm-cocoatouch.jar" "$OUT/sootcheck.md" 2>&1 | grep -vE "^Picked up|phantom class" | tail -3 | tee -a "$MD" || true
  }
  if grep -q "^Usage: robovm" "$OUT/robovm-sim.log"; then
    [ $rc -eq 0 ] && { rc=1; say "Simulator build: MobiVM stopped while setting up (usage text, no app)"; }
    late_sootcheck
    # every exception the JVM throws is logged (an IllegalArgumentException prints no stack trace even with -verbose)
    JVM_OPTS="-Xlog:exceptions=info:file=$OUT/robovm-sim-exceptions.log" "$RVM/bin/robovm" -verbose -cache "$RVMCACHE" -properties robovm.properties -config robovm-sim.xml -os ios -arch $SIMARCH -cp "$RCP" -d "$OUT/sim-app/$NAME.app" > "$OUT/robovm-sim-verbose.log" 2>&1
    grep -vE "phantom|^\[DEBUG\]" "$OUT/robovm-sim-verbose.log" | grep -B2 -A14 -E "Exception|Error" | head -40 | tee -a "$MD"
    grep -F -A12 -e ": $(sed -n 's/^robovm: //p' "$OUT/robovm-sim.log" | head -1)>" "$OUT/robovm-sim-exceptions.log" 2>/dev/null | head -40 | tee -a "$MD"
    grep -q "^robovm: " "$OUT/robovm-sim.log" || { echo "exceptions MobiVM threw while setting up (last 3, no message given):"; grep -E "^\[.*Exception <" "$OUT/robovm-sim-exceptions.log" | grep -E "NullPointer|IllegalArgument|IllegalState|ClassCast|IndexOutOf" | tail -3; } 2>/dev/null | tee -a "$MD"
  fi
  if [ -n "${NOIPA:-}" ]; then   # the Simulator app only (a Linux job of its own makes the IPA beside it)
    [ -d "$OUT/sim-app/$NAME.app" ] && [ "$rc" = 0 ]; return
  fi
  touch "$OUT/sim-build.done"   # a job that hands the Simulator app on doesn't have to wait for the IPA
  t0=$(date +%s)
  [ -n "$LXLIBS" ] && ln -sfn arm64 "$W/lx/current"; [ -n "$LXLIBS" ] && [ -d "$W/a32/arm64" ] && ln -sfn arm64 "$W/a32/current"
  [ -n "$ADSLIBS" ] && ln -sfn arm64 "$W/gma/current"
  [ -n "$ADSLP_IPA" ] && export LIBRARY_PATH="$ADSLP_IPA${LP0:+:$LP0}"
  python3 -I "$HERE/keepclasses.py" before "$RVMCACHE" arm64 classes "$AJAR" | tee -a "$MD" || true
  rvm_timed ipa "$RVM/bin/robovm" -cache "$RVMCACHE" -properties robovm.properties -config robovm-ipa.xml -os ios -arch arm64 -skipsign -createipa -cp "$RCP" -d "$OUT/ipa" > "$OUT/robovm-ipa.log" 2>&1
  rc2=$?
  if [ $rc2 != 0 ] && newer iphoneos "$OUT/robovm-ipa.log"; then rvm_timed ipa "$RVM/bin/robovm" -cache "$RVMCACHE" -properties robovm.properties -config robovm-ipa.xml -os ios -arch arm64 -skipsign -createipa -cp "$RCP" -d "$OUT/ipa" > "$OUT/robovm-ipa.log" 2>&1; rc2=$?; fi
  # MobiVM's compiler sometimes crashes inside its LLVM binding (SIGSEGV in LLVMJNI LongArray_get, exit 134: Unity Horse
  # Poker, Horus, LabCheck Dec 28); what it compiled is in the cache, so a second try carries on from there
  if [ $rc2 = 134 ] || grep -q "A fatal error has been detected by the Java Runtime" "$OUT/robovm-ipa.log" 2>/dev/null; then say "ipa build: MobiVM crashed (exit $rc2), trying again"; cp "$OUT/robovm-ipa.log" "$OUT/robovm-ipa.log.crash" 2>/dev/null; find "$RVMCACHE" -type f -mmin -2 -delete 2>/dev/null   # (files it was writing may be cut short)
    rvm_timed ipa "$RVM/bin/robovm" -cache "$RVMCACHE" -properties robovm.properties -config robovm-ipa.xml -os ios -arch arm64 -skipsign -createipa -cp "$RCP" -d "$OUT/ipa" > "$OUT/robovm-ipa.log" 2>&1; rc2=$?; fi
  say "iPhone build: exit $rc2 in $(( $(date +%s) - t0 )) s"
  grep -q "^Usage: robovm" "$OUT/robovm-ipa.log" && [ $rc2 -eq 0 ] && { rc2=1; say "iPhone build: MobiVM stopped while setting up (usage text, no IPA)"; }
  grep -q "^Usage: robovm" "$OUT/robovm-ipa.log" && late_sootcheck
  { [ $rc2 = 0 ] || grep -q "linker command failed" "$OUT/robovm-ipa.log"; } && python3 -I "$HERE/keepclasses.py" after "$RVMCACHE" arm64 classes "$AJAR"
  for f in "$OUT"/ipa/*.ipa; do [ -f "$f" ] && { dotfiles "$f"; labgl "$f" arm64; }; done
  if [ -n "$APPEX_KINDS" ]; then for f in "$OUT"/ipa/*.ipa; do [ -f "$f" ] && APPEX_SIGN="$HERE/appex-sign.sh" python3 -I "$HERE/appex.py" inject "$W/bundle/res.json" "$f" "$BID" "$W/appex.entitlements" 2>&1 | tee -a "$MD"; done; fi
  # MobiVM puts the binary's debug symbols in the IPA (Symbols/, for App Store crash reports): a quarter of the
  # download that installing never uses. They go next to it as NAME-symbols.zip instead (AntennaPod: 14 of 57 MB, Dec 22)
  for f in "$OUT"/ipa/*.ipa; do [ -f "$f" ] && python3 -I - "$f" "$OUT/ipa/$NAME-symbols.zip" <<'PY2' | tee -a "$MD"; done
import sys, zipfile, os
ipa, sym = sys.argv[1], sys.argv[2]
with zipfile.ZipFile(ipa) as z: names = z.namelist()
moved = [n for n in names if n.startswith("Symbols/")]
if moved:
    tmp = ipa + ".tmp"
    with zipfile.ZipFile(ipa) as z, zipfile.ZipFile(tmp, "w", zipfile.ZIP_DEFLATED) as o, zipfile.ZipFile(sym, "w", zipfile.ZIP_DEFLATED) as s:
        for i in z.infolist():
            (s if i.filename.startswith("Symbols/") else o).writestr(i, z.read(i.filename))
    before = os.path.getsize(ipa); os.replace(tmp, ipa)
    print(f"IPA: debug symbols moved out to {os.path.basename(sym)} ({before/1e6:.1f} MB -> {os.path.getsize(ipa)/1e6:.1f} MB)")
PY2
  grep -E "ERROR|error:" "$OUT/robovm-ipa.log" | head -20 | tee -a "$MD"
  set -e
  ls -la "$OUT/ipa" 2>/dev/null | tee -a "$MD" || true
  [ "$rc" = 0 ] && [ "$rc2" = 0 ]
}

labgl() {   # ANGLE (OpenGL ES on Metal, ci/natives/lx/angle) into Frameworks/ of the Simulator app ($1 = .app folder,
  # $2 = arm64-simulator) or the IPA ($1 = .ipa file, $2 = arm64): lx_egl.c and lab.droid.ios.IosAngle open it from there
  local L="$W/lx/$2/libLabGL.dylib"; [ -f "$L" ] || return 0
  python3 -I - "$L" "$1" <<'PY2' | tee -a "$MD"
import os, sys, shutil, zipfile
lib, dst = sys.argv[1:3]
if dst.endswith(".ipa"):
    with zipfile.ZipFile(dst) as z:
        names = z.namelist()
    app = next((n.split("/")[1] for n in names if n.startswith("Payload/") and n.split("/")[1].endswith(".app")), None)
    n = f"Payload/{app}/Frameworks/libLabGL.dylib"
    if app and n not in names:
        with zipfile.ZipFile(dst, "a", zipfile.ZIP_DEFLATED) as z:
            z.write(lib, n)
else:
    os.makedirs(os.path.join(dst, "Frameworks"), exist_ok=True); shutil.copy2(lib, os.path.join(dst, "Frameworks", "libLabGL.dylib"))
print(f"OpenGL ES through Metal: libLabGL.dylib ({os.path.getsize(lib) // 1024} KB) in {os.path.basename(dst)}")
PY2
}

dotfiles() {   # RoboVM's resource copy leaves out names that start with a dot (Godot keeps its exported scenes in
  # assets/.godot/): put back whatever it dropped, in the Simulator app ($1 = .app folder) or the IPA ($1 = .ipa file)
  local R="$B/res" n; n=$(cd "$R" && find . -name '.*' ! -name . | wc -l)
  [ "$n" -gt 0 ] || return 0
  python3 -I - "$R" "$1" <<'PY2' | tee -a "$MD"
import os, sys, shutil, zipfile
res, dst = sys.argv[1], sys.argv[2]
files = []
for d, dirs, fs in os.walk(res):
    rel = os.path.relpath(d, res)
    hidden = any(p.startswith(".") for p in rel.split(os.sep) if p != ".")
    for f in fs:
        if hidden or f.startswith("."):
            files.append(os.path.normpath(os.path.join(rel, f)))
added = 0
if dst.endswith(".ipa"):
    with zipfile.ZipFile(dst) as z:
        names = set(z.namelist())
    app = next((n.split("/")[1] for n in names if n.startswith("Payload/") and n.split("/")[1].endswith(".app")), None)
    if app:
        with zipfile.ZipFile(dst, "a", zipfile.ZIP_DEFLATED) as z:
            for f in files:
                n = f"Payload/{app}/{f}"
                if n not in names:
                    z.write(os.path.join(res, f), n); added += 1
else:
    for f in files:
        t = os.path.join(dst, f)
        if not os.path.exists(t):
            os.makedirs(os.path.dirname(t), exist_ok=True); shutil.copy2(os.path.join(res, f), t); added += 1
print(f"files whose names start with a dot: {len(files)}, {added} put back in {os.path.basename(dst)}")
PY2
}

aifill() {   # optional: an AI model writes the missing Android members the headless run called (AI_SPEC, key in AI_API_KEY)
  local AJ; AJ=$(android_jar); robovm
  rm -rf "$W/fill" "$OUT/ai-fill"
  python3 "$HERE/aifill.py" --spec "${AI_SPEC:-off}" --tsv "$OUT/autostub.tsv" --console "$OUT/headless-console.log" \
    --app-jar "$W/app.jar" --rt "$W/rt-plain" --android-jar "$AJ" --robovm-rt "$RL/robovm-rt.jar" --out "$W/fill" \
    --report "$OUT/ai-fill.md" --json "$OUT/ai-fill.json" --app "$NAME" | tee -a "$MD"
  [ -d "$W/fill/src" ] && cp -R "$W/fill/src" "$OUT/ai-fill" || true
}
gaps() { python3 -I "$HERE/gaps.py" "$OUT" "$@" | tee -a "$MD"; }   # the missing-parts report: gaps.md, gaps.json

case "$MODE" in
  prep) prep;; headless) headless;; ios) ios;; aifill) aifill;; gaps) gaps;; gaps-ios) gaps --add-ios;;
  all) prep; headless; ios;;
  *) echo "mode: prep|headless|ios|all"; exit 2;;
esac
