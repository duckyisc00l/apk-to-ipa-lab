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
- full relayout: 0.6 ms, 119 views measured
- one-view relayout: 0.05 ms, 11 views measured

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
D/WM-SystemJobScheduler: Scheduling work ID 5674be86-22f4-40b7-b563-f93b477141d0Job ID 0
D/WM-GreedyScheduler: Starting tracking for 5674be86-22f4-40b7-b563-f93b477141d0
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=5674be86-22f4-40b7-b563-f93b477141d0, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=5674be86-22f4-40b7-b563-f93b477141d0, generation=0)
D/NavDrawerFragment: saveLastNavFragment(tag: HomeFragment)
D/MainActivity: loadFragment(tag: HomeFragment, args: null)
E/ConstraintLayout: layout_constraintWidth_default="wrap" is deprecated.
Use layout_width="WRAP_CONTENT" and layout_constrainedWidth="true" instead.
D/WM-SystemJobScheduler: Scheduling work ID 44fd4dce-5098-4201-b774-01a1c1b26f2eJob ID 1
D/WM-SystemJobScheduler: Scheduling work ID cf149149-c9dd-44db-a4da-0655922df82aJob ID 2
D/WM-GreedyScheduler: Starting work for cf149149-c9dd-44db-a4da-0655922df82a
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=cf149149-c9dd-44db-a4da-0655922df82a, generation=0)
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
D/ApGlideModule: Free space on cache dir: 91727511552, using image cache size: 262144000
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=5674be86-22f4-40b7-b563-f93b477141d0, generation=0)
D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@5c20ffa8
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=5674be86-22f4-40b7-b563-f93b477141d0, generation=0) is already enqueued for processing
D/DBReader: Extracting Feedlist
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=cf149149-c9dd-44db-a4da-0655922df82a, generation=0)
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker
D/DBReader: Extracting Feedlist
D/AutoDownloadManager: autodownloadUndownloadedItems
D/WM-Processor: Work WorkGenerationalId(workSpecId=cf149149-c9dd-44db-a4da-0655922df82a, generation=0) is already enqueued for processing
D/DownloadAlgorithm: Performing auto-dl of undownloaded episodes
D/WM-Processor: Processor cancelling 44fd4dce-5098-4201-b774-01a1c1b26f2e
D/WM-Processor: WorkerWrapper could not be found for 44fd4dce-5098-4201-b774-01a1c1b26f2e
D/WM-GreedyScheduler: Cancelling work ID 44fd4dce-5098-4201-b774-01a1c1b26f2e
D/WM-SystemJobScheduler: Scheduling work ID 93d8934c-c816-4894-9033-856badfba8ebJob ID 3
D/WM-GreedyScheduler: Starting tracking for 93d8934c-c816-4894-9033-856badfba8eb
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=5674be86-22f4-40b7-b563-f93b477141d0, tags={ de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=cf149149-c9dd-44db-a4da-0655922df82a, tags={ de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker } ]
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=93d8934c-c816-4894-9033-856badfba8eb, generation=0)
D/WM-Processor: Processor 5674be86-22f4-40b7-b563-f93b477141d0 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=5674be86-22f4-40b7-b563-f93b477141d0, generation=0)
I/APNullCleanupAlgorithm: performCleanup: Not removing anything
D/WM-SystemJobService: 5674be86-22f4-40b7-b563-f93b477141d0 executed on JobScheduler
D/WM-Processor: Processor cf149149-c9dd-44db-a4da-0655922df82a executed; reschedule = false
D/WM-SystemJobService: cf149149-c9dd-44db-a4da-0655922df82a executed on JobScheduler
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=93d8934c-c816-4894-9033-856badfba8eb, generation=0)
D/WM-GreedyScheduler: Cancelling work ID 5674be86-22f4-40b7-b563-f93b477141d0
D/WM-SystemJobScheduler: Scheduling work ID 5674be86-22f4-40b7-b563-f93b477141d0Job ID 0
D/WM-SystemJobScheduler: Scheduling work ID cf149149-c9dd-44db-a4da-0655922df82aJob ID 2
D/WM-GreedyScheduler: Starting tracking for 93d8934c-c816-4894-9033-856badfba8eb
D/WM-NetworkStateTracker: Unregistering network callback
D/WM-GreedyScheduler: Cancelling work ID cf149149-c9dd-44db-a4da-0655922df82a
D/WM-GreedyScheduler: Starting tracking for 93d8934c-c816-4894-9033-856badfba8eb
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=93d8934c-c816-4894-9033-856badfba8eb, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=93d8934c-c816-4894-9033-856badfba8eb, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.sync.service.SyncService
D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@3bcd426c
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=93d8934c-c816-4894-9033-856badfba8eb, tags={ de.danoeh.antennapod.net.sync.service.SyncService } ]
D/WM-Processor: Processor 93d8934c-c816-4894-9033-856badfba8eb executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=93d8934c-c816-4894-9033-856badfba8eb, generation=0)
D/WM-GreedyScheduler: Cancelling work ID 93d8934c-c816-4894-9033-856badfba8eb
D/WM-SystemJobService: 93d8934c-c816-4894-9033-856badfba8eb executed on JobScheduler
D/WM-NetworkStateTracker: Unregistering network callback
droid: 1 widget provider(s) drawing their iPhone widgets
D/PlayerWidget: Widget enabled
D/PlayerWidget: onUpdate() called with: context = [de.danoeh.antennapod.PodcastApp@660acfb], appWidgetManager = [android.appwidget.AppWidgetManager@11a7ba62], appWidgetIds = [[10, 11, 12]]
D/WM-SystemJobScheduler: Scheduling work ID 4e6cb39e-bebd-4978-8f45-d056b45c917eJob ID 4
D/WM-GreedyScheduler: Starting work for 4e6cb39e-bebd-4978-8f45-d056b45c917e
D/WM-SystemJobScheduler: Scheduling work ID a2564733-71b8-4f04-8b52-379dd0938ce3Job ID 5
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=4e6cb39e-bebd-4978-8f45-d056b45c917e, generation=0)
D/WM-Processor: Processor cancelling 4e6cb39e-bebd-4978-8f45-d056b45c917e
D/WM-Processor: WorkerWrapper could not be found for 4e6cb39e-bebd-4978-8f45-d056b45c917e
D/WM-GreedyScheduler: Cancelling work ID 4e6cb39e-bebd-4978-8f45-d056b45c917e
D/WM-SystemJobScheduler: Scheduling work ID f08680d3-6cd3-4082-8cee-fa85d9fe0c09Job ID 6
D/WM-GreedyScheduler: Starting work for f08680d3-6cd3-4082-8cee-fa85d9fe0c09
D/WM-Processor: Processor cancelling a2564733-71b8-4f04-8b52-379dd0938ce3
D/WM-Processor: WorkerWrapper could not be found for a2564733-71b8-4f04-8b52-379dd0938ce3
D/WM-GreedyScheduler: Cancelling work ID a2564733-71b8-4f04-8b52-379dd0938ce3
D/WM-SystemJobScheduler: Scheduling work ID b0ad2624-c506-449e-a4c8-6a0a5dd3d0f4Job ID 7
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=4e6cb39e-bebd-4978-8f45-d056b45c917e, generation=0)
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=4e6cb39e-bebd-4978-8f45-d056b45c917e, generation=0)
D/WM-StopWorkRunnable: StopWorkRunnable for 4e6cb39e-bebd-4978-8f45-d056b45c917e; Processor.stopWork = false
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=f08680d3-6cd3-4082-8cee-fa85d9fe0c09, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=f08680d3-6cd3-4082-8cee-fa85d9fe0c09, generation=0)
D/WM-SystemJobService: 4e6cb39e-bebd-4978-8f45-d056b45c917e executed on JobScheduler
D/WM-SystemJobService: 4e6cb39e-bebd-4978-8f45-d056b45c917e executed on JobScheduler
D/WM-Processor: Work WorkGenerationalId(workSpecId=f08680d3-6cd3-4082-8cee-fa85d9fe0c09, generation=0) is already enqueued for processing
D/WM-GreedyScheduler: Cancelling work ID 4e6cb39e-bebd-4978-8f45-d056b45c917e
D/WM-GreedyScheduler: Cancelling work ID 4e6cb39e-bebd-4978-8f45-d056b45c917e
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=f08680d3-6cd3-4082-8cee-fa85d9fe0c09, tags={ de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker } ]
D/WM-Processor: Processor f08680d3-6cd3-4082-8cee-fa85d9fe0c09 executed; reschedule = false
D/WM-SystemJobService: f08680d3-6cd3-4082-8cee-fa85d9fe0c09 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID f08680d3-6cd3-4082-8cee-fa85d9fe0c09
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-small drawn 510x510 px, 2 place(s) to tap, in 160 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-medium drawn 1092x510 px, 2 place(s) to tap, in 40 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-large drawn 1092x1146 px, 2 place(s) to tap, in 76 ms
D/ProfileInstaller: Installing profile for de.danoeh.antennapod
```
