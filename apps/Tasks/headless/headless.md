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
D/WM-SystemJobScheduler: Scheduling work ID 51de9c53-fd22-4349-b017-973b3d9103bd (org.tasks.scheduling.NotificationSchedulerWork), Job ID 0
droid-missing: android.content.ContentResolver.addStatusChangeListener()
D/WM-GreedyScheduler: Starting work for 51de9c53-fd22-4349-b017-973b3d9103bd
D/WM-SystemJobScheduler: Scheduling work ID f6f22fc4-1659-4527-8ac0-9073d7ae9fd3 (org.tasks.jobs.BackupWork), Job ID 1
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID 0ee1a9ae-2601-4d22-834f-6a88c7da802d (org.tasks.jobs.RemoteConfigWork), Job ID 2
D/WM-GreedyScheduler: Starting tracking for 0ee1a9ae-2601-4d22-834f-6a88c7da802d
D/WM-SystemJobScheduler: Scheduling work ID 609c4875-c61d-4acf-a81a-5c02b93c6bbe (org.tasks.jobs.UpdatePurchaseWork), Job ID 3
D/WM-GreedyScheduler: Starting work for 609c4875-c61d-4acf-a81a-5c02b93c6bbe
D/WM-GreedyScheduler: Starting tracking for 0ee1a9ae-2601-4d22-834f-6a88c7da802d
D/WM-SystemJobScheduler: Scheduling work ID 2f1b6ffd-413c-48f1-aa91-473091a0d1b7 (org.tasks.jobs.RefreshWork), Job ID 4
D/WM-GreedyScheduler: Starting tracking for 0ee1a9ae-2601-4d22-834f-6a88c7da802d
D/WM-SystemJobScheduler: Scheduling work ID 765d474f-c24d-4473-ac93-9c09b06a4307 (org.tasks.jobs.BlogFeedWork), Job ID 5
D/WM-GreedyScheduler: Starting tracking for 0ee1a9ae-2601-4d22-834f-6a88c7da802d
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=51de9c53-fd22-4349-b017-973b3d9103bd, generation=0)
D/WM-GreedyScheduler: Starting tracking for 0ee1a9ae-2601-4d22-834f-6a88c7da802d
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=609c4875-c61d-4acf-a81a-5c02b93c6bbe, generation=0)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=51de9c53-fd22-4349-b017-973b3d9103bd, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=0ee1a9ae-2601-4d22-834f-6a88c7da802d, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=609c4875-c61d-4acf-a81a-5c02b93c6bbe, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=51de9c53-fd22-4349-b017-973b3d9103bd, generation=0) is already enqueued for processing
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=0ee1a9ae-2601-4d22-834f-6a88c7da802d, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=609c4875-c61d-4acf-a81a-5c02b93c6bbe, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for org.tasks.scheduling.NotificationSchedulerWork
D/WM-WorkerWrapper: Starting work for org.tasks.jobs.UpdatePurchaseWork
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/WM-SystemJobScheduler: Scheduling work ID 83e81067-714f-40f4-87f9-1dd731dab566 (org.tasks.receivers.ExternalRefreshWork), Job ID 6
D/WM-GreedyScheduler: Starting work for 83e81067-714f-40f4-87f9-1dd731dab566
D/WM-GreedyScheduler: Starting tracking for 0ee1a9ae-2601-4d22-834f-6a88c7da802d
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=83e81067-714f-40f4-87f9-1dd731dab566, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=83e81067-714f-40f4-87f9-1dd731dab566, generation=0)
D/WM-WorkerWrapper: Starting work for org.tasks.jobs.RemoteConfigWork
D/WM-SystemJobScheduler: Scheduling work ID 6744bbb6-42e7-4890-ad36-11e0760fd0f7 (org.tasks.jobs.NotificationWork), Job ID 7
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=609c4875-c61d-4acf-a81a-5c02b93c6bbe, class=org.tasks.jobs.UpdatePurchaseWork, tags={ org.tasks.jobs.UpdatePurchaseWork } ]
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=0ee1a9ae-2601-4d22-834f-6a88c7da802d, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=83e81067-714f-40f4-87f9-1dd731dab566, generation=0) is already enqueued for processing
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=51de9c53-fd22-4349-b017-973b3d9103bd, class=org.tasks.scheduling.NotificationSchedulerWork, tags={ org.tasks.scheduling.NotificationSchedulerWork } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=0ee1a9ae-2601-4d22-834f-6a88c7da802d, class=org.tasks.jobs.RemoteConfigWork, tags={ org.tasks.jobs.RemoteConfigWork } ]
D/WM-Processor: Work WorkGenerationalId(workSpecId=0ee1a9ae-2601-4d22-834f-6a88c7da802d, generation=0) is already enqueued for processing
D/WM-Processor: Processor 609c4875-c61d-4acf-a81a-5c02b93c6bbe executed; reschedule = false
D/WM-SystemJobService: 609c4875-c61d-4acf-a81a-5c02b93c6bbe executed on JobScheduler
D/WM-WorkerWrapper: Starting work for org.tasks.receivers.ExternalRefreshWork
D/WM-Processor: Processor 51de9c53-fd22-4349-b017-973b3d9103bd executed; reschedule = false
D/WM-SystemJobService: 51de9c53-fd22-4349-b017-973b3d9103bd executed on JobScheduler
D/WM-Processor: Processor 0ee1a9ae-2601-4d22-834f-6a88c7da802d executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=0ee1a9ae-2601-4d22-834f-6a88c7da802d, generation=0)
D/WM-SystemJobService: 0ee1a9ae-2601-4d22-834f-6a88c7da802d executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 609c4875-c61d-4acf-a81a-5c02b93c6bbe
D/WM-SystemJobScheduler: Scheduling work ID 0ee1a9ae-2601-4d22-834f-6a88c7da802d (org.tasks.jobs.RemoteConfigWork), Job ID 2
D/WM-GreedyScheduler: Cancelling work ID 51de9c53-fd22-4349-b017-973b3d9103bd
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=83e81067-714f-40f4-87f9-1dd731dab566, class=org.tasks.receivers.ExternalRefreshWork, tags={ org.tasks.receivers.ExternalRefreshWork } ]
D/WM-Processor: Processor 83e81067-714f-40f4-87f9-1dd731dab566 executed; reschedule = false
D/WM-SystemJobService: 83e81067-714f-40f4-87f9-1dd731dab566 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 83e81067-714f-40f4-87f9-1dd731dab566
droid: widget org_tasks_widget_TasksWidget-small drawn 510x510 px, 5 place(s) to tap, in 43 ms
droid: widget org_tasks_widget_TasksWidget-medium drawn 1092x510 px, 5 place(s) to tap, in 17 ms
droid: widget org_tasks_widget_TasksWidget-large drawn 1092x1146 px, 5 place(s) to tap, in 29 ms
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget org_tasks_widget_TasksWidget-small drawn 510x510 px, 5 place(s) to tap, in 10 ms
droid: widget org_tasks_widget_TasksWidget-medium drawn 1092x510 px, 5 place(s) to tap, in 13 ms
droid: widget org_tasks_widget_TasksWidget-large drawn 1092x1146 px, 5 place(s) to tap, in 31 ms
D/WM-DelayedWorkTracker: Scheduling work 2f1b6ffd-413c-48f1-aa91-473091a0d1b7
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=2f1b6ffd-413c-48f1-aa91-473091a0d1b7, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=2f1b6ffd-413c-48f1-aa91-473091a0d1b7, generation=0)
D/WM-WorkerWrapper: Starting work for org.tasks.jobs.RefreshWork
D/WM-DelayedWorkTracker: Scheduling work 6744bbb6-42e7-4890-ad36-11e0760fd0f7
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=6744bbb6-42e7-4890-ad36-11e0760fd0f7, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=6744bbb6-42e7-4890-ad36-11e0760fd0f7, generation=0)
D/WM-Processor: Processor cancelling 2f1b6ffd-413c-48f1-aa91-473091a0d1b7
D/WM-Processor: WorkerWrapper interrupted for 2f1b6ffd-413c-48f1-aa91-473091a0d1b7 (org.tasks.jobs.RefreshWork), reason: 1
D/WM-GreedyScheduler: Cancelling work ID 2f1b6ffd-413c-48f1-aa91-473091a0d1b7
D/WM-SystemJobScheduler: Scheduling work ID f1914786-d196-4da6-880c-6dedb87cd1f8 (org.tasks.jobs.RefreshWork), Job ID 8
D/WM-WorkerWrapper: Starting work for org.tasks.jobs.NotificationWork
D/WM-SystemJobScheduler: Scheduling work ID 4d33c7ec-1988-4dec-8b26-6240eea60e81 (org.tasks.receivers.ExternalRefreshWork), Job ID 9
D/WM-GreedyScheduler: Starting work for 4d33c7ec-1988-4dec-8b26-6240eea60e81
I/WM-WorkerWrapper: Work [ id=2f1b6ffd-413c-48f1-aa91-473091a0d1b7, class=org.tasks.jobs.RefreshWork, tags={ org.tasks.jobs.RefreshWork } ] was cancelled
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

D/WM-WorkerWrapper: Status for 2f1b6ffd-413c-48f1-aa91-473091a0d1b7 is null ; not doing any work
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=4d33c7ec-1988-4dec-8b26-6240eea60e81, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=4d33c7ec-1988-4dec-8b26-6240eea60e81, generation=0)
D/WM-Processor: Processor 2f1b6ffd-413c-48f1-aa91-473091a0d1b7 executed; reschedule = false
D/WM-SystemJobService: 2f1b6ffd-413c-48f1-aa91-473091a0d1b7 executed on JobScheduler
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=6744bbb6-42e7-4890-ad36-11e0760fd0f7, class=org.tasks.jobs.NotificationWork, tags={ org.tasks.jobs.NotificationWork } ]
D/WM-Processor: Work WorkGenerationalId(workSpecId=4d33c7ec-1988-4dec-8b26-6240eea60e81, generation=0) is already enqueued for processing
D/WM-GreedyScheduler: Cancelling work ID 2f1b6ffd-413c-48f1-aa91-473091a0d1b7
D/WM-WorkerWrapper: Starting work for org.tasks.receivers.ExternalRefreshWork
D/WM-Processor: Processor 6744bbb6-42e7-4890-ad36-11e0760fd0f7 executed; reschedule = false
D/WM-SystemJobService: 6744bbb6-42e7-4890-ad36-11e0760fd0f7 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 6744bbb6-42e7-4890-ad36-11e0760fd0f7
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=4d33c7ec-1988-4dec-8b26-6240eea60e81, class=org.tasks.receivers.ExternalRefreshWork, tags={ org.tasks.receivers.ExternalRefreshWork } ]
D/WM-Processor: Processor 4d33c7ec-1988-4dec-8b26-6240eea60e81 executed; reschedule = false
D/WM-SystemJobService: 4d33c7ec-1988-4dec-8b26-6240eea60e81 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 4d33c7ec-1988-4dec-8b26-6240eea60e81
droid: widget org_tasks_widget_TasksWidget-small drawn 510x510 px, 5 place(s) to tap, in 11 ms
droid: widget org_tasks_widget_TasksWidget-medium drawn 1092x510 px, 5 place(s) to tap, in 15 ms
droid: widget org_tasks_widget_TasksWidget-large drawn 1092x1146 px, 5 place(s) to tap, in 26 ms
D/ProfileInstaller: Installing profile for org.tasks
```
