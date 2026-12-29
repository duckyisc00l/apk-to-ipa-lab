# Android-lite: OpenSudoku

android.jar: /tmp/android-34.jar
assets: 5 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.8M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 3045 classes
ctorfix: 14 interface-method calls fixed in 10 classes
ctorfix: 551 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 869 shared return tails copied onto their paths in 345 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 106 with too small a max stack, 204 new arrays given a slot of their own
ctorfix: 555 constructors put back in 509 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 3145 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 7
compat: 21 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 13 files from the APK added to app.jar
coverage: 99.7% (46882 of 47036 framework uses), 19 missing classes, 52 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 3789 classes, 21361 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.EncoderProfiles$VideoProfile (17)
- android.media.ImageWriter (13)
- android.media.EncoderProfiles$AudioProfile (12)
- android.media.MediaDrm (10)
- android.media.EncoderProfiles (8)
- android.hardware.camera2.CameraExtensionCharacteristics (5)
- android.media.ToneGenerator (5)
- android.hardware.camera2.CameraExtensionSession (4)
- android.hardware.camera2.params.DynamicRangeProfiles (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.hardware.camera2.params.ExtensionSessionConfiguration (2)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.hardware.camera2.CameraConstrainedHighSpeedCaptureSession (1)
- android.hardware.camera2.params.MultiResolutionStreamInfo (1)
- android.view.PixelCopy (1)
- android.view.RoundedCorner (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.view.View.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V (3)
verify: 0 of 21361 app methods have code the JVM cannot map
lx: translated and assembled on Linux (476K for both iPhone and Simulator)
autostub: 27 classes generated (33 overrides inherited from the runtime), 52 members added, 0 filled in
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
- `explore 8` -> 7 taps, 6 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Open Sudoku' -> nothing changed
- tap 'Advent calendar' -> opened WelcomeInputActivity
- tap 'Still to do: day 25' -> opened WelcomeInputActivity
- tap 'RANDOM' -> opened a dialog
- tap 'Puzzle Lists' -> opened FolderListActivity
- tap '5 folders · 225 puzzles' -> opened FolderListActivity
- tap 'Settings' -> opened GameSettingsActivity
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 34 views measured
- one-view relayout: 0.05 ms, 9 views measured

## Speed on the bench (taps)
- tap response: median 26.7 ms, worst 77.8 ms over 7 taps
- frame rate after taps: 59.0 fps (10 of 630 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.moire.opensudoku density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for org.moire.opensudoku
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
