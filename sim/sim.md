SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.fexhale (fExHale)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.fexhale: 20178
launched (try 1)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:8: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:9: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:24: lx: dlsym AHardwareBuffer_getId: not found   [x2 similar]
sim-console.log:26: lx: dlsym ASurfaceControl_createFromWindow: not found   [x2 similar]
sim-console.log:28: lx: dlsym ASurfaceControl_release: not found   [x2 similar]
sim-console.log:30: lx: dlsym ASurfaceTransaction_apply: not found   [x2 similar]
sim-console.log:32: lx: dlsym ASurfaceTransaction_create: not found   [x2 similar]
sim-console.log:34: lx: dlsym ASurfaceTransaction_delete: not found   [x2 similar]
sim-console.log:36: lx: dlsym ASurfaceTransaction_reparent: not found   [x2 similar]
sim-console.log:38: lx: dlsym ASurfaceTransaction_setBuffer: not found   [x2 similar]
sim-console.log:40: lx: dlsym ASurfaceTransaction_setColor: not found   [x2 similar]
sim-console.log:42: lx: dlsym ASurfaceTransaction_setOnComplete: not found   [x2 similar]
sim-console.log:44: lx: dlsym ASurfaceTransactionStats_getPreviousReleaseFenceFd: not found   [x2 similar]
sim-console.log:50: lx: dlsym kDartVmSnapshotData: not found
sim-console.log:51: lx: dlsym kDartVmSnapshotInstructions: not found
sim-console.log:64: droid-missing: system service textservices   [x2 similar]
sim-console.log:92: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:4: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:7: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x3 similar]
sim-applog.log:8: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:12: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x5 similar]
sim-applog.log:13: [com.apple.runningboard:process] <compose failure [shared UUID]>
sim-applog.log:17: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:20: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
... and 33 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: first frame 7540 ms after launch, 968 ms after main()
perf: stall 375 ms = app code (taps, posts) 281 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 33 ms (7 views), other 60 ms
perf: flat views 1, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 150 ms (background, from main())
perf: 38 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 375.8 ms, runtime work 74 us avg, 179 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 375.8 ms, work max 179 us
perf: first text measure on the main thread 37 ms
perf: stall 191 ms = app code (taps, posts) 186 ms (inflating 2 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (2 views), other 4 ms
perf: stall 77 ms = app code (taps, posts) 73 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (2 views), other 3 ms
perf: stall 238 ms = app code (taps, posts) 234 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (2 views), other 3 ms
perf: 42 frames, main thread stalls 3 over 16.7 ms, 3 over 50 ms, longest 238.3 ms, runtime work 63 us avg, 127 us max | so far 2 s drawing, 4 stalls, 4 over 50 ms, longest 375.8 ms, work max 179 us
perf: text input warmed in 50 ms
perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 55 ms
perf: warmed 21 view classes in 0 ms (background)
perf: 17 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 55.6 ms, runtime work 1307 us avg, 21506 us max | so far 3 s drawing, 6 stalls, 5 over 50 ms, longest 375.8 ms, work max 21506 us
perf: warmed fallback fonts in 608 ms (background), each ms: 93 69 12 6 5 14 0 0 0 9 0 1 0 0 0 0 1 0
## last lines of the app's output
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:66571)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-28 16:28:19.384 fExHale[20178:62629] droid-thread: 1.ui RUNNABLE
2026-12-28 16:28:19.385 fExHale[20178:62629] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-28 16:28:19.386 fExHale[20178:62629] droid-thread: WM.task-1 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:21488)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:66571)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-28 16:28:19.386 fExHale[20178:62629] droid-thread: flutter-worker-0 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:21488)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:196)
    at java.util.concurrent.SynchronousQueue$TransferStack.awaitFulfill(SynchronousQueue.java:304)
    at java.util.concurrent.SynchronousQueue$TransferStack.transfer(SynchronousQueue.java:348)
    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:5006)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:66571)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-28 16:28:19.387 fExHale[20178:62629] droid-thread: 1.raster RUNNABLE
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Thread.run(Thread.java)
2026-12-28 16:28:18.919 Df fExHale[20178:f4a5] droid-thread: WM.task-1 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:21488)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:66571)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-28 16:28:18.919 Df fExHale[20178:f4a5] droid-thread: flutter-worker-0 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:21488)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:196)
    at java.util.concurrent.SynchronousQueue$TransferStack.awaitFulfill(SynchronousQueue.java:304)
    at java.util.concurrent.SynchronousQueue$TransferStack.transfer(SynchronousQueue.java:348)
    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:5006)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:66571)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-28 16:28:18.920 Df fExHale[20178:f4a5] droid-thread: 1.raster RUNNABLE
## where the time went
+0s start
+0s simulator booted by prep.sh
+3s signed
+3s booted, home screen up
+4s installed
+8s launched
+62s watched 45s
+65s logs read, done
### prep.sh (background, from job start)
[+5s] AXe ready: v2.4.1
[+7s] simulator F852F897-E237-4900-A00E-504F5C61EED1: booting
[+301s] Pillow ready
[+308s] simulator booted
[+308s] frames.swift compile failed (run.sh uses 'swift' instead)
[+373s] fps.swift compiled
[+373s] all ready
