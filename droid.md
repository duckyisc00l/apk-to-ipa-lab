# Android-lite: BeltzTest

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
- full relayout: 0.2 ms, 18 views measured
- one-view relayout: 0.09 ms, 8 views measured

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
droid: full screen on
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
native code folders in the APK: arm64-v8a (6 files)
download sha1 486376dc90db68b65186138239797b688be872cf, sha256 1ac4b4543a18a36614cdda9686f4c4334de45d3502c73170bf87a3fc22660fff
