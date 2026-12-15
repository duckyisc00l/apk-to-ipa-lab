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
- one-view relayout: 0.29 ms, 10 views measured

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
D/PFA PreferenceObserver: Preference pref_default_reminder_time changed.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
droid-missing: vector drawable that wasn't turned into an image at build time
D/WM-SystemJobScheduler: Scheduling work ID ce6e2c0f-1784-4f72-b415-80cb2ddd5677Job ID 0
D/PFA TodoListDatabase: Opening DB TodoDatabase.db.
droid-missing: drawable ?android:windowContentOverlay (a theme attribute the theme doesn't set)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/PFA MainActivity: onDestroy()
D/PFA JobInstanceMultiplier: Job with ID -1 gets created.
D/PFA JobBase: Update-alarm-job #-1: Job started.
D/PFA UpdateAlarmsJob: Update-alarm-job #-1: No task with overdue reminder.
D/PFA UpdateAlarmsJob: Update-alarm-job #-1: No next task with due reminder so no alarm to set.
D/PFA JobBase: Update-alarm-job #-1: Finished regularly.
```
