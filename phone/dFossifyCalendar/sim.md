SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dfossifycalendar (dFossifyCalendar)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.dfossifycalendar: 20201
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot main
ui main: Calendar | Search | Change view | Settings | No items found. | Type in at least 2 characters to start the search. | Event | Task | Go to previous month | November | Go to next month | 1 November | 2 November | 3 November | 4 November | 5 November | 6 November | 7 November | 8 November | 9 November | 10 November | 11 November | 12 November | 13 November | 14 November | 15 November | 16 November | 17 November | 18 November | 19 November | 20 November | 21 November | 22 November | 23 November | 24 November | 25 November | 26 November | 27 November | 28 November | 29 November | 30 November | 1 December | 2 December | 3 December | 4 December | 5 December | 6 December | 7 December | 8 December | 9 December | 10 December | 11 December | 12 December | December | 13 December | 14 December | 15 December | 16 December | 17 December | 18 December | 19 December | 20 December | 21 December | 22 December | 23 December | 24 December | 25 December | 26 December | 27 December | 28 December | 29 December | 30 December | 31 December | 1 January | 2 January | 3 January | 4 January | 5 January | 6 January | 7 January | 8 January | 9 January | January 2027 | 10 January | 11 January | 12 January | 13 January | 14 January | 15 January | 16 January | 17 January | 18 January | 19 January | 20 January | 21 January | 22 January | 23 January | 24 January | 25 January | 26 January | 27 January | 28 January | 29 January | 30 January | 31 January | 1 February | 2 February | 3 February | 4 February | 5 Februa
after the steps: still running
fps: no motion seen (2 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:10: lx-jni: field mNativePath J: not found
sim-console.log:12: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:13: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:25: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:26: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:34: droid-crash: uncaught on DefaultDispatcher-worker-1: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:42: droid-crash: uncaught on DefaultDispatcher-worker-1 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:43: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:44: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:53: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:76: objc[20201]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x114d70310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:11: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:87: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:101: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:176: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:177: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 2.6 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: stall 127 ms = app code (taps, posts) 27 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 132 ms (2 views), other 0 ms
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
perf: warmed the main font in 134 ms (background, from main())
perf: flat views 20, turned real: children 3, touches 10, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 8239 ms after launch, 4622 ms after main()
perf: startup (ms after main): app delegate 3019, didFinishLaunching 3291, native libraries 3308, droid start 3574, Application made 3575, providers 3655, Application.onCreate 3667, window 3704, SplashActivity.onCreate 4121, MainActivity resumed 4374, MainActivity.onCreate 4374, first frame 4622
perf: stall 398 ms = app code (taps, posts) 201 ms (inflating 90 ms, 147 layouts), frame pass 2 ms (measure+layout 48 ms), drawing 125 ms (176 views), other 69 ms
perf:   by view class (own ms x calls): MySearchMenu 10 ms (measure 0.0 x2, layout 0.0 x1, create 10.3 x1, attach 0.3 x1); AppCompatImageView 5 ms (measure 0.0 x17, layout 0.0 x10, create 2.7 x8, attach 3.1 x8); ConstraintLayout 5 ms (measure 0.2 x3, layout 0.0 x2, create 5.3 x1, attach 0.0 x1); MyViewPager 5 ms (measure 5.5 x3, layout 0.0 x2); MaterialToolbar 3 ms (measure 0.0 x2, layout 0.0 x1, create 3.7 x1, attach 0.2 x1); MonthViewWrapper 3 ms (measure 0.0 x9, layout 2.0 x6, create 1.8 x3, attach 0.0 x3); MyFloatingActionButton 3 ms (measure 0.0 x2, layout 0.0 x1, create 2.7 x1, attach 0.7 x1); wg 3 ms (measure 0.2 x2, layout 0.0 x1, create 2.9 x1, attach 0.4 x1)
perf: stall 58 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 58 ms
perf: 4 frames, main thread stalls 7 over 16.7 ms, 3 over 50 ms, longest 398.8 ms, runtime work 1419 us avg, 2948 us max | so far 1 s drawing, 7 stalls, 3 over 50 ms, longest 398.8 ms, work max 2948 us
perf: flat views 23, turned real: children 3, touches 10, fade or turn 1, moving 0, overlap 0, used directly 0
perf: stall 107 ms = app code (taps, posts) 100 ms (inflating 2 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 6 ms
perf: stall 56 ms = app code (taps, posts) 52 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 3 ms
perf: stall 110 ms = app code (taps, posts) 106 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 3 ms
perf: warmed 91 view classes in 11 ms (background)
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 159 ms = app code (taps, posts) 154 ms (inflating 44 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 4 ms
perf:   by view class (own ms x calls): ListView 39 ms (create 0.5 x1, attach 39.2 x1); ImageView 4 ms (measure 0.0 x4, layout 0.0 x4, create 1.5 x6, attach 2.9 x6); TextClock 2 ms (measure 0.9 x12, layout 0.0 x6, create 1.4 x7, attach 0.4 x7)
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 98 ms = app code (taps, posts) 88 ms (inflating 2 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 8 ms
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 156 ms = app code (taps, posts) 152 ms (inflating 7 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 4 ms
perf: 5 frames, main thread stalls 6 over 16.7 ms, 6 over 50 ms, longest 159.3 ms, runtime work 60 us avg, 121 us max | so far 2 s drawing, 13 stalls, 9 over 50 ms, longest 398.8 ms, work max 2948 us
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 74 ms = app code (taps, posts) 70 ms (inflating 9 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (97 views), other 1 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 82 ms = app code (taps, posts) 79 ms (inflating 7 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 3 ms (97 views), other 0 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: flat views 482, turned real: children 129, touches 10, fade or turn 9, moving 0, overlap 6, used directly 0
perf: stall 129 ms = app code (taps, posts) 123 ms (inflating 31 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (97 views), other 3 ms
perf:   by view class (own ms x calls): TextView 21 ms (measure 1.3 x511, layout 0.0 x152, create 4.3 x173, attach 16.1 x173); LinearLayout 18 ms (measure 0.2 x294, layout 3.8 x150, create 1.0 x150, attach 13.4 x150); ImageView 16 ms (measure 0.0 x18, layout 0.0 x17, create 5.8 x147, attach 10.3 x147); ListView 2 ms (create 0.0 x2, attach 2.1 x2); RelativeLayout 1 ms (measure 0.6 x259, layout 0.6 x133, create 0.1 x4, attach 0.4 x4)
perf: 1 frames, main thread stalls 3 over 16.7 ms, 3 over 50 ms, longest 129.3 ms, runtime work 37 us avg, 37 us max | so far 3 s drawing, 16 stalls, 12 over 50 ms, longest 398.8 ms, work max 2948 us
perf: warmed fallback fonts in 746 ms (background), each ms: 134 77 20 10 3 21 0 13 20 9 2 18 3 0 0 3 0 0
perf: text input warmed in 48 ms
perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
perf: startup at 15 s (ms after main): app delegate 3019, didFinishLaunching 3291, native libraries 3308, droid start 3574, Application made 3575, providers 3655, Application.onCreate 3667, window 3704, SplashActivity.onCreate 4121, MainActivity resumed 4374, MainActivity.onCreate 4374, text input warmed 8762
perf: stall 58 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 58 ms
## last lines of the app's output
    at java.lang.Thread.getStackTrace(Thread.java:574)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:23:28.313 dFossifyCalendar[20201:63231] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 08:23:28.313 dFossifyCalendar[20201:63231] droid-thread: arch_disk_io_0 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:117)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:0)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:23:28.315 dFossifyCalendar[20201:63231] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:23:28.316 dFossifyCalendar[20201:63231] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:85)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:23:28.317 dFossifyCalendar[20201:63231] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:213)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:23:35.154 dFossifyCalendar[20201:62037] perf: stall 58 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 58 ms
## app's system log (last lines, full in sim-applog.log)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:23:28.315 Df dFossifyCalendar[20201:f6ff] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:23:28.316 Df dFossifyCalendar[20201:f6ff] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:85)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:23:28.316 Df dFossifyCalendar[20201:f6ff] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:213)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:23:35.154 Df dFossifyCalendar[20201:f255] perf: stall 58 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 58 ms
## where the time went
+0s start
+7s signed
+15s booted, home screen up
+19s installed
+22s launched
+43s watched 15s
+43s input tool ready
+55s steps done
+72s recording turned into GIF and contact sheet
+80s logs read, done
