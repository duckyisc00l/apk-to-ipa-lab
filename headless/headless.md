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
- full relayout: 0.9 ms, 119 views measured
- one-view relayout: 0.09 ms, 11 views measured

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
D/WM-SystemJobScheduler: Scheduling work ID 2fcc239c-07e8-48bd-aad7-a50c69c99a77Job ID 0
D/WM-GreedyScheduler: Starting tracking for 2fcc239c-07e8-48bd-aad7-a50c69c99a77
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=2fcc239c-07e8-48bd-aad7-a50c69c99a77, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=2fcc239c-07e8-48bd-aad7-a50c69c99a77, generation=0)
D/NavDrawerFragment: saveLastNavFragment(tag: HomeFragment)
D/MainActivity: loadFragment(tag: HomeFragment, args: null)
D/WM-SystemJobScheduler: Scheduling work ID 714cc6c1-ed1a-4478-a47e-a51eef265a1fJob ID 1
D/WM-SystemJobScheduler: Scheduling work ID a814e7a6-c924-4b1a-be6a-bd7af962be56Job ID 2
D/WM-GreedyScheduler: Starting work for a814e7a6-c924-4b1a-be6a-bd7af962be56
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=a814e7a6-c924-4b1a-be6a-bd7af962be56, generation=0)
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
droid-missing: android.view.Window.getNavigationBarDividerColor()
D/ApGlideModule: Free space on cache dir: 91743940608, using image cache size: 262144000
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=2fcc239c-07e8-48bd-aad7-a50c69c99a77, generation=0)
D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@6ce90bc5
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=2fcc239c-07e8-48bd-aad7-a50c69c99a77, generation=0) is already enqueued for processing
D/DBReader: Extracting Feedlist
D/DBReader: Extracting Feedlist
D/AutoDownloadManager: autodownloadUndownloadedItems
D/DownloadAlgorithm: Performing auto-dl of undownloaded episodes
D/WM-Processor: Processor cancelling 714cc6c1-ed1a-4478-a47e-a51eef265a1f
D/WM-Processor: WorkerWrapper could not be found for 714cc6c1-ed1a-4478-a47e-a51eef265a1f
D/WM-GreedyScheduler: Cancelling work ID 714cc6c1-ed1a-4478-a47e-a51eef265a1f
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=a814e7a6-c924-4b1a-be6a-bd7af962be56, generation=0)
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker
D/WM-SystemJobScheduler: Scheduling work ID 6d721eb8-9b28-4631-9015-d8756479ebd7Job ID 3
D/WM-GreedyScheduler: Starting tracking for 6d721eb8-9b28-4631-9015-d8756479ebd7
D/WM-Processor: Work WorkGenerationalId(workSpecId=a814e7a6-c924-4b1a-be6a-bd7af962be56, generation=0) is already enqueued for processing
I/APNullCleanupAlgorithm: performCleanup: Not removing anything
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=6d721eb8-9b28-4631-9015-d8756479ebd7, generation=0)
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=2fcc239c-07e8-48bd-aad7-a50c69c99a77, tags={ de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=a814e7a6-c924-4b1a-be6a-bd7af962be56, tags={ de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker } ]
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=6d721eb8-9b28-4631-9015-d8756479ebd7, generation=0)
D/WM-Processor: Processor 2fcc239c-07e8-48bd-aad7-a50c69c99a77 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=2fcc239c-07e8-48bd-aad7-a50c69c99a77, generation=0)
D/WM-SystemJobService: 2fcc239c-07e8-48bd-aad7-a50c69c99a77 executed on JobScheduler
D/WM-Processor: Processor a814e7a6-c924-4b1a-be6a-bd7af962be56 executed; reschedule = false
D/WM-SystemJobService: a814e7a6-c924-4b1a-be6a-bd7af962be56 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 2fcc239c-07e8-48bd-aad7-a50c69c99a77
D/WM-SystemJobScheduler: Scheduling work ID 2fcc239c-07e8-48bd-aad7-a50c69c99a77Job ID 0
D/WM-SystemJobScheduler: Scheduling work ID a814e7a6-c924-4b1a-be6a-bd7af962be56Job ID 2
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.sync.service.SyncService
D/WM-GreedyScheduler: Cancelling work ID a814e7a6-c924-4b1a-be6a-bd7af962be56
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=6d721eb8-9b28-4631-9015-d8756479ebd7, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=6d721eb8-9b28-4631-9015-d8756479ebd7, generation=0) is already enqueued for processing
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=6d721eb8-9b28-4631-9015-d8756479ebd7, tags={ de.danoeh.antennapod.net.sync.service.SyncService } ]
D/WM-Processor: Processor 6d721eb8-9b28-4631-9015-d8756479ebd7 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=6d721eb8-9b28-4631-9015-d8756479ebd7, generation=0)
D/WM-GreedyScheduler: Cancelling work ID 6d721eb8-9b28-4631-9015-d8756479ebd7
D/WM-SystemJobService: 6d721eb8-9b28-4631-9015-d8756479ebd7 executed on JobScheduler
D/WM-NetworkStateTracker: Unregistering network callback
droid: 1 widget provider(s) drawing their iPhone widgets
D/PlayerWidget: Widget enabled
D/PlayerWidget: onUpdate() called with: context = [de.danoeh.antennapod.PodcastApp@7d3e8655], appWidgetManager = [android.appwidget.AppWidgetManager@6b1e7ad3], appWidgetIds = [[10, 11, 12]]
D/WM-SystemJobScheduler: Scheduling work ID 29575926-5f47-4263-94aa-6461e32c93daJob ID 4
D/WM-GreedyScheduler: Starting work for 29575926-5f47-4263-94aa-6461e32c93da
D/WM-SystemJobScheduler: Scheduling work ID 2c7eeffe-9357-47f3-9993-c1a8ddeea137Job ID 5
D/WM-Processor: Processor cancelling 29575926-5f47-4263-94aa-6461e32c93da
D/WM-Processor: WorkerWrapper could not be found for 29575926-5f47-4263-94aa-6461e32c93da
D/WM-GreedyScheduler: Cancelling work ID 29575926-5f47-4263-94aa-6461e32c93da
D/WM-SystemJobScheduler: Scheduling work ID cc9a60be-a5e2-47d1-b77f-830b625b0bcaJob ID 6
D/WM-GreedyScheduler: Starting work for cc9a60be-a5e2-47d1-b77f-830b625b0bca
D/WM-Processor: Processor cancelling 2c7eeffe-9357-47f3-9993-c1a8ddeea137
D/WM-Processor: WorkerWrapper could not be found for 2c7eeffe-9357-47f3-9993-c1a8ddeea137
D/WM-GreedyScheduler: Cancelling work ID 2c7eeffe-9357-47f3-9993-c1a8ddeea137
D/WM-SystemJobScheduler: Scheduling work ID c225fcbb-4ebf-444c-ba9f-3c856e661bd0Job ID 7
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=29575926-5f47-4263-94aa-6461e32c93da, generation=0)
D/WM-StopWorkRunnable: StopWorkRunnable for 29575926-5f47-4263-94aa-6461e32c93da; Processor.stopWork = false
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=cc9a60be-a5e2-47d1-b77f-830b625b0bca, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=cc9a60be-a5e2-47d1-b77f-830b625b0bca, generation=0)
D/WM-SystemJobService: 29575926-5f47-4263-94aa-6461e32c93da executed on JobScheduler
D/WM-Processor: Work WorkGenerationalId(workSpecId=cc9a60be-a5e2-47d1-b77f-830b625b0bca, generation=0) is already enqueued for processing
D/WM-GreedyScheduler: Cancelling work ID 29575926-5f47-4263-94aa-6461e32c93da
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=cc9a60be-a5e2-47d1-b77f-830b625b0bca, tags={ de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker } ]
D/WM-Processor: Processor cc9a60be-a5e2-47d1-b77f-830b625b0bca executed; reschedule = false
D/WM-SystemJobService: cc9a60be-a5e2-47d1-b77f-830b625b0bca executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID cc9a60be-a5e2-47d1-b77f-830b625b0bca
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-small drawn 510x510 px, 2 place(s) to tap, in 103 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-medium drawn 1092x510 px, 2 place(s) to tap, in 62 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-large drawn 1092x1146 px, 2 place(s) to tap, in 74 ms
D/ProfileInstaller: Installing profile for de.danoeh.antennapod
```
