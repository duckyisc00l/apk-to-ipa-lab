SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dfossifycalc (dFossifyCalc)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
app launched with: -AppleLanguages (ar) -AppleLocale ar_SA
com.duckyisc00l.dfossifycalc: 86198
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
sim-console.log:5: lx-jni: field mNativePath J: not found
sim-console.log:7: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:8: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:20: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:23: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:25: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:38: objc[86198]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x115c44310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:82: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:96: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:152: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:153: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 1.8 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image image -> ic_clock_vector.png
perf: image image -> ic_square_foot_vector.png
perf: image i#ffffffff -> ic_three_dots_vector.png
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 339 ms (background, from main())
perf: flat views 29, turned real: children 2, touches 22, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 3891 ms after launch, 1630 ms after main()
perf: startup (ms after main): app delegate 169, didFinishLaunching 485, native libraries 505, droid start 829, Application made 836, providers 862, Application.onCreate 890, window 940, SplashActivity.onCreate 1388, MainActivity resumed 1532, MainActivity.onCreate 1532, first frame 1630
perf: stall 220 ms = app code (taps, posts) 130 ms (inflating 95 ms, 4 layouts), frame pass 0 ms (measure+layout 4 ms), drawing 73 ms (42 views), other 16 ms
perf:   by view class (own ms x calls): MaterialToolbar 21 ms (measure 0.0 x2, layout 0.0 x1, create 20.7 x1, attach 0.6 x1); MyAppBarLayout 15 ms (measure 0.7 x2, layout 0.0 x1, create 14.0 x1, attach 0.6 x1); a_ 5 ms (measure 1.3 x292, layout 0.0 x22, create 3.6 x23, attach 0.6 x23); NestedScrollView 1 ms (measure 0.0 x2, layout 0.0 x1, create 1.5 x1, attach 0.1 x1); LinearLayout 1 ms (measure 0.1 x36, layout 1.0 x7, create 0.2 x6, attach 0.2 x6)
perf: 6 frames, main thread stalls 6 over 16.7 ms, 1 over 50 ms, longest 220.0 ms, runtime work 195 us avg, 505 us max | so far 1 s drawing, 6 stalls, 1 over 50 ms, longest 220.0 ms, work max 505 us
perf: flat views 53, turned real: children 2, touches 22, fade or turn 1, moving 0, overlap 0, used directly 0
perf: stall 77 ms = app code (taps, posts) 71 ms (inflating 2 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (9 views), other 5 ms
perf: stall 54 ms = app code (taps, posts) 49 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (9 views), other 4 ms
perf: warmed 74 view classes in 1 ms (background)
perf: stall 82 ms = app code (taps, posts) 78 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (9 views), other 2 ms
perf: warmed fallback fonts in 447 ms (background), each ms: 20 2 2 5 1 1 0 2 1 1 1 1 3 0 1 0 1 0
perf: text input warmed in 14 ms
perf: startup at 15 s (ms after main): app delegate 169, didFinishLaunching 485, native libraries 505, droid start 829, Application made 836, providers 862, Application.onCreate 890, window 940, SplashActivity.onCreate 1388, MainActivity resumed 1532, MainActivity.onCreate 1532, text input warmed 5988
## last lines of the app's output
2026-12-29 08:45:37.857 dFossifyCalc[86198:231098] perf: warmed fallback fonts in 447 ms (background), each ms: 20 2 2 5 1 1 0 2 1 1 1 1 3 0 1 0 1 0
2026-12-29 08:45:38.817 dFossifyCalc[86198:230925] perf: text input warmed in 14 ms
2026-12-29 08:45:39.499 dFossifyCalc[86198:231831] D/ProfileInstaller: Installing profile for org.fossify.math
2026-12-29 08:45:47.834 dFossifyCalc[86198:230925] perf: startup at 15 s (ms after main): app delegate 169, didFinishLaunching 485, native libraries 505, droid start 829, Application made 836, providers 862, Application.onCreate 890, window 940, SplashActivity.onCreate 1388, MainActivity resumed 1532, MainActivity.onCreate 1532, text input warmed 5988
2026-12-29 08:45:53.726 dFossifyCalc[86198:231117] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:1253)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:65636)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 08:45:53.727 dFossifyCalc[86198:231117] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 08:45:53.728 dFossifyCalc[86198:231117] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 08:45:53.728 dFossifyCalc[86198:231117] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:42)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:53)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 08:45:53.728 dFossifyCalc[86198:231117] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 08:45:53.728 dFossifyCalc[86198:231117] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 08:45:53.727 Df dFossifyCalc[86198:386cd] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 08:45:53.728 Df dFossifyCalc[86198:386cd] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:42)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:53)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 08:45:53.728 Df dFossifyCalc[86198:386cd] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 08:45:53.728 Df dFossifyCalc[86198:386cd] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
## where the time went
+0s start
+3s signed
+7s booted, home screen up
+9s installed
+11s launched
+28s watched 15s
+28s input tool ready
+37s steps done
+52s recording turned into GIF and contact sheet
+55s logs read, done
