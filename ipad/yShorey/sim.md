SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.yshorey (yShorey)
simulator: iPad Pro 11-inch 1EEB425B-5A57-400D-A945-61577C0AC32F
Mach-O 64-bit executable arm64
com.duckyisc00l.yshorey: 49060
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 556x806 points (steps may give X and Y in points or as 50%)
shot main
ui main: Shorey
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:29: lx: dlsym kDartVmSnapshotData: not found
sim-console.log:30: lx: dlsym kDartVmSnapshotInstructions: not found
sim-console.log:31: lx: dlsym kDartIsolateSnapshotData: not found
sim-console.log:32: lx: dlsym kDartIsolateSnapshotInstructions: not found
sim-console.log:61: E/flutter: [ERROR:flutter/lib/ui/ui_dart_state.cc(209)] Unhandled Exception: Location with the name "UTC" doesn't exist
sim-console.log:68: objc[49060]: Class UIAccessibilityLoaderWebShared is implemented in both /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.vzlRps/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x1151e4310) and /private/var/run/com.apple.security.crypte
sim-console.log:75: E/flutter: [ERROR:flutter/lib/ui/ui_dart_state.cc(209)] Unhandled Exception: SqliteException(3850): disk I/O error, disk I/O error (code 3850)   [x2 similar]
sim-console.log:77: #0      throwException (package:sqlite3/src/impl/exception.dart:34)   [x2 similar]
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x11 similar]
sim-applog.log:4: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:7: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x3 similar]
sim-applog.log:9: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:12: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x5 similar]
sim-applog.log:13: [com.apple.runningboard:process] <compose failure [shared UUID]>
sim-applog.log:16: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x11 similar]
sim-applog.log:18: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:21: [com.apple.FrontBoard:Common] <compose failure [shared UUID]>   [x8 similar]
sim-applog.log:27: [com.apple.runningboard:general] <compose failure [shared UUID]>
sim-applog.log:28: [com.apple.FrontBoard:SceneExtension] <compose failure [shared UUID]>   [x42 similar]
sim-applog.log:72: [com.apple.dt.xctest:Default] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:77: [com.apple.app_launch_measurement:ApplicationLaunch] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:78: [com.apple.UIKit:UIScreen] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:80: [com.apple.Accessibility:AXSupportCommon] <compose failure [shared UUID]>   [x2 similar]
... and 47 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start -0 s, process start to main() 5.4 s (loading the program; ps gives whole seconds)
perf: probe on
perf: warmed the main font in 88 ms (background, from main())
perf: flat views 2, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 6145 ms after launch, 1089 ms after main()
perf: startup (ms after main): app delegate 37, didFinishLaunching 347, native libraries 362, droid start 494, Application made 494, providers 494, Application.onCreate 504, window 516, MainActivity resumed 871, MainActivity.onCreate 876, first frame 1089
perf: stall 479 ms = app code (taps, posts) 275 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 47 ms (8 views), other 156 ms
perf: stall 208 ms = app code (taps, posts) 3 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 204 ms
perf: stall 90 ms = app code (taps, posts) 10 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (2 views), other 80 ms
perf: 14 frames, main thread stalls 4 over 16.7 ms, 3 over 50 ms, longest 479.7 ms, runtime work 64 us avg, 137 us max | so far 1 s drawing, 4 stalls, 3 over 50 ms, longest 479.7 ms, work max 137 us
perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
perf: flat views 2, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 51 frames, main thread stalls 6 over 16.7 ms, 1 over 50 ms, longest 52.6 ms, runtime work 94 us avg, 726 us max | so far 2 s drawing, 10 stalls, 4 over 50 ms, longest 479.7 ms, work max 726 us
perf: 50 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 39.2 ms, runtime work 606 us avg, 24442 us max | so far 3 s drawing, 13 stalls, 4 over 50 ms, longest 479.7 ms, work max 24442 us
perf: warmed fallback fonts in 664 ms (background), each ms: 83 108 11 9 19 10 0 1 1 7 2 0 2 0 0 0 0 0
perf: 4 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.6 ms, runtime work 836 us avg, 2873 us max | so far 4 s drawing, 14 stalls, 4 over 50 ms, longest 479.7 ms, work max 24442 us
perf: text input warmed in 22 ms
perf: startup at 15 s (ms after main): app delegate 37, didFinishLaunching 347, native libraries 362, droid start 494, Application made 494, providers 494, Application.onCreate 504, window 516, MainActivity resumed 871, MainActivity.onCreate 876, text input warmed 5549
## last lines of the app's output
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:65665)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:57:15.887 yShorey[49060:389699] droid-thread: flutter-worker-0 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:10378)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:196)
    at java.util.concurrent.SynchronousQueue$TransferStack.awaitFulfill(SynchronousQueue.java:426)
    at java.util.concurrent.SynchronousQueue$TransferStack.transfer(SynchronousQueue.java:348)
    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:5006)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:57:15.887 yShorey[49060:389699] droid-thread: path-provider-background-0 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:10378)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:197)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:57:15.888 yShorey[49060:389699] droid-thread: 1.raster RUNNABLE
2026-12-29 12:57:15.888 yShorey[49060:389699] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:277)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:65636)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:57:15.888 yShorey[49060:389699] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15166)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:57:25.905 yShorey[49060:389192] ax: check ok, 0 views hold painted text, 0 elements
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:10378)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:197)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:57:15.887 Df yShorey[49060:5f243] droid-thread: 1.raster RUNNABLE
2026-12-29 12:57:15.888 Df yShorey[49060:5f243] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:277)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:65636)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:57:15.888 Df yShorey[49060:5f243] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15166)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:57:25.905 Df yShorey[49060:5f048] ax: check ok, 0 views hold painted text, 0 elements
## where the time went
+0s start
+2s signed
+5s booted, home screen up
+7s installed
+8s launched
+29s watched 15s
+29s input tool ready
+41s steps done
+53s recording turned into GIF and contact sheet
+55s logs read, done
