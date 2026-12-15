# Android-lite: Currency

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 0 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 328 classes
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 328 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 0 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 1 files from the APK added to app.jar
coverage: 100.0% (4838 of 4839 framework uses), 1 missing classes, 0 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.os.ParcelFormatException (1)

## Missing methods and fields in classes the runtime has (uses)

## Missing uses by package
- android.os: 1
verify: 0 of 4359 app methods have code the JVM cannot map
autostub: 1 classes generated (0 overrides inherited from the runtime), 0 members added, 0 filled in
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
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'EUR' -> nothing changed
- tap 'European Euro' -> nothing changed
- tap 'USD' -> the screen changed
- tap 'US dollar' -> nothing changed
- tap '0.932' -> the screen changed
- tap '1.073' -> the screen changed
- tap 'GBP' -> the screen changed
- tap 'Pound sterling' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 24 views measured
- one-view relayout: 0.15 ms, 15 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.billthefarmer.currency density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: focus android.widget.EditText{217ed35e id 7f05001e}
droid: focus android.widget.EditText{217ed35e id 7f05001e}
droid: focus android.widget.EditText{217ed35e id 7f05001e}
droid: focus android.widget.EditText{217ed35e id 7f05001e}
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
