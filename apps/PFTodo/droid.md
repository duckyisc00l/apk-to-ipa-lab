# Android-lite: PFTodo

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
dex2jar: 3 dex files -> 9404 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 1123 shared return tails copied onto their paths in 782 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 236 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 9403 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 17 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 78 files from the APK added to app.jar
coverage: 99.5% (76239 of 76618 framework uses), 52 missing classes, 172 missing members
type limit: already in MobiVM's compiler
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
- android.content.pm.PermissionInfo (4)
- android.location.GpsStatus (4)
- android.view.ScrollFeedbackProvider (4)
- android.database.AbstractWindowedCursor (3)
- android.icu.number.UnlocalizedNumberFormatter (3)
- android.location.GnssMeasurementsEvent$Callback (3)
- android.telephony.mbms.ServiceInfo (3)
- android.app.ApplicationExitInfo (2)
- android.app.GrammaticalInflectionManager (2)
verify: 0 of 70812 app methods have code the JVM cannot map
autostub: 77 classes generated (71 overrides inherited from the runtime), 172 members added, 0 filled in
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
- full relayout: 0.4 ms, 25 views measured
- one-view relayout: 0.27 ms, 10 views measured

## Speed on the bench (taps)
- tap response: median 1.9 ms, worst 13.3 ms over 6 taps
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
