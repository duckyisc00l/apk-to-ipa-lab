# Android-lite: Odyssey

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
dex2jar: 2 dex files -> 8610 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 798 shared return tails copied onto their paths in 744 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 244 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 8610 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 17 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 73 files from the APK added to app.jar
coverage: 99.4% (80651 of 81166 framework uses), 74 missing classes, 171 missing members
type limit: already in MobiVM's compiler
sootcheck: 9254 classes, 66828 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.browse.MediaBrowser (19)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.print.PrintAttributes$Builder (17)
- android.location.GnssStatus (15)
- android.media.RemoteControlClient (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.print.PrintAttributes (11)
- android.print.pdf.PrintedPdfDocument (11)
- android.service.media.MediaBrowserService (11)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.view.FrameMetrics (9)
- android.view.inspector.PropertyReader (8)
- android.app.AppComponentFactory (7)
- android.icu.text.DateFormat$HourCycle (7)
- android.print.PrintDocumentAdapter$LayoutResultCallback (6)
- android.view.inspector.PropertyMapper (6)
- android.graphics.RegionIterator (5)
- android.print.PrintAttributes$MediaSize (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.app.SharedElementCallback (4)
verify: 0 of 66828 app methods have code the JVM cannot map
autostub: 100 classes generated (68 overrides inherited from the runtime), 168 members added, 0 filled in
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
- tap 'My Music' -> nothing changed
- tap 'Open navigation drawer' -> the screen changed
- tap 'Search' -> the screen changed
- tap 'Collapse' -> the screen changed
- tap 'No albums found.' -> nothing changed
- tap 'No artists found.' -> nothing changed
- tap 'No tracks found.' -> nothing changed
- tap '00:00' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.7 ms, 120 views measured
- one-view relayout: 0.09 ms, 14 views measured

## Speed on the bench (taps)
- tap response: median 0.6 ms, worst 5.0 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.gateshipone.odyssey density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget org_gateshipone_odyssey_widget_OdysseyWidgetProvider-small drawn 510x510 px, 4 place(s) to tap, in 58 ms
droid: widget org_gateshipone_odyssey_widget_OdysseyWidgetProvider-medium drawn 1092x510 px, 4 place(s) to tap, in 24 ms
droid: widget org_gateshipone_odyssey_widget_OdysseyWidgetProvider-large drawn 1092x1146 px, 4 place(s) to tap, in 30 ms
D/ProfileInstaller: Installing profile for org.gateshipone.odyssey
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{4de025bf id 7f090216}
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{4de025bf id 7f090216}
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
