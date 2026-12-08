# Android-lite: LabCheckXAPK

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 29 classes
ctorfix: 0 constructors put back in 0 classes
app classes: 29 (dropped 0 that the runtime provides)
compat: 0 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 100.0% (227 of 227 framework uses), 0 missing classes, 0 missing members
## Missing Android classes (uses)

## Missing methods and fields in classes the runtime has (uses)

## Missing uses by package
autostub: 0 classes generated (0 overrides inherited from the runtime), 0 members added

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

## Notes (system actions)

## Log (last 200 lines)
```
droid: start lab.droid.check density 3.0 screen 1170x2289
```
