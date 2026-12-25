# Android-lite: DuneDrift

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 64 files in the APK, 0 under names that start with a dot
own APK kept for native code: 7.3M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 214 classes
ctorfix: 5 shared return tails copied onto their paths in 4 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 13 with too small a max stack, 8 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 214 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 76
compat: 5 missing methods rewritten, 7 without helper, 0 classes absent from the rt
java resources: 2 files from the APK added to app.jar
coverage: 98.5% (1593 of 1617 framework uses), 2 missing classes, 6 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 651 classes, 3167 methods read, 0 MobiVM can't read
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
stack sizes recomputed in 1 classes; verify: 0 of 3167 app methods have code the JVM cannot map
lx: translated and assembled on Linux (195M for both iPhone and Simulator)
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
droid: start com.dunedrift.game density 3.0 screen 1170x2289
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
native code folders in the APK: arm64-v8a (6 files)
download sha1 7bfc012715dfd597a28492fead9605d50db40d56, sha256 aec3edcaab065cf4545b703f34c32009bb4816774a490de722f796b6b5c35c9f
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 3 classes generated (3 overrides inherited from the runtime), 6 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: Dune Drift 0.9.0 (1), orientation landscape
icon: lab-appicon.png, with an asset catalog (written without Xcode)
reach: 3657 methods, under 60000: every class is kept
case fix: 75 classes renamed so no two names differ only in case (a Mac's disk ignores case)
lx: translation and assembly done on Linux; compiled the shim here
lx: translated _burst_generated c++_shared il2cpp main swappywrapper unity for MobiVM (7 archives per target)
    lib_burst_generated.so: code 499 KB, data 59 KB, 496 pointers, 635 exports, ADRP re-aimed 1996, canary loads 0, thread pointer stubs 0, unwind table fixes 0
    libc++_shared.so: code 1236 KB, data 86 KB, 4258 pointers, 2336 exports, ADRP re-aimed 2396, canary loads 0, thread pointer stubs 0, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libil2cpp.so: code 59925 KB, data 6837 KB, 430420 pointers, 2408 exports, ADRP re-aimed 305853, canary loads 0, thread pointer stubs 5057, unwind table fixes 2640
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libmain.so: code 19 KB, data 20 KB, 21 pointers, 1 exports, ADRP re-aimed 15, canary loads 0, thread pointer stubs 1, unwind table fixes 0
    libswappywrapper.so: code 203 KB, data 35 KB, 700 pointers, 497 exports, ADRP re-aimed 1300, canary loads 0, thread pointer stubs 83, unwind table fixes 0
    libunity.so: code 20223 KB, data 1743 KB, 32050 pointers, 7 exports, ADRP re-aimed 40768, canary loads 0, thread pointer stubs 2710, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 5262 instructions moved to stubs that keep it per thread
    imports: 407 bound (242 shim), 3 missing: __system_property_read gethostbyaddr process_vm_readv
tree shaker: off (native code looks Java up by name)
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 2679 of 2679
Simulator build: exit 0 in 13 s
classes unchanged since the last arm64 build: 2679 of 2679
