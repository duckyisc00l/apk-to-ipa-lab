SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.vreadme (vReadMe)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
app launched with: -AppleLanguages (he) -AppleLocale he_IL
com.duckyisc00l.vreadme: 795
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: Read Me Offline | The app hit an error (Application.onCreate): java.lang.Runti | The app hit an error (start io.loopstring.readme.MainActivit
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:25: droid-crash: Application.onCreate: java.lang.RuntimeException: java.io.FileNotFoundException: /Users/runner/Library/Developer/CoreSimulator/Devices/223EC9CF-EABB-42DE-BEB3-C4F77EDC478F/data/Containers/Bundle/Application/DCF29251-BF02-477B-AAC1-C4105D6A28BB/vReadMe.app/droid: open failed: EISDIR (Is a directory)   [x2 similar]
sim-console.log:42: Caused by: java.io.FileNotFoundException: /Users/runner/Library/Developer/CoreSimulator/Devices/223EC9CF-EABB-42DE-BEB3-C4F77EDC478F/data/Containers/Bundle/Application/DCF29251-BF02-477B-AAC1-C4105D6A28BB/vReadMe.app/droid: open failed: EISDIR (Is a directory)
sim-console.log:53: Caused by: libcore.io.ErrnoException: open failed: EISDIR (Is a directory)
sim-console.log:59: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:60: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:69: droid-crash: uncaught on DefaultDispatcher-worker-1: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:78: droid-crash: uncaught on DefaultDispatcher-worker-1 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:80: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:81: droid-crash: start io.loopstring.readme.MainActivity: java.lang.UnsatisfiedLinkError: Couldn't load react_featureflagsjni from loader java.lang.PathClassLoader[/Users/runner/Library/Developer/CoreSimulator/Devices/223EC9CF-EABB-42DE-BEB3-C4F77EDC478F/data/Containers/Bundle/Application/DCF29251-BF02-477B-AAC1-C4105D6A28BB/vReadMe.app/lib/classes0.jar:/Users/runner/Library/Developer/CoreSimulator/De   [x2 similar]
sim-console.log:106: droid-crash: onResume: java.lang.NullPointerException   [x2 similar]
sim-applog.log:9: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:82: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:96: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:198: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:199: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 1.2 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: slow draw 163 ms in android.widget.TextView#ffffffff 0x0
perf: warmed the main font in 196 ms (background, from main())
perf: first frame 3391 ms after launch, 884 ms after main()
perf: startup (ms after main): app delegate 72, didFinishLaunching 215, native libraries 358, droid start 441, Application made 442, providers 468, Application.onCreate 478, window 485, MainActivity.onCreate 834, first frame 884
perf: stall 74 ms = app code (taps, posts) 36 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 9 ms), drawing 184 ms (7 views), other 0 ms
perf: 2 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 74.8 ms, runtime work 2 us avg, 2 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 74.8 ms, work max 2 us
perf: warmed fallback fonts in 467 ms (background), each ms: 17 7 2 1 5 3 2 7 1 9 1 0 0 0 0 1 0 6
perf: text input warmed in 30 ms
perf: startup at 15 s (ms after main): app delegate 72, didFinishLaunching 215, native libraries 358, droid start 441, Application made 442, providers 468, Application.onCreate 478, window 485, MainActivity.onCreate 834, text input warmed 5524
## last lines of the app's output
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3268)
    at yj.run(Unknown Source)
2026-12-29 11:15:14.653 vReadMe[795:256570] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:213)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:15:14.654 vReadMe[795:256570] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15296)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:15:14.659 vReadMe[795:256570] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 11:15:14.664 vReadMe[795:256570] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:277)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:207)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:15:14.665 vReadMe[795:256570] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:277)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:15:14.666 vReadMe[795:256570] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:197)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:15:24.674 vReadMe[795:256506] ax: check ok, 0 views hold painted text, 0 elements
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:15:14.558 Df vReadMe[795:3ea3a] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 11:15:14.562 Df vReadMe[795:3ea3a] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:277)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:207)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:15:14.565 Df vReadMe[795:3ea3a] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:277)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:15:14.566 Df vReadMe[795:3ea3a] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:197)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:15:24.574 Df vReadMe[795:3e9fa] ax: check ok, 0 views hold painted text, 0 elements
## where the time went
+0s start
+3s signed
+9s booted, home screen up
+11s installed
+13s launched
+35s watched 15s
+35s input tool ready
+46s steps done
+65s recording turned into GIF and contact sheet
+68s logs read, done
