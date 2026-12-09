SUMMARY: PASS

## Steps
- `wait 4000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `wait 8000` -> ok
- `shot 02-main` -> saved 02-main.png
- `dump 02-main` -> saved 02-main.tree.txt
- `wait 5000` -> ok
- `shot 03-later` -> saved 03-later.png
- `dump 03-later` -> saved 03-later.tree.txt

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.9 ms, 119 views measured
- one-view relayout: 0.10 ms, 11 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.danoeh.antennapod density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/UserPreferences: Creating new instance of UserPreferences
D/UserPreferences: .nomedia file created
droid: Conscrypt replaced by the platform TLS
D/SleepTimerPreferences: Creating new instance of SleepTimerPreferences
D/UserPreferences: User data folder not writable or not set. Trying default.
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID 0eaa1c72-0e4c-4136-b400-d884d421656bJob ID 0
D/WM-GreedyScheduler: Starting tracking for 0eaa1c72-0e4c-4136-b400-d884d421656b
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=0eaa1c72-0e4c-4136-b400-d884d421656b, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=0eaa1c72-0e4c-4136-b400-d884d421656b, generation=0)
D/NavDrawerFragment: saveLastNavFragment(tag: HomeFragment)
D/MainActivity: loadFragment(tag: HomeFragment, args: null)
D/WM-SystemJobScheduler: Scheduling work ID dff064aa-2eeb-4862-b627-119413562fe2Job ID 1
D/WM-SystemJobScheduler: Scheduling work ID 33a9ba3e-b47b-4f26-9ca6-45a96efd0cd2Job ID 2
D/WM-GreedyScheduler: Starting work for 33a9ba3e-b47b-4f26-9ca6-45a96efd0cd2
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=33a9ba3e-b47b-4f26-9ca6-45a96efd0cd2, generation=0)
E/ConstraintLayout: layout_constraintWidth_default="wrap" is deprecated.
Use layout_width="WRAP_CONTENT" and layout_constrainedWidth="true" instead.
E/ConstraintLayout: layout_constraintWidth_default="wrap" is deprecated.
Use layout_width="WRAP_CONTENT" and layout_constrainedWidth="true" instead.
E/ConstraintLayout: layout_constraintWidth_default="wrap" is deprecated.
Use layout_width="WRAP_CONTENT" and layout_constrainedWidth="true" instead.
E/ConstraintLayout: layout_constraintWidth_default="wrap" is deprecated.
Use layout_width="WRAP_CONTENT" and layout_constrainedWidth="true" instead.
E/ConstraintLayout: layout_constraintWidth_default="wrap" is deprecated.
Use layout_width="WRAP_CONTENT" and layout_constrainedWidth="true" instead.
D/DBReader: Extracting Feedlist
D/DBReader: getRecentlyPublishedEpisodes() called with: offset=0, limit=2
D/DBReader: Extracting Feedlist
D/DBReader: Extracting Feedlist
D/DBReader: getRecentlyPublishedEpisodes() called with: offset=0, limit=2
D/DBReader: Extracting Feedlist
D/ExternalPlayerFragment: Loading media info
D/MainActivity: handleNavIntent()
D/DBReader: Extracting Feedlist
D/ApGlideModule: Free space on cache dir: 92644282368, using image cache size: 262144000
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=0eaa1c72-0e4c-4136-b400-d884d421656b, generation=0)
D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@5be82d43
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=0eaa1c72-0e4c-4136-b400-d884d421656b, generation=0) is already enqueued for processing
D/DBReader: Extracting Feedlist
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=33a9ba3e-b47b-4f26-9ca6-45a96efd0cd2, generation=0)
D/DBReader: Extracting Feedlist
D/WM-Processor: Work WorkGenerationalId(workSpecId=33a9ba3e-b47b-4f26-9ca6-45a96efd0cd2, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker
D/AutoDownloadManager: autodownloadUndownloadedItems
D/WM-Processor: Processor cancelling dff064aa-2eeb-4862-b627-119413562fe2
D/WM-Processor: WorkerWrapper could not be found for dff064aa-2eeb-4862-b627-119413562fe2
D/WM-GreedyScheduler: Cancelling work ID dff064aa-2eeb-4862-b627-119413562fe2
D/WM-SystemJobScheduler: Scheduling work ID e0cb2f3f-22d6-4885-b20c-a56dbb69bc59Job ID 3
D/WM-GreedyScheduler: Starting tracking for e0cb2f3f-22d6-4885-b20c-a56dbb69bc59
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=33a9ba3e-b47b-4f26-9ca6-45a96efd0cd2, tags={ de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=0eaa1c72-0e4c-4136-b400-d884d421656b, tags={ de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker } ]
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=e0cb2f3f-22d6-4885-b20c-a56dbb69bc59, generation=0)
D/WM-Processor: Processor 33a9ba3e-b47b-4f26-9ca6-45a96efd0cd2 executed; reschedule = false
D/WM-SystemJobService: 33a9ba3e-b47b-4f26-9ca6-45a96efd0cd2 executed on JobScheduler
D/WM-Processor: Processor 0eaa1c72-0e4c-4136-b400-d884d421656b executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=0eaa1c72-0e4c-4136-b400-d884d421656b, generation=0)
D/WM-SystemJobService: 0eaa1c72-0e4c-4136-b400-d884d421656b executed on JobScheduler
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=e0cb2f3f-22d6-4885-b20c-a56dbb69bc59, generation=0)
D/WM-GreedyScheduler: Cancelling work ID 33a9ba3e-b47b-4f26-9ca6-45a96efd0cd2
D/WM-SystemJobScheduler: Scheduling work ID 33a9ba3e-b47b-4f26-9ca6-45a96efd0cd2Job ID 2
D/WM-SystemJobScheduler: Scheduling work ID 0eaa1c72-0e4c-4136-b400-d884d421656bJob ID 0
D/WM-GreedyScheduler: Starting tracking for e0cb2f3f-22d6-4885-b20c-a56dbb69bc59
D/WM-GreedyScheduler: Cancelling work ID 0eaa1c72-0e4c-4136-b400-d884d421656b
D/WM-GreedyScheduler: Starting tracking for e0cb2f3f-22d6-4885-b20c-a56dbb69bc59
D/WM-NetworkStateTracker: Unregistering network callback
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=e0cb2f3f-22d6-4885-b20c-a56dbb69bc59, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=e0cb2f3f-22d6-4885-b20c-a56dbb69bc59, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.sync.service.SyncService
D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@47d93e0d
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=e0cb2f3f-22d6-4885-b20c-a56dbb69bc59, tags={ de.danoeh.antennapod.net.sync.service.SyncService } ]
D/WM-Processor: Processor e0cb2f3f-22d6-4885-b20c-a56dbb69bc59 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=e0cb2f3f-22d6-4885-b20c-a56dbb69bc59, generation=0)
D/WM-SystemJobService: e0cb2f3f-22d6-4885-b20c-a56dbb69bc59 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID e0cb2f3f-22d6-4885-b20c-a56dbb69bc59
D/WM-NetworkStateTracker: Unregistering network callback
D/ProfileInstaller: Installing profile for de.danoeh.antennapod
```
