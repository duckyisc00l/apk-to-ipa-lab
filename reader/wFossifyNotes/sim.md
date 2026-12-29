SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.wfossifynotes (wFossifyNotes)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.wfossifynotes: 72641
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: Notes | Search | Create a new note | Insert text here | Vertical scroll bar, 1 page | 0%
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:10: lx-jni: field mNativePath J: not found
sim-console.log:12: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:13: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:22: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:25: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:30: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:86: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:100: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:154: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:155: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 3.2 s (loading the program; ps gives whole seconds)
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
perf: warmed the main font in 176 ms (background, from main())
perf: first text measure on the main thread 0 ms
perf: flat views 14, turned real: children 2, touches 5, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 5913 ms after launch, 2050 ms after main()
perf: startup (ms after main): app delegate 521, didFinishLaunching 843, native libraries 899, droid start 1287, Application made 1290, providers 1316, Application.onCreate 1342, window 1370, SplashActivity.onCreate 1773, MainActivity resumed 1871, MainActivity.onCreate 1872, first frame 2050
perf: stall 270 ms = app code (taps, posts) 104 ms (inflating 58 ms, 40 layouts), frame pass 0 ms (measure+layout 5 ms), drawing 150 ms (18 views), other 15 ms
perf:   by view class (own ms x calls): MaterialToolbar 22 ms (measure 0.0 x2, layout 1.7 x1, create 20.6 x1, attach 0.4 x1); MyAppBarLayout 14 ms (measure 0.3 x2, layout 0.0 x1, create 13.6 x1, attach 0.4 x1); AppCompatImageView 3 ms (create 1.4 x3, attach 2.4 x3); MyEditText 2 ms (create 2.3 x1, attach 0.3 x1); CoordinatorLayout 2 ms (measure 0.3 x2, layout 2.0 x1)
perf: image AppCompatImageView#7f09025f -> ic_lock_vector.png
perf: stall 58 ms = app code (taps, posts) 57 ms (inflating 33 ms, 6 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 0 ms
perf:   by view class (own ms x calls): ScrollView 21 ms (create 0.2 x1, attach 20.9 x1); RelativeLayout 6 ms (create 0.0 x2, attach 6.1 x2); a_ 1 ms (create 1.1 x1, attach 0.2 x1); AppCompatImageView 1 ms (create 0.0 x1, attach 1.2 x1)
perf: stall 82 ms = app code (taps, posts) 2 ms (inflating 0 ms, 0 layouts), frame pass 2 ms (measure+layout 1 ms), drawing 0 ms (5 views), other 77 ms
perf: image AppCompatImageView#7f09025f -> ic_lock_vector.png
perf: 9 frames, main thread stalls 7 over 16.7 ms, 3 over 50 ms, longest 270.6 ms, runtime work 854 us avg, 2115 us max | so far 1 s drawing, 7 stalls, 3 over 50 ms, longest 270.6 ms, work max 2115 us
perf: warmed 98 view classes in 3 ms (background)
perf: warmed fallback fonts in 762 ms (background), each ms: 114 125 43 7 6 41 1 3 1 21 2 0 0 0 1 0 2 0
perf: text input warmed in 33 ms
perf: startup at 15 s (ms after main): app delegate 521, didFinishLaunching 843, native libraries 899, droid start 1287, Application made 1290, providers 1316, Application.onCreate 1342, window 1370, SplashActivity.onCreate 1773, MainActivity resumed 1871, MainActivity.onCreate 1872, text input warmed 6424
## last lines of the app's output
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 13:42:10.555 wFossifyNotes[72641:195193] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:491209080)
    at java.lang.Thread.getAllStackTraces(Thread.java:165)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:42:10.556 wFossifyNotes[72641:195193] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:1253)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:42:10.556 wFossifyNotes[72641:195193] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:42:10.557 wFossifyNotes[72641:195193] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:277)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:42:10.558 wFossifyNotes[72641:195193] droid-thread: arch_disk_io_0 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:11)
    at java.lang.Thread.run(Thread.java)
## app's system log (last lines, full in sim-applog.log)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:42:10.556 Df wFossifyNotes[72641:2fa79] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:42:10.557 Df wFossifyNotes[72641:2fa79] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:277)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:42:10.558 Df wFossifyNotes[72641:2fa79] droid-thread: arch_disk_io_0 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:11)
    at java.lang.Thread.run(Thread.java)
## where the time went
+0s start
+6s signed
+14s booted, home screen up
+17s installed
+19s launched
+38s watched 15s
+38s input tool ready
+49s steps done
+70s recording turned into GIF and contact sheet
+73s logs read, done
