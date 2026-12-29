SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.ykeepassdx (yKeePassDX)
simulator: iPad Pro 11-inch 1EEB425B-5A57-400D-A945-61577C0AC32F
Mach-O 64-bit executable arm64
com.duckyisc00l.ykeepassdx: 37078
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 556x806 points (steps may give X and Y in points or as 50%)
shot main
ui main: KeePassDX | About | Settings | KeePass | DX | CREATE NEW VAULT | OPEN EXISTING VAULT
after the steps: still running
fps: median 30, p10 3, best 32 over 6 seconds of motion (292 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:21: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:22: D/com.kunzisoft.keepass.utils.DexUtil: Failed to check for DeX mode; likely not Samsung device: java.lang.NoSuchFieldException: SEM_DESKTOP_MODE_ENABLED   [x2 similar]
sim-console.log:24: D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.   [x2 similar]
sim-console.log:25: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:46: objc[37078]: Class UIAccessibilityLoaderWebShared is implemented in both /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.vzlRps/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x11d960310) and /private/var/run/com.apple.security.crypte
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x11 similar]
sim-applog.log:4: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:7: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x3 similar]
sim-applog.log:8: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:12: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x5 similar]
sim-applog.log:13: [com.apple.runningboard:process] <compose failure [shared UUID]>
sim-applog.log:20: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x11 similar]
sim-applog.log:21: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:25: [com.apple.FrontBoard:SceneExtension] <compose failure [shared UUID]>   [x42 similar]
sim-applog.log:28: [com.apple.FrontBoard:Common] <compose failure [shared UUID]>   [x8 similar]
sim-applog.log:34: [com.apple.runningboard:general] <compose failure [shared UUID]>
sim-applog.log:70: [com.apple.dt.xctest:Default] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:75: [com.apple.app_launch_measurement:ApplicationLaunch] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:76: [com.apple.UIKit:UIScreen] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:78: [com.apple.Accessibility:AXSupportCommon] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:85: [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>   [x46 similar]
sim-applog.log:88: [com.apple.UIKit:HomeAffordanceObservation] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:89: [com.apple.BacklightServices:scenes] <compose failure [shared UUID]>   [x2 similar]
... and 47 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start -0 s, process start to main() 5.4 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image AppCompatImageButton#ffffffff -> ic_arrow_back_white_24dp.png
perf: image AppCompatImageButton#ffffffff -> ic_info_white_24dp.png
perf: image AppCompatImageView#ffffffff -> ic_safety_check_off_white_24dp.png
perf: first text measure on the main thread 1 ms
perf: image image -> ic_settings_white_24dp.png
perf: image image -> ic_help_white_24dp.png
perf: image image -> ic_database_plus_white_24dp.png
perf: image image -> ic_folder_white_24dp.png
perf: warmed the main font in 363 ms (background, from main())
perf: first frame 6771 ms after launch, 1379 ms after main()
perf: startup (ms after main): app delegate 48, didFinishLaunching 432, native libraries 450, droid start 703, Application made 705, providers 722, Application.onCreate 742, window 753, FileDatabaseSelectActivity resumed 1073, FileDatabaseSelectActivity.onCreate 1074, first frame 1379
perf: stall 508 ms = app code (taps, posts) 215 ms (inflating 108 ms, 6 layouts), frame pass 0 ms (measure+layout 6 ms), drawing 135 ms (24 views), other 157 ms
perf:   by view class (own ms x calls): ToolbarSpecial 38 ms (create 37.8 x1, attach 0.2 x1); MaterialButton 32 ms (measure 2.3 x4, layout 0.4 x2, create 28.8 x2, attach 0.4 x2); ConstraintLayout 13 ms (measure 0.6 x4, layout 0.0 x2, create 12.2 x2, attach 0.2 x2); CollapsingToolbarLayout 7 ms (measure 0.2 x2, layout 0.1 x1, create 6.6 x1, attach 0.1 x1); RecyclerView 6 ms (measure 0.0 x2, layout 0.0 x1, create 5.6 x1, attach 0.3 x1); AppBarLayout 5 ms (measure 0.0 x2, layout 0.0 x1, create 4.7 x1, attach 0.4 x1); MaterialTextView 3 ms (measure 0.3 x4, layout 0.0 x2, create 2.8 x4, attach 0.4 x4); CoordinatorLayout 2 ms (measure 0.1 x2, layout 1.0 x1, create 1.6 x1, attach 0.0 x1)
perf: flat views 15, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 203 ms = app code (taps, posts) 7 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (3 views), other 193 ms
perf: 17 frames, main thread stalls 7 over 16.7 ms, 2 over 50 ms, longest 508.8 ms, runtime work 143 us avg, 751 us max | so far 1 s drawing, 7 stalls, 2 over 50 ms, longest 508.8 ms, work max 751 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 30.3 ms, runtime work 67 us avg, 159 us max | so far 2 s drawing, 8 stalls, 2 over 50 ms, longest 508.8 ms, work max 751 us
perf: warmed 119 view classes in 11 ms (background)
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 66 us avg, 147 us max | so far 3 s drawing, 8 stalls, 2 over 50 ms, longest 508.8 ms, work max 751 us
perf: 58 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 22.6 ms, runtime work 286 us avg, 12036 us max | so far 4 s drawing, 11 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: warmed fallback fonts in 1019 ms (background), each ms: 223 79 42 7 31 18 0 4 23 15 3 7 2 0 7 2 2 4
perf: text input warmed in 22 ms
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 35.7 ms, runtime work 86 us avg, 407 us max | so far 5 s drawing, 12 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 30.7 ms, runtime work 72 us avg, 298 us max | so far 6 s drawing, 14 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 39.5 ms, runtime work 68 us avg, 181 us max | so far 7 s drawing, 15 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 90 us avg, 526 us max | so far 8 s drawing, 15 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.4 ms, runtime work 80 us avg, 200 us max | so far 9 s drawing, 15 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.4 ms, runtime work 85 us avg, 374 us max | so far 10 s drawing, 15 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.2 ms, runtime work 74 us avg, 170 us max | so far 11 s drawing, 15 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 80 us avg, 175 us max | so far 12 s drawing, 15 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.6 ms, runtime work 78 us avg, 148 us max | so far 13 s drawing, 15 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.0 ms, runtime work 73 us avg, 167 us max | so far 14 s drawing, 15 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: startup at 15 s (ms after main): app delegate 48, didFinishLaunching 432, native libraries 450, droid start 703, Application made 705, providers 722, Application.onCreate 742, window 753, FileDatabaseSelectActivity resumed 1073, FileDatabaseSelectActivity.onCreate 1074, text input warmed 5792
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.4 ms, runtime work 85 us avg, 168 us max | so far 15 s drawing, 15 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.7 ms, runtime work 86 us avg, 331 us max | so far 16 s drawing, 15 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 83 us avg, 183 us max | so far 17 s drawing, 15 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 72 us avg, 154 us max | so far 18 s drawing, 15 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.8 ms, runtime work 86 us avg, 280 us max | so far 19 s drawing, 15 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.6 ms, runtime work 89 us avg, 247 us max | so far 20 s drawing, 15 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.5 ms, runtime work 86 us avg, 197 us max | so far 21 s drawing, 15 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.2 ms, runtime work 86 us avg, 189 us max | so far 22 s drawing, 15 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 31.3 ms, runtime work 99 us avg, 355 us max | so far 23 s drawing, 16 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 26.8 ms, runtime work 98 us avg, 471 us max | so far 24 s drawing, 17 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.3 ms, runtime work 89 us avg, 202 us max | so far 25 s drawing, 18 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.6 ms, runtime work 82 us avg, 191 us max | so far 26 s drawing, 18 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.1 ms, runtime work 97 us avg, 208 us max | so far 27 s drawing, 18 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 145 us avg, 2469 us max | so far 28 s drawing, 18 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 23.7 ms, runtime work 94 us avg, 477 us max | so far 29 s drawing, 19 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: 56 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 40.5 ms, runtime work 116 us avg, 521 us max | so far 30 s drawing, 22 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 26.4 ms, runtime work 100 us avg, 348 us max | so far 31 s drawing, 24 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.9 ms, runtime work 96 us avg, 197 us max | so far 32 s drawing, 24 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.4 ms, runtime work 93 us avg, 306 us max | so far 33 s drawing, 24 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 43.5 ms, runtime work 88 us avg, 178 us max | so far 34 s drawing, 25 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.2 ms, runtime work 102 us avg, 725 us max | so far 35 s drawing, 25 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.8 ms, runtime work 81 us avg, 156 us max | so far 36 s drawing, 25 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.9 ms, runtime work 89 us avg, 334 us max | so far 37 s drawing, 25 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.5 ms, runtime work 103 us avg, 1116 us max | so far 38 s drawing, 25 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
## last lines of the app's output
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:0)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.park(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.tryPark(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
2026-12-29 12:52:51.180 yKeePassDX[37078:360052] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:0)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.park(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.tryPark(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
2026-12-29 12:52:51.181 yKeePassDX[37078:360052] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:1446316080)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:52:51.344 yKeePassDX[37078:359576] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.6 ms, runtime work 89 us avg, 247 us max | so far 20 s drawing, 15 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:52:52.347 yKeePassDX[37078:359576] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.5 ms, runtime work 86 us avg, 197 us max | so far 21 s drawing, 15 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:52:52.838 yKeePassDX[37078:359576] ax: first ask from accessibility, 2 elements
2026-12-29 12:52:53.348 yKeePassDX[37078:359576] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.2 ms, runtime work 86 us avg, 189 us max | so far 22 s drawing, 15 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:52:54.351 yKeePassDX[37078:359576] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 31.3 ms, runtime work 99 us avg, 355 us max | so far 23 s drawing, 16 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:52:55.353 yKeePassDX[37078:359576] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 26.8 ms, runtime work 98 us avg, 471 us max | so far 24 s drawing, 17 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:52:56.356 yKeePassDX[37078:359576] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.3 ms, runtime work 89 us avg, 202 us max | so far 25 s drawing, 18 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:52:57.357 yKeePassDX[37078:359576] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.6 ms, runtime work 82 us avg, 191 us max | so far 26 s drawing, 18 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:52:58.361 yKeePassDX[37078:359576] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.1 ms, runtime work 97 us avg, 208 us max | so far 27 s drawing, 18 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:52:59.364 yKeePassDX[37078:359576] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 145 us avg, 2469 us max | so far 28 s drawing, 18 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:53:00.370 yKeePassDX[37078:359576] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 23.7 ms, runtime work 94 us avg, 477 us max | so far 29 s drawing, 19 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:53:01.375 yKeePassDX[37078:359576] perf: 56 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 40.5 ms, runtime work 116 us avg, 521 us max | so far 30 s drawing, 22 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:53:02.376 yKeePassDX[37078:359576] perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 26.4 ms, runtime work 100 us avg, 348 us max | so far 31 s drawing, 24 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:53:03.383 yKeePassDX[37078:359576] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.9 ms, runtime work 96 us avg, 197 us max | so far 32 s drawing, 24 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:53:04.388 yKeePassDX[37078:359576] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.4 ms, runtime work 93 us avg, 306 us max | so far 33 s drawing, 24 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:53:05.389 yKeePassDX[37078:359576] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 43.5 ms, runtime work 88 us avg, 178 us max | so far 34 s drawing, 25 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:53:06.391 yKeePassDX[37078:359576] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.2 ms, runtime work 102 us avg, 725 us max | so far 35 s drawing, 25 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:53:07.392 yKeePassDX[37078:359576] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.8 ms, runtime work 81 us avg, 156 us max | so far 36 s drawing, 25 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:53:08.399 yKeePassDX[37078:359576] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.9 ms, runtime work 89 us avg, 334 us max | so far 37 s drawing, 25 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:53:09.401 yKeePassDX[37078:359576] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.5 ms, runtime work 103 us avg, 1116 us max | so far 38 s drawing, 25 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Thread.getStackTrace(Thread.java:1446316080)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:52:51.344 Df yKeePassDX[37078:57c98] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.6 ms, runtime work 89 us avg, 247 us max | so far 20 s drawing, 15 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:52:52.347 Df yKeePassDX[37078:57c98] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.5 ms, runtime work 86 us avg, 197 us max | so far 21 s drawing, 15 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:52:52.838 Df yKeePassDX[37078:57c98] ax: first ask from accessibility, 2 elements
2026-12-29 12:52:53.348 Df yKeePassDX[37078:57c98] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.2 ms, runtime work 86 us avg, 189 us max | so far 22 s drawing, 15 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:52:54.351 Df yKeePassDX[37078:57c98] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 31.3 ms, runtime work 99 us avg, 355 us max | so far 23 s drawing, 16 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:52:54.913 Df yKeePassDX[37078:57c98] [com.apple.Accessibility:AXCommon] Loading PDFKit
2026-12-29 12:52:55.353 Df yKeePassDX[37078:57c98] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 26.8 ms, runtime work 98 us avg, 471 us max | so far 24 s drawing, 17 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:52:56.356 Df yKeePassDX[37078:57c98] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.3 ms, runtime work 89 us avg, 202 us max | so far 25 s drawing, 18 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:52:57.357 Df yKeePassDX[37078:57c98] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.6 ms, runtime work 82 us avg, 191 us max | so far 26 s drawing, 18 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:52:58.361 Df yKeePassDX[37078:57c98] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.1 ms, runtime work 97 us avg, 208 us max | so far 27 s drawing, 18 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:52:59.364 Df yKeePassDX[37078:57c98] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 145 us avg, 2469 us max | so far 28 s drawing, 18 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:53:00.370 Df yKeePassDX[37078:57c98] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 23.7 ms, runtime work 94 us avg, 477 us max | so far 29 s drawing, 19 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:53:01.375 Df yKeePassDX[37078:57c98] perf: 56 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 40.5 ms, runtime work 116 us avg, 521 us max | so far 30 s drawing, 22 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:53:02.376 Df yKeePassDX[37078:57c98] perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 26.4 ms, runtime work 100 us avg, 348 us max | so far 31 s drawing, 24 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:53:03.383 Df yKeePassDX[37078:57c98] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.9 ms, runtime work 96 us avg, 197 us max | so far 32 s drawing, 24 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:53:04.388 Df yKeePassDX[37078:57c98] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.4 ms, runtime work 93 us avg, 306 us max | so far 33 s drawing, 24 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:53:05.389 Df yKeePassDX[37078:57c98] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 43.5 ms, runtime work 88 us avg, 178 us max | so far 34 s drawing, 25 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:53:06.390 Df yKeePassDX[37078:57c98] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.2 ms, runtime work 102 us avg, 725 us max | so far 35 s drawing, 25 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:53:07.392 Df yKeePassDX[37078:57c98] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.8 ms, runtime work 81 us avg, 156 us max | so far 36 s drawing, 25 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:53:08.399 Df yKeePassDX[37078:57c98] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.9 ms, runtime work 89 us avg, 334 us max | so far 37 s drawing, 25 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
2026-12-29 12:53:09.401 Df yKeePassDX[37078:57c98] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.5 ms, runtime work 103 us avg, 1116 us max | so far 38 s drawing, 25 stalls, 2 over 50 ms, longest 508.8 ms, work max 12036 us
## where the time went
+0s start
+7s signed
+12s booted, home screen up
+13s installed
+16s launched
+39s watched 15s
+39s input tool ready
+57s steps done
+105s recording turned into GIF and contact sheet
+114s logs read, done
