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
- tap 'LibreTube' -> nothing changed
- tap 'Search' -> the screen changed
- tap 'Collapse' -> nothing changed
- tap 'Home' -> the screen changed
- tap 'Library' -> the screen changed
- tap 'WATCH HISTORY' -> the screen changed
- tap 'Continue watching' -> the screen changed
- tap 'Finished' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.6 ms, 50 views measured
- one-view relayout: 0.47 ms, 13 views measured

## Speed on the bench (taps)
- tap response: median 12.9 ms, worst 29.8 ms over 8 taps
- frame rate after taps: 59.8 fps (2 of 720 frames dropped)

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
D/WM-SystemJobScheduler: Scheduling work ID c7851f2f-d1fc-4c74-add6-6cee83bab1c6Job ID 0
D/WM-GreedyScheduler: Starting tracking for c7851f2f-d1fc-4c74-add6-6cee83bab1c6
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=c7851f2f-d1fc-4c74-add6-6cee83bab1c6, generation=0)
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=c7851f2f-d1fc-4c74-add6-6cee83bab1c6, generation=0)
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=c7851f2f-d1fc-4c74-add6-6cee83bab1c6, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=c7851f2f-d1fc-4c74-add6-6cee83bab1c6, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for com.github.libretube.workers.NotificationWorker
D/com.github.libretube.workers.NotificationWorker: Work manager started
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=c7851f2f-d1fc-4c74-add6-6cee83bab1c6, tags={ com.github.libretube.workers.NotificationWorker } ]
D/WM-Processor: Processor c7851f2f-d1fc-4c74-add6-6cee83bab1c6 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=c7851f2f-d1fc-4c74-add6-6cee83bab1c6, generation=0)
D/WM-SystemJobService: c7851f2f-d1fc-4c74-add6-6cee83bab1c6 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID c7851f2f-d1fc-4c74-add6-6cee83bab1c6
D/WM-SystemJobScheduler: Scheduling work ID c7851f2f-d1fc-4c74-add6-6cee83bab1c6Job ID 0
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
D/ProfileInstaller: Installing profile for com.github.libretube
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{6f6962ba id 7f0a0345}
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{6f6962ba id 7f0a0345}
I/FloatingActionButton: Setting a custom background is not supported.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
```
