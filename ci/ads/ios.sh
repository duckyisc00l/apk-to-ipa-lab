#!/bin/bash
# Google's iPhone ads kit for a MobiVM build (a Mac, or Linux with ci/nomac's tools): ci/ads/ios.sh OUT
# OUT/arm64 and OUT/simulator each get libGoogleMobileAds.a and libUserMessagingPlatform.a (Google's static libraries,
# from its iOS SDK download) and libLabAds.a (ci/ads/ios/LabAds.m: the JNI functions lab.droid.ios.IosAds calls), plus
# swiftpath (the Swift library folders the kit links against). OUT/libs.xml, frameworks.xml and weak.xml are robovm.xml
# lines; link OUT/current to the slice being built. Google's SDK zip is kept in ~/.cache/lab-gma between runs.
# The SDK is Google's, under the Google Mobile Ads SDK terms (developers.google.com/admob/terms); its open source parts'
# licences are in OUT/Licenses.
set -euo pipefail
OUT=$1; HERE=$(cd "$(dirname "$0")" && pwd)
CACHE=${GMA_CACHE:-$HOME/.cache/lab-gma}; mkdir -p "$CACHE" "$OUT"
ZIP="$CACHE/googlemobileadssdkios.zip"
if [ ! -s "$ZIP" ] || [ -n "$(find "$ZIP" -mtime +7 2>/dev/null)" ]; then
  curl -sSfL --retry 3 -o "$ZIP.part" https://dl.google.com/googleadmobadssdk/googlemobileadssdkios.zip && mv "$ZIP.part" "$ZIP"
fi
rm -rf "$OUT/x" "$OUT/arm64" "$OUT/simulator"; mkdir -p "$OUT/x"
unzip -q "$ZIP" -d "$OUT/x"
G=$(find "$OUT/x" -maxdepth 3 -type d -name GoogleMobileAds.xcframework | head -1)
U=$(find "$OUT/x" -maxdepth 3 -type d -name UserMessagingPlatform.xcframework | head -1)
[ -n "$G" ] && [ -n "$U" ] || { echo "ads: Google's iPhone SDK zip has no GoogleMobileAds/UserMessagingPlatform"; exit 1; }
basename "$(dirname "$G")" | sed 's/GoogleMobileAdsSdkiOS-//' > "$OUT/version"
rm -rf "$OUT/Licenses"; cp -R "$(dirname "$G")/Licenses" "$OUT/Licenses" 2>/dev/null || true
cp "$G"/ios-arm64/GoogleMobileAds.framework/PrivacyInfo.xcprivacy "$OUT/PrivacyInfo.xcprivacy" 2>/dev/null || true
JH=${JAVA_HOME:-$(/usr/libexec/java_home 2>/dev/null || true)}
SWC=$(xcrun -f swiftc 2>/dev/null || true); TC=""; [ -n "$SWC" ] && TC=$(dirname "$(dirname "$SWC")")   # .../usr of Xcode's toolchain
JHOS=darwin; [ -d "$JH/include/darwin" ] || JHOS=linux
DEFS=(); [ -n "$TC" ] || DEFS=(-DNS_SWIFT_SENDING=)   # a word the kit's headers use that the Linux tools' iOS 16.5 SDK doesn't know yet
swiftstubs() {   # $1 = folder, $2 = target. No Xcode: its small static "compatibility" libraries only fill in Swift features
  # for iOS versions older than the kit's minimum needs here; the kit just wants their link markers to exist
  local l; mkdir -p "$1"
  for l in swiftCompatibility50 swiftCompatibility51 swiftCompatibility56 swiftCompatibilityConcurrency swiftCompatibilityPacks swiftCompatibilityDynamicReplacements swift_Builtin_float swiftXPC; do
    printf 'const char lab_%s __asm__("__swift_FORCE_LOAD_$_%s") = 0;\n' "$l" "$l" > "$1/$l.c"
    clang -target "$2" -c "$1/$l.c" -o "$1/$l.o" && libtool -static -o "$1/lib$l.a" "$1/$l.o" 2>/dev/null; rm -f "$1/$l.c" "$1/$l.o"
  done
}
newerfw() {   # $1 = SDK, $2 = library, $3 = target. MarketplaceKit is newer (iOS 17.4) than the Linux tools' SDK and the
  # kit links it weakly: a stub that names what the kit uses is all the linker needs
  local F="$1/System/Library/Frameworks/MarketplaceKit.framework" t=arm64-ios sy; case "$3" in *simulator) t=arm64-ios-simulator;; esac
  [ -e "$F/MarketplaceKit" ] || { [ -e "$F/MarketplaceKit.tbd" ] && [ ! -f "$F/lab-stub" ]; } && return 0
  sy=$( (llvm-nm -u "$2" 2>/dev/null || $(ls /usr/lib/llvm-*/bin/llvm-nm | sort -V | tail -1) -u "$2" 2>/dev/null) | awk '{print $NF}' | grep '^_\$s14MarketplaceKit' | sort -u | sed "s/.*/'&'/" | paste -sd, -)
  [ -n "$sy" ] || return 0; mkdir -p "$F"; touch "$F/lab-stub"
  printf -- "--- !tapi-tbd\ntbd-version:     4\ntargets:         [ %s ]\ninstall-name:    '/System/Library/Frameworks/MarketplaceKit.framework/MarketplaceKit'\ncurrent-version: 1\nexports:\n  - targets:         [ %s ]\n    symbols:         [ %s ]\n...\n" "$t" "$t" "$sy" > "$F/MarketplaceKit.tbd"
}
slice() {   # $1 = xcframework, $2 = arm64|simulator: that slice's folder
  local d
  for d in "$1"/*/; do d=${d%/}; case "$(basename "$d")" in
    ios-arm64) [ "$2" = arm64 ] && { echo "$d"; return; };;
    ios-*simulator) [ "$2" = simulator ] && { echo "$d"; return; };;
  esac; done
}
for S in arm64 simulator; do
  D="$OUT/$S"; mkdir -p "$D/o"
  GS=$(slice "$G" $S); US=$(slice "$U" $S)
  cp "$GS/GoogleMobileAds.framework/GoogleMobileAds" "$D/libGoogleMobileAds.a"
  cp "$US/UserMessagingPlatform.framework/UserMessagingPlatform" "$D/libUserMessagingPlatform.a"
  if [ $S = arm64 ]; then SDKN=iphoneos; TARGETS="arm64-apple-ios15.0"; else SDKN=iphonesimulator; TARGETS="arm64-apple-ios15.0-simulator x86_64-apple-ios15.0-simulator"; [ -n "$TC" ] || TARGETS="${TARGETS%% *}"; fi
  SDK=$(xcrun --sdk $SDKN --show-sdk-path); parts=()
  for T in $TARGETS; do
    a=${T%%-*}
    clang -target "$T" -isysroot "$SDK" -fobjc-arc -fmodules -O2 -Wno-deprecated-declarations \
      -F "$GS" -F "$US" -I "$JH/include" -I "$JH/include/$JHOS" ${DEFS[@]+"${DEFS[@]}"} -c "$HERE/ios/LabAds.m" -o "$D/o/LabAds-$a.o"
    libtool -static -o "$D/o/libLabAds-$a.a" "$D/o/LabAds-$a.o"; parts+=("$D/o/libLabAds-$a.a")
  done
  if [ -z "$TC" ]; then cp "${parts[0]}" "$D/libLabAds.a"   # Linux builds the Simulator app for Apple chips only
  elif [ ${#parts[@]} -gt 1 ]; then lipo -create -output "$D/libLabAds.a" "${parts[@]}"; else cp "${parts[0]}" "$D/libLabAds.a"; fi
  if [ -n "$TC" ]; then echo "$TC/lib/swift/$SDKN:$SDK/usr/lib/swift" > "$D/swiftpath"
  else swiftstubs "$D/swiftstubs" "${TARGETS%% *}"; newerfw "$SDK" "$D/libGoogleMobileAds.a" "${TARGETS%% *}"; echo "$D/swiftstubs:$SDK/usr/lib/swift" > "$D/swiftpath"; fi
done
rm -rf "$OUT/x"
{ for l in libLabAds.a libGoogleMobileAds.a libUserMessagingPlatform.a; do echo "<lib>$OUT/current/$l</lib>"; done
  echo "<lib>z</lib><lib>c++</lib>"; } > "$OUT/libs.xml"
for f in AdSupport AppTrackingTransparency CFNetwork CoreMedia CoreTelephony CoreVideo Foundation JavaScriptCore MessageUI MobileCoreServices Network Security SystemConfiguration WebKit; do
  echo "<framework>$f</framework>"; done > "$OUT/frameworks.xml"
echo "<framework>MarketplaceKit</framework>" > "$OUT/weak.xml"
ln -sfn arm64 "$OUT/current"
echo "ads: Google's iPhone ads kit $(cat "$OUT/version") ready ($(du -sh "$OUT/arm64" | cut -f1) for the iPhone build)"
