SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.vkeepassdx (vKeePassDX)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
app launched with: -AppleLanguages (ja) -AppleLocale ja_JP
com.duckyisc00l.vkeepassdx: 17461
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: KeePassDX | 概要 | 設定 | KeePass | DX | 新しいデータベースを作成 | 既存のデータベースを開く
after the steps: still running
fps: median 44, p10 33, best 46 over 8 seconds of motion (469 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:24: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:25: D/com.kunzisoft.keepass.utils.DexUtil: Failed to check for DeX mode; likely not Samsung device: java.lang.NoSuchFieldException: SEM_DESKTOP_MODE_ENABLED   [x2 similar]
sim-console.log:27: D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.   [x2 similar]
sim-console.log:28: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-applog.log:11: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:85: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:99: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:151: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:152: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 2.0 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image AppCompatImageButton#ffffffff -> ic_arrow_back_white_24dp.png
perf: image AppCompatImageButton#ffffffff -> ic_info_white_24dp.png
perf: image AppCompatImageView#ffffffff -> ic_safety_check_off_white_24dp.png
perf: warmed the main font in 68 ms (background, from main())
perf: first text measure on the main thread 59 ms
perf: image image -> ic_settings_white_24dp.png
perf: image image -> ic_help_white_24dp.png
perf: image image -> ic_database_plus_white_24dp.png
perf: image image -> ic_folder_white_24dp.png
perf: first frame 3712 ms after launch, 962 ms after main()
perf: startup (ms after main): app delegate 105, didFinishLaunching 272, native libraries 280, droid start 473, Application made 474, providers 481, Application.onCreate 488, window 497, FileDatabaseSelectActivity resumed 825, FileDatabaseSelectActivity.onCreate 825, first frame 962
perf: stall 267 ms = app code (taps, posts) 195 ms (inflating 76 ms, 6 layouts), frame pass 0 ms (measure+layout 63 ms), drawing 77 ms (24 views), other 0 ms
perf:   by view class (own ms x calls): MaterialButton 75 ms (measure 60.0 x4, layout 0.7 x2, create 14.0 x2, attach 0.5 x2); CoordinatorLayout 19 ms (measure 0.0 x2, layout 0.6 x1, create 18.8 x1, attach 0.0 x1); ToolbarSpecial 17 ms (create 17.5 x1, attach 0.3 x1); ConstraintLayout 8 ms (measure 0.7 x4, layout 0.0 x2, create 8.1 x2, attach 0.0 x2); RecyclerView 4 ms (measure 0.0 x2, layout 0.0 x1, create 3.7 x1, attach 0.4 x1); CollapsingToolbarLayout 3 ms (measure 0.1 x2, layout 0.1 x1, create 2.6 x1, attach 0.2 x1); MaterialToolbar 2 ms (measure 0.0 x2, layout 0.0 x1, create 2.1 x1, attach 0.0 x1); AppBarLayout 2 ms (measure 0.0 x2, layout 0.0 x1, create 1.5 x1, attach 0.4 x1)
perf: flat views 15, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 29 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 267.1 ms, runtime work 281 us avg, 5505 us max | so far 1 s drawing, 3 stalls, 1 over 50 ms, longest 267.1 ms, work max 5505 us
perf: warmed 119 view classes in 28 ms (background)
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.2 ms, runtime work 80 us avg, 217 us max | so far 2 s drawing, 3 stalls, 1 over 50 ms, longest 267.1 ms, work max 5505 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.7 ms, runtime work 66 us avg, 171 us max | so far 3 s drawing, 3 stalls, 1 over 50 ms, longest 267.1 ms, work max 5505 us
perf: warmed fallback fonts in 598 ms (background), each ms: 1 111 22 18 7 10 0 1 0 7 8 1 0 0 0 0 3 7
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.5 ms, runtime work 71 us avg, 260 us max | so far 4 s drawing, 3 stalls, 1 over 50 ms, longest 267.1 ms, work max 5505 us
perf: text input warmed in 31 ms
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 34.8 ms, runtime work 69 us avg, 125 us max | so far 5 s drawing, 4 stalls, 1 over 50 ms, longest 267.1 ms, work max 5505 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.4 ms, runtime work 74 us avg, 195 us max | so far 6 s drawing, 4 stalls, 1 over 50 ms, longest 267.1 ms, work max 5505 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 72 us avg, 164 us max | so far 7 s drawing, 4 stalls, 1 over 50 ms, longest 267.1 ms, work max 5505 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 58 us avg, 118 us max | so far 8 s drawing, 4 stalls, 1 over 50 ms, longest 267.1 ms, work max 5505 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.3 ms, runtime work 64 us avg, 161 us max | so far 9 s drawing, 4 stalls, 1 over 50 ms, longest 267.1 ms, work max 5505 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 67 us avg, 199 us max | so far 10 s drawing, 4 stalls, 1 over 50 ms, longest 267.1 ms, work max 5505 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.4 ms, runtime work 69 us avg, 150 us max | so far 11 s drawing, 4 stalls, 1 over 50 ms, longest 267.1 ms, work max 5505 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.1 ms, runtime work 69 us avg, 137 us max | so far 12 s drawing, 4 stalls, 1 over 50 ms, longest 267.1 ms, work max 5505 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.0 ms, runtime work 63 us avg, 133 us max | so far 13 s drawing, 4 stalls, 1 over 50 ms, longest 267.1 ms, work max 5505 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 62 us avg, 175 us max | so far 14 s drawing, 4 stalls, 1 over 50 ms, longest 267.1 ms, work max 5505 us
perf: startup at 15 s (ms after main): app delegate 105, didFinishLaunching 272, native libraries 280, droid start 473, Application made 474, providers 481, Application.onCreate 488, window 497, FileDatabaseSelectActivity resumed 825, FileDatabaseSelectActivity.onCreate 825, text input warmed 5536
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.8 ms, runtime work 58 us avg, 135 us max | so far 15 s drawing, 4 stalls, 1 over 50 ms, longest 267.1 ms, work max 5505 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 58 us avg, 115 us max | so far 16 s drawing, 4 stalls, 1 over 50 ms, longest 267.1 ms, work max 5505 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 68 us avg, 177 us max | so far 17 s drawing, 4 stalls, 1 over 50 ms, longest 267.1 ms, work max 5505 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.8 ms, runtime work 67 us avg, 185 us max | so far 18 s drawing, 4 stalls, 1 over 50 ms, longest 267.1 ms, work max 5505 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.5 ms, runtime work 72 us avg, 142 us max | so far 19 s drawing, 4 stalls, 1 over 50 ms, longest 267.1 ms, work max 5505 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.8 ms, runtime work 69 us avg, 210 us max | so far 20 s drawing, 4 stalls, 1 over 50 ms, longest 267.1 ms, work max 5505 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 71 us avg, 193 us max | so far 21 s drawing, 4 stalls, 1 over 50 ms, longest 267.1 ms, work max 5505 us
perf: stall 75 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 75 ms
perf: 55 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 75.8 ms, runtime work 71 us avg, 174 us max | so far 22 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.5 ms, runtime work 61 us avg, 121 us max | so far 23 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.5 ms, runtime work 69 us avg, 184 us max | so far 24 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.4 ms, runtime work 71 us avg, 244 us max | so far 25 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.3 ms, runtime work 62 us avg, 298 us max | so far 26 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 60 us avg, 91 us max | so far 27 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 57 us avg, 106 us max | so far 28 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.5 ms, runtime work 58 us avg, 126 us max | so far 29 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.4 ms, runtime work 71 us avg, 279 us max | so far 30 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.2 ms, runtime work 77 us avg, 203 us max | so far 31 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 69 us avg, 459 us max | so far 32 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.1 ms, runtime work 61 us avg, 97 us max | so far 33 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.7 ms, runtime work 71 us avg, 507 us max | so far 34 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
## last lines of the app's output
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
2026-12-29 11:19:44.447 vKeePassDX[17461:296602] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.park(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.tryPark(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
2026-12-29 11:19:44.447 vKeePassDX[17461:296602] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java:4388)
2026-12-29 11:19:44.448 vKeePassDX[17461:296602] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:65665)
    at java.lang.Thread.run(Thread.java:4388)
2026-12-29 11:19:44.705 vKeePassDX[17461:296487] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.8 ms, runtime work 69 us avg, 210 us max | so far 20 s drawing, 4 stalls, 1 over 50 ms, longest 267.1 ms, work max 5505 us
2026-12-29 11:19:45.709 vKeePassDX[17461:296487] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 71 us avg, 193 us max | so far 21 s drawing, 4 stalls, 1 over 50 ms, longest 267.1 ms, work max 5505 us
2026-12-29 11:19:46.104 vKeePassDX[17461:296487] perf: stall 75 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 75 ms
2026-12-29 11:19:46.164 vKeePassDX[17461:296487] ax: first ask from accessibility, 2 elements
2026-12-29 11:19:46.709 vKeePassDX[17461:296487] perf: 55 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 75.8 ms, runtime work 71 us avg, 174 us max | so far 22 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
2026-12-29 11:19:47.709 vKeePassDX[17461:296487] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.5 ms, runtime work 61 us avg, 121 us max | so far 23 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
2026-12-29 11:19:48.713 vKeePassDX[17461:296487] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.5 ms, runtime work 69 us avg, 184 us max | so far 24 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
2026-12-29 11:19:49.714 vKeePassDX[17461:296487] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.4 ms, runtime work 71 us avg, 244 us max | so far 25 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
2026-12-29 11:19:50.719 vKeePassDX[17461:296487] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.3 ms, runtime work 62 us avg, 298 us max | so far 26 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
2026-12-29 11:19:51.720 vKeePassDX[17461:296487] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 60 us avg, 91 us max | so far 27 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
2026-12-29 11:19:52.721 vKeePassDX[17461:296487] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 57 us avg, 106 us max | so far 28 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
2026-12-29 11:19:53.721 vKeePassDX[17461:296487] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.5 ms, runtime work 58 us avg, 126 us max | so far 29 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
2026-12-29 11:19:54.722 vKeePassDX[17461:296487] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.4 ms, runtime work 71 us avg, 279 us max | so far 30 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
2026-12-29 11:19:55.726 vKeePassDX[17461:296487] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.2 ms, runtime work 77 us avg, 203 us max | so far 31 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
2026-12-29 11:19:56.726 vKeePassDX[17461:296487] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 69 us avg, 459 us max | so far 32 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
2026-12-29 11:19:57.731 vKeePassDX[17461:296487] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.1 ms, runtime work 61 us avg, 97 us max | so far 33 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
2026-12-29 11:19:58.732 vKeePassDX[17461:296487] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.7 ms, runtime work 71 us avg, 507 us max | so far 34 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
## app's system log (last lines, full in sim-applog.log)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java:4388)
2026-12-29 11:19:44.347 Df vKeePassDX[17461:4869a] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:65665)
    at java.lang.Thread.run(Thread.java:4388)
2026-12-29 11:19:44.605 Df vKeePassDX[17461:48627] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.8 ms, runtime work 69 us avg, 210 us max | so far 20 s drawing, 4 stalls, 1 over 50 ms, longest 267.1 ms, work max 5505 us
2026-12-29 11:19:45.609 Df vKeePassDX[17461:48627] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 71 us avg, 193 us max | so far 21 s drawing, 4 stalls, 1 over 50 ms, longest 267.1 ms, work max 5505 us
2026-12-29 11:19:46.004 Df vKeePassDX[17461:48627] perf: stall 75 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 75 ms
2026-12-29 11:19:46.064 Df vKeePassDX[17461:48627] ax: first ask from accessibility, 2 elements
2026-12-29 11:19:46.609 Df vKeePassDX[17461:48627] perf: 55 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 75.8 ms, runtime work 71 us avg, 174 us max | so far 22 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
2026-12-29 11:19:47.609 Df vKeePassDX[17461:48627] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.5 ms, runtime work 61 us avg, 121 us max | so far 23 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
2026-12-29 11:19:48.613 Df vKeePassDX[17461:48627] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.5 ms, runtime work 69 us avg, 184 us max | so far 24 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
2026-12-29 11:19:49.614 Df vKeePassDX[17461:48627] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.4 ms, runtime work 71 us avg, 244 us max | so far 25 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
2026-12-29 11:19:50.618 Df vKeePassDX[17461:48627] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.3 ms, runtime work 62 us avg, 298 us max | so far 26 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
2026-12-29 11:19:51.620 Df vKeePassDX[17461:48627] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 60 us avg, 91 us max | so far 27 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
2026-12-29 11:19:52.621 Df vKeePassDX[17461:48627] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 57 us avg, 106 us max | so far 28 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
2026-12-29 11:19:53.621 Df vKeePassDX[17461:48627] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.5 ms, runtime work 58 us avg, 126 us max | so far 29 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
2026-12-29 11:19:54.622 Df vKeePassDX[17461:48627] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.4 ms, runtime work 71 us avg, 279 us max | so far 30 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
2026-12-29 11:19:55.626 Df vKeePassDX[17461:48627] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.2 ms, runtime work 77 us avg, 203 us max | so far 31 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
2026-12-29 11:19:56.626 Df vKeePassDX[17461:48627] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 69 us avg, 459 us max | so far 32 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
2026-12-29 11:19:57.631 Df vKeePassDX[17461:48627] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.1 ms, runtime work 61 us avg, 97 us max | so far 33 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
2026-12-29 11:19:58.632 Df vKeePassDX[17461:48627] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.7 ms, runtime work 71 us avg, 507 us max | so far 34 s drawing, 5 stalls, 2 over 50 ms, longest 267.1 ms, work max 5505 us
## where the time went
+0s start
+8s signed
+16s booted, home screen up
+19s installed
+21s launched
+42s watched 15s
+42s input tool ready
+55s steps done
+88s recording turned into GIF and contact sheet
+93s logs read, done
