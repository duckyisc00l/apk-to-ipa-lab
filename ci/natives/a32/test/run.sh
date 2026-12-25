#!/bin/sh
# a32 tests on Linux: build each test library for 32-bit ARM (Thumb-2, as Android's armeabi-v7a), recompile it with
# a32.py, link it with the runtime and a native 64-bit build of the same C code, and run it (under qemu on x86).
set -e
cd "$(dirname "$0")"; mkdir -p out
CC32="clang -fno-math-errno -target armv7a-linux-androideabi21 -mthumb -O2 -fPIC -ffreestanding -nostdlib -shared -fuse-ld=lld ${A32_CFLAGS:--mfloat-abi=softfp -mfpu=neon}"
ZL=${A32_ZLIB:-/tmp/zl/inst}; [ -d "$ZL" ] && X64Z="-I$ZL/include -L$ZL/lib"
X64=aarch64-linux-gnu-gcc; RUN=""; [ "$(uname -m)" = aarch64 ] || RUN=qemu-aarch64-static
for t in ${*:-1}; do
  $CC32 -Wl,-soname,libt$t.so t$t.c -o out/libt$t.so
  more=""; if [ -f t${t}b.c ]; then $CC32 -Wl,-soname,libt${t}b.so t${t}b.c -o out/libt${t}b.so; more=out/libt${t}b.so; fi   # a second library
  python3 -I ../a32.py out/t$t.S out/libt$t.so $more
  $X64 -O2 -fno-math-errno -ffp-contract=off -c t$t.c -o out/ref$t.o && aarch64-linux-gnu-nm --defined-only -g out/ref$t.o | awk '{print $3" ref_"$3}' > out/ref$t.syms && aarch64-linux-gnu-objcopy --redefine-syms=out/ref$t.syms out/ref$t.o
  $X64 $X64Z -O1 -static -o out/test$t test$t.c ../a32rt.c ../a32libc.c ../a32rt.S ../a32jni.c ../a32jnistubs.S ../a32sys.c ../a32sys_hand.c ../a32gl.c ../a32gl_hand.c ../a32ndk.c ../a32sys_more.c ../a32sles.c ../a32interp.c out/t$t.S out/ref$t.o -lm -lz -lpthread
  $RUN out/test$t
done
