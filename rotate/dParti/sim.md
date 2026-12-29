SUMMARY: PASS. launched, still running, crash reports 0, steps 2 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dparti (dParti)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.dparti: 71536
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot up
ui up: Parti
rotate left
shot left
ui left: Parti
rotate portrait
shot back
ui back: Parti
after the steps: still running
fps: median 15, p10 5, best 32 over 4 seconds of motion (114 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:27: lx: dlsym kDartVmSnapshotData: not found
sim-console.log:28: lx: dlsym kDartVmSnapshotInstructions: not found
sim-console.log:29: lx: dlsym kDartIsolateSnapshotData: not found
sim-console.log:30: lx: dlsym kDartIsolateSnapshotInstructions: not found
sim-console.log:43: droid-missing: system service textservices   [x2 similar]
sim-console.log:65: objc[71536]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x1142e4310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:84: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:98: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:143: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:144: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 2.0 s (loading the program; ps gives whole seconds)
perf: probe on
perf: flat views 1, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 2845 ms after launch, 859 ms after main()
perf: startup (ms after main): app delegate 76, didFinishLaunching 259, native libraries 287, droid start 434, Application made 435, providers 435, Application.onCreate 445, window 463, MainActivity resumed 830, MainActivity.onCreate 830, first frame 859
perf: stall 163 ms = app code (taps, posts) 139 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 45 ms (7 views), other 0 ms
perf: warmed the main font in 67 ms (background, from main())
perf: stall 76 ms = app code (taps, posts) 75 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1 ms
perf: 39 frames, main thread stalls 5 over 16.7 ms, 2 over 50 ms, longest 163.5 ms, runtime work 75 us avg, 191 us max | so far 1 s drawing, 5 stalls, 2 over 50 ms, longest 163.5 ms, work max 191 us
perf: 57 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 28.0 ms, runtime work 88 us avg, 172 us max | so far 2 s drawing, 7 stalls, 2 over 50 ms, longest 163.5 ms, work max 191 us
perf: 17 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 32.2 ms, runtime work 1797 us avg, 28920 us max | so far 3 s drawing, 8 stalls, 2 over 50 ms, longest 163.5 ms, work max 28920 us
perf: warmed fallback fonts in 596 ms (background), each ms: 103 43 13 5 5 7 0 1 0 8 1 0 12 0 0 0 0 0
perf: text input warmed in 19 ms
perf: startup at 15 s (ms after main): app delegate 76, didFinishLaunching 259, native libraries 287, droid start 434, Application made 435, providers 435, Application.onCreate 445, window 463, MainActivity resumed 830, MainActivity.onCreate 830, text input warmed 5494
## last lines of the app's output
2026-12-29 08:41:33.408 dParti[71536:194388] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 08:41:33.420 dParti[71536:194388] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:197)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:2248)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 08:41:33.420 dParti[71536:194388] droid-thread: 1.raster RUNNABLE
2026-12-29 08:41:33.420 dParti[71536:194388] droid-thread: flutter-worker-0 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:165)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:196)
    at java.util.concurrent.SynchronousQueue$TransferStack.awaitFulfill(SynchronousQueue.java:426)
    at java.util.concurrent.SynchronousQueue$TransferStack.transfer(SynchronousQueue.java:348)
    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:910)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:6)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 08:41:33.420 dParti[71536:194388] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 08:41:33.420 dParti[71536:194388] droid-thread: 1.ui RUNNABLE
2026-12-29 08:41:38.513 dParti[71536:194170] lab-rotate: asked for 1 left
I/lx: EGL: window surface 2250x1146, framebuffer complete (0x8cd5)
2026-12-29 08:41:38.589 dParti[71536:194170] droid: content frame 62,0 750x382 of 874x402 points
I/lx: EGL: frame 1 shown (2250x1146), middle pixel 252,253,246,255
2026-12-29 08:41:43.420 dParti[71536:194170] ax: check ok, 0 views hold painted text, 0 elements
2026-12-29 08:41:47.008 dParti[71536:194170] lab-rotate: asked for 2 portrait
I/lx: EGL: window surface 1206x2334, framebuffer complete (0x8cd5)
2026-12-29 08:41:47.103 dParti[71536:194170] droid: content frame 0,62 402x778 of 402x874 points
I/lx: EGL: frame 1 shown (1206x2334), middle pixel 239,245,234,255
## app's system log (last lines, full in sim-applog.log)
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 08:41:33.420 Df dParti[71536:2f754] droid-thread: 1.ui RUNNABLE
2026-12-29 08:41:38.511 Df dParti[71536:2f67a] [com.apple.UIKit:Orientation] <UIWindowScene: 0x111842200> (2D749DCA-1FFC-4CB0-BB0F-64F055215FA8) Scene updated orientation preferences: ( Pu ) -> ( Pu Ll Lr )
2026-12-29 08:41:38.513 Df dParti[71536:2f67a] (labrotate.dylib) lab-rotate: asked for 1 left
2026-12-29 08:41:38.515 Df dParti[71536:2f67a] [com.apple.FrontBoard:SceneClient] [(FBSceneManager):sceneID:com.duckyisc00l.dparti-default] Sending action(s) in update: <_UIOrientationRequestAction: 0x117700000>
2026-12-29 08:41:38.572 Df dParti[71536:2f67a] [com.apple.runningboard:connection] Creating side-channel connection to com.apple.runningboard
2026-12-29 08:41:38.572 Df dParti[71536:2f67a] [com.apple.xpc:connection] [0x111ac4b40] activating connection: mach=true listener=false peer=false name=com.apple.runningboard
2026-12-29 08:41:38.574 Df dParti[71536:2f67a] [com.apple.runningboard:process] Hit the server for a process handle b8cf3b900011770 that resolved to: [app<com.duckyisc00l.dparti((null))>:71536]
2026-12-29 08:41:38.575 Df dParti[71536:2f67a] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.dparti-default  persistentID: 2D749DCA-1FFC-4CB0-BB0F-64F055215FA8
2026-12-29 08:41:38.575 Df dParti[71536:2f67a] [com.apple.UIKit:Orientation] <UIWindowScene: 0x111842200> (2D749DCA-1FFC-4CB0-BB0F-64F055215FA8) Scene will change interface orientation: landscapeLeft (4)
2026-12-29 08:41:38.577 Df dParti[71536:2f67a] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x111842200> (2D749DCA-1FFC-4CB0-BB0F-64F055215FA8)
2026-12-29 08:41:38.589 Df dParti[71536:2f67a] droid: content frame 62,0 750x382 of 874x402 points
2026-12-29 08:41:38.592 Df dParti[71536:2f67a] [com.apple.UIKit:InterfaceStyle] Should send trait collection or coordinate space update, interface style 1 -> 1, <UIWindowScene: 0x111842200> (2D749DCA-1FFC-4CB0-BB0F-64F055215FA8)
2026-12-29 08:41:38.818 Df dParti[71536:2f67a] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.dparti-default  persistentID: 2D749DCA-1FFC-4CB0-BB0F-64F055215FA8
2026-12-29 08:41:43.420 Df dParti[71536:2f67a] ax: check ok, 0 views hold painted text, 0 elements
2026-12-29 08:41:47.008 Df dParti[71536:2f67a] (labrotate.dylib) lab-rotate: asked for 2 portrait
2026-12-29 08:41:47.009 Df dParti[71536:2f67a] [com.apple.FrontBoard:SceneClient] [(FBSceneManager):sceneID:com.duckyisc00l.dparti-default] Sending action(s) in update: <_UIOrientationRequestAction: 0x117700001>
2026-12-29 08:41:47.089 Df dParti[71536:2f67a] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.dparti-default  persistentID: 2D749DCA-1FFC-4CB0-BB0F-64F055215FA8
2026-12-29 08:41:47.090 Df dParti[71536:2f67a] [com.apple.UIKit:Orientation] <UIWindowScene: 0x111842200> (2D749DCA-1FFC-4CB0-BB0F-64F055215FA8) Scene will change interface orientation: portrait (1)
2026-12-29 08:41:47.091 Df dParti[71536:2f67a] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x111842200> (2D749DCA-1FFC-4CB0-BB0F-64F055215FA8)
2026-12-29 08:41:47.103 Df dParti[71536:2f67a] droid: content frame 0,62 402x778 of 402x874 points
2026-12-29 08:41:47.106 Df dParti[71536:2f67a] [com.apple.UIKit:InterfaceStyle] Should send trait collection or coordinate space update, interface style 1 -> 1, <UIWindowScene: 0x111842200> (2D749DCA-1FFC-4CB0-BB0F-64F055215FA8)
2026-12-29 08:41:47.226 Df dParti[71536:2f67a] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.dparti-default  persistentID: 2D749DCA-1FFC-4CB0-BB0F-64F055215FA8
## where the time went
+0s start
+2s signed
+5s booted, home screen up
+7s installed
+9s launched
+26s watched 15s
+26s input tool ready
+52s steps done
+72s recording turned into GIF and contact sheet
+76s logs read, done
