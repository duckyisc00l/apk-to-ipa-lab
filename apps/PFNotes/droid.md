# Android-lite: PFNotes

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
dex2jar: 3 dex files -> 9666 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 3150 shared return tails copied onto their paths in 1748 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 227 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 9666 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 18 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 79 files from the APK added to app.jar
coverage: 99.4% (74038 of 74471 framework uses), 64 missing classes, 169 missing members
type limit: already in MobiVM's compiler
sootcheck: 10310 classes, 68416 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.print.PrintAttributes$Builder (17)
- android.location.GnssStatus (15)
- android.print.PrintDocumentInfo$Builder (12)
- android.print.PrintAttributes (11)
- android.print.pdf.PrintedPdfDocument (11)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.view.FrameMetrics (9)
- android.app.AppComponentFactory (7)
- android.app.Instrumentation (7)
- android.icu.text.DateFormat$HourCycle (7)
- android.print.PrintDocumentAdapter$LayoutResultCallback (6)
- android.graphics.RegionIterator (5)
- android.print.PrintAttributes$MediaSize (5)
- android.app.SharedElementCallback (4)
- android.content.pm.PermissionInfo (4)
- android.graphics.pdf.PdfDocument$Page (4)
- android.location.GpsStatus (4)
- android.database.AbstractWindowedCursor (3)
- android.icu.number.UnlocalizedNumberFormatter (3)
- android.location.GnssMeasurementsEvent$Callback (3)
verify: 0 of 68416 app methods have code the JVM cannot map
autostub: 90 classes generated (91 overrides inherited from the runtime), 167 members added, 0 filled in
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
- `explore 8` -> 5 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Welcome!' -> nothing changed
- tap 'Key Elements' -> nothing changed
- tap 'NEXT' -> the screen changed
- tap 'Advantages' -> nothing changed
- tap 'This app lets you create and m' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 25 views measured
- one-view relayout: 0.09 ms, 11 views measured

## Speed on the bench (taps)
- tap response: median 0.6 ms, worst 13.3 ms over 5 taps
- frame rate after taps: 60.0 fps (0 of 450 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.secuso.privacyfriendlynotes density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
