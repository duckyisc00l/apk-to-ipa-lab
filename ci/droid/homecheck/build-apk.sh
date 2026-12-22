#!/bin/bash
# Build the Home Check test app (a home screen widget and a share target) into a real, signed APK with the Android SDK on the runner (no Gradle):
#   ci/droid/homecheck/build-apk.sh <out.apk>
# aapt2 (resources, manifest, R.java) -> javac -> d8 (classes.dex) -> zipalign -> apksigner (a throwaway debug key).
set -euo pipefail
HERE="$(cd "$(dirname "$0")" && pwd)"; OUTAPK="$(cd "$(dirname "$1")" && pwd)/$(basename "$1")"
SDK="${ANDROID_HOME:-${ANDROID_SDK_ROOT:-$HOME/Library/Android/sdk}}"
AJ=$(ls -d "$SDK"/platforms/android-*/android.jar | sort -V | tail -1)
BT=$(ls -d "$SDK"/build-tools/* | sort -V | tail -1)
echo "android.jar: $AJ"; echo "build-tools: $BT"
T=$(mktemp -d); mkdir -p "$T/gen" "$T/classes" "$T/dex"
"$BT/aapt2" compile --dir "$HERE/res" -o "$T/res.zip"
"$BT/aapt2" link -I "$AJ" --manifest "$HERE/AndroidManifest.xml" --min-sdk-version 21 --target-sdk-version 34 \
  --java "$T/gen" -o "$T/base.apk" "$T/res.zip"
javac -nowarn -encoding UTF-8 -source 8 -target 8 -cp "$AJ" -d "$T/classes" $(find "$HERE/src" "$T/gen" -name '*.java') 2>&1 | grep -vE "^Picked up|warning" || true
"$BT/d8" --release --min-api 21 --lib "$AJ" --output "$T/dex" $(find "$T/classes" -name '*.class')
cp "$T/base.apk" "$T/unaligned.apk"; (cd "$T/dex" && zip -qj "$T/unaligned.apk" classes.dex)
"$BT/zipalign" -f 4 "$T/unaligned.apk" "$T/aligned.apk"
keytool -genkeypair -keystore "$T/k.jks" -storepass android -keypass android -alias lab -keyalg RSA -keysize 2048 -validity 3650 -dname "CN=Lab" > /dev/null 2>&1
"$BT/apksigner" sign --ks "$T/k.jks" --ks-pass pass:android --out "$OUTAPK" "$T/aligned.apk"
ls -la "$OUTAPK"; unzip -l "$OUTAPK" | tail -1
