# Android-lite: TurboRace

android.jar: /tmp/android-34.jar
assets: 115 files in the APK, 0 under names that start with a dot
own APK kept for native code: 21M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 195 classes
ctorfix: 14 shared return tails copied onto their paths in 9 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 12 with too small a max stack, 7 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 195 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 69
compat: 2 missing methods rewritten, 7 without helper, 0 classes absent from the rt
java resources: 2 files from the APK added to app.jar
coverage: 98.4% (1463 of 1487 framework uses), 2 missing classes, 6 missing members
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
autostub: 3 classes generated (3 overrides inherited from the runtime), 6 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Hung: where the main thread was stuck
    droid-watch: step 'wait 60000' running 49 s, heap 58 of 2048 MB; main thread TIMED_WAITING
    	at java.base@17.0.21.1/java.lang.Thread.sleep(Native Method)
    	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:160)
    	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:130)
    	at lab.droid.headless.Main.main(Main.java:74)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 60000` -> ok
- `shot 0-start` -> saved 0-start.png
- `tapxy 42% 79%` -> ok
- `wait 8000` -> ok
- `shot 1-race` -> saved 1-race.png
- `tapxy 85% 80%` -> ok
- `wait 2000` -> ok
- `tapxy 85% 80%` -> ok
- `wait 3000` -> ok
- `shot 2-driving` -> saved 2-driving.png
- `wait 8000` -> ok
- `shot 3-later` -> saved 3-later.png
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: 170 in c 2289x1170, 64 or more colours on screen

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 7 views measured
- one-view relayout: 0.02 ms, 7 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.turborace.game density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
