SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 2 taps, 1 opened a screen, dialog or menu, 1 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'NEW GAME' -> the screen changed
- tap 'PROGRESSIVE' -> opened a menu or pop-up; error: droid-crash: the app asked to quit (System.exit(10)); an iPhone app can't quit itself, so it keeps running
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 1

## Errors after taps (first line of each)
- droid-crash: the app asked to quit (System.exit(10)); an iPhone app can't quit itself, so it keeps running

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 35 views measured
- one-view relayout: 0.12 ms, 11 views measured

## Speed on the bench (taps)
- tap response: median 33.7 ms, worst 33.7 ms over 2 taps
- frame rate after taps: 0.0 fps (442 of 180 frames dropped)

## Notes (system actions)
- open mailto:me@lucasnlm.dev?subject=%5Bantimine%5D%20crash%20report&body=&subject=%5Bantimine%5D%20crash%20report&body=
- open mailto:me@lucasnlm.dev?subject=%5Bantimine%5D%20crash%20report&body=&subject=%5Bantimine%5D%20crash%20report&body=

## Log (last 200 lines)
```
droid: start dev.lucanlm.antimine density 3.0 screen 1170x2289
I/MultiDex: VM with version 17.0.21.1+2 has multidex support
I/MultiDex: Installing application
I/MultiDex: VM has multidex support, MultiDex support library is disabled.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/a: ACRA is enabled for dev.lucanlm.antimine, initializing...
W/AppLocalesStorageHelper: Reading app Locales : Locales record file not found: androidx.appcompat.app.AppCompatDelegate.application_locales_record_file
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for dev.lucanlm.antimine
audio: pcm stream 44100 Hz, 1 ch, buffer 11025 frames
audio: pcm peak 0.0 after 3 writes
audio: pcm stream 44100 Hz, 1 ch, buffer 11025 frames
audio: pcm peak 0.0 after 3 writes
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
E/a: ACRA caught a UnsatisfiedLinkError for dev.lucanlm.antimine
java.lang.UnsatisfiedLinkError: no sgtatham in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:33)
	at dev.lucasnlm.antimine.sgtatham.SgTathamMines.<clinit>(Unknown Source)
	at dev.lucasnlm.antimine.common.level.logic.b.<init>(Unknown Source)
	at dev.lucasnlm.antimine.common.level.logic.a.<init>(Unknown Source)
	at dev.lucasnlm.antimine.common.level.viewmodel.GameViewModel$startNewGame$2.l(Unknown Source)
	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.f(Unknown Source)
	at h5.v.run(Unknown Source)
	at androidx.appcompat.widget.j.run(Unknown Source)
	at n5.i.run(Unknown Source)
	at n5.a.run(Unknown Source)
	Suppressed: kotlinx.coroutines.internal.DiagnosticCoroutineContextException: [z0{Cancelling}@b5cc23a, Dispatchers.Main.immediate]

W/a: 
org.acra.collector.CollectorException: Error while retrieving LOGCAT data:Cannot run program "logcat": an iPhone app can't start other programs
	at org.acra.collector.BaseReportFieldCollector.collect(Unknown Source)
	at x5.a.run(Unknown Source)
	at java.base/java.util.concurrent.Executors$RunnableAdapter.call(Executors.java:539)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: java.io.IOException: Cannot run program "logcat": an iPhone app can't start other programs
	at lab.Compat.noProcess(Compat.java:224)
	at lab.Compat.java_lang_ProcessBuilder__start(Compat.java:233)
	at org.acra.collector.LogCatCollector.collectLogCat(Unknown Source)
	at org.acra.collector.LogCatCollector.collect(Unknown Source)
	... 7 more

E/a: MemoryInfoCollector.meminfo could not retrieve data
java.io.IOException: Cannot run program "dumpsys": an iPhone app can't start other programs
	at lab.Compat.noProcess(Compat.java:224)
	at lab.Compat.java_lang_Runtime__exec(Compat.java:228)
	at org.acra.collector.MemoryInfoCollector.collectMemInfo(Unknown Source)
	at org.acra.collector.MemoryInfoCollector.collect(Unknown Source)
	at org.acra.collector.BaseReportFieldCollector.collect(Unknown Source)
	at x5.a.run(Unknown Source)
	at java.base/java.util.concurrent.Executors$RunnableAdapter.call(Executors.java:539)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

droid-toast: Sorry, an error occurred. Please, send the report to the developers.
I/a: Sending report /tmp/wide/Antimine/out/headless/data/app_ACRA-approved/2026-12-30T05:39:35.401+0000.stacktrace
W/a: No email client supporting attachments found. Attachments will be ignored
headless: open mailto:me@lucasnlm.dev?subject=%5Bantimine%5D%20crash%20report&body=&subject=%5Bantimine%5D%20crash%20report&body=
droid: killProcess ignored (iPhone apps can't quit themselves)
droid-crash: the app asked to quit (System.exit(10)); an iPhone app can't quit itself, so it keeps running
E/a: ACRA caught a CoroutinesInternalError for dev.lucanlm.antimine
kotlinx.coroutines.CoroutinesInternalError: Fatal exception in coroutines machinery for DispatchedContinuation[Dispatchers.Main.immediate, Continuation at dev.lucasnlm.antimine.common.level.viewmodel.GameViewModel.startNewGame(GameViewModel.kt)@77b7ffa4]. Please read KDoc to 'handleFatalException' method and report this incident to maintainers
	at h5.v.h(Unknown Source)
	at h5.v.run(Unknown Source)
	at android.os.Handler$Task.run(Handler.java:38)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:140)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.explore(Main.java:265)
	at lab.droid.headless.Main.main(Main.java:113)
	Suppressed: kotlinx.coroutines.internal.DiagnosticCoroutineContextException: [z0{Cancelling}@b5cc23a, Dispatchers.Main.immediate]
Caused by: lab.droid.AppQuit: the app asked to quit (System.exit(10))

W/a: 
org.acra.collector.CollectorException: Error while retrieving LOGCAT data:Cannot run program "logcat": an iPhone app can't start other programs
	at org.acra.collector.BaseReportFieldCollector.collect(Unknown Source)
	at x5.a.run(Unknown Source)
	at java.base/java.util.concurrent.Executors$RunnableAdapter.call(Executors.java:539)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
Caused by: java.io.IOException: Cannot run program "logcat": an iPhone app can't start other programs
	at lab.Compat.noProcess(Compat.java:224)
	at lab.Compat.java_lang_ProcessBuilder__start(Compat.java:233)
	at org.acra.collector.LogCatCollector.collectLogCat(Unknown Source)
	at org.acra.collector.LogCatCollector.collect(Unknown Source)
	... 7 more

E/a: MemoryInfoCollector.meminfo could not retrieve data
java.io.IOException: Cannot run program "dumpsys": an iPhone app can't start other programs
	at lab.Compat.noProcess(Compat.java:224)
	at lab.Compat.java_lang_Runtime__exec(Compat.java:228)
	at org.acra.collector.MemoryInfoCollector.collectMemInfo(Unknown Source)
	at org.acra.collector.MemoryInfoCollector.collect(Unknown Source)
	at org.acra.collector.BaseReportFieldCollector.collect(Unknown Source)
	at x5.a.run(Unknown Source)
	at java.base/java.util.concurrent.Executors$RunnableAdapter.call(Executors.java:539)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

droid-toast: Sorry, an error occurred. Please, send the report to the developers.
I/a: Sending report /tmp/wide/Antimine/out/headless/data/app_ACRA-approved/2026-12-30T05:39:39.049+0000.stacktrace
W/a: No email client supporting attachments found. Attachments will be ignored
headless: open mailto:me@lucasnlm.dev?subject=%5Bantimine%5D%20crash%20report&body=&subject=%5Bantimine%5D%20crash%20report&body=
droid: killProcess ignored (iPhone apps can't quit themselves)
droid-crash: the app asked to quit (System.exit(10)); an iPhone app can't quit itself, so it keeps running
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 0x0 not attached, 1 callbacks: surface not yet
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```
