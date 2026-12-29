SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.yshorey (yShorey)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
app launched with: -AppleLanguages (he) -AppleLocale he_IL
com.duckyisc00l.yshorey: 85348
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot main
ui main: Shorey | Mantra 50% Today Main Focus Today: | Category Show menu | Shorey moment | Archived less More | History | Archived | Settings | About Shorey | @Elemen
after the steps: still running
fps: no motion seen (5 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:28: lx: dlsym kDartVmSnapshotData: not found
sim-console.log:29: lx: dlsym kDartVmSnapshotInstructions: not found
sim-console.log:30: lx: dlsym kDartIsolateSnapshotData: not found
sim-console.log:31: lx: dlsym kDartIsolateSnapshotInstructions: not found
sim-console.log:62: E/flutter: [ERROR:flutter/lib/ui/ui_dart_state.cc(209)] Unhandled Exception: Location with the name "UTC" doesn't exist
sim-console.log:72: E/flutter: [ERROR:flutter/lib/ui/ui_dart_state.cc(209)] Unhandled Exception: SqliteException(3850): disk I/O error, disk I/O error (code 3850)   [x2 similar]
sim-console.log:74: #0      throwException (package:sqlite3/src/impl/exception.dart:34)   [x2 similar]
sim-console.log:123: objc[85348]: Class UIAccessibilityLoaderWebShared is implemented in both /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.vzlRps/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x1135f4310) and /private/var/run/com.apple.security.crypte
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x8 similar]
sim-applog.log:4: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:7: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x3 similar]
sim-applog.log:9: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:12: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x5 similar]
sim-applog.log:13: [com.apple.runningboard:process] <compose failure [shared UUID]>
sim-applog.log:22: [com.apple.FrontBoard:SceneExtension] <compose failure [shared UUID]>   [x41 similar]
sim-applog.log:26: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:27: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:36: [com.apple.FrontBoard:Common] <compose failure [shared UUID]>   [x8 similar]
sim-applog.log:46: [com.apple.runningboard:general] <compose failure [shared UUID]>
sim-applog.log:70: [com.apple.dt.xctest:Default] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:75: [com.apple.app_launch_measurement:ApplicationLaunch] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:76: [com.apple.UIKit:UIScreen] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:78: [com.apple.Accessibility:AXSupportCommon] <compose failure [shared UUID]>   [x2 similar]
... and 23 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 5.2 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first frame 6882 ms after launch, 1012 ms after main()
perf: startup (ms after main): app delegate 57, didFinishLaunching 373, native libraries 406, droid start 555, Application made 556, providers 556, Application.onCreate 566, window 578, MainActivity resumed 942, MainActivity.onCreate 946, first frame 1012
perf: stall 317 ms = app code (taps, posts) 265 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 46 ms (8 views), other 5 ms
perf: flat views 2, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 392 ms (background, from main())
perf: 34 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 317.1 ms, runtime work 68 us avg, 174 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 317.1 ms, work max 174 us
perf: flat views 2, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 31.9 ms, runtime work 67 us avg, 453 us max | so far 2 s drawing, 2 stalls, 1 over 50 ms, longest 317.1 ms, work max 453 us
perf: 25 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 44.0 ms, runtime work 2052 us avg, 40074 us max | so far 3 s drawing, 3 stalls, 1 over 50 ms, longest 317.1 ms, work max 40074 us
perf: warmed fallback fonts in 561 ms (background), each ms: 6 1 2 1 2 2 3 0 1 1 1 1 0 0 3 0 0 3
perf: 30 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 145 us avg, 402 us max | so far 4 s drawing, 3 stalls, 1 over 50 ms, longest 317.1 ms, work max 40074 us
perf: text input warmed in 118 ms
perf: stall 127 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 127 ms
perf: startup at 15 s (ms after main): app delegate 57, didFinishLaunching 373, native libraries 406, droid start 555, Application made 556, providers 556, Application.onCreate 566, window 578, MainActivity resumed 942, MainActivity.onCreate 946, text input warmed 5710
## last lines of the app's output
2026-12-29 12:26:24.911 yShorey[85348:227703] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 12:26:24.911 yShorey[85348:227703] droid-thread: path-provider-background-0 WAITING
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
2026-12-29 12:26:24.911 yShorey[85348:227703] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:1253)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:961)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:26:24.911 yShorey[85348:227703] droid-thread: flutter-worker-0 TIMED_WAITING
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
2026-12-29 12:26:24.912 yShorey[85348:227703] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15166)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:26:34.768 yShorey[85348:227466] ax: check ok, 0 views hold painted text, 0 elements
## app's system log (last lines, full in sim-applog.log)
2026-12-29 12:26:24.595 Df yShorey[85348:37977] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:1253)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:961)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:26:24.595 Df yShorey[85348:37977] droid-thread: flutter-worker-0 TIMED_WAITING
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
2026-12-29 12:26:24.595 Df yShorey[85348:37977] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15166)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:26:34.452 Df yShorey[85348:3788a] ax: check ok, 0 views hold painted text, 0 elements
## where the time went
+0s start
+4s signed
+9s booted, home screen up
+11s installed
+15s launched
+37s watched 15s
+37s input tool ready
+48s steps done
+72s recording turned into GIF and contact sheet
+75s logs read, done
