SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.qparti (qParti)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.qparti: 13119
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: Parti
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-console.log:29: lx: dlsym kDartVmSnapshotData: not found
sim-console.log:30: lx: dlsym kDartVmSnapshotInstructions: not found
sim-console.log:31: lx: dlsym kDartIsolateSnapshotData: not found
sim-console.log:32: lx: dlsym kDartIsolateSnapshotInstructions: not found
sim-console.log:57: droid-missing: system service textservices   [x2 similar]
sim-applog.log:7: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:84: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:98: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:142: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:143: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:163: (libCoreFSCache.dylib) fopen failed for data file: errno = 2 (No such file or directory)   [x2 similar]
sim-applog.log:164: (libCoreFSCache.dylib) Errors found! Invalidating cache...   [x2 similar]
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 2.4 s (loading the program; ps gives whole seconds)
perf: probe on
perf: main thread busy 722 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < a.f < a.<init> < d.b < d.a < g.I < g.q < f.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard < Droid.create:285 < Droid$12.run:279 < IosBackend.guard < IosBackend$5.run:100 < RunnableAsObjCBlockMarshaler.invoked < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 1433 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < a.f < a.<init> < d.b < d.a < g.I < g.q < f.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard < Droid.create:285 < Droid$12.run:279 < IosBackend.guard < IosBackend$5.run:100 < RunnableAsObjCBlockMarshaler.invoked < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 2143 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < a.f < a.<init> < d.b < d.a < g.I < g.q < f.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard < Droid.create:285 < Droid$12.run:279 < IosBackend.guard < IosBackend$5.run:100 < RunnableAsObjCBlockMarshaler.invoked < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 2854 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < a.f < a.<init> < d.b < d.a < g.I < g.q < f.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard < Droid.create:285 < Droid$12.run:279 < IosBackend.guard < IosBackend$5.run:100 < RunnableAsObjCBlockMarshaler.invoked < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 3565 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < a.f < a.<init> < d.b < d.a < g.I < g.q < f.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard < Droid.create:285 < Droid$12.run:279 < IosBackend.guard < IosBackend$5.run:100 < RunnableAsObjCBlockMarshaler.invoked < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: main thread busy 4277 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < a.f < a.<init> < d.b < d.a < g.I < g.q < f.onCreate < Activity.performCreate:102 < Droid$13.run:301 < Droid.guard < Droid.create:285 < Droid$12.run:279 < IosBackend.guard < IosBackend$5.run:100 < RunnableAsObjCBlockMarshaler.invoked < UIApplication.main < UIApplication.main:437 < Main.main:116
perf: warmed the main font in 146 ms (background, from main())
perf: first frame 18005 ms after launch, 15022 ms after main()
perf: startup (ms after main): app delegate 263, didFinishLaunching 452, native libraries 492, droid start 694, Application made 695, providers 695, Application.onCreate 703, window 714, MainActivity resumed 14896, MainActivity.onCreate 14896, first frame 15022
perf: startup at 15 s (ms after main): app delegate 263, didFinishLaunching 452, native libraries 492, droid start 694, Application made 695, providers 695, Application.onCreate 703, window 714, MainActivity resumed 14896, MainActivity.onCreate 14896
perf: stall 14083 ms = app code (taps, posts) 13967 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 92 ms (7 views), other 23 ms
perf: 1 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 14083.7 ms, runtime work 0 us avg, 0 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 14083.7 ms, work max 0 us
perf: flat views 1, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 84 ms = app code (taps, posts) 71 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 12 ms
perf: stall 54 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 54 ms
perf: 48 frames, main thread stalls 6 over 16.7 ms, 2 over 50 ms, longest 84.2 ms, runtime work 63 us avg, 152 us max | so far 2 s drawing, 7 stalls, 3 over 50 ms, longest 14083.7 ms, work max 152 us
perf: 55 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 44.1 ms, runtime work 822 us avg, 41834 us max | so far 3 s drawing, 10 stalls, 3 over 50 ms, longest 14083.7 ms, work max 41834 us
perf: text input warmed in 75 ms
perf: stall 79 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 79 ms
perf: 2 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 79.1 ms, runtime work 12 us avg, 15 us max | so far 4 s drawing, 11 stalls, 4 over 50 ms, longest 14083.7 ms, work max 41834 us
perf: warmed fallback fonts in 716 ms (background), each ms: 107 84 28 8 13 17 0 6 7 30 1 2 4 0 0 1 2 0
## last lines of the app's output
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 15:06:16.140 qParti[13119:41467] droid-thread: Thread-14 RUNNABLE
2026-12-29 15:06:16.141 qParti[13119:41467] droid-thread: 1.ui RUNNABLE
2026-12-29 15:06:16.141 qParti[13119:41467] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:2)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:85)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 15:06:16.151 qParti[13119:41467] droid-thread: flutter-worker-0 TIMED_WAITING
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
2026-12-29 15:06:16.151 qParti[13119:41467] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 15:06:16.152 qParti[13119:41467] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 15:06:16.152 qParti[13119:41467] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
## app's system log (last lines, full in sim-applog.log)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:196)
    at java.util.concurrent.SynchronousQueue$TransferStack.awaitFulfill(SynchronousQueue.java)
    at java.util.concurrent.SynchronousQueue$TransferStack.transfer(SynchronousQueue.java:348)
    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:4992)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 15:06:16.151 Df qParti[13119:a1fb] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 15:06:16.152 Df qParti[13119:a1fb] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 15:06:16.152 Df qParti[13119:a1fb] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 15:06:17.528 A  qParti[13119:a1e3] (RunningBoardServices) didChangeInheritances
## where the time went
+0s start
+4s signed
+11s booted, home screen up
+15s installed
+18s launched
+56s watched 15s
+56s input tool ready
+70s steps done
+95s recording turned into GIF and contact sheet
+100s logs read, done
