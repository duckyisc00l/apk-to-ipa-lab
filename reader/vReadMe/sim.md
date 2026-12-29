SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.vreadme (vReadMe)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.vreadme: 39897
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
sim-console.log:26: droid-crash: Application.onCreate: java.lang.RuntimeException: java.io.FileNotFoundException: /Users/runner/Library/Developer/CoreSimulator/Devices/223EC9CF-EABB-42DE-BEB3-C4F77EDC478F/data/Containers/Bundle/Application/42478466-1F7E-42DE-875F-051F15A62363/vReadMe.app/droid: open failed: EISDIR (Is a directory)   [x2 similar]
sim-console.log:43: Caused by: java.io.FileNotFoundException: /Users/runner/Library/Developer/CoreSimulator/Devices/223EC9CF-EABB-42DE-BEB3-C4F77EDC478F/data/Containers/Bundle/Application/42478466-1F7E-42DE-875F-051F15A62363/vReadMe.app/droid: open failed: EISDIR (Is a directory)
sim-console.log:54: Caused by: libcore.io.ErrnoException: open failed: EISDIR (Is a directory)
sim-console.log:59: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:60: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:69: droid-crash: uncaught on DefaultDispatcher-worker-1: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:78: droid-crash: uncaught on DefaultDispatcher-worker-1 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:82: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:83: droid-crash: start io.loopstring.readme.MainActivity: java.lang.UnsatisfiedLinkError: Couldn't load react_featureflagsjni from loader java.lang.PathClassLoader[/Users/runner/Library/Developer/CoreSimulator/Devices/223EC9CF-EABB-42DE-BEB3-C4F77EDC478F/data/Containers/Bundle/Application/42478466-1F7E-42DE-875F-051F15A62363/vReadMe.app/lib/classes0.jar:/Users/runner/Library/Developer/CoreSimulator/De   [x2 similar]
sim-console.log:106: droid-crash: onResume: java.lang.NullPointerException   [x2 similar]
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:85: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:99: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:200: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:201: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 2.4 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: slow draw 114 ms in android.widget.TextView#ffffffff 0x0
perf: warmed the main font in 292 ms (background, from main())
perf: first frame 4931 ms after launch, 1295 ms after main()
perf: startup (ms after main): app delegate 218, didFinishLaunching 422, native libraries 654, droid start 769, Application made 772, providers 834, Application.onCreate 853, window 862, MainActivity.onCreate 1218, first frame 1295
perf: stall 90 ms = app code (taps, posts) 29 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 13 ms), drawing 137 ms (7 views), other 0 ms
perf: 2 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 90.5 ms, runtime work 7 us avg, 7 us max | so far 1 s drawing, 3 stalls, 1 over 50 ms, longest 90.5 ms, work max 7 us
perf: warmed fallback fonts in 577 ms (background), each ms: 57 59 16 13 3 11 0 1 7 3 1 1 0 0 0 1 0 0
perf: text input warmed in 37 ms
perf: startup at 15 s (ms after main): app delegate 218, didFinishLaunching 422, native libraries 654, droid start 769, Application made 772, providers 834, Application.onCreate 853, window 862, MainActivity.onCreate 1218, text input warmed 5924
## last lines of the app's output
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 10:58:14.216 vReadMe[39897:109750] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:213)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 10:58:14.216 vReadMe[39897:109750] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 10:58:14.217 vReadMe[39897:109750] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:277)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 10:58:14.220 vReadMe[39897:109750] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:197)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 10:58:14.221 vReadMe[39897:109750] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:277)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:207)
    at java.lang.Thread.run(Thread.java)
2026-12-29 10:58:14.221 vReadMe[39897:109750] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3268)
    at yj.run(Unknown Source)
2026-12-29 10:58:24.233 vReadMe[39897:109405] ax: check ok, 0 views hold painted text, 0 elements
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:277)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 10:58:14.118 Df vReadMe[39897:1acb6] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:197)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 10:58:14.121 Df vReadMe[39897:1acb6] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:277)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:207)
    at java.lang.Thread.run(Thread.java)
2026-12-29 10:58:14.121 Df vReadMe[39897:1acb6] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3268)
    at yj.run(Unknown Source)
2026-12-29 10:58:24.133 Df vReadMe[39897:1ab5d] ax: check ok, 0 views hold painted text, 0 elements
## where the time went
+0s start
+5s signed
+17s booted, home screen up
+22s installed
+26s launched
+49s watched 15s
+49s input tool ready
+60s steps done
+76s recording turned into GIF and contact sheet
+79s logs read, done
