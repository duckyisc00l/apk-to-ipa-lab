SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.bfossifynotes (bFossifyNotes)
simulator: iPhone SE lab D419E958-0ED5-4B66-A8AD-ECA3AE207212
Mach-O 64-bit executable arm64
com.duckyisc00l.bfossifynotes: 22945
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
sim-console.log:7: lx-jni: field mNativePath J: not found
sim-console.log:9: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:10: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:22: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:24: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:30: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:53: objc[22945]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x1168cc310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:84: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:98: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:154: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:155: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 2.1 s (loading the program; ps gives whole seconds)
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
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 62 ms (background, from main())
perf: first frame 4008 ms after launch, 1205 ms after main()
perf: startup (ms after main): app delegate 115, didFinishLaunching 322, native libraries 333, droid start 610, Application made 614, providers 650, Application.onCreate 676, window 713, SplashActivity.onCreate 988, MainActivity resumed 1072, MainActivity.onCreate 1072, first frame 1205
perf: stall 208 ms = app code (taps, posts) 78 ms (inflating 40 ms, 40 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 120 ms (18 views), other 9 ms
perf:   by view class (own ms x calls): MaterialToolbar 12 ms (measure 0.0 x2, layout 0.0 x1, create 12.3 x1, attach 0.2 x1); MyAppBarLayout 12 ms (measure 0.5 x2, layout 0.0 x1, create 11.1 x1, attach 0.3 x1); MyEditText 1 ms (create 1.1 x1, attach 0.2 x1); AppCompatImageView 1 ms (create 0.6 x3, attach 0.7 x3)
perf: image AppCompatImageView#7f09025f -> ic_lock_vector.png
perf: stall 91 ms = app code (taps, posts) 34 ms (inflating 20 ms, 6 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (3 views), other 55 ms
perf: 7 frames, main thread stalls 7 over 16.7 ms, 2 over 50 ms, longest 208.2 ms, runtime work 533 us avg, 1252 us max | so far 1 s drawing, 7 stalls, 2 over 50 ms, longest 208.2 ms, work max 1252 us
perf: warmed 98 view classes in 4 ms (background)
perf: text input warmed in 36 ms
perf: warmed fallback fonts in 1866 ms (background), each ms: 1174 72 65 43 18 28 0 4 17 13 4 19 2 0 3 0 0 0
perf: startup at 15 s (ms after main): app delegate 115, didFinishLaunching 322, native libraries 333, droid start 610, Application made 614, providers 650, Application.onCreate 676, window 713, SplashActivity.onCreate 988, MainActivity resumed 1072, MainActivity.onCreate 1072, text input warmed 5762
perf: stall 67 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 67 ms
## last lines of the app's output
2026-12-29 19:27:38.807 bFossifyNotes[22945:71742] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:574)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:94)
    at java.lang.Thread.run(Thread.java:19780)
2026-12-29 19:27:38.808 bFossifyNotes[22945:71742] droid-thread: pool-1-thread-1 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:1050)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:778)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java:19780)
2026-12-29 19:27:38.808 bFossifyNotes[22945:71742] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java:19780)
2026-12-29 19:27:38.808 bFossifyNotes[22945:71742] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:3)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:149)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:19780)
2026-12-29 19:27:38.808 bFossifyNotes[22945:71742] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:1492)
    at java.lang.Thread.run(Thread.java:19780)
2026-12-29 19:27:40.035 bFossifyNotes[22945:71515] perf: stall 67 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 67 ms
2026-12-29 19:27:48.821 bFossifyNotes[22945:71515] ax: check ok, 0 views hold painted text, 0 elements
## app's system log (last lines, full in sim-applog.log)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java:19780)
2026-12-29 19:27:38.808 Df bFossifyNotes[22945:1183e] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java:19780)
2026-12-29 19:27:38.808 Df bFossifyNotes[22945:1183e] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:3)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:149)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:19780)
2026-12-29 19:27:38.808 Df bFossifyNotes[22945:1183e] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:1492)
    at java.lang.Thread.run(Thread.java:19780)
2026-12-29 19:27:40.035 Df bFossifyNotes[22945:1175b] perf: stall 67 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 67 ms
2026-12-29 19:27:48.819 Df bFossifyNotes[22945:1175b] ax: check ok, 0 views hold painted text, 0 elements
## where the time went
+0s start
+3s signed
+9s booted, home screen up
+11s installed
+14s launched
+36s watched 15s
+36s input tool ready
+46s steps done
+63s recording turned into GIF and contact sheet
+68s logs read, done
