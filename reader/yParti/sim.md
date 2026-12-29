SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.yparti (yParti)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.yparti: 84072
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: Parti
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:28: lx: dlsym kDartVmSnapshotData: not found
sim-console.log:29: lx: dlsym kDartVmSnapshotInstructions: not found
sim-console.log:30: lx: dlsym kDartIsolateSnapshotData: not found
sim-console.log:31: lx: dlsym kDartIsolateSnapshotInstructions: not found
sim-console.log:44: droid-missing: system service textservices   [x2 similar]
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:85: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:99: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:144: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:145: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 2.2 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first frame 3972 ms after launch, 1091 ms after main()
perf: startup (ms after main): app delegate 83, didFinishLaunching 307, native libraries 332, droid start 485, Application made 485, providers 485, Application.onCreate 495, window 513, MainActivity resumed 1044, MainActivity.onCreate 1044, first frame 1091
perf: stall 364 ms = app code (taps, posts) 333 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 10 ms), drawing 49 ms (7 views), other 0 ms
perf: flat views 1, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 73 ms (background, from main())
perf: 29 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 364.4 ms, runtime work 81 us avg, 193 us max | so far 1 s drawing, 3 stalls, 1 over 50 ms, longest 364.4 ms, work max 193 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.0 ms, runtime work 77 us avg, 137 us max | so far 2 s drawing, 3 stalls, 1 over 50 ms, longest 364.4 ms, work max 193 us
perf: 27 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 36.0 ms, runtime work 1348 us avg, 34596 us max | so far 3 s drawing, 4 stalls, 1 over 50 ms, longest 364.4 ms, work max 34596 us
perf: warmed fallback fonts in 1002 ms (background), each ms: 261 182 21 45 4 9 0 6 0 7 3 19 1 0 1 10 0 0
perf: text input warmed in 26 ms
perf: startup at 15 s (ms after main): app delegate 83, didFinishLaunching 307, native libraries 332, droid start 485, Application made 485, providers 485, Application.onCreate 495, window 513, MainActivity resumed 1044, MainActivity.onCreate 1044, text input warmed 5550
## last lines of the app's output
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:812250488)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:45:49.697 yParti[84072:223875] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:45:49.697 yParti[84072:223875] droid-thread: 1.ui RUNNABLE
2026-12-29 13:45:49.698 yParti[84072:223875] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:357)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:45:49.698 yParti[84072:223875] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:45:49.698 yParti[84072:223875] droid-thread: flutter-worker-1 TIMED_WAITING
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
2026-12-29 13:45:49.699 yParti[84072:223875] droid-thread: 1.raster RUNNABLE
2026-12-29 13:45:59.708 yParti[84072:223618] ax: check ok, 0 views hold painted text, 0 elements
## app's system log (last lines, full in sim-applog.log)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:357)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:45:49.698 Df yParti[84072:36a83] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:45:49.698 Df yParti[84072:36a83] droid-thread: flutter-worker-1 TIMED_WAITING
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
2026-12-29 13:45:49.699 Df yParti[84072:36a83] droid-thread: 1.raster RUNNABLE
2026-12-29 13:45:59.708 Df yParti[84072:36982] ax: check ok, 0 views hold painted text, 0 elements
## where the time went
+0s start
+4s signed
+12s booted, home screen up
+15s installed
+17s launched
+37s watched 15s
+37s input tool ready
+47s steps done
+65s recording turned into GIF and contact sheet
+67s logs read, done
