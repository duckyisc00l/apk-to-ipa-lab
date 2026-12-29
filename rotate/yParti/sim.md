SUMMARY: PASS. launched, still running, crash reports 0, steps 2 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.yparti (yParti)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.yparti: 10150
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot up
ui up: Parti | LCM: 0 GCD: 1 #: 0 | 1 | Current divisor
rotate left
shot left
ui left: Parti | LCM: 0 GCD: 1 #: 0 | 1 | Current divisor
rotate portrait
shot back
ui back: Parti | LCM: 0 GCD: 1 #: 0 | 1 | Current divisor
after the steps: still running
fps: median 11, p10 4, best 38 over 6 seconds of motion (128 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:28: lx: dlsym kDartVmSnapshotData: not found
sim-console.log:29: lx: dlsym kDartVmSnapshotInstructions: not found
sim-console.log:30: lx: dlsym kDartIsolateSnapshotData: not found
sim-console.log:31: lx: dlsym kDartIsolateSnapshotInstructions: not found
sim-console.log:45: droid-missing: system service textservices   [x2 similar]
sim-console.log:69: objc[10150]: Class UIAccessibilityLoaderWebShared is implemented in both /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.vzlRps/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x11036c310) and /private/var/run/com.apple.security.crypte
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x10 similar]
sim-applog.log:4: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:7: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x3 similar]
sim-applog.log:9: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:10: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x6 similar]
sim-applog.log:11: [com.apple.runningboard:process] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:12: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:17: [com.apple.FrontBoard:Common] <compose failure [shared UUID]>   [x8 similar]
sim-applog.log:21: [com.apple.runningboard:general] <compose failure [shared UUID]>
sim-applog.log:22: [com.apple.FrontBoard:SceneExtension] <compose failure [shared UUID]>   [x43 similar]
sim-applog.log:23: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:70: [com.apple.dt.xctest:Default] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:75: [com.apple.app_launch_measurement:ApplicationLaunch] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:76: [com.apple.UIKit:UIScreen] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:78: [com.apple.Accessibility:AXSupportCommon] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:85: [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>   [x55 similar]
sim-applog.log:88: [com.apple.UIKit:HomeAffordanceObservation] <compose failure [shared UUID]>   [x2 similar]
... and 23 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 6.3 s (loading the program; ps gives whole seconds)
perf: probe on
perf: warmed the main font in 773 ms (background, from main())
perf: flat views 1, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 9276 ms after launch, 2572 ms after main()
perf: startup (ms after main): app delegate 347, didFinishLaunching 1222, native libraries 1254, droid start 1564, Application made 1565, providers 1565, Application.onCreate 1577, window 1595, MainActivity resumed 2428, MainActivity.onCreate 2428, first frame 2572
perf: stall 556 ms = app code (taps, posts) 419 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 104 ms (7 views), other 32 ms
perf: stall 95 ms = app code (taps, posts) 1 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 94 ms
perf: stall 67 ms = app code (taps, posts) 64 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 2 ms
perf: 17 frames, main thread stalls 6 over 16.7 ms, 3 over 50 ms, longest 556.4 ms, runtime work 68 us avg, 177 us max | so far 1 s drawing, 6 stalls, 3 over 50 ms, longest 556.4 ms, work max 177 us
perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
perf: stall 324 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 324 ms
perf: 50 frames, main thread stalls 4 over 16.7 ms, 2 over 50 ms, longest 324.4 ms, runtime work 77 us avg, 246 us max | so far 2 s drawing, 10 stalls, 5 over 50 ms, longest 556.4 ms, work max 246 us
perf: stall 141 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 141 ms
perf: stall 157 ms = app code (taps, posts) 153 ms (inflating 0 ms, 0 layouts), frame pass 153 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 0 ms
perf: 3 frames, main thread stalls 5 over 16.7 ms, 2 over 50 ms, longest 157.4 ms, runtime work 51258 us avg, 153696 us max | so far 3 s drawing, 15 stalls, 7 over 50 ms, longest 556.4 ms, work max 153696 us
perf: warmed fallback fonts in 660 ms (background), each ms: 121 70 17 8 11 10 0 2 10 9 1 1 3 0 1 0 0 0
perf: text input warmed in 108 ms
perf: stall 113 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 113 ms
perf: startup at 15 s (ms after main): app delegate 347, didFinishLaunching 1222, native libraries 1254, droid start 1564, Application made 1565, providers 1565, Application.onCreate 1577, window 1595, MainActivity resumed 2428, MainActivity.onCreate 2428, text input warmed 6727
perf: stall 132 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 10 ms), drawing 0 ms (0 views), other 132 ms
perf: stall 90 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 9 ms), drawing 0 ms (0 views), other 90 ms
## last lines of the app's output
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:36:19.953 yParti[10150:286792] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:357)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:36:19.953 yParti[10150:286792] droid-thread: 1.raster RUNNABLE
2026-12-29 12:36:19.954 yParti[10150:286792] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 12:36:19.955 yParti[10150:286792] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:812250488)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:36:19.963 yParti[10150:286792] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:2668)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:36:19.964 yParti[10150:286792] droid-thread: flutter-worker-1 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:196)
    at java.util.concurrent.SynchronousQueue$TransferStack.awaitFulfill(SynchronousQueue.java)
    at java.util.concurrent.SynchronousQueue$TransferStack.transfer(SynchronousQueue.java)
    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:910)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
## app's system log (last lines, full in sim-applog.log)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 12:36:19.639 Df yParti[10150:46048] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:812250488)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:36:19.646 Df yParti[10150:46048] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:2668)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:36:19.647 Df yParti[10150:46048] droid-thread: flutter-worker-1 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:196)
    at java.util.concurrent.SynchronousQueue$TransferStack.awaitFulfill(SynchronousQueue.java)
    at java.util.concurrent.SynchronousQueue$TransferStack.transfer(SynchronousQueue.java)
    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:910)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
## where the time went
+0s start
+3s signed
+8s booted, home screen up
+11s installed
+14s launched
+38s watched 15s
+38s input tool ready
+71s steps done
+91s recording turned into GIF and contact sheet
+94s logs read, done
