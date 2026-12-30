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
- full relayout: 0.8 ms, 119 views measured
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
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID 4620ee65-f2a6-4ba4-8afa-1d8df10c0fc7Job ID 0
D/WM-GreedyScheduler: Starting tracking for 4620ee65-f2a6-4ba4-8afa-1d8df10c0fc7
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=4620ee65-f2a6-4ba4-8afa-1d8df10c0fc7, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=4620ee65-f2a6-4ba4-8afa-1d8df10c0fc7, generation=0)
D/NavDrawerFragment: saveLastNavFragment(tag: HomeFragment)
D/MainActivity: loadFragment(tag: HomeFragment, args: null)
D/WM-SystemJobScheduler: Scheduling work ID 4dd134ed-8f05-4e3c-8e04-eea4ee8fecc8Job ID 1
D/WM-SystemJobScheduler: Scheduling work ID ec1501f6-30e1-42c9-802e-65bb625fef7dJob ID 2
D/WM-GreedyScheduler: Starting work for ec1501f6-30e1-42c9-802e-65bb625fef7d
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=ec1501f6-30e1-42c9-802e-65bb625fef7d, generation=0)
droid: line height -1 px, spacing +-49.0 x1.0 for 42.0 px text ignored (lines would overlap)
java.lang.Throwable
	at android.widget.TextView.lab$lineExtra(TextView.java:318)
	at android.widget.TextView.lab$pushStyle(TextView.java:136)
	at android.widget.TextView.lab$initNative(TextView.java:132)
	at android.view.View.nv(View.java:225)
	at android.view.ViewGroup.lab$addViewInner(ViewGroup.java:116)
	at android.view.ViewGroup.addView(ViewGroup.java:106)
	at android.view.ViewGroup.addView(ViewGroup.java:105)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:151)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:148)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:148)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:148)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:127)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:109)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:89)
	at de.danoeh.antennapod.databinding.HomeSectionEchoBinding.inflate(Unknown Source)
	at de.danoeh.antennapod.databinding.HomeSectionEchoBinding.inflate(Unknown Source)
	at de.danoeh.antennapod.ui.screen.home.sections.EchoSection.onCreateView(Unknown Source)
	at androidx.fragment.app.Fragment.performCreateView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.f(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.k(Unknown Source)
	at androidx.fragment.app.FragmentManager.B(Unknown Source)
	at androidx.fragment.app.FragmentManager.P(Unknown Source)
	at androidx.fragment.app.FragmentManager.z(Unknown Source)
	at androidx.fragment.app.FragmentManager.u(Unknown Source)
	at androidx.fragment.app.Fragment.performViewCreated(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.f(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.k(Unknown Source)
	at androidx.fragment.app.FragmentManager.K(Unknown Source)
	at androidx.fragment.app.FragmentManager.u(Unknown Source)
	at androidx.fragment.app.FragmentActivity.onStart(Unknown Source)
	at androidx.appcompat.app.AppCompatActivity.onStart(Unknown Source)
	at de.danoeh.antennapod.activity.MainActivity.onStart(Unknown Source)
	at android.app.Activity.lab$start(Activity.java:121)
	at android.app.Activity.performResume(Activity.java:127)
	at android.app.Activity.performCreate(Activity.java:114)
	at lab.droid.Droid$14.run(Droid.java:369)
	at lab.droid.Droid.guard(Droid.java:528)
	at lab.droid.Droid.create(Droid.java:352)
	at lab.droid.Droid$13.run(Droid.java:310)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:140)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:70)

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
D/ApGlideModule: Free space on cache dir: 91718221824, using image cache size: 262144000
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=4620ee65-f2a6-4ba4-8afa-1d8df10c0fc7, generation=0)
D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@25b865b5
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=4620ee65-f2a6-4ba4-8afa-1d8df10c0fc7, generation=0) is already enqueued for processing
D/DBReader: Extracting Feedlist
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=ec1501f6-30e1-42c9-802e-65bb625fef7d, generation=0)
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=ec1501f6-30e1-42c9-802e-65bb625fef7d, generation=0) is already enqueued for processing
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=ec1501f6-30e1-42c9-802e-65bb625fef7d, tags={ de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker } ]
headless: live activity 2131362520 Refreshing podcasts / 0 downloads left
D/DBReader: Extracting Feedlist
D/AutoDownloadManager: autodownloadUndownloadedItems
headless: live activity 2131362520 ended
D/DownloadAlgorithm: Performing auto-dl of undownloaded episodes
D/WM-Processor: Processor cancelling 4dd134ed-8f05-4e3c-8e04-eea4ee8fecc8
D/WM-Processor: WorkerWrapper could not be found for 4dd134ed-8f05-4e3c-8e04-eea4ee8fecc8
D/WM-GreedyScheduler: Cancelling work ID 4dd134ed-8f05-4e3c-8e04-eea4ee8fecc8
D/WM-SystemJobScheduler: Scheduling work ID ec1501f6-30e1-42c9-802e-65bb625fef7dJob ID 2
D/WM-SystemJobScheduler: Scheduling work ID 89b73fc3-ba8a-47e8-8c5b-0501415d20feJob ID 3
D/WM-GreedyScheduler: Starting tracking for 89b73fc3-ba8a-47e8-8c5b-0501415d20fe
D/WM-Processor: Processor ec1501f6-30e1-42c9-802e-65bb625fef7d executed; reschedule = false
D/WM-SystemJobService: ec1501f6-30e1-42c9-802e-65bb625fef7d executed on JobScheduler
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=89b73fc3-ba8a-47e8-8c5b-0501415d20fe, generation=0)
I/APNullCleanupAlgorithm: performCleanup: Not removing anything
D/WM-GreedyScheduler: Cancelling work ID ec1501f6-30e1-42c9-802e-65bb625fef7d
D/WM-GreedyScheduler: Starting tracking for 89b73fc3-ba8a-47e8-8c5b-0501415d20fe
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=4620ee65-f2a6-4ba4-8afa-1d8df10c0fc7, tags={ de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker } ]
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=89b73fc3-ba8a-47e8-8c5b-0501415d20fe, generation=0)
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=89b73fc3-ba8a-47e8-8c5b-0501415d20fe, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=89b73fc3-ba8a-47e8-8c5b-0501415d20fe, generation=0) is already enqueued for processing
D/WM-Processor: Processor 4620ee65-f2a6-4ba4-8afa-1d8df10c0fc7 executed; reschedule = false
D/WM-GreedyScheduler: Cancelling work ID 4620ee65-f2a6-4ba4-8afa-1d8df10c0fc7
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=4620ee65-f2a6-4ba4-8afa-1d8df10c0fc7, generation=0)
D/WM-SystemJobService: 4620ee65-f2a6-4ba4-8afa-1d8df10c0fc7 executed on JobScheduler
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.sync.service.SyncService
D/WM-SystemJobScheduler: Scheduling work ID 4620ee65-f2a6-4ba4-8afa-1d8df10c0fc7Job ID 0
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=89b73fc3-ba8a-47e8-8c5b-0501415d20fe, tags={ de.danoeh.antennapod.net.sync.service.SyncService } ]
D/WM-Processor: Processor 89b73fc3-ba8a-47e8-8c5b-0501415d20fe executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=89b73fc3-ba8a-47e8-8c5b-0501415d20fe, generation=0)
D/WM-GreedyScheduler: Cancelling work ID 89b73fc3-ba8a-47e8-8c5b-0501415d20fe
D/WM-SystemJobService: 89b73fc3-ba8a-47e8-8c5b-0501415d20fe executed on JobScheduler
D/WM-NetworkStateTracker: Unregistering network callback
droid: 1 widget provider(s) drawing their iPhone widgets
D/PlayerWidget: Widget enabled
D/PlayerWidget: onUpdate() called with: context = [de.danoeh.antennapod.PodcastApp@38548b19], appWidgetManager = [android.appwidget.AppWidgetManager@41aaedaa], appWidgetIds = [[10, 11, 12]]
D/WM-SystemJobScheduler: Scheduling work ID ea973f38-328c-4ffa-b301-291afbcb1455Job ID 4
D/WM-GreedyScheduler: Starting work for ea973f38-328c-4ffa-b301-291afbcb1455
D/WM-SystemJobScheduler: Scheduling work ID a2bb90eb-7efe-4438-a3d5-dde8f06b3dcaJob ID 5
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=ea973f38-328c-4ffa-b301-291afbcb1455, generation=0)
D/WM-Processor: Processor cancelling ea973f38-328c-4ffa-b301-291afbcb1455
D/WM-Processor: WorkerWrapper could not be found for ea973f38-328c-4ffa-b301-291afbcb1455
D/WM-GreedyScheduler: Cancelling work ID ea973f38-328c-4ffa-b301-291afbcb1455
D/WM-SystemJobScheduler: Scheduling work ID f5fea1d0-d7b3-4dfd-940c-31b03db265d2Job ID 6
D/WM-GreedyScheduler: Starting work for f5fea1d0-d7b3-4dfd-940c-31b03db265d2
D/WM-Processor: Processor cancelling a2bb90eb-7efe-4438-a3d5-dde8f06b3dca
D/WM-Processor: WorkerWrapper could not be found for a2bb90eb-7efe-4438-a3d5-dde8f06b3dca
D/WM-GreedyScheduler: Cancelling work ID a2bb90eb-7efe-4438-a3d5-dde8f06b3dca
D/WM-SystemJobScheduler: Scheduling work ID 0bdf9d52-6b9a-4e57-ae64-fab1a064d499Job ID 7
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=ea973f38-328c-4ffa-b301-291afbcb1455, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=f5fea1d0-d7b3-4dfd-940c-31b03db265d2, generation=0)
D/WM-SystemJobService: ea973f38-328c-4ffa-b301-291afbcb1455 executed on JobScheduler
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=ea973f38-328c-4ffa-b301-291afbcb1455, generation=0)
D/WM-StopWorkRunnable: StopWorkRunnable for ea973f38-328c-4ffa-b301-291afbcb1455; Processor.stopWork = false
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=f5fea1d0-d7b3-4dfd-940c-31b03db265d2, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=f5fea1d0-d7b3-4dfd-940c-31b03db265d2, generation=0) is already enqueued for processing
D/WM-GreedyScheduler: Cancelling work ID ea973f38-328c-4ffa-b301-291afbcb1455
D/WM-SystemJobService: ea973f38-328c-4ffa-b301-291afbcb1455 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID ea973f38-328c-4ffa-b301-291afbcb1455
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=f5fea1d0-d7b3-4dfd-940c-31b03db265d2, tags={ de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker } ]
D/WM-Processor: Processor f5fea1d0-d7b3-4dfd-940c-31b03db265d2 executed; reschedule = false
D/WM-SystemJobService: f5fea1d0-d7b3-4dfd-940c-31b03db265d2 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID f5fea1d0-d7b3-4dfd-940c-31b03db265d2
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-small drawn 510x510 px, 2 place(s) to tap, in 86 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-medium drawn 1092x510 px, 2 place(s) to tap, in 30 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-large drawn 1092x1146 px, 2 place(s) to tap, in 44 ms
D/ProfileInstaller: Installing profile for de.danoeh.antennapod
```
