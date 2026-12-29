SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dfossifycalc (dFossifyCalc)
simulator: iPhone 16e 9BCEBB3C-0C28-41F3-AB47-A863C2F4A483
Mach-O 64-bit executable arm64
com.duckyisc00l.dfossifycalc: 551
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 390x844 points (steps may give X and Y in points or as 50%)
shot main
ui main: Calculator | History | Unit converter | 0 | % | ^ | √ | ÷ | 7 | 8 | 9 | × | 4 | 5 | 6 | - | 1 | 2 | 3 | + | . | C | =
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:9: lx-jni: field mNativePath J: not found
sim-console.log:11: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:12: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:21: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:23: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:25: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:85: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:99: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:152: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:153: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 2.7 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image image -> ic_clock_vector.png
perf: image image -> ic_square_foot_vector.png
perf: image i#ffffffff -> ic_three_dots_vector.png
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 124 ms (background, from main())
perf: flat views 29, turned real: children 2, touches 22, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 4433 ms after launch, 1499 ms after main()
perf: startup (ms after main): app delegate 242, didFinishLaunching 460, native libraries 473, droid start 775, Application made 779, providers 807, Application.onCreate 855, window 911, SplashActivity.onCreate 1255, MainActivity resumed 1349, MainActivity.onCreate 1349, first frame 1499
perf: stall 237 ms = app code (taps, posts) 96 ms (inflating 66 ms, 4 layouts), frame pass 0 ms (measure+layout 5 ms), drawing 110 ms (42 views), other 30 ms
perf:   by view class (own ms x calls): MaterialToolbar 32 ms (measure 0.0 x2, layout 0.0 x1, create 31.8 x1, attach 0.2 x1); MyAppBarLayout 13 ms (measure 1.0 x2, layout 0.0 x1, create 12.4 x1, attach 0.4 x1); a_ 8 ms (measure 2.7 x292, layout 0.0 x22, create 4.4 x23, attach 1.2 x23); NestedScrollView 1 ms (measure 0.0 x2, layout 0.0 x1, create 1.6 x1, attach 0.1 x1); LinearLayout 1 ms (measure 0.1 x36, layout 0.5 x7, create 0.2 x6, attach 0.2 x6)
perf: stall 93 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 93 ms
perf: 3 frames, main thread stalls 5 over 16.7 ms, 2 over 50 ms, longest 237.2 ms, runtime work 317 us avg, 508 us max | so far 1 s drawing, 5 stalls, 2 over 50 ms, longest 237.2 ms, work max 508 us
perf: flat views 53, turned real: children 2, touches 22, fade or turn 1, moving 0, overlap 0, used directly 0
perf: warmed 74 view classes in 4 ms (background)
perf: stall 146 ms = app code (taps, posts) 139 ms (inflating 2 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (9 views), other 5 ms
perf: stall 81 ms = app code (taps, posts) 77 ms (inflating 3 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (9 views), other 3 ms
perf: stall 120 ms = app code (taps, posts) 116 ms (inflating 5 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (9 views), other 2 ms
perf: warmed fallback fonts in 704 ms (background), each ms: 101 79 22 9 8 26 0 7 26 15 3 4 2 3 3 0 1 0
perf: text input warmed in 36 ms
perf: startup at 15 s (ms after main): app delegate 242, didFinishLaunching 460, native libraries 473, droid start 775, Application made 779, providers 807, Application.onCreate 855, window 911, SplashActivity.onCreate 1255, MainActivity resumed 1349, MainActivity.onCreate 1349, text input warmed 5996
## last lines of the app's output
2026-12-29 09:27:06.662 dFossifyCalc[551:521713] perf: text input warmed in 36 ms
2026-12-29 09:27:07.330 dFossifyCalc[551:523181] D/ProfileInstaller: Installing profile for org.fossify.math
2026-12-29 09:27:15.675 dFossifyCalc[551:521713] perf: startup at 15 s (ms after main): app delegate 242, didFinishLaunching 460, native libraries 473, droid start 775, Application made 779, providers 807, Application.onCreate 855, window 911, SplashActivity.onCreate 1255, MainActivity resumed 1349, MainActivity.onCreate 1349, text input warmed 5996
2026-12-29 09:27:21.568 dFossifyCalc[551:521969] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:1253)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:65636)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 09:27:21.568 dFossifyCalc[551:521969] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:42)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:53)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 09:27:21.569 dFossifyCalc[551:521969] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 09:27:21.569 dFossifyCalc[551:521969] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 09:27:21.569 dFossifyCalc[551:521969] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 09:27:21.569 dFossifyCalc[551:521969] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 09:27:31.537 dFossifyCalc[551:521713] ax: check ok, 0 views hold painted text, 0 elements
## app's system log (last lines, full in sim-applog.log)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:53)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 09:27:21.569 Df dFossifyCalc[551:7f6f1] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 09:27:21.569 Df dFossifyCalc[551:7f6f1] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 09:27:21.569 Df dFossifyCalc[551:7f6f1] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 09:27:21.569 Df dFossifyCalc[551:7f6f1] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 09:27:31.536 Df dFossifyCalc[551:7f5f1] ax: check ok, 0 views hold painted text, 0 elements
## where the time went
+0s start
+3s signed
+11s booted, home screen up
+15s installed
+17s launched
+40s watched 15s
+40s input tool ready
+55s steps done
+72s recording turned into GIF and contact sheet
+74s logs read, done
