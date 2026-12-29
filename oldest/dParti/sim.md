SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dparti (dParti)
simulator: iPhone 16e 9BCEBB3C-0C28-41F3-AB47-A863C2F4A483
Mach-O 64-bit executable arm64
com.duckyisc00l.dparti: 19726
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 390x844 points (steps may give X and Y in points or as 50%)
shot main
ui main: Parti
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:27: lx: dlsym kDartVmSnapshotData: not found
sim-console.log:28: lx: dlsym kDartVmSnapshotInstructions: not found
sim-console.log:29: lx: dlsym kDartIsolateSnapshotData: not found
sim-console.log:30: lx: dlsym kDartIsolateSnapshotInstructions: not found
sim-console.log:43: droid-missing: system service textservices   [x2 similar]
sim-applog.log:13: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:83: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:97: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:143: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:144: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 1.9 s (loading the program; ps gives whole seconds)
perf: probe on
perf: warmed the main font in 87 ms (background, from main())
perf: flat views 1, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 2981 ms after launch, 1012 ms after main()
perf: startup (ms after main): app delegate 77, didFinishLaunching 274, native libraries 301, droid start 466, Application made 466, providers 466, Application.onCreate 478, window 501, MainActivity resumed 967, MainActivity.onCreate 967, first frame 1012
perf: stall 231 ms = app code (taps, posts) 196 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 70 ms (7 views), other 0 ms
perf: 37 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 231.3 ms, runtime work 60 us avg, 114 us max | so far 1 s drawing, 3 stalls, 1 over 50 ms, longest 231.3 ms, work max 114 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.0 ms, runtime work 69 us avg, 137 us max | so far 2 s drawing, 4 stalls, 1 over 50 ms, longest 231.3 ms, work max 137 us
perf: 21 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.1 ms, runtime work 632 us avg, 12382 us max | so far 3 s drawing, 5 stalls, 1 over 50 ms, longest 231.3 ms, work max 12382 us
perf: warmed fallback fonts in 424 ms (background), each ms: 9 1 1 1 0 3 0 1 3 1 1 0 1 0 0 0 1 0
perf: text input warmed in 14 ms
perf: startup at 15 s (ms after main): app delegate 77, didFinishLaunching 274, native libraries 301, droid start 466, Application made 466, providers 466, Application.onCreate 478, window 501, MainActivity resumed 967, MainActivity.onCreate 967, text input warmed 5530
## last lines of the app's output
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 09:34:02.411 dParti[19726:570007] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 09:34:02.411 dParti[19726:570007] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:197)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:2248)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 09:34:02.411 dParti[19726:570007] droid-thread: flutter-worker-0 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:165)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:196)
    at java.util.concurrent.SynchronousQueue$TransferStack.awaitFulfill(SynchronousQueue.java:426)
    at java.util.concurrent.SynchronousQueue$TransferStack.transfer(SynchronousQueue.java:348)
    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:910)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:6)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 09:34:02.411 dParti[19726:570007] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:1253)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 09:34:02.412 dParti[19726:570007] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:85)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 09:34:02.412 dParti[19726:570007] droid-thread: 1.ui RUNNABLE
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:165)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:196)
    at java.util.concurrent.SynchronousQueue$TransferStack.awaitFulfill(SynchronousQueue.java:426)
    at java.util.concurrent.SynchronousQueue$TransferStack.transfer(SynchronousQueue.java:348)
    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:910)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:6)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 09:34:02.411 Df dParti[19726:8b297] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:1253)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 09:34:02.412 Df dParti[19726:8b297] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:85)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 09:34:02.412 Df dParti[19726:8b297] droid-thread: 1.ui RUNNABLE
## where the time went
+0s start
+2s signed
+6s booted, home screen up
+8s installed
+10s launched
+27s watched 15s
+27s input tool ready
+36s steps done
+45s recording turned into GIF and contact sheet
+47s logs read, done
