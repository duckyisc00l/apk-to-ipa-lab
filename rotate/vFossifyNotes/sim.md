SUMMARY: PASS. launched, still running, crash reports 0, steps 2 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.vfossifynotes (vFossifyNotes)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.vfossifynotes: 41826
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot up
ui up: Notes | Search | Create a new note | Insert text here | Vertical scroll bar, 1 page | 0%
rotate left
shot left
ui left: Notes | Search | Create a new note | Insert text here | Vertical scroll bar, 1 page | 0%
rotate portrait
shot back
ui back: Notes | Search | Create a new note | Insert text here | Vertical scroll bar, 1 page | 0%
after the steps: still running
fps: median 8, p10 6, best 16 over 3 seconds of motion (50 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:9: lx-jni: field mNativePath J: not found
sim-console.log:11: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:12: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:24: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:25: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:31: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:85: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:99: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:151: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:152: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 1.8 s (loading the program; ps gives whole seconds)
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
perf: warmed the main font in 40 ms (background, from main())
perf: first text measure on the main thread 0 ms
perf: first frame 3204 ms after launch, 973 ms after main()
perf: startup (ms after main): app delegate 78, didFinishLaunching 259, native libraries 266, droid start 466, Application made 467, providers 484, Application.onCreate 495, window 510, SplashActivity.onCreate 800, MainActivity resumed 872, MainActivity.onCreate 872, first frame 973
perf: stall 166 ms = app code (taps, posts) 67 ms (inflating 40 ms, 40 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 86 ms (18 views), other 11 ms
perf:   by view class (own ms x calls): MyAppBarLayout 12 ms (measure 0.0 x2, layout 0.0 x1, create 11.5 x1, attach 0.6 x1); MaterialToolbar 11 ms (measure 0.0 x2, layout 0.0 x1, create 11.4 x1, attach 0.2 x1); AppCompatImageView 1 ms (create 0.6 x3, attach 0.5 x3)
perf: image AppCompatImageView#7f09025f -> ic_lock_vector.png
perf: image AppCompatImageView#7f09025f -> ic_lock_vector.png
perf: 12 frames, main thread stalls 5 over 16.7 ms, 1 over 50 ms, longest 166.3 ms, runtime work 267 us avg, 658 us max | so far 1 s drawing, 5 stalls, 1 over 50 ms, longest 166.3 ms, work max 658 us
perf: warmed 98 view classes in 3 ms (background)
perf: warmed fallback fonts in 575 ms (background), each ms: 78 41 7 6 8 8 0 1 0 4 1 0 0 0 0 0 1 0
perf: text input warmed in 28 ms
perf: startup at 15 s (ms after main): app delegate 78, didFinishLaunching 259, native libraries 266, droid start 466, Application made 467, providers 484, Application.onCreate 495, window 510, SplashActivity.onCreate 800, MainActivity resumed 872, MainActivity.onCreate 872, text input warmed 5559
perf: flat views 22, turned real: children 2, touches 7, fade or turn 0, moving 0, overlap 2, used directly 0
perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 29.8 ms, runtime work 69 us avg, 69 us max | so far 2 s drawing, 8 stalls, 1 over 50 ms, longest 166.3 ms, work max 658 us
perf: 2 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 27.0 ms, runtime work 24 us avg, 33 us max | so far 3 s drawing, 9 stalls, 1 over 50 ms, longest 166.3 ms, work max 658 us
## last lines of the app's output
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:26:46.337 vFossifyNotes[41826:355682] droid-thread: arch_disk_io_0 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:2717)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:26:46.338 vFossifyNotes[41826:355682] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:37)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:26:46.338 vFossifyNotes[41826:355682] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:1743)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:26:46.338 vFossifyNotes[41826:355682] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:65973)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 11:26:51.442 vFossifyNotes[41826:355413] lab-rotate: asked for 1 left
2026-12-29 11:26:51.611 vFossifyNotes[41826:355413] droid: content frame 0,0 667x375 of 667x375 points
2026-12-29 11:26:51.617 vFossifyNotes[41826:355413] perf: flat views 22, turned real: children 2, touches 7, fade or turn 0, moving 0, overlap 2, used directly 0
2026-12-29 11:26:51.666 vFossifyNotes[41826:355413] perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 29.8 ms, runtime work 69 us avg, 69 us max | so far 2 s drawing, 8 stalls, 1 over 50 ms, longest 166.3 ms, work max 658 us
2026-12-29 11:26:56.345 vFossifyNotes[41826:355413] ax: check ok, 0 views hold painted text, 0 elements
2026-12-29 11:26:58.931 vFossifyNotes[41826:355413] lab-rotate: asked for 2 portrait
2026-12-29 11:26:59.124 vFossifyNotes[41826:355413] droid: content frame 0,0 375x667 of 375x667 points
2026-12-29 11:26:59.148 vFossifyNotes[41826:355413] droid: content frame 0,20 375x647 of 375x667 points
2026-12-29 11:26:59.676 vFossifyNotes[41826:355413] perf: 2 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 27.0 ms, runtime work 24 us avg, 33 us max | so far 3 s drawing, 9 stalls, 1 over 50 ms, longest 166.3 ms, work max 658 us
## app's system log (last lines, full in sim-applog.log)
2026-12-29 11:26:51.335 Df vFossifyNotes[41826:56c55] [com.apple.UIKit:Orientation] <UIWindowScene: 0x109b17230> (5A07EE0E-2318-4923-9B7E-89E0754404BE) Scene updated orientation preferences: ( Pu ) -> ( Pu Ll Lr )
2026-12-29 11:26:51.342 Df vFossifyNotes[41826:56c55] (labrotate.dylib) lab-rotate: asked for 1 left
2026-12-29 11:26:51.344 Df vFossifyNotes[41826:56c55] [com.apple.FrontBoard:SceneClient] [(FBSceneManager):sceneID:com.duckyisc00l.vfossifynotes-default] Sending action(s) in update: <_UIOrientationRequestAction: 0xa3620000>
2026-12-29 11:26:51.491 Df vFossifyNotes[41826:56c55] [com.apple.runningboard:connection] Creating side-channel connection to com.apple.runningboard
2026-12-29 11:26:51.491 Df vFossifyNotes[41826:56c55] [com.apple.xpc:connection] [0x109a58470] activating connection: mach=true listener=false peer=false name=com.apple.runningboard
2026-12-29 11:26:51.494 Df vFossifyNotes[41826:56c55] [com.apple.runningboard:process] Hit the server for a process handle e19c02b0000a362 that resolved to: [app<com.duckyisc00l.vfossifynotes((null))>:41826]
2026-12-29 11:26:51.495 Df vFossifyNotes[41826:56c55] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.vfossifynotes-default  persistentID: 5A07EE0E-2318-4923-9B7E-89E0754404BE
2026-12-29 11:26:51.495 Df vFossifyNotes[41826:56c55] [com.apple.UIKit:Orientation] <UIWindowScene: 0x109b17230> (5A07EE0E-2318-4923-9B7E-89E0754404BE) Scene will change interface orientation: landscapeLeft (4)
2026-12-29 11:26:51.496 Df vFossifyNotes[41826:56c55] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x109b17230> (5A07EE0E-2318-4923-9B7E-89E0754404BE)
2026-12-29 11:26:51.510 Df vFossifyNotes[41826:56c55] droid: content frame 0,0 667x375 of 667x375 points
2026-12-29 11:26:51.516 Df vFossifyNotes[41826:56c55] [com.apple.UIKit:InterfaceStyle] Should send trait collection or coordinate space update, interface style 1 -> 1, <UIWindowScene: 0x109b17230> (5A07EE0E-2318-4923-9B7E-89E0754404BE)
2026-12-29 11:26:51.517 Df vFossifyNotes[41826:56c55] perf: flat views 22, turned real: children 2, touches 7, fade or turn 0, moving 0, overlap 2, used directly 0
2026-12-29 11:26:51.566 Df vFossifyNotes[41826:56c55] perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 29.8 ms, runtime work 69 us avg, 69 us max | so far 2 s drawing, 8 stalls, 1 over 50 ms, longest 166.3 ms, work max 658 us
2026-12-29 11:26:51.569 Df vFossifyNotes[41826:56c55] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.vfossifynotes-default  persistentID: 5A07EE0E-2318-4923-9B7E-89E0754404BE
2026-12-29 11:26:56.245 Df vFossifyNotes[41826:56c55] ax: check ok, 0 views hold painted text, 0 elements
2026-12-29 11:26:58.831 Df vFossifyNotes[41826:56c55] (labrotate.dylib) lab-rotate: asked for 2 portrait
2026-12-29 11:26:58.832 Df vFossifyNotes[41826:56c55] [com.apple.FrontBoard:SceneClient] [(FBSceneManager):sceneID:com.duckyisc00l.vfossifynotes-default] Sending action(s) in update: <_UIOrientationRequestAction: 0xa3620001>
2026-12-29 11:26:59.002 Df vFossifyNotes[41826:56c55] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.vfossifynotes-default  persistentID: 5A07EE0E-2318-4923-9B7E-89E0754404BE
2026-12-29 11:26:59.003 Df vFossifyNotes[41826:56c55] [com.apple.UIKit:Orientation] <UIWindowScene: 0x109b17230> (5A07EE0E-2318-4923-9B7E-89E0754404BE) Scene will change interface orientation: portrait (1)
2026-12-29 11:26:59.003 Df vFossifyNotes[41826:56c55] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x109b17230> (5A07EE0E-2318-4923-9B7E-89E0754404BE)
2026-12-29 11:26:59.024 Df vFossifyNotes[41826:56c55] droid: content frame 0,0 375x667 of 375x667 points
2026-12-29 11:26:59.025 Df vFossifyNotes[41826:56c55] [com.apple.UIKit:InterfaceStyle] Should send trait collection or coordinate space update, interface style 1 -> 1, <UIWindowScene: 0x109b17230> (5A07EE0E-2318-4923-9B7E-89E0754404BE)
2026-12-29 11:26:59.046 Df vFossifyNotes[41826:56c55] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.vfossifynotes-default  persistentID: 5A07EE0E-2318-4923-9B7E-89E0754404BE
2026-12-29 11:26:59.048 Df vFossifyNotes[41826:56c55] droid: content frame 0,20 375x647 of 375x667 points
2026-12-29 11:26:59.576 Df vFossifyNotes[41826:56c55] perf: 2 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 27.0 ms, runtime work 24 us avg, 33 us max | so far 3 s drawing, 9 stalls, 1 over 50 ms, longest 166.3 ms, work max 658 us
## where the time went
+0s start
+3s signed
+7s booted, home screen up
+10s installed
+11s launched
+30s watched 15s
+30s input tool ready
+55s steps done
+74s recording turned into GIF and contact sheet
+77s logs read, done
