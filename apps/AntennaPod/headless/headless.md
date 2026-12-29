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
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID f32d2245-5e22-4cbd-97b9-99f75759b469Job ID 0
D/WM-GreedyScheduler: Starting tracking for f32d2245-5e22-4cbd-97b9-99f75759b469
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=f32d2245-5e22-4cbd-97b9-99f75759b469, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=f32d2245-5e22-4cbd-97b9-99f75759b469, generation=0)
D/NavDrawerFragment: saveLastNavFragment(tag: HomeFragment)
D/MainActivity: loadFragment(tag: HomeFragment, args: null)
D/WM-SystemJobScheduler: Scheduling work ID 4feba5c8-2cab-486c-ab09-94012a76def6Job ID 1
D/WM-SystemJobScheduler: Scheduling work ID 911cda8b-182f-4bfd-a387-54589bbf912eJob ID 2
D/WM-GreedyScheduler: Starting work for 911cda8b-182f-4bfd-a387-54589bbf912e
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=911cda8b-182f-4bfd-a387-54589bbf912e, generation=0)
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
D/ApGlideModule: Free space on cache dir: 112850812928, using image cache size: 262144000
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=f32d2245-5e22-4cbd-97b9-99f75759b469, generation=0)
D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@6d91790b
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=f32d2245-5e22-4cbd-97b9-99f75759b469, generation=0) is already enqueued for processing
D/DBReader: Extracting Feedlist
D/DBReader: Extracting Feedlist
D/AutoDownloadManager: autodownloadUndownloadedItems
D/DownloadAlgorithm: Performing auto-dl of undownloaded episodes
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=911cda8b-182f-4bfd-a387-54589bbf912e, generation=0)
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker
D/WM-Processor: Processor cancelling 4feba5c8-2cab-486c-ab09-94012a76def6
D/WM-Processor: WorkerWrapper could not be found for 4feba5c8-2cab-486c-ab09-94012a76def6
D/WM-GreedyScheduler: Cancelling work ID 4feba5c8-2cab-486c-ab09-94012a76def6
D/WM-SystemJobScheduler: Scheduling work ID 51e64066-50f2-412f-982f-60a9f744c232Job ID 3
D/WM-GreedyScheduler: Starting tracking for 51e64066-50f2-412f-982f-60a9f744c232
D/WM-Processor: Work WorkGenerationalId(workSpecId=911cda8b-182f-4bfd-a387-54589bbf912e, generation=0) is already enqueued for processing
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=51e64066-50f2-412f-982f-60a9f744c232, generation=0)
I/APNullCleanupAlgorithm: performCleanup: Not removing anything
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=51e64066-50f2-412f-982f-60a9f744c232, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=51e64066-50f2-412f-982f-60a9f744c232, generation=0)
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=f32d2245-5e22-4cbd-97b9-99f75759b469, tags={ de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker } ]
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.sync.service.SyncService
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=911cda8b-182f-4bfd-a387-54589bbf912e, tags={ de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker } ]
D/WM-Processor: Processor f32d2245-5e22-4cbd-97b9-99f75759b469 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=f32d2245-5e22-4cbd-97b9-99f75759b469, generation=0)
D/WM-SystemJobService: f32d2245-5e22-4cbd-97b9-99f75759b469 executed on JobScheduler
D/WM-Processor: Work WorkGenerationalId(workSpecId=51e64066-50f2-412f-982f-60a9f744c232, generation=0) is already enqueued for processing
D/WM-Processor: Processor 911cda8b-182f-4bfd-a387-54589bbf912e executed; reschedule = false
D/WM-SystemJobService: 911cda8b-182f-4bfd-a387-54589bbf912e executed on JobScheduler
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=51e64066-50f2-412f-982f-60a9f744c232, tags={ de.danoeh.antennapod.net.sync.service.SyncService } ]
D/WM-GreedyScheduler: Cancelling work ID f32d2245-5e22-4cbd-97b9-99f75759b469
D/WM-Processor: Processor 51e64066-50f2-412f-982f-60a9f744c232 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=51e64066-50f2-412f-982f-60a9f744c232, generation=0)
D/WM-SystemJobService: 51e64066-50f2-412f-982f-60a9f744c232 executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID f32d2245-5e22-4cbd-97b9-99f75759b469Job ID 0
D/WM-SystemJobScheduler: Scheduling work ID 911cda8b-182f-4bfd-a387-54589bbf912eJob ID 2
D/WM-GreedyScheduler: Cancelling work ID 911cda8b-182f-4bfd-a387-54589bbf912e
D/WM-GreedyScheduler: Cancelling work ID 51e64066-50f2-412f-982f-60a9f744c232
D/WM-NetworkStateTracker: Unregistering network callback
droid: 1 widget provider(s) drawing their iPhone widgets
D/PlayerWidget: Widget enabled
D/PlayerWidget: onUpdate() called with: context = [de.danoeh.antennapod.PodcastApp@69504ae9], appWidgetManager = [android.appwidget.AppWidgetManager@13a37e2a], appWidgetIds = [[10, 11, 12]]
D/WM-SystemJobScheduler: Scheduling work ID 8a895ed9-70f9-4e93-a0ad-3a3326ee1f9cJob ID 4
D/WM-GreedyScheduler: Starting work for 8a895ed9-70f9-4e93-a0ad-3a3326ee1f9c
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=8a895ed9-70f9-4e93-a0ad-3a3326ee1f9c, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID b1515240-e76a-48ae-9c3b-68f3def01122Job ID 5
D/WM-Processor: Processor cancelling 8a895ed9-70f9-4e93-a0ad-3a3326ee1f9c
D/WM-Processor: WorkerWrapper could not be found for 8a895ed9-70f9-4e93-a0ad-3a3326ee1f9c
D/WM-GreedyScheduler: Cancelling work ID 8a895ed9-70f9-4e93-a0ad-3a3326ee1f9c
D/WM-SystemJobScheduler: Scheduling work ID 695a1d32-ecda-4978-b11d-84e5d6f3fa2bJob ID 6
D/WM-GreedyScheduler: Starting work for 695a1d32-ecda-4978-b11d-84e5d6f3fa2b
D/WM-Processor: Processor cancelling b1515240-e76a-48ae-9c3b-68f3def01122
D/WM-Processor: WorkerWrapper could not be found for b1515240-e76a-48ae-9c3b-68f3def01122
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=695a1d32-ecda-4978-b11d-84e5d6f3fa2b, generation=0)
D/WM-GreedyScheduler: Cancelling work ID b1515240-e76a-48ae-9c3b-68f3def01122
D/WM-SystemJobScheduler: Scheduling work ID 90ddc71f-f3e3-49e6-bab4-d83eebc10e7bJob ID 7
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=8a895ed9-70f9-4e93-a0ad-3a3326ee1f9c, generation=0)
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=8a895ed9-70f9-4e93-a0ad-3a3326ee1f9c, generation=0)
D/WM-StopWorkRunnable: StopWorkRunnable for 8a895ed9-70f9-4e93-a0ad-3a3326ee1f9c; Processor.stopWork = false
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=695a1d32-ecda-4978-b11d-84e5d6f3fa2b, generation=0)
D/WM-SystemJobService: 8a895ed9-70f9-4e93-a0ad-3a3326ee1f9c executed on JobScheduler
D/WM-SystemJobService: 8a895ed9-70f9-4e93-a0ad-3a3326ee1f9c executed on JobScheduler
D/WM-Processor: Work WorkGenerationalId(workSpecId=695a1d32-ecda-4978-b11d-84e5d6f3fa2b, generation=0) is already enqueued for processing
D/WM-GreedyScheduler: Cancelling work ID 8a895ed9-70f9-4e93-a0ad-3a3326ee1f9c
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker
D/WM-GreedyScheduler: Cancelling work ID 8a895ed9-70f9-4e93-a0ad-3a3326ee1f9c
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=695a1d32-ecda-4978-b11d-84e5d6f3fa2b, tags={ de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker } ]
D/WM-Processor: Processor 695a1d32-ecda-4978-b11d-84e5d6f3fa2b executed; reschedule = false
D/WM-SystemJobService: 695a1d32-ecda-4978-b11d-84e5d6f3fa2b executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 695a1d32-ecda-4978-b11d-84e5d6f3fa2b
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-small drawn 510x510 px, 2 place(s) to tap, in 87 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-medium drawn 1092x510 px, 2 place(s) to tap, in 29 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-large drawn 1092x1146 px, 2 place(s) to tap, in 52 ms
D/ProfileInstaller: Installing profile for de.danoeh.antennapod
```
