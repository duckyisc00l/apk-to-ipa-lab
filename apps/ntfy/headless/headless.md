SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 6 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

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
- full relayout: 0.4 ms, 20 views measured
- one-view relayout: 0.13 ms, 11 views measured

## Speed on the bench (taps)
- tap response: median 0.2 ms, worst 1.3 ms over 6 taps
- frame rate after taps: 60.0 fps (0 of 540 frames dropped)

## Notes (system actions)
- open http://ntfy.sh

## Log (last 200 lines)
```
droid: start io.heckel.ntfy density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/NtfyRepository: Created io.heckel.ntfy.db.Repository@5c669da8
D/NtfyApplication: Skipping initial onAvailable for pre-existing default network (100)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
D/NtfyMainActivity: Create io.heckel.ntfy.ui.MainActivity@17a1e4ca
D/NtfyMainActivity: Poll worker version DOES NOT MATCH: choosing REPLACE as existing work policy
D/NtfyMainActivity: Poll worker: Scheduling period work every 60 minutes
D/NtfyMainActivity: ServiceStartWorker version DOES NOT MATCH: choosing REPLACE as existing work policy
D/NtfyMainActivity: ServiceStartWorker: Scheduling period work every 180 minutes
D/NtfyMainActivity: Delete worker version DOES NOT MATCH: choosing REPLACE as existing work policy
D/NtfyMainActivity: Delete worker: Scheduling period work every 480 minutes
D/NtfyMainActivity: Battery: ignoring optimizations = true (we want this to be true); instant subscriptions = false; remind time reached = true; banner = false
D/NtfyMainActivity: wsReconnectRemindTimeReached: true, usingWebSockets: false, canScheduleExactAlarms: true
D/NtfyMainActivity: Checking global and subscription-specific 'muted until' timestamp
D/WM-SystemJobScheduler: Scheduling work ID d9038835-19c8-4ef8-b46d-3fdb3f11e4fd (io.heckel.ntfy.work.PollWorker), Job ID 0
D/WM-GreedyScheduler: Starting tracking for d9038835-19c8-4ef8-b46d-3fdb3f11e4fd
D/WM-SystemJobScheduler: Scheduling work ID 7fb00bf1-f7ba-4e79-b139-6f027aa49edc (io.heckel.ntfy.service.SubscriberServiceManager$ServiceStartWorker), Job ID 1
D/WM-GreedyScheduler: Starting work for 7fb00bf1-f7ba-4e79-b139-6f027aa49edc
D/WM-GreedyScheduler: Starting tracking for d9038835-19c8-4ef8-b46d-3fdb3f11e4fd
D/WM-SystemJobScheduler: Scheduling work ID db5d7f72-6a71-4d32-b0ce-9d5b694200d3 (io.heckel.ntfy.work.DeleteWorker), Job ID 2
D/WM-GreedyScheduler: Starting work for db5d7f72-6a71-4d32-b0ce-9d5b694200d3
D/WM-GreedyScheduler: Starting tracking for d9038835-19c8-4ef8-b46d-3fdb3f11e4fd
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=d9038835-19c8-4ef8-b46d-3fdb3f11e4fd, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=7fb00bf1-f7ba-4e79-b139-6f027aa49edc, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=db5d7f72-6a71-4d32-b0ce-9d5b694200d3, generation=0)
D/NtfySubscriberMgr: Enqueuing work to refresh subscriber service
D/NtfyMainActivity: Battery: ignoring optimizations = true (we want this to be true); instant subscriptions = false; remind time reached = true; banner = false
D/NtfyMainActivity: wsReconnectRemindTimeReached: true, usingWebSockets: false, canScheduleExactAlarms: true
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=7fb00bf1-f7ba-4e79-b139-6f027aa49edc, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=db5d7f72-6a71-4d32-b0ce-9d5b694200d3, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=d9038835-19c8-4ef8-b46d-3fdb3f11e4fd, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=7fb00bf1-f7ba-4e79-b139-6f027aa49edc, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=db5d7f72-6a71-4d32-b0ce-9d5b694200d3, generation=0) is already enqueued for processing
D/WM-SystemJobScheduler: Scheduling work ID bff44011-5eb7-4004-a832-35fe9694ba72 (io.heckel.ntfy.service.SubscriberServiceManager$ServiceStartWorker), Job ID 3
D/WM-GreedyScheduler: Starting work for bff44011-5eb7-4004-a832-35fe9694ba72
D/WM-GreedyScheduler: Starting tracking for d9038835-19c8-4ef8-b46d-3fdb3f11e4fd
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=bff44011-5eb7-4004-a832-35fe9694ba72, generation=0)
D/WM-WorkerWrapper: Starting work for io.heckel.ntfy.service.SubscriberServiceManager$ServiceStartWorker
D/WM-WorkerWrapper: Starting work for io.heckel.ntfy.work.DeleteWorker
D/NtfyDeleteWorker: Deleting icons for deleted notifications
D/NtfyDeleteWorker: Deleting attachments for deleted notifications
D/NtfySubscriberMgr: ServiceStartWorker: Stopping service (work ID: 7fb00bf1-f7ba-4e79-b139-6f027aa49edc)
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/NtfyDeleteWorker: Deleting expired notifications
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/WM-WorkerWrapper: Starting work for io.heckel.ntfy.work.PollWorker
D/NtfyPollWorker: Polling for new notifications
D/NtfyPollWorker: Finished polling for new notifications
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=bff44011-5eb7-4004-a832-35fe9694ba72, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=bff44011-5eb7-4004-a832-35fe9694ba72, generation=0) is already enqueued for processing
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=7fb00bf1-f7ba-4e79-b139-6f027aa49edc, class=io.heckel.ntfy.service.SubscriberServiceManager$ServiceStartWorker, tags={ io.heckel.ntfy.service.SubscriberServiceManager$ServiceStartWorker,NtfySubscriberService,NtfyAutoRestartWorkerPeriodic } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=db5d7f72-6a71-4d32-b0ce-9d5b694200d3, class=io.heckel.ntfy.work.DeleteWorker, tags={ io.heckel.ntfy.work.DeleteWorker,NtfyDeleteWorker,NtfyDeleteWorkerPeriodic } ]
D/WM-Processor: Processor 7fb00bf1-f7ba-4e79-b139-6f027aa49edc executed; reschedule = false
D/WM-SystemJobService: 7fb00bf1-f7ba-4e79-b139-6f027aa49edc executed on JobScheduler
D/WM-Processor: Processor db5d7f72-6a71-4d32-b0ce-9d5b694200d3 executed; reschedule = false
D/WM-SystemJobService: db5d7f72-6a71-4d32-b0ce-9d5b694200d3 executed on JobScheduler
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=d9038835-19c8-4ef8-b46d-3fdb3f11e4fd, class=io.heckel.ntfy.work.PollWorker, tags={ io.heckel.ntfy.work.PollWorker,NtfyPollWorker,NtfyPollWorkerPeriodic } ]
D/WM-Processor: Processor d9038835-19c8-4ef8-b46d-3fdb3f11e4fd executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=d9038835-19c8-4ef8-b46d-3fdb3f11e4fd, generation=0)
D/WM-SystemJobService: d9038835-19c8-4ef8-b46d-3fdb3f11e4fd executed on JobScheduler
D/WM-WorkerWrapper: Starting work for io.heckel.ntfy.service.SubscriberServiceManager$ServiceStartWorker
D/WM-GreedyScheduler: Cancelling work ID 7fb00bf1-f7ba-4e79-b139-6f027aa49edc
D/NtfySubscriberMgr: ServiceStartWorker: Stopping service (work ID: bff44011-5eb7-4004-a832-35fe9694ba72)
D/WM-SystemJobScheduler: Scheduling work ID 7fb00bf1-f7ba-4e79-b139-6f027aa49edc (io.heckel.ntfy.service.SubscriberServiceManager$ServiceStartWorker), Job ID 1
D/WM-SystemJobScheduler: Scheduling work ID db5d7f72-6a71-4d32-b0ce-9d5b694200d3 (io.heckel.ntfy.work.DeleteWorker), Job ID 2
D/WM-SystemJobScheduler: Scheduling work ID d9038835-19c8-4ef8-b46d-3fdb3f11e4fd (io.heckel.ntfy.work.PollWorker), Job ID 0
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=bff44011-5eb7-4004-a832-35fe9694ba72, class=io.heckel.ntfy.service.SubscriberServiceManager$ServiceStartWorker, tags={ io.heckel.ntfy.service.SubscriberServiceManager$ServiceStartWorker } ]
D/WM-Processor: Processor bff44011-5eb7-4004-a832-35fe9694ba72 executed; reschedule = false
D/WM-SystemJobService: bff44011-5eb7-4004-a832-35fe9694ba72 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID bff44011-5eb7-4004-a832-35fe9694ba72
D/ProfileInstaller: Installing profile for io.heckel.ntfy
headless: open http://ntfy.sh
```
