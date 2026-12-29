SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.vmerge2048 (vMerge2048)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
app launched with: -AppleLanguages (he) -AppleLocale he_IL
com.duckyisc00l.vmerge2048: 93163
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: 2048 Merge
after the steps: still running
fps: no motion seen (3 frames decoded)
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
sim-applog.log:86: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:100: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:146: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:147: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:290: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1459  Could not load preset file, invalid model/product name!
sim-applog.log:302: [com.apple.coreaudio:AQ]        LoudnessManager.mm:1755  ReadPListFile: unable to open stream for LoudnessManager plist
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 2.1 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first frame 3285 ms after launch, 1154 ms after main()
perf: startup (ms after main): app delegate 251, didFinishLaunching 409, native libraries 512, droid start 656, Application made 656, providers 667, Application.onCreate 675, window 689, GodotApp resumed 1123, GodotApp.onCreate 1123, first frame 1154
perf: stall 260 ms = app code (taps, posts) 230 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 47 ms (13 views), other 0 ms
perf: flat views 7, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 68 ms (background, from main())
perf: 18 frames, main thread stalls 5 over 16.7 ms, 1 over 50 ms, longest 260.9 ms, runtime work 46 us avg, 397 us max | so far 1 s drawing, 5 stalls, 1 over 50 ms, longest 260.9 ms, work max 397 us
perf: warmed 9 view classes in 2 ms (background)
perf: GL frames shown 1, first one (1334x750)
perf: GL frames shown 1, first one (750x1294)
perf: warmed fallback fonts in 699 ms (background), each ms: 109 123 10 7 3 12 0 4 7 4 4 0 0 0 0 0 0 0
perf: text input warmed in 40 ms
perf: GL frames shown 10, 2.3 fps since the first (750x1294)
perf: startup at 15 s (ms after main): app delegate 251, didFinishLaunching 409, native libraries 512, droid start 656, Application made 656, providers 667, Application.onCreate 675, window 689, GodotApp resumed 1123, GodotApp.onCreate 1123, text input warmed 5740
## last lines of the app's output
    at java.lang.Object.wait(Object.java:213)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:12:58.750 vMerge2048[93163:238790] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:12:58.750 vMerge2048[93163:238790] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:12:58.751 vMerge2048[93163:238790] droid-thread: GLThread 12 RUNNABLE
    at org.godotengine.godot.GodotLib.step(Native Method)
    at org.godotengine.godot.gl.GodotRenderer.onDrawFrame(Unknown Source)
    at org.godotengine.godot.gl.GLSurfaceView$GLThread.guardedRun(Unknown Source)
    at org.godotengine.godot.gl.GLSurfaceView$GLThread.run(Unknown Source)
2026-12-29 11:12:58.751 vMerge2048[93163:238790] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:5)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:69)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:12:58.751 vMerge2048[93163:238790] droid-thread: Thread-13 RUNNABLE
2026-12-29 11:12:58.751 vMerge2048[93163:238790] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 11:12:58.751 vMerge2048[93163:238790] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:1056633200)
    at java.lang.Thread.run(Thread.java)
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:12:58.651 Df vMerge2048[93163:3a4c6] droid-thread: GLThread 12 RUNNABLE
    at org.godotengine.godot.GodotLib.step(Native Method)
    at org.godotengine.godot.gl.GodotRenderer.onDrawFrame(Unknown Source)
    at org.godotengine.godot.gl.GLSurfaceView$GLThread.guardedRun(Unknown Source)
    at org.godotengine.godot.gl.GLSurfaceView$GLThread.run(Unknown Source)
2026-12-29 11:12:58.651 Df vMerge2048[93163:3a4c6] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:5)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:69)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:12:58.651 Df vMerge2048[93163:3a4c6] droid-thread: Thread-13 RUNNABLE
2026-12-29 11:12:58.651 Df vMerge2048[93163:3a4c6] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 11:12:58.651 Df vMerge2048[93163:3a4c6] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:1056633200)
    at java.lang.Thread.run(Thread.java)
## where the time went
+0s start
+6s signed
+10s booted, home screen up
+11s installed
+13s launched
+32s watched 15s
+32s input tool ready
+41s steps done
+56s recording turned into GIF and contact sheet
+59s logs read, done
