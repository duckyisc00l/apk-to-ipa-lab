# Android-lite: BeltzL

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 24 files in the APK, 0 under names that start with a dot
own APK kept for native code: 6.1M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 211 classes
ctorfix: 6 shared return tails copied onto their paths in 5 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 14 with too small a max stack, 8 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 211 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 64
compat: 3 missing methods rewritten, 7 without helper, 0 classes absent from the rt
java resources: 2 files from the APK added to app.jar
coverage: 98.2% (1385 of 1411 framework uses), 2 missing classes, 7 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 648 classes, 3253 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.ApplicationExitInfo (15)
- android.view.PixelCopy (1)

## Missing methods and fields in classes the runtime has (uses)
- android.media.AudioManager.startBluetoothSco()V (2)
- android.media.AudioManager.stopBluetoothSco()V (2)
- android.widget.EditText.onSelectionChanged(II)V (2)
- android.app.Activity.onMultiWindowModeChanged(ZLandroid/content/res/Configuration;)V (1)
- android.view.View.releasePointerCapture()V (1)
- android.view.View.requestPointerCapture()V (1)
- android.widget.FrameLayout.onGenericMotionEvent(Landroid/view/MotionEvent;)Z (1)

## Missing uses by package
- android.app: 16
- android.media: 4
- android.view: 3
- android.widget: 3
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 3253 app methods have code the JVM cannot map
lx: translated and assembled on Linux (156M for both iPhone and Simulator)
autostub: 3 classes generated (3 overrides inherited from the runtime), 7 members added, 0 filled in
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
droid: start com.carapacik.beltz density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/Unity: Failed to load 'libmain.so'

java.lang.UnsatisfiedLinkError: no main in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
E/Unity: Your hardware does not support this application.
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
native code folders in the APK: arm64-v8a (6 files)
download sha1 486376dc90db68b65186138239797b688be872cf, sha256 1ac4b4543a18a36614cdda9686f4c4334de45d3502c73170bf87a3fc22660fff
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 3 classes generated (3 overrides inherited from the runtime), 7 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: Beltz 2.0 (10), orientation portrait
icon: lab-appicon.png, with an asset catalog (written without Xcode)
reach: 3748 methods, under 60000: every class is kept
case fix: 44 classes renamed so no two names differ only in case (a Mac's disk ignores case)
lx: translation and assembly done on Linux; compiled the shim here
lx: translated _burst_generated c++_shared il2cpp main swappywrapper unity for MobiVM (7 archives per target)
    lib_burst_generated.so: code 422 KB, data 22 KB, 384 pointers, 489 exports, ADRP re-aimed 1148, canary loads 0, thread pointer stubs 0, unwind table fixes 0
    libc++_shared.so: code 1236 KB, data 86 KB, 4258 pointers, 2336 exports, ADRP re-aimed 2396, canary loads 0, thread pointer stubs 0, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libil2cpp.so: code 43870 KB, data 5666 KB, 329169 pointers, 2412 exports, ADRP re-aimed 250613, canary loads 0, thread pointer stubs 4602, unwind table fixes 4636
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libmain.so: code 19 KB, data 20 KB, 21 pointers, 1 exports, ADRP re-aimed 15, canary loads 0, thread pointer stubs 1, unwind table fixes 0
    libswappywrapper.so: code 203 KB, data 35 KB, 700 pointers, 497 exports, ADRP re-aimed 1300, canary loads 0, thread pointer stubs 83, unwind table fixes 0
    libunity.so: code 18906 KB, data 1578 KB, 32061 pointers, 7 exports, ADRP re-aimed 37978, canary loads 0, thread pointer stubs 2932, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 5291 instructions moved to stubs that keep it per thread
    imports: 404 bound (244 shim), 3 missing: __system_property_read gethostbyaddr process_vm_readv
tree shaker: off (native code looks Java up by name)
MobiVM heap: 9420m
classes unchanged since the last arm64-simulator build: 2651 of 2679
Simulator build: exit 0 in 23 s
classes unchanged since the last arm64 build: 2651 of 2679
