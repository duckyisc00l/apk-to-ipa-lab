# Android-lite: OSMTracker

android.jar: /tmp/android-34.jar
assets: 5 files in the APK, 0 under names that start with a dot
dex2jar: 2 dex files -> 8562 classes
ctorfix: 30 interface-method calls fixed in 25 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 947 shared return tails copied onto their paths in 734 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 232 with too small a max stack, 263 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 8562 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 24 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 66 files from the APK added to app.jar
coverage: 99.3% (82284 of 82855 framework uses), 41 missing classes, 164 missing members
type limit: already in MobiVM's compiler
sootcheck: 9206 classes, 68143 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.inspector.PropertyReader (107)
- android.view.inspector.PropertyMapper (103)
- android.location.GnssStatus (17)
- android.view.inspector.InspectionCompanion$UninitializedPropertyMapException (17)
- android.icu.text.DateFormat$HourCycle (10)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.view.DisplayCutout$Builder (9)
- android.view.FrameMetrics (9)
- android.location.GpsSatellite (8)
- android.app.AppComponentFactory (7)
- android.graphics.RegionIterator (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.app.SharedElementCallback (4)
- android.location.GpsStatus (4)
- android.location.GnssMeasurementsEvent$Callback (3)
- android.location.GnssStatus$Callback (3)
- android.telephony.mbms.ServiceInfo (3)
- android.app.GrammaticalInflectionManager (2)
- android.content.res.loader.ResourcesLoader (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.icu.text.DateTimePatternGenerator (2)
verify: 0 of 68143 app methods have code the JVM cannot map
autostub: 59 classes generated (43 overrides inherited from the runtime), 161 members added, 0 filled in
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
- tap 'Welcome to OSMTracker for Android™ 👋' -> nothing changed
- tap 'graphics' -> nothing changed
- tap 'Happy tracking 🗺 😎' -> nothing changed
- tap 'NEXT' -> the screen changed
- tap 'DONE' -> the app closed its screen
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.5 ms, 26 views measured
- one-view relayout: 0.32 ms, 10 views measured

## Speed on the bench (taps)
- tap response: median 0.6 ms, worst 6.5 ms over 5 taps
- frame rate after taps: 60.0 fps (0 of 450 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.osmtracker density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
V/TrackContentProvider: query(), uri=content://net.osmtracker.provider/track
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/Log: AppIntroBaseFragm: Slide null has been selected.
D/Log: AppIntroBaseFragm: Slide Welcome to OSMTracker for Android™ 👋 has been selected.
D/ProfileInstaller: Installing profile for net.osmtracker
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBaseFragm: Slide Welcome to OSMTracker for Android™ 👋 has been deselected.
D/Log: AppIntroBaseFragm: Slide Happy tracking 🗺 😎 has been selected.
D/Log: AppIntroBase: Change request will be allowed.
V/TrackContentProvider: query(), uri=content://net.osmtracker.provider/track
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
