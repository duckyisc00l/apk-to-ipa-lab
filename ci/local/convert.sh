#!/bin/bash
# Convert an Android app to an unsigned iPhone IPA on your own PC: Linux, or Windows through WSL. No Mac, no GitHub
# Actions, no AI. The same translator as the online converter (apk-lab.yml), run here.
#   ci/local/convert.sh <app file> <out folder> [Name]      (run ci/local/setup.sh once first)
#   <app file>: APK, XAPK, APKM, APKS or AAB (the format is read from the file, so a wrong ending is fine)
#   QUICK=1 skips the test run on the Linux bench (faster; the missing-parts report then only has what the code shows)
#   AI_SPEC=claude|claude:<model>|openai:<model>|gemini:<model>|openrouter:<model>|custom:<model>@<url> with the key in
#   AI_API_KEY turns on the optional AI fill-in (Java/Kotlin apps; off unless set). The key is never written to disk.
#   OFFLINE=1 makes the app run with no internet, as a phone in airplane mode (Java/Kotlin apps; licence and sign-in
#   checks still fail, as they would offline)
# Writes <out>/<Name>.ipa, and for Java/Kotlin apps <out>/<Name>-missing-parts.md (and <Name>-report-for-developer.txt, the part one may choose to share). Lines starting "PROGRESS <0-100>"
# and "STEPS <n>" are for the apps' progress bar; on failure, "PROBLEM <title>" and "FIX <what to do>" say what went
# wrong in plain words (ci/local/explain.py, rules in ci/local/problems.json). Exit 0: IPA made; 3: this kind of app needs the online converter (the
# reason is printed on a line starting "ONLINE"); anything else: it failed (see <out>/<Name>-log.txt).
set -uo pipefail
LAB="$(cd "$(dirname "$0")/../.." && pwd)"
H="${APK2IPA_HOME:-$HOME/.apk2ipa}"
SHELLS_FROM="${SHELLS_FROM:-duckyisc00l/apk-to-ipa-lab}"
[ $# -ge 2 ] || { sed -n 2,9p "$0"; exit 2; }
SRC="$1"; DEST="$(mkdir -p "$2" && cd "$2" && pwd)"
N=$(printf '%s' "${3:-}" | tr -cd 'A-Za-z0-9' | cut -c1-24)
[ -n "$N" ] || N=$(basename "$SRC" | sed 's/\.[^.]*$//' | tr -cd 'A-Za-z0-9' | cut -c1-24)
N=${N:-App}
[ -d "$H/xcode/bin" ] || { echo "Not set up yet: run $LAB/ci/local/setup.sh first"; python3 "$LAB/ci/local/explain.py" - --reason "Not set up yet: run" < /dev/null 2>/dev/null; exit 1; }
export PATH="$H/bin:$H/xcode/bin:$PATH" BUNDLE_TOOLS="$H/bundle-tools" NOSIM=1
W="$H/work/$N"; rm -rf "$W"; mkdir -p "$W/in" "$H/tmp"
LOG="$DEST/$N-log.txt"; : > "$LOG"
exec > >(tee -a "$LOG") 2>&1
T0=$(date +%s)
step() { echo "PROGRESS $1 $2"; echo "== $2"; }
online() { echo "ONLINE $*"; echo "This app can't be converted on this PC yet: $*"; echo "The online converter (GitHub Actions) handles it."; persist; exit 3; }
fail() { echo "FAILED: $*"; sleep 0.3; python3 "$LAB/ci/local/explain.py" "$LOG" --kind convert --reason "$*" 2>/dev/null; persist; exit 1; }

# The lab's scripts keep their downloads in /tmp, which Linux empties on restart: keep them in $H/tmp and link them in
CACHED="rvm d2j-lab apktool.jar android-34.jar sqlite-jdbc-*.jar slf4j-api-*.jar bcprov-*.jar asm-*.jar threetenbp-*.jar"
for f in "$H"/tmp/*; do [ -e "$f" ] || continue; b=/tmp/$(basename "$f"); [ -e "$b" ] || ln -s "$f" "$b"; done
persist() { local p f; for p in $CACHED; do for f in /tmp/$p; do
  [ -e "$f" ] && [ ! -L "$f" ] && [ ! -e "$H/tmp/$(basename "$f")" ] && mv "$f" "$H/tmp/" && ln -s "$H/tmp/$(basename "$f")" "$f"; done; done; true; }

# how many steps the progress bar counts (a web app has 5; it says so once it is known)
NSTEPS=6; [ -n "${QUICK:-}" ] && NSTEPS=5; [ -z "${QUICK:-}" ] && [ -n "${AI_SPEC:-}" ] && [ "$AI_SPEC" != off ] && NSTEPS=8
echo "STEPS $NSTEPS"
cd "$W"
step 2 "Reading $(basename "$SRC")"
[ -f "$SRC" ] || fail "no such file: $SRC"
X=$(basename "$SRC"); X=${X##*.}; [ "$X" = "$(basename "$SRC")" ] && X=apk; cp "$SRC" "$W/in/input.$X"
IN=$(ls "$W"/in/input.* | head -1)
"$LAB/ci/bundle/tools.sh" > /dev/null 2>&1 || true
python3 "$LAB/ci/bundle/bundle.py" "$IN" bundle || fail "not an Android app package (APK, XAPK, APKM, APKS or AAB)"
APK="$W/bundle/app.apk"
mkdir -p "dl/$N"; cp "$APK" "dl/$N/$N.apk"; [ -d bundle/obb ] && cp bundle/obb/* "dl/$N/" || true

step 6 "Working out what the app is built with"
python3 "$LAB/ci/detect.py" dl work | tail -3
ENGINE=$(python3 -c "import json; print(json.load(open('out/detect.json'))[0]['engine_id'])" 2>/dev/null) || fail "could not read the app"
echo "Built with: $ENGINE"

droid() {
  step 10 "Decoding the app and translating its code (Java/Kotlin on the Android-lite runtime)"
  "$LAB/ci/droid/build.sh" "$APK" "$N" "$W/out" prep || fail "the app's code could not be translated (see the log)"
  persist
  if [ -z "${QUICK:-}" ]; then
    step 35 "Test run on the Linux bench (finds the Android parts the translator lacks)"
    S=""; [ -f "$LAB/ci/droid/steps/$N.txt" ] && S="$LAB/ci/droid/steps/$N.txt";
    timeout 420 "$LAB/ci/droid/build.sh" "$APK" "$N" "$W/out" headless $S || echo "(the test run stopped early; carrying on)"
    # optional AI fill-in: a model writes the Android parts the test run called that the translator lacks. The key is
    # only in this step's environment (AI_API_KEY, kept by the Windows app on your PC); the app never runs with it.
    if [ -n "${AI_SPEC:-}" ] && [ "$AI_SPEC" != off ]; then
      step 42 "AI fill-in ($AI_SPEC) for the parts the translator lacks"
      "$LAB/ci/droid/build.sh" "$APK" "$N" "$W/out" aifill || echo "(the AI fill-in stopped; carrying on without it)"
      if ls "$W"/out/work/fill/classes/lab/* > /dev/null 2>&1; then
        step 46 "Test run again with the AI fill-in"
        cp "$W/out/headless-console.log" "$W/out/headless-console-before.log" 2>/dev/null || true
        env -u AI_API_KEY timeout 420 "$LAB/ci/droid/build.sh" "$APK" "$N" "$W/out" headless $S || true
      fi
    fi
  fi
  unset AI_API_KEY
  step 50 "Compiling for iPhone (MobiVM; the first app takes longest, later ones reuse the compiled Java library)"
  "$LAB/ci/droid/build.sh" "" "$N" "$W/out" ios || true
  persist
  IPA=$(ls "$W"/out/ipa/*.ipa 2>/dev/null | head -1)
  [ -n "$IPA" ] || fail "the iPhone compile failed (see robovm-ipa.log in $W/out)"
  step 95 "Writing the missing-parts report"
  "$LAB/ci/droid/build.sh" "" "$N" "$W/out" gaps-ios > /dev/null 2>&1 || "$LAB/ci/droid/build.sh" "" "$N" "$W/out" gaps > /dev/null 2>&1 || true
  cp "$IPA" "$DEST/$N.ipa"
  [ -f "$W/out/gaps.md" ] && cp "$W/out/gaps.md" "$DEST/$N-missing-parts.md"
  python3 "$LAB/ci/report/share.py" "$W/out" "$DEST/$N-report-for-developer.txt" > /dev/null 2>&1 || true   # what the person may choose to share
  [ -f "$W/out/ai-fill.md" ] && cp "$W/out/ai-fill.md" "$DEST/$N-ai-fill.md"
  cp "$W/out/robovm-ipa.log" "$DEST/$N-iphone-compile.log" 2>/dev/null || true
}

web() {
  echo "STEPS 5"
  step 20 "Getting the iPhone web shell"
  gh release download web-shell -p web-shell.zip -D "$W/shell" -R "$SHELLS_FROM" || fail "could not download the web shell"
  step 50 "Making the web project"
  ID=$(printf '%s' "$N" | tr 'A-Z' 'a-z')
  python3 "$LAB/ci/web/make.py" "$APK" "$(find work -mindepth 1 -maxdepth 1 -type d ! -name '*_unpack' | head -1)" proj "com.local.$ID" || fail "could not make the web project"
  step 85 "Putting it in the shell"
  python3 "$LAB/ci/fast/inject.py" "$W/shell/web-shell.zip" proj "$DEST/$N.ipa" || fail "could not make the IPA"
}

case "$ENGINE" in
  native|native-compose) droid ;;
  web-cordova|web-capacitor|web-html5) web ;;
  godot|gamemaker|love|unity|unreal) online "$ENGINE games are not converted on this PC yet" ;;
  *) online "apps built with $ENGINE need a route that only runs online or by hand" ;;
esac
persist
[ -s "$DEST/$N.ipa" ] || fail "no IPA was made"
echo "PROGRESS 100 Done"
echo "DONE $DEST/$N.ipa ($(du -h "$DEST/$N.ipa" | cut -f1), $(( $(date +%s) - T0 )) s)"
