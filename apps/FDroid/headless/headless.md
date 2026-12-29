SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 4 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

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
- idle main thread: longest task 1 ms, 0 over 16 ms
- full relayout: 0.0 ms, 8 views measured
- one-view relayout: 0.04 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 9.9 ms, worst 10.9 ms over 4 taps
- frame rate after taps: 58.2 fps (11 of 360 frames dropped)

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
D/WM-SystemJobScheduler: Scheduling work ID 341c52f3-3e13-4cb5-838b-1e8cec9bfd82Job ID 0
D/WM-SystemJobScheduler: Scheduling work ID fdc3c6d5-cc8f-46b2-a721-14909274339bJob ID 1
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/FDroidDatabase: Finished initial setup
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
D/WM-SystemJobScheduler: Scheduling work ID c352b868-c899-4d45-bf4e-07ad35688b1bJob ID 2
D/WM-GreedyScheduler: Starting work for c352b868-c899-4d45-bf4e-07ad35688b1b
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=c352b868-c899-4d45-bf4e-07ad35688b1b, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=c352b868-c899-4d45-bf4e-07ad35688b1b, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=c352b868-c899-4d45-bf4e-07ad35688b1b, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for org.fdroid.repo.RepoUpdateWorker
I/WM-Processor: Moving WorkSpec (c352b868-c899-4d45-bf4e-07ad35688b1b) to the foreground
I/WM-SystemFgDispatcher: Started foreground service Intent { act=ACTION_START_FOREGROUND cmp=org.fdroid.fdroid/androidx.work.impl.foreground.SystemForegroundService (has extras) }
D/WM-SystemFgDispatcher: Notifying with (id:1, workSpecId: c352b868-c899-4d45-bf4e-07ad35688b1b, notificationType :-1)
D/WM-SystemFgDispatcher: Notifying with (id:1, workSpecId: c352b868-c899-4d45-bf4e-07ad35688b1b, notificationType :-1)
droid-missing: android.os.LocaleList.matchesLanguageAndScript()
```
