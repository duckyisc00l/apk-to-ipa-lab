#!/usr/bin/env bash
# Fast routes' first step: put the game's APK in dl/<folder>/ for ci/detect.py.
#   APK set (the one-tap converter, apk-lab): "tag/file" in this repository's releases, e.g. inbox/MyGame.apk;
#   an OBB set beside it (OBB=tag/file.zip) is unpacked next to the APK.
#   APK blank: the old way, ci/scout.py downloads the newest APK release of $REPO (owner/repo).
set -euo pipefail
if [ -n "${APK:-}" ]; then
  D="dl/${NAME:-game}"; mkdir -p "$D"
  gh release download "${APK%%/*}" -p "${APK#*/}" -O "$D/${NAME:-game}.apk" -R "$GITHUB_REPOSITORY"
  if [ -n "${OBB:-}" ]; then gh release download "${OBB%%/*}" -p "${OBB#*/}" -O /tmp/obb.zip -R "$GITHUB_REPOSITORY" && unzip -qo /tmp/obb.zip -d "$D"; fi
  ls -la "$D"
else
  echo "$REPO" > /tmp/one.txt; CANDIDATES=/tmp/one.txt MAX_GAMES=1 python3 ci/scout.py > /dev/null
fi
