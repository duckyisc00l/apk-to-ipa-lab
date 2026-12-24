#!/bin/bash
# On a Mac (workflow mac-helper): check finished Simulator apps of a batch run, one at a time, until none are left.
# Usage: ci/mac/crew.sh <batch run id> "<NAME NAME ...>" [seconds to watch each app]
# An app is ready when the batch run has an artifact "sim-NAME" (NAME.app.zip, *.md, robovm logs); the result goes to
# branch r-droid-NAME-ios, as before. Env: GH_TOKEN, GITHUB_REPOSITORY.
set -u
RUN="$1"; APPS="$2"; WAIT="${3:-45}"; R="$GITHUB_REPOSITORY"
HERE="$(cd "$(dirname "$0")" && pwd)"; ROOT="$(cd "$HERE/../.." && pwd)"; cd "$ROOT" || exit 1
. "$HERE/claims.sh"
has() { printf '%s\n' "$C" | grep -qx "$1"; }
note() { echo "[$(date -u +%H:%M:%S)] $*"; }
C=$(claims)
me="mac/$(date +%s)-${GITHUB_RUN_ID:-$$}"; claim "$me"; C=$(claims)
# more Macs than apps left? the ones that came later go home at once
open=0; for N in $APPS; do has "take/$N" || has "done/$N" || open=$((open + 1)); done
rank=$(printf '%s\n' "$C" | grep '^mac/' | sort | grep -nx "$me" | cut -d: -f1); busy=$(printf '%s\n' "$C" | grep -c '^take/'); done_=$(printf '%s\n' "$C" | grep -c '^done/')
free=$(( ${rank:-1} - (busy - done_) ))   # Macs busy with an app don't count as waiting
if [ "$open" = 0 ] || [ "$free" -gt "$open" ]; then note "not needed: $open app(s) left and earlier Macs have them"; unclaim "$me"; exit 0; fi
note "on duty: $(uname -m) Mac, $(sw_vers -productVersion 2>/dev/null), $(( $(sysctl -n hw.memsize) / 1073741824 )) GB; $open app(s) to check"
check() {   # one app: download, run, publish
  local N="$1" id="$2" D="$PWD/chk-$1" t0; t0=$(date +%s); rm -rf "$D"; mkdir -p "$D/dl"
  echo "::group::$N"
  gh api "repos/$R/actions/artifacts/$id/zip" > "$D/a.zip" && unzip -q "$D/a.zip" -d "$D/dl" && rm -f "$D/a.zip"
  mkdir -p "$D/app" && ditto -x -k "$D/dl/$N.app.zip" "$D/app" 2>/dev/null || unzip -q "$D/dl/$N.app.zip" -d "$D/app"
  local A; A=$(find "$D/app" -maxdepth 2 -name '*.app' -type d | head -1); rm -f "$D/dl/$N.app.zip"
  local S="no Simulator app" ST AX
  if [ -n "$A" ] && [ ! -f "$A/Info.plist" ]; then S="the Simulator app is empty (its Linux build failed)"; A=""; mkdir -p "$D/sim"; echo "SUMMARY: FAIL. $S" > "$D/sim/sim.md"; fi
  if [ -n "$A" ]; then
    ST=ci/sim/steps/$N.txt; [ -f "$ST" ] || ST=""
    AX=""; [ -n "$ST" ] && AX=$(grep -m1 -oE '^# axe: v[0-9.]+' "$ST" | cut -d' ' -f3)
    SIM_AXE_VERSION="$AX" ci/sim/run.sh "$A" "$D/sim" "$WAIT" $ST || true
    S=$(head -1 "$D/sim/sim.md" 2>/dev/null | cut -c1-120)
    xcrun simctl terminate booted "$(/usr/libexec/PlistBuddy -c 'Print :CFBundleIdentifier' "$A/Info.plist")" 2>/dev/null || true
    xcrun simctl uninstall booted "$(/usr/libexec/PlistBuddy -c 'Print :CFBundleIdentifier' "$A/Info.plist")" 2>/dev/null || true
  fi
  rm -rf "$D/app"; cp -R "$D/dl/." "$D/" 2>/dev/null; rm -rf "$D/dl"
  echo "checked on a $(uname -m) Mac ($(sw_vers -productVersion)) in $(( $(date +%s) - t0 )) s, run ${GITHUB_RUN_ID:-}" > "$D/mac.txt"
  ( cd "$D" && git init -q && git checkout -q --orphan "r-droid-$N-ios" && git add -A \
    && git -c user.name=lab-bot -c user.email=lab-bot@users.noreply.github.com commit -qm "droid ios $N (batch run $RUN)" \
    && git push -qf "$CR" "r-droid-$N-ios" ) || note "publish failed for $N"
  rm -rf "$D"; claim "done/$N"
  echo "| $N | $S | $(( $(date +%s) - t0 )) s |" >> "${GITHUB_STEP_SUMMARY:-/dev/null}"
  echo "::endgroup::"; note "$N: $S"
}
echo "| app | Simulator | time |
|---|---|---|" >> "${GITHUB_STEP_SUMMARY:-/dev/null}"
T0=$(date +%s); n=0; idle=0
while :; do
  C=$(claims); arts=$(gh api "repos/$R/actions/runs/$RUN/artifacts?per_page=100" --jq '.artifacts[]|select(.expired|not)|"\(.name) \(.id) \(.size_in_bytes)"' 2>/dev/null) || note "GitHub didn't list the finished apps this time"
  took=0; wait_=0; ready=""
  for N in $APPS; do
    has "take/$N" && continue; has "done/$N" && continue; has "none/$N" && continue
    l=$(printf '%s\n' "$arts" | awk -v n="sim-$N" '$1==n {print $3 ":" $2 ":" n}' | sort -t: -k2n | tail -1)
    if [ -n "$l" ]; then ready="$ready $l"; else wait_=1; fi
  done
  # the smallest finished app first: small games are checked in 2 to 5 minutes, a big one can hold a Mac for 15
  for l in $(printf '%s\n' $ready | sort -t: -k1n); do
    N="${l##*:sim-}"; id="${l#*:}"; id="${id%%:*}"
    claim "take/$N" || continue
    claim "by/$N/${GITHUB_RUN_ID:-0}"; check "$N" "$id"; n=$((n + 1)); took=1; break
  done
  [ "$took" = 1 ] && { idle=0; continue; }
  [ "$wait_" = 0 ] && break
  # the batch was cancelled or is over: nothing more will come
  st=$(gh api "repos/$R/actions/runs/$RUN" --jq .status 2>/dev/null); [ "$st" = completed ] && { note "the batch run has ended"; break; }
  idle=$((idle + 1)); [ "$idle" -gt 90 ] && { note "waited 45 minutes for the next app: leaving"; break; }
  sleep 30
done
unclaim "$me"; note "done: checked $n app(s) in $(( ($(date +%s) - T0) / 60 )) min"
