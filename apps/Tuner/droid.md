# Android-lite: Tuner

android.jar: /tmp/android-34.jar
assets: 0 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 53 classes
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 136 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 53 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 0 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 1 files from the APK added to app.jar
coverage: 100.0% (2577 of 2577 framework uses), 0 missing classes, 0 missing members
type limit: already in MobiVM's compiler
sootcheck: 490 classes, 2461 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)

## Missing methods and fields in classes the runtime has (uses)

## Missing uses by package
verify: 0 of 2461 app methods have code the JVM cannot map
autostub: 0 classes generated (0 overrides inherited from the runtime), 0 members added, 0 filled in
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
- `explore 8` -> 2 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- BitmapShader

## Exploring (taps on the app's screens)
- tap '+0' -> nothing changed
- tap '-0' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 17 views measured
- one-view relayout: 0.02 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 0.4 ms, worst 0.4 ms over 2 taps
- frame rate after taps: 60.0 fps (0 of 180 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.billthefarmer.tuner density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
audio: microphone 11025 Hz, 1 ch (bench tone)
droid-missing: BitmapShader
```

## Not covered yet: Android parts the app called while running (calls)
- BitmapShader (2)
