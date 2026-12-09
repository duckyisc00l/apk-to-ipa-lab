SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.5 ms, 20 views measured
- one-view relayout: 0.19 ms, 11 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.heckel.ntfy density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/NtfyRepository: Created io.heckel.ntfy.db.Repository@7a8c8dcf
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
I/FloatingActionButton: Setting a custom background is not supported.
D/NtfyMainActivity: Create io.heckel.ntfy.ui.MainActivity@645aa696
D/NtfyMainActivity: Poll worker version DOES NOT MATCH: choosing REPLACE as existing work policy
D/NtfyMainActivity: Poll worker: Scheduling period work every 60 minutes
D/NtfyMainActivity: ServiceStartWorker version DOES NOT MATCH: choosing REPLACE as existing work policy
D/NtfyMainActivity: ServiceStartWorker: Scheduling period work every 180 minutes
D/NtfyMainActivity: Delete worker version DOES NOT MATCH: choosing REPLACE as existing work policy
D/NtfyMainActivity: Delete worker: Scheduling period work every 480 minutes
D/NtfyMainActivity: Battery: ignoring optimizations = true (we want this to be true); instant subscriptions = false; remind time reached = true; banner = false
D/NtfyMainActivity: wsReconnectRemindTimeReached: true, usingWebSockets: false, canScheduleExactAlarms: true
D/NtfyMainActivity: Checking global and subscription-specific 'muted until' timestamp
D/WM-SystemJobScheduler: Scheduling work ID 5c8a71a7-4614-4508-a13b-4ba92f9a2a97Job ID 0
D/WM-GreedyScheduler: Starting tracking for 5c8a71a7-4614-4508-a13b-4ba92f9a2a97
D/WM-SystemJobScheduler: Scheduling work ID a1ac2e05-637c-433b-84d8-9a01d598ed59Job ID 1
D/WM-GreedyScheduler: Starting work for a1ac2e05-637c-433b-84d8-9a01d598ed59
D/WM-GreedyScheduler: Starting tracking for 5c8a71a7-4614-4508-a13b-4ba92f9a2a97
D/NtfyApplication: Skipping initial onAvailable for pre-existing default network (100)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=5c8a71a7-4614-4508-a13b-4ba92f9a2a97, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=a1ac2e05-637c-433b-84d8-9a01d598ed59, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID bede76fb-387f-4b5f-b8cc-3f4c52417d6cJob ID 2
D/WM-GreedyScheduler: Starting work for bede76fb-387f-4b5f-b8cc-3f4c52417d6c
D/WM-GreedyScheduler: Starting tracking for 5c8a71a7-4614-4508-a13b-4ba92f9a2a97
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=a1ac2e05-637c-433b-84d8-9a01d598ed59, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=5c8a71a7-4614-4508-a13b-4ba92f9a2a97, generation=0)
D/NtfyMainActivity: Battery: ignoring optimizations = true (we want this to be true); instant subscriptions = false; remind time reached = true; banner = false
D/NtfyMainActivity: wsReconnectRemindTimeReached: true, usingWebSockets: false, canScheduleExactAlarms: true
D/WM-Processor: Work WorkGenerationalId(workSpecId=a1ac2e05-637c-433b-84d8-9a01d598ed59, generation=0) is already enqueued for processing
D/NtfySubscriberMgr: Enqueuing work to refresh subscriber service
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=bede76fb-387f-4b5f-b8cc-3f4c52417d6c, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=bede76fb-387f-4b5f-b8cc-3f4c52417d6c, generation=0)
D/WM-WorkerWrapper: Starting work for io.heckel.ntfy.service.SubscriberServiceManager$ServiceStartWorker
D/WM-WorkerWrapper: Starting work for io.heckel.ntfy.work.PollWorker
D/NtfyPollWorker: Polling for new notifications
D/WM-WorkerWrapper: Starting work for io.heckel.ntfy.work.DeleteWorker
D/NtfyDeleteWorker: Deleting icons for deleted notifications
D/NtfyDeleteWorker: Deleting attachments for deleted notifications
D/NtfyDeleteWorker: Deleting expired notifications
D/NtfySubscriberMgr: ServiceStartWorker: Stopping service (work ID: a1ac2e05-637c-433b-84d8-9a01d598ed59)
D/NtfyPollWorker: Finished polling for new notifications
D/WM-SystemJobScheduler: Scheduling work ID a3a8a064-c2e7-4350-afa2-57a62ab51a04Job ID 3
D/WM-GreedyScheduler: Starting work for a3a8a064-c2e7-4350-afa2-57a62ab51a04
D/WM-Processor: Work WorkGenerationalId(workSpecId=bede76fb-387f-4b5f-b8cc-3f4c52417d6c, generation=0) is already enqueued for processing
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=a3a8a064-c2e7-4350-afa2-57a62ab51a04, generation=0)
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=a1ac2e05-637c-433b-84d8-9a01d598ed59, tags={ io.heckel.ntfy.service.SubscriberServiceManager$ServiceStartWorker,NtfySubscriberService,NtfyAutoRestartWorkerPeriodic } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=bede76fb-387f-4b5f-b8cc-3f4c52417d6c, tags={ io.heckel.ntfy.work.DeleteWorker,NtfyDeleteWorker,NtfyDeleteWorkerPeriodic } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=5c8a71a7-4614-4508-a13b-4ba92f9a2a97, tags={ io.heckel.ntfy.work.PollWorker,NtfyPollWorker,NtfyPollWorkerPeriodic } ]
D/WM-Processor: Processor a1ac2e05-637c-433b-84d8-9a01d598ed59 executed; reschedule = false
D/WM-SystemJobService: a1ac2e05-637c-433b-84d8-9a01d598ed59 executed on JobScheduler
D/WM-Processor: Processor bede76fb-387f-4b5f-b8cc-3f4c52417d6c executed; reschedule = false
D/WM-SystemJobService: bede76fb-387f-4b5f-b8cc-3f4c52417d6c executed on JobScheduler
D/WM-Processor: Processor 5c8a71a7-4614-4508-a13b-4ba92f9a2a97 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=5c8a71a7-4614-4508-a13b-4ba92f9a2a97, generation=0)
D/WM-SystemJobService: 5c8a71a7-4614-4508-a13b-4ba92f9a2a97 executed on JobScheduler
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=a3a8a064-c2e7-4350-afa2-57a62ab51a04, generation=0)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-Processor: Work WorkGenerationalId(workSpecId=a3a8a064-c2e7-4350-afa2-57a62ab51a04, generation=0) is already enqueued for processing
D/WM-GreedyScheduler: Cancelling work ID a1ac2e05-637c-433b-84d8-9a01d598ed59
D/WM-SystemJobScheduler: Scheduling work ID a1ac2e05-637c-433b-84d8-9a01d598ed59Job ID 1
D/WM-SystemJobScheduler: Scheduling work ID bede76fb-387f-4b5f-b8cc-3f4c52417d6cJob ID 2
D/WM-SystemJobScheduler: Scheduling work ID 5c8a71a7-4614-4508-a13b-4ba92f9a2a97Job ID 0
D/WM-GreedyScheduler: Cancelling work ID bede76fb-387f-4b5f-b8cc-3f4c52417d6c
D/WM-GreedyScheduler: Cancelling work ID 5c8a71a7-4614-4508-a13b-4ba92f9a2a97
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
D/WM-WorkerWrapper: Starting work for io.heckel.ntfy.service.SubscriberServiceManager$ServiceStartWorker
D/NtfySubscriberMgr: ServiceStartWorker: Stopping service (work ID: a3a8a064-c2e7-4350-afa2-57a62ab51a04)
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=a3a8a064-c2e7-4350-afa2-57a62ab51a04, tags={ io.heckel.ntfy.service.SubscriberServiceManager$ServiceStartWorker } ]
D/WM-Processor: Processor a3a8a064-c2e7-4350-afa2-57a62ab51a04 executed; reschedule = false
D/WM-SystemJobService: a3a8a064-c2e7-4350-afa2-57a62ab51a04 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID a3a8a064-c2e7-4350-afa2-57a62ab51a04
D/ProfileInstaller: Installing profile for io.heckel.ntfy
```
