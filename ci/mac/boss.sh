#!/bin/bash
# In the batch run, on a small Linux machine: get Macs to check the batch's apps and keep asking until they're checked.
# Usage: ci/mac/boss.sh <batch run id> "<NAME NAME ...>" [seconds to watch] [macs at once] ["runner runner ..."]
# Each request is a run of workflow mac-helper on one kind of Mac. GitHub drops a request it can't serve within 15
# minutes: then the next kind is asked. Requests still queued when all apps are done are withdrawn.
# Env: GH_TOKEN (actions: write, contents: write), GITHUB_REPOSITORY, GITHUB_REF_NAME, BOSS_MINUTES (default 240).
set -u
RUN="$1"; APPS="$2"; WAIT="${3:-45}"; MAX="${4:-3}"; read -r -a KINDS <<< "${5:-macos-26 xcode-27 macos-15}"
R="$GITHUB_REPOSITORY"; HERE="$(cd "$(dirname "$0")" && pwd)"; . "$HERE/claims.sh"
note() { echo "[$(date -u +%H:%M:%S)] $*"; }
has() { printf '%s\n' "$C" | grep -qx "$1"; }
TAG="$RUN-$(date +%s)"; T0=$(date +%s); asked=0; dropped=0; waited=0
ask() {   # one more Mac request, the next kind in turn
  local k="${KINDS[$(( asked % ${#KINDS[@]} ))]}"; asked=$((asked + 1))
  local o; if o=$(gh workflow run mac-helper.yml -R "$R" --ref "${GITHUB_REF_NAME:-main}" -f run="$RUN" -f apps="$APPS" -f wait="$WAIT" -f runner="$k" -f tag="$TAG-$asked" 2>&1); then note "asked for a $k Mac (request $asked)"
  else note "couldn't ask for a $k Mac: $(echo "$o" | tail -1)"; fi
}
mine() { gh api "repos/$R/actions/workflows/mac-helper.yml/runs?per_page=30" --jq ".workflow_runs[]|select(.display_title|contains(\"$TAG-\"))|\"\(.id) \(.status) \(.conclusion) \(.display_title)\"" 2>/dev/null; }
quit() { mine | awk '$2!="completed" {print $1}' | while read -r id; do gh api -X POST "repos/$R/actions/runs/$id/cancel" > /dev/null 2>&1; done; }
trap 'note "batch stopped: withdrawing Mac requests"; quit; exit 1' TERM INT
seen=""
while :; do
  C=$(claims); left=""; open=0
  # an app whose Linux build failed has no Simulator app: say so once, so no Mac waits for it
  jobs=$(gh api "repos/$R/actions/runs/$RUN/jobs?per_page=100" --jq '.jobs[]|"\(.name)|\(.status)|\(.conclusion)"' 2>/dev/null)
  for N in $APPS; do
    has "done/$N" && continue; has "none/$N" && continue
    j=$(printf '%s\n' "$jobs" | grep -E "^build $N\|completed\|" | tail -1)
    if [ -n "$j" ] && ! has "take/$N"; then
      a=$(gh api "repos/$R/actions/runs/$RUN/artifacts?name=sim-$N" --jq .total_count 2>/dev/null)
      [ "${a:-1}" = 0 ] && { claim "none/$N"; note "$N: no Simulator app came out of its Linux build (${j##*|})"; continue; }
    fi
    left="$left $N"; has "take/$N" || open=$((open + 1))
  done
  [ -z "$left" ] && break
  runs=$(mine); alive=$(printf '%s\n' "$runs" | awk '$2!="" && $2!="completed"' | wc -l); queued=$(printf '%s\n' "$runs" | awk '$2=="queued" || $2=="waiting" || $2=="pending" || $2=="requested"' | wc -l)
  while read -r id st co title; do
    [ "$st" = completed ] || continue; case " $seen " in *" $id "*) continue;; esac; seen="$seen $id"
    if [ "$co" != success ]; then dropped=$((dropped + 1)); note "a Mac request ended \"$co\" (GitHub had none free, or the Mac was lost): ${title}"; fi
  done <<< "$runs"
  # an app taken by a Mac that is gone (its run is over, the app isn't done): back in the queue
  for N in $left; do has "take/$N" || continue
    by=$(printf '%s\n' "$C" | sed -n "s|^by/$N/||p" | tail -1)
    if [ -n "$by" ] && [ "$(gh api "repos/$R/actions/runs/$by" --jq .status 2>/dev/null)" = completed ]; then
      claims | grep -qx "done/$N" || { unclaim "take/$N" "by/$N/$by"; note "$N: its Mac went away, back in the queue"; open=$((open + 1)); }
    fi; done
  want=$(( open < MAX ? open : MAX )); [ "$want" -gt 0 ] && [ "$want" -lt 2 ] && want=$(( MAX < 2 ? MAX : 2 ))   # two requests even for one app: whichever comes first
  if [ "$open" -gt 0 ]; then while [ "$alive" -lt "$want" ]; do ask; alive=$((alive + 1)); done; fi
  if [ $(( $(date +%s) - T0 )) -gt $(( ${BOSS_MINUTES:-240} * 60 )) ]; then note "out of time with$left not checked"; break; fi
  sleep 30
done
quit
ok=1
{ echo "## Simulator checks"; echo; echo "| app | result |"; echo "|---|---|"; } >> "${GITHUB_STEP_SUMMARY:-/dev/null}"
C=$(claims)
for N in $APPS; do
  if has "done/$N"; then
    b=$(git -C "$CD" fetch -q --depth 1 "$CR" "r-droid-$N-ios" && git -C "$CD" show FETCH_HEAD:sim/sim.md 2>/dev/null | head -1 | cut -c1-160)
  elif has "none/$N"; then b="no Simulator app (see its Linux build)"; ok=0; else b="not checked: no Mac came"; ok=0; fi
  echo "$N: $b"; echo "| $N | ${b//|/ } |" >> "${GITHUB_STEP_SUMMARY:-/dev/null}"
done
echo "Macs asked for: $asked, dropped by GitHub: $dropped, $(( ($(date +%s) - T0) / 60 )) min in all" | tee -a "${GITHUB_STEP_SUMMARY:-/dev/null}"
unclaim $C
[ "$ok" = 1 ]
