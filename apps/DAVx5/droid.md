# Android-lite: DAVx5

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 7 files in the APK, 0 under names that start with a dot
own APK kept for native code: 3.2M
dex2jar: 2 dex files -> 9531 classes
ctorfix: 312 interface-method calls fixed in 127 classes
ctorfix: 21 super calls on indirect superinterfaces routed through a direct one in 14 classes
ctorfix: 1671 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 0 methods with mixed-up value kinds repaired, 421 with too small a max stack
ctorfix: 1675 constructors put back in 1587 classes
app classes: 9694 (dropped 9 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 377
compat: 65 missing methods rewritten, 4 without helper, 4 classes absent from the rt
java resources: 1516 files from the APK added to app.jar
coverage: 96.5% (22265 of 23065 framework uses), 62 missing classes, 139 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.content.Entity (316)
- android.content.Entity$NamedContentValues (76)
- android.view.textclassifier.TextClassification (16)
- android.view.inputmethod.DeleteRangeGesture (12)
- android.view.inputmethod.SelectRangeGesture (12)
- android.widget.Magnifier (10)
- android.view.inputmethod.DeleteGesture (8)
- android.view.inputmethod.SelectGesture (8)
- android.content.PeriodicSync (7)
- android.widget.Magnifier$Builder (7)
- android.app.BroadcastOptions (6)
- android.app.RemoteAction (6)
- android.security.KeyChain (6)
- android.media.MediaDrm (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.content.AbstractThreadedSyncAdapter (4)
- android.text.PrecomputedText$Params (4)
- android.view.inputmethod.InsertGesture (4)
- android.view.inputmethod.RemoveSpaceGesture (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection (4)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 47448 app methods have code the JVM cannot map
autostub: 89 classes generated (76 overrides inherited from the runtime), 143 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.nio.file.FileSystemException)

## Linux test run (headless Android-lite)
exit 0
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

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
