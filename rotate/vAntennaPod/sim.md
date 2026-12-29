SUMMARY: PASS. launched, still running, crash reports 0, steps 2 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.vantennapod (vAntennaPod)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.vantennapod: 32589
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot up
ui up: AntennaPod | Home | Search | Welcome to AntennaPod! | You are not subscribed to any podcasts yet. Open the menu to | Queue | Inbox | Subscriptions | More
rotate left
shot left
ui left: AntennaPod | Home | Search | Welcome to AntennaPod! | You are not subscribed to any podcasts yet. Open the menu to | Queue | Inbox | Subscriptions | More
rotate portrait
shot back
ui back: AntennaPod | Home | Search | Welcome to AntennaPod! | You are not subscribed to any podcasts yet. Open the menu to | Queue | Inbox | Subscriptions | More
after the steps: still running
fps: median 13, p10 5, best 19 over 3 seconds of motion (47 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:41: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:48: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:49: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:109: droid-missing: android.view.Window.getNavigationBarDividerColor()   [x2 similar]
sim-console.log:149: perf: image AppCompatImageView#7f0a023e -> ic_error.png   [x20 similar]
sim-console.log:188: D/WM-Processor: WorkerWrapper could not be found for be6e126b-1779-4c12-ac41-c9900f8b4961   [x6 similar]
sim-applog.log:7: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:83: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:98: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:162: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:163: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 1.4 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 81 ms (background, from main())
perf: first frame 2299 ms after launch, 681 ms after main()
perf: startup (ms after main): app delegate 70, didFinishLaunching 198, native libraries 222, droid start 411, Application made 411, providers 434, Application.onCreate 464, window 480, SplashActivity resumed 653, SplashActivity.onCreate 653, first frame 681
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
perf: image AppCompatImageView#7f0a023e -> ic_error.png
## last lines of the app's output
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:213)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:24:18.866 vAntennaPod[32589:333384] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:53)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:24:18.866 vAntennaPod[32589:333384] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:24:18.866 vAntennaPod[32589:333384] droid-thread: androidx.work-2 WAITING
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
2026-12-29 11:24:22.945 vAntennaPod[32589:333312] lab-rotate: asked for 1 left
2026-12-29 11:24:23.097 vAntennaPod[32589:333312] droid: content frame 0,0 667x375 of 667x375 points
2026-12-29 11:24:23.147 vAntennaPod[32589:333312] perf: flat views 315, turned real: children 14, touches 2, fade or turn 11, moving 0, overlap 2, used directly 0
2026-12-29 11:24:24.110 vAntennaPod[32589:333312] perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 41.0 ms, runtime work 263 us avg, 263 us max | so far 2 s drawing, 10 stalls, 4 over 50 ms, longest 391.9 ms, work max 3654 us
2026-12-29 11:24:30.441 vAntennaPod[32589:333312] lab-rotate: asked for 2 portrait
2026-12-29 11:24:30.494 vAntennaPod[32589:333312] perf: image AppCompatImageView#7f0a022b -> ic_history.png
2026-12-29 11:24:30.497 vAntennaPod[32589:333312] perf: image AppCompatImageView#7f0a022b -> ic_chart_box.png
2026-12-29 11:24:30.499 vAntennaPod[32589:333312] droid: content frame 0,0 375x667 of 375x667 points
2026-12-29 11:24:30.501 vAntennaPod[32589:333312] perf: flat views 315, turned real: children 14, touches 2, fade or turn 11, moving 1, overlap 2, used directly 0
2026-12-29 11:24:30.520 vAntennaPod[32589:333312] droid: content frame 0,20 375x647 of 375x667 points
2026-12-29 11:24:31.137 vAntennaPod[32589:333312] perf: 1 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 32.8 ms, runtime work 185 us avg, 185 us max | so far 3 s drawing, 12 stalls, 4 over 50 ms, longest 391.9 ms, work max 3654 us
## app's system log (last lines, full in sim-applog.log)
2026-12-29 11:24:22.847 Df vAntennaPod[32589:51600] [com.apple.FrontBoard:SceneClient] [(FBSceneManager):sceneID:com.duckyisc00l.vantennapod-default] Sending action(s) in update: <_UIOrientationRequestAction: 0x7f4d0000>
2026-12-29 11:24:22.979 Df vAntennaPod[32589:51600] [com.apple.runningboard:connection] Creating side-channel connection to com.apple.runningboard
2026-12-29 11:24:22.979 Df vAntennaPod[32589:51600] [com.apple.xpc:connection] [0x10e845140] activating connection: mach=true listener=false peer=false name=com.apple.runningboard
2026-12-29 11:24:22.981 Df vAntennaPod[32589:51600] [com.apple.runningboard:process] Hit the server for a process handle 15b88f5e00007f4d that resolved to: [app<com.duckyisc00l.vantennapod((null))>:32589]
2026-12-29 11:24:22.981 Df vAntennaPod[32589:51600] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.vantennapod-default  persistentID: 7820A713-C7C8-4596-A572-83BABACCF952
2026-12-29 11:24:22.981 Df vAntennaPod[32589:51600] [com.apple.UIKit:Orientation] <UIWindowScene: 0x10e80f6d0> (7820A713-C7C8-4596-A572-83BABACCF952) Scene will change interface orientation: landscapeLeft (4)
2026-12-29 11:24:22.982 Df vAntennaPod[32589:51600] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x10e80f6d0> (7820A713-C7C8-4596-A572-83BABACCF952)
2026-12-29 11:24:22.997 Df vAntennaPod[32589:51600] droid: content frame 0,0 667x375 of 667x375 points
2026-12-29 11:24:23.005 Df vAntennaPod[32589:51600] [com.apple.UIKit:InterfaceStyle] Should send trait collection or coordinate space update, interface style 1 -> 1, <UIWindowScene: 0x10e80f6d0> (7820A713-C7C8-4596-A572-83BABACCF952)
2026-12-29 11:24:23.046 Df vAntennaPod[32589:51600] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.vantennapod-default  persistentID: 7820A713-C7C8-4596-A572-83BABACCF952
2026-12-29 11:24:23.047 Df vAntennaPod[32589:51600] perf: flat views 315, turned real: children 14, touches 2, fade or turn 11, moving 0, overlap 2, used directly 0
2026-12-29 11:24:24.010 Df vAntennaPod[32589:51600] perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 41.0 ms, runtime work 263 us avg, 263 us max | so far 2 s drawing, 10 stalls, 4 over 50 ms, longest 391.9 ms, work max 3654 us
2026-12-29 11:24:30.341 Df vAntennaPod[32589:51600] (labrotate.dylib) lab-rotate: asked for 2 portrait
2026-12-29 11:24:30.341 Df vAntennaPod[32589:51600] [com.apple.FrontBoard:SceneClient] [(FBSceneManager):sceneID:com.duckyisc00l.vantennapod-default] Sending action(s) in update: <_UIOrientationRequestAction: 0x7f4d0001>
2026-12-29 11:24:30.372 Df vAntennaPod[32589:51600] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.vantennapod-default  persistentID: 7820A713-C7C8-4596-A572-83BABACCF952
2026-12-29 11:24:30.372 Df vAntennaPod[32589:51600] [com.apple.UIKit:Orientation] <UIWindowScene: 0x10e80f6d0> (7820A713-C7C8-4596-A572-83BABACCF952) Scene will change interface orientation: portrait (1)
2026-12-29 11:24:30.373 Df vAntennaPod[32589:51600] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x10e80f6d0> (7820A713-C7C8-4596-A572-83BABACCF952)
2026-12-29 11:24:30.394 Df vAntennaPod[32589:51600] perf: image AppCompatImageView#7f0a022b -> ic_history.png
2026-12-29 11:24:30.396 Df vAntennaPod[32589:51600] perf: image AppCompatImageView#7f0a022b -> ic_chart_box.png
2026-12-29 11:24:30.398 Df vAntennaPod[32589:51600] droid: content frame 0,0 375x667 of 375x667 points
2026-12-29 11:24:30.400 Df vAntennaPod[32589:51600] [com.apple.UIKit:InterfaceStyle] Should send trait collection or coordinate space update, interface style 1 -> 1, <UIWindowScene: 0x10e80f6d0> (7820A713-C7C8-4596-A572-83BABACCF952)
2026-12-29 11:24:30.401 Df vAntennaPod[32589:51600] perf: flat views 315, turned real: children 14, touches 2, fade or turn 11, moving 1, overlap 2, used directly 0
2026-12-29 11:24:30.417 Df vAntennaPod[32589:51600] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.vantennapod-default  persistentID: 7820A713-C7C8-4596-A572-83BABACCF952
2026-12-29 11:24:30.420 Df vAntennaPod[32589:51600] droid: content frame 0,20 375x647 of 375x667 points
2026-12-29 11:24:31.037 Df vAntennaPod[32589:51600] perf: 1 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 32.8 ms, runtime work 185 us avg, 185 us max | so far 3 s drawing, 12 stalls, 4 over 50 ms, longest 391.9 ms, work max 3654 us
## where the time went
+0s start
+5s signed
+9s booted, home screen up
+10s installed
+18s launched
+36s watched 15s
+36s input tool ready
+59s steps done
+71s recording turned into GIF and contact sheet
+73s logs read, done
