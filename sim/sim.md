SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.flobsters (fLobsters)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.flobsters: 11012
launched (try 1)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:12: droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: Couldn't load flutter from loader java.lang.PathClassLoader[/Users/runner/Library/Developer/CoreSimulator/Devices/F852F897-E237-4900-A00E-504F5C61EED1/data/Containers/Bundle/Application/3DCB9442-9826-4790-BBB5-07063ACECFDF/fLobsters.app/lib/classes0.jar:/Users/runner/Library/Developer/CoreSimulator/Devices/F852F897-E237-4900-A00E-5   [x2 similar]
sim-console.log:40: droid-crash: start com.example.lobstersapp.MainActivity: java.lang.UnsatisfiedLinkError: io.flutter.view.FlutterMain.nativeInit(Landroid/content/Context;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V   [x2 similar]
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x8 similar]
sim-applog.log:4: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:7: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x3 similar]
sim-applog.log:9: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:12: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x5 similar]
sim-applog.log:13: [com.apple.runningboard:process] <compose failure [shared UUID]>
sim-applog.log:21: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:23: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:24: [com.apple.FrontBoard:SceneExtension] <compose failure [shared UUID]>   [x41 similar]
sim-applog.log:29: [com.apple.FrontBoard:Common] <compose failure [shared UUID]>   [x8 similar]
sim-applog.log:37: [com.apple.runningboard:general] <compose failure [shared UUID]>
sim-applog.log:62: [com.apple.dt.xctest:Default] <compose failure [shared UUID]>   [x4 similar]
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
perf: slow draw 359 ms in android.widget.TextView#ffffffff 0x0
perf: warmed the main font in 249 ms (background, from main())
perf: first frame 8797 ms after launch, 1472 ms after main()
perf: stall 400 ms = app code (taps, posts) 32 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 13 ms), drawing 380 ms (7 views), other 0 ms
perf: 11 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 400.4 ms, runtime work 191 us avg, 1622 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 400.4 ms, work max 1622 us
perf: text input warmed in 43 ms
perf: warmed fallback fonts in 716 ms (background), each ms: 116 118 16 8 5 17 0 1 1 18 4 2 7 7 1 0 0 0
## last lines of the app's output
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:2092)
    at java.lang.Thread.run(Thread.java:21732)
2026-12-28 15:32:49.241 fLobsters[11012:40546] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:65636)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:2)
    at java.lang.Thread.run(Thread.java:21732)
2026-12-28 15:32:49.242 fLobsters[11012:40546] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:213)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:21732)
2026-12-28 15:32:49.243 fLobsters[11012:40546] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java)
2026-12-28 15:32:49.243 fLobsters[11012:40546] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:84975174)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java:21732)
2026-12-28 15:32:49.243 fLobsters[11012:40546] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java:21732)
2026-12-28 15:32:49.243 fLobsters[11012:40546] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:207)
    at java.lang.Thread.run(Thread.java:21732)
## app's system log (last lines, full in sim-applog.log)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:213)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:21732)
2026-12-28 15:32:49.041 Df fLobsters[11012:9e62] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java)
2026-12-28 15:32:49.041 Df fLobsters[11012:9e62] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:84975174)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java:21732)
2026-12-28 15:32:49.042 Df fLobsters[11012:9e62] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java:21732)
2026-12-28 15:32:49.042 Df fLobsters[11012:9e62] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:207)
    at java.lang.Thread.run(Thread.java:21732)
## where the time went
+0s start
+1s simulator booted by prep.sh
+4s signed
+4s booted, home screen up
+7s installed
+10s launched
+69s watched 45s
+73s logs read, done
### prep.sh (background, from job start)
[+5s] simulator F852F897-E237-4900-A00E-504F5C61EED1: booting
[+5s] AXe ready: v2.4.1
[+300s] Pillow ready
[+302s] simulator booted
[+306s] frames.swift compile failed (run.sh uses 'swift' instead)
[+365s] fps.swift compiled
[+365s] all ready
