SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 6 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Welcome to Findroid' -> nothing changed
- tap 'Findroid is a third-party clie' -> nothing changed
- tap 'itself does not contain any me' -> nothing changed
- tap 'Jellyfin server.' -> nothing changed
- tap 'Learn more about Jellyfin' -> the screen changed
- tap 'Continue' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.03 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 6.4 ms, worst 10.5 ms over 6 taps
- frame rate after taps: 59.9 fps (1 of 540 frames dropped)

## Notes (system actions)
- open https://jellyfin.org/

## Log (last 200 lines)
```
droid: start dev.jdtech.jellyfin density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID 0a955b70-c854-460e-8486-de703c5cbf9aJob ID 0
D/WM-GreedyScheduler: Starting tracking for 0a955b70-c854-460e-8486-de703c5cbf9a
D/WM-SystemJobScheduler: Scheduling work ID c31c83ea-a13b-48c4-8c61-f084e0123946Job ID 1
D/WM-GreedyScheduler: Starting work for c31c83ea-a13b-48c4-8c61-f084e0123946
D/WM-GreedyScheduler: Starting tracking for 0a955b70-c854-460e-8486-de703c5cbf9a
D/WM-Processor: ix3: processing WorkGenerationalId(workSpecId=c31c83ea-a13b-48c4-8c61-f084e0123946, generation=0)
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=0a955b70-c854-460e-8486-de703c5cbf9a, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=c31c83ea-a13b-48c4-8c61-f084e0123946, generation=0)
D/WM-WorkerWrapper: Starting work for dev.jdtech.jellyfin.work.MpvCleanupWorker
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-Processor: ix3: processing WorkGenerationalId(workSpecId=0a955b70-c854-460e-8486-de703c5cbf9a, generation=0)
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/WM-Processor: Work WorkGenerationalId(workSpecId=c31c83ea-a13b-48c4-8c61-f084e0123946, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for dev.jdtech.jellyfin.work.SyncWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=c31c83ea-a13b-48c4-8c61-f084e0123946, tags={ dev.jdtech.jellyfin.work.MpvCleanupWorker } ]
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=0a955b70-c854-460e-8486-de703c5cbf9a, generation=0)
D/WM-Processor: ix3 c31c83ea-a13b-48c4-8c61-f084e0123946 executed; reschedule = false
D/WM-SystemJobService: c31c83ea-a13b-48c4-8c61-f084e0123946 executed on JobScheduler
D/WM-Processor: Work WorkGenerationalId(workSpecId=0a955b70-c854-460e-8486-de703c5cbf9a, generation=0) is already enqueued for processing
D/WM-GreedyScheduler: Cancelling work ID c31c83ea-a13b-48c4-8c61-f084e0123946
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=0a955b70-c854-460e-8486-de703c5cbf9a, tags={ dev.jdtech.jellyfin.work.SyncWorker } ]
D/WM-Processor: ix3 0a955b70-c854-460e-8486-de703c5cbf9a executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=0a955b70-c854-460e-8486-de703c5cbf9a, generation=0)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver disabled
D/WM-GreedyScheduler: Cancelling work ID 0a955b70-c854-460e-8486-de703c5cbf9a
D/WM-SystemJobService: 0a955b70-c854-460e-8486-de703c5cbf9a executed on JobScheduler
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
headless: open https://jellyfin.org/
```
