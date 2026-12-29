SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.zkeepassdx (zKeePassDX)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.zkeepassdx: 96100
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: KeePassDX | About | Settings | KeePass | DX | CREATE NEW VAULT | OPEN EXISTING VAULT
after the steps: still running
fps: median 41, p10 8, best 46 over 9 seconds of motion (483 frames decoded)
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
sim-applog.log:152: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:153: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 2.9 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image AppCompatImageButton#ffffffff -> ic_arrow_back_white_24dp.png
perf: image AppCompatImageButton#ffffffff -> ic_info_white_24dp.png
perf: image AppCompatImageView#ffffffff -> ic_safety_check_off_white_24dp.png
perf: first text measure on the main thread 1 ms
perf: image image -> ic_settings_white_24dp.png
perf: image image -> ic_help_white_24dp.png
perf: image image -> ic_database_plus_white_24dp.png
perf: image image -> ic_folder_white_24dp.png
perf: warmed the main font in 111 ms (background, from main())
perf: flat views 15, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 5676 ms after launch, 1622 ms after main()
perf: startup (ms after main): app delegate 121, didFinishLaunching 440, native libraries 452, droid start 786, Application made 795, providers 839, Application.onCreate 899, window 938, FileDatabaseSelectActivity resumed 1474, FileDatabaseSelectActivity.onCreate 1475, first frame 1622
perf: stall 324 ms = app code (taps, posts) 187 ms (inflating 108 ms, 6 layouts), frame pass 0 ms (measure+layout 6 ms), drawing 155 ms (24 views), other 0 ms
perf:   by view class (own ms x calls): MaterialButton 27 ms (measure 2.0 x4, layout 0.5 x2, create 23.7 x2, attach 0.8 x2); ToolbarSpecial 25 ms (create 24.8 x1, attach 0.2 x1); ConstraintLayout 20 ms (measure 1.3 x4, layout 0.1 x2, create 19.2 x2, attach 0.1 x2); CollapsingToolbarLayout 20 ms (measure 0.1 x2, layout 0.1 x1, create 19.9 x1, attach 0.4 x1); RecyclerView 5 ms (measure 0.0 x2, layout 0.0 x1, create 4.9 x1, attach 0.4 x1); AppBarLayout 2 ms (measure 0.0 x2, layout 0.0 x1, create 1.9 x1, attach 0.7 x1); MaterialTextView 2 ms (measure 0.2 x4, layout 0.0 x2, create 1.5 x4, attach 0.6 x4); MaterialToolbar 1 ms (measure 0.0 x2, layout 0.0 x1, create 1.6 x1, attach 0.1 x1)
perf: 28 frames, main thread stalls 4 over 16.7 ms, 1 over 50 ms, longest 324.5 ms, runtime work 173 us avg, 1503 us max | so far 1 s drawing, 4 stalls, 1 over 50 ms, longest 324.5 ms, work max 1503 us
perf: warmed 119 view classes in 10 ms (background)
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 23.5 ms, runtime work 98 us avg, 249 us max | so far 2 s drawing, 5 stalls, 1 over 50 ms, longest 324.5 ms, work max 1503 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 93 us avg, 275 us max | so far 3 s drawing, 5 stalls, 1 over 50 ms, longest 324.5 ms, work max 1503 us
perf: warmed fallback fonts in 717 ms (background), each ms: 134 73 10 12 38 10 0 1 1 11 2 1 3 3 11 0 1 0
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.6 ms, runtime work 87 us avg, 205 us max | so far 4 s drawing, 5 stalls, 1 over 50 ms, longest 324.5 ms, work max 1503 us
perf: text input warmed in 25 ms
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 28.7 ms, runtime work 81 us avg, 171 us max | so far 5 s drawing, 6 stalls, 1 over 50 ms, longest 324.5 ms, work max 1503 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.2 ms, runtime work 87 us avg, 320 us max | so far 6 s drawing, 6 stalls, 1 over 50 ms, longest 324.5 ms, work max 1503 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 98 us avg, 247 us max | so far 7 s drawing, 6 stalls, 1 over 50 ms, longest 324.5 ms, work max 1503 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.8 ms, runtime work 115 us avg, 519 us max | so far 8 s drawing, 6 stalls, 1 over 50 ms, longest 324.5 ms, work max 1503 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 140 us avg, 1741 us max | so far 9 s drawing, 6 stalls, 1 over 50 ms, longest 324.5 ms, work max 1741 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.1 ms, runtime work 99 us avg, 341 us max | so far 10 s drawing, 7 stalls, 1 over 50 ms, longest 324.5 ms, work max 1741 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 96 us avg, 181 us max | so far 11 s drawing, 7 stalls, 1 over 50 ms, longest 324.5 ms, work max 1741 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.6 ms, runtime work 110 us avg, 208 us max | so far 12 s drawing, 7 stalls, 1 over 50 ms, longest 324.5 ms, work max 1741 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.5 ms, runtime work 105 us avg, 226 us max | so far 13 s drawing, 7 stalls, 1 over 50 ms, longest 324.5 ms, work max 1741 us
perf: startup at 15 s (ms after main): app delegate 121, didFinishLaunching 440, native libraries 452, droid start 786, Application made 795, providers 839, Application.onCreate 899, window 938, FileDatabaseSelectActivity resumed 1474, FileDatabaseSelectActivity.onCreate 1475, text input warmed 5977
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.9 ms, runtime work 98 us avg, 166 us max | so far 14 s drawing, 7 stalls, 1 over 50 ms, longest 324.5 ms, work max 1741 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.4 ms, runtime work 112 us avg, 320 us max | so far 15 s drawing, 7 stalls, 1 over 50 ms, longest 324.5 ms, work max 1741 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.1 ms, runtime work 104 us avg, 255 us max | so far 16 s drawing, 7 stalls, 1 over 50 ms, longest 324.5 ms, work max 1741 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.7 ms, runtime work 110 us avg, 261 us max | so far 17 s drawing, 7 stalls, 1 over 50 ms, longest 324.5 ms, work max 1741 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.9 ms, runtime work 103 us avg, 226 us max | so far 18 s drawing, 7 stalls, 1 over 50 ms, longest 324.5 ms, work max 1741 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.3 ms, runtime work 106 us avg, 332 us max | so far 19 s drawing, 7 stalls, 1 over 50 ms, longest 324.5 ms, work max 1741 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.0 ms, runtime work 97 us avg, 273 us max | so far 20 s drawing, 7 stalls, 1 over 50 ms, longest 324.5 ms, work max 1741 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.6 ms, runtime work 109 us avg, 242 us max | so far 21 s drawing, 7 stalls, 1 over 50 ms, longest 324.5 ms, work max 1741 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.0 ms, runtime work 104 us avg, 502 us max | so far 22 s drawing, 7 stalls, 1 over 50 ms, longest 324.5 ms, work max 1741 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.4 ms, runtime work 103 us avg, 201 us max | so far 23 s drawing, 7 stalls, 1 over 50 ms, longest 324.5 ms, work max 1741 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.3 ms, runtime work 102 us avg, 254 us max | so far 24 s drawing, 7 stalls, 1 over 50 ms, longest 324.5 ms, work max 1741 us
perf: stall 86 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 83 ms (1 views), other 2 ms
perf: 55 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 86.1 ms, runtime work 111 us avg, 744 us max | so far 25 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 77 us avg, 168 us max | so far 26 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.3 ms, runtime work 83 us avg, 258 us max | so far 27 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.5 ms, runtime work 80 us avg, 200 us max | so far 28 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.6 ms, runtime work 92 us avg, 194 us max | so far 29 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.7 ms, runtime work 82 us avg, 336 us max | so far 30 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 72 us avg, 172 us max | so far 31 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 81 us avg, 191 us max | so far 32 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.0 ms, runtime work 87 us avg, 234 us max | so far 33 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.1 ms, runtime work 93 us avg, 505 us max | so far 34 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.8 ms, runtime work 81 us avg, 211 us max | so far 35 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 101 us avg, 310 us max | so far 36 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 80 us avg, 172 us max | so far 37 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.4 ms, runtime work 81 us avg, 188 us max | so far 38 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 117 us avg, 1525 us max | so far 39 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.8 ms, runtime work 90 us avg, 285 us max | so far 40 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.0 ms, runtime work 98 us avg, 443 us max | so far 41 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.6 ms, runtime work 100 us avg, 475 us max | so far 42 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.8 ms, runtime work 101 us avg, 173 us max | so far 43 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
## last lines of the app's output
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:10378)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:0)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.park(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.tryPark(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
2026-12-29 13:49:49.840 zKeePassDX[96100:253801] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:277)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:49:50.252 zKeePassDX[96100:253682] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.0 ms, runtime work 97 us avg, 273 us max | so far 20 s drawing, 7 stalls, 1 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:49:51.256 zKeePassDX[96100:253682] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.6 ms, runtime work 109 us avg, 242 us max | so far 21 s drawing, 7 stalls, 1 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:49:52.260 zKeePassDX[96100:253682] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.0 ms, runtime work 104 us avg, 502 us max | so far 22 s drawing, 7 stalls, 1 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:49:53.262 zKeePassDX[96100:253682] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.4 ms, runtime work 103 us avg, 201 us max | so far 23 s drawing, 7 stalls, 1 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:49:54.264 zKeePassDX[96100:253682] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.3 ms, runtime work 102 us avg, 254 us max | so far 24 s drawing, 7 stalls, 1 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:49:54.384 zKeePassDX[96100:253682] perf: stall 86 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 83 ms (1 views), other 2 ms
2026-12-29 13:49:55.268 zKeePassDX[96100:253682] perf: 55 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 86.1 ms, runtime work 111 us avg, 744 us max | so far 25 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:49:56.272 zKeePassDX[96100:253682] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 77 us avg, 168 us max | so far 26 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:49:57.276 zKeePassDX[96100:253682] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.3 ms, runtime work 83 us avg, 258 us max | so far 27 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:49:58.128 zKeePassDX[96100:253682] ax: first ask from accessibility, 2 elements
2026-12-29 13:49:58.281 zKeePassDX[96100:253682] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.5 ms, runtime work 80 us avg, 200 us max | so far 28 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:49:59.285 zKeePassDX[96100:253682] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.6 ms, runtime work 92 us avg, 194 us max | so far 29 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:50:00.290 zKeePassDX[96100:253682] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.7 ms, runtime work 82 us avg, 336 us max | so far 30 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:50:01.293 zKeePassDX[96100:253682] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 72 us avg, 172 us max | so far 31 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:50:02.293 zKeePassDX[96100:253682] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 81 us avg, 191 us max | so far 32 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:50:03.299 zKeePassDX[96100:253682] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.0 ms, runtime work 87 us avg, 234 us max | so far 33 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:50:04.300 zKeePassDX[96100:253682] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.1 ms, runtime work 93 us avg, 505 us max | so far 34 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:50:05.303 zKeePassDX[96100:253682] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.8 ms, runtime work 81 us avg, 211 us max | so far 35 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:50:06.306 zKeePassDX[96100:253682] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 101 us avg, 310 us max | so far 36 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:50:07.306 zKeePassDX[96100:253682] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 80 us avg, 172 us max | so far 37 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:50:08.311 zKeePassDX[96100:253682] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.4 ms, runtime work 81 us avg, 188 us max | so far 38 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:50:09.311 zKeePassDX[96100:253682] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 117 us avg, 1525 us max | so far 39 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:50:10.317 zKeePassDX[96100:253682] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.8 ms, runtime work 90 us avg, 285 us max | so far 40 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:50:11.320 zKeePassDX[96100:253682] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.0 ms, runtime work 98 us avg, 443 us max | so far 41 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:50:12.323 zKeePassDX[96100:253682] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.6 ms, runtime work 100 us avg, 475 us max | so far 42 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:50:13.326 zKeePassDX[96100:253682] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.8 ms, runtime work 101 us avg, 173 us max | so far 43 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
## app's system log (last lines, full in sim-applog.log)
2026-12-29 13:49:51.256 Df zKeePassDX[96100:3def2] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.6 ms, runtime work 109 us avg, 242 us max | so far 21 s drawing, 7 stalls, 1 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:49:52.260 Df zKeePassDX[96100:3def2] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.0 ms, runtime work 104 us avg, 502 us max | so far 22 s drawing, 7 stalls, 1 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:49:53.262 Df zKeePassDX[96100:3def2] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.4 ms, runtime work 103 us avg, 201 us max | so far 23 s drawing, 7 stalls, 1 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:49:54.264 Df zKeePassDX[96100:3def2] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.3 ms, runtime work 102 us avg, 254 us max | so far 24 s drawing, 7 stalls, 1 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:49:54.384 Df zKeePassDX[96100:3def2] perf: stall 86 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 83 ms (1 views), other 2 ms
2026-12-29 13:49:55.268 Df zKeePassDX[96100:3def2] perf: 55 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 86.1 ms, runtime work 111 us avg, 744 us max | so far 25 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:49:56.272 Df zKeePassDX[96100:3def2] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 77 us avg, 168 us max | so far 26 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:49:57.276 Df zKeePassDX[96100:3def2] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.3 ms, runtime work 83 us avg, 258 us max | so far 27 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:49:58.128 Df zKeePassDX[96100:3def2] ax: first ask from accessibility, 2 elements
2026-12-29 13:49:58.281 Df zKeePassDX[96100:3def2] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.5 ms, runtime work 80 us avg, 200 us max | so far 28 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:49:59.285 Df zKeePassDX[96100:3def2] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.6 ms, runtime work 92 us avg, 194 us max | so far 29 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:50:00.290 Df zKeePassDX[96100:3def2] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.7 ms, runtime work 82 us avg, 336 us max | so far 30 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:50:01.292 Df zKeePassDX[96100:3def2] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 72 us avg, 172 us max | so far 31 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:50:02.293 Df zKeePassDX[96100:3def2] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 81 us avg, 191 us max | so far 32 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:50:03.299 Df zKeePassDX[96100:3def2] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.0 ms, runtime work 87 us avg, 234 us max | so far 33 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:50:04.300 Df zKeePassDX[96100:3def2] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.1 ms, runtime work 93 us avg, 505 us max | so far 34 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:50:05.303 Df zKeePassDX[96100:3def2] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.8 ms, runtime work 81 us avg, 211 us max | so far 35 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:50:06.306 Df zKeePassDX[96100:3def2] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 101 us avg, 310 us max | so far 36 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:50:07.306 Df zKeePassDX[96100:3def2] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 80 us avg, 172 us max | so far 37 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:50:08.311 Df zKeePassDX[96100:3def2] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.4 ms, runtime work 81 us avg, 188 us max | so far 38 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:50:09.311 Df zKeePassDX[96100:3def2] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 117 us avg, 1525 us max | so far 39 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:50:10.317 Df zKeePassDX[96100:3def2] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.8 ms, runtime work 90 us avg, 285 us max | so far 40 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:50:11.320 Df zKeePassDX[96100:3def2] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.0 ms, runtime work 98 us avg, 443 us max | so far 41 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:50:12.323 Df zKeePassDX[96100:3def2] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.6 ms, runtime work 100 us avg, 475 us max | so far 42 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
2026-12-29 13:50:13.326 Df zKeePassDX[96100:3def2] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.8 ms, runtime work 101 us avg, 173 us max | so far 43 s drawing, 9 stalls, 2 over 50 ms, longest 324.5 ms, work max 1741 us
## where the time went
+0s start
+7s signed
+14s booted, home screen up
+17s installed
+20s launched
+50s watched 15s
+50s input tool ready
+62s steps done
+95s recording turned into GIF and contact sheet
+98s logs read, done
