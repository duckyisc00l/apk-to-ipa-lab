SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.vkeepassdx (vKeePassDX)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
app launched with: -AppleLanguages (he) -AppleLocale he_IL
com.duckyisc00l.vkeepassdx: 88421
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: KeePassDX | אודות | העדפות | KeePass | DX | צור כספת חדשה | פתח כספת קיימת
after the steps: still running
fps: median 41, p10 36, best 44 over 10 seconds of motion (537 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:24: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:25: D/com.kunzisoft.keepass.utils.DexUtil: Failed to check for DeX mode; likely not Samsung device: java.lang.NoSuchFieldException: SEM_DESKTOP_MODE_ENABLED   [x2 similar]
sim-console.log:27: D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.   [x2 similar]
sim-console.log:28: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:83: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:97: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:155: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:156: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 2.1 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image AppCompatImageButton#ffffffff -> ic_arrow_back_white_24dp.png
perf: image AppCompatImageButton#ffffffff -> ic_info_white_24dp.png
perf: image AppCompatImageView#ffffffff -> ic_safety_check_off_white_24dp.png
perf: first text measure on the main thread 9 ms
perf: image image -> ic_help_white_24dp.png
perf: image image -> ic_settings_white_24dp.png
perf: image image -> ic_database_plus_white_24dp.png
perf: image image -> ic_folder_white_24dp.png
perf: warmed the main font in 336 ms (background, from main())
perf: first frame 3787 ms after launch, 1383 ms after main()
perf: startup (ms after main): app delegate 103, didFinishLaunching 283, native libraries 300, droid start 785, Application made 786, providers 795, Application.onCreate 808, window 824, FileDatabaseSelectActivity resumed 1243, FileDatabaseSelectActivity.onCreate 1243, first frame 1383
perf: stall 330 ms = app code (taps, posts) 211 ms (inflating 103 ms, 6 layouts), frame pass 0 ms (measure+layout 13 ms), drawing 123 ms (24 views), other 0 ms
perf:   by view class (own ms x calls): MaterialButton 37 ms (measure 9.8 x4, layout 0.4 x2, create 26.6 x2, attach 0.6 x2); CollapsingToolbarLayout 25 ms (measure 0.1 x2, layout 0.2 x1, create 24.5 x1, attach 0.3 x1); ToolbarSpecial 20 ms (create 20.5 x1, attach 0.1 x1); ConstraintLayout 9 ms (measure 0.5 x4, layout 0.0 x2, create 9.2 x2, attach 0.0 x2); AppBarLayout 5 ms (measure 0.0 x2, layout 0.0 x1, create 4.5 x1, attach 0.4 x1); RecyclerView 3 ms (measure 0.0 x2, layout 0.0 x1, create 2.7 x1, attach 0.3 x1); MaterialToolbar 2 ms (measure 0.0 x2, layout 0.0 x1, create 2.5 x1, attach 0.0 x1); CoordinatorLayout 2 ms (measure 0.0 x2, layout 0.6 x1, create 1.6 x1, attach 0.0 x1)
perf: flat views 15, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 27 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 330.1 ms, runtime work 181 us avg, 2045 us max | so far 1 s drawing, 3 stalls, 1 over 50 ms, longest 330.1 ms, work max 2045 us
perf: warmed 119 view classes in 26 ms (background)
perf: 57 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 26.0 ms, runtime work 87 us avg, 605 us max | so far 2 s drawing, 5 stalls, 1 over 50 ms, longest 330.1 ms, work max 2045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.4 ms, runtime work 80 us avg, 290 us max | so far 3 s drawing, 5 stalls, 1 over 50 ms, longest 330.1 ms, work max 2045 us
perf: warmed fallback fonts in 690 ms (background), each ms: 94 118 10 12 0 12 20 0 1 7 2 1 2 4 1 0 0 0
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.3 ms, runtime work 83 us avg, 154 us max | so far 4 s drawing, 5 stalls, 1 over 50 ms, longest 330.1 ms, work max 2045 us
perf: text input warmed in 26 ms
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 33.8 ms, runtime work 86 us avg, 398 us max | so far 5 s drawing, 6 stalls, 1 over 50 ms, longest 330.1 ms, work max 2045 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.8 ms, runtime work 83 us avg, 154 us max | so far 6 s drawing, 6 stalls, 1 over 50 ms, longest 330.1 ms, work max 2045 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.2 ms, runtime work 77 us avg, 238 us max | so far 7 s drawing, 6 stalls, 1 over 50 ms, longest 330.1 ms, work max 2045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 71 us avg, 144 us max | so far 8 s drawing, 6 stalls, 1 over 50 ms, longest 330.1 ms, work max 2045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 71 us avg, 127 us max | so far 9 s drawing, 6 stalls, 1 over 50 ms, longest 330.1 ms, work max 2045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.5 ms, runtime work 81 us avg, 210 us max | so far 10 s drawing, 6 stalls, 1 over 50 ms, longest 330.1 ms, work max 2045 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.2 ms, runtime work 76 us avg, 237 us max | so far 11 s drawing, 6 stalls, 1 over 50 ms, longest 330.1 ms, work max 2045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.6 ms, runtime work 63 us avg, 105 us max | so far 12 s drawing, 6 stalls, 1 over 50 ms, longest 330.1 ms, work max 2045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.7 ms, runtime work 62 us avg, 102 us max | so far 13 s drawing, 6 stalls, 1 over 50 ms, longest 330.1 ms, work max 2045 us
perf: startup at 15 s (ms after main): app delegate 103, didFinishLaunching 283, native libraries 300, droid start 785, Application made 786, providers 795, Application.onCreate 808, window 824, FileDatabaseSelectActivity resumed 1243, FileDatabaseSelectActivity.onCreate 1243, text input warmed 5864
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 74 us avg, 137 us max | so far 14 s drawing, 6 stalls, 1 over 50 ms, longest 330.1 ms, work max 2045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.4 ms, runtime work 78 us avg, 162 us max | so far 15 s drawing, 6 stalls, 1 over 50 ms, longest 330.1 ms, work max 2045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.2 ms, runtime work 73 us avg, 155 us max | so far 16 s drawing, 6 stalls, 1 over 50 ms, longest 330.1 ms, work max 2045 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.7 ms, runtime work 71 us avg, 194 us max | so far 17 s drawing, 6 stalls, 1 over 50 ms, longest 330.1 ms, work max 2045 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.3 ms, runtime work 77 us avg, 251 us max | so far 18 s drawing, 6 stalls, 1 over 50 ms, longest 330.1 ms, work max 2045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.8 ms, runtime work 71 us avg, 168 us max | so far 19 s drawing, 6 stalls, 1 over 50 ms, longest 330.1 ms, work max 2045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.9 ms, runtime work 65 us avg, 126 us max | so far 20 s drawing, 6 stalls, 1 over 50 ms, longest 330.1 ms, work max 2045 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.2 ms, runtime work 78 us avg, 148 us max | so far 21 s drawing, 7 stalls, 1 over 50 ms, longest 330.1 ms, work max 2045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.2 ms, runtime work 81 us avg, 179 us max | so far 22 s drawing, 7 stalls, 1 over 50 ms, longest 330.1 ms, work max 2045 us
perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 54 ms (1 views), other 5 ms
perf: 57 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 59.7 ms, runtime work 88 us avg, 772 us max | so far 23 s drawing, 8 stalls, 2 over 50 ms, longest 330.1 ms, work max 2045 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 80 us avg, 219 us max | so far 24 s drawing, 8 stalls, 2 over 50 ms, longest 330.1 ms, work max 2045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.8 ms, runtime work 78 us avg, 166 us max | so far 25 s drawing, 8 stalls, 2 over 50 ms, longest 330.1 ms, work max 2045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.9 ms, runtime work 79 us avg, 151 us max | so far 26 s drawing, 8 stalls, 2 over 50 ms, longest 330.1 ms, work max 2045 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 75 us avg, 169 us max | so far 27 s drawing, 8 stalls, 2 over 50 ms, longest 330.1 ms, work max 2045 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.8 ms, runtime work 77 us avg, 584 us max | so far 28 s drawing, 8 stalls, 2 over 50 ms, longest 330.1 ms, work max 2045 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.9 ms, runtime work 74 us avg, 182 us max | so far 29 s drawing, 8 stalls, 2 over 50 ms, longest 330.1 ms, work max 2045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 65 us avg, 151 us max | so far 30 s drawing, 8 stalls, 2 over 50 ms, longest 330.1 ms, work max 2045 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.4 ms, runtime work 71 us avg, 152 us max | so far 31 s drawing, 8 stalls, 2 over 50 ms, longest 330.1 ms, work max 2045 us
## last lines of the app's output
2026-12-29 11:11:26.946 vKeePassDX[88421:227059] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java:4388)
2026-12-29 11:11:26.946 vKeePassDX[88421:227059] droid-thread: DefaultDispatcher-worker-1 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.park(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.tryPark(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
2026-12-29 11:11:26.947 vKeePassDX[88421:227059] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:65665)
    at java.lang.Thread.run(Thread.java:4388)
2026-12-29 11:11:26.947 vKeePassDX[88421:227059] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java:4388)
2026-12-29 11:11:27.213 vKeePassDX[88421:226876] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.9 ms, runtime work 65 us avg, 126 us max | so far 20 s drawing, 6 stalls, 1 over 50 ms, longest 330.1 ms, work max 2045 us
2026-12-29 11:11:28.215 vKeePassDX[88421:226876] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.2 ms, runtime work 78 us avg, 148 us max | so far 21 s drawing, 7 stalls, 1 over 50 ms, longest 330.1 ms, work max 2045 us
2026-12-29 11:11:29.215 vKeePassDX[88421:226876] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.2 ms, runtime work 81 us avg, 179 us max | so far 22 s drawing, 7 stalls, 1 over 50 ms, longest 330.1 ms, work max 2045 us
2026-12-29 11:11:29.560 vKeePassDX[88421:226876] perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 54 ms (1 views), other 5 ms
2026-12-29 11:11:30.216 vKeePassDX[88421:226876] perf: 57 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 59.7 ms, runtime work 88 us avg, 772 us max | so far 23 s drawing, 8 stalls, 2 over 50 ms, longest 330.1 ms, work max 2045 us
2026-12-29 11:11:31.221 vKeePassDX[88421:226876] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 80 us avg, 219 us max | so far 24 s drawing, 8 stalls, 2 over 50 ms, longest 330.1 ms, work max 2045 us
2026-12-29 11:11:32.224 vKeePassDX[88421:226876] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.8 ms, runtime work 78 us avg, 166 us max | so far 25 s drawing, 8 stalls, 2 over 50 ms, longest 330.1 ms, work max 2045 us
2026-12-29 11:11:33.226 vKeePassDX[88421:226876] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.9 ms, runtime work 79 us avg, 151 us max | so far 26 s drawing, 8 stalls, 2 over 50 ms, longest 330.1 ms, work max 2045 us
2026-12-29 11:11:34.227 vKeePassDX[88421:226876] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 75 us avg, 169 us max | so far 27 s drawing, 8 stalls, 2 over 50 ms, longest 330.1 ms, work max 2045 us
2026-12-29 11:11:35.231 vKeePassDX[88421:226876] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.8 ms, runtime work 77 us avg, 584 us max | so far 28 s drawing, 8 stalls, 2 over 50 ms, longest 330.1 ms, work max 2045 us
2026-12-29 11:11:36.231 vKeePassDX[88421:226876] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.9 ms, runtime work 74 us avg, 182 us max | so far 29 s drawing, 8 stalls, 2 over 50 ms, longest 330.1 ms, work max 2045 us
2026-12-29 11:11:37.234 vKeePassDX[88421:226876] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 65 us avg, 151 us max | so far 30 s drawing, 8 stalls, 2 over 50 ms, longest 330.1 ms, work max 2045 us
2026-12-29 11:11:38.240 vKeePassDX[88421:226876] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.4 ms, runtime work 71 us avg, 152 us max | so far 31 s drawing, 8 stalls, 2 over 50 ms, longest 330.1 ms, work max 2045 us
## app's system log (last lines, full in sim-applog.log)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
2026-12-29 11:11:26.846 Df vKeePassDX[88421:376f3] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:65665)
    at java.lang.Thread.run(Thread.java:4388)
2026-12-29 11:11:26.847 Df vKeePassDX[88421:376f3] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java:4388)
2026-12-29 11:11:27.113 Df vKeePassDX[88421:3763c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.9 ms, runtime work 65 us avg, 126 us max | so far 20 s drawing, 6 stalls, 1 over 50 ms, longest 330.1 ms, work max 2045 us
2026-12-29 11:11:28.115 Df vKeePassDX[88421:3763c] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.2 ms, runtime work 78 us avg, 148 us max | so far 21 s drawing, 7 stalls, 1 over 50 ms, longest 330.1 ms, work max 2045 us
2026-12-29 11:11:29.115 Df vKeePassDX[88421:3763c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.2 ms, runtime work 81 us avg, 179 us max | so far 22 s drawing, 7 stalls, 1 over 50 ms, longest 330.1 ms, work max 2045 us
2026-12-29 11:11:29.460 Df vKeePassDX[88421:3763c] perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 54 ms (1 views), other 5 ms
2026-12-29 11:11:30.116 Df vKeePassDX[88421:3763c] perf: 57 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 59.7 ms, runtime work 88 us avg, 772 us max | so far 23 s drawing, 8 stalls, 2 over 50 ms, longest 330.1 ms, work max 2045 us
2026-12-29 11:11:31.121 Df vKeePassDX[88421:3763c] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 80 us avg, 219 us max | so far 24 s drawing, 8 stalls, 2 over 50 ms, longest 330.1 ms, work max 2045 us
2026-12-29 11:11:32.124 Df vKeePassDX[88421:3763c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.8 ms, runtime work 78 us avg, 166 us max | so far 25 s drawing, 8 stalls, 2 over 50 ms, longest 330.1 ms, work max 2045 us
2026-12-29 11:11:33.126 Df vKeePassDX[88421:3763c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.9 ms, runtime work 79 us avg, 151 us max | so far 26 s drawing, 8 stalls, 2 over 50 ms, longest 330.1 ms, work max 2045 us
2026-12-29 11:11:34.127 Df vKeePassDX[88421:3763c] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 75 us avg, 169 us max | so far 27 s drawing, 8 stalls, 2 over 50 ms, longest 330.1 ms, work max 2045 us
2026-12-29 11:11:35.131 Df vKeePassDX[88421:3763c] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.8 ms, runtime work 77 us avg, 584 us max | so far 28 s drawing, 8 stalls, 2 over 50 ms, longest 330.1 ms, work max 2045 us
2026-12-29 11:11:36.131 Df vKeePassDX[88421:3763c] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.9 ms, runtime work 74 us avg, 182 us max | so far 29 s drawing, 8 stalls, 2 over 50 ms, longest 330.1 ms, work max 2045 us
2026-12-29 11:11:37.133 Df vKeePassDX[88421:3763c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 65 us avg, 151 us max | so far 30 s drawing, 8 stalls, 2 over 50 ms, longest 330.1 ms, work max 2045 us
2026-12-29 11:11:38.139 Df vKeePassDX[88421:3763c] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.4 ms, runtime work 71 us avg, 152 us max | so far 31 s drawing, 8 stalls, 2 over 50 ms, longest 330.1 ms, work max 2045 us
## where the time went
+0s start
+4s signed
+11s booted, home screen up
+13s installed
+15s launched
+34s watched 15s
+34s input tool ready
+46s steps done
+84s recording turned into GIF and contact sheet
+91s logs read, done
