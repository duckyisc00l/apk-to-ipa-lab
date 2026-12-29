SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.view.Window.getNavigationBarDividerColor()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.7 ms, 119 views measured
- one-view relayout: 0.06 ms, 11 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: language ar (1042 texts; phone: [ar-SA])
droid: locale ar_SA, screens right to left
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
D/WM-SystemJobScheduler: Scheduling work ID 55e3f24c-5f32-4a18-9c09-f7bff677081aJob ID 0
D/WM-GreedyScheduler: Starting tracking for 55e3f24c-5f32-4a18-9c09-f7bff677081a
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=55e3f24c-5f32-4a18-9c09-f7bff677081a, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=55e3f24c-5f32-4a18-9c09-f7bff677081a, generation=0)
D/NavDrawerFragment: saveLastNavFragment(tag: HomeFragment)
D/MainActivity: loadFragment(tag: HomeFragment, args: null)
D/WM-SystemJobScheduler: Scheduling work ID 22bdffec-5560-4ea0-a2aa-8eedb820c90eJob ID 1
D/WM-SystemJobScheduler: Scheduling work ID b260ba67-9cb3-4850-a9fe-d384af75e855Job ID 2
D/WM-GreedyScheduler: Starting work for b260ba67-9cb3-4850-a9fe-d384af75e855
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=b260ba67-9cb3-4850-a9fe-d384af75e855, generation=0)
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
D/ExternalPlayerFragment: Loading media info
D/DBReader: getRecentlyPublishedEpisodes() called with: offset=0, limit=2
D/DBReader: Extracting Feedlist
D/MainActivity: handleNavIntent()
D/DBReader: Extracting Feedlist
droid-missing: android.view.Window.getNavigationBarDividerColor()
D/ApGlideModule: Free space on cache dir: 91722674176, using image cache size: 262144000
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=55e3f24c-5f32-4a18-9c09-f7bff677081a, generation=0)
D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@6079cf5
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=55e3f24c-5f32-4a18-9c09-f7bff677081a, generation=0) is already enqueued for processing
D/DBReader: Extracting Feedlist
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=b260ba67-9cb3-4850-a9fe-d384af75e855, generation=0)
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=b260ba67-9cb3-4850-a9fe-d384af75e855, generation=0) is already enqueued for processing
D/DBReader: Extracting Feedlist
D/AutoDownloadManager: autodownloadUndownloadedItems
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=b260ba67-9cb3-4850-a9fe-d384af75e855, tags={ de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker } ]
D/DownloadAlgorithm: Performing auto-dl of undownloaded episodes
D/WM-Processor: Processor b260ba67-9cb3-4850-a9fe-d384af75e855 executed; reschedule = false
D/WM-SystemJobService: b260ba67-9cb3-4850-a9fe-d384af75e855 executed on JobScheduler
D/WM-Processor: Processor cancelling 22bdffec-5560-4ea0-a2aa-8eedb820c90e
D/WM-Processor: WorkerWrapper could not be found for 22bdffec-5560-4ea0-a2aa-8eedb820c90e
D/WM-GreedyScheduler: Cancelling work ID 22bdffec-5560-4ea0-a2aa-8eedb820c90e
D/WM-SystemJobScheduler: Scheduling work ID b260ba67-9cb3-4850-a9fe-d384af75e855Job ID 2
D/WM-SystemJobScheduler: Scheduling work ID 90753bc3-216a-465f-b94d-9e3fdf1c6882Job ID 3
D/WM-GreedyScheduler: Starting tracking for 90753bc3-216a-465f-b94d-9e3fdf1c6882
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=55e3f24c-5f32-4a18-9c09-f7bff677081a, tags={ de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker } ]
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=90753bc3-216a-465f-b94d-9e3fdf1c6882, generation=0)
D/WM-GreedyScheduler: Cancelling work ID b260ba67-9cb3-4850-a9fe-d384af75e855
D/WM-SystemJobScheduler: Scheduling work ID 55e3f24c-5f32-4a18-9c09-f7bff677081aJob ID 0
D/WM-GreedyScheduler: Starting tracking for 90753bc3-216a-465f-b94d-9e3fdf1c6882
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=90753bc3-216a-465f-b94d-9e3fdf1c6882, generation=0)
I/APNullCleanupAlgorithm: performCleanup: Not removing anything
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=90753bc3-216a-465f-b94d-9e3fdf1c6882, generation=0)
D/WM-Processor: Processor 55e3f24c-5f32-4a18-9c09-f7bff677081a executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=55e3f24c-5f32-4a18-9c09-f7bff677081a, generation=0)
D/WM-SystemJobService: 55e3f24c-5f32-4a18-9c09-f7bff677081a executed on JobScheduler
D/WM-Processor: Work WorkGenerationalId(workSpecId=90753bc3-216a-465f-b94d-9e3fdf1c6882, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.sync.service.SyncService
D/WM-GreedyScheduler: Cancelling work ID 55e3f24c-5f32-4a18-9c09-f7bff677081a
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=90753bc3-216a-465f-b94d-9e3fdf1c6882, tags={ de.danoeh.antennapod.net.sync.service.SyncService } ]
D/WM-Processor: Processor 90753bc3-216a-465f-b94d-9e3fdf1c6882 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=90753bc3-216a-465f-b94d-9e3fdf1c6882, generation=0)
D/WM-GreedyScheduler: Cancelling work ID 90753bc3-216a-465f-b94d-9e3fdf1c6882
D/WM-SystemJobService: 90753bc3-216a-465f-b94d-9e3fdf1c6882 executed on JobScheduler
D/WM-NetworkStateTracker: Unregistering network callback
droid: 1 widget provider(s) drawing their iPhone widgets
D/PlayerWidget: Widget enabled
D/PlayerWidget: onUpdate() called with: context = [de.danoeh.antennapod.PodcastApp@2f953efd], appWidgetManager = [android.appwidget.AppWidgetManager@52fc5eb1], appWidgetIds = [[10, 11, 12]]
D/WM-SystemJobScheduler: Scheduling work ID 1bafb374-72a9-4e29-a254-4e6d2a61f129Job ID 4
D/WM-GreedyScheduler: Starting work for 1bafb374-72a9-4e29-a254-4e6d2a61f129
D/WM-SystemJobScheduler: Scheduling work ID 2460e36d-fd6a-4e16-ab9d-bedc17d2a9d5Job ID 5
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=1bafb374-72a9-4e29-a254-4e6d2a61f129, generation=0)
D/WM-Processor: Processor cancelling 1bafb374-72a9-4e29-a254-4e6d2a61f129
D/WM-Processor: WorkerWrapper could not be found for 1bafb374-72a9-4e29-a254-4e6d2a61f129
D/WM-GreedyScheduler: Cancelling work ID 1bafb374-72a9-4e29-a254-4e6d2a61f129
D/WM-SystemJobScheduler: Scheduling work ID ae8434f9-9179-49a9-ae9f-4999904d86c6Job ID 6
D/WM-GreedyScheduler: Starting work for ae8434f9-9179-49a9-ae9f-4999904d86c6
D/WM-Processor: Processor cancelling 2460e36d-fd6a-4e16-ab9d-bedc17d2a9d5
D/WM-Processor: WorkerWrapper could not be found for 2460e36d-fd6a-4e16-ab9d-bedc17d2a9d5
D/WM-GreedyScheduler: Cancelling work ID 2460e36d-fd6a-4e16-ab9d-bedc17d2a9d5
D/WM-SystemJobScheduler: Scheduling work ID 3ea3fa8f-867e-4d14-aa52-d9a55ac6f6eaJob ID 7
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=1bafb374-72a9-4e29-a254-4e6d2a61f129, generation=0)
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=1bafb374-72a9-4e29-a254-4e6d2a61f129, generation=0)
D/WM-StopWorkRunnable: StopWorkRunnable for 1bafb374-72a9-4e29-a254-4e6d2a61f129; Processor.stopWork = false
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=ae8434f9-9179-49a9-ae9f-4999904d86c6, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=ae8434f9-9179-49a9-ae9f-4999904d86c6, generation=0)
D/WM-SystemJobService: 1bafb374-72a9-4e29-a254-4e6d2a61f129 executed on JobScheduler
D/WM-SystemJobService: 1bafb374-72a9-4e29-a254-4e6d2a61f129 executed on JobScheduler
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=ae8434f9-9179-49a9-ae9f-4999904d86c6, generation=0) is already enqueued for processing
D/WM-GreedyScheduler: Cancelling work ID 1bafb374-72a9-4e29-a254-4e6d2a61f129
D/WM-GreedyScheduler: Cancelling work ID 1bafb374-72a9-4e29-a254-4e6d2a61f129
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=ae8434f9-9179-49a9-ae9f-4999904d86c6, tags={ de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker } ]
D/WM-Processor: Processor ae8434f9-9179-49a9-ae9f-4999904d86c6 executed; reschedule = false
D/WM-SystemJobService: ae8434f9-9179-49a9-ae9f-4999904d86c6 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID ae8434f9-9179-49a9-ae9f-4999904d86c6
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-small drawn 510x510 px, 2 place(s) to tap, in 74 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-medium drawn 1092x510 px, 2 place(s) to tap, in 26 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-large drawn 1092x1146 px, 2 place(s) to tap, in 49 ms
D/ProfileInstaller: Installing profile for de.danoeh.antennapod
```
