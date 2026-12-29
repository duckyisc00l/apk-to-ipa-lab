SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dfossifynotes (dFossifyNotes)
simulator: iPad B162E23C-3E15-4C71-AEEE-BEE2161DE1D6
Mach-O 64-bit executable arm64
com.duckyisc00l.dfossifynotes: 71425
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 546x786 points (steps may give X and Y in points or as 50%)
shot main
ui main: Notes | Search | Create a new note | Share | Settings | Insert text here | Vertical scroll bar, 1 page | 0%
after the steps: still running
fps: no motion seen (1 frames decoded)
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
sim-console.log:59: objc[71425]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x115168310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:84: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:91: [com.apple.UIKit:UIFocus] Failed to update focus with context <UIFocusUpdateContext: 0x10b911220; previouslyFocusedItem: (nil); nextFocusedItem: (nil); focusHeading: None>. No additional info available.   [x8 similar]
sim-applog.log:101: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:157: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:158: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:228: [com.apple.BoardServices:XPCErrors] [C:3] Alloc com.apple.PointerUI.pointeruid.service
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 2.4 s (loading the program; ps gives whole seconds)
perf: probe on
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
perf: warmed the main font in 80 ms (background, from main())
perf: first text measure on the main thread 0 ms
perf: first frame 3602 ms after launch, 1082 ms after main()
perf: startup (ms after main): app delegate 115, didFinishLaunching 344, native libraries 352, droid start 556, Application made 558, providers 572, Application.onCreate 584, window 609, SplashActivity.onCreate 867, MainActivity resumed 941, MainActivity.onCreate 941, first frame 1082
perf: stall 210 ms = app code (taps, posts) 74 ms (inflating 34 ms, 50 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 99 ms (20 views), other 36 ms
perf:   by view class (own ms x calls): MaterialToolbar 12 ms (measure 0.0 x2, layout 0.0 x1, create 12.0 x1, attach 0.2 x1); MyAppBarLayout 9 ms (measure 0.3 x2, layout 0.0 x1, create 8.4 x1, attach 0.3 x1); AppCompatImageView 1 ms (create 1.0 x3, attach 0.5 x3); MyEditText 1 ms (create 0.9 x1, attach 0.2 x1)
perf: image AppCompatImageView#7f09025f -> ic_lock_vector.png
perf: image image -> ic_settings_cog_vector.png
perf: stall 87 ms = app code (taps, posts) 36 ms (inflating 23 ms, 10 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (4 views), other 49 ms
perf: image AppCompatImageView#7f09025f -> ic_lock_vector.png
perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 55 ms
perf: stall 68 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 68 ms
perf: 11 frames, main thread stalls 9 over 16.7 ms, 4 over 50 ms, longest 210.8 ms, runtime work 339 us avg, 839 us max | so far 1 s drawing, 9 stalls, 4 over 50 ms, longest 210.8 ms, work max 839 us
perf: warmed 98 view classes in 16 ms (background)
perf: warmed fallback fonts in 737 ms (background), each ms: 98 131 50 6 4 19 0 1 0 17 1 0 2 0 1 0 0 0
perf: text input warmed in 81 ms
perf: stall 134 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 134 ms
perf: startup at 15 s (ms after main): app delegate 115, didFinishLaunching 344, native libraries 352, droid start 556, Application made 558, providers 572, Application.onCreate 584, window 609, SplashActivity.onCreate 867, MainActivity resumed 941, MainActivity.onCreate 941, text input warmed 5708
## last lines of the app's output
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:3260)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:16:11.014 dFossifyNotes[71425:447146] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:16:11.014 dFossifyNotes[71425:447146] droid-thread: pool-1-thread-1 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:1050)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:778)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:3260)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:16:11.014 dFossifyNotes[71425:447146] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java)
2026-12-29 09:16:11.014 dFossifyNotes[71425:447146] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:165)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:16:11.014 dFossifyNotes[71425:447146] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java)
    at java.lang.Thread.run(Thread.java)
## app's system log (last lines, full in sim-applog.log)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:1050)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:778)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:3260)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:16:11.014 Df dFossifyNotes[71425:6d2aa] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java)
2026-12-29 09:16:11.014 Df dFossifyNotes[71425:6d2aa] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:165)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:16:11.014 Df dFossifyNotes[71425:6d2aa] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java)
    at java.lang.Thread.run(Thread.java)
## where the time went
+0s start
+2s signed
+7s booted, home screen up
+9s installed
+12s launched
+29s watched 15s
+29s input tool ready
+38s steps done
+52s recording turned into GIF and contact sheet
+54s logs read, done
