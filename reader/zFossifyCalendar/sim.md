SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.zfossifycalendar (zFossifyCalendar)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.zfossifycalendar: 91730
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: Calendar | Search | Change view | Settings | No items found. | Type in at least 2 characters to start the search. | Event | Task | Go to previous month | December | Go to next month | 29 November | 30 November | 1 December | 2 December | 3 December | 4 December | 5 December | 6 December | 7 December | 8 December | 9 December | 10 December | 11 December | 12 December | 13 December | 14 December | 15 December | 16 December | 17 December | 18 December | 19 December | 20 December | 21 December | 22 December | 23 December | 24 December | 25 December | 26 December | 27 December | 28 December | 29 December | 30 December | 31 December | 1 January | 2 January | 3 January | 4 January | 5 January | 6 January | 7 January | 8 January | 9 January | New Event | The app hit an error (uncaught on DefaultDispatcher-worker-2
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:9: lx-jni: field mNativePath J: not found
sim-console.log:11: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:12: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:26: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:27: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:35: droid-crash: uncaught on DefaultDispatcher-worker-2: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:43: droid-crash: uncaught on DefaultDispatcher-worker-2 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:44: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:47: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:56: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:83: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:97: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:175: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:176: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 2 s, process start to main() 2.1 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 1 ms
perf: stall 110 ms = app code (taps, posts) 22 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 115 ms (2 views), other 0 ms
perf: warmed the main font in 120 ms (background, from main())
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
perf: main thread busy 744 ms, at: ObjCClass.getByType:248 < ObjCClass.getFromObject:217 < ObjCObject.getObjCClass:37 < NSObject.alloc:1560394512 < ObjCObject.<init>:85 < NSObject.<init>:213 < UIResponder.<init>:60 < UIView.<init>:117 < INode$Paint.<init>:69 < INode.<init>:23 < IosBackend.create:65614 < View.nv:71903 < ViewGroup.lab$addViewInner:115 < ViewGroup.addView:106 < ViewGroup.addView:100 < ViewGroup.addView:98 < MonthViewWrapper.a < d3.a < kh3.onGlobalLayout < ViewTreeObserver$1.run:58 < Droid.guard:456 < ViewTreeObserver.dispatchOnGlobalLayout:69 < ViewTreeObserver.lab$afterLayout:37 < Droid.layoutNow0:445 < Droid.layoutNow:423 < Frames.frame:66 < Droid.create:285 < Droid$12.run:279
perf: flat views 20, turned real: children 3, touches 10, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 6777 ms after launch, 2533 ms after main()
perf: startup (ms after main): app delegate 144, didFinishLaunching 566, native libraries 598, droid start 885, Application made 886, providers 994, Application.onCreate 1013, window 1028, SplashActivity.onCreate 1367, MainActivity resumed 1636, MainActivity.onCreate 1636, first frame 2533
perf: stall 1083 ms = app code (taps, posts) 888 ms (inflating 115 ms, 147 layouts), frame pass 3 ms (measure+layout 703 ms), drawing 165 ms (176 views), other 25 ms
perf:   by view class (own ms x calls): ConstraintLayout 42 ms (measure 16.9 x2, layout 0.0 x1, create 25.1 x1, attach 0.0 x1); MySearchMenu 14 ms (measure 0.0 x2, layout 0.0 x1, create 14.0 x1, attach 0.7 x1); MyViewPager 8 ms (measure 8.6 x2, layout 0.0 x1); MyFloatingActionButton 6 ms (measure 0.0 x2, layout 0.0 x1, create 5.4 x1, attach 0.7 x1); AppCompatImageView 6 ms (measure 0.0 x14, layout 0.0 x7, create 3.2 x8, attach 2.8 x8); MaterialToolbar 5 ms (measure 0.0 x2, layout 0.0 x1, create 5.4 x1, attach 0.3 x1); MyRecyclerView 3 ms (measure 0.0 x2, layout 0.3 x1, create 3.2 x2, attach 0.4 x2); MyTextView 3 ms (measure 1.4 x6, layout 0.0 x3, create 1.6 x7, attach 0.8 x7)
perf: 2 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 1083.2 ms, runtime work 3535 us avg, 3535 us max | so far 1 s drawing, 2 stalls, 2 over 50 ms, longest 1083.2 ms, work max 3535 us
perf: stall 165 ms = app code (taps, posts) 10 ms (inflating 0 ms, 0 layouts), frame pass 7 ms (measure+layout 6 ms), drawing 0 ms (0 views), other 147 ms
perf: warmed 91 view classes in 2 ms (background)
perf: stall 130 ms = app code (taps, posts) 120 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 9 ms
perf: stall 55 ms = app code (taps, posts) 51 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 3 ms
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 163 ms = app code (taps, posts) 158 ms (inflating 13 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 3 ms
perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: flat views 39, turned real: children 3, touches 10, fade or turn 5, moving 0, overlap 0, used directly 0
perf: stall 50 ms = app code (taps, posts) 47 ms (inflating 3 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 3 ms
perf: 7 frames, main thread stalls 8 over 16.7 ms, 6 over 50 ms, longest 165.6 ms, runtime work 1166 us avg, 7086 us max | so far 2 s drawing, 10 stalls, 8 over 50 ms, longest 1083.2 ms, work max 7086 us
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 58 ms = app code (taps, posts) 53 ms (inflating 3 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 4 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 76 ms = app code (taps, posts) 75 ms (inflating 12 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (97 views), other 0 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 82 ms = app code (taps, posts) 77 ms (inflating 6 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (97 views), other 2 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 165 ms = app code (taps, posts) 161 ms (inflating 67 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (97 views), other 2 ms
perf:   by view class (own ms x calls): ImageView 21 ms (measure 0.0 x22, layout 0.0 x21, create 7.7 x153, attach 13.5 x153); TextView 14 ms (measure 1.5 x513, layout 0.0 x153, create 6.9 x174, attach 6.0 x174); ListView 13 ms (create 0.1 x3, attach 13.2 x3); LinearLayout 7 ms (measure 0.1 x299, layout 4.1 x155, create 1.0 x153, attach 2.2 x153); MonthViewWrapper 5 ms (measure 0.1 x3, layout 4.9 x3); RelativeLayout 2 ms (measure 0.4 x267, layout 1.3 x141, create 0.1 x6, attach 0.4 x6); TextClock 1 ms (measure 0.3 x12, layout 0.0 x6, create 0.9 x9, attach 0.5 x9)
perf: 2 frames, main thread stalls 4 over 16.7 ms, 4 over 50 ms, longest 165.9 ms, runtime work 68 us avg, 84 us max | so far 3 s drawing, 14 stalls, 12 over 50 ms, longest 1083.2 ms, work max 7086 us
perf: warmed fallback fonts in 696 ms (background), each ms: 144 68 21 6 4 16 0 1 2 3 23 1 1 0 0 0 0 0
perf: text input warmed in 25 ms
perf: startup at 15 s (ms after main): app delegate 144, didFinishLaunching 566, native libraries 598, droid start 885, Application made 886, providers 994, Application.onCreate 1013, window 1028, SplashActivity.onCreate 1367, MainActivity resumed 1636, MainActivity.onCreate 1636, text input warmed 6073
perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 59 ms
## last lines of the app's output
2026-12-29 13:48:26.156 zFossifyCalendar[91730:243327] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:9)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:85)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:48:26.156 zFossifyCalendar[91730:243327] droid-thread: pool-1-thread-1 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:1050)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:778)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:1680)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:48:26.157 zFossifyCalendar[91730:243327] droid-thread: arch_disk_io_0 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:1680)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:48:26.157 zFossifyCalendar[91730:243327] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:48:36.233 zFossifyCalendar[91730:242976] ax: check ok, 0 views hold painted text, 0 elements
2026-12-29 13:48:36.968 zFossifyCalendar[91730:242976] perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 59 ms
## app's system log (last lines, full in sim-applog.log)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:778)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:1680)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:48:26.157 Df zFossifyCalendar[91730:3b67f] droid-thread: arch_disk_io_0 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:1680)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:48:26.157 Df zFossifyCalendar[91730:3b67f] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:48:36.233 Df zFossifyCalendar[91730:3b520] ax: check ok, 0 views hold painted text, 0 elements
2026-12-29 13:48:36.968 Df zFossifyCalendar[91730:3b520] perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 59 ms
## where the time went
+0s start
+6s signed
+18s booted, home screen up
+22s installed
+26s launched
+48s watched 15s
+48s input tool ready
+60s steps done
+84s recording turned into GIF and contact sheet
+87s logs read, done
