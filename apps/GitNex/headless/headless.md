SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.view.View.getBackgroundTintMode()
- system service android.hardware.biometrics.BiometricManager

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.7 ms, 112 views measured
- one-view relayout: 0.66 ms, 110 views measured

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
D/WM-SystemJobScheduler: Scheduling work ID 3ce1f05d-14b6-4058-9f50-0525e3539c34 (org.mian.gitnex.notifications.NotificationsWorker), Job ID 0
D/WM-GreedyScheduler: Starting tracking for 3ce1f05d-14b6-4058-9f50-0525e3539c34
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.view.View.getBackgroundTintMode()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: system service android.hardware.biometrics.BiometricManager
E/BiometricManager: Failure in canAuthenticate(). BiometricManager was null.
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=3ce1f05d-14b6-4058-9f50-0525e3539c34, generation=0)
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/WM-Processor: kr1: processing WorkGenerationalId(workSpecId=3ce1f05d-14b6-4058-9f50-0525e3539c34, generation=0)
D/WM-GreedyScheduler: Starting tracking for 3ce1f05d-14b6-4058-9f50-0525e3539c34
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=3ce1f05d-14b6-4058-9f50-0525e3539c34, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=3ce1f05d-14b6-4058-9f50-0525e3539c34, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for org.mian.gitnex.notifications.NotificationsWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=3ce1f05d-14b6-4058-9f50-0525e3539c34, class=org.mian.gitnex.notifications.NotificationsWorker, tags={ org.mian.gitnex.notifications.NotificationsWorker,notifications_worker } ]
D/WM-Processor: kr1 3ce1f05d-14b6-4058-9f50-0525e3539c34 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=3ce1f05d-14b6-4058-9f50-0525e3539c34, generation=0)
D/WM-SystemJobService: 3ce1f05d-14b6-4058-9f50-0525e3539c34 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 3ce1f05d-14b6-4058-9f50-0525e3539c34
D/WM-SystemJobScheduler: Scheduling work ID 3ce1f05d-14b6-4058-9f50-0525e3539c34 (org.mian.gitnex.notifications.NotificationsWorker), Job ID 0
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
D/ProfileInstaller: Installing profile for org.mian.gitnex
```
