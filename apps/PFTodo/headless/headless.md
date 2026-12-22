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
D/PFA PreferenceObserver: Preference pref_default_reminder_time changed.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: vector drawable that wasn't turned into an image at build time
D/WM-SystemJobScheduler: Scheduling work ID 40caedda-2388-4731-a790-abfe5d5af233Job ID 0
D/PFA TodoListDatabase: Opening DB TodoDatabase.db.
droid-missing: drawable ?android:windowContentOverlay (a theme attribute the theme doesn't set)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/PFA MainActivity: onDestroy()
droid: 1 widget provider(s) drawing their iPhone widgets
D/PFA TodoListWidget: Received action 'android.appwidget.action.APPWIDGET_ENABLED'.
D/PFA TodoListWidget: onEnabled().
D/PFA TodoListWidget: Received action 'android.appwidget.action.APPWIDGET_UPDATE'.
D/PFA TodoListWidget: onUpdate() updates widgets with IDs [10, 11, 12].
D/PFA TodoListWidgetConfigureActivity: No preferences found for app widget 10.
D/PFA TodoListWidgetViewsFactory: Widget 10: Updated data. Items: 0, list ID: null, list name: 'To-Do List'.
D/PFA TodoListWidgetConfigureActivity: No preferences found for app widget 10.
D/PFA TodoListWidget: Widget 10: Updated. List ID: null, title: 'To-Do List'.
D/PFA TodoListWidgetConfigureActivity: No preferences found for app widget 11.
D/PFA TodoListWidgetViewsFactory: Widget 11: Updated data. Items: 0, list ID: null, list name: 'To-Do List'.
D/PFA TodoListWidgetConfigureActivity: No preferences found for app widget 11.
D/PFA TodoListWidget: Widget 11: Updated. List ID: null, title: 'To-Do List'.
D/PFA TodoListWidgetConfigureActivity: No preferences found for app widget 12.
D/PFA TodoListWidgetViewsFactory: Widget 12: Updated data. Items: 0, list ID: null, list name: 'To-Do List'.
D/PFA TodoListWidgetConfigureActivity: No preferences found for app widget 12.
D/PFA TodoListWidget: Widget 12: Updated. List ID: null, title: 'To-Do List'.
droid: widget org_secuso_privacyfriendlytodolist_view_widget_TodoListWidget-small drawn 510x510 px, 1 place(s) to tap, in 45 ms
droid: widget org_secuso_privacyfriendlytodolist_view_widget_TodoListWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 19 ms
droid: widget org_secuso_privacyfriendlytodolist_view_widget_TodoListWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 44 ms
D/PFA JobInstanceMultiplier: Job with ID -1 gets created.
D/PFA JobBase: Update-alarm-job #-1: Job started.
D/PFA UpdateAlarmsJob: Update-alarm-job #-1: No task with overdue reminder.
D/PFA UpdateAlarmsJob: Update-alarm-job #-1: No next task with due reminder so no alarm to set.
D/PFA JobBase: Update-alarm-job #-1: Finished regularly.
```
