SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.qshorey (qShorey)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
app launched with: -LabScreenReader YES
com.duckyisc00l.qshorey: 33124
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: Shorey | Mantra 62% Today Main Focus Today: | Category Show menu | @Elemen
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-console.log:31: lx: dlsym kDartVmSnapshotData: not found
sim-console.log:32: lx: dlsym kDartVmSnapshotInstructions: not found
sim-console.log:33: lx: dlsym kDartIsolateSnapshotData: not found
sim-console.log:34: lx: dlsym kDartIsolateSnapshotInstructions: not found
sim-console.log:71: E/flutter: [ERROR:flutter/lib/ui/ui_dart_state.cc(209)] Unhandled Exception: Location with the name "UTC" doesn't exist
sim-console.log:80: E/flutter: [ERROR:flutter/lib/ui/ui_dart_state.cc(209)] Unhandled Exception: SqliteException(3850): disk I/O error, disk I/O error (code 3850)   [x2 similar]
sim-console.log:82: #0      throwException (package:sqlite3/src/impl/exception.dart:34)   [x2 similar]
sim-applog.log:7: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:84: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:98: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:143: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:144: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:165: (libCoreFSCache.dylib) fopen failed for data file: errno = 2 (No such file or directory)   [x2 similar]
sim-applog.log:166: (libCoreFSCache.dylib) Errors found! Invalidating cache...   [x2 similar]
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 3.3 s (loading the program; ps gives whole seconds)
perf: probe on
perf: main thread busy 776 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < b.d < b.<init> < b.<init> < f.G < f.p < e.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard < Droid.create:85 < Droid$12.run:279 < IosBackend.guard:175 < IosBackend$5.run:100 < RunnableAsObjCBlockMarshaler.invoked < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 1587 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < b.d < b.<init> < b.<init> < f.G < f.p < e.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard < Droid.create:85 < Droid$12.run:279 < IosBackend.guard:175 < IosBackend$5.run:100 < RunnableAsObjCBlockMarshaler.invoked < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 2312 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < b.d < b.<init> < b.<init> < f.G < f.p < e.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard < Droid.create:85 < Droid$12.run:279 < IosBackend.guard:175 < IosBackend$5.run:100 < RunnableAsObjCBlockMarshaler.invoked < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 3054 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < b.d < b.<init> < b.<init> < f.G < f.p < e.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard < Droid.create:85 < Droid$12.run:279 < IosBackend.guard:175 < IosBackend$5.run:100 < RunnableAsObjCBlockMarshaler.invoked < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 3781 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < b.d < b.<init> < b.<init> < f.G < f.p < e.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard < Droid.create:85 < Droid$12.run:279 < IosBackend.guard:175 < IosBackend$5.run:100 < RunnableAsObjCBlockMarshaler.invoked < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 4498 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < b.d < b.<init> < b.<init> < f.G < f.p < e.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard < Droid.create:85 < Droid$12.run:279 < IosBackend.guard:175 < IosBackend$5.run:100 < RunnableAsObjCBlockMarshaler.invoked < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: warmed the main font in 123 ms (background, from main())
perf: first frame 11881 ms after launch, 7458 ms after main()
perf: startup (ms after main): app delegate 230, didFinishLaunching 420, native libraries 430, droid start 571, Application made 572, providers 572, Application.onCreate 579, window 592, MainActivity resumed 7348, MainActivity.onCreate 7348, first frame 7458
perf: stall 6617 ms = app code (taps, posts) 6511 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 95 ms (8 views), other 11 ms
perf: 1 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 6617.5 ms, runtime work 0 us avg, 0 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 6617.5 ms, work max 0 us
perf: flat views 2, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 61 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 61 ms
perf: stall 168 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 167 ms
perf: 39 frames, main thread stalls 5 over 16.7 ms, 2 over 50 ms, longest 168.2 ms, runtime work 77 us avg, 162 us max | so far 2 s drawing, 6 stalls, 3 over 50 ms, longest 6617.5 ms, work max 162 us
perf: flat views 2, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: stall 56 ms = app code (taps, posts) 55 ms (inflating 0 ms, 0 layouts), frame pass 55 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 0 ms
perf: 53 frames, main thread stalls 4 over 16.7 ms, 1 over 50 ms, longest 56.6 ms, runtime work 1129 us avg, 55805 us max | so far 3 s drawing, 10 stalls, 4 over 50 ms, longest 6617.5 ms, work max 55805 us
perf: text input warmed in 104 ms
perf: stall 108 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 108 ms
perf: 2 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 108.7 ms, runtime work 17 us avg, 26 us max | so far 4 s drawing, 11 stalls, 5 over 50 ms, longest 6617.5 ms, work max 55805 us
perf: warmed fallback fonts in 944 ms (background), each ms: 183 136 23 26 4 33 0 67 29 18 3 1 4 0 0 0 0 2
perf: 12 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 134 us avg, 313 us max | so far 5 s drawing, 11 stalls, 5 over 50 ms, longest 6617.5 ms, work max 55805 us
perf: 20 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 123 us avg, 360 us max | so far 6 s drawing, 11 stalls, 5 over 50 ms, longest 6617.5 ms, work max 55805 us
perf: startup at 15 s (ms after main): app delegate 230, didFinishLaunching 420, native libraries 430, droid start 571, Application made 572, providers 572, Application.onCreate 579, window 592, MainActivity resumed 7348, MainActivity.onCreate 7348, text input warmed 9579
## last lines of the app's output
2026-12-29 15:12:25.942 qShorey[33124:92687] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:213)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:207)
    at java.lang.Thread.run(Thread.java)
2026-12-29 15:12:25.943 qShorey[33124:92687] droid-thread: flutter-worker-0 TIMED_WAITING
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
2026-12-29 15:12:25.943 qShorey[33124:92687] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 15:12:25.943 qShorey[33124:92687] droid-thread: path-provider-background-0 WAITING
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
2026-12-29 15:12:25.943 qShorey[33124:92687] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 15:12:40.357 qShorey[33124:91889] ax: check ok, 0 views hold painted text, 0 elements
## app's system log (last lines, full in sim-applog.log)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:11)
    at java.lang.Thread.run(Thread.java)
2026-12-29 15:12:25.943 Df qShorey[33124:16a0f] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 15:12:25.943 Df qShorey[33124:16a0f] droid-thread: path-provider-background-0 WAITING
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
2026-12-29 15:12:25.943 Df qShorey[33124:16a0f] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 15:12:40.353 Df qShorey[33124:166f1] ax: check ok, 0 views hold painted text, 0 elements
## where the time went
+0s start
+5s signed
+12s booted, home screen up
+15s installed
+18s launched
+41s watched 15s
+41s input tool ready
+53s steps done
+74s recording turned into GIF and contact sheet
+78s logs read, done
