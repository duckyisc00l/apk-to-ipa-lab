SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.vparti (vParti)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.vparti: 84139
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
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:79: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:95: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:145: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:146: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start -0 s, process start to main() 2.0 s (loading the program; ps gives whole seconds)
perf: probe on
perf: warmed the main font in 117 ms (background, from main())
perf: flat views 1, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 2554 ms after launch, 840 ms after main()
perf: startup (ms after main): app delegate 78, didFinishLaunching 248, native libraries 276, droid start 451, Application made 451, providers 451, Application.onCreate 461, window 471, MainActivity resumed 811, MainActivity.onCreate 811, first frame 840
perf: stall 170 ms = app code (taps, posts) 145 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 45 ms (7 views), other 0 ms
perf: 38 frames, main thread stalls 7 over 16.7 ms, 1 over 50 ms, longest 170.1 ms, runtime work 76 us avg, 267 us max | so far 1 s drawing, 7 stalls, 1 over 50 ms, longest 170.1 ms, work max 267 us
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 23.6 ms, runtime work 62 us avg, 189 us max | so far 2 s drawing, 8 stalls, 1 over 50 ms, longest 170.1 ms, work max 267 us
perf: 19 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 29.2 ms, runtime work 1472 us avg, 27297 us max | so far 3 s drawing, 9 stalls, 1 over 50 ms, longest 170.1 ms, work max 27297 us
perf: warmed fallback fonts in 468 ms (background), each ms: 9 1 2 19 0 2 0 2 1 6 0 0 0 0 0 0 2 0
perf: text input warmed in 13 ms
perf: startup at 15 s (ms after main): app delegate 78, didFinishLaunching 248, native libraries 276, droid start 451, Application made 451, providers 451, Application.onCreate 461, window 471, MainActivity resumed 811, MainActivity.onCreate 811, text input warmed 5492
## last lines of the app's output
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:65653)
2026-12-29 11:40:04.511 vParti[84139:459054] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:207)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 11:40:04.511 vParti[84139:459054] droid-thread: flutter-worker-1 TIMED_WAITING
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
2026-12-29 11:40:04.511 vParti[84139:459054] droid-thread: 1.ui RUNNABLE
2026-12-29 11:40:04.511 vParti[84139:459054] droid-thread: flutter-worker-0 TIMED_WAITING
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
2026-12-29 11:40:04.511 vParti[84139:459054] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:331823544)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 11:40:14.523 vParti[84139:458832] ax: check ok, 0 views hold painted text, 0 elements
## app's system log (last lines, full in sim-applog.log)
    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:5006)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:66661)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 11:40:04.411 Df vParti[84139:7012e] droid-thread: 1.ui RUNNABLE
2026-12-29 11:40:04.411 Df vParti[84139:7012e] droid-thread: flutter-worker-0 TIMED_WAITING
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
2026-12-29 11:40:04.411 Df vParti[84139:7012e] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:331823544)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 11:40:14.422 Df vParti[84139:70050] ax: check ok, 0 views hold painted text, 0 elements
## where the time went
+0s start
+2s signed
+5s booted, home screen up
+7s installed
+8s launched
+28s watched 15s
+28s input tool ready
+38s steps done
+56s recording turned into GIF and contact sheet
+58s logs read, done
