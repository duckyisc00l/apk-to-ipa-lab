# Android-lite: AndorsTrail

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 121 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 4994 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 667 shared return tails copied onto their paths in 494 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 91 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 4994 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 15 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 48 files from the APK added to app.jar
coverage: 98.4% (25852 of 26270 framework uses), 61 missing classes, 119 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 5638 classes, 36820 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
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
- android.media.browse.MediaBrowser$MediaItem (6)
- android.print.PrintDocumentAdapter$LayoutResultCallback (6)
- android.service.media.MediaBrowserService$Result (6)
- android.graphics.RegionIterator (5)
- android.print.PrintAttributes$MediaSize (5)
- android.content.pm.PermissionInfo (4)
- android.graphics.pdf.PdfDocument$Page (4)
verify: 0 of 36820 app methods have code the JVM cannot map
autostub: 79 classes generated (44 overrides inherited from the runtime), 119 members added, 0 filled in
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
- `explore 8` -> 1 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Welcome' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 39 views measured
- one-view relayout: 0.04 ms, 9 views measured

## Speed on the bench (taps)
- tap response: median 0.0 ms, worst 0.0 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.gpl.rpg.AndorsTrail density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ProfileInstaller: Installing profile for com.gpl.rpg.AndorsTrail
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
