#!/bin/bash
# Wide survey, one runner's share: fetch each app, make it one APK, find what it is built with, and for apps built with
# Android's own Java/Kotlin views run the translator's Linux bench (prep + headless). Keeps only the small results.
#   ci/droid/wide/bench.sh <chunk.json: [{"name","src","url"}...]> <results dir>
# results/<Name>/source.txt holds key=value lines (src, url, engine, bundle, prep, headless) for wide/rank.py.
set -uo pipefail
CHUNK="$1"; RES="$2"
HERE="$(cd "$(dirname "$0")" && pwd)"; ROOT="$(cd "$HERE/../../.." && pwd)"
mkdir -p "$RES"; RES="$(cd "$RES" && pwd)"
UA="Mozilla/5.0 (X11; Linux x86_64) apk-to-ipa-lab-survey"
PREP_MIN="${PREP_MIN:-25}"
n=$(python3 -c 'import json,sys; print(len(json.load(open(sys.argv[1]))))' "$CHUNK")
for i in $(seq 0 $((n - 1))); do
  eval "$(python3 - "$CHUNK" "$i" <<'PY'
import json, shlex, sys
a = json.load(open(sys.argv[1]))[int(sys.argv[2])]
for k in ("name", "src", "url"): print(f"{k.upper()}={shlex.quote(a[k])}")
PY
)"
  echo "::group::$NAME"
  R="$RES/$NAME"; T="/tmp/wide/$NAME"; rm -rf "$R" "$T"; mkdir -p "$R" "$T/in" "$T/dl/$NAME"
  kv() { echo "$1=$2" >> "$R/source.txt"; }
  kv src "$SRC"; kv url "$URL"
  t0=$(date +%s)
  if ! curl -sSfL --retry 3 --retry-delay 5 --max-time 900 -A "$UA" -o "$T/in/input" "$URL" 2>"$R/download.log"; then
    kv download failure; echo "::endgroup::"; rm -rf "$T"; continue
  fi
  kv download success; kv size "$(stat -c %s "$T/in/input")"
  # one APK from whatever came (APK, XAPK, APKM, APKS, AAB)
  if python3 -I "$ROOT/ci/bundle/bundle.py" "$T/in/input" "$T/bundle" > "$R/bundle.md" 2> "$R/bundle.log" && [ -f "$T/bundle/app.apk" ]; then
    kv bundle success; cp "$T/bundle/app.apk" "$T/dl/$NAME/$NAME.apk"
  else
    kv bundle failure; echo "::endgroup::"; rm -rf "$T"; continue
  fi
  rm -f "$T/in/input"
  # what is it built with?
  (cd "$T" && python3 -I "$ROOT/ci/detect.py" dl work > "$R/detect.log" 2>&1)
  ENGINE=$(python3 -c 'import json,sys; r=json.load(open(sys.argv[1]))[0]; print(r.get("engine_id","?"))' "$T/out/detect.json" 2>/dev/null || echo "?")
  python3 - "$T/out/detect.json" > "$R/detect.txt" 2>/dev/null <<'PY'
import json, sys
r = json.load(open(sys.argv[1]))[0]
print("engine:", r.get("engine"), r.get("variant", ""))
print("route:", (r.get("route") or {}).get("kind"))
for x in r.get("protection", []): print("protection:", x.get("level"), x.get("name"))
PY
  kv engine "$ENGINE"
  # native libraries it ships (the native-code thread uses these counts too)
  unzip -Z1 "$T/dl/$NAME/$NAME.apk" 'lib/*' 2>/dev/null | awk -F/ '{print $3}' | sort -u > "$R/native-libs.txt" || true
  if [ "$ENGINE" = native ] || [ "$ENGINE" = native-compose ]; then
    if timeout $((PREP_MIN * 60)) "$ROOT/ci/droid/build.sh" "$T/dl/$NAME/$NAME.apk" "$NAME" "$T/out" prep > "$R/prep.log" 2>&1; then
      kv prep success
      # the usual launch steps, then a look past the first screen: up to 8 taps on its buttons, rows and tabs
      S="$T/steps.txt"; printf 'wait 3000\nshot 01-launch\ndump 01-launch\nwait 3000\nshot 02-later\nexplore 8\n' > "$S"
      [ -f "$ROOT/ci/droid/steps/$NAME.txt" ] && S="$ROOT/ci/droid/steps/$NAME.txt"
      if timeout 600 "$ROOT/ci/droid/build.sh" "$T/dl/$NAME/$NAME.apk" "$NAME" "$T/out" headless $S > "$R/headless.log" 2>&1; then kv headless success; else kv headless failure; fi
    else
      kv prep failure
    fi
    cp "$T/out/"*.md "$T/out/"*.txt "$T/out/"*.log "$R/" 2>/dev/null || true
    if [ -d "$T/out/headless" ]; then
      mkdir -p "$R/headless"; cp "$T/out/headless/"*.md "$T/out/headless/"*.txt "$R/headless/" 2>/dev/null || true
      p=$(ls "$T/out/headless/"*.png 2>/dev/null | head -1); [ -n "$p" ] && cp "$p" "$R/headless/"
      [ -f "$T/out/headless/headless.md" ] && [ -f "$T/out/work/app.jar" ] && \
        python3 -I "$ROOT/ci/droid/wide/crashcode.py" "$T/out/headless/headless.md" "$T/out/work/app.jar" "$R/crash-code.txt" || true
    fi
    # apps named on round.txt's probe: line keep their translated jar and prepared bundle (published to branch
    # r-droid-probe), so the headless run can be repeated and inspected off the runner
    case " ${PROBE:-} " in *" $NAME "*)
      if [ -f "$T/out/work/app.jar" ] && [ -d "$T/out/work/bundle" ]; then
        mkdir -p "$R/probe"; cp "$T/out/work/app.jar" "$R/probe/"; (cd "$T/out/work" && zip -qr "$R/probe/bundle.zip" bundle) || true
        [ -f "$T/out/work/gdx.txt" ] && cp "$T/out/work/gdx.txt" "$R/probe/"
      fi;;
    esac
    tail -c 200000 "$R/prep.log" > "$R/prep.tail" && mv "$R/prep.tail" "$R/prep.log"
    for f in "$R/headless.log" "$R/headless-console.log"; do [ -f "$f" ] && { tail -c 300000 "$f" > "$f.t"; mv "$f.t" "$f"; }; done
  fi
  kv seconds $(( $(date +%s) - t0 ))
  rm -rf "$T"
  echo "::endgroup::"
done
