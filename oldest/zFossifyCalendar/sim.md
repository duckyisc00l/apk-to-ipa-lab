SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.zfossifycalendar (zFossifyCalendar)
simulator: iPhone SE FAEF6A23-0D55-4EAC-ACE3-5FE0CA27273A
Mach-O 64-bit executable arm64
com.duckyisc00l.zfossifycalendar: 27698
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: Calendar | Search | Change view | Settings | No items found. | Type in at least 2 characters to start the search. | Event | Task | Go to previous month | December | Go to next month | 29 November | 30 November | 1 December | 2 December | 3 December | 4 December | 5 December | 6 December | 7 December | 8 December | 9 December | 10 December | 11 December | 12 December | 13 December | 14 December | 15 December | 16 December | 17 December | 18 December | 19 December | 20 December | 21 December | 22 December | 23 December | 24 December | 25 December | 26 December | 27 December | 28 December | 29 December | 30 December | 31 December | 1 January | 2 January | 3 January | 4 January | 5 January | 6 January | 7 January | 8 January | 9 January | New Event | The app hit an error (uncaught on DefaultDispatcher-worker-1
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
sim-console.log:26: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:27: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:28: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:36: droid-crash: uncaught on DefaultDispatcher-worker-1: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:44: droid-crash: uncaught on DefaultDispatcher-worker-1 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:46: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:54: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-applog.log:21: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 72720 [021C0BF8-EDD4-395A-B281-2CC7A26F742F]: 0x7d
sim-applog.log:153: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:161: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:162: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:226: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 2.4 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: stall 58 ms = app code (taps, posts) 17 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 109 ms (2 views), other 0 ms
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
perf: warmed the main font in 163 ms (background, from main())
perf: slow draw 114 ms in org.fossify.commons.views.MyFloatingActionButton#7f0900a5 112x112
perf: flat views 20, turned real: children 3, touches 10, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 4526 ms after launch, 1628 ms after main()
perf: startup (ms after main): app delegate 101, didFinishLaunching 446, native libraries 455, droid start 714, Application made 716, providers 797, Application.onCreate 808, window 821, SplashActivity.onCreate 1054, MainActivity resumed 1331, MainActivity.onCreate 1331, first frame 1628
perf: stall 534 ms = app code (taps, posts) 318 ms (inflating 143 ms, 147 layouts), frame pass 0 ms (measure+layout 79 ms), drawing 191 ms (176 views), other 24 ms
perf:   by view class (own ms x calls): ConstraintLayout 31 ms (measure 0.2 x2, layout 0.0 x1, create 31.5 x1, attach 0.0 x1); MySearchMenu 11 ms (measure 0.0 x2, layout 0.0 x1, create 9.7 x1, attach 1.2 x1); MyViewPager 10 ms (measure 10.3 x2, layout 0.0 x1); AppCompatImageView 6 ms (measure 0.0 x14, layout 0.0 x7, create 3.6 x8, attach 3.2 x8); MaterialToolbar 6 ms (measure 0.0 x2, layout 0.0 x1, create 5.8 x1, attach 0.5 x1); MyFloatingActionButton 5 ms (measure 0.0 x2, layout 0.0 x1, create 4.7 x1, attach 0.7 x1); wg 5 ms (measure 0.2 x2, layout 0.0 x1, create 5.0 x1, attach 0.2 x1); SmartSwipeRefreshLayout 5 ms (measure 0.0 x2, layout 0.0 x1, create 4.5 x1, attach 0.5 x1)
perf: stall 466 ms = app code (taps, posts) 4 ms (inflating 0 ms, 0 layouts), frame pass 4 ms (measure+layout 4 ms), drawing 6 ms (136 views), other 450 ms
perf: 3 frames, main thread stalls 3 over 16.7 ms, 3 over 50 ms, longest 534.5 ms, runtime work 2381 us avg, 4668 us max | so far 1 s drawing, 3 stalls, 3 over 50 ms, longest 534.5 ms, work max 4668 us
perf: stall 64 ms = app code (taps, posts) 2 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 62 ms
perf: stall 72 ms = app code (taps, posts) 66 ms (inflating 3 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 5 ms
perf: flat views 23, turned real: children 3, touches 10, fade or turn 1, moving 0, overlap 0, used directly 0
perf: stall 51 ms = app code (taps, posts) 45 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 5 ms
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: warmed 91 view classes in 79 ms (background)
perf: stall 128 ms = app code (taps, posts) 125 ms (inflating 74 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 2 ms
perf:   by view class (own ms x calls): ListView 70 ms (create 23.5 x1, attach 47.4 x1); ImageView 4 ms (measure 0.0 x4, layout 0.0 x4, create 1.2 x6, attach 3.5 x6); MonthViewWrapper 2 ms (measure 0.1 x3, layout 2.8 x3); TextClock 1 ms (measure 0.5 x12, layout 0.0 x6, create 0.6 x7, attach 0.4 x7)
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 52 ms = app code (taps, posts) 49 ms (inflating 10 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (97 views), other 0 ms
perf: 7 frames, main thread stalls 11 over 16.7 ms, 5 over 50 ms, longest 128.4 ms, runtime work 83 us avg, 270 us max | so far 2 s drawing, 14 stalls, 8 over 50 ms, longest 534.5 ms, work max 4668 us
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 57 ms = app code (taps, posts) 55 ms (inflating 9 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (97 views), other 0 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 62 ms = app code (taps, posts) 60 ms (inflating 12 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (97 views), other 0 ms
perf: warmed fallback fonts in 676 ms (background), each ms: 135 70 19 5 7 11 0 10 10 6 1 1 1 1 1 0 2 0
perf: text input warmed in 36 ms
perf: startup at 15 s (ms after main): app delegate 101, didFinishLaunching 446, native libraries 455, droid start 714, Application made 716, providers 797, Application.onCreate 808, window 821, SplashActivity.onCreate 1054, MainActivity resumed 1331, MainActivity.onCreate 1331, text input warmed 5869
perf: stall 67 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 67 ms
## last lines of the app's output
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:1680)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:22:38.198 zFossifyCalendar[27698:77855] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:22:38.198 zFossifyCalendar[27698:77855] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:0)
    at q80.run(Unknown Source)
2026-12-29 13:22:38.198 zFossifyCalendar[27698:77855] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:22:38.199 zFossifyCalendar[27698:77855] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:9)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:85)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:22:38.199 zFossifyCalendar[27698:77855] droid-thread: arch_disk_io_0 WAITING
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
2026-12-29 13:22:48.226 zFossifyCalendar[27698:77779] ax: check ok, 0 views hold painted text, 0 elements
## app's system log (last lines, full in sim-applog.log)
2026-12-29 13:22:37.892 Df zFossifyCalendar[27698:1301f] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:22:37.892 Df zFossifyCalendar[27698:1301f] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:9)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:85)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:22:37.892 Df zFossifyCalendar[27698:1301f] droid-thread: arch_disk_io_0 WAITING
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
2026-12-29 13:22:47.914 Df zFossifyCalendar[27698:12fd3] ax: check ok, 0 views hold painted text, 0 elements
## where the time went
+0s start
+6s signed
+14s booted, home screen up
+16s installed
+19s launched
+39s watched 15s
+39s input tool ready
+51s steps done
+76s recording turned into GIF and contact sheet
+81s logs read, done
