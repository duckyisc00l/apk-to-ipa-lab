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
- one-view relayout: 0.04 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 1.0 ms, worst 15.1 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)
- open https://companion.home-assistant.io/docs/getting_started/

## Log (last 200 lines)
```
droid: start io.homeassistant.companion.android.minimal density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/HomeAssistantApplication: Running 2026.12.3-minimal on SDK 34
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID 39582d5a-4a42-4822-9cb1-d93d6b2bbc39 (io.homeassistant.companion.android.common.sensors.SensorWorker), Job ID 0
D/WM-GreedyScheduler: Starting tracking for 39582d5a-4a42-4822-9cb1-d93d6b2bbc39
D/HomeAssistantApplication: Current webview package com.android.webview and version 130.0.6723.58
D/WM-GreedyScheduler: Starting tracking for 39582d5a-4a42-4822-9cb1-d93d6b2bbc39
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=39582d5a-4a42-4822-9cb1-d93d6b2bbc39, generation=0)
D/HaMediaSessionService$Companion: Starting HaMediaSessionService
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=39582d5a-4a42-4822-9cb1-d93d6b2bbc39, generation=0)
D/HaMediaSessionService: HaMediaSessionService created
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/HaMediaSessionService: reconcileSessions: received 0 entities=[]
D/WM-SystemJobScheduler: Scheduling work ID 3cc12469-0925-4a2a-808a-369b2b6591dd (io.homeassistant.companion.android.websocket.WebsocketManager), Job ID 1
D/WM-GreedyScheduler: Starting work for 3cc12469-0925-4a2a-808a-369b2b6591dd
D/WM-GreedyScheduler: Starting tracking for 39582d5a-4a42-4822-9cb1-d93d6b2bbc39
D/HaMediaSessionService$reconcileSessions: No media control entities configured, stopping service
D/HaMediaSessionService: HaMediaSessionService destroyed
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=3cc12469-0925-4a2a-808a-369b2b6591dd, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=3cc12469-0925-4a2a-808a-369b2b6591dd, generation=0)
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=39582d5a-4a42-4822-9cb1-d93d6b2bbc39, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=3cc12469-0925-4a2a-808a-369b2b6591dd, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=39582d5a-4a42-4822-9cb1-d93d6b2bbc39, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for io.homeassistant.companion.android.common.sensors.SensorWorker
D/WM-WorkerWrapper: Starting work for io.homeassistant.companion.android.websocket.WebsocketManager
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=3cc12469-0925-4a2a-808a-369b2b6591dd, class=io.homeassistant.companion.android.websocket.WebsocketManager, tags={ io.homeassistant.companion.android.websocket.WebsocketManager } ]
D/WM-Processor: Processor 3cc12469-0925-4a2a-808a-369b2b6591dd executed; reschedule = false
D/WM-SystemJobService: 3cc12469-0925-4a2a-808a-369b2b6591dd executed on JobScheduler
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=39582d5a-4a42-4822-9cb1-d93d6b2bbc39, class=io.homeassistant.companion.android.common.sensors.SensorWorker, tags={ io.homeassistant.companion.android.common.sensors.SensorWorker } ]
D/WM-Processor: Processor 39582d5a-4a42-4822-9cb1-d93d6b2bbc39 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=39582d5a-4a42-4822-9cb1-d93d6b2bbc39, generation=0)
D/WM-GreedyScheduler: Cancelling work ID 3cc12469-0925-4a2a-808a-369b2b6591dd
D/WM-SystemJobService: 39582d5a-4a42-4822-9cb1-d93d6b2bbc39 executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID 3cc12469-0925-4a2a-808a-369b2b6591dd (io.homeassistant.companion.android.websocket.WebsocketManager), Job ID 1
D/WM-SystemJobScheduler: Scheduling work ID 39582d5a-4a42-4822-9cb1-d93d6b2bbc39 (io.homeassistant.companion.android.common.sensors.SensorWorker), Job ID 0
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
droid: 6 widget provider(s) drawing their iPhone widgets
D/ButtonWidget: Broadcast received: 
Broadcast action: android.appwidget.action.APPWIDGET_ENABLED
AppWidgetId: -1
D/CameraWidget: Broadcast received: 
Broadcast action: android.appwidget.action.APPWIDGET_ENABLED
AppWidgetId: -1
V/BaseGlanceEntityWidgetReceiver: Received intent action = android.appwidget.action.APPWIDGET_ENABLED for widget = 0 (io.homeassistant.companion.android.widgets.todo.TodoGlanceAppWidget) io.homeassistant.companion.android.widgets.todo.TodoWidget@3c60c681
D/MediaPlayerControlsWidget: Broadcast received: 
Broadcast action: android.appwidget.action.APPWIDGET_ENABLED
AppWidgetId: -1
D/ButtonWidget: Broadcast received: 
Broadcast action: android.appwidget.action.APPWIDGET_UPDATE
AppWidgetId: -1
D/CameraWidget: Broadcast received: 
Broadcast action: android.appwidget.action.APPWIDGET_UPDATE
AppWidgetId: -1
V/BaseGlanceEntityWidgetReceiver: Received intent action = android.appwidget.action.APPWIDGET_UPDATE for widget = 0 (io.homeassistant.companion.android.widgets.todo.TodoGlanceAppWidget) io.homeassistant.companion.android.widgets.todo.TodoWidget@516195cf
D/MediaPlayerControlsWidget: Broadcast received: 
Broadcast action: android.appwidget.action.APPWIDGET_UPDATE
AppWidgetId: -1
D/WM-SystemJobScheduler: Scheduling work ID 48be4816-03a6-46d7-9c2f-8dc44d1fd373 (androidx.glance.session.SessionWorker), Job ID 2
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=48be4816-03a6-46d7-9c2f-8dc44d1fd373, generation=0)
D/WM-GreedyScheduler: Starting work for 48be4816-03a6-46d7-9c2f-8dc44d1fd373
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=48be4816-03a6-46d7-9c2f-8dc44d1fd373, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=48be4816-03a6-46d7-9c2f-8dc44d1fd373, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID f9c799ec-0934-4ef5-aa2a-7156a7a51861 (androidx.glance.session.SessionWorker), Job ID 3
D/WM-SystemJobScheduler: Scheduling work ID e72288af-bc8d-4e7f-a822-4d9f13facf19 (androidx.glance.session.SessionWorker), Job ID 4
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=e72288af-bc8d-4e7f-a822-4d9f13facf19, generation=0)
D/WM-GreedyScheduler: Starting work for e72288af-bc8d-4e7f-a822-4d9f13facf19
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=e72288af-bc8d-4e7f-a822-4d9f13facf19, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=e72288af-bc8d-4e7f-a822-4d9f13facf19, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID 0bcc3155-3c07-45e0-be5c-2c6f35d6e93f (androidx.glance.session.SessionWorker), Job ID 5
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=0bcc3155-3c07-45e0-be5c-2c6f35d6e93f, generation=0)
D/WM-GreedyScheduler: Starting work for 0bcc3155-3c07-45e0-be5c-2c6f35d6e93f
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=0bcc3155-3c07-45e0-be5c-2c6f35d6e93f, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=0bcc3155-3c07-45e0-be5c-2c6f35d6e93f, generation=0) is already enqueued for processing
droid-missing: android.os.PowerManager.isLowPowerStandbyEnabled()
droid-missing: android.os.PowerManager.isDeviceLightIdleMode()
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
droid: widget io_homeassistant_companion_android_widgets_button_ButtonWidget-small drawn 510x510 px, 1 place(s) to tap, in 57 ms
droid: widget io_homeassistant_companion_android_widgets_button_ButtonWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 24 ms
droid: widget io_homeassistant_companion_android_widgets_button_ButtonWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 48 ms
droid: widget io_homeassistant_companion_android_widgets_camera_CameraWidget-large drawn 1092x1146 px, 0 place(s) to tap, in 43 ms
droid: widget io_homeassistant_companion_android_widgets_camera_CameraWidget-medium drawn 1092x510 px, 0 place(s) to tap, in 18 ms
droid: widget io_homeassistant_companion_android_widgets_camera_CameraWidget-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget io_homeassistant_companion_android_widgets_entity_EntityWidget-small drawn 510x510 px, 0 place(s) to tap, in 10 ms
droid: widget io_homeassistant_companion_android_widgets_mediaplayer_MediaPlayerControlsWidget-large drawn 1092x1146 px, 0 place(s) to tap, in 86 ms
droid: widget io_homeassistant_companion_android_widgets_entity_EntityWidget-medium drawn 1092x510 px, 0 place(s) to tap, in 20 ms
droid: widget io_homeassistant_companion_android_widgets_entity_EntityWidget-large drawn 1092x1146 px, 0 place(s) to tap, in 46 ms
droid: widget io_homeassistant_companion_android_widgets_template_TemplateWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 50 ms
droid: widget io_homeassistant_companion_android_widgets_template_TemplateWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 23 ms
droid: widget io_homeassistant_companion_android_widgets_mediaplayer_MediaPlayerControlsWidget-medium drawn 1092x510 px, 0 place(s) to tap, in 21 ms
droid: widget io_homeassistant_companion_android_widgets_mediaplayer_MediaPlayerControlsWidget-small drawn 510x510 px, 0 place(s) to tap, in 12 ms
droid: widget io_homeassistant_companion_android_widgets_template_TemplateWidget-small drawn 510x510 px, 1 place(s) to tap, in 9 ms
droid: widget io_homeassistant_companion_android_widgets_todo_TodoWidget-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget io_homeassistant_companion_android_widgets_todo_TodoWidget-medium drawn 1092x510 px, 0 place(s) to tap, in 17 ms
droid: widget io_homeassistant_companion_android_widgets_todo_TodoWidget-large drawn 1092x1146 px, 0 place(s) to tap, in 38 ms
D/ProfileInstaller: Installing profile for io.homeassistant.companion.android.minimal
headless: open https://companion.home-assistant.io/docs/getting_started/
```
