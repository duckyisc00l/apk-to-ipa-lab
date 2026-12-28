# Android-lite: FlappyBirdHold

android.jar: /tmp/android-34.jar
assets: 131 files in the APK, 0 under names that start with a dot
own APK kept for native code: 12M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 129 classes
ctorfix: 4 shared return tails copied onto their paths in 3 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 8 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 127 (dropped 2 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 48
compat: 0 missing methods rewritten, 4 without helper, 0 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 99.8% (1507 of 1510 framework uses), 1 missing classes, 2 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.PixelCopy (1)

## Missing methods and fields in classes the runtime has (uses)
- android.media.AudioManager.startBluetoothSco()V (1)
- android.media.AudioManager.stopBluetoothSco()V (1)

## Missing uses by package
- android.media: 2
- android.view: 1
verify: 0 of 2918 app methods have code the JVM cannot map
autostub: 2 classes generated (0 overrides inherited from the runtime), 2 members added, 0 filled in
a32 bench: 326M for MonoPosixHelper _burst_generated main mono-native monobdwgc-2.0 unity
a32: 6133106 instructions, 62 not translated, 537 imports (report: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/a32b/o/a32.report.txt)
a32java: 1 Java_* functions for the Java side, 2 without a descriptor in the jar (left out)
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 30000` -> ok
- `shot 0-start` -> saved 0-start.png
- `tapxy 27% 79%` -> ok
- `wait 2000` -> ok
- `shot 1-started` -> saved 1-started.png
- `swipe 50% 50% 50% 50% 150` -> ok
- `wait 100` -> ok
- `swipe 50% 50% 50% 50% 150` -> ok
- `wait 100` -> ok
- `swipe 50% 50% 50% 50% 150` -> ok
- `wait 100` -> ok
- `swipe 50% 50% 50% 50% 150` -> ok
- `wait 100` -> ok
- `shot 2-flapping` -> saved 2-flapping.png
- `swipe 50% 50% 50% 50% 150` -> ok
- `wait 100` -> ok
- `swipe 50% 50% 50% 50% 150` -> ok
- `wait 100` -> ok
- `swipe 50% 50% 50% 50% 150` -> ok
- `wait 100` -> ok
- `shot 3-flapping-more` -> saved 3-flapping-more.png
- `wait 6000` -> ok
- `shot 4-later` -> saved 4-later.png
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: 1115 in SurfaceView 1170x2289, 64 or more colours on screen

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.02 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.DefaultCompany.FlappyBird density 3.0 screen 1170x2289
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
