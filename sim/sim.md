SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.fdrausible (fDrausible)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.fdrausible: 16142
launched (try 1)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:4: lx-jni: method conicTo (FFFFF)V: not found
sim-console.log:5: lx-jni: Java exception seen by native code: java.lang.NoSuchMethodError: conicTo
sim-console.log:12: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:13: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:27: lx: dlsym AHardwareBuffer_getId: not found   [x2 similar]
sim-console.log:29: lx: dlsym ASurfaceControl_createFromWindow: not found   [x2 similar]
sim-console.log:31: lx: dlsym ASurfaceControl_release: not found   [x2 similar]
sim-console.log:33: lx: dlsym ASurfaceTransaction_apply: not found   [x2 similar]
sim-console.log:35: lx: dlsym ASurfaceTransaction_create: not found   [x2 similar]
sim-console.log:37: lx: dlsym ASurfaceTransaction_delete: not found   [x2 similar]
sim-console.log:39: lx: dlsym ASurfaceTransaction_reparent: not found   [x2 similar]
sim-console.log:41: lx: dlsym ASurfaceTransaction_setBuffer: not found   [x2 similar]
sim-console.log:43: lx: dlsym ASurfaceTransaction_setColor: not found   [x2 similar]
sim-console.log:45: lx: dlsym ASurfaceTransaction_setOnComplete: not found   [x2 similar]
sim-console.log:47: lx: dlsym ASurfaceTransactionStats_getPreviousReleaseFenceFd: not found   [x2 similar]
sim-console.log:49: lx: dlsym ASurfaceTransaction_fromJava: not found   [x2 similar]
sim-console.log:67: droid-missing: system service textservices   [x2 similar]
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x8 similar]
sim-applog.log:4: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:7: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x3 similar]
sim-applog.log:9: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:12: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x5 similar]
sim-applog.log:13: [com.apple.runningboard:process] <compose failure [shared UUID]>
sim-applog.log:22: [com.apple.FrontBoard:SceneExtension] <compose failure [shared UUID]>   [x41 similar]
sim-applog.log:23: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x9 similar]
... and 30 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: first frame 6095 ms after launch, 878 ms after main()
perf: stall 416 ms = app code (taps, posts) 355 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 23 ms (7 views), other 36 ms
perf: flat views 1, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 154 ms (background, from main())
perf: 16 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 416.4 ms, runtime work 2314 us avg, 34054 us max | so far 1 s drawing, 3 stalls, 1 over 50 ms, longest 416.4 ms, work max 34054 us
perf: text input warmed in 43 ms
perf: warmed fallback fonts in 718 ms (background), each ms: 132 110 17 6 4 24 0 1 2 16 0 0 0 1 1 0 0 2
## last lines of the app's output
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-28 16:26:58.246 fDrausible[16142:51208] droid-thread: 1.raster RUNNABLE
2026-12-28 16:26:58.246 fDrausible[16142:51208] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:85)
    at java.lang.Thread.run(Thread.java)
2026-12-28 16:26:58.246 fDrausible[16142:51208] droid-thread: com.it_nomads.fluttersecurestorage.worker WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:21488)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java)
    at java.util.concurrent.DelayQueue.take(DelayQueue.java:188)
    at android.os.Looper.loop(Looper.java:43)
    at android.os.HandlerThread.run(HandlerThread.java:12)
2026-12-28 16:26:58.247 fDrausible[16142:51208] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:113)
2026-12-28 16:26:58.247 fDrausible[16142:51208] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-28 16:26:58.247 fDrausible[16142:51208] droid-thread: flutter-worker-0 TIMED_WAITING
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
## app's system log (last lines, full in sim-applog.log)
    at java.util.concurrent.DelayQueue.take(DelayQueue.java:188)
    at android.os.Looper.loop(Looper.java:43)
    at android.os.HandlerThread.run(HandlerThread.java:12)
2026-12-28 16:26:57.820 Df fDrausible[16142:c808] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:113)
2026-12-28 16:26:57.821 Df fDrausible[16142:c808] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-28 16:26:57.821 Df fDrausible[16142:c808] droid-thread: flutter-worker-0 TIMED_WAITING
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
## where the time went
+0s start
+0s simulator booted by prep.sh
+2s signed
+2s booted, home screen up
+4s installed
+6s launched
+59s watched 45s
+62s logs read, done
### prep.sh (background, from job start)
[+5s] AXe ready: v2.4.1
[+7s] simulator F852F897-E237-4900-A00E-504F5C61EED1: booting
[+301s] Pillow ready
[+308s] simulator booted
[+308s] frames.swift compile failed (run.sh uses 'swift' instead)
[+373s] fps.swift compiled
[+373s] all ready
