SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 4 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.os.LocaleList.matchesLanguageAndScript()

## Exploring (taps on the app's screens)
- tap 'Fetching app repositories…' -> nothing changed
- tap 'F-Droid' -> nothing changed
- tap 'Discover' -> the screen changed
- tap 'Search' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 8 views measured
- one-view relayout: 0.28 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 34.0 ms, worst 342.4 ms over 4 taps
- frame rate after taps: 57.3 fps (16 of 360 frames dropped)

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
D/WM-SystemJobScheduler: Scheduling work ID e43a18ee-18b2-4f7d-89eb-62eae54af848Job ID 0
D/WM-SystemJobScheduler: Scheduling work ID 4f01d315-594b-427c-9312-c20201a5d1e2Job ID 1
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/FDroidDatabase: Finished initial setup
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
D/WM-SystemJobScheduler: Scheduling work ID 1438303a-9a94-4c9c-a462-c9d6d311d061Job ID 2
D/WM-GreedyScheduler: Starting work for 1438303a-9a94-4c9c-a462-c9d6d311d061
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=1438303a-9a94-4c9c-a462-c9d6d311d061, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=1438303a-9a94-4c9c-a462-c9d6d311d061, generation=0)
D/WM-WorkerWrapper: Starting work for org.fdroid.repo.RepoUpdateWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=1438303a-9a94-4c9c-a462-c9d6d311d061, generation=0) is already enqueued for processing
I/WM-Processor: Moving WorkSpec (1438303a-9a94-4c9c-a462-c9d6d311d061) to the foreground
I/WM-SystemFgDispatcher: Started foreground service Intent { act=ACTION_START_FOREGROUND cmp=org.fdroid.fdroid/androidx.work.impl.foreground.SystemForegroundService (has extras) }
D/WM-SystemFgDispatcher: Notifying with (id:1, workSpecId: 1438303a-9a94-4c9c-a462-c9d6d311d061, notificationType :-1)
D/WM-SystemFgDispatcher: Notifying with (id:1, workSpecId: 1438303a-9a94-4c9c-a462-c9d6d311d061, notificationType :-1)
droid-missing: android.os.LocaleList.matchesLanguageAndScript()
```
