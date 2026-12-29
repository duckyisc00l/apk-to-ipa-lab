SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dkeepassdx (dKeePassDX)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.dkeepassdx: 27353
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot main
ui main: KeePassDX | About | Settings | KeePass | DX | CREATE NEW VAULT | OPEN EXISTING VAULT
after the steps: still running
fps: median 38, p10 19, best 41 over 7 seconds of motion (378 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:22: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:23: D/com.kunzisoft.keepass.utils.DexUtil: Failed to check for DeX mode; likely not Samsung device: java.lang.NoSuchFieldException: SEM_DESKTOP_MODE_ENABLED   [x2 similar]
sim-console.log:25: D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.   [x2 similar]
sim-console.log:26: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:48: objc[27353]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x11b5a4310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:87: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:101: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:154: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:155: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start -0 s, process start to main() 4.3 s (loading the program; ps gives whole seconds)
perf: probe on
perf: slow draw 109 ms in android.widget.FrameLayout#ffffffff 0x0
perf: image AppCompatImageButton#ffffffff -> ic_arrow_back_white_24dp.png
perf: image AppCompatImageButton#ffffffff -> ic_info_white_24dp.png
perf: image AppCompatImageView#ffffffff -> ic_safety_check_off_white_24dp.png
perf: first text measure on the main thread 1 ms
perf: image image -> ic_settings_white_24dp.png
perf: image image -> ic_help_white_24dp.png
perf: image image -> ic_database_plus_white_24dp.png
perf: image image -> ic_folder_white_24dp.png
perf: warmed the main font in 113 ms (background, from main())
perf: first frame 5981 ms after launch, 2130 ms after main()
perf: startup (ms after main): app delegate 422, didFinishLaunching 790, native libraries 802, droid start 1046, Application made 1048, providers 1060, Application.onCreate 1080, window 1111, FileDatabaseSelectActivity resumed 1934, FileDatabaseSelectActivity.onCreate 1934, first frame 2130
perf: stall 441 ms = app code (taps, posts) 256 ms (inflating 102 ms, 6 layouts), frame pass 0 ms (measure+layout 5 ms), drawing 218 ms (24 views), other 0 ms
perf:   by view class (own ms x calls): ToolbarSpecial 28 ms (create 28.3 x1, attach 0.2 x1); MaterialButton 22 ms (measure 2.0 x4, layout 0.3 x2, create 19.3 x2, attach 0.6 x2); ConstraintLayout 21 ms (measure 1.2 x4, layout 0.0 x2, create 19.9 x2, attach 0.0 x2); LinearLayout 10 ms (measure 0.0 x4, layout 0.0 x2, create 0.1 x1, attach 10.5 x1); AppBarLayout 4 ms (measure 0.0 x2, layout 0.0 x1, create 4.1 x1, attach 0.5 x1); CollapsingToolbarLayout 3 ms (measure 0.1 x2, layout 0.2 x1, create 2.7 x1, attach 0.3 x1); RecyclerView 3 ms (measure 0.0 x2, layout 0.0 x1, create 2.3 x1, attach 0.6 x1); MaterialTextView 1 ms (measure 0.2 x4, layout 0.0 x2, create 1.2 x4, attach 0.2 x4)
perf: flat views 15, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 63 ms = app code (taps, posts) 8 ms (inflating 0 ms, 0 layouts), frame pass 2 ms (measure+layout 2 ms), drawing 0 ms (3 views), other 52 ms
perf: stall 84 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 84 ms
perf: 17 frames, main thread stalls 4 over 16.7 ms, 3 over 50 ms, longest 441.1 ms, runtime work 412 us avg, 2436 us max | so far 1 s drawing, 4 stalls, 3 over 50 ms, longest 441.1 ms, work max 2436 us
perf: warmed 119 view classes in 96 ms (background)
perf: 53 frames, main thread stalls 6 over 16.7 ms, 0 over 50 ms, longest 39.9 ms, runtime work 84 us avg, 210 us max | so far 2 s drawing, 10 stalls, 3 over 50 ms, longest 441.1 ms, work max 2436 us
perf: 57 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 23.2 ms, runtime work 88 us avg, 248 us max | so far 3 s drawing, 12 stalls, 3 over 50 ms, longest 441.1 ms, work max 2436 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.6 ms, runtime work 92 us avg, 223 us max | so far 4 s drawing, 13 stalls, 3 over 50 ms, longest 441.1 ms, work max 2436 us
perf: warmed fallback fonts in 755 ms (background), each ms: 184 74 20 11 4 11 1 11 11 14 3 0 0 0 1 0 1 0
perf: text input warmed in 50 ms
perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 55 ms
perf: 57 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 55.6 ms, runtime work 89 us avg, 177 us max | so far 5 s drawing, 15 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.0 ms, runtime work 100 us avg, 195 us max | so far 6 s drawing, 15 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.3 ms, runtime work 85 us avg, 245 us max | so far 7 s drawing, 15 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.7 ms, runtime work 71 us avg, 225 us max | so far 8 s drawing, 15 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.8 ms, runtime work 68 us avg, 193 us max | so far 9 s drawing, 15 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.1 ms, runtime work 104 us avg, 1296 us max | so far 10 s drawing, 15 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.7 ms, runtime work 80 us avg, 277 us max | so far 11 s drawing, 15 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.4 ms, runtime work 76 us avg, 711 us max | so far 12 s drawing, 15 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 18.7 ms, runtime work 86 us avg, 268 us max | so far 13 s drawing, 17 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
perf: startup at 15 s (ms after main): app delegate 422, didFinishLaunching 790, native libraries 802, droid start 1046, Application made 1048, providers 1060, Application.onCreate 1080, window 1111, FileDatabaseSelectActivity resumed 1934, FileDatabaseSelectActivity.onCreate 1934, text input warmed 6190
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.0 ms, runtime work 76 us avg, 170 us max | so far 14 s drawing, 17 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.4 ms, runtime work 84 us avg, 202 us max | so far 15 s drawing, 17 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.7 ms, runtime work 75 us avg, 161 us max | so far 16 s drawing, 17 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.9 ms, runtime work 99 us avg, 233 us max | so far 17 s drawing, 18 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.6 ms, runtime work 105 us avg, 273 us max | so far 18 s drawing, 18 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.4 ms, runtime work 84 us avg, 269 us max | so far 19 s drawing, 18 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.2 ms, runtime work 67 us avg, 201 us max | so far 20 s drawing, 18 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
perf: 58 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 20.2 ms, runtime work 86 us avg, 215 us max | so far 21 s drawing, 21 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 24.3 ms, runtime work 80 us avg, 352 us max | so far 22 s drawing, 22 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.6 ms, runtime work 101 us avg, 241 us max | so far 23 s drawing, 23 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
perf: 55 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 30.0 ms, runtime work 95 us avg, 196 us max | so far 24 s drawing, 26 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
perf: 57 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 29.0 ms, runtime work 143 us avg, 1889 us max | so far 25 s drawing, 30 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 21.7 ms, runtime work 114 us avg, 328 us max | so far 26 s drawing, 32 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
perf: 58 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 38.0 ms, runtime work 102 us avg, 209 us max | so far 27 s drawing, 35 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
perf: stall 91 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 85 ms (1 views), other 5 ms
perf: 52 frames, main thread stalls 5 over 16.7 ms, 1 over 50 ms, longest 91.0 ms, runtime work 104 us avg, 390 us max | so far 28 s drawing, 40 stalls, 5 over 50 ms, longest 441.1 ms, work max 2436 us
perf: 57 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 31.8 ms, runtime work 99 us avg, 220 us max | so far 29 s drawing, 44 stalls, 5 over 50 ms, longest 441.1 ms, work max 2436 us
perf: 59 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 18.3 ms, runtime work 121 us avg, 927 us max | so far 30 s drawing, 47 stalls, 5 over 50 ms, longest 441.1 ms, work max 2436 us
perf: 57 frames, main thread stalls 7 over 16.7 ms, 0 over 50 ms, longest 24.7 ms, runtime work 99 us avg, 198 us max | so far 31 s drawing, 54 stalls, 5 over 50 ms, longest 441.1 ms, work max 2436 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.5 ms, runtime work 102 us avg, 269 us max | so far 32 s drawing, 55 stalls, 5 over 50 ms, longest 441.1 ms, work max 2436 us
perf: 58 frames, main thread stalls 5 over 16.7 ms, 0 over 50 ms, longest 20.4 ms, runtime work 127 us avg, 619 us max | so far 33 s drawing, 60 stalls, 5 over 50 ms, longest 441.1 ms, work max 2436 us
perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 43 ms (1 views), other 10 ms
perf: 55 frames, main thread stalls 5 over 16.7 ms, 1 over 50 ms, longest 53.5 ms, runtime work 95 us avg, 436 us max | so far 34 s drawing, 65 stalls, 6 over 50 ms, longest 441.1 ms, work max 2436 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.1 ms, runtime work 96 us avg, 260 us max | so far 35 s drawing, 65 stalls, 6 over 50 ms, longest 441.1 ms, work max 2436 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 27.5 ms, runtime work 142 us avg, 1827 us max | so far 36 s drawing, 66 stalls, 6 over 50 ms, longest 441.1 ms, work max 2436 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.0 ms, runtime work 96 us avg, 275 us max | so far 37 s drawing, 67 stalls, 6 over 50 ms, longest 441.1 ms, work max 2436 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.0 ms, runtime work 104 us avg, 322 us max | so far 38 s drawing, 67 stalls, 6 over 50 ms, longest 441.1 ms, work max 2436 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.9 ms, runtime work 90 us avg, 211 us max | so far 39 s drawing, 67 stalls, 6 over 50 ms, longest 441.1 ms, work max 2436 us
## last lines of the app's output
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.park(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.tryPark(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
2026-12-29 08:25:54.411 dKeePassDX[27353:81008] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15124)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:25:54.412 dKeePassDX[27353:81008] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:1253)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:25:55.083 dKeePassDX[27353:80480] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.2 ms, runtime work 67 us avg, 201 us max | so far 20 s drawing, 18 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:25:56.086 dKeePassDX[27353:80480] perf: 58 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 20.2 ms, runtime work 86 us avg, 215 us max | so far 21 s drawing, 21 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:25:57.088 dKeePassDX[27353:80480] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 24.3 ms, runtime work 80 us avg, 352 us max | so far 22 s drawing, 22 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:25:58.091 dKeePassDX[27353:80480] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.6 ms, runtime work 101 us avg, 241 us max | so far 23 s drawing, 23 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:25:59.094 dKeePassDX[27353:80480] perf: 55 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 30.0 ms, runtime work 95 us avg, 196 us max | so far 24 s drawing, 26 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:25:59.215 dKeePassDX[27353:80480] ax: first ask from accessibility, 2 elements
2026-12-29 08:26:00.100 dKeePassDX[27353:80480] perf: 57 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 29.0 ms, runtime work 143 us avg, 1889 us max | so far 25 s drawing, 30 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:26:01.101 dKeePassDX[27353:80480] perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 21.7 ms, runtime work 114 us avg, 328 us max | so far 26 s drawing, 32 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:26:02.109 dKeePassDX[27353:80480] perf: 58 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 38.0 ms, runtime work 102 us avg, 209 us max | so far 27 s drawing, 35 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:26:02.995 dKeePassDX[27353:80480] perf: stall 91 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 85 ms (1 views), other 5 ms
2026-12-29 08:26:03.140 dKeePassDX[27353:80480] perf: 52 frames, main thread stalls 5 over 16.7 ms, 1 over 50 ms, longest 91.0 ms, runtime work 104 us avg, 390 us max | so far 28 s drawing, 40 stalls, 5 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:26:04.145 dKeePassDX[27353:80480] perf: 57 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 31.8 ms, runtime work 99 us avg, 220 us max | so far 29 s drawing, 44 stalls, 5 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:26:05.151 dKeePassDX[27353:80480] perf: 59 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 18.3 ms, runtime work 121 us avg, 927 us max | so far 30 s drawing, 47 stalls, 5 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:26:06.152 dKeePassDX[27353:80480] perf: 57 frames, main thread stalls 7 over 16.7 ms, 0 over 50 ms, longest 24.7 ms, runtime work 99 us avg, 198 us max | so far 31 s drawing, 54 stalls, 5 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:26:07.153 dKeePassDX[27353:80480] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.5 ms, runtime work 102 us avg, 269 us max | so far 32 s drawing, 55 stalls, 5 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:26:08.160 dKeePassDX[27353:80480] perf: 58 frames, main thread stalls 5 over 16.7 ms, 0 over 50 ms, longest 20.4 ms, runtime work 127 us avg, 619 us max | so far 33 s drawing, 60 stalls, 5 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:26:08.802 dKeePassDX[27353:80480] perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 43 ms (1 views), other 10 ms
2026-12-29 08:26:09.163 dKeePassDX[27353:80480] perf: 55 frames, main thread stalls 5 over 16.7 ms, 1 over 50 ms, longest 53.5 ms, runtime work 95 us avg, 436 us max | so far 34 s drawing, 65 stalls, 6 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:26:10.166 dKeePassDX[27353:80480] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.1 ms, runtime work 96 us avg, 260 us max | so far 35 s drawing, 65 stalls, 6 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:26:11.168 dKeePassDX[27353:80480] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 27.5 ms, runtime work 142 us avg, 1827 us max | so far 36 s drawing, 66 stalls, 6 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:26:12.171 dKeePassDX[27353:80480] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.0 ms, runtime work 96 us avg, 275 us max | so far 37 s drawing, 67 stalls, 6 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:26:13.180 dKeePassDX[27353:80480] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.0 ms, runtime work 104 us avg, 322 us max | so far 38 s drawing, 67 stalls, 6 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:26:14.183 dKeePassDX[27353:80480] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.9 ms, runtime work 90 us avg, 211 us max | so far 39 s drawing, 67 stalls, 6 over 50 ms, longest 441.1 ms, work max 2436 us
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:25:55.083 Df dKeePassDX[27353:13a60] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.2 ms, runtime work 67 us avg, 201 us max | so far 20 s drawing, 18 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:25:56.086 Df dKeePassDX[27353:13a60] perf: 58 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 20.2 ms, runtime work 86 us avg, 215 us max | so far 21 s drawing, 21 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:25:57.088 Df dKeePassDX[27353:13a60] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 24.3 ms, runtime work 80 us avg, 352 us max | so far 22 s drawing, 22 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:25:58.091 Df dKeePassDX[27353:13a60] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.6 ms, runtime work 101 us avg, 241 us max | so far 23 s drawing, 23 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:25:59.094 Df dKeePassDX[27353:13a60] perf: 55 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 30.0 ms, runtime work 95 us avg, 196 us max | so far 24 s drawing, 26 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:25:59.215 Df dKeePassDX[27353:13a60] ax: first ask from accessibility, 2 elements
2026-12-29 08:26:00.100 Df dKeePassDX[27353:13a60] perf: 57 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 29.0 ms, runtime work 143 us avg, 1889 us max | so far 25 s drawing, 30 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:26:01.101 Df dKeePassDX[27353:13a60] perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 21.7 ms, runtime work 114 us avg, 328 us max | so far 26 s drawing, 32 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:26:02.109 Df dKeePassDX[27353:13a60] perf: 58 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 38.0 ms, runtime work 102 us avg, 209 us max | so far 27 s drawing, 35 stalls, 4 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:26:02.995 Df dKeePassDX[27353:13a60] perf: stall 91 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 85 ms (1 views), other 5 ms
2026-12-29 08:26:03.140 Df dKeePassDX[27353:13a60] perf: 52 frames, main thread stalls 5 over 16.7 ms, 1 over 50 ms, longest 91.0 ms, runtime work 104 us avg, 390 us max | so far 28 s drawing, 40 stalls, 5 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:26:04.144 Df dKeePassDX[27353:13a60] perf: 57 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 31.8 ms, runtime work 99 us avg, 220 us max | so far 29 s drawing, 44 stalls, 5 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:26:05.151 Df dKeePassDX[27353:13a60] perf: 59 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 18.3 ms, runtime work 121 us avg, 927 us max | so far 30 s drawing, 47 stalls, 5 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:26:06.152 Df dKeePassDX[27353:13a60] perf: 57 frames, main thread stalls 7 over 16.7 ms, 0 over 50 ms, longest 24.7 ms, runtime work 99 us avg, 198 us max | so far 31 s drawing, 54 stalls, 5 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:26:07.153 Df dKeePassDX[27353:13a60] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.5 ms, runtime work 102 us avg, 269 us max | so far 32 s drawing, 55 stalls, 5 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:26:08.160 Df dKeePassDX[27353:13a60] perf: 58 frames, main thread stalls 5 over 16.7 ms, 0 over 50 ms, longest 20.4 ms, runtime work 127 us avg, 619 us max | so far 33 s drawing, 60 stalls, 5 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:26:08.802 Df dKeePassDX[27353:13a60] perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 43 ms (1 views), other 10 ms
2026-12-29 08:26:09.163 Df dKeePassDX[27353:13a60] perf: 55 frames, main thread stalls 5 over 16.7 ms, 1 over 50 ms, longest 53.5 ms, runtime work 95 us avg, 436 us max | so far 34 s drawing, 65 stalls, 6 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:26:10.166 Df dKeePassDX[27353:13a60] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.1 ms, runtime work 96 us avg, 260 us max | so far 35 s drawing, 65 stalls, 6 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:26:11.168 Df dKeePassDX[27353:13a60] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 27.5 ms, runtime work 142 us avg, 1827 us max | so far 36 s drawing, 66 stalls, 6 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:26:12.171 Df dKeePassDX[27353:13a60] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.0 ms, runtime work 96 us avg, 275 us max | so far 37 s drawing, 67 stalls, 6 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:26:13.180 Df dKeePassDX[27353:13a60] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.0 ms, runtime work 104 us avg, 322 us max | so far 38 s drawing, 67 stalls, 6 over 50 ms, longest 441.1 ms, work max 2436 us
2026-12-29 08:26:14.183 Df dKeePassDX[27353:13a60] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.9 ms, runtime work 90 us avg, 211 us max | so far 39 s drawing, 67 stalls, 6 over 50 ms, longest 441.1 ms, work max 2436 us
## where the time went
+0s start
+4s signed
+9s booted, home screen up
+12s installed
+15s launched
+39s watched 15s
+39s input tool ready
+57s steps done
+86s recording turned into GIF and contact sheet
+90s logs read, done
