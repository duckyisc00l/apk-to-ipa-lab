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
D/WM-SystemJobScheduler: Scheduling work ID bb6a6c83-af09-42b6-8124-5415f1dc2a5eJob ID 0
D/WM-GreedyScheduler: Starting tracking for bb6a6c83-af09-42b6-8124-5415f1dc2a5e
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=bb6a6c83-af09-42b6-8124-5415f1dc2a5e, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=bb6a6c83-af09-42b6-8124-5415f1dc2a5e, generation=0)
D/NavDrawerFragment: saveLastNavFragment(tag: HomeFragment)
D/MainActivity: loadFragment(tag: HomeFragment, args: null)
D/WM-SystemJobScheduler: Scheduling work ID 5ae5009c-5470-418b-8803-73b1e70edbfaJob ID 1
D/WM-SystemJobScheduler: Scheduling work ID 43fa6278-e059-40b5-9541-363d9bcffec4Job ID 2
D/WM-GreedyScheduler: Starting work for 43fa6278-e059-40b5-9541-363d9bcffec4
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=43fa6278-e059-40b5-9541-363d9bcffec4, generation=0)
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
droid-missing: android.view.Window.getNavigationBarDividerColor()
D/DBReader: Extracting Feedlist
D/ApGlideModule: Free space on cache dir: 95398019072, using image cache size: 262144000
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=bb6a6c83-af09-42b6-8124-5415f1dc2a5e, generation=0)
D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@332f25c8
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=bb6a6c83-af09-42b6-8124-5415f1dc2a5e, generation=0) is already enqueued for processing
D/DBReader: Extracting Feedlist
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=43fa6278-e059-40b5-9541-363d9bcffec4, generation=0)
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker
D/DBReader: Extracting Feedlist
D/WM-Processor: Work WorkGenerationalId(workSpecId=43fa6278-e059-40b5-9541-363d9bcffec4, generation=0) is already enqueued for processing
D/AutoDownloadManager: autodownloadUndownloadedItems
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=43fa6278-e059-40b5-9541-363d9bcffec4, tags={ de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker } ]
D/DownloadAlgorithm: Performing auto-dl of undownloaded episodes
D/WM-Processor: Processor cancelling 5ae5009c-5470-418b-8803-73b1e70edbfa
D/WM-Processor: WorkerWrapper could not be found for 5ae5009c-5470-418b-8803-73b1e70edbfa
D/WM-GreedyScheduler: Cancelling work ID 5ae5009c-5470-418b-8803-73b1e70edbfa
D/WM-SystemJobScheduler: Scheduling work ID 43fa6278-e059-40b5-9541-363d9bcffec4Job ID 2
D/WM-SystemJobScheduler: Scheduling work ID 6c7558a1-0d5c-4f7d-b3c2-160785540583Job ID 3
D/WM-GreedyScheduler: Starting tracking for 6c7558a1-0d5c-4f7d-b3c2-160785540583
D/WM-Processor: Processor 43fa6278-e059-40b5-9541-363d9bcffec4 executed; reschedule = false
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=bb6a6c83-af09-42b6-8124-5415f1dc2a5e, tags={ de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker } ]
D/WM-SystemJobService: 43fa6278-e059-40b5-9541-363d9bcffec4 executed on JobScheduler
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=6c7558a1-0d5c-4f7d-b3c2-160785540583, generation=0)
I/APNullCleanupAlgorithm: performCleanup: Not removing anything
D/WM-GreedyScheduler: Cancelling work ID 43fa6278-e059-40b5-9541-363d9bcffec4
D/WM-SystemJobScheduler: Scheduling work ID bb6a6c83-af09-42b6-8124-5415f1dc2a5eJob ID 0
D/WM-GreedyScheduler: Starting tracking for 6c7558a1-0d5c-4f7d-b3c2-160785540583
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=6c7558a1-0d5c-4f7d-b3c2-160785540583, generation=0)
D/WM-Processor: Processor bb6a6c83-af09-42b6-8124-5415f1dc2a5e executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=bb6a6c83-af09-42b6-8124-5415f1dc2a5e, generation=0)
D/WM-SystemJobService: bb6a6c83-af09-42b6-8124-5415f1dc2a5e executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID bb6a6c83-af09-42b6-8124-5415f1dc2a5e
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=6c7558a1-0d5c-4f7d-b3c2-160785540583, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=6c7558a1-0d5c-4f7d-b3c2-160785540583, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.sync.service.SyncService
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=6c7558a1-0d5c-4f7d-b3c2-160785540583, tags={ de.danoeh.antennapod.net.sync.service.SyncService } ]
D/WM-Processor: Processor 6c7558a1-0d5c-4f7d-b3c2-160785540583 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=6c7558a1-0d5c-4f7d-b3c2-160785540583, generation=0)
D/WM-GreedyScheduler: Cancelling work ID 6c7558a1-0d5c-4f7d-b3c2-160785540583
D/WM-SystemJobService: 6c7558a1-0d5c-4f7d-b3c2-160785540583 executed on JobScheduler
D/WM-NetworkStateTracker: Unregistering network callback
droid: 1 widget provider(s) drawing their iPhone widgets
D/PlayerWidget: Widget enabled
D/PlayerWidget: onUpdate() called with: context = [de.danoeh.antennapod.PodcastApp@6cd24612], appWidgetManager = [android.appwidget.AppWidgetManager@7a799159], appWidgetIds = [[10, 11, 12]]
D/WM-SystemJobScheduler: Scheduling work ID 85f2b992-c6c4-4fe6-8667-f13ded7365b1Job ID 4
D/WM-GreedyScheduler: Starting work for 85f2b992-c6c4-4fe6-8667-f13ded7365b1
D/WM-SystemJobScheduler: Scheduling work ID 272f4f54-2c87-4b99-ba40-2508d27f49faJob ID 5
D/WM-Processor: Processor cancelling 85f2b992-c6c4-4fe6-8667-f13ded7365b1
D/WM-Processor: WorkerWrapper could not be found for 85f2b992-c6c4-4fe6-8667-f13ded7365b1
D/WM-GreedyScheduler: Cancelling work ID 85f2b992-c6c4-4fe6-8667-f13ded7365b1
D/WM-SystemJobScheduler: Scheduling work ID c14db35d-0b86-445b-9e01-4709924dab8aJob ID 6
D/WM-GreedyScheduler: Starting work for c14db35d-0b86-445b-9e01-4709924dab8a
D/WM-Processor: Processor cancelling 272f4f54-2c87-4b99-ba40-2508d27f49fa
D/WM-Processor: WorkerWrapper could not be found for 272f4f54-2c87-4b99-ba40-2508d27f49fa
D/WM-GreedyScheduler: Cancelling work ID 272f4f54-2c87-4b99-ba40-2508d27f49fa
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=c14db35d-0b86-445b-9e01-4709924dab8a, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID f078d948-c846-4f20-85d2-17dad41cdc05Job ID 7
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=85f2b992-c6c4-4fe6-8667-f13ded7365b1, generation=0)
D/WM-StopWorkRunnable: StopWorkRunnable for 85f2b992-c6c4-4fe6-8667-f13ded7365b1; Processor.stopWork = false
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=c14db35d-0b86-445b-9e01-4709924dab8a, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=c14db35d-0b86-445b-9e01-4709924dab8a, generation=0) is already enqueued for processing
D/WM-SystemJobService: 85f2b992-c6c4-4fe6-8667-f13ded7365b1 executed on JobScheduler
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker
D/WM-GreedyScheduler: Cancelling work ID 85f2b992-c6c4-4fe6-8667-f13ded7365b1
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=c14db35d-0b86-445b-9e01-4709924dab8a, tags={ de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker } ]
D/WM-Processor: Processor c14db35d-0b86-445b-9e01-4709924dab8a executed; reschedule = false
D/WM-SystemJobService: c14db35d-0b86-445b-9e01-4709924dab8a executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID c14db35d-0b86-445b-9e01-4709924dab8a
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-small drawn 510x510 px, 2 place(s) to tap, in 54 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-medium drawn 1092x510 px, 2 place(s) to tap, in 27 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-large drawn 1092x1146 px, 2 place(s) to tap, in 45 ms
D/ProfileInstaller: Installing profile for de.danoeh.antennapod
```
