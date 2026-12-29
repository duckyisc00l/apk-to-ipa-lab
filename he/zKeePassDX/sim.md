SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.zkeepassdx (zKeePassDX)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
app launched with: -AppleLanguages (he) -AppleLocale he_IL
com.duckyisc00l.zkeepassdx: 68386
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: KeePassDX | אודות | העדפות | KeePass | DX | צור כספת חדשה | פתח כספת קיימת
after the steps: still running
fps: median 40, p10 16, best 44 over 8 seconds of motion (425 frames decoded)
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
sim-applog.log:85: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:99: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:153: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:154: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 2 s, process start to main() 2.4 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image AppCompatImageButton#ffffffff -> ic_arrow_back_white_24dp.png
perf: image AppCompatImageButton#ffffffff -> ic_info_white_24dp.png
perf: image AppCompatImageView#ffffffff -> ic_safety_check_off_white_24dp.png
perf: warmed the main font in 273 ms (background, from main())
perf: first text measure on the main thread 12 ms
perf: image image -> ic_help_white_24dp.png
perf: image image -> ic_settings_white_24dp.png
perf: image image -> ic_database_plus_white_24dp.png
perf: image image -> ic_folder_white_24dp.png
perf: first frame 5336 ms after launch, 1374 ms after main()
perf: startup (ms after main): app delegate 136, didFinishLaunching 300, native libraries 309, droid start 667, Application made 670, providers 688, Application.onCreate 711, window 726, FileDatabaseSelectActivity resumed 1224, FileDatabaseSelectActivity.onCreate 1224, first frame 1374
perf: stall 354 ms = app code (taps, posts) 227 ms (inflating 90 ms, 6 layouts), frame pass 0 ms (measure+layout 21 ms), drawing 137 ms (24 views), other 0 ms
perf:   by view class (own ms x calls): MaterialButton 38 ms (measure 13.5 x4, layout 0.8 x2, create 23.1 x2, attach 0.9 x2); ConstraintLayout 17 ms (measure 1.3 x4, layout 0.1 x2, create 15.3 x2, attach 0.1 x2); CollapsingToolbarLayout 14 ms (measure 0.2 x2, layout 0.4 x1, create 13.7 x1, attach 0.4 x1); ToolbarSpecial 13 ms (create 13.5 x1, attach 0.1 x1); RecyclerView 9 ms (measure 0.0 x2, layout 0.1 x1, create 9.1 x1, attach 0.5 x1); MaterialTextView 3 ms (measure 0.5 x4, layout 0.0 x2, create 2.4 x4, attach 0.5 x4); CoordinatorLayout 3 ms (measure 0.1 x2, layout 1.0 x1, create 2.0 x1, attach 0.0 x1); AppBarLayout 2 ms (measure 0.1 x2, layout 0.0 x1, create 1.7 x1, attach 0.4 x1)
perf: flat views 15, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 23 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 354.0 ms, runtime work 235 us avg, 3076 us max | so far 1 s drawing, 3 stalls, 1 over 50 ms, longest 354.0 ms, work max 3076 us
perf: warmed 119 view classes in 17 ms (background)
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 38.0 ms, runtime work 78 us avg, 173 us max | so far 2 s drawing, 4 stalls, 1 over 50 ms, longest 354.0 ms, work max 3076 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.6 ms, runtime work 73 us avg, 132 us max | so far 3 s drawing, 4 stalls, 1 over 50 ms, longest 354.0 ms, work max 3076 us
perf: warmed fallback fonts in 658 ms (background), each ms: 102 80 12 5 4 11 1 0 11 5 1 0 11 0 0 0 1 0
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 81 us avg, 225 us max | so far 4 s drawing, 4 stalls, 1 over 50 ms, longest 354.0 ms, work max 3076 us
perf: text input warmed in 42 ms
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 45.1 ms, runtime work 103 us avg, 263 us max | so far 5 s drawing, 5 stalls, 1 over 50 ms, longest 354.0 ms, work max 3076 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.6 ms, runtime work 149 us avg, 2630 us max | so far 6 s drawing, 5 stalls, 1 over 50 ms, longest 354.0 ms, work max 3076 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.0 ms, runtime work 99 us avg, 405 us max | so far 7 s drawing, 5 stalls, 1 over 50 ms, longest 354.0 ms, work max 3076 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 22.0 ms, runtime work 117 us avg, 725 us max | so far 8 s drawing, 7 stalls, 1 over 50 ms, longest 354.0 ms, work max 3076 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.5 ms, runtime work 79 us avg, 153 us max | so far 9 s drawing, 7 stalls, 1 over 50 ms, longest 354.0 ms, work max 3076 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.3 ms, runtime work 96 us avg, 379 us max | so far 10 s drawing, 7 stalls, 1 over 50 ms, longest 354.0 ms, work max 3076 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.1 ms, runtime work 95 us avg, 278 us max | so far 11 s drawing, 7 stalls, 1 over 50 ms, longest 354.0 ms, work max 3076 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.8 ms, runtime work 97 us avg, 303 us max | so far 12 s drawing, 7 stalls, 1 over 50 ms, longest 354.0 ms, work max 3076 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.9 ms, runtime work 98 us avg, 375 us max | so far 13 s drawing, 7 stalls, 1 over 50 ms, longest 354.0 ms, work max 3076 us
perf: startup at 15 s (ms after main): app delegate 136, didFinishLaunching 300, native libraries 309, droid start 667, Application made 670, providers 688, Application.onCreate 711, window 726, FileDatabaseSelectActivity resumed 1224, FileDatabaseSelectActivity.onCreate 1224, text input warmed 5782
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.8 ms, runtime work 93 us avg, 192 us max | so far 14 s drawing, 7 stalls, 1 over 50 ms, longest 354.0 ms, work max 3076 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.4 ms, runtime work 76 us avg, 167 us max | so far 15 s drawing, 7 stalls, 1 over 50 ms, longest 354.0 ms, work max 3076 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.3 ms, runtime work 100 us avg, 378 us max | so far 16 s drawing, 7 stalls, 1 over 50 ms, longest 354.0 ms, work max 3076 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.1 ms, runtime work 88 us avg, 162 us max | so far 17 s drawing, 7 stalls, 1 over 50 ms, longest 354.0 ms, work max 3076 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.7 ms, runtime work 98 us avg, 210 us max | so far 18 s drawing, 7 stalls, 1 over 50 ms, longest 354.0 ms, work max 3076 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.0 ms, runtime work 104 us avg, 920 us max | so far 19 s drawing, 7 stalls, 1 over 50 ms, longest 354.0 ms, work max 3076 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.6 ms, runtime work 99 us avg, 741 us max | so far 20 s drawing, 7 stalls, 1 over 50 ms, longest 354.0 ms, work max 3076 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.1 ms, runtime work 108 us avg, 435 us max | so far 21 s drawing, 8 stalls, 1 over 50 ms, longest 354.0 ms, work max 3076 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.9 ms, runtime work 93 us avg, 218 us max | so far 22 s drawing, 8 stalls, 1 over 50 ms, longest 354.0 ms, work max 3076 us
perf: stall 81 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 75 ms (1 views), other 5 ms
perf: 55 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 81.9 ms, runtime work 98 us avg, 307 us max | so far 23 s drawing, 9 stalls, 2 over 50 ms, longest 354.0 ms, work max 3076 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.1 ms, runtime work 96 us avg, 281 us max | so far 24 s drawing, 9 stalls, 2 over 50 ms, longest 354.0 ms, work max 3076 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.2 ms, runtime work 111 us avg, 428 us max | so far 25 s drawing, 9 stalls, 2 over 50 ms, longest 354.0 ms, work max 3076 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.9 ms, runtime work 107 us avg, 225 us max | so far 26 s drawing, 9 stalls, 2 over 50 ms, longest 354.0 ms, work max 3076 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.9 ms, runtime work 98 us avg, 229 us max | so far 27 s drawing, 9 stalls, 2 over 50 ms, longest 354.0 ms, work max 3076 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.2 ms, runtime work 93 us avg, 262 us max | so far 28 s drawing, 9 stalls, 2 over 50 ms, longest 354.0 ms, work max 3076 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 94 us avg, 243 us max | so far 29 s drawing, 9 stalls, 2 over 50 ms, longest 354.0 ms, work max 3076 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.0 ms, runtime work 94 us avg, 392 us max | so far 30 s drawing, 9 stalls, 2 over 50 ms, longest 354.0 ms, work max 3076 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.7 ms, runtime work 90 us avg, 470 us max | so far 31 s drawing, 9 stalls, 2 over 50 ms, longest 354.0 ms, work max 3076 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.7 ms, runtime work 88 us avg, 193 us max | so far 32 s drawing, 9 stalls, 2 over 50 ms, longest 354.0 ms, work max 3076 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.7 ms, runtime work 86 us avg, 192 us max | so far 33 s drawing, 9 stalls, 2 over 50 ms, longest 354.0 ms, work max 3076 us
## last lines of the app's output
2026-12-29 13:40:24.114 zKeePassDX[68386:183917] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:277)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:1)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:40:24.115 zKeePassDX[68386:183917] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 13:40:24.115 zKeePassDX[68386:183917] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:634951352)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:40:24.115 zKeePassDX[68386:183917] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:69)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:40:24.469 zKeePassDX[68386:183824] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.6 ms, runtime work 99 us avg, 741 us max | so far 20 s drawing, 7 stalls, 1 over 50 ms, longest 354.0 ms, work max 3076 us
2026-12-29 13:40:25.474 zKeePassDX[68386:183824] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.1 ms, runtime work 108 us avg, 435 us max | so far 21 s drawing, 8 stalls, 1 over 50 ms, longest 354.0 ms, work max 3076 us
2026-12-29 13:40:25.635 zKeePassDX[68386:183824] ax: first ask from accessibility, 2 elements
2026-12-29 13:40:26.479 zKeePassDX[68386:183824] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.9 ms, runtime work 93 us avg, 218 us max | so far 22 s drawing, 8 stalls, 1 over 50 ms, longest 354.0 ms, work max 3076 us
2026-12-29 13:40:27.245 zKeePassDX[68386:183824] perf: stall 81 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 75 ms (1 views), other 5 ms
2026-12-29 13:40:27.479 zKeePassDX[68386:183824] perf: 55 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 81.9 ms, runtime work 98 us avg, 307 us max | so far 23 s drawing, 9 stalls, 2 over 50 ms, longest 354.0 ms, work max 3076 us
2026-12-29 13:40:28.480 zKeePassDX[68386:183824] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.1 ms, runtime work 96 us avg, 281 us max | so far 24 s drawing, 9 stalls, 2 over 50 ms, longest 354.0 ms, work max 3076 us
2026-12-29 13:40:29.488 zKeePassDX[68386:183824] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.2 ms, runtime work 111 us avg, 428 us max | so far 25 s drawing, 9 stalls, 2 over 50 ms, longest 354.0 ms, work max 3076 us
2026-12-29 13:40:30.489 zKeePassDX[68386:183824] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.9 ms, runtime work 107 us avg, 225 us max | so far 26 s drawing, 9 stalls, 2 over 50 ms, longest 354.0 ms, work max 3076 us
2026-12-29 13:40:31.493 zKeePassDX[68386:183824] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.9 ms, runtime work 98 us avg, 229 us max | so far 27 s drawing, 9 stalls, 2 over 50 ms, longest 354.0 ms, work max 3076 us
2026-12-29 13:40:32.495 zKeePassDX[68386:183824] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.2 ms, runtime work 93 us avg, 262 us max | so far 28 s drawing, 9 stalls, 2 over 50 ms, longest 354.0 ms, work max 3076 us
2026-12-29 13:40:33.495 zKeePassDX[68386:183824] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 94 us avg, 243 us max | so far 29 s drawing, 9 stalls, 2 over 50 ms, longest 354.0 ms, work max 3076 us
2026-12-29 13:40:34.500 zKeePassDX[68386:183824] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.0 ms, runtime work 94 us avg, 392 us max | so far 30 s drawing, 9 stalls, 2 over 50 ms, longest 354.0 ms, work max 3076 us
2026-12-29 13:40:35.503 zKeePassDX[68386:183824] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.7 ms, runtime work 90 us avg, 470 us max | so far 31 s drawing, 9 stalls, 2 over 50 ms, longest 354.0 ms, work max 3076 us
2026-12-29 13:40:36.505 zKeePassDX[68386:183824] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.7 ms, runtime work 88 us avg, 193 us max | so far 32 s drawing, 9 stalls, 2 over 50 ms, longest 354.0 ms, work max 3076 us
2026-12-29 13:40:37.510 zKeePassDX[68386:183824] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.7 ms, runtime work 86 us avg, 192 us max | so far 33 s drawing, 9 stalls, 2 over 50 ms, longest 354.0 ms, work max 3076 us
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:40:24.115 Df zKeePassDX[68386:2ce6d] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:69)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:40:24.469 Df zKeePassDX[68386:2ce10] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.6 ms, runtime work 99 us avg, 741 us max | so far 20 s drawing, 7 stalls, 1 over 50 ms, longest 354.0 ms, work max 3076 us
2026-12-29 13:40:25.474 Df zKeePassDX[68386:2ce10] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.1 ms, runtime work 108 us avg, 435 us max | so far 21 s drawing, 8 stalls, 1 over 50 ms, longest 354.0 ms, work max 3076 us
2026-12-29 13:40:25.635 Df zKeePassDX[68386:2ce10] ax: first ask from accessibility, 2 elements
2026-12-29 13:40:26.478 Df zKeePassDX[68386:2ce10] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.9 ms, runtime work 93 us avg, 218 us max | so far 22 s drawing, 8 stalls, 1 over 50 ms, longest 354.0 ms, work max 3076 us
2026-12-29 13:40:27.245 Df zKeePassDX[68386:2ce10] perf: stall 81 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 75 ms (1 views), other 5 ms
2026-12-29 13:40:27.479 Df zKeePassDX[68386:2ce10] perf: 55 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 81.9 ms, runtime work 98 us avg, 307 us max | so far 23 s drawing, 9 stalls, 2 over 50 ms, longest 354.0 ms, work max 3076 us
2026-12-29 13:40:28.480 Df zKeePassDX[68386:2ce10] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.1 ms, runtime work 96 us avg, 281 us max | so far 24 s drawing, 9 stalls, 2 over 50 ms, longest 354.0 ms, work max 3076 us
2026-12-29 13:40:29.488 Df zKeePassDX[68386:2ce10] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.2 ms, runtime work 111 us avg, 428 us max | so far 25 s drawing, 9 stalls, 2 over 50 ms, longest 354.0 ms, work max 3076 us
2026-12-29 13:40:30.489 Df zKeePassDX[68386:2ce10] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.9 ms, runtime work 107 us avg, 225 us max | so far 26 s drawing, 9 stalls, 2 over 50 ms, longest 354.0 ms, work max 3076 us
2026-12-29 13:40:31.493 Df zKeePassDX[68386:2ce10] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.9 ms, runtime work 98 us avg, 229 us max | so far 27 s drawing, 9 stalls, 2 over 50 ms, longest 354.0 ms, work max 3076 us
2026-12-29 13:40:32.495 Df zKeePassDX[68386:2ce10] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.2 ms, runtime work 93 us avg, 262 us max | so far 28 s drawing, 9 stalls, 2 over 50 ms, longest 354.0 ms, work max 3076 us
2026-12-29 13:40:33.495 Df zKeePassDX[68386:2ce10] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 94 us avg, 243 us max | so far 29 s drawing, 9 stalls, 2 over 50 ms, longest 354.0 ms, work max 3076 us
2026-12-29 13:40:34.500 Df zKeePassDX[68386:2ce10] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.0 ms, runtime work 94 us avg, 392 us max | so far 30 s drawing, 9 stalls, 2 over 50 ms, longest 354.0 ms, work max 3076 us
2026-12-29 13:40:35.502 Df zKeePassDX[68386:2ce10] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.7 ms, runtime work 90 us avg, 470 us max | so far 31 s drawing, 9 stalls, 2 over 50 ms, longest 354.0 ms, work max 3076 us
2026-12-29 13:40:36.505 Df zKeePassDX[68386:2ce10] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.7 ms, runtime work 88 us avg, 193 us max | so far 32 s drawing, 9 stalls, 2 over 50 ms, longest 354.0 ms, work max 3076 us
2026-12-29 13:40:37.510 Df zKeePassDX[68386:2ce10] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.7 ms, runtime work 86 us avg, 192 us max | so far 33 s drawing, 9 stalls, 2 over 50 ms, longest 354.0 ms, work max 3076 us
## where the time went
+0s start
+8s signed
+16s booted, home screen up
+19s installed
+21s launched
+44s watched 15s
+44s input tool ready
+56s steps done
+94s recording turned into GIF and contact sheet
+100s logs read, done
