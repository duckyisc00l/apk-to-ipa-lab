SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.fworktime (fWorkTime)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.fworktime: 7018
launched (try 1)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:5: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:6: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:8: droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: Couldn't load flutter from loader java.lang.PathClassLoader[/Users/runner/Library/Developer/CoreSimulator/Devices/F852F897-E237-4900-A00E-504F5C61EED1/data/Containers/Bundle/Application/ED3C790E-23E6-42AF-A6C4-504074C7F6E5/fWorkTime.app/lib/classes0.jar:/Users/runner/Library/Developer/CoreSimulator/Devices/F852F897-E237-4900-A00E-5   [x2 similar]
sim-console.log:42: droid-crash: start com.androidfromfrankfurt.workingtimealert.MainActivity: java.lang.UnsatisfiedLinkError: io.flutter.view.FlutterMain.nativeInit(Landroid/content/Context;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V   [x2 similar]
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x8 similar]
sim-applog.log:4: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:6: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x3 similar]
sim-applog.log:9: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:10: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:12: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x5 similar]
sim-applog.log:13: [com.apple.runningboard:process] <compose failure [shared UUID]>
sim-applog.log:15: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:20: [com.apple.FrontBoard:Common] <compose failure [shared UUID]>   [x8 similar]
sim-applog.log:26: [com.apple.runningboard:general] <compose failure [shared UUID]>
sim-applog.log:29: [com.apple.FrontBoard:SceneExtension] <compose failure [shared UUID]>   [x41 similar]
sim-applog.log:40: [com.apple.dt.xctest:Default] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:70: [com.apple.app_launch_measurement:ApplicationLaunch] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:71: [com.apple.UIKit:UIScreen] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:73: [com.apple.Accessibility:AXSupportCommon] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:80: [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>   [x45 similar]
sim-applog.log:83: [com.apple.UIKit:HomeAffordanceObservation] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:84: [com.apple.BacklightServices:scenes] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:86: [com.apple.UIKit:EventDeferring] <compose failure [shared UUID]>   [x7 similar]
sim-applog.log:87: [com.apple.GenerativeModels:availability] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:93: [com.apple.BackBoard:EventDelivery] <compose failure [shared UUID]>   [x26 similar]
... and 17 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: slow draw 339 ms in android.widget.TextView#ffffffff 0x0
perf: first frame 9755 ms after launch, 2140 ms after main()
perf: stall 525 ms = app code (taps, posts) 351 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 10 ms), drawing 366 ms (7 views), other 0 ms
perf: warmed the main font in 759 ms (background, from main())
perf: 10 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 525.5 ms, runtime work 89 us avg, 530 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 525.5 ms, work max 530 us
perf: text input warmed in 107 ms
perf: stall 115 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 115 ms
perf: warmed fallback fonts in 1423 ms (background), each ms: 216 467 29 21 7 33 1 15 1 15 10 46 3 12 57 0 0 0
## last lines of the app's output
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:84975174)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java:21732)
2026-12-28 15:30:36.424 fWorkTime[7018:29086] droid-thread: pool-1-thread-1 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java)
    at java.util.concurrent.SynchronousQueue$TransferStack.awaitFulfill(SynchronousQueue.java:426)
    at java.util.concurrent.SynchronousQueue$TransferStack.transfer(SynchronousQueue.java)
    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:910)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:2092)
    at java.lang.Thread.run(Thread.java:21732)
2026-12-28 15:30:36.430 fWorkTime[7018:29086] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:85)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:21732)
2026-12-28 15:30:36.437 fWorkTime[7018:29086] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java:21732)
2026-12-28 15:30:36.438 fWorkTime[7018:29086] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:207)
    at java.lang.Thread.run(Thread.java:21732)
2026-12-28 15:30:36.438 fWorkTime[7018:29086] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:113)
## app's system log (last lines, full in sim-applog.log)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:2092)
    at java.lang.Thread.run(Thread.java:21732)
2026-12-28 15:30:36.224 Df fWorkTime[7018:719e] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:85)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:21732)
2026-12-28 15:30:36.235 Df fWorkTime[7018:719e] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java:21732)
2026-12-28 15:30:36.236 Df fWorkTime[7018:719e] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:207)
    at java.lang.Thread.run(Thread.java:21732)
2026-12-28 15:30:36.236 Df fWorkTime[7018:719e] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:113)
## where the time went
+0s start
+0s simulator booted by prep.sh
+3s signed
+3s booted, home screen up
+10s installed
+18s launched
+111s watched 45s
+115s logs read, done
### prep.sh (background, from job start)
[+5s] simulator F852F897-E237-4900-A00E-504F5C61EED1: booting
[+5s] AXe ready: v2.4.1
[+300s] Pillow ready
[+302s] simulator booted
[+306s] frames.swift compile failed (run.sh uses 'swift' instead)
[+365s] fps.swift compiled
[+365s] all ready
