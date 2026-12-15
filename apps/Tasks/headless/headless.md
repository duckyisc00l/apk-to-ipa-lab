SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.content.ContentResolver.addStatusChangeListener()

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.07 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.tasks density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-missing: android.content.ContentResolver.addStatusChangeListener()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID 360875aa-2c65-422b-b60a-9d4d9ef73dc5 (org.tasks.scheduling.NotificationSchedulerWork), Job ID 0
D/WM-GreedyScheduler: Starting work for 360875aa-2c65-422b-b60a-9d4d9ef73dc5
D/WM-SystemJobScheduler: Scheduling work ID 7b09983c-1b91-4c2e-8cc0-e9d6dd008bd7 (org.tasks.jobs.BackupWork), Job ID 1
D/WM-SystemJobScheduler: Scheduling work ID 506bf60c-c38c-4c1c-84f1-13c1cc12e326 (org.tasks.jobs.RemoteConfigWork), Job ID 2
D/WM-GreedyScheduler: Starting tracking for 506bf60c-c38c-4c1c-84f1-13c1cc12e326
D/WM-SystemJobScheduler: Scheduling work ID c6ee5b55-70ba-4e09-b417-6b7dfea1806d (org.tasks.jobs.UpdatePurchaseWork), Job ID 3
D/WM-GreedyScheduler: Starting work for c6ee5b55-70ba-4e09-b417-6b7dfea1806d
D/WM-GreedyScheduler: Starting tracking for 506bf60c-c38c-4c1c-84f1-13c1cc12e326
D/WM-SystemJobScheduler: Scheduling work ID 04361c6e-9aba-409c-8d27-67b606e36870 (org.tasks.jobs.RefreshWork), Job ID 4
D/WM-GreedyScheduler: Starting tracking for 506bf60c-c38c-4c1c-84f1-13c1cc12e326
D/WM-SystemJobScheduler: Scheduling work ID 3fdfc2b0-cf48-49f3-bca0-db053580b02b (org.tasks.jobs.BlogFeedWork), Job ID 5
D/WM-GreedyScheduler: Starting tracking for 506bf60c-c38c-4c1c-84f1-13c1cc12e326
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=360875aa-2c65-422b-b60a-9d4d9ef73dc5, generation=0)
D/WM-GreedyScheduler: Starting tracking for 506bf60c-c38c-4c1c-84f1-13c1cc12e326
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=c6ee5b55-70ba-4e09-b417-6b7dfea1806d, generation=0)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=360875aa-2c65-422b-b60a-9d4d9ef73dc5, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=506bf60c-c38c-4c1c-84f1-13c1cc12e326, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=c6ee5b55-70ba-4e09-b417-6b7dfea1806d, generation=0)
D/WM-WorkerWrapper: Starting work for org.tasks.scheduling.NotificationSchedulerWork
D/WM-WorkerWrapper: Starting work for org.tasks.jobs.UpdatePurchaseWork
D/WM-Processor: Work WorkGenerationalId(workSpecId=360875aa-2c65-422b-b60a-9d4d9ef73dc5, generation=0) is already enqueued for processing
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/WM-SystemJobScheduler: Scheduling work ID df87aab0-740c-44a8-9c01-4caff6f1e282 (org.tasks.receivers.ExternalRefreshWork), Job ID 6
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=df87aab0-740c-44a8-9c01-4caff6f1e282, generation=0)
D/WM-GreedyScheduler: Starting work for df87aab0-740c-44a8-9c01-4caff6f1e282
D/WM-GreedyScheduler: Starting tracking for 506bf60c-c38c-4c1c-84f1-13c1cc12e326
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=506bf60c-c38c-4c1c-84f1-13c1cc12e326, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=c6ee5b55-70ba-4e09-b417-6b7dfea1806d, generation=0) is already enqueued for processing
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=c6ee5b55-70ba-4e09-b417-6b7dfea1806d, class=org.tasks.jobs.UpdatePurchaseWork, tags={ org.tasks.jobs.UpdatePurchaseWork } ]
D/WM-Processor: Processor c6ee5b55-70ba-4e09-b417-6b7dfea1806d executed; reschedule = false
D/WM-SystemJobService: c6ee5b55-70ba-4e09-b417-6b7dfea1806d executed on JobScheduler
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=df87aab0-740c-44a8-9c01-4caff6f1e282, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID aa33784f-4307-4ced-8235-11ed43dab2c2 (org.tasks.jobs.NotificationWork), Job ID 7
D/WM-GreedyScheduler: Starting tracking for 506bf60c-c38c-4c1c-84f1-13c1cc12e326
D/WM-Processor: Work WorkGenerationalId(workSpecId=df87aab0-740c-44a8-9c01-4caff6f1e282, generation=0) is already enqueued for processing
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=506bf60c-c38c-4c1c-84f1-13c1cc12e326, generation=0)
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=360875aa-2c65-422b-b60a-9d4d9ef73dc5, class=org.tasks.scheduling.NotificationSchedulerWork, tags={ org.tasks.scheduling.NotificationSchedulerWork } ]
D/WM-GreedyScheduler: Cancelling work ID c6ee5b55-70ba-4e09-b417-6b7dfea1806d
D/WM-Processor: Work WorkGenerationalId(workSpecId=506bf60c-c38c-4c1c-84f1-13c1cc12e326, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for org.tasks.jobs.RemoteConfigWork
D/WM-Processor: Processor 360875aa-2c65-422b-b60a-9d4d9ef73dc5 executed; reschedule = false
D/WM-SystemJobService: 360875aa-2c65-422b-b60a-9d4d9ef73dc5 executed on JobScheduler
D/WM-WorkerWrapper: Starting work for org.tasks.receivers.ExternalRefreshWork
D/WM-GreedyScheduler: Cancelling work ID 360875aa-2c65-422b-b60a-9d4d9ef73dc5
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=506bf60c-c38c-4c1c-84f1-13c1cc12e326, class=org.tasks.jobs.RemoteConfigWork, tags={ org.tasks.jobs.RemoteConfigWork } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=df87aab0-740c-44a8-9c01-4caff6f1e282, class=org.tasks.receivers.ExternalRefreshWork, tags={ org.tasks.receivers.ExternalRefreshWork } ]
D/WM-Processor: Processor 506bf60c-c38c-4c1c-84f1-13c1cc12e326 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=506bf60c-c38c-4c1c-84f1-13c1cc12e326, generation=0)
D/WM-SystemJobService: 506bf60c-c38c-4c1c-84f1-13c1cc12e326 executed on JobScheduler
D/WM-Processor: Processor df87aab0-740c-44a8-9c01-4caff6f1e282 executed; reschedule = false
D/WM-SystemJobService: df87aab0-740c-44a8-9c01-4caff6f1e282 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 506bf60c-c38c-4c1c-84f1-13c1cc12e326
D/WM-SystemJobScheduler: Scheduling work ID 506bf60c-c38c-4c1c-84f1-13c1cc12e326 (org.tasks.jobs.RemoteConfigWork), Job ID 2
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
D/WM-GreedyScheduler: Cancelling work ID df87aab0-740c-44a8-9c01-4caff6f1e282
D/WM-DelayedWorkTracker: Scheduling work 04361c6e-9aba-409c-8d27-67b606e36870
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=04361c6e-9aba-409c-8d27-67b606e36870, generation=0)
D/WM-DelayedWorkTracker: Scheduling work aa33784f-4307-4ced-8235-11ed43dab2c2
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=04361c6e-9aba-409c-8d27-67b606e36870, generation=0)
D/WM-WorkerWrapper: Starting work for org.tasks.jobs.RefreshWork
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=aa33784f-4307-4ced-8235-11ed43dab2c2, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=aa33784f-4307-4ced-8235-11ed43dab2c2, generation=0)
D/WM-Processor: Processor cancelling 04361c6e-9aba-409c-8d27-67b606e36870
D/WM-Processor: WorkerWrapper interrupted for 04361c6e-9aba-409c-8d27-67b606e36870 (org.tasks.jobs.RefreshWork), reason: 1
D/WM-GreedyScheduler: Cancelling work ID 04361c6e-9aba-409c-8d27-67b606e36870
D/WM-SystemJobScheduler: Scheduling work ID be7915f7-b9c8-4752-a987-bf33bf2f388f (org.tasks.jobs.RefreshWork), Job ID 8
D/WM-WorkerWrapper: Starting work for org.tasks.jobs.NotificationWork
D/WM-SystemJobScheduler: Scheduling work ID 13dd748c-0090-4bb3-a63d-c2df1ec07c98 (org.tasks.receivers.ExternalRefreshWork), Job ID 9
D/WM-GreedyScheduler: Starting work for 13dd748c-0090-4bb3-a63d-c2df1ec07c98
I/WM-WorkerWrapper: Work [ id=04361c6e-9aba-409c-8d27-67b606e36870, class=org.tasks.jobs.RefreshWork, tags={ org.tasks.jobs.RefreshWork } ] was cancelled
androidx.work.impl.WorkerStoppedException
	at androidx.work.impl.Processor.interrupt(Unknown Source)
	at kotlin.text.CharsKt.cancel(Unknown Source)
	at androidx.work.WorkerKt$$ExternalSyntheticLambda2.run(Unknown Source)
	at androidx.room.RoomDatabase.runInTransaction(Unknown Source)
	at androidx.work.impl.utils.EnqueueRunnable.processContinuation(Unknown Source)
	at androidx.work.impl.utils.EnqueueRunnable.enqueue(Unknown Source)
	at androidx.work.Worker$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at androidx.work.OperationKt$$ExternalSyntheticLambda1.run(Unknown Source)
	at androidx.work.impl.ToContinuation.run(Unknown Source)
	at kotlinx.coroutines.scheduling.TaskImpl.run(Unknown Source)
	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)

D/WM-WorkerWrapper: Status for 04361c6e-9aba-409c-8d27-67b606e36870 is null ; not doing any work
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=13dd748c-0090-4bb3-a63d-c2df1ec07c98, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=13dd748c-0090-4bb3-a63d-c2df1ec07c98, generation=0)
D/WM-Processor: Processor 04361c6e-9aba-409c-8d27-67b606e36870 executed; reschedule = false
D/WM-SystemJobService: 04361c6e-9aba-409c-8d27-67b606e36870 executed on JobScheduler
D/WM-WorkerWrapper: Starting work for org.tasks.receivers.ExternalRefreshWork
D/WM-Processor: Work WorkGenerationalId(workSpecId=13dd748c-0090-4bb3-a63d-c2df1ec07c98, generation=0) is already enqueued for processing
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=aa33784f-4307-4ced-8235-11ed43dab2c2, class=org.tasks.jobs.NotificationWork, tags={ org.tasks.jobs.NotificationWork } ]
D/WM-GreedyScheduler: Cancelling work ID 04361c6e-9aba-409c-8d27-67b606e36870
D/WM-Processor: Processor aa33784f-4307-4ced-8235-11ed43dab2c2 executed; reschedule = false
D/WM-SystemJobService: aa33784f-4307-4ced-8235-11ed43dab2c2 executed on JobScheduler
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=13dd748c-0090-4bb3-a63d-c2df1ec07c98, class=org.tasks.receivers.ExternalRefreshWork, tags={ org.tasks.receivers.ExternalRefreshWork } ]
D/WM-GreedyScheduler: Cancelling work ID aa33784f-4307-4ced-8235-11ed43dab2c2
D/WM-Processor: Processor 13dd748c-0090-4bb3-a63d-c2df1ec07c98 executed; reschedule = false
D/WM-SystemJobService: 13dd748c-0090-4bb3-a63d-c2df1ec07c98 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 13dd748c-0090-4bb3-a63d-c2df1ec07c98
D/ProfileInstaller: Installing profile for org.tasks
```
