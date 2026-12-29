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
- full relayout: 1.2 ms, 119 views measured
- one-view relayout: 0.10 ms, 11 views measured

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
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID 8db0b579-af4e-4795-a294-9e42a848a4aeJob ID 0
D/WM-GreedyScheduler: Starting tracking for 8db0b579-af4e-4795-a294-9e42a848a4ae
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=8db0b579-af4e-4795-a294-9e42a848a4ae, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=8db0b579-af4e-4795-a294-9e42a848a4ae, generation=0)
D/NavDrawerFragment: saveLastNavFragment(tag: HomeFragment)
D/MainActivity: loadFragment(tag: HomeFragment, args: null)
D/WM-SystemJobScheduler: Scheduling work ID 4122a323-b98e-4e95-9bc4-97d5a5cd185bJob ID 1
D/WM-SystemJobScheduler: Scheduling work ID 272de5c3-7803-47ab-ae7a-f03f92a0e9c5Job ID 2
D/WM-GreedyScheduler: Starting work for 272de5c3-7803-47ab-ae7a-f03f92a0e9c5
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=272de5c3-7803-47ab-ae7a-f03f92a0e9c5, generation=0)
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
droid-missing: android.view.Window.getNavigationBarDividerColor()
D/ApGlideModule: Free space on cache dir: 91724623872, using image cache size: 262144000
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=8db0b579-af4e-4795-a294-9e42a848a4ae, generation=0)
D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@2fe88a09
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=8db0b579-af4e-4795-a294-9e42a848a4ae, generation=0) is already enqueued for processing
D/DBReader: Extracting Feedlist
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=272de5c3-7803-47ab-ae7a-f03f92a0e9c5, generation=0)
D/DBReader: Extracting Feedlist
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=272de5c3-7803-47ab-ae7a-f03f92a0e9c5, generation=0) is already enqueued for processing
D/AutoDownloadManager: autodownloadUndownloadedItems
D/DownloadAlgorithm: Performing auto-dl of undownloaded episodes
D/WM-Processor: Processor cancelling 4122a323-b98e-4e95-9bc4-97d5a5cd185b
D/WM-Processor: WorkerWrapper could not be found for 4122a323-b98e-4e95-9bc4-97d5a5cd185b
D/WM-GreedyScheduler: Cancelling work ID 4122a323-b98e-4e95-9bc4-97d5a5cd185b
D/WM-SystemJobScheduler: Scheduling work ID f06f6377-6a8f-4d2a-95e7-33c527a51006Job ID 3
D/WM-GreedyScheduler: Starting tracking for f06f6377-6a8f-4d2a-95e7-33c527a51006
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=8db0b579-af4e-4795-a294-9e42a848a4ae, tags={ de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=272de5c3-7803-47ab-ae7a-f03f92a0e9c5, tags={ de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker } ]
I/APNullCleanupAlgorithm: performCleanup: Not removing anything
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=f06f6377-6a8f-4d2a-95e7-33c527a51006, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=f06f6377-6a8f-4d2a-95e7-33c527a51006, generation=0)
D/WM-Processor: Processor 8db0b579-af4e-4795-a294-9e42a848a4ae executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=8db0b579-af4e-4795-a294-9e42a848a4ae, generation=0)
D/WM-SystemJobService: 8db0b579-af4e-4795-a294-9e42a848a4ae executed on JobScheduler
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=f06f6377-6a8f-4d2a-95e7-33c527a51006, generation=0)
D/WM-Processor: Processor 272de5c3-7803-47ab-ae7a-f03f92a0e9c5 executed; reschedule = false
D/WM-SystemJobService: 272de5c3-7803-47ab-ae7a-f03f92a0e9c5 executed on JobScheduler
D/WM-Processor: Work WorkGenerationalId(workSpecId=f06f6377-6a8f-4d2a-95e7-33c527a51006, generation=0) is already enqueued for processing
D/WM-GreedyScheduler: Cancelling work ID 8db0b579-af4e-4795-a294-9e42a848a4ae
D/WM-SystemJobScheduler: Scheduling work ID 8db0b579-af4e-4795-a294-9e42a848a4aeJob ID 0
D/WM-SystemJobScheduler: Scheduling work ID 272de5c3-7803-47ab-ae7a-f03f92a0e9c5Job ID 2
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.sync.service.SyncService
D/WM-GreedyScheduler: Cancelling work ID 272de5c3-7803-47ab-ae7a-f03f92a0e9c5
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=f06f6377-6a8f-4d2a-95e7-33c527a51006, tags={ de.danoeh.antennapod.net.sync.service.SyncService } ]
D/WM-Processor: Processor f06f6377-6a8f-4d2a-95e7-33c527a51006 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=f06f6377-6a8f-4d2a-95e7-33c527a51006, generation=0)
D/WM-GreedyScheduler: Cancelling work ID f06f6377-6a8f-4d2a-95e7-33c527a51006
D/WM-SystemJobService: f06f6377-6a8f-4d2a-95e7-33c527a51006 executed on JobScheduler
D/WM-NetworkStateTracker: Unregistering network callback
droid: 1 widget provider(s) drawing their iPhone widgets
D/PlayerWidget: Widget enabled
D/PlayerWidget: onUpdate() called with: context = [de.danoeh.antennapod.PodcastApp@2254127a], appWidgetManager = [android.appwidget.AppWidgetManager@42c2f48c], appWidgetIds = [[10, 11, 12]]
D/WM-SystemJobScheduler: Scheduling work ID b26712a8-a2e8-40c0-9da2-d6183263f57cJob ID 4
D/WM-GreedyScheduler: Starting work for b26712a8-a2e8-40c0-9da2-d6183263f57c
D/WM-SystemJobScheduler: Scheduling work ID 754a9a2e-5321-449b-892d-13f1ea1b897aJob ID 5
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=b26712a8-a2e8-40c0-9da2-d6183263f57c, generation=0)
D/WM-Processor: Processor cancelling b26712a8-a2e8-40c0-9da2-d6183263f57c
D/WM-Processor: WorkerWrapper could not be found for b26712a8-a2e8-40c0-9da2-d6183263f57c
D/WM-GreedyScheduler: Cancelling work ID b26712a8-a2e8-40c0-9da2-d6183263f57c
D/WM-SystemJobScheduler: Scheduling work ID 1fa6b8d7-291f-4483-8762-a1eb5bb55208Job ID 6
D/WM-GreedyScheduler: Starting work for 1fa6b8d7-291f-4483-8762-a1eb5bb55208
D/WM-Processor: Processor cancelling 754a9a2e-5321-449b-892d-13f1ea1b897a
D/WM-Processor: WorkerWrapper could not be found for 754a9a2e-5321-449b-892d-13f1ea1b897a
D/WM-GreedyScheduler: Cancelling work ID 754a9a2e-5321-449b-892d-13f1ea1b897a
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=1fa6b8d7-291f-4483-8762-a1eb5bb55208, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID a23a242b-351a-49b4-8680-2ed1f5da35eaJob ID 7
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=b26712a8-a2e8-40c0-9da2-d6183263f57c, generation=0)
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=b26712a8-a2e8-40c0-9da2-d6183263f57c, generation=0)
D/WM-StopWorkRunnable: StopWorkRunnable for b26712a8-a2e8-40c0-9da2-d6183263f57c; Processor.stopWork = false
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=1fa6b8d7-291f-4483-8762-a1eb5bb55208, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=1fa6b8d7-291f-4483-8762-a1eb5bb55208, generation=0) is already enqueued for processing
D/WM-SystemJobService: b26712a8-a2e8-40c0-9da2-d6183263f57c executed on JobScheduler
D/WM-SystemJobService: b26712a8-a2e8-40c0-9da2-d6183263f57c executed on JobScheduler
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker
D/WM-GreedyScheduler: Cancelling work ID b26712a8-a2e8-40c0-9da2-d6183263f57c
D/WM-GreedyScheduler: Cancelling work ID b26712a8-a2e8-40c0-9da2-d6183263f57c
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=1fa6b8d7-291f-4483-8762-a1eb5bb55208, tags={ de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker } ]
D/WM-Processor: Processor 1fa6b8d7-291f-4483-8762-a1eb5bb55208 executed; reschedule = false
D/WM-SystemJobService: 1fa6b8d7-291f-4483-8762-a1eb5bb55208 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 1fa6b8d7-291f-4483-8762-a1eb5bb55208
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-small drawn 510x510 px, 2 place(s) to tap, in 90 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-medium drawn 1092x510 px, 2 place(s) to tap, in 43 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-large drawn 1092x1146 px, 2 place(s) to tap, in 89 ms
D/ProfileInstaller: Installing profile for de.danoeh.antennapod
```
