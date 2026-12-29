SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dfossifycalendar (dFossifyCalendar)
simulator: iPhone 16e 9BCEBB3C-0C28-41F3-AB47-A863C2F4A483
Mach-O 64-bit executable arm64
com.duckyisc00l.dfossifycalendar: 4584
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 390x844 points (steps may give X and Y in points or as 50%)
shot main
ui main: Calendar | Search | Change view | Settings | No items found. | Type in at least 2 characters to start the search. | Event | Task | Go to previous month | November | Go to next month | 1 November | 2 November | 3 November | 4 November | 5 November | 6 November | 7 November | 8 November | 9 November | 10 November | 11 November | 12 November | 13 November | 14 November | 15 November | 16 November | 17 November | 18 November | 19 November | 20 November | 21 November | 22 November | 23 November | 24 November | 25 November | 26 November | 27 November | 28 November | 29 November | 30 November | 1 December | 2 December | 3 December | 4 December | 5 December | 6 December | 7 December | 8 December | 9 December | 10 December | 11 December | 12 December | December | 13 December | 14 December | 15 December | 16 December | 17 December | 18 December | 19 December | 20 December | 21 December | 22 December | 23 December | 24 December | 25 December | 26 December | 27 December | 28 December | 29 December | 30 December | 31 December | 1 January | 2 January | 3 January | 4 January | 5 January | 6 January | 7 January | 8 January | 9 January | January 2027 | 10 January | 11 January | 12 January | 13 January | 14 January | 15 January | 16 January | 17 January | 18 January | 19 January | 20 January | 21 January | 22 January | 23 January | 24 January | 25 January | 26 January | 27 January | 28 January | 29 January | 30 January | 31 January | 1 February | 2 February | 3 February | 4 February | 5 Februa
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:10: lx-jni: field mNativePath J: not found
sim-console.log:12: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:13: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:23: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:24: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:32: droid-crash: uncaught on DefaultDispatcher-worker-1: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:40: droid-crash: uncaught on DefaultDispatcher-worker-1 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:43: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:44: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:54: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:86: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:100: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:170: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:171: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start -0 s, process start to main() 2.0 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: first frame 3129 ms after launch, 1090 ms after main()
perf: startup (ms after main): app delegate 282, didFinishLaunching 491, native libraries 504, droid start 739, Application made 740, providers 777, Application.onCreate 786, window 806, SplashActivity.onCreate 1051, first frame 1090
perf: image AppCompatImageView#7f09052b -> ic_search_vector.png
perf: warmed the main font in 110 ms (background, from main())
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
perf: stall 254 ms = app code (taps, posts) 195 ms (inflating 117 ms, 147 layouts), frame pass 0 ms (measure+layout 47 ms), drawing 50 ms (174 views), other 9 ms
perf:   by view class (own ms x calls): MyRecyclerView 20 ms (measure 0.0 x2, layout 0.1 x1, create 3.7 x2, attach 16.5 x2); MySearchMenu 18 ms (measure 0.0 x2, layout 0.0 x1, create 17.7 x1, attach 0.3 x1); MyViewPager 6 ms (measure 6.6 x2, layout 0.0 x1); ConstraintLayout 6 ms (measure 0.2 x2, layout 0.0 x1, create 5.7 x1, attach 0.0 x1); AppCompatImageView 5 ms (measure 0.0 x14, layout 0.0 x7, create 2.4 x8, attach 2.6 x8); MyFloatingActionButton 4 ms (measure 0.0 x2, layout 0.0 x1, create 4.1 x1, attach 0.5 x1); wg 3 ms (measure 0.2 x2, layout 0.0 x1, create 3.0 x1, attach 0.2 x1); MaterialToolbar 2 ms (measure 0.0 x2, layout 0.0 x1, create 2.6 x1, attach 0.2 x1)
perf: 4 frames, main thread stalls 5 over 16.7 ms, 1 over 50 ms, longest 254.3 ms, runtime work 3559 us avg, 8262 us max | so far 1 s drawing, 5 stalls, 1 over 50 ms, longest 254.3 ms, work max 8262 us
perf: flat views 23, turned real: children 3, touches 10, fade or turn 1, moving 0, overlap 0, used directly 0
perf: warmed 91 view classes in 14 ms (background)
perf: stall 122 ms = app code (taps, posts) 119 ms (inflating 2 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 2 ms
perf: stall 56 ms = app code (taps, posts) 51 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 4 ms
perf: stall 87 ms = app code (taps, posts) 84 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 2 ms
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 85 ms = app code (taps, posts) 79 ms (inflating 17 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 5 ms
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 75 ms = app code (taps, posts) 73 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 1 ms
perf: 6 frames, main thread stalls 8 over 16.7 ms, 5 over 50 ms, longest 122.2 ms, runtime work 35 us avg, 43 us max | so far 2 s drawing, 13 stalls, 6 over 50 ms, longest 254.3 ms, work max 8262 us
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 74 ms = app code (taps, posts) 70 ms (inflating 14 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (97 views), other 1 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 109 ms = app code (taps, posts) 104 ms (inflating 6 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 4 ms (97 views), other 0 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 109 ms = app code (taps, posts) 103 ms (inflating 7 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (97 views), other 3 ms
perf: warmed fallback fonts in 599 ms (background), each ms: 72 68 20 9 2 8 0 1 0 4 2 1 3 0 1 0 1 0
perf: text input warmed in 23 ms
perf: startup at 15 s (ms after main): app delegate 282, didFinishLaunching 491, native libraries 504, droid start 739, Application made 740, providers 777, Application.onCreate 786, window 806, SplashActivity.onCreate 1051, MainActivity resumed 1238, MainActivity.onCreate 1238, text input warmed 5852
perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 55 ms
## last lines of the app's output
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:28:29.846 dFossifyCalendar[4584:531610] droid-thread: FinalizerWatchdogDaemon TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.sleepFor(Daemons.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForFinalization(Daemons.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:28:29.846 dFossifyCalendar[4584:531610] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:85)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:28:29.853 dFossifyCalendar[4584:531610] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:117)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:0)
    at q80.run(Unknown Source)
2026-12-29 09:28:29.853 dFossifyCalendar[4584:531610] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 09:28:29.853 dFossifyCalendar[4584:531610] droid-thread: pool-1-thread-1 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:117)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:0)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:1050)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:778)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
## app's system log (last lines, full in sim-applog.log)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:85)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:28:29.850 Df dFossifyCalendar[4584:81c9a] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:117)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:0)
    at q80.run(Unknown Source)
2026-12-29 09:28:29.853 Df dFossifyCalendar[4584:81c9a] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 09:28:29.853 Df dFossifyCalendar[4584:81c9a] droid-thread: pool-1-thread-1 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:117)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:0)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:1050)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:778)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
## where the time went
+0s start
+3s signed
+6s booted, home screen up
+8s installed
+10s launched
+28s watched 15s
+28s input tool ready
+39s steps done
+54s recording turned into GIF and contact sheet
+56s logs read, done
