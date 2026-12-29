SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.yfossifycalendar (yFossifyCalendar)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
app launched with: -AppleLanguages (he) -AppleLocale he_IL
com.duckyisc00l.yfossifycalendar: 67486
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot main
ui main: Calendar | חיפוש | שינוי תצוגה | הגדרות | לא נמצאו פריטים. | הקלד לפחות 2 תווים כדי להתחיל את החיפוש. | אירוע | משימה | עבור לחודש הקודם | דצמבר | עבור לחודש הבא | 5 דצמבר | 4 דצמבר | 3 דצמבר | 2 דצמבר | 1 דצמבר | 30 נובמבר | 29 נובמבר | 12 דצמבר | 11 דצמבר | 10 דצמבר | 9 דצמבר | 8 דצמבר | 7 דצמבר | 6 דצמבר | 19 דצמבר | 18 דצמבר | 17 דצמבר | 16 דצמבר | 15 דצמבר | 14 דצמבר | 13 דצמבר | 26 דצמבר | 25 דצמבר | 24 דצמבר | 23 דצמבר | 22 דצמבר | 21 דצמבר | 20 דצמבר | 2 ינואר | 1 ינואר | 31 דצמבר | 30 דצמבר | 29 דצמבר | 28 דצמבר | 27 דצמבר | 9 ינואר | 8 ינואר | 7 ינואר | 6 ינואר | 5 ינואר | 4 ינואר | 3 ינואר | אירוע חדש | The app hit an error (uncaught on DefaultDispatcher-worker-1
after the steps: still running
fps: no motion seen (6 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:7: lx-jni: field mNativePath J: not found
sim-console.log:9: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:10: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:28: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:29: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:30: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:38: droid-crash: uncaught on DefaultDispatcher-worker-1: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:46: droid-crash: uncaught on DefaultDispatcher-worker-1 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:47: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:55: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:78: objc[67486]: Class UIAccessibilityLoaderWebShared is implemented in both /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.vzlRps/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x113ffc310) and /private/var/run/com.apple.security.crypte
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x10 similar]
sim-applog.log:4: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:7: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x3 similar]
sim-applog.log:9: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:12: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x5 similar]
sim-applog.log:13: [com.apple.runningboard:process] <compose failure [shared UUID]>
sim-applog.log:18: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:21: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:25: [com.apple.FrontBoard:Common] <compose failure [shared UUID]>   [x10 similar]
sim-applog.log:26: [com.apple.FrontBoard:SceneExtension] <compose failure [shared UUID]>   [x43 similar]
sim-applog.log:31: [com.apple.runningboard:general] <compose failure [shared UUID]>
sim-applog.log:70: [com.apple.dt.xctest:Default] <compose failure [shared UUID]>   [x4 similar]
... and 31 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 5.5 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: stall 72 ms = app code (taps, posts) 15 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 60 ms (2 views), other 0 ms
perf: image AppCompatImageView#7f09052b -> ic_search_vector.png
perf: image AppCompatImageView#7f090243 -> ic_task_vector.png
perf: image MyFloatingActionButton#7f0900a5 -> ic_plus_vector.png
perf: image image -> ic_today_vector.png
perf: image image -> ic_change_view_vector.png
perf: image image -> ic_change_view_vector.png
perf: image image -> ic_repeat_outline_vector.png
perf: image image -> ic_settings_cog_vector.png
perf: image m3#ffffffff -> ic_three_dots_vector.png
perf: warmed the main font in 94 ms (background, from main())
perf: image AppCompatImageView#7f090526 -> ic_chevron_left_vector.png
perf: image AppCompatImageView#7f090528 -> ic_chevron_right_vector.png
perf: image AppCompatImageView#7f090526 -> ic_chevron_left_vector.png
perf: image AppCompatImageView#7f090528 -> ic_chevron_right_vector.png
perf: image AppCompatImageView#7f090526 -> ic_chevron_left_vector.png
perf: image AppCompatImageView#7f090528 -> ic_chevron_right_vector.png
perf: flat views 20, turned real: children 3, touches 10, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 7192 ms after launch, 1380 ms after main()
perf: startup (ms after main): app delegate 65, didFinishLaunching 349, native libraries 363, droid start 598, Application made 601, providers 688, Application.onCreate 710, window 763, SplashActivity.onCreate 941, MainActivity resumed 1158, MainActivity.onCreate 1158, first frame 1380
perf: stall 379 ms = app code (taps, posts) 227 ms (inflating 95 ms, 147 layouts), frame pass 0 ms (measure+layout 68 ms), drawing 111 ms (176 views), other 40 ms
perf:   by view class (own ms x calls): wg 27 ms (measure 10.2 x2, layout 0.0 x1, create 16.8 x1, attach 0.2 x1); MySearchMenu 15 ms (measure 0.0 x2, layout 0.0 x1, create 14.5 x1, attach 0.4 x1); ConstraintLayout 6 ms (measure 0.2 x2, layout 0.0 x1, create 5.7 x1, attach 0.0 x1); MyViewPager 5 ms (measure 5.8 x2, layout 0.0 x1); MaterialToolbar 4 ms (measure 0.0 x2, layout 0.0 x1, create 4.3 x1, attach 0.2 x1); MyRecyclerView 4 ms (measure 0.0 x2, layout 0.2 x1, create 3.6 x2, attach 0.4 x2); AppCompatImageView 3 ms (measure 0.0 x14, layout 0.0 x7, create 1.8 x8, attach 1.6 x8); MyFloatingActionButton 3 ms (measure 0.1 x2, layout 0.0 x1, create 2.7 x1, attach 0.4 x1)
perf: 4 frames, main thread stalls 4 over 16.7 ms, 2 over 50 ms, longest 379.8 ms, runtime work 1289 us avg, 3685 us max | so far 1 s drawing, 4 stalls, 2 over 50 ms, longest 379.8 ms, work max 3685 us
perf: flat views 23, turned real: children 3, touches 10, fade or turn 1, moving 0, overlap 0, used directly 0
perf: stall 119 ms = app code (taps, posts) 114 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 4 ms
perf: stall 88 ms = app code (taps, posts) 84 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 4 ms
perf: warmed 91 view classes in 70 ms (background)
perf: stall 134 ms = app code (taps, posts) 133 ms (inflating 12 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 1 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 92 ms = app code (taps, posts) 89 ms (inflating 11 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 6 ms (98 views), other 0 ms
perf: 3 frames, main thread stalls 5 over 16.7 ms, 4 over 50 ms, longest 134.7 ms, runtime work 55 us avg, 64 us max | so far 2 s drawing, 9 stalls, 6 over 50 ms, longest 379.8 ms, work max 3685 us
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 116 ms = app code (taps, posts) 111 ms (inflating 13 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (98 views), other 1 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 136 ms = app code (taps, posts) 132 ms (inflating 8 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (98 views), other 1 ms
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 95 ms = app code (taps, posts) 91 ms (inflating 30 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 4 ms
perf:   by view class (own ms x calls): ListView 29 ms (create 0.0 x1, attach 28.9 x1); ImageView 13 ms (measure 0.0 x19, layout 0.0 x19, create 4.5 x147, attach 8.8 x147); TextView 13 ms (measure 2.7 x551, layout 0.0 x151, create 5.0 x172, attach 5.3 x172); TextClock 13 ms (measure 0.4 x12, layout 0.0 x6, create 0.5 x7, attach 12.0 x7); LinearLayout 11 ms (measure 0.1 x298, layout 3.2 x154, create 2.1 x153, attach 5.5 x153); MonthViewWrapper 2 ms (measure 0.0 x3, layout 2.8 x3); RelativeLayout 1 ms (measure 0.5 x263, layout 0.4 x137, create 0.0 x2, attach 0.1 x2)
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 75 ms = app code (taps, posts) 73 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 1 ms
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: flat views 482, turned real: children 129, touches 10, fade or turn 9, moving 0, overlap 9, used directly 0
perf: stall 117 ms = app code (taps, posts) 116 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 1 ms
perf: 3 frames, main thread stalls 6 over 16.7 ms, 5 over 50 ms, longest 136.0 ms, runtime work 52 us avg, 68 us max | so far 3 s drawing, 15 stalls, 11 over 50 ms, longest 379.8 ms, work max 3685 us
perf: warmed fallback fonts in 664 ms (background), each ms: 101 77 17 11 0 10 2 4 1 9 0 1 4 1 1 0 10 0
perf: text input warmed in 77 ms
perf: stall 82 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 82 ms
perf: startup at 15 s (ms after main): app delegate 65, didFinishLaunching 349, native libraries 363, droid start 598, Application made 601, providers 688, Application.onCreate 710, window 763, SplashActivity.onCreate 941, MainActivity resumed 1158, MainActivity.onCreate 1158, text input warmed 5930
## last lines of the app's output
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 12:20:50.197 yFossifyCalendar[67486:184119] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:10908)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:277)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:20:50.198 yFossifyCalendar[67486:184119] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:20:50.198 yFossifyCalendar[67486:184119] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:20:50.198 yFossifyCalendar[67486:184119] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:197)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:20:50.198 yFossifyCalendar[67486:184119] droid-thread: arch_disk_io_0 WAITING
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
## app's system log (last lines, full in sim-applog.log)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:20:49.881 Df yFossifyCalendar[67486:2cf37] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:20:49.881 Df yFossifyCalendar[67486:2cf37] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:197)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:20:49.881 Df yFossifyCalendar[67486:2cf37] droid-thread: arch_disk_io_0 WAITING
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
## where the time went
+0s start
+2s signed
+5s booted, home screen up
+7s installed
+9s launched
+29s watched 15s
+29s input tool ready
+40s steps done
+58s recording turned into GIF and contact sheet
+61s logs read, done
