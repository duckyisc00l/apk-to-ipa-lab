SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 2 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Your data. Your choice.' -> nothing changed
- tap 'Take control.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.14 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start at.bitfire.davdroid density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/.davdroid.log.LogManager: Verbose logging = false; log to file = false
D/com.davx5.ose.App: Logging using LogManager at.bitfire.davdroid.log.LogManager@f79e
D/com.davx5.ose.App: Running startup action: at.bitfire.davdroid.startup.CrashHandlerSetup@71e9ddb4
I/.davdroid.startup.CrashHandlerSetup: Setting uncaught exception handler: com.davx5.ose.DebugInfoCrashHandler
D/com.davx5.ose.App: Running startup action: at.bitfire.davdroid.startup.StrictModeSetup@5aebe890
D/com.davx5.ose.App: Running startup action: at.bitfire.davdroid.startup.AppCompatThemeSetup@1e66f1f5
I/.davdroid.settings.SettingsManager: Loading settings provider: at.bitfire.davdroid.settings.SharedPreferencesProvider
I/.davdroid.settings.SettingsManager: Loading settings provider: at.bitfire.davdroid.settings.DefaultsProvider
I/.davdroid.settings.SettingsManager: Changed settings are handled by at.bitfire.davdroid.settings.SharedPreferencesProvider@623a8092
D/.davdroid.settings.SettingsManager: Looking up setting preferred_theme
D/.davdroid.settings.SettingsManager: Looked up setting preferred_theme -> no result
D/com.davx5.ose.App: Running startup action: at.bitfire.davdroid.startup.TasksAppWatcher@65d09a04
I/.davdroid.startup.TasksAppWatcher: Watching for package changes in order to detect tasks app changes
D/com.davx5.ose.App: Running startup action: at.bitfire.davdroid.startup.DynamicShortcutsAction@394df057
D/com.davx5.ose.App: Running startup action: at.bitfire.davdroid.startup.AppCompatThemeSetup@4961f6af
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
D/WM-SystemJobScheduler: Scheduling work ID e1febb58-9a83-498a-ab67-5f8069999520 (at.bitfire.davdroid.sync.account.AccountsCleanupWorker), Job ID 0
D/WM-GreedyScheduler: Starting work for e1febb58-9a83-498a-ab67-5f8069999520
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=e1febb58-9a83-498a-ab67-5f8069999520, generation=0)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/coil3.RealImageLoader: Intro page at.bitfire.davdroid.ui.intro.WelcomePage policy = SHOW_ONLY_WITH_OTHERS
D/.davdroid.settings.SettingsManager: Looking up setting preferred_tasks_provider
D/.davdroid.settings.SettingsManager: Looked up setting preferred_tasks_provider -> no result
D/.davdroid.settings.SettingsManager: Looking up setting hint_OpenTasksNotInstalled
D/.davdroid.settings.SettingsManager: Looked up setting hint_OpenTasksNotInstalled -> no result
D/coil3.RealImageLoader: Intro page at.bitfire.davdroid.ui.intro.TasksIntroPage policy = SHOW_ALWAYS
D/io.ktor.util.DeflaterKt: Registering broadcast receiver for IntentFilter IntentFilter{actions=[android.os.action.POWER_SAVE_MODE_CHANGED]} (flags=null)
D/io.ktor.util.DeflaterKt: Registering broadcast receiver for IntentFilter IntentFilter{actions=[android.net.conn.RESTRICT_BACKGROUND_CHANGED]} (flags=null)
D/io.ktor.util.DeflaterKt: Registering broadcast receiver for IntentFilter IntentFilter{actions=[android.intent.action.DEVICE_STORAGE_LOW, android.intent.action.DEVICE_STORAGE_OK]} (flags=null)
D/io.ktor.util.DeflaterKt: Registering broadcast receiver for IntentFilter IntentFilter{actions=[android.intent.action.PACKAGE_ADDED, android.intent.action.PACKAGE_CHANGED, android.intent.action.PACKAGE_REMOVED] schemes=[package]} (flags=null)
D/io.ktor.util.DeflaterKt: Registering broadcast receiver for IntentFilter IntentFilter{actions=[android.intent.action.PACKAGE_ADDED, android.intent.action.PACKAGE_CHANGED, android.intent.action.PACKAGE_REMOVED] schemes=[package]} (flags=null)
D/.davdroid.settings.SettingsManager: Looking up setting max_accounts
D/.davdroid.settings.SettingsManager: Looked up setting max_accounts -> no result
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=e1febb58-9a83-498a-ab67-5f8069999520, generation=0)
D/WM-WorkerWrapper: Starting work for at.bitfire.davdroid.sync.account.AccountsCleanupWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=e1febb58-9a83-498a-ab67-5f8069999520, generation=0) is already enqueued for processing
I/.davdroid.sync.account.AccountsCleanupWorker: Cleaning up accounts. Currently existing accounts: 
D/.davdroid.settings.SettingsManager: Looking up setting keep_android_open_dismissed
D/.davdroid.settings.SettingsManager: Looked up setting keep_android_open_dismissed -> no result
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
D/androidx.compose.material3.ModalBottomSheetKt: Unregistering broadcast receiver for IntentFilter IntentFilter{actions=[android.intent.action.PACKAGE_ADDED, android.intent.action.PACKAGE_CHANGED, android.intent.action.PACKAGE_REMOVED] schemes=[package]}
D/androidx.compose.material3.ModalBottomSheetKt: Unregistering broadcast receiver for IntentFilter IntentFilter{actions=[android.intent.action.PACKAGE_ADDED, android.intent.action.PACKAGE_CHANGED, android.intent.action.PACKAGE_REMOVED] schemes=[package]}
D/androidx.compose.material3.ModalBottomSheetKt: Unregistering broadcast receiver for IntentFilter IntentFilter{actions=[android.intent.action.DEVICE_STORAGE_LOW, android.intent.action.DEVICE_STORAGE_OK]}
D/androidx.compose.material3.ModalBottomSheetKt: Unregistering broadcast receiver for IntentFilter IntentFilter{actions=[android.net.conn.RESTRICT_BACKGROUND_CHANGED]}
D/androidx.compose.material3.ModalBottomSheetKt: Unregistering broadcast receiver for IntentFilter IntentFilter{actions=[android.os.action.POWER_SAVE_MODE_CHANGED]}
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=e1febb58-9a83-498a-ab67-5f8069999520, class=at.bitfire.davdroid.sync.account.AccountsCleanupWorker, tags={ at.bitfire.davdroid.sync.account.AccountsCleanupWorker } ]
D/WM-Processor: Processor e1febb58-9a83-498a-ab67-5f8069999520 executed; reschedule = false
D/WM-SystemJobService: e1febb58-9a83-498a-ab67-5f8069999520 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID e1febb58-9a83-498a-ab67-5f8069999520
D/WM-SystemJobScheduler: Scheduling work ID e1febb58-9a83-498a-ab67-5f8069999520 (at.bitfire.davdroid.sync.account.AccountsCleanupWorker), Job ID 0
D/ProfileInstaller: Installing profile for at.bitfire.davdroid
```
