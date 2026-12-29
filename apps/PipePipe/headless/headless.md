SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 4 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- ContentResolver.query content://androidx.car.app.connection

## Exploring (taps on the app's screens)
- tap 'Recommended Lives' -> opened a dialog
- tap 'Bookmarked Playlists' -> opened a dialog
- tap 'LIVE' -> opened a dialog
- tap 'Watch Sky News live' -> opened a dialog
- tap 'Sky News' -> nothing changed
- tap '8.6K watching' -> nothing changed
- tap 'TRAPPED IN LAST ELEVATOR' -> the screen changed
- tap 'Kapten Clix' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 3.6 ms, 233 views measured
- one-view relayout: 0.24 ms, 17 views measured

## Speed on the bench (taps)
- tap response: median 6.5 ms, worst 59.4 ms over 8 taps
- frame rate after taps: 59.9 fps (1 of 720 frames dropped)

## Notes (system actions)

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
	at java.base/java.net.URLClassLoader.findClass(URLClassLoader.java:445)
	at lab.droid.headless.BenchLoader.findClass(BenchLoader.java:26)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:592)
	at lab.droid.headless.BenchLoader.loadClass(BenchLoader.java:23)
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
	at lab.droid.Droid$8.run(Droid.java:165)
	at lab.droid.Droid.guard(Droid.java:391)
	at lab.droid.Droid.startProviders(Droid.java:157)
	at lab.droid.Droid.boot(Droid.java:136)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:70)

droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/CarConnectionReceiver: Receiver registered dynamically
droid-missing: ContentResolver.query content://androidx.car.app.connection
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
W/CarApp.Conn: Null response from content provider when checking connection to the car, treating as disconnected
I/SharedWebViewRuntime: creating WebView attempt=1 elapsedMs=43
I/SharedWebViewRuntime: created WebView attempt=1 elapsedMs=47
I/SharedWebViewRuntime: load dispatched attempt=1 elapsedMs=65
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID c735aad7-022d-4a4c-8666-45936ab824cdJob ID 0
D/WM-GreedyScheduler: Starting work for c735aad7-022d-4a4c-8666-45936ab824cd
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=c735aad7-022d-4a4c-8666-45936ab824cd, generation=0)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/class org.schabi.newpipe.App: Initial check: Is car connected? false
I/SharedWebViewRuntime: page finished url=https://www.youtube.com/ attempt=1 elapsedMs=485
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=c735aad7-022d-4a4c-8666-45936ab824cd, generation=0)
D/WM-WorkerWrapper: Starting work for org.schabi.newpipe.NewVersionWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=c735aad7-022d-4a4c-8666-45936ab824cd, generation=0) is already enqueued for processing
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=c735aad7-022d-4a4c-8666-45936ab824cd, tags={ org.schabi.newpipe.NewVersionWorker } ]
D/WM-Processor: Processor c735aad7-022d-4a4c-8666-45936ab824cd executed; reschedule = false
D/WM-SystemJobService: c735aad7-022d-4a4c-8666-45936ab824cd executed on JobScheduler
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver disabled
D/WM-GreedyScheduler: Cancelling work ID c735aad7-022d-4a4c-8666-45936ab824cd
I/WebViewJsDecoder: metadata=238ms source=network player=e03ac44d chars=3199209
I/WebViewJsDecoder: initializing V8
W/SharedWebViewRuntime: retrying WebView runtime ready callback after attempt 1 elapsedMs=5514
java.lang.IllegalStateException: WebView runtime ready callback timed out after 5000 ms
	at org.schabi.newpipe.SharedWebViewRuntime$$ExternalSyntheticLambda1.run(Unknown Source)
	at android.os.Handler$Task.run(Handler.java:38)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:158)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:133)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:78)

I/SharedWebViewRuntime: creating WebView attempt=2 elapsedMs=0
I/SharedWebViewRuntime: created WebView attempt=2 elapsedMs=0
I/SharedWebViewRuntime: load dispatched attempt=2 elapsedMs=1
I/SharedWebViewRuntime: page finished url=https://www.youtube.com/ attempt=2 elapsedMs=1
D/ProfileInstaller: Installing profile for InfinityLoop1309.NewPipeEnhanced
E/SharedWebViewRuntime: WebView runtime ready callback failed attempt=2 elapsedMs=5358
java.lang.IllegalStateException: WebView runtime ready callback timed out after 5000 ms
	at org.schabi.newpipe.SharedWebViewRuntime$$ExternalSyntheticLambda1.run(Unknown Source)
	at android.os.Handler$Task.run(Handler.java:38)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:158)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:133)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.explore(Main.java:268)
	at lab.droid.headless.Main.main(Main.java:98)

W/WebViewJsDecoder: Could not prewarm local decoder
org.schabi.newpipe.extractor.exceptions.ParsingException: Could not initialize WebView V8
	at org.schabi.newpipe.about.AboutActivity$$ExternalSyntheticLambda0.m(Unknown Source)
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
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:158)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:133)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.explore(Main.java:268)
	at lab.droid.headless.Main.main(Main.java:98)

W/BottomSheetBehavior: BottomSheetBehavior now supports multiple callbacks. `setBottomSheetCallback()` removes all existing callbacks, including ones set internally by library authors, which may result in unintended behavior. This may change in the future. Please use `addBottomSheetCallback()` and `removeBottomSheetCallback()` instead to set your own callbacks.
I/SharedWebViewRuntime: creating WebView attempt=1 elapsedMs=12
I/SharedWebViewRuntime: created WebView attempt=1 elapsedMs=12
I/SharedWebViewRuntime: load dispatched attempt=1 elapsedMs=12
I/SharedWebViewRuntime: page finished url=https://www.youtube.com/ attempt=1 elapsedMs=19
W/SharedWebViewRuntime: retrying WebView runtime ready callback after attempt 1 elapsedMs=6770
java.lang.IllegalStateException: WebView runtime ready callback timed out after 5000 ms
	at org.schabi.newpipe.SharedWebViewRuntime$$ExternalSyntheticLambda1.run(Unknown Source)
	at android.os.Handler$Task.run(Handler.java:38)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:158)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:133)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.explore(Main.java:270)
	at lab.droid.headless.Main.main(Main.java:98)

I/SharedWebViewRuntime: creating WebView attempt=2 elapsedMs=0
I/SharedWebViewRuntime: created WebView attempt=2 elapsedMs=1
I/SharedWebViewRuntime: load dispatched attempt=2 elapsedMs=1
I/SharedWebViewRuntime: page finished url=https://www.youtube.com/ attempt=2 elapsedMs=1
E/SharedWebViewRuntime: WebView runtime ready callback failed attempt=2 elapsedMs=5297
java.lang.IllegalStateException: WebView runtime ready callback timed out after 5000 ms
	at org.schabi.newpipe.SharedWebViewRuntime$$ExternalSyntheticLambda1.run(Unknown Source)
	at android.os.Handler$Task.run(Handler.java:38)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:158)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:133)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.explore(Main.java:237)
	at lab.droid.headless.Main.main(Main.java:98)

I/SharedWebViewRuntime: creating WebView attempt=1 elapsedMs=2
I/SharedWebViewRuntime: created WebView attempt=1 elapsedMs=2
I/SharedWebViewRuntime: load dispatched attempt=1 elapsedMs=2
I/SharedWebViewRuntime: page finished url=https://www.youtube.com/ attempt=1 elapsedMs=3
```
