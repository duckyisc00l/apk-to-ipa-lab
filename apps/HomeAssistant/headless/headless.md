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
- tap 'Home Assistant' -> nothing changed
- tap 'Companion app' -> nothing changed
- tap 'Access your Home Assistant ser' -> nothing changed
- tap 'Home Assistant is open source' -> nothing changed
- tap 'that puts local control and pr' -> nothing changed
- tap 'by a worldwide community of ti' -> nothing changed
- tap 'enthusiasts.' -> nothing changed
- tap 'Learn more' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.12 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 14.2 ms, worst 23.2 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)
- open https://companion.home-assistant.io/docs/getting_started/

## Log (last 200 lines)
```
droid: start io.homeassistant.companion.android.minimal density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
I/HomeAssistantApplication: Running 2026.11.1-minimal on SDK 34
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID d6bcae42-0ddd-48f9-ab62-3dcbd76a88faJob ID 0
D/WM-GreedyScheduler: Starting tracking for d6bcae42-0ddd-48f9-ab62-3dcbd76a88fa
D/WM-GreedyScheduler: Starting tracking for d6bcae42-0ddd-48f9-ab62-3dcbd76a88fa
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=d6bcae42-0ddd-48f9-ab62-3dcbd76a88fa, generation=0)
D/HaMediaSessionService$Companion: Starting HaMediaSessionService
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=d6bcae42-0ddd-48f9-ab62-3dcbd76a88fa, generation=0)
D/HaMediaSessionService: HaMediaSessionService created
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/HomeAssistantApplication: Current webview package com.android.webview and version 130.0.6723.58
D/HaMediaSessionService: reconcileSessions: received 0 entities=[]
D/WM-SystemJobScheduler: Scheduling work ID 21c27a59-92fe-4e9a-adb5-1178e08d2e54Job ID 1
D/WM-GreedyScheduler: Starting work for 21c27a59-92fe-4e9a-adb5-1178e08d2e54
D/WM-GreedyScheduler: Starting tracking for d6bcae42-0ddd-48f9-ab62-3dcbd76a88fa
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=21c27a59-92fe-4e9a-adb5-1178e08d2e54, generation=0)
D/HaMediaSessionService$reconcileSessions: No media control entities configured, stopping service
D/HaMediaSessionService: HaMediaSessionService destroyed
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=21c27a59-92fe-4e9a-adb5-1178e08d2e54, generation=0)
D/WM-WorkerWrapper: Starting work for io.homeassistant.companion.android.common.sensors.SensorWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=21c27a59-92fe-4e9a-adb5-1178e08d2e54, generation=0) is already enqueued for processing
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=d6bcae42-0ddd-48f9-ab62-3dcbd76a88fa, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=d6bcae42-0ddd-48f9-ab62-3dcbd76a88fa, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for io.homeassistant.companion.android.websocket.WebsocketManager
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=d6bcae42-0ddd-48f9-ab62-3dcbd76a88fa, tags={ io.homeassistant.companion.android.common.sensors.SensorWorker } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=21c27a59-92fe-4e9a-adb5-1178e08d2e54, tags={ io.homeassistant.companion.android.websocket.WebsocketManager } ]
D/WM-Processor: Processor d6bcae42-0ddd-48f9-ab62-3dcbd76a88fa executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=d6bcae42-0ddd-48f9-ab62-3dcbd76a88fa, generation=0)
D/WM-SystemJobService: d6bcae42-0ddd-48f9-ab62-3dcbd76a88fa executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID d6bcae42-0ddd-48f9-ab62-3dcbd76a88fa
D/WM-Processor: Processor 21c27a59-92fe-4e9a-adb5-1178e08d2e54 executed; reschedule = false
D/WM-SystemJobService: 21c27a59-92fe-4e9a-adb5-1178e08d2e54 executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID d6bcae42-0ddd-48f9-ab62-3dcbd76a88faJob ID 0
D/WM-SystemJobScheduler: Scheduling work ID 21c27a59-92fe-4e9a-adb5-1178e08d2e54Job ID 1
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
D/WM-GreedyScheduler: Cancelling work ID 21c27a59-92fe-4e9a-adb5-1178e08d2e54
droid: 6 widget provider(s) drawing their iPhone widgets
D/ButtonWidget: Broadcast received: 
Broadcast action: android.appwidget.action.APPWIDGET_ENABLED
AppWidgetId: -1
D/CameraWidget: Broadcast received: 
Broadcast action: android.appwidget.action.APPWIDGET_ENABLED
AppWidgetId: -1
V/BaseGlanceEntityWidgetReceiver: Received intent action = android.appwidget.action.APPWIDGET_ENABLED for widget = 0 (io.homeassistant.companion.android.widgets.todo.TodoGlanceAppWidget) io.homeassistant.companion.android.widgets.todo.TodoWidget@120350eb
D/MediaPlayerControlsWidget: Broadcast received: 
Broadcast action: android.appwidget.action.APPWIDGET_ENABLED
AppWidgetId: -1
D/ButtonWidget: Broadcast received: 
Broadcast action: android.appwidget.action.APPWIDGET_UPDATE
AppWidgetId: -1
D/CameraWidget: Broadcast received: 
Broadcast action: android.appwidget.action.APPWIDGET_UPDATE
AppWidgetId: -1
V/BaseGlanceEntityWidgetReceiver: Received intent action = android.appwidget.action.APPWIDGET_UPDATE for widget = 0 (io.homeassistant.companion.android.widgets.todo.TodoGlanceAppWidget) io.homeassistant.companion.android.widgets.todo.TodoWidget@5873f3f0
D/MediaPlayerControlsWidget: Broadcast received: 
Broadcast action: android.appwidget.action.APPWIDGET_UPDATE
AppWidgetId: -1
D/WM-SystemJobScheduler: Scheduling work ID 6791ebb2-92eb-45bd-9b11-29e3fb48d8f7Job ID 2
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=6791ebb2-92eb-45bd-9b11-29e3fb48d8f7, generation=0)
D/WM-GreedyScheduler: Starting work for 6791ebb2-92eb-45bd-9b11-29e3fb48d8f7
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=6791ebb2-92eb-45bd-9b11-29e3fb48d8f7, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=6791ebb2-92eb-45bd-9b11-29e3fb48d8f7, generation=0) is already enqueued for processing
D/WM-SystemJobScheduler: Scheduling work ID 7548b4f8-d75e-4cf2-95f2-26e0ab65669fJob ID 3
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID 60f8fe1c-970d-4f89-9cfe-b577a739e827Job ID 4
D/WM-GreedyScheduler: Starting work for 60f8fe1c-970d-4f89-9cfe-b577a739e827
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=60f8fe1c-970d-4f89-9cfe-b577a739e827, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=60f8fe1c-970d-4f89-9cfe-b577a739e827, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID df772b51-9304-4abf-ba77-5c2f161f39d9Job ID 5
D/WM-GreedyScheduler: Starting work for df772b51-9304-4abf-ba77-5c2f161f39d9
D/WM-Processor: Work WorkGenerationalId(workSpecId=60f8fe1c-970d-4f89-9cfe-b577a739e827, generation=0) is already enqueued for processing
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=df772b51-9304-4abf-ba77-5c2f161f39d9, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=df772b51-9304-4abf-ba77-5c2f161f39d9, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=df772b51-9304-4abf-ba77-5c2f161f39d9, generation=0) is already enqueued for processing
droid-missing: android.os.PowerManager.isLowPowerStandbyEnabled()
droid-missing: android.os.PowerManager.isDeviceLightIdleMode()
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
droid: widget io_homeassistant_companion_android_widgets_camera_CameraWidget-large drawn 1092x1146 px, 0 place(s) to tap, in 99 ms
droid: widget io_homeassistant_companion_android_widgets_button_ButtonWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 86 ms
droid: widget io_homeassistant_companion_android_widgets_button_ButtonWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 71 ms
droid: widget io_homeassistant_companion_android_widgets_button_ButtonWidget-small drawn 510x510 px, 1 place(s) to tap, in 21 ms
droid: widget io_homeassistant_companion_android_widgets_entity_EntityWidget-medium drawn 1092x510 px, 0 place(s) to tap, in 24 ms
droid: widget io_homeassistant_companion_android_widgets_camera_CameraWidget-small drawn 510x510 px, 0 place(s) to tap, in 12 ms
droid: widget io_homeassistant_companion_android_widgets_entity_EntityWidget-large drawn 1092x1146 px, 0 place(s) to tap, in 49 ms
droid: widget io_homeassistant_companion_android_widgets_camera_CameraWidget-medium drawn 1092x510 px, 0 place(s) to tap, in 22 ms
droid: widget io_homeassistant_companion_android_widgets_entity_EntityWidget-small drawn 510x510 px, 0 place(s) to tap, in 11 ms
droid: widget io_homeassistant_companion_android_widgets_mediaplayer_MediaPlayerControlsWidget-medium drawn 1092x510 px, 0 place(s) to tap, in 75 ms
droid: widget io_homeassistant_companion_android_widgets_mediaplayer_MediaPlayerControlsWidget-large drawn 1092x1146 px, 0 place(s) to tap, in 64 ms
droid: widget io_homeassistant_companion_android_widgets_mediaplayer_MediaPlayerControlsWidget-small drawn 510x510 px, 0 place(s) to tap, in 37 ms
droid: widget io_homeassistant_companion_android_widgets_template_TemplateWidget-small drawn 510x510 px, 1 place(s) to tap, in 20 ms
droid: widget io_homeassistant_companion_android_widgets_template_TemplateWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 25 ms
droid: widget io_homeassistant_companion_android_widgets_template_TemplateWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 46 ms
droid: widget io_homeassistant_companion_android_widgets_todo_TodoWidget-large drawn 1092x1146 px, 0 place(s) to tap, in 46 ms
droid: widget io_homeassistant_companion_android_widgets_todo_TodoWidget-small drawn 510x510 px, 0 place(s) to tap, in 10 ms
droid: widget io_homeassistant_companion_android_widgets_todo_TodoWidget-medium drawn 1092x510 px, 0 place(s) to tap, in 20 ms
D/ProfileInstaller: Installing profile for io.homeassistant.companion.android.minimal
headless: open https://companion.home-assistant.io/docs/getting_started/
```
