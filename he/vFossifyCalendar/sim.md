SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.vfossifycalendar (vFossifyCalendar)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
app launched with: -AppleLanguages (he) -AppleLocale he_IL
com.duckyisc00l.vfossifycalendar: 75777
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: Calendar | חיפוש | שינוי תצוגה | הגדרות | לא נמצאו פריטים. | הקלד לפחות 2 תווים כדי להתחיל את החיפוש. | אירוע | משימה | עבור לחודש הקודם | דצמבר | עבור לחודש הבא | 5 דצמבר | 4 דצמבר | 3 דצמבר | 2 דצמבר | 1 דצמבר | 30 נובמבר | 29 נובמבר | 12 דצמבר | 11 דצמבר | 10 דצמבר | 9 דצמבר | 8 דצמבר | 7 דצמבר | 6 דצמבר | 19 דצמבר | 18 דצמבר | 17 דצמבר | 16 דצמבר | 15 דצמבר | 14 דצמבר | 13 דצמבר | 26 דצמבר | 25 דצמבר | 24 דצמבר | 23 דצמבר | 22 דצמבר | 21 דצמבר | 20 דצמבר | 2 ינואר | 1 ינואר | 31 דצמבר | 30 דצמבר | 29 דצמבר | 28 דצמבר | 27 דצמבר | 9 ינואר | 8 ינואר | 7 ינואר | 6 ינואר | 5 ינואר | 4 ינואר | 3 ינואר | אירוע חדש | The app hit an error (uncaught on DefaultDispatcher-worker-1
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:7: lx-jni: field mNativePath J: not found
sim-console.log:9: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:10: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:26: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:27: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:35: droid-crash: uncaught on DefaultDispatcher-worker-1: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:43: droid-crash: uncaught on DefaultDispatcher-worker-1 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:46: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:47: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:56: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:83: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:97: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:172: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:173: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 2.0 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: stall 60 ms = app code (taps, posts) 14 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 90 ms (2 views), other 0 ms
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
perf: warmed the main font in 87 ms (background, from main())
perf: first frame 3666 ms after launch, 1288 ms after main()
perf: startup (ms after main): app delegate 94, didFinishLaunching 243, native libraries 258, droid start 474, Application made 476, providers 537, Application.onCreate 551, window 568, SplashActivity.onCreate 866, MainActivity resumed 1069, MainActivity.onCreate 1069, first frame 1288
perf: stall 375 ms = app code (taps, posts) 234 ms (inflating 80 ms, 147 layouts), frame pass 5 ms (measure+layout 75 ms), drawing 118 ms (176 views), other 15 ms
perf:   by view class (own ms x calls): wg 10 ms (measure 8.1 x2, layout 0.0 x1, create 2.3 x1, attach 0.1 x1); MyViewPager 9 ms (measure 9.8 x3, layout 0.1 x2); MySearchMenu 9 ms (measure 0.0 x2, layout 0.0 x1, create 9.0 x1, attach 0.3 x1); MonthViewWrapper 7 ms (measure 0.1 x9, layout 4.8 x6, create 2.0 x3, attach 0.0 x3); ConstraintLayout 6 ms (measure 0.2 x3, layout 0.0 x2, create 6.4 x1, attach 0.0 x1); AppCompatImageView 5 ms (measure 0.0 x14, layout 0.0 x7, create 2.5 x8, attach 2.9 x8); MaterialToolbar 4 ms (measure 0.0 x2, layout 0.0 x1, create 3.8 x1, attach 0.2 x1); MyRecyclerView 3 ms (measure 0.0 x2, layout 0.2 x1, create 2.6 x2, attach 0.3 x2)
perf: 5 frames, main thread stalls 5 over 16.7 ms, 2 over 50 ms, longest 375.1 ms, runtime work 1627 us avg, 5683 us max | so far 1 s drawing, 5 stalls, 2 over 50 ms, longest 375.1 ms, work max 5683 us
perf: flat views 23, turned real: children 3, touches 10, fade or turn 1, moving 0, overlap 0, used directly 0
perf: warmed 91 view classes in 4 ms (background)
perf: stall 86 ms = app code (taps, posts) 73 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 13 ms
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 160 ms = app code (taps, posts) 124 ms (inflating 36 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 35 ms
perf:   by view class (own ms x calls): ListView 34 ms (create 0.1 x1, attach 34.3 x1); ImageView 2 ms (measure 0.0 x4, layout 0.0 x4, create 0.7 x6, attach 1.5 x6); TextClock 1 ms (measure 0.4 x12, layout 0.0 x6, create 0.5 x7, attach 0.6 x7)
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 65 ms = app code (taps, posts) 58 ms (inflating 2 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 6 ms
perf: 6 frames, main thread stalls 6 over 16.7 ms, 3 over 50 ms, longest 160.6 ms, runtime work 97 us avg, 155 us max | so far 2 s drawing, 11 stalls, 5 over 50 ms, longest 375.1 ms, work max 5683 us
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 73 ms = app code (taps, posts) 72 ms (inflating 14 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 3 ms (98 views), other 0 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 63 ms = app code (taps, posts) 61 ms (inflating 9 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 3 ms (98 views), other 0 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 91 ms = app code (taps, posts) 89 ms (inflating 9 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (98 views), other 0 ms
perf: warmed fallback fonts in 622 ms (background), each ms: 105 72 12 4 0 9 1 0 7 2 1 0 1 0 0 0 0 0
perf: text input warmed in 21 ms
perf: startup at 15 s (ms after main): app delegate 94, didFinishLaunching 243, native libraries 258, droid start 474, Application made 476, providers 537, Application.onCreate 551, window 568, SplashActivity.onCreate 866, MainActivity resumed 1069, MainActivity.onCreate 1069, text input warmed 5604
## last lines of the app's output
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:66735)
    at sun.misc.Unsafe.park(Unsafe.java)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:0)
    at q80.run(Unknown Source)
2026-12-29 11:08:06.543 vFossifyCalendar[75777:197484] droid-thread: arch_disk_io_0 WAITING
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
2026-12-29 11:08:06.543 vFossifyCalendar[75777:197484] droid-thread: pool-1-thread-1 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:66735)
    at sun.misc.Unsafe.park(Unsafe.java)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:778)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:26096)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:08:06.543 vFossifyCalendar[75777:197484] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:08:06.543 vFossifyCalendar[75777:197484] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15168)
    at java.lang.Thread.getAllStackTraces(Thread.java)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:08:16.653 vFossifyCalendar[75777:197420] ax: check ok, 0 views hold painted text, 0 elements
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:08:06.443 Df vFossifyCalendar[75777:3036c] droid-thread: pool-1-thread-1 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:66735)
    at sun.misc.Unsafe.park(Unsafe.java)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:778)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:26096)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:08:06.443 Df vFossifyCalendar[75777:3036c] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:08:06.443 Df vFossifyCalendar[75777:3036c] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15168)
    at java.lang.Thread.getAllStackTraces(Thread.java)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:08:16.553 Df vFossifyCalendar[75777:3032c] ax: check ok, 0 views hold painted text, 0 elements
## where the time went
+0s start
+3s signed
+8s booted, home screen up
+10s installed
+12s launched
+31s watched 15s
+31s input tool ready
+43s steps done
+61s recording turned into GIF and contact sheet
+63s logs read, done
