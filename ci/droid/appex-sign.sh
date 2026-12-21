#!/bin/sh
# Sign an app and its extensions ad hoc with their shared app group (ci/droid/appex.py calls this for the IPA), so a
# sideloading app sees the group and gives the app and its keyboard one data folder. No Mac (codesign missing or a
# stand-in): nothing to do, the sideloading app signs as it installs.
APP="$1"; ENT="$2"
command -v codesign > /dev/null 2>&1 || exit 0
for e in "$APP"/PlugIns/*.appex; do [ -d "$e" ] && codesign --force --sign - --timestamp=none --entitlements "$ENT" "$e"; done
codesign --force --sign - --timestamp=none --entitlements "$ENT" "$APP"
