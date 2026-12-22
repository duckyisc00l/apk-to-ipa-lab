SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 4 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- ContentResolver.query content://androidx.car.app.connection

## Exploring (taps on the app's screens)
- tap 'Recommended Lives' -> opened a dialog
- tap 'Bookmarked Playlists' -> opened a dialog
- tap 'LIVE' -> opened a dialog
- tap 'Nintendo UK' -> opened a dialog
- tap '6.6K watching' -> the screen changed
- tap 'Catching Hackers on My Minecraft Server!' -> the screen changed
- tap 'Painful' -> the screen changed
- tap '2.7K watching' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 5.5 ms, 220 views measured
- one-view relayout: 0.40 ms, 17 views measured

## Speed on the bench (taps)
- tap response: median 3.2 ms, worst 78.7 ms over 8 taps
- frame rate after taps: 59.8 fps (3 of 720 frames dropped)

## Notes (system actions)
- notify PipePipe update is available!: Tap to download 5.7.1

## Log (last 200 lines)
```
droid: start InfinityLoop1309.NewPipeEnhanced density 3.0 screen 1170x2289
I/MultiDex: Installing application
I/MultiDex: VM has multidex support, MultiDex support library is disabled.
I/ACRA: ACRA is enabled for InfinityLoop1309.NewPipeEnhanced, initializing...
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
W/WindowManagerSpy: 
java.lang.ClassNotFoundException: android.view.WindowManagerGlobal
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:641)
	at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at curtains.internal.WindowSpy$windowField$2.invoke(Unknown Source)
	at kotlin.UnsafeLazyImpl.getValue(Unknown Source)
	at curtains.internal.WindowSpy$windowField$2.invoke(Unknown Source)
	at kotlin.UnsafeLazyImpl.getValue(Unknown Source)
	at curtains.Curtains$rootViewsSpy$2.invoke(Unknown Source)
	at kotlin.UnsafeLazyImpl.getValue(Unknown Source)
	at leakcanary.RootViewWatcher.install(Unknown Source)
	at leakcanary.internal.MainProcessAppWatcherInstaller.onCreate(Unknown Source)
	at android.content.ContentProvider.attachInfo(ContentProvider.java:22)
	at lab.droid.Droid$8.run(Droid.java:140)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.startProviders(Droid.java:132)
	at lab.droid.Droid.boot(Droid.java:113)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/CarConnectionReceiver: Receiver registered dynamically
droid-missing: ContentResolver.query content://androidx.car.app.connection
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
W/CarApp.Conn: Null response from content provider when checking connection to the car, treating as disconnected
I/SharedWebViewRuntime: creating WebView attempt=1 elapsedMs=45
I/SharedWebViewRuntime: created WebView attempt=1 elapsedMs=50
I/SharedWebViewRuntime: load dispatched attempt=1 elapsedMs=61
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID 282ce6ba-b550-4964-9c47-90f795652635Job ID 0
D/WM-GreedyScheduler: Starting work for 282ce6ba-b550-4964-9c47-90f795652635
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=282ce6ba-b550-4964-9c47-90f795652635, generation=0)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/class org.schabi.newpipe.App: Initial check: Is car connected? false
I/SharedWebViewRuntime: page finished url=https://www.youtube.com/ attempt=1 elapsedMs=433
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=282ce6ba-b550-4964-9c47-90f795652635, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=282ce6ba-b550-4964-9c47-90f795652635, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for org.schabi.newpipe.NewVersionWorker
I/WebViewJsDecoder: metadata=297ms source=network player=e03ac44d chars=3199209
I/WebViewJsDecoder: initializing V8
headless: notification PipePipe update is available! / Tap to download 5.7.1
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=282ce6ba-b550-4964-9c47-90f795652635, tags={ org.schabi.newpipe.NewVersionWorker } ]
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver disabled
D/WM-Processor: Processor 282ce6ba-b550-4964-9c47-90f795652635 executed; reschedule = false
D/WM-SystemJobService: 282ce6ba-b550-4964-9c47-90f795652635 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 282ce6ba-b550-4964-9c47-90f795652635
W/SharedWebViewRuntime: retrying WebView runtime ready callback after attempt 1 elapsedMs=2194
java.lang.IllegalStateException: WebView runtime ready callback timed out after 5000 ms
	at org.schabi.newpipe.SharedWebViewRuntime$$ExternalSyntheticLambda1.run(Unknown Source)
	at android.os.Handler$Task.run(Handler.java:38)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:71)

I/SharedWebViewRuntime: creating WebView attempt=2 elapsedMs=0
I/SharedWebViewRuntime: created WebView attempt=2 elapsedMs=1
I/SharedWebViewRuntime: load dispatched attempt=2 elapsedMs=1
I/SharedWebViewRuntime: page finished url=https://www.youtube.com/ attempt=2 elapsedMs=1
D/ProfileInstaller: Installing profile for InfinityLoop1309.NewPipeEnhanced
E/SharedWebViewRuntime: WebView runtime ready callback failed attempt=2 elapsedMs=1533
java.lang.IllegalStateException: WebView runtime ready callback timed out after 5000 ms
	at org.schabi.newpipe.SharedWebViewRuntime$$ExternalSyntheticLambda1.run(Unknown Source)
	at android.os.Handler$Task.run(Handler.java:38)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.explore(Main.java:256)
	at lab.droid.headless.Main.main(Main.java:89)

W/WebViewJsDecoder: Could not prewarm local decoder
org.schabi.newpipe.extractor.exceptions.ParsingException: Could not initialize WebView V8
	at org.brotli.dec.State$$ExternalSyntheticBUOutline0.m(Unknown Source)
	at org.schabi.newpipe.WebViewJavaScriptDecoder.ensureReady(Unknown Source)
	at org.schabi.newpipe.WebViewJavaScriptDecoder.decodeBatch(Unknown Source)
	at org.schabi.newpipe.App$2$$ExternalSyntheticLambda0.run(Unknown Source)
	at io.reactivex.rxjava3.core.Scheduler$DisposeTask.run(Unknown Source)
	at io.reactivex.rxjava3.internal.schedulers.ScheduledRunnable.run(Unknown Source)
	at io.reactivex.rxjava3.internal.schedulers.ScheduledRunnable.call(Unknown Source)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ScheduledThreadPoolExecutor$ScheduledFutureTask.run(ScheduledThreadPoolExecutor.java:304)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: java.lang.IllegalStateException: V8 initialization failed to initialize WebView runtime
	at org.schabi.newpipe.settings.FilterSettingsFragment$$ExternalSyntheticLambda1.m(Unknown Source)
	at org.schabi.newpipe.SharedWebViewRuntime.ensureReady(Unknown Source)
	... 11 more
Caused by: java.lang.IllegalStateException: WebView runtime ready callback timed out after 5000 ms
	at org.schabi.newpipe.SharedWebViewRuntime$$ExternalSyntheticLambda1.run(Unknown Source)
	at android.os.Handler$Task.run(Handler.java:38)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.explore(Main.java:256)
	at lab.droid.headless.Main.main(Main.java:89)

I/SharedWebViewRuntime: creating WebView attempt=1 elapsedMs=23
I/SharedWebViewRuntime: created WebView attempt=1 elapsedMs=23
I/SharedWebViewRuntime: load dispatched attempt=1 elapsedMs=23
I/SharedWebViewRuntime: page finished url=https://www.youtube.com/ attempt=1 elapsedMs=32
W/SharedWebViewRuntime: retrying WebView runtime ready callback after attempt 1 elapsedMs=2803
java.lang.IllegalStateException: WebView runtime ready callback timed out after 5000 ms
	at org.schabi.newpipe.SharedWebViewRuntime$$ExternalSyntheticLambda1.run(Unknown Source)
	at android.os.Handler$Task.run(Handler.java:38)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.explore(Main.java:258)
	at lab.droid.headless.Main.main(Main.java:89)

I/SharedWebViewRuntime: creating WebView attempt=2 elapsedMs=0
I/SharedWebViewRuntime: created WebView attempt=2 elapsedMs=0
I/SharedWebViewRuntime: load dispatched attempt=2 elapsedMs=1
I/SharedWebViewRuntime: page finished url=https://www.youtube.com/ attempt=2 elapsedMs=1
E/class org.schabi.newpipe.App: RxJavaPlugins.ErrorHandler called with -> : throwable = [io.reactivex.rxjava3.exceptions.UndeliverableException]
E/class org.schabi.newpipe.App: RxJavaPlugins.ErrorHandler called with -> : throwable = [io.reactivex.rxjava3.exceptions.UndeliverableException]
E/SharedWebViewRuntime: WebView runtime ready callback failed attempt=2 elapsedMs=1481
java.lang.IllegalStateException: WebView runtime ready callback timed out after 5000 ms
	at org.schabi.newpipe.SharedWebViewRuntime$$ExternalSyntheticLambda1.run(Unknown Source)
	at android.os.Handler$Task.run(Handler.java:38)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.explore(Main.java:225)
	at lab.droid.headless.Main.main(Main.java:89)

E/class org.schabi.newpipe.App: RxJavaPlugins.ErrorHandler called with -> : throwable = [io.reactivex.rxjava3.exceptions.UndeliverableException]
I/SharedWebViewRuntime: creating WebView attempt=1 elapsedMs=12
I/SharedWebViewRuntime: created WebView attempt=1 elapsedMs=12
I/SharedWebViewRuntime: load dispatched attempt=1 elapsedMs=12
I/SharedWebViewRuntime: page finished url=https://www.youtube.com/ attempt=1 elapsedMs=13
```
