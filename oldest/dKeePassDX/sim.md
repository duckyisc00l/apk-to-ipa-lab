SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dkeepassdx (dKeePassDX)
simulator: iPhone 16e 9BCEBB3C-0C28-41F3-AB47-A863C2F4A483
Mach-O 64-bit executable arm64
com.duckyisc00l.dkeepassdx: 11995
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 390x844 points (steps may give X and Y in points or as 50%)
shot main
ui main: KeePassDX | About | Settings | KeePass | DX | CREATE NEW VAULT | OPEN EXISTING VAULT
after the steps: still running
fps: median 42, p10 34, best 44 over 7 seconds of motion (401 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:21: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:22: D/com.kunzisoft.keepass.utils.DexUtil: Failed to check for DeX mode; likely not Samsung device: java.lang.NoSuchFieldException: SEM_DESKTOP_MODE_ENABLED   [x2 similar]
sim-console.log:24: D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.   [x2 similar]
sim-console.log:25: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:83: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:97: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:154: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:155: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 2.7 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image AppCompatImageButton#ffffffff -> ic_arrow_back_white_24dp.png
perf: image AppCompatImageButton#ffffffff -> ic_info_white_24dp.png
perf: image AppCompatImageView#ffffffff -> ic_safety_check_off_white_24dp.png
perf: first text measure on the main thread 1 ms
perf: image image -> ic_settings_white_24dp.png
perf: image image -> ic_help_white_24dp.png
perf: image image -> ic_database_plus_white_24dp.png
perf: image image -> ic_folder_white_24dp.png
perf: first frame 6458 ms after launch, 2964 ms after main()
perf: startup (ms after main): app delegate 180, didFinishLaunching 413, native libraries 421, droid start 654, Application made 657, providers 674, Application.onCreate 685, window 704, FileDatabaseSelectActivity resumed 2951, FileDatabaseSelectActivity.onCreate 2951, first frame 2964
perf: stall 116 ms = app code (taps, posts) 112 ms (inflating 63 ms, 6 layouts), frame pass 0 ms (measure+layout 4 ms), drawing 83 ms (1 views), other 0 ms
perf:   by view class (own ms x calls): MaterialButton 19 ms (measure 1.7 x4, layout 0.3 x2, create 16.3 x2, attach 0.6 x2); CollapsingToolbarLayout 14 ms (measure 0.0 x2, layout 0.2 x1, create 14.0 x1, attach 0.2 x1); ToolbarSpecial 13 ms (create 13.5 x1, attach 0.1 x1); ConstraintLayout 8 ms (measure 0.5 x4, layout 0.0 x2, create 7.6 x2, attach 0.0 x2); RecyclerView 3 ms (measure 0.0 x2, layout 0.0 x1, create 2.8 x1, attach 0.3 x1); AppBarLayout 1 ms (measure 0.0 x2, layout 0.0 x1, create 1.1 x1, attach 0.4 x1); MaterialTextView 1 ms (measure 0.1 x4, layout 0.0 x2, create 1.0 x4, attach 0.2 x4); CoordinatorLayout 1 ms (measure 0.0 x2, layout 0.6 x1, create 0.4 x1, attach 0.0 x1)
perf: flat views 15, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 423 ms (background, from main())
perf: stall 127 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 83 ms (24 views), other 43 ms
perf: stall 315 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 314 ms
perf: 28 frames, main thread stalls 6 over 16.7 ms, 3 over 50 ms, longest 315.0 ms, runtime work 174 us avg, 1725 us max | so far 1 s drawing, 6 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: warmed 119 view classes in 17 ms (background)
perf: 57 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 38.2 ms, runtime work 89 us avg, 250 us max | so far 2 s drawing, 10 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: text input warmed in 34 ms
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 35.6 ms, runtime work 84 us avg, 346 us max | so far 3 s drawing, 11 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: warmed fallback fonts in 799 ms (background), each ms: 144 147 13 33 7 18 4 1 0 6 1 2 1 0 1 0 3 1
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.9 ms, runtime work 86 us avg, 166 us max | so far 4 s drawing, 12 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 57 frames, main thread stalls 6 over 16.7 ms, 0 over 50 ms, longest 23.6 ms, runtime work 89 us avg, 208 us max | so far 5 s drawing, 18 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.5 ms, runtime work 73 us avg, 226 us max | so far 6 s drawing, 18 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.0 ms, runtime work 85 us avg, 202 us max | so far 7 s drawing, 18 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.7 ms, runtime work 88 us avg, 230 us max | so far 8 s drawing, 18 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.6 ms, runtime work 66 us avg, 141 us max | so far 9 s drawing, 19 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.6 ms, runtime work 89 us avg, 431 us max | so far 10 s drawing, 19 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.9 ms, runtime work 82 us avg, 282 us max | so far 11 s drawing, 19 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 66 us avg, 153 us max | so far 12 s drawing, 19 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: startup at 15 s (ms after main): app delegate 180, didFinishLaunching 413, native libraries 421, droid start 654, Application made 657, providers 674, Application.onCreate 685, window 704, FileDatabaseSelectActivity resumed 2951, FileDatabaseSelectActivity.onCreate 2951, text input warmed 5743
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.8 ms, runtime work 97 us avg, 315 us max | so far 13 s drawing, 20 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 17.1 ms, runtime work 94 us avg, 291 us max | so far 14 s drawing, 22 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.5 ms, runtime work 86 us avg, 211 us max | so far 15 s drawing, 22 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.8 ms, runtime work 72 us avg, 255 us max | so far 16 s drawing, 23 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.1 ms, runtime work 56 us avg, 107 us max | so far 17 s drawing, 23 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.9 ms, runtime work 64 us avg, 200 us max | so far 18 s drawing, 24 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.7 ms, runtime work 59 us avg, 199 us max | so far 19 s drawing, 24 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.1 ms, runtime work 58 us avg, 93 us max | so far 20 s drawing, 24 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 73 us avg, 274 us max | so far 21 s drawing, 24 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 42.9 ms, runtime work 72 us avg, 164 us max | so far 22 s drawing, 25 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 29.2 ms, runtime work 61 us avg, 148 us max | so far 23 s drawing, 27 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 27.2 ms, runtime work 80 us avg, 393 us max | so far 24 s drawing, 28 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.8 ms, runtime work 81 us avg, 324 us max | so far 25 s drawing, 28 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.2 ms, runtime work 81 us avg, 159 us max | so far 26 s drawing, 28 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 60 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.3 ms, runtime work 80 us avg, 172 us max | so far 27 s drawing, 29 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.6 ms, runtime work 85 us avg, 512 us max | so far 28 s drawing, 29 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.6 ms, runtime work 93 us avg, 352 us max | so far 29 s drawing, 29 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.9 ms, runtime work 89 us avg, 178 us max | so far 30 s drawing, 29 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.8 ms, runtime work 107 us avg, 513 us max | so far 31 s drawing, 30 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.9 ms, runtime work 84 us avg, 194 us max | so far 32 s drawing, 31 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.6 ms, runtime work 86 us avg, 384 us max | so far 33 s drawing, 31 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.3 ms, runtime work 85 us avg, 217 us max | so far 34 s drawing, 31 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.1 ms, runtime work 83 us avg, 152 us max | so far 35 s drawing, 31 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.7 ms, runtime work 104 us avg, 633 us max | so far 36 s drawing, 32 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.9 ms, runtime work 102 us avg, 268 us max | so far 37 s drawing, 33 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.9 ms, runtime work 116 us avg, 269 us max | so far 38 s drawing, 33 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 30.1 ms, runtime work 130 us avg, 1196 us max | so far 39 s drawing, 35 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.0 ms, runtime work 105 us avg, 721 us max | so far 40 s drawing, 36 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.6 ms, runtime work 112 us avg, 364 us max | so far 41 s drawing, 36 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.8 ms, runtime work 87 us avg, 203 us max | so far 42 s drawing, 37 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.7 ms, runtime work 111 us avg, 647 us max | so far 43 s drawing, 37 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.9 ms, runtime work 110 us avg, 341 us max | so far 44 s drawing, 38 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.3 ms, runtime work 97 us avg, 241 us max | so far 45 s drawing, 38 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.6 ms, runtime work 97 us avg, 244 us max | so far 46 s drawing, 39 stalls, 3 over 50 ms, longest 315.0 ms, work max 1725 us
perf: stall 65 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 57 ms (1 views), other 8 ms
perf: 57 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 65.8 ms, runtime work 105 us avg, 492 us max | so far 47 s drawing, 40 stalls, 4 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 17.5 ms, runtime work 110 us avg, 648 us max | so far 48 s drawing, 42 stalls, 4 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 57 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 27.4 ms, runtime work 86 us avg, 220 us max | so far 49 s drawing, 44 stalls, 4 over 50 ms, longest 315.0 ms, work max 1725 us
perf: stall 71 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 70 ms
perf: 55 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 71.0 ms, runtime work 110 us avg, 714 us max | so far 50 s drawing, 46 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.9 ms, runtime work 131 us avg, 1692 us max | so far 51 s drawing, 46 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.5 ms, runtime work 92 us avg, 219 us max | so far 52 s drawing, 46 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.2 ms, runtime work 86 us avg, 304 us max | so far 53 s drawing, 46 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 57 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 17.0 ms, runtime work 88 us avg, 264 us max | so far 54 s drawing, 48 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 23.6 ms, runtime work 95 us avg, 212 us max | so far 55 s drawing, 49 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.6 ms, runtime work 106 us avg, 318 us max | so far 56 s drawing, 49 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.2 ms, runtime work 103 us avg, 518 us max | so far 57 s drawing, 50 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
## last lines of the app's output
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:31:10.442 dKeePassDX[11995:550161] droid-thread: FinalizerWatchdogDaemon TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.sleepFor(Daemons.java:243)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForFinalization(Daemons.java:255)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:213)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:31:10.443 dKeePassDX[11995:550161] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:65653)
2026-12-29 09:31:10.444 dKeePassDX[11995:550161] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15124)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:31:10.776 dKeePassDX[11995:550077] perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 17.5 ms, runtime work 110 us avg, 648 us max | so far 48 s drawing, 42 stalls, 4 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:11.779 dKeePassDX[11995:550077] perf: 57 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 27.4 ms, runtime work 86 us avg, 220 us max | so far 49 s drawing, 44 stalls, 4 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:12.612 dKeePassDX[11995:550077] perf: stall 71 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 70 ms
2026-12-29 09:31:12.782 dKeePassDX[11995:550077] perf: 55 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 71.0 ms, runtime work 110 us avg, 714 us max | so far 50 s drawing, 46 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:13.784 dKeePassDX[11995:550077] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.9 ms, runtime work 131 us avg, 1692 us max | so far 51 s drawing, 46 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:14.791 dKeePassDX[11995:550077] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.5 ms, runtime work 92 us avg, 219 us max | so far 52 s drawing, 46 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:15.795 dKeePassDX[11995:550077] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.2 ms, runtime work 86 us avg, 304 us max | so far 53 s drawing, 46 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:16.796 dKeePassDX[11995:550077] perf: 57 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 17.0 ms, runtime work 88 us avg, 264 us max | so far 54 s drawing, 48 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:17.797 dKeePassDX[11995:550077] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 23.6 ms, runtime work 95 us avg, 212 us max | so far 55 s drawing, 49 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:18.801 dKeePassDX[11995:550077] perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.6 ms, runtime work 106 us avg, 318 us max | so far 56 s drawing, 49 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:19.810 dKeePassDX[11995:550077] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.2 ms, runtime work 103 us avg, 518 us max | so far 57 s drawing, 50 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:20.820 dKeePassDX[11995:550077] perf: 58 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 17.6 ms, runtime work 100 us avg, 564 us max | so far 58 s drawing, 53 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:21.824 dKeePassDX[11995:550077] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.4 ms, runtime work 113 us avg, 538 us max | so far 59 s drawing, 53 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:22.828 dKeePassDX[11995:550077] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.7 ms, runtime work 106 us avg, 1013 us max | so far 60 s drawing, 54 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:23.829 dKeePassDX[11995:550077] perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 18.2 ms, runtime work 111 us avg, 1440 us max | so far 61 s drawing, 56 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:24.830 dKeePassDX[11995:550077] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.8 ms, runtime work 87 us avg, 169 us max | so far 62 s drawing, 57 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:25.842 dKeePassDX[11995:550077] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.0 ms, runtime work 86 us avg, 173 us max | so far 63 s drawing, 57 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:26.398 dKeePassDX[11995:550077] perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 55 ms
2026-12-29 09:31:26.843 dKeePassDX[11995:550077] perf: 56 frames, main thread stalls 4 over 16.7 ms, 1 over 50 ms, longest 55.8 ms, runtime work 109 us avg, 564 us max | so far 64 s drawing, 61 stalls, 6 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:27.848 dKeePassDX[11995:550077] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.8 ms, runtime work 101 us avg, 329 us max | so far 65 s drawing, 61 stalls, 6 over 50 ms, longest 315.0 ms, work max 1725 us
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15124)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:31:10.776 Df dKeePassDX[11995:864bd] perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 17.5 ms, runtime work 110 us avg, 648 us max | so far 48 s drawing, 42 stalls, 4 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:11.779 Df dKeePassDX[11995:864bd] perf: 57 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 27.4 ms, runtime work 86 us avg, 220 us max | so far 49 s drawing, 44 stalls, 4 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:12.612 Df dKeePassDX[11995:864bd] perf: stall 71 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 70 ms
2026-12-29 09:31:12.782 Df dKeePassDX[11995:864bd] perf: 55 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 71.0 ms, runtime work 110 us avg, 714 us max | so far 50 s drawing, 46 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:13.784 Df dKeePassDX[11995:864bd] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.9 ms, runtime work 131 us avg, 1692 us max | so far 51 s drawing, 46 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:14.791 Df dKeePassDX[11995:864bd] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.5 ms, runtime work 92 us avg, 219 us max | so far 52 s drawing, 46 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:15.795 Df dKeePassDX[11995:864bd] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.2 ms, runtime work 86 us avg, 304 us max | so far 53 s drawing, 46 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:16.796 Df dKeePassDX[11995:864bd] perf: 57 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 17.0 ms, runtime work 88 us avg, 264 us max | so far 54 s drawing, 48 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:17.797 Df dKeePassDX[11995:864bd] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 23.6 ms, runtime work 95 us avg, 212 us max | so far 55 s drawing, 49 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:18.801 Df dKeePassDX[11995:864bd] perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.6 ms, runtime work 106 us avg, 318 us max | so far 56 s drawing, 49 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:19.810 Df dKeePassDX[11995:864bd] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.2 ms, runtime work 103 us avg, 518 us max | so far 57 s drawing, 50 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:20.820 Df dKeePassDX[11995:864bd] perf: 58 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 17.6 ms, runtime work 100 us avg, 564 us max | so far 58 s drawing, 53 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:21.824 Df dKeePassDX[11995:864bd] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.4 ms, runtime work 113 us avg, 538 us max | so far 59 s drawing, 53 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:22.828 Df dKeePassDX[11995:864bd] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.7 ms, runtime work 106 us avg, 1013 us max | so far 60 s drawing, 54 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:23.829 Df dKeePassDX[11995:864bd] perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 18.2 ms, runtime work 111 us avg, 1440 us max | so far 61 s drawing, 56 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:24.830 Df dKeePassDX[11995:864bd] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.8 ms, runtime work 87 us avg, 169 us max | so far 62 s drawing, 57 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:25.841 Df dKeePassDX[11995:864bd] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.0 ms, runtime work 86 us avg, 173 us max | so far 63 s drawing, 57 stalls, 5 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:26.398 Df dKeePassDX[11995:864bd] perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 55 ms
2026-12-29 09:31:26.843 Df dKeePassDX[11995:864bd] perf: 56 frames, main thread stalls 4 over 16.7 ms, 1 over 50 ms, longest 55.8 ms, runtime work 109 us avg, 564 us max | so far 64 s drawing, 61 stalls, 6 over 50 ms, longest 315.0 ms, work max 1725 us
2026-12-29 09:31:27.848 Df dKeePassDX[11995:864bd] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.8 ms, runtime work 101 us avg, 329 us max | so far 65 s drawing, 61 stalls, 6 over 50 ms, longest 315.0 ms, work max 1725 us
## where the time went
+0s start
+6s signed
+10s booted, home screen up
+12s installed
+15s launched
+36s watched 15s
+37s input tool ready
+75s steps done
+141s recording turned into GIF and contact sheet
+145s logs read, done
