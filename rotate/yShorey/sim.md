SUMMARY: PASS. launched, still running, crash reports 0, steps 2 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.yshorey (yShorey)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.yshorey: 19381
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot up
ui up: Shorey | Mantra 50% Today Main Focus Today: | Category Show menu | Shorey moment | Archived less More | History | Archived | Settings | About Shorey | @Elemen
rotate left (the app: refused 1 left: None of the requested orientations are supported by the view controller. Requested: landscapeLeft; Supported: portrait)
shot left
ui left: Shorey | Mantra 50% Today Main Focus Today: | Category Show menu | Shorey moment | Archived less More | History | Archived | Settings | About Shorey | @Elemen
rotate portrait (the app: refused 1 left: None of the requested orientations are supported by the view controller. Requested: landscapeLeft; Supported: portrait)
shot back
ui back: Shorey | Mantra 50% Today Main Focus Today: | Category Show menu | Shorey moment | Archived less More | History | Archived | Settings | About Shorey | @Elemen
after the steps: still running
fps: no motion seen (13 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:30: lx: dlsym kDartVmSnapshotData: not found
sim-console.log:31: lx: dlsym kDartVmSnapshotInstructions: not found
sim-console.log:32: lx: dlsym kDartIsolateSnapshotData: not found
sim-console.log:33: lx: dlsym kDartIsolateSnapshotInstructions: not found
sim-console.log:63: E/flutter: [ERROR:flutter/lib/ui/ui_dart_state.cc(209)] Unhandled Exception: Location with the name "UTC" doesn't exist
sim-console.log:75: E/flutter: [ERROR:flutter/lib/ui/ui_dart_state.cc(209)] Unhandled Exception: SqliteException(3850): disk I/O error, disk I/O error (code 3850)   [x2 similar]
sim-console.log:77: #0      throwException (package:sqlite3/src/impl/exception.dart:34)   [x2 similar]
sim-console.log:124: objc[19381]: Class UIAccessibilityLoaderWebShared is implemented in both /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.vzlRps/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x10f0bc310) and /private/var/run/com.apple.security.crypte
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x8 similar]
sim-applog.log:4: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:7: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x3 similar]
sim-applog.log:9: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:12: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x5 similar]
sim-applog.log:13: [com.apple.runningboard:process] <compose failure [shared UUID]>
sim-applog.log:21: [com.apple.FrontBoard:SceneExtension] <compose failure [shared UUID]>   [x41 similar]
sim-applog.log:43: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:44: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:50: [com.apple.FrontBoard:Common] <compose failure [shared UUID]>   [x8 similar]
sim-applog.log:59: [com.apple.runningboard:general] <compose failure [shared UUID]>
sim-applog.log:72: [com.apple.dt.xctest:Default] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:77: [com.apple.app_launch_measurement:ApplicationLaunch] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:78: [com.apple.UIKit:UIScreen] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:80: [com.apple.Accessibility:AXSupportCommon] <compose failure [shared UUID]>   [x2 similar]
... and 24 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 5.5 s (loading the program; ps gives whole seconds)
perf: probe on
perf: warmed the main font in 101 ms (background, from main())
perf: first frame 7351 ms after launch, 1342 ms after main()
perf: startup (ms after main): app delegate 53, didFinishLaunching 459, native libraries 493, droid start 728, Application made 728, providers 728, Application.onCreate 745, window 759, MainActivity resumed 1264, MainActivity.onCreate 1268, first frame 1342
perf: stall 436 ms = app code (taps, posts) 375 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 64 ms (1 views), other 0 ms
perf: flat views 2, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 64 ms = app code (taps, posts) 1 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 8 ms (8 views), other 55 ms
perf: stall 56 ms = app code (taps, posts) 4 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
perf: 24 frames, main thread stalls 3 over 16.7 ms, 3 over 50 ms, longest 436.7 ms, runtime work 81 us avg, 169 us max | so far 1 s drawing, 3 stalls, 3 over 50 ms, longest 436.7 ms, work max 169 us
perf: flat views 2, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 55 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 42.6 ms, runtime work 102 us avg, 933 us max | so far 2 s drawing, 6 stalls, 3 over 50 ms, longest 436.7 ms, work max 933 us
perf: 29 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 34.8 ms, runtime work 1162 us avg, 31790 us max | so far 3 s drawing, 9 stalls, 3 over 50 ms, longest 436.7 ms, work max 31790 us
perf: warmed fallback fonts in 447 ms (background), each ms: 7 2 2 2 1 2 11 1 3 2 0 2 0 0 0 0 1 0
perf: 32 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 117 us avg, 391 us max | so far 4 s drawing, 9 stalls, 3 over 50 ms, longest 436.7 ms, work max 31790 us
perf: text input warmed in 107 ms
perf: stall 111 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 111 ms
perf: startup at 15 s (ms after main): app delegate 53, didFinishLaunching 459, native libraries 493, droid start 728, Application made 728, providers 728, Application.onCreate 745, window 759, MainActivity resumed 1264, MainActivity.onCreate 1268, text input warmed 5892
## last lines of the app's output
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:37)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:38:42.296 yShorey[19381:308966] droid-thread: path-provider-background-0 WAITING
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
2026-12-29 12:38:42.296 yShorey[19381:308966] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15166)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:38:42.296 yShorey[19381:308966] droid-thread: 1.raster RUNNABLE
2026-12-29 12:38:42.296 yShorey[19381:308966] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:1253)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:65665)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:38:42.297 yShorey[19381:308966] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:277)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:65636)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:38:47.936 yShorey[19381:308103] lab-rotate: refused 1 left: None of the requested orientations are supported by the view controller. Requested: landscapeLeft; Supported: portrait
2026-12-29 12:38:47.937 yShorey[19381:308103] lab-rotate: asked for 1 left
2026-12-29 12:38:52.311 yShorey[19381:308103] ax: check ok, 0 views hold painted text, 0 elements
2026-12-29 12:38:55.436 yShorey[19381:308103] lab-rotate: asked for 2 portrait
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:38:41.979 Df yShorey[19381:4b6e6] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15166)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:38:41.980 Df yShorey[19381:4b6e6] droid-thread: 1.raster RUNNABLE
2026-12-29 12:38:41.980 Df yShorey[19381:4b6e6] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:1253)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:65665)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:38:41.980 Df yShorey[19381:4b6e6] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:277)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:65636)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:38:47.620 Df yShorey[19381:4b387] (labrotate.dylib) lab-rotate: refused 1 left: None of the requested orientations are supported by the view controller. Requested: landscapeLeft; Supported: portrait
2026-12-29 12:38:47.620 Df yShorey[19381:4b387] (labrotate.dylib) lab-rotate: asked for 1 left
2026-12-29 12:38:51.994 Df yShorey[19381:4b387] ax: check ok, 0 views hold painted text, 0 elements
2026-12-29 12:38:55.119 Df yShorey[19381:4b387] (labrotate.dylib) lab-rotate: asked for 2 portrait
2026-12-29 12:38:55.123 Df yShorey[19381:4b387] [com.apple.FrontBoard:SceneClient] <compose failure [shared UUID]>
## where the time went
+0s start
+2s signed
+9s booted, home screen up
+11s installed
+13s launched
+35s watched 15s
+35s input tool ready
+59s steps done
+69s recording turned into GIF and contact sheet
+71s logs read, done
