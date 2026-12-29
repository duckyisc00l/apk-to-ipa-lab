SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.vantennapod (vAntennaPod)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.vantennapod: 66424
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: AntennaPod | Home | Search | Welcome to AntennaPod! | You are not subscribed to any podcasts yet. Open the menu to | Queue | Inbox | Subscriptions | More
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:40: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:50: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:51: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:110: droid-missing: android.view.Window.getNavigationBarDividerColor()   [x2 similar]
sim-console.log:151: perf: image AppCompatImageView#7f0a023e -> ic_error.png   [x20 similar]
sim-console.log:196: D/WM-Processor: WorkerWrapper could not be found for c124a789-c288-45e6-be0d-6fb4ccf797c1   [x6 similar]
sim-applog.log:13: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:79: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:94: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:165: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:166: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 1.9 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 2 ms
perf: warmed the main font in 129 ms (background, from main())
perf: first frame 4385 ms after launch, 1118 ms after main()
perf: startup (ms after main): app delegate 76, didFinishLaunching 298, native libraries 344, droid start 640, Application made 640, providers 666, Application.onCreate 688, window 705, SplashActivity resumed 1038, SplashActivity.onCreate 1038, first frame 1118
perf: stall 96 ms = app code (taps, posts) 25 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 2 ms), drawing 88 ms (9 views), other 0 ms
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
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:11)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:34:47.589 vAntennaPod[66424:415443] droid-thread: glide-active-resources WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:53)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:65636)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at com.bumptech.glide.load.engine.ActiveResources$2.run(Unknown Source)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1109)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:11)
    at com.bumptech.glide.load.engine.ActiveResources$1$1.run(Unknown Source)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:34:47.589 vAntennaPod[66424:415443] droid-thread: androidx.work-2 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:11)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:34:47.589 vAntennaPod[66424:415443] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:53)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:65636)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:34:47.589 vAntennaPod[66424:415443] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:213)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:34:54.221 vAntennaPod[66424:415350] perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:11)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:34:47.489 Df vAntennaPod[66424:656d3] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:53)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:65636)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:34:47.489 Df vAntennaPod[66424:656d3] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:213)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:34:54.121 Df vAntennaPod[66424:65676] perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
## where the time went
+0s start
+6s signed
+13s booted, home screen up
+15s installed
+18s launched
+37s watched 15s
+37s input tool ready
+47s steps done
+66s recording turned into GIF and contact sheet
+69s logs read, done
