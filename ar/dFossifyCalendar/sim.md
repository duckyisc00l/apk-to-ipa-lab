SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dfossifycalendar (dFossifyCalendar)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
app launched with: -AppleLanguages (ar) -AppleLocale ar_SA
com.duckyisc00l.dfossifycalendar: 89290
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot main
ui main: Calendar | Search | Change view | Settings | No items found. | Type in at least 2 characters to start the search. | Event | Task | Go to previous month | November | Go to next month | 31 October | 1 November | 2 November | 3 November | 4 November | 5 November | 6 November | 7 November | 8 November | 9 November | 10 November | 11 November | 12 November | 13 November | 14 November | 15 November | 16 November | 17 November | 18 November | 19 November | 20 November | 21 November | 22 November | 23 November | 24 November | 25 November | 26 November | 27 November | 28 November | 29 November | 30 November | 1 December | 2 December | 3 December | 4 December | 5 December | 6 December | 7 December | 8 December | 9 December | 10 December | 11 December | December | 12 December | 13 December | 14 December | 15 December | 16 December | 17 December | 18 December | 19 December | 20 December | 21 December | 22 December | 23 December | 24 December | 25 December | 26 December | 27 December | 28 December | 29 December | 30 December | 31 December | 1 January | 2 January | 3 January | 4 January | 5 January | 6 January | 7 January | 8 January | January 2027 | 9 January | 10 January | 11 January | 12 January | 13 January | 14 January | 15 January | 16 January | 17 January | 18 January | 19 January | 20 January | 21 January | 22 January | 23 January | 24 January | 25 January | 26 January | 27 January | 28 January | 29 January | 30 January | 31 January | 1 February | 2 February | 3 February | 4 Februa
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:5: lx-jni: field mNativePath J: not found
sim-console.log:7: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:8: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:25: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:26: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:27: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:35: droid-crash: uncaught on DefaultDispatcher-worker-2: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:43: droid-crash: uncaught on DefaultDispatcher-worker-2 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:45: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:56: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:75: objc[89290]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x1131b0310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:80: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:96: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:157: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:158: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 2.3 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 97 ms (background, from main())
perf: first frame 3372 ms after launch, 1020 ms after main()
perf: startup (ms after main): app delegate 83, didFinishLaunching 297, native libraries 308, droid start 546, Application made 547, providers 617, Application.onCreate 630, window 668, SplashActivity.onCreate 975, first frame 1020
perf: stall 56 ms = app code (taps, posts) 39 ms (inflating 0 ms, 0 layouts), frame pass 27 ms (measure+layout 27 ms), drawing 52 ms (1 views), other 0 ms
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
perf: stall 355 ms = app code (taps, posts) 222 ms (inflating 98 ms, 147 layouts), frame pass 0 ms (measure+layout 67 ms), drawing 101 ms (176 views), other 31 ms
perf:   by view class (own ms x calls): TextView 27 ms (measure 27.7 x2, layout 0.0 x1); MySearchMenu 11 ms (measure 0.0 x2, layout 0.0 x1, create 11.1 x1, attach 0.3 x1); MyViewPager 10 ms (measure 10.3 x2, layout 0.0 x1); AppCompatImageView 7 ms (measure 0.0 x14, layout 0.0 x7, create 3.1 x8, attach 4.0 x8); ConstraintLayout 6 ms (measure 0.4 x2, layout 0.0 x1, create 5.6 x1, attach 0.0 x1); MonthViewWrapper 3 ms (measure 0.0 x6, layout 0.0 x3, create 3.3 x3, attach 0.1 x3); MaterialToolbar 2 ms (measure 0.0 x2, layout 0.0 x1, create 2.6 x1, attach 0.2 x1); MyFloatingActionButton 2 ms (measure 0.0 x2, layout 0.0 x1, create 2.2 x1, attach 0.3 x1)
perf: 5 frames, main thread stalls 5 over 16.7 ms, 2 over 50 ms, longest 355.7 ms, runtime work 7968 us avg, 27981 us max | so far 1 s drawing, 5 stalls, 2 over 50 ms, longest 355.7 ms, work max 27981 us
perf: flat views 23, turned real: children 3, touches 10, fade or turn 1, moving 0, overlap 0, used directly 0
perf: stall 72 ms = app code (taps, posts) 67 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 4 ms
perf: warmed 91 view classes in 6 ms (background)
perf: stall 70 ms = app code (taps, posts) 67 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 2 ms
perf: stall 103 ms = app code (taps, posts) 97 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 5 ms
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 138 ms = app code (taps, posts) 133 ms (inflating 60 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 4 ms
perf:   by view class (own ms x calls): ListView 58 ms (create 0.4 x1, attach 57.9 x1); ImageView 2 ms (measure 0.0 x4, layout 0.0 x4, create 0.9 x6, attach 2.0 x6); MonthViewWrapper 2 ms (measure 0.1 x3, layout 2.3 x3); TextClock 1 ms (measure 0.4 x12, layout 0.0 x6, create 0.5 x7, attach 0.4 x7)
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 88 ms = app code (taps, posts) 84 ms (inflating 2 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 3 ms
perf: 4 frames, main thread stalls 6 over 16.7 ms, 5 over 50 ms, longest 138.7 ms, runtime work 54 us avg, 76 us max | so far 2 s drawing, 11 stalls, 7 over 50 ms, longest 355.7 ms, work max 27981 us
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 109 ms = app code (taps, posts) 103 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 5 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 92 ms = app code (taps, posts) 86 ms (inflating 14 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 3 ms (97 views), other 2 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 113 ms = app code (taps, posts) 104 ms (inflating 8 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 4 ms (97 views), other 3 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: flat views 482, turned real: children 129, touches 10, fade or turn 9, moving 0, overlap 6, used directly 0
perf: stall 166 ms = app code (taps, posts) 158 ms (inflating 16 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 4 ms (97 views), other 2 ms
perf: 2 frames, main thread stalls 4 over 16.7 ms, 4 over 50 ms, longest 166.0 ms, runtime work 105 us avg, 154 us max | so far 3 s drawing, 15 stalls, 11 over 50 ms, longest 355.7 ms, work max 27981 us
perf: warmed fallback fonts in 633 ms (background), each ms: 87 44 13 9 2 26 0 0 1 22 1 1 5 4 0 0 1 0
perf: text input warmed in 13 ms
perf: startup at 15 s (ms after main): app delegate 83, didFinishLaunching 297, native libraries 308, droid start 546, Application made 547, providers 617, Application.onCreate 630, window 668, SplashActivity.onCreate 975, MainActivity resumed 1172, MainActivity.onCreate 1173, text input warmed 5703
## last lines of the app's output
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:46:50.962 dFossifyCalendar[89290:238612] droid-thread: arch_disk_io_0 WAITING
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
2026-12-29 08:46:50.962 dFossifyCalendar[89290:238612] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:46:50.962 dFossifyCalendar[89290:238612] droid-thread: DefaultDispatcher-worker-1 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:117)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:0)
    at q80.run(Unknown Source)
2026-12-29 08:46:50.963 dFossifyCalendar[89290:238612] droid-thread: FinalizerWatchdogDaemon TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.sleepFor(Daemons.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForFinalization(Daemons.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:46:50.963 dFossifyCalendar[89290:238612] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
## app's system log (last lines, full in sim-applog.log)
2026-12-29 08:46:50.962 Df dFossifyCalendar[89290:3a414] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:46:50.962 Df dFossifyCalendar[89290:3a414] droid-thread: DefaultDispatcher-worker-1 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:117)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:0)
    at q80.run(Unknown Source)
2026-12-29 08:46:50.963 Df dFossifyCalendar[89290:3a414] droid-thread: FinalizerWatchdogDaemon TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.sleepFor(Daemons.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForFinalization(Daemons.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:46:50.963 Df dFossifyCalendar[89290:3a414] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
## where the time went
+0s start
+3s signed
+7s booted, home screen up
+9s installed
+11s launched
+29s watched 15s
+29s input tool ready
+39s steps done
+55s recording turned into GIF and contact sheet
+58s logs read, done
