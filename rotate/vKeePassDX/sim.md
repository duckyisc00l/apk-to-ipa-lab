SUMMARY: PASS. launched, still running, crash reports 0, steps 2 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.vkeepassdx (vKeePassDX)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.vkeepassdx: 47314
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot up
ui up: KeePassDX | About | Settings | KeePass | DX | CREATE NEW VAULT | OPEN EXISTING VAULT
rotate left
shot left
ui left: KeePassDX | About | Settings | KeePass | DX | CREATE NEW VAULT | OPEN EXISTING VAULT
rotate portrait
shot back
ui back: KeePassDX | About | Settings | KeePass | DX | CREATE NEW VAULT | OPEN EXISTING VAULT
after the steps: still running
fps: median 44, p10 39, best 51 over 20 seconds of motion (1193 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:23: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:24: D/com.kunzisoft.keepass.utils.DexUtil: Failed to check for DeX mode; likely not Samsung device: java.lang.NoSuchFieldException: SEM_DESKTOP_MODE_ENABLED   [x2 similar]
sim-console.log:26: D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.   [x2 similar]
sim-console.log:27: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:83: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:97: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:149: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:150: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 2 s, process start to main() 1.4 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image AppCompatImageButton#ffffffff -> ic_arrow_back_white_24dp.png
perf: image AppCompatImageButton#ffffffff -> ic_info_white_24dp.png
perf: image AppCompatImageView#ffffffff -> ic_safety_check_off_white_24dp.png
perf: first text measure on the main thread 1 ms
perf: image image -> ic_settings_white_24dp.png
perf: image image -> ic_help_white_24dp.png
perf: image image -> ic_database_plus_white_24dp.png
perf: image image -> ic_folder_white_24dp.png
perf: warmed the main font in 95 ms (background, from main())
perf: first frame 3904 ms after launch, 906 ms after main()
perf: startup (ms after main): app delegate 75, didFinishLaunching 253, native libraries 261, droid start 462, Application made 463, providers 470, Application.onCreate 479, window 492, FileDatabaseSelectActivity resumed 807, FileDatabaseSelectActivity.onCreate 807, first frame 906
perf: stall 215 ms = app code (taps, posts) 128 ms (inflating 61 ms, 6 layouts), frame pass 0 ms (measure+layout 4 ms), drawing 83 ms (24 views), other 3 ms
perf:   by view class (own ms x calls): MaterialButton 19 ms (measure 1.4 x4, layout 0.4 x2, create 17.1 x2, attach 0.6 x2); ToolbarSpecial 13 ms (create 13.4 x1, attach 0.1 x1); RecyclerView 12 ms (measure 0.0 x2, layout 0.0 x1, create 12.2 x1, attach 0.4 x1); ConstraintLayout 8 ms (measure 0.5 x4, layout 0.0 x2, create 7.4 x2, attach 0.0 x2); CollapsingToolbarLayout 2 ms (measure 0.1 x2, layout 0.2 x1, create 2.0 x1, attach 0.2 x1); AppBarLayout 1 ms (measure 0.0 x2, layout 0.0 x1, create 1.1 x1, attach 0.5 x1); MaterialTextView 1 ms (measure 0.1 x4, layout 0.0 x2, create 0.8 x4, attach 0.2 x4); CoordinatorLayout 1 ms (measure 0.0 x2, layout 0.6 x1, create 0.4 x1, attach 0.0 x1)
perf: flat views 15, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 36 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 215.4 ms, runtime work 103 us avg, 748 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 215.4 ms, work max 748 us
perf: warmed 119 view classes in 16 ms (background)
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 21.3 ms, runtime work 70 us avg, 156 us max | so far 2 s drawing, 3 stalls, 1 over 50 ms, longest 215.4 ms, work max 748 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 66 us avg, 139 us max | so far 3 s drawing, 3 stalls, 1 over 50 ms, longest 215.4 ms, work max 748 us
perf: warmed fallback fonts in 827 ms (background), each ms: 163 96 22 19 9 24 2 9 0 28 2 5 5 1 1 1 0 3
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 76 us avg, 536 us max | so far 4 s drawing, 3 stalls, 1 over 50 ms, longest 215.4 ms, work max 748 us
perf: text input warmed in 29 ms
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 34.1 ms, runtime work 68 us avg, 139 us max | so far 5 s drawing, 4 stalls, 1 over 50 ms, longest 215.4 ms, work max 748 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.8 ms, runtime work 82 us avg, 315 us max | so far 6 s drawing, 4 stalls, 1 over 50 ms, longest 215.4 ms, work max 748 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 74 us avg, 152 us max | so far 7 s drawing, 4 stalls, 1 over 50 ms, longest 215.4 ms, work max 748 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 67 us avg, 114 us max | so far 8 s drawing, 4 stalls, 1 over 50 ms, longest 215.4 ms, work max 748 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 69 us avg, 134 us max | so far 9 s drawing, 4 stalls, 1 over 50 ms, longest 215.4 ms, work max 748 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 61 us avg, 119 us max | so far 10 s drawing, 4 stalls, 1 over 50 ms, longest 215.4 ms, work max 748 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.4 ms, runtime work 71 us avg, 176 us max | so far 11 s drawing, 4 stalls, 1 over 50 ms, longest 215.4 ms, work max 748 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.4 ms, runtime work 74 us avg, 163 us max | so far 12 s drawing, 4 stalls, 1 over 50 ms, longest 215.4 ms, work max 748 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.9 ms, runtime work 65 us avg, 148 us max | so far 13 s drawing, 4 stalls, 1 over 50 ms, longest 215.4 ms, work max 748 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.9 ms, runtime work 101 us avg, 1641 us max | so far 14 s drawing, 4 stalls, 1 over 50 ms, longest 215.4 ms, work max 1641 us
perf: startup at 15 s (ms after main): app delegate 75, didFinishLaunching 253, native libraries 261, droid start 462, Application made 463, providers 470, Application.onCreate 479, window 492, FileDatabaseSelectActivity resumed 807, FileDatabaseSelectActivity.onCreate 807, text input warmed 5533
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 68 us avg, 127 us max | so far 15 s drawing, 4 stalls, 1 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.7 ms, runtime work 64 us avg, 116 us max | so far 16 s drawing, 4 stalls, 1 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.4 ms, runtime work 71 us avg, 321 us max | so far 17 s drawing, 4 stalls, 1 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 68 us avg, 170 us max | so far 18 s drawing, 4 stalls, 1 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.4 ms, runtime work 83 us avg, 323 us max | so far 19 s drawing, 4 stalls, 1 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.6 ms, runtime work 72 us avg, 141 us max | so far 20 s drawing, 4 stalls, 1 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.2 ms, runtime work 74 us avg, 272 us max | so far 21 s drawing, 4 stalls, 1 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.6 ms, runtime work 79 us avg, 320 us max | so far 22 s drawing, 4 stalls, 1 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.9 ms, runtime work 73 us avg, 162 us max | so far 23 s drawing, 4 stalls, 1 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 66 us avg, 135 us max | so far 24 s drawing, 4 stalls, 1 over 50 ms, longest 215.4 ms, work max 1641 us
perf: stall 91 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 80 ms (1 views), other 10 ms
perf: 54 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 91.3 ms, runtime work 81 us avg, 274 us max | so far 25 s drawing, 5 stalls, 2 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.3 ms, runtime work 77 us avg, 238 us max | so far 26 s drawing, 5 stalls, 2 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.4 ms, runtime work 65 us avg, 111 us max | so far 27 s drawing, 5 stalls, 2 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.0 ms, runtime work 74 us avg, 234 us max | so far 28 s drawing, 5 stalls, 2 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 78 us avg, 336 us max | so far 29 s drawing, 5 stalls, 2 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.3 ms, runtime work 88 us avg, 368 us max | so far 30 s drawing, 5 stalls, 2 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.4 ms, runtime work 86 us avg, 206 us max | so far 31 s drawing, 5 stalls, 2 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.0 ms, runtime work 72 us avg, 143 us max | so far 32 s drawing, 5 stalls, 2 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 68 us avg, 182 us max | so far 33 s drawing, 5 stalls, 2 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.3 ms, runtime work 85 us avg, 222 us max | so far 34 s drawing, 5 stalls, 2 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.9 ms, runtime work 78 us avg, 223 us max | so far 35 s drawing, 5 stalls, 2 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 23.6 ms, runtime work 69 us avg, 142 us max | so far 36 s drawing, 7 stalls, 2 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.5 ms, runtime work 95 us avg, 330 us max | so far 37 s drawing, 7 stalls, 2 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 64 us avg, 107 us max | so far 38 s drawing, 7 stalls, 2 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 74 us avg, 180 us max | so far 39 s drawing, 7 stalls, 2 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 76 us avg, 143 us max | so far 40 s drawing, 7 stalls, 2 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 84 us avg, 187 us max | so far 41 s drawing, 7 stalls, 2 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.1 ms, runtime work 82 us avg, 256 us max | so far 42 s drawing, 7 stalls, 2 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 90 us avg, 160 us max | so far 43 s drawing, 7 stalls, 2 over 50 ms, longest 215.4 ms, work max 1641 us
perf: flat views 15, turned real: children 2, touches 0, fade or turn 0, moving 2, overlap 0, used directly 0
perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 40 ms (11 views), other 14 ms
perf: 56 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 55.1 ms, runtime work 78 us avg, 199 us max | so far 44 s drawing, 9 stalls, 3 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 70 us avg, 145 us max | so far 45 s drawing, 9 stalls, 3 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.6 ms, runtime work 87 us avg, 240 us max | so far 46 s drawing, 9 stalls, 3 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.4 ms, runtime work 66 us avg, 151 us max | so far 47 s drawing, 9 stalls, 3 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.9 ms, runtime work 69 us avg, 116 us max | so far 48 s drawing, 9 stalls, 3 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.4 ms, runtime work 71 us avg, 204 us max | so far 49 s drawing, 9 stalls, 3 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.0 ms, runtime work 84 us avg, 506 us max | so far 50 s drawing, 9 stalls, 3 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.8 ms, runtime work 104 us avg, 500 us max | so far 51 s drawing, 10 stalls, 3 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.8 ms, runtime work 94 us avg, 1293 us max | so far 52 s drawing, 10 stalls, 3 over 50 ms, longest 215.4 ms, work max 1641 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 68 us avg, 140 us max | so far 53 s drawing, 10 stalls, 3 over 50 ms, longest 215.4 ms, work max 1641 us
## last lines of the app's output
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.park(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.tryPark(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
2026-12-29 11:28:44.878 vKeePassDX[47314:368574] droid-thread: DefaultDispatcher-worker-4 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.park(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.tryPark(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
2026-12-29 11:28:44.878 vKeePassDX[47314:368574] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:65665)
    at java.lang.Thread.run(Thread.java:4388)
2026-12-29 11:28:44.878 vKeePassDX[47314:368574] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java:4388)
2026-12-29 11:28:44.878 vKeePassDX[47314:368574] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.park(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.tryPark(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
2026-12-29 11:28:45.213 vKeePassDX[47314:368482] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.0 ms, runtime work 84 us avg, 506 us max | so far 50 s drawing, 9 stalls, 3 over 50 ms, longest 215.4 ms, work max 1641 us
2026-12-29 11:28:46.219 vKeePassDX[47314:368482] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.8 ms, runtime work 104 us avg, 500 us max | so far 51 s drawing, 10 stalls, 3 over 50 ms, longest 215.4 ms, work max 1641 us
2026-12-29 11:28:47.220 vKeePassDX[47314:368482] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.8 ms, runtime work 94 us avg, 1293 us max | so far 52 s drawing, 10 stalls, 3 over 50 ms, longest 215.4 ms, work max 1641 us
2026-12-29 11:28:48.221 vKeePassDX[47314:368482] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 68 us avg, 140 us max | so far 53 s drawing, 10 stalls, 3 over 50 ms, longest 215.4 ms, work max 1641 us
## app's system log (last lines, full in sim-applog.log)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
2026-12-29 11:28:44.778 Df vKeePassDX[47314:59fbe] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:65665)
    at java.lang.Thread.run(Thread.java:4388)
2026-12-29 11:28:44.778 Df vKeePassDX[47314:59fbe] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java:4388)
2026-12-29 11:28:44.778 Df vKeePassDX[47314:59fbe] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.park(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.tryPark(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
2026-12-29 11:28:45.113 Df vKeePassDX[47314:59f62] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.0 ms, runtime work 84 us avg, 506 us max | so far 50 s drawing, 9 stalls, 3 over 50 ms, longest 215.4 ms, work max 1641 us
2026-12-29 11:28:46.118 Df vKeePassDX[47314:59f62] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.8 ms, runtime work 104 us avg, 500 us max | so far 51 s drawing, 10 stalls, 3 over 50 ms, longest 215.4 ms, work max 1641 us
2026-12-29 11:28:47.120 Df vKeePassDX[47314:59f62] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.8 ms, runtime work 94 us avg, 1293 us max | so far 52 s drawing, 10 stalls, 3 over 50 ms, longest 215.4 ms, work max 1641 us
2026-12-29 11:28:48.121 Df vKeePassDX[47314:59f62] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 68 us avg, 140 us max | so far 53 s drawing, 10 stalls, 3 over 50 ms, longest 215.4 ms, work max 1641 us
## where the time went
+0s start
+7s signed
+16s booted, home screen up
+19s installed
+22s launched
+48s watched 15s
+48s input tool ready
+75s steps done
+135s recording turned into GIF and contact sheet
+141s logs read, done
