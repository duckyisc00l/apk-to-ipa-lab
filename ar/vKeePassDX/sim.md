SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.vkeepassdx (vKeePassDX)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
app launched with: -AppleLanguages (ar) -AppleLocale ar_SA
com.duckyisc00l.vkeepassdx: 56365
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: KeePassDX | عن التطبيق | الإعدادات | KeePass | DX | إنشاء خزنة جديدة | فتح خزنة موجودة
after the steps: still running
fps: median 43, p10 13, best 45 over 8 seconds of motion (426 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:24: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:25: D/com.kunzisoft.keepass.utils.DexUtil: Failed to check for DeX mode; likely not Samsung device: java.lang.NoSuchFieldException: SEM_DESKTOP_MODE_ENABLED   [x2 similar]
sim-console.log:27: D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.   [x2 similar]
sim-console.log:28: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:83: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:97: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:154: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:155: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 2.1 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image AppCompatImageButton#ffffffff -> ic_arrow_back_white_24dp.png
perf: image AppCompatImageButton#ffffffff -> ic_info_white_24dp.png
perf: image AppCompatImageView#ffffffff -> ic_safety_check_off_white_24dp.png
perf: first text measure on the main thread 16 ms
perf: image image -> ic_help_white_24dp.png
perf: image image -> ic_settings_white_24dp.png
perf: image image -> ic_database_plus_white_24dp.png
perf: image image -> ic_folder_white_24dp.png
perf: first frame 3517 ms after launch, 1034 ms after main()
perf: startup (ms after main): app delegate 100, didFinishLaunching 337, native libraries 345, droid start 591, Application made 593, providers 616, Application.onCreate 635, window 649, FileDatabaseSelectActivity resumed 998, FileDatabaseSelectActivity.onCreate 998, first frame 1034
perf: stall 142 ms = app code (taps, posts) 134 ms (inflating 65 ms, 6 layouts), frame pass 0 ms (measure+layout 23 ms), drawing 47 ms (1 views), other 0 ms
perf:   by view class (own ms x calls): MaterialButton 37 ms (measure 17.5 x4, layout 0.9 x2, create 18.0 x2, attach 0.7 x2); ToolbarSpecial 13 ms (create 13.3 x1, attach 0.1 x1); CollapsingToolbarLayout 13 ms (measure 0.3 x2, layout 0.3 x1, create 12.5 x1, attach 0.2 x1); ConstraintLayout 8 ms (measure 0.9 x4, layout 0.1 x2, create 7.7 x2, attach 0.1 x2); AppBarLayout 2 ms (measure 0.1 x2, layout 0.0 x1, create 1.7 x1, attach 0.5 x1); RecyclerView 2 ms (measure 0.0 x2, layout 0.0 x1, create 2.0 x1, attach 0.3 x1); MaterialTextView 2 ms (measure 0.5 x4, layout 0.0 x2, create 1.4 x4, attach 0.4 x4); CoordinatorLayout 1 ms (measure 0.3 x2, layout 0.5 x1, create 0.4 x1, attach 0.1 x1)
perf: flat views 15, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 117 ms (background, from main())
perf: stall 170 ms = app code (taps, posts) 7 ms (inflating 0 ms, 0 layouts), frame pass 2 ms (measure+layout 2 ms), drawing 127 ms (24 views), other 33 ms
perf: 37 frames, main thread stalls 4 over 16.7 ms, 2 over 50 ms, longest 170.4 ms, runtime work 164 us avg, 2222 us max | so far 1 s drawing, 4 stalls, 2 over 50 ms, longest 170.4 ms, work max 2222 us
perf: warmed 119 view classes in 9 ms (background)
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.0 ms, runtime work 85 us avg, 187 us max | so far 2 s drawing, 5 stalls, 2 over 50 ms, longest 170.4 ms, work max 2222 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.4 ms, runtime work 72 us avg, 150 us max | so far 3 s drawing, 5 stalls, 2 over 50 ms, longest 170.4 ms, work max 2222 us
perf: warmed fallback fonts in 612 ms (background), each ms: 75 72 16 0 3 9 1 2 1 3 4 1 4 1 11 1 0 0
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 86 us avg, 204 us max | so far 4 s drawing, 5 stalls, 2 over 50 ms, longest 170.4 ms, work max 2222 us
perf: text input warmed in 49 ms
perf: stall 54 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 54 ms
perf: 56 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 54.3 ms, runtime work 76 us avg, 138 us max | so far 5 s drawing, 6 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.3 ms, runtime work 78 us avg, 183 us max | so far 6 s drawing, 6 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 76 us avg, 138 us max | so far 7 s drawing, 6 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.5 ms, runtime work 79 us avg, 189 us max | so far 8 s drawing, 6 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.9 ms, runtime work 73 us avg, 239 us max | so far 9 s drawing, 6 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.9 ms, runtime work 77 us avg, 194 us max | so far 10 s drawing, 6 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.3 ms, runtime work 71 us avg, 140 us max | so far 11 s drawing, 6 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 76 us avg, 153 us max | so far 12 s drawing, 6 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.9 ms, runtime work 79 us avg, 335 us max | so far 13 s drawing, 6 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 76 us avg, 173 us max | so far 14 s drawing, 6 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
perf: startup at 15 s (ms after main): app delegate 100, didFinishLaunching 337, native libraries 345, droid start 591, Application made 593, providers 616, Application.onCreate 635, window 649, FileDatabaseSelectActivity resumed 998, FileDatabaseSelectActivity.onCreate 998, text input warmed 5709
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.7 ms, runtime work 74 us avg, 231 us max | so far 15 s drawing, 6 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.4 ms, runtime work 68 us avg, 141 us max | so far 16 s drawing, 6 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 77 us avg, 228 us max | so far 17 s drawing, 6 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.1 ms, runtime work 84 us avg, 204 us max | so far 18 s drawing, 6 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.4 ms, runtime work 82 us avg, 193 us max | so far 19 s drawing, 6 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 68 us avg, 155 us max | so far 20 s drawing, 6 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
perf: 56 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 48.2 ms, runtime work 62 us avg, 107 us max | so far 21 s drawing, 7 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 63 us avg, 123 us max | so far 22 s drawing, 7 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 65 us avg, 153 us max | so far 23 s drawing, 7 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 65 us avg, 113 us max | so far 24 s drawing, 7 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 73 us avg, 166 us max | so far 25 s drawing, 7 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 64 us avg, 171 us max | so far 26 s drawing, 7 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.7 ms, runtime work 67 us avg, 134 us max | so far 27 s drawing, 7 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.4 ms, runtime work 63 us avg, 126 us max | so far 28 s drawing, 7 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
## last lines of the app's output
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java:4388)
2026-12-29 11:02:53.875 vKeePassDX[56365:150356] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java:4388)
2026-12-29 11:02:53.875 vKeePassDX[56365:150356] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java:4388)
2026-12-29 11:02:53.876 vKeePassDX[56365:150356] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.park(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.tryPark(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
2026-12-29 11:02:53.876 vKeePassDX[56365:150356] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:65665)
    at java.lang.Thread.run(Thread.java:4388)
2026-12-29 11:02:54.077 vKeePassDX[56365:150114] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 68 us avg, 155 us max | so far 20 s drawing, 6 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
2026-12-29 11:02:55.078 vKeePassDX[56365:150114] perf: 56 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 48.2 ms, runtime work 62 us avg, 107 us max | so far 21 s drawing, 7 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
2026-12-29 11:02:56.083 vKeePassDX[56365:150114] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 63 us avg, 123 us max | so far 22 s drawing, 7 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
2026-12-29 11:02:57.088 vKeePassDX[56365:150114] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 65 us avg, 153 us max | so far 23 s drawing, 7 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
2026-12-29 11:02:58.089 vKeePassDX[56365:150114] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 65 us avg, 113 us max | so far 24 s drawing, 7 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
2026-12-29 11:02:59.089 vKeePassDX[56365:150114] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 73 us avg, 166 us max | so far 25 s drawing, 7 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
2026-12-29 11:03:00.090 vKeePassDX[56365:150114] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 64 us avg, 171 us max | so far 26 s drawing, 7 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
2026-12-29 11:03:01.093 vKeePassDX[56365:150114] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.7 ms, runtime work 67 us avg, 134 us max | so far 27 s drawing, 7 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
2026-12-29 11:03:02.098 vKeePassDX[56365:150114] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.4 ms, runtime work 63 us avg, 126 us max | so far 28 s drawing, 7 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java:4388)
2026-12-29 11:02:53.775 Df vKeePassDX[56365:24b54] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.park(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.tryPark(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
2026-12-29 11:02:53.776 Df vKeePassDX[56365:24b54] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:65665)
    at java.lang.Thread.run(Thread.java:4388)
2026-12-29 11:02:53.977 Df vKeePassDX[56365:24a62] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 68 us avg, 155 us max | so far 20 s drawing, 6 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
2026-12-29 11:02:54.977 Df vKeePassDX[56365:24a62] perf: 56 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 48.2 ms, runtime work 62 us avg, 107 us max | so far 21 s drawing, 7 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
2026-12-29 11:02:55.983 Df vKeePassDX[56365:24a62] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 63 us avg, 123 us max | so far 22 s drawing, 7 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
2026-12-29 11:02:56.988 Df vKeePassDX[56365:24a62] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 65 us avg, 153 us max | so far 23 s drawing, 7 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
2026-12-29 11:02:57.989 Df vKeePassDX[56365:24a62] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 65 us avg, 113 us max | so far 24 s drawing, 7 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
2026-12-29 11:02:58.989 Df vKeePassDX[56365:24a62] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 73 us avg, 166 us max | so far 25 s drawing, 7 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
2026-12-29 11:02:59.989 Df vKeePassDX[56365:24a62] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 64 us avg, 171 us max | so far 26 s drawing, 7 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
2026-12-29 11:03:00.993 Df vKeePassDX[56365:24a62] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.7 ms, runtime work 67 us avg, 134 us max | so far 27 s drawing, 7 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
2026-12-29 11:03:01.998 Df vKeePassDX[56365:24a62] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.4 ms, runtime work 63 us avg, 126 us max | so far 28 s drawing, 7 stalls, 3 over 50 ms, longest 170.4 ms, work max 2222 us
## where the time went
+0s start
+8s signed
+15s booted, home screen up
+18s installed
+20s launched
+38s watched 15s
+38s input tool ready
+48s steps done
+69s recording turned into GIF and contact sheet
+72s logs read, done
