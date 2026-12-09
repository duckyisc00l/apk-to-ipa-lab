#!/bin/bash
# Proves ci/bundle/bundle.py on REAL split packages, made on the runner from the Lab Check test app:
#   app bundle (.aab) -> bundletool's split set (.apks: base-master, base-xxhdpi, base-fr, base-arm64_v8a, ...)
#   -> repacked as an XAPK (with an OBB) and an APKM, and the XAPK again under a wrong .apk name.
# Each goes through bundle.py; the one APK it makes must hold the French strings, the xxhdpi image, only the
# arm64 native library, a manifest with no split requirements, and (XAPK) the OBB. Then the Android-lite
# translator runs the merged APK on the Linux bench, same as route-droid.
#   ci/bundle/check.sh <work dir>      (needs ANDROID_HOME, Java 17, gh; writes <work>/check.md)
set -uo pipefail
HERE="$(cd "$(dirname "$0")" && pwd)"; ROOT="$(cd "$HERE/../.." && pwd)"
W="$(mkdir -p "$1" && cd "$1" && pwd)"; MD="$W/check.md"; : > "$MD"
SDK="${ANDROID_HOME:-$ANDROID_SDK_ROOT}"
AJ=$(ls -d "$SDK"/platforms/android-*/android.jar | sort -V | tail -1)
BT=$(ls -d "$SDK"/build-tools/* | sort -V | tail -1)
"$HERE/tools.sh" > "$W/tools.log" 2>&1; cat "$W/tools.log"
BTL=${BUNDLE_TOOLS:-/tmp/bundle-tools}/bundletool.jar
FAIL=0
ok()  { echo "- ✅ $*" | tee -a "$MD"; }
bad() { echo "- ❌ $*" | tee -a "$MD"; FAIL=1; }

# 1. the test app's resources plus a French translation and density images (so splits have something to carry)
S="$W/src"; rm -rf "$S"; mkdir -p "$S"; cp -R "$ROOT/ci/droid/testapp/res" "$S/res"
mkdir -p "$S/res/values-fr" "$S/res/drawable-xxhdpi" "$S/res/drawable-mdpi"
cat > "$S/res/values-fr/strings.xml" <<'X'
<?xml version="1.0" encoding="utf-8"?>
<resources><string name="app_name">Contrôle du labo</string><string name="hello">Traduit depuis Android</string></resources>
X
python3 - "$S/res" <<'PY'
import struct, sys, zlib
def png(path, size, rgb):
    raw = b"".join(b"\x00" + bytes(rgb) * size for _ in range(size))
    ch = lambda t, d: struct.pack(">I", len(d)) + t + d + struct.pack(">I", zlib.crc32(t + d) & 0xffffffff)
    open(path, "wb").write(b"\x89PNG\r\n\x1a\n" + ch(b"IHDR", struct.pack(">IIBBBBB", size, size, 8, 2, 0, 0, 0))
                           + ch(b"IDAT", zlib.compress(raw)) + ch(b"IEND", b""))
png(sys.argv[1] + "/drawable-xxhdpi/lab_mark.png", 144, (230, 90, 40))
png(sys.argv[1] + "/drawable-mdpi/lab_mark.png", 48, (40, 90, 230))
PY

# 2. compile in proto format, code to dex, lay out a bundle module, build the .aab
"$BT/aapt2" compile --dir "$S/res" -o "$S/res.zip"
"$BT/aapt2" link --proto-format -I "$AJ" --manifest "$ROOT/ci/droid/testapp/AndroidManifest.xml" \
  --min-sdk-version 21 --target-sdk-version 34 --java "$S/gen" -o "$S/proto.apk" "$S/res.zip"
mkdir -p "$S/classes" "$S/dex"
javac -nowarn -encoding UTF-8 -source 8 -target 8 -cp "$AJ" -d "$S/classes" \
  $(find "$ROOT/ci/droid/testapp/src" "$S/gen" -name '*.java') 2>&1 | grep -vE "^Picked up|warning" || true
"$BT/d8" --release --min-api 21 --lib "$AJ" --output "$S/dex" $(find "$S/classes" -name '*.class')
M="$S/module"; mkdir -p "$M/manifest" "$M/dex" "$M/lib/arm64-v8a" "$M/lib/armeabi-v7a" "$M/assets"
(cd "$M" && unzip -q "$S/proto.apk" && mv AndroidManifest.xml manifest/)
cp "$S/dex/classes.dex" "$M/dex/"
printf '\x7fELF arm64 test lib' > "$M/lib/arm64-v8a/liblabcheck.so"
printf '\x7fELF arm32 test lib' > "$M/lib/armeabi-v7a/liblabcheck.so"
echo "asset from the base module" > "$M/assets/hello.txt"
(cd "$M" && zip -qr "$S/base.zip" .)
P="$W/pkgs"; mkdir -p "$P"
java -jar "$BTL" build-bundle --modules="$S/base.zip" --output="$P/LabCheck.aab" || bad "bundletool build-bundle failed"
keytool -genkeypair -keystore "$S/k.jks" -storepass android -keypass android -alias lab -keyalg RSA -keysize 2048 \
  -validity 3650 -dname "CN=Lab" > /dev/null 2>&1
java -jar "$BTL" build-apks --bundle="$P/LabCheck.aab" --output="$P/LabCheck.apks" \
  --ks="$S/k.jks" --ks-pass=pass:android --ks-key-alias=lab --key-pass=pass:android || bad "bundletool build-apks failed"
echo "### The split set bundletool made" >> "$MD"; echo '```' >> "$MD"; unzip -l "$P/LabCheck.apks" | awk 'NR>3 && $4 {print $4}' | head -30 >> "$MD"; echo '```' >> "$MD"

# 3. the same splits as an XAPK (APKPure layout, with an OBB) and an APKM (APKMirror layout)
X="$S/x"; mkdir -p "$X"; (cd "$X" && unzip -q "$P/LabCheck.apks" 'splits/*')
mkdir -p "$S/xapk/Android/obb/lab.droid.check" "$S/apkm"
IDS=""
for f in "$X"/splits/*.apk; do  # one variant, as a phone's XAPK/APKM holds (the _2, _3... files are other variants)
  b=$(basename "$f" .apk); id=${b#base-}
  case "$id" in *_[0-9]) continue ;; esac
  if [ "$id" = master ]; then n=base.apk; id=base; else n="config.$id.apk"; id="config.$id"; fi
  cp "$f" "$S/xapk/$n"; cp "$f" "$S/apkm/${n/config./split_config.}"
  IDS="$IDS{\"file\":\"$n\",\"id\":\"$id\"},"
done
head -c 300000 /dev/urandom > "$S/xapk/Android/obb/lab.droid.check/main.3.lab.droid.check.obb"
echo "{\"xapk_version\":2,\"package_name\":\"lab.droid.check\",\"name\":\"Lab Check\",\"version_name\":\"1.2\",\"split_apks\":[${IDS%,}],\"expansions\":[{\"file\":\"Android/obb/lab.droid.check/main.3.lab.droid.check.obb\",\"install_location\":\"EXTERNAL_STORAGE\",\"install_path\":\"Android/obb/lab.droid.check/main.3.lab.droid.check.obb\"}]}" > "$S/xapk/manifest.json"
echo '{"pname":"lab.droid.check","app_name":"Lab Check","versionname":"1.2"}' > "$S/apkm/info.json"
(cd "$S/xapk" && zip -qr "$P/LabCheck.xapk" .); (cd "$S/apkm" && zip -qr "$P/LabCheck.apkm" .)
cp "$P/LabCheck.xapk" "$P/Misnamed.apk"

# 4. each package through bundle.py, then look inside the one APK it made
for f in LabCheck.xapk LabCheck.apkm LabCheck.apks LabCheck.aab Misnamed.apk; do
  O="$W/out-$f"; rm -rf "$O"
  echo "### $f" >> "$MD"
  if ! python3 "$HERE/bundle.py" "$P/$f" "$O" > "$O.md" 2> "$O.err"; then bad "$f: bundle.py failed: $(tail -3 "$O.err")"; continue; fi
  cat "$O.md" >> "$MD"
  A="$O/app.apk"
  "$BT/aapt2" dump resources "$A" > "$O.res" 2>&1
  "$BT/aapt2" dump xmltree --file AndroidManifest.xml "$A" > "$O.man" 2>&1
  unzip -l "$A" > "$O.ls"
  grep -q "Contrôle du labo" "$O.res" && ok "$f: French strings are in" || bad "$f: French strings missing"
  grep -qE "res/drawable-xxhdpi[^ ]*/lab_mark.png" "$O.res" && unzip -l "$A" | grep -q "xxhdpi.*/lab_mark.png" && ok "$f: xxhdpi image is in" || bad "$f: xxhdpi image missing"
  grep -q "classes.dex" "$O.ls" && ok "$f: app code is in" || bad "$f: classes.dex missing"
  grep -q "lib/arm64-v8a/liblabcheck.so" "$O.ls" && ok "$f: arm64 native library is in" || bad "$f: arm64 library missing"
  if [ "$f" != LabCheck.aab ]; then  # a universal APK from bundletool keeps every CPU; split sets keep only arm64
    grep -q "lib/armeabi-v7a/" "$O.ls" && bad "$f: 32-bit library was kept" || ok "$f: other CPUs left out"
  fi
  if grep -qiE "isSplitRequired|requiredSplitTypes|com.android.vending.splits" "$O.man"; then
    bad "$f: manifest still asks for splits: $(grep -iE 'isSplitRequired|requiredSplitTypes|com.android.vending.splits' "$O.man" | head -3 | tr -s ' ' | tr '\n' ' ')"
  else ok "$f: manifest needs no splits"; fi
  case "$f" in *xapk|Misnamed.apk) [ -s "$O/obb/main.3.lab.droid.check.obb" ] && ok "$f: OBB pulled out ($(du -k "$O/obb/main.3.lab.droid.check.obb" | cut -f1) KB)" || bad "$f: OBB missing" ;; esac
done

# 5. the Android-lite translator on the merged XAPK, on the Linux bench (as route-droid's linux job)
echo "### Translator on the merged XAPK" >> "$MD"
if bash "$ROOT/ci/droid/build.sh" "$W/out-LabCheck.xapk/app.apk" LabCheck "$W/droid" prep > "$W/droid-prep.log" 2>&1 \
   && bash "$ROOT/ci/droid/build.sh" "$W/out-LabCheck.xapk/app.apk" LabCheck "$W/droid" headless "$ROOT/ci/droid/testapp/steps.txt" > "$W/droid-headless.log" 2>&1; then
  N=$(ls "$W"/droid/headless/*.png 2>/dev/null | wc -l)
  [ "$N" -gt 0 ] && ok "translator ran the merged app: $N screenshots" || bad "translator ran but took no screenshots"
  head -30 "$W/droid/droid.md" >> "$MD" 2>/dev/null
else
  bad "translator failed on the merged app (see droid-*.log)"; tail -20 "$W/droid-prep.log" "$W/droid-headless.log"
fi
echo; cat "$MD"
exit $FAIL
