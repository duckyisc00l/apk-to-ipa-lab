SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.yfossifycalendar (yFossifyCalendar)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.yfossifycalendar: 14728
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot main
ui main: Calendar | Search | Change view | Settings | No items found. | Type in at least 2 characters to start the search. | Event | Task | Go to previous month | December | Go to next month | 29 November | 30 November | 1 December | 2 December | 3 December | 4 December | 5 December | 6 December | 7 December | 8 December | 9 December | 10 December | 11 December | 12 December | 13 December | 14 December | 15 December | 16 December | 17 December | 18 December | 19 December | 20 December | 21 December | 22 December | 23 December | 24 December | 25 December | 26 December | 27 December | 28 December | 29 December | 30 December | 31 December | 1 January | 2 January | 3 January | 4 January | 5 January | 6 January | 7 January | 8 January | 9 January | New Event | The app hit an error (uncaught on DefaultDispatcher-worker-2
after the steps: still running
fps: median 3, p10 3, best 3 over 1 seconds of motion (7 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:9: lx-jni: field mNativePath J: not found
sim-console.log:11: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:12: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:27: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:28: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:36: droid-crash: uncaught on DefaultDispatcher-worker-2: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:44: droid-crash: uncaught on DefaultDispatcher-worker-2 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:45: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:46: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:57: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:77: objc[14728]: Class UIAccessibilityLoaderWebShared is implemented in both /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.vzlRps/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x114b94310) and /private/var/run/com.apple.security.crypte
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x10 similar]
sim-applog.log:4: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:7: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x3 similar]
sim-applog.log:8: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:11: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x5 similar]
sim-applog.log:13: [com.apple.runningboard:process] <compose failure [shared UUID]>
sim-applog.log:22: [com.apple.FrontBoard:SceneExtension] <compose failure [shared UUID]>   [x43 similar]
sim-applog.log:26: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:27: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:35: [com.apple.FrontBoard:Common] <compose failure [shared UUID]>   [x10 similar]
sim-applog.log:44: [com.apple.runningboard:general] <compose failure [shared UUID]>
sim-applog.log:72: [com.apple.dt.xctest:Default] <compose failure [shared UUID]>   [x4 similar]
... and 31 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 4.4 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: first frame 6526 ms after launch, 1131 ms after main()
perf: startup (ms after main): app delegate 140, didFinishLaunching 426, native libraries 435, droid start 666, Application made 667, providers 805, Application.onCreate 818, window 870, SplashActivity.onCreate 1045, first frame 1131
perf: stall 98 ms = app code (taps, posts) 21 ms (inflating 0 ms, 0 layouts), frame pass 8 ms (measure+layout 8 ms), drawing 58 ms (3 views), other 9 ms
perf: warmed the main font in 522 ms (background, from main())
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
perf: stall 412 ms = app code (taps, posts) 247 ms (inflating 121 ms, 147 layouts), frame pass 0 ms (measure+layout 82 ms), drawing 134 ms (174 views), other 30 ms
perf:   by view class (own ms x calls): MyTextView 16 ms (measure 15.1 x6, layout 0.0 x3, create 1.3 x7, attach 0.5 x7); ConstraintLayout 16 ms (measure 0.5 x2, layout 0.0 x1, create 15.4 x1, attach 0.1 x1); MySearchMenu 8 ms (measure 0.0 x2, layout 0.0 x1, create 8.3 x1, attach 0.3 x1); TextView 8 ms (measure 8.4 x2, layout 0.0 x1); AppCompatImageView 8 ms (measure 0.0 x14, layout 0.0 x7, create 4.4 x8, attach 3.6 x8); MyViewPager 7 ms (measure 7.3 x2, layout 0.0 x1); MonthViewWrapper 4 ms (measure 0.0 x6, layout 0.1 x3, create 4.2 x3, attach 0.1 x3); MyFloatingActionButton 3 ms (measure 0.0 x2, layout 0.0 x1, create 2.7 x1, attach 0.3 x1)
perf: 4 frames, main thread stalls 3 over 16.7 ms, 2 over 50 ms, longest 412.7 ms, runtime work 3744 us avg, 8828 us max | so far 1 s drawing, 3 stalls, 2 over 50 ms, longest 412.7 ms, work max 8828 us
perf: flat views 23, turned real: children 3, touches 10, fade or turn 1, moving 0, overlap 0, used directly 0
perf: warmed 91 view classes in 5 ms (background)
perf: stall 141 ms = app code (taps, posts) 136 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 4 ms
perf: stall 75 ms = app code (taps, posts) 64 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 10 ms
perf: stall 135 ms = app code (taps, posts) 127 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 7 ms
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 116 ms = app code (taps, posts) 109 ms (inflating 29 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 6 ms
perf: 3 frames, main thread stalls 6 over 16.7 ms, 4 over 50 ms, longest 141.2 ms, runtime work 84 us avg, 107 us max | so far 2 s drawing, 9 stalls, 6 over 50 ms, longest 412.7 ms, work max 8828 us
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 111 ms = app code (taps, posts) 106 ms (inflating 3 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 4 ms
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 149 ms = app code (taps, posts) 131 ms (inflating 2 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 16 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 130 ms = app code (taps, posts) 105 ms (inflating 24 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 3 ms (97 views), other 21 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: flat views 336, turned real: children 87, touches 10, fade or turn 8, moving 0, overlap 2, used directly 0
perf: stall 189 ms = app code (taps, posts) 126 ms (inflating 25 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 4 ms (97 views), other 58 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 144 ms = app code (taps, posts) 138 ms (inflating 13 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (97 views), other 3 ms
perf: 3 frames, main thread stalls 6 over 16.7 ms, 5 over 50 ms, longest 189.6 ms, runtime work 60 us avg, 86 us max | so far 3 s drawing, 15 stalls, 11 over 50 ms, longest 412.7 ms, work max 8828 us
perf: warmed fallback fonts in 795 ms (background), each ms: 181 92 23 16 10 35 1 2 18 9 3 0 2 1 0 0 2 0
perf: text input warmed in 115 ms
perf: stall 120 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 120 ms
perf: startup at 15 s (ms after main): app delegate 140, didFinishLaunching 426, native libraries 435, droid start 666, Application made 667, providers 805, Application.onCreate 818, window 870, SplashActivity.onCreate 1045, MainActivity resumed 1296, MainActivity.onCreate 1296, text input warmed 6031
## last lines of the app's output
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:01:49.224 yFossifyCalendar[14728:48935] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:197)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:01:49.224 yFossifyCalendar[14728:48935] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:10908)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:277)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:01:49.224 yFossifyCalendar[14728:48935] droid-thread: pool-1-thread-1 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:1050)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:778)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:01:49.225 yFossifyCalendar[14728:48935] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:01:49.226 yFossifyCalendar[14728:48935] droid-thread: DefaultDispatcher-worker-1 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at q80.run(Unknown Source)
2026-12-29 12:01:59.450 yFossifyCalendar[14728:48584] ax: check ok, 0 views hold painted text, 0 elements
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:1050)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:778)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:01:48.908 Df yFossifyCalendar[14728:bf27] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:01:48.910 Df yFossifyCalendar[14728:bf27] droid-thread: DefaultDispatcher-worker-1 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at q80.run(Unknown Source)
2026-12-29 12:01:59.133 Df yFossifyCalendar[14728:bdc8] ax: check ok, 0 views hold painted text, 0 elements
2026-12-29 12:02:03.269 Df yFossifyCalendar[14728:bdc8] [com.apple.Accessibility:AXCommon] Loading PDFKit
## where the time went
+0s start
+9s signed
+16s booted, home screen up
+19s installed
+23s launched
+47s watched 15s
+47s input tool ready
+64s steps done
+102s recording turned into GIF and contact sheet
+107s logs read, done
