SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.os.Vibrator.areAllPrimitivesSupported()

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
I/[Koin]: Started 50 definitions in 0.403 ms
D/WM-SystemJobScheduler: Scheduling work ID 5b918256-1b1d-4265-8e73-51393c14e90cJob ID 0
D/WM-GreedyScheduler: Starting work for 5b918256-1b1d-4265-8e73-51393c14e90c
D/WM-SystemJobScheduler: Scheduling work ID 5ccdbf5c-6a74-4dcb-9a63-8314a72dc31cJob ID 1
D/WM-GreedyScheduler: Starting tracking for 5ccdbf5c-6a74-4dcb-9a63-8314a72dc31c
D/WM-Processor: b83: processing WorkGenerationalId(workSpecId=5b918256-1b1d-4265-8e73-51393c14e90c, generation=0)
D/WM-ConstraintTracker: up2: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=5ccdbf5c-6a74-4dcb-9a63-8314a72dc31c, generation=0)
D/WM-Processor: b83: processing WorkGenerationalId(workSpecId=5ccdbf5c-6a74-4dcb-9a63-8314a72dc31c, generation=0)
droid-missing: android.os.Vibrator.areAllPrimitivesSupported()
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=5b918256-1b1d-4265-8e73-51393c14e90c, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=5ccdbf5c-6a74-4dcb-9a63-8314a72dc31c, generation=0)
D/WM-WorkerWrapper: Starting work for org.qosp.notes.components.workers.BinCleaningWorker
D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@58a55449
D/WM-WorkerWrapper: Starting work for org.qosp.notes.components.workers.SyncWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=5b918256-1b1d-4265-8e73-51393c14e90c, generation=0) is already enqueued for processing
D/ct2: syncNotes: Starting synchronization
I/ct2: syncNotes: Sync not available or disabled
D/WM-Processor: Work WorkGenerationalId(workSpecId=5ccdbf5c-6a74-4dcb-9a63-8314a72dc31c, generation=0) is already enqueued for processing
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=5ccdbf5c-6a74-4dcb-9a63-8314a72dc31c, tags={ org.qosp.notes.components.workers.SyncWorker } ]
D/ct2: deleteNotes: Permanently deleting 0 notes
D/WM-Processor: b83 5ccdbf5c-6a74-4dcb-9a63-8314a72dc31c executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=5ccdbf5c-6a74-4dcb-9a63-8314a72dc31c, generation=0)
D/WM-GreedyScheduler: Cancelling work ID 5ccdbf5c-6a74-4dcb-9a63-8314a72dc31c
D/WM-SystemJobService: 5ccdbf5c-6a74-4dcb-9a63-8314a72dc31c executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID 5ccdbf5c-6a74-4dcb-9a63-8314a72dc31cJob ID 1
D/WM-NetworkStateTracker: Unregistering network callback
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=5b918256-1b1d-4265-8e73-51393c14e90c, tags={ org.qosp.notes.components.workers.BinCleaningWorker } ]
D/WM-Processor: b83 5b918256-1b1d-4265-8e73-51393c14e90c executed; reschedule = false
D/WM-SystemJobService: 5b918256-1b1d-4265-8e73-51393c14e90c executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 5b918256-1b1d-4265-8e73-51393c14e90c
D/WM-SystemJobScheduler: Scheduling work ID 5b918256-1b1d-4265-8e73-51393c14e90cJob ID 0
D/ProfileInstaller: Installing profile for io.github.quillpad
```
