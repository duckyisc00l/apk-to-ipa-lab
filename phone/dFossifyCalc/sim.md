SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dfossifycalc (dFossifyCalc)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.dfossifycalc: 16416
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot main
ui main: Calculator | History | Unit converter | 0 | % | ^ | √ | ÷ | 7 | 8 | 9 | × | 4 | 5 | 6 | - | 1 | 2 | 3 | + | . | C | =
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:8: lx-jni: field mNativePath J: not found
sim-console.log:10: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:11: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:21: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:22: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:27: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:58: objc[16416]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x112404310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:84: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:99: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:152: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:153: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 2 s, process start to main() 2.2 s (loading the program; ps gives whole seconds)
perf: probe on
perf: stall 56 ms = app code (taps, posts) 36 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 85 ms (1 views), other 0 ms
perf: image image -> ic_clock_vector.png
perf: image image -> ic_square_foot_vector.png
perf: image i#ffffffff -> ic_three_dots_vector.png
perf: first text measure on the main thread 0 ms
perf: flat views 29, turned real: children 2, touches 22, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 140 ms (background, from main())
perf: first frame 7878 ms after launch, 3806 ms after main()
perf: startup (ms after main): app delegate 141, didFinishLaunching 526, native libraries 535, droid start 871, Application made 876, providers 906, Application.onCreate 925, window 978, SplashActivity.onCreate 3555, MainActivity resumed 3673, MainActivity.onCreate 3673, first frame 3806
perf: stall 228 ms = app code (taps, posts) 104 ms (inflating 73 ms, 4 layouts), frame pass 0 ms (measure+layout 4 ms), drawing 101 ms (42 views), other 22 ms
perf:   by view class (own ms x calls): MaterialToolbar 35 ms (measure 0.0 x2, layout 0.0 x1, create 34.4 x1, attach 1.0 x1); MyAppBarLayout 15 ms (measure 0.9 x2, layout 0.0 x1, create 13.5 x1, attach 1.4 x1); a_ 7 ms (measure 1.9 x292, layout 0.0 x22, create 4.1 x23, attach 1.4 x23); LinearLayout 1 ms (measure 0.1 x36, layout 0.5 x7, create 0.2 x6, attach 0.4 x6); NestedScrollView 1 ms (measure 0.0 x2, layout 0.0 x1, create 0.8 x1, attach 0.4 x1)
perf: warmed 74 view classes in 5 ms (background)
perf: main thread busy 754 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:117
perf: stall 1657 ms = app code (taps, posts) 4 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1652 ms
perf: 3 frames, main thread stalls 3 over 16.7 ms, 3 over 50 ms, longest 1657.5 ms, runtime work 209 us avg, 394 us max | so far 1 s drawing, 3 stalls, 3 over 50 ms, longest 1657.5 ms, work max 394 us
perf: main thread busy 1511 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:117
perf: flat views 53, turned real: children 2, touches 22, fade or turn 1, moving 0, overlap 0, used directly 0
perf: stall 162 ms = app code (taps, posts) 157 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (9 views), other 3 ms
perf: stall 96 ms = app code (taps, posts) 86 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (9 views), other 9 ms
perf: stall 132 ms = app code (taps, posts) 128 ms (inflating 2 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (9 views), other 2 ms
perf: 1 frames, main thread stalls 5 over 16.7 ms, 3 over 50 ms, longest 162.1 ms, runtime work 160 us avg, 160 us max | so far 2 s drawing, 8 stalls, 6 over 50 ms, longest 1657.5 ms, work max 394 us
perf: main thread busy 773 ms, at: UIControl.$m$initWithFrame$ < UIControl.init < UIControl.<init>:85 < UITextField.<init>:53 < INode$4.run < RunnableAsObjCBlockMarshaler.invoked:11 < UIApplication.main < UIApplication.main:437 < Main.main:117
perf: main thread busy 1521 ms, at: $M.objc_msgSend_object < $M.objc_msgSend_object_instance:467 < UIView.addSubview < INode$4.run < RunnableAsObjCBlockMarshaler.invoked:11 < UIApplication.main < UIApplication.main:437 < Main.main:117
perf: text input warmed in 1569 ms
perf: stall 1575 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1575 ms
perf: stall 439 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 439 ms
perf: stall 92 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 92 ms
perf: stall 80 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 80 ms
perf: warmed fallback fonts in 3936 ms (background), each ms: 2592 444 24 16 10 215 0 34 66 18 3 5 6 4 1 0 42 0
perf: startup at 15 s (ms after main): app delegate 141, didFinishLaunching 526, native libraries 535, droid start 871, Application made 876, providers 906, Application.onCreate 925, window 978, SplashActivity.onCreate 3555, MainActivity resumed 3673, MainActivity.onCreate 3673, text input warmed 9039
perf: stall 260 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 260 ms
## last lines of the app's output
2026-12-29 08:21:48.862 dFossifyCalc[16416:52799] perf: warmed fallback fonts in 3936 ms (background), each ms: 2592 444 24 16 10 215 0 34 66 18 3 5 6 4 1 0 42 0
2026-12-29 08:21:53.219 dFossifyCalc[16416:52513] perf: startup at 15 s (ms after main): app delegate 141, didFinishLaunching 526, native libraries 535, droid start 871, Application made 876, providers 906, Application.onCreate 925, window 978, SplashActivity.onCreate 3555, MainActivity resumed 3673, MainActivity.onCreate 3673, text input warmed 9039
2026-12-29 08:21:58.446 dFossifyCalc[16416:52513] perf: stall 260 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 260 ms
2026-12-29 08:21:59.158 dFossifyCalc[16416:52842] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 08:21:59.159 dFossifyCalc[16416:52842] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 08:21:59.159 dFossifyCalc[16416:52842] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 08:21:59.160 dFossifyCalc[16416:52842] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 08:21:59.160 dFossifyCalc[16416:52842] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:1253)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:65636)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 08:21:59.160 dFossifyCalc[16416:52842] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:42)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:53)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 08:22:09.822 dFossifyCalc[16416:52513] ax: check ok, 0 views hold painted text, 0 elements
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 08:21:59.160 Df dFossifyCalc[16416:ce6a] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 08:21:59.160 Df dFossifyCalc[16416:ce6a] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:1253)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:65636)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 08:21:59.160 Df dFossifyCalc[16416:ce6a] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:42)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:53)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 08:22:09.822 Df dFossifyCalc[16416:cd21] ax: check ok, 0 views hold painted text, 0 elements
## where the time went
+0s start
+3s signed
+16s booted, home screen up
+24s installed
+27s launched
+46s watched 15s
+46s input tool ready
+59s steps done
+79s recording turned into GIF and contact sheet
+87s logs read, done
