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
- full relayout: 0.8 ms, 119 views measured
- one-view relayout: 0.09 ms, 11 views measured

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
D/WM-SystemJobScheduler: Scheduling work ID b511b54a-853e-4546-b7ae-2ceb6fb766feJob ID 0
D/WM-GreedyScheduler: Starting tracking for b511b54a-853e-4546-b7ae-2ceb6fb766fe
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=b511b54a-853e-4546-b7ae-2ceb6fb766fe, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=b511b54a-853e-4546-b7ae-2ceb6fb766fe, generation=0)
D/NavDrawerFragment: saveLastNavFragment(tag: HomeFragment)
D/MainActivity: loadFragment(tag: HomeFragment, args: null)
D/WM-SystemJobScheduler: Scheduling work ID 64251999-64d9-4de7-8683-839c9cbf3f92Job ID 1
D/WM-SystemJobScheduler: Scheduling work ID 8df5d787-b56a-4619-b15c-54559977f2bbJob ID 2
D/WM-GreedyScheduler: Starting work for 8df5d787-b56a-4619-b15c-54559977f2bb
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=8df5d787-b56a-4619-b15c-54559977f2bb, generation=0)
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
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=b511b54a-853e-4546-b7ae-2ceb6fb766fe, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=b511b54a-853e-4546-b7ae-2ceb6fb766fe, generation=0) is already enqueued for processing
D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@25b865b5
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker
D/DBReader: Extracting Feedlist
headless: live activity 2131362520 Refreshing podcasts / 0 downloads left
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=8df5d787-b56a-4619-b15c-54559977f2bb, generation=0)
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=8df5d787-b56a-4619-b15c-54559977f2bb, generation=0) is already enqueued for processing
D/DBReader: Extracting Feedlist
D/AutoDownloadManager: autodownloadUndownloadedItems
headless: live activity 2131362520 ended
D/WM-Processor: Processor cancelling 64251999-64d9-4de7-8683-839c9cbf3f92
D/WM-Processor: WorkerWrapper could not be found for 64251999-64d9-4de7-8683-839c9cbf3f92
D/DownloadAlgorithm: Performing auto-dl of undownloaded episodes
D/WM-GreedyScheduler: Cancelling work ID 64251999-64d9-4de7-8683-839c9cbf3f92
D/WM-SystemJobScheduler: Scheduling work ID caa8b902-5bc5-4bb0-b7dd-9cd9287a1c9cJob ID 3
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=caa8b902-5bc5-4bb0-b7dd-9cd9287a1c9c, generation=0)
D/WM-GreedyScheduler: Starting tracking for caa8b902-5bc5-4bb0-b7dd-9cd9287a1c9c
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=b511b54a-853e-4546-b7ae-2ceb6fb766fe, tags={ de.danoeh.antennapod.net.download.service.feed.FeedUpdateWorker } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=8df5d787-b56a-4619-b15c-54559977f2bb, tags={ de.danoeh.antennapod.storage.databasemaintenanceservice.DatabaseMaintenanceWorker } ]
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=caa8b902-5bc5-4bb0-b7dd-9cd9287a1c9c, generation=0)
I/APNullCleanupAlgorithm: performCleanup: Not removing anything
D/WM-Processor: Processor b511b54a-853e-4546-b7ae-2ceb6fb766fe executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=b511b54a-853e-4546-b7ae-2ceb6fb766fe, generation=0)
D/WM-SystemJobService: b511b54a-853e-4546-b7ae-2ceb6fb766fe executed on JobScheduler
D/WM-Processor: Processor 8df5d787-b56a-4619-b15c-54559977f2bb executed; reschedule = false
D/WM-SystemJobService: 8df5d787-b56a-4619-b15c-54559977f2bb executed on JobScheduler
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.net.sync.service.SyncService
D/WM-GreedyScheduler: Cancelling work ID b511b54a-853e-4546-b7ae-2ceb6fb766fe
D/WM-SystemJobScheduler: Scheduling work ID b511b54a-853e-4546-b7ae-2ceb6fb766feJob ID 0
D/WM-SystemJobScheduler: Scheduling work ID 8df5d787-b56a-4619-b15c-54559977f2bbJob ID 2
D/WM-GreedyScheduler: Cancelling work ID 8df5d787-b56a-4619-b15c-54559977f2bb
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=caa8b902-5bc5-4bb0-b7dd-9cd9287a1c9c, tags={ de.danoeh.antennapod.net.sync.service.SyncService } ]
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=caa8b902-5bc5-4bb0-b7dd-9cd9287a1c9c, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=caa8b902-5bc5-4bb0-b7dd-9cd9287a1c9c, generation=0) is already enqueued for processing
D/WM-Processor: Processor caa8b902-5bc5-4bb0-b7dd-9cd9287a1c9c executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=caa8b902-5bc5-4bb0-b7dd-9cd9287a1c9c, generation=0)
D/WM-SystemJobService: caa8b902-5bc5-4bb0-b7dd-9cd9287a1c9c executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID caa8b902-5bc5-4bb0-b7dd-9cd9287a1c9c
D/WM-NetworkStateTracker: Unregistering network callback
droid: 1 widget provider(s) drawing their iPhone widgets
D/PlayerWidget: Widget enabled
D/PlayerWidget: onUpdate() called with: context = [de.danoeh.antennapod.PodcastApp@4443ef6f], appWidgetManager = [android.appwidget.AppWidgetManager@7e46d648], appWidgetIds = [[10, 11, 12]]
D/WM-SystemJobScheduler: Scheduling work ID 570ea97e-e9de-4372-8217-6e296d35ebd6Job ID 4
D/WM-GreedyScheduler: Starting work for 570ea97e-e9de-4372-8217-6e296d35ebd6
D/WM-SystemJobScheduler: Scheduling work ID 21d42694-7c51-4939-8589-64dd4c3cdc9eJob ID 5
D/WM-Processor: Processor cancelling 570ea97e-e9de-4372-8217-6e296d35ebd6
D/WM-Processor: WorkerWrapper could not be found for 570ea97e-e9de-4372-8217-6e296d35ebd6
D/WM-GreedyScheduler: Cancelling work ID 570ea97e-e9de-4372-8217-6e296d35ebd6
D/WM-SystemJobScheduler: Scheduling work ID 2d91f940-ec1d-4dec-be4e-32ce4beccac3Job ID 6
D/WM-GreedyScheduler: Starting work for 2d91f940-ec1d-4dec-be4e-32ce4beccac3
D/WM-Processor: Processor cancelling 21d42694-7c51-4939-8589-64dd4c3cdc9e
D/WM-Processor: WorkerWrapper could not be found for 21d42694-7c51-4939-8589-64dd4c3cdc9e
D/WM-GreedyScheduler: Cancelling work ID 21d42694-7c51-4939-8589-64dd4c3cdc9e
D/WM-SystemJobScheduler: Scheduling work ID cd9c043f-0dfd-4ba8-9ba6-ffe132eacf31Job ID 7
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=570ea97e-e9de-4372-8217-6e296d35ebd6, generation=0)
D/WM-StopWorkRunnable: StopWorkRunnable for 570ea97e-e9de-4372-8217-6e296d35ebd6; Processor.stopWork = false
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=2d91f940-ec1d-4dec-be4e-32ce4beccac3, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=2d91f940-ec1d-4dec-be4e-32ce4beccac3, generation=0)
D/WM-SystemJobService: 570ea97e-e9de-4372-8217-6e296d35ebd6 executed on JobScheduler
D/WM-Processor: Work WorkGenerationalId(workSpecId=2d91f940-ec1d-4dec-be4e-32ce4beccac3, generation=0) is already enqueued for processing
D/WM-GreedyScheduler: Cancelling work ID 570ea97e-e9de-4372-8217-6e296d35ebd6
D/WM-WorkerWrapper: Starting work for de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=2d91f940-ec1d-4dec-be4e-32ce4beccac3, tags={ de.danoeh.antennapod.ui.widget.WidgetUpdaterWorker } ]
D/WM-Processor: Processor 2d91f940-ec1d-4dec-be4e-32ce4beccac3 executed; reschedule = false
D/WM-SystemJobService: 2d91f940-ec1d-4dec-be4e-32ce4beccac3 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 2d91f940-ec1d-4dec-be4e-32ce4beccac3
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-small drawn 510x510 px, 2 place(s) to tap, in 78 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-medium drawn 1092x510 px, 2 place(s) to tap, in 31 ms
droid: widget de_danoeh_antennapod_ui_widget_PlayerWidget-large drawn 1092x1146 px, 2 place(s) to tap, in 56 ms
D/ProfileInstaller: Installing profile for de.danoeh.antennapod
```
