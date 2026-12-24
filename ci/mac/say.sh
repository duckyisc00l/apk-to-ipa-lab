#!/bin/bash
# Send a script to the Mac of a running mac-session and wait for its answer.
# Usage: ci/mac/say.sh ID SCRIPT [FILE ...]   (the script finds the files in $SAY, puts what it wants back in $OUT, and the
#        lab's own files are in $LAB; its answer lands in said/ID here)   |   ci/mac/say.sh quit
# Env: LIMIT (seconds the script may take, default 900), SAID (where answers go, default ./said).
set -u
O=$(git remote get-url origin); T=$(mktemp -d); D="${SAID:-$PWD/said}"; ID="$1"; mkdir -p "$D"
if [ "$ID" = quit ]; then echo quit > "$T/id"; : > "$T/quit"; else cp "$2" "$T/run.sh"; echo "$ID" > "$T/id"; echo "${LIMIT:-900}" > "$T/limit"; shift 2; [ $# -gt 0 ] && cp -R "$@" "$T/"; fi
( cd "$T" && git init -q && git add -A && git -c user.name=lab -c user.email=lab@users.noreply.github.com commit -qm "$ID" && git push -qf "$O" HEAD:refs/heads/mac-say ) || exit 1
rm -rf "$T"; [ "$ID" = quit ] && exit 0
for i in $(seq 1 "${WAIT:-200}"); do
  git fetch -q --depth 1 "$O" +refs/heads/mac-said:refs/remotes/said 2>/dev/null
  [ "$(git log -1 --format=%s refs/remotes/said 2>/dev/null)" = "$ID" ] && { rm -rf "$D/$ID"; git archive refs/remotes/said "$ID" | tar x -C "$D"; cat "$D/$ID/out.txt"; exit 0; }
  sleep 3
done
echo "no answer yet: ask again with git fetch origin mac-said"; exit 1
