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
- one-view relayout: 0.08 ms, 11 views measured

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
D/WM-SystemJobScheduler: Scheduling work ID 891c5a16-aafa-4af3-9bba-c6653e9d2486Job ID 0
D/WM-GreedyScheduler: Starting tracking for 891c5a16-aafa-4af3-9bba-c6653e9d2486
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=891c5a16-aafa-4af3-9bba-c6653e9d2486, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=891c5a16-aafa-4af3-9bba-c6653e9d2486, generation=0)
D/NavDrawerFragment: saveLastNavFragment(tag: HomeFragment)
D/MainActivity: loadFragment(tag: HomeFragment, args: null)
D/WM-SystemJobScheduler: Scheduling work ID 62f8ff64-ae9c-4ec3-929f-4ff6869a6ca3Job ID 1
D/WM-SystemJobScheduler: Scheduling work ID 4e5b95a3-214b-42af-ba53-23db1a25047bJob ID 2
D/WM-GreedyScheduler: Starting work for 4e5b95a3-214b-42af-ba53-23db1a25047b
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=4e5b95a3-214b-42af-ba53-23db1a25047b, generation=0)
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
D/ApGlideModule: Free space on cache dir: 91721842688, using image cache size: 262144000
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=891c5a16-aafa-4af3-9bba-c6653e9d2486, generation=0)
D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@332f25c8
D/WM-Processor: Work WorkGenerationalId(workSpecId=891c5a16-aafa-4af3-9bba-c6653e9d2486, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker
D/DBReader: Extracting Feedlist
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=4e5b95a3-214b-42af-ba53-23db1a25047b, generation=0)
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=4e5b95a3-214b-42af-ba53-23db1a25047b, generation=0) is already enqueued for processing
D/DBReader: Extracting Feedlist
D/AutoDownloadManager: autodownloadUndownloadedItems
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=4e5b95a3-214b-42af-ba53-23db1a25047b, tags={ de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker } ]
D/DownloadAlgorithm: Performing auto-dl of undownloaded episodes
D/WM-Processor: Processor 4e5b95a3-214b-42af-ba53-23db1a25047b executed; reschedule = false
D/WM-SystemJobService: 4e5b95a3-214b-42af-ba53-23db1a25047b executed on JobScheduler
D/WM-Processor: Processor cancelling 62f8ff64-ae9c-4ec3-929f-4ff6869a6ca3
D/WM-Processor: WorkerWrapper could not be found for 62f8ff64-ae9c-4ec3-929f-4ff6869a6ca3
D/WM-GreedyScheduler: Cancelling work ID 62f8ff64-ae9c-4ec3-929f-4ff6869a6ca3
D/WM-SystemJobScheduler: Scheduling work ID 4e5b95a3-214b-42af-ba53-23db1a25047bJob ID 2
D/WM-SystemJobScheduler: Scheduling work ID 1ad6aeab-3a0e-434e-b697-c3cbe726e177Job ID 3
D/WM-GreedyScheduler: Starting tracking for 1ad6aeab-3a0e-434e-b697-c3cbe726e177
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=891c5a16-aafa-4af3-9bba-c6653e9d2486, tags={ de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker } ]
D/WM-GreedyScheduler: Cancelling work ID 4e5b95a3-214b-42af-ba53-23db1a25047b
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=1ad6aeab-3a0e-434e-b697-c3cbe726e177, generation=0)
D/WM-Processor: Processor 891c5a16-aafa-4af3-9bba-c6653e9d2486 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=891c5a16-aafa-4af3-9bba-c6653e9d2486, generation=0)
D/WM-SystemJobService: 891c5a16-aafa-4af3-9bba-c6653e9d2486 executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID 891c5a16-aafa-4af3-9bba-c6653e9d2486Job ID 0
D/WM-GreedyScheduler: Starting tracking for 1ad6aeab-3a0e-434e-b697-c3cbe726e177
I/APNullCleanupAlgorithm: performCleanup: Not removing anything
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=1ad6aeab-3a0e-434e-b697-c3cbe726e177, generation=0)
D/WM-GreedyScheduler: Cancelling work ID 891c5a16-aafa-4af3-9bba-c6653e9d2486
D/WM-GreedyScheduler: Starting tracking for 1ad6aeab-3a0e-434e-b697-c3cbe726e177
D/WM-NetworkStateTracker: Unregistering network callback
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=1ad6aeab-3a0e-434e-b697-c3cbe726e177, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=1ad6aeab-3a0e-434e-b697-c3cbe726e177, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.sync.service.SyncService
D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@5ca1f591
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=1ad6aeab-3a0e-434e-b697-c3cbe726e177, tags={ de.danoeh.antennapod.net.sync.service.SyncService } ]
D/WM-Processor: Processor 1ad6aeab-3a0e-434e-b697-c3cbe726e177 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=1ad6aeab-3a0e-434e-b697-c3cbe726e177, generation=0)
D/WM-GreedyScheduler: Cancelling work ID 1ad6aeab-3a0e-434e-b697-c3cbe726e177
D/WM-SystemJobService: 1ad6aeab-3a0e-434e-b697-c3cbe726e177 executed on JobScheduler
D/WM-NetworkStateTracker: Unregistering network callback
droid: 1 widget provider(s) drawing their iPhone widgets
D/PlayerWidget: Widget enabled
D/PlayerWidget: onUpdate() called with: context = [de.danoeh.antennapod.PodcastApp@51891008], appWidgetManager = [android.appwidget.AppWidgetManager@76b224cd], appWidgetIds = [[10, 11, 12]]
D/WM-SystemJobScheduler: Scheduling work ID 93d57731-52c9-4b63-8588-647fd4ad2801Job ID 4
D/WM-GreedyScheduler: Starting work for 93d57731-52c9-4b63-8588-647fd4ad2801
D/WM-SystemJobScheduler: Scheduling work ID aef46fbd-4ef5-4392-b93e-706361197ffbJob ID 5
D/WM-Processor: Processor cancelling 93d57731-52c9-4b63-8588-647fd4ad2801
D/WM-Processor: WorkerWrapper could not be found for 93d57731-52c9-4b63-8588-647fd4ad2801
D/WM-GreedyScheduler: Cancelling work ID 93d57731-52c9-4b63-8588-647fd4ad2801
D/WM-SystemJobScheduler: Scheduling work ID 275aa824-5174-45de-9921-371459b84c16Job ID 6
D/WM-GreedyScheduler: Starting work for 275aa824-5174-45de-9921-371459b84c16
D/WM-Processor: Processor cancelling aef46fbd-4ef5-4392-b93e-706361197ffb
D/WM-Processor: WorkerWrapper could not be found for aef46fbd-4ef5-4392-b93e-706361197ffb
D/WM-GreedyScheduler: Cancelling work ID aef46fbd-4ef5-4392-b93e-706361197ffb
D/WM-SystemJobScheduler: Scheduling work ID c4f02e4d-913c-4d3c-8ab7-2db67fb477fdJob ID 7
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=93d57731-52c9-4b63-8588-647fd4ad2801, generation=0)
D/WM-StopWorkRunnable: StopWorkRunnable for 93d57731-52c9-4b63-8588-647fd4ad2801; Processor.stopWork = false
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=275aa824-5174-45de-9921-371459b84c16, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=275aa824-5174-45de-9921-371459b84c16, generation=0)
D/WM-SystemJobService: 93d57731-52c9-4b63-8588-647fd4ad2801 executed on JobScheduler
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=275aa824-5174-45de-9921-371459b84c16, generation=0) is already enqueued for processing
D/WM-GreedyScheduler: Cancelling work ID 93d57731-52c9-4b63-8588-647fd4ad2801
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=275aa824-5174-45de-9921-371459b84c16, tags={ de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker } ]
D/WM-Processor: Processor 275aa824-5174-45de-9921-371459b84c16 executed; reschedule = false
D/WM-SystemJobService: 275aa824-5174-45de-9921-371459b84c16 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 275aa824-5174-45de-9921-371459b84c16
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-small drawn 510x510 px, 2 place(s) to tap, in 95 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-medium drawn 1092x510 px, 2 place(s) to tap, in 35 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-large drawn 1092x1146 px, 2 place(s) to tap, in 53 ms
D/ProfileInstaller: Installing profile for de.danoeh.antennapod
```
