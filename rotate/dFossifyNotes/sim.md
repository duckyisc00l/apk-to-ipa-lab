SUMMARY: PASS. launched, still running, crash reports 0, steps 2 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dfossifynotes (dFossifyNotes)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.dfossifynotes: 58850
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
fps: median 17, p10 17, best 17 over 2 seconds of motion (116 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:7: lx-jni: field mNativePath J: not found
sim-console.log:9: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:10: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:21: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:22: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:28: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:55: objc[58850]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x1140b4310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:84: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:98: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:153: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:154: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 2.0 s (loading the program; ps gives whole seconds)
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
perf: flat views 14, turned real: children 2, touches 5, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 121 ms (background, from main())
perf: first text measure on the main thread 0 ms
perf: first frame 3541 ms after launch, 1108 ms after main()
perf: startup (ms after main): app delegate 64, didFinishLaunching 276, native libraries 304, droid start 563, Application made 564, providers 582, Application.onCreate 593, window 632, SplashActivity.onCreate 915, MainActivity resumed 996, MainActivity.onCreate 996, first frame 1108
perf: stall 190 ms = app code (taps, posts) 81 ms (inflating 60 ms, 40 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 100 ms (18 views), other 7 ms
perf:   by view class (own ms x calls): MyViewPager 15 ms (measure 0.0 x2, layout 0.0 x1, create 15.7 x1, attach 0.0 x1); MaterialToolbar 15 ms (measure 0.0 x2, layout 0.0 x1, create 14.2 x1, attach 1.0 x1); MyAppBarLayout 9 ms (measure 0.1 x2, layout 0.0 x1, create 8.1 x1, attach 0.9 x1); MyEditText 5 ms (create 5.3 x1, attach 0.2 x1); PagerTabStrip 1 ms (create 1.2 x1, attach 0.3 x1); AppCompatImageView 1 ms (create 0.8 x3, attach 0.5 x3)
perf: image AppCompatImageView#7f09025f -> ic_lock_vector.png
perf: stall 62 ms = app code (taps, posts) 60 ms (inflating 41 ms, 6 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 2 ms
perf:   by view class (own ms x calls): ScrollView 22 ms (create 0.1 x1, attach 22.1 x1); RelativeLayout 15 ms (create 0.0 x2, attach 15.1 x2); a_ 2 ms (create 1.8 x1, attach 0.2 x1)
perf: stall 74 ms = app code (taps, posts) 2 ms (inflating 0 ms, 0 layouts), frame pass 1 ms (measure+layout 1 ms), drawing 0 ms (5 views), other 70 ms
perf: image AppCompatImageView#7f09025f -> ic_lock_vector.png
perf: 10 frames, main thread stalls 6 over 16.7 ms, 3 over 50 ms, longest 190.0 ms, runtime work 500 us avg, 1641 us max | so far 1 s drawing, 6 stalls, 3 over 50 ms, longest 190.0 ms, work max 1641 us
perf: warmed 98 view classes in 2 ms (background)
perf: warmed fallback fonts in 556 ms (background), each ms: 67 44 7 5 10 6 0 2 0 12 1 4 3 0 1 1 0 0
perf: text input warmed in 11 ms
perf: startup at 15 s (ms after main): app delegate 64, didFinishLaunching 276, native libraries 304, droid start 563, Application made 564, providers 582, Application.onCreate 593, window 632, SplashActivity.onCreate 915, MainActivity resumed 996, MainActivity.onCreate 996, text input warmed 5664
perf: flat views 22, turned real: children 2, touches 7, fade or turn 0, moving 0, overlap 2, used directly 0
perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 24.4 ms, runtime work 45 us avg, 45 us max | so far 2 s drawing, 8 stalls, 3 over 50 ms, longest 190.0 ms, work max 1641 us
perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 24.0 ms, runtime work 22 us avg, 22 us max | so far 3 s drawing, 9 stalls, 3 over 50 ms, longest 190.0 ms, work max 1641 us
## last lines of the app's output
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:778)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:3260)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:36:49.580 dFossifyNotes[58850:162455] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:165)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:36:49.580 dFossifyNotes[58850:162455] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java)
2026-12-29 08:36:49.583 dFossifyNotes[58850:162455] droid-thread: arch_disk_io_0 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:3260)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:36:49.588 dFossifyNotes[58850:162455] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:36:56.718 dFossifyNotes[58850:162222] lab-rotate: asked for 1 left
2026-12-29 08:36:56.795 dFossifyNotes[58850:162222] droid: content frame 62,0 750x382 of 874x402 points
2026-12-29 08:36:56.806 dFossifyNotes[58850:162222] perf: flat views 22, turned real: children 2, touches 7, fade or turn 0, moving 0, overlap 2, used directly 0
2026-12-29 08:36:56.943 dFossifyNotes[58850:162222] perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 24.4 ms, runtime work 45 us avg, 45 us max | so far 2 s drawing, 8 stalls, 3 over 50 ms, longest 190.0 ms, work max 1641 us
2026-12-29 08:36:59.590 dFossifyNotes[58850:162222] ax: check ok, 0 views hold painted text, 0 elements
2026-12-29 08:37:05.217 dFossifyNotes[58850:162222] lab-rotate: asked for 2 portrait
2026-12-29 08:37:05.298 dFossifyNotes[58850:162222] droid: content frame 0,62 402x778 of 402x874 points
2026-12-29 08:37:05.966 dFossifyNotes[58850:162222] perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 24.0 ms, runtime work 22 us avg, 22 us max | so far 3 s drawing, 9 stalls, 3 over 50 ms, longest 190.0 ms, work max 1641 us
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:36:56.716 Df dFossifyNotes[58850:279ae] [com.apple.UIKit:Orientation] <UIWindowScene: 0x10d91c600> (C4895865-85BB-4AB8-AEA1-74DA4DD99EEC) Scene updated orientation preferences: ( Pu ) -> ( Pu Ll Lr )
2026-12-29 08:36:56.718 Df dFossifyNotes[58850:279ae] (labrotate.dylib) lab-rotate: asked for 1 left
2026-12-29 08:36:56.722 Df dFossifyNotes[58850:279ae] [com.apple.FrontBoard:SceneClient] [(FBSceneManager):sceneID:com.duckyisc00l.dfossifynotes-default] Sending action(s) in update: <_UIOrientationRequestAction: 0xe5e20000>
2026-12-29 08:36:56.784 Df dFossifyNotes[58850:279ae] [com.apple.runningboard:connection] Creating side-channel connection to com.apple.runningboard
2026-12-29 08:36:56.784 Df dFossifyNotes[58850:279ae] [com.apple.xpc:connection] [0x10da59cc0] activating connection: mach=true listener=false peer=false name=com.apple.runningboard
2026-12-29 08:36:56.785 Df dFossifyNotes[58850:279ae] [com.apple.runningboard:process] Hit the server for a process handle 1e0610980000e5e2 that resolved to: [app<com.duckyisc00l.dfossifynotes((null))>:58850]
2026-12-29 08:36:56.786 Df dFossifyNotes[58850:279ae] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.dfossifynotes-default  persistentID: C4895865-85BB-4AB8-AEA1-74DA4DD99EEC
2026-12-29 08:36:56.786 Df dFossifyNotes[58850:279ae] [com.apple.UIKit:Orientation] <UIWindowScene: 0x10d91c600> (C4895865-85BB-4AB8-AEA1-74DA4DD99EEC) Scene will change interface orientation: landscapeLeft (4)
2026-12-29 08:36:56.787 Df dFossifyNotes[58850:279ae] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x10d91c600> (C4895865-85BB-4AB8-AEA1-74DA4DD99EEC)
2026-12-29 08:36:56.795 Df dFossifyNotes[58850:279ae] droid: content frame 62,0 750x382 of 874x402 points
2026-12-29 08:36:56.802 Df dFossifyNotes[58850:279ae] [com.apple.UIKit:InterfaceStyle] Should send trait collection or coordinate space update, interface style 1 -> 1, <UIWindowScene: 0x10d91c600> (C4895865-85BB-4AB8-AEA1-74DA4DD99EEC)
2026-12-29 08:36:56.806 Df dFossifyNotes[58850:279ae] perf: flat views 22, turned real: children 2, touches 7, fade or turn 0, moving 0, overlap 2, used directly 0
2026-12-29 08:36:56.943 Df dFossifyNotes[58850:279ae] perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 24.4 ms, runtime work 45 us avg, 45 us max | so far 2 s drawing, 8 stalls, 3 over 50 ms, longest 190.0 ms, work max 1641 us
2026-12-29 08:36:56.950 Df dFossifyNotes[58850:279ae] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.dfossifynotes-default  persistentID: C4895865-85BB-4AB8-AEA1-74DA4DD99EEC
2026-12-29 08:36:59.590 Df dFossifyNotes[58850:279ae] ax: check ok, 0 views hold painted text, 0 elements
2026-12-29 08:37:05.217 Df dFossifyNotes[58850:279ae] (labrotate.dylib) lab-rotate: asked for 2 portrait
2026-12-29 08:37:05.219 Df dFossifyNotes[58850:279ae] [com.apple.FrontBoard:SceneClient] [(FBSceneManager):sceneID:com.duckyisc00l.dfossifynotes-default] Sending action(s) in update: <_UIOrientationRequestAction: 0xe5e20001>
2026-12-29 08:37:05.280 Df dFossifyNotes[58850:279ae] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.dfossifynotes-default  persistentID: C4895865-85BB-4AB8-AEA1-74DA4DD99EEC
2026-12-29 08:37:05.280 Df dFossifyNotes[58850:279ae] [com.apple.UIKit:Orientation] <UIWindowScene: 0x10d91c600> (C4895865-85BB-4AB8-AEA1-74DA4DD99EEC) Scene will change interface orientation: portrait (1)
2026-12-29 08:37:05.281 Df dFossifyNotes[58850:279ae] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x10d91c600> (C4895865-85BB-4AB8-AEA1-74DA4DD99EEC)
2026-12-29 08:37:05.298 Df dFossifyNotes[58850:279ae] droid: content frame 0,62 402x778 of 402x874 points
2026-12-29 08:37:05.302 Df dFossifyNotes[58850:279ae] [com.apple.UIKit:InterfaceStyle] Should send trait collection or coordinate space update, interface style 1 -> 1, <UIWindowScene: 0x10d91c600> (C4895865-85BB-4AB8-AEA1-74DA4DD99EEC)
2026-12-29 08:37:05.387 Df dFossifyNotes[58850:279ae] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.dfossifynotes-default  persistentID: C4895865-85BB-4AB8-AEA1-74DA4DD99EEC
2026-12-29 08:37:05.966 Df dFossifyNotes[58850:279ae] perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 24.0 ms, runtime work 22 us avg, 22 us max | so far 3 s drawing, 9 stalls, 3 over 50 ms, longest 190.0 ms, work max 1641 us
## where the time went
+0s start
+3s signed
+8s booted, home screen up
+11s installed
+13s launched
+31s watched 15s
+31s input tool ready
+58s steps done
+81s recording turned into GIF and contact sheet
+85s logs read, done
