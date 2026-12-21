#!/bin/bash
# ci/ads/scout.sh <out dir>: summaries of Google's Android and iPhone ads SDKs (no SDK files are copied out)
set -uo pipefail
OUT="$1"; mkdir -p "$OUT"; OUT="$(cd "$OUT" && pwd)"; T=/tmp/adscout; mkdir -p $T; cd $T
G=https://dl.google.com/android/maven2/com/google/android/gms
for a in play-services-ads play-services-ads-lite play-services-ads-api play-services-ads-base user-messaging-platform; do
  grp=$G; [ $a = user-messaging-platform ] && grp=https://dl.google.com/android/maven2/com/google/android/ump
  curl -sSfL "$grp/$a/maven-metadata.xml" -o $a.xml || { echo "$a: no metadata" >> "$OUT/android.md"; continue; }
  v=$(grep -o '<release>[^<]*' $a.xml | cut -c10-); echo "$a $v (versions: $(grep -o '<version>[^<]*' $a.xml | cut -c10- | tail -8 | tr '\n' ' '))" >> "$OUT/android.md"
  for ver in $v 22.6.0 20.6.0; do
    [ $a = user-messaging-platform ] && [ $ver != $v ] && continue
    d=$T/$a-$ver; mkdir -p $d; curl -sSfL "$grp/$a/$ver/$a-$ver.aar" -o $d.aar || continue
    (cd $d && unzip -qo ../$a-$ver.aar)
    { echo "## $a $ver"; echo; echo '### proguard.txt'; echo '```'; cat $d/proguard.txt 2>/dev/null; echo '```'; echo '### manifest'; echo '```'; cat $d/AndroidManifest.xml 2>/dev/null; echo '```'; echo '### pom'; echo '```'; curl -sSfL "$grp/$a/$ver/$a-$ver.pom" | grep -A3 '<dependency>' | grep -E 'artifactId|version' | paste - - ; echo '```'; } >> "$OUT/android-$a-$ver.md"
    if [ -f $d/classes.jar ]; then
      unzip -Z1 $d/classes.jar | grep '\.class$' | sort > "$OUT/classes-$a-$ver.txt"
      PUB=$(grep -E '^com/google/(android/gms/ads|android/ump|ads)/' "$OUT/classes-$a-$ver.txt" | grep -v '/internal/' | sed 's/\.class$//;s#/#.#g')
      [ -n "$PUB" ] && javap -public -cp $d/classes.jar $PUB > "$OUT/api-$a-$ver.txt" 2>&1
      echo "$a $ver: $(wc -l < "$OUT/classes-$a-$ver.txt") classes, $(grep -c '/internal/' "$OUT/classes-$a-$ver.txt") internal" >> "$OUT/android.md"
    fi
  done
done
# the iPhone SDK: its Swift package names the exact zip
{ echo "# iPhone SDK"; echo; } > "$OUT/ios.md"
curl -sSfL https://raw.githubusercontent.com/googleads/swift-package-manager-google-mobile-ads/main/Package.swift -o Package.swift && sed -n '1,80p' Package.swift >> "$OUT/ios.md"
U=$(grep -oE 'https://[^"]+GoogleMobileAds[^"]*\.zip' Package.swift | head -1)
[ -n "$U" ] || U=https://dl.google.com/googleadmobadssdk/googlemobileadssdkios.zip
echo "zip: $U" >> "$OUT/ios.md"
curl -sSfL "$U" -o gma.zip && mkdir -p gma && (cd gma && unzip -qo ../gma.zip)
UU=$(grep -oE 'https://[^"]+UserMessagingPlatform[^"]*\.zip' Package.swift | head -1); [ -n "$UU" ] && curl -sSfL "$UU" -o ump.zip && mkdir -p ump && (cd ump && unzip -qo ../ump.zip)
{ echo '## files'; echo '```'; (cd $T && find gma ump -maxdepth 6 | grep -v '/Headers/.*\.h$' | head -150); echo '```'; } >> "$OUT/ios.md"
for x in $(find gma ump -path '*.framework/*' -type f ! -name '*.h' ! -name '*.plist' ! -name '*.modulemap' ! -name '*.swiftinterface' ! -name '*.json' ! -name '*.swiftdoc' ! -name '*.png' 2>/dev/null | head -20); do
  { echo "### $x"; file "$x"; llvm-lipo-18 -info "$x" 2>/dev/null || llvm-lipo -info "$x" 2>/dev/null; echo "swift symbols: $( (llvm-nm-18 "$x" 2>/dev/null || llvm-nm "$x" 2>/dev/null) | grep -c 'swift')"
    echo "swift libs named: $(strings "$x" | grep -oE 'swift[A-Za-z_0-9]+' | grep -E '^swift(Compatibility|Core|Foundation|_Concurrency|UIKit|ObjectiveC|Darwin)' | sort -u | tr '\n' ' ')"
    echo "linker options: $(strings "$x" | grep -E '^-l|^-framework' | sort -u | tr '\n' ' ')"; } >> "$OUT/ios.md"
done
# linker options are also in the object files' LC_LINKER_OPTION: list them per slice
for x in $(find gma ump -path '*ios-arm64/*.framework/*' -type f -perm -u+x 2>/dev/null; find gma ump -path '*ios-arm64/*.framework/*' -type f ! -name '*.*' 2>/dev/null | sort -u); do
  echo "### LC_LINKER_OPTION in $x" >> "$OUT/ios.md"; (llvm-objdump-18 --macho --private-headers "$x" 2>/dev/null || llvm-objdump --macho --private-headers "$x") | grep -A4 LC_LINKER_OPTION | grep string | sort | uniq -c | sort -rn | head -60 >> "$OUT/ios.md"
done
# declarations of the classes a stand-in needs (selectors and types), one line each
H=$(find gma -path '*GoogleMobileAds.xcframework/ios-arm64/*' -name Headers -type d | head -1)
echo "headers: $H" >> "$OUT/ios.md"
if [ -n "$H" ]; then
  (cd "$H" && find . -name "*.h") > "$OUT/ios-headers.txt"
  for h in $(find "$H" -name "*.h"); do echo "== $(basename "$h")"; grep -E '^\s*[-+] ?\(|^@interface|^@protocol|^@property|NS_SWIFT_NAME|^(FOUNDATION_EXPORT|GAD_EXTERN|extern)|^typedef|^  GAD|^ *[a-zA-Z(].*:\(' "$h" | sed 's/^ *//'; done > "$OUT/ios-api.txt"
fi
HU=$(find ump -path '*ios-arm64/*' -name Headers -type d | head -1)
[ -n "$HU" ] && for h in "$HU"/*.h; do echo "== $(basename "$h")"; grep -E '^\s*[-+] ?\(|^@interface|^@protocol|^@property|NS_SWIFT_NAME|^typedef|^ *UMP' "$h" | sed 's/^ *//'; done > "$OUT/ios-ump-api.txt"
find gma ump -iname '*licen*' -o -iname '*notice*' -o -iname 'README*' | while read -r f; do echo "== $f"; head -c 4000 "$f"; echo; done > "$OUT/ios-licence.txt"
find gma ump -name 'PrivacyInfo.xcprivacy' | head -3 | while read -r f; do echo "== $f"; cat "$f"; done > "$OUT/ios-privacy.txt"
find gma ump -name '*.bundle' -maxdepth 8 | head >> "$OUT/ios.md"
du -sh gma ump >> "$OUT/ios.md"
echo done
