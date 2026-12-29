# Android-lite: LabCheck

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 0 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 45 classes
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 5 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 27 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 45 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 0 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 100.0% (470 of 470 framework uses), 0 missing classes, 0 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 482 classes, 2389 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)

## Missing methods and fields in classes the runtime has (uses)

## Missing uses by package
verify: 0 of 2389 app methods have code the JVM cannot map
autostub: 0 classes generated (0 overrides inherited from the runtime), 0 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL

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
- `expect text:REGEXP: 1` -> PASS
- `type class:EditText Milk and bread` -> ok
- `tap text:Add note` -> ok
- `wait 300` -> ok
- `expect text:Milk and bread` -> PASS

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
missing parts: 0 Android parts called but not translated; 100.0% of Android uses covered
java library: 12 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 0 classes generated (0 overrides inherited from the runtime), 0 members added, 0 filled in
app: Lab Check 1.2 (3), orientation any
icon: lab-appicon.png, with an asset catalog
reach: 2750 methods, under 60000: every class is kept
case fix: no class names that differ only in case
angle: lab build: chromium/8118.1 + lab sim.patch d39da9a, ANGLE's shaders compiled ahead (388 KB) for the iPhone (6432 KB), lab build: chromium/8118.1 + lab sim.patch d39da9a, ANGLE's shaders compiled ahead (356 KB) for the Simulator
the app's Java side draws with OpenGL ES: through Metal (ANGLE)
licences: notices for 3 parts in the app (licenses/THIRD-PARTY-NOTICES.txt)
MobiVM heap: 8601m
classes unchanged since the last x86_64-simulator build: 0 of 2808 (no earlier build here)
Simulator build: exit 0 in 466 s
classes unchanged since the last arm64 build: 0 of 2808 (no earlier build here)
iPhone build: exit 0 in 416 s
OpenGL ES through Metal: libLabGL.dylib (6431 KB) in LabCheck.ipa
IPA: debug symbols moved out to LabCheck-symbols.zip (20.2 MB -> 12.3 MB)
total 43488
drwxr-xr-x   6 runner  staff       192 Dec 29 21:11 .
drwxr-xr-x  17 runner  staff       544 Dec 29 21:04 ..
-rw-r--r--   1 runner  staff   7896576 Dec 29 21:11 LabCheck-symbols.zip
drwxrwxrwx  17 runner  staff       544 Dec 29 21:11 LabCheck.app
drwxrwxrwx   3 runner  staff        96 Dec 29 21:11 LabCheck.app.dSYM
-rw-r--r--   1 runner  staff  12304414 Dec 29 21:11 LabCheck.ipa
missing parts: 0 Android parts called but not translated; 100.0% of Android uses covered; IPA built
