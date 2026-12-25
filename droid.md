# Android-lite: Sandwired

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 227 files in the APK, 0 under names that start with a dot
own APK kept for native code: 4.8M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 209 classes
ctorfix: 15 shared return tails copied onto their paths in 10 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 9 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 208 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 68
compat: 1 missing methods rewritten, 7 without helper, 0 classes absent from the rt
java resources: 2 files from the APK added to app.jar
coverage: 98.4% (1524 of 1548 framework uses), 2 missing classes, 6 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 645 classes, 3264 methods read, 0 MobiVM can't read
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
verify: 0 of 3264 app methods have code the JVM cannot map
lx: translated and assembled on Linux (107M for both iPhone and Simulator)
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
- one-view relayout: 0.03 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.patyczak232323.jangs density 3.0 screen 1170x2289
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
native code folders in the APK: arm64-v8a (5 files)
download sha1 2650abe60cad3bc6433cb35eb06636b6672414d6, sha256 3f21a6f5f2b0cead43becb7a1a987b159e4a8262310b8b851fc888f755e94717
signer Owner: CN=JANGS, O=patyczak232323
signer SHA1: A4:F6:F4:47:B9:9D:89:08:9E:1E:EF:1F:FA:30:BA:97:ED:CD:3A:83
signer SHA256: AE:49:93:AB:52:3E:C0:8E:6C:D6:5D:98:00:97:25:43:46:14:F1:09:49:65:E1:40:1B:93:97:19:05:65:B1:F8
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 3 classes generated (3 overrides inherited from the runtime), 6 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: Sandwired 1.1.0 (17), orientation any
icon: lab-appicon.png, with an asset catalog (written without Xcode)
reach: 3730 methods, under 60000: every class is kept
case fix: 70 classes renamed so no two names differ only in case (a Mac's disk ignores case)
lx: translation and assembly done on Linux; compiled the shim here
lx: translated c++_shared il2cpp main swappywrapper unity for MobiVM (6 archives per target)
    libc++_shared.so: code 1236 KB, data 86 KB, 4258 pointers, 2336 exports, ADRP re-aimed 2396, canary loads 0, thread pointer stubs 0, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libil2cpp.so: code 30577 KB, data 4473 KB, 200851 pointers, 2416 exports, ADRP re-aimed 220326, canary loads 0, thread pointer stubs 1584, unwind table fixes 2981
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libmain.so: code 19 KB, data 20 KB, 21 pointers, 1 exports, ADRP re-aimed 15, canary loads 0, thread pointer stubs 1, unwind table fixes 0
    libswappywrapper.so: code 201 KB, data 32 KB, 680 pointers, 479 exports, ADRP re-aimed 1136, canary loads 0, thread pointer stubs 83, unwind table fixes 0
    libunity.so: code 11456 KB, data 1275 KB, 20827 pointers, 7 exports, ADRP re-aimed 31589, canary loads 0, thread pointer stubs 1796, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2021 instructions moved to stubs that keep it per thread
    imports: 426 bound (263 shim), 2 missing: __system_property_read process_vm_readv
tree shaker: off (native code looks Java up by name)
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 2692 of 2696
Simulator build: exit 0 in 27 s
classes unchanged since the last arm64 build: 2692 of 2696
