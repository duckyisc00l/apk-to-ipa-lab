SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.yparti (yParti)
simulator: iPad Pro 11-inch 1EEB425B-5A57-400D-A945-61577C0AC32F
Mach-O 64-bit executable arm64
com.duckyisc00l.yparti: 41742
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 556x806 points (steps may give X and Y in points or as 50%)
shot main
ui main: Parti
after the steps: still running
fps: no motion seen (2 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-console.log:28: lx: dlsym kDartVmSnapshotData: not found
sim-console.log:29: lx: dlsym kDartVmSnapshotInstructions: not found
sim-console.log:30: lx: dlsym kDartIsolateSnapshotData: not found
sim-console.log:31: lx: dlsym kDartIsolateSnapshotInstructions: not found
sim-console.log:44: droid-missing: system service textservices   [x2 similar]
sim-console.log:61: objc[41742]: Class UIAccessibilityLoaderWebShared is implemented in both /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.vzlRps/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x114278310) and /private/var/run/com.apple.security.crypte
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x12 similar]
sim-applog.log:6: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:9: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x3 similar]
sim-applog.log:11: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x11 similar]
sim-applog.log:12: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x5 similar]
sim-applog.log:13: [com.apple.runningboard:process] <compose failure [shared UUID]>
sim-applog.log:14: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:20: [com.apple.FrontBoard:Common] <compose failure [shared UUID]>   [x8 similar]
sim-applog.log:24: [com.apple.runningboard:general] <compose failure [shared UUID]>
sim-applog.log:27: [com.apple.FrontBoard:SceneExtension] <compose failure [shared UUID]>   [x42 similar]
sim-applog.log:28: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:71: [com.apple.dt.xctest:Default] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:76: [com.apple.app_launch_measurement:ApplicationLaunch] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:77: [com.apple.UIKit:UIScreen] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:79: [com.apple.Accessibility:AXSupportCommon] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:86: [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>   [x46 similar]
sim-applog.log:89: [com.apple.UIKit:HomeAffordanceObservation] <compose failure [shared UUID]>   [x2 similar]
... and 48 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 6.8 s (loading the program; ps gives whole seconds)
perf: probe on
perf: warmed the main font in 129 ms (background, from main())
perf: flat views 1, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 9564 ms after launch, 2111 ms after main()
perf: startup (ms after main): app delegate 335, didFinishLaunching 994, native libraries 1014, droid start 1137, Application made 1138, providers 1138, Application.onCreate 1144, window 1162, MainActivity resumed 1864, MainActivity.onCreate 1864, first frame 2111
perf: stall 653 ms = app code (taps, posts) 418 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 54 ms (7 views), other 180 ms
perf: stall 316 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 315 ms
perf: stall 167 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 166 ms
perf: 2 frames, main thread stalls 3 over 16.7 ms, 3 over 50 ms, longest 653.1 ms, runtime work 33 us avg, 33 us max | so far 1 s drawing, 3 stalls, 3 over 50 ms, longest 653.1 ms, work max 33 us
perf: stall 83 ms = app code (taps, posts) 62 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 20 ms
perf: stall 281 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 280 ms
perf: stall 64 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 64 ms
perf: 30 frames, main thread stalls 7 over 16.7 ms, 3 over 50 ms, longest 281.0 ms, runtime work 65 us avg, 135 us max | so far 2 s drawing, 10 stalls, 6 over 50 ms, longest 653.1 ms, work max 135 us
perf: stall 83 ms = app code (taps, posts) 58 ms (inflating 0 ms, 0 layouts), frame pass 58 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 0 ms
perf: 22 frames, main thread stalls 5 over 16.7 ms, 1 over 50 ms, longest 83.8 ms, runtime work 2711 us avg, 58582 us max | so far 3 s drawing, 15 stalls, 7 over 50 ms, longest 653.1 ms, work max 58582 us
perf: warmed fallback fonts in 922 ms (background), each ms: 140 113 19 14 6 43 0 13 63 18 12 4 5 6 2 0 0 0
perf: text input warmed in 95 ms
perf: stall 100 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 100 ms
perf: startup at 15 s (ms after main): app delegate 335, didFinishLaunching 994, native libraries 1014, droid start 1137, Application made 1138, providers 1138, Application.onCreate 1144, window 1162, MainActivity resumed 1864, MainActivity.onCreate 1864, text input warmed 6305
## last lines of the app's output
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:54:53.970 yParti[41742:371525] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:54:53.970 yParti[41742:371525] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:357)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:54:53.971 yParti[41742:371525] droid-thread: flutter-worker-0 TIMED_WAITING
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
2026-12-29 12:54:53.971 yParti[41742:371525] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 12:54:53.971 yParti[41742:371525] droid-thread: 1.ui RUNNABLE
2026-12-29 12:54:53.971 yParti[41742:371525] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:2668)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:55:03.978 yParti[41742:370988] ax: check ok, 0 views hold painted text, 0 elements
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:54:53.971 Df yParti[41742:5ab45] droid-thread: flutter-worker-0 TIMED_WAITING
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
2026-12-29 12:54:53.971 Df yParti[41742:5ab45] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 12:54:53.971 Df yParti[41742:5ab45] droid-thread: 1.ui RUNNABLE
2026-12-29 12:54:53.971 Df yParti[41742:5ab45] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:2668)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:55:03.978 Df yParti[41742:5a92c] ax: check ok, 0 views hold painted text, 0 elements
## where the time went
+0s start
+4s signed
+11s booted, home screen up
+14s installed
+17s launched
+42s watched 15s
+42s input tool ready
+55s steps done
+76s recording turned into GIF and contact sheet
+78s logs read, done
