SUMMARY: PASS. launched, still running, crash reports 0, steps 2 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.vfossifycalendar (vFossifyCalendar)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.vfossifycalendar: 37318
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot up
ui up: Calendar | Search | Change view | Settings | No items found. | Type in at least 2 characters to start the search. | Event | Task | Go to previous month | December | Go to next month | 29 November | 30 November | 1 December | 2 December | 3 December | 4 December | 5 December | 6 December | 7 December | 8 December | 9 December | 10 December | 11 December | 12 December | 13 December | 14 December | 15 December | 16 December | 17 December | 18 December | 19 December | 20 December | 21 December | 22 December | 23 December | 24 December | 25 December | 26 December | 27 December | 28 December | 29 December | 30 December | 31 December | 1 January | 2 January | 3 January | 4 January | 5 January | 6 January | 7 January | 8 January | 9 January | New Event | The app hit an error (uncaught on DefaultDispatcher-worker-1
rotate left
shot left
ui left: Calendar | Search | Change view | Settings | No items found. | Type in at least 2 characters to start the search. | Event | Task | Go to previous month | December | Go to next month | 29 November | 30 November | 1 December | 2 December | 3 December | 4 December | 5 December | 6 December | 7 December | 8 December | 9 December | 10 December | 11 December | 12 December | 13 December | 14 December | 15 December | 16 December | 17 December | 18 December | 19 December | 20 December | 21 December | 22 December | 23 December | 24 December | 25 December | 26 December | 27 December | 28 December | 29 December | 30 December | 31 December | 1 January | 2 January | 3 January | 4 January | 5 January | 6 January | 7 January | 8 January | 9 January | New Event | The app hit an error (uncaught on DefaultDispatcher-worker-1
rotate portrait
shot back
ui back: Calendar | Search | Change view | Settings | No items found. | Type in at least 2 characters to start the search. | Event | Task | Go to previous month | December | Go to next month | 29 November | 30 November | 1 December | 2 December | 3 December | 4 December | 5 December | 6 December | 7 December | 8 December | 9 December | 10 December | 11 December | 12 December | 13 December | 14 December | 15 December | 16 December | 17 December | 18 December | 19 December | 20 December | 21 December | 22 December | 23 December | 24 December | 25 December | 26 December | 27 December | 28 December | 29 December | 30 December | 31 December | 1 January | 2 January | 3 January | 4 January | 5 January | 6 January | 7 January | 8 January | 9 January | New Event | The app hit an error (uncaught on DefaultDispatcher-worker-1
after the steps: still running
fps: median 14, p10 13, best 14 over 2 seconds of motion (47 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:5: lx-jni: field mNativePath J: not found
sim-console.log:7: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:8: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:25: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:26: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:34: droid-crash: uncaught on DefaultDispatcher-worker-1: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:42: droid-crash: uncaught on DefaultDispatcher-worker-1 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:46: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:47: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:58: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:79: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:95: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:177: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:178: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 1.5 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 90 ms (background, from main())
perf: first frame 3233 ms after launch, 966 ms after main()
perf: startup (ms after main): app delegate 99, didFinishLaunching 315, native libraries 323, droid start 536, Application made 538, providers 615, Application.onCreate 628, window 639, SplashActivity.onCreate 885, first frame 966
perf: stall 91 ms = app code (taps, posts) 19 ms (inflating 0 ms, 0 layouts), frame pass 8 ms (measure+layout 8 ms), drawing 77 ms (3 views), other 0 ms
perf: image AppCompatImageView#7f09052b -> ic_search_vector.png
perf: image AppCompatImageView#7f090243 -> ic_task_vector.png
perf: image MyFloatingActionButton#7f0900a5 -> ic_plus_vector.png
perf: image image -> ic_today_vector.png
perf: image image -> ic_change_view_vector.png
perf: image image -> ic_change_view_vector.png
perf: image image -> ic_repeat_outline_vector.png
perf: image image -> ic_settings_cog_vector.png
perf: image m3#ffffffff -> ic_three_dots_vector.png
perf: image AppCompatImageView#7f090526 -> ic_chevron_left_vector.png
perf: image AppCompatImageView#7f090528 -> ic_chevron_right_vector.png
perf: image AppCompatImageView#7f090526 -> ic_chevron_left_vector.png
perf: image AppCompatImageView#7f090528 -> ic_chevron_right_vector.png
perf: image AppCompatImageView#7f090526 -> ic_chevron_left_vector.png
perf: image AppCompatImageView#7f090528 -> ic_chevron_right_vector.png
perf: flat views 20, turned real: children 3, touches 10, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 334 ms = app code (taps, posts) 230 ms (inflating 110 ms, 147 layouts), frame pass 0 ms (measure+layout 68 ms), drawing 90 ms (174 views), other 14 ms
perf:   by view class (own ms x calls): SmartSwipeRefreshLayout 15 ms (measure 0.0 x2, layout 0.1 x1, create 1.7 x1, attach 13.7 x1); MySearchMenu 9 ms (measure 0.2 x2, layout 0.0 x1, create 8.6 x1, attach 0.5 x1); TextView 8 ms (measure 8.5 x2, layout 0.0 x1); ConstraintLayout 8 ms (measure 0.2 x2, layout 0.1 x1, create 7.6 x1, attach 0.0 x1); MyViewPager 6 ms (measure 5.9 x2, layout 0.1 x1); AppCompatImageView 4 ms (measure 0.0 x14, layout 0.0 x7, create 1.9 x8, attach 2.1 x8); MyFloatingActionButton 3 ms (measure 0.1 x2, layout 0.0 x1, create 3.1 x1, attach 0.4 x1); MaterialToolbar 3 ms (measure 0.0 x2, layout 0.0 x1, create 3.0 x1, attach 0.2 x1)
perf: stall 66 ms = app code (taps, posts) 1 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 65 ms
perf: 4 frames, main thread stalls 6 over 16.7 ms, 3 over 50 ms, longest 334.6 ms, runtime work 4111 us avg, 8857 us max | so far 1 s drawing, 6 stalls, 3 over 50 ms, longest 334.6 ms, work max 8857 us
perf: flat views 23, turned real: children 3, touches 10, fade or turn 1, moving 0, overlap 0, used directly 0
perf: stall 106 ms = app code (taps, posts) 100 ms (inflating 3 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 4 ms
perf: warmed 91 view classes in 7 ms (background)
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 67 ms = app code (taps, posts) 66 ms (inflating 23 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 1 ms
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 56 ms = app code (taps, posts) 51 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 4 ms
perf: 6 frames, main thread stalls 7 over 16.7 ms, 3 over 50 ms, longest 106.3 ms, runtime work 56 us avg, 121 us max | so far 2 s drawing, 13 stalls, 6 over 50 ms, longest 334.6 ms, work max 8857 us
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 58 ms = app code (taps, posts) 53 ms (inflating 8 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (97 views), other 1 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 75 ms = app code (taps, posts) 73 ms (inflating 11 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (97 views), other 0 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 76 ms = app code (taps, posts) 71 ms (inflating 8 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (97 views), other 3 ms
perf: warmed fallback fonts in 723 ms (background), each ms: 79 134 11 8 4 19 5 1 18 19 2 4 0 0 10 0 0 0
perf: text input warmed in 27 ms
perf: startup at 15 s (ms after main): app delegate 99, didFinishLaunching 315, native libraries 323, droid start 536, Application made 538, providers 615, Application.onCreate 628, window 639, SplashActivity.onCreate 885, MainActivity resumed 1127, MainActivity.onCreate 1127, text input warmed 5692
perf: stall 73 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 73 ms
perf: flat views 482, turned real: children 129, touches 10, fade or turn 9, moving 0, overlap 6, used directly 0
perf: 1 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 45.4 ms, runtime work 26 us avg, 26 us max | so far 3 s drawing, 20 stalls, 10 over 50 ms, longest 334.6 ms, work max 8857 us
perf: flat views 482, turned real: children 129, touches 10, fade or turn 9, moving 1, overlap 6, used directly 0
perf: 2 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 43.2 ms, runtime work 16 us avg, 16 us max | so far 4 s drawing, 24 stalls, 10 over 50 ms, longest 334.6 ms, work max 8857 us
## last lines of the app's output
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:25:27.086 vFossifyCalendar[37318:344715] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:66735)
    at sun.misc.Unsafe.park(Unsafe.java)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:0)
    at q80.run(Unknown Source)
2026-12-29 11:25:27.086 vFossifyCalendar[37318:344715] droid-thread: arch_disk_io_0 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:66735)
    at sun.misc.Unsafe.park(Unsafe.java)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:26096)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:25:27.086 vFossifyCalendar[37318:344715] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 11:25:27.086 vFossifyCalendar[37318:344715] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:69)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:25:36.703 vFossifyCalendar[37318:344565] lab-rotate: asked for 1 left
2026-12-29 11:25:36.840 vFossifyCalendar[37318:344565] droid: content frame 0,0 667x375 of 667x375 points
2026-12-29 11:25:36.846 vFossifyCalendar[37318:344565] perf: flat views 482, turned real: children 129, touches 10, fade or turn 9, moving 0, overlap 6, used directly 0
2026-12-29 11:25:37.107 vFossifyCalendar[37318:344565] ax: check ok, 0 views hold painted text, 0 elements
2026-12-29 11:25:37.394 vFossifyCalendar[37318:344565] perf: 1 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 45.4 ms, runtime work 26 us avg, 26 us max | so far 3 s drawing, 20 stalls, 10 over 50 ms, longest 334.6 ms, work max 8857 us
2026-12-29 11:25:45.200 vFossifyCalendar[37318:344565] lab-rotate: asked for 2 portrait
2026-12-29 11:25:45.286 vFossifyCalendar[37318:344565] droid: content frame 0,0 375x667 of 375x667 points
2026-12-29 11:25:45.288 vFossifyCalendar[37318:344565] perf: flat views 482, turned real: children 129, touches 10, fade or turn 9, moving 1, overlap 6, used directly 0
2026-12-29 11:25:45.328 vFossifyCalendar[37318:344565] droid: content frame 0,20 375x647 of 375x667 points
2026-12-29 11:25:45.408 vFossifyCalendar[37318:344565] perf: 2 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 43.2 ms, runtime work 16 us avg, 16 us max | so far 4 s drawing, 24 stalls, 10 over 50 ms, longest 334.6 ms, work max 8857 us
## app's system log (last lines, full in sim-applog.log)
2026-12-29 11:25:36.603 Df vFossifyCalendar[37318:541f5] (labrotate.dylib) lab-rotate: asked for 1 left
2026-12-29 11:25:36.603 Df vFossifyCalendar[37318:541f5] [com.apple.FrontBoard:SceneClient] [(FBSceneManager):sceneID:com.duckyisc00l.vfossifycalendar-default] Sending action(s) in update: <_UIOrientationRequestAction: 0x91c60000>
2026-12-29 11:25:36.710 Df vFossifyCalendar[37318:541f5] [com.apple.runningboard:connection] Creating side-channel connection to com.apple.runningboard
2026-12-29 11:25:36.710 Df vFossifyCalendar[37318:541f5] [com.apple.xpc:connection] [0x10d06f290] activating connection: mach=true listener=false peer=false name=com.apple.runningboard
2026-12-29 11:25:36.711 Df vFossifyCalendar[37318:541f5] [com.apple.runningboard:process] Hit the server for a process handle 129848d6000091c6 that resolved to: [app<com.duckyisc00l.vfossifycalendar((null))>:37318]
2026-12-29 11:25:36.711 Df vFossifyCalendar[37318:541f5] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.vfossifycalendar-default  persistentID: FDD81A94-7F68-4C05-92BA-19609122F509
2026-12-29 11:25:36.711 Df vFossifyCalendar[37318:541f5] [com.apple.UIKit:Orientation] <UIWindowScene: 0x10b714be0> (FDD81A94-7F68-4C05-92BA-19609122F509) Scene will change interface orientation: landscapeLeft (4)
2026-12-29 11:25:36.712 Df vFossifyCalendar[37318:541f5] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x10b714be0> (FDD81A94-7F68-4C05-92BA-19609122F509)
2026-12-29 11:25:36.740 Df vFossifyCalendar[37318:541f5] droid: content frame 0,0 667x375 of 667x375 points
2026-12-29 11:25:36.745 Df vFossifyCalendar[37318:541f5] [com.apple.UIKit:InterfaceStyle] Should send trait collection or coordinate space update, interface style 1 -> 1, <UIWindowScene: 0x10b714be0> (FDD81A94-7F68-4C05-92BA-19609122F509)
2026-12-29 11:25:36.746 Df vFossifyCalendar[37318:541f5] perf: flat views 482, turned real: children 129, touches 10, fade or turn 9, moving 0, overlap 6, used directly 0
2026-12-29 11:25:36.790 Df vFossifyCalendar[37318:541f5] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.vfossifycalendar-default  persistentID: FDD81A94-7F68-4C05-92BA-19609122F509
2026-12-29 11:25:37.007 Df vFossifyCalendar[37318:541f5] ax: check ok, 0 views hold painted text, 0 elements
2026-12-29 11:25:37.294 Df vFossifyCalendar[37318:541f5] perf: 1 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 45.4 ms, runtime work 26 us avg, 26 us max | so far 3 s drawing, 20 stalls, 10 over 50 ms, longest 334.6 ms, work max 8857 us
2026-12-29 11:25:45.100 Df vFossifyCalendar[37318:541f5] (labrotate.dylib) lab-rotate: asked for 2 portrait
2026-12-29 11:25:45.102 Df vFossifyCalendar[37318:541f5] [com.apple.FrontBoard:SceneClient] [(FBSceneManager):sceneID:com.duckyisc00l.vfossifycalendar-default] Sending action(s) in update: <_UIOrientationRequestAction: 0x91c60001>
2026-12-29 11:25:45.156 Df vFossifyCalendar[37318:541f5] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.vfossifycalendar-default  persistentID: FDD81A94-7F68-4C05-92BA-19609122F509
2026-12-29 11:25:45.156 Df vFossifyCalendar[37318:541f5] [com.apple.UIKit:Orientation] <UIWindowScene: 0x10b714be0> (FDD81A94-7F68-4C05-92BA-19609122F509) Scene will change interface orientation: portrait (1)
2026-12-29 11:25:45.156 Df vFossifyCalendar[37318:541f5] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x10b714be0> (FDD81A94-7F68-4C05-92BA-19609122F509)
2026-12-29 11:25:45.186 Df vFossifyCalendar[37318:541f5] droid: content frame 0,0 375x667 of 375x667 points
2026-12-29 11:25:45.187 Df vFossifyCalendar[37318:541f5] [com.apple.UIKit:InterfaceStyle] Should send trait collection or coordinate space update, interface style 1 -> 1, <UIWindowScene: 0x10b714be0> (FDD81A94-7F68-4C05-92BA-19609122F509)
2026-12-29 11:25:45.188 Df vFossifyCalendar[37318:541f5] perf: flat views 482, turned real: children 129, touches 10, fade or turn 9, moving 1, overlap 6, used directly 0
2026-12-29 11:25:45.204 Df vFossifyCalendar[37318:541f5] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.vfossifycalendar-default  persistentID: FDD81A94-7F68-4C05-92BA-19609122F509
2026-12-29 11:25:45.228 Df vFossifyCalendar[37318:541f5] droid: content frame 0,20 375x647 of 375x667 points
2026-12-29 11:25:45.307 Df vFossifyCalendar[37318:541f5] perf: 2 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 43.2 ms, runtime work 16 us avg, 16 us max | so far 4 s drawing, 24 stalls, 10 over 50 ms, longest 334.6 ms, work max 8857 us
## where the time went
+0s start
+3s signed
+7s booted, home screen up
+10s installed
+11s launched
+31s watched 15s
+31s input tool ready
+60s steps done
+75s recording turned into GIF and contact sheet
+77s logs read, done
