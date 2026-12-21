#!/bin/bash
# ci/natives/lx/robovm.sh OUT LIB.so...   (Mac)
# Translates an app's Android arm64 libraries and builds, for each MobiVM target (arm64 = iPhone, arm64-simulator):
#   OUT/<arch>/liblxapp.a     the translated code, the shim (bionic + JNI bridge) and Java_lab_natives_Lx_start0
#   OUT/<arch>/lib<name>.a    one tiny archive per library, so MobiVM counts it as linked in and
#                             System.loadLibrary("<name>") succeeds (lab.natives.Lx.start runs JNI_OnLoad)
#   OUT/libs.xml              <lib> lines for robovm.xml, pointing at OUT/current/ (link it to the arch being built)
#   OUT/translate.txt         what the translator did, per library
# LX_JAR (optional): the app's classes, so Java_* functions with arguments on the stack get them where Android puts them
set -euo pipefail
OUT="$1"; shift
HERE="$(cd "$(dirname "$0")" && pwd)"
mkdir -p "$OUT"; OUT="$(cd "$OUT" && pwd)"
# LX_ASSEMBLE_ONLY=1 (Linux, in build.sh prep): translate and assemble lx.s for both targets, then stop; the Mac finds
# OUT/<arch>/o/lx.o and OUT/translate.txt already there and skips both steps (assembling a big library takes GBs)
NAMES=""; for so in "$@"; do n="$(basename "$so" .so)"; NAMES="$NAMES ${n#lib}"; done
PRE=0; [ -f "$OUT/arm64/o/lx.o" ] && [ -f "$OUT/arm64-simulator/o/lx.o" ] && [ -f "$OUT/translate.txt" ] && [ -z "${LX_ASSEMBLE_ONLY:-}" ] && PRE=1
sh "$HERE/shim/mknames.sh" "$OUT/names" > /dev/null
if [ "$PRE" = 0 ]; then
  python3 -I "$HERE/translate.py" "$OUT/tr" --shim-names "$OUT/names/names.txt" --passthrough "$OUT/names/passthrough.txt" ${LX_JAR:+--jar "$LX_JAR"} "$@" > "$OUT/translate.txt"
fi
for arch in arm64 arm64-simulator; do
  case "$arch" in
    arm64) T=(-target arm64-apple-ios14.0);         SDK=iphoneos;;
    *)     T=(-target arm64-apple-ios14.0-simulator); SDK=iphonesimulator;;
  esac
  D="$OUT/$arch"; mkdir -p "$D/o" "$D/stub"
  if [ "$PRE" = 0 ]; then (cd "$OUT/tr" && clang "${T[@]}" -c lx.s -o "$D/o/lx.o"); fi   # .incbin finds lx*.bin beside lx.s
  [ -n "${LX_ASSEMBLE_ONLY:-}" ] && continue
  T+=(-isysroot "$(xcrun --sdk "$SDK" --show-sdk-path)")
  (cd "$D/o" && clang "${T[@]}" -O2 -w -c "$HERE"/shim/*.c "$HERE"/shim/*.s "$OUT/names/lx_names.c")
  libtool -static -o "$D/liblxapp.a" "$D"/o/*.o 2>/dev/null
  for n in $NAMES; do
    echo "char lx_linked_$(echo "$n" | tr -c 'A-Za-z0-9_' '_');" > "$D/stub/$n.c"
    clang "${T[@]}" -c "$D/stub/$n.c" -o "$D/stub/$n.o"
    libtool -static -o "$D/lib$n.a" "$D/stub/$n.o" 2>/dev/null
  done
done
if [ -n "${LX_ASSEMBLE_ONLY:-}" ]; then rm -rf "$OUT/tr"; echo "lx: assembled$NAMES for the Mac to link"; exit 0; fi
[ "$PRE" = 1 ] && echo "lx: translation and assembly done on Linux; compiled the shim here"
ln -sfn arm64 "$OUT/current"
{ echo "<lib>$OUT/current/liblxapp.a</lib>"; for n in $NAMES; do echo "<lib>$OUT/current/lib$n.a</lib>"; done; } > "$OUT/libs.xml"
echo "lx: translated$NAMES for MobiVM ($(grep -c . "$OUT/libs.xml") archives per target)"
