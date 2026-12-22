SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 6 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'It looks like you don't have a' -> nothing changed
- tap 'yet.' -> nothing changed
- tap 'Click the + to create or subsc' -> nothing changed
- tap 'Afterwards you receive notific' -> nothing changed
- tap 'Detailed instructions availabl' -> nothing changed
- tap 'in the docs.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 20 views measured
- one-view relayout: 0.12 ms, 11 views measured

## Speed on the bench (taps)
- tap response: median 13.3 ms, worst 14.5 ms over 6 taps
- frame rate after taps: 60.0 fps (0 of 540 frames dropped)

## Notes (system actions)
- open http://ntfy.sh

## Log (last 200 lines)
```
droid: start io.heckel.ntfy density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/NtfyRepository: Created io.heckel.ntfy.db.Repository@651aed93
D/NtfyApplication: Skipping initial onAvailable for pre-existing default network (100)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
I/FloatingActionButton: Setting a custom background is not supported.
D/NtfyMainActivity: Create io.heckel.ntfy.ui.MainActivity@5adb0db3
D/NtfyMainActivity: Poll worker version DOES NOT MATCH: choosing REPLACE as existing work policy
D/NtfyMainActivity: Poll worker: Scheduling period work every 60 minutes
D/NtfyMainActivity: ServiceStartWorker version DOES NOT MATCH: choosing REPLACE as existing work policy
D/NtfyMainActivity: ServiceStartWorker: Scheduling period work every 180 minutes
D/NtfyMainActivity: Delete worker version DOES NOT MATCH: choosing REPLACE as existing work policy
D/NtfyMainActivity: Delete worker: Scheduling period work every 480 minutes
D/NtfyMainActivity: Battery: ignoring optimizations = true (we want this to be true); instant subscriptions = false; remind time reached = true; banner = false
D/NtfyMainActivity: wsReconnectRemindTimeReached: true, usingWebSockets: false, canScheduleExactAlarms: true
D/WM-SystemJobScheduler: Scheduling work ID 66871ba0-f218-4520-bc9b-3dbc3a6f6bb1Job ID 0
D/WM-GreedyScheduler: Starting tracking for 66871ba0-f218-4520-bc9b-3dbc3a6f6bb1
D/NtfyMainActivity: Checking global and subscription-specific 'muted until' timestamp
D/WM-SystemJobScheduler: Scheduling work ID c06dfcbc-b8dc-4820-ba18-4d1d39fc5ab9Job ID 1
D/WM-GreedyScheduler: Starting work for c06dfcbc-b8dc-4820-ba18-4d1d39fc5ab9
D/WM-GreedyScheduler: Starting tracking for 66871ba0-f218-4520-bc9b-3dbc3a6f6bb1
D/WM-SystemJobScheduler: Scheduling work ID b7d61ae0-2f1a-4756-a2bd-2f32d4fd71aeJob ID 2
D/WM-GreedyScheduler: Starting work for b7d61ae0-2f1a-4756-a2bd-2f32d4fd71ae
D/WM-GreedyScheduler: Starting tracking for 66871ba0-f218-4520-bc9b-3dbc3a6f6bb1
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=c06dfcbc-b8dc-4820-ba18-4d1d39fc5ab9, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=b7d61ae0-2f1a-4756-a2bd-2f32d4fd71ae, generation=0)
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=66871ba0-f218-4520-bc9b-3dbc3a6f6bb1, generation=0)
D/NtfyMainActivity: Battery: ignoring optimizations = true (we want this to be true); instant subscriptions = false; remind time reached = true; banner = false
D/NtfyMainActivity: wsReconnectRemindTimeReached: true, usingWebSockets: false, canScheduleExactAlarms: true
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=c06dfcbc-b8dc-4820-ba18-4d1d39fc5ab9, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=b7d61ae0-2f1a-4756-a2bd-2f32d4fd71ae, generation=0)
D/WM-WorkerWrapper: Starting work for io.heckel.ntfy.service.SubscriberServiceManager$ServiceStartWorker
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=66871ba0-f218-4520-bc9b-3dbc3a6f6bb1, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=c06dfcbc-b8dc-4820-ba18-4d1d39fc5ab9, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for io.heckel.ntfy.work.DeleteWorker
D/NtfySubscriberMgr: ServiceStartWorker: Stopping service (work ID: c06dfcbc-b8dc-4820-ba18-4d1d39fc5ab9)
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/NtfyDeleteWorker: Deleting icons for deleted notifications
D/WM-Processor: Work WorkGenerationalId(workSpecId=b7d61ae0-2f1a-4756-a2bd-2f32d4fd71ae, generation=0) is already enqueued for processing
D/NtfyDeleteWorker: Deleting attachments for deleted notifications
D/NtfySubscriberMgr: Enqueuing work to refresh subscriber service
D/NtfyDeleteWorker: Deleting expired notifications
D/WM-SystemJobScheduler: Scheduling work ID c8246e42-9782-42cd-b1fa-a0e444fbcfb8Job ID 3
D/WM-WorkerWrapper: Starting work for io.heckel.ntfy.work.PollWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=c8246e42-9782-42cd-b1fa-a0e444fbcfb8, generation=0)
D/WM-GreedyScheduler: Starting work for c8246e42-9782-42cd-b1fa-a0e444fbcfb8
D/NtfyPollWorker: Polling for new notifications
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=c06dfcbc-b8dc-4820-ba18-4d1d39fc5ab9, tags={ io.heckel.ntfy.service.SubscriberServiceManager$ServiceStartWorker,NtfySubscriberService,NtfyAutoRestartWorkerPeriodic } ]
D/NtfyPollWorker: Finished polling for new notifications
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=66871ba0-f218-4520-bc9b-3dbc3a6f6bb1, generation=0)
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=b7d61ae0-2f1a-4756-a2bd-2f32d4fd71ae, tags={ io.heckel.ntfy.work.DeleteWorker,NtfyDeleteWorker,NtfyDeleteWorkerPeriodic } ]
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=c8246e42-9782-42cd-b1fa-a0e444fbcfb8, generation=0)
D/WM-Processor: Processor c06dfcbc-b8dc-4820-ba18-4d1d39fc5ab9 executed; reschedule = false
D/WM-SystemJobService: c06dfcbc-b8dc-4820-ba18-4d1d39fc5ab9 executed on JobScheduler
D/WM-Processor: Processor b7d61ae0-2f1a-4756-a2bd-2f32d4fd71ae executed; reschedule = false
D/WM-SystemJobService: b7d61ae0-2f1a-4756-a2bd-2f32d4fd71ae executed on JobScheduler
D/WM-Processor: Work WorkGenerationalId(workSpecId=c8246e42-9782-42cd-b1fa-a0e444fbcfb8, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=66871ba0-f218-4520-bc9b-3dbc3a6f6bb1, generation=0) is already enqueued for processing
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=66871ba0-f218-4520-bc9b-3dbc3a6f6bb1, tags={ io.heckel.ntfy.work.PollWorker,NtfyPollWorker,NtfyPollWorkerPeriodic } ]
D/WM-GreedyScheduler: Cancelling work ID c06dfcbc-b8dc-4820-ba18-4d1d39fc5ab9
D/WM-WorkerWrapper: Starting work for io.heckel.ntfy.service.SubscriberServiceManager$ServiceStartWorker
D/WM-Processor: Processor 66871ba0-f218-4520-bc9b-3dbc3a6f6bb1 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=66871ba0-f218-4520-bc9b-3dbc3a6f6bb1, generation=0)
D/WM-SystemJobService: 66871ba0-f218-4520-bc9b-3dbc3a6f6bb1 executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID c06dfcbc-b8dc-4820-ba18-4d1d39fc5ab9Job ID 1
D/NtfySubscriberMgr: ServiceStartWorker: Stopping service (work ID: c8246e42-9782-42cd-b1fa-a0e444fbcfb8)
D/WM-SystemJobScheduler: Scheduling work ID b7d61ae0-2f1a-4756-a2bd-2f32d4fd71aeJob ID 2
D/WM-SystemJobScheduler: Scheduling work ID 66871ba0-f218-4520-bc9b-3dbc3a6f6bb1Job ID 0
D/WM-GreedyScheduler: Cancelling work ID b7d61ae0-2f1a-4756-a2bd-2f32d4fd71ae
D/WM-GreedyScheduler: Cancelling work ID 66871ba0-f218-4520-bc9b-3dbc3a6f6bb1
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=c8246e42-9782-42cd-b1fa-a0e444fbcfb8, tags={ io.heckel.ntfy.service.SubscriberServiceManager$ServiceStartWorker } ]
D/WM-Processor: Processor c8246e42-9782-42cd-b1fa-a0e444fbcfb8 executed; reschedule = false
D/WM-SystemJobService: c8246e42-9782-42cd-b1fa-a0e444fbcfb8 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID c8246e42-9782-42cd-b1fa-a0e444fbcfb8
D/ProfileInstaller: Installing profile for io.heckel.ntfy
headless: open http://ntfy.sh
```
