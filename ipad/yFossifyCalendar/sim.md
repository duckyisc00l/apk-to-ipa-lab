SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.yfossifycalendar (yFossifyCalendar)
simulator: iPad Pro 11-inch 1EEB425B-5A57-400D-A945-61577C0AC32F
Mach-O 64-bit executable arm64
com.duckyisc00l.yfossifycalendar: 28702
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 556x806 points (steps may give X and Y in points or as 50%)
shot main
ui main: Calendar | Search | Change view | Settings | About | No items found. | Type in at least 2 characters to start the search. | Event | Task | Go to previous month | December | Go to next month | 29 November | 30 November | 1 December | 2 December | 3 December | 4 December | 5 December | 6 December | 7 December | 8 December | 9 December | 10 December | 11 December | 12 December | 13 December | 14 December | 15 December | 16 December | 17 December | 18 December | 19 December | 20 December | 21 December | 22 December | 23 December | 24 December | 25 December | 26 December | 27 December | 28 December | 29 December | 30 December | 31 December | 1 January | 2 January | 3 January | 4 January | 5 January | 6 January | 7 January | 8 January | 9 January | New Event | The app hit an error (uncaught on DefaultDispatcher-worker-1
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
sim-console.log:26: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:27: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:28: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:29: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:37: droid-crash: uncaught on DefaultDispatcher-worker-1: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:45: droid-crash: uncaught on DefaultDispatcher-worker-1 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:52: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:84: objc[28702]: Class UIAccessibilityLoaderWebShared is implemented in both /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.vzlRps/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x11634c310) and /private/var/run/com.apple.security.crypte
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x12 similar]
sim-applog.log:4: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:7: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x3 similar]
sim-applog.log:8: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:12: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x5 similar]
sim-applog.log:13: [com.apple.runningboard:process] <compose failure [shared UUID]>
sim-applog.log:22: [com.apple.FrontBoard:SceneExtension] <compose failure [shared UUID]>   [x44 similar]
sim-applog.log:23: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x11 similar]
sim-applog.log:25: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:30: [com.apple.FrontBoard:Common] <compose failure [shared UUID]>   [x10 similar]
sim-applog.log:37: [com.apple.runningboard:general] <compose failure [shared UUID]>
sim-applog.log:70: [com.apple.dt.xctest:Default] <compose failure [shared UUID]>   [x4 similar]
... and 52 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 2 s, process start to main() 5.2 s (loading the program; ps gives whole seconds)
perf: probe on
perf: slow draw 106 ms in android.widget.FrameLayout#ffffffff 0x0
perf: stall 127 ms = app code (taps, posts) 13 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 106 ms (1 views), other 7 ms
perf: image AppCompatImageView#7f09052b -> ic_search_vector.png
perf: image AppCompatImageView#7f090243 -> ic_task_vector.png
perf: image MyFloatingActionButton#7f0900a5 -> ic_plus_vector.png
perf: image image -> ic_today_vector.png
perf: image image -> ic_change_view_vector.png
perf: image image -> ic_repeat_outline_vector.png
perf: image image -> ic_settings_cog_vector.png
perf: image image -> ic_change_view_vector.png
perf: image image -> ic_repeat_outline_vector.png
perf: image image -> ic_settings_cog_vector.png
perf: image image -> ic_info_vector.png
perf: image image -> ic_settings_cog_vector.png
perf: image image -> ic_info_vector.png
perf: image image -> ic_google_play_vector.png
perf: image m3#ffffffff -> ic_three_dots_vector.png
perf: first text measure on the main thread 0 ms
perf: image AppCompatImageView#7f090526 -> ic_chevron_left_vector.png
perf: image AppCompatImageView#7f090528 -> ic_chevron_right_vector.png
perf: image AppCompatImageView#7f090526 -> ic_chevron_left_vector.png
perf: image AppCompatImageView#7f090528 -> ic_chevron_right_vector.png
perf: image AppCompatImageView#7f090526 -> ic_chevron_left_vector.png
perf: image AppCompatImageView#7f090528 -> ic_chevron_right_vector.png
perf: warmed the main font in 241 ms (background, from main())
perf: slow draw 119 ms in org.fossify.commons.views.MyFloatingActionButton#7f0900a5 112x112
perf: flat views 22, turned real: children 3, touches 10, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 8916 ms after launch, 1616 ms after main()
perf: startup (ms after main): app delegate 44, didFinishLaunching 292, native libraries 301, droid start 505, Application made 506, providers 602, Application.onCreate 619, window 631, SplashActivity.onCreate 806, MainActivity resumed 1175, MainActivity.onCreate 1175, first frame 1616
perf: stall 696 ms = app code (taps, posts) 326 ms (inflating 98 ms, 158 layouts), frame pass 0 ms (measure+layout 53 ms), drawing 164 ms (177 views), other 205 ms
perf:   by view class (own ms x calls): wg 18 ms (measure 0.4 x2, layout 0.0 x1, create 17.8 x1, attach 0.3 x1); MySearchMenu 15 ms (measure 0.0 x2, layout 0.0 x1, create 14.6 x1, attach 1.1 x1); MyViewPager 7 ms (measure 7.7 x2, layout 0.1 x1); MaterialToolbar 6 ms (measure 0.0 x2, layout 0.0 x1, create 5.2 x1, attach 0.8 x1); ConstraintLayout 5 ms (measure 0.1 x2, layout 0.1 x1, create 5.5 x1, attach 0.0 x1); AppCompatImageView 5 ms (measure 0.0 x14, layout 0.0 x7, create 3.0 x8, attach 2.7 x8); MyFloatingActionButton 5 ms (measure 0.0 x2, layout 0.0 x1, create 4.9 x1, attach 0.7 x1); MyRecyclerView 3 ms (measure 0.0 x2, layout 0.6 x1, create 2.8 x2, attach 0.4 x2)
perf: 10 frames, main thread stalls 4 over 16.7 ms, 2 over 50 ms, longest 696.4 ms, runtime work 357 us avg, 2575 us max | so far 1 s drawing, 4 stalls, 2 over 50 ms, longest 696.4 ms, work max 2575 us
perf: stall 111 ms = app code (taps, posts) 107 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 3 ms
perf: flat views 25, turned real: children 3, touches 10, fade or turn 1, moving 0, overlap 0, used directly 0
perf: stall 204 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 204 ms
perf: stall 173 ms = app code (taps, posts) 85 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 87 ms
perf: 39 frames, main thread stalls 3 over 16.7 ms, 3 over 50 ms, longest 204.2 ms, runtime work 66 us avg, 199 us max | so far 2 s drawing, 7 stalls, 5 over 50 ms, longest 696.4 ms, work max 2575 us
perf: stall 193 ms = app code (taps, posts) 103 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 89 ms
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 138 ms = app code (taps, posts) 113 ms (inflating 22 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 25 ms
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 228 ms = app code (taps, posts) 120 ms (inflating 5 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 107 ms
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 139 ms = app code (taps, posts) 122 ms (inflating 2 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 16 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 199 ms = app code (taps, posts) 126 ms (inflating 7 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 8 ms (97 views), other 64 ms
perf: flat views 192, turned real: children 45, touches 10, fade or turn 7, moving 0, overlap 2, used directly 0
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 227 ms = app code (taps, posts) 136 ms (inflating 14 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 4 ms (97 views), other 85 ms
perf: 4 frames, main thread stalls 6 over 16.7 ms, 6 over 50 ms, longest 228.9 ms, runtime work 150 us avg, 440 us max | so far 3 s drawing, 13 stalls, 11 over 50 ms, longest 696.4 ms, work max 2575 us
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 141 ms = app code (taps, posts) 126 ms (inflating 13 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 4 ms (97 views), other 11 ms
perf: stall 121 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 121 ms
perf: warmed fallback fonts in 779 ms (background), each ms: 164 145 12 10 6 24 0 0 1 6 3 0 3 0 3 0 1 0
perf: text input warmed in 16 ms
perf: stall 97 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 97 ms
perf: warmed 91 view classes in 28 ms (background)
perf: startup at 15 s (ms after main): app delegate 44, didFinishLaunching 292, native libraries 301, droid start 505, Application made 506, providers 602, Application.onCreate 619, window 631, SplashActivity.onCreate 806, MainActivity resumed 1175, MainActivity.onCreate 1175, text input warmed 5833
## last lines of the app's output
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at q80.run(Unknown Source)
2026-12-29 12:49:48.841 yFossifyCalendar[28702:338369] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:49:48.841 yFossifyCalendar[28702:338369] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:197)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:1548)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:207)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:49:48.841 yFossifyCalendar[28702:338369] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 12:49:48.843 yFossifyCalendar[28702:338369] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:10908)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:277)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:49:48.843 yFossifyCalendar[28702:338369] droid-thread: pool-1-thread-1 WAITING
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
## app's system log (last lines, full in sim-applog.log)
2026-12-29 12:49:48.841 Df yFossifyCalendar[28702:529c1] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 12:49:48.843 Df yFossifyCalendar[28702:529c1] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:10908)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:277)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:49:48.843 Df yFossifyCalendar[28702:529c1] droid-thread: pool-1-thread-1 WAITING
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
2026-12-29 12:49:54.413 Df yFossifyCalendar[28702:52940] [com.apple.Accessibility:AXCommon] Loading PDFKit
## where the time went
+0s start
+22s signed
+38s booted, home screen up
+41s installed
+53s launched
+85s watched 15s
+85s input tool ready
+107s steps done
+146s recording turned into GIF and contact sheet
+152s logs read, done
