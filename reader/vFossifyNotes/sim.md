SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.vfossifynotes (vFossifyNotes)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.vfossifynotes: 22212
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: Notes | Search | Create a new note | Insert text here | Vertical scroll bar, 1 page | 0%
after the steps: still running
fps: no motion seen (3 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:10: lx-jni: field mNativePath J: not found
sim-console.log:12: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:13: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:24: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:25: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:31: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:85: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:99: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:155: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:156: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 1.6 s (loading the program; ps gives whole seconds)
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
perf: warmed the main font in 157 ms (background, from main())
perf: first text measure on the main thread 0 ms
perf: first frame 3869 ms after launch, 1191 ms after main()
perf: startup (ms after main): app delegate 133, didFinishLaunching 346, native libraries 353, droid start 626, Application made 626, providers 656, Application.onCreate 676, window 696, SplashActivity.onCreate 969, MainActivity resumed 1054, MainActivity.onCreate 1054, first frame 1191
perf: stall 210 ms = app code (taps, posts) 76 ms (inflating 43 ms, 40 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 123 ms (18 views), other 10 ms
perf:   by view class (own ms x calls): MaterialToolbar 21 ms (measure 0.0 x2, layout 0.0 x1, create 21.4 x1, attach 0.3 x1); MyAppBarLayout 8 ms (measure 0.2 x2, layout 0.0 x1, create 7.3 x1, attach 0.4 x1); AppCompatImageView 3 ms (create 1.6 x3, attach 1.7 x3); MyEditText 1 ms (create 0.9 x1, attach 0.4 x1)
perf: image AppCompatImageView#7f09025f -> ic_lock_vector.png
perf: stall 106 ms = app code (taps, posts) 29 ms (inflating 18 ms, 6 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (3 views), other 74 ms
perf: 7 frames, main thread stalls 6 over 16.7 ms, 2 over 50 ms, longest 210.3 ms, runtime work 866 us avg, 3909 us max | so far 1 s drawing, 6 stalls, 2 over 50 ms, longest 210.3 ms, work max 3909 us
perf: warmed 98 view classes in 36 ms (background)
perf: warmed fallback fonts in 656 ms (background), each ms: 121 61 25 9 4 12 0 9 12 3 1 0 2 0 0 0 0 0
perf: text input warmed in 68 ms
perf: stall 74 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 74 ms
perf: startup at 15 s (ms after main): app delegate 133, didFinishLaunching 346, native libraries 353, droid start 626, Application made 626, providers 656, Application.onCreate 676, window 696, SplashActivity.onCreate 969, MainActivity resumed 1054, MainActivity.onCreate 1054, text input warmed 5811
## last lines of the app's output
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:1050)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:778)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 10:51:53.259 vFossifyNotes[22212:64871] droid-thread: arch_disk_io_0 WAITING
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
2026-12-29 10:51:53.259 vFossifyNotes[22212:64871] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:65973)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 10:51:53.259 vFossifyNotes[22212:64871] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:213)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 10:51:53.259 vFossifyNotes[22212:64871] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:86117480)
    at java.lang.Thread.getAllStackTraces(Thread.java:533)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 10:51:53.259 vFossifyNotes[22212:64871] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 10:52:03.262 vFossifyNotes[22212:64794] ax: check ok, 0 views hold painted text, 0 elements
## app's system log (last lines, full in sim-applog.log)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 10:51:53.159 Df vFossifyNotes[22212:fd67] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:65973)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 10:51:53.159 Df vFossifyNotes[22212:fd67] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:213)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 10:51:53.159 Df vFossifyNotes[22212:fd67] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:86117480)
    at java.lang.Thread.getAllStackTraces(Thread.java:533)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 10:51:53.159 Df vFossifyNotes[22212:fd67] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 10:52:03.162 Df vFossifyNotes[22212:fd1a] ax: check ok, 0 views hold painted text, 0 elements
## where the time went
+0s start
+5s signed
+10s booted, home screen up
+13s installed
+15s launched
+34s watched 15s
+34s input tool ready
+46s steps done
+64s recording turned into GIF and contact sheet
+68s logs read, done
