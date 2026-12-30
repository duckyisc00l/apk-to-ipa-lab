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

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.view.Window.getNavigationBarDividerColor()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.5 ms, 119 views measured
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
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID 0bb9d211-524d-491a-8f74-333fc0a61511Job ID 0
D/WM-GreedyScheduler: Starting tracking for 0bb9d211-524d-491a-8f74-333fc0a61511
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=0bb9d211-524d-491a-8f74-333fc0a61511, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=0bb9d211-524d-491a-8f74-333fc0a61511, generation=0)
D/NavDrawerFragment: saveLastNavFragment(tag: HomeFragment)
D/MainActivity: loadFragment(tag: HomeFragment, args: null)
D/WM-SystemJobScheduler: Scheduling work ID 43f383ec-0d7f-4ff0-9ede-6b490c066348Job ID 1
D/WM-SystemJobScheduler: Scheduling work ID 121695ab-6119-4a92-9123-e40c27d64b2cJob ID 2
D/WM-GreedyScheduler: Starting work for 121695ab-6119-4a92-9123-e40c27d64b2c
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=121695ab-6119-4a92-9123-e40c27d64b2c, generation=0)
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
D/ApGlideModule: Free space on cache dir: 112958357504, using image cache size: 262144000
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=0bb9d211-524d-491a-8f74-333fc0a61511, generation=0)
D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@6872f9c8
D/WM-Processor: Work WorkGenerationalId(workSpecId=0bb9d211-524d-491a-8f74-333fc0a61511, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker
D/DBReader: Extracting Feedlist
headless: live activity 2131362520 Refreshing podcasts / 0 downloads left
D/DBReader: Extracting Feedlist
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=121695ab-6119-4a92-9123-e40c27d64b2c, generation=0)
D/AutoDownloadManager: autodownloadUndownloadedItems
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=121695ab-6119-4a92-9123-e40c27d64b2c, generation=0) is already enqueued for processing
headless: live activity 2131362520 ended
D/DownloadAlgorithm: Performing auto-dl of undownloaded episodes
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=121695ab-6119-4a92-9123-e40c27d64b2c, tags={ de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker } ]
D/WM-Processor: Processor cancelling 43f383ec-0d7f-4ff0-9ede-6b490c066348
D/WM-Processor: WorkerWrapper could not be found for 43f383ec-0d7f-4ff0-9ede-6b490c066348
D/WM-GreedyScheduler: Cancelling work ID 43f383ec-0d7f-4ff0-9ede-6b490c066348
D/WM-Processor: Processor 121695ab-6119-4a92-9123-e40c27d64b2c executed; reschedule = false
D/WM-SystemJobService: 121695ab-6119-4a92-9123-e40c27d64b2c executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID 121695ab-6119-4a92-9123-e40c27d64b2cJob ID 2
D/WM-SystemJobScheduler: Scheduling work ID 794ef5fd-b110-493a-bf10-6af280ecb785Job ID 3
D/WM-GreedyScheduler: Starting tracking for 794ef5fd-b110-493a-bf10-6af280ecb785
I/APNullCleanupAlgorithm: performCleanup: Not removing anything
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=794ef5fd-b110-493a-bf10-6af280ecb785, generation=0)
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=0bb9d211-524d-491a-8f74-333fc0a61511, tags={ de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker } ]
D/WM-Processor: Processor 0bb9d211-524d-491a-8f74-333fc0a61511 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=0bb9d211-524d-491a-8f74-333fc0a61511, generation=0)
D/WM-GreedyScheduler: Cancelling work ID 121695ab-6119-4a92-9123-e40c27d64b2c
D/WM-SystemJobService: 0bb9d211-524d-491a-8f74-333fc0a61511 executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID 0bb9d211-524d-491a-8f74-333fc0a61511Job ID 0
D/WM-GreedyScheduler: Starting tracking for 794ef5fd-b110-493a-bf10-6af280ecb785
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=794ef5fd-b110-493a-bf10-6af280ecb785, generation=0)
D/WM-GreedyScheduler: Cancelling work ID 0bb9d211-524d-491a-8f74-333fc0a61511
D/WM-GreedyScheduler: Starting tracking for 794ef5fd-b110-493a-bf10-6af280ecb785
D/WM-NetworkStateTracker: Unregistering network callback
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.sync.service.SyncService
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=794ef5fd-b110-493a-bf10-6af280ecb785, generation=0)
D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@73877e19
D/WM-Processor: Work WorkGenerationalId(workSpecId=794ef5fd-b110-493a-bf10-6af280ecb785, generation=0) is already enqueued for processing
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=794ef5fd-b110-493a-bf10-6af280ecb785, tags={ de.danoeh.antennapod.net.sync.service.SyncService } ]
D/WM-Processor: Processor 794ef5fd-b110-493a-bf10-6af280ecb785 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=794ef5fd-b110-493a-bf10-6af280ecb785, generation=0)
D/WM-SystemJobService: 794ef5fd-b110-493a-bf10-6af280ecb785 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 794ef5fd-b110-493a-bf10-6af280ecb785
D/WM-NetworkStateTracker: Unregistering network callback
droid: 1 widget provider(s) drawing their iPhone widgets
D/PlayerWidget: Widget enabled
D/PlayerWidget: onUpdate() called with: context = [de.danoeh.antennapod.PodcastApp@d1a10ac], appWidgetManager = [android.appwidget.AppWidgetManager@6fca2a8f], appWidgetIds = [[10, 11, 12]]
D/WM-SystemJobScheduler: Scheduling work ID e06b38d0-4f40-40cf-8a44-8dd864b07d9aJob ID 4
D/WM-GreedyScheduler: Starting work for e06b38d0-4f40-40cf-8a44-8dd864b07d9a
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=e06b38d0-4f40-40cf-8a44-8dd864b07d9a, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID e0d90c35-4b5f-463a-9f3b-3e5401af6392Job ID 5
D/WM-Processor: Processor cancelling e06b38d0-4f40-40cf-8a44-8dd864b07d9a
D/WM-Processor: WorkerWrapper could not be found for e06b38d0-4f40-40cf-8a44-8dd864b07d9a
D/WM-GreedyScheduler: Cancelling work ID e06b38d0-4f40-40cf-8a44-8dd864b07d9a
D/WM-SystemJobScheduler: Scheduling work ID e042ea0a-1948-4d30-bd9e-51e37d7c0808Job ID 6
D/WM-GreedyScheduler: Starting work for e042ea0a-1948-4d30-bd9e-51e37d7c0808
D/WM-Processor: Processor cancelling e0d90c35-4b5f-463a-9f3b-3e5401af6392
D/WM-Processor: WorkerWrapper could not be found for e0d90c35-4b5f-463a-9f3b-3e5401af6392
D/WM-GreedyScheduler: Cancelling work ID e0d90c35-4b5f-463a-9f3b-3e5401af6392
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=e042ea0a-1948-4d30-bd9e-51e37d7c0808, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID fcee6543-c7f1-498b-80d9-7aeb1e6b054dJob ID 7
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=e06b38d0-4f40-40cf-8a44-8dd864b07d9a, generation=0)
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=e06b38d0-4f40-40cf-8a44-8dd864b07d9a, generation=0)
D/WM-StopWorkRunnable: StopWorkRunnable for e06b38d0-4f40-40cf-8a44-8dd864b07d9a; Processor.stopWork = false
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=e042ea0a-1948-4d30-bd9e-51e37d7c0808, generation=0)
D/WM-SystemJobService: e06b38d0-4f40-40cf-8a44-8dd864b07d9a executed on JobScheduler
D/WM-Processor: Work WorkGenerationalId(workSpecId=e042ea0a-1948-4d30-bd9e-51e37d7c0808, generation=0) is already enqueued for processing
D/WM-SystemJobService: e06b38d0-4f40-40cf-8a44-8dd864b07d9a executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID e06b38d0-4f40-40cf-8a44-8dd864b07d9a
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker
D/WM-GreedyScheduler: Cancelling work ID e06b38d0-4f40-40cf-8a44-8dd864b07d9a
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=e042ea0a-1948-4d30-bd9e-51e37d7c0808, tags={ de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker } ]
D/WM-Processor: Processor e042ea0a-1948-4d30-bd9e-51e37d7c0808 executed; reschedule = false
D/WM-SystemJobService: e042ea0a-1948-4d30-bd9e-51e37d7c0808 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID e042ea0a-1948-4d30-bd9e-51e37d7c0808
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-small drawn 510x510 px, 2 place(s) to tap, in 104 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-medium drawn 1092x510 px, 2 place(s) to tap, in 26 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-large drawn 1092x1146 px, 2 place(s) to tap, in 51 ms
D/ProfileInstaller: Installing profile for de.danoeh.antennapod
```
