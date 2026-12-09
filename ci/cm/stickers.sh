#!/bin/bash
# Claude Stickers on Codemagic: unsigned IPA + Simulator screenshot into out/.
# Run via the "stickers" workflow in codemagic.yaml, or ci/cm/run.sh ci/cm/stickers.sh "" <dir>.
set -x
root=$(pwd); out=$root/out; mkdir -p "$out"
cd stickers
command -v xcodegen >/dev/null || brew install xcodegen
xcodegen generate || exit 1
xcodebuild -project ClaudeStickers.xcodeproj -scheme ClaudeStickers -configuration Release \
  -sdk iphoneos -destination 'generic/platform=iOS' -derivedDataPath build \
  CODE_SIGNING_ALLOWED=NO CODE_SIGNING_REQUIRED=NO CODE_SIGN_IDENTITY="" build > "$out/build.log" 2>&1
echo "device build exit: $?" | tee "$out/summary.txt"
app=build/Build/Products/Release-iphoneos/ClaudeStickers.app
[ -f "$app/ClaudeStickers" ] || { tail -60 "$out/build.log"; exit 1; }
file "$app/ClaudeStickers" | tee -a "$out/summary.txt"
mkdir -p Payload && cp -R "$app" Payload/ && zip -qry "$out/ClaudeStickers.ipa" Payload
ls -la "$out/ClaudeStickers.ipa" | tee -a "$out/summary.txt"

# Simulator check (doesn't fail the build)
xcodebuild -project ClaudeStickers.xcodeproj -scheme ClaudeStickers -configuration Debug \
  -sdk iphonesimulator -destination 'generic/platform=iOS Simulator' -derivedDataPath simbuild \
  ONLY_ACTIVE_ARCH=NO CODE_SIGNING_ALLOWED=NO build > "$out/sim-build.log" 2>&1
sapp=$root/stickers/simbuild/Build/Products/Debug-iphonesimulator/ClaudeStickers.app
codesign --force --sign - --timestamp=none "$sapp"
udid=$(xcrun simctl list devices available -j | python3 -c "import json,sys;d=json.load(sys.stdin)['devices'];print([x['udid'] for k,v in d.items() if 'iOS' in k for x in v if x['name'].startswith('iPhone')][-1])")
xcrun simctl boot "$udid"; sleep 20
xcrun simctl install "$udid" "$sapp"
xcrun simctl launch "$udid" com.duckyisc00l.claudestickers; sleep 15
xcrun simctl io "$udid" screenshot "$out/sim-packs.png"
xcrun simctl spawn "$udid" launchctl list | grep -qi claudestickers && echo "simulator: still running" | tee -a "$out/summary.txt"
exit 0
