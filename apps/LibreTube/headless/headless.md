SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.view.View.getRotationX()
- android.view.View.getRotationY()
- android.widget.PopupMenu.<init>
- android.widget.PopupMenu.getMenu()
- android.animation.ValueAnimator.registerDurationScaleChangeListener()
- android.animation.ValueAnimator.unregisterDurationScaleChangeListener()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.4 ms, 50 views measured
- one-view relayout: 1.04 ms, 13 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.github.libretube density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/PreferenceHelper: Performing migration from 0 to 1
I/PreferenceHelper: Performing migration from 1 to 2
I/PreferenceHelper: Performing migration from 2 to 3
I/PreferenceHelper: Performing migration from 3 to 4
I/PreferenceHelper: Performing migration from 4 to 5
I/PreferenceHelper: Performing migration from 5 to 6
I/PreferenceHelper: Performing migration from 6 to 7
I/PreferenceHelper: Performing migration from 7 to 8
I/PreferenceHelper: Performing migration from 8 to 9
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/WM-SystemJobScheduler: Scheduling work ID ed911672-8c23-4c4b-9f52-27b061afd370Job ID 0
D/WM-GreedyScheduler: Starting tracking for ed911672-8c23-4c4b-9f52-27b061afd370
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.view.View.getRotationX()
droid-missing: android.view.View.getRotationY()
droid-missing: android.widget.PopupMenu.<init>
droid-missing: android.widget.PopupMenu.getMenu()
droid-missing: android.animation.ValueAnimator.registerDurationScaleChangeListener()
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=ed911672-8c23-4c4b-9f52-27b061afd370, generation=0)
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=ed911672-8c23-4c4b-9f52-27b061afd370, generation=0)
droid-missing: android.animation.ValueAnimator.unregisterDurationScaleChangeListener()
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=ed911672-8c23-4c4b-9f52-27b061afd370, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=ed911672-8c23-4c4b-9f52-27b061afd370, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for com.github.libretube.workers.NotificationWorker
D/com.github.libretube.workers.NotificationWorker: Work manager started
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=ed911672-8c23-4c4b-9f52-27b061afd370, tags={ com.github.libretube.workers.NotificationWorker } ]
D/WM-Processor: Processor ed911672-8c23-4c4b-9f52-27b061afd370 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=ed911672-8c23-4c4b-9f52-27b061afd370, generation=0)
D/WM-GreedyScheduler: Cancelling work ID ed911672-8c23-4c4b-9f52-27b061afd370
D/WM-SystemJobService: ed911672-8c23-4c4b-9f52-27b061afd370 executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID ed911672-8c23-4c4b-9f52-27b061afd370Job ID 0
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
D/ProfileInstaller: Installing profile for com.github.libretube
```
