SUMMARY: PASS. launched, still running, crash reports 0, steps 2 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.yfossifynotes (yFossifyNotes)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.yfossifynotes: 99133
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot up
ui up: Notes | Search | Create a new note | Insert text here | Vertical scroll bar, 1 page | 0%
rotate left
shot left
ui left: Notes | Search | Create a new note | Insert text here | Vertical scroll bar, 1 page | 0%
rotate portrait
shot back
ui back: Notes | Search | Create a new note | Insert text here | Vertical scroll bar, 1 page | 0%
after the steps: still running
fps: median 13, p10 9, best 15 over 3 seconds of motion (124 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:9: lx-jni: field mNativePath J: not found
sim-console.log:11: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:12: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:23: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:24: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:29: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:54: objc[99133]: Class UIAccessibilityLoaderWebShared is implemented in both /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.vzlRps/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x1139c0310) and /private/var/run/com.apple.security.crypte
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x10 similar]
sim-applog.log:4: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:7: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x3 similar]
sim-applog.log:9: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:12: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x6 similar]
sim-applog.log:13: [com.apple.runningboard:process] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:18: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:21: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:25: [com.apple.FrontBoard:SceneExtension] <compose failure [shared UUID]>   [x43 similar]
sim-applog.log:28: [com.apple.FrontBoard:Common] <compose failure [shared UUID]>   [x10 similar]
sim-applog.log:33: [com.apple.runningboard:general] <compose failure [shared UUID]>
sim-applog.log:72: [com.apple.dt.xctest:Default] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:77: [com.apple.app_launch_measurement:ApplicationLaunch] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:78: [com.apple.UIKit:UIScreen] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:80: [com.apple.Accessibility:AXSupportCommon] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:87: [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>   [x55 similar]
... and 28 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 5.7 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image AppCompatImageView#7f09030d -> ic_chevron_left_vector.png
perf: image AppCompatImageView#7f09030b -> ic_chevron_right_vector.png
perf: image AppCompatImageView#7f090305 -> ic_cross_vector.png
perf: image image -> ic_save_vector.png
perf: image image -> ic_search_vector.png
perf: image image -> ic_folder_open_vector.png
perf: image image -> ic_plus_vector.png
perf: image image -> ic_plus_vector.png
perf: image image -> ic_search_vector.png
perf: image image -> ic_plus_vector.png
perf: image i#ffffffff -> ic_three_dots_vector.png
perf: warmed the main font in 105 ms (background, from main())
perf: first text measure on the main thread 0 ms
perf: slow draw 111 ms in p.i#ffffffff 72x72
perf: flat views 14, turned real: children 2, touches 5, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 7527 ms after launch, 1126 ms after main()
perf: startup (ms after main): app delegate 51, didFinishLaunching 354, native libraries 367, droid start 575, Application made 577, providers 613, Application.onCreate 635, window 707, SplashActivity.onCreate 876, MainActivity resumed 962, MainActivity.onCreate 962, first frame 1126
perf: stall 225 ms = app code (taps, posts) 64 ms (inflating 38 ms, 40 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 132 ms (18 views), other 28 ms
perf:   by view class (own ms x calls): MaterialToolbar 10 ms (measure 0.0 x2, layout 0.0 x1, create 10.2 x1, attach 0.2 x1); MyAppBarLayout 8 ms (measure 0.4 x2, layout 0.0 x1, create 7.6 x1, attach 0.3 x1); AppCompatImageView 1 ms (create 0.6 x3, attach 0.5 x3)
perf: stall 87 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 86 ms
perf: image AppCompatImageView#7f09025f -> ic_lock_vector.png
perf: stall 52 ms = app code (taps, posts) 38 ms (inflating 21 ms, 6 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (3 views), other 14 ms
perf: image AppCompatImageView#7f09025f -> ic_lock_vector.png
perf: 9 frames, main thread stalls 8 over 16.7 ms, 3 over 50 ms, longest 225.1 ms, runtime work 521 us avg, 1410 us max | so far 1 s drawing, 8 stalls, 3 over 50 ms, longest 225.1 ms, work max 1410 us
perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 55 ms
perf: warmed 98 view classes in 4 ms (background)
perf: warmed fallback fonts in 444 ms (background), each ms: 11 2 5 1 2 3 0 2 1 2 4 0 1 0 0 0 1 0
perf: text input warmed in 96 ms
perf: stall 97 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 97 ms
perf: startup at 15 s (ms after main): app delegate 51, didFinishLaunching 354, native libraries 367, droid start 575, Application made 577, providers 613, Application.onCreate 635, window 707, SplashActivity.onCreate 876, MainActivity resumed 962, MainActivity.onCreate 962, text input warmed 5847
perf: stall 120 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 6 ms), drawing 0 ms (0 views), other 120 ms
perf: flat views 22, turned real: children 2, touches 7, fade or turn 0, moving 0, overlap 2, used directly 0
perf: 1 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 120.1 ms, runtime work 57 us avg, 57 us max | so far 2 s drawing, 17 stalls, 6 over 50 ms, longest 225.1 ms, work max 1410 us
perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.3 ms, runtime work 18 us avg, 18 us max | so far 3 s drawing, 18 stalls, 6 over 50 ms, longest 225.1 ms, work max 1410 us
## last lines of the app's output
2026-12-29 12:31:10.356 yFossifyNotes[99133:261957] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:85)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:31:10.356 yFossifyNotes[99133:261957] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:31:10.356 yFossifyNotes[99133:261957] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:31:10.357 yFossifyNotes[99133:261957] droid-thread: arch_disk_io_0 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:31:15.044 yFossifyNotes[99133:260818] lab-rotate: asked for 1 left
2026-12-29 12:31:15.120 yFossifyNotes[99133:260818] droid: content frame 62,0 750x382 of 874x402 points
2026-12-29 12:31:15.214 yFossifyNotes[99133:260818] perf: stall 120 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 6 ms), drawing 0 ms (0 views), other 120 ms
2026-12-29 12:31:15.215 yFossifyNotes[99133:260818] perf: flat views 22, turned real: children 2, touches 7, fade or turn 0, moving 0, overlap 2, used directly 0
2026-12-29 12:31:15.637 yFossifyNotes[99133:260818] perf: 1 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 120.1 ms, runtime work 57 us avg, 57 us max | so far 2 s drawing, 17 stalls, 6 over 50 ms, longest 225.1 ms, work max 1410 us
2026-12-29 12:31:20.366 yFossifyNotes[99133:260818] ax: check ok, 0 views hold painted text, 0 elements
2026-12-29 12:31:24.538 yFossifyNotes[99133:260818] lab-rotate: asked for 2 portrait
2026-12-29 12:31:24.577 yFossifyNotes[99133:260818] droid: content frame 0,62 402x778 of 402x874 points
2026-12-29 12:31:24.656 yFossifyNotes[99133:260818] perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.3 ms, runtime work 18 us avg, 18 us max | so far 3 s drawing, 18 stalls, 6 over 50 ms, longest 225.1 ms, work max 1410 us
## app's system log (last lines, full in sim-applog.log)
2026-12-29 12:31:14.917 Df yFossifyNotes[99133:3fad2] [com.apple.UIKit:KeyboardScene] <compose failure [shared UUID]>
2026-12-29 12:31:14.918 Df yFossifyNotes[99133:3fad2] [com.apple.UIKit:AppLifecycle] <compose failure [shared UUID]>
2026-12-29 12:31:14.918 Df yFossifyNotes[99133:3fad2] [com.apple.UIKit:Orientation] <compose failure [shared UUID]>
2026-12-29 12:31:14.918 Df yFossifyNotes[99133:3fad2] [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>
2026-12-29 12:31:14.919 Df yFossifyNotes[99133:3fad2] [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>
2026-12-29 12:31:14.919 Df yFossifyNotes[99133:3fad2] [com.apple.UIKit:KeyboardScene] <compose failure [shared UUID]>
2026-12-29 12:31:14.920 Df yFossifyNotes[99133:3fad2] [com.apple.UIKit:AppLifecycle] <compose failure [shared UUID]>
2026-12-29 12:31:14.921 Df yFossifyNotes[99133:3fad2] [com.apple.UIKit:ScenePostSettingsUpdateResponse] <compose failure [shared UUID]>
2026-12-29 12:31:15.320 Df yFossifyNotes[99133:3fad2] perf: 1 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 120.1 ms, runtime work 57 us avg, 57 us max | so far 2 s drawing, 17 stalls, 6 over 50 ms, longest 225.1 ms, work max 1410 us
2026-12-29 12:31:20.049 Df yFossifyNotes[99133:3fad2] ax: check ok, 0 views hold painted text, 0 elements
2026-12-29 12:31:24.221 Df yFossifyNotes[99133:3fad2] (labrotate.dylib) lab-rotate: asked for 2 portrait
2026-12-29 12:31:24.222 Df yFossifyNotes[99133:3fad2] [com.apple.FrontBoard:SceneClient] <compose failure [shared UUID]>
2026-12-29 12:31:24.253 Df yFossifyNotes[99133:3fad2] [com.apple.UIKit:AppLifecycle] <compose failure [shared UUID]>
2026-12-29 12:31:24.254 Df yFossifyNotes[99133:3fad2] [com.apple.UIKit:Orientation] <compose failure [shared UUID]>
2026-12-29 12:31:24.254 Df yFossifyNotes[99133:3fad2] [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>
2026-12-29 12:31:24.260 Df yFossifyNotes[99133:3fad2] droid: content frame 0,62 402x778 of 402x874 points
2026-12-29 12:31:24.265 Df yFossifyNotes[99133:3fad2] [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>
2026-12-29 12:31:24.265 Df yFossifyNotes[99133:3fad2] [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>
2026-12-29 12:31:24.311 Df yFossifyNotes[99133:3fad2] [com.apple.UIKit:AppLifecycle] <compose failure [shared UUID]>
2026-12-29 12:31:24.312 Df yFossifyNotes[99133:3fad2] [com.apple.UIKit:Orientation] <compose failure [shared UUID]>
2026-12-29 12:31:24.312 Df yFossifyNotes[99133:3fad2] [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>
2026-12-29 12:31:24.313 Df yFossifyNotes[99133:3fad2] [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>
2026-12-29 12:31:24.316 Df yFossifyNotes[99133:3fad2] [com.apple.UIKit:AppLifecycle] <compose failure [shared UUID]>
2026-12-29 12:31:24.322 Df yFossifyNotes[99133:3fad2] [com.apple.UIKit:KeyboardScene] <compose failure [shared UUID]>
2026-12-29 12:31:24.339 Df yFossifyNotes[99133:3fad2] perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.3 ms, runtime work 18 us avg, 18 us max | so far 3 s drawing, 18 stalls, 6 over 50 ms, longest 225.1 ms, work max 1410 us
## where the time went
+0s start
+3s signed
+7s booted, home screen up
+10s installed
+12s launched
+32s watched 15s
+32s input tool ready
+60s steps done
+91s recording turned into GIF and contact sheet
+96s logs read, done
