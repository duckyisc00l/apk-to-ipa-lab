SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 2 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.app.Activity.getLaunchedFromUid()
- android.view.WindowInsets.getRoundedCorner()

## Exploring (taps on the app's screens)
- tap 'strengthening your weakest mem' -> nothing changed
- tap 'and preserving your strongest' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 18 views measured
- one-view relayout: 0.20 ms, 11 views measured

## Speed on the bench (taps)
- tap response: median 61.8 ms, worst 61.8 ms over 2 taps
- frame rate after taps: 60.0 fps (0 of 180 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.ichi2.anki density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
W/WindowManagerSpy: 
java.lang.ClassNotFoundException: android.view.WindowManagerGlobal
	at java.base/java.net.URLClassLoader.findClass(URLClassLoader.java:445)
	at lab.droid.headless.BenchLoader.findClass(BenchLoader.java:26)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:592)
	at lab.droid.headless.BenchLoader.loadClass(BenchLoader.java:23)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at bn4.a(Unknown Source)
	at ep8.getValue(Unknown Source)
	at bn4.a(Unknown Source)
	at ep8.getValue(Unknown Source)
	at fe1.a(Unknown Source)
	at ep8.getValue(Unknown Source)
	at tx6.a(Unknown Source)
	at leakcanary.internal.MainProcessAppWatcherInstaller.onCreate(Unknown Source)
	at android.content.ContentProvider.attachInfo(ContentProvider.java:22)
	at lab.droid.Droid$8.run(Droid.java:161)
	at lab.droid.Droid.guard(Droid.java:385)
	at lab.droid.Droid.startProviders(Droid.java:153)
	at lab.droid.Droid.boot(Droid.java:132)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:66)

droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/c: ACRA is enabled for com.ichi2.anki, initializing...
W/c: ACRA#init called more than once. This might have unexpected side effects. Doing this outside of tests is discouraged.
I/c: ACRA is enabled for com.ichi2.anki, initializing...
I/AnkiDroid: Timber config: PRODUCTION
I/AnkiDroid: AnkiDroidUsageAnalytics:: initialize()
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
I/AnkiDroid: initialize()
I/AnkiDroid: AnkiDroidApp: listing debug info
I/AnkiDroid: Creating notification channel with id/name: General Notifications/AnkiDroid
I/AnkiDroid: Creating notification channel with id/name: Synchronization/Synchronization
I/AnkiDroid: Creating notification channel with id/name: Review Reminders/Review Reminders
I/AnkiDroid: AnkiDroidApp: Starting Services
I/AnkiDroid: collection path set to default
droid-missing: android.app.Activity.getLaunchedFromUid()
I/AnkiDroid: IntentHandler::onCreate, savedInstanceState: null, launch: {action=android.intent.action.MAIN, categories=null, flags=0x0, extraKeys=null, startedWithShortcut=absent, taskId=1, isTaskRoot=true, caller=root}
W/AnkiDroid: r2/ Decor view was initialized before setTheme(): windowBackground is stale. Move window access (e.g. enableEdgeToEdge()) after super.onCreate()
I/AnkiDroid: Launching DeckPicker
I/AnkiDroid: AnkiDroid Version = 2.25.3 (d9bf072f814a0c37d30a694192593b31ff2df875)  
Backend Version = 0.1.68-anki26.05 (26.05 e64c6b1aee3e8d668fb8bbe084beada8e070d985)  
Android Version = 14 (SDK 34)  
ProductFlavor = full  
Device Info = Apple | Apple | iphone | iphone | iPhone | apple  
WebView Info = [com.android.webview | 672305800]: Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/120.0 Mobile Safari/537.36  
ACRA UUID = 1a54de9f-251d-46e7-8009-46d52dd035b2  
FSRS = 5.2.0 (Enabled: null)  
Crash Reports Enabled = true
I/AnkiDroid: IntentHandler::onDestroy
I/AnkiDroid: DeckPicker::onCreate, savedInstanceState: null, launch: {action=android.intent.action.MAIN, categories={known=[android.intent.category.LAUNCHER], unknownCount=0}, flags=0x10008000, extraKeys=null, startedWithShortcut=absent, taskId=1, isTaskRoot=true, caller=root}
I/AnkiDroid: Displaying app intro
I/AnkiDroid: finishWithAnimation DEFAULT
W/AnkiDroid: lt/ Decor view was initialized before setTheme(): windowBackground is stale. Move window access (e.g. enableEdgeToEdge()) after super.onCreate()
I/AnkiDroid: IntroductionActivity::onCreate, savedInstanceState: null, launch: {action=null, categories=null, flags=0x14000000, extraKeys=null, startedWithShortcut=absent, taskId=1, isTaskRoot=false, caller=root}
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AnkiDroid: IntroductionActivity::SetupCollectionFragment::onAttach
I/AnkiDroid: IntroductionActivity::SetupCollectionFragment::onCreate
I/AnkiDroid: IntroductionActivity::SetupCollectionFragment::onViewCreated
I/AnkiDroid: IntroductionActivity::SetupCollectionFragment::onStart
I/AnkiDroid: IntroductionActivity::onStart
I/AnkiDroid: IntroductionActivity::onResume
I/AnkiDroid: IntroductionActivity::SetupCollectionFragment::onResume
droid-missing: android.view.WindowInsets.getRoundedCorner()
I/AnkiDroid: DeckPicker::onDestroy
droid: 4 widget provider(s) drawing their iPhone widgets
I/AnkiDroid: isLegacyStorage(): current dir: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/external/files/AnkiDroid
scoped external dirs: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/external/files
scoped internal dir: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/files
I/AnkiDroid: isLegacyStorage(): false
I/AnkiDroid: isLegacyStorage(): current dir: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/external/files/AnkiDroid
scoped external dirs: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/external/files
scoped internal dir: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/files
I/AnkiDroid: isLegacyStorage(): false
I/AnkiDroid: isLegacyStorage(): current dir: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/external/files/AnkiDroid
scoped external dirs: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/external/files
scoped internal dir: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/files
I/AnkiDroid: isLegacyStorage(): false
I/AnkiDroid: isLegacyStorage(): current dir: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/external/files/AnkiDroid
scoped external dirs: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/external/files
scoped internal dir: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/files
I/AnkiDroid: isLegacyStorage(): false
I/AnkiDroid: Creating collection.media
I/AnkiDroid: (Re)opening Database: Path(path=/home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/external/files/AnkiDroid/collection.anki2)
I/AnkiDroid: clearing undo and study queues
I/AnkiDroid: MetaDB:: Upgrading Internal Database..
I/AnkiDroid: MetaDB:: Applying changes for version: 0
I/AnkiDroid: MetaDB:: Upgrading Internal Database finished. New version: 8
I/AnkiDroid: triggering small widget UI update
I/AnkiDroid: NotificationService: OnStartCommand
droid: widget com_ichi2_widget_AddNoteWidget-small drawn 510x510 px, 1 place(s) to tap, in 55 ms
droid: widget com_ichi2_widget_AddNoteWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 28 ms
droid: widget com_ichi2_widget_AddNoteWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 43 ms
droid: widget com_ichi2_widget_cardanalysis_CardAnalysisWidget-small drawn 510x510 px, 1 place(s) to tap, in 37 ms
droid: widget com_ichi2_widget_cardanalysis_CardAnalysisWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 24 ms
droid: widget com_ichi2_widget_cardanalysis_CardAnalysisWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 49 ms
droid: widget com_ichi2_widget_AnkiDroidWidgetSmall-small drawn 510x510 px, 1 place(s) to tap, in 37 ms
droid: widget com_ichi2_widget_AnkiDroidWidgetSmall-medium drawn 1092x510 px, 1 place(s) to tap, in 27 ms
droid: widget com_ichi2_widget_AnkiDroidWidgetSmall-large drawn 1092x1146 px, 1 place(s) to tap, in 45 ms
D/ProfileInstaller: Installing profile for com.ichi2.anki
```
