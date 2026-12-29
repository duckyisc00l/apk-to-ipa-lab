SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.qparti (qParti)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
app launched with: -LabScreenReader YES
com.duckyisc00l.qparti: 28423
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: Parti | LCM: 0 GCD: 1 #: 0 | 1 | Current divisor
after the steps: still running
fps: no motion seen (3 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:30: lx: dlsym kDartVmSnapshotData: not found
sim-console.log:31: lx: dlsym kDartVmSnapshotInstructions: not found
sim-console.log:32: lx: dlsym kDartIsolateSnapshotData: not found
sim-console.log:33: lx: dlsym kDartIsolateSnapshotInstructions: not found
sim-console.log:53: droid-missing: system service textservices   [x2 similar]
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:86: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:100: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:145: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:146: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:163: (libCoreFSCache.dylib) fopen failed for data file: errno = 2 (No such file or directory)   [x2 similar]
sim-applog.log:164: (libCoreFSCache.dylib) Errors found! Invalidating cache...   [x2 similar]
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 1.8 s (loading the program; ps gives whole seconds)
perf: probe on
perf: main thread busy 786 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < a.f < a.<init> < d.b < d.a < g.I < g.q < f.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard < Droid.create:285 < Droid$12.run:279 < IosBackend.guard < IosBackend$5.run:100 < RunnableAsObjCBlockMarshaler.invoked < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 1530 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < a.f < a.<init> < d.b < d.a < g.I < g.q < f.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard < Droid.create:285 < Droid$12.run:279 < IosBackend.guard < IosBackend$5.run:100 < RunnableAsObjCBlockMarshaler.invoked < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 2243 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < a.f < a.<init> < d.b < d.a < g.I < g.q < f.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard < Droid.create:285 < Droid$12.run:279 < IosBackend.guard < IosBackend$5.run:100 < RunnableAsObjCBlockMarshaler.invoked < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 2972 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < a.f < a.<init> < d.b < d.a < g.I < g.q < f.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard < Droid.create:285 < Droid$12.run:279 < IosBackend.guard < IosBackend$5.run:100 < RunnableAsObjCBlockMarshaler.invoked < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 3692 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < a.f < a.<init> < d.b < d.a < g.I < g.q < f.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard < Droid.create:285 < Droid$12.run:279 < IosBackend.guard < IosBackend$5.run:100 < RunnableAsObjCBlockMarshaler.invoked < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 4409 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < a.f < a.<init> < d.b < d.a < g.I < g.q < f.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard < Droid.create:285 < Droid$12.run:279 < IosBackend.guard < IosBackend$5.run:100 < RunnableAsObjCBlockMarshaler.invoked < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: warmed the main font in 70 ms (background, from main())
perf: first frame 9747 ms after launch, 7072 ms after main()
perf: startup (ms after main): app delegate 216, didFinishLaunching 382, native libraries 395, droid start 503, Application made 504, providers 504, Application.onCreate 508, window 526, MainActivity resumed 7035, MainActivity.onCreate 7035, first frame 7072
perf: stall 6390 ms = app code (taps, posts) 6356 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 33 ms (7 views), other 1 ms
perf: 1 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 6390.3 ms, runtime work 0 us avg, 0 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 6390.3 ms, work max 0 us
perf: flat views 1, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 114 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 114 ms
perf: 40 frames, main thread stalls 8 over 16.7 ms, 1 over 50 ms, longest 114.6 ms, runtime work 50 us avg, 134 us max | so far 2 s drawing, 9 stalls, 2 over 50 ms, longest 6390.3 ms, work max 134 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 28.3 ms, runtime work 538 us avg, 28110 us max | so far 3 s drawing, 10 stalls, 2 over 50 ms, longest 6390.3 ms, work max 28110 us
perf: text input warmed in 60 ms
perf: stall 66 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 66 ms
perf: 4 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 66.1 ms, runtime work 34 us avg, 73 us max | so far 4 s drawing, 11 stalls, 3 over 50 ms, longest 6390.3 ms, work max 28110 us
perf: warmed fallback fonts in 1070 ms (background), each ms: 81 56 223 13 19 14 0 15 10 23 5 3 2 0 20 1 0 0
perf: startup at 15 s (ms after main): app delegate 216, didFinishLaunching 382, native libraries 395, droid start 503, Application made 504, providers 504, Application.onCreate 508, window 526, MainActivity resumed 7035, MainActivity.onCreate 7035, text input warmed 9156
## last lines of the app's output
2026-12-29 15:10:55.353 qParti[28423:80087] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 15:10:55.353 qParti[28423:80087] droid-thread: Thread-14 RUNNABLE
2026-12-29 15:10:55.353 qParti[28423:80087] droid-thread: flutter-worker-0 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:66735)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:196)
    at java.util.concurrent.SynchronousQueue$TransferStack.awaitFulfill(SynchronousQueue.java)
    at java.util.concurrent.SynchronousQueue$TransferStack.transfer(SynchronousQueue.java:348)
    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:4992)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 15:10:55.353 qParti[28423:80087] droid-thread: flutter-worker-1 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:66735)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:196)
    at java.util.concurrent.SynchronousQueue$TransferStack.awaitFulfill(SynchronousQueue.java)
    at java.util.concurrent.SynchronousQueue$TransferStack.transfer(SynchronousQueue.java:348)
    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:4992)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 15:10:55.353 qParti[28423:80087] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 15:10:55.353 qParti[28423:80087] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
## app's system log (last lines, full in sim-applog.log)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 15:10:55.353 Df qParti[28423:138d7] droid-thread: flutter-worker-1 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:66735)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:196)
    at java.util.concurrent.SynchronousQueue$TransferStack.awaitFulfill(SynchronousQueue.java)
    at java.util.concurrent.SynchronousQueue$TransferStack.transfer(SynchronousQueue.java:348)
    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:4992)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 15:10:55.353 Df qParti[28423:138d7] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 15:10:55.353 Df qParti[28423:138d7] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
## where the time went
+0s start
+5s signed
+14s booted, home screen up
+17s installed
+19s launched
+39s watched 15s
+39s input tool ready
+49s steps done
+80s recording turned into GIF and contact sheet
+87s logs read, done
