SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.flibrenotes (fLibreNotes)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.flibrenotes: 36538
launched (try 1)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:8: lx-jni: method conicTo (FFFFF)V: not found
sim-console.log:9: lx-jni: Java exception seen by native code: java.lang.NoSuchMethodError: conicTo
sim-console.log:28: lx: dlsym AHardwareBuffer_getId: not found   [x2 similar]
sim-console.log:30: lx: dlsym ASurfaceControl_createFromWindow: not found   [x2 similar]
sim-console.log:32: lx: dlsym ASurfaceControl_release: not found   [x2 similar]
sim-console.log:34: lx: dlsym ASurfaceTransaction_apply: not found   [x2 similar]
sim-console.log:36: lx: dlsym ASurfaceTransaction_create: not found   [x2 similar]
sim-console.log:38: lx: dlsym ASurfaceTransaction_delete: not found   [x2 similar]
sim-console.log:40: lx: dlsym ASurfaceTransaction_reparent: not found   [x2 similar]
sim-console.log:42: lx: dlsym ASurfaceTransaction_setBuffer: not found   [x2 similar]
sim-console.log:44: lx: dlsym ASurfaceTransaction_setColor: not found   [x2 similar]
sim-console.log:46: lx: dlsym ASurfaceTransaction_setOnComplete: not found   [x2 similar]
sim-console.log:48: lx: dlsym ASurfaceTransactionStats_getPreviousReleaseFenceFd: not found   [x2 similar]
sim-console.log:50: lx: dlsym ASurfaceTransaction_fromJava: not found   [x2 similar]
sim-console.log:68: droid-missing: system service textservices   [x2 similar]
sim-console.log:90: E/flutter: [ERROR:flutter/runtime/dart_vm_initializer.cc(40)] Unhandled Exception: SqliteException(3850): while selecting from statement, disk I/O error, disk I/O error (code 3850)
sim-console.log:92: package:sqlite3/src/implementation/exception.dart 95                             throwException
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x8 similar]
sim-applog.log:4: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:6: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x3 similar]
sim-applog.log:8: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:11: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x5 similar]
sim-applog.log:12: [com.apple.runningboard:process] <compose failure [shared UUID]>
... and 35 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: first frame 6227 ms after launch, 921 ms after main()
perf: stall 391 ms = app code (taps, posts) 305 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 35 ms (7 views), other 50 ms
perf: flat views 1, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 79 ms (background, from main())
perf: stall 54 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 54 ms
perf: 14 frames, main thread stalls 5 over 16.7 ms, 2 over 50 ms, longest 391.2 ms, runtime work 2104 us avg, 27014 us max | so far 1 s drawing, 5 stalls, 2 over 50 ms, longest 391.2 ms, work max 27014 us
perf: text input warmed in 46 ms
perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
perf: warmed fallback fonts in 654 ms (background), each ms: 102 63 9 7 3 12 0 4 2 9 0 17 0 0 0 0 2 0
## last lines of the app's output
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-28 16:32:46.520 fLibreNotes[36538:103788] droid-thread: com.it_nomads.fluttersecurestorage.worker WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:21488)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java)
    at java.util.concurrent.DelayQueue.take(DelayQueue.java:188)
    at android.os.Looper.loop(Looper.java:43)
    at android.os.HandlerThread.run(HandlerThread.java:12)
2026-12-28 16:32:46.521 fLibreNotes[36538:103788] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-28 16:32:46.521 fLibreNotes[36538:103788] droid-thread: 1.raster RUNNABLE
2026-12-28 16:32:46.521 fLibreNotes[36538:103788] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:113)
2026-12-28 16:32:46.521 fLibreNotes[36538:103788] droid-thread: flutter-worker-0 TIMED_WAITING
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
2026-12-28 16:32:46.521 fLibreNotes[36538:103788] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:85)
    at java.lang.Thread.run(Thread.java)
2026-12-28 16:32:56.531 fLibreNotes[36538:102670] ax: check ok, 0 views hold painted text, 0 elements
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Thread.run(Thread.java)
2026-12-28 16:32:46.011 Df fLibreNotes[36538:1956c] droid-thread: 1.raster RUNNABLE
2026-12-28 16:32:46.011 Df fLibreNotes[36538:1956c] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:113)
2026-12-28 16:32:46.011 Df fLibreNotes[36538:1956c] droid-thread: flutter-worker-0 TIMED_WAITING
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
2026-12-28 16:32:46.011 Df fLibreNotes[36538:1956c] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:85)
    at java.lang.Thread.run(Thread.java)
2026-12-28 16:32:56.020 Df fLibreNotes[36538:1910e] ax: check ok, 0 views hold painted text, 0 elements
## where the time went
+0s start
+0s simulator booted by prep.sh
+2s signed
+2s booted, home screen up
+4s installed
+6s launched
+56s watched 45s
+58s logs read, done
### prep.sh (background, from job start)
[+5s] AXe ready: v2.4.1
[+7s] simulator F852F897-E237-4900-A00E-504F5C61EED1: booting
[+301s] Pillow ready
[+308s] simulator booted
[+308s] frames.swift compile failed (run.sh uses 'swift' instead)
[+373s] fps.swift compiled
[+373s] all ready
