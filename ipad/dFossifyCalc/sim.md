SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dfossifycalc (dFossifyCalc)
simulator: iPad B162E23C-3E15-4C71-AEEE-BEE2161DE1D6
Mach-O 64-bit executable arm64
com.duckyisc00l.dfossifycalc: 63397
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 546x786 points (steps may give X and Y in points or as 50%)
shot main
ui main: Calculator | History | Unit converter | Settings | 0 | % | ^ | √ | ÷ | 7 | 8 | 9 | × | 4 | 5 | 6 | - | 1 | 2 | 3 | + | . | C | =
after the steps: still running
fps: no motion seen (3 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:9: lx-jni: field mNativePath J: not found
sim-console.log:11: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:12: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:21: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:22: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:25: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:47: objc[63397]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x116fbc310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:86: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:93: [com.apple.UIKit:UIFocus] Failed to update focus with context <UIFocusUpdateContext: 0x10e111180; previouslyFocusedItem: (nil); nextFocusedItem: (nil); focusHeading: None>. No additional info available.   [x7 similar]
sim-applog.log:103: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:162: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:163: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:232: [com.apple.BoardServices:XPCErrors] [C:3] Alloc com.apple.PointerUI.pointeruid.service
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 1.6 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image image -> ic_clock_vector.png
perf: image image -> ic_square_foot_vector.png
perf: image image -> ic_settings_cog_vector.png
perf: image i#ffffffff -> ic_three_dots_vector.png
perf: first text measure on the main thread 0 ms
perf: flat views 30, turned real: children 2, touches 22, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 60 ms (background, from main())
perf: first frame 3461 ms after launch, 1148 ms after main()
perf: startup (ms after main): app delegate 73, didFinishLaunching 280, native libraries 286, droid start 455, Application made 456, providers 470, Application.onCreate 481, window 493, SplashActivity.onCreate 845, MainActivity resumed 927, MainActivity.onCreate 927, first frame 1148
perf: stall 299 ms = app code (taps, posts) 90 ms (inflating 62 ms, 5 layouts), frame pass 0 ms (measure+layout 6 ms), drawing 142 ms (43 views), other 66 ms
perf:   by view class (own ms x calls): MaterialToolbar 27 ms (measure 0.0 x2, layout 0.0 x1, create 27.3 x1, attach 0.2 x1); MyAppBarLayout 11 ms (measure 0.7 x2, layout 0.0 x1, create 9.9 x1, attach 0.4 x1); a_ 7 ms (measure 3.2 x292, layout 0.0 x22, create 3.8 x23, attach 0.8 x23); NestedScrollView 2 ms (measure 0.0 x2, layout 0.0 x1, create 1.2 x1, attach 0.9 x1); CoordinatorLayout 1 ms (measure 0.2 x2, layout 0.9 x1); LinearLayout 1 ms (measure 0.1 x36, layout 0.5 x7, create 0.2 x6, attach 0.2 x6)
perf: stall 136 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 136 ms
perf: 3 frames, main thread stalls 5 over 16.7 ms, 2 over 50 ms, longest 299.6 ms, runtime work 338 us avg, 414 us max | so far 1 s drawing, 5 stalls, 2 over 50 ms, longest 299.6 ms, work max 414 us
perf: flat views 54, turned real: children 2, touches 22, fade or turn 1, moving 0, overlap 0, used directly 0
perf: warmed 74 view classes in 6 ms (background)
perf: stall 153 ms = app code (taps, posts) 88 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (9 views), other 63 ms
perf: stall 80 ms = app code (taps, posts) 44 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (9 views), other 35 ms
perf: stall 80 ms = app code (taps, posts) 54 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (9 views), other 24 ms
perf: warmed fallback fonts in 865 ms (background), each ms: 286 76 9 8 10 13 0 4 0 25 1 2 6 7 8 0 0 0
perf: text input warmed in 226 ms
perf: stall 232 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 232 ms
perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
perf: startup at 15 s (ms after main): app delegate 73, didFinishLaunching 280, native libraries 286, droid start 455, Application made 456, providers 470, Application.onCreate 481, window 493, SplashActivity.onCreate 845, MainActivity resumed 927, MainActivity.onCreate 927, text input warmed 5740
## last lines of the app's output
2026-12-29 09:13:48.388 dFossifyCalc[63397:426996] perf: stall 232 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 232 ms
2026-12-29 09:13:48.442 dFossifyCalc[63397:426996] perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
2026-12-29 09:13:48.987 dFossifyCalc[63397:428639] D/ProfileInstaller: Installing profile for org.fossify.math
2026-12-29 09:13:57.653 dFossifyCalc[63397:426996] perf: startup at 15 s (ms after main): app delegate 73, didFinishLaunching 280, native libraries 286, droid start 455, Application made 456, providers 470, Application.onCreate 481, window 493, SplashActivity.onCreate 845, MainActivity resumed 927, MainActivity.onCreate 927, text input warmed 5740
2026-12-29 09:14:03.148 dFossifyCalc[63397:427061] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 09:14:03.148 dFossifyCalc[63397:427061] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 09:14:03.149 dFossifyCalc[63397:427061] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 09:14:03.149 dFossifyCalc[63397:427061] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 09:14:03.149 dFossifyCalc[63397:427061] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:1253)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:65636)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 09:14:03.149 dFossifyCalc[63397:427061] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:42)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:53)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:6)
## app's system log (last lines, full in sim-applog.log)
2026-12-29 09:14:03.148 Df dFossifyCalc[63397:68435] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 09:14:03.149 Df dFossifyCalc[63397:68435] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 09:14:03.149 Df dFossifyCalc[63397:68435] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:1253)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:65636)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java:6)
2026-12-29 09:14:03.149 Df dFossifyCalc[63397:68435] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:42)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:53)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:6)
## where the time went
+0s start
+4s signed
+8s booted, home screen up
+9s installed
+12s launched
+30s watched 15s
+30s input tool ready
+41s steps done
+59s recording turned into GIF and contact sheet
+61s logs read, done
