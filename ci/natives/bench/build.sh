#!/bin/bash
# ci/natives/bench/build.sh OUT: libbench.so (loader, Linux libc and Mesa GL side, and the iPhone shim's own NDK and JNI
# files compiled for Linux) and libbenchtls.so. arm64 Linux; CC=aarch64-linux-gnu-gcc cross-compiles for a check.
set -euo pipefail
OUT="$1"; H="$(cd "$(dirname "$0")" && pwd)"; S="$H/../lx/shim"; mkdir -p "$OUT/o"; OUT="$(cd "$OUT" && pwd)"; CC="${CC:-gcc}"; NM="${NM:-$(${CC} -print-prog-name=nm)}"
JH="${JAVA_HOME:-$(dirname "$(dirname "$(readlink -f "$(command -v javac)")")")}"
C="-std=gnu11 -O2 -g1 -fPIC -fno-omit-frame-pointer -w -Werror=implicit-function-declaration -Werror=int-conversion"
$CC $C -shared "$H/tls.c" -o "$OUT/libbenchtls.so"
# the shim's assembly is written for Apple's assembler: the same instructions in GNU's spelling
elf() { sed -E 's/@PAGEOFF//; s/@PAGE\b//; s/(\[x[0-9]+, )(L?_?lx[A-Za-z0-9_]*)\]/\1:lo12:\2]/; s/(add x[0-9]+, x[0-9]+, )(L?_?lx[A-Za-z0-9_]+)/\1:lo12:\2/; s/\b_(lx[A-Za-z0-9_]*)/\1/g; s/_\\(name|label|impl)/\\\1/g; s/^\.section __TEXT.*/.section .rodata/; s/^\.section __DATA.*/.data/; s/^\.zerofill.*//; s/^\.subsections_via_symbols//; s/^\.private_extern/.hidden/; s/^(\s*)\.const$/\1.section .rodata/' "$1"; }
elf "$S/lx_va.s" | grep -vE '^LXVAR ' > "$OUT/o/va.s"; elf "$S/lx_jnitramp.s" > "$OUT/o/jnitramp.s"
for f in va jnitramp; do $CC -c "$OUT/o/$f.s" -o "$OUT/o/$f.o"; done
$CC -c "$H/stubs.S" -o "$OUT/o/stubs.o"
for f in loader libc egl ndk java compat audio vulkan; do $CC $C -I"$H/compat" -I"$JH/include" -I"$JH/include/linux" -c "$H/$f.c" -o "$OUT/o/$f.o"; done
for f in lx_dl lx_jni lx_nativeact lx_ndk lx_misc lx_config lx_looper lx_media lx_aaudio lx_sles lx_vulkan lx_gpu; do $CC $C -I"$H/compat" -include "$H/compat/bench_compat.h" -c "$S/$f.c" -o "$OUT/o/$f.o"; done
$CC $C -I"$H/compat" -include "$H/compat/bench_compat.h" -DBENCH_APPLE_SETNAME -c "$S/lx_pthread.c" -o "$OUT/o/lx_pthread.o"
# the table of Android names answered by this library (all lxs_ functions), except those Linux has itself
$NM "$OUT"/o/*.o | awk '$2 ~ /^[TDBR]$/ && $3 ~ /^lxs_/ {print substr($3, 5)}' | grep -vxE 'eventfd|eventfd_write|eventfd_read|timerfd_.*|missing|missing_c' | LC_ALL=C sort -u > "$OUT/names.txt"
{ echo 'struct lx_name { const char *name; void *addr; };'; while read -r n; do echo "extern char s_$n __asm__(\"lxs_$n\");"; done < "$OUT/names.txt"
  echo 'const struct lx_name lx_names[] = {'; while read -r n; do echo "  {\"$n\", &s_$n},"; done < "$OUT/names.txt"; echo '};'; echo "const long lx_nnames = $(wc -l < "$OUT/names.txt");"
  { grep -v '^#' "$S/gl.txt" | tr ' ' '\n' | sed '/^$/d'; sed -n 's/^LXS([^,]*, *\(gl[A-Za-z0-9_]*\),.*/\1/p' "$S"/*.c; } | LC_ALL=C sort -u > "$OUT/gl.txt"
  echo 'const char *const bench_gl_names[] = {'; sed 's/.*/  "&",/' "$OUT/gl.txt"; echo '};'; echo "const long bench_gl_count = $(wc -l < "$OUT/gl.txt");"; } > "$OUT/o/names.c"
$CC $C -c "$OUT/o/names.c" -o "$OUT/o/names.o"
$CC -shared -Wl,-Bsymbolic -Wl,-z,defs -o "$OUT/libbench.so" "$OUT"/o/*.o -lpthread -ldl -lm
echo "bench: $(wc -l < "$OUT/names.txt") Android functions, $(wc -l < "$OUT/gl.txt") GL functions as on iPhone, the rest from Linux"
