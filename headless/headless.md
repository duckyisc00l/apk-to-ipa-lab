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
- full relayout: 0.7 ms, 119 views measured
- one-view relayout: 0.06 ms, 11 views measured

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
D/WM-SystemJobScheduler: Scheduling work ID 01c871d7-8246-45cb-ba0e-c007b294554cJob ID 0
D/WM-GreedyScheduler: Starting tracking for 01c871d7-8246-45cb-ba0e-c007b294554c
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=01c871d7-8246-45cb-ba0e-c007b294554c, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=01c871d7-8246-45cb-ba0e-c007b294554c, generation=0)
D/NavDrawerFragment: saveLastNavFragment(tag: HomeFragment)
D/MainActivity: loadFragment(tag: HomeFragment, args: null)
D/WM-SystemJobScheduler: Scheduling work ID c994f448-c2a7-4e40-bd08-9c17fb00a066Job ID 1
D/WM-SystemJobScheduler: Scheduling work ID 1728cd7f-4394-404c-beda-bc534a69b1adJob ID 2
D/WM-GreedyScheduler: Starting work for 1728cd7f-4394-404c-beda-bc534a69b1ad
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=1728cd7f-4394-404c-beda-bc534a69b1ad, generation=0)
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
D/DBReader: Extracting Feedlist
D/DBReader: getRecentlyPublishedEpisodes() called with: offset=0, limit=2
D/DBReader: Extracting Feedlist
D/DBReader: getRecentlyPublishedEpisodes() called with: offset=0, limit=2
D/DBReader: Extracting Feedlist
D/ExternalPlayerFragment: Loading media info
D/MainActivity: handleNavIntent()
D/DBReader: Extracting Feedlist
D/ApGlideModule: Free space on cache dir: 96395870208, using image cache size: 262144000
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=01c871d7-8246-45cb-ba0e-c007b294554c, generation=0)
D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@5432050b
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=01c871d7-8246-45cb-ba0e-c007b294554c, generation=0) is already enqueued for processing
D/DBReader: Extracting Feedlist
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=1728cd7f-4394-404c-beda-bc534a69b1ad, generation=0)
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=1728cd7f-4394-404c-beda-bc534a69b1ad, generation=0) is already enqueued for processing
D/DBReader: Extracting Feedlist
D/AutoDownloadManager: autodownloadUndownloadedItems
D/DownloadAlgorithm: Performing auto-dl of undownloaded episodes
D/WM-Processor: Processor cancelling c994f448-c2a7-4e40-bd08-9c17fb00a066
D/WM-Processor: WorkerWrapper could not be found for c994f448-c2a7-4e40-bd08-9c17fb00a066
D/WM-GreedyScheduler: Cancelling work ID c994f448-c2a7-4e40-bd08-9c17fb00a066
D/WM-SystemJobScheduler: Scheduling work ID 8ad2e523-aafb-48aa-8528-a4b7d643aea4Job ID 3
D/WM-GreedyScheduler: Starting tracking for 8ad2e523-aafb-48aa-8528-a4b7d643aea4
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=1728cd7f-4394-404c-beda-bc534a69b1ad, tags={ de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker } ]
I/APNullCleanupAlgorithm: performCleanup: Not removing anything
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=01c871d7-8246-45cb-ba0e-c007b294554c, tags={ de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker } ]
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=8ad2e523-aafb-48aa-8528-a4b7d643aea4, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=8ad2e523-aafb-48aa-8528-a4b7d643aea4, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=8ad2e523-aafb-48aa-8528-a4b7d643aea4, generation=0)
D/WM-Processor: Processor 1728cd7f-4394-404c-beda-bc534a69b1ad executed; reschedule = false
D/WM-SystemJobService: 1728cd7f-4394-404c-beda-bc534a69b1ad executed on JobScheduler
D/WM-Processor: Processor 01c871d7-8246-45cb-ba0e-c007b294554c executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=01c871d7-8246-45cb-ba0e-c007b294554c, generation=0)
D/WM-SystemJobService: 01c871d7-8246-45cb-ba0e-c007b294554c executed on JobScheduler
D/WM-Processor: Work WorkGenerationalId(workSpecId=8ad2e523-aafb-48aa-8528-a4b7d643aea4, generation=0) is already enqueued for processing
D/WM-GreedyScheduler: Cancelling work ID 1728cd7f-4394-404c-beda-bc534a69b1ad
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.sync.service.SyncService
D/WM-SystemJobScheduler: Scheduling work ID 1728cd7f-4394-404c-beda-bc534a69b1adJob ID 2
D/WM-SystemJobScheduler: Scheduling work ID 01c871d7-8246-45cb-ba0e-c007b294554cJob ID 0
D/WM-GreedyScheduler: Cancelling work ID 01c871d7-8246-45cb-ba0e-c007b294554c
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=8ad2e523-aafb-48aa-8528-a4b7d643aea4, tags={ de.danoeh.antennapod.net.sync.service.SyncService } ]
D/WM-Processor: Processor 8ad2e523-aafb-48aa-8528-a4b7d643aea4 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=8ad2e523-aafb-48aa-8528-a4b7d643aea4, generation=0)
D/WM-SystemJobService: 8ad2e523-aafb-48aa-8528-a4b7d643aea4 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 8ad2e523-aafb-48aa-8528-a4b7d643aea4
D/WM-NetworkStateTracker: Unregistering network callback
D/ProfileInstaller: Installing profile for de.danoeh.antennapod
```
