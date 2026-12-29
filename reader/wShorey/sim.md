SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.wshorey (wShorey)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.wshorey: 80026
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: Shorey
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
sim-console.log:70: E/flutter: [ERROR:flutter/lib/ui/ui_dart_state.cc(209)] Unhandled Exception: Location with the name "UTC" doesn't exist
sim-console.log:80: E/flutter: [ERROR:flutter/lib/ui/ui_dart_state.cc(209)] Unhandled Exception: SqliteException(3850): disk I/O error, disk I/O error (code 3850)   [x2 similar]
sim-console.log:82: #0      throwException (package:sqlite3/src/impl/exception.dart:34)   [x2 similar]
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:83: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:97: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:144: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:145: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:168: (libCoreFSCache.dylib) fopen failed for data file: errno = 2 (No such file or directory)   [x2 similar]
sim-applog.log:169: (libCoreFSCache.dylib) Errors found! Invalidating cache...   [x2 similar]
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 1.9 s (loading the program; ps gives whole seconds)
perf: probe on
perf: main thread busy 767 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < b.d < b.<init> < b.<init> < f.G < f.p < e.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard:456 < Droid.create:85 < Droid$12.run:279 < IosBackend.guard:171 < IosBackend$5.run:65632 < RunnableAsObjCBlockMarshaler.invoked:11 < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 1484 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < b.d < b.<init> < b.<init> < f.G < f.p < e.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard:456 < Droid.create:85 < Droid$12.run:279 < IosBackend.guard:171 < IosBackend$5.run:65632 < RunnableAsObjCBlockMarshaler.invoked:11 < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 2208 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < b.d < b.<init> < b.<init> < f.G < f.p < e.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard:456 < Droid.create:85 < Droid$12.run:279 < IosBackend.guard:171 < IosBackend$5.run:65632 < RunnableAsObjCBlockMarshaler.invoked:11 < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 2936 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < b.d < b.<init> < b.<init> < f.G < f.p < e.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard:456 < Droid.create:85 < Droid$12.run:279 < IosBackend.guard:171 < IosBackend$5.run:65632 < RunnableAsObjCBlockMarshaler.invoked:11 < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 3650 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < b.d < b.<init> < b.<init> < f.G < f.p < e.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard:456 < Droid.create:85 < Droid$12.run:279 < IosBackend.guard:171 < IosBackend$5.run:65632 < RunnableAsObjCBlockMarshaler.invoked:11 < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 4384 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < b.d < b.<init> < b.<init> < f.G < f.p < e.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard:456 < Droid.create:85 < Droid$12.run:279 < IosBackend.guard:171 < IosBackend$5.run:65632 < RunnableAsObjCBlockMarshaler.invoked:11 < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: warmed the main font in 125 ms (background, from main())
perf: first frame 13316 ms after launch, 10627 ms after main()
perf: startup (ms after main): app delegate 82, didFinishLaunching 387, native libraries 413, droid start 591, Application made 591, providers 591, Application.onCreate 598, window 607, MainActivity resumed 10526, MainActivity.onCreate 10526, first frame 10627
perf: stall 9835 ms = app code (taps, posts) 9739 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 46 ms (8 views), other 49 ms
perf: 1 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 9835.7 ms, runtime work 0 us avg, 0 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 9835.7 ms, work max 0 us
perf: flat views 2, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 47 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 44.0 ms, runtime work 71 us avg, 171 us max | so far 2 s drawing, 4 stalls, 1 over 50 ms, longest 9835.7 ms, work max 171 us
perf: flat views 2, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: stall 53 ms = app code (taps, posts) 52 ms (inflating 0 ms, 0 layouts), frame pass 52 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 0 ms
perf: 57 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 53.6 ms, runtime work 1003 us avg, 52517 us max | so far 3 s drawing, 5 stalls, 2 over 50 ms, longest 9835.7 ms, work max 52517 us
perf: text input warmed in 67 ms
perf: stall 80 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 80 ms
perf: 2 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 80.1 ms, runtime work 21 us avg, 31 us max | so far 4 s drawing, 6 stalls, 3 over 50 ms, longest 9835.7 ms, work max 52517 us
perf: warmed fallback fonts in 933 ms (background), each ms: 146 158 81 12 5 45 0 1 0 22 2 0 0 7 1 0 0 0
perf: 5 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 144 us avg, 233 us max | so far 5 s drawing, 6 stalls, 3 over 50 ms, longest 9835.7 ms, work max 52517 us
perf: startup at 15 s (ms after main): app delegate 82, didFinishLaunching 387, native libraries 413, droid start 591, Application made 591, providers 591, Application.onCreate 598, window 607, MainActivity resumed 10526, MainActivity.onCreate 10526, text input warmed 12713
perf: 26 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 150 us avg, 353 us max | so far 6 s drawing, 6 stalls, 3 over 50 ms, longest 9835.7 ms, work max 52517 us
## last lines of the app's output
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:44:36.487 wShorey[80026:213826] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:44:36.487 wShorey[80026:213826] droid-thread: Thread-15 RUNNABLE
2026-12-29 13:44:36.488 wShorey[80026:213826] droid-thread: flutter-worker-0 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:196)
    at java.util.concurrent.SynchronousQueue$TransferStack.awaitFulfill(SynchronousQueue.java:16216)
    at java.util.concurrent.SynchronousQueue$TransferStack.transfer(SynchronousQueue.java:65884)
    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:910)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:44:36.488 wShorey[80026:213826] droid-thread: path-provider-background-0 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:44:36.489 wShorey[80026:213826] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:1492)
    at java.lang.Thread.run(Thread.java)
## app's system log (last lines, full in sim-applog.log)
    at java.util.concurrent.SynchronousQueue$TransferStack.awaitFulfill(SynchronousQueue.java:16216)
    at java.util.concurrent.SynchronousQueue$TransferStack.transfer(SynchronousQueue.java:65884)
    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:910)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:44:36.488 Df wShorey[80026:34342] droid-thread: path-provider-background-0 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:44:36.488 Df wShorey[80026:34342] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:1492)
    at java.lang.Thread.run(Thread.java)
## where the time went
+0s start
+6s signed
+15s booted, home screen up
+17s installed
+20s launched
+42s watched 15s
+42s input tool ready
+52s steps done
+70s recording turned into GIF and contact sheet
+73s logs read, done
