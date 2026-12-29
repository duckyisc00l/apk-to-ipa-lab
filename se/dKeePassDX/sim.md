SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dkeepassdx (dKeePassDX)
simulator: iPhone SE lab 43454E9B-C064-466D-ACB2-BBE7772C7C4F
Mach-O 64-bit executable arm64
com.duckyisc00l.dkeepassdx: 38064
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: KeePassDX | About | Settings | KeePass | DX | CREATE NEW VAULT | OPEN EXISTING VAULT
after the steps: still running
fps: median 44, p10 20, best 49 over 8 seconds of motion (439 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:21: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:22: D/com.kunzisoft.keepass.utils.DexUtil: Failed to check for DeX mode; likely not Samsung device: java.lang.NoSuchFieldException: SEM_DESKTOP_MODE_ENABLED   [x2 similar]
sim-console.log:24: D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.   [x2 similar]
sim-console.log:25: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:44: objc[38064]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x119ffc310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:86: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:100: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:149: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:150: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 2 s, process start to main() 1.8 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image AppCompatImageButton#ffffffff -> ic_arrow_back_white_24dp.png
perf: image AppCompatImageButton#ffffffff -> ic_info_white_24dp.png
perf: image AppCompatImageView#ffffffff -> ic_safety_check_off_white_24dp.png
perf: first text measure on the main thread 0 ms
perf: image image -> ic_settings_white_24dp.png
perf: image image -> ic_help_white_24dp.png
perf: image image -> ic_database_plus_white_24dp.png
perf: image image -> ic_folder_white_24dp.png
perf: warmed the main font in 71 ms (background, from main())
perf: first frame 5343 ms after launch, 1099 ms after main()
perf: startup (ms after main): app delegate 125, didFinishLaunching 414, native libraries 420, droid start 630, Application made 630, providers 639, Application.onCreate 649, window 664, FileDatabaseSelectActivity resumed 981, FileDatabaseSelectActivity.onCreate 981, first frame 1099
perf: stall 215 ms = app code (taps, posts) 106 ms (inflating 66 ms, 6 layouts), frame pass 0 ms (measure+layout 3 ms), drawing 125 ms (24 views), other 0 ms
perf:   by view class (own ms x calls): MaterialButton 17 ms (measure 1.0 x4, layout 0.2 x2, create 16.1 x2, attach 0.4 x2); ToolbarSpecial 16 ms (create 15.8 x1, attach 0.1 x1); ConstraintLayout 10 ms (measure 0.9 x4, layout 0.0 x2, create 9.7 x2, attach 0.0 x2); AppBarLayout 10 ms (measure 0.0 x2, layout 0.0 x1, create 1.4 x1, attach 9.1 x1); CollapsingToolbarLayout 3 ms (measure 0.0 x2, layout 0.1 x1, create 3.1 x1, attach 0.5 x1); RecyclerView 3 ms (measure 0.0 x2, layout 0.0 x1, create 3.1 x1, attach 0.3 x1); MaterialTextView 1 ms (measure 0.1 x4, layout 0.0 x2, create 1.0 x4, attach 0.2 x4); CoordinatorLayout 1 ms (measure 0.0 x2, layout 0.3 x1, create 0.8 x1, attach 0.0 x1)
perf: flat views 15, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 118 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 118 ms
perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 52 ms
perf: 27 frames, main thread stalls 6 over 16.7 ms, 3 over 50 ms, longest 215.0 ms, runtime work 108 us avg, 784 us max | so far 1 s drawing, 6 stalls, 3 over 50 ms, longest 215.0 ms, work max 784 us
perf: warmed 119 view classes in 16 ms (background)
perf: stall 85 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 85 ms
perf: 53 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 85.5 ms, runtime work 73 us avg, 158 us max | so far 2 s drawing, 9 stalls, 4 over 50 ms, longest 215.0 ms, work max 784 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.0 ms, runtime work 78 us avg, 198 us max | so far 3 s drawing, 9 stalls, 4 over 50 ms, longest 215.0 ms, work max 784 us
perf: warmed fallback fonts in 691 ms (background), each ms: 113 76 13 32 5 11 0 11 11 17 1 0 3 0 1 0 1 0
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.4 ms, runtime work 79 us avg, 438 us max | so far 4 s drawing, 9 stalls, 4 over 50 ms, longest 215.0 ms, work max 784 us
perf: text input warmed in 30 ms
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 35.8 ms, runtime work 75 us avg, 241 us max | so far 5 s drawing, 10 stalls, 4 over 50 ms, longest 215.0 ms, work max 784 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 80 us avg, 250 us max | so far 6 s drawing, 10 stalls, 4 over 50 ms, longest 215.0 ms, work max 784 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.6 ms, runtime work 84 us avg, 265 us max | so far 7 s drawing, 10 stalls, 4 over 50 ms, longest 215.0 ms, work max 784 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.6 ms, runtime work 72 us avg, 236 us max | so far 8 s drawing, 10 stalls, 4 over 50 ms, longest 215.0 ms, work max 784 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.2 ms, runtime work 67 us avg, 120 us max | so far 9 s drawing, 10 stalls, 4 over 50 ms, longest 215.0 ms, work max 784 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.2 ms, runtime work 75 us avg, 174 us max | so far 10 s drawing, 10 stalls, 4 over 50 ms, longest 215.0 ms, work max 784 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 77 us avg, 341 us max | so far 11 s drawing, 10 stalls, 4 over 50 ms, longest 215.0 ms, work max 784 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.1 ms, runtime work 74 us avg, 307 us max | so far 12 s drawing, 10 stalls, 4 over 50 ms, longest 215.0 ms, work max 784 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.9 ms, runtime work 68 us avg, 156 us max | so far 13 s drawing, 10 stalls, 4 over 50 ms, longest 215.0 ms, work max 784 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 74 us avg, 245 us max | so far 14 s drawing, 10 stalls, 4 over 50 ms, longest 215.0 ms, work max 784 us
perf: startup at 15 s (ms after main): app delegate 125, didFinishLaunching 414, native libraries 420, droid start 630, Application made 630, providers 639, Application.onCreate 649, window 664, FileDatabaseSelectActivity resumed 981, FileDatabaseSelectActivity.onCreate 981, text input warmed 5701
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 78 us avg, 223 us max | so far 15 s drawing, 10 stalls, 4 over 50 ms, longest 215.0 ms, work max 784 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.0 ms, runtime work 75 us avg, 174 us max | so far 16 s drawing, 11 stalls, 4 over 50 ms, longest 215.0 ms, work max 784 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.7 ms, runtime work 76 us avg, 191 us max | so far 17 s drawing, 12 stalls, 4 over 50 ms, longest 215.0 ms, work max 784 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.8 ms, runtime work 77 us avg, 199 us max | so far 18 s drawing, 12 stalls, 4 over 50 ms, longest 215.0 ms, work max 784 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.3 ms, runtime work 90 us avg, 336 us max | so far 19 s drawing, 13 stalls, 4 over 50 ms, longest 215.0 ms, work max 784 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.7 ms, runtime work 113 us avg, 757 us max | so far 20 s drawing, 13 stalls, 4 over 50 ms, longest 215.0 ms, work max 784 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.4 ms, runtime work 90 us avg, 444 us max | so far 21 s drawing, 13 stalls, 4 over 50 ms, longest 215.0 ms, work max 784 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 22.6 ms, runtime work 104 us avg, 360 us max | so far 22 s drawing, 15 stalls, 4 over 50 ms, longest 215.0 ms, work max 784 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.3 ms, runtime work 116 us avg, 850 us max | so far 23 s drawing, 15 stalls, 4 over 50 ms, longest 215.0 ms, work max 850 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.7 ms, runtime work 109 us avg, 912 us max | so far 24 s drawing, 15 stalls, 4 over 50 ms, longest 215.0 ms, work max 912 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.1 ms, runtime work 80 us avg, 181 us max | so far 25 s drawing, 15 stalls, 4 over 50 ms, longest 215.0 ms, work max 912 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.7 ms, runtime work 87 us avg, 364 us max | so far 26 s drawing, 15 stalls, 4 over 50 ms, longest 215.0 ms, work max 912 us
perf: stall 69 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 64 ms (1 views), other 4 ms
perf: 55 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 69.8 ms, runtime work 91 us avg, 448 us max | so far 27 s drawing, 16 stalls, 5 over 50 ms, longest 215.0 ms, work max 912 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.9 ms, runtime work 108 us avg, 843 us max | so far 28 s drawing, 16 stalls, 5 over 50 ms, longest 215.0 ms, work max 912 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 90 us avg, 284 us max | so far 29 s drawing, 16 stalls, 5 over 50 ms, longest 215.0 ms, work max 912 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 85 us avg, 222 us max | so far 30 s drawing, 16 stalls, 5 over 50 ms, longest 215.0 ms, work max 912 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.8 ms, runtime work 92 us avg, 431 us max | so far 31 s drawing, 16 stalls, 5 over 50 ms, longest 215.0 ms, work max 912 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 76 us avg, 205 us max | so far 32 s drawing, 16 stalls, 5 over 50 ms, longest 215.0 ms, work max 912 us
## last lines of the app's output
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:03:34.479 dKeePassDX[38064:360413] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15124)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:03:34.479 dKeePassDX[38064:360413] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.park(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.tryPark(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
2026-12-29 09:03:34.479 dKeePassDX[38064:360413] droid-thread: DefaultDispatcher-worker-1 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.park(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.tryPark(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
2026-12-29 09:03:34.754 dKeePassDX[38064:360139] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.7 ms, runtime work 113 us avg, 757 us max | so far 20 s drawing, 13 stalls, 4 over 50 ms, longest 215.0 ms, work max 784 us
2026-12-29 09:03:35.380 dKeePassDX[38064:360139] ax: first ask from accessibility, 2 elements
2026-12-29 09:03:35.755 dKeePassDX[38064:360139] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.4 ms, runtime work 90 us avg, 444 us max | so far 21 s drawing, 13 stalls, 4 over 50 ms, longest 215.0 ms, work max 784 us
2026-12-29 09:03:36.765 dKeePassDX[38064:360139] perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 22.6 ms, runtime work 104 us avg, 360 us max | so far 22 s drawing, 15 stalls, 4 over 50 ms, longest 215.0 ms, work max 784 us
2026-12-29 09:03:37.770 dKeePassDX[38064:360139] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.3 ms, runtime work 116 us avg, 850 us max | so far 23 s drawing, 15 stalls, 4 over 50 ms, longest 215.0 ms, work max 850 us
2026-12-29 09:03:38.772 dKeePassDX[38064:360139] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.7 ms, runtime work 109 us avg, 912 us max | so far 24 s drawing, 15 stalls, 4 over 50 ms, longest 215.0 ms, work max 912 us
2026-12-29 09:03:39.775 dKeePassDX[38064:360139] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.1 ms, runtime work 80 us avg, 181 us max | so far 25 s drawing, 15 stalls, 4 over 50 ms, longest 215.0 ms, work max 912 us
2026-12-29 09:03:40.776 dKeePassDX[38064:360139] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.7 ms, runtime work 87 us avg, 364 us max | so far 26 s drawing, 15 stalls, 4 over 50 ms, longest 215.0 ms, work max 912 us
2026-12-29 09:03:41.346 dKeePassDX[38064:360139] perf: stall 69 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 64 ms (1 views), other 4 ms
2026-12-29 09:03:41.782 dKeePassDX[38064:360139] perf: 55 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 69.8 ms, runtime work 91 us avg, 448 us max | so far 27 s drawing, 16 stalls, 5 over 50 ms, longest 215.0 ms, work max 912 us
2026-12-29 09:03:42.783 dKeePassDX[38064:360139] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.9 ms, runtime work 108 us avg, 843 us max | so far 28 s drawing, 16 stalls, 5 over 50 ms, longest 215.0 ms, work max 912 us
2026-12-29 09:03:43.789 dKeePassDX[38064:360139] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 90 us avg, 284 us max | so far 29 s drawing, 16 stalls, 5 over 50 ms, longest 215.0 ms, work max 912 us
2026-12-29 09:03:44.792 dKeePassDX[38064:360139] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 85 us avg, 222 us max | so far 30 s drawing, 16 stalls, 5 over 50 ms, longest 215.0 ms, work max 912 us
2026-12-29 09:03:45.794 dKeePassDX[38064:360139] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.8 ms, runtime work 92 us avg, 431 us max | so far 31 s drawing, 16 stalls, 5 over 50 ms, longest 215.0 ms, work max 912 us
2026-12-29 09:03:46.797 dKeePassDX[38064:360139] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 76 us avg, 205 us max | so far 32 s drawing, 16 stalls, 5 over 50 ms, longest 215.0 ms, work max 912 us
## app's system log (last lines, full in sim-applog.log)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
2026-12-29 09:03:34.479 Df dKeePassDX[38064:57fdd] droid-thread: DefaultDispatcher-worker-1 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.park(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.tryPark(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
2026-12-29 09:03:34.754 Df dKeePassDX[38064:57ecb] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.7 ms, runtime work 113 us avg, 757 us max | so far 20 s drawing, 13 stalls, 4 over 50 ms, longest 215.0 ms, work max 784 us
2026-12-29 09:03:35.380 Df dKeePassDX[38064:57ecb] ax: first ask from accessibility, 2 elements
2026-12-29 09:03:35.755 Df dKeePassDX[38064:57ecb] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.4 ms, runtime work 90 us avg, 444 us max | so far 21 s drawing, 13 stalls, 4 over 50 ms, longest 215.0 ms, work max 784 us
2026-12-29 09:03:36.764 Df dKeePassDX[38064:57ecb] perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 22.6 ms, runtime work 104 us avg, 360 us max | so far 22 s drawing, 15 stalls, 4 over 50 ms, longest 215.0 ms, work max 784 us
2026-12-29 09:03:37.770 Df dKeePassDX[38064:57ecb] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.3 ms, runtime work 116 us avg, 850 us max | so far 23 s drawing, 15 stalls, 4 over 50 ms, longest 215.0 ms, work max 850 us
2026-12-29 09:03:38.772 Df dKeePassDX[38064:57ecb] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.7 ms, runtime work 109 us avg, 912 us max | so far 24 s drawing, 15 stalls, 4 over 50 ms, longest 215.0 ms, work max 912 us
2026-12-29 09:03:39.775 Df dKeePassDX[38064:57ecb] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.1 ms, runtime work 80 us avg, 181 us max | so far 25 s drawing, 15 stalls, 4 over 50 ms, longest 215.0 ms, work max 912 us
2026-12-29 09:03:40.776 Df dKeePassDX[38064:57ecb] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.7 ms, runtime work 87 us avg, 364 us max | so far 26 s drawing, 15 stalls, 4 over 50 ms, longest 215.0 ms, work max 912 us
2026-12-29 09:03:41.346 Df dKeePassDX[38064:57ecb] perf: stall 69 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 64 ms (1 views), other 4 ms
2026-12-29 09:03:41.782 Df dKeePassDX[38064:57ecb] perf: 55 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 69.8 ms, runtime work 91 us avg, 448 us max | so far 27 s drawing, 16 stalls, 5 over 50 ms, longest 215.0 ms, work max 912 us
2026-12-29 09:03:42.783 Df dKeePassDX[38064:57ecb] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.9 ms, runtime work 108 us avg, 843 us max | so far 28 s drawing, 16 stalls, 5 over 50 ms, longest 215.0 ms, work max 912 us
2026-12-29 09:03:43.789 Df dKeePassDX[38064:57ecb] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 90 us avg, 284 us max | so far 29 s drawing, 16 stalls, 5 over 50 ms, longest 215.0 ms, work max 912 us
2026-12-29 09:03:44.792 Df dKeePassDX[38064:57ecb] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 85 us avg, 222 us max | so far 30 s drawing, 16 stalls, 5 over 50 ms, longest 215.0 ms, work max 912 us
2026-12-29 09:03:45.794 Df dKeePassDX[38064:57ecb] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.8 ms, runtime work 92 us avg, 431 us max | so far 31 s drawing, 16 stalls, 5 over 50 ms, longest 215.0 ms, work max 912 us
2026-12-29 09:03:46.797 Df dKeePassDX[38064:57ecb] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 76 us avg, 205 us max | so far 32 s drawing, 16 stalls, 5 over 50 ms, longest 215.0 ms, work max 912 us
## where the time went
+0s start
+6s signed
+10s booted, home screen up
+12s installed
+16s launched
+34s watched 15s
+34s input tool ready
+49s steps done
+70s recording turned into GIF and contact sheet
+74s logs read, done
