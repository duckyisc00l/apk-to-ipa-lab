SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.icu.util.ULocale.addLikelySubtags()

## Exploring (taps on the app's screens)
- tap 'Fetching app repositories…' -> the screen changed
- tap 'F-Droid' -> nothing changed
- tap 'Discover' -> the screen changed
- tap 'Search' -> the screen changed
- tap 'Search…' -> the screen changed; keyboard came up, typed text showed
- tap 'My apps' -> the screen changed
- tap 'Only apps available in F-Droid' -> nothing changed
- tap 'shown here' -> nothing changed
- errors after taps: 0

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
D/WM-SystemJobScheduler: Scheduling work ID cbcef6d7-e75c-4234-b3bf-cd24de9a0ce4Job ID 0
D/WM-SystemJobScheduler: Scheduling work ID 9ce0790c-d9ae-4998-acea-b36d901e3572Job ID 1
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/FDroidDatabase: Finished initial setup
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
D/WM-SystemJobScheduler: Scheduling work ID 02e255c3-9721-4cac-b0bb-49b4699ff735Job ID 2
D/WM-GreedyScheduler: Starting work for 02e255c3-9721-4cac-b0bb-49b4699ff735
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=02e255c3-9721-4cac-b0bb-49b4699ff735, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=02e255c3-9721-4cac-b0bb-49b4699ff735, generation=0)
D/WM-WorkerWrapper: Starting work for org.fdroid.repo.RepoUpdateWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=02e255c3-9721-4cac-b0bb-49b4699ff735, generation=0) is already enqueued for processing
I/WM-Processor: Moving WorkSpec (02e255c3-9721-4cac-b0bb-49b4699ff735) to the foreground
I/WM-SystemFgDispatcher: Started foreground service Intent { act=ACTION_START_FOREGROUND cmp=org.fdroid.fdroid/androidx.work.impl.foreground.SystemForegroundService (has extras) }
D/WM-SystemFgDispatcher: Notifying with (id:1, workSpecId: 02e255c3-9721-4cac-b0bb-49b4699ff735, notificationType :-1)
D/WM-SystemFgDispatcher: Notifying with (id:1, workSpecId: 02e255c3-9721-4cac-b0bb-49b4699ff735, notificationType :-1)
droid-missing: android.icu.util.ULocale.addLikelySubtags()
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=02e255c3-9721-4cac-b0bb-49b4699ff735, tags={ org.fdroid.repo.RepoUpdateWorker } ]
I/WM-SystemFgDispatcher: Stopping foreground service
D/WM-SystemFgService: Shutting down.
D/WM-Processor: Processor 02e255c3-9721-4cac-b0bb-49b4699ff735 executed; reschedule = false
D/WM-SystemJobService: 02e255c3-9721-4cac-b0bb-49b4699ff735 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 02e255c3-9721-4cac-b0bb-49b4699ff735
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x8001, action 3)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x8001, action 3)
```
