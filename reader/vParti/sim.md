SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.vparti (vParti)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.vparti: 35621
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: Parti | LCM: 0 GCD: 1 #: 0 | 1 | Current divisor
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:30: lx: dlsym kDartVmSnapshotData: not found
sim-console.log:31: lx: dlsym kDartVmSnapshotInstructions: not found
sim-console.log:32: lx: dlsym kDartIsolateSnapshotData: not found
sim-console.log:33: lx: dlsym kDartIsolateSnapshotInstructions: not found
sim-console.log:46: droid-missing: system service textservices   [x2 similar]
sim-applog.log:11: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:83: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:97: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:146: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:147: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 1.7 s (loading the program; ps gives whole seconds)
perf: probe on
perf: warmed the main font in 101 ms (background, from main())
perf: flat views 1, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 3462 ms after launch, 898 ms after main()
perf: startup (ms after main): app delegate 89, didFinishLaunching 267, native libraries 295, droid start 475, Application made 475, providers 475, Application.onCreate 490, window 506, MainActivity resumed 868, MainActivity.onCreate 868, first frame 898
perf: stall 184 ms = app code (taps, posts) 160 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 56 ms (7 views), other 0 ms
perf: 39 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 184.6 ms, runtime work 61 us avg, 125 us max | so far 1 s drawing, 3 stalls, 1 over 50 ms, longest 184.6 ms, work max 125 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 76 us avg, 580 us max | so far 2 s drawing, 3 stalls, 1 over 50 ms, longest 184.6 ms, work max 580 us
perf: 19 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.9 ms, runtime work 863 us avg, 15734 us max | so far 3 s drawing, 4 stalls, 1 over 50 ms, longest 184.6 ms, work max 15734 us
perf: warmed fallback fonts in 612 ms (background), each ms: 84 70 10 9 9 12 0 1 1 4 7 0 0 0 0 0 0 0
perf: text input warmed in 28 ms
perf: startup at 15 s (ms after main): app delegate 89, didFinishLaunching 267, native libraries 295, droid start 475, Application made 475, providers 475, Application.onCreate 490, window 506, MainActivity resumed 868, MainActivity.onCreate 868, text input warmed 5543
## last lines of the app's output
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 10:56:49.225 vParti[35621:98682] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:331823544)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 10:56:49.225 vParti[35621:98682] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:2)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:37)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 10:56:49.226 vParti[35621:98682] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:207)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 10:56:49.226 vParti[35621:98682] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:65653)
2026-12-29 10:56:49.226 vParti[35621:98682] droid-thread: 1.ui RUNNABLE
2026-12-29 10:56:49.226 vParti[35621:98682] droid-thread: flutter-worker-0 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:196)
    at java.util.concurrent.SynchronousQueue$TransferStack.awaitFulfill(SynchronousQueue.java)
    at java.util.concurrent.SynchronousQueue$TransferStack.transfer(SynchronousQueue.java:348)
    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:5006)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:66661)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java:0)
## app's system log (last lines, full in sim-applog.log)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 10:56:49.125 Df vParti[35621:1817a] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:207)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 10:56:49.126 Df vParti[35621:1817a] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:65653)
2026-12-29 10:56:49.126 Df vParti[35621:1817a] droid-thread: 1.ui RUNNABLE
2026-12-29 10:56:49.126 Df vParti[35621:1817a] droid-thread: flutter-worker-0 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:196)
    at java.util.concurrent.SynchronousQueue$TransferStack.awaitFulfill(SynchronousQueue.java)
    at java.util.concurrent.SynchronousQueue$TransferStack.transfer(SynchronousQueue.java:348)
    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:5006)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:66661)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java:0)
## where the time went
+0s start
+5s signed
+19s booted, home screen up
+22s installed
+25s launched
+43s watched 15s
+43s input tool ready
+53s steps done
+74s recording turned into GIF and contact sheet
+79s logs read, done
