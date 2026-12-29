SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.fkakuropre (fKakuroPre)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.fkakuropre: 4044
launched (try 1)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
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
sim-console.log:57: D/skia: [SkFontMgr Android Parser] '/product/etc/fonts_customization.xml' could not be opened
sim-console.log:84: droid-missing: system service textservices   [x2 similar]
sim-console.log:93: droid-missing: android.view.WindowInsets.getRoundedCorner()   [x2 similar]
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x14 similar]
sim-applog.log:4: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:7: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x8 similar]
sim-applog.log:9: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:12: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x5 similar]
sim-applog.log:13: [com.apple.runningboard:process] <compose failure [shared UUID]>
sim-applog.log:15: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:18: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
... and 31 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 2 s, process start to main() 5.7 s (loading the program; ps gives whole seconds)
perf: probe on
perf: slow draw 106 ms in android.widget.FrameLayout#ffffffff 0x0
perf: warmed the main font in 139 ms (background, from main())
perf: first frame 8547 ms after launch, 1204 ms after main()
perf: startup (ms after main): app delegate 52, didFinishLaunching 241, native libraries 277, droid start 542, Application made 543, providers 557, Application.onCreate 569, window 579, MainActivity resumed 1162, MainActivity.onCreate 1162, first frame 1204
perf: stall 334 ms = app code (taps, posts) 236 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 106 ms (1 views), other 0 ms
perf: flat views 1, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 117 ms = app code (taps, posts) 1 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 5 ms (6 views), other 110 ms
perf: stall 81 ms = app code (taps, posts) 79 ms (inflating 0 ms, 0 layouts), frame pass 79 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 0 ms
perf: 7 frames, main thread stalls 4 over 16.7 ms, 3 over 50 ms, longest 334.1 ms, runtime work 13220 us avg, 79196 us max | so far 1 s drawing, 4 stalls, 3 over 50 ms, longest 334.1 ms, work max 79196 us
perf: warmed fallback fonts in 1029 ms (background), each ms: 169 124 18 14 33 48 1 14 8 18 20 3 7 20 3 4 1 0
perf: text input warmed in 105 ms
perf: stall 114 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 114 ms
perf: startup at 15 s (ms after main): app delegate 52, didFinishLaunching 241, native libraries 277, droid start 542, Application made 543, providers 557, Application.onCreate 569, window 579, MainActivity resumed 1162, MainActivity.onCreate 1162, text input warmed 5698
perf: stall 71 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 71 ms
perf: stall 122 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 122 ms
## last lines of the app's output
2026-12-29 15:37:10.443 fKakuroPre[4044:18531] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java:17)
2026-12-29 15:37:10.443 fKakuroPre[4044:18531] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:37)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:17)
2026-12-29 15:37:10.444 fKakuroPre[4044:18531] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15240)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:94)
    at java.lang.Thread.run(Thread.java:17)
2026-12-29 15:37:10.444 fKakuroPre[4044:18531] droid-thread: flutter-worker-1 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:196)
    at java.util.concurrent.SynchronousQueue$TransferStack.awaitFulfill(SynchronousQueue.java:426)
    at java.util.concurrent.SynchronousQueue$TransferStack.transfer(SynchronousQueue.java:29532)
    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:5006)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:6452)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:4)
    at java.lang.Thread.run(Thread.java:17)
2026-12-29 15:37:10.445 fKakuroPre[4044:18531] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:165)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java:17)
2026-12-29 15:38:00.266 fKakuroPre[4044:18019] perf: stall 71 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 71 ms
2026-12-29 15:38:01.222 fKakuroPre[4044:18019] perf: stall 122 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 122 ms
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:94)
    at java.lang.Thread.run(Thread.java:17)
2026-12-29 15:37:10.444 Df fKakuroPre[4044:4863] droid-thread: flutter-worker-1 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:196)
    at java.util.concurrent.SynchronousQueue$TransferStack.awaitFulfill(SynchronousQueue.java:426)
    at java.util.concurrent.SynchronousQueue$TransferStack.transfer(SynchronousQueue.java:29532)
    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:5006)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:6452)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:4)
    at java.lang.Thread.run(Thread.java:17)
2026-12-29 15:37:10.445 Df fKakuroPre[4044:4863] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:165)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java:17)
2026-12-29 15:37:28.186 Df fKakuroPre[4044:4663] [com.apple.KeyboardArbiter:Client] <compose failure [shared UUID]>
2026-12-29 15:38:00.266 Df fKakuroPre[4044:4663] perf: stall 71 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 71 ms
2026-12-29 15:38:01.222 Df fKakuroPre[4044:4663] perf: stall 122 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 122 ms
## where the time went
+0s start
+113s simulator booted by prep.sh
+115s signed
+128s booted, home screen up
+151s installed
+156s launched
+334s watched 45s
+361s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.4.1
[+7s] simulator F852F897-E237-4900-A00E-504F5C61EED1: booting
[+262s] Pillow ready
[+264s] simulator booted
[+308s] frames.swift compile failed (run.sh uses 'swift' instead)
[+345s] fps.swift compiled
[+345s] all ready
