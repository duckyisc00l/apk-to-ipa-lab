SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.wfossifynotes (wFossifyNotes)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
app launched with: -AppleLanguages (he) -AppleLocale he_IL
com.duckyisc00l.wfossifynotes: 39834
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: Notes | חיפוש | צור הערה חדש | הוספת טקסט | סרגל גלילה אנכי, עמוד אחד | ‏0%
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:3: lx-jni: field mNativePath J: not found
sim-console.log:5: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:6: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:9: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:10: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:23: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:26: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:33: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:78: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:92: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:169: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:170: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 8 s, process start to main() 3.1 s (loading the program; ps gives whole seconds)
perf: probe on
perf: slow draw 125 ms in android.widget.FrameLayout#ffffffff 0x0
perf: stall 54 ms = app code (taps, posts) 28 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 125 ms (1 views), other 0 ms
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
perf: first frame 11888 ms after launch, 1233 ms after main()
perf: startup (ms after main): app delegate 149, didFinishLaunching 180, native libraries 190, droid start 558, Application made 560, providers 586, Application.onCreate 615, window 635, SplashActivity.onCreate 1102, MainActivity resumed 1224, MainActivity.onCreate 1224, first frame 1233
perf: stall 114 ms = app code (taps, posts) 112 ms (inflating 64 ms, 40 layouts), frame pass 1 ms (measure+layout 2 ms), drawing 0 ms (0 views), other 0 ms
perf:   by view class (own ms x calls): MaterialToolbar 24 ms (measure 0.0 x2, layout 0.5 x1, create 24.1 x1, attach 0.2 x1); MyAppBarLayout 17 ms (measure 0.7 x2, layout 0.0 x1, create 16.7 x1, attach 0.4 x1); AppCompatImageView 4 ms (create 0.6 x3, attach 3.4 x3); MyEditText 1 ms (create 1.6 x1, attach 0.2 x1)
perf: first text measure on the main thread 28 ms
perf: warmed the main font in 134 ms (background, from main())
perf: stall 120 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 107 ms (18 views), other 13 ms
perf: image AppCompatImageView#7f09025f -> ic_lock_vector.png
perf: stall 67 ms = app code (taps, posts) 37 ms (inflating 27 ms, 6 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (3 views), other 30 ms
perf: 8 frames, main thread stalls 4 over 16.7 ms, 4 over 50 ms, longest 120.6 ms, runtime work 675 us avg, 1875 us max | so far 1 s drawing, 4 stalls, 4 over 50 ms, longest 120.6 ms, work max 1875 us
perf: warmed 98 view classes in 4 ms (background)
perf: warmed fallback fonts in 707 ms (background), each ms: 91 87 10 55 0 17 2 4 6 6 1 6 3 0 0 4 0 0
perf: text input warmed in 40 ms
perf: startup at 15 s (ms after main): app delegate 149, didFinishLaunching 180, native libraries 190, droid start 558, Application made 560, providers 586, Application.onCreate 615, window 635, SplashActivity.onCreate 1102, MainActivity resumed 1224, MainActivity.onCreate 1224, text input warmed 5839
perf: stall 251 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 251 ms
perf: stall 193 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 193 ms
perf: stall 120 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 120 ms
## last lines of the app's output
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:277)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:30:10.818 wFossifyNotes[39834:111551] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:491209080)
    at java.lang.Thread.getAllStackTraces(Thread.java:165)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:30:10.821 wFossifyNotes[39834:111551] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:30:10.825 wFossifyNotes[39834:111551] droid-thread: pool-1-thread-1 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:1050)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:778)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:11)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:30:10.825 wFossifyNotes[39834:111551] droid-thread: arch_disk_io_0 WAITING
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
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:30:10.823 Df wFossifyNotes[39834:1b3bf] droid-thread: pool-1-thread-1 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:1050)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:778)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:11)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:30:10.825 Df wFossifyNotes[39834:1b3bf] droid-thread: arch_disk_io_0 WAITING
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
+2s signed
+213s booted, home screen up
+236s installed
+250s launched
+275s watched 15s
+275s input tool ready
+302s steps done
+341s recording turned into GIF and contact sheet
+345s logs read, done
