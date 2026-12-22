# Android-lite: DAVx5

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 7 files in the APK, 0 under names that start with a dot
own APK kept for native code: 3.3M
dex2jar: 2 dex files -> 9633 classes
ctorfix: 316 interface-method calls fixed in 131 classes
ctorfix: 21 super calls on indirect superinterfaces routed through a direct one in 14 classes
ctorfix: 1680 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 5530 shared return tails copied onto their paths in 1296 methods
ctorfix: 3 methods with mixed-up value kinds repaired, 430 with too small a max stack, 462 new arrays given a slot of their own
ctorfix: 1684 constructors put back in 1596 classes
app classes: 9798 (dropped 9 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 383
compat: 66 missing methods rewritten, 4 without helper, 4 classes absent from the rt
java resources: 1520 files from the APK added to app.jar
coverage: 96.7% (22587 of 23357 framework uses), 62 missing classes, 122 missing members
type limit: already in MobiVM's compiler
sootcheck: 10235 classes, 48039 methods read, 0 MobiVM can't read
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
- android.view.accessibility.AccessibilityNodeInfo$ExtraRenderingInfo$Builder (5)
- android.content.AbstractThreadedSyncAdapter (4)
- android.credentials.CreateCredentialRequest$Builder (4)
- android.view.inputmethod.InsertGesture (4)
- android.view.inputmethod.RemoveSpaceGesture (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Credential Manager | not mapped: fails cleanly | passwords and passkeys need iPhone's own APIs |

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 48019 app methods have code the JVM cannot map
lx: translated and assembled on Linux (7.0M for both iPhone and Simulator)
autostub: 87 classes generated (60 overrides inherited from the runtime), 126 members added, 0 filled in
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

## Not covered yet: Android parts the app called while running (calls)
- android.widget.RemoteViews.setViewOutlinePreferredRadius() (1)
- android.os.PowerManager.isLowPowerStandbyEnabled() (1)
- android.os.PowerManager.isDeviceLightIdleMode() (1)
