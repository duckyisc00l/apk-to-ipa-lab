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
I/ACRA: ACRA is enabled for org.fdroid.fdroid, initializing...
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
I/RepoUpdateWorker: scheduleOrCancel: enqueueUniquePeriodicWork
I/AppUpdateWorker: scheduleOrCancel: enqueueUniquePeriodicWork
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID dbd2de00-86b3-4873-8b2e-53c36f748dfbJob ID 0
D/FDroidDatabase: Finished initial setup
D/WM-SystemJobScheduler: Scheduling work ID 545838f8-27a1-4c6c-8bec-c8a93e8d24ebJob ID 1
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
D/WM-SystemJobScheduler: Scheduling work ID 54f64104-d8bd-4ed2-85b3-46820bede6c1Job ID 2
D/WM-GreedyScheduler: Starting work for 54f64104-d8bd-4ed2-85b3-46820bede6c1
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=54f64104-d8bd-4ed2-85b3-46820bede6c1, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=54f64104-d8bd-4ed2-85b3-46820bede6c1, generation=0)
D/WM-WorkerWrapper: Starting work for org.fdroid.repo.RepoUpdateWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=54f64104-d8bd-4ed2-85b3-46820bede6c1, generation=0) is already enqueued for processing
I/WM-Processor: Moving WorkSpec (54f64104-d8bd-4ed2-85b3-46820bede6c1) to the foreground
I/WM-SystemFgDispatcher: Started foreground service Intent { act=ACTION_START_FOREGROUND cmp=org.fdroid.fdroid/androidx.work.impl.foreground.SystemForegroundService (has extras) }
D/WM-SystemFgDispatcher: Notifying with (id:1, workSpecId: 54f64104-d8bd-4ed2-85b3-46820bede6c1, notificationType :-1)
D/WM-SystemFgDispatcher: Notifying with (id:1, workSpecId: 54f64104-d8bd-4ed2-85b3-46820bede6c1, notificationType :-1)
```
