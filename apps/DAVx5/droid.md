# Android-lite: DAVx5

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 2 dex files -> 9531 classes
ctorfix: 312 interface-method calls fixed in 127 classes
ctorfix: 21 super calls on indirect superinterfaces routed through a direct one in 14 classes
ctorfix: 1671 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 421 with too small a max stack
ctorfix: 1675 constructors put back in 1587 classes
app classes: 9695 (dropped 8 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 377
compat: 53 missing methods rewritten, 13 without helper, 38 classes absent from the rt
java resources: 1516 files from the APK added to app.jar
coverage: 94.8% (21869 of 23065 framework uses), 95 missing classes, 286 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.content.Entity (316)
- android.content.Entity$NamedContentValues (76)
- android.view.textclassifier.TextClassification (16)
- android.provider.ContactsContract$RawContacts (15)
- android.provider.CalendarContract$ExtendedProperties (12)
- android.system.OsConstants (12)
- android.view.inputmethod.DeleteRangeGesture (12)
- android.view.inputmethod.SelectRangeGesture (12)
- android.provider.DocumentsContract (11)
- android.view.inputmethod.InputConnectionWrapper (10)
- android.widget.Magnifier (10)
- android.app.ActivityOptions (9)
- android.provider.ContactsContract$Data (9)
- android.view.inputmethod.DeleteGesture (8)
- android.view.inputmethod.SelectGesture (8)
- android.app.AppOpsManager (7)
- android.content.PeriodicSync (7)
- android.widget.Magnifier$Builder (7)
- android.app.BroadcastOptions (6)
- android.app.RemoteAction (6)
- android.provider.CalendarContract$Events (6)
- android.security.KeyChain (6)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 146 classes generated (94 overrides inherited from the runtime), 286 members added

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.provider.DocumentsProvider.<init>
- android.content.IntentFilter.dump()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 7 views measured
- one-view relayout: 0.03 ms, 7 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start at.bitfire.davdroid density 3.0 screen 1170x2289
droid-missing: android.provider.DocumentsProvider.<init>
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/.davdroid.log.LogManager: Verbose logging = false; log to file = false
D/com.davx5.ose.App: Logging using LogManager at.bitfire.davdroid.log.LogManager@6121c9d6
D/com.davx5.ose.App: Running startup action: at.bitfire.davdroid.startup.CrashHandlerSetup@12f41634
I/.davdroid.startup.CrashHandlerSetup: Setting uncaught exception handler: com.davx5.ose.DebugInfoCrashHandler
D/com.davx5.ose.App: Running startup action: at.bitfire.davdroid.startup.StrictModeSetup@371a67ec
D/com.davx5.ose.App: Running startup action: at.bitfire.davdroid.startup.AppCompatThemeSetup@4923ab24
I/.davdroid.settings.SettingsManager: Loading settings provider: at.bitfire.davdroid.settings.SharedPreferencesProvider
I/.davdroid.settings.SettingsManager: Loading settings provider: at.bitfire.davdroid.settings.DefaultsProvider
I/.davdroid.settings.SettingsManager: Changed settings are handled by at.bitfire.davdroid.settings.SharedPreferencesProvider@396e2f39
D/.davdroid.settings.SettingsManager: Looking up setting preferred_theme
D/.davdroid.settings.SettingsManager: Looked up setting preferred_theme -> no result
D/com.davx5.ose.App: Running startup action: at.bitfire.davdroid.startup.TasksAppWatcher@5ed828d
I/.davdroid.startup.TasksAppWatcher: Watching for package changes in order to detect tasks app changes
D/com.davx5.ose.App: Running startup action: at.bitfire.davdroid.startup.DynamicShortcutsAction@13c27452
D/com.davx5.ose.App: Running startup action: at.bitfire.davdroid.startup.AppCompatThemeSetup@262b2c86
droid-missing: android.content.IntentFilter.dump()
D/io.ktor.util.DeflaterKt: Registering broadcast receiver for android.content.IntentFilter@4741661e (flags=null)
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
droid-crash: Application.onCreate: java.lang.NoSuchMethodError: 'void org.slf4j.helpers.FormattingTuple.<init>(androidx.paging.SingleRunner)'
	at androidx.work.impl.background.greedy.GreedyScheduler.<init>(Unknown Source)
	at io.ktor.client.request.UtilsKt.createWorkManager(Unknown Source)
	at androidx.work.impl.WorkManagerImpl.initialize(Unknown Source)
	at androidx.work.impl.WorkManagerImpl.getInstance$1(Unknown Source)
	at at.bitfire.davdroid.startup.AppCompatThemeSetup.onAppCreate(Unknown Source)
	at com.davx5.ose.App.onCreate$at$bitfire$davdroid$CoreApp(Unknown Source)
	at com.davx5.ose.App.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

D/.davdroid.settings.SettingsManager: Looking up setting preferred_tasks_provider
D/.davdroid.settings.SettingsManager: Looked up setting preferred_tasks_provider -> no result
I/coil3.disk.DiskLruCache: App launched or package (un)installed; current tasks provider = null

## Not covered yet: Android parts the app called while running (calls)
- android.provider.DocumentsProvider.<init> (2)
- android.content.IntentFilter.dump() (2)

## Errors the runtime caught (the app kept going)
- Application.onCreate: java.lang.NoSuchMethodError: 'void org.slf4j.helpers.FormattingTuple.<init>(androidx.paging.SingleRunner)' (2)
- start at.bitfire.davdroid.ui.AccountsActivity: java.lang.NoSuchMethodError: 'void org.slf4j.helpers.FormattingTuple.<init>(android.content.Context)' (1)
- layout: java.lang.NoSuchMethodError: 'void org.slf4j.helpers.FormattingTuple.<init>(android.content.Context)' (1)
- layout (again, x3): java.lang.NoSuchMethodError: 'void org.slf4j.helpers.FormattingTuple.<init>(android.content.Context)' (1)
- layout (again, x2): java.lang.NoSuchMethodError: 'void org.slf4j.helpers.FormattingTuple.<init>(android.content.Context)' (1)
