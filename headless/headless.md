SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.view.Window.getNavigationBarDividerColor()

## Exploring (taps on the app's screens)
- tap 'Home' -> nothing changed
- tap 'Search' -> the screen changed
- tap 'Collapse' -> the screen changed
- tap 'Welcome to AntennaPod!' -> nothing changed
- tap 'Queue' -> the screen changed
- tap '0 episodes • 0 minutes left' -> nothing changed
- tap 'No queued episodes' -> nothing changed
- tap 'Inbox' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.6 ms, 119 views measured
- one-view relayout: 0.05 ms, 11 views measured

## Speed on the bench (taps)
- tap response: median 17.3 ms, worst 45.8 ms over 8 taps
- frame rate after taps: 59.8 fps (3 of 720 frames dropped)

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
D/WM-SystemJobScheduler: Scheduling work ID 91c424eb-51a4-4ee2-ae48-3a296d0972e0Job ID 0
D/WM-GreedyScheduler: Starting tracking for 91c424eb-51a4-4ee2-ae48-3a296d0972e0
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=91c424eb-51a4-4ee2-ae48-3a296d0972e0, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=91c424eb-51a4-4ee2-ae48-3a296d0972e0, generation=0)
D/NavDrawerFragment: saveLastNavFragment(tag: HomeFragment)
D/MainActivity: loadFragment(tag: HomeFragment, args: null)
D/WM-SystemJobScheduler: Scheduling work ID 0ec2f2c6-ec49-43a2-a607-78eff6b9a85aJob ID 1
D/WM-SystemJobScheduler: Scheduling work ID 3bcf7a82-b2fb-4436-a4e0-f5d955c502dcJob ID 2
D/WM-GreedyScheduler: Starting work for 3bcf7a82-b2fb-4436-a4e0-f5d955c502dc
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=3bcf7a82-b2fb-4436-a4e0-f5d955c502dc, generation=0)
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
D/ApGlideModule: Free space on cache dir: 112981622784, using image cache size: 262144000
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=91c424eb-51a4-4ee2-ae48-3a296d0972e0, generation=0)
D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@5d39f2d8
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=91c424eb-51a4-4ee2-ae48-3a296d0972e0, generation=0) is already enqueued for processing
D/DBReader: Extracting Feedlist
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=3bcf7a82-b2fb-4436-a4e0-f5d955c502dc, generation=0)
D/DBReader: Extracting Feedlist
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker
D/AutoDownloadManager: autodownloadUndownloadedItems
D/WM-Processor: Work WorkGenerationalId(workSpecId=3bcf7a82-b2fb-4436-a4e0-f5d955c502dc, generation=0) is already enqueued for processing
D/DownloadAlgorithm: Performing auto-dl of undownloaded episodes
D/WM-Processor: Processor cancelling 0ec2f2c6-ec49-43a2-a607-78eff6b9a85a
D/WM-Processor: WorkerWrapper could not be found for 0ec2f2c6-ec49-43a2-a607-78eff6b9a85a
D/WM-GreedyScheduler: Cancelling work ID 0ec2f2c6-ec49-43a2-a607-78eff6b9a85a
D/WM-SystemJobScheduler: Scheduling work ID 5f744915-e1c1-4b9d-bb7d-79827e1f1924Job ID 3
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=5f744915-e1c1-4b9d-bb7d-79827e1f1924, generation=0)
D/WM-GreedyScheduler: Starting tracking for 5f744915-e1c1-4b9d-bb7d-79827e1f1924
I/APNullCleanupAlgorithm: performCleanup: Not removing anything
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=91c424eb-51a4-4ee2-ae48-3a296d0972e0, tags={ de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=3bcf7a82-b2fb-4436-a4e0-f5d955c502dc, tags={ de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker } ]
D/WM-Processor: Processor 91c424eb-51a4-4ee2-ae48-3a296d0972e0 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=91c424eb-51a4-4ee2-ae48-3a296d0972e0, generation=0)
D/WM-SystemJobService: 91c424eb-51a4-4ee2-ae48-3a296d0972e0 executed on JobScheduler
D/WM-Processor: Processor 3bcf7a82-b2fb-4436-a4e0-f5d955c502dc executed; reschedule = false
D/WM-SystemJobService: 3bcf7a82-b2fb-4436-a4e0-f5d955c502dc executed on JobScheduler
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=5f744915-e1c1-4b9d-bb7d-79827e1f1924, generation=0)
D/WM-GreedyScheduler: Cancelling work ID 91c424eb-51a4-4ee2-ae48-3a296d0972e0
D/WM-SystemJobScheduler: Scheduling work ID 91c424eb-51a4-4ee2-ae48-3a296d0972e0Job ID 0
D/WM-SystemJobScheduler: Scheduling work ID 3bcf7a82-b2fb-4436-a4e0-f5d955c502dcJob ID 2
D/WM-GreedyScheduler: Starting tracking for 5f744915-e1c1-4b9d-bb7d-79827e1f1924
D/WM-NetworkStateTracker: Unregistering network callback
D/WM-GreedyScheduler: Cancelling work ID 3bcf7a82-b2fb-4436-a4e0-f5d955c502dc
D/WM-GreedyScheduler: Starting tracking for 5f744915-e1c1-4b9d-bb7d-79827e1f1924
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.sync.service.SyncService
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@4bdc8b5d
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=5f744915-e1c1-4b9d-bb7d-79827e1f1924, tags={ de.danoeh.antennapod.net.sync.service.SyncService } ]
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=5f744915-e1c1-4b9d-bb7d-79827e1f1924, generation=0)
D/WM-Processor: Processor 5f744915-e1c1-4b9d-bb7d-79827e1f1924 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=5f744915-e1c1-4b9d-bb7d-79827e1f1924, generation=0)
D/WM-SystemJobService: 5f744915-e1c1-4b9d-bb7d-79827e1f1924 executed on JobScheduler
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=5f744915-e1c1-4b9d-bb7d-79827e1f1924, generation=0)
D/WM-GreedyScheduler: Cancelling work ID 5f744915-e1c1-4b9d-bb7d-79827e1f1924
D/WM-NetworkStateTracker: Unregistering network callback
D/WM-WorkerWrapper: de.danoeh.antennapod.net.sync.service.SyncService is not in ENQUEUED state. Nothing more to do
D/WM-WorkerWrapper: Status for 5f744915-e1c1-4b9d-bb7d-79827e1f1924 is SUCCEEDED ; not doing any work
D/WM-Processor: Processor 5f744915-e1c1-4b9d-bb7d-79827e1f1924 executed; reschedule = false
D/WM-SystemJobService: 5f744915-e1c1-4b9d-bb7d-79827e1f1924 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 5f744915-e1c1-4b9d-bb7d-79827e1f1924
droid: 1 widget provider(s) drawing their iPhone widgets
D/PlayerWidget: Widget enabled
D/PlayerWidget: onUpdate() called with: context = [de.danoeh.antennapod.PodcastApp@41330d4f], appWidgetManager = [android.appwidget.AppWidgetManager@57b9e423], appWidgetIds = [[10, 11, 12]]
D/WM-SystemJobScheduler: Scheduling work ID e786002b-5eb8-462c-a7ff-d343ec9ed6b9Job ID 4
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=e786002b-5eb8-462c-a7ff-d343ec9ed6b9, generation=0)
D/WM-GreedyScheduler: Starting work for e786002b-5eb8-462c-a7ff-d343ec9ed6b9
D/WM-SystemJobScheduler: Scheduling work ID 14b21718-b2fb-4a9e-b2b1-4723640b1115Job ID 5
D/WM-Processor: Processor cancelling e786002b-5eb8-462c-a7ff-d343ec9ed6b9
D/WM-Processor: WorkerWrapper could not be found for e786002b-5eb8-462c-a7ff-d343ec9ed6b9
D/WM-GreedyScheduler: Cancelling work ID e786002b-5eb8-462c-a7ff-d343ec9ed6b9
D/WM-SystemJobScheduler: Scheduling work ID 4be79e75-74ad-4d33-ad36-1c85d7cf17bcJob ID 6
D/WM-GreedyScheduler: Starting work for 4be79e75-74ad-4d33-ad36-1c85d7cf17bc
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=4be79e75-74ad-4d33-ad36-1c85d7cf17bc, generation=0)
D/WM-Processor: Processor cancelling 14b21718-b2fb-4a9e-b2b1-4723640b1115
D/WM-Processor: WorkerWrapper could not be found for 14b21718-b2fb-4a9e-b2b1-4723640b1115
D/WM-GreedyScheduler: Cancelling work ID 14b21718-b2fb-4a9e-b2b1-4723640b1115
D/WM-SystemJobScheduler: Scheduling work ID 793bfd59-6f18-4c25-b50d-81c5665b79b0Job ID 7
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=e786002b-5eb8-462c-a7ff-d343ec9ed6b9, generation=0)
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=e786002b-5eb8-462c-a7ff-d343ec9ed6b9, generation=0)
D/WM-StopWorkRunnable: StopWorkRunnable for e786002b-5eb8-462c-a7ff-d343ec9ed6b9; Processor.stopWork = false
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=4be79e75-74ad-4d33-ad36-1c85d7cf17bc, generation=0)
D/WM-SystemJobService: e786002b-5eb8-462c-a7ff-d343ec9ed6b9 executed on JobScheduler
D/WM-SystemJobService: e786002b-5eb8-462c-a7ff-d343ec9ed6b9 executed on JobScheduler
D/WM-Processor: Work WorkGenerationalId(workSpecId=4be79e75-74ad-4d33-ad36-1c85d7cf17bc, generation=0) is already enqueued for processing
D/WM-GreedyScheduler: Cancelling work ID e786002b-5eb8-462c-a7ff-d343ec9ed6b9
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker
D/WM-GreedyScheduler: Cancelling work ID e786002b-5eb8-462c-a7ff-d343ec9ed6b9
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=4be79e75-74ad-4d33-ad36-1c85d7cf17bc, tags={ de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker } ]
D/WM-Processor: Processor 4be79e75-74ad-4d33-ad36-1c85d7cf17bc executed; reschedule = false
D/WM-SystemJobService: 4be79e75-74ad-4d33-ad36-1c85d7cf17bc executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 4be79e75-74ad-4d33-ad36-1c85d7cf17bc
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-small drawn 510x510 px, 2 place(s) to tap, in 99 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-medium drawn 1092x510 px, 2 place(s) to tap, in 26 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-large drawn 1092x1146 px, 2 place(s) to tap, in 50 ms
D/ProfileInstaller: Installing profile for de.danoeh.antennapod
D/NavDrawerFragment: saveLastNavFragment(tag: HomeFragment)
D/MainActivity: loadFragment(tag: HomeFragment, args: null)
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
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{30501e60 id 7f0a0388}
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{30501e60 id 7f0a0388}
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{30501e60 id 7f0a0388}
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{30501e60 id 7f0a0388}
D/NavDrawerFragment: saveLastNavFragment(tag: QueueFragment)
D/MainActivity: loadFragment(tag: QueueFragment, args: null)
D/QueueFragment: loadItems()
D/DBReader: getQueue() called
D/DBReader: Extracting Feedlist
D/NavDrawerFragment: saveLastNavFragment(tag: NewEpisodesFragment)
D/MainActivity: loadFragment(tag: NewEpisodesFragment, args: null)
D/DBReader: getRecentlyPublishedEpisodes() called with: offset=0, limit=150
D/DBReader: Extracting Feedlist
```
