# Android-lite: PFPedometer

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
dex2jar: 2 dex files -> 13003 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 4050 shared return tails copied onto their paths in 2336 methods
ctorfix: 8 methods with mixed-up value kinds repaired, 0 with too small a max stack, 306 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 13001 (dropped 2 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 18 missing methods rewritten, 0 without helper, 12 classes absent from the rt
java resources: 121 files from the APK added to app.jar
coverage: 99.3% (81970 of 82535 framework uses), 76 missing classes, 177 missing members
type limit: already in MobiVM's compiler
sootcheck: 13645 classes, 92066 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.Instrumentation (87)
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
- dalvik.system.DexFile (7)
- android.print.PrintAttributes (6)
- android.print.PrintDocumentInfo$Builder (6)
- android.print.pdf.PrintedPdfDocument (6)
- android.graphics.RegionIterator (5)
- android.app.Instrumentation$ActivityResult (4)
- android.app.SharedElementCallback (4)
- android.location.GpsStatus (4)
- android.media.browse.MediaBrowser$MediaItem (4)
verify: 0 of 92066 app methods have code the JVM cannot map
autostub: 104 classes generated (99 overrides inherited from the runtime), 178 members added, 0 filled in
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
- tap 'Welcome!' -> nothing changed
- tap 'Customize' -> nothing changed
- tap 'NEXT' -> the screen changed
- tap 'Notifications' -> nothing changed
- tap 'steps in background and provid' -> nothing changed
- tap 'about walked steps.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 38 views measured
- one-view relayout: 0.33 ms, 24 views measured

## Speed on the bench (taps)
- tap response: median 0.1 ms, worst 3.1 ms over 6 taps
- frame rate after taps: 60.0 fps (0 of 540 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.secuso.privacyfriendlyactivitytracker density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget org_secuso_privacyfriendlyactivitytracker_receivers_WidgetReceiver-small drawn 510x510 px, 2 place(s) to tap, in 46 ms
droid: widget org_secuso_privacyfriendlyactivitytracker_receivers_WidgetReceiver-medium drawn 1092x510 px, 3 place(s) to tap, in 48 ms
droid: widget org_secuso_privacyfriendlyactivitytracker_receivers_WidgetReceiver-large drawn 1092x1146 px, 3 place(s) to tap, in 47 ms
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
