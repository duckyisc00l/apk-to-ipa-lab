SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dmerge2048 (dMerge2048)
simulator: iPad B162E23C-3E15-4C71-AEEE-BEE2161DE1D6
Mach-O 64-bit executable arm64
com.duckyisc00l.dmerge2048: 79444
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 546x786 points (steps may give X and Y in points or as 50%)
shot main
ui main: SBSwitcherWindow:Main | AppSwitcherContentView | 2048 Merge | card:com.duckyisc00l.dmerge2048:sceneID:com.duckyisc00l.dmer | 9:18 AM | Tue Dec 29 | SSID, 3 of 3 Wi-Fi bars | 3 of 3 Wi-Fi bars | 100% | 100% battery power | Not charging
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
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
sim-console.log:98: objc[79444]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x1180f4310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:7: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:85: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:91: [com.apple.UIKit:UIFocus] Failed to update focus with context <UIFocusUpdateContext: 0x111cf1220; previouslyFocusedItem: (nil); nextFocusedItem: (nil); focusHeading: None>. No additional info available.   [x9 similar]
sim-applog.log:102: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:150: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:151: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:300: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1461  Could not load preset file, invalid model/product name!
sim-applog.log:313: [com.apple.coreaudio:AQ]        LoudnessManager.mm:1755  ReadPListFile: unable to open stream for LoudnessManager plist
sim-applog.log:331: [com.apple.BoardServices:XPCErrors] [C:3] Alloc com.apple.PointerUI.pointeruid.service
## smoothness (perf probe)
perf: before main(): launch command to process start -0 s, process start to main() 2.7 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first frame 3669 ms after launch, 1139 ms after main()
perf: startup (ms after main): app delegate 325, didFinishLaunching 544, native libraries 606, droid start 687, Application made 687, providers 698, Application.onCreate 705, window 710, GodotApp resumed 1110, GodotApp.onCreate 1110, first frame 1139
perf: stall 233 ms = app code (taps, posts) 206 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 56 ms (13 views), other 0 ms
perf: flat views 7, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 49 ms (background, from main())
perf: stall 50 ms = app code (taps, posts) 31 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 19 ms
perf: 17 frames, main thread stalls 6 over 16.7 ms, 2 over 50 ms, longest 233.7 ms, runtime work 75 us avg, 718 us max | so far 1 s drawing, 6 stalls, 2 over 50 ms, longest 233.7 ms, work max 718 us
perf: warmed 9 view classes in 1 ms (background)
perf: stall 115 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 115 ms
perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 59 ms
perf: GL frames shown 1, first one (2360x1526)
perf: GL frames shown 1, first one (1640x2246)
perf: warmed fallback fonts in 798 ms (background), each ms: 115 63 14 8 4 12 0 4 65 60 2 0 6 0 0 0 0 0
perf: text input warmed in 38 ms
perf: GL frames shown 10, 2.5 fps since the first (1640x2246)
perf: startup at 15 s (ms after main): app delegate 325, didFinishLaunching 544, native libraries 606, droid start 687, Application made 687, providers 698, Application.onCreate 705, window 710, GodotApp resumed 1110, GodotApp.onCreate 1110, text input warmed 5756
## last lines of the app's output
    at java.lang.Object.wait(Object.java:85)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:65665)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:18:32.370 dMerge2048[79444:467217] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:85)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:18:32.370 dMerge2048[79444:467217] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:213)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:65636)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:18:32.370 dMerge2048[79444:467217] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15256)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:18:32.370 dMerge2048[79444:467217] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:65973)
    at lab.droid.ios.Main.main(Main.java)
2026-12-29 09:18:32.371 dMerge2048[79444:467217] droid-thread: Thread-13 RUNNABLE
2026-12-29 09:18:32.371 dMerge2048[79444:467217] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:3555)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:207)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:18:32.371 dMerge2048[79444:467217] droid-thread: GLThread 12 RUNNABLE
    at org.godotengine.godot.GodotLib.step(Native Method)
    at org.godotengine.godot.gl.GodotRenderer.onDrawFrame(Unknown Source)
    at org.godotengine.godot.gl.GLSurfaceView$GLThread.guardedRun(Unknown Source)
    at org.godotengine.godot.gl.GLSurfaceView$GLThread.run(Unknown Source)
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:18:32.370 Df dMerge2048[79444:72111] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15256)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:18:32.370 Df dMerge2048[79444:72111] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:65973)
    at lab.droid.ios.Main.main(Main.java)
2026-12-29 09:18:32.371 Df dMerge2048[79444:72111] droid-thread: Thread-13 RUNNABLE
2026-12-29 09:18:32.371 Df dMerge2048[79444:72111] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:3555)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:207)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:18:32.371 Df dMerge2048[79444:72111] droid-thread: GLThread 12 RUNNABLE
    at org.godotengine.godot.GodotLib.step(Native Method)
    at org.godotengine.godot.gl.GodotRenderer.onDrawFrame(Unknown Source)
    at org.godotengine.godot.gl.GLSurfaceView$GLThread.guardedRun(Unknown Source)
    at org.godotengine.godot.gl.GLSurfaceView$GLThread.run(Unknown Source)
2026-12-29 09:18:32.826 E  dMerge2048[79444:7214a] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
## where the time went
+0s start
+4s signed
+8s booted, home screen up
+10s installed
+12s launched
+29s watched 15s
+29s input tool ready
+39s steps done
+52s recording turned into GIF and contact sheet
+54s logs read, done
