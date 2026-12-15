SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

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
- one-view relayout: 0.09 ms, 8 views measured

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
D/HomeAssistantApplication: Current webview package com.android.webview and version 130.0.6723.58
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID 06b4ef60-545c-48e0-a838-b2de384747e5Job ID 0
D/WM-GreedyScheduler: Starting tracking for 06b4ef60-545c-48e0-a838-b2de384747e5
D/WM-GreedyScheduler: Starting tracking for 06b4ef60-545c-48e0-a838-b2de384747e5
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=06b4ef60-545c-48e0-a838-b2de384747e5, generation=0)
D/HaMediaSessionService$Companion: Starting HaMediaSessionService
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=06b4ef60-545c-48e0-a838-b2de384747e5, generation=0)
D/HaMediaSessionService: HaMediaSessionService created
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/WM-SystemJobScheduler: Scheduling work ID ec6ff408-317f-44ba-a06e-8235d5900afaJob ID 1
D/WM-GreedyScheduler: Starting work for ec6ff408-317f-44ba-a06e-8235d5900afa
D/WM-GreedyScheduler: Starting tracking for 06b4ef60-545c-48e0-a838-b2de384747e5
D/HaMediaSessionService: reconcileSessions: received 0 entities=[]
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=ec6ff408-317f-44ba-a06e-8235d5900afa, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=ec6ff408-317f-44ba-a06e-8235d5900afa, generation=0)
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=06b4ef60-545c-48e0-a838-b2de384747e5, generation=0)
D/HaMediaSessionService$reconcileSessions: No media control entities configured, stopping service
D/HaMediaSessionService: HaMediaSessionService destroyed
D/WM-WorkerWrapper: Starting work for io.homeassistant.companion.android.common.sensors.SensorWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=ec6ff408-317f-44ba-a06e-8235d5900afa, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=06b4ef60-545c-48e0-a838-b2de384747e5, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for io.homeassistant.companion.android.websocket.WebsocketManager
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=06b4ef60-545c-48e0-a838-b2de384747e5, tags={ io.homeassistant.companion.android.common.sensors.SensorWorker } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=ec6ff408-317f-44ba-a06e-8235d5900afa, tags={ io.homeassistant.companion.android.websocket.WebsocketManager } ]
D/WM-Processor: Processor 06b4ef60-545c-48e0-a838-b2de384747e5 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=06b4ef60-545c-48e0-a838-b2de384747e5, generation=0)
D/WM-GreedyScheduler: Cancelling work ID 06b4ef60-545c-48e0-a838-b2de384747e5
D/WM-SystemJobService: 06b4ef60-545c-48e0-a838-b2de384747e5 executed on JobScheduler
D/WM-Processor: Processor ec6ff408-317f-44ba-a06e-8235d5900afa executed; reschedule = false
D/WM-SystemJobService: ec6ff408-317f-44ba-a06e-8235d5900afa executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID 06b4ef60-545c-48e0-a838-b2de384747e5Job ID 0
D/WM-SystemJobScheduler: Scheduling work ID ec6ff408-317f-44ba-a06e-8235d5900afaJob ID 1
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
D/WM-GreedyScheduler: Cancelling work ID ec6ff408-317f-44ba-a06e-8235d5900afa
D/ProfileInstaller: Installing profile for io.homeassistant.companion.android.minimal
headless: open https://companion.home-assistant.io/docs/getting_started/
```
