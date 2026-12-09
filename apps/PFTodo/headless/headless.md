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
D/PFA MainActivity: onDestroy()
```
