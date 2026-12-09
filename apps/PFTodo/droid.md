# Android-lite: PFTodo

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 3 dex files -> 9404 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 9404 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 10 missing methods rewritten, 5 without helper, 20 classes absent from the rt
java resources: 78 files from the APK added to app.jar
coverage: 98.4% (75453 of 76660 framework uses), 101 missing classes, 482 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (42)
- android.app.SearchableInfo (31)
- android.transition.TransitionSet (22)
- android.widget.ExpandableListView (19)
- android.widget.TabHost (19)
- android.app.ActivityOptions (18)
- android.transition.TransitionValues (16)
- android.location.GnssStatus (15)
- android.view.ContentInfo$Builder (14)
- android.provider.DocumentsContract (13)
- android.text.util.Linkify (10)
- android.view.WindowInsetsAnimationController (10)
- android.widget.DatePicker (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.view.DisplayCutout$Builder (9)
- android.view.FrameMetrics (9)
- android.util.AtomicFile (8)
- android.view.inspector.PropertyReader (8)
- android.app.AppComponentFactory (7)
- android.icu.text.DateFormat$HourCycle (7)
- android.text.PrecomputedText (7)
autostub: 157 classes generated (146 overrides inherited from the runtime), 365 members added

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.widget.ExpandableListView.<init>
- vector drawable that wasn't turned into an image at build time
- android.widget.ExpandableListView.setOnChildClickListener()
- framework drawable @android:drawable/ic_menu_search

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 25 views measured
- one-view relayout: 0.30 ms, 10 views measured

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
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/PFA MainActivity: onCreate() action: android.intent.action.MAIN, savedInstanceState: false, extras: null
D/PFA PreferenceObserver: Preference pref_default_reminder_time changed.
D/PFA PreferenceObserver: Preference pref_snooze_duration changed.
D/PFA PreferenceObserver: Preference notify changed.
D/PFA PreferenceObserver: Preference pref_pin_enabled changed.
D/PFA PreferenceObserver: Preference pref_pin changed.
D/PFA PreferenceObserver: Preference pref_content_home changed.
D/PFA PreferenceObserver: Preference pref_list_quick_access changed.
D/PFA PreferenceObserver: Preference pref_expand_tasks_with_subtasks changed.
D/PFA PreferenceObserver: Preference pref_progress changed.
D/PFA PreferenceObserver: Preference pref_first_day_of_week changed.
D/PFA PreferenceObserver: Preference pref_app_theme changed.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/WM-SystemJobScheduler: Scheduling work ID f55556dc-7bf9-4c07-b311-951359e561f6Job ID 0
droid-missing: android.widget.ExpandableListView.<init>
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
droid-missing: vector drawable that wasn't turned into an image at build time
D/PFA TodoListDatabase: Opening DB TodoDatabase.db.
droid-missing: android.widget.ExpandableListView.setOnChildClickListener()
D/PFA TodoListWidget: Received action 'ACTION_REGISTER_AS_MODEL_OBSERVER'.
D/PFA TodoListWidget: onUpdate() updates widgets with IDs [].
droid-missing: framework drawable @android:drawable/ic_menu_search

## Not covered yet: Android parts the app called while running (calls)
- vector drawable that wasn't turned into an image at build time (2)
- framework drawable @android:drawable/ic_menu_search (2)
- android.widget.ExpandableListView.setOnChildClickListener() (2)
- android.widget.ExpandableListView.<init> (2)
