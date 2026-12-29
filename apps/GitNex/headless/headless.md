SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 7 taps, 3 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'GitNex' -> nothing changed
- tap 'Show dropdown menu' -> opened a menu or pop-up
- tap 'Where can I get an access token?' -> opened a dialog
- tap 'SETUP PROXY AUTHORIZATION' -> opened a dialog
- tap '15.1.0' -> nothing changed
- tap 'Gitea' -> nothing changed
- tap 'Where can I get an access toke' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.8 ms, 61 views measured
- one-view relayout: 0.17 ms, 21 views measured

## Speed on the bench (taps)
- tap response: median 0.9 ms, worst 20.8 ms over 7 taps
- frame rate after taps: 60.0 fps (0 of 630 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.mian.gitnex density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/WM-SystemJobScheduler: Scheduling work ID af1dbdeb-9034-4a8d-83bb-85d5bae80676 (org.mian.gitnex.notifications.NotificationsWorker), Job ID 0
D/WM-GreedyScheduler: Starting tracking for af1dbdeb-9034-4a8d-83bb-85d5bae80676
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=af1dbdeb-9034-4a8d-83bb-85d5bae80676, generation=0)
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/WM-Processor: kr1: processing WorkGenerationalId(workSpecId=af1dbdeb-9034-4a8d-83bb-85d5bae80676, generation=0)
D/WM-GreedyScheduler: Starting tracking for af1dbdeb-9034-4a8d-83bb-85d5bae80676
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=af1dbdeb-9034-4a8d-83bb-85d5bae80676, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=af1dbdeb-9034-4a8d-83bb-85d5bae80676, generation=0) is already enqueued for processing
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-WorkerWrapper: Starting work for org.mian.gitnex.notifications.NotificationsWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=af1dbdeb-9034-4a8d-83bb-85d5bae80676, class=org.mian.gitnex.notifications.NotificationsWorker, tags={ org.mian.gitnex.notifications.NotificationsWorker,notifications_worker } ]
D/WM-Processor: kr1 af1dbdeb-9034-4a8d-83bb-85d5bae80676 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=af1dbdeb-9034-4a8d-83bb-85d5bae80676, generation=0)
D/WM-SystemJobService: af1dbdeb-9034-4a8d-83bb-85d5bae80676 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID af1dbdeb-9034-4a8d-83bb-85d5bae80676
D/WM-SystemJobScheduler: Scheduling work ID af1dbdeb-9034-4a8d-83bb-85d5bae80676 (org.mian.gitnex.notifications.NotificationsWorker), Job ID 0
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
D/ProfileInstaller: Installing profile for org.mian.gitnex
droid: focus k91{10993713 id 7f0a0483}
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```
