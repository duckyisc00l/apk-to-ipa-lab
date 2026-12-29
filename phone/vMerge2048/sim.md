SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.vmerge2048 (vMerge2048)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.vmerge2048: 81486
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: 2048 Merge
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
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
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:79: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:95: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:150: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:151: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:293: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1459  Could not load preset file, invalid model/product name!
sim-applog.log:306: [com.apple.coreaudio:AQ]        LoudnessManager.mm:1755  ReadPListFile: unable to open stream for LoudnessManager plist
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 1.6 s (loading the program; ps gives whole seconds)
perf: probe on
perf: warmed the main font in 148 ms (background, from main())
perf: first frame 3264 ms after launch, 1189 ms after main()
perf: startup (ms after main): app delegate 87, didFinishLaunching 276, native libraries 377, droid start 570, Application made 571, providers 582, Application.onCreate 592, window 612, GodotApp resumed 1132, GodotApp.onCreate 1132, first frame 1189
perf: stall 265 ms = app code (taps, posts) 209 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 98 ms (13 views), other 0 ms
perf: flat views 7, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 14 frames, main thread stalls 7 over 16.7 ms, 1 over 50 ms, longest 265.4 ms, runtime work 58 us avg, 393 us max | so far 1 s drawing, 7 stalls, 1 over 50 ms, longest 265.4 ms, work max 393 us
perf: warmed 9 view classes in 1 ms (background)
perf: GL frames shown 1, first one (1334x750)
perf: GL frames shown 1, first one (750x1294)
perf: warmed fallback fonts in 1133 ms (background), each ms: 220 183 16 158 12 80 0 1 0 11 0 1 0 0 0 0 0 0
perf: text input warmed in 16 ms
perf: GL frames shown 10, 1.8 fps since the first (750x1294)
perf: startup at 15 s (ms after main): app delegate 87, didFinishLaunching 276, native libraries 377, droid start 570, Application made 571, providers 582, Application.onCreate 592, window 612, GodotApp resumed 1132, GodotApp.onCreate 1132, text input warmed 5640
## last lines of the app's output
    at org.godotengine.godot.gl.GLSurfaceView$GLThread.guardedRun(Unknown Source)
    at org.godotengine.godot.gl.GLSurfaceView$GLThread.run(Unknown Source)
2026-12-29 11:39:08.241 vMerge2048[81486:451828] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:1056633200)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:39:08.241 vMerge2048[81486:451828] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 11:39:08.242 vMerge2048[81486:451828] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:5)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:69)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:39:08.242 vMerge2048[81486:451828] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:213)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:39:08.242 vMerge2048[81486:451828] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:39:08.242 vMerge2048[81486:451828] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:39:08.242 vMerge2048[81486:451828] droid-thread: Thread-13 RUNNABLE
2026-12-29 11:39:18.263 vMerge2048[81486:451772] ax: check ok, 0 views hold painted text, 0 elements
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Thread.sleep(Thread.java:5)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:69)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:39:08.142 Df vMerge2048[81486:6e4f4] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:213)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:39:08.142 Df vMerge2048[81486:6e4f4] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:39:08.142 Df vMerge2048[81486:6e4f4] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:39:08.142 Df vMerge2048[81486:6e4f4] droid-thread: Thread-13 RUNNABLE
2026-12-29 11:39:18.163 Df vMerge2048[81486:6e4bc] ax: check ok, 0 views hold painted text, 0 elements
## where the time went
+0s start
+4s signed
+8s booted, home screen up
+10s installed
+11s launched
+38s watched 15s
+38s input tool ready
+47s steps done
+57s recording turned into GIF and contact sheet
+59s logs read, done
