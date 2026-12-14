# Android-lite: LabCheckM

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 38 classes
ctorfix: 0 constructors put back in 0 classes
app classes: 38 (dropped 0 that the runtime provides)
compat: 0 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 100.0% (344 of 344 framework uses), 0 missing classes, 0 missing members
## Missing Android classes (uses)

## Missing methods and fields in classes the runtime has (uses)

## Missing uses by package
verify: 0 of 1272 app methods have code the JVM cannot map
autostub: 0 classes generated (0 overrides inherited from the runtime), 0 members added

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
autostub: 0 classes generated (0 overrides inherited from the runtime), 0 members added
app: Lab Check 1.2 (3), orientation any
Simulator build: exit 0 in 288 s
iPhone build: exit 0 in 341 s
total 37272
drwxr-xr-x   5 runner  staff       160 Dec 14 17:50 .
drwxr-xr-x  10 runner  staff       320 Dec 14 17:44 ..
drwxrwxrwx  12 runner  staff       384 Dec 14 17:50 LabCheckM.app
drwxrwxrwx   3 runner  staff        96 Dec 14 17:50 LabCheckM.app.dSYM
-rw-rw-rw-   1 runner  staff  18764947 Dec 14 17:50 LabCheckM.ipa
