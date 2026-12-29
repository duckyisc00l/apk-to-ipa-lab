SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dfossifynotes (dFossifyNotes)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
app launched with: -AppleLanguages (ar) -AppleLocale ar_SA
com.duckyisc00l.dfossifynotes: 92797
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot main
ui main: Notes | Search | Create a new note | Insert text here | Vertical scroll bar, 1 page | 0%
after the steps: still running
fps: no motion seen (1 frames decoded)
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
sim-console.log:28: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:54: objc[92797]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x117220310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:86: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:100: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:149: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:150: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 2.2 s (loading the program; ps gives whole seconds)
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
perf: warmed the main font in 93 ms (background, from main())
perf: first frame 3706 ms after launch, 1260 ms after main()
perf: startup (ms after main): app delegate 261, didFinishLaunching 502, native libraries 510, droid start 719, Application made 721, providers 740, Application.onCreate 758, window 789, SplashActivity.onCreate 1104, MainActivity resumed 1171, MainActivity.onCreate 1171, first frame 1260
perf: stall 150 ms = app code (taps, posts) 67 ms (inflating 36 ms, 40 layouts), frame pass 1 ms (measure+layout 2 ms), drawing 74 ms (18 views), other 8 ms
perf:   by view class (own ms x calls): MyAppBarLayout 12 ms (measure 0.7 x2, layout 0.0 x1, create 11.1 x1, attach 0.3 x1); MaterialToolbar 11 ms (measure 0.0 x2, layout 0.0 x1, create 11.1 x1, attach 0.2 x1); AppCompatImageView 2 ms (create 1.8 x3, attach 0.8 x3); MyEditText 1 ms (create 1.1 x1, attach 0.2 x1)
perf: image AppCompatImageView#7f09025f -> ic_lock_vector.png
perf: stall 67 ms = app code (taps, posts) 40 ms (inflating 30 ms, 6 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (3 views), other 25 ms
perf:   by view class (own ms x calls): RelativeLayout 19 ms (create 0.0 x2, attach 19.8 x2); ScrollView 8 ms (create 0.0 x1, attach 8.2 x1)
perf: image AppCompatImageView#7f09025f -> ic_lock_vector.png
perf: 12 frames, main thread stalls 6 over 16.7 ms, 2 over 50 ms, longest 150.4 ms, runtime work 400 us avg, 1093 us max | so far 1 s drawing, 6 stalls, 2 over 50 ms, longest 150.4 ms, work max 1093 us
perf: warmed 98 view classes in 2 ms (background)
perf: warmed fallback fonts in 554 ms (background), each ms: 58 55 6 7 2 6 0 1 0 7 1 2 2 0 0 0 0 0
perf: text input warmed in 23 ms
perf: startup at 15 s (ms after main): app delegate 261, didFinishLaunching 502, native libraries 510, droid start 719, Application made 721, providers 740, Application.onCreate 758, window 789, SplashActivity.onCreate 1104, MainActivity resumed 1171, MainActivity.onCreate 1171, text input warmed 5822
## last lines of the app's output
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:47:51.014 dFossifyNotes[92797:247464] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java)
2026-12-29 08:47:51.014 dFossifyNotes[92797:247464] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:47:51.015 dFossifyNotes[92797:247464] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:293)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:47:51.015 dFossifyNotes[92797:247464] droid-thread: pool-1-thread-1 WAITING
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
2026-12-29 08:47:51.015 dFossifyNotes[92797:247464] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:165)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:53)
    at java.lang.Thread.run(Thread.java)
## app's system log (last lines, full in sim-applog.log)
2026-12-29 08:47:51.015 Df dFossifyNotes[92797:3c6a8] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:293)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:47:51.015 Df dFossifyNotes[92797:3c6a8] droid-thread: pool-1-thread-1 WAITING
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
2026-12-29 08:47:51.015 Df dFossifyNotes[92797:3c6a8] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:165)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:53)
    at java.lang.Thread.run(Thread.java)
## where the time went
+0s start
+3s signed
+7s booted, home screen up
+9s installed
+11s launched
+28s watched 15s
+28s input tool ready
+38s steps done
+52s recording turned into GIF and contact sheet
+55s logs read, done
