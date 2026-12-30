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
- full relayout: 1.1 ms, 119 views measured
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
D/WM-SystemJobScheduler: Scheduling work ID 398afcc3-d1f8-48ee-bb2a-71e58f0fcc0fJob ID 0
D/WM-GreedyScheduler: Starting tracking for 398afcc3-d1f8-48ee-bb2a-71e58f0fcc0f
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=398afcc3-d1f8-48ee-bb2a-71e58f0fcc0f, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=398afcc3-d1f8-48ee-bb2a-71e58f0fcc0f, generation=0)
D/NavDrawerFragment: saveLastNavFragment(tag: HomeFragment)
D/MainActivity: loadFragment(tag: HomeFragment, args: null)
D/WM-SystemJobScheduler: Scheduling work ID 4157f1ec-1937-4656-9e56-88c91b951fefJob ID 1
D/WM-SystemJobScheduler: Scheduling work ID 2624f173-d219-419c-a2c2-4fa8296c6fc4Job ID 2
D/WM-GreedyScheduler: Starting work for 2624f173-d219-419c-a2c2-4fa8296c6fc4
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=2624f173-d219-419c-a2c2-4fa8296c6fc4, generation=0)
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
D/ApGlideModule: Free space on cache dir: 91718893568, using image cache size: 262144000
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=398afcc3-d1f8-48ee-bb2a-71e58f0fcc0f, generation=0)
D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@47b2e9e1
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=398afcc3-d1f8-48ee-bb2a-71e58f0fcc0f, generation=0) is already enqueued for processing
D/DBReader: Extracting Feedlist
headless: live activity 2131362520 Refreshing podcasts / 0 downloads left
D/DBReader: Extracting Feedlist
D/AutoDownloadManager: autodownloadUndownloadedItems
headless: live activity 2131362520 ended
D/DownloadAlgorithm: Performing auto-dl of undownloaded episodes
D/WM-Processor: Processor cancelling 4157f1ec-1937-4656-9e56-88c91b951fef
D/WM-Processor: WorkerWrapper could not be found for 4157f1ec-1937-4656-9e56-88c91b951fef
D/WM-GreedyScheduler: Cancelling work ID 4157f1ec-1937-4656-9e56-88c91b951fef
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=2624f173-d219-419c-a2c2-4fa8296c6fc4, generation=0)
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker
D/WM-SystemJobScheduler: Scheduling work ID cd2ad433-a0d1-4a06-88dc-4ab0f90d2b10Job ID 3
D/WM-GreedyScheduler: Starting tracking for cd2ad433-a0d1-4a06-88dc-4ab0f90d2b10
I/APNullCleanupAlgorithm: performCleanup: Not removing anything
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=cd2ad433-a0d1-4a06-88dc-4ab0f90d2b10, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=2624f173-d219-419c-a2c2-4fa8296c6fc4, generation=0) is already enqueued for processing
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=398afcc3-d1f8-48ee-bb2a-71e58f0fcc0f, tags={ de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=2624f173-d219-419c-a2c2-4fa8296c6fc4, tags={ de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker } ]
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=cd2ad433-a0d1-4a06-88dc-4ab0f90d2b10, generation=0)
D/WM-Processor: Processor 398afcc3-d1f8-48ee-bb2a-71e58f0fcc0f executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=398afcc3-d1f8-48ee-bb2a-71e58f0fcc0f, generation=0)
D/WM-SystemJobService: 398afcc3-d1f8-48ee-bb2a-71e58f0fcc0f executed on JobScheduler
D/WM-Processor: Processor 2624f173-d219-419c-a2c2-4fa8296c6fc4 executed; reschedule = false
D/WM-SystemJobService: 2624f173-d219-419c-a2c2-4fa8296c6fc4 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 398afcc3-d1f8-48ee-bb2a-71e58f0fcc0f
D/WM-SystemJobScheduler: Scheduling work ID 398afcc3-d1f8-48ee-bb2a-71e58f0fcc0fJob ID 0
D/WM-SystemJobScheduler: Scheduling work ID 2624f173-d219-419c-a2c2-4fa8296c6fc4Job ID 2
D/WM-GreedyScheduler: Cancelling work ID 2624f173-d219-419c-a2c2-4fa8296c6fc4
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=cd2ad433-a0d1-4a06-88dc-4ab0f90d2b10, generation=0)
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.sync.service.SyncService
D/WM-Processor: Work WorkGenerationalId(workSpecId=cd2ad433-a0d1-4a06-88dc-4ab0f90d2b10, generation=0) is already enqueued for processing
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=cd2ad433-a0d1-4a06-88dc-4ab0f90d2b10, tags={ de.danoeh.antennapod.net.sync.service.SyncService } ]
D/WM-Processor: Processor cd2ad433-a0d1-4a06-88dc-4ab0f90d2b10 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=cd2ad433-a0d1-4a06-88dc-4ab0f90d2b10, generation=0)
D/WM-GreedyScheduler: Cancelling work ID cd2ad433-a0d1-4a06-88dc-4ab0f90d2b10
D/WM-SystemJobService: cd2ad433-a0d1-4a06-88dc-4ab0f90d2b10 executed on JobScheduler
D/WM-NetworkStateTracker: Unregistering network callback
droid: 1 widget provider(s) drawing their iPhone widgets
D/PlayerWidget: Widget enabled
D/PlayerWidget: onUpdate() called with: context = [de.danoeh.antennapod.PodcastApp@783efb48], appWidgetManager = [android.appwidget.AppWidgetManager@5d235104], appWidgetIds = [[10, 11, 12]]
D/WM-SystemJobScheduler: Scheduling work ID 10332166-f7ca-4377-abd1-8d6aa55d7e15Job ID 4
D/WM-GreedyScheduler: Starting work for 10332166-f7ca-4377-abd1-8d6aa55d7e15
D/WM-SystemJobScheduler: Scheduling work ID b0cb771a-e9f4-4118-a9cc-76daade70f69Job ID 5
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=10332166-f7ca-4377-abd1-8d6aa55d7e15, generation=0)
D/WM-Processor: Processor cancelling 10332166-f7ca-4377-abd1-8d6aa55d7e15
D/WM-Processor: WorkerWrapper could not be found for 10332166-f7ca-4377-abd1-8d6aa55d7e15
D/WM-GreedyScheduler: Cancelling work ID 10332166-f7ca-4377-abd1-8d6aa55d7e15
D/WM-SystemJobScheduler: Scheduling work ID 68ad061d-7c72-43ff-9fb3-9f1a4e3bce76Job ID 6
D/WM-GreedyScheduler: Starting work for 68ad061d-7c72-43ff-9fb3-9f1a4e3bce76
D/WM-Processor: Processor cancelling b0cb771a-e9f4-4118-a9cc-76daade70f69
D/WM-Processor: WorkerWrapper could not be found for b0cb771a-e9f4-4118-a9cc-76daade70f69
D/WM-GreedyScheduler: Cancelling work ID b0cb771a-e9f4-4118-a9cc-76daade70f69
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=68ad061d-7c72-43ff-9fb3-9f1a4e3bce76, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 12987ef2-87a8-4d9d-9519-8936eae29976Job ID 7
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=10332166-f7ca-4377-abd1-8d6aa55d7e15, generation=0)
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=10332166-f7ca-4377-abd1-8d6aa55d7e15, generation=0)
D/WM-StopWorkRunnable: StopWorkRunnable for 10332166-f7ca-4377-abd1-8d6aa55d7e15; Processor.stopWork = false
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=68ad061d-7c72-43ff-9fb3-9f1a4e3bce76, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=68ad061d-7c72-43ff-9fb3-9f1a4e3bce76, generation=0) is already enqueued for processing
D/WM-SystemJobService: 10332166-f7ca-4377-abd1-8d6aa55d7e15 executed on JobScheduler
D/WM-SystemJobService: 10332166-f7ca-4377-abd1-8d6aa55d7e15 executed on JobScheduler
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker
D/WM-GreedyScheduler: Cancelling work ID 10332166-f7ca-4377-abd1-8d6aa55d7e15
D/WM-GreedyScheduler: Cancelling work ID 10332166-f7ca-4377-abd1-8d6aa55d7e15
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=68ad061d-7c72-43ff-9fb3-9f1a4e3bce76, tags={ de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker } ]
D/WM-Processor: Processor 68ad061d-7c72-43ff-9fb3-9f1a4e3bce76 executed; reschedule = false
D/WM-SystemJobService: 68ad061d-7c72-43ff-9fb3-9f1a4e3bce76 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 68ad061d-7c72-43ff-9fb3-9f1a4e3bce76
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-small drawn 510x510 px, 2 place(s) to tap, in 104 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-medium drawn 1092x510 px, 2 place(s) to tap, in 40 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-large drawn 1092x1146 px, 2 place(s) to tap, in 71 ms
D/ProfileInstaller: Installing profile for de.danoeh.antennapod
```
