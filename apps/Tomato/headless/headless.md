SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.service.quicksettings.TileService.requestListeningState()
- android.os.PowerManager.isLowPowerStandbyEnabled()
- android.os.PowerManager.isDeviceLightIdleMode()
- android.widget.RemoteViews.setViewOutlinePreferredRadiusDimen()
- android.widget.RemoteViews.setViewOutlinePreferredRadius()

## Exploring (taps on the app's screens)
- tap '25:00' -> the screen changed
- tap 'Up next' -> nothing changed
- tap '1 of 4' -> nothing changed
- tap '05:00' -> nothing changed
- tap 'Short break' -> nothing changed
- tap 'Focus' -> nothing changed
- tap 'Default' -> nothing changed
- tap 'Timer' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.06 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 14.8 ms, worst 30.7 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.nsh07.pomodoro density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/[Koin]: [init] declare Android Context
W/[Koin]: (+) override index 'org.nsh07.pomodoro.data.AppTopicRepository::_root_' -> '[Singleton: 'org.nsh07.pomodoro.data.AppTopicRepository',binds:org.nsh07.pomodoro.data.TopicRepository]'
W/[Koin]: (+) override index 'org.nsh07.pomodoro.data.TopicRepository::_root_' -> '[Singleton: 'org.nsh07.pomodoro.data.AppTopicRepository',binds:org.nsh07.pomodoro.data.TopicRepository]'
I/[Koin]: Started 35 definitions in 0.638 ms
droid-missing: android.service.quicksettings.TileService.requestListeningState()
droid: 3 widget provider(s) drawing their iPhone widgets
droid-missing: android.os.PowerManager.isLowPowerStandbyEnabled()
droid-missing: android.os.PowerManager.isDeviceLightIdleMode()
droid-missing: android.widget.RemoteViews.setViewOutlinePreferredRadiusDimen()
droid-missing: android.widget.RemoteViews.setViewOutlinePreferredRadius()
droid: widget org_nsh07_pomodoro_widget_TimerWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 74 ms
droid: widget org_nsh07_pomodoro_widget_TodayWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 21 ms
droid: widget org_nsh07_pomodoro_widget_HistoryWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 19 ms
droid: widget org_nsh07_pomodoro_widget_TimerWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 10 ms
droid: widget org_nsh07_pomodoro_widget_TimerWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 26 ms
droid: widget org_nsh07_pomodoro_widget_TodayWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 48 ms
droid: widget org_nsh07_pomodoro_widget_TodayWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget org_nsh07_pomodoro_widget_HistoryWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 45 ms
droid: widget org_nsh07_pomodoro_widget_HistoryWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget org_nsh07_pomodoro_widget_TimerWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 46 ms
droid: widget org_nsh07_pomodoro_widget_TimerWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 10 ms
droid: widget org_nsh07_pomodoro_widget_TimerWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 17 ms
D/ProfileInstaller: Installing profile for org.nsh07.pomodoro
```
