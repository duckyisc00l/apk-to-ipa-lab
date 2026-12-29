SUMMARY: PASS. launched, still running, crash reports 0, steps 2 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.yfossifycalendar (yFossifyCalendar)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.yfossifycalendar: 94361
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot up
ui up: Calendar | Search | Change view | Settings | No items found. | Type in at least 2 characters to start the search. | Event | Task | Go to previous month | December | Go to next month | 29 November | 30 November | 1 December | 2 December | 3 December | 4 December | 5 December | 6 December | 7 December | 8 December | 9 December | 10 December | 11 December | 12 December | 13 December | 14 December | 15 December | 16 December | 17 December | 18 December | 19 December | 20 December | 21 December | 22 December | 23 December | 24 December | 25 December | 26 December | 27 December | 28 December | 29 December | 30 December | 31 December | 1 January | 2 January | 3 January | 4 January | 5 January | 6 January | 7 January | 8 January | 9 January | New Event | The app hit an error (uncaught on DefaultDispatcher-worker-2
rotate left
shot left
ui left: Calendar | Search | Change view | Settings | No items found. | Type in at least 2 characters to start the search. | Event | Task | Go to next month | 7 November | 14 November | 21 November | 28 November | 5 December | 12 December | Go to previous month | December | 29 November | 30 November | 1 December | 2 December | 3 December | 4 December | 6 December | 7 December | 8 December | 9 December | 10 December | 11 December | 13 December | 14 December | 15 December | 16 December | 17 December | 18 December | 19 December | 20 December | 21 December | 22 December | 23 December | 24 December | 25 December | 26 December | 27 December | 28 December | 29 December | 30 December | 31 December | 1 January | 2 January | 3 January | 4 January | 5 January | 6 January | 7 January | 8 January | 9 January | January 2027 | 10 January | 17 January | 24 January | 31 January | New Event | The app hit an error (uncaught on DefaultDispatcher-worker-2
rotate portrait
shot back
ui back: Calendar | Search | Change view | Settings | No items found. | Type in at least 2 characters to start the search. | Event | Task | Go to previous month | December | Go to next month | 29 November | 30 November | 1 December | 2 December | 3 December | 4 December | 5 December | 6 December | 7 December | 8 December | 9 December | 10 December | 11 December | 12 December | 13 December | 14 December | 15 December | 16 December | 17 December | 18 December | 19 December | 20 December | 21 December | 22 December | 23 December | 24 December | 25 December | 26 December | 27 December | 28 December | 29 December | 30 December | 31 December | 1 January | 2 January | 3 January | 4 January | 5 January | 6 January | 7 January | 8 January | 9 January | New Event | The app hit an error (uncaught on DefaultDispatcher-worker-2
after the steps: still running
fps: median 16, p10 14, best 16 over 2 seconds of motion (112 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:7: lx-jni: field mNativePath J: not found
sim-console.log:9: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:10: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:27: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:28: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:35: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:41: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:42: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:50: droid-crash: uncaught on DefaultDispatcher-worker-2: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:58: droid-crash: uncaught on DefaultDispatcher-worker-2 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:78: objc[94361]: Class UIAccessibilityLoaderWebShared is implemented in both /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.vzlRps/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x1138a4310) and /private/var/run/com.apple.security.crypte
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x11 similar]
sim-applog.log:4: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:7: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x3 similar]
sim-applog.log:8: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:11: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x6 similar]
sim-applog.log:13: [com.apple.runningboard:process] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:22: [com.apple.FrontBoard:SceneExtension] <compose failure [shared UUID]>   [x43 similar]
sim-applog.log:25: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:26: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:30: [com.apple.FrontBoard:Common] <compose failure [shared UUID]>   [x10 similar]
sim-applog.log:36: [com.apple.runningboard:general] <compose failure [shared UUID]>
sim-applog.log:70: [com.apple.dt.xctest:Default] <compose failure [shared UUID]>   [x4 similar]
... and 32 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 2 s, process start to main() 4.5 s (loading the program; ps gives whole seconds)
perf: probe on
perf: stall 57 ms = app code (taps, posts) 20 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 44 ms (1 views), other 0 ms
perf: image AppCompatImageView#7f09052b -> ic_search_vector.png
perf: image AppCompatImageView#7f090243 -> ic_task_vector.png
perf: image MyFloatingActionButton#7f0900a5 -> ic_plus_vector.png
perf: image image -> ic_today_vector.png
perf: image image -> ic_change_view_vector.png
perf: image image -> ic_change_view_vector.png
perf: image image -> ic_repeat_outline_vector.png
perf: image image -> ic_settings_cog_vector.png
perf: image m3#ffffffff -> ic_three_dots_vector.png
perf: first text measure on the main thread 0 ms
perf: image AppCompatImageView#7f090526 -> ic_chevron_left_vector.png
perf: image AppCompatImageView#7f090528 -> ic_chevron_right_vector.png
perf: image AppCompatImageView#7f090526 -> ic_chevron_left_vector.png
perf: image AppCompatImageView#7f090528 -> ic_chevron_right_vector.png
perf: image AppCompatImageView#7f090526 -> ic_chevron_left_vector.png
perf: image AppCompatImageView#7f090528 -> ic_chevron_right_vector.png
perf: warmed the main font in 324 ms (background, from main())
perf: flat views 20, turned real: children 3, touches 10, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 7787 ms after launch, 1339 ms after main()
perf: startup (ms after main): app delegate 49, didFinishLaunching 367, native libraries 376, droid start 588, Application made 589, providers 659, Application.onCreate 690, window 730, SplashActivity.onCreate 911, MainActivity resumed 1100, MainActivity.onCreate 1100, first frame 1339
perf: stall 390 ms = app code (taps, posts) 241 ms (inflating 112 ms, 147 layouts), frame pass 0 ms (measure+layout 88 ms), drawing 125 ms (175 views), other 23 ms
perf:   by view class (own ms x calls): MySearchMenu 14 ms (measure 0.0 x2, layout 0.0 x1, create 14.0 x1, attach 0.3 x1); MyViewPager 12 ms (measure 11.9 x2, layout 0.0 x1); SmartSwipeRefreshLayout 9 ms (measure 0.0 x2, layout 0.0 x1, create 9.6 x1, attach 0.1 x1); AppCompatImageView 7 ms (measure 0.0 x14, layout 0.0 x7, create 2.8 x8, attach 4.3 x8); ConstraintLayout 6 ms (measure 0.3 x2, layout 0.0 x1, create 5.7 x1, attach 0.0 x1); MyFloatingActionButton 5 ms (measure 0.0 x2, layout 0.0 x1, create 4.8 x1, attach 0.4 x1); wg 5 ms (measure 0.4 x2, layout 0.0 x1, create 4.6 x1, attach 0.2 x1); MyTextView 4 ms (measure 2.5 x6, layout 0.0 x3, create 1.4 x7, attach 0.6 x7)
perf: stall 50 ms = app code (taps, posts) 8 ms (inflating 0 ms, 0 layouts), frame pass 3 ms (measure+layout 3 ms), drawing 0 ms (0 views), other 38 ms
perf: 4 frames, main thread stalls 5 over 16.7 ms, 3 over 50 ms, longest 390.6 ms, runtime work 1220 us avg, 3547 us max | so far 1 s drawing, 5 stalls, 3 over 50 ms, longest 390.6 ms, work max 3547 us
perf: flat views 23, turned real: children 3, touches 10, fade or turn 1, moving 0, overlap 0, used directly 0
perf: stall 112 ms = app code (taps, posts) 108 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 3 ms
perf: warmed 91 view classes in 74 ms (background)
perf: stall 65 ms = app code (taps, posts) 58 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 6 ms
perf: stall 97 ms = app code (taps, posts) 93 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 3 ms
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 102 ms = app code (taps, posts) 95 ms (inflating 15 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 6 ms
perf: 3 frames, main thread stalls 5 over 16.7 ms, 4 over 50 ms, longest 112.7 ms, runtime work 65 us avg, 73 us max | so far 2 s drawing, 10 stalls, 7 over 50 ms, longest 390.6 ms, work max 3547 us
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 63 ms = app code (taps, posts) 52 ms (inflating 3 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 10 ms
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 115 ms = app code (taps, posts) 100 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 14 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 92 ms = app code (taps, posts) 76 ms (inflating 9 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 3 ms (97 views), other 12 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 110 ms = app code (taps, posts) 106 ms (inflating 16 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 4 ms (97 views), other 0 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 163 ms = app code (taps, posts) 157 ms (inflating 27 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 3 ms (97 views), other 2 ms
perf: 3 frames, main thread stalls 6 over 16.7 ms, 5 over 50 ms, longest 163.9 ms, runtime work 65 us avg, 94 us max | so far 3 s drawing, 16 stalls, 12 over 50 ms, longest 390.6 ms, work max 3547 us
perf: warmed fallback fonts in 695 ms (background), each ms: 104 73 11 9 10 33 0 1 8 16 2 1 8 1 11 0 1 0
perf: text input warmed in 111 ms
perf: stall 114 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 114 ms
perf: startup at 15 s (ms after main): app delegate 49, didFinishLaunching 367, native libraries 376, droid start 588, Application made 589, providers 659, Application.onCreate 690, window 730, SplashActivity.onCreate 911, MainActivity resumed 1100, MainActivity.onCreate 1100, text input warmed 5903
perf: stall 116 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 24 ms), drawing 0 ms (0 views), other 116 ms
perf: flat views 482, turned real: children 129, touches 10, fade or turn 9, moving 0, overlap 6, used directly 0
perf: stall 100 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 100 ms
perf: 1 frames, main thread stalls 3 over 16.7 ms, 2 over 50 ms, longest 116.0 ms, runtime work 50 us avg, 50 us max | so far 4 s drawing, 22 stalls, 15 over 50 ms, longest 390.6 ms, work max 3547 us
perf: stall 61 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 61 ms
perf: stall 126 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 31 ms), drawing 0 ms (0 views), other 126 ms
perf:   by view class (own ms x calls): MonthViewWrapper 23 ms (measure 0.5 x3, layout 22.8 x3); SmartSwipeRefreshLayout 1 ms (measure 0.0 x1, layout 1.2 x1); RelativeLayout 1 ms (measure 0.1 x4, layout 0.9 x4)
perf: flat views 482, turned real: children 129, touches 10, fade or turn 9, moving 1, overlap 6, used directly 0
perf: stall 150 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 150 ms
perf: 1 frames, main thread stalls 4 over 16.7 ms, 2 over 50 ms, longest 150.5 ms, runtime work 21 us avg, 21 us max | so far 5 s drawing, 27 stalls, 18 over 50 ms, longest 390.6 ms, work max 3547 us
## last lines of the app's output
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:778)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:30:09.176 yFossifyCalendar[94361:249868] droid-thread: DefaultDispatcher-worker-1 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at q80.run(Unknown Source)
2026-12-29 12:30:09.177 yFossifyCalendar[94361:249868] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:197)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:30:09.178 yFossifyCalendar[94361:249868] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:30:09.178 yFossifyCalendar[94361:249868] droid-thread: arch_disk_io_0 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:45466)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:30:09.178 yFossifyCalendar[94361:249868] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:30:08.861 Df yFossifyCalendar[94361:3d00c] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:30:08.861 Df yFossifyCalendar[94361:3d00c] droid-thread: arch_disk_io_0 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:45466)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:30:08.862 Df yFossifyCalendar[94361:3d00c] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
## where the time went
+0s start
+5s signed
+10s booted, home screen up
+15s installed
+18s launched
+42s watched 15s
+42s input tool ready
+75s steps done
+91s recording turned into GIF and contact sheet
+95s logs read, done
