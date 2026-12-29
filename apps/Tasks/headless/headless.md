SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.content.ContentResolver.addStatusChangeListener()

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 8 views measured
- one-view relayout: 0.03 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.tasks density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID 7c038e53-17e0-4e26-97f1-f77039cff0a3 (org.tasks.receivers.ExternalRefreshWork), Job ID 0
D/WM-GreedyScheduler: Starting work for 7c038e53-17e0-4e26-97f1-f77039cff0a3
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=7c038e53-17e0-4e26-97f1-f77039cff0a3, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID ebfb9259-be82-46bf-8d12-35a6de11813f (org.tasks.scheduling.NotificationSchedulerWork), Job ID 1
D/WM-GreedyScheduler: Starting work for ebfb9259-be82-46bf-8d12-35a6de11813f
droid-missing: android.content.ContentResolver.addStatusChangeListener()
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=ebfb9259-be82-46bf-8d12-35a6de11813f, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID ff963a85-f93b-4833-9620-5ed094a806e0 (org.tasks.jobs.BackupWork), Job ID 2
D/WM-SystemJobScheduler: Scheduling work ID 540bda4e-d660-4be8-bead-a718118ceee2 (org.tasks.jobs.RemoteConfigWork), Job ID 3
D/WM-GreedyScheduler: Starting tracking for 540bda4e-d660-4be8-bead-a718118ceee2
D/WM-SystemJobScheduler: Scheduling work ID d60931aa-a118-47f8-b121-d04233068f41 (org.tasks.jobs.UpdatePurchaseWork), Job ID 4
D/WM-GreedyScheduler: Starting work for d60931aa-a118-47f8-b121-d04233068f41
D/WM-GreedyScheduler: Starting tracking for 540bda4e-d660-4be8-bead-a718118ceee2
D/WM-SystemJobScheduler: Scheduling work ID a26aa2b0-8b64-4e7c-8d18-c6bd4efdd723 (org.tasks.jobs.RefreshWork), Job ID 5
D/WM-GreedyScheduler: Starting tracking for 540bda4e-d660-4be8-bead-a718118ceee2
D/WM-SystemJobScheduler: Scheduling work ID bdd924a5-8bf1-4693-825f-4884b452902f (org.tasks.jobs.BlogFeedWork), Job ID 6
D/WM-GreedyScheduler: Starting tracking for 540bda4e-d660-4be8-bead-a718118ceee2
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=d60931aa-a118-47f8-b121-d04233068f41, generation=0)
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=7c038e53-17e0-4e26-97f1-f77039cff0a3, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=7c038e53-17e0-4e26-97f1-f77039cff0a3, generation=0) is already enqueued for processing
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=ebfb9259-be82-46bf-8d12-35a6de11813f, generation=0)
D/WM-WorkerWrapper: Starting work for org.tasks.receivers.ExternalRefreshWork
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=540bda4e-d660-4be8-bead-a718118ceee2, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=d60931aa-a118-47f8-b121-d04233068f41, generation=0)
D/WM-WorkerWrapper: Starting work for org.tasks.scheduling.NotificationSchedulerWork
D/WM-WorkerWrapper: Starting work for org.tasks.jobs.UpdatePurchaseWork
D/WM-Processor: Work WorkGenerationalId(workSpecId=ebfb9259-be82-46bf-8d12-35a6de11813f, generation=0) is already enqueued for processing
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=540bda4e-d660-4be8-bead-a718118ceee2, generation=0)
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/WM-Processor: Work WorkGenerationalId(workSpecId=d60931aa-a118-47f8-b121-d04233068f41, generation=0) is already enqueued for processing
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=d60931aa-a118-47f8-b121-d04233068f41, class=org.tasks.jobs.UpdatePurchaseWork, tags={ org.tasks.jobs.UpdatePurchaseWork } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=7c038e53-17e0-4e26-97f1-f77039cff0a3, class=org.tasks.receivers.ExternalRefreshWork, tags={ org.tasks.receivers.ExternalRefreshWork } ]
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=540bda4e-d660-4be8-bead-a718118ceee2, generation=0)
D/WM-WorkerWrapper: Starting work for org.tasks.jobs.RemoteConfigWork
D/WM-Processor: Processor d60931aa-a118-47f8-b121-d04233068f41 executed; reschedule = false
D/WM-SystemJobService: d60931aa-a118-47f8-b121-d04233068f41 executed on JobScheduler
D/WM-Processor: Processor 7c038e53-17e0-4e26-97f1-f77039cff0a3 executed; reschedule = false
D/WM-SystemJobService: 7c038e53-17e0-4e26-97f1-f77039cff0a3 executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID 464aac62-b0dc-4d6e-bf40-31fd9d3cf322 (org.tasks.jobs.NotificationWork), Job ID 7
D/WM-Processor: Work WorkGenerationalId(workSpecId=540bda4e-d660-4be8-bead-a718118ceee2, generation=0) is already enqueued for processing
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=ebfb9259-be82-46bf-8d12-35a6de11813f, class=org.tasks.scheduling.NotificationSchedulerWork, tags={ org.tasks.scheduling.NotificationSchedulerWork } ]
D/WM-GreedyScheduler: Cancelling work ID d60931aa-a118-47f8-b121-d04233068f41
D/WM-Processor: Processor ebfb9259-be82-46bf-8d12-35a6de11813f executed; reschedule = false
D/WM-SystemJobService: ebfb9259-be82-46bf-8d12-35a6de11813f executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 7c038e53-17e0-4e26-97f1-f77039cff0a3
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=540bda4e-d660-4be8-bead-a718118ceee2, class=org.tasks.jobs.RemoteConfigWork, tags={ org.tasks.jobs.RemoteConfigWork } ]
D/WM-GreedyScheduler: Cancelling work ID ebfb9259-be82-46bf-8d12-35a6de11813f
D/WM-Processor: Processor 540bda4e-d660-4be8-bead-a718118ceee2 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=540bda4e-d660-4be8-bead-a718118ceee2, generation=0)
D/WM-SystemJobService: 540bda4e-d660-4be8-bead-a718118ceee2 executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID 540bda4e-d660-4be8-bead-a718118ceee2 (org.tasks.jobs.RemoteConfigWork), Job ID 3
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
droid: widget org_tasks_widget_TasksWidget-small drawn 510x510 px, 5 place(s) to tap, in 37 ms
droid: widget org_tasks_widget_TasksWidget-medium drawn 1092x510 px, 5 place(s) to tap, in 19 ms
droid: widget org_tasks_widget_TasksWidget-large drawn 1092x1146 px, 5 place(s) to tap, in 36 ms
D/WM-SystemJobScheduler: Scheduling work ID 9a136acf-8340-4c22-a5b5-f12fd9ef2921 (org.tasks.receivers.ExternalRefreshWork), Job ID 8
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=9a136acf-8340-4c22-a5b5-f12fd9ef2921, generation=0)
D/WM-GreedyScheduler: Starting work for 9a136acf-8340-4c22-a5b5-f12fd9ef2921
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=9a136acf-8340-4c22-a5b5-f12fd9ef2921, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=9a136acf-8340-4c22-a5b5-f12fd9ef2921, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for org.tasks.receivers.ExternalRefreshWork
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=9a136acf-8340-4c22-a5b5-f12fd9ef2921, class=org.tasks.receivers.ExternalRefreshWork, tags={ org.tasks.receivers.ExternalRefreshWork } ]
D/WM-Processor: Processor 9a136acf-8340-4c22-a5b5-f12fd9ef2921 executed; reschedule = false
D/WM-SystemJobService: 9a136acf-8340-4c22-a5b5-f12fd9ef2921 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 9a136acf-8340-4c22-a5b5-f12fd9ef2921
droid: widget org_tasks_widget_TasksWidget-small drawn 510x510 px, 5 place(s) to tap, in 9 ms
droid: widget org_tasks_widget_TasksWidget-medium drawn 1092x510 px, 5 place(s) to tap, in 20 ms
droid: widget org_tasks_widget_TasksWidget-large drawn 1092x1146 px, 5 place(s) to tap, in 36 ms
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget org_tasks_widget_TasksWidget-small drawn 510x510 px, 5 place(s) to tap, in 12 ms
droid: widget org_tasks_widget_TasksWidget-medium drawn 1092x510 px, 5 place(s) to tap, in 19 ms
droid: widget org_tasks_widget_TasksWidget-large drawn 1092x1146 px, 5 place(s) to tap, in 36 ms
D/ProfileInstaller: Installing profile for org.tasks
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=a26aa2b0-8b64-4e7c-8d18-c6bd4efdd723, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=a26aa2b0-8b64-4e7c-8d18-c6bd4efdd723, generation=0)
D/WM-WorkerWrapper: Starting work for org.tasks.jobs.RefreshWork
D/WM-Processor: Processor cancelling a26aa2b0-8b64-4e7c-8d18-c6bd4efdd723
D/WM-Processor: WorkerWrapper interrupted for a26aa2b0-8b64-4e7c-8d18-c6bd4efdd723 (org.tasks.jobs.RefreshWork), reason: 1
D/WM-GreedyScheduler: Cancelling work ID a26aa2b0-8b64-4e7c-8d18-c6bd4efdd723
D/WM-SystemJobScheduler: Scheduling work ID 9d3f0ee0-f475-4299-9bdf-8d57064420b1 (org.tasks.jobs.RefreshWork), Job ID 9
D/WM-GreedyScheduler: Starting work for 464aac62-b0dc-4d6e-bf40-31fd9d3cf322
D/WM-SystemJobScheduler: Scheduling work ID 5d627e7a-51eb-486d-b5da-a7a0c1dcfa9e (org.tasks.receivers.ExternalRefreshWork), Job ID 10
D/WM-GreedyScheduler: Starting work for 5d627e7a-51eb-486d-b5da-a7a0c1dcfa9e
I/WM-WorkerWrapper: Work [ id=a26aa2b0-8b64-4e7c-8d18-c6bd4efdd723, class=org.tasks.jobs.RefreshWork, tags={ org.tasks.jobs.RefreshWork } ] was cancelled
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

D/WM-WorkerWrapper: Status for a26aa2b0-8b64-4e7c-8d18-c6bd4efdd723 is null ; not doing any work
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=5d627e7a-51eb-486d-b5da-a7a0c1dcfa9e, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=464aac62-b0dc-4d6e-bf40-31fd9d3cf322, generation=0)
D/WM-Processor: Processor a26aa2b0-8b64-4e7c-8d18-c6bd4efdd723 executed; reschedule = false
D/WM-SystemJobService: a26aa2b0-8b64-4e7c-8d18-c6bd4efdd723 executed on JobScheduler
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=5d627e7a-51eb-486d-b5da-a7a0c1dcfa9e, generation=0)
D/WM-WorkerWrapper: Starting work for org.tasks.jobs.NotificationWork
D/WM-Processor: Work WorkGenerationalId(workSpecId=5d627e7a-51eb-486d-b5da-a7a0c1dcfa9e, generation=0) is already enqueued for processing
D/WM-GreedyScheduler: Cancelling work ID a26aa2b0-8b64-4e7c-8d18-c6bd4efdd723
D/WM-WorkerWrapper: Starting work for org.tasks.receivers.ExternalRefreshWork
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=5d627e7a-51eb-486d-b5da-a7a0c1dcfa9e, class=org.tasks.receivers.ExternalRefreshWork, tags={ org.tasks.receivers.ExternalRefreshWork } ]
D/WM-Processor: Processor 5d627e7a-51eb-486d-b5da-a7a0c1dcfa9e executed; reschedule = false
D/WM-SystemJobService: 5d627e7a-51eb-486d-b5da-a7a0c1dcfa9e executed on JobScheduler
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=464aac62-b0dc-4d6e-bf40-31fd9d3cf322, class=org.tasks.jobs.NotificationWork, tags={ org.tasks.jobs.NotificationWork } ]
D/WM-GreedyScheduler: Cancelling work ID 5d627e7a-51eb-486d-b5da-a7a0c1dcfa9e
D/WM-Processor: Processor 464aac62-b0dc-4d6e-bf40-31fd9d3cf322 executed; reschedule = false
D/WM-SystemJobScheduler: Cancelling work ID 464aac62-b0dc-4d6e-bf40-31fd9d3cf322, Job ID 7
D/WM-GreedyScheduler: Cancelling work ID 464aac62-b0dc-4d6e-bf40-31fd9d3cf322
droid: widget org_tasks_widget_TasksWidget-small drawn 510x510 px, 5 place(s) to tap, in 9 ms
droid: widget org_tasks_widget_TasksWidget-medium drawn 1092x510 px, 5 place(s) to tap, in 16 ms
droid: widget org_tasks_widget_TasksWidget-large drawn 1092x1146 px, 5 place(s) to tap, in 36 ms
```
