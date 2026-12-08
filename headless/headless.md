SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.07 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fdroid.fdroid density 3.0 screen 1170x2289
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
I/RepoUpdateWorker: scheduleOrCancel: enqueueUniquePeriodicWork
I/AppUpdateWorker: scheduleOrCancel: enqueueUniquePeriodicWork
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID a496ad91-c2f9-4de5-ba50-b8593ff1350eJob ID 0
D/FDroidDatabase: Finished initial setup
D/WM-SystemJobScheduler: Scheduling work ID 63a52bc6-5afd-4e3a-b631-f9488aa5e354Job ID 1
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-SystemJobScheduler: Scheduling work ID 82eaecbf-4113-4c3c-a267-5c986762a19bJob ID 2
D/WM-GreedyScheduler: Starting work for 82eaecbf-4113-4c3c-a267-5c986762a19b
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=82eaecbf-4113-4c3c-a267-5c986762a19b, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=82eaecbf-4113-4c3c-a267-5c986762a19b, generation=0)
D/WM-WorkerWrapper: Starting work for org.fdroid.repo.RepoUpdateWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=82eaecbf-4113-4c3c-a267-5c986762a19b, generation=0) is already enqueued for processing
I/WM-Processor: Moving WorkSpec (82eaecbf-4113-4c3c-a267-5c986762a19b) to the foreground
I/WM-SystemFgDispatcher: Started foreground service Intent { act=ACTION_START_FOREGROUND cmp=org.fdroid.fdroid/androidx.work.impl.foreground.SystemForegroundService (has extras) }
D/WM-SystemFgDispatcher: Notifying with (id:1, workSpecId: 82eaecbf-4113-4c3c-a267-5c986762a19b, notificationType :-1)
D/WM-SystemFgDispatcher: Notifying with (id:1, workSpecId: 82eaecbf-4113-4c3c-a267-5c986762a19b, notificationType :-1)
```
