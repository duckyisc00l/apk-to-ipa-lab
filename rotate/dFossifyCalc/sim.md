SUMMARY: PASS. launched, still running, crash reports 0, steps 2 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dfossifycalc (dFossifyCalc)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.dfossifycalc: 49080
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot up
ui up: Calculator | History | Unit converter | 0 | % | ^ | √ | ÷ | 7 | 8 | 9 | × | 4 | 5 | 6 | - | 1 | 2 | 3 | + | . | C | =
rotate left
shot left
ui left: Calculator | History | Unit converter | 0 | % | ^ | √ | ÷ | 7 | 8 | 9 | × | 4 | 5 | 6 | - | 1 | 2 | 3 | + | . | C | =
rotate portrait
shot back
ui back: Calculator | History | Unit converter | 0 | % | ^ | √ | ÷ | 7 | 8 | 9 | × | 4 | 5 | 6 | - | 1 | 2 | 3 | + | . | C | =
after the steps: still running
fps: median 10, p10 8, best 17 over 3 seconds of motion (118 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:7: lx-jni: field mNativePath J: not found
sim-console.log:9: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:10: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:20: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:23: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:25: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:38: objc[49080]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x115bb0310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:84: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:98: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:152: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:153: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 1.9 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image image -> ic_clock_vector.png
perf: image image -> ic_square_foot_vector.png
perf: image i#ffffffff -> ic_three_dots_vector.png
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 119 ms (background, from main())
perf: flat views 29, turned real: children 2, touches 22, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 3837 ms after launch, 1226 ms after main()
perf: startup (ms after main): app delegate 103, didFinishLaunching 322, native libraries 336, droid start 584, Application made 588, providers 618, Application.onCreate 641, window 673, SplashActivity.onCreate 1038, MainActivity resumed 1112, MainActivity.onCreate 1113, first frame 1226
perf: stall 179 ms = app code (taps, posts) 73 ms (inflating 52 ms, 4 layouts), frame pass 0 ms (measure+layout 5 ms), drawing 97 ms (42 views), other 8 ms
perf:   by view class (own ms x calls): MyAppBarLayout 22 ms (measure 0.7 x2, layout 0.0 x1, create 20.8 x1, attach 0.4 x1); MaterialToolbar 16 ms (measure 0.0 x2, layout 0.0 x1, create 16.0 x1, attach 0.2 x1); a_ 5 ms (measure 1.8 x292, layout 0.0 x22, create 2.7 x23, attach 0.5 x23); LinearLayout 1 ms (measure 0.1 x36, layout 1.0 x7, create 0.1 x6, attach 0.2 x6); NestedScrollView 1 ms (measure 0.0 x2, layout 0.0 x1, create 1.1 x1, attach 0.1 x1)
perf: 4 frames, main thread stalls 6 over 16.7 ms, 1 over 50 ms, longest 179.1 ms, runtime work 168 us avg, 273 us max | so far 1 s drawing, 6 stalls, 1 over 50 ms, longest 179.1 ms, work max 273 us
perf: flat views 53, turned real: children 2, touches 22, fade or turn 1, moving 0, overlap 0, used directly 0
perf: stall 96 ms = app code (taps, posts) 93 ms (inflating 6 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (9 views), other 1 ms
perf: warmed 74 view classes in 14 ms (background)
perf: stall 76 ms = app code (taps, posts) 69 ms (inflating 2 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (9 views), other 6 ms
perf: stall 116 ms = app code (taps, posts) 111 ms (inflating 4 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (9 views), other 4 ms
perf: warmed fallback fonts in 589 ms (background), each ms: 74 46 6 5 10 7 0 1 5 8 1 0 14 1 0 0 7 0
perf: text input warmed in 23 ms
perf: startup at 15 s (ms after main): app delegate 103, didFinishLaunching 322, native libraries 336, droid start 584, Application made 588, providers 618, Application.onCreate 641, window 673, SplashActivity.onCreate 1038, MainActivity resumed 1112, MainActivity.onCreate 1113, text input warmed 5735
perf: main thread busy 726 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:117
perf: stall 928 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 928 ms
perf: flat views 101, turned real: children 2, touches 22, fade or turn 3, moving 0, overlap 0, used directly 0
perf: 1 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 36.0 ms, runtime work 36 us avg, 36 us max | so far 2 s drawing, 16 stalls, 5 over 50 ms, longest 179.1 ms, work max 273 us
perf: 1 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 25.5 ms, runtime work 31 us avg, 31 us max | so far 3 s drawing, 18 stalls, 5 over 50 ms, longest 179.1 ms, work max 273 us
## last lines of the app's output
2026-12-29 08:33:28.888 dFossifyCalc[49080:137060] perf: 1 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 36.0 ms, runtime work 36 us avg, 36 us max | so far 2 s drawing, 16 stalls, 5 over 50 ms, longest 179.1 ms, work max 273 us
2026-12-29 08:33:38.185 dFossifyCalc[49080:137060] lab-rotate: asked for 2 portrait
2026-12-29 08:33:38.253 dFossifyCalc[49080:137060] droid: content frame 0,62 402x778 of 402x874 points
2026-12-29 08:33:38.918 dFossifyCalc[49080:137060] perf: 1 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 25.5 ms, runtime work 31 us avg, 31 us max | so far 3 s drawing, 18 stalls, 5 over 50 ms, longest 179.1 ms, work max 273 us
2026-12-29 08:33:47.528 dFossifyCalc[49080:137310] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 08:33:47.529 dFossifyCalc[49080:137310] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 08:33:47.529 dFossifyCalc[49080:137310] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 08:33:47.529 dFossifyCalc[49080:137310] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:1253)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:65636)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 08:33:47.529 dFossifyCalc[49080:137310] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:42)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:53)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 08:33:47.529 dFossifyCalc[49080:137310] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java:6)
## app's system log (last lines, full in sim-applog.log)
2026-12-29 08:33:47.529 Df dFossifyCalc[49080:2185e] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 08:33:47.529 Df dFossifyCalc[49080:2185e] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:1253)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:65636)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 08:33:47.529 Df dFossifyCalc[49080:2185e] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:42)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:53)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 08:33:47.529 Df dFossifyCalc[49080:2185e] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java:6)
## where the time went
+0s start
+3s signed
+7s booted, home screen up
+10s installed
+13s launched
+35s watched 15s
+35s input tool ready
+65s steps done
+103s recording turned into GIF and contact sheet
+108s logs read, done
