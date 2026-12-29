SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.vfossifycalendar (vFossifyCalendar)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
app launched with: -AppleLanguages (ar) -AppleLocale ar_SA
com.duckyisc00l.vfossifycalendar: 47860
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: Calendar | بحث | تعديل العرض | الإعدادات | لا توجد عناصر. | أكتب ما لا يقل عن حرفين لبدء البحث. | حدث | مهمة | انتقل إلى الشهر الماضي | ديسمبر | انتقل إلى الشهر القادم | 4 ديسمبر | 3 ديسمبر | 2 ديسمبر | 1 ديسمبر | 30 نوفمبر | 29 نوفمبر | 28 نوفمبر | 11 ديسمبر | 10 ديسمبر | 9 ديسمبر | 8 ديسمبر | 7 ديسمبر | 6 ديسمبر | 5 ديسمبر | 18 ديسمبر | 17 ديسمبر | 16 ديسمبر | 15 ديسمبر | 14 ديسمبر | 13 ديسمبر | 12 ديسمبر | 25 ديسمبر | 24 ديسمبر | 23 ديسمبر | 22 ديسمبر | 21 ديسمبر | 20 ديسمبر | 19 ديسمبر | 1 يناير | 31 ديسمبر | 30 ديسمبر | 29 ديسمبر | 28 ديسمبر | 27 ديسمبر | 26 ديسمبر | 8 يناير | 7 يناير | 6 يناير | 5 يناير | 4 يناير | 3 يناير | 2 يناير | حدث جديد | The app hit an error (uncaught on DefaultDispatcher-worker-2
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
sim-console.log:35: droid-crash: uncaught on DefaultDispatcher-worker-2: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:43: droid-crash: uncaught on DefaultDispatcher-worker-2 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:46: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:47: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:56: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:83: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:97: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:177: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:178: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 2.0 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: stall 59 ms = app code (taps, posts) 19 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 75 ms (2 views), other 0 ms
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
perf: warmed the main font in 137 ms (background, from main())
perf: flat views 20, turned real: children 3, touches 10, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 3604 ms after launch, 1377 ms after main()
perf: startup (ms after main): app delegate 101, didFinishLaunching 303, native libraries 313, droid start 598, Application made 599, providers 674, Application.onCreate 691, window 712, SplashActivity.onCreate 975, MainActivity resumed 1168, MainActivity.onCreate 1168, first frame 1377
perf: stall 362 ms = app code (taps, posts) 239 ms (inflating 90 ms, 147 layouts), frame pass 16 ms (measure+layout 83 ms), drawing 100 ms (176 views), other 6 ms
perf:   by view class (own ms x calls): MonthViewWrapper 18 ms (measure 0.0 x9, layout 16.1 x6, create 2.0 x3, attach 0.0 x3); wg 14 ms (measure 11.0 x2, layout 0.0 x1, create 3.5 x1, attach 0.3 x1); ConstraintLayout 12 ms (measure 0.3 x3, layout 0.0 x2, create 12.3 x1, attach 0.0 x1); MySearchMenu 11 ms (measure 0.0 x2, layout 0.0 x1, create 10.8 x1, attach 0.5 x1); MyFloatingActionButton 7 ms (measure 0.0 x2, layout 0.0 x1, create 6.5 x1, attach 0.8 x1); MyViewPager 5 ms (measure 5.0 x3, layout 0.0 x2); MyRecyclerView 3 ms (measure 0.0 x2, layout 0.1 x1, create 3.5 x2, attach 0.2 x2); MaterialToolbar 3 ms (measure 0.0 x2, layout 0.1 x1, create 3.3 x1, attach 0.2 x1)
perf: 4 frames, main thread stalls 5 over 16.7 ms, 2 over 50 ms, longest 362.8 ms, runtime work 5869 us avg, 16957 us max | so far 1 s drawing, 5 stalls, 2 over 50 ms, longest 362.8 ms, work max 16957 us
perf: flat views 23, turned real: children 3, touches 10, fade or turn 1, moving 0, overlap 0, used directly 0
perf: warmed 91 view classes in 2 ms (background)
perf: stall 52 ms = app code (taps, posts) 45 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 5 ms
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 87 ms = app code (taps, posts) 80 ms (inflating 20 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 6 ms
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 67 ms = app code (taps, posts) 63 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 3 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 84 ms = app code (taps, posts) 80 ms (inflating 8 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 4 ms (98 views), other 0 ms
perf: 6 frames, main thread stalls 7 over 16.7 ms, 4 over 50 ms, longest 87.3 ms, runtime work 52 us avg, 99 us max | so far 2 s drawing, 12 stalls, 6 over 50 ms, longest 362.8 ms, work max 16957 us
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 77 ms = app code (taps, posts) 72 ms (inflating 18 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (98 views), other 2 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 133 ms = app code (taps, posts) 129 ms (inflating 40 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 5 ms (98 views), other 0 ms
perf:   by view class (own ms x calls): ImageView 23 ms (measure 0.0 x22, layout 0.0 x21, create 7.1 x153, attach 16.6 x153); TextView 21 ms (measure 5.9 x513, layout 0.0 x153, create 9.7 x174, attach 5.8 x174); ListView 20 ms (create 0.1 x3, attach 20.4 x3); LinearLayout 9 ms (measure 0.3 x298, layout 5.2 x154, create 1.1 x153, attach 2.7 x153); RelativeLayout 2 ms (measure 0.9 x264, layout 0.8 x138, create 0.0 x6, attach 0.2 x6); TextClock 1 ms (measure 0.8 x12, layout 0.0 x6, create 0.4 x9, attach 0.4 x9)
perf: warmed fallback fonts in 574 ms (background), each ms: 80 53 14 0 7 10 2 1 1 2 2 0 0 0 0 0 1 0
perf: text input warmed in 23 ms
perf: startup at 15 s (ms after main): app delegate 101, didFinishLaunching 303, native libraries 313, droid start 598, Application made 599, providers 674, Application.onCreate 691, window 712, SplashActivity.onCreate 975, MainActivity resumed 1168, MainActivity.onCreate 1168, text input warmed 5748
## last lines of the app's output
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:69)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:00:32.737 vFossifyCalendar[47860:129285] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:00:32.738 vFossifyCalendar[47860:129285] droid-thread: arch_disk_io_0 WAITING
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
2026-12-29 11:00:32.738 vFossifyCalendar[47860:129285] droid-thread: DefaultDispatcher-worker-1 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:66735)
    at sun.misc.Unsafe.park(Unsafe.java)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:0)
    at q80.run(Unknown Source)
2026-12-29 11:00:32.738 vFossifyCalendar[47860:129285] droid-thread: FinalizerWatchdogDaemon TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.sleepFor(Daemons.java:1)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForFinalization(Daemons.java:0)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:00:32.738 vFossifyCalendar[47860:129285] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
## app's system log (last lines, full in sim-applog.log)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:26096)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:00:32.638 Df vFossifyCalendar[47860:1f905] droid-thread: DefaultDispatcher-worker-1 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:66735)
    at sun.misc.Unsafe.park(Unsafe.java)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:0)
    at q80.run(Unknown Source)
2026-12-29 11:00:32.638 Df vFossifyCalendar[47860:1f905] droid-thread: FinalizerWatchdogDaemon TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.sleepFor(Daemons.java:1)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForFinalization(Daemons.java:0)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:00:32.638 Df vFossifyCalendar[47860:1f905] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
## where the time went
+0s start
+4s signed
+8s booted, home screen up
+10s installed
+12s launched
+30s watched 15s
+30s input tool ready
+40s steps done
+57s recording turned into GIF and contact sheet
+61s logs read, done
