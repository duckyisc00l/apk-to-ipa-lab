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
- one-view relayout: 0.07 ms, 11 views measured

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
D/WM-SystemJobScheduler: Scheduling work ID 3473291f-fb8b-418c-ad3f-832ef0973d80Job ID 0
D/WM-GreedyScheduler: Starting tracking for 3473291f-fb8b-418c-ad3f-832ef0973d80
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=3473291f-fb8b-418c-ad3f-832ef0973d80, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=3473291f-fb8b-418c-ad3f-832ef0973d80, generation=0)
D/NavDrawerFragment: saveLastNavFragment(tag: HomeFragment)
D/MainActivity: loadFragment(tag: HomeFragment, args: null)
D/WM-SystemJobScheduler: Scheduling work ID c282f0a4-3bda-4e21-8f88-7056ba5b2710Job ID 1
D/WM-SystemJobScheduler: Scheduling work ID 6b260941-02a4-4e1a-9ca4-8e155b739448Job ID 2
D/WM-GreedyScheduler: Starting work for 6b260941-02a4-4e1a-9ca4-8e155b739448
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=6b260941-02a4-4e1a-9ca4-8e155b739448, generation=0)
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
D/ApGlideModule: Free space on cache dir: 91717869568, using image cache size: 262144000
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=3473291f-fb8b-418c-ad3f-832ef0973d80, generation=0)
D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@264c5d07
D/WM-Processor: Work WorkGenerationalId(workSpecId=3473291f-fb8b-418c-ad3f-832ef0973d80, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker
D/DBReader: Extracting Feedlist
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=6b260941-02a4-4e1a-9ca4-8e155b739448, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=6b260941-02a4-4e1a-9ca4-8e155b739448, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker
D/DBReader: Extracting Feedlist
D/AutoDownloadManager: autodownloadUndownloadedItems
D/DownloadAlgorithm: Performing auto-dl of undownloaded episodes
D/WM-Processor: Processor cancelling c282f0a4-3bda-4e21-8f88-7056ba5b2710
D/WM-Processor: WorkerWrapper could not be found for c282f0a4-3bda-4e21-8f88-7056ba5b2710
D/WM-GreedyScheduler: Cancelling work ID c282f0a4-3bda-4e21-8f88-7056ba5b2710
D/WM-SystemJobScheduler: Scheduling work ID 2cc3bad8-0855-43f5-b765-93d19aba5f3fJob ID 3
D/WM-GreedyScheduler: Starting tracking for 2cc3bad8-0855-43f5-b765-93d19aba5f3f
I/APNullCleanupAlgorithm: performCleanup: Not removing anything
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=6b260941-02a4-4e1a-9ca4-8e155b739448, tags={ de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=3473291f-fb8b-418c-ad3f-832ef0973d80, tags={ de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker } ]
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=2cc3bad8-0855-43f5-b765-93d19aba5f3f, generation=0)
D/WM-Processor: Processor 6b260941-02a4-4e1a-9ca4-8e155b739448 executed; reschedule = false
D/WM-SystemJobService: 6b260941-02a4-4e1a-9ca4-8e155b739448 executed on JobScheduler
D/WM-Processor: Processor 3473291f-fb8b-418c-ad3f-832ef0973d80 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=3473291f-fb8b-418c-ad3f-832ef0973d80, generation=0)
D/WM-SystemJobService: 3473291f-fb8b-418c-ad3f-832ef0973d80 executed on JobScheduler
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=2cc3bad8-0855-43f5-b765-93d19aba5f3f, generation=0)
D/WM-GreedyScheduler: Cancelling work ID 6b260941-02a4-4e1a-9ca4-8e155b739448
D/WM-SystemJobScheduler: Scheduling work ID 6b260941-02a4-4e1a-9ca4-8e155b739448Job ID 2
D/WM-SystemJobScheduler: Scheduling work ID 3473291f-fb8b-418c-ad3f-832ef0973d80Job ID 0
D/WM-GreedyScheduler: Starting tracking for 2cc3bad8-0855-43f5-b765-93d19aba5f3f
D/WM-GreedyScheduler: Cancelling work ID 3473291f-fb8b-418c-ad3f-832ef0973d80
D/WM-GreedyScheduler: Starting tracking for 2cc3bad8-0855-43f5-b765-93d19aba5f3f
D/WM-NetworkStateTracker: Unregistering network callback
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.sync.service.SyncService
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=2cc3bad8-0855-43f5-b765-93d19aba5f3f, generation=0)
D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@a50ae65
D/WM-Processor: Work WorkGenerationalId(workSpecId=2cc3bad8-0855-43f5-b765-93d19aba5f3f, generation=0) is already enqueued for processing
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=2cc3bad8-0855-43f5-b765-93d19aba5f3f, tags={ de.danoeh.antennapod.net.sync.service.SyncService } ]
D/WM-Processor: Processor 2cc3bad8-0855-43f5-b765-93d19aba5f3f executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=2cc3bad8-0855-43f5-b765-93d19aba5f3f, generation=0)
D/WM-GreedyScheduler: Cancelling work ID 2cc3bad8-0855-43f5-b765-93d19aba5f3f
D/WM-SystemJobService: 2cc3bad8-0855-43f5-b765-93d19aba5f3f executed on JobScheduler
D/WM-NetworkStateTracker: Unregistering network callback
droid: 1 widget provider(s) drawing their iPhone widgets
D/PlayerWidget: Widget enabled
D/PlayerWidget: onUpdate() called with: context = [de.danoeh.antennapod.PodcastApp@51891008], appWidgetManager = [android.appwidget.AppWidgetManager@77ee25f1], appWidgetIds = [[10, 11, 12]]
D/WM-SystemJobScheduler: Scheduling work ID b85e1984-d5be-4d89-8550-68e0b5185b55Job ID 4
D/WM-GreedyScheduler: Starting work for b85e1984-d5be-4d89-8550-68e0b5185b55
D/WM-SystemJobScheduler: Scheduling work ID 85b4fd9f-14c0-447d-9728-cdbafd0c740bJob ID 5
D/WM-Processor: Processor cancelling b85e1984-d5be-4d89-8550-68e0b5185b55
D/WM-Processor: WorkerWrapper could not be found for b85e1984-d5be-4d89-8550-68e0b5185b55
D/WM-GreedyScheduler: Cancelling work ID b85e1984-d5be-4d89-8550-68e0b5185b55
D/WM-SystemJobScheduler: Scheduling work ID 900b4822-ee15-4e80-9907-f64c829b0a07Job ID 6
D/WM-GreedyScheduler: Starting work for 900b4822-ee15-4e80-9907-f64c829b0a07
D/WM-Processor: Processor cancelling 85b4fd9f-14c0-447d-9728-cdbafd0c740b
D/WM-Processor: WorkerWrapper could not be found for 85b4fd9f-14c0-447d-9728-cdbafd0c740b
D/WM-GreedyScheduler: Cancelling work ID 85b4fd9f-14c0-447d-9728-cdbafd0c740b
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=900b4822-ee15-4e80-9907-f64c829b0a07, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 4c6b50ca-fb2f-4449-a51a-11880f560bcbJob ID 7
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=b85e1984-d5be-4d89-8550-68e0b5185b55, generation=0)
D/WM-StopWorkRunnable: StopWorkRunnable for b85e1984-d5be-4d89-8550-68e0b5185b55; Processor.stopWork = false
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=900b4822-ee15-4e80-9907-f64c829b0a07, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=900b4822-ee15-4e80-9907-f64c829b0a07, generation=0) is already enqueued for processing
D/WM-SystemJobService: b85e1984-d5be-4d89-8550-68e0b5185b55 executed on JobScheduler
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker
D/WM-GreedyScheduler: Cancelling work ID b85e1984-d5be-4d89-8550-68e0b5185b55
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=900b4822-ee15-4e80-9907-f64c829b0a07, tags={ de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker } ]
D/WM-Processor: Processor 900b4822-ee15-4e80-9907-f64c829b0a07 executed; reschedule = false
D/WM-SystemJobService: 900b4822-ee15-4e80-9907-f64c829b0a07 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 900b4822-ee15-4e80-9907-f64c829b0a07
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-small drawn 510x510 px, 2 place(s) to tap, in 54 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-medium drawn 1092x510 px, 2 place(s) to tap, in 23 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-large drawn 1092x1146 px, 2 place(s) to tap, in 36 ms
D/ProfileInstaller: Installing profile for de.danoeh.antennapod
```
