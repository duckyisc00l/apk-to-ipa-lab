# ci/natives/bench: a game's own Android code, running on Linux

The translator's games used to need a Mac for every check, an hour a round. This runs the same game on an ordinary
arm64 Linux machine (GitHub's free `ubuntu-24.04-arm`: 4 cores, 16 GB, plentiful) in about three minutes.

    gh workflow run natives-bench.yml -f apps="Beltz gh:Carapacik/Beltz:Beltz-2.0.apk"
    gh workflow run natives-bench.yml                       # all the test games of ../games.txt, side by side

Results: branch `r-bench-NAME` (`headless/*.png` screenshots, `headless-console.log`, `headless/headless.md` with
"native frames: N"). `natives-batch` runs it beside its builds.

## What is real and what stands in

| part | on the bench |
|---|---|
| the app's `.so` files | the very same bytes, loaded by `loader.c` (an ELF loader of our own) |
| Java | the same runtime (`ci/droid/runtime`) and the same converted `app.jar`, on a normal JVM instead of MobiVM |
| NDK and JNI layer | the iPhone shim's own files (`../lx/shim`: windows, loopers, input, assets, sound, JNI wrapper, Vulkan bridge) |
| Android's libc | glibc, with the differences bridged in `libc.c` |
| OpenGL ES | Mesa, drawn by the processor, held to what an iPhone has: OpenGL ES 3.0, its extension list, its functions |
| Vulkan | Mesa's software driver dressed as MoltenVK on an iPhone (`vulkan.c`); for the same apps as on iPhone (`../lx/wants-vulkan.sh`) |
| sound | Apple's AudioQueue as a silent speaker that runs in real time (`audio.c`) |

So faults between a game and the runtime show here first: missing or wrongly answered Java methods, start-up order,
windows, taps, files, libraries, graphics set-up. Four things still need the Simulator or a phone: Apple's own OpenGL
ES and Metal, MobiVM's compiled Java (its class library is Android 4.4's), the arm64 translation itself, and speed,
heat and touch.

## Reading a result

* `native frames: 0` or few, and "no new frame since the last screenshot": the console then lists every thread that
  sits inside the game's libraries, with its call chain (`lx: thread ... is at libunity.so+0x...`).
* `lx-jni: method X (...): not found`: Java the game asked for and the runtime lacks.
* `lx: a condition wait has lasted 10 s`: often harmless (a worker with nothing to do); suspicious on the main or
  render thread.
* a crash prints the library, the offset and the chain of calls; `hs_err.log` has the JVM's side.
* `mmap: ... refused`, or `... more than iPhones before the 12 give an app`: engines reserve addresses far ahead of use, and
  how many an app gets depends on the phone: about 50 GB from iPhone 12 on, about 7 before (under 5 in one piece). The
  Simulator has no such limit, so only the bench and a real phone show it. `BENCH_VA_GB=7` plays an older iPhone, `=0` lifts
  the limit. Unreal 5's 48 GB are cut to 3 before the library is translated (`../lx/unreal.py`).
* Settings after a `|`: `NAME URL | LX_TRACE_DL=1, LX_GPU=Mali-G715, BENCH_VULKAN=0, LX_TRACE_JNI=1`.
* `BENCH_TRACE=AInputQueue_getEvent+AMotionEvent_getX` writes down every call of those functions (first arguments, caller),
  `BENCH_TRACE=lib.so:` everything one library calls, `BENCH_TRACE=1` everything (slow in a big engine).
