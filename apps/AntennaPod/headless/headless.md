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
- full relayout: 0.5 ms, 119 views measured
- one-view relayout: 0.04 ms, 11 views measured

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
D/WM-SystemJobScheduler: Scheduling work ID 10db4ac1-3ef1-457d-ba86-59b26c92c703Job ID 0
D/WM-GreedyScheduler: Starting tracking for 10db4ac1-3ef1-457d-ba86-59b26c92c703
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=10db4ac1-3ef1-457d-ba86-59b26c92c703, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=10db4ac1-3ef1-457d-ba86-59b26c92c703, generation=0)
D/NavDrawerFragment: saveLastNavFragment(tag: HomeFragment)
D/MainActivity: loadFragment(tag: HomeFragment, args: null)
D/WM-SystemJobScheduler: Scheduling work ID 3fe5ec98-d2b6-4017-a7da-b12cb44d745bJob ID 1
D/WM-SystemJobScheduler: Scheduling work ID fc2a03da-c276-4d84-8c4e-4bffa2eec876Job ID 2
D/WM-GreedyScheduler: Starting work for fc2a03da-c276-4d84-8c4e-4bffa2eec876
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=fc2a03da-c276-4d84-8c4e-4bffa2eec876, generation=0)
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
D/ApGlideModule: Free space on cache dir: 91629719552, using image cache size: 262144000
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=10db4ac1-3ef1-457d-ba86-59b26c92c703, generation=0)
D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@cda0432
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=10db4ac1-3ef1-457d-ba86-59b26c92c703, generation=0) is already enqueued for processing
D/DBReader: Extracting Feedlist
D/DBReader: Extracting Feedlist
D/AutoDownloadManager: autodownloadUndownloadedItems
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=fc2a03da-c276-4d84-8c4e-4bffa2eec876, generation=0)
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker
D/WM-Processor: Processor cancelling 3fe5ec98-d2b6-4017-a7da-b12cb44d745b
D/WM-Processor: WorkerWrapper could not be found for 3fe5ec98-d2b6-4017-a7da-b12cb44d745b
D/WM-GreedyScheduler: Cancelling work ID 3fe5ec98-d2b6-4017-a7da-b12cb44d745b
D/DownloadAlgorithm: Performing auto-dl of undownloaded episodes
D/WM-SystemJobScheduler: Scheduling work ID 5b3994bf-8fe2-485a-bc9e-710e030be75eJob ID 3
D/WM-GreedyScheduler: Starting tracking for 5b3994bf-8fe2-485a-bc9e-710e030be75e
D/WM-Processor: Work WorkGenerationalId(workSpecId=fc2a03da-c276-4d84-8c4e-4bffa2eec876, generation=0) is already enqueued for processing
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=10db4ac1-3ef1-457d-ba86-59b26c92c703, tags={ de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=fc2a03da-c276-4d84-8c4e-4bffa2eec876, tags={ de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker } ]
I/APNullCleanupAlgorithm: performCleanup: Not removing anything
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=5b3994bf-8fe2-485a-bc9e-710e030be75e, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=5b3994bf-8fe2-485a-bc9e-710e030be75e, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=5b3994bf-8fe2-485a-bc9e-710e030be75e, generation=0)
D/WM-Processor: Processor 10db4ac1-3ef1-457d-ba86-59b26c92c703 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=10db4ac1-3ef1-457d-ba86-59b26c92c703, generation=0)
D/WM-SystemJobService: 10db4ac1-3ef1-457d-ba86-59b26c92c703 executed on JobScheduler
D/WM-Processor: Work WorkGenerationalId(workSpecId=5b3994bf-8fe2-485a-bc9e-710e030be75e, generation=0) is already enqueued for processing
D/WM-Processor: Processor fc2a03da-c276-4d84-8c4e-4bffa2eec876 executed; reschedule = false
D/WM-SystemJobService: fc2a03da-c276-4d84-8c4e-4bffa2eec876 executed on JobScheduler
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.sync.service.SyncService
D/WM-GreedyScheduler: Cancelling work ID 10db4ac1-3ef1-457d-ba86-59b26c92c703
D/WM-SystemJobScheduler: Scheduling work ID 10db4ac1-3ef1-457d-ba86-59b26c92c703Job ID 0
D/WM-SystemJobScheduler: Scheduling work ID fc2a03da-c276-4d84-8c4e-4bffa2eec876Job ID 2
D/WM-GreedyScheduler: Cancelling work ID fc2a03da-c276-4d84-8c4e-4bffa2eec876
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=5b3994bf-8fe2-485a-bc9e-710e030be75e, tags={ de.danoeh.antennapod.net.sync.service.SyncService } ]
D/WM-Processor: Processor 5b3994bf-8fe2-485a-bc9e-710e030be75e executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=5b3994bf-8fe2-485a-bc9e-710e030be75e, generation=0)
D/WM-SystemJobService: 5b3994bf-8fe2-485a-bc9e-710e030be75e executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 5b3994bf-8fe2-485a-bc9e-710e030be75e
D/WM-NetworkStateTracker: Unregistering network callback
droid: 1 widget provider(s) drawing their iPhone widgets
D/PlayerWidget: Widget enabled
D/PlayerWidget: onUpdate() called with: context = [de.danoeh.antennapod.PodcastApp@6933b6c6], appWidgetManager = [android.appwidget.AppWidgetManager@4fcc0416], appWidgetIds = [[10, 11, 12]]
D/WM-SystemJobScheduler: Scheduling work ID f0805675-b2b0-4a0f-9015-a4a95b09ff05Job ID 4
D/WM-GreedyScheduler: Starting work for f0805675-b2b0-4a0f-9015-a4a95b09ff05
D/WM-SystemJobScheduler: Scheduling work ID b6637b00-e12b-48d0-a11a-2e768d7f5356Job ID 5
D/WM-Processor: Processor cancelling f0805675-b2b0-4a0f-9015-a4a95b09ff05
D/WM-Processor: WorkerWrapper could not be found for f0805675-b2b0-4a0f-9015-a4a95b09ff05
D/WM-GreedyScheduler: Cancelling work ID f0805675-b2b0-4a0f-9015-a4a95b09ff05
D/WM-SystemJobScheduler: Scheduling work ID 25b96f03-5093-42a4-bdf1-680ba79c46dcJob ID 6
D/WM-GreedyScheduler: Starting work for 25b96f03-5093-42a4-bdf1-680ba79c46dc
D/WM-Processor: Processor cancelling b6637b00-e12b-48d0-a11a-2e768d7f5356
D/WM-Processor: WorkerWrapper could not be found for b6637b00-e12b-48d0-a11a-2e768d7f5356
D/WM-GreedyScheduler: Cancelling work ID b6637b00-e12b-48d0-a11a-2e768d7f5356
D/WM-SystemJobScheduler: Scheduling work ID 662d8899-f3f6-4dd0-b8bd-cebbce641a94Job ID 7
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=f0805675-b2b0-4a0f-9015-a4a95b09ff05, generation=0)
D/WM-StopWorkRunnable: StopWorkRunnable for f0805675-b2b0-4a0f-9015-a4a95b09ff05; Processor.stopWork = false
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=25b96f03-5093-42a4-bdf1-680ba79c46dc, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=25b96f03-5093-42a4-bdf1-680ba79c46dc, generation=0)
D/WM-SystemJobService: f0805675-b2b0-4a0f-9015-a4a95b09ff05 executed on JobScheduler
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=25b96f03-5093-42a4-bdf1-680ba79c46dc, generation=0) is already enqueued for processing
D/WM-GreedyScheduler: Cancelling work ID f0805675-b2b0-4a0f-9015-a4a95b09ff05
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=25b96f03-5093-42a4-bdf1-680ba79c46dc, tags={ de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker } ]
D/WM-Processor: Processor 25b96f03-5093-42a4-bdf1-680ba79c46dc executed; reschedule = false
D/WM-SystemJobService: 25b96f03-5093-42a4-bdf1-680ba79c46dc executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 25b96f03-5093-42a4-bdf1-680ba79c46dc
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-small drawn 510x510 px, 2 place(s) to tap, in 61 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-medium drawn 1092x510 px, 2 place(s) to tap, in 28 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-large drawn 1092x1146 px, 2 place(s) to tap, in 35 ms
D/ProfileInstaller: Installing profile for de.danoeh.antennapod
```
