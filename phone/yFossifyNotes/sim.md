SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.yfossifynotes (yFossifyNotes)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.yfossifynotes: 46310
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot main
ui main: Notes | Search | Create a new note | Insert text here | Vertical scroll bar, 1 page | 0%
after the steps: still running
fps: no motion seen (5 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:7: lx-jni: field mNativePath J: not found
sim-console.log:9: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:10: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:23: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:24: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:30: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:49: objc[46310]: Class UIAccessibilityLoaderWebShared is implemented in both /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.vzlRps/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x112a20310) and /private/var/run/com.apple.security.crypte
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:4: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:7: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x3 similar]
sim-applog.log:8: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:11: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x5 similar]
sim-applog.log:12: [com.apple.runningboard:process] <compose failure [shared UUID]>
sim-applog.log:22: [com.apple.FrontBoard:SceneExtension] <compose failure [shared UUID]>   [x41 similar]
sim-applog.log:27: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:29: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:36: [com.apple.FrontBoard:Common] <compose failure [shared UUID]>   [x10 similar]
sim-applog.log:41: [com.apple.runningboard:general] <compose failure [shared UUID]>
sim-applog.log:70: [com.apple.dt.xctest:Default] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:75: [com.apple.app_launch_measurement:ApplicationLaunch] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:76: [com.apple.UIKit:UIScreen] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:78: [com.apple.Accessibility:AXSupportCommon] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:85: [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>   [x45 similar]
... and 27 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 4.7 s (loading the program; ps gives whole seconds)
perf: probe on
perf: stall 57 ms = app code (taps, posts) 19 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 48 ms (1 views), other 0 ms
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
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 82 ms (background, from main())
perf: flat views 14, turned real: children 2, touches 5, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 6097 ms after launch, 1065 ms after main()
perf: startup (ms after main): app delegate 55, didFinishLaunching 324, native libraries 338, droid start 680, Application made 682, providers 702, Application.onCreate 717, window 757, SplashActivity.onCreate 889, MainActivity resumed 1002, MainActivity.onCreate 1002, first frame 1065
perf: stall 137 ms = app code (taps, posts) 77 ms (inflating 34 ms, 40 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 43 ms (18 views), other 16 ms
perf:   by view class (own ms x calls): MaterialToolbar 10 ms (measure 0.0 x2, layout 0.0 x1, create 10.1 x1, attach 0.3 x1); MyAppBarLayout 10 ms (measure 0.6 x2, layout 0.0 x1, create 9.4 x1, attach 0.3 x1); AppCompatImageView 2 ms (create 0.5 x3, attach 1.4 x3); MyEditText 1 ms (create 1.1 x1, attach 0.2 x1)
perf: image AppCompatImageView#7f09025f -> ic_lock_vector.png
perf: stall 53 ms = app code (taps, posts) 41 ms (inflating 29 ms, 6 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (3 views), other 11 ms
perf: image AppCompatImageView#7f09025f -> ic_lock_vector.png
perf: 15 frames, main thread stalls 5 over 16.7 ms, 3 over 50 ms, longest 137.4 ms, runtime work 263 us avg, 1043 us max | so far 1 s drawing, 5 stalls, 3 over 50 ms, longest 137.4 ms, work max 1043 us
perf: warmed 98 view classes in 4 ms (background)
perf: warmed fallback fonts in 700 ms (background), each ms: 88 71 8 7 3 40 0 10 1 6 3 0 0 3 1 0 0 0
perf: text input warmed in 72 ms
perf: stall 74 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 74 ms
perf: startup at 15 s (ms after main): app delegate 55, didFinishLaunching 324, native libraries 338, droid start 680, Application made 682, providers 702, Application.onCreate 717, window 757, SplashActivity.onCreate 889, MainActivity resumed 1002, MainActivity.onCreate 1002, text input warmed 5862
## last lines of the app's output
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:14:08.414 yFossifyNotes[46310:131431] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:14:08.414 yFossifyNotes[46310:131431] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 12:14:08.414 yFossifyNotes[46310:131431] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:207)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:14:08.415 yFossifyNotes[46310:131431] droid-thread: arch_disk_io_0 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:14:08.415 yFossifyNotes[46310:131431] droid-thread: pool-1-thread-1 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:1050)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:778)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:207)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:14:08.098 Df yFossifyNotes[46310:20167] droid-thread: arch_disk_io_0 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:14:08.098 Df yFossifyNotes[46310:20167] droid-thread: pool-1-thread-1 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:1050)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:778)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
## where the time went
+0s start
+3s signed
+6s booted, home screen up
+8s installed
+10s launched
+28s watched 15s
+28s input tool ready
+39s steps done
+51s recording turned into GIF and contact sheet
+54s logs read, done
