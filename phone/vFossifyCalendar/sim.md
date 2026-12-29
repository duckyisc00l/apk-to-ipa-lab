SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.vfossifycalendar (vFossifyCalendar)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.vfossifycalendar: 70369
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: Calendar | Search | Change view | Settings | No items found. | Type in at least 2 characters to start the search. | Event | Task | Go to previous month | December | Go to next month | 29 November | 30 November | 1 December | 2 December | 3 December | 4 December | 5 December | 6 December | 7 December | 8 December | 9 December | 10 December | 11 December | 12 December | 13 December | 14 December | 15 December | 16 December | 17 December | 18 December | 19 December | 20 December | 21 December | 22 December | 23 December | 24 December | 25 December | 26 December | 27 December | 28 December | 29 December | 30 December | 31 December | 1 January | 2 January | 3 January | 4 January | 5 January | 6 January | 7 January | 8 January | 9 January | New Event | The app hit an error (uncaught on DefaultDispatcher-worker-1
after the steps: still running
fps: no motion seen (3 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:7: lx-jni: field mNativePath J: not found
sim-console.log:9: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:10: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:27: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:28: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:36: droid-crash: uncaught on DefaultDispatcher-worker-1: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:44: droid-crash: uncaught on DefaultDispatcher-worker-1 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:45: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:48: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:57: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:83: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:97: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:177: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:178: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 2.3 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: first frame 3642 ms after launch, 902 ms after main()
perf: startup (ms after main): app delegate 75, didFinishLaunching 253, native libraries 262, droid start 507, Application made 508, providers 572, Application.onCreate 583, window 603, SplashActivity.onCreate 870, first frame 902
perf: image AppCompatImageView#7f09052b -> ic_search_vector.png
perf: image AppCompatImageView#7f090243 -> ic_task_vector.png
perf: image MyFloatingActionButton#7f0900a5 -> ic_plus_vector.png
perf: image image -> ic_today_vector.png
perf: image image -> ic_change_view_vector.png
perf: image image -> ic_change_view_vector.png
perf: image image -> ic_repeat_outline_vector.png
perf: image image -> ic_settings_cog_vector.png
perf: warmed the main font in 194 ms (background, from main())
perf: image m3#ffffffff -> ic_three_dots_vector.png
perf: image AppCompatImageView#7f090526 -> ic_chevron_left_vector.png
perf: image AppCompatImageView#7f090528 -> ic_chevron_right_vector.png
perf: image AppCompatImageView#7f090526 -> ic_chevron_left_vector.png
perf: image AppCompatImageView#7f090528 -> ic_chevron_right_vector.png
perf: image AppCompatImageView#7f090526 -> ic_chevron_left_vector.png
perf: image AppCompatImageView#7f090528 -> ic_chevron_right_vector.png
perf: flat views 20, turned real: children 3, touches 10, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 341 ms = app code (taps, posts) 216 ms (inflating 101 ms, 147 layouts), frame pass 0 ms (measure+layout 75 ms), drawing 105 ms (176 views), other 19 ms
perf:   by view class (own ms x calls): ConstraintLayout 11 ms (measure 0.2 x2, layout 0.0 x1, create 11.4 x1, attach 0.0 x1); MyViewPager 7 ms (measure 7.0 x2, layout 0.0 x1); MySearchMenu 6 ms (measure 0.0 x2, layout 0.0 x1, create 5.6 x1, attach 0.3 x1); AppCompatImageView 5 ms (measure 0.0 x14, layout 0.0 x7, create 2.8 x8, attach 2.3 x8); wg 3 ms (measure 0.4 x2, layout 0.0 x1, create 2.4 x1, attach 0.2 x1); MyFloatingActionButton 2 ms (measure 0.0 x2, layout 0.0 x1, create 2.4 x1, attach 0.3 x1); MyTextView 2 ms (measure 0.7 x6, layout 0.0 x3, create 1.1 x7, attach 0.7 x7); MaterialToolbar 2 ms (measure 0.0 x2, layout 0.0 x1, create 2.1 x1, attach 0.1 x1)
perf: stall 73 ms = app code (taps, posts) 5 ms (inflating 0 ms, 0 layouts), frame pass 4 ms (measure+layout 4 ms), drawing 5 ms (136 views), other 58 ms
perf: 5 frames, main thread stalls 6 over 16.7 ms, 2 over 50 ms, longest 341.3 ms, runtime work 1642 us avg, 4626 us max | so far 1 s drawing, 6 stalls, 2 over 50 ms, longest 341.3 ms, work max 4626 us
perf: flat views 23, turned real: children 3, touches 10, fade or turn 1, moving 0, overlap 0, used directly 0
perf: stall 61 ms = app code (taps, posts) 56 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 3 ms
perf: warmed 91 view classes in 11 ms (background)
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 76 ms = app code (taps, posts) 72 ms (inflating 21 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 3 ms
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 65 ms = app code (taps, posts) 61 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 4 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 62 ms = app code (taps, posts) 59 ms (inflating 11 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (97 views), other 1 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 59 ms = app code (taps, posts) 58 ms (inflating 8 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (97 views), other 0 ms
perf: 6 frames, main thread stalls 9 over 16.7 ms, 5 over 50 ms, longest 76.8 ms, runtime work 60 us avg, 120 us max | so far 2 s drawing, 15 stalls, 7 over 50 ms, longest 341.3 ms, work max 4626 us
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 69 ms = app code (taps, posts) 67 ms (inflating 7 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (97 views), other 1 ms
perf: warmed fallback fonts in 446 ms (background), each ms: 9 3 1 8 0 1 0 1 0 10 0 0 3 2 0 1 0 0
perf: text input warmed in 18 ms
perf: startup at 15 s (ms after main): app delegate 75, didFinishLaunching 253, native libraries 262, droid start 507, Application made 508, providers 572, Application.onCreate 583, window 603, SplashActivity.onCreate 870, MainActivity resumed 1042, MainActivity.onCreate 1042, text input warmed 5676
## last lines of the app's output
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:35:55.916 vFossifyCalendar[70369:424978] droid-thread: arch_disk_io_0 WAITING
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
2026-12-29 11:35:55.916 vFossifyCalendar[70369:424978] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:35:55.916 vFossifyCalendar[70369:424978] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:197)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:65636)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:35:55.917 vFossifyCalendar[70369:424978] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:69)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:35:55.917 vFossifyCalendar[70369:424978] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:66735)
    at sun.misc.Unsafe.park(Unsafe.java)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:0)
    at q80.run(Unknown Source)
2026-12-29 11:36:05.923 vFossifyCalendar[70369:424907] ax: check ok, 0 views hold painted text, 0 elements
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:35:55.816 Df vFossifyCalendar[70369:67c12] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:197)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:65636)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:35:55.816 Df vFossifyCalendar[70369:67c12] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:69)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:35:55.817 Df vFossifyCalendar[70369:67c12] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:66735)
    at sun.misc.Unsafe.park(Unsafe.java)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:0)
    at q80.run(Unknown Source)
2026-12-29 11:36:05.823 Df vFossifyCalendar[70369:67bcb] ax: check ok, 0 views hold painted text, 0 elements
## where the time went
+0s start
+4s signed
+11s booted, home screen up
+14s installed
+16s launched
+35s watched 15s
+35s input tool ready
+47s steps done
+66s recording turned into GIF and contact sheet
+69s logs read, done
