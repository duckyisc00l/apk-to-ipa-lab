SUMMARY: PASS. launched, still running, crash reports 0, steps 2 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.vmerge2048 (vMerge2048)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.vmerge2048: 52541
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot up
ui up: 2048 Merge
rotate left
shot left
ui left: 2048 Merge
rotate portrait
shot back
ui back: 2048 Merge
after the steps: still running
fps: median 13, p10 12, best 13 over 2 seconds of motion (55 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-console.log:30: lx: dlsym libiconv_open: not found
sim-console.log:31: lx: dlsym libiconv: not found
sim-console.log:32: lx: dlsym libiconv_close: not found
sim-console.log:33: lx: dlsym iconv_open: not found
sim-console.log:34: lx: dlsym iconv: not found
sim-console.log:35: lx: dlsym iconv_close: not found
sim-console.log:36: lx: dlsym bsd_iconv_open: not found
sim-console.log:37: lx: dlsym bsd_iconv: not found
sim-console.log:38: lx: dlsym bsd_iconv_close: not found
sim-console.log:39: lx: dlsym rpl_iconv_open: not found
sim-console.log:40: lx: dlsym rpl_iconv: not found
sim-console.log:41: lx: dlsym rpl_iconv_close: not found
sim-console.log:44: lx: dlsym locale_charset: not found
sim-applog.log:7: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:84: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:98: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:147: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:148: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:288: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1459  Could not load preset file, invalid model/product name!
sim-applog.log:300: [com.apple.coreaudio:AQ]        LoudnessManager.mm:1755  ReadPListFile: unable to open stream for LoudnessManager plist
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 3.1 s (loading the program; ps gives whole seconds)
perf: probe on
perf: warmed the main font in 107 ms (background, from main())
perf: first frame 4617 ms after launch, 1502 ms after main()
perf: startup (ms after main): app delegate 260, didFinishLaunching 508, native libraries 632, droid start 834, Application made 835, providers 851, Application.onCreate 868, window 879, GodotApp resumed 1436, GodotApp.onCreate 1436, first frame 1502
perf: stall 394 ms = app code (taps, posts) 332 ms (inflating 4 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 81 ms (13 views), other 0 ms
perf: flat views 7, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 66 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (8 views), other 66 ms
perf: stall 122 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 122 ms
perf: 13 frames, main thread stalls 8 over 16.7 ms, 3 over 50 ms, longest 394.8 ms, runtime work 69 us avg, 521 us max | so far 1 s drawing, 8 stalls, 3 over 50 ms, longest 394.8 ms, work max 521 us
perf: warmed 9 view classes in 11 ms (background)
perf: GL frames shown 1, first one (1334x750)
perf: GL frames shown 1, first one (750x1294)
perf: warmed fallback fonts in 761 ms (background), each ms: 119 107 21 16 35 9 0 7 10 4 22 1 1 0 0 0 0 0
perf: text input warmed in 29 ms
perf: GL frames shown 10, 2.1 fps since the first (750x1294)
perf: startup at 15 s (ms after main): app delegate 260, didFinishLaunching 508, native libraries 632, droid start 834, Application made 835, providers 851, Application.onCreate 868, window 879, GodotApp resumed 1436, GodotApp.onCreate 1436, text input warmed 5924
perf: GL frames shown 1, first one (1334x750)
perf: GL frames shown 1, first one (750x1334)
perf: GL frames shown 1, first one (750x1294)
## last lines of the app's output
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:30:30.924 vMerge2048[52541:382072] droid-thread: GLThread 12 RUNNABLE
    at org.godotengine.godot.GodotLib.step(Native Method)
    at org.godotengine.godot.gl.GodotRenderer.onDrawFrame(Unknown Source)
    at org.godotengine.godot.gl.GLSurfaceView$GLThread.guardedRun(Unknown Source)
    at org.godotengine.godot.gl.GLSurfaceView$GLThread.run(Unknown Source)
2026-12-29 11:30:30.924 vMerge2048[52541:382072] droid-thread: Thread-13 RUNNABLE
2026-12-29 11:30:30.925 vMerge2048[52541:382072] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:30:30.925 vMerge2048[52541:382072] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 11:30:30.925 vMerge2048[52541:382072] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:1056633200)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:30:30.925 vMerge2048[52541:382072] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:5)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:69)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:30:35.038 vMerge2048[52541:381701] lab-rotate: asked for 1 left
2026-12-29 11:30:35.152 vMerge2048[52541:381701] droid: content frame 0,0 667x375 of 667x375 points
2026-12-29 11:30:36.080 vMerge2048[52541:382126] perf: GL frames shown 1, first one (1334x750)
2026-12-29 11:30:40.952 vMerge2048[52541:381701] ax: check ok, 0 views hold painted text, 0 elements
2026-12-29 11:30:43.035 vMerge2048[52541:381701] lab-rotate: asked for 2 portrait
2026-12-29 11:30:43.134 vMerge2048[52541:381701] droid: content frame 0,0 375x667 of 375x667 points
2026-12-29 11:30:43.159 vMerge2048[52541:381701] droid: content frame 0,20 375x647 of 375x667 points
2026-12-29 11:30:43.975 vMerge2048[52541:382126] perf: GL frames shown 1, first one (750x1334)
2026-12-29 11:30:44.066 vMerge2048[52541:382126] perf: GL frames shown 1, first one (750x1294)
## app's system log (last lines, full in sim-applog.log)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:30:33.485 E  vMerge2048[52541:5d553] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 11:30:34.936 Df vMerge2048[52541:5d305] [com.apple.UIKit:Orientation] <UIWindowScene: 0x10ed3cc10> (99A099A1-524B-46E1-BC58-2C317EA985EB) Scene updated orientation preferences: ( Pu ) -> ( Pu Ll Lr )
2026-12-29 11:30:34.937 Df vMerge2048[52541:5d305] (labrotate.dylib) lab-rotate: asked for 1 left
2026-12-29 11:30:34.940 Df vMerge2048[52541:5d305] [com.apple.FrontBoard:SceneClient] [(FBSceneManager):sceneID:com.duckyisc00l.vmerge2048-default] Sending action(s) in update: <_UIOrientationRequestAction: 0xcd3d0000>
2026-12-29 11:30:35.047 Df vMerge2048[52541:5d305] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.vmerge2048-default  persistentID: 99A099A1-524B-46E1-BC58-2C317EA985EB
2026-12-29 11:30:35.048 Df vMerge2048[52541:5d305] [com.apple.UIKit:Orientation] <UIWindowScene: 0x10ed3cc10> (99A099A1-524B-46E1-BC58-2C317EA985EB) Scene will change interface orientation: landscapeLeft (4)
2026-12-29 11:30:35.048 Df vMerge2048[52541:5d305] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x10ed3cc10> (99A099A1-524B-46E1-BC58-2C317EA985EB)
2026-12-29 11:30:35.052 Df vMerge2048[52541:5d305] droid: content frame 0,0 667x375 of 667x375 points
2026-12-29 11:30:35.056 Df vMerge2048[52541:5d305] [com.apple.UIKit:InterfaceStyle] Should send trait collection or coordinate space update, interface style 1 -> 1, <UIWindowScene: 0x10ed3cc10> (99A099A1-524B-46E1-BC58-2C317EA985EB)
2026-12-29 11:30:35.135 Df vMerge2048[52541:5d305] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.vmerge2048-default  persistentID: 99A099A1-524B-46E1-BC58-2C317EA985EB
2026-12-29 11:30:35.979 Df vMerge2048[52541:5d4ae] perf: GL frames shown 1, first one (1334x750)
2026-12-29 11:30:40.852 Df vMerge2048[52541:5d305] ax: check ok, 0 views hold painted text, 0 elements
2026-12-29 11:30:42.935 Df vMerge2048[52541:5d305] (labrotate.dylib) lab-rotate: asked for 2 portrait
2026-12-29 11:30:42.938 Df vMerge2048[52541:5d305] [com.apple.FrontBoard:SceneClient] [(FBSceneManager):sceneID:com.duckyisc00l.vmerge2048-default] Sending action(s) in update: <_UIOrientationRequestAction: 0xcd3d0001>
2026-12-29 11:30:43.026 Df vMerge2048[52541:5d305] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.vmerge2048-default  persistentID: 99A099A1-524B-46E1-BC58-2C317EA985EB
2026-12-29 11:30:43.026 Df vMerge2048[52541:5d305] [com.apple.UIKit:Orientation] <UIWindowScene: 0x10ed3cc10> (99A099A1-524B-46E1-BC58-2C317EA985EB) Scene will change interface orientation: portrait (1)
2026-12-29 11:30:43.027 Df vMerge2048[52541:5d305] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x10ed3cc10> (99A099A1-524B-46E1-BC58-2C317EA985EB)
2026-12-29 11:30:43.034 Df vMerge2048[52541:5d305] droid: content frame 0,0 375x667 of 375x667 points
2026-12-29 11:30:43.034 Df vMerge2048[52541:5d305] [com.apple.UIKit:InterfaceStyle] Should send trait collection or coordinate space update, interface style 1 -> 1, <UIWindowScene: 0x10ed3cc10> (99A099A1-524B-46E1-BC58-2C317EA985EB)
2026-12-29 11:30:43.057 Df vMerge2048[52541:5d305] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.vmerge2048-default  persistentID: 99A099A1-524B-46E1-BC58-2C317EA985EB
2026-12-29 11:30:43.059 Df vMerge2048[52541:5d305] droid: content frame 0,20 375x647 of 375x667 points
2026-12-29 11:30:43.875 Df vMerge2048[52541:5d4ae] perf: GL frames shown 1, first one (750x1334)
2026-12-29 11:30:43.965 Df vMerge2048[52541:5d4ae] perf: GL frames shown 1, first one (750x1294)
## where the time went
+0s start
+4s signed
+8s booted, home screen up
+10s installed
+12s launched
+31s watched 15s
+31s input tool ready
+54s steps done
+70s recording turned into GIF and contact sheet
+72s logs read, done
