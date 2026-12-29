SUMMARY: PASS. launched, still running, crash reports 0, steps 2 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dkeepassdx (dKeePassDX)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.dkeepassdx: 63456
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot up
ui up: KeePassDX | About | Settings | KeePass | DX | CREATE NEW VAULT | OPEN EXISTING VAULT
rotate left
shot left
ui left: KeePassDX | About | Settings | KeePass | DX | CREATE NEW VAULT | OPEN EXISTING VAULT
rotate portrait
shot back
ui back: KeePassDX | About | Settings | KeePass | DX | CREATE NEW VAULT | OPEN EXISTING VAULT
after the steps: still running
fps: median 39, p10 14, best 41 over 7 seconds of motion (377 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:21: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:22: D/com.kunzisoft.keepass.utils.DexUtil: Failed to check for DeX mode; likely not Samsung device: java.lang.NoSuchFieldException: SEM_DESKTOP_MODE_ENABLED   [x2 similar]
sim-console.log:24: D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.   [x2 similar]
sim-console.log:25: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:45: objc[63456]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x11c160310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:84: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:98: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:149: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:150: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start -0 s, process start to main() 2.0 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image AppCompatImageButton#ffffffff -> ic_arrow_back_white_24dp.png
perf: image AppCompatImageButton#ffffffff -> ic_info_white_24dp.png
perf: image AppCompatImageView#ffffffff -> ic_safety_check_off_white_24dp.png
perf: first text measure on the main thread 4 ms
perf: image image -> ic_settings_white_24dp.png
perf: image image -> ic_help_white_24dp.png
perf: image image -> ic_database_plus_white_24dp.png
perf: image image -> ic_folder_white_24dp.png
perf: warmed the main font in 91 ms (background, from main())
perf: first frame 2901 ms after launch, 1295 ms after main()
perf: startup (ms after main): app delegate 73, didFinishLaunching 266, native libraries 284, droid start 528, Application made 529, providers 549, Application.onCreate 571, window 596, FileDatabaseSelectActivity resumed 1115, FileDatabaseSelectActivity.onCreate 1116, first frame 1295
perf: stall 387 ms = app code (taps, posts) 234 ms (inflating 113 ms, 6 layouts), frame pass 0 ms (measure+layout 15 ms), drawing 153 ms (24 views), other 0 ms
perf:   by view class (own ms x calls): MaterialButton 31 ms (measure 4.6 x4, layout 1.7 x2, create 24.9 x2, attach 0.4 x2); ToolbarSpecial 27 ms (create 27.0 x1, attach 0.2 x1); MaterialTextView 20 ms (measure 0.1 x4, layout 0.0 x2, create 3.0 x4, attach 17.4 x4); ConstraintLayout 18 ms (measure 5.0 x4, layout 0.2 x2, create 13.4 x2, attach 0.0 x2); RecyclerView 6 ms (measure 0.0 x2, layout 0.1 x1, create 6.2 x1, attach 0.4 x1); CollapsingToolbarLayout 5 ms (measure 0.1 x2, layout 0.1 x1, create 4.1 x1, attach 0.5 x1); CoordinatorLayout 4 ms (measure 0.0 x2, layout 2.8 x1, create 1.4 x1, attach 0.0 x1); AppBarLayout 4 ms (measure 0.0 x2, layout 0.0 x1, create 3.9 x1, attach 0.5 x1)
perf: flat views 15, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 22 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 387.4 ms, runtime work 225 us avg, 2232 us max | so far 1 s drawing, 3 stalls, 1 over 50 ms, longest 387.4 ms, work max 2232 us
perf: warmed 119 view classes in 39 ms (background)
perf: 56 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 45.8 ms, runtime work 82 us avg, 225 us max | so far 2 s drawing, 7 stalls, 1 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 57 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 26.1 ms, runtime work 79 us avg, 269 us max | so far 3 s drawing, 9 stalls, 1 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 57 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 20.1 ms, runtime work 117 us avg, 447 us max | so far 4 s drawing, 11 stalls, 1 over 50 ms, longest 387.4 ms, work max 2232 us
perf: warmed fallback fonts in 907 ms (background), each ms: 110 158 81 23 5 44 7 3 1 19 1 0 0 29 0 0 0 2
perf: text input warmed in 12 ms
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.5 ms, runtime work 80 us avg, 344 us max | so far 5 s drawing, 12 stalls, 1 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.4 ms, runtime work 79 us avg, 487 us max | so far 6 s drawing, 12 stalls, 1 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.8 ms, runtime work 125 us avg, 628 us max | so far 7 s drawing, 13 stalls, 1 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 27.6 ms, runtime work 110 us avg, 552 us max | so far 8 s drawing, 15 stalls, 1 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 19.9 ms, runtime work 117 us avg, 501 us max | so far 9 s drawing, 17 stalls, 1 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.5 ms, runtime work 94 us avg, 686 us max | so far 10 s drawing, 18 stalls, 1 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.9 ms, runtime work 116 us avg, 1314 us max | so far 11 s drawing, 19 stalls, 1 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 57 frames, main thread stalls 7 over 16.7 ms, 0 over 50 ms, longest 40.1 ms, runtime work 101 us avg, 343 us max | so far 12 s drawing, 26 stalls, 1 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.9 ms, runtime work 86 us avg, 172 us max | so far 13 s drawing, 27 stalls, 1 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.5 ms, runtime work 78 us avg, 156 us max | so far 14 s drawing, 28 stalls, 1 over 50 ms, longest 387.4 ms, work max 2232 us
perf: startup at 15 s (ms after main): app delegate 73, didFinishLaunching 266, native libraries 284, droid start 528, Application made 529, providers 549, Application.onCreate 571, window 596, FileDatabaseSelectActivity resumed 1115, FileDatabaseSelectActivity.onCreate 1116, text input warmed 5619
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 22.4 ms, runtime work 77 us avg, 145 us max | so far 15 s drawing, 29 stalls, 1 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.9 ms, runtime work 84 us avg, 165 us max | so far 16 s drawing, 29 stalls, 1 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 17.0 ms, runtime work 108 us avg, 450 us max | so far 17 s drawing, 31 stalls, 1 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.5 ms, runtime work 108 us avg, 350 us max | so far 18 s drawing, 32 stalls, 1 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.9 ms, runtime work 123 us avg, 596 us max | so far 19 s drawing, 33 stalls, 1 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 58 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 19.6 ms, runtime work 123 us avg, 452 us max | so far 20 s drawing, 36 stalls, 1 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 20.8 ms, runtime work 102 us avg, 284 us max | so far 21 s drawing, 38 stalls, 1 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 23.3 ms, runtime work 105 us avg, 414 us max | so far 22 s drawing, 40 stalls, 1 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.0 ms, runtime work 104 us avg, 351 us max | so far 23 s drawing, 40 stalls, 1 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 18.3 ms, runtime work 86 us avg, 281 us max | so far 24 s drawing, 42 stalls, 1 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 58 frames, main thread stalls 5 over 16.7 ms, 0 over 50 ms, longest 24.2 ms, runtime work 111 us avg, 333 us max | so far 25 s drawing, 47 stalls, 1 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.6 ms, runtime work 114 us avg, 799 us max | so far 26 s drawing, 47 stalls, 1 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 58 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 20.2 ms, runtime work 96 us avg, 602 us max | so far 27 s drawing, 50 stalls, 1 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 57 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 25.5 ms, runtime work 107 us avg, 642 us max | so far 28 s drawing, 52 stalls, 1 over 50 ms, longest 387.4 ms, work max 2232 us
perf: stall 86 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 78 ms (1 views), other 7 ms
perf: 54 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 86.4 ms, runtime work 87 us avg, 284 us max | so far 29 s drawing, 54 stalls, 2 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.1 ms, runtime work 86 us avg, 241 us max | so far 30 s drawing, 54 stalls, 2 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 17.7 ms, runtime work 87 us avg, 197 us max | so far 31 s drawing, 56 stalls, 2 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 59 frames, main thread stalls 5 over 16.7 ms, 0 over 50 ms, longest 21.2 ms, runtime work 120 us avg, 596 us max | so far 32 s drawing, 61 stalls, 2 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.2 ms, runtime work 111 us avg, 442 us max | so far 33 s drawing, 61 stalls, 2 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.4 ms, runtime work 99 us avg, 460 us max | so far 34 s drawing, 61 stalls, 2 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.3 ms, runtime work 112 us avg, 406 us max | so far 35 s drawing, 61 stalls, 2 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.5 ms, runtime work 107 us avg, 434 us max | so far 36 s drawing, 62 stalls, 2 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 58 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 19.5 ms, runtime work 90 us avg, 234 us max | so far 37 s drawing, 65 stalls, 2 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.6 ms, runtime work 114 us avg, 947 us max | so far 38 s drawing, 66 stalls, 2 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 18.5 ms, runtime work 129 us avg, 2159 us max | so far 39 s drawing, 68 stalls, 2 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.4 ms, runtime work 96 us avg, 286 us max | so far 40 s drawing, 68 stalls, 2 over 50 ms, longest 387.4 ms, work max 2232 us
perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 5 ms (19 views), other 50 ms
perf: 51 frames, main thread stalls 8 over 16.7 ms, 1 over 50 ms, longest 55.5 ms, runtime work 109 us avg, 506 us max | so far 41 s drawing, 76 stalls, 3 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.1 ms, runtime work 112 us avg, 432 us max | so far 42 s drawing, 77 stalls, 3 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.6 ms, runtime work 110 us avg, 402 us max | so far 43 s drawing, 77 stalls, 3 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.8 ms, runtime work 105 us avg, 310 us max | so far 44 s drawing, 77 stalls, 3 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.6 ms, runtime work 96 us avg, 247 us max | so far 45 s drawing, 77 stalls, 3 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.4 ms, runtime work 91 us avg, 225 us max | so far 46 s drawing, 78 stalls, 3 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.0 ms, runtime work 100 us avg, 247 us max | so far 47 s drawing, 78 stalls, 3 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.7 ms, runtime work 89 us avg, 205 us max | so far 48 s drawing, 79 stalls, 3 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.2 ms, runtime work 125 us avg, 345 us max | so far 49 s drawing, 79 stalls, 3 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 39.1 ms, runtime work 89 us avg, 177 us max | so far 50 s drawing, 80 stalls, 3 over 50 ms, longest 387.4 ms, work max 2232 us
perf: flat views 15, turned real: children 2, touches 0, fade or turn 0, moving 2, overlap 0, used directly 0
perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 4 ms (21 views), other 45 ms
perf: 52 frames, main thread stalls 6 over 16.7 ms, 1 over 50 ms, longest 50.3 ms, runtime work 115 us avg, 275 us max | so far 51 s drawing, 86 stalls, 4 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.7 ms, runtime work 129 us avg, 738 us max | so far 52 s drawing, 86 stalls, 4 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.3 ms, runtime work 96 us avg, 188 us max | so far 53 s drawing, 86 stalls, 4 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.8 ms, runtime work 99 us avg, 268 us max | so far 54 s drawing, 86 stalls, 4 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 58 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 19.2 ms, runtime work 104 us avg, 263 us max | so far 55 s drawing, 89 stalls, 4 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 58 frames, main thread stalls 6 over 16.7 ms, 0 over 50 ms, longest 18.4 ms, runtime work 112 us avg, 319 us max | so far 56 s drawing, 95 stalls, 4 over 50 ms, longest 387.4 ms, work max 2232 us
perf: 57 frames, main thread stalls 6 over 16.7 ms, 0 over 50 ms, longest 26.0 ms, runtime work 255 us avg, 7538 us max | so far 57 s drawing, 101 stalls, 4 over 50 ms, longest 387.4 ms, work max 7538 us
## last lines of the app's output
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:38:43.583 dKeePassDX[63456:173630] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:213)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:38:43.588 dKeePassDX[63456:173630] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:1253)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:38:43.589 dKeePassDX[63456:173630] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.park(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.tryPark(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
2026-12-29 08:38:44.047 dKeePassDX[63456:173507] perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 39.1 ms, runtime work 89 us avg, 177 us max | so far 50 s drawing, 80 stalls, 3 over 50 ms, longest 387.4 ms, work max 2232 us
2026-12-29 08:38:44.160 dKeePassDX[63456:173507] lab-rotate: asked for 2 portrait
2026-12-29 08:38:44.236 dKeePassDX[63456:173507] droid: content frame 0,62 402x778 of 402x874 points
2026-12-29 08:38:44.242 dKeePassDX[63456:173507] perf: flat views 15, turned real: children 2, touches 0, fade or turn 0, moving 2, overlap 0, used directly 0
2026-12-29 08:38:44.292 dKeePassDX[63456:173507] perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 4 ms (21 views), other 45 ms
2026-12-29 08:38:45.049 dKeePassDX[63456:173507] perf: 52 frames, main thread stalls 6 over 16.7 ms, 1 over 50 ms, longest 50.3 ms, runtime work 115 us avg, 275 us max | so far 51 s drawing, 86 stalls, 4 over 50 ms, longest 387.4 ms, work max 2232 us
2026-12-29 08:38:46.049 dKeePassDX[63456:173507] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.7 ms, runtime work 129 us avg, 738 us max | so far 52 s drawing, 86 stalls, 4 over 50 ms, longest 387.4 ms, work max 2232 us
2026-12-29 08:38:47.051 dKeePassDX[63456:173507] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.3 ms, runtime work 96 us avg, 188 us max | so far 53 s drawing, 86 stalls, 4 over 50 ms, longest 387.4 ms, work max 2232 us
2026-12-29 08:38:48.052 dKeePassDX[63456:173507] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.8 ms, runtime work 99 us avg, 268 us max | so far 54 s drawing, 86 stalls, 4 over 50 ms, longest 387.4 ms, work max 2232 us
2026-12-29 08:38:49.053 dKeePassDX[63456:173507] perf: 58 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 19.2 ms, runtime work 104 us avg, 263 us max | so far 55 s drawing, 89 stalls, 4 over 50 ms, longest 387.4 ms, work max 2232 us
2026-12-29 08:38:50.054 dKeePassDX[63456:173507] perf: 58 frames, main thread stalls 6 over 16.7 ms, 0 over 50 ms, longest 18.4 ms, runtime work 112 us avg, 319 us max | so far 56 s drawing, 95 stalls, 4 over 50 ms, longest 387.4 ms, work max 2232 us
2026-12-29 08:38:51.057 dKeePassDX[63456:173507] perf: 57 frames, main thread stalls 6 over 16.7 ms, 0 over 50 ms, longest 26.0 ms, runtime work 255 us avg, 7538 us max | so far 57 s drawing, 101 stalls, 4 over 50 ms, longest 387.4 ms, work max 7538 us
2026-12-29 08:38:52.061 dKeePassDX[63456:173507] perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 18.8 ms, runtime work 98 us avg, 390 us max | so far 58 s drawing, 103 stalls, 4 over 50 ms, longest 387.4 ms, work max 7538 us
2026-12-29 08:38:53.065 dKeePassDX[63456:173507] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.9 ms, runtime work 81 us avg, 253 us max | so far 59 s drawing, 103 stalls, 4 over 50 ms, longest 387.4 ms, work max 7538 us
2026-12-29 08:38:54.067 dKeePassDX[63456:173507] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.9 ms, runtime work 98 us avg, 879 us max | so far 60 s drawing, 104 stalls, 4 over 50 ms, longest 387.4 ms, work max 7538 us
2026-12-29 08:38:55.069 dKeePassDX[63456:173507] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.5 ms, runtime work 93 us avg, 244 us max | so far 61 s drawing, 105 stalls, 4 over 50 ms, longest 387.4 ms, work max 7538 us
## app's system log (last lines, full in sim-applog.log)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.tryPark(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
2026-12-29 08:38:44.047 Df dKeePassDX[63456:2a5c3] perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 39.1 ms, runtime work 89 us avg, 177 us max | so far 50 s drawing, 80 stalls, 3 over 50 ms, longest 387.4 ms, work max 2232 us
2026-12-29 08:38:44.160 Df dKeePassDX[63456:2a5c3] (labrotate.dylib) lab-rotate: asked for 2 portrait
2026-12-29 08:38:44.175 Df dKeePassDX[63456:2a5c3] [com.apple.FrontBoard:SceneClient] [(FBSceneManager):sceneID:com.duckyisc00l.dkeepassdx-default] Sending action(s) in update: <_UIOrientationRequestAction: 0xf7e00001>
2026-12-29 08:38:44.229 Df dKeePassDX[63456:2a5c3] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.dkeepassdx-default  persistentID: 0D7166BB-5DE6-47C9-9B71-4DD0B0C03403
2026-12-29 08:38:44.229 Df dKeePassDX[63456:2a5c3] [com.apple.UIKit:Orientation] <UIWindowScene: 0x110bfc200> (0D7166BB-5DE6-47C9-9B71-4DD0B0C03403) Scene will change interface orientation: portrait (1)
2026-12-29 08:38:44.230 Df dKeePassDX[63456:2a5c3] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x110bfc200> (0D7166BB-5DE6-47C9-9B71-4DD0B0C03403)
2026-12-29 08:38:44.236 Df dKeePassDX[63456:2a5c3] droid: content frame 0,62 402x778 of 402x874 points
2026-12-29 08:38:44.241 Df dKeePassDX[63456:2a5c3] [com.apple.UIKit:InterfaceStyle] Should send trait collection or coordinate space update, interface style 1 -> 1, <UIWindowScene: 0x110bfc200> (0D7166BB-5DE6-47C9-9B71-4DD0B0C03403)
2026-12-29 08:38:44.242 Df dKeePassDX[63456:2a5c3] perf: flat views 15, turned real: children 2, touches 0, fade or turn 0, moving 2, overlap 0, used directly 0
2026-12-29 08:38:44.292 Df dKeePassDX[63456:2a5c3] perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 4 ms (21 views), other 45 ms
2026-12-29 08:38:44.307 Df dKeePassDX[63456:2a5c3] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.dkeepassdx-default  persistentID: 0D7166BB-5DE6-47C9-9B71-4DD0B0C03403
2026-12-29 08:38:45.049 Df dKeePassDX[63456:2a5c3] perf: 52 frames, main thread stalls 6 over 16.7 ms, 1 over 50 ms, longest 50.3 ms, runtime work 115 us avg, 275 us max | so far 51 s drawing, 86 stalls, 4 over 50 ms, longest 387.4 ms, work max 2232 us
2026-12-29 08:38:46.049 Df dKeePassDX[63456:2a5c3] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.7 ms, runtime work 129 us avg, 738 us max | so far 52 s drawing, 86 stalls, 4 over 50 ms, longest 387.4 ms, work max 2232 us
2026-12-29 08:38:47.050 Df dKeePassDX[63456:2a5c3] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.3 ms, runtime work 96 us avg, 188 us max | so far 53 s drawing, 86 stalls, 4 over 50 ms, longest 387.4 ms, work max 2232 us
2026-12-29 08:38:48.052 Df dKeePassDX[63456:2a5c3] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.8 ms, runtime work 99 us avg, 268 us max | so far 54 s drawing, 86 stalls, 4 over 50 ms, longest 387.4 ms, work max 2232 us
2026-12-29 08:38:49.053 Df dKeePassDX[63456:2a5c3] perf: 58 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 19.2 ms, runtime work 104 us avg, 263 us max | so far 55 s drawing, 89 stalls, 4 over 50 ms, longest 387.4 ms, work max 2232 us
2026-12-29 08:38:50.053 Df dKeePassDX[63456:2a5c3] perf: 58 frames, main thread stalls 6 over 16.7 ms, 0 over 50 ms, longest 18.4 ms, runtime work 112 us avg, 319 us max | so far 56 s drawing, 95 stalls, 4 over 50 ms, longest 387.4 ms, work max 2232 us
2026-12-29 08:38:51.057 Df dKeePassDX[63456:2a5c3] perf: 57 frames, main thread stalls 6 over 16.7 ms, 0 over 50 ms, longest 26.0 ms, runtime work 255 us avg, 7538 us max | so far 57 s drawing, 101 stalls, 4 over 50 ms, longest 387.4 ms, work max 7538 us
2026-12-29 08:38:52.061 Df dKeePassDX[63456:2a5c3] perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 18.8 ms, runtime work 98 us avg, 390 us max | so far 58 s drawing, 103 stalls, 4 over 50 ms, longest 387.4 ms, work max 7538 us
2026-12-29 08:38:53.065 Df dKeePassDX[63456:2a5c3] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.9 ms, runtime work 81 us avg, 253 us max | so far 59 s drawing, 103 stalls, 4 over 50 ms, longest 387.4 ms, work max 7538 us
2026-12-29 08:38:54.067 Df dKeePassDX[63456:2a5c3] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.9 ms, runtime work 98 us avg, 879 us max | so far 60 s drawing, 104 stalls, 4 over 50 ms, longest 387.4 ms, work max 7538 us
2026-12-29 08:38:55.069 Df dKeePassDX[63456:2a5c3] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.5 ms, runtime work 93 us avg, 244 us max | so far 61 s drawing, 105 stalls, 4 over 50 ms, longest 387.4 ms, work max 7538 us
## where the time went
+0s start
+3s signed
+6s booted, home screen up
+8s installed
+9s launched
+37s watched 15s
+37s input tool ready
+71s steps done
+110s recording turned into GIF and contact sheet
+116s logs read, done
