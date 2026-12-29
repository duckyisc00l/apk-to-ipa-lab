# Android-lite: PFCodeScanner

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
dex2jar: 3 dex files -> 10730 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 3493 shared return tails copied onto their paths in 1947 methods
ctorfix: 5 methods with mixed-up value kinds repaired, 0 with too small a max stack, 361 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 10728 (dropped 2 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 16 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 84 files from the APK added to app.jar
coverage: 99.4% (79171 of 79650 framework uses), 71 missing classes, 178 missing members
type limit: already in MobiVM's compiler
sootcheck: 11372 classes, 76265 methods read, 0 MobiVM can't read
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
- android.icu.text.DateFormat$HourCycle (7)
- android.net.wifi.WifiNetworkSuggestion$Builder (7)
- android.print.PrintAttributes (6)
- android.print.PrintDocumentInfo$Builder (6)
- android.print.pdf.PrintedPdfDocument (6)
- android.service.quicksettings.TileService (6)
- android.graphics.RegionIterator (5)
- android.app.SharedElementCallback (4)
- android.location.GpsStatus (4)
- android.media.browse.MediaBrowser$MediaItem (4)
- android.accessibilityservice.AccessibilityServiceInfo (3)
verify: 0 of 76265 app methods have code the JVM cannot map
autostub: 100 classes generated (100 overrides inherited from the runtime), 179 members added, 0 filled in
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
- `explore 8` -> 6 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Welcome' -> nothing changed
- tap 'What are the features?' -> nothing changed
- tap 'NEXT' -> the screen changed
- tap 'More features' -> nothing changed
- tap 'This tutorial will cover the m' -> nothing changed
- tap 'things you need to know.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 25 views measured
- one-view relayout: 0.08 ms, 11 views measured

## Speed on the bench (taps)
- tap response: median 0.1 ms, worst 3.2 ms over 6 taps
- frame rate after taps: 60.0 fps (0 of 540 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.secuso.privacyFriendlyCodeScanner density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
