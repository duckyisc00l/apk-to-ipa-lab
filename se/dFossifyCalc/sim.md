SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dfossifycalc (dFossifyCalc)
simulator: iPhone SE lab 43454E9B-C064-466D-ACB2-BBE7772C7C4F
Mach-O 64-bit executable arm64
com.duckyisc00l.dfossifycalc: 26713
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: Calculator | History | Unit converter | 0 | % | ^ | √ | ÷ | 7 | 8 | 9 | × | 4 | 5 | 6 | - | 1 | 2 | 3 | + | . | C | =
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:10: lx-jni: field mNativePath J: not found
sim-console.log:12: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:13: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:21: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:23: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:25: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:38: objc[26713]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x115e1c310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:87: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:100: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:154: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:155: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 1.8 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image image -> ic_clock_vector.png
perf: image image -> ic_square_foot_vector.png
perf: image i#ffffffff -> ic_three_dots_vector.png
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 100 ms (background, from main())
perf: flat views 29, turned real: children 2, touches 22, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 5583 ms after launch, 3279 ms after main()
perf: startup (ms after main): app delegate 1923, didFinishLaunching 2205, native libraries 2236, droid start 2589, Application made 2592, providers 2624, Application.onCreate 2653, window 2715, SplashActivity.onCreate 3060, MainActivity resumed 3176, MainActivity.onCreate 3177, first frame 3279
perf: stall 208 ms = app code (taps, posts) 112 ms (inflating 85 ms, 4 layouts), frame pass 0 ms (measure+layout 3 ms), drawing 80 ms (42 views), other 14 ms
perf:   by view class (own ms x calls): MaterialToolbar 44 ms (measure 0.0 x2, layout 0.0 x1, create 43.1 x1, attach 1.2 x1); MyAppBarLayout 20 ms (measure 0.2 x2, layout 0.0 x1, create 20.0 x1, attach 0.6 x1); a_ 4 ms (measure 1.5 x292, layout 0.0 x22, create 2.2 x23, attach 0.5 x23); NestedScrollView 1 ms (measure 0.0 x2, layout 0.0 x1, create 0.9 x1, attach 0.1 x1)
perf: stall 62 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 62 ms
perf: 6 frames, main thread stalls 9 over 16.7 ms, 2 over 50 ms, longest 208.3 ms, runtime work 297 us avg, 1035 us max | so far 1 s drawing, 9 stalls, 2 over 50 ms, longest 208.3 ms, work max 1035 us
perf: flat views 53, turned real: children 2, touches 22, fade or turn 1, moving 0, overlap 0, used directly 0
perf: stall 105 ms = app code (taps, posts) 96 ms (inflating 3 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (9 views), other 6 ms
perf: warmed 74 view classes in 11 ms (background)
perf: stall 85 ms = app code (taps, posts) 79 ms (inflating 5 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (9 views), other 4 ms
perf: stall 133 ms = app code (taps, posts) 129 ms (inflating 4 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 4 ms (9 views), other 0 ms
perf: warmed fallback fonts in 758 ms (background), each ms: 83 87 10 18 97 10 0 3 5 8 2 4 19 2 4 0 3 0
perf: text input warmed in 145 ms
perf: stall 150 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 150 ms
perf: startup at 15 s (ms after main): app delegate 1923, didFinishLaunching 2205, native libraries 2236, droid start 2589, Application made 2592, providers 2624, Application.onCreate 2653, window 2715, SplashActivity.onCreate 3060, MainActivity resumed 3176, MainActivity.onCreate 3177, text input warmed 7875
## last lines of the app's output
2026-12-29 09:00:05.673 dFossifyCalc[26713:331696] perf: text input warmed in 145 ms
2026-12-29 09:00:05.673 dFossifyCalc[26713:331696] perf: stall 150 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 150 ms
2026-12-29 09:00:06.165 dFossifyCalc[26713:333242] D/ProfileInstaller: Installing profile for org.fossify.math
2026-12-29 09:00:12.800 dFossifyCalc[26713:331696] perf: startup at 15 s (ms after main): app delegate 1923, didFinishLaunching 2205, native libraries 2236, droid start 2589, Application made 2592, providers 2624, Application.onCreate 2653, window 2715, SplashActivity.onCreate 3060, MainActivity resumed 3176, MainActivity.onCreate 3177, text input warmed 7875
2026-12-29 09:00:20.459 dFossifyCalc[26713:332350] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 09:00:20.460 dFossifyCalc[26713:332350] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 09:00:20.460 dFossifyCalc[26713:332350] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 09:00:20.460 dFossifyCalc[26713:332350] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:1253)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:65636)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 09:00:20.460 dFossifyCalc[26713:332350] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 09:00:20.460 dFossifyCalc[26713:332350] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:42)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:53)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:6)
## app's system log (last lines, full in sim-applog.log)
2026-12-29 09:00:20.460 Df dFossifyCalc[26713:5123e] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 09:00:20.460 Df dFossifyCalc[26713:5123e] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:1253)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:65636)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 09:00:20.460 Df dFossifyCalc[26713:5123e] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 09:00:20.460 Df dFossifyCalc[26713:5123e] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:42)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:53)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:6)
## where the time went
+0s start
+3s signed
+7s booted, home screen up
+10s installed
+11s launched
+30s watched 15s
+30s input tool ready
+41s steps done
+59s recording turned into GIF and contact sheet
+64s logs read, done
