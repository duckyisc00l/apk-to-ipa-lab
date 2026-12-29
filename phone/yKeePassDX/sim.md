SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.ykeepassdx (yKeePassDX)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.ykeepassdx: 49788
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot main
ui main: KeePassDX | About | Settings | KeePass | DX | CREATE NEW VAULT | OPEN EXISTING VAULT
after the steps: still running
fps: median 39, p10 15, best 42 over 7 seconds of motion (374 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:23: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:24: D/com.kunzisoft.keepass.utils.DexUtil: Failed to check for DeX mode; likely not Samsung device: java.lang.NoSuchFieldException: SEM_DESKTOP_MODE_ENABLED   [x2 similar]
sim-console.log:26: D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.   [x2 similar]
sim-console.log:27: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:47: objc[49788]: Class UIAccessibilityLoaderWebShared is implemented in both /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.vzlRps/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x118420310) and /private/var/run/com.apple.security.crypte
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x8 similar]
sim-applog.log:4: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:7: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x3 similar]
sim-applog.log:8: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:11: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x5 similar]
sim-applog.log:12: [com.apple.runningboard:process] <compose failure [shared UUID]>
sim-applog.log:22: [com.apple.FrontBoard:SceneExtension] <compose failure [shared UUID]>   [x41 similar]
sim-applog.log:26: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:28: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:35: [com.apple.FrontBoard:Common] <compose failure [shared UUID]>   [x8 similar]
sim-applog.log:45: [com.apple.runningboard:general] <compose failure [shared UUID]>
sim-applog.log:72: [com.apple.dt.xctest:Default] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:77: [com.apple.app_launch_measurement:ApplicationLaunch] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:78: [com.apple.UIKit:UIScreen] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:80: [com.apple.Accessibility:AXSupportCommon] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:87: [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>   [x45 similar]
sim-applog.log:90: [com.apple.UIKit:HomeAffordanceObservation] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:91: [com.apple.BacklightServices:scenes] <compose failure [shared UUID]>   [x2 similar]
... and 24 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start -0 s, process start to main() 4.1 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image AppCompatImageButton#ffffffff -> ic_arrow_back_white_24dp.png
perf: image AppCompatImageButton#ffffffff -> ic_info_white_24dp.png
perf: image AppCompatImageView#ffffffff -> ic_safety_check_off_white_24dp.png
perf: first text measure on the main thread 1 ms
perf: image image -> ic_settings_white_24dp.png
perf: image image -> ic_help_white_24dp.png
perf: image image -> ic_database_plus_white_24dp.png
perf: image image -> ic_folder_white_24dp.png
perf: warmed the main font in 42 ms (background, from main())
perf: first frame 4902 ms after launch, 985 ms after main()
perf: startup (ms after main): app delegate 42, didFinishLaunching 298, native libraries 315, droid start 510, Application made 511, providers 524, Application.onCreate 537, window 548, FileDatabaseSelectActivity resumed 826, FileDatabaseSelectActivity.onCreate 826, first frame 985
perf: stall 345 ms = app code (taps, posts) 199 ms (inflating 107 ms, 6 layouts), frame pass 0 ms (measure+layout 5 ms), drawing 105 ms (24 views), other 40 ms
perf:   by view class (own ms x calls): CollapsingToolbarLayout 25 ms (measure 0.1 x2, layout 0.1 x1, create 25.3 x1, attach 0.2 x1); MaterialButton 23 ms (measure 2.1 x4, layout 0.3 x2, create 20.6 x2, attach 0.6 x2); ToolbarSpecial 21 ms (create 20.9 x1, attach 0.1 x1); ConstraintLayout 17 ms (measure 0.7 x4, layout 0.0 x2, create 16.8 x2, attach 0.2 x2); RecyclerView 5 ms (measure 0.0 x2, layout 0.0 x1, create 4.7 x1, attach 0.7 x1); MaterialTextView 4 ms (measure 0.1 x4, layout 0.0 x2, create 3.8 x4, attach 0.4 x4); AppBarLayout 3 ms (measure 0.0 x2, layout 0.0 x1, create 2.6 x1, attach 0.4 x1); CoordinatorLayout 1 ms (measure 0.0 x2, layout 0.2 x1, create 1.0 x1, attach 0.2 x1)
perf: flat views 15, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 65 ms = app code (taps, posts) 12 ms (inflating 0 ms, 0 layouts), frame pass 1 ms (measure+layout 0 ms), drawing 0 ms (3 views), other 51 ms
perf: 24 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 345.3 ms, runtime work 147 us avg, 1395 us max | so far 1 s drawing, 2 stalls, 2 over 50 ms, longest 345.3 ms, work max 1395 us
perf: warmed 119 view classes in 5 ms (background)
perf: 57 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 29.9 ms, runtime work 74 us avg, 203 us max | so far 2 s drawing, 4 stalls, 2 over 50 ms, longest 345.3 ms, work max 1395 us
perf: 57 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 18.8 ms, runtime work 75 us avg, 249 us max | so far 3 s drawing, 6 stalls, 2 over 50 ms, longest 345.3 ms, work max 1395 us
perf: warmed fallback fonts in 651 ms (background), each ms: 81 61 14 39 4 10 0 1 1 7 2 0 1 1 0 0 1 0
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.1 ms, runtime work 62 us avg, 140 us max | so far 4 s drawing, 6 stalls, 2 over 50 ms, longest 345.3 ms, work max 1395 us
perf: text input warmed in 80 ms
perf: stall 85 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 85 ms
perf: 54 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 85.1 ms, runtime work 74 us avg, 148 us max | so far 5 s drawing, 7 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.4 ms, runtime work 63 us avg, 137 us max | so far 6 s drawing, 7 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.6 ms, runtime work 68 us avg, 223 us max | so far 7 s drawing, 8 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.2 ms, runtime work 65 us avg, 148 us max | so far 8 s drawing, 8 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.5 ms, runtime work 66 us avg, 179 us max | so far 9 s drawing, 8 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.2 ms, runtime work 70 us avg, 149 us max | so far 10 s drawing, 8 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.8 ms, runtime work 68 us avg, 127 us max | so far 11 s drawing, 8 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 75 us avg, 181 us max | so far 12 s drawing, 8 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.0 ms, runtime work 84 us avg, 343 us max | so far 13 s drawing, 8 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.3 ms, runtime work 87 us avg, 214 us max | so far 14 s drawing, 8 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
perf: startup at 15 s (ms after main): app delegate 42, didFinishLaunching 298, native libraries 315, droid start 510, Application made 511, providers 524, Application.onCreate 537, window 548, FileDatabaseSelectActivity resumed 826, FileDatabaseSelectActivity.onCreate 826, text input warmed 5639
perf: 57 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 19.4 ms, runtime work 106 us avg, 634 us max | so far 15 s drawing, 11 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.4 ms, runtime work 65 us avg, 155 us max | so far 16 s drawing, 11 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.6 ms, runtime work 68 us avg, 201 us max | so far 17 s drawing, 11 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.3 ms, runtime work 62 us avg, 136 us max | so far 18 s drawing, 11 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.4 ms, runtime work 65 us avg, 153 us max | so far 19 s drawing, 12 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 72 us avg, 176 us max | so far 20 s drawing, 12 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 70 us avg, 170 us max | so far 21 s drawing, 12 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.0 ms, runtime work 61 us avg, 208 us max | so far 22 s drawing, 12 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.4 ms, runtime work 77 us avg, 215 us max | so far 23 s drawing, 12 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 17.0 ms, runtime work 82 us avg, 617 us max | so far 24 s drawing, 14 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.7 ms, runtime work 80 us avg, 261 us max | so far 25 s drawing, 14 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.0 ms, runtime work 83 us avg, 208 us max | so far 26 s drawing, 14 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
perf: stall 68 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 58 ms (1 views), other 9 ms
perf: 56 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 68.5 ms, runtime work 72 us avg, 227 us max | so far 27 s drawing, 15 stalls, 4 over 50 ms, longest 345.3 ms, work max 1395 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.2 ms, runtime work 67 us avg, 194 us max | so far 28 s drawing, 15 stalls, 4 over 50 ms, longest 345.3 ms, work max 1395 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.8 ms, runtime work 58 us avg, 152 us max | so far 29 s drawing, 15 stalls, 4 over 50 ms, longest 345.3 ms, work max 1395 us
## last lines of the app's output
2026-12-29 12:15:05.677 yKeePassDX[49788:140155] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:213)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:15:05.678 yKeePassDX[49788:140155] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:0)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.park(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.tryPark(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
2026-12-29 12:15:05.679 yKeePassDX[49788:140155] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:15:05.680 yKeePassDX[49788:140155] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:213)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:15:05.847 yKeePassDX[49788:138915] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 72 us avg, 176 us max | so far 20 s drawing, 12 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
2026-12-29 12:15:06.849 yKeePassDX[49788:138915] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 70 us avg, 170 us max | so far 21 s drawing, 12 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
2026-12-29 12:15:07.849 yKeePassDX[49788:138915] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.0 ms, runtime work 61 us avg, 208 us max | so far 22 s drawing, 12 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
2026-12-29 12:15:08.852 yKeePassDX[49788:138915] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.4 ms, runtime work 77 us avg, 215 us max | so far 23 s drawing, 12 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
2026-12-29 12:15:09.854 yKeePassDX[49788:138915] perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 17.0 ms, runtime work 82 us avg, 617 us max | so far 24 s drawing, 14 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
2026-12-29 12:15:10.858 yKeePassDX[49788:138915] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.7 ms, runtime work 80 us avg, 261 us max | so far 25 s drawing, 14 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
2026-12-29 12:15:11.859 yKeePassDX[49788:138915] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.0 ms, runtime work 83 us avg, 208 us max | so far 26 s drawing, 14 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
2026-12-29 12:15:12.006 yKeePassDX[49788:138915] perf: stall 68 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 58 ms (1 views), other 9 ms
2026-12-29 12:15:12.864 yKeePassDX[49788:138915] perf: 56 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 68.5 ms, runtime work 72 us avg, 227 us max | so far 27 s drawing, 15 stalls, 4 over 50 ms, longest 345.3 ms, work max 1395 us
2026-12-29 12:15:13.865 yKeePassDX[49788:138915] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.2 ms, runtime work 67 us avg, 194 us max | so far 28 s drawing, 15 stalls, 4 over 50 ms, longest 345.3 ms, work max 1395 us
2026-12-29 12:15:14.869 yKeePassDX[49788:138915] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.8 ms, runtime work 58 us avg, 152 us max | so far 29 s drawing, 15 stalls, 4 over 50 ms, longest 345.3 ms, work max 1395 us
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:15:05.362 Df yKeePassDX[49788:2237b] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:213)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:15:05.531 Df yKeePassDX[49788:21ea3] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 72 us avg, 176 us max | so far 20 s drawing, 12 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
2026-12-29 12:15:06.532 Df yKeePassDX[49788:21ea3] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 70 us avg, 170 us max | so far 21 s drawing, 12 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
2026-12-29 12:15:07.532 Df yKeePassDX[49788:21ea3] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.0 ms, runtime work 61 us avg, 208 us max | so far 22 s drawing, 12 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
2026-12-29 12:15:08.536 Df yKeePassDX[49788:21ea3] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.4 ms, runtime work 77 us avg, 215 us max | so far 23 s drawing, 12 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
2026-12-29 12:15:09.537 Df yKeePassDX[49788:21ea3] perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 17.0 ms, runtime work 82 us avg, 617 us max | so far 24 s drawing, 14 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
2026-12-29 12:15:10.541 Df yKeePassDX[49788:21ea3] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.7 ms, runtime work 80 us avg, 261 us max | so far 25 s drawing, 14 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
2026-12-29 12:15:11.542 Df yKeePassDX[49788:21ea3] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.0 ms, runtime work 83 us avg, 208 us max | so far 26 s drawing, 14 stalls, 3 over 50 ms, longest 345.3 ms, work max 1395 us
2026-12-29 12:15:11.690 Df yKeePassDX[49788:21ea3] perf: stall 68 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 58 ms (1 views), other 9 ms
2026-12-29 12:15:12.547 Df yKeePassDX[49788:21ea3] perf: 56 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 68.5 ms, runtime work 72 us avg, 227 us max | so far 27 s drawing, 15 stalls, 4 over 50 ms, longest 345.3 ms, work max 1395 us
2026-12-29 12:15:13.548 Df yKeePassDX[49788:21ea3] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.2 ms, runtime work 67 us avg, 194 us max | so far 28 s drawing, 15 stalls, 4 over 50 ms, longest 345.3 ms, work max 1395 us
2026-12-29 12:15:14.552 Df yKeePassDX[49788:21ea3] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.8 ms, runtime work 58 us avg, 152 us max | so far 29 s drawing, 15 stalls, 4 over 50 ms, longest 345.3 ms, work max 1395 us
## where the time went
+0s start
+4s signed
+8s booted, home screen up
+11s installed
+12s launched
+31s watched 15s
+31s input tool ready
+43s steps done
+93s recording turned into GIF and contact sheet
+99s logs read, done
