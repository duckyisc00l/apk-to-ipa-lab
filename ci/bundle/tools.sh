#!/bin/bash
# Fetch the two Java tools ci/bundle/bundle.py uses into $BUNDLE_TOOLS (default /tmp/bundle-tools):
#   apkeditor.jar  REAndroid/APKEditor: merges split APKs (XAPK, APKM, APKS) into one APK
#   bundletool.jar google/bundletool: turns an .aab app bundle into a universal APK
# Needs gh (GH_TOKEN) and Java 11+ to run them. Missing tools are reported, not fatal: bundle.py falls back.
D="${BUNDLE_TOOLS:-/tmp/bundle-tools}"; mkdir -p "$D"
get() {  # repo pattern file
  [ -s "$D/$3" ] && return 0
  T=$(mktemp -d)
  if gh release download -R "$1" -p "$2" -D "$T" 2>/dev/null; then mv "$(ls -S "$T"/* | head -1)" "$D/$3"; echo "$3: $(basename "$1") $(gh release view -R "$1" --json tagName -q .tagName 2>/dev/null)"
  else echo "::warning::could not fetch $2 from $1"; fi
  rm -rf "$T"
}
get REAndroid/APKEditor 'APKEditor*.jar' apkeditor.jar
get google/bundletool 'bundletool-all-*.jar' bundletool.jar
ls -la "$D"
