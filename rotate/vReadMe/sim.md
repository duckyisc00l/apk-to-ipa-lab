SUMMARY: PASS. launched, still running, crash reports 0, steps 2 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.vreadme (vReadMe)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.vreadme: 61612
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot up
ui up: Read Me Offline | The app hit an error (Application.onCreate): java.lang.Runti | The app hit an error (start io.loopstring.readme.MainActivit
rotate left
shot left
ui left: Read Me Offline | The app hit an error (Application.onCreate): java.lang.Runti | The app hit an error (start io.loopstring.readme.MainActivit
rotate portrait
shot back
ui back: Read Me Offline | The app hit an error (Application.onCreate): java.lang.Runti | The app hit an error (start io.loopstring.readme.MainActivit
after the steps: still running
fps: median 17, p10 15, best 17 over 2 seconds of motion (50 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:26: droid-crash: Application.onCreate: java.lang.RuntimeException: java.io.FileNotFoundException: /Users/runner/Library/Developer/CoreSimulator/Devices/223EC9CF-EABB-42DE-BEB3-C4F77EDC478F/data/Containers/Bundle/Application/1DAE6DBC-FFE7-4282-AD1C-68072EBEB56A/vReadMe.app/droid: open failed: EISDIR (Is a directory)   [x2 similar]
sim-console.log:43: Caused by: java.io.FileNotFoundException: /Users/runner/Library/Developer/CoreSimulator/Devices/223EC9CF-EABB-42DE-BEB3-C4F77EDC478F/data/Containers/Bundle/Application/1DAE6DBC-FFE7-4282-AD1C-68072EBEB56A/vReadMe.app/droid: open failed: EISDIR (Is a directory)
sim-console.log:54: Caused by: libcore.io.ErrnoException: open failed: EISDIR (Is a directory)
sim-console.log:59: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:60: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:69: droid-crash: uncaught on DefaultDispatcher-worker-1: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:78: droid-crash: uncaught on DefaultDispatcher-worker-1 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:81: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:82: droid-crash: start io.loopstring.readme.MainActivity: java.lang.UnsatisfiedLinkError: Couldn't load react_featureflagsjni from loader java.lang.PathClassLoader[/Users/runner/Library/Developer/CoreSimulator/Devices/223EC9CF-EABB-42DE-BEB3-C4F77EDC478F/data/Containers/Bundle/Application/1DAE6DBC-FFE7-4282-AD1C-68072EBEB56A/vReadMe.app/lib/classes0.jar:/Users/runner/Library/Developer/CoreSimulator/De   [x2 similar]
sim-console.log:106: droid-crash: onResume: java.lang.NullPointerException   [x2 similar]
sim-console.log:170: droid-crash: onConfigurationChanged: java.lang.NullPointerException   [x2 similar]
sim-console.log:185: droid-crash: onConfigurationChanged (again, x2): java.lang.NullPointerException   [x4 similar]
sim-applog.log:11: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:85: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:98: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:196: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:197: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 1.7 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: slow draw 114 ms in android.widget.TextView#ffffffff 0x0
perf: warmed the main font in 167 ms (background, from main())
perf: first frame 2831 ms after launch, 755 ms after main()
perf: startup (ms after main): app delegate 59, didFinishLaunching 209, native libraries 347, droid start 418, Application made 419, providers 441, Application.onCreate 450, window 462, MainActivity.onCreate 736, first frame 755
perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 20 ms (5 views), other 30 ms
perf: 2 frames, main thread stalls 8 over 16.7 ms, 1 over 50 ms, longest 51.8 ms, runtime work 1 us avg, 1 us max | so far 1 s drawing, 8 stalls, 1 over 50 ms, longest 51.8 ms, work max 1 us
perf: warmed fallback fonts in 424 ms (background), each ms: 11 1 4 4 0 1 0 0 0 3 0 1 0 0 0 0 1 0
perf: text input warmed in 32 ms
perf: startup at 15 s (ms after main): app delegate 59, didFinishLaunching 209, native libraries 347, droid start 418, Application made 419, providers 441, Application.onCreate 450, window 462, MainActivity.onCreate 736, text input warmed 5501
## last lines of the app's output
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:33:42.204 vReadMe[61612:403716] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15296)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:33:42.204 vReadMe[61612:403716] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:197)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:33:42.204 vReadMe[61612:403716] droid-thread: FinalizerWatchdogDaemon TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.sleepFor(Daemons.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForFinalization(Daemons.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:213)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:33:42.204 vReadMe[61612:403716] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:277)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:33:42.205 vReadMe[61612:403716] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 11:33:42.205 vReadMe[61612:403716] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3268)
    at yj.run(Unknown Source)
## app's system log (last lines, full in sim-applog.log)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:33:42.104 Df vReadMe[61612:62904] droid-thread: FinalizerWatchdogDaemon TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.sleepFor(Daemons.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForFinalization(Daemons.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:213)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:33:42.104 Df vReadMe[61612:62904] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:277)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:33:42.105 Df vReadMe[61612:62904] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 11:33:42.105 Df vReadMe[61612:62904] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3268)
    at yj.run(Unknown Source)
## where the time went
+0s start
+2s signed
+6s booted, home screen up
+8s installed
+10s launched
+30s watched 15s
+30s input tool ready
+59s steps done
+80s recording turned into GIF and contact sheet
+82s logs read, done
