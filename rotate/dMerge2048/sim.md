SUMMARY: PASS. launched, still running, crash reports 0, steps 2 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dmerge2048 (dMerge2048)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.dmerge2048: 67805
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot up
ui up: 2048 Merge
rotate left
shot left
ui left: 2048 Merge
rotate portrait
shot back
ui back: 2048 Merge
after the steps: still running
fps: median 13, p10 3, best 32 over 6 seconds of motion (116 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:27: lx: dlsym libiconv_open: not found
sim-console.log:28: lx: dlsym libiconv: not found
sim-console.log:29: lx: dlsym libiconv_close: not found
sim-console.log:30: lx: dlsym iconv_open: not found
sim-console.log:31: lx: dlsym iconv: not found
sim-console.log:32: lx: dlsym iconv_close: not found
sim-console.log:33: lx: dlsym bsd_iconv_open: not found
sim-console.log:34: lx: dlsym bsd_iconv: not found
sim-console.log:35: lx: dlsym bsd_iconv_close: not found
sim-console.log:36: lx: dlsym rpl_iconv_open: not found
sim-console.log:37: lx: dlsym rpl_iconv: not found
sim-console.log:38: lx: dlsym rpl_iconv_close: not found
sim-console.log:41: lx: dlsym locale_charset: not found
sim-console.log:85: objc[67805]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x11743c310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:87: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:101: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:148: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:149: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:295: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1461  Could not load preset file, invalid model/product name!
sim-applog.log:307: [com.apple.coreaudio:AQ]        LoudnessManager.mm:1755  ReadPListFile: unable to open stream for LoudnessManager plist
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 3.0 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first frame 4823 ms after launch, 1413 ms after main()
perf: startup (ms after main): app delegate 219, didFinishLaunching 467, native libraries 583, droid start 740, Application made 740, providers 754, Application.onCreate 762, window 785, GodotApp resumed 1359, GodotApp.onCreate 1359, first frame 1413
perf: stall 332 ms = app code (taps, posts) 280 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 72 ms (13 views), other 0 ms
perf: flat views 7, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 73 ms (background, from main())
perf: stall 64 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 64 ms
perf: stall 67 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 67 ms
perf: stall 207 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 174 ms), drawing 0 ms (8 views), other 207 ms
perf:   by view class (own ms x calls): FrameLayout 173 ms (measure 0.0 x12, layout 173.7 x8)
perf: stall 220 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 220 ms
perf: 5 frames, main thread stalls 10 over 16.7 ms, 5 over 50 ms, longest 332.1 ms, runtime work 106 us avg, 331 us max | so far 1 s drawing, 10 stalls, 5 over 50 ms, longest 332.1 ms, work max 331 us
perf: stall 62 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 62 ms
perf: warmed 9 view classes in 0 ms (background)
perf: GL frames shown 1, first one (2250x1146)
perf: GL frames shown 1, first one (1206x2334)
perf: warmed fallback fonts in 883 ms (background), each ms: 181 106 25 10 4 25 1 10 13 16 1 3 10 15 0 0 1 0
perf: text input warmed in 28 ms
perf: GL frames shown 10, 1.5 fps since the first (1206x2334)
perf: startup at 15 s (ms after main): app delegate 219, didFinishLaunching 467, native libraries 583, droid start 740, Application made 740, providers 754, Application.onCreate 762, window 785, GodotApp resumed 1359, GodotApp.onCreate 1359, text input warmed 5831
perf: GL frames shown 1, first one (2250x1146)
perf: GL frames shown 1, first one (1206x2334)
## last lines of the app's output
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:65665)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:40:15.735 dMerge2048[67805:184848] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:85)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:40:15.736 dMerge2048[67805:184848] droid-thread: GLThread 12 RUNNABLE
    at org.godotengine.godot.GodotLib.step(Native Method)
    at org.godotengine.godot.gl.GodotRenderer.onDrawFrame(Unknown Source)
    at org.godotengine.godot.gl.GLSurfaceView$GLThread.guardedRun(Unknown Source)
    at org.godotengine.godot.gl.GLSurfaceView$GLThread.run(Unknown Source)
2026-12-29 08:40:15.736 dMerge2048[67805:184848] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15256)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:40:15.736 dMerge2048[67805:184848] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:65973)
    at lab.droid.ios.Main.main(Main.java)
2026-12-29 08:40:15.736 dMerge2048[67805:184848] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:3555)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:207)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:40:22.863 dMerge2048[67805:184599] lab-rotate: asked for 1 left
2026-12-29 08:40:22.909 dMerge2048[67805:184599] droid: content frame 62,0 750x382 of 874x402 points
2026-12-29 08:40:24.265 dMerge2048[67805:184908] perf: GL frames shown 1, first one (2250x1146)
2026-12-29 08:40:25.755 dMerge2048[67805:184599] ax: check ok, 0 views hold painted text, 0 elements
2026-12-29 08:40:30.362 dMerge2048[67805:184599] lab-rotate: asked for 2 portrait
2026-12-29 08:40:30.386 dMerge2048[67805:184599] droid: content frame 0,62 402x778 of 402x874 points
2026-12-29 08:40:30.727 dMerge2048[67805:184908] perf: GL frames shown 1, first one (1206x2334)
## app's system log (last lines, full in sim-applog.log)
2026-12-29 08:40:15.736 Df dMerge2048[67805:2d210] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:3555)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:207)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:40:22.861 Df dMerge2048[67805:2d117] [com.apple.UIKit:Orientation] <UIWindowScene: 0x11724bc00> (4B127FD4-A9BD-421B-8EA7-9D09C5FFD92B) Scene updated orientation preferences: ( Pu ) -> ( Pu Ll Lr )
2026-12-29 08:40:22.863 Df dMerge2048[67805:2d117] (labrotate.dylib) lab-rotate: asked for 1 left
2026-12-29 08:40:22.865 Df dMerge2048[67805:2d117] [com.apple.FrontBoard:SceneClient] [(FBSceneManager):sceneID:com.duckyisc00l.dmerge2048-default] Sending action(s) in update: <_UIOrientationRequestAction: 0x108dd0000>
2026-12-29 08:40:22.904 Df dMerge2048[67805:2d117] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.dmerge2048-default  persistentID: 4B127FD4-A9BD-421B-8EA7-9D09C5FFD92B
2026-12-29 08:40:22.905 Df dMerge2048[67805:2d117] [com.apple.UIKit:Orientation] <UIWindowScene: 0x11724bc00> (4B127FD4-A9BD-421B-8EA7-9D09C5FFD92B) Scene will change interface orientation: landscapeLeft (4)
2026-12-29 08:40:22.905 Df dMerge2048[67805:2d117] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x11724bc00> (4B127FD4-A9BD-421B-8EA7-9D09C5FFD92B)
2026-12-29 08:40:22.909 Df dMerge2048[67805:2d117] droid: content frame 62,0 750x382 of 874x402 points
2026-12-29 08:40:22.911 Df dMerge2048[67805:2d117] [com.apple.UIKit:InterfaceStyle] Should send trait collection or coordinate space update, interface style 1 -> 1, <UIWindowScene: 0x11724bc00> (4B127FD4-A9BD-421B-8EA7-9D09C5FFD92B)
2026-12-29 08:40:24.264 Df dMerge2048[67805:2d24c] perf: GL frames shown 1, first one (2250x1146)
2026-12-29 08:40:25.755 Df dMerge2048[67805:2d117] ax: check ok, 0 views hold painted text, 0 elements
2026-12-29 08:40:30.362 Df dMerge2048[67805:2d117] (labrotate.dylib) lab-rotate: asked for 2 portrait
2026-12-29 08:40:30.363 Df dMerge2048[67805:2d117] [com.apple.FrontBoard:SceneClient] [(FBSceneManager):sceneID:com.duckyisc00l.dmerge2048-default] Sending action(s) in update: <_UIOrientationRequestAction: 0x108dd0001>
2026-12-29 08:40:30.383 Df dMerge2048[67805:2d117] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.dmerge2048-default  persistentID: 4B127FD4-A9BD-421B-8EA7-9D09C5FFD92B
2026-12-29 08:40:30.383 Df dMerge2048[67805:2d117] [com.apple.UIKit:Orientation] <UIWindowScene: 0x11724bc00> (4B127FD4-A9BD-421B-8EA7-9D09C5FFD92B) Scene will change interface orientation: portrait (1)
2026-12-29 08:40:30.383 Df dMerge2048[67805:2d117] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x11724bc00> (4B127FD4-A9BD-421B-8EA7-9D09C5FFD92B)
2026-12-29 08:40:30.386 Df dMerge2048[67805:2d117] droid: content frame 0,62 402x778 of 402x874 points
2026-12-29 08:40:30.391 Df dMerge2048[67805:2d117] [com.apple.UIKit:InterfaceStyle] Should send trait collection or coordinate space update, interface style 1 -> 1, <UIWindowScene: 0x11724bc00> (4B127FD4-A9BD-421B-8EA7-9D09C5FFD92B)
2026-12-29 08:40:30.423 Df dMerge2048[67805:2d117] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.dmerge2048-default  persistentID: 4B127FD4-A9BD-421B-8EA7-9D09C5FFD92B
2026-12-29 08:40:30.727 Df dMerge2048[67805:2d24c] perf: GL frames shown 1, first one (1206x2334)
## where the time went
+0s start
+3s signed
+7s booted, home screen up
+9s installed
+11s launched
+31s watched 15s
+31s input tool ready
+57s steps done
+76s recording turned into GIF and contact sheet
+79s logs read, done
