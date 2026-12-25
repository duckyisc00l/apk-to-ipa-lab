#!/bin/bash
# ci/natives/a32/robovm.sh OUT LIB.so...   (the app's 32-bit ARM libraries, lib/armeabi-v7a/*.so)
# Recompiles them to 64-bit ARM ahead of time (a32.py) and builds, for each MobiVM target (arm64 = iPhone,
# arm64-simulator):
#   OUT/<arch>/liba32app.a   the recompiled code, the runtime (C library, JNI, GL, EGL, sound bridges over the 64-bit
#                            path's shim, ci/natives/lx/shim) and a32_lx_start, which lab.natives.Lx.start0 calls
#   OUT/<arch>/lib<name>.a   one tiny archive per library, so System.loadLibrary("<name>") finds it linked in
#   OUT/libs.xml             <lib> lines for robovm.xml, pointing at OUT/current/
#   OUT/a32.txt              what the recompiler did
# A32_JAR (optional): the app's classes, for the Java_* exports' descriptors (a32java.py).
# A32_ASSEMBLE_ONLY=1 (Linux, in build.sh prep): recompile and assemble for both targets, then stop; the later run
# finds OUT/<arch>/o/a32.o and compiles only the runtime (a big engine takes minutes and GBs to assemble).
set -euo pipefail
OUT="$1"; shift
HERE="$(cd "$(dirname "$0")" && pwd)"
mkdir -p "$OUT"; OUT="$(cd "$OUT" && pwd)"
NAMES=""; for so in "$@"; do n="$(basename "$so" .so)"; NAMES="$NAMES ${n#lib}"; done
PRE=0; [ -f "$OUT/arm64/o/a32.o" ] && [ -f "$OUT/arm64-simulator/o/a32.o" ] && [ -z "${A32_ASSEMBLE_ONLY:-}" ] && PRE=1
if [ "$PRE" = 0 ]; then
  # the recompiler reads ARM code with capstone (the version a32-scan.yml checks)
  python3 -I -c "import capstone" 2>/dev/null || python3 -m pip install --quiet capstone==5.0.7 2>/dev/null || python3 -m pip install --quiet --break-system-packages capstone==5.0.7 2>/dev/null || python3 -m pip install --quiet --user --break-system-packages capstone==5.0.7
  rm -rf "$OUT/tr"; mkdir -p "$OUT/tr"
  python3 -I "$HERE/a32.py" "$OUT/tr/a32.S" "$@" | tee "$OUT/a32.txt"
  cp "$OUT/tr/a32.report.txt" "$OUT/a32.report.txt" 2>/dev/null || true   # kept: which instructions were left out, and where
  grep -m1 '^not translated, by instruction' "$OUT/a32.report.txt" | cut -c1-400 >> "$OUT/a32.txt" || true
  python3 -I "$HERE/a32java.py" "$OUT/tr/a32java.S" ${A32_JAR:+--jar "$A32_JAR"} "$@" | tee -a "$OUT/a32.txt"
fi
for arch in arm64 arm64-simulator; do
  case "$arch" in
    arm64) T=(-target arm64-apple-ios14.0);         SDK=iphoneos;;
    *)     T=(-target arm64-apple-ios14.0-simulator); SDK=iphonesimulator;;
  esac
  D="$OUT/$arch"; mkdir -p "$D/o" "$D/stub"
  if [ "$PRE" = 0 ]; then
    clang "${T[@]}" -c "$OUT/tr/a32.S" -o "$D/o/a32.o"
    clang "${T[@]}" -c "$OUT/tr/a32java.S" -o "$D/o/a32java.o"
  fi
  [ -n "${A32_ASSEMBLE_ONLY:-}" ] && continue
  T+=(-isysroot "$(xcrun --sdk "$SDK" --show-sdk-path)")
  (cd "$D/o" && clang "${T[@]}" -O2 -w -DA32_WITH_LX -I"$HERE" -c \
      "$HERE"/a32rt.c "$HERE"/a32libc.c "$HERE"/a32rt.S "$HERE"/a32jni.c "$HERE"/a32jnistubs.S "$HERE"/a32sys.c \
      "$HERE"/a32sys_hand.c "$HERE"/a32sys_more.c "$HERE"/a32gl.c "$HERE"/a32gl_hand.c "$HERE"/a32ndk.c "$HERE"/a32sles.c "$HERE"/a32interp.c \
      "$HERE"/a32lx.c)
  libtool -static -o "$D/liba32app.a" "$D"/o/*.o 2>/dev/null
  for n in $NAMES; do
    echo "char a32_linked_$(echo "$n" | tr -c 'A-Za-z0-9_' '_');" > "$D/stub/$n.c"
    clang "${T[@]}" -c "$D/stub/$n.c" -o "$D/stub/$n.o"
    libtool -static -o "$D/lib$n.a" "$D/stub/$n.o" 2>/dev/null
  done
done
if [ -n "${A32_ASSEMBLE_ONLY:-}" ]; then rm -rf "$OUT/tr"; echo "a32: recompiled and assembled$NAMES for the Mac to link"; exit 0; fi
rm -rf "$OUT/tr"
ln -sfn arm64 "$OUT/current"
{ echo "<lib>$OUT/current/liba32app.a</lib>"; for n in $NAMES; do echo "<lib>$OUT/current/lib$n.a</lib>"; done; } > "$OUT/libs.xml"
echo "a32: 32-bit$NAMES recompiled for MobiVM ($(grep -c . "$OUT/libs.xml") archives per target)"
