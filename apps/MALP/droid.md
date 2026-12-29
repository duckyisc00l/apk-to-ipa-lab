# Android-lite: MALP

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 8705 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 789 shared return tails copied onto their paths in 734 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 249 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 8705 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 17 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 66 files from the APK added to app.jar
coverage: 99.5% (80300 of 80714 framework uses), 53 missing classes, 164 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 9349 classes, 67433 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.browse.MediaBrowser (19)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.location.GnssStatus (15)
- android.media.RemoteControlClient (12)
- android.service.media.MediaBrowserService (11)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.view.FrameMetrics (9)
- android.view.inspector.PropertyReader (8)
- android.app.AppComponentFactory (7)
- android.icu.text.DateFormat$HourCycle (7)
- android.view.inspector.PropertyMapper (6)
- android.graphics.RegionIterator (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.app.SharedElementCallback (4)
- android.location.GpsStatus (4)
- android.media.browse.MediaBrowser$MediaItem (4)
- android.service.media.MediaBrowserService$Result (4)
- android.location.GnssMeasurementsEvent$Callback (3)
- android.media.VolumeProvider (3)
- android.telephony.mbms.ServiceInfo (3)
verify: 0 of 67433 app methods have code the JVM cannot map
autostub: 75 classes generated (50 overrides inherited from the runtime), 161 members added, 0 filled in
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
- tap 'Profiles' -> opened a dialog
- tap 'Open navigation drawer' -> the screen changed
- tap 'Add profile' -> the screen changed
- tap 'Edit profile' -> nothing changed
- tap 'Save profile' -> the screen changed
- tap 'New Profile' -> nothing changed
- tap ':6600' -> nothing changed
- tap 'Track No.:' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.8 ms, 157 views measured
- one-view relayout: 0.21 ms, 40 views measured

## Speed on the bench (taps)
- tap response: median 8.8 ms, worst 89.6 ms over 8 taps
- frame rate after taps: 59.8 fps (3 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.gateshipone.malp density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget org_gateshipone_malp_application_background_WidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 127 ms
droid: widget org_gateshipone_malp_application_background_WidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 26 ms
droid: widget org_gateshipone_malp_application_background_WidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 47 ms
D/ProfileInstaller: Installing profile for org.gateshipone.malp
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
