SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.wshorey (wShorey)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
app launched with: -AppleLanguages (he) -AppleLocale he_IL
com.duckyisc00l.wshorey: 49772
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
sim-console.log:31: lx: dlsym kDartVmSnapshotData: not found
sim-console.log:32: lx: dlsym kDartVmSnapshotInstructions: not found
sim-console.log:33: lx: dlsym kDartIsolateSnapshotData: not found
sim-console.log:34: lx: dlsym kDartIsolateSnapshotInstructions: not found
sim-console.log:71: E/flutter: [ERROR:flutter/lib/ui/ui_dart_state.cc(209)] Unhandled Exception: Location with the name "UTC" doesn't exist
sim-console.log:82: E/flutter: [ERROR:flutter/lib/ui/ui_dart_state.cc(209)] Unhandled Exception: SqliteException(3850): disk I/O error, disk I/O error (code 3850)   [x2 similar]
sim-console.log:84: #0      throwException (package:sqlite3/src/impl/exception.dart:34)   [x2 similar]
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:83: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:98: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:145: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:146: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:169: (libCoreFSCache.dylib) fopen failed for data file: errno = 2 (No such file or directory)   [x2 similar]
sim-applog.log:170: (libCoreFSCache.dylib) Errors found! Invalidating cache...   [x2 similar]
## smoothness (perf probe)
perf: before main(): launch command to process start 3 s, process start to main() 2.8 s (loading the program; ps gives whole seconds)
perf: probe on
perf: main thread busy 795 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < b.d < b.<init> < b.<init> < f.G < f.p < e.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard:456 < Droid.create:85 < Droid$12.run:279 < IosBackend.guard:171 < IosBackend$5.run:65632 < RunnableAsObjCBlockMarshaler.invoked:11 < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 1516 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < b.d < b.<init> < b.<init> < f.G < f.p < e.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard:456 < Droid.create:85 < Droid$12.run:279 < IosBackend.guard:171 < IosBackend$5.run:65632 < RunnableAsObjCBlockMarshaler.invoked:11 < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 2228 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < b.d < b.<init> < b.<init> < f.G < f.p < e.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard:456 < Droid.create:85 < Droid$12.run:279 < IosBackend.guard:171 < IosBackend$5.run:65632 < RunnableAsObjCBlockMarshaler.invoked:11 < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 2952 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < b.d < b.<init> < b.<init> < f.G < f.p < e.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard:456 < Droid.create:85 < Droid$12.run:279 < IosBackend.guard:171 < IosBackend$5.run:65632 < RunnableAsObjCBlockMarshaler.invoked:11 < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 3675 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < b.d < b.<init> < b.<init> < f.G < f.p < e.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard:456 < Droid.create:85 < Droid$12.run:279 < IosBackend.guard:171 < IosBackend$5.run:65632 < RunnableAsObjCBlockMarshaler.invoked:11 < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 4450 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < b.d < b.<init> < b.<init> < f.G < f.p < e.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard:456 < Droid.create:85 < Droid$12.run:279 < IosBackend.guard:171 < IosBackend$5.run:65632 < RunnableAsObjCBlockMarshaler.invoked:11 < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: warmed the main font in 137 ms (background, from main())
perf: first frame 16259 ms after launch, 10149 ms after main()
perf: startup (ms after main): app delegate 160, didFinishLaunching 490, native libraries 516, droid start 718, Application made 720, providers 720, Application.onCreate 730, window 754, MainActivity resumed 9980, MainActivity.onCreate 9981, first frame 10149
perf: stall 9039 ms = app code (taps, posts) 8882 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 2 ms), drawing 136 ms (8 views), other 19 ms
perf: 1 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 9039.0 ms, runtime work 0 us avg, 0 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 9039.0 ms, work max 0 us
perf: flat views 2, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 50 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 41.5 ms, runtime work 92 us avg, 196 us max | so far 2 s drawing, 5 stalls, 1 over 50 ms, longest 9039.0 ms, work max 196 us
perf: flat views 2, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: stall 61 ms = app code (taps, posts) 58 ms (inflating 0 ms, 0 layouts), frame pass 58 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 0 ms
perf: 57 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 61.8 ms, runtime work 1124 us avg, 58635 us max | so far 3 s drawing, 6 stalls, 2 over 50 ms, longest 9039.0 ms, work max 58635 us
perf: text input warmed in 116 ms
perf: stall 122 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 122 ms
perf: warmed fallback fonts in 1039 ms (background), each ms: 130 139 66 8 78 19 26 34 30 37 2 0 4 1 22 0 1 0
perf: startup at 15 s (ms after main): app delegate 160, didFinishLaunching 490, native libraries 516, droid start 718, Application made 720, providers 720, Application.onCreate 730, window 754, MainActivity resumed 9980, MainActivity.onCreate 9981, text input warmed 12287
perf: 32 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 243 us avg, 1072 us max | so far 4 s drawing, 8 stalls, 3 over 50 ms, longest 9039.0 ms, work max 58635 us
## last lines of the app's output
    at java.lang.Object.wait(Object.java:37)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:11624)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:34:14.527 wShorey[49772:137021] droid-thread: flutter-worker-1 TIMED_WAITING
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
2026-12-29 13:34:14.527 wShorey[49772:137021] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 13:34:14.527 wShorey[49772:137021] droid-thread: 1.ui RUNNABLE
2026-12-29 13:34:14.527 wShorey[49772:137021] droid-thread: path-provider-background-0 WAITING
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
2026-12-29 13:34:14.527 wShorey[49772:137021] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:3)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:293)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:34:14.527 Df wShorey[49772:2173d] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 13:34:14.527 Df wShorey[49772:2173d] droid-thread: 1.ui RUNNABLE
2026-12-29 13:34:14.527 Df wShorey[49772:2173d] droid-thread: path-provider-background-0 WAITING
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
2026-12-29 13:34:14.527 Df wShorey[49772:2173d] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:3)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:293)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
## where the time went
+0s start
+7s signed
+17s booted, home screen up
+21s installed
+26s launched
+66s watched 15s
+66s input tool ready
+82s steps done
+115s recording turned into GIF and contact sheet
+120s logs read, done
