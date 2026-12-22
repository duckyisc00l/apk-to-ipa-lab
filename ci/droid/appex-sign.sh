#!/bin/sh
# Sign an app and its extensions ad hoc with their shared app group (ci/droid/appex.py calls this for the IPA, and
# build.sh for the Simulator app), so a sideloading app sees the group and gives the app, its keyboard and its widgets
# one data folder. No Mac (codesign missing or a stand-in): nothing to do, the sideloading app signs as it installs.
APP="$1"; ENT="$2"
command -v codesign > /dev/null 2>&1 || exit 0
for l in "$APP"/Frameworks/*.dylib; do [ -f "$l" ] && codesign --force --sign - --timestamp=none "$l"; done
for l in "$APP"/PlugIns/*.appex/*.dylib; do [ -f "$l" ] && codesign --force --sign - --timestamp=none "$l"; done
for e in "$APP"/PlugIns/*.appex; do [ -d "$e" ] && codesign --force --sign - --timestamp=none --entitlements "$ENT" "$e"; done
codesign --force --sign - --timestamp=none --entitlements "$ENT" "$APP"
