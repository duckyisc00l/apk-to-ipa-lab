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
D/WM-SystemJobScheduler: Scheduling work ID 71ad1ba0-fd6a-4549-920b-7ad628a6296aJob ID 0
D/WM-GreedyScheduler: Starting tracking for 71ad1ba0-fd6a-4549-920b-7ad628a6296a
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=71ad1ba0-fd6a-4549-920b-7ad628a6296a, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=71ad1ba0-fd6a-4549-920b-7ad628a6296a, generation=0)
D/NavDrawerFragment: saveLastNavFragment(tag: HomeFragment)
D/MainActivity: loadFragment(tag: HomeFragment, args: null)
D/WM-SystemJobScheduler: Scheduling work ID 12c40a28-5655-40d8-8cdc-c069fb3d49d3Job ID 1
D/WM-SystemJobScheduler: Scheduling work ID f2381bfd-01d7-47f9-a8fc-b06c9d0b1661Job ID 2
D/WM-GreedyScheduler: Starting work for f2381bfd-01d7-47f9-a8fc-b06c9d0b1661
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=f2381bfd-01d7-47f9-a8fc-b06c9d0b1661, generation=0)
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
D/ExternalPlayerFragment: Loading media info
D/MainActivity: handleNavIntent()
D/DBReader: Extracting Feedlist
droid-missing: android.view.Window.getNavigationBarDividerColor()
D/DBReader: getRecentlyPublishedEpisodes() called with: offset=0, limit=2
D/DBReader: Extracting Feedlist
D/DBReader: Extracting Feedlist
D/ApGlideModule: Free space on cache dir: 91723157504, using image cache size: 262144000
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=71ad1ba0-fd6a-4549-920b-7ad628a6296a, generation=0)
D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@19593091
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=71ad1ba0-fd6a-4549-920b-7ad628a6296a, generation=0) is already enqueued for processing
D/DBReader: Extracting Feedlist
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=f2381bfd-01d7-47f9-a8fc-b06c9d0b1661, generation=0)
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=f2381bfd-01d7-47f9-a8fc-b06c9d0b1661, generation=0) is already enqueued for processing
D/DBReader: Extracting Feedlist
D/AutoDownloadManager: autodownloadUndownloadedItems
D/WM-Processor: Processor cancelling 12c40a28-5655-40d8-8cdc-c069fb3d49d3
D/WM-Processor: WorkerWrapper could not be found for 12c40a28-5655-40d8-8cdc-c069fb3d49d3
D/DownloadAlgorithm: Performing auto-dl of undownloaded episodes
D/WM-GreedyScheduler: Cancelling work ID 12c40a28-5655-40d8-8cdc-c069fb3d49d3
D/WM-SystemJobScheduler: Scheduling work ID 9216b207-ea7d-49e2-b325-e595911025f7Job ID 3
D/WM-GreedyScheduler: Starting tracking for 9216b207-ea7d-49e2-b325-e595911025f7
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=71ad1ba0-fd6a-4549-920b-7ad628a6296a, tags={ de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=f2381bfd-01d7-47f9-a8fc-b06c9d0b1661, tags={ de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker } ]
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=9216b207-ea7d-49e2-b325-e595911025f7, generation=0)
D/WM-Processor: Processor 71ad1ba0-fd6a-4549-920b-7ad628a6296a executed; reschedule = false
I/APNullCleanupAlgorithm: performCleanup: Not removing anything
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=71ad1ba0-fd6a-4549-920b-7ad628a6296a, generation=0)
D/WM-SystemJobService: 71ad1ba0-fd6a-4549-920b-7ad628a6296a executed on JobScheduler
D/WM-Processor: Processor f2381bfd-01d7-47f9-a8fc-b06c9d0b1661 executed; reschedule = false
D/WM-SystemJobService: f2381bfd-01d7-47f9-a8fc-b06c9d0b1661 executed on JobScheduler
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=9216b207-ea7d-49e2-b325-e595911025f7, generation=0)
D/WM-GreedyScheduler: Cancelling work ID 71ad1ba0-fd6a-4549-920b-7ad628a6296a
D/WM-SystemJobScheduler: Scheduling work ID 71ad1ba0-fd6a-4549-920b-7ad628a6296aJob ID 0
D/WM-SystemJobScheduler: Scheduling work ID f2381bfd-01d7-47f9-a8fc-b06c9d0b1661Job ID 2
D/WM-GreedyScheduler: Starting tracking for 9216b207-ea7d-49e2-b325-e595911025f7
D/WM-NetworkStateTracker: Unregistering network callback
D/WM-GreedyScheduler: Cancelling work ID f2381bfd-01d7-47f9-a8fc-b06c9d0b1661
D/WM-GreedyScheduler: Starting tracking for 9216b207-ea7d-49e2-b325-e595911025f7
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=9216b207-ea7d-49e2-b325-e595911025f7, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=9216b207-ea7d-49e2-b325-e595911025f7, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.sync.service.SyncService
D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@56de6d6b
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=9216b207-ea7d-49e2-b325-e595911025f7, tags={ de.danoeh.antennapod.net.sync.service.SyncService } ]
D/WM-Processor: Processor 9216b207-ea7d-49e2-b325-e595911025f7 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=9216b207-ea7d-49e2-b325-e595911025f7, generation=0)
D/WM-SystemJobService: 9216b207-ea7d-49e2-b325-e595911025f7 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 9216b207-ea7d-49e2-b325-e595911025f7
D/WM-NetworkStateTracker: Unregistering network callback
droid: 1 widget provider(s) drawing their iPhone widgets
D/PlayerWidget: Widget enabled
D/PlayerWidget: onUpdate() called with: context = [de.danoeh.antennapod.PodcastApp@51891008], appWidgetManager = [android.appwidget.AppWidgetManager@304a3655], appWidgetIds = [[10, 11, 12]]
D/WM-SystemJobScheduler: Scheduling work ID 6660627c-aa54-4970-89e0-02ad681330f6Job ID 4
D/WM-GreedyScheduler: Starting work for 6660627c-aa54-4970-89e0-02ad681330f6
D/WM-SystemJobScheduler: Scheduling work ID 559bd215-3341-4396-80ef-dcb311106b22Job ID 5
D/WM-Processor: Processor cancelling 6660627c-aa54-4970-89e0-02ad681330f6
D/WM-Processor: WorkerWrapper could not be found for 6660627c-aa54-4970-89e0-02ad681330f6
D/WM-GreedyScheduler: Cancelling work ID 6660627c-aa54-4970-89e0-02ad681330f6
D/WM-SystemJobScheduler: Scheduling work ID 302f294a-9b56-4c08-848f-c36e3a77695cJob ID 6
D/WM-GreedyScheduler: Starting work for 302f294a-9b56-4c08-848f-c36e3a77695c
D/WM-Processor: Processor cancelling 559bd215-3341-4396-80ef-dcb311106b22
D/WM-Processor: WorkerWrapper could not be found for 559bd215-3341-4396-80ef-dcb311106b22
D/WM-GreedyScheduler: Cancelling work ID 559bd215-3341-4396-80ef-dcb311106b22
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=302f294a-9b56-4c08-848f-c36e3a77695c, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 66367c3f-267b-4c45-8b54-b8cc3ef090caJob ID 7
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=6660627c-aa54-4970-89e0-02ad681330f6, generation=0)
D/WM-StopWorkRunnable: StopWorkRunnable for 6660627c-aa54-4970-89e0-02ad681330f6; Processor.stopWork = false
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=302f294a-9b56-4c08-848f-c36e3a77695c, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=302f294a-9b56-4c08-848f-c36e3a77695c, generation=0) is already enqueued for processing
D/WM-SystemJobService: 6660627c-aa54-4970-89e0-02ad681330f6 executed on JobScheduler
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker
D/WM-GreedyScheduler: Cancelling work ID 6660627c-aa54-4970-89e0-02ad681330f6
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=302f294a-9b56-4c08-848f-c36e3a77695c, tags={ de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker } ]
D/WM-Processor: Processor 302f294a-9b56-4c08-848f-c36e3a77695c executed; reschedule = false
D/WM-SystemJobService: 302f294a-9b56-4c08-848f-c36e3a77695c executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 302f294a-9b56-4c08-848f-c36e3a77695c
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-small drawn 510x510 px, 2 place(s) to tap, in 78 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-medium drawn 1092x510 px, 2 place(s) to tap, in 17 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-large drawn 1092x1146 px, 2 place(s) to tap, in 44 ms
D/ProfileInstaller: Installing profile for de.danoeh.antennapod
```
