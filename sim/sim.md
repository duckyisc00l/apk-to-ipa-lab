SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.fhalfdot (fHalfDot)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.fhalfdot: 7981
launched (try 1)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-console.log:27: lx: dlsym kDartVmSnapshotData: not found
sim-console.log:28: lx: dlsym kDartVmSnapshotInstructions: not found
sim-console.log:29: lx: dlsym kDartIsolateSnapshotData: not found
sim-console.log:30: lx: dlsym kDartIsolateSnapshotInstructions: not found
sim-console.log:44: droid-missing: system service textservices   [x2 similar]
sim-console.log:63: E/SecureStorageAndroid: StorageCipher initialization failed   [x4 similar]
sim-console.log:64: java.security.NoSuchProviderException: Provider not available: AndroidKeyStoreBCWorkaround   [x4 similar]
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:8: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:12: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x3 similar]
sim-applog.log:13: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:14: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x5 similar]
sim-applog.log:15: [com.apple.runningboard:process] <compose failure [shared UUID]>
sim-applog.log:16: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:24: [com.apple.FrontBoard:Common] <compose failure [shared UUID]>   [x8 similar]
sim-applog.log:28: [com.apple.runningboard:general] <compose failure [shared UUID]>
sim-applog.log:29: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:34: [com.apple.FrontBoard:SceneExtension] <compose failure [shared UUID]>   [x41 similar]
sim-applog.log:35: [com.apple.dt.xctest:Default] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:74: [com.apple.app_launch_measurement:ApplicationLaunch] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:75: [com.apple.UIKit:UIScreen] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:77: [com.apple.Accessibility:AXSupportCommon] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:84: [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>   [x45 similar]
... and 23 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: first frame 7107 ms after launch, 1374 ms after main()
perf: stall 459 ms = app code (taps, posts) 348 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 82 ms (7 views), other 28 ms
perf: flat views 1, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 150 ms (background, from main())
perf: 26 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 459.6 ms, runtime work 69 us avg, 126 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 459.6 ms, work max 126 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 73 us avg, 198 us max | so far 2 s drawing, 2 stalls, 1 over 50 ms, longest 459.6 ms, work max 198 us
perf: text input warmed in 123 ms
perf: stall 129 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 129 ms
perf: 32 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 129.3 ms, runtime work 716 us avg, 20935 us max | so far 3 s drawing, 4 stalls, 2 over 50 ms, longest 459.6 ms, work max 20935 us
perf: warmed fallback fonts in 772 ms (background), each ms: 95 74 27 39 7 26 0 30 11 9 35 1 2 1 1 0 0 0
## last lines of the app's output
2026-12-28 16:23:41.845 fHalfDot[7981:30359] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:85)
    at java.lang.Thread.run(Thread.java)
2026-12-28 16:23:41.845 fHalfDot[7981:30359] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:113)
2026-12-28 16:23:41.845 fHalfDot[7981:30359] droid-thread: com.it_nomads.fluttersecurestorage.worker WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:21488)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java)
    at java.util.concurrent.DelayQueue.take(DelayQueue.java:188)
    at android.os.Looper.loop(Looper.java:43)
    at android.os.HandlerThread.run(HandlerThread.java:12)
2026-12-28 16:23:41.846 fHalfDot[7981:30359] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:66545)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:37)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-28 16:23:41.846 fHalfDot[7981:30359] droid-thread: 1.raster RUNNABLE
2026-12-28 16:23:41.846 fHalfDot[7981:30359] droid-thread: flutter-worker-0 TIMED_WAITING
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
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java)
    at java.util.concurrent.DelayQueue.take(DelayQueue.java:188)
    at android.os.Looper.loop(Looper.java:43)
    at android.os.HandlerThread.run(HandlerThread.java:12)
2026-12-28 16:23:41.517 Df fHalfDot[7981:7697] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:66545)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:37)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-28 16:23:41.518 Df fHalfDot[7981:7697] droid-thread: 1.raster RUNNABLE
2026-12-28 16:23:41.518 Df fHalfDot[7981:7697] droid-thread: flutter-worker-0 TIMED_WAITING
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
+1s simulator booted by prep.sh
+32s signed
+32s booted, home screen up
+37s installed
+41s launched
+108s watched 45s
+112s logs read, done
### prep.sh (background, from job start)
[+5s] AXe ready: v2.4.1
[+7s] simulator F852F897-E237-4900-A00E-504F5C61EED1: booting
[+301s] Pillow ready
[+308s] simulator booted
[+308s] frames.swift compile failed (run.sh uses 'swift' instead)
[+373s] fps.swift compiled
[+373s] all ready
