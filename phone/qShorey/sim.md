SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.qshorey (qShorey)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.qshorey: 18465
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
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-console.log:30: lx: dlsym kDartVmSnapshotData: not found
sim-console.log:31: lx: dlsym kDartVmSnapshotInstructions: not found
sim-console.log:32: lx: dlsym kDartIsolateSnapshotData: not found
sim-console.log:33: lx: dlsym kDartIsolateSnapshotInstructions: not found
sim-console.log:70: E/flutter: [ERROR:flutter/lib/ui/ui_dart_state.cc(209)] Unhandled Exception: Location with the name "UTC" doesn't exist
sim-console.log:80: E/flutter: [ERROR:flutter/lib/ui/ui_dart_state.cc(209)] Unhandled Exception: SqliteException(3850): disk I/O error, disk I/O error (code 3850)   [x2 similar]
sim-console.log:82: #0      throwException (package:sqlite3/src/impl/exception.dart:34)   [x2 similar]
sim-applog.log:6: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:83: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:97: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:142: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:143: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:146: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:166: (libCoreFSCache.dylib) fopen failed for data file: errno = 2 (No such file or directory)   [x2 similar]
sim-applog.log:167: (libCoreFSCache.dylib) Errors found! Invalidating cache...   [x2 similar]
sim-applog.log:209: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 2.3 s (loading the program; ps gives whole seconds)
perf: probe on
perf: main thread busy 748 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < b.d < b.<init> < b.<init> < f.G < f.p < e.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard < Droid.create:85 < Droid$12.run:279 < IosBackend.guard:175 < IosBackend$5.run:100 < RunnableAsObjCBlockMarshaler.invoked < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 1460 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < b.d < b.<init> < b.<init> < f.G < f.p < e.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard < Droid.create:85 < Droid$12.run:279 < IosBackend.guard:175 < IosBackend$5.run:100 < RunnableAsObjCBlockMarshaler.invoked < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 2177 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < b.d < b.<init> < b.<init> < f.G < f.p < e.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard < Droid.create:85 < Droid$12.run:279 < IosBackend.guard:175 < IosBackend$5.run:100 < RunnableAsObjCBlockMarshaler.invoked < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 2891 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < b.d < b.<init> < b.<init> < f.G < f.p < e.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard < Droid.create:85 < Droid$12.run:279 < IosBackend.guard:175 < IosBackend$5.run:100 < RunnableAsObjCBlockMarshaler.invoked < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 3611 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < b.d < b.<init> < b.<init> < f.G < f.p < e.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard < Droid.create:85 < Droid$12.run:279 < IosBackend.guard:175 < IosBackend$5.run:100 < RunnableAsObjCBlockMarshaler.invoked < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 4362 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < b.d < b.<init> < b.<init> < f.G < f.p < e.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard < Droid.create:85 < Droid$12.run:279 < IosBackend.guard:175 < IosBackend$5.run:100 < RunnableAsObjCBlockMarshaler.invoked < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: warmed the main font in 82 ms (background, from main())
perf: first frame 10688 ms after launch, 8152 ms after main()
perf: startup (ms after main): app delegate 100, didFinishLaunching 248, native libraries 278, droid start 387, Application made 387, providers 387, Application.onCreate 394, window 402, MainActivity resumed 8108, MainActivity.onCreate 8108, first frame 8152
perf: stall 7487 ms = app code (taps, posts) 7445 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 89 ms (8 views), other 0 ms
perf: 1 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 7487.8 ms, runtime work 0 us avg, 0 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 7487.8 ms, work max 0 us
perf: flat views 2, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 135 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 134 ms
perf: 43 frames, main thread stalls 4 over 16.7 ms, 1 over 50 ms, longest 135.1 ms, runtime work 71 us avg, 173 us max | so far 2 s drawing, 5 stalls, 2 over 50 ms, longest 7487.8 ms, work max 173 us
perf: flat views 2, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: stall 78 ms = app code (taps, posts) 75 ms (inflating 0 ms, 0 layouts), frame pass 75 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 0 ms
perf: 56 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 78.4 ms, runtime work 1424 us avg, 75658 us max | so far 3 s drawing, 7 stalls, 3 over 50 ms, longest 7487.8 ms, work max 75658 us
perf: text input warmed in 53 ms
perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 55 ms
perf: 4 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 55.4 ms, runtime work 20 us avg, 34 us max | so far 4 s drawing, 8 stalls, 4 over 50 ms, longest 7487.8 ms, work max 75658 us
perf: warmed fallback fonts in 812 ms (background), each ms: 75 67 168 9 7 14 1 26 13 11 1 0 1 1 7 0 2 0
perf: 30 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 23.1 ms, runtime work 113 us avg, 199 us max | so far 5 s drawing, 10 stalls, 4 over 50 ms, longest 7487.8 ms, work max 75658 us
perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 282 us avg, 560 us max | so far 6 s drawing, 10 stalls, 4 over 50 ms, longest 7487.8 ms, work max 75658 us
perf: startup at 15 s (ms after main): app delegate 100, didFinishLaunching 248, native libraries 278, droid start 387, Application made 387, providers 387, Application.onCreate 394, window 402, MainActivity resumed 8108, MainActivity.onCreate 8108, text input warmed 10248
## last lines of the app's output
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:69)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 15:07:40.728 qShorey[18465:55185] droid-thread: flutter-worker-0 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:196)
    at java.util.concurrent.SynchronousQueue$TransferStack.awaitFulfill(SynchronousQueue.java:65962)
    at java.util.concurrent.SynchronousQueue$TransferStack.transfer(SynchronousQueue.java:65884)
    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:910)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:11)
    at java.lang.Thread.run(Thread.java)
2026-12-29 15:07:40.729 qShorey[18465:55185] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:213)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 15:07:40.730 qShorey[18465:55185] droid-thread: 1.ui RUNNABLE
2026-12-29 15:07:40.730 qShorey[18465:55185] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:197)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 15:07:40.730 qShorey[18465:55185] droid-thread: path-provider-background-0 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:11)
    at java.lang.Thread.run(Thread.java)
2026-12-29 15:07:40.730 qShorey[18465:55185] droid-thread: Thread-15 RUNNABLE
## app's system log (last lines, full in sim-applog.log)
2026-12-29 15:07:40.729 Df qShorey[18465:d791] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:213)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 15:07:40.730 Df qShorey[18465:d791] droid-thread: 1.ui RUNNABLE
2026-12-29 15:07:40.730 Df qShorey[18465:d791] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:197)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 15:07:40.730 Df qShorey[18465:d791] droid-thread: path-provider-background-0 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:11)
    at java.lang.Thread.run(Thread.java)
2026-12-29 15:07:40.730 Df qShorey[18465:d791] droid-thread: Thread-15 RUNNABLE
## where the time went
+0s start
+9s signed
+20s booted, home screen up
+23s installed
+25s launched
+47s watched 15s
+47s input tool ready
+58s steps done
+88s recording turned into GIF and contact sheet
+94s logs read, done
