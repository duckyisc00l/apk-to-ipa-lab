# Android-lite: ImagePipe

android.jar: /tmp/android-34.jar
assets: 0 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 60 classes
ctorfix: 6 shared return tails copied onto their paths in 5 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 5 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 60 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 1 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 1 files from the APK added to app.jar
coverage: 99.7% (4257 of 4270 framework uses), 2 missing classes, 1 missing members
type limit: already in MobiVM's compiler
sootcheck: 497 classes, 2593 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.ExifInterface (7)
- android.media.MediaScannerConnection (5)

## Missing methods and fields in classes the runtime has (uses)
- android.content.Intent.createChooser(Landroid/content/Intent;Ljava/lang/CharSequence;Landroid/content/IntentSender;)Landroid/content/Intent; (1)

## Missing uses by package
- android.media: 12
- android.content: 1
verify: 0 of 2593 app methods have code the JVM cannot map
autostub: 4 classes generated (0 overrides inherited from the runtime), 1 members added, 0 filled in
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
- `explore 8` -> 5 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Do not show again' -> the screen changed
- tap 'OK' -> the screen changed
- tap 'SHRINK' -> nothing changed
- tap 'max. w&h' -> opened a dialog
- tap 'Load a picture from your galle' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 61 views measured
- one-view relayout: 0.06 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 0.5 ms, worst 6.3 ms over 5 taps
- frame rate after taps: 60.0 fps (0 of 450 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.kaffeemitkoffein.imagepipe density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
