# Android-lite: Sandwired

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 227 files in the APK, 0 under names that start with a dot
own APK kept for native code: 4.8M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 209 classes
ctorfix: 15 shared return tails copied onto their paths in 10 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 9 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 33 newer members added to dalvik/system/VMRuntime, java/net/NetworkInterface, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 208 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 68
compat: 1 missing methods rewritten, 7 without helper, 0 classes absent from the rt
java resources: 2 files from the APK added to app.jar
coverage: 98.5% (1525 of 1548 framework uses), 2 missing classes, 5 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.ApplicationExitInfo (15)
- android.view.PixelCopy (1)

## Missing methods and fields in classes the runtime has (uses)
- android.media.AudioManager.startBluetoothSco()V (2)
- android.media.AudioManager.stopBluetoothSco()V (2)
- android.view.View.releasePointerCapture()V (1)
- android.view.View.requestPointerCapture()V (1)
- android.widget.EditText.onSelectionChanged(II)V (1)

## Missing uses by package
- android.app: 15
- android.media: 4
- android.view: 3
- android.widget: 1
verify: 0 of 3264 app methods have code the JVM cannot map
lx: translated and assembled on Linux (107M for both iPhone and Simulator)
autostub: 3 classes generated (3 overrides inherited from the runtime), 5 members added, 0 filled in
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
- one-view relayout: 0.05 ms, 8 views measured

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
missing parts: 0 Android parts called but not translated; 5 native libraries; 98.5% of Android uses covered
