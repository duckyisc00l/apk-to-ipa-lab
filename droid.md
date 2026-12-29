# Android-lite: TurboRace

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 86 files in the APK, 0 under names that start with a dot
own APK kept for native code: 14M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 195 classes
ctorfix: 14 shared return tails copied onto their paths in 9 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 12 with too small a max stack, 7 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 195 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 69
compat: 2 missing methods rewritten, 7 without helper, 0 classes absent from the rt
java resources: 2 files from the APK added to app.jar
coverage: 98.4% (1463 of 1487 framework uses), 2 missing classes, 6 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 632 classes, 3181 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.ApplicationExitInfo (15)
- android.view.PixelCopy (1)

## Missing methods and fields in classes the runtime has (uses)
- android.media.AudioManager.startBluetoothSco()V (2)
- android.media.AudioManager.stopBluetoothSco()V (2)
- android.view.View.releasePointerCapture()V (1)
- android.view.View.requestPointerCapture()V (1)
- android.widget.EditText.onSelectionChanged(II)V (1)
- android.widget.FrameLayout.onGenericMotionEvent(Landroid/view/MotionEvent;)Z (1)

## Missing uses by package
- android.app: 15
- android.media: 4
- android.view: 3
- android.widget: 2
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 3181 app methods have code the JVM cannot map
lx: translated and assembled on Linux (233M for both iPhone and Simulator)
autostub: 3 classes generated (3 overrides inherited from the runtime), 6 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 18 views measured
- one-view relayout: 0.04 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.turborace.game density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/Unity: Failed to load 'libmain.so'

java.lang.UnsatisfiedLinkError: no main in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
E/Unity: Your hardware does not support this application.
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
native code folders in the APK: arm64-v8a (4 files)
download sha1 65eed2280587894d8df2d28073b4d9fc7267cc29, sha256 8b4bb51cf86c1556c5b75268c28999132d583f20c0de13bca35f06762958282f
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 3 classes generated (3 overrides inherited from the runtime), 6 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: TurboRace 1.0.4 (5), orientation landscape
icon: lab-appicon.png, with an asset catalog (written without Xcode)
reach: 3648 methods, under 60000: every class is kept
case fix: 65 classes renamed so no two names differ only in case (a Mac's disk ignores case)
lx: translation and assembly done on Linux; compiled the shim here
lx: OpenGL ES through Metal (ANGLE) linked in
lx: translated _burst_generated il2cpp main unity for MobiVM (5 archives per target)
    lib_burst_generated.so: code 365 KB, data 43 KB, 359 pointers, 464 exports, ADRP re-aimed 5686, canary loads 0, thread pointer stubs 0, unwind table fixes 0
    libil2cpp.so: code 72651 KB, data 8022 KB, 526628 pointers, 2359 exports, ADRP re-aimed 443170, canary loads 0, thread pointer stubs 6527, unwind table fixes 4664
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libmain.so: code 7 KB, data 8 KB, 20 pointers, 1 exports, ADRP re-aimed 19, canary loads 0, thread pointer stubs 1, unwind table fixes 0
    libunity.so: code 25333 KB, data 1632 KB, 61300 pointers, 489 exports, ADRP re-aimed 53054, canary loads 0, thread pointer stubs 4615, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 5474 instructions moved to stubs that keep it per thread
    imports: 487 bound (303 shim), 2 missing: __system_property_read gethostbyaddr
    lx: arm64: OpenGL ES through Metal (ANGLE chromium/8118.1)
    lx: arm64-simulator: OpenGL ES through Metal (ANGLE lab build: chromium/8118.1 + lab sim.patch d39da9a)
licences: notices for 3 parts in the app (licenses/THIRD-PARTY-NOTICES.txt)
tree shaker: off (native code looks Java up by name)
compiled-class cache: the runtime's classes changed shape, so every class is compiled anew
MobiVM heap: 9420m
classes unchanged since the last arm64-simulator build: 0 of 2756 (no earlier build here)
sim build: MobiVM crashed (exit 134), trying again
Simulator build: exit 0 in 254 s
OpenGL ES through Metal: libLabGL.dylib (6067 KB) in TurboRace.app
classes unchanged since the last arm64 build: 0 of 2756 (no earlier build here)
