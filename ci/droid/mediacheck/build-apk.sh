#!/bin/bash
# Build Media Check (camera, video and Google's media player in one app) into a signed APK, no Gradle:
#   ci/droid/mediacheck/build-apk.sh <out.apk>
# Media3 (ExoPlayer) and Guava come from Google's Maven and Maven Central, as an app would bundle them.
set -euo pipefail
HERE="$(cd "$(dirname "$0")" && pwd)"; OUTAPK="$(cd "$(dirname "$1")" && pwd)/$(basename "$1")"
SDK="${ANDROID_HOME:-${ANDROID_SDK_ROOT:-$HOME/Library/Android/sdk}}"
AJ=$(ls -d "$SDK"/platforms/android-*/android.jar | sort -V | tail -1)
BT=$(ls -d "$SDK"/build-tools/* | sort -V | tail -1)
T=$(mktemp -d); mkdir -p "$T/gen" "$T/classes" "$T/dex" "$T/libs"
G=https://dl.google.com/dl/android/maven2; C=https://repo1.maven.org/maven2; M3=1.4.1
get() { curl -sSfL --retry 3 --retry-delay 5 -o "$2" "$1"; }
for a in common exoplayer datasource decoder extractor container database; do
  get "$G/androidx/media3/media3-$a/$M3/media3-$a-$M3.aar" "$T/m.aar"
  (cd "$T" && rm -rf x && mkdir x && cd x && unzip -q ../m.aar classes.jar && mv classes.jar "$T/libs/media3-$a.jar")
  get "$G/androidx/media3/media3-$a/$M3/media3-$a-$M3.pom" "$T/p.pom" && echo "media3-$a needs: $(grep -o '<artifactId>[^<]*' "$T/p.pom" | sed 's/<artifactId>//' | tail -n +2 | tr '\n' ' ')"
done
get "$C/com/google/guava/guava/33.0.0-android/guava-33.0.0-android.jar" "$T/libs/guava.jar"
get "$C/com/google/guava/failureaccess/1.0.2/failureaccess-1.0.2.jar" "$T/libs/failureaccess.jar"
get "$G/androidx/annotation/annotation-jvm/1.8.0/annotation-jvm-1.8.0.jar" "$T/libs/annotation.jar"
get "$G/androidx/annotation/annotation-experimental/1.4.0/annotation-experimental-1.4.0.aar" "$T/ae.aar" && (cd "$T" && unzip -qo ae.aar classes.jar && mv classes.jar libs/annotation-experimental.jar)
# what media3-exoplayer itself depends on (androidx collection, core, exifinterface), as an app's build bundles them
get "$G/androidx/collection/collection/1.1.0/collection-1.1.0.jar" "$T/libs/collection.jar"
for a in "core/core/1.9.0" "exifinterface/exifinterface/1.3.6" "concurrent/concurrent-futures/1.1.0" "lifecycle/lifecycle-common/2.5.1" "lifecycle/lifecycle-runtime/2.5.1"; do
  n=$(basename "$(dirname "$a")"); v=$(basename "$a")
  if get "$G/androidx/$a/$n-$v.aar" "$T/d.aar"; then (cd "$T" && rm -rf y && mkdir y && cd y && unzip -q ../d.aar classes.jar && mv classes.jar "$T/libs/$n.jar")
  else get "$G/androidx/$a/$n-$v.jar" "$T/libs/$n.jar"; fi
done
CP=$(ls "$T"/libs/*.jar | tr '\n' ':')
"$BT/aapt2" compile --dir "$HERE/res" -o "$T/res.zip"
"$BT/aapt2" link -I "$AJ" --manifest "$HERE/AndroidManifest.xml" --min-sdk-version 21 --target-sdk-version 34 \
  --java "$T/gen" -o "$T/base.apk" "$T/res.zip"
javac -nowarn -encoding UTF-8 -source 8 -target 8 -cp "$AJ:$CP" -d "$T/classes" $(find "$HERE/src" "$T/gen" -name '*.java') 2>&1 | grep -vE "^Picked up|warning" || true
"$BT/d8" --release --min-api 21 --lib "$AJ" --output "$T/dex" $(find "$T/classes" -name '*.class') "$T"/libs/*.jar 2>&1 | grep -v "^Warning" | head -20 || true
cp "$T/base.apk" "$T/unaligned.apk"; (cd "$T/dex" && zip -qj "$T/unaligned.apk" classes*.dex)
"$BT/zipalign" -f 4 "$T/unaligned.apk" "$T/aligned.apk"
keytool -genkeypair -keystore "$T/k.jks" -storepass android -keypass android -alias lab -keyalg RSA -keysize 2048 -validity 3650 -dname "CN=Lab" > /dev/null 2>&1
"$BT/apksigner" sign --ks "$T/k.jks" --ks-pass pass:android --out "$OUTAPK" "$T/aligned.apk"
ls -la "$OUTAPK"; unzip -l "$OUTAPK" | grep -E "dex|raw"
