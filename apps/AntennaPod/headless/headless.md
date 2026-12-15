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
- android.view.Window.getNavigationBarDividerColor()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.1 ms, 119 views measured
- one-view relayout: 0.11 ms, 11 views measured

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
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID b916eb93-75b1-43a9-89ad-db2a4d3fda5eJob ID 0
D/WM-GreedyScheduler: Starting tracking for b916eb93-75b1-43a9-89ad-db2a4d3fda5e
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=b916eb93-75b1-43a9-89ad-db2a4d3fda5e, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=b916eb93-75b1-43a9-89ad-db2a4d3fda5e, generation=0)
D/NavDrawerFragment: saveLastNavFragment(tag: HomeFragment)
D/MainActivity: loadFragment(tag: HomeFragment, args: null)
D/WM-SystemJobScheduler: Scheduling work ID aa1255c3-962c-4f79-b728-1e168c346a04Job ID 1
D/WM-SystemJobScheduler: Scheduling work ID 75725968-cf08-4786-bd3c-6f036859674aJob ID 2
D/WM-GreedyScheduler: Starting work for 75725968-cf08-4786-bd3c-6f036859674a
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=75725968-cf08-4786-bd3c-6f036859674a, generation=0)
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
D/DBReader: getRecentlyPublishedEpisodes() called with: offset=0, limit=2
D/DBReader: Extracting Feedlist
D/DBReader: Extracting Feedlist
D/ExternalPlayerFragment: Loading media info
D/MainActivity: handleNavIntent()
D/DBReader: Extracting Feedlist
droid-missing: android.view.Window.getNavigationBarDividerColor()
D/ApGlideModule: Free space on cache dir: 92691439616, using image cache size: 262144000
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=b916eb93-75b1-43a9-89ad-db2a4d3fda5e, generation=0)
D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@715fb77
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=b916eb93-75b1-43a9-89ad-db2a4d3fda5e, generation=0) is already enqueued for processing
D/DBReader: Extracting Feedlist
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=75725968-cf08-4786-bd3c-6f036859674a, generation=0)
D/DBReader: Extracting Feedlist
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=75725968-cf08-4786-bd3c-6f036859674a, generation=0) is already enqueued for processing
D/AutoDownloadManager: autodownloadUndownloadedItems
D/WM-Processor: Processor cancelling aa1255c3-962c-4f79-b728-1e168c346a04
D/WM-Processor: WorkerWrapper could not be found for aa1255c3-962c-4f79-b728-1e168c346a04
D/DownloadAlgorithm: Performing auto-dl of undownloaded episodes
D/WM-GreedyScheduler: Cancelling work ID aa1255c3-962c-4f79-b728-1e168c346a04
D/WM-SystemJobScheduler: Scheduling work ID 88b2b0eb-b471-4457-b1e6-7d5f531cc364Job ID 3
D/WM-GreedyScheduler: Starting tracking for 88b2b0eb-b471-4457-b1e6-7d5f531cc364
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=75725968-cf08-4786-bd3c-6f036859674a, tags={ de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker } ]
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=88b2b0eb-b471-4457-b1e6-7d5f531cc364, generation=0)
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=b916eb93-75b1-43a9-89ad-db2a4d3fda5e, tags={ de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker } ]
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=88b2b0eb-b471-4457-b1e6-7d5f531cc364, generation=0)
I/APNullCleanupAlgorithm: performCleanup: Not removing anything
D/WM-Processor: Processor 75725968-cf08-4786-bd3c-6f036859674a executed; reschedule = false
D/WM-SystemJobService: 75725968-cf08-4786-bd3c-6f036859674a executed on JobScheduler
D/WM-Processor: Processor b916eb93-75b1-43a9-89ad-db2a4d3fda5e executed; reschedule = false
D/WM-GreedyScheduler: Cancelling work ID 75725968-cf08-4786-bd3c-6f036859674a
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=b916eb93-75b1-43a9-89ad-db2a4d3fda5e, generation=0)
D/WM-SystemJobService: b916eb93-75b1-43a9-89ad-db2a4d3fda5e executed on JobScheduler
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.sync.service.SyncService
D/WM-SystemJobScheduler: Scheduling work ID 75725968-cf08-4786-bd3c-6f036859674aJob ID 2
D/WM-SystemJobScheduler: Scheduling work ID b916eb93-75b1-43a9-89ad-db2a4d3fda5eJob ID 0
D/WM-GreedyScheduler: Cancelling work ID b916eb93-75b1-43a9-89ad-db2a4d3fda5e
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=88b2b0eb-b471-4457-b1e6-7d5f531cc364, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=88b2b0eb-b471-4457-b1e6-7d5f531cc364, generation=0) is already enqueued for processing
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=88b2b0eb-b471-4457-b1e6-7d5f531cc364, tags={ de.danoeh.antennapod.net.sync.service.SyncService } ]
D/WM-Processor: Processor 88b2b0eb-b471-4457-b1e6-7d5f531cc364 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=88b2b0eb-b471-4457-b1e6-7d5f531cc364, generation=0)
D/WM-GreedyScheduler: Cancelling work ID 88b2b0eb-b471-4457-b1e6-7d5f531cc364
D/WM-SystemJobService: 88b2b0eb-b471-4457-b1e6-7d5f531cc364 executed on JobScheduler
D/WM-NetworkStateTracker: Unregistering network callback
D/ProfileInstaller: Installing profile for de.danoeh.antennapod
```
