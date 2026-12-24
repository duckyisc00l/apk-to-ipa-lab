#!/bin/bash
# On a Mac (workflow mac-session): stay on and do what it is told, one small script after another, so a fault that only
# shows on a Mac can be tried ten times in the time of one round (each round otherwise waits for a new Mac and a new
# build). Commands come in as commits on branch mac-say (id, run.sh and any files), answers go out as commits on
# mac-said (<id>/out.txt and whatever the script put in $OUT). ci/mac/say.sh sends one and waits for the answer.
# Usage: ci/mac/session.sh [minutes to stay]. Env: GH_TOKEN, GITHUB_REPOSITORY, GITHUB_RUN_ID.
set -u
MIN="${1:-50}"; R="$GITHUB_REPOSITORY"; RUN="$GITHUB_RUN_ID"; HERE="$(cd "$(dirname "$0")" && pwd)"; ROOT="$(cd "$HERE/../.." && pwd)"
. "$HERE/claims.sh"
claim take/session || { echo "another Mac has this session"; exit 0; }
W=${RUNNER_TEMP:-/tmp}/session; rm -rf "$W"; mkdir -p "$W/said" "$W/work"; cd "$W/work" || exit 1
in_=$W/say.git; git init -q --bare "$in_"
( cd "$W/said" && git init -q && git checkout -q --orphan mac-said && { git pull -q --depth 1 "$CR" mac-said 2>/dev/null || true; } )
say() { cd "$W/said" && git add -A && git -c user.name=lab-bot -c user.email=lab-bot@users.noreply.github.com commit -qm "$1" --allow-empty && git push -qf "$CR" HEAD:refs/heads/mac-said; cd "$W/work"; }
echo "$RUN $(date -u +%FT%TZ) $(sw_vers -productVersion) $(uname -m) $(xcodebuild -version 2>/dev/null | head -1)" > "$W/said/on-duty.txt"; say "on duty (run $RUN)"
last=$(git ls-remote "$CR" refs/heads/mac-say | cut -f1); end=$(( $(date +%s) + MIN * 60 )); echo "on duty until $(date -u -r $end +%H:%M)"
while [ "$(date +%s)" -lt "$end" ]; do
  h=$(git ls-remote "$CR" refs/heads/mac-say 2>/dev/null | cut -f1)
  if [ -z "$h" ] || [ "$h" = "$last" ]; then sleep 4; continue; fi
  last=$h; rm -rf "$W/say"; mkdir -p "$W/say"
  git -C "$in_" fetch -q --depth 1 "$CR" "$h" && git -C "$in_" archive FETCH_HEAD | tar x -C "$W/say" || continue
  id=$(cat "$W/say/id" 2>/dev/null); [ -n "$id" ] || continue
  [ -f "$W/say/quit" ] && { echo "told to go"; break; }
  o="$W/said/$id"; rm -rf "$o"; mkdir -p "$o"; echo "== $id $(date -u +%T)"
  OUT="$o" SAY="$W/say" LAB="$ROOT" perl -e 'alarm shift; exec @ARGV or exit 127' "$(cat "$W/say/limit" 2>/dev/null || echo 900)" bash "$W/say/run.sh" > "$o/out.txt" 2>&1 < /dev/null
  echo "exit $?" >> "$o/out.txt"; tail -3 "$o/out.txt"; find "$o" -size +20M -delete; ls -dt "$W/said"/*/ | tail -n +13 | xargs rm -rf
  say "$id"
done
echo "off duty" >> "$W/said/on-duty.txt"; say "off duty"; claim done/session
