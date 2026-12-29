# Android-lite: PFRuler

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 6168 classes
ctorfix: 2596 shared return tails copied onto their paths in 1432 methods
ctorfix: 4 methods with mixed-up value kinds repaired, 0 with too small a max stack, 143 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 6167 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 14 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 59 files from the APK added to app.jar
coverage: 99.4% (61936 of 62327 framework uses), 49 missing classes, 154 missing members
type limit: already in MobiVM's compiler
sootcheck: 6811 classes, 50247 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.location.GnssStatus (15)
- android.media.browse.MediaBrowser (13)
- android.media.RemoteControlClient (11)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.print.PrintAttributes$Builder (9)
- android.service.media.MediaBrowserService (9)
- android.view.FrameMetrics (9)
- android.app.AppComponentFactory (7)
- android.print.PrintAttributes (6)
- android.print.PrintDocumentInfo$Builder (6)
- android.print.pdf.PrintedPdfDocument (6)
- android.graphics.RegionIterator (5)
- android.app.SharedElementCallback (4)
- android.location.GpsStatus (4)
- android.media.browse.MediaBrowser$MediaItem (4)
- android.accessibilityservice.AccessibilityServiceInfo (3)
- android.print.PrintAttributes$MediaSize (3)
- android.print.PrintDocumentAdapter (3)
- android.print.PrintDocumentAdapter$LayoutResultCallback (3)
verify: 0 of 50247 app methods have code the JVM cannot map
autostub: 70 classes generated (42 overrides inherited from the runtime), 152 members added, 0 filled in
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
- tap 'Ruler' -> opened a dialog
- tap 'Open navigation drawer' -> the screen changed
- tap 'Ruler  ✓' -> the screen changed
- tap '10' -> nothing changed
- tap '11' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.5 ms, 70 views measured
- one-view relayout: 0.06 ms, 17 views measured

## Speed on the bench (taps)
- tap response: median 0.5 ms, worst 0.8 ms over 5 taps
- frame rate after taps: 60.0 fps (0 of 450 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.secuso.privacyfriendlyruler density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
