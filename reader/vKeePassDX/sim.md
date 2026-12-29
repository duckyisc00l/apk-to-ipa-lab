SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.vkeepassdx (vKeePassDX)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.vkeepassdx: 26480
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: KeePassDX | About | Settings | KeePass | DX | CREATE NEW VAULT | OPEN EXISTING VAULT
after the steps: still running
fps: median 39, p10 29, best 45 over 9 seconds of motion (509 frames decoded)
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
sim-applog.log:85: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:99: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:155: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:156: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 2.8 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image AppCompatImageButton#ffffffff -> ic_arrow_back_white_24dp.png
perf: image AppCompatImageButton#ffffffff -> ic_info_white_24dp.png
perf: image AppCompatImageView#ffffffff -> ic_safety_check_off_white_24dp.png
perf: first text measure on the main thread 1 ms
perf: image image -> ic_settings_white_24dp.png
perf: image image -> ic_help_white_24dp.png
perf: image image -> ic_database_plus_white_24dp.png
perf: image image -> ic_folder_white_24dp.png
perf: warmed the main font in 66 ms (background, from main())
perf: first frame 5032 ms after launch, 1412 ms after main()
perf: startup (ms after main): app delegate 117, didFinishLaunching 347, native libraries 353, droid start 645, Application made 646, providers 656, Application.onCreate 666, window 679, FileDatabaseSelectActivity resumed 1225, FileDatabaseSelectActivity.onCreate 1225, first frame 1412
perf: stall 385 ms = app code (taps, posts) 208 ms (inflating 117 ms, 6 layouts), frame pass 0 ms (measure+layout 3 ms), drawing 152 ms (24 views), other 25 ms
perf:   by view class (own ms x calls): CollapsingToolbarLayout 35 ms (measure 0.0 x2, layout 0.1 x1, create 34.6 x1, attach 0.8 x1); ToolbarSpecial 27 ms (create 27.7 x1, attach 0.2 x1); MaterialButton 15 ms (measure 1.4 x4, layout 0.2 x2, create 13.1 x2, attach 0.3 x2); MaterialTextView 12 ms (measure 0.1 x4, layout 0.0 x2, create 11.2 x4, attach 0.6 x4); ConstraintLayout 8 ms (measure 0.5 x4, layout 0.0 x2, create 7.6 x2, attach 0.0 x2); RecyclerView 6 ms (measure 0.0 x2, layout 0.0 x1, create 5.5 x1, attach 0.7 x1); AppBarLayout 3 ms (measure 0.0 x2, layout 0.0 x1, create 1.9 x1, attach 1.6 x1); MaterialToolbar 2 ms (measure 0.0 x2, layout 0.0 x1, create 2.1 x1, attach 0.1 x1)
perf: flat views 15, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 84 ms = app code (taps, posts) 5 ms (inflating 0 ms, 0 layouts), frame pass 1 ms (measure+layout 1 ms), drawing 0 ms (3 views), other 76 ms
perf: stall 75 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 75 ms
perf: 22 frames, main thread stalls 6 over 16.7 ms, 3 over 50 ms, longest 385.7 ms, runtime work 222 us avg, 1523 us max | so far 1 s drawing, 6 stalls, 3 over 50 ms, longest 385.7 ms, work max 1523 us
perf: warmed 119 view classes in 130 ms (background)
perf: 56 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 25.0 ms, runtime work 92 us avg, 328 us max | so far 2 s drawing, 8 stalls, 3 over 50 ms, longest 385.7 ms, work max 1523 us
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 45.8 ms, runtime work 118 us avg, 1657 us max | so far 3 s drawing, 9 stalls, 3 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.5 ms, runtime work 86 us avg, 223 us max | so far 4 s drawing, 9 stalls, 3 over 50 ms, longest 385.7 ms, work max 1657 us
perf: warmed fallback fonts in 780 ms (background), each ms: 152 78 13 20 8 61 0 10 16 6 2 22 0 0 0 0 1 0
perf: text input warmed in 68 ms
perf: stall 75 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 74 ms
perf: 55 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 75.5 ms, runtime work 64 us avg, 110 us max | so far 5 s drawing, 10 stalls, 4 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 78 us avg, 243 us max | so far 6 s drawing, 10 stalls, 4 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.4 ms, runtime work 91 us avg, 410 us max | so far 7 s drawing, 10 stalls, 4 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 75 us avg, 164 us max | so far 8 s drawing, 10 stalls, 4 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.3 ms, runtime work 61 us avg, 122 us max | so far 9 s drawing, 10 stalls, 4 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.9 ms, runtime work 70 us avg, 163 us max | so far 10 s drawing, 10 stalls, 4 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.5 ms, runtime work 67 us avg, 111 us max | so far 11 s drawing, 10 stalls, 4 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 85 us avg, 360 us max | so far 12 s drawing, 10 stalls, 4 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.5 ms, runtime work 79 us avg, 233 us max | so far 13 s drawing, 10 stalls, 4 over 50 ms, longest 385.7 ms, work max 1657 us
perf: startup at 15 s (ms after main): app delegate 117, didFinishLaunching 347, native libraries 353, droid start 645, Application made 646, providers 656, Application.onCreate 666, window 679, FileDatabaseSelectActivity resumed 1225, FileDatabaseSelectActivity.onCreate 1225, text input warmed 5761
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 74 us avg, 178 us max | so far 14 s drawing, 10 stalls, 4 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 72 us avg, 269 us max | so far 15 s drawing, 10 stalls, 4 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.9 ms, runtime work 75 us avg, 170 us max | so far 16 s drawing, 10 stalls, 4 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 86 us avg, 879 us max | so far 17 s drawing, 10 stalls, 4 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.1 ms, runtime work 87 us avg, 186 us max | so far 18 s drawing, 10 stalls, 4 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.8 ms, runtime work 86 us avg, 275 us max | so far 19 s drawing, 10 stalls, 4 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 70 us avg, 154 us max | so far 20 s drawing, 10 stalls, 4 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.5 ms, runtime work 67 us avg, 146 us max | so far 21 s drawing, 10 stalls, 4 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 81 us avg, 222 us max | so far 22 s drawing, 10 stalls, 4 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 67 us avg, 258 us max | so far 23 s drawing, 10 stalls, 4 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.5 ms, runtime work 79 us avg, 227 us max | so far 24 s drawing, 10 stalls, 4 over 50 ms, longest 385.7 ms, work max 1657 us
perf: slow draw 166 ms in com.getkeepsafe.taptargetview.TapTargetView#ffffffff 750x1294
perf: stall 169 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 166 ms (1 views), other 2 ms
perf: 49 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 169.0 ms, runtime work 77 us avg, 148 us max | so far 25 s drawing, 12 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 66 us avg, 168 us max | so far 26 s drawing, 12 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 73 us avg, 164 us max | so far 27 s drawing, 12 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.5 ms, runtime work 77 us avg, 238 us max | so far 28 s drawing, 12 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.5 ms, runtime work 69 us avg, 124 us max | so far 29 s drawing, 12 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.6 ms, runtime work 79 us avg, 185 us max | so far 30 s drawing, 12 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.9 ms, runtime work 88 us avg, 283 us max | so far 31 s drawing, 12 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 75 us avg, 333 us max | so far 32 s drawing, 12 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.0 ms, runtime work 79 us avg, 170 us max | so far 33 s drawing, 12 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.7 ms, runtime work 72 us avg, 300 us max | so far 34 s drawing, 12 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.7 ms, runtime work 84 us avg, 1289 us max | so far 35 s drawing, 12 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.1 ms, runtime work 84 us avg, 289 us max | so far 36 s drawing, 12 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.5 ms, runtime work 73 us avg, 146 us max | so far 37 s drawing, 12 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 77 us avg, 167 us max | so far 38 s drawing, 12 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.0 ms, runtime work 93 us avg, 277 us max | so far 39 s drawing, 12 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 27.1 ms, runtime work 80 us avg, 177 us max | so far 40 s drawing, 13 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.5 ms, runtime work 66 us avg, 169 us max | so far 41 s drawing, 13 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 77 us avg, 311 us max | so far 42 s drawing, 13 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.9 ms, runtime work 68 us avg, 135 us max | so far 43 s drawing, 13 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.1 ms, runtime work 80 us avg, 170 us max | so far 44 s drawing, 13 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 71 us avg, 183 us max | so far 45 s drawing, 13 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 44.2 ms, runtime work 62 us avg, 162 us max | so far 46 s drawing, 14 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 74 us avg, 179 us max | so far 47 s drawing, 14 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.9 ms, runtime work 103 us avg, 710 us max | so far 48 s drawing, 14 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.5 ms, runtime work 64 us avg, 155 us max | so far 49 s drawing, 14 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 84 us avg, 461 us max | so far 50 s drawing, 14 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.7 ms, runtime work 74 us avg, 173 us max | so far 51 s drawing, 14 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.0 ms, runtime work 98 us avg, 399 us max | so far 52 s drawing, 14 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 77 us avg, 381 us max | so far 53 s drawing, 14 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 74 us avg, 207 us max | so far 54 s drawing, 14 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.9 ms, runtime work 73 us avg, 247 us max | so far 55 s drawing, 14 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 66 us avg, 136 us max | so far 56 s drawing, 14 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
## last lines of the app's output
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java:4388)
2026-12-29 10:53:33.684 vKeePassDX[26480:75528] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.park(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.tryPark(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
2026-12-29 10:53:33.684 vKeePassDX[26480:75528] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:65665)
    at java.lang.Thread.run(Thread.java:4388)
2026-12-29 10:53:33.684 vKeePassDX[26480:75528] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:85)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:4388)
2026-12-29 10:53:33.684 vKeePassDX[26480:75528] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java:4388)
2026-12-29 10:53:33.948 vKeePassDX[26480:75436] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 84 us avg, 461 us max | so far 50 s drawing, 14 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
2026-12-29 10:53:34.949 vKeePassDX[26480:75436] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.7 ms, runtime work 74 us avg, 173 us max | so far 51 s drawing, 14 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
2026-12-29 10:53:35.954 vKeePassDX[26480:75436] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.0 ms, runtime work 98 us avg, 399 us max | so far 52 s drawing, 14 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
2026-12-29 10:53:36.954 vKeePassDX[26480:75436] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 77 us avg, 381 us max | so far 53 s drawing, 14 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
2026-12-29 10:53:37.957 vKeePassDX[26480:75436] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 74 us avg, 207 us max | so far 54 s drawing, 14 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
2026-12-29 10:53:38.960 vKeePassDX[26480:75436] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.9 ms, runtime work 73 us avg, 247 us max | so far 55 s drawing, 14 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
2026-12-29 10:53:39.961 vKeePassDX[26480:75436] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 66 us avg, 136 us max | so far 56 s drawing, 14 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
2026-12-29 10:53:40.964 vKeePassDX[26480:75436] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 66 us avg, 210 us max | so far 57 s drawing, 14 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:65665)
    at java.lang.Thread.run(Thread.java:4388)
2026-12-29 10:53:33.584 Df vKeePassDX[26480:12708] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:85)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:4388)
2026-12-29 10:53:33.584 Df vKeePassDX[26480:12708] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java:4388)
2026-12-29 10:53:33.848 Df vKeePassDX[26480:126ac] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 84 us avg, 461 us max | so far 50 s drawing, 14 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
2026-12-29 10:53:34.849 Df vKeePassDX[26480:126ac] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.7 ms, runtime work 74 us avg, 173 us max | so far 51 s drawing, 14 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
2026-12-29 10:53:35.854 Df vKeePassDX[26480:126ac] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.0 ms, runtime work 98 us avg, 399 us max | so far 52 s drawing, 14 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
2026-12-29 10:53:36.854 Df vKeePassDX[26480:126ac] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 77 us avg, 381 us max | so far 53 s drawing, 14 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
2026-12-29 10:53:37.857 Df vKeePassDX[26480:126ac] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 74 us avg, 207 us max | so far 54 s drawing, 14 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
2026-12-29 10:53:38.859 Df vKeePassDX[26480:126ac] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.9 ms, runtime work 73 us avg, 247 us max | so far 55 s drawing, 14 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
2026-12-29 10:53:39.861 Df vKeePassDX[26480:126ac] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 66 us avg, 136 us max | so far 56 s drawing, 14 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
2026-12-29 10:53:40.864 Df vKeePassDX[26480:126ac] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 66 us avg, 210 us max | so far 57 s drawing, 14 stalls, 5 over 50 ms, longest 385.7 ms, work max 1657 us
## where the time went
+0s start
+5s signed
+10s booted, home screen up
+12s installed
+15s launched
+54s watched 15s
+54s input tool ready
+74s steps done
+98s recording turned into GIF and contact sheet
+102s logs read, done
