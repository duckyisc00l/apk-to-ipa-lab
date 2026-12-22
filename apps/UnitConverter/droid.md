# Android-lite: UnitConverter

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 0 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 5039 classes
ctorfix: 2153 shared return tails copied onto their paths in 1263 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 126 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 5039 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 6 missing methods rewritten, 3 without helper, 25 classes absent from the rt
java resources: 41 files from the APK added to app.jar
coverage: 99.4% (38425 of 38647 framework uses), 25 missing classes, 86 missing members
type limit: already in MobiVM's compiler
sootcheck: 5476 classes, 39196 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.print.PrintAttributes$Builder (17)
- android.print.PrintAttributes (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.print.pdf.PrintedPdfDocument (11)
- android.view.FrameMetrics (9)
- android.app.AppComponentFactory (7)
- android.print.PrintDocumentAdapter$LayoutResultCallback (6)
- android.print.PrintAttributes$MediaSize (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.content.pm.PermissionInfo (4)
- android.graphics.pdf.PdfDocument$Page (4)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (3)
- android.print.PrintDocumentAdapter (3)
- android.print.PrintDocumentAdapter$WriteResultCallback (3)
- android.graphics.pdf.PdfDocument$PageInfo (2)
- android.print.PrintManager (2)
- android.text.method.SingleLineTransformationMethod (2)
- android.app.SharedElementCallback (1)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.content.Intent$ShortcutIconResource (1)
- android.os.NetworkOnMainThreadException (1)
- android.print.PageRange (1)
verify: 0 of 39196 app methods have code the JVM cannot map
autostub: 37 classes generated (25 overrides inherited from the runtime), 85 members added, 0 filled in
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
- `explore 8` -> 8 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Area' -> opened a dialog
- tap 'Sq Kilometre' -> the screen changed
- tap 'From' -> nothing changed
- tap 'To' -> nothing changed
- tap 'Sq Metre' -> the screen changed
- tap 'Sq Centimetre' -> the screen changed
- tap 'Hectare' -> the screen changed
- tap 'Sq Mile' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.2 ms, 130 views measured
- one-view relayout: 0.21 ms, 16 views measured

## Speed on the bench (taps)
- tap response: median 1.0 ms, worst 1.3 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.physphil.android.unitconverterultimate density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/phil: Default separator = 0
D/phil: Default separator = 0
D/phil: Default separator = 0
D/phil: Default separator = 0
D/phil: Default separator = 0
D/phil: Default separator = 0
D/phil: Default separator = 0
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
