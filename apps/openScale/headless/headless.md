SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.os.PowerManager.isLowPowerStandbyEnabled()
- android.os.PowerManager.isDeviceLightIdleMode()

## Exploring (taps on the app's screens)
- tap 'No User Active' -> nothing changed
- tap 'Please create a new user or se' -> nothing changed
- tap 'existing one to see and manage' -> nothing changed
- tap 'measurements.' -> nothing changed
- tap 'Add User' -> the screen changed
- tap 'Overview' -> the screen changed
- tap 'Name' -> the screen changed; keyboard came up, typed text showed
- tap 'Height' -> the screen changed; keyboard came up, typed text showed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.07 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 18.5 ms, worst 150.0 ms over 8 taps
- frame rate after taps: 59.5 fps (6 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.health.openscale density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/openScaleLog: LogManager initialized. Logging to file: disabled.
I/OpenScaleApp: LogManager initialized. File logging enabled: false
E/LogManager_NotInit: LogManager not initialized! Attempted to log: [OpenScaleApp] Checking for first app start. isFirstAppStart: true
I/OpenScaleApp: First app start detected. Inserting default measurement types...
W/openScaleLog: LogManager already initialized. Ignoring subsequent init call.
I/DatabaseProvider: DatabaseProvider initialized with file logging = false
I/DatabaseRepository: Found 33 new measurement types to insert.
D/UserSettingsRepository: Setting first app start completed to: false
I/OpenScaleApp: Default measurement types inserted and first start marked as completed.
D/UserSettingsRepository: Setting current user ID to: null
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
I/BluetoothFacade: User context updated -> none
droid: 1 widget provider(s) drawing their iPhone widgets
D/WM-SystemJobScheduler: Scheduling work ID 90fc5154-c00f-4925-9cd2-e7c0f4ce54f6 (androidx.glance.session.SessionWorker), Job ID 0
D/WM-GreedyScheduler: Starting work for 90fc5154-c00f-4925-9cd2-e7c0f4ce54f6
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=90fc5154-c00f-4925-9cd2-e7c0f4ce54f6, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID e6bf30ee-9dec-4d56-acad-9495c9167608 (androidx.glance.session.SessionWorker), Job ID 1
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=90fc5154-c00f-4925-9cd2-e7c0f4ce54f6, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=90fc5154-c00f-4925-9cd2-e7c0f4ce54f6, generation=0) is already enqueued for processing
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID f2ff6303-ee4c-4f23-9ea7-021aac9069ed (androidx.glance.session.SessionWorker), Job ID 2
D/WM-GreedyScheduler: Starting work for f2ff6303-ee4c-4f23-9ea7-021aac9069ed
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=f2ff6303-ee4c-4f23-9ea7-021aac9069ed, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=f2ff6303-ee4c-4f23-9ea7-021aac9069ed, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID 561c0061-856f-48f7-82b6-a55fb100d5a9 (androidx.glance.session.SessionWorker), Job ID 3
D/WM-GreedyScheduler: Starting work for 561c0061-856f-48f7-82b6-a55fb100d5a9
D/WM-Processor: Work WorkGenerationalId(workSpecId=f2ff6303-ee4c-4f23-9ea7-021aac9069ed, generation=0) is already enqueued for processing
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=561c0061-856f-48f7-82b6-a55fb100d5a9, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=561c0061-856f-48f7-82b6-a55fb100d5a9, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=561c0061-856f-48f7-82b6-a55fb100d5a9, generation=0) is already enqueued for processing
droid-missing: android.os.PowerManager.isLowPowerStandbyEnabled()
droid-missing: android.os.PowerManager.isDeviceLightIdleMode()
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
droid: widget com_health_openscale_ui_widget_MeasurementWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 74 ms
droid: widget com_health_openscale_ui_widget_MeasurementWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 13 ms
droid: widget com_health_openscale_ui_widget_MeasurementWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 7 ms
D/ProfileInstaller: Installing profile for com.health.openscale
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x28001, action 0)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x28001, action 0)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x2002, action 6)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x2002, action 6)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x2002, action 6)
```
