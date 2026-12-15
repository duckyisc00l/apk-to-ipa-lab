# Android-lite: LabCheckWide

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 0 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 45 classes
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 45 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 0 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 100.0% (461 of 461 framework uses), 0 missing classes, 0 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)

## Missing methods and fields in classes the runtime has (uses)

## Missing uses by package
verify: 0 of 2389 app methods have code the JVM cannot map
autostub: 0 classes generated (0 overrides inherited from the runtime), 0 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 1500` -> ok
- `shot 01-start` -> saved 01-start.png
- `dump 01-start` -> saved 01-start.tree.txt
- `expect text:Translated from Android` -> PASS
- `expect text:Count: 0` -> PASS
- `tap text:+1` -> ok
- `tap text:+1` -> ok
- `tap text:+1` -> ok
- `expect text:Count: 3` -> PASS
- `tap text:Say hi` -> ok
- `expect text:Type a name first` -> PASS
- `type class:EditText Jordan` -> ok
- `tap text:Say hi` -> ok
- `expect text:Hi Jordan!` -> PASS
- `tap text:Dark card` -> ok
- `shot 02-dark` -> saved 02-dark.png
- `tap text:L` -> ok
- `tap text:Reset` -> ok
- `expect text:Reset the counter?` -> PASS
- `shot 03-dialog` -> saved 03-dialog.png
- `tap text:OK` -> ok
- `expect text:Count: 0` -> PASS
- `tap text:Open list` -> ok
- `wait 500` -> ok
- `expect text:Banana` -> PASS
- `shot 04-list` -> saved 04-list.png
- `tap text:Banana` -> ok
- `wait 500` -> ok
- `expect text:Picked: Banana` -> PASS
- `tap text:Draw dots` -> ok
- `wait 500` -> ok
- `tap class:DotView` -> ok
- `shot 05-draw` -> saved 05-draw.png
- `back` -> ok
- `wait 500` -> ok
- `expect text:Picked: Banana` -> PASS
- `tap text:Small` -> ok
- `wait 300` -> ok
- `shot 06-spinner` -> saved 06-spinner.png
- `tap text:Large` -> ok
- `expect text:Large` -> PASS
- `expectnot text:Small` -> PASS
- `wait 300` -> ok
- `tap text:About` -> ok
- `expect text:Lab Check lab.droid.check` -> PASS
- `tap text:OK` -> ok
- `shot 07-end` -> saved 07-end.png
- `tap text:Notes` -> ok
- `wait 500` -> ok
- `expect text:First note from SQLite` -> PASS
- `expect text:Stars: 3` -> PASS
- `expect text:1 note, version 2` -> PASS
- `type class:EditText Milk and bread` -> ok
- `tap text:Add note` -> ok
- `wait 300` -> ok
- `expect text:Milk and bread` -> PASS
- `expect text:2 notes, version 2` -> PASS

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
missing parts: 0 Android parts called but not translated; 100.0% of Android uses covered
autostub: 0 classes generated (0 overrides inherited from the runtime), 0 members added, 0 filled in
app: Lab Check 1.2 (3), orientation any
icon: lab-appicon.png, with an asset catalog
Simulator build: exit 0 in 354 s
iPhone build: exit 0 in 291 s
total 46520
drwxr-xr-x   5 runner  staff       160 Dec 15 13:29 .
drwxr-xr-x  12 runner  staff       384 Dec 15 13:24 ..
drwxrwxrwx  17 runner  staff       544 Dec 15 13:29 LabCheckWide.app
drwxrwxrwx   3 runner  staff        96 Dec 15 13:28 LabCheckWide.app.dSYM
-rw-rw-rw-   1 runner  staff  23111899 Dec 15 13:29 LabCheckWide.ipa
missing parts: 0 Android parts called but not translated; 100.0% of Android uses covered; IPA built
