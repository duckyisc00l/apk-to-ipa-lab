SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.yparti (yParti)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.yparti: 27654
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot main
ui main: Parti | LCM: 0 GCD: 1 #: 0 | 1 | Current divisor
after the steps: still running
fps: no motion seen (4 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-console.log:29: lx: dlsym kDartVmSnapshotData: not found
sim-console.log:30: lx: dlsym kDartVmSnapshotInstructions: not found
sim-console.log:31: lx: dlsym kDartIsolateSnapshotData: not found
sim-console.log:32: lx: dlsym kDartIsolateSnapshotInstructions: not found
sim-console.log:45: droid-missing: system service textservices   [x2 similar]
sim-console.log:68: objc[27654]: Class UIAccessibilityLoaderWebShared is implemented in both /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.vzlRps/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x111dd8310) and /private/var/run/com.apple.security.crypte
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:6: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:11: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x3 similar]
sim-applog.log:13: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:14: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x5 similar]
sim-applog.log:15: [com.apple.runningboard:process] <compose failure [shared UUID]>
sim-applog.log:19: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:22: [com.apple.FrontBoard:Common] <compose failure [shared UUID]>   [x8 similar]
sim-applog.log:26: [com.apple.runningboard:general] <compose failure [shared UUID]>
sim-applog.log:27: [com.apple.FrontBoard:SceneExtension] <compose failure [shared UUID]>   [x41 similar]
sim-applog.log:28: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:71: [com.apple.dt.xctest:Default] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:76: [com.apple.app_launch_measurement:ApplicationLaunch] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:77: [com.apple.UIKit:UIScreen] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:79: [com.apple.Accessibility:AXSupportCommon] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:86: [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>   [x45 similar]
sim-applog.log:89: [com.apple.UIKit:HomeAffordanceObservation] <compose failure [shared UUID]>   [x2 similar]
... and 24 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 15.7 s (loading the program; ps gives whole seconds)
perf: probe on
perf: warmed the main font in 228 ms (background, from main())
perf: flat views 1, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 18828 ms after launch, 1911 ms after main()
perf: startup (ms after main): app delegate 282, didFinishLaunching 994, native libraries 1022, droid start 1211, Application made 1211, providers 1211, Application.onCreate 1222, window 1235, MainActivity resumed 1812, MainActivity.onCreate 1812, first frame 1911
perf: stall 425 ms = app code (taps, posts) 337 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 51 ms (7 views), other 37 ms
perf: stall 113 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 113 ms
perf: stall 63 ms = app code (taps, posts) 62 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1 ms
perf: 24 frames, main thread stalls 4 over 16.7 ms, 3 over 50 ms, longest 425.9 ms, runtime work 61 us avg, 167 us max | so far 1 s drawing, 4 stalls, 3 over 50 ms, longest 425.9 ms, work max 167 us
perf: stall 120 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 120 ms
perf: stall 323 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 323 ms
perf: stall 81 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 80 ms
perf: 27 frames, main thread stalls 6 over 16.7 ms, 3 over 50 ms, longest 323.7 ms, runtime work 60 us avg, 111 us max | so far 2 s drawing, 10 stalls, 6 over 50 ms, longest 425.9 ms, work max 167 us
perf: stall 127 ms = app code (taps, posts) 123 ms (inflating 0 ms, 0 layouts), frame pass 123 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 0 ms
perf: 23 frames, main thread stalls 4 over 16.7 ms, 1 over 50 ms, longest 127.3 ms, runtime work 5410 us avg, 123044 us max | so far 3 s drawing, 14 stalls, 7 over 50 ms, longest 425.9 ms, work max 123044 us
perf: warmed fallback fonts in 782 ms (background), each ms: 146 95 14 17 8 28 8 18 15 9 1 3 4 1 0 0 1 0
perf: text input warmed in 219 ms
perf: stall 224 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 224 ms
perf: startup at 15 s (ms after main): app delegate 282, didFinishLaunching 994, native libraries 1022, droid start 1211, Application made 1211, providers 1211, Application.onCreate 1222, window 1235, MainActivity resumed 1812, MainActivity.onCreate 1812, text input warmed 6479
## last lines of the app's output
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:08:08.935 yParti[27654:84352] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:2668)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:08:08.936 yParti[27654:84352] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 12:08:08.936 yParti[27654:84352] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:812250488)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:08:08.936 yParti[27654:84352] droid-thread: 1.ui RUNNABLE
2026-12-29 12:08:08.936 yParti[27654:84352] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:357)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:08:08.936 yParti[27654:84352] droid-thread: flutter-worker-1 TIMED_WAITING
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
2026-12-29 12:08:08.936 yParti[27654:84352] droid-thread: 1.raster RUNNABLE
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:08:08.619 Df yParti[27654:14980] droid-thread: 1.ui RUNNABLE
2026-12-29 12:08:08.619 Df yParti[27654:14980] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:357)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:08:08.619 Df yParti[27654:14980] droid-thread: flutter-worker-1 TIMED_WAITING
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
2026-12-29 12:08:08.620 Df yParti[27654:14980] droid-thread: 1.raster RUNNABLE
## where the time went
+0s start
+5s signed
+13s booted, home screen up
+16s installed
+30s launched
+52s watched 15s
+52s input tool ready
+62s steps done
+86s recording turned into GIF and contact sheet
+89s logs read, done
