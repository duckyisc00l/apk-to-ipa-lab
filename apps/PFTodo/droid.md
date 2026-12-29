# Android-lite: PFTodo

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 3 dex files -> 9404 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 1123 shared return tails copied onto their paths in 782 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 236 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 9403 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 17 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 78 files from the APK added to app.jar
coverage: 99.5% (76258 of 76613 framework uses), 44 missing classes, 165 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 10047 classes, 70812 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.location.GnssStatus (15)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.view.DisplayCutout$Builder (9)
- android.view.FrameMetrics (9)
- android.view.inspector.PropertyReader (8)
- android.app.AppComponentFactory (7)
- android.icu.text.DateFormat$HourCycle (7)
- android.view.inspector.PropertyMapper (6)
- android.graphics.RegionIterator (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.app.SharedElementCallback (4)
- android.location.GpsStatus (4)
- android.database.AbstractWindowedCursor (3)
- android.location.GnssMeasurementsEvent$Callback (3)
- android.telephony.mbms.ServiceInfo (3)
- android.app.ApplicationExitInfo (2)
- android.app.GrammaticalInflectionManager (2)
- android.content.res.loader.ResourcesLoader (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
verify: 0 of 70812 app methods have code the JVM cannot map
autostub: 64 classes generated (64 overrides inherited from the runtime), 165 members added, 0 filled in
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
- vector drawable that wasn't turned into an image at build time
- drawable ?android:windowContentOverlay (a theme attribute the theme doesn't set)

## Exploring (taps on the app's screens)
- tap 'Welcome!' -> nothing changed
- tap 'Lists' -> nothing changed
- tap 'NEXT' -> the screen changed
- tap 'Reminder' -> nothing changed
- tap 'This app contains no tracking' -> nothing changed
- tap 'advertising.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 25 views measured
- one-view relayout: 0.20 ms, 10 views measured

## Speed on the bench (taps)
- tap response: median 0.2 ms, worst 1.9 ms over 6 taps
- frame rate after taps: 60.0 fps (0 of 540 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.secuso.privacyfriendlytodolist density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/PFA PFAApplication: App starts. Starting update-alarm-job.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
I/PFA PeriodicUpdater: Doing first periodic update in 20 seconds.
W/PFA PFAApplication: Unknown value for preference pref_app_theme: null. Following system.
D/PFA TodoListWidget: Received action 'ACTION_REGISTER_AS_MODEL_OBSERVER'.
D/PFA TodoListWidget: onUpdate() updates widgets with IDs [].
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/PFA MainActivity: onCreate() action: android.intent.action.MAIN, savedInstanceState: false, extras: null
D/PFA PreferenceObserver: Preference pref_app_theme changed.
D/PFA PreferenceObserver: Preference pref_first_day_of_week changed.
D/PFA PreferenceObserver: Preference pref_progress changed.
D/PFA PreferenceObserver: Preference pref_expand_tasks_with_subtasks changed.
D/PFA PreferenceObserver: Preference pref_list_quick_access changed.
D/PFA PreferenceObserver: Preference pref_content_home changed.
D/PFA PreferenceObserver: Preference pref_pin changed.
D/PFA PreferenceObserver: Preference pref_pin_enabled changed.
D/PFA PreferenceObserver: Preference notify changed.
D/PFA PreferenceObserver: Preference pref_snooze_duration changed.

## Not covered yet: Android parts the app called while running (calls)
- vector drawable that wasn't turned into an image at build time (2)
- drawable ?android:windowContentOverlay (a theme attribute the theme doesn't set) (2)
