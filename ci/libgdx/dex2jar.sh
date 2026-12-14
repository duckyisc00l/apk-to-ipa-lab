#!/bin/bash
# Turn every classes*.dex of an unpacked APK back into Java bytecode, one jar: ci/libgdx/dex2jar.sh <unpacked apk> <out.jar>
# Uses ThexXTURBOXx/dex2jar (maintained fork; reads newer dex versions), downloaded from its GitHub release.
set -eu
ROOT="$1"; OUT="$(cd "$(dirname "$2")" && pwd)/$(basename "$2")"
T=/tmp/d2j; [ -n "${D2J_PATCH:-}" ] && T=/tmp/d2j-lab; mkdir -p $T
if [ ! -d $T/x ]; then
  gh release download -R ThexXTURBOXx/dex2jar -p '*.zip' -D $T/zip --clobber
  unzip -qo $T/zip/*.zip -d $T/x
fi
# D2J_PATCH=<file.java>: compile a patched dex-ir class into the downloaded dex2jar (Android-lite route: ci/droid/d2j)
if [ -n "${D2J_PATCH:-}" ] && [ ! -f $T/patched ]; then
  IR=$(find $T/x -name 'dex-ir-*.jar' | head -1); mkdir -p $T/pc
  javac -nowarn -encoding UTF-8 --release 11 -cp "$(find $T/x -name '*.jar' | tr '\n' ':')" -d $T/pc "$D2J_PATCH" 2>&1 | grep -v "^Picked up" || true
  (cd $T/pc && zip -qr "$IR" .) && touch $T/patched && echo "dex2jar: patched $(basename "$D2J_PATCH") into $(basename "$IR")"
fi
D2J=$(find $T/x -name d2j-dex2jar.sh | head -1); chmod +x "$(dirname "$D2J")"/*.sh "$(dirname "$D2J")"/bin/* 2>/dev/null || true
# dex2jar's launcher caps the heap at 1 GB, which a large app's dex file runs past: every class in it was lost
for f in $(grep -rl -- '-Xmx' "$(dirname "$D2J")" 2>/dev/null); do sed -i -E 's/-Xmx[0-9]+[mMgG]/-Xmx6g/' "$f"; done
rm -rf $T/parts $T/merge; mkdir -p $T/parts $T/merge
for d in "$ROOT"/classes*.dex; do
  part="$T/parts/$(basename "$d" .dex).jar"
  "$D2J" --force -o "$part" "$d" > $T/log.txt 2>&1 || true
  if [ ! -s "$part" ]; then
    # say which dex file and why, not just the end of a stack trace: its classes are missing from the app
    echo "dex2jar: $(basename "$d") failed, its classes are missing: $(grep -m1 -E '(Exception|Error)' $T/log.txt | cut -c1-300)"
  else grep -vE "^dex2jar " $T/log.txt | grep -m3 -E '(Exception|Error)' || true; fi
done
for j in $T/parts/*.jar; do (cd $T/merge && unzip -qo "$j"); done
rm -f "$OUT"; (cd $T/merge && zip -qr "$OUT" . -x 'META-INF/*')
echo "dex2jar: $(ls "$ROOT"/classes*.dex | wc -l) dex files -> $(unzip -l "$OUT" | grep -c '\.class$') classes"
