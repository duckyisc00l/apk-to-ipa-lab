# a32: 32-bit ARM code for 64-bit iPhones

Most free hobby Unity games on GitHub (53 of 99 counted on Dec 25) ship only 32-bit ARM code (`lib/armeabi-v7a`),
nearly all built with Unity's Mono. iPhones run 64-bit code only and let an app make no code while it runs, so
`lx` (which keeps 64-bit code as it is) can't take them. `a32.py` recompiles 32-bit ARM and Thumb-2 code into
64-bit ARM code ahead of time.

* `elf32.py`: reads a 32-bit ARM shared library (segments, symbols, relocations).
* `a32.py OUT.S lib.so ...`: finds the code by following it from its entry points and writes one assembly file.
  Guest memory is a 4 GB window (x28 + 32-bit address); guest registers live in host registers; branches through
  pointers go through a dispatcher. The report beside the output lists anything it couldn't translate.
* `a32rt.S`, `a32rt.c`, `a32rt.h`: entering and leaving guest code (`a32_call`), the dispatcher, ARM run-time ABI
  helpers (division...), binding imports; an import with a C handler goes through a bridge that saves the guest's
  registers, calls `handler(ctx)` and restores them.
* `a32libc.c`: C library handlers: a heap inside the window (so guest pointers stay 32-bit), strings, the printf family
  (arguments read from the guest's registers, stack or va_list), Android logging, time.
* `test/run.sh [N]`: builds `test/tN.c` for 32-bit ARM, recompiles it, links it with a native 64-bit build of the
  same file and checks that both agree (`qemu-aarch64-static` on x86 machines).

Unity's Mono library carries Mono's interpreter (`mono_ee_interp_init`, `mono_jit_set_aot_mode`), so a Mono game can
run its scripts without making code at run time.

State (Dec 25): integer Thumb-2 and ARM code, memory, IT blocks, calls, switch tables, 64-bit maths, VFP floating
point and NEON vectors, C library calls: tests 1-3 agree 327/327, 375/375, 33/33. Next: what a real Unity Mono game
lacks (a32-scan workflow), then JNI, GL, threads.
