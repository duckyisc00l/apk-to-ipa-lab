SUMMARY: PASS. launched, still running, crash reports 0, steps 2 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dantennapod (dAntennaPod)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.dantennapod: 40027
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot up
ui up: AntennaPod | Home | Search | Welcome to AntennaPod! | You are not subscribed to any podcasts yet. Open the menu to | Queue | Inbox | Subscriptions | More
rotate left
shot left
ui left: AntennaPod | Home | Search | Welcome to AntennaPod! | You are not subscribed to any podcasts yet. Open the menu to | Queue | Inbox | Subscriptions | More
rotate portrait
shot back
ui back: AntennaPod | Home | Search | Welcome to AntennaPod! | You are not subscribed to any podcasts yet. Open the menu to | Queue | Inbox | Subscriptions | More
after the steps: still running
fps: median 15, p10 4, best 25 over 5 seconds of motion (117 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:38: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:47: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:48: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:107: droid-missing: android.view.Window.getNavigationBarDividerColor()   [x2 similar]
sim-console.log:148: perf: image AppCompatImageView#7f0a023e -> ic_error.png   [x20 similar]
sim-console.log:186: objc[40027]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x119798310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-console.log:189: D/WM-Processor: WorkerWrapper could not be found for f9ad22ff-981c-47fa-b07e-b890501e4432   [x6 similar]
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:82: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:95: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:164: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:165: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 1.9 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 150 ms (background, from main())
perf: first frame 4156 ms after launch, 949 ms after main()
perf: startup (ms after main): app delegate 85, didFinishLaunching 292, native libraries 379, droid start 582, Application made 583, providers 623, Application.onCreate 654, window 680, SplashActivity resumed 907, SplashActivity.onCreate 907, first frame 949
perf: stall 52 ms = app code (taps, posts) 14 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 51 ms (9 views), other 0 ms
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
2026-12-29 08:30:20.561 dAntennaPod[40027:114189] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:1253)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:30:20.561 dAntennaPod[40027:114189] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 08:30:20.561 dAntennaPod[40027:114189] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:421)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:30:20.561 dAntennaPod[40027:114189] droid-thread: androidx.work-2 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java)
    at sun.misc.Unsafe.park(Unsafe.java:18852)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:0)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:9804)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:4176)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:30:29.160 dAntennaPod[40027:114080] lab-rotate: asked for 1 left
2026-12-29 08:30:29.246 dAntennaPod[40027:114080] droid: content frame 62,0 750x382 of 874x402 points
2026-12-29 08:30:29.268 dAntennaPod[40027:114080] perf: flat views 315, turned real: children 14, touches 2, fade or turn 11, moving 0, overlap 1, used directly 0
2026-12-29 08:30:29.342 dAntennaPod[40027:114080] perf: stall 80 ms = app code (taps, posts) 3 ms (inflating 0 ms, 0 layouts), frame pass 2 ms (measure+layout 0 ms), drawing 26 ms (33 views), other 47 ms
2026-12-29 08:30:30.023 dAntennaPod[40027:114080] perf: 1 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 80.1 ms, runtime work 2907 us avg, 2907 us max | so far 2 s drawing, 16 stalls, 9 over 50 ms, longest 676.7 ms, work max 3383 us
2026-12-29 08:30:37.653 dAntennaPod[40027:114080] lab-rotate: asked for 2 portrait
2026-12-29 08:30:37.696 dAntennaPod[40027:114080] perf: image AppCompatImageView#7f0a022b -> ic_history.png
2026-12-29 08:30:37.698 dAntennaPod[40027:114080] perf: image AppCompatImageView#7f0a022b -> ic_chart_box.png
2026-12-29 08:30:37.702 dAntennaPod[40027:114080] droid: content frame 0,62 402x778 of 402x874 points
2026-12-29 08:30:37.715 dAntennaPod[40027:114080] perf: flat views 315, turned real: children 14, touches 2, fade or turn 11, moving 1, overlap 1, used directly 0
2026-12-29 08:30:38.037 dAntennaPod[40027:114080] perf: 1 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 41.7 ms, runtime work 103 us avg, 103 us max | so far 3 s drawing, 19 stalls, 9 over 50 ms, longest 676.7 ms, work max 3383 us
## app's system log (last lines, full in sim-applog.log)
2026-12-29 08:30:29.164 Df dAntennaPod[40027:1bda0] [com.apple.FrontBoard:SceneClient] [(FBSceneManager):sceneID:com.duckyisc00l.dantennapod-default] Sending action(s) in update: <_UIOrientationRequestAction: 0x9c5b0000>
2026-12-29 08:30:29.219 Df dAntennaPod[40027:1bda0] [com.apple.runningboard:connection] Creating side-channel connection to com.apple.runningboard
2026-12-29 08:30:29.219 Df dAntennaPod[40027:1bda0] [com.apple.xpc:connection] [0x114ad0dc0] activating connection: mach=true listener=false peer=false name=com.apple.runningboard
2026-12-29 08:30:29.220 Df dAntennaPod[40027:1bda0] [com.apple.runningboard:process] Hit the server for a process handle 16cbd9800009c5b that resolved to: [app<com.duckyisc00l.dantennapod((null))>:40027]
2026-12-29 08:30:29.221 Df dAntennaPod[40027:1bda0] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.dantennapod-default  persistentID: 96D3C3A6-74E2-4205-B171-8344A52C2B9F
2026-12-29 08:30:29.221 Df dAntennaPod[40027:1bda0] [com.apple.UIKit:Orientation] <UIWindowScene: 0x11484da00> (96D3C3A6-74E2-4205-B171-8344A52C2B9F) Scene will change interface orientation: landscapeLeft (4)
2026-12-29 08:30:29.225 Df dAntennaPod[40027:1bda0] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x11484da00> (96D3C3A6-74E2-4205-B171-8344A52C2B9F)
2026-12-29 08:30:29.246 Df dAntennaPod[40027:1bda0] droid: content frame 62,0 750x382 of 874x402 points
2026-12-29 08:30:29.260 Df dAntennaPod[40027:1bda0] [com.apple.UIKit:InterfaceStyle] Should send trait collection or coordinate space update, interface style 1 -> 1, <UIWindowScene: 0x11484da00> (96D3C3A6-74E2-4205-B171-8344A52C2B9F)
2026-12-29 08:30:29.266 Df dAntennaPod[40027:1bda0] perf: flat views 315, turned real: children 14, touches 2, fade or turn 11, moving 0, overlap 1, used directly 0
2026-12-29 08:30:29.342 Df dAntennaPod[40027:1bda0] perf: stall 80 ms = app code (taps, posts) 3 ms (inflating 0 ms, 0 layouts), frame pass 2 ms (measure+layout 0 ms), drawing 26 ms (33 views), other 47 ms
2026-12-29 08:30:29.405 Df dAntennaPod[40027:1bda0] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.dantennapod-default  persistentID: 96D3C3A6-74E2-4205-B171-8344A52C2B9F
2026-12-29 08:30:30.023 Df dAntennaPod[40027:1bda0] perf: 1 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 80.1 ms, runtime work 2907 us avg, 2907 us max | so far 2 s drawing, 16 stalls, 9 over 50 ms, longest 676.7 ms, work max 3383 us
2026-12-29 08:30:37.653 Df dAntennaPod[40027:1bda0] (labrotate.dylib) lab-rotate: asked for 2 portrait
2026-12-29 08:30:37.655 Df dAntennaPod[40027:1bda0] [com.apple.FrontBoard:SceneClient] [(FBSceneManager):sceneID:com.duckyisc00l.dantennapod-default] Sending action(s) in update: <_UIOrientationRequestAction: 0x9c5b0001>
2026-12-29 08:30:37.685 Df dAntennaPod[40027:1bda0] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.dantennapod-default  persistentID: 96D3C3A6-74E2-4205-B171-8344A52C2B9F
2026-12-29 08:30:37.686 Df dAntennaPod[40027:1bda0] [com.apple.UIKit:Orientation] <UIWindowScene: 0x11484da00> (96D3C3A6-74E2-4205-B171-8344A52C2B9F) Scene will change interface orientation: portrait (1)
2026-12-29 08:30:37.687 Df dAntennaPod[40027:1bda0] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x11484da00> (96D3C3A6-74E2-4205-B171-8344A52C2B9F)
2026-12-29 08:30:37.696 Df dAntennaPod[40027:1bda0] perf: image AppCompatImageView#7f0a022b -> ic_history.png
2026-12-29 08:30:37.698 Df dAntennaPod[40027:1bda0] perf: image AppCompatImageView#7f0a022b -> ic_chart_box.png
2026-12-29 08:30:37.702 Df dAntennaPod[40027:1bda0] droid: content frame 0,62 402x778 of 402x874 points
2026-12-29 08:30:37.713 Df dAntennaPod[40027:1bda0] [com.apple.UIKit:InterfaceStyle] Should send trait collection or coordinate space update, interface style 1 -> 1, <UIWindowScene: 0x11484da00> (96D3C3A6-74E2-4205-B171-8344A52C2B9F)
2026-12-29 08:30:37.714 Df dAntennaPod[40027:1bda0] perf: flat views 315, turned real: children 14, touches 2, fade or turn 11, moving 1, overlap 1, used directly 0
2026-12-29 08:30:37.762 Df dAntennaPod[40027:1bda0] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.dantennapod-default  persistentID: 96D3C3A6-74E2-4205-B171-8344A52C2B9F
2026-12-29 08:30:38.037 Df dAntennaPod[40027:1bda0] perf: 1 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 41.7 ms, runtime work 103 us avg, 103 us max | so far 3 s drawing, 19 stalls, 9 over 50 ms, longest 676.7 ms, work max 3383 us
## where the time went
+0s start
+2s signed
+5s booted, home screen up
+7s installed
+20s launched
+40s watched 15s
+40s input tool ready
+67s steps done
+89s recording turned into GIF and contact sheet
+93s logs read, done
