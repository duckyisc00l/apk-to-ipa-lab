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
- full relayout: 1.0 ms, 119 views measured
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
D/WM-SystemJobScheduler: Scheduling work ID 7c855574-4749-466f-8372-2ae30a43ecbdJob ID 0
D/WM-GreedyScheduler: Starting tracking for 7c855574-4749-466f-8372-2ae30a43ecbd
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=7c855574-4749-466f-8372-2ae30a43ecbd, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=7c855574-4749-466f-8372-2ae30a43ecbd, generation=0)
D/NavDrawerFragment: saveLastNavFragment(tag: HomeFragment)
D/MainActivity: loadFragment(tag: HomeFragment, args: null)
D/WM-SystemJobScheduler: Scheduling work ID c2166448-a86f-4d9c-a0fa-e20223ece867Job ID 1
D/WM-SystemJobScheduler: Scheduling work ID 44ac9195-b465-4454-9f79-213baa9a9c30Job ID 2
D/WM-GreedyScheduler: Starting work for 44ac9195-b465-4454-9f79-213baa9a9c30
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=44ac9195-b465-4454-9f79-213baa9a9c30, generation=0)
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
D/ApGlideModule: Free space on cache dir: 91723190272, using image cache size: 262144000
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=7c855574-4749-466f-8372-2ae30a43ecbd, generation=0)
D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@4bdcaf36
D/WM-Processor: Work WorkGenerationalId(workSpecId=7c855574-4749-466f-8372-2ae30a43ecbd, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker
D/DBReader: Extracting Feedlist
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=44ac9195-b465-4454-9f79-213baa9a9c30, generation=0)
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker
D/DBReader: Extracting Feedlist
D/AutoDownloadManager: autodownloadUndownloadedItems
D/WM-Processor: Work WorkGenerationalId(workSpecId=44ac9195-b465-4454-9f79-213baa9a9c30, generation=0) is already enqueued for processing
D/DownloadAlgorithm: Performing auto-dl of undownloaded episodes
D/WM-Processor: Processor cancelling c2166448-a86f-4d9c-a0fa-e20223ece867
D/WM-Processor: WorkerWrapper could not be found for c2166448-a86f-4d9c-a0fa-e20223ece867
D/WM-GreedyScheduler: Cancelling work ID c2166448-a86f-4d9c-a0fa-e20223ece867
D/WM-SystemJobScheduler: Scheduling work ID 907d61d8-9580-470b-bde4-4aaf49e0241bJob ID 3
D/WM-GreedyScheduler: Starting tracking for 907d61d8-9580-470b-bde4-4aaf49e0241b
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=44ac9195-b465-4454-9f79-213baa9a9c30, tags={ de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker } ]
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=907d61d8-9580-470b-bde4-4aaf49e0241b, generation=0)
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=7c855574-4749-466f-8372-2ae30a43ecbd, tags={ de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker } ]
I/APNullCleanupAlgorithm: performCleanup: Not removing anything
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=907d61d8-9580-470b-bde4-4aaf49e0241b, generation=0)
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=907d61d8-9580-470b-bde4-4aaf49e0241b, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=907d61d8-9580-470b-bde4-4aaf49e0241b, generation=0) is already enqueued for processing
D/WM-Processor: Processor 44ac9195-b465-4454-9f79-213baa9a9c30 executed; reschedule = false
D/WM-SystemJobService: 44ac9195-b465-4454-9f79-213baa9a9c30 executed on JobScheduler
D/WM-Processor: Processor 7c855574-4749-466f-8372-2ae30a43ecbd executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=7c855574-4749-466f-8372-2ae30a43ecbd, generation=0)
D/WM-GreedyScheduler: Cancelling work ID 44ac9195-b465-4454-9f79-213baa9a9c30
D/WM-SystemJobService: 7c855574-4749-466f-8372-2ae30a43ecbd executed on JobScheduler
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.sync.service.SyncService
D/WM-SystemJobScheduler: Scheduling work ID 44ac9195-b465-4454-9f79-213baa9a9c30Job ID 2
D/WM-SystemJobScheduler: Scheduling work ID 7c855574-4749-466f-8372-2ae30a43ecbdJob ID 0
D/WM-GreedyScheduler: Cancelling work ID 7c855574-4749-466f-8372-2ae30a43ecbd
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=907d61d8-9580-470b-bde4-4aaf49e0241b, tags={ de.danoeh.antennapod.net.sync.service.SyncService } ]
D/WM-Processor: Processor 907d61d8-9580-470b-bde4-4aaf49e0241b executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=907d61d8-9580-470b-bde4-4aaf49e0241b, generation=0)
D/WM-GreedyScheduler: Cancelling work ID 907d61d8-9580-470b-bde4-4aaf49e0241b
D/WM-SystemJobService: 907d61d8-9580-470b-bde4-4aaf49e0241b executed on JobScheduler
D/WM-NetworkStateTracker: Unregistering network callback
droid: 1 widget provider(s) drawing their iPhone widgets
D/PlayerWidget: Widget enabled
D/PlayerWidget: onUpdate() called with: context = [de.danoeh.antennapod.PodcastApp@51891008], appWidgetManager = [android.appwidget.AppWidgetManager@6ff37443], appWidgetIds = [[10, 11, 12]]
D/WM-SystemJobScheduler: Scheduling work ID 70f1cfaf-b7e8-4036-887d-86c96677d8efJob ID 4
D/WM-GreedyScheduler: Starting work for 70f1cfaf-b7e8-4036-887d-86c96677d8ef
D/WM-SystemJobScheduler: Scheduling work ID 1aa4ab54-2ba4-47c0-b5a8-9e5e9d4568e4Job ID 5
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=70f1cfaf-b7e8-4036-887d-86c96677d8ef, generation=0)
D/WM-Processor: Processor cancelling 70f1cfaf-b7e8-4036-887d-86c96677d8ef
D/WM-Processor: WorkerWrapper could not be found for 70f1cfaf-b7e8-4036-887d-86c96677d8ef
D/WM-GreedyScheduler: Cancelling work ID 70f1cfaf-b7e8-4036-887d-86c96677d8ef
D/WM-SystemJobScheduler: Scheduling work ID cd4b76b6-d7f7-4139-b827-275860a208a0Job ID 6
D/WM-GreedyScheduler: Starting work for cd4b76b6-d7f7-4139-b827-275860a208a0
D/WM-Processor: Processor cancelling 1aa4ab54-2ba4-47c0-b5a8-9e5e9d4568e4
D/WM-Processor: WorkerWrapper could not be found for 1aa4ab54-2ba4-47c0-b5a8-9e5e9d4568e4
D/WM-GreedyScheduler: Cancelling work ID 1aa4ab54-2ba4-47c0-b5a8-9e5e9d4568e4
D/WM-SystemJobScheduler: Scheduling work ID ffce4087-3607-4567-9b13-41f490822043Job ID 7
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=cd4b76b6-d7f7-4139-b827-275860a208a0, generation=0)
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=70f1cfaf-b7e8-4036-887d-86c96677d8ef, generation=0)
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=70f1cfaf-b7e8-4036-887d-86c96677d8ef, generation=0)
D/WM-StopWorkRunnable: StopWorkRunnable for 70f1cfaf-b7e8-4036-887d-86c96677d8ef; Processor.stopWork = false
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=cd4b76b6-d7f7-4139-b827-275860a208a0, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=cd4b76b6-d7f7-4139-b827-275860a208a0, generation=0) is already enqueued for processing
D/WM-SystemJobService: 70f1cfaf-b7e8-4036-887d-86c96677d8ef executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 70f1cfaf-b7e8-4036-887d-86c96677d8ef
D/WM-SystemJobService: 70f1cfaf-b7e8-4036-887d-86c96677d8ef executed on JobScheduler
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker
D/WM-GreedyScheduler: Cancelling work ID 70f1cfaf-b7e8-4036-887d-86c96677d8ef
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=cd4b76b6-d7f7-4139-b827-275860a208a0, tags={ de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker } ]
D/WM-Processor: Processor cd4b76b6-d7f7-4139-b827-275860a208a0 executed; reschedule = false
D/WM-SystemJobService: cd4b76b6-d7f7-4139-b827-275860a208a0 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID cd4b76b6-d7f7-4139-b827-275860a208a0
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-small drawn 510x510 px, 2 place(s) to tap, in 77 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-medium drawn 1092x510 px, 2 place(s) to tap, in 35 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-large drawn 1092x1146 px, 2 place(s) to tap, in 65 ms
D/ProfileInstaller: Installing profile for de.danoeh.antennapod
```
