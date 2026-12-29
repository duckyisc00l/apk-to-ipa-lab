SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dkeepassdx (dKeePassDX)
simulator: iPad B162E23C-3E15-4C71-AEEE-BEE2161DE1D6
Mach-O 64-bit executable arm64
com.duckyisc00l.dkeepassdx: 74828
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 546x786 points (steps may give X and Y in points or as 50%)
shot main
ui main: KeePassDX | About | Settings | KeePass | DX | CREATE NEW VAULT | OPEN EXISTING VAULT
after the steps: still running
fps: median 20, p10 17, best 21 over 6 seconds of motion (307 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:21: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:22: D/com.kunzisoft.keepass.utils.DexUtil: Failed to check for DeX mode; likely not Samsung device: java.lang.NoSuchFieldException: SEM_DESKTOP_MODE_ENABLED   [x2 similar]
sim-console.log:24: D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.   [x2 similar]
sim-console.log:25: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:46: objc[74828]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x11e19c310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:84: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:93: [com.apple.UIKit:UIFocus] Failed to update focus with context <UIFocusUpdateContext: 0x11190d180; previouslyFocusedItem: (nil); nextFocusedItem: (nil); focusHeading: None>. No additional info available.   [x4 similar]
sim-applog.log:103: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:157: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:158: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:230: [com.apple.BoardServices:XPCErrors] [C:3] Alloc com.apple.PointerUI.pointeruid.service
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 1.8 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image AppCompatImageButton#ffffffff -> ic_arrow_back_white_24dp.png
perf: image AppCompatImageButton#ffffffff -> ic_info_white_24dp.png
perf: image AppCompatImageView#ffffffff -> ic_safety_check_off_white_24dp.png
perf: first text measure on the main thread 1 ms
perf: image image -> ic_settings_white_24dp.png
perf: image image -> ic_help_white_24dp.png
perf: image image -> ic_database_plus_white_24dp.png
perf: image image -> ic_folder_white_24dp.png
perf: first frame 2779 ms after launch, 780 ms after main()
perf: startup (ms after main): app delegate 58, didFinishLaunching 222, native libraries 227, droid start 380, Application made 381, providers 392, Application.onCreate 402, window 412, FileDatabaseSelectActivity resumed 765, FileDatabaseSelectActivity.onCreate 765, first frame 780
perf: stall 134 ms = app code (taps, posts) 130 ms (inflating 68 ms, 6 layouts), frame pass 0 ms (measure+layout 5 ms), drawing 41 ms (1 views), other 0 ms
perf:   by view class (own ms x calls): MaterialButton 18 ms (measure 1.2 x4, layout 0.4 x2, create 16.8 x2, attach 0.4 x2); ToolbarSpecial 18 ms (create 18.4 x1, attach 0.1 x1); CollapsingToolbarLayout 12 ms (measure 0.1 x2, layout 0.1 x1, create 11.5 x1, attach 0.4 x1); ConstraintLayout 9 ms (measure 1.3 x4, layout 0.0 x2, create 8.1 x2, attach 0.0 x2); RecyclerView 3 ms (measure 0.0 x2, layout 0.1 x1, create 2.8 x1, attach 0.7 x1); AppBarLayout 2 ms (measure 0.0 x2, layout 0.0 x1, create 1.5 x1, attach 0.4 x1); CoordinatorLayout 1 ms (measure 0.1 x2, layout 0.6 x1, create 0.8 x1, attach 0.1 x1); MaterialTextView 1 ms (measure 0.2 x4, layout 0.0 x2, create 1.1 x4, attach 0.2 x4)
perf: flat views 15, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 41 ms (background, from main())
perf: stall 142 ms = app code (taps, posts) 5 ms (inflating 0 ms, 0 layouts), frame pass 1 ms (measure+layout 1 ms), drawing 86 ms (24 views), other 49 ms
perf: 37 frames, main thread stalls 7 over 16.7 ms, 2 over 50 ms, longest 142.5 ms, runtime work 152 us avg, 1499 us max | so far 1 s drawing, 7 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
perf: warmed 119 view classes in 7 ms (background)
perf: 57 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 32.7 ms, runtime work 63 us avg, 111 us max | so far 2 s drawing, 9 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
perf: 60 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.2 ms, runtime work 69 us avg, 168 us max | so far 3 s drawing, 10 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
perf: warmed fallback fonts in 704 ms (background), each ms: 72 75 28 8 3 33 0 3 0 59 1 0 3 1 0 0 1 0
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 80 us avg, 234 us max | so far 4 s drawing, 10 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
perf: text input warmed in 23 ms
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 28.5 ms, runtime work 67 us avg, 212 us max | so far 5 s drawing, 12 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.7 ms, runtime work 66 us avg, 132 us max | so far 6 s drawing, 12 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 84 us avg, 251 us max | so far 7 s drawing, 12 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 78 us avg, 207 us max | so far 8 s drawing, 12 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 70 us avg, 178 us max | so far 9 s drawing, 12 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.9 ms, runtime work 89 us avg, 247 us max | so far 10 s drawing, 12 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 70 us avg, 125 us max | so far 11 s drawing, 12 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.4 ms, runtime work 70 us avg, 161 us max | so far 12 s drawing, 12 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 70 us avg, 147 us max | so far 13 s drawing, 12 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 42.6 ms, runtime work 77 us avg, 164 us max | so far 14 s drawing, 13 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
perf: startup at 15 s (ms after main): app delegate 58, didFinishLaunching 222, native libraries 227, droid start 380, Application made 381, providers 392, Application.onCreate 402, window 412, FileDatabaseSelectActivity resumed 765, FileDatabaseSelectActivity.onCreate 765, text input warmed 5447
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 67 us avg, 143 us max | so far 15 s drawing, 13 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 34.4 ms, runtime work 82 us avg, 168 us max | so far 16 s drawing, 15 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 72 us avg, 181 us max | so far 17 s drawing, 15 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 29.2 ms, runtime work 73 us avg, 192 us max | so far 18 s drawing, 16 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 71 us avg, 166 us max | so far 19 s drawing, 16 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.8 ms, runtime work 76 us avg, 370 us max | so far 20 s drawing, 16 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 93 us avg, 245 us max | so far 21 s drawing, 16 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 81 us avg, 141 us max | so far 22 s drawing, 16 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.0 ms, runtime work 83 us avg, 448 us max | so far 23 s drawing, 16 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
perf: 53 frames, main thread stalls 14 over 16.7 ms, 0 over 50 ms, longest 49.6 ms, runtime work 84 us avg, 269 us max | so far 24 s drawing, 30 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
perf: 52 frames, main thread stalls 11 over 16.7 ms, 0 over 50 ms, longest 39.2 ms, runtime work 78 us avg, 152 us max | so far 25 s drawing, 41 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.4 ms, runtime work 85 us avg, 273 us max | so far 26 s drawing, 41 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 83 us avg, 272 us max | so far 27 s drawing, 41 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.2 ms, runtime work 88 us avg, 406 us max | so far 28 s drawing, 41 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.8 ms, runtime work 104 us avg, 319 us max | so far 29 s drawing, 41 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
## last lines of the app's output
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:17:04.196 dKeePassDX[74828:455889] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15124)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:17:04.197 dKeePassDX[74828:455889] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:1253)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:17:04.197 dKeePassDX[74828:455889] droid-thread: DefaultDispatcher-worker-1 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.park(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.tryPark(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
2026-12-29 09:17:04.197 dKeePassDX[74828:455889] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.park(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.tryPark(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
2026-12-29 09:17:04.487 dKeePassDX[74828:455711] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.8 ms, runtime work 76 us avg, 370 us max | so far 20 s drawing, 16 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
2026-12-29 09:17:05.489 dKeePassDX[74828:455711] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 93 us avg, 245 us max | so far 21 s drawing, 16 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
2026-12-29 09:17:06.492 dKeePassDX[74828:455711] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 81 us avg, 141 us max | so far 22 s drawing, 16 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
2026-12-29 09:17:07.494 dKeePassDX[74828:455711] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.0 ms, runtime work 83 us avg, 448 us max | so far 23 s drawing, 16 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
2026-12-29 09:17:08.531 dKeePassDX[74828:455711] perf: 53 frames, main thread stalls 14 over 16.7 ms, 0 over 50 ms, longest 49.6 ms, runtime work 84 us avg, 269 us max | so far 24 s drawing, 30 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
2026-12-29 09:17:09.531 dKeePassDX[74828:455711] perf: 52 frames, main thread stalls 11 over 16.7 ms, 0 over 50 ms, longest 39.2 ms, runtime work 78 us avg, 152 us max | so far 25 s drawing, 41 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
2026-12-29 09:17:10.537 dKeePassDX[74828:455711] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.4 ms, runtime work 85 us avg, 273 us max | so far 26 s drawing, 41 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
2026-12-29 09:17:11.539 dKeePassDX[74828:455711] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 83 us avg, 272 us max | so far 27 s drawing, 41 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
2026-12-29 09:17:12.539 dKeePassDX[74828:455711] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.2 ms, runtime work 88 us avg, 406 us max | so far 28 s drawing, 41 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
2026-12-29 09:17:13.544 dKeePassDX[74828:455711] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.8 ms, runtime work 104 us avg, 319 us max | so far 29 s drawing, 41 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
## app's system log (last lines, full in sim-applog.log)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.park(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.tryPark(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
2026-12-29 09:17:04.197 Df dKeePassDX[74828:6f4d1] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.park(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.tryPark(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
2026-12-29 09:17:04.487 Df dKeePassDX[74828:6f41f] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.8 ms, runtime work 76 us avg, 370 us max | so far 20 s drawing, 16 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
2026-12-29 09:17:05.489 Df dKeePassDX[74828:6f41f] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 93 us avg, 245 us max | so far 21 s drawing, 16 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
2026-12-29 09:17:06.492 Df dKeePassDX[74828:6f41f] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 81 us avg, 141 us max | so far 22 s drawing, 16 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
2026-12-29 09:17:07.494 Df dKeePassDX[74828:6f41f] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.0 ms, runtime work 83 us avg, 448 us max | so far 23 s drawing, 16 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
2026-12-29 09:17:08.530 Df dKeePassDX[74828:6f41f] perf: 53 frames, main thread stalls 14 over 16.7 ms, 0 over 50 ms, longest 49.6 ms, runtime work 84 us avg, 269 us max | so far 24 s drawing, 30 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
2026-12-29 09:17:09.531 Df dKeePassDX[74828:6f41f] perf: 52 frames, main thread stalls 11 over 16.7 ms, 0 over 50 ms, longest 39.2 ms, runtime work 78 us avg, 152 us max | so far 25 s drawing, 41 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
2026-12-29 09:17:10.537 Df dKeePassDX[74828:6f41f] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.4 ms, runtime work 85 us avg, 273 us max | so far 26 s drawing, 41 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
2026-12-29 09:17:11.539 Df dKeePassDX[74828:6f41f] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 83 us avg, 272 us max | so far 27 s drawing, 41 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
2026-12-29 09:17:12.539 Df dKeePassDX[74828:6f41f] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.2 ms, runtime work 88 us avg, 406 us max | so far 28 s drawing, 41 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
2026-12-29 09:17:13.544 Df dKeePassDX[74828:6f41f] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.8 ms, runtime work 104 us avg, 319 us max | so far 29 s drawing, 41 stalls, 2 over 50 ms, longest 142.5 ms, work max 1499 us
## where the time went
+0s start
+3s signed
+6s booted, home screen up
+7s installed
+9s launched
+27s watched 15s
+27s input tool ready
+38s steps done
+77s recording turned into GIF and contact sheet
+82s logs read, done
