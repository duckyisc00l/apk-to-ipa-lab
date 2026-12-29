SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.fkakuro (fKakuro)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.fkakuro: 18422
launched (try 1)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:27: lx: dlsym AHardwareBuffer_getId: not found   [x2 similar]
sim-console.log:29: lx: dlsym ASurfaceControl_createFromWindow: not found   [x2 similar]
sim-console.log:31: lx: dlsym ASurfaceControl_release: not found   [x2 similar]
sim-console.log:33: lx: dlsym ASurfaceTransaction_apply: not found   [x2 similar]
sim-console.log:35: lx: dlsym ASurfaceTransaction_create: not found   [x2 similar]
sim-console.log:37: lx: dlsym ASurfaceTransaction_delete: not found   [x2 similar]
sim-console.log:39: lx: dlsym ASurfaceTransaction_reparent: not found   [x2 similar]
sim-console.log:41: lx: dlsym ASurfaceTransaction_setBuffer: not found   [x2 similar]
sim-console.log:43: lx: dlsym ASurfaceTransaction_setColor: not found   [x2 similar]
sim-console.log:45: lx: dlsym ASurfaceTransaction_setOnComplete: not found   [x2 similar]
sim-console.log:47: lx: dlsym ASurfaceTransactionStats_getPreviousReleaseFenceFd: not found   [x2 similar]
sim-console.log:49: lx: dlsym ASurfaceTransaction_fromJava: not found   [x2 similar]
sim-console.log:55: D/skia: [SkFontMgr Android Parser] '/product/etc/fonts_customization.xml' could not be opened
sim-console.log:94: droid-missing: system service textservices   [x2 similar]
sim-console.log:103: droid-missing: android.view.WindowInsets.getRoundedCorner()   [x2 similar]
sim-applog.log:7: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:92: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:111: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:150: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:154: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:155: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:173: (libCoreFSCache.dylib) fopen failed for data file: errno = 2 (No such file or directory)   [x2 similar]
sim-applog.log:224: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
## smoothness (perf probe)
perf: before main(): launch command to process start 6 s, process start to main() 2.2 s (loading the program; ps gives whole seconds)
perf: probe on
perf: main thread busy 769 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < z6.<init> < g7.a < t6.onCreate < Activity.performCreate:102 < Droid$11.run:247 < Droid.guard:402 < Droid.create:231 < Droid$10.run:225 < IosBackend.guard:139 < IosBackend$3.run:85 < RunnableAsObjCBlockMarshaler.invoked < UIApplication.main < UIApplication.main:437 < Main.main:117
perf: main thread busy 1500 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < z6.<init> < g7.a < t6.onCreate < Activity.performCreate:102 < Droid$11.run:247 < Droid.guard:402 < Droid.create:231 < Droid$10.run:225 < IosBackend.guard:139 < IosBackend$3.run:85 < RunnableAsObjCBlockMarshaler.invoked < UIApplication.main < UIApplication.main:437 < Main.main:117
perf: main thread busy 2222 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < z6.<init> < g7.a < t6.onCreate < Activity.performCreate:102 < Droid$11.run:247 < Droid.guard:402 < Droid.create:231 < Droid$10.run:225 < IosBackend.guard:139 < IosBackend$3.run:85 < RunnableAsObjCBlockMarshaler.invoked < UIApplication.main < UIApplication.main:437 < Main.main:117
perf: main thread busy 2942 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < z6.<init> < g7.a < t6.onCreate < Activity.performCreate:102 < Droid$11.run:247 < Droid.guard:402 < Droid.create:231 < Droid$10.run:225 < IosBackend.guard:139 < IosBackend$3.run:85 < RunnableAsObjCBlockMarshaler.invoked < UIApplication.main < UIApplication.main:437 < Main.main:117
perf: main thread busy 3663 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < z6.<init> < g7.a < t6.onCreate < Activity.performCreate:102 < Droid$11.run:247 < Droid.guard:402 < Droid.create:231 < Droid$10.run:225 < IosBackend.guard:139 < IosBackend$3.run:85 < RunnableAsObjCBlockMarshaler.invoked < UIApplication.main < UIApplication.main:437 < Main.main:117
perf: main thread busy 4380 ms, at: FlutterJNI.nativeAttach < FlutterJNI.performNativeAttach < FlutterJNI.attachToNative < z6.<init> < g7.a < t6.onCreate < Activity.performCreate:102 < Droid$11.run:247 < Droid.guard:402 < Droid.create:231 < Droid$10.run:225 < IosBackend.guard:139 < IosBackend$3.run:85 < RunnableAsObjCBlockMarshaler.invoked < UIApplication.main < UIApplication.main:437 < Main.main:117
perf: first frame 25529 ms after launch, 17410 ms after main()
perf: startup (ms after main): app delegate 1287, didFinishLaunching 2168, native libraries 2208, droid start 2858, Application made 2859, providers 2883, Application.onCreate 2905, window 2940, MainActivity resumed 17330, MainActivity.onCreate 17330, first frame 17410
perf: startup at 15 s (ms after main): app delegate 1287, didFinishLaunching 2168, native libraries 2208, droid start 2858, Application made 2859, providers 2883, Application.onCreate 2905, window 2940, MainActivity resumed 17330, MainActivity.onCreate 17330
perf: stall 14289 ms = app code (taps, posts) 14205 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 119 ms (7 views), other 0 ms
perf: 1 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 14289.5 ms, runtime work 0 us avg, 0 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 14289.5 ms, work max 0 us
perf: flat views 1, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 67 ms = app code (taps, posts) 4 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 62 ms
perf: warmed the main font in 645 ms (background, from main())
perf: 9 frames, main thread stalls 4 over 16.7 ms, 1 over 50 ms, longest 67.2 ms, runtime work 3088 us avg, 27645 us max | so far 2 s drawing, 5 stalls, 2 over 50 ms, longest 14289.5 ms, work max 27645 us
perf: text input warmed in 41 ms
perf: warmed fallback fonts in 608 ms (background), each ms: 85 43 9 18 4 9 0 7 5 8 1 2 2 1 1 0 2 0
## last lines of the app's output
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 14:19:50.088 fKakuro[18422:54494] droid-thread: flutter-worker-0 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:196)
    at java.util.concurrent.SynchronousQueue$TransferStack.awaitFulfill(SynchronousQueue.java:426)
    at java.util.concurrent.SynchronousQueue$TransferStack.transfer(SynchronousQueue.java)
    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:5006)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 14:19:50.088 fKakuro[18422:54494] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:53)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 14:19:50.089 fKakuro[18422:54494] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 14:19:50.089 fKakuro[18422:54494] droid-thread: Thread-13 RUNNABLE
2026-12-29 14:19:50.089 fKakuro[18422:54494] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:213)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:7375)
    at java.lang.Thread.run(Thread.java)
2026-12-29 14:19:50.090 fKakuro[18422:54494] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:5)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:65581)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:53)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
## app's system log (last lines, full in sim-applog.log)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 14:19:20.076 Df fKakuro[18422:d4de] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 14:19:20.076 Df fKakuro[18422:d4de] droid-thread: Thread-13 RUNNABLE
2026-12-29 14:19:20.076 Df fKakuro[18422:d4de] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:213)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:7375)
    at java.lang.Thread.run(Thread.java)
2026-12-29 14:19:20.076 Df fKakuro[18422:d4de] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:5)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:65581)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:53)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 14:19:20.453 Df fKakuro[18422:dd37] D/ProfileInstaller: Installing profile for com.sidhant.kakuro
2026-12-29 14:19:42.097 Df fKakuro[18422:d19f] ax: check ok, 0 views hold painted text, 0 elements
## where the time went
+0s start
+0s simulator booted by prep.sh
+3s signed
+3s booted, home screen up
+16s installed
+26s launched
+77s watched 45s
+80s logs read, done
### prep.sh (background, from job start)
[+3s] AXe ready: v2.4.1
[+10s] Pillow ready
[+18s] frames.swift compiled
[+20s] fps.swift compiled
[+29s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+129s] simulator booted
[+129s] all ready
