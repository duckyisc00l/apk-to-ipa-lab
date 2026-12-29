# Android-lite: PFShoppingList

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
dex2jar: 2 dex files -> 10369 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 3229 shared return tails copied onto their paths in 1853 methods
ctorfix: 4 methods with mixed-up value kinds repaired, 0 with too small a max stack, 256 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 10367 (dropped 2 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 17 missing methods rewritten, 0 without helper, 11 classes absent from the rt
java resources: 567 files from the APK added to app.jar
coverage: 99.4% (81475 of 81982 framework uses), 71 missing classes, 169 missing members
type limit: already in MobiVM's compiler
sootcheck: 11011 classes, 76158 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.content.AsyncTaskLoader (20)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.print.PrintAttributes$Builder (17)
- android.location.GnssStatus (15)
- android.media.RemoteControlClient (13)
- android.media.browse.MediaBrowser (13)
- android.print.PrintDocumentInfo$Builder (12)
- android.print.PrintAttributes (11)
- android.print.pdf.PrintedPdfDocument (11)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.service.media.MediaBrowserService (9)
- android.view.FrameMetrics (9)
- android.app.AppComponentFactory (7)
- android.icu.text.DateFormat$HourCycle (7)
- android.print.PrintDocumentAdapter$LayoutResultCallback (6)
- android.graphics.RegionIterator (5)
- android.print.PrintAttributes$MediaSize (5)
- android.app.SharedElementCallback (4)
- android.graphics.pdf.PdfDocument$Page (4)
- android.location.GpsStatus (4)
verify: 0 of 76158 app methods have code the JVM cannot map
autostub: 95 classes generated (90 overrides inherited from the runtime), 170 members added, 0 filled in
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
- tap 'Welcome' -> nothing changed
- tap 'Manage Lists' -> nothing changed
- tap 'How to...' -> nothing changed
- tap '... create a new list?' -> nothing changed
- tap '... sort lists?' -> nothing changed
- tap '... see list details?' -> nothing changed
- tap 'Icons' -> nothing changed
- tap 'High priority list' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 88 views measured
- one-view relayout: 0.14 ms, 69 views measured

## Speed on the bench (taps)
- tap response: median 0.0 ms, worst 0.4 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start privacyfriendlyshoppinglist.secuso.org.privacyfriendlyshoppinglist density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
