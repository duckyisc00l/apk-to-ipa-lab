SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dmerge2048 (dMerge2048)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
app launched with: -AppleLanguages (ar) -AppleLocale ar_SA
com.duckyisc00l.dmerge2048: 4725
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot main
ui main: 2048 Merge
after the steps: still running
fps: no motion seen (3 frames decoded)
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
sim-console.log:96: objc[4725]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x115df0310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runti
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:84: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:98: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:143: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:144: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:291: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1461  Could not load preset file, invalid model/product name!
sim-applog.log:304: [com.apple.coreaudio:AQ]        LoudnessManager.mm:1755  ReadPListFile: unable to open stream for LoudnessManager plist
## smoothness (perf probe)
perf: before main(): launch command to process start -0 s, process start to main() 2.3 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first frame 2713 ms after launch, 902 ms after main()
perf: startup (ms after main): app delegate 136, didFinishLaunching 309, native libraries 360, droid start 485, Application made 485, providers 495, Application.onCreate 500, window 517, GodotApp resumed 897, GodotApp.onCreate 897, first frame 902
perf: stall 140 ms = app code (taps, posts) 136 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 42 ms (1 views), other 0 ms
perf: flat views 7, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 78 ms (background, from main())
perf: 16 frames, main thread stalls 7 over 16.7 ms, 1 over 50 ms, longest 140.0 ms, runtime work 80 us avg, 877 us max | so far 1 s drawing, 7 stalls, 1 over 50 ms, longest 140.0 ms, work max 877 us
perf: warmed 9 view classes in 0 ms (background)
perf: GL frames shown 1, first one (2250x1146)
perf: GL frames shown 1, first one (1206x2334)
perf: warmed fallback fonts in 642 ms (background), each ms: 72 58 9 7 3 22 0 1 0 12 1 0 0 0 0 0 0 0
perf: text input warmed in 16 ms
perf: GL frames shown 10, 2.1 fps since the first (1206x2334)
perf: startup at 15 s (ms after main): app delegate 136, didFinishLaunching 309, native libraries 360, droid start 485, Application made 485, providers 495, Application.onCreate 500, window 517, GodotApp resumed 897, GodotApp.onCreate 897, text input warmed 5545
## last lines of the app's output
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:85)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:50:54.761 dMerge2048[4725:273628] droid-thread: GLThread 12 RUNNABLE
    at org.godotengine.godot.GodotLib.step(Native Method)
    at org.godotengine.godot.gl.GodotRenderer.onDrawFrame(Unknown Source)
    at org.godotengine.godot.gl.GLSurfaceView$GLThread.guardedRun(Unknown Source)
    at org.godotengine.godot.gl.GLSurfaceView$GLThread.run(Unknown Source)
2026-12-29 08:50:54.761 dMerge2048[4725:273628] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:3555)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:207)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:50:54.761 dMerge2048[4725:273628] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:65973)
    at lab.droid.ios.Main.main(Main.java)
2026-12-29 08:50:54.762 dMerge2048[4725:273628] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:213)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:65636)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:50:54.762 dMerge2048[4725:273628] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:65665)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:50:54.762 dMerge2048[4725:273628] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15256)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:50:54.762 dMerge2048[4725:273628] droid-thread: Thread-13 RUNNABLE
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:207)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:50:54.761 Df dMerge2048[4725:42cdc] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:65973)
    at lab.droid.ios.Main.main(Main.java)
2026-12-29 08:50:54.762 Df dMerge2048[4725:42cdc] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:213)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:65636)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:50:54.762 Df dMerge2048[4725:42cdc] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:65665)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:50:54.762 Df dMerge2048[4725:42cdc] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15256)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:50:54.762 Df dMerge2048[4725:42cdc] droid-thread: Thread-13 RUNNABLE
## where the time went
+0s start
+3s signed
+5s booted, home screen up
+7s installed
+8s launched
+26s watched 15s
+26s input tool ready
+35s steps done
+50s recording turned into GIF and contact sheet
+52s logs read, done
