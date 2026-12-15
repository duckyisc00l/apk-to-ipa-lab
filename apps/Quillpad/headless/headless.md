SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- drawable ?colorDrawerHeaderBackground (a theme attribute the theme doesn't set)

## Exploring (taps on the app's screens)
- tap 'New Color Scheme' -> nothing changed
- tap 'Options' -> nothing changed
- tap '🟢' -> nothing changed
- tap 'More color options for notes (' -> nothing changed
- tap 'Purple, Brown, Gray)' -> nothing changed
- tap 'Two new themes for the app (Re' -> nothing changed
- tap 'Improved performance and bug f' -> nothing changed
- tap 'Continue' -> the screen changed
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.05 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.github.quillpad density 3.0 screen 1170x2289
D/App: attachBaseContext: Initializing ACRA
I/m: ACRA is enabled for io.github.quillpad, initializing...
I/m: ACRA is disabled for io.github.quillpad
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/[Koin]: [init] declare Android Context
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
I/[Koin]: Started 50 definitions in 0.375 ms
D/WM-SystemJobScheduler: Scheduling work ID fde68270-e729-4cca-900f-1a2cbbcd02d6Job ID 0
D/WM-GreedyScheduler: Starting work for fde68270-e729-4cca-900f-1a2cbbcd02d6
D/WM-SystemJobScheduler: Scheduling work ID acd9e994-2672-4f92-84e3-0c1163407b47Job ID 1
D/WM-GreedyScheduler: Starting tracking for acd9e994-2672-4f92-84e3-0c1163407b47
D/WM-Processor: b83: processing WorkGenerationalId(workSpecId=fde68270-e729-4cca-900f-1a2cbbcd02d6, generation=0)
D/WM-ConstraintTracker: up2: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=acd9e994-2672-4f92-84e3-0c1163407b47, generation=0)
D/WM-Processor: b83: processing WorkGenerationalId(workSpecId=acd9e994-2672-4f92-84e3-0c1163407b47, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=fde68270-e729-4cca-900f-1a2cbbcd02d6, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=acd9e994-2672-4f92-84e3-0c1163407b47, generation=0)
D/WM-WorkerWrapper: Starting work for org.qosp.notes.components.workers.BinCleaningWorker
D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@3a4ba480
D/WM-WorkerWrapper: Starting work for org.qosp.notes.components.workers.SyncWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=fde68270-e729-4cca-900f-1a2cbbcd02d6, generation=0) is already enqueued for processing
D/ct2: syncNotes: Starting synchronization
I/ct2: syncNotes: Sync not available or disabled
D/WM-Processor: Work WorkGenerationalId(workSpecId=acd9e994-2672-4f92-84e3-0c1163407b47, generation=0) is already enqueued for processing
D/ct2: deleteNotes: Permanently deleting 0 notes
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=acd9e994-2672-4f92-84e3-0c1163407b47, tags={ org.qosp.notes.components.workers.SyncWorker } ]
D/WM-Processor: b83 acd9e994-2672-4f92-84e3-0c1163407b47 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=acd9e994-2672-4f92-84e3-0c1163407b47, generation=0)
D/WM-GreedyScheduler: Cancelling work ID acd9e994-2672-4f92-84e3-0c1163407b47
D/WM-SystemJobService: acd9e994-2672-4f92-84e3-0c1163407b47 executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID acd9e994-2672-4f92-84e3-0c1163407b47Job ID 1
D/WM-NetworkStateTracker: Unregistering network callback
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=fde68270-e729-4cca-900f-1a2cbbcd02d6, tags={ org.qosp.notes.components.workers.BinCleaningWorker } ]
D/WM-Processor: b83 fde68270-e729-4cca-900f-1a2cbbcd02d6 executed; reschedule = false
D/WM-SystemJobService: fde68270-e729-4cca-900f-1a2cbbcd02d6 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID fde68270-e729-4cca-900f-1a2cbbcd02d6
D/WM-SystemJobScheduler: Scheduling work ID fde68270-e729-4cca-900f-1a2cbbcd02d6Job ID 0
D/ProfileInstaller: Installing profile for io.github.quillpad
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
droid-missing: drawable ?colorDrawerHeaderBackground (a theme attribute the theme doesn't set)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
D/ct2: discardEmptyNotes: Found 0 empty notes to discard
D/ct2: deleteNotes: Permanently deleting 0 notes
```
