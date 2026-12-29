SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.yantennapod (yAntennaPod)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.yantennapod: 4389
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot main
ui main: AntennaPod | Home | Search | Welcome to AntennaPod! | You are not subscribed to any podcasts yet. Open the menu to | Queue | Inbox | Subscriptions | More
after the steps: still running
fps: no motion seen (4 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:6: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:7: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:32: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:41: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:42: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:101: droid-missing: android.view.Window.getNavigationBarDividerColor()   [x2 similar]
sim-console.log:142: perf: image AppCompatImageView#7f0a023e -> ic_error.png   [x20 similar]
sim-console.log:192: D/WM-Processor: WorkerWrapper could not be found for 63ea33e2-509e-4b98-b002-8ad015492e40   [x4 similar]
sim-console.log:416: objc[4389]: Class UIAccessibilityLoaderWebShared is implemented in both /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.vzlRps/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x1149c8310) and /private/var/run/com.apple.security.cryptex
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x10 similar]
sim-applog.log:4: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:7: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x3 similar]
sim-applog.log:8: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:11: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x5 similar]
sim-applog.log:12: [com.apple.runningboard:process] <compose failure [shared UUID]>
sim-applog.log:22: [com.apple.FrontBoard:SceneExtension] <compose failure [shared UUID]>   [x43 similar]
sim-applog.log:23: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:24: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:30: [com.apple.FrontBoard:Common] <compose failure [shared UUID]>   [x8 similar]
sim-applog.log:39: [com.apple.runningboard:general] <compose failure [shared UUID]>
sim-applog.log:56: [com.apple.dt.xctest:Default] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:70: [com.apple.app_launch_measurement:ApplicationLaunch] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:71: [com.apple.UIKit:UIScreen] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:73: [com.apple.Accessibility:AXSupportCommon] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:80: [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>   [x45 similar]
... and 26 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 2 s, process start to main() 6.2 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: first frame 9037 ms after launch, 1038 ms after main()
perf: startup (ms after main): app delegate 55, didFinishLaunching 148, native libraries 177, droid start 496, Application made 497, providers 561, Application.onCreate 642, window 748, SplashActivity resumed 991, SplashActivity.onCreate 991, first frame 1038
perf: stall 60 ms = app code (taps, posts) 15 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 104 ms (9 views), other 0 ms
perf: warmed the main font in 555 ms (background, from main())
perf: image AppCompatImageView#7f0a02b7 -> ic_home.png
perf: image AppCompatImageView#7f0a02b7 -> ic_home.png
perf: image AppCompatImageView#7f0a02b7 -> ic_playlist_play.png
perf: image AppCompatImageView#7f0a02b7 -> ic_home.png
perf: image AppCompatImageView#7f0a02b7 -> ic_playlist_play.png
perf: image AppCompatImageView#7f0a02b7 -> ic_inbox.png
perf: image AppCompatImageView#7f0a02b7 -> ic_home.png
perf: image AppCompatImageView#7f0a02b7 -> ic_playlist_play.png
perf: image AppCompatImageView#7f0a02b7 -> ic_inbox.png
perf: image AppCompatImageView#7f0a02b7 -> ic_subscriptions.png
perf: image AppCompatImageView#7f0a02b7 -> ic_home.png
perf: image AppCompatImageView#7f0a02b7 -> ic_playlist_play.png
perf: image AppCompatImageView#7f0a02b7 -> ic_inbox.png
perf: image AppCompatImageView#7f0a02b7 -> ic_subscriptions.png
perf: image AppCompatImageView#7f0a02b7 -> dots_vertical.png
perf: image AppCompatImageView#7f0a006e -> ic_curved_arrow.png
perf: image AppCompatImageView#7f0a006d -> ic_curved_arrow.png
perf: image AppCompatImageView#7f0a00f9 -> ic_cancel.png
perf: image AppCompatImageView#ffffffff -> ic_arrow_right_white.png
perf: image AppCompatImageButton#7f0a03ba -> ic_shuffle.png
perf: image AppCompatImageButton#7f0a03ba -> ic_shuffle.png
perf: image AppCompatImageButton#7f0a03ba -> ic_shuffle.png
perf: image AppCompatImageButton#7f0a03ba -> ic_shuffle.png
perf: image AppCompatImageButton#7f0a03ba -> ic_shuffle.png
perf: image AppCompatImageView#ffffffff -> ic_settings.png
perf: image AppCompatImageButton#ffffffff -> ic_arrow_down.png
perf: image PlayButton#7f0a00bc -> ic_play_48dp.png
perf: image AppCompatImageButton#7f0a00c2 -> ic_fast_rewind.png
perf: image AppCompatImageButton#7f0a00be -> ic_playback_speed.png
perf: image AppCompatImageButton#7f0a00b6 -> ic_fast_forward.png
perf: image AppCompatImageButton#7f0a00c6 -> ic_skip_48dp.png
perf: image PlayButton#7f0a00bc -> ic_play_48dp.png
perf: image AppCompatImageView#7f0a038d -> ic_play_24dp.png
perf: image AppCompatImageView#7f0a038d -> ic_play_24dp.png
perf: image AppCompatImageView#7f0a038d -> ic_play_24dp.png
perf: image AppCompatImageView#7f0a0161 -> ic_drag_lighttheme.png
perf: image AppCompatImageView#7f0a03f2 -> ic_inbox.png
perf: image AppCompatImageView#7f0a0240 -> ic_videocam.png
perf: image AppCompatImageView#7f0a023a -> ic_star.png
perf: image AppCompatImageView#7f0a023f -> ic_playlist_play.png
perf: image AppCompatImageView#7f0a0161 -> ic_drag_lighttheme.png
perf: image AppCompatImageView#7f0a03f2 -> ic_inbox.png
perf: image AppCompatImageView#7f0a0240 -> ic_videocam.png
perf: image AppCompatImageView#7f0a023a -> ic_star.png
perf: image AppCompatImageView#7f0a023f -> ic_playlist_play.png
perf: image AppCompatImageView#7f0a038d -> ic_play_24dp.png
perf: image AppCompatImageView#7f0a038d -> ic_play_24dp.png
perf: image AppCompatImageView#7f0a038d -> ic_play_24dp.png
perf: image AppCompatImageView#7f0a0161 -> ic_drag_lighttheme.png
perf: image AppCompatImageView#7f0a03f2 -> ic_inbox.png
perf: image AppCompatImageView#7f0a0240 -> ic_videocam.png
perf: image AppCompatImageView#7f0a023a -> ic_star.png
perf: image AppCompatImageView#7f0a023f -> ic_playlist_play.png
perf: image AppCompatImageView#7f0a0161 -> ic_drag_lighttheme.png
perf: image AppCompatImageView#7f0a03f2 -> ic_inbox.png
perf: image AppCompatImageView#7f0a0240 -> ic_videocam.png
perf: image AppCompatImageView#7f0a023a -> ic_star.png
perf: image AppCompatImageView#7f0a023f -> ic_playlist_play.png
perf: image image -> ic_search.png
perf: image image -> ic_arrow_right_white.png
perf: image image -> ic_arrow_right_white.png
perf: image image -> ic_arrow_right_white.png
perf: image image -> ic_arrow_right_white.png
perf: image image -> ic_arrow_right_white.png
perf: image AppCompatImageView#7f0a023e -> ic_error.png
perf: image AppCompatImageView#7f0a022b -> ic_home.png
perf: image AppCompatImageView#7f0a023e -> ic_error.png
perf: image AppCompatImageView#7f0a022b -> ic_playlist_play.png
perf: image AppCompatImageView#7f0a023e -> ic_error.png
perf: image AppCompatImageView#7f0a022b -> ic_inbox.png
perf: image AppCompatImageView#7f0a023e -> ic_error.png
perf: image AppCompatImageView#7f0a022b -> ic_subscriptions.png
perf: image AppCompatImageView#7f0a023e -> ic_error.png
perf: image AppCompatImageView#7f0a022b -> ic_feed.png
## last lines of the app's output
    at java.lang.Thread.parkFor(Thread.java:8508)
    at sun.misc.Unsafe.park(Unsafe.java:10378)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:54:25.971 yAntennaPod[4389:19273] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:0)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:85)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:54:25.971 yAntennaPod[4389:19273] droid-thread: RxComputationThreadPool-2 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:8508)
    at sun.misc.Unsafe.park(Unsafe.java:10378)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:1050)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:778)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:54:25.971 yAntennaPod[4389:19273] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 11:54:25.971 yAntennaPod[4389:19273] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:53)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:207)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:54:34.225 yAntennaPod[4389:18997] ax: first ask from accessibility, 3 elements
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:8508)
    at sun.misc.Unsafe.park(Unsafe.java:10378)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:1050)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:778)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:54:25.782 Df yAntennaPod[4389:4b49] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 11:54:25.782 Df yAntennaPod[4389:4b49] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:53)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:207)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:54:28.733 Df yAntennaPod[4389:4a35] [com.apple.Accessibility:AXCommon] Loading PDFKit
2026-12-29 11:54:34.031 Df yAntennaPod[4389:4a35] ax: first ask from accessibility, 3 elements
2026-12-29 11:54:36.097 Df yAntennaPod[4389:5836] [com.apple.UIIntelligenceSupport:xpc] <compose failure [shared UUID]>
2026-12-29 11:54:36.120 Df yAntennaPod[4389:5836] [com.apple.UIIntelligenceSupport:xpc] <compose failure [shared UUID]>
## where the time went
+0s start
+2s signed
+304s booted, home screen up
+326s installed
+333s launched
+374s watched 15s
+374s input tool ready
+398s steps done
+762s recording turned into GIF and contact sheet
+769s logs read, done
