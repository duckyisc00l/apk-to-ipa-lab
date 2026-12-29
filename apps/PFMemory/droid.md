# Android-lite: PFMemory

android.jar: /tmp/android-34.jar
assets: 1 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 5794 classes
ctorfix: 2399 shared return tails copied onto their paths in 1312 methods
ctorfix: 4 methods with mixed-up value kinds repaired, 0 with too small a max stack, 149 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 27 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 5794 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 12 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 62 files from the APK added to app.jar
coverage: 99.0% (51643 of 52163 framework uses), 41 missing classes, 115 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 6438 classes, 45374 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.inspector.PropertyReader (92)
- android.view.inspector.PropertyMapper (88)
- android.print.PrintAttributes$Builder (17)
- android.view.inspector.InspectionCompanion$UninitializedPropertyMapException (16)
- android.location.GnssStatus (15)
- android.print.PrintAttributes (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.print.pdf.PrintedPdfDocument (11)
- android.view.WindowInsetsAnimationController (11)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.view.FrameMetrics (9)
- android.app.AppComponentFactory (7)
- android.print.PrintDocumentAdapter$LayoutResultCallback (6)
- android.graphics.RegionIterator (5)
- android.print.PrintAttributes$MediaSize (5)
- android.graphics.pdf.PdfDocument$Page (4)
- android.location.GpsStatus (4)
- android.accessibilityservice.AccessibilityServiceInfo (3)
- android.database.AbstractWindowedCursor (3)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (3)
- android.print.PrintDocumentAdapter (3)
verify: 0 of 45374 app methods have code the JVM cannot map
autostub: 56 classes generated (45 overrides inherited from the runtime), 112 members added, 0 filled in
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
- `explore 8` -> 6 taps, 2 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- framework drawable @android:drawable/ic_menu_myplaces
- ContentResolver.openInputStream android.resource://org.secuso.privacyfriendlymemory

## Exploring (taps on the app's screens)
- tap 'Memo Game' -> opened a dialog
- tap 'Open navigation drawer' -> the screen changed
- tap 'Single Player' -> nothing changed
- tap 'Dual player' -> nothing changed
- tap 'Easy' -> nothing changed
- tap 'NEW GAME' -> opened MemoActivity
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 82 views measured
- one-view relayout: 0.08 ms, 15 views measured

## Speed on the bench (taps)
- tap response: median 0.4 ms, worst 14.0 ms over 6 taps
- frame rate after taps: 60.0 fps (0 of 540 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.secuso.privacyfriendlymemory density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: framework drawable @android:drawable/ic_menu_myplaces
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: ContentResolver.openInputStream android.resource://org.secuso.privacyfriendlymemory
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```

## Not covered yet: Android parts the app called while running (calls)
- framework drawable @android:drawable/ic_menu_myplaces (2)
- ContentResolver.openInputStream android.resource://org.secuso.privacyfriendlymemory (2)
