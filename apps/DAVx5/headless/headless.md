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
I/coil3.disk.DiskLruCache: Selecting new tasks provider: null
I/.davdroid.sync.TasksAppManager: Selecting tasks app: null
D/.davdroid.settings.SettingsManager: Trying to write setting preferred_tasks_provider = null
D/.davdroid.settings.SharedPreferencesProvider: Removing setting preferred_tasks_provider
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-crash: start at.bitfire.davdroid.ui.AccountsActivity: java.lang.NoSuchMethodError: 'void org.slf4j.helpers.FormattingTuple.<init>(android.content.Context)'
	at androidx.compose.ui.platform.ComposeViewContext.<init>(Unknown Source)
	at androidx.compose.ui.platform.AbstractComposeView.resolveComposeViewContext(Unknown Source)
	at androidx.compose.ui.platform.AbstractComposeView.ensureCompositionCreated(Unknown Source)
	at androidx.compose.ui.platform.AbstractComposeView.attachedToWindow(Unknown Source)
	at androidx.compose.ui.platform.AbstractComposeView.onAttachedToWindow(Unknown Source)
	at android.view.View.lab$attach(View.java:669)
	at android.view.ViewGroup.lab$attachTree(ViewGroup.java:143)
	at android.view.ViewGroup.lab$addViewInner(ViewGroup.java:90)
	at android.view.ViewGroup.addView(ViewGroup.java:79)
	at android.view.ViewGroup.addView(ViewGroup.java:78)
	at androidx.appcompat.app.AppCompatDelegateImpl.setContentView(Unknown Source)
	at androidx.appcompat.app.AppCompatActivity.setContentView(Unknown Source)
	at androidx.activity.compose.ComponentActivityKt.setContent$default(Unknown Source)
	at at.bitfire.davdroid.ui.AccountsActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: layout: java.lang.NoSuchMethodError: 'void org.slf4j.helpers.FormattingTuple.<init>(android.content.Context)'
	at androidx.compose.ui.platform.ComposeViewContext.<init>(Unknown Source)
	at androidx.compose.ui.platform.AbstractComposeView.resolveComposeViewContext(Unknown Source)
	at androidx.compose.ui.platform.AbstractComposeView.ensureCompositionCreated(Unknown Source)
	at androidx.compose.ui.platform.AbstractComposeView.onMeasure(Unknown Source)
	at android.view.View.measure(View.java:477)
	at android.view.ViewGroup.measureChildWithMargins(ViewGroup.java:248)
	at android.widget.FrameLayout.onMeasure(FrameLayout.java:50)
	at androidx.appcompat.widget.ContentFrameLayout.onMeasure(Unknown Source)
	at android.view.View.measure(View.java:477)
	at android.view.ViewGroup.measureChildWithMargins(ViewGroup.java:248)
	at android.widget.LinearLayout.measureVertical(LinearLayout.java:91)
	at android.widget.LinearLayout.onMeasure(LinearLayout.java:75)
	at android.view.View.measure(View.java:477)
	at android.view.ViewGroup.measureChildWithMargins(ViewGroup.java:248)
	at android.widget.FrameLayout.onMeasure(FrameLayout.java:50)
	at android.view.View.measure(View.java:477)
	at android.widget.LinearLayout.measureVertical(LinearLayout.java:111)
	at android.widget.LinearLayout.onMeasure(LinearLayout.java:75)
	at android.view.View.measure(View.java:477)
	at android.view.ViewGroup.measureChildWithMargins(ViewGroup.java:248)
	at android.widget.FrameLayout.onMeasure(FrameLayout.java:50)
	at android.view.View.measure(View.java:477)
	at android.view.ViewGroup.measureChildWithMargins(ViewGroup.java:248)
	at android.widget.FrameLayout.onMeasure(FrameLayout.java:50)
	at android.view.View.measure(View.java:477)
	at lab.droid.Droid.layoutNow0(Droid.java:253)
	at lab.droid.Droid.layoutNow(Droid.java:241)
	at lab.droid.Frames.frame(Frames.java:60)
	at lab.droid.Frames$1.run(Frames.java:41)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at lab.droid.headless.Main.main(Main.java:24)

D/ProfileInstaller: Installing profile for at.bitfire.davdroid
droid-crash: layout (again, x2): java.lang.NoSuchMethodError: 'void org.slf4j.helpers.FormattingTuple.<init>(android.content.Context)'
droid-crash: layout (again, x3): java.lang.NoSuchMethodError: 'void org.slf4j.helpers.FormattingTuple.<init>(android.content.Context)'
```
