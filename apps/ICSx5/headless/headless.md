SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 7 taps, 6 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.content.ContentResolver.setIsSyncable()
- android.content.ContentResolver.setSyncAutomatically()

## Exploring (taps on the app's screens)
- tap 'open a Webcal URL.' -> opened a dialog
- tap 'Open-Source Information' -> opened a dialog
- tap 'We're happy that you use ICSx⁵' -> opened a dialog
- tap 'open-source software (GPLv3).' -> opened a dialog
- tap 'was and still is much work to' -> opened a dialog
- tap 'maintain ICSx⁵, please conside' -> opened a dialog
- tap 'MAYBE LATER' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.8 ms, 17 views measured
- one-view relayout: 0.06 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 1.6 ms, worst 14.9 ms over 7 taps
- frame rate after taps: 60.0 fps (0 of 630 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start at.bitfire.icsdroid density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
D/WM-SystemJobScheduler: Scheduling work ID d440cd5f-e7bc-4fe8-914d-1c3c56092493Job ID 0
D/WM-GreedyScheduler: Starting tracking for d440cd5f-e7bc-4fe8-914d-1c3c56092493
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=d440cd5f-e7bc-4fe8-914d-1c3c56092493, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=d440cd5f-e7bc-4fe8-914d-1c3c56092493, generation=0)
I/icsx5: Account not found, creating
droid-missing: android.content.ContentResolver.setIsSyncable()
droid-missing: android.content.ContentResolver.setSyncAutomatically()
D/WM-SystemJobScheduler: Scheduling work ID 30db57e4-c689-4dd5-b450-8e9d26cef528Job ID 1
D/WM-GreedyScheduler: Starting tracking for 30db57e4-c689-4dd5-b450-8e9d26cef528
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=30db57e4-c689-4dd5-b450-8e9d26cef528, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=30db57e4-c689-4dd5-b450-8e9d26cef528, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=d440cd5f-e7bc-4fe8-914d-1c3c56092493, generation=0)
D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@3709748f
D/WM-WorkerWrapper: Starting work for at.bitfire.icsdroid.SyncWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=30db57e4-c689-4dd5-b450-8e9d26cef528, generation=0)
D/WM-WorkerWrapper: Starting work for at.bitfire.icsdroid.PeriodicSyncWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=d440cd5f-e7bc-4fe8-914d-1c3c56092493, generation=0) is already enqueued for processing
D/icsx5: Previous worker stop reason: -256
D/WM-Processor: Work WorkGenerationalId(workSpecId=30db57e4-c689-4dd5-b450-8e9d26cef528, generation=0) is already enqueued for processing
D/icsx5: Previous worker stop reason: -256
E/WM-WorkerWrapper: Work [ id=30db57e4-c689-4dd5-b450-8e9d26cef528, tags={ at.bitfire.icsdroid.PeriodicSyncWorker } ] failed because it threw an exception/error
at.bitfire.ical4android.CalendarStorageException: Calendar provider not available
	at at.bitfire.icsdroid.calendar.LocalCalendar$Companion.getCalendarProvider(Unknown Source)
	at at.bitfire.icsdroid.BaseSyncWorker.doWork$suspendImpl(Unknown Source)
	at at.bitfire.icsdroid.BaseSyncWorker.doWork(Unknown Source)
	at androidx.work.CoroutineWorker$startWork$1.invokeSuspend(Unknown Source)
	at androidx.work.CoroutineWorker$startWork$1.invoke(Unknown Source)
	at androidx.work.CoroutineWorker$startWork$1.invoke(Unknown Source)
	at androidx.work.ListenableFutureKt$launchFuture$1$2.invokeSuspend(Unknown Source)
	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.resumeWith(Unknown Source)
	at kotlinx.coroutines.DispatchedTask.run(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler.runSafely(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.executeTask(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)

E/WM-WorkerWrapper: Work [ id=d440cd5f-e7bc-4fe8-914d-1c3c56092493, tags={ at.bitfire.icsdroid.SyncWorker } ] failed because it threw an exception/error
at.bitfire.ical4android.CalendarStorageException: Calendar provider not available
	at at.bitfire.icsdroid.calendar.LocalCalendar$Companion.getCalendarProvider(Unknown Source)
	at at.bitfire.icsdroid.BaseSyncWorker.doWork$suspendImpl(Unknown Source)
	at at.bitfire.icsdroid.BaseSyncWorker.doWork(Unknown Source)
	at androidx.work.CoroutineWorker$startWork$1.invokeSuspend(Unknown Source)
	at androidx.work.CoroutineWorker$startWork$1.invoke(Unknown Source)
	at androidx.work.CoroutineWorker$startWork$1.invoke(Unknown Source)
	at androidx.work.ListenableFutureKt$launchFuture$1$2.invokeSuspend(Unknown Source)
	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.resumeWith(Unknown Source)
	at kotlinx.coroutines.DispatchedTask.run(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler.runSafely(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.executeTask(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)

D/WM-Processor: Processor 30db57e4-c689-4dd5-b450-8e9d26cef528 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=30db57e4-c689-4dd5-b450-8e9d26cef528, generation=0)
D/WM-SystemJobService: 30db57e4-c689-4dd5-b450-8e9d26cef528 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 30db57e4-c689-4dd5-b450-8e9d26cef528
D/WM-Processor: Processor d440cd5f-e7bc-4fe8-914d-1c3c56092493 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=d440cd5f-e7bc-4fe8-914d-1c3c56092493, generation=0)
D/WM-SystemJobService: d440cd5f-e7bc-4fe8-914d-1c3c56092493 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID d440cd5f-e7bc-4fe8-914d-1c3c56092493
D/WM-NetworkStateTracker: Unregistering network callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver disabled
```
