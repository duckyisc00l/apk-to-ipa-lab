SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dfossifynotes (dFossifyNotes)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.dfossifynotes: 24168
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot main
ui main: Notes | Search | Create a new note | Insert text here | Vertical scroll bar, 1 page | 0%
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:10: lx-jni: field mNativePath J: not found
sim-console.log:12: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:13: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:21: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:24: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:29: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:54: objc[24168]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x113ef4310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:87: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:101: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:154: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:156: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:157: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:223: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
## smoothness (perf probe)
perf: before main(): launch command to process start 2 s, process start to main() 2.4 s (loading the program; ps gives whole seconds)
perf: probe on
perf: slow draw 115 ms in android.widget.FrameLayout#ffffffff 0x0
perf: image AppCompatImageView#7f09030d -> ic_chevron_left_vector.png
perf: image AppCompatImageView#7f09030b -> ic_chevron_right_vector.png
perf: image AppCompatImageView#7f090305 -> ic_cross_vector.png
perf: image image -> ic_save_vector.png
perf: image image -> ic_search_vector.png
perf: image image -> ic_folder_open_vector.png
perf: image image -> ic_plus_vector.png
perf: image image -> ic_plus_vector.png
perf: image image -> ic_search_vector.png
perf: image image -> ic_plus_vector.png
perf: image i#ffffffff -> ic_three_dots_vector.png
perf: flat views 14, turned real: children 2, touches 5, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 5443 ms after launch, 1446 ms after main()
perf: startup (ms after main): app delegate 360, didFinishLaunching 568, native libraries 577, droid start 791, Application made 792, providers 825, Application.onCreate 861, window 900, SplashActivity.onCreate 1359, MainActivity resumed 1425, MainActivity.onCreate 1425, first frame 1446
perf: stall 78 ms = app code (taps, posts) 58 ms (inflating 37 ms, 40 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 0 ms (0 views), other 19 ms
perf:   by view class (own ms x calls): MaterialToolbar 13 ms (measure 0.0 x2, layout 0.0 x1, create 13.4 x1, attach 0.2 x1); MyAppBarLayout 7 ms (measure 0.8 x2, layout 0.0 x1, create 6.3 x1, attach 0.3 x1); MyEditText 1 ms (create 1.4 x1, attach 0.2 x1); AppCompatImageView 1 ms (create 0.5 x3, attach 0.6 x3)
perf: warmed the main font in 108 ms (background, from main())
perf: first text measure on the main thread 0 ms
perf: stall 142 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 104 ms (18 views), other 38 ms
perf: image AppCompatImageView#7f09025f -> ic_lock_vector.png
perf: stall 115 ms = app code (taps, posts) 45 ms (inflating 30 ms, 6 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (3 views), other 69 ms
perf:   by view class (own ms x calls): RelativeLayout 13 ms (create 0.0 x2, attach 13.7 x2); ScrollView 10 ms (create 0.1 x1, attach 10.6 x1); AppCompatImageView 1 ms (create 0.1 x1, attach 1.2 x1)
perf: stall 74 ms = app code (taps, posts) 1 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 71 ms
perf: stall 219 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 219 ms
perf: stall 124 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 123 ms
perf: 7 frames, main thread stalls 10 over 16.7 ms, 6 over 50 ms, longest 219.2 ms, runtime work 1120 us avg, 4833 us max | so far 1 s drawing, 10 stalls, 6 over 50 ms, longest 219.2 ms, work max 4833 us
perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
perf: warmed 98 view classes in 7 ms (background)
perf: warmed fallback fonts in 828 ms (background), each ms: 148 92 22 25 5 18 5 10 10 37 7 2 8 5 1 6 1 1
perf: text input warmed in 50 ms
perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
perf: startup at 15 s (ms after main): app delegate 360, didFinishLaunching 568, native libraries 577, droid start 791, Application made 792, providers 825, Application.onCreate 861, window 900, SplashActivity.onCreate 1359, MainActivity resumed 1425, MainActivity.onCreate 1425, text input warmed 5967
perf: stall 214 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 214 ms
perf: stall 86 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 86 ms
## last lines of the app's output
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:24:46.223 dFossifyNotes[24168:72883] droid-thread: pool-1-thread-1 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:1050)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:778)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:3260)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:24:46.223 dFossifyNotes[24168:72883] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:165)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:53)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:24:46.224 dFossifyNotes[24168:72883] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:24:46.224 dFossifyNotes[24168:72883] droid-thread: arch_disk_io_0 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:3260)
    at java.lang.Thread.run(Thread.java)
## app's system log (last lines, full in sim-applog.log)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:3260)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:24:46.223 Df dFossifyNotes[24168:11cb3] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:165)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:53)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:24:46.224 Df dFossifyNotes[24168:11cb3] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:24:46.224 Df dFossifyNotes[24168:11cb3] droid-thread: arch_disk_io_0 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:3260)
    at java.lang.Thread.run(Thread.java)
## where the time went
+0s start
+2s signed
+11s booted, home screen up
+17s installed
+21s launched
+40s watched 15s
+40s input tool ready
+51s steps done
+65s recording turned into GIF and contact sheet
+71s logs read, done
