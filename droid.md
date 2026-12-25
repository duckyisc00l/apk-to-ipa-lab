# Android-lite: ColorBlockJam

android.jar: /tmp/android-34.jar
assets: 17 files in the APK, 0 under names that start with a dot
own APK kept for native code: 15M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 174 classes
ctorfix: 10 shared return tails copied onto their paths in 6 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 7 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 173 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 50
compat: 0 missing methods rewritten, 4 without helper, 0 classes absent from the rt
java resources: 1 files from the APK added to app.jar
coverage: 99.8% (1757 of 1761 framework uses), 1 missing classes, 3 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.PixelCopy (1)

## Missing methods and fields in classes the runtime has (uses)
- android.media.AudioManager.startBluetoothSco()V (1)
- android.media.AudioManager.stopBluetoothSco()V (1)
- android.widget.EditText.onSelectionChanged(II)V (1)

## Missing uses by package
- android.media: 2
- android.view: 1
- android.widget: 1
verify: 0 of 3003 app methods have code the JVM cannot map
autostub: 2 classes generated (0 overrides inherited from the runtime), 4 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 20000` -> ok
- `shot 0-start` -> saved 0-start.png
- `tapxy 50% 72%` -> ok
- `wait 6000` -> ok
- `shot 1-boosters` -> saved 1-boosters.png
- `tapxy 50% 63%` -> ok
- `wait 6000` -> ok
- `shot 1b-level` -> saved 1b-level.png
- `tapxy 50% 50%` -> ok
- `wait 3000` -> ok
- `shot 2-tapped` -> saved 2-tapped.png
- `wait 6000` -> ok
- `shot 3-later` -> saved 3-later.png
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: 313 in f 1170x2289, 64 or more colours on screen

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 7 views measured
- one-view relayout: 0.02 ms, 7 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.furkantokkan.colorblockjamcase2026 density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
audio: pcm stream 24000 Hz, 2 ch, buffer 2048 frames
audio: pcm peak 0.0 after 3 writes
audio: pcm peak 0.0 after 30 writes
audio: pcm peak 0.0 after 300 writes
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
