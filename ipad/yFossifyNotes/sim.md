SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.yfossifynotes (yFossifyNotes)
simulator: iPad Pro 11-inch 1EEB425B-5A57-400D-A945-61577C0AC32F
Mach-O 64-bit executable arm64
com.duckyisc00l.yfossifynotes: 33063
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 556x806 points (steps may give X and Y in points or as 50%)
shot main
ui main: Notes | Search | Create a new note | Share | Settings | Insert text here | Vertical scroll bar, 1 page | 0%
after the steps: still running
fps: no motion seen (2 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:3: lx-jni: field mNativePath J: not found
sim-console.log:5: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:6: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:9: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:10: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:21: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:24: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:31: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:59: objc[33063]: Class UIAccessibilityLoaderWebShared is implemented in both /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.vzlRps/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x1115b8310) and /private/var/run/com.apple.security.crypte
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x11 similar]
sim-applog.log:4: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:7: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x3 similar]
sim-applog.log:9: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:12: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x5 similar]
sim-applog.log:13: [com.apple.runningboard:process] <compose failure [shared UUID]>
sim-applog.log:17: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x11 similar]
sim-applog.log:19: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:25: [com.apple.FrontBoard:SceneExtension] <compose failure [shared UUID]>   [x42 similar]
sim-applog.log:26: [com.apple.FrontBoard:Common] <compose failure [shared UUID]>   [x10 similar]
sim-applog.log:32: [com.apple.runningboard:general] <compose failure [shared UUID]>
sim-applog.log:66: [com.apple.dt.xctest:Default] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:71: [com.apple.app_launch_measurement:ApplicationLaunch] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:72: [com.apple.UIKit:UIScreen] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:74: [com.apple.Accessibility:AXSupportCommon] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:81: [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>   [x46 similar]
... and 48 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 4.7 s (loading the program; ps gives whole seconds)
perf: probe on
perf: slow draw 203 ms in android.widget.FrameLayout#ffffffff 0x0
perf: stall 83 ms = app code (taps, posts) 23 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 203 ms (1 views), other 0 ms
perf: image AppCompatImageView#7f09030d -> ic_chevron_left_vector.png
perf: image AppCompatImageView#7f09030b -> ic_chevron_right_vector.png
perf: image AppCompatImageView#7f090305 -> ic_cross_vector.png
perf: image image -> ic_save_vector.png
perf: image image -> ic_search_vector.png
perf: image image -> ic_folder_open_vector.png
perf: image image -> ic_plus_vector.png
perf: image image -> ic_plus_vector.png
perf: image image -> ic_sort_vector.png
perf: image image -> ic_share_vector.png
perf: image image -> ic_search_vector.png
perf: image image -> ic_plus_vector.png
perf: image image -> ic_share_vector.png
perf: image image -> ic_delete_vector.png
perf: image i#ffffffff -> ic_three_dots_vector.png
perf: flat views 14, turned real: children 2, touches 5, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 397 ms (background, from main())
perf: first text measure on the main thread 0 ms
perf: first frame 6835 ms after launch, 1186 ms after main()
perf: startup (ms after main): app delegate 39, didFinishLaunching 307, native libraries 316, droid start 524, Application made 526, providers 546, Application.onCreate 562, window 576, SplashActivity.onCreate 858, MainActivity resumed 970, MainActivity.onCreate 970, first frame 1186
perf: stall 267 ms = app code (taps, posts) 54 ms (inflating 31 ms, 50 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 43 ms (20 views), other 169 ms
perf:   by view class (own ms x calls): MaterialToolbar 12 ms (measure 0.0 x2, layout 0.0 x1, create 11.9 x1, attach 0.2 x1); MyAppBarLayout 7 ms (measure 0.4 x2, layout 0.0 x1, create 7.1 x1, attach 0.3 x1)
perf: stall 54 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 54 ms
perf: image AppCompatImageView#7f09025f -> ic_lock_vector.png
perf: image image -> ic_settings_cog_vector.png
perf: stall 58 ms = app code (taps, posts) 36 ms (inflating 22 ms, 10 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (4 views), other 20 ms
perf: 8 frames, main thread stalls 5 over 16.7 ms, 4 over 50 ms, longest 267.3 ms, runtime work 340 us avg, 886 us max | so far 1 s drawing, 5 stalls, 4 over 50 ms, longest 267.3 ms, work max 886 us
perf: warmed 98 view classes in 2 ms (background)
perf: warmed fallback fonts in 692 ms (background), each ms: 156 88 9 7 3 10 0 4 2 7 2 1 3 0 0 0 3 0
perf: text input warmed in 19 ms
perf: startup at 15 s (ms after main): app delegate 39, didFinishLaunching 307, native libraries 316, droid start 524, Application made 526, providers 546, Application.onCreate 562, window 576, SplashActivity.onCreate 858, MainActivity resumed 970, MainActivity.onCreate 970, text input warmed 5604
## last lines of the app's output
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:51:28.274 yFossifyNotes[33063:349691] droid-thread: FinalizerWatchdogDaemon TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.sleepFor(Daemons.java:243)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForFinalization(Daemons.java:255)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:213)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:51:28.275 yFossifyNotes[33063:349691] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:85)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:51:28.275 yFossifyNotes[33063:349691] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 12:51:28.275 yFossifyNotes[33063:349691] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:51:28.275 yFossifyNotes[33063:349691] droid-thread: arch_disk_io_0 WAITING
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
2026-12-29 12:51:38.295 yFossifyNotes[33063:349501] ax: check ok, 0 views hold painted text, 0 elements
## app's system log (last lines, full in sim-applog.log)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:85)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:51:28.275 Df yFossifyNotes[33063:555fb] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 12:51:28.275 Df yFossifyNotes[33063:555fb] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:51:28.275 Df yFossifyNotes[33063:555fb] droid-thread: arch_disk_io_0 WAITING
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
2026-12-29 12:51:38.295 Df yFossifyNotes[33063:5553d] ax: check ok, 0 views hold painted text, 0 elements
## where the time went
+1s start
+6s signed
+12s booted, home screen up
+16s installed
+19s launched
+45s watched 15s
+45s input tool ready
+58s steps done
+80s recording turned into GIF and contact sheet
+84s logs read, done
