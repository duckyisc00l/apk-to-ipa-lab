SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.vreadme (vReadMe)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
app launched with: -AppleLanguages (ar) -AppleLocale ar_SA
com.duckyisc00l.vreadme: 68018
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: Read Me Offline | The app hit an error (Application.onCreate): java.lang.Runti | The app hit an error (start io.loopstring.readme.MainActivit
after the steps: still running
fps: no motion seen (2 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:26: droid-crash: Application.onCreate: java.lang.RuntimeException: java.io.FileNotFoundException: /Users/runner/Library/Developer/CoreSimulator/Devices/223EC9CF-EABB-42DE-BEB3-C4F77EDC478F/data/Containers/Bundle/Application/C602474B-BAEA-4CB5-AA4A-1D5BCAB64662/vReadMe.app/droid: open failed: EISDIR (Is a directory)   [x2 similar]
sim-console.log:43: Caused by: java.io.FileNotFoundException: /Users/runner/Library/Developer/CoreSimulator/Devices/223EC9CF-EABB-42DE-BEB3-C4F77EDC478F/data/Containers/Bundle/Application/C602474B-BAEA-4CB5-AA4A-1D5BCAB64662/vReadMe.app/droid: open failed: EISDIR (Is a directory)
sim-console.log:54: Caused by: libcore.io.ErrnoException: open failed: EISDIR (Is a directory)
sim-console.log:59: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:60: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:69: droid-crash: uncaught on DefaultDispatcher-worker-1: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:78: droid-crash: uncaught on DefaultDispatcher-worker-1 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:82: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:83: droid-crash: start io.loopstring.readme.MainActivity: java.lang.UnsatisfiedLinkError: Couldn't load react_featureflagsjni from loader java.lang.PathClassLoader[/Users/runner/Library/Developer/CoreSimulator/Devices/223EC9CF-EABB-42DE-BEB3-C4F77EDC478F/data/Containers/Bundle/Application/C602474B-BAEA-4CB5-AA4A-1D5BCAB64662/vReadMe.app/lib/classes0.jar:/Users/runner/Library/Developer/CoreSimulator/De   [x2 similar]
sim-console.log:105: droid-crash: onResume: java.lang.NullPointerException   [x2 similar]
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:83: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:97: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:200: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:201: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 1.8 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: slow draw 200 ms in android.widget.TextView#ffffffff 0x0
perf: first frame 3120 ms after launch, 1049 ms after main()
perf: startup (ms after main): app delegate 72, didFinishLaunching 220, native libraries 404, droid start 511, Application made 516, providers 560, Application.onCreate 583, window 595, MainActivity.onCreate 987, first frame 1049
perf: stall 67 ms = app code (taps, posts) 20 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 12 ms), drawing 221 ms (7 views), other 0 ms
perf: warmed the main font in 221 ms (background, from main())
perf: 2 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 67.8 ms, runtime work 6 us avg, 6 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 67.8 ms, work max 6 us
perf: warmed fallback fonts in 657 ms (background), each ms: 105 75 39 8 3 12 1 2 2 4 0 0 1 1 0 3 0 0
perf: text input warmed in 33 ms
perf: startup at 15 s (ms after main): app delegate 72, didFinishLaunching 220, native libraries 404, droid start 511, Application made 516, providers 560, Application.onCreate 583, window 595, MainActivity.onCreate 987, text input warmed 5639
perf: stall 68 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 68 ms
## last lines of the app's output
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:197)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:06:02.479 vReadMe[68018:178831] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3268)
    at yj.run(Unknown Source)
2026-12-29 11:06:02.479 vReadMe[68018:178831] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:213)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:06:02.479 vReadMe[68018:178831] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 11:06:02.480 vReadMe[68018:178831] droid-thread: FinalizerWatchdogDaemon TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.sleepFor(Daemons.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForFinalization(Daemons.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:213)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:06:02.480 vReadMe[68018:178831] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:277)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:06:02.486 vReadMe[68018:178831] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15296)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:06:02.379 Df vReadMe[68018:2ba8f] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 11:06:02.380 Df vReadMe[68018:2ba8f] droid-thread: FinalizerWatchdogDaemon TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.sleepFor(Daemons.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForFinalization(Daemons.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:213)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:06:02.380 Df vReadMe[68018:2ba8f] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:277)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:06:02.382 Df vReadMe[68018:2ba8f] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15296)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
## where the time went
+0s start
+3s signed
+8s booted, home screen up
+10s installed
+11s launched
+30s watched 15s
+30s input tool ready
+39s steps done
+55s recording turned into GIF and contact sheet
+57s logs read, done
