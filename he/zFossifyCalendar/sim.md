SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.zfossifycalendar (zFossifyCalendar)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
app launched with: -AppleLanguages (he) -AppleLocale he_IL
com.duckyisc00l.zfossifycalendar: 64359
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: Calendar | חיפוש | שינוי תצוגה | הגדרות | לא נמצאו פריטים. | הקלד לפחות 2 תווים כדי להתחיל את החיפוש. | אירוע | משימה | עבור לחודש הקודם | דצמבר | עבור לחודש הבא | 5 דצמבר | 4 דצמבר | 3 דצמבר | 2 דצמבר | 1 דצמבר | 30 נובמבר | 29 נובמבר | 12 דצמבר | 11 דצמבר | 10 דצמבר | 9 דצמבר | 8 דצמבר | 7 דצמבר | 6 דצמבר | 19 דצמבר | 18 דצמבר | 17 דצמבר | 16 דצמבר | 15 דצמבר | 14 דצמבר | 13 דצמבר | 26 דצמבר | 25 דצמבר | 24 דצמבר | 23 דצמבר | 22 דצמבר | 21 דצמבר | 20 דצמבר | 2 ינואר | 1 ינואר | 31 דצמבר | 30 דצמבר | 29 דצמבר | 28 דצמבר | 27 דצמבר | 9 ינואר | 8 ינואר | 7 ינואר | 6 ינואר | 5 ינואר | 4 ינואר | 3 ינואר | אירוע חדש | The app hit an error (uncaught on DefaultDispatcher-worker-1
after the steps: still running
fps: no motion seen (2 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:9: lx-jni: field mNativePath J: not found
sim-console.log:11: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:12: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:24: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:25: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:34: droid-crash: uncaught on DefaultDispatcher-worker-1: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:42: droid-crash: uncaught on DefaultDispatcher-worker-1 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:45: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:47: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:54: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:85: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:99: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:176: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:177: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 2.8 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image AppCompatImageView#7f09052b -> ic_search_vector.png
perf: image AppCompatImageView#7f090243 -> ic_task_vector.png
perf: image MyFloatingActionButton#7f0900a5 -> ic_plus_vector.png
perf: image image -> ic_today_vector.png
perf: image image -> ic_change_view_vector.png
perf: image image -> ic_change_view_vector.png
perf: image image -> ic_repeat_outline_vector.png
perf: image image -> ic_settings_cog_vector.png
perf: image m3#ffffffff -> ic_three_dots_vector.png
perf: first text measure on the main thread 13 ms
perf: image AppCompatImageView#7f090526 -> ic_chevron_left_vector.png
perf: image AppCompatImageView#7f090528 -> ic_chevron_right_vector.png
perf: image AppCompatImageView#7f090526 -> ic_chevron_left_vector.png
perf: image AppCompatImageView#7f090528 -> ic_chevron_right_vector.png
perf: image AppCompatImageView#7f090526 -> ic_chevron_left_vector.png
perf: image AppCompatImageView#7f090528 -> ic_chevron_right_vector.png
perf: warmed the main font in 66 ms (background, from main())
perf: flat views 20, turned real: children 3, touches 10, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 5520 ms after launch, 1821 ms after main()
perf: startup (ms after main): app delegate 160, didFinishLaunching 450, native libraries 460, droid start 727, Application made 731, providers 803, Application.onCreate 812, window 836, SplashActivity.onCreate 1259, MainActivity resumed 1465, MainActivity.onCreate 1465, first frame 1821
perf: stall 542 ms = app code (taps, posts) 299 ms (inflating 105 ms, 147 layouts), frame pass 22 ms (measure+layout 111 ms), drawing 183 ms (176 views), other 35 ms
perf:   by view class (own ms x calls): MonthViewWrapper 25 ms (measure 0.1 x9, layout 21.6 x6, create 3.8 x3, attach 0.2 x3); wg 17 ms (measure 14.3 x2, layout 0.0 x1, create 2.8 x1, attach 0.4 x1); MySearchMenu 15 ms (measure 0.0 x2, layout 0.0 x1, create 14.4 x1, attach 0.9 x1); MyViewPager 12 ms (measure 12.1 x3, layout 0.0 x2); ConstraintLayout 10 ms (measure 0.3 x3, layout 0.0 x2, create 10.0 x1, attach 0.0 x1); AppCompatImageView 7 ms (measure 0.0 x14, layout 0.0 x7, create 3.6 x8, attach 4.1 x8); MaterialToolbar 6 ms (measure 0.0 x2, layout 0.0 x1, create 5.7 x1, attach 0.4 x1); MyTextView 4 ms (measure 1.1 x6, layout 0.0 x3, create 1.8 x7, attach 1.0 x7)
perf: stall 104 ms = app code (taps, posts) 1 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 102 ms
perf: stall 148 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 148 ms
perf: 4 frames, main thread stalls 4 over 16.7 ms, 3 over 50 ms, longest 542.2 ms, runtime work 7930 us avg, 22762 us max | so far 1 s drawing, 4 stalls, 3 over 50 ms, longest 542.2 ms, work max 22762 us
perf: flat views 23, turned real: children 3, touches 10, fade or turn 1, moving 0, overlap 0, used directly 0
perf: stall 87 ms = app code (taps, posts) 83 ms (inflating 3 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 2 ms
perf: warmed 91 view classes in 8 ms (background)
perf: stall 80 ms = app code (taps, posts) 60 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 18 ms
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 142 ms = app code (taps, posts) 136 ms (inflating 38 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 4 ms
perf:   by view class (own ms x calls): ListView 36 ms (create 0.0 x1, attach 36.1 x1); ImageView 3 ms (measure 0.0 x4, layout 0.0 x4, create 1.3 x6, attach 1.9 x6); TextClock 2 ms (measure 1.4 x12, layout 0.0 x6, create 0.7 x7, attach 0.5 x7); TextView 2 ms (measure 2.0 x2, layout 0.0 x1, create 0.1 x1, attach 0.0 x1)
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 61 ms = app code (taps, posts) 56 ms (inflating 3 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 4 ms
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 67 ms = app code (taps, posts) 63 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 3 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 104 ms = app code (taps, posts) 99 ms (inflating 16 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 6 ms (98 views), other 0 ms
perf: 6 frames, main thread stalls 7 over 16.7 ms, 6 over 50 ms, longest 142.1 ms, runtime work 61 us avg, 100 us max | so far 2 s drawing, 11 stalls, 9 over 50 ms, longest 542.2 ms, work max 22762 us
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 87 ms = app code (taps, posts) 81 ms (inflating 12 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 3 ms (98 views), other 2 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 158 ms = app code (taps, posts) 151 ms (inflating 17 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 5 ms (98 views), other 1 ms
perf: warmed fallback fonts in 689 ms (background), each ms: 99 97 11 10 0 13 1 7 0 1 0 0 13 0 0 2 1 8
perf: text input warmed in 36 ms
perf: startup at 15 s (ms after main): app delegate 160, didFinishLaunching 450, native libraries 460, droid start 727, Application made 731, providers 803, Application.onCreate 812, window 836, SplashActivity.onCreate 1259, MainActivity resumed 1465, MainActivity.onCreate 1465, text input warmed 5912
## last lines of the app's output
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:778)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:1680)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:39:02.592 zFossifyCalendar[64359:173883] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:207)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:39:02.592 zFossifyCalendar[64359:173883] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:65973)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 13:39:02.593 zFossifyCalendar[64359:173883] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:9)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:85)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:39:02.593 zFossifyCalendar[64359:173883] droid-thread: arch_disk_io_0 WAITING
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
2026-12-29 13:39:02.593 zFossifyCalendar[64359:173883] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:0)
    at q80.run(Unknown Source)
## app's system log (last lines, full in sim-applog.log)
2026-12-29 13:39:02.592 Df zFossifyCalendar[64359:2a73b] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:9)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:85)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:39:02.593 Df zFossifyCalendar[64359:2a73b] droid-thread: arch_disk_io_0 WAITING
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
2026-12-29 13:39:02.593 Df zFossifyCalendar[64359:2a73b] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:0)
    at q80.run(Unknown Source)
## where the time went
+0s start
+6s signed
+14s booted, home screen up
+17s installed
+20s launched
+40s watched 15s
+40s input tool ready
+51s steps done
+71s recording turned into GIF and contact sheet
+77s logs read, done
