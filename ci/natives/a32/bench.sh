#!/bin/bash
# ci/natives/a32/bench.sh OUT BENCH LIB.so...   (arm64 Linux: the test bench, ci/natives/bench)
# The app's 32-bit ARM libraries on the Linux bench: recompiled as for the iPhone (a32.py), with the runtime built
# for Linux (glibc does the C library's work, as in the tests), into OUT/liba32bench.so, which needs BENCH/libbench.so.
# Loaded after libbench.so, it hands its start function to lab.natives.Lx.start0 (lx_set_a32_start). The shim
# functions the runtime calls go to libbench.so where it has them (windows, input, assets, its EGL) and otherwise to
# Mesa's own EGL and OpenGL ES functions of the same name.
# A32_JAR (optional): the app's classes, for the Java_* exports' descriptors.
set -euo pipefail
OUT="$1"; BENCH="$(cd "$2" && pwd)"; shift 2
HERE="$(cd "$(dirname "$0")" && pwd)"
mkdir -p "$OUT/o"; OUT="$(cd "$OUT" && pwd)"; CC="${CC:-gcc}"; NM="${NM:-$($CC -print-prog-name=nm)}"
. "$HERE/py.sh"
$PYA "$HERE/a32.py" "$OUT/o/a32.S" "$@" | tee "$OUT/a32.txt"
$PYA "$HERE/a32java.py" "$OUT/o/a32java.S" ${A32_JAR:+--jar "$A32_JAR"} "$@" | tee -a "$OUT/a32.txt"
C="-O1 -g0 -fPIC -w"
for f in a32rt a32libc a32jni a32sys a32sys_hand a32sys_more a32gl a32gl_hand a32ndk a32sles a32lx a32interp; do
  $CC $C ${A32_CFLAGS:-} -I"$HERE" -c "$HERE/$f.c" -o "$OUT/o/$f.o"; done
$CC -c "$HERE/a32rt.S" -o "$OUT/o/a32rt_s.o"; $CC -c "$HERE/a32jnistubs.S" -o "$OUT/o/a32jnistubs_s.o"
# every lxs_ name the runtime calls: libbench.so's own where it has one, else Mesa's function without the prefix
$NM -u "$OUT"/o/*.o | awk '{print $NF}' | grep '^lxs_' | LC_ALL=C sort -u > "$OUT/lxs.txt"
python3 -I - "$OUT/lxs.txt" "$OUT/o/fwd.S" <<'PY'
import sys
names = [l.strip() for l in open(sys.argv[1]) if l.strip()]
o = [".text", ".p2align 2"]
for k, n in enumerate(names):
    o += [".globl %s" % n, ".type %s, %%function" % n, "%s:" % n, "    adrp x16, a32b_ptrs + %d" % (8 * k),
          "    ldr x16, [x16, :lo12:a32b_ptrs + %d]" % (8 * k), "    cbz x16, a32b_none", "    br x16"]
o += ["a32b_none:", "    mov x0, #0", "    ret", ".data", ".p2align 3", ".globl a32b_ptrs", "a32b_ptrs:", "    .zero %d" % (8 * max(1, len(names))),
      ".section .rodata", ".globl a32b_count", "a32b_count: .word %d" % len(names), ".p2align 3", ".globl a32b_names", "a32b_names:"]
o += ["    .quad La32b_n%d" % k for k in range(len(names))]
o += ['La32b_n%d: .asciz "%s"' % (k, n) for k, n in enumerate(names)]
open(sys.argv[2], "w").write("\n".join(o) + "\n")
PY
cat > "$OUT/o/a32bench.c" <<'EOF'
#define _GNU_SOURCE
#include <dlfcn.h>
#include <stdint.h>
#include <stdio.h>
int32_t a32_lx_start(void *vm, void *env);
void lx_set_a32_start(int32_t (*f)(void *, void *));
#include <stddef.h>
int a32_describe_thread(const void *pc, const unsigned long long *regs, char *out, size_t n);
extern void *a32b_ptrs[]; extern const int a32b_count; extern const char *const a32b_names[];
__attribute__((constructor)) static void a32b_init(void) {
    Dl_info d; void *bench = NULL, *gl = dlopen("libGLESv2.so.2", RTLD_NOW | RTLD_GLOBAL), *egl = dlopen("libEGL.so.1", RTLD_NOW | RTLD_GLOBAL);
    if (dladdr((void *)lx_set_a32_start, &d) && d.dli_fname) bench = dlopen(d.dli_fname, RTLD_NOW | RTLD_NOLOAD);
    void *(*gpa)(const char *) = egl ? (void *(*)(const char *))dlsym(egl, "eglGetProcAddress") : NULL;
    int own = 0, mesa = 0, none = 0;
    for (int i = 0; i < a32b_count; i++) {
        const char *n = a32b_names[i], *bare = n + 4; void *p = bench ? dlsym(bench, n) : NULL;
        if (p) { own++; } else { p = gl ? dlsym(gl, bare) : NULL; if (!p && egl) p = dlsym(egl, bare); if (!p && gpa) p = gpa(bare); if (p) mesa++; else none++; }
        a32b_ptrs[i] = p;
    }
    lx_set_a32_start(a32_lx_start);
    void (*set_desc)(int (*)(const void *, const unsigned long long *, char *, size_t)) =
        bench ? (void (*)(int (*)(const void *, const unsigned long long *, char *, size_t)))dlsym(bench, "bench_set_a32_describe") : NULL;
    if (set_desc) set_desc(a32_describe_thread);
    fprintf(stderr, "a32 bench: 32-bit libraries ready (%d shim functions from the bench, %d from Mesa, %d missing)\n", own, mesa, none);
}
EOF
$CC $C -c "$OUT/o/a32bench.c" -o "$OUT/o/a32bench.o"
$CC -c "$OUT/o/fwd.S" -o "$OUT/o/fwd.o"
$CC -c "$OUT/o/a32java.S" -o "$OUT/o/a32java.o"
# clang's assembler takes a couple of minutes on a big engine; GNU as took over 45 (Flappy Bird, Dec 25)
ASM="${A32_AS:-$(command -v clang || command -v clang-18 || echo "$CC")}"
echo "a32 bench: assembling with $ASM" >> "$OUT/a32.txt"
"$ASM" -c "$OUT/o/a32.S" -o "$OUT/o/a32.o"   # .incbin finds the libraries' images beside it
$CC -shared -Wl,-Bsymbolic -Wl,-z,defs -o "$OUT/liba32bench.so" "$OUT"/o/*.o -L"$BENCH" -Wl,--no-as-needed -lbench -Wl,--as-needed -Wl,-rpath,"$BENCH" ${A32_LDFLAGS:-} -lz -lm -lpthread -ldl
rm -f "$OUT"/o/a32.S "$OUT"/o/*.bin
echo "a32 bench: $(du -h "$OUT/liba32bench.so" | cut -f1) for$(for so in "$@"; do n=$(basename "$so" .so); printf ' %s' "${n#lib}"; done)"
