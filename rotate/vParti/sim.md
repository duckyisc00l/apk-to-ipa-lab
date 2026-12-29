SUMMARY: PASS. launched, still running, crash reports 0, steps 2 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.vparti (vParti)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.vparti: 56838
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot up
ui up: Parti | LCM: 0 GCD: 1 #: 0 | 1 | Current divisor
rotate left
shot left
ui left: Parti | LCM: 0 GCD: 1 #: 0 | 1 | Current divisor
rotate portrait
shot back
ui back: Parti | LCM: 0 GCD: 1 #: 0 | 1 | Current divisor
after the steps: still running
fps: median 7, p10 4, best 7 over 2 seconds of motion (55 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:30: lx: dlsym kDartVmSnapshotData: not found
sim-console.log:31: lx: dlsym kDartVmSnapshotInstructions: not found
sim-console.log:32: lx: dlsym kDartIsolateSnapshotData: not found
sim-console.log:33: lx: dlsym kDartIsolateSnapshotInstructions: not found
sim-console.log:46: droid-missing: system service textservices   [x2 similar]
sim-applog.log:9: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:85: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:99: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:146: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:147: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 2.2 s (loading the program; ps gives whole seconds)
perf: probe on
perf: flat views 1, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 3447 ms after launch, 733 ms after main()
perf: startup (ms after main): app delegate 73, didFinishLaunching 229, native libraries 246, droid start 365, Application made 365, providers 365, Application.onCreate 373, window 384, MainActivity resumed 708, MainActivity.onCreate 708, first frame 733
perf: stall 131 ms = app code (taps, posts) 110 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 49 ms (7 views), other 0 ms
perf: warmed the main font in 45 ms (background, from main())
perf: 41 frames, main thread stalls 5 over 16.7 ms, 1 over 50 ms, longest 131.4 ms, runtime work 66 us avg, 200 us max | so far 1 s drawing, 5 stalls, 1 over 50 ms, longest 131.4 ms, work max 200 us
perf: 55 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.6 ms, runtime work 83 us avg, 845 us max | so far 2 s drawing, 5 stalls, 1 over 50 ms, longest 131.4 ms, work max 845 us
perf: 17 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.4 ms, runtime work 1051 us avg, 17183 us max | so far 3 s drawing, 6 stalls, 1 over 50 ms, longest 131.4 ms, work max 17183 us
perf: warmed fallback fonts in 435 ms (background), each ms: 14 4 1 2 0 2 0 1 11 1 0 1 0 0 0 0 0 0
perf: text input warmed in 20 ms
perf: startup at 15 s (ms after main): app delegate 73, didFinishLaunching 229, native libraries 246, droid start 365, Application made 365, providers 365, Application.onCreate 373, window 384, MainActivity resumed 708, MainActivity.onCreate 708, text input warmed 5414
## last lines of the app's output
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:65653)
2026-12-29 11:31:49.626 vParti[56838:392278] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:207)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 11:31:49.626 vParti[56838:392278] droid-thread: flutter-worker-0 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:196)
    at java.util.concurrent.SynchronousQueue$TransferStack.awaitFulfill(SynchronousQueue.java)
    at java.util.concurrent.SynchronousQueue$TransferStack.transfer(SynchronousQueue.java:348)
    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:5006)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:66661)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 11:31:49.626 vParti[56838:392278] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:2)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:37)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 11:31:49.626 vParti[56838:392278] droid-thread: 1.raster RUNNABLE
2026-12-29 11:31:57.217 vParti[56838:392216] lab-rotate: asked for 1 left
I/lx: EGL: window surface 1334x750, framebuffer complete (0x8cd5)
2026-12-29 11:31:57.382 vParti[56838:392216] droid: content frame 0,0 667x375 of 667x375 points
I/lx: EGL: frame 1 shown (1334x750), middle pixel 252,253,246,255
2026-12-29 11:31:59.661 vParti[56838:392216] ax: check ok, 0 views hold painted text, 0 elements
2026-12-29 11:32:06.211 vParti[56838:392216] lab-rotate: asked for 2 portrait
I/lx: EGL: window surface 750x1334, framebuffer complete (0x8cd5)
2026-12-29 11:32:06.326 vParti[56838:392216] droid: content frame 0,0 375x667 of 375x667 points
I/lx: EGL: window surface 750x1294, framebuffer complete (0x8cd5)
2026-12-29 11:32:06.346 vParti[56838:392216] droid: content frame 0,20 375x647 of 375x667 points
I/lx: EGL: frame 1 shown (750x1294), middle pixel 239,245,234,255
## app's system log (last lines, full in sim-applog.log)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 11:31:49.526 Df vParti[56838:5fc56] droid-thread: 1.raster RUNNABLE
2026-12-29 11:31:57.116 Df vParti[56838:5fc18] [com.apple.UIKit:Orientation] <UIWindowScene: 0x10a822080> (5DA469DA-6CE3-4C7C-B2A9-9656446F1BC5) Scene updated orientation preferences: ( Pu ) -> ( Pu Ll Lr )
2026-12-29 11:31:57.117 Df vParti[56838:5fc18] (labrotate.dylib) lab-rotate: asked for 1 left
2026-12-29 11:31:57.119 Df vParti[56838:5fc18] [com.apple.FrontBoard:SceneClient] [(FBSceneManager):sceneID:com.duckyisc00l.vparti-default] Sending action(s) in update: <_UIOrientationRequestAction: 0xde060000>
2026-12-29 11:31:57.257 Df vParti[56838:5fc18] [com.apple.runningboard:connection] Creating side-channel connection to com.apple.runningboard
2026-12-29 11:31:57.257 Df vParti[56838:5fc18] [com.apple.xpc:connection] [0x10a839c70] activating connection: mach=true listener=false peer=false name=com.apple.runningboard
2026-12-29 11:31:57.258 Df vParti[56838:5fc18] [com.apple.runningboard:process] Hit the server for a process handle 1fb15b0a0000de06 that resolved to: [app<com.duckyisc00l.vparti((null))>:56838]
2026-12-29 11:31:57.259 Df vParti[56838:5fc18] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.vparti-default  persistentID: 5DA469DA-6CE3-4C7C-B2A9-9656446F1BC5
2026-12-29 11:31:57.260 Df vParti[56838:5fc18] [com.apple.UIKit:Orientation] <UIWindowScene: 0x10a822080> (5DA469DA-6CE3-4C7C-B2A9-9656446F1BC5) Scene will change interface orientation: landscapeLeft (4)
2026-12-29 11:31:57.261 Df vParti[56838:5fc18] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x10a822080> (5DA469DA-6CE3-4C7C-B2A9-9656446F1BC5)
2026-12-29 11:31:57.282 Df vParti[56838:5fc18] droid: content frame 0,0 667x375 of 667x375 points
2026-12-29 11:31:57.289 Df vParti[56838:5fc18] [com.apple.UIKit:InterfaceStyle] Should send trait collection or coordinate space update, interface style 1 -> 1, <UIWindowScene: 0x10a822080> (5DA469DA-6CE3-4C7C-B2A9-9656446F1BC5)
2026-12-29 11:31:57.395 Df vParti[56838:5fc18] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.vparti-default  persistentID: 5DA469DA-6CE3-4C7C-B2A9-9656446F1BC5
2026-12-29 11:31:59.561 Df vParti[56838:5fc18] ax: check ok, 0 views hold painted text, 0 elements
2026-12-29 11:32:06.110 Df vParti[56838:5fc18] (labrotate.dylib) lab-rotate: asked for 2 portrait
2026-12-29 11:32:06.111 Df vParti[56838:5fc18] [com.apple.FrontBoard:SceneClient] [(FBSceneManager):sceneID:com.duckyisc00l.vparti-default] Sending action(s) in update: <_UIOrientationRequestAction: 0xde060001>
2026-12-29 11:32:06.213 Df vParti[56838:5fc18] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.vparti-default  persistentID: 5DA469DA-6CE3-4C7C-B2A9-9656446F1BC5
2026-12-29 11:32:06.213 Df vParti[56838:5fc18] [com.apple.UIKit:Orientation] <UIWindowScene: 0x10a822080> (5DA469DA-6CE3-4C7C-B2A9-9656446F1BC5) Scene will change interface orientation: portrait (1)
2026-12-29 11:32:06.214 Df vParti[56838:5fc18] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x10a822080> (5DA469DA-6CE3-4C7C-B2A9-9656446F1BC5)
2026-12-29 11:32:06.226 Df vParti[56838:5fc18] droid: content frame 0,0 375x667 of 375x667 points
2026-12-29 11:32:06.227 Df vParti[56838:5fc18] [com.apple.UIKit:InterfaceStyle] Should send trait collection or coordinate space update, interface style 1 -> 1, <UIWindowScene: 0x10a822080> (5DA469DA-6CE3-4C7C-B2A9-9656446F1BC5)
2026-12-29 11:32:06.243 Df vParti[56838:5fc18] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.vparti-default  persistentID: 5DA469DA-6CE3-4C7C-B2A9-9656446F1BC5
2026-12-29 11:32:06.246 Df vParti[56838:5fc18] droid: content frame 0,20 375x647 of 375x667 points
## where the time went
+0s start
+10s signed
+14s booted, home screen up
+16s installed
+17s launched
+36s watched 15s
+36s input tool ready
+66s steps done
+87s recording turned into GIF and contact sheet
+89s logs read, done
