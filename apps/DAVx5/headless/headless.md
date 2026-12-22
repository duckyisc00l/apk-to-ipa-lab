SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 2 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.os.PowerManager.isLowPowerStandbyEnabled()
- android.os.PowerManager.isDeviceLightIdleMode()
- android.widget.RemoteViews.setViewOutlinePreferredRadius()

## Exploring (taps on the app's screens)
- tap 'Your data. Your choice.' -> nothing changed
- tap 'Take control.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.07 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 20.0 ms, worst 20.0 ms over 2 taps
- frame rate after taps: 60.0 fps (0 of 180 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start at.bitfire.davdroid density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/com.davx5.ose.App: Logging using LogManager at.bitfire.davdroid.log.LogManager@33c911a1
I/.davdroid.log.LogManager: Verbose logging = false; log to file = false
D/com.davx5.ose.App: Running startup action: at.bitfire.davdroid.startup.CrashHandlerSetup@609cd4d8
I/.davdroid.startup.CrashHandlerSetup: Setting uncaught exception handler: com.davx5.ose.DebugInfoCrashHandler
D/com.davx5.ose.App: Running startup action: at.bitfire.davdroid.startup.StrictModeSetup@13b6aecc
D/com.davx5.ose.App: Running startup action: at.bitfire.davdroid.startup.AppCompatThemeSetup@bccb269
I/.davdroid.settings.SettingsManager: Loading settings provider: at.bitfire.davdroid.settings.SharedPreferencesProvider
I/.davdroid.settings.SettingsManager: Loading settings provider: at.bitfire.davdroid.settings.DefaultsProvider
I/.davdroid.settings.SettingsManager: Changed settings are handled by at.bitfire.davdroid.settings.SharedPreferencesProvider@7b02881e
D/.davdroid.settings.SettingsManager: Looking up setting preferred_theme
D/.davdroid.settings.SettingsManager: Looked up setting preferred_theme -> no result
D/com.davx5.ose.App: Running startup action: at.bitfire.davdroid.startup.TasksAppWatcher@158a8276
I/.davdroid.startup.TasksAppWatcher: Watching for package changes in order to detect tasks app changes
D/com.davx5.ose.App: Running startup action: at.bitfire.davdroid.startup.DynamicShortcutsAction@17f7cd29
D/com.davx5.ose.App: Running startup action: at.bitfire.davdroid.startup.AppCompatThemeSetup@7d8704ef
D/io.ktor.util.DeflaterKt: Registering broadcast receiver for IntentFilter IntentFilter{actions=[android.intent.action.PACKAGE_ADDED, android.intent.action.PACKAGE_CHANGED, android.intent.action.PACKAGE_REMOVED] schemes=[package]} (flags=null)
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/.davdroid.settings.SettingsManager: Looking up setting preferred_tasks_provider
D/.davdroid.settings.SettingsManager: Looked up setting preferred_tasks_provider -> no result
I/coil3.disk.DiskLruCache: App launched or package (un)installed; current tasks provider = null
I/coil3.disk.DiskLruCache: Selecting new tasks provider: null
I/.davdroid.sync.TasksAppManager: Selecting tasks app: null
D/.davdroid.settings.SettingsManager: Trying to write setting preferred_tasks_provider = null
D/.davdroid.settings.SharedPreferencesProvider: Removing setting preferred_tasks_provider
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID 4a1df330-4f8d-45b5-aee6-1c730e203192 (at.bitfire.davdroid.sync.account.AccountsCleanupWorker), Job ID 0
D/WM-GreedyScheduler: Starting work for 4a1df330-4f8d-45b5-aee6-1c730e203192
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=4a1df330-4f8d-45b5-aee6-1c730e203192, generation=0)
D/coil3.RealImageLoader: Intro page at.bitfire.davdroid.ui.intro.WelcomePage policy = SHOW_ONLY_WITH_OTHERS
D/.davdroid.settings.SettingsManager: Looking up setting preferred_tasks_provider
D/.davdroid.settings.SettingsManager: Looked up setting preferred_tasks_provider -> no result
D/.davdroid.settings.SettingsManager: Looking up setting hint_OpenTasksNotInstalled
D/.davdroid.settings.SettingsManager: Looked up setting hint_OpenTasksNotInstalled -> no result
D/coil3.RealImageLoader: Intro page at.bitfire.davdroid.ui.intro.TasksIntroPage policy = SHOW_ALWAYS
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/io.ktor.util.DeflaterKt: Registering broadcast receiver for IntentFilter IntentFilter{actions=[android.os.action.POWER_SAVE_MODE_CHANGED]} (flags=null)
D/io.ktor.util.DeflaterKt: Registering broadcast receiver for IntentFilter IntentFilter{actions=[android.net.conn.RESTRICT_BACKGROUND_CHANGED]} (flags=null)
D/io.ktor.util.DeflaterKt: Registering broadcast receiver for IntentFilter IntentFilter{actions=[android.intent.action.DEVICE_STORAGE_LOW, android.intent.action.DEVICE_STORAGE_OK]} (flags=null)
D/io.ktor.util.DeflaterKt: Registering broadcast receiver for IntentFilter IntentFilter{actions=[android.intent.action.PACKAGE_ADDED, android.intent.action.PACKAGE_CHANGED, android.intent.action.PACKAGE_REMOVED] schemes=[package]} (flags=null)
D/io.ktor.util.DeflaterKt: Registering broadcast receiver for IntentFilter IntentFilter{actions=[android.intent.action.PACKAGE_ADDED, android.intent.action.PACKAGE_CHANGED, android.intent.action.PACKAGE_REMOVED] schemes=[package]} (flags=null)
D/.davdroid.settings.SettingsManager: Looking up setting max_accounts
D/.davdroid.settings.SettingsManager: Looked up setting max_accounts -> no result
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=4a1df330-4f8d-45b5-aee6-1c730e203192, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=4a1df330-4f8d-45b5-aee6-1c730e203192, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for at.bitfire.davdroid.sync.account.AccountsCleanupWorker
I/.davdroid.sync.account.AccountsCleanupWorker: Cleaning up accounts. Currently existing accounts: 
D/.davdroid.settings.SettingsManager: Looking up setting keep_android_open_dismissed
D/.davdroid.settings.SettingsManager: Looked up setting keep_android_open_dismissed -> no result
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=4a1df330-4f8d-45b5-aee6-1c730e203192, class=at.bitfire.davdroid.sync.account.AccountsCleanupWorker, tags={ at.bitfire.davdroid.sync.account.AccountsCleanupWorker } ]
D/coil3.ImageLoader: Found intro page class at.bitfire.davdroid.ui.intro.WelcomePage with order SHOW_ONLY_WITH_OTHERS
D/.davdroid.settings.SettingsManager: Looking up setting preferred_tasks_provider
D/.davdroid.settings.SettingsManager: Looked up setting preferred_tasks_provider -> no result
D/.davdroid.settings.SettingsManager: Looking up setting hint_OpenTasksNotInstalled
D/.davdroid.settings.SettingsManager: Looked up setting hint_OpenTasksNotInstalled -> no result
D/coil3.ImageLoader: Found intro page class at.bitfire.davdroid.ui.intro.TasksIntroPage with order SHOW_ALWAYS
D/coil3.ImageLoader: Found intro page class at.bitfire.davdroid.ui.intro.BackupsPage with order DONT_SHOW
D/coil3.ImageLoader: Found intro page class at.bitfire.davdroid.ui.intro.TasksIntroPage with order DONT_SHOW
D/.davdroid.settings.SettingsManager: Looking up setting intro_backups_accepted
D/.davdroid.settings.SettingsManager: Looked up setting intro_backups_accepted -> no result
D/coil3.ImageLoader: Found intro page class at.bitfire.davdroid.ui.intro.BackupsPage with order SHOW_ALWAYS
D/.davdroid.settings.SettingsManager: Looking up setting time_nextDonationPopup
D/.davdroid.settings.SettingsManager: Looked up setting time_nextDonationPopup -> no result
D/coil3.ImageLoader: Found intro page class at.bitfire.davdroid.ui.intro.BackupsPage with order SHOW_ALWAYS
D/coil3.ImageLoader: IntroActivity: found intro page class at.bitfire.davdroid.ui.intro.WelcomePage with SHOW_ONLY_WITH_OTHERS
D/.davdroid.settings.SettingsManager: Looking up setting preferred_tasks_provider
D/.davdroid.settings.SettingsManager: Looked up setting preferred_tasks_provider -> no result
D/.davdroid.settings.SettingsManager: Looking up setting hint_OpenTasksNotInstalled
D/.davdroid.settings.SettingsManager: Looked up setting hint_OpenTasksNotInstalled -> no result
D/coil3.ImageLoader: IntroActivity: found intro page class at.bitfire.davdroid.ui.intro.TasksIntroPage with SHOW_ALWAYS
D/coil3.ImageLoader: IntroActivity: found intro page class at.bitfire.davdroid.ui.intro.BackupsPage with DONT_SHOW
D/coil3.ImageLoader: IntroActivity: found intro page class at.bitfire.davdroid.ui.intro.TasksIntroPage with DONT_SHOW
D/.davdroid.settings.SettingsManager: Looking up setting intro_backups_accepted
D/.davdroid.settings.SettingsManager: Looked up setting intro_backups_accepted -> no result
D/coil3.ImageLoader: IntroActivity: found intro page class at.bitfire.davdroid.ui.intro.BackupsPage with SHOW_ALWAYS
D/.davdroid.settings.SettingsManager: Looking up setting time_nextDonationPopup
D/.davdroid.settings.SettingsManager: Looked up setting time_nextDonationPopup -> no result
D/coil3.ImageLoader: IntroActivity: found intro page class at.bitfire.davdroid.ui.intro.BackupsPage with SHOW_ALWAYS
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/androidx.compose.material3.BottomSheetKt: Unregistering broadcast receiver for IntentFilter IntentFilter{actions=[android.intent.action.PACKAGE_ADDED, android.intent.action.PACKAGE_CHANGED, android.intent.action.PACKAGE_REMOVED] schemes=[package]}
D/androidx.compose.material3.BottomSheetKt: Unregistering broadcast receiver for IntentFilter IntentFilter{actions=[android.intent.action.PACKAGE_ADDED, android.intent.action.PACKAGE_CHANGED, android.intent.action.PACKAGE_REMOVED] schemes=[package]}
D/androidx.compose.material3.BottomSheetKt: Unregistering broadcast receiver for IntentFilter IntentFilter{actions=[android.intent.action.DEVICE_STORAGE_LOW, android.intent.action.DEVICE_STORAGE_OK]}
D/androidx.compose.material3.BottomSheetKt: Unregistering broadcast receiver for IntentFilter IntentFilter{actions=[android.net.conn.RESTRICT_BACKGROUND_CHANGED]}
D/androidx.compose.material3.BottomSheetKt: Unregistering broadcast receiver for IntentFilter IntentFilter{actions=[android.os.action.POWER_SAVE_MODE_CHANGED]}
D/WM-Processor: Processor 4a1df330-4f8d-45b5-aee6-1c730e203192 executed; reschedule = false
D/WM-SystemJobService: 4a1df330-4f8d-45b5-aee6-1c730e203192 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 4a1df330-4f8d-45b5-aee6-1c730e203192
D/WM-SystemJobScheduler: Scheduling work ID 4a1df330-4f8d-45b5-aee6-1c730e203192 (at.bitfire.davdroid.sync.account.AccountsCleanupWorker), Job ID 0
droid: 2 widget provider(s) drawing their iPhone widgets
D/WM-SystemJobScheduler: Scheduling work ID 8d00c334-00ee-4458-b443-3b613eeea941 (androidx.glance.session.SessionWorker), Job ID 1
D/WM-GreedyScheduler: Starting work for 8d00c334-00ee-4458-b443-3b613eeea941
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=8d00c334-00ee-4458-b443-3b613eeea941, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=8d00c334-00ee-4458-b443-3b613eeea941, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID c453bc0c-828c-4695-8d70-eabdeaac78e9 (androidx.glance.session.SessionWorker), Job ID 2
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=8d00c334-00ee-4458-b443-3b613eeea941, generation=0) is already enqueued for processing
droid-missing: android.os.PowerManager.isLowPowerStandbyEnabled()
droid-missing: android.os.PowerManager.isDeviceLightIdleMode()
D/WM-SystemJobScheduler: Scheduling work ID 990097ef-4ee7-4768-8363-5ec9738a471c (androidx.glance.session.SessionWorker), Job ID 3
D/WM-GreedyScheduler: Starting work for 990097ef-4ee7-4768-8363-5ec9738a471c
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=990097ef-4ee7-4768-8363-5ec9738a471c, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=990097ef-4ee7-4768-8363-5ec9738a471c, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID be3767ef-424e-4df3-84a9-85a3f36b8436 (androidx.glance.session.SessionWorker), Job ID 4
D/WM-GreedyScheduler: Starting work for be3767ef-424e-4df3-84a9-85a3f36b8436
D/WM-Processor: Work WorkGenerationalId(workSpecId=990097ef-4ee7-4768-8363-5ec9738a471c, generation=0) is already enqueued for processing
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=be3767ef-424e-4df3-84a9-85a3f36b8436, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=be3767ef-424e-4df3-84a9-85a3f36b8436, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID e243e80d-cea0-4a14-afeb-a7ec45fcd392 (androidx.glance.session.SessionWorker), Job ID 5
D/WM-GreedyScheduler: Starting work for e243e80d-cea0-4a14-afeb-a7ec45fcd392
D/WM-Processor: Work WorkGenerationalId(workSpecId=be3767ef-424e-4df3-84a9-85a3f36b8436, generation=0) is already enqueued for processing
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=e243e80d-cea0-4a14-afeb-a7ec45fcd392, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=e243e80d-cea0-4a14-afeb-a7ec45fcd392, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=e243e80d-cea0-4a14-afeb-a7ec45fcd392, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID ef01fef1-7ecb-481a-835e-a2f1075d43a6 (androidx.glance.session.SessionWorker), Job ID 6
D/WM-GreedyScheduler: Starting work for ef01fef1-7ecb-481a-835e-a2f1075d43a6
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=ef01fef1-7ecb-481a-835e-a2f1075d43a6, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=ef01fef1-7ecb-481a-835e-a2f1075d43a6, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID ca700a37-aa55-4a8b-b24f-4f99411cc0be (androidx.glance.session.SessionWorker), Job ID 7
D/WM-GreedyScheduler: Starting work for ca700a37-aa55-4a8b-b24f-4f99411cc0be
D/WM-Processor: Work WorkGenerationalId(workSpecId=ef01fef1-7ecb-481a-835e-a2f1075d43a6, generation=0) is already enqueued for processing
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=ca700a37-aa55-4a8b-b24f-4f99411cc0be, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=ca700a37-aa55-4a8b-b24f-4f99411cc0be, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=ca700a37-aa55-4a8b-b24f-4f99411cc0be, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
droid-missing: android.widget.RemoteViews.setViewOutlinePreferredRadius()
droid: widget at_bitfire_davdroid_ui_widget_LabeledSyncButtonWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 85 ms
droid: widget at_bitfire_davdroid_ui_widget_IconSyncButtonWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 44 ms
droid: widget at_bitfire_davdroid_ui_widget_LabeledSyncButtonWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 24 ms
droid: widget at_bitfire_davdroid_ui_widget_LabeledSyncButtonWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 11 ms
droid: widget at_bitfire_davdroid_ui_widget_IconSyncButtonWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 20 ms
droid: widget at_bitfire_davdroid_ui_widget_IconSyncButtonWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 10 ms
D/ProfileInstaller: Installing profile for at.bitfire.davdroid
```
