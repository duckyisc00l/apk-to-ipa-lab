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
D/NtfyRepository: Created io.heckel.ntfy.db.Repository@2e32ccc5
D/NtfyApplication: Skipping initial onAvailable for pre-existing default network (100)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
I/FloatingActionButton: Setting a custom background is not supported.
D/NtfyMainActivity: Create io.heckel.ntfy.ui.MainActivity@22d7b4f8
D/NtfyMainActivity: Poll worker version DOES NOT MATCH: choosing REPLACE as existing work policy
D/NtfyMainActivity: Poll worker: Scheduling period work every 60 minutes
D/NtfyMainActivity: ServiceStartWorker version DOES NOT MATCH: choosing REPLACE as existing work policy
D/NtfyMainActivity: ServiceStartWorker: Scheduling period work every 180 minutes
D/NtfyMainActivity: Delete worker version DOES NOT MATCH: choosing REPLACE as existing work policy
D/NtfyMainActivity: Delete worker: Scheduling period work every 480 minutes
D/NtfyMainActivity: Battery: ignoring optimizations = true (we want this to be true); instant subscriptions = false; remind time reached = true; banner = false
D/NtfyMainActivity: wsReconnectRemindTimeReached: true, usingWebSockets: false, canScheduleExactAlarms: true
D/NtfyMainActivity: Checking global and subscription-specific 'muted until' timestamp
D/WM-SystemJobScheduler: Scheduling work ID 474457f9-a4ae-41be-910b-b4700e73976eJob ID 0
D/WM-GreedyScheduler: Starting tracking for 474457f9-a4ae-41be-910b-b4700e73976e
D/WM-SystemJobScheduler: Scheduling work ID 9f90e6b6-3cfc-47d4-872e-4d8aec089a56Job ID 1
D/WM-GreedyScheduler: Starting work for 9f90e6b6-3cfc-47d4-872e-4d8aec089a56
D/WM-GreedyScheduler: Starting tracking for 474457f9-a4ae-41be-910b-b4700e73976e
D/WM-SystemJobScheduler: Scheduling work ID 02e291e9-32ca-4b15-ad09-7d4462a83d5cJob ID 2
D/WM-GreedyScheduler: Starting work for 02e291e9-32ca-4b15-ad09-7d4462a83d5c
D/WM-GreedyScheduler: Starting tracking for 474457f9-a4ae-41be-910b-b4700e73976e
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=9f90e6b6-3cfc-47d4-872e-4d8aec089a56, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=02e291e9-32ca-4b15-ad09-7d4462a83d5c, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=474457f9-a4ae-41be-910b-b4700e73976e, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=9f90e6b6-3cfc-47d4-872e-4d8aec089a56, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=02e291e9-32ca-4b15-ad09-7d4462a83d5c, generation=0)
D/WM-WorkerWrapper: Starting work for io.heckel.ntfy.service.SubscriberServiceManager$ServiceStartWorker
D/WM-WorkerWrapper: Starting work for io.heckel.ntfy.work.DeleteWorker
D/NtfySubscriberMgr: Enqueuing work to refresh subscriber service
D/NtfyDeleteWorker: Deleting icons for deleted notifications
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/NtfyDeleteWorker: Deleting attachments for deleted notifications
D/NtfySubscriberMgr: ServiceStartWorker: Stopping service (work ID: 9f90e6b6-3cfc-47d4-872e-4d8aec089a56)
D/NtfyDeleteWorker: Deleting expired notifications
D/NtfyMainActivity: Battery: ignoring optimizations = true (we want this to be true); instant subscriptions = false; remind time reached = true; banner = false
D/NtfyMainActivity: wsReconnectRemindTimeReached: true, usingWebSockets: false, canScheduleExactAlarms: true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=474457f9-a4ae-41be-910b-b4700e73976e, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=9f90e6b6-3cfc-47d4-872e-4d8aec089a56, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=02e291e9-32ca-4b15-ad09-7d4462a83d5c, generation=0) is already enqueued for processing
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-SystemJobScheduler: Scheduling work ID d18588e9-3796-43c8-904f-35ad925011f8Job ID 3
D/WM-GreedyScheduler: Starting work for d18588e9-3796-43c8-904f-35ad925011f8
D/WM-GreedyScheduler: Starting tracking for 474457f9-a4ae-41be-910b-b4700e73976e
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=02e291e9-32ca-4b15-ad09-7d4462a83d5c, tags={ io.heckel.ntfy.work.DeleteWorker,NtfyDeleteWorker,NtfyDeleteWorkerPeriodic } ]
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=d18588e9-3796-43c8-904f-35ad925011f8, generation=0)
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=9f90e6b6-3cfc-47d4-872e-4d8aec089a56, tags={ io.heckel.ntfy.service.SubscriberServiceManager$ServiceStartWorker,NtfySubscriberService,NtfyAutoRestartWorkerPeriodic } ]
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=d18588e9-3796-43c8-904f-35ad925011f8, generation=0)
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=474457f9-a4ae-41be-910b-b4700e73976e, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=d18588e9-3796-43c8-904f-35ad925011f8, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=474457f9-a4ae-41be-910b-b4700e73976e, generation=0) is already enqueued for processing
D/WM-Processor: Processor 02e291e9-32ca-4b15-ad09-7d4462a83d5c executed; reschedule = false
D/WM-GreedyScheduler: Cancelling work ID 02e291e9-32ca-4b15-ad09-7d4462a83d5c
D/WM-SystemJobService: 02e291e9-32ca-4b15-ad09-7d4462a83d5c executed on JobScheduler
D/WM-WorkerWrapper: Starting work for io.heckel.ntfy.work.PollWorker
D/WM-Processor: Processor 9f90e6b6-3cfc-47d4-872e-4d8aec089a56 executed; reschedule = false
D/WM-SystemJobService: 9f90e6b6-3cfc-47d4-872e-4d8aec089a56 executed on JobScheduler
D/WM-WorkerWrapper: Starting work for io.heckel.ntfy.service.SubscriberServiceManager$ServiceStartWorker
D/NtfyPollWorker: Polling for new notifications
D/NtfySubscriberMgr: ServiceStartWorker: Stopping service (work ID: d18588e9-3796-43c8-904f-35ad925011f8)
D/NtfyPollWorker: Finished polling for new notifications
D/WM-SystemJobScheduler: Scheduling work ID 02e291e9-32ca-4b15-ad09-7d4462a83d5cJob ID 2
D/WM-SystemJobScheduler: Scheduling work ID 9f90e6b6-3cfc-47d4-872e-4d8aec089a56Job ID 1
D/WM-GreedyScheduler: Cancelling work ID 9f90e6b6-3cfc-47d4-872e-4d8aec089a56
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=d18588e9-3796-43c8-904f-35ad925011f8, tags={ io.heckel.ntfy.service.SubscriberServiceManager$ServiceStartWorker } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=474457f9-a4ae-41be-910b-b4700e73976e, tags={ io.heckel.ntfy.work.PollWorker,NtfyPollWorker,NtfyPollWorkerPeriodic } ]
D/WM-Processor: Processor d18588e9-3796-43c8-904f-35ad925011f8 executed; reschedule = false
D/WM-SystemJobService: d18588e9-3796-43c8-904f-35ad925011f8 executed on JobScheduler
D/WM-Processor: Processor 474457f9-a4ae-41be-910b-b4700e73976e executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=474457f9-a4ae-41be-910b-b4700e73976e, generation=0)
D/WM-GreedyScheduler: Cancelling work ID d18588e9-3796-43c8-904f-35ad925011f8
D/WM-SystemJobService: 474457f9-a4ae-41be-910b-b4700e73976e executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID 474457f9-a4ae-41be-910b-b4700e73976eJob ID 0
D/WM-GreedyScheduler: Cancelling work ID 474457f9-a4ae-41be-910b-b4700e73976e
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
D/ProfileInstaller: Installing profile for io.heckel.ntfy
headless: open http://ntfy.sh
```
