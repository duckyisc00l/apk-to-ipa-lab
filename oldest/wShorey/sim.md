SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.wshorey (wShorey)
simulator: iPhone SE FAEF6A23-0D55-4EAC-ACE3-5FE0CA27273A
Mach-O 64-bit executable arm64
com.duckyisc00l.wshorey: 13707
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
sim-console.log:69: E/flutter: [ERROR:flutter/lib/ui/ui_dart_state.cc(209)] Unhandled Exception: Location with the name "UTC" doesn't exist
sim-console.log:79: E/flutter: [ERROR:flutter/lib/ui/ui_dart_state.cc(209)] Unhandled Exception: SqliteException(3850): disk I/O error, disk I/O error (code 3850)   [x2 similar]
sim-console.log:81: #0      throwException (package:sqlite3/src/impl/exception.dart:34)   [x2 similar]
sim-applog.log:15: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 72720 [021C0BF8-EDD4-395A-B281-2CC7A26F742F]: 0x7d
sim-applog.log:128: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:129: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:138: (libCoreFSCache.dylib) fopen failed for data file: errno = 2 (No such file or directory)   [x2 similar]
sim-applog.log:139: (libCoreFSCache.dylib) Errors found! Invalidating cache...   [x2 similar]
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 1.3 s (loading the program; ps gives whole seconds)
perf: probe on
perf: main thread busy 773 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < b.d < b.<init> < b.<init> < f.G < f.p < e.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard:456 < Droid.create:85 < Droid$12.run:279 < IosBackend.guard:171 < IosBackend$5.run:65632 < RunnableAsObjCBlockMarshaler.invoked:11 < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 1503 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < b.d < b.<init> < b.<init> < f.G < f.p < e.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard:456 < Droid.create:85 < Droid$12.run:279 < IosBackend.guard:171 < IosBackend$5.run:65632 < RunnableAsObjCBlockMarshaler.invoked:11 < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 2216 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < b.d < b.<init> < b.<init> < f.G < f.p < e.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard:456 < Droid.create:85 < Droid$12.run:279 < IosBackend.guard:171 < IosBackend$5.run:65632 < RunnableAsObjCBlockMarshaler.invoked:11 < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 2929 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < b.d < b.<init> < b.<init> < f.G < f.p < e.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard:456 < Droid.create:85 < Droid$12.run:279 < IosBackend.guard:171 < IosBackend$5.run:65632 < RunnableAsObjCBlockMarshaler.invoked:11 < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 3642 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < b.d < b.<init> < b.<init> < f.G < f.p < e.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard:456 < Droid.create:85 < Droid$12.run:279 < IosBackend.guard:171 < IosBackend$5.run:65632 < RunnableAsObjCBlockMarshaler.invoked:11 < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 4355 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < b.d < b.<init> < b.<init> < f.G < f.p < e.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard:456 < Droid.create:85 < Droid$12.run:279 < IosBackend.guard:171 < IosBackend$5.run:65632 < RunnableAsObjCBlockMarshaler.invoked:11 < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: flat views 2, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 8002 ms after launch, 6089 ms after main()
perf: startup (ms after main): app delegate 51, didFinishLaunching 390, native libraries 402, droid start 488, Application made 488, providers 488, Application.onCreate 495, window 503, MainActivity resumed 6067, MainActivity.onCreate 6067, first frame 6089
perf: stall 5497 ms = app code (taps, posts) 5477 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 33 ms (8 views), other 0 ms
perf: 1 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 5497.1 ms, runtime work 0 us avg, 0 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 5497.1 ms, work max 0 us
perf: warmed the main font in 64 ms (background, from main())
perf: stall 109 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 109 ms
perf: 46 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 109.7 ms, runtime work 52 us avg, 145 us max | so far 2 s drawing, 2 stalls, 2 over 50 ms, longest 5497.1 ms, work max 145 us
perf: flat views 2, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.8 ms, runtime work 384 us avg, 19379 us max | so far 3 s drawing, 3 stalls, 2 over 50 ms, longest 5497.1 ms, work max 19379 us
perf: text input warmed in 23 ms
perf: 9 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 23.9 ms, runtime work 18 us avg, 25 us max | so far 4 s drawing, 4 stalls, 2 over 50 ms, longest 5497.1 ms, work max 19379 us
perf: warmed fallback fonts in 657 ms (background), each ms: 102 55 9 3 7 10 0 21 9 5 10 0 1 0 4 0 3 0
perf: 32 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 114 us avg, 231 us max | so far 5 s drawing, 4 stalls, 2 over 50 ms, longest 5497.1 ms, work max 19379 us
perf: startup at 15 s (ms after main): app delegate 51, didFinishLaunching 390, native libraries 402, droid start 488, Application made 488, providers 488, Application.onCreate 495, window 503, MainActivity resumed 6067, MainActivity.onCreate 6067, text input warmed 8122
## last lines of the app's output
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
2026-12-29 13:18:18.845 wShorey[13707:42366] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:18:18.846 wShorey[13707:42366] droid-thread: path-provider-background-0 WAITING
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
2026-12-29 13:18:18.846 wShorey[13707:42366] droid-thread: Thread-15 RUNNABLE
2026-12-29 13:18:18.846 wShorey[13707:42366] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:11624)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:18:18.846 wShorey[13707:42366] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 13:18:18.846 wShorey[13707:42366] droid-thread: 1.ui RUNNABLE
2026-12-29 13:18:31.960 wShorey[13707:42305] ax: check ok, 0 views hold painted text, 0 elements
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:18:18.668 Df wShorey[13707:a57e] droid-thread: path-provider-background-0 WAITING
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
2026-12-29 13:18:18.669 Df wShorey[13707:a57e] droid-thread: Thread-15 RUNNABLE
2026-12-29 13:18:18.669 Df wShorey[13707:a57e] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:11624)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:18:18.669 Df wShorey[13707:a57e] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 13:18:18.669 Df wShorey[13707:a57e] droid-thread: 1.ui RUNNABLE
2026-12-29 13:18:31.775 Df wShorey[13707:a541] ax: check ok, 0 views hold painted text, 0 elements
## where the time went
+0s start
+4s signed
+7s booted, home screen up
+8s installed
+10s launched
+30s watched 15s
+30s input tool ready
+43s steps done
+69s recording turned into GIF and contact sheet
+74s logs read, done
