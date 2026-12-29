SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.os.PowerManager.isLowPowerStandbyEnabled()
- android.os.PowerManager.isDeviceLightIdleMode()

## Exploring (taps on the app's screens)
- tap 'No User Active' -> nothing changed
- tap 'Please create a new user or se' -> nothing changed
- tap 'existing one to see and manage' -> nothing changed
- tap 'measurements.' -> nothing changed
- tap 'Add User' -> the screen changed
- tap 'Overview' -> nothing changed
- tap 'Name' -> the screen changed; keyboard came up, typed text showed
- tap 'Height' -> the screen changed; keyboard came up, typed text showed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 4.7 ms, worst 21.8 ms over 8 taps
- frame rate after taps: 59.7 fps (4 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.health.openscale density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/openScaleLog: LogManager initialized. Logging to file: disabled.
I/DatabaseProvider: DatabaseProvider initialized with file logging = false
D/OpenScaleApp: Checking for first app start. isFirstAppStart: true
W/openScaleLog: LogManager already initialized. Ignoring subsequent init call.
I/OpenScaleApp: First app start detected. Inserting default measurement types...
I/OpenScaleApp: LogManager initialized. File logging enabled: false
I/BluetoothFacade: User context updated -> none
D/UserSettingsRepository: Setting current user ID to: null
I/DatabaseRepository: Found 33 new measurement types to insert.
D/UserSettingsRepository: Setting first app start completed to: false
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
I/OpenScaleApp: Default measurement types inserted and first start marked as completed.
droid: 1 widget provider(s) drawing their iPhone widgets
D/WM-SystemJobScheduler: Scheduling work ID 45bb1c1a-7ce1-4587-9d6b-0a49f45a0f77 (androidx.glance.session.SessionWorker), Job ID 0
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=45bb1c1a-7ce1-4587-9d6b-0a49f45a0f77, generation=0)
D/WM-GreedyScheduler: Starting work for 45bb1c1a-7ce1-4587-9d6b-0a49f45a0f77
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=45bb1c1a-7ce1-4587-9d6b-0a49f45a0f77, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=45bb1c1a-7ce1-4587-9d6b-0a49f45a0f77, generation=0) is already enqueued for processing
D/WM-SystemJobScheduler: Scheduling work ID cac43487-005a-4ee4-b8a2-ea5589c21c13 (androidx.glance.session.SessionWorker), Job ID 1
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-SystemJobScheduler: Scheduling work ID 60e6d14f-7f09-4c85-bdc0-8f8fdfaf2253 (androidx.glance.session.SessionWorker), Job ID 2
D/WM-GreedyScheduler: Starting work for 60e6d14f-7f09-4c85-bdc0-8f8fdfaf2253
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=60e6d14f-7f09-4c85-bdc0-8f8fdfaf2253, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=60e6d14f-7f09-4c85-bdc0-8f8fdfaf2253, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=60e6d14f-7f09-4c85-bdc0-8f8fdfaf2253, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID 01489305-b4d5-4aca-81ba-150c6266f811 (androidx.glance.session.SessionWorker), Job ID 3
D/WM-GreedyScheduler: Starting work for 01489305-b4d5-4aca-81ba-150c6266f811
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=01489305-b4d5-4aca-81ba-150c6266f811, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=01489305-b4d5-4aca-81ba-150c6266f811, generation=0)
droid-missing: android.os.PowerManager.isLowPowerStandbyEnabled()
droid-missing: android.os.PowerManager.isDeviceLightIdleMode()
D/WM-Processor: Work WorkGenerationalId(workSpecId=01489305-b4d5-4aca-81ba-150c6266f811, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
droid: widget com_health_openscale_ui_widget_MeasurementWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 54 ms
droid: widget com_health_openscale_ui_widget_MeasurementWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 7 ms
droid: widget com_health_openscale_ui_widget_MeasurementWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 16 ms
D/ProfileInstaller: Installing profile for com.health.openscale
W/SharedViewModel: Backfill skip: no users loaded after 10s
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x28001, action 0)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x28001, action 0)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x2002, action 6)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x2002, action 6)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x2002, action 6)
```
