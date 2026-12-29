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
D/WM-SystemJobScheduler: Scheduling work ID 14f47423-b9fa-4eb6-b53a-dd62f7ee2a6eJob ID 0
D/WM-GreedyScheduler: Starting tracking for 14f47423-b9fa-4eb6-b53a-dd62f7ee2a6e
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=14f47423-b9fa-4eb6-b53a-dd62f7ee2a6e, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=14f47423-b9fa-4eb6-b53a-dd62f7ee2a6e, generation=0)
D/NavDrawerFragment: saveLastNavFragment(tag: HomeFragment)
D/MainActivity: loadFragment(tag: HomeFragment, args: null)
D/WM-SystemJobScheduler: Scheduling work ID d9af86b1-4f0a-4381-a59b-3ea91990f814Job ID 1
D/WM-SystemJobScheduler: Scheduling work ID 5496a97b-4afb-4d41-8f25-2f97c669b3e9Job ID 2
D/WM-GreedyScheduler: Starting work for 5496a97b-4afb-4d41-8f25-2f97c669b3e9
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=5496a97b-4afb-4d41-8f25-2f97c669b3e9, generation=0)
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
D/ApGlideModule: Free space on cache dir: 91699675136, using image cache size: 262144000
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=14f47423-b9fa-4eb6-b53a-dd62f7ee2a6e, generation=0)
D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@4a03bb68
D/WM-Processor: Work WorkGenerationalId(workSpecId=14f47423-b9fa-4eb6-b53a-dd62f7ee2a6e, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker
D/DBReader: Extracting Feedlist
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=5496a97b-4afb-4d41-8f25-2f97c669b3e9, generation=0)
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=5496a97b-4afb-4d41-8f25-2f97c669b3e9, generation=0) is already enqueued for processing
D/DBReader: Extracting Feedlist
D/AutoDownloadManager: autodownloadUndownloadedItems
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=5496a97b-4afb-4d41-8f25-2f97c669b3e9, tags={ de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker } ]
D/DownloadAlgorithm: Performing auto-dl of undownloaded episodes
D/WM-Processor: Processor cancelling d9af86b1-4f0a-4381-a59b-3ea91990f814
D/WM-Processor: WorkerWrapper could not be found for d9af86b1-4f0a-4381-a59b-3ea91990f814
D/WM-Processor: Processor 5496a97b-4afb-4d41-8f25-2f97c669b3e9 executed; reschedule = false
D/WM-SystemJobService: 5496a97b-4afb-4d41-8f25-2f97c669b3e9 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID d9af86b1-4f0a-4381-a59b-3ea91990f814
D/WM-SystemJobScheduler: Scheduling work ID 5496a97b-4afb-4d41-8f25-2f97c669b3e9Job ID 2
D/WM-SystemJobScheduler: Scheduling work ID b553a7a7-80b2-40fc-8994-b83e264cf249Job ID 3
D/WM-GreedyScheduler: Starting tracking for b553a7a7-80b2-40fc-8994-b83e264cf249
D/WM-GreedyScheduler: Cancelling work ID 5496a97b-4afb-4d41-8f25-2f97c669b3e9
I/APNullCleanupAlgorithm: performCleanup: Not removing anything
D/WM-GreedyScheduler: Starting tracking for b553a7a7-80b2-40fc-8994-b83e264cf249
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=14f47423-b9fa-4eb6-b53a-dd62f7ee2a6e, tags={ de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker } ]
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=b553a7a7-80b2-40fc-8994-b83e264cf249, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=b553a7a7-80b2-40fc-8994-b83e264cf249, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=b553a7a7-80b2-40fc-8994-b83e264cf249, generation=0)
D/WM-Processor: Processor 14f47423-b9fa-4eb6-b53a-dd62f7ee2a6e executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=14f47423-b9fa-4eb6-b53a-dd62f7ee2a6e, generation=0)
D/WM-SystemJobService: 14f47423-b9fa-4eb6-b53a-dd62f7ee2a6e executed on JobScheduler
D/WM-Processor: Work WorkGenerationalId(workSpecId=b553a7a7-80b2-40fc-8994-b83e264cf249, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.sync.service.SyncService
D/WM-GreedyScheduler: Cancelling work ID 14f47423-b9fa-4eb6-b53a-dd62f7ee2a6e
D/WM-SystemJobScheduler: Scheduling work ID 14f47423-b9fa-4eb6-b53a-dd62f7ee2a6eJob ID 0
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=b553a7a7-80b2-40fc-8994-b83e264cf249, tags={ de.danoeh.antennapod.net.sync.service.SyncService } ]
D/WM-Processor: Processor b553a7a7-80b2-40fc-8994-b83e264cf249 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=b553a7a7-80b2-40fc-8994-b83e264cf249, generation=0)
D/WM-SystemJobService: b553a7a7-80b2-40fc-8994-b83e264cf249 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID b553a7a7-80b2-40fc-8994-b83e264cf249
D/WM-NetworkStateTracker: Unregistering network callback
droid: 1 widget provider(s) drawing their iPhone widgets
D/PlayerWidget: Widget enabled
D/PlayerWidget: onUpdate() called with: context = [de.danoeh.antennapod.PodcastApp@1e4f4a5c], appWidgetManager = [android.appwidget.AppWidgetManager@2eb79cbe], appWidgetIds = [[10, 11, 12]]
D/WM-SystemJobScheduler: Scheduling work ID c831ad2c-77a7-4179-82df-833e1476c9a2Job ID 4
D/WM-GreedyScheduler: Starting work for c831ad2c-77a7-4179-82df-833e1476c9a2
D/WM-SystemJobScheduler: Scheduling work ID c0c921b4-d9e6-4cd2-b943-0133521398ebJob ID 5
D/WM-Processor: Processor cancelling c831ad2c-77a7-4179-82df-833e1476c9a2
D/WM-Processor: WorkerWrapper could not be found for c831ad2c-77a7-4179-82df-833e1476c9a2
D/WM-GreedyScheduler: Cancelling work ID c831ad2c-77a7-4179-82df-833e1476c9a2
D/WM-SystemJobScheduler: Scheduling work ID c7d83b95-ffdb-49c9-b7d8-5cfe083fb964Job ID 6
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=c7d83b95-ffdb-49c9-b7d8-5cfe083fb964, generation=0)
D/WM-GreedyScheduler: Starting work for c7d83b95-ffdb-49c9-b7d8-5cfe083fb964
D/WM-Processor: Processor cancelling c0c921b4-d9e6-4cd2-b943-0133521398eb
D/WM-Processor: WorkerWrapper could not be found for c0c921b4-d9e6-4cd2-b943-0133521398eb
D/WM-GreedyScheduler: Cancelling work ID c0c921b4-d9e6-4cd2-b943-0133521398eb
D/WM-SystemJobScheduler: Scheduling work ID 50008d40-cb29-442d-9433-d842a1a28758Job ID 7
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=c831ad2c-77a7-4179-82df-833e1476c9a2, generation=0)
D/WM-StopWorkRunnable: StopWorkRunnable for c831ad2c-77a7-4179-82df-833e1476c9a2; Processor.stopWork = false
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=c7d83b95-ffdb-49c9-b7d8-5cfe083fb964, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=c7d83b95-ffdb-49c9-b7d8-5cfe083fb964, generation=0) is already enqueued for processing
D/WM-SystemJobService: c831ad2c-77a7-4179-82df-833e1476c9a2 executed on JobScheduler
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker
D/WM-GreedyScheduler: Cancelling work ID c831ad2c-77a7-4179-82df-833e1476c9a2
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=c7d83b95-ffdb-49c9-b7d8-5cfe083fb964, tags={ de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker } ]
D/WM-Processor: Processor c7d83b95-ffdb-49c9-b7d8-5cfe083fb964 executed; reschedule = false
D/WM-SystemJobService: c7d83b95-ffdb-49c9-b7d8-5cfe083fb964 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID c7d83b95-ffdb-49c9-b7d8-5cfe083fb964
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-small drawn 510x510 px, 2 place(s) to tap, in 79 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-medium drawn 1092x510 px, 2 place(s) to tap, in 37 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-large drawn 1092x1146 px, 2 place(s) to tap, in 48 ms
D/ProfileInstaller: Installing profile for de.danoeh.antennapod
```
