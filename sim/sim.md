SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.trailsensel (TrailSenseL)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.trailsensel: 24941
launched (try 1)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-console.log:27: E/WM-WorkerFactory: Could not instantiate com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker   [x2 similar]
sim-console.log:28: java.lang.reflect.InvocationTargetException   [x2 similar]
sim-console.log:46: Caused by: java.lang.IllegalStateException: No service registered for ci4   [x2 similar]
sim-console.log:51: E/WM-WorkerWrapper: Could not create Worker com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker   [x2 similar]
sim-console.log:52: I/WM-WorkerWrapper: Worker result FAILURE for Work [ id=fa769d13-a75a-4806-8f67-f2872bc7b747, class=com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker, tags={ com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker,com.kylecorry.trail_sense.68103245 } ]   [x2 similar]
sim-console.log:60: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:66: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:70: D/WM-WorkerWrapper: Status for fa769d13-a75a-4806-8f67-f2872bc7b747 is FAILED ; not doing any work   [x2 similar]
sim-console.log:71: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x4 similar]
sim-console.log:76: I/RepoCleanupWorker: Cleaned up repositories in 56ms with 0 failures   [x2 similar]
sim-console.log:78: W/MarkwonImagesPlugin: `pl.droidsonroids.gif:android-gif-drawable:*` dependency is missing, please add to your project explicitly if you wish to use GIF media-decoder   [x2 similar]
sim-console.log:97: droid-crash: uncaught on DefaultDispatcher-worker-2: java.lang.NullPointerException   [x4 similar]
sim-console.log:110: droid-crash: uncaught on DefaultDispatcher-worker-2 (again, x2): java.lang.NullPointerException   [x4 similar]
sim-console.log:114: droid-crash: uncaught on DefaultDispatcher-worker-3: java.lang.NoSuchMethodError: java.util.PriorityQueue.<init>(Ljava/util/Comparator;)V   [x2 similar]
sim-console.log:131: droid-missing: ImageView.setImageIcon   [x2 similar]
sim-applog.log:9: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:84: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:98: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:119: [com.apple.locationd.Core:Core] {"msg":"file does not exist... clearing", "file":/Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/private/var/Managed Preferences/kCFPreferencesCurrentUser/com.apple.CoreMotion.plist, "error":Error Domain=NSCocoaErrorDomain Code=260 "The file “com.apple.CoreMotion.
sim-applog.log:228: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:231: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:232: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:398: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
## smoothness (perf probe)
perf: before main(): launch command to process start 3 s, process start to main() 2.0 s (loading the program; ps gives whole seconds)
perf: probe on
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: image mc#7f090374 -> steps.png
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 108 ms (background, from main())
perf: first frame 6468 ms after launch, 1857 ms after main()
perf: startup (ms after main): app delegate 800, didFinishLaunching 835, native libraries 844, droid start 1063, Application made 1064, providers 1136, Application.onCreate 1421, window 1457, MainActivity.onCreate 1601, OnboardingActivity resumed 1742, OnboardingActivity.onCreate 1742, first frame 1857
perf: stall 248 ms = app code (taps, posts) 143 ms (inflating 122 ms, 2 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 68 ms (14 views), other 37 ms
perf:   by view class (own ms x calls): MaterialButton 31 ms (measure 0.4 x2, layout 0.0 x1, create 29.9 x3, attach 1.0 x3); LinearLayout 28 ms (measure 0.0 x8, layout 0.0 x4, create 0.1 x3, attach 28.7 x3); vr2 15 ms (measure 0.7 x4, layout 0.0 x2, create 13.9 x3, attach 0.3 x3); ScrollView 8 ms (measure 0.0 x2, layout 0.0 x1, create 0.2 x1, attach 8.5 x1); Toolbar 3 ms (measure 0.0 x2, layout 0.0 x1, create 3.1 x1, attach 0.1 x1)
perf: 5 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 248.9 ms, runtime work 246 us avg, 558 us max | so far 1 s drawing, 3 stalls, 1 over 50 ms, longest 248.9 ms, work max 558 us
perf: flat views 11, turned real: children 3, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed 143 view classes in 149 ms (background)
perf: stall 75 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 75 ms
perf: stall 89 ms = app code (taps, posts) 84 ms (inflating 0 ms, 2 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (3 views), other 4 ms
perf: 2 frames, main thread stalls 6 over 16.7 ms, 2 over 50 ms, longest 89.2 ms, runtime work 2032 us avg, 3523 us max | so far 2 s drawing, 9 stalls, 3 over 50 ms, longest 248.9 ms, work max 3523 us
perf: stall 115 ms = app code (taps, posts) 111 ms (inflating 1 ms, 2 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 29 ms (3 views), other 0 ms
perf: stall 76 ms = app code (taps, posts) 71 ms (inflating 0 ms, 2 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (2 views), other 4 ms
perf: image ImageView#7f090557 -> ic_tool_backtrack.png
perf: stall 68 ms = app code (taps, posts) 62 ms (inflating 0 ms, 2 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (3 views), other 5 ms
perf: stall 69 ms = app code (taps, posts) 64 ms (inflating 0 ms, 2 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (3 views), other 4 ms
perf: stall 107 ms = app code (taps, posts) 103 ms (inflating 0 ms, 2 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (3 views), other 3 ms
perf: stall 80 ms = app code (taps, posts) 77 ms (inflating 0 ms, 2 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (3 views), other 2 ms
perf: stall 123 ms = app code (taps, posts) 118 ms (inflating 0 ms, 2 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (3 views), other 5 ms
perf: stall 118 ms = app code (taps, posts) 113 ms (inflating 0 ms, 2 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (2 views), other 3 ms
perf: image ImageView#7f090557 -> ic_tool_backtrack.png
perf: stall 56 ms = app code (taps, posts) 50 ms (inflating 0 ms, 2 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (3 views), other 5 ms
perf: stall 92 ms = app code (taps, posts) 88 ms (inflating 0 ms, 2 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (3 views), other 3 ms
perf: stall 94 ms = app code (taps, posts) 92 ms (inflating 0 ms, 2 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (3 views), other 2 ms
perf: stall 58 ms = app code (taps, posts) 54 ms (inflating 0 ms, 2 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (3 views), other 3 ms
perf: image ImageView#7f090557 -> ic_tool_backtrack.png
perf: stall 151 ms = app code (taps, posts) 149 ms (inflating 0 ms, 2 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (3 views), other 1 ms
perf: stall 73 ms = app code (taps, posts) 67 ms (inflating 0 ms, 2 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (3 views), other 4 ms
perf: image image -> ic_arrow_down_widget.png
perf: flat views 90, turned real: children 4, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 88 ms = app code (taps, posts) 85 ms (inflating 0 ms, 2 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (3 views), other 2 ms
perf: image image -> ic_arrow_down_widget.png
perf: stall 55 ms = app code (taps, posts) 51 ms (inflating 0 ms, 2 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 3 ms
perf: stall 53 ms = app code (taps, posts) 48 ms (inflating 0 ms, 2 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (3 views), other 4 ms
perf: stall 122 ms = app code (taps, posts) 117 ms (inflating 0 ms, 2 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (3 views), other 4 ms
perf: image image -> ic_arrow_down_widget.png
perf: stall 102 ms = app code (taps, posts) 96 ms (inflating 0 ms, 2 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (4 views), other 4 ms
perf: stall 99 ms = app code (taps, posts) 94 ms (inflating 0 ms, 2 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (3 views), other 4 ms
perf: main thread busy 747 ms, at: UIControl.$m$initWithFrame$ < UIControl.init < UIControl.<init>:165 < UITextField.<init>:133 < INode$4.run < RunnableAsObjCBlockMarshaler.invoked:3 < UIApplication.main < UIApplication.main:437 < Main.main:117
perf: main thread busy 1462 ms, at: UIControl.$m$initWithFrame$ < UIControl.init < UIControl.<init>:165 < UITextField.<init>:133 < INode$4.run < RunnableAsObjCBlockMarshaler.invoked:3 < UIApplication.main < UIApplication.main:437 < Main.main:117
perf: text input warmed in 1549 ms
perf: stall 1554 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1554 ms
perf: warmed fallback fonts in 4335 ms (background), each ms: 3743 96 16 14 3 9 0 11 7 8 2 0 3 2 0 4 0 0
perf: startup at 15 s (ms after main): app delegate 800, didFinishLaunching 835, native libraries 844, droid start 1063, Application made 1064, providers 1136, Application.onCreate 1421, window 1457, MainActivity.onCreate 1601, OnboardingActivity resumed 1742, OnboardingActivity.onCreate 1742, text input warmed 8091
## last lines of the app's output
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:14:56.429 TrailSenseL[24941:71100] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:319)
    at jp0.run(Unknown Source)
2026-12-29 08:14:56.429 TrailSenseL[24941:71100] droid-thread: DefaultDispatcher-worker-3 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:319)
    at jp0.run(Unknown Source)
2026-12-29 08:14:56.429 TrailSenseL[24941:71100] droid-thread: arch_disk_io_0 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:66661)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:1)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:14:56.429 TrailSenseL[24941:71100] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:14:56.430 TrailSenseL[24941:71100] droid-thread: arch_disk_io_1 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:66661)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:1)
    at java.lang.Thread.run(Thread.java)
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:66661)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:1)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:14:56.420 Df TrailSenseL[24941:115bc] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:14:56.420 Df TrailSenseL[24941:115bc] droid-thread: arch_disk_io_1 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:66661)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:1)
    at java.lang.Thread.run(Thread.java)
## where the time went
+0s start
+0s simulator booted by prep.sh
+4s signed
+4s booted, home screen up
+10s installed
+13s launched
+65s watched 45s
+68s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.4.1
[+11s] Pillow ready
[+22s] frames.swift compiled
[+30s] fps.swift compiled
[+63s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+246s] simulator booted
[+246s] all ready
