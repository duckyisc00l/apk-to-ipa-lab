SUMMARY: PASS. launched, still running, crash reports 0, steps 2 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.yantennapod (yAntennaPod)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.yantennapod: 89729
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
fps: median 17, p10 11, best 28 over 4 seconds of motion (118 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:34: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:40: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:41: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:101: droid-missing: android.view.Window.getNavigationBarDividerColor()   [x2 similar]
sim-console.log:141: perf: image AppCompatImageView#7f0a023e -> ic_error.png   [x20 similar]
sim-console.log:180: D/WM-Processor: WorkerWrapper could not be found for 0e0d9dde-fc00-45d4-85a4-82ba2d95e912   [x6 similar]
sim-console.log:182: objc[89729]: Class UIAccessibilityLoaderWebShared is implemented in both /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.vzlRps/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x1157d0310) and /private/var/run/com.apple.security.crypte
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x11 similar]
sim-applog.log:4: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:6: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x3 similar]
sim-applog.log:9: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:12: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x6 similar]
sim-applog.log:13: [com.apple.runningboard:process] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:22: [com.apple.FrontBoard:SceneExtension] <compose failure [shared UUID]>   [x43 similar]
sim-applog.log:26: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:27: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:30: [com.apple.FrontBoard:Common] <compose failure [shared UUID]>   [x8 similar]
sim-applog.log:37: [com.apple.runningboard:general] <compose failure [shared UUID]>
sim-applog.log:73: [com.apple.dt.xctest:Default] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:78: [com.apple.app_launch_measurement:ApplicationLaunch] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:79: [com.apple.UIKit:UIScreen] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:81: [com.apple.Accessibility:AXSupportCommon] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:88: [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>   [x55 similar]
... and 27 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 6.2 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 38 ms (background, from main())
perf: first frame 7300 ms after launch, 1016 ms after main()
perf: startup (ms after main): app delegate 76, didFinishLaunching 475, native libraries 492, droid start 709, Application made 710, providers 734, Application.onCreate 758, window 767, SplashActivity resumed 958, SplashActivity.onCreate 958, first frame 1016
perf: stall 75 ms = app code (taps, posts) 20 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 22 ms (9 views), other 32 ms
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
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:27:57.981 yAntennaPod[89729:238997] droid-thread: androidx.work-2 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:8508)
    at sun.misc.Unsafe.park(Unsafe.java:10378)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:27:57.981 yAntennaPod[89729:238997] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 12:27:57.981 yAntennaPod[89729:238997] droid-thread: RxComputationThreadPool-3 WAITING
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
2026-12-29 12:28:04.641 yAntennaPod[89729:238163] lab-rotate: asked for 1 left
2026-12-29 12:28:05.122 yAntennaPod[89729:238163] droid: content frame 62,0 750x382 of 874x402 points
2026-12-29 12:28:05.271 yAntennaPod[89729:238163] perf: stall 179 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 11 ms), drawing 0 ms (0 views), other 179 ms
2026-12-29 12:28:05.310 yAntennaPod[89729:238163] perf: flat views 315, turned real: children 14, touches 2, fade or turn 11, moving 0, overlap 1, used directly 0
2026-12-29 12:28:05.334 yAntennaPod[89729:238163] perf: 1 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 179.2 ms, runtime work 499 us avg, 499 us max | so far 2 s drawing, 15 stalls, 9 over 50 ms, longest 398.6 ms, work max 3768 us
2026-12-29 12:28:14.631 yAntennaPod[89729:238163] lab-rotate: asked for 2 portrait
2026-12-29 12:28:14.834 yAntennaPod[89729:238163] perf: image AppCompatImageView#7f0a022b -> ic_history.png
2026-12-29 12:28:14.836 yAntennaPod[89729:238163] perf: image AppCompatImageView#7f0a022b -> ic_chart_box.png
2026-12-29 12:28:14.838 yAntennaPod[89729:238163] droid: content frame 0,62 402x778 of 402x874 points
2026-12-29 12:28:14.876 yAntennaPod[89729:238163] perf: stall 200 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 11 ms), drawing 0 ms (0 views), other 200 ms
2026-12-29 12:28:14.876 yAntennaPod[89729:238163] perf: flat views 315, turned real: children 14, touches 2, fade or turn 11, moving 1, overlap 1, used directly 0
2026-12-29 12:28:15.354 yAntennaPod[89729:238163] perf: 1 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 200.7 ms, runtime work 102 us avg, 102 us max | so far 3 s drawing, 19 stalls, 10 over 50 ms, longest 398.6 ms, work max 3768 us
## app's system log (last lines, full in sim-applog.log)
2026-12-29 12:28:04.954 Df yAntennaPod[89729:3a253] perf: stall 179 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 11 ms), drawing 0 ms (0 views), other 179 ms
2026-12-29 12:28:04.993 Df yAntennaPod[89729:3a253] perf: flat views 315, turned real: children 14, touches 2, fade or turn 11, moving 0, overlap 1, used directly 0
2026-12-29 12:28:04.993 Df yAntennaPod[89729:3a253] [com.apple.UIKit:KeyboardScene] <compose failure [shared UUID]>
2026-12-29 12:28:05.017 Df yAntennaPod[89729:3a253] perf: 1 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 179.2 ms, runtime work 499 us avg, 499 us max | so far 2 s drawing, 15 stalls, 9 over 50 ms, longest 398.6 ms, work max 3768 us
2026-12-29 12:28:05.121 Df yAntennaPod[89729:3a253] [com.apple.UIKit:AppLifecycle] <compose failure [shared UUID]>
2026-12-29 12:28:05.122 Df yAntennaPod[89729:3a253] [com.apple.UIKit:ScenePostSettingsUpdateResponse] <compose failure [shared UUID]>
2026-12-29 12:28:14.314 Df yAntennaPod[89729:3a253] (labrotate.dylib) lab-rotate: asked for 2 portrait
2026-12-29 12:28:14.316 Df yAntennaPod[89729:3a253] [com.apple.FrontBoard:SceneClient] <compose failure [shared UUID]>
2026-12-29 12:28:14.363 Df yAntennaPod[89729:3a253] [com.apple.UIKit:AppLifecycle] <compose failure [shared UUID]>
2026-12-29 12:28:14.363 Df yAntennaPod[89729:3a253] [com.apple.UIKit:Orientation] <compose failure [shared UUID]>
2026-12-29 12:28:14.364 Df yAntennaPod[89729:3a253] [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>
2026-12-29 12:28:14.517 Df yAntennaPod[89729:3a253] perf: image AppCompatImageView#7f0a022b -> ic_history.png
2026-12-29 12:28:14.519 Df yAntennaPod[89729:3a253] perf: image AppCompatImageView#7f0a022b -> ic_chart_box.png
2026-12-29 12:28:14.521 Df yAntennaPod[89729:3a253] droid: content frame 0,62 402x778 of 402x874 points
2026-12-29 12:28:14.526 Df yAntennaPod[89729:3a253] [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>
2026-12-29 12:28:14.526 Df yAntennaPod[89729:3a253] [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>
2026-12-29 12:28:14.559 Df yAntennaPod[89729:3a253] perf: stall 200 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 11 ms), drawing 0 ms (0 views), other 200 ms
2026-12-29 12:28:14.559 Df yAntennaPod[89729:3a253] perf: flat views 315, turned real: children 14, touches 2, fade or turn 11, moving 1, overlap 1, used directly 0
2026-12-29 12:28:14.588 Df yAntennaPod[89729:3a253] [com.apple.UIKit:AppLifecycle] <compose failure [shared UUID]>
2026-12-29 12:28:14.588 Df yAntennaPod[89729:3a253] [com.apple.UIKit:Orientation] <compose failure [shared UUID]>
2026-12-29 12:28:14.588 Df yAntennaPod[89729:3a253] [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>
2026-12-29 12:28:14.588 Df yAntennaPod[89729:3a253] [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>
2026-12-29 12:28:14.590 Df yAntennaPod[89729:3a253] [com.apple.UIKit:KeyboardScene] <compose failure [shared UUID]>
2026-12-29 12:28:14.590 Df yAntennaPod[89729:3a253] [com.apple.UIKit:AppLifecycle] <compose failure [shared UUID]>
2026-12-29 12:28:15.038 Df yAntennaPod[89729:3a253] perf: 1 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 200.7 ms, runtime work 102 us avg, 102 us max | so far 3 s drawing, 19 stalls, 10 over 50 ms, longest 398.6 ms, work max 3768 us
## where the time went
+0s start
+6s signed
+12s booted, home screen up
+14s installed
+26s launched
+46s watched 15s
+46s input tool ready
+79s steps done
+100s recording turned into GIF and contact sheet
+106s logs read, done
