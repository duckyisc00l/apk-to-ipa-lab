SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.ykeepassdx (yKeePassDX)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.ykeepassdx: 22888
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot main
ui main: KeePassDX | About | Settings | KeePass | DX | CREATE NEW VAULT | OPEN EXISTING VAULT
after the steps: still running
fps: median 39, p10 22, best 41 over 7 seconds of motion (376 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:23: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:24: D/com.kunzisoft.keepass.utils.DexUtil: Failed to check for DeX mode; likely not Samsung device: java.lang.NoSuchFieldException: SEM_DESKTOP_MODE_ENABLED   [x2 similar]
sim-console.log:26: D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.   [x2 similar]
sim-console.log:27: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:47: objc[22888]: Class UIAccessibilityLoaderWebShared is implemented in both /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.vzlRps/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x118310310) and /private/var/run/com.apple.security.crypte
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x8 similar]
sim-applog.log:4: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:7: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x3 similar]
sim-applog.log:8: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:12: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x5 similar]
sim-applog.log:13: [com.apple.runningboard:process] <compose failure [shared UUID]>
sim-applog.log:22: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:23: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:25: [com.apple.FrontBoard:SceneExtension] <compose failure [shared UUID]>   [x41 similar]
sim-applog.log:26: [com.apple.FrontBoard:Common] <compose failure [shared UUID]>   [x8 similar]
sim-applog.log:33: [com.apple.runningboard:general] <compose failure [shared UUID]>
sim-applog.log:72: [com.apple.dt.xctest:Default] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:77: [com.apple.app_launch_measurement:ApplicationLaunch] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:78: [com.apple.UIKit:UIScreen] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:80: [com.apple.Accessibility:AXSupportCommon] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:87: [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>   [x45 similar]
sim-applog.log:90: [com.apple.UIKit:HomeAffordanceObservation] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:91: [com.apple.BacklightServices:scenes] <compose failure [shared UUID]>   [x2 similar]
... and 24 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 5.3 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image AppCompatImageButton#ffffffff -> ic_arrow_back_white_24dp.png
perf: image AppCompatImageButton#ffffffff -> ic_info_white_24dp.png
perf: image AppCompatImageView#ffffffff -> ic_safety_check_off_white_24dp.png
perf: first text measure on the main thread 3 ms
perf: image image -> ic_settings_white_24dp.png
perf: image image -> ic_help_white_24dp.png
perf: image image -> ic_database_plus_white_24dp.png
perf: image image -> ic_folder_white_24dp.png
perf: warmed the main font in 213 ms (background, from main())
perf: first frame 7949 ms after launch, 1724 ms after main()
perf: startup (ms after main): app delegate 104, didFinishLaunching 594, native libraries 618, droid start 931, Application made 933, providers 950, Application.onCreate 966, window 979, FileDatabaseSelectActivity resumed 1386, FileDatabaseSelectActivity.onCreate 1387, first frame 1724
perf: stall 587 ms = app code (taps, posts) 296 ms (inflating 131 ms, 6 layouts), frame pass 0 ms (measure+layout 11 ms), drawing 152 ms (24 views), other 138 ms
perf:   by view class (own ms x calls): ToolbarSpecial 34 ms (create 33.9 x1, attach 0.4 x1); ConstraintLayout 28 ms (measure 1.8 x4, layout 0.3 x2, create 26.0 x2, attach 0.1 x2); MaterialButton 28 ms (measure 4.0 x4, layout 1.4 x2, create 22.2 x2, attach 0.4 x2); RecyclerView 11 ms (measure 0.0 x2, layout 0.0 x1, create 10.5 x1, attach 0.8 x1); CollapsingToolbarLayout 10 ms (measure 0.1 x2, layout 0.2 x1, create 9.5 x1, attach 0.2 x1); AppBarLayout 6 ms (measure 0.1 x2, layout 0.0 x1, create 5.7 x1, attach 0.9 x1); MaterialTextView 3 ms (measure 0.1 x4, layout 0.0 x2, create 3.3 x4, attach 0.3 x4); CoordinatorLayout 3 ms (measure 0.1 x2, layout 1.6 x1, create 1.4 x1, attach 0.1 x1)
perf: flat views 15, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 65 ms = app code (taps, posts) 7 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (3 views), other 55 ms
perf: 13 frames, main thread stalls 3 over 16.7 ms, 2 over 50 ms, longest 587.7 ms, runtime work 167 us avg, 726 us max | so far 1 s drawing, 3 stalls, 2 over 50 ms, longest 587.7 ms, work max 726 us
perf: warmed 119 view classes in 9 ms (background)
perf: 53 frames, main thread stalls 6 over 16.7 ms, 0 over 50 ms, longest 38.6 ms, runtime work 83 us avg, 202 us max | so far 2 s drawing, 9 stalls, 2 over 50 ms, longest 587.7 ms, work max 726 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.8 ms, runtime work 88 us avg, 500 us max | so far 3 s drawing, 10 stalls, 2 over 50 ms, longest 587.7 ms, work max 726 us
perf: 56 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 31.9 ms, runtime work 87 us avg, 162 us max | so far 4 s drawing, 13 stalls, 2 over 50 ms, longest 587.7 ms, work max 726 us
perf: warmed fallback fonts in 915 ms (background), each ms: 117 165 18 17 3 82 1 5 10 12 8 3 2 12 5 6 11 0
perf: text input warmed in 132 ms
perf: stall 140 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 139 ms
perf: 52 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 140.3 ms, runtime work 83 us avg, 250 us max | so far 5 s drawing, 14 stalls, 3 over 50 ms, longest 587.7 ms, work max 726 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.3 ms, runtime work 95 us avg, 734 us max | so far 6 s drawing, 14 stalls, 3 over 50 ms, longest 587.7 ms, work max 734 us
perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 17.5 ms, runtime work 95 us avg, 714 us max | so far 7 s drawing, 16 stalls, 3 over 50 ms, longest 587.7 ms, work max 734 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.8 ms, runtime work 89 us avg, 350 us max | so far 8 s drawing, 17 stalls, 3 over 50 ms, longest 587.7 ms, work max 734 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.5 ms, runtime work 80 us avg, 201 us max | so far 9 s drawing, 18 stalls, 3 over 50 ms, longest 587.7 ms, work max 734 us
perf: 57 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 43.9 ms, runtime work 93 us avg, 261 us max | so far 10 s drawing, 21 stalls, 3 over 50 ms, longest 587.7 ms, work max 734 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.5 ms, runtime work 74 us avg, 197 us max | so far 11 s drawing, 21 stalls, 3 over 50 ms, longest 587.7 ms, work max 734 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.2 ms, runtime work 96 us avg, 1322 us max | so far 12 s drawing, 21 stalls, 3 over 50 ms, longest 587.7 ms, work max 1322 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.1 ms, runtime work 72 us avg, 245 us max | so far 13 s drawing, 21 stalls, 3 over 50 ms, longest 587.7 ms, work max 1322 us
perf: startup at 15 s (ms after main): app delegate 104, didFinishLaunching 594, native libraries 618, droid start 931, Application made 933, providers 950, Application.onCreate 966, window 979, FileDatabaseSelectActivity resumed 1386, FileDatabaseSelectActivity.onCreate 1387, text input warmed 6128
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.2 ms, runtime work 80 us avg, 301 us max | so far 14 s drawing, 22 stalls, 3 over 50 ms, longest 587.7 ms, work max 1322 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.5 ms, runtime work 84 us avg, 434 us max | so far 15 s drawing, 23 stalls, 3 over 50 ms, longest 587.7 ms, work max 1322 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.6 ms, runtime work 80 us avg, 227 us max | so far 16 s drawing, 23 stalls, 3 over 50 ms, longest 587.7 ms, work max 1322 us
perf: stall 69 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 58 ms (1 views), other 11 ms
perf: 56 frames, main thread stalls 4 over 16.7 ms, 1 over 50 ms, longest 69.9 ms, runtime work 94 us avg, 208 us max | so far 17 s drawing, 27 stalls, 4 over 50 ms, longest 587.7 ms, work max 1322 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.1 ms, runtime work 85 us avg, 155 us max | so far 18 s drawing, 27 stalls, 4 over 50 ms, longest 587.7 ms, work max 1322 us
perf: 57 frames, main thread stalls 6 over 16.7 ms, 0 over 50 ms, longest 23.7 ms, runtime work 100 us avg, 379 us max | so far 19 s drawing, 33 stalls, 4 over 50 ms, longest 587.7 ms, work max 1322 us
perf: stall 60 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 59 ms
perf: 52 frames, main thread stalls 8 over 16.7 ms, 1 over 50 ms, longest 60.2 ms, runtime work 105 us avg, 425 us max | so far 20 s drawing, 41 stalls, 5 over 50 ms, longest 587.7 ms, work max 1322 us
perf: 56 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 30.7 ms, runtime work 94 us avg, 736 us max | so far 21 s drawing, 45 stalls, 5 over 50 ms, longest 587.7 ms, work max 1322 us
perf: 57 frames, main thread stalls 7 over 16.7 ms, 0 over 50 ms, longest 21.9 ms, runtime work 153 us avg, 1988 us max | so far 22 s drawing, 52 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.4 ms, runtime work 96 us avg, 289 us max | so far 23 s drawing, 53 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.9 ms, runtime work 131 us avg, 926 us max | so far 24 s drawing, 53 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 55 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 47.2 ms, runtime work 115 us avg, 566 us max | so far 25 s drawing, 57 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 58 frames, main thread stalls 7 over 16.7 ms, 0 over 50 ms, longest 32.2 ms, runtime work 103 us avg, 242 us max | so far 26 s drawing, 64 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 57 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 19.9 ms, runtime work 99 us avg, 614 us max | so far 27 s drawing, 66 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.0 ms, runtime work 89 us avg, 172 us max | so far 28 s drawing, 66 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.3 ms, runtime work 89 us avg, 260 us max | so far 29 s drawing, 66 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.0 ms, runtime work 98 us avg, 436 us max | so far 30 s drawing, 66 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.9 ms, runtime work 77 us avg, 223 us max | so far 31 s drawing, 67 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.7 ms, runtime work 82 us avg, 168 us max | so far 32 s drawing, 67 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.8 ms, runtime work 88 us avg, 412 us max | so far 33 s drawing, 67 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.6 ms, runtime work 83 us avg, 198 us max | so far 34 s drawing, 67 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.0 ms, runtime work 82 us avg, 162 us max | so far 35 s drawing, 67 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.2 ms, runtime work 71 us avg, 189 us max | so far 36 s drawing, 67 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.3 ms, runtime work 83 us avg, 189 us max | so far 37 s drawing, 67 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.1 ms, runtime work 75 us avg, 314 us max | so far 38 s drawing, 67 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.2 ms, runtime work 91 us avg, 376 us max | so far 39 s drawing, 67 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.1 ms, runtime work 72 us avg, 202 us max | so far 40 s drawing, 68 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.3 ms, runtime work 73 us avg, 149 us max | so far 41 s drawing, 68 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 59 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 19.9 ms, runtime work 70 us avg, 192 us max | so far 42 s drawing, 71 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 35.4 ms, runtime work 82 us avg, 162 us max | so far 43 s drawing, 73 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.0 ms, runtime work 87 us avg, 298 us max | so far 44 s drawing, 73 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 58 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 17.4 ms, runtime work 101 us avg, 228 us max | so far 45 s drawing, 76 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.7 ms, runtime work 71 us avg, 151 us max | so far 46 s drawing, 76 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.3 ms, runtime work 84 us avg, 195 us max | so far 47 s drawing, 76 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 24.7 ms, runtime work 93 us avg, 317 us max | so far 48 s drawing, 77 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.8 ms, runtime work 82 us avg, 232 us max | so far 49 s drawing, 77 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.9 ms, runtime work 91 us avg, 417 us max | so far 50 s drawing, 77 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.9 ms, runtime work 94 us avg, 577 us max | so far 51 s drawing, 78 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.7 ms, runtime work 78 us avg, 256 us max | so far 52 s drawing, 78 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.6 ms, runtime work 73 us avg, 139 us max | so far 53 s drawing, 78 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.4 ms, runtime work 94 us avg, 565 us max | so far 54 s drawing, 78 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 58 frames, main thread stalls 5 over 16.7 ms, 0 over 50 ms, longest 23.9 ms, runtime work 89 us avg, 348 us max | so far 55 s drawing, 83 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.2 ms, runtime work 86 us avg, 213 us max | so far 56 s drawing, 84 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
perf: 57 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 37.5 ms, runtime work 77 us avg, 155 us max | so far 57 s drawing, 86 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
## last lines of the app's output
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:213)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:05:36.492 yKeePassDX[22888:70421] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:1446316080)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:05:36.499 yKeePassDX[22888:70421] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:05:36.591 yKeePassDX[22888:69938] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.9 ms, runtime work 91 us avg, 417 us max | so far 50 s drawing, 77 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:37.592 yKeePassDX[22888:69938] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.9 ms, runtime work 94 us avg, 577 us max | so far 51 s drawing, 78 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:38.592 yKeePassDX[22888:69938] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.7 ms, runtime work 78 us avg, 256 us max | so far 52 s drawing, 78 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:39.606 yKeePassDX[22888:69938] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.6 ms, runtime work 73 us avg, 139 us max | so far 53 s drawing, 78 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:40.609 yKeePassDX[22888:69938] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.4 ms, runtime work 94 us avg, 565 us max | so far 54 s drawing, 78 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:41.616 yKeePassDX[22888:69938] perf: 58 frames, main thread stalls 5 over 16.7 ms, 0 over 50 ms, longest 23.9 ms, runtime work 89 us avg, 348 us max | so far 55 s drawing, 83 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:42.617 yKeePassDX[22888:69938] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.2 ms, runtime work 86 us avg, 213 us max | so far 56 s drawing, 84 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:43.621 yKeePassDX[22888:69938] perf: 57 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 37.5 ms, runtime work 77 us avg, 155 us max | so far 57 s drawing, 86 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:44.624 yKeePassDX[22888:69938] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.5 ms, runtime work 101 us avg, 661 us max | so far 58 s drawing, 87 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:45.625 yKeePassDX[22888:69938] perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 17.7 ms, runtime work 121 us avg, 1221 us max | so far 59 s drawing, 89 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:46.625 yKeePassDX[22888:69938] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.0 ms, runtime work 89 us avg, 210 us max | so far 60 s drawing, 89 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:47.626 yKeePassDX[22888:69938] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.3 ms, runtime work 87 us avg, 248 us max | so far 61 s drawing, 89 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:48.631 yKeePassDX[22888:69938] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.9 ms, runtime work 95 us avg, 226 us max | so far 62 s drawing, 90 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:49.638 yKeePassDX[22888:69938] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.4 ms, runtime work 81 us avg, 156 us max | so far 63 s drawing, 90 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:50.642 yKeePassDX[22888:69938] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 23.3 ms, runtime work 94 us avg, 286 us max | so far 64 s drawing, 91 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:51.654 yKeePassDX[22888:69938] perf: 56 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 45.5 ms, runtime work 81 us avg, 169 us max | so far 65 s drawing, 92 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:52.656 yKeePassDX[22888:69938] perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 42.2 ms, runtime work 92 us avg, 448 us max | so far 66 s drawing, 93 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:53.659 yKeePassDX[22888:69938] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.2 ms, runtime work 98 us avg, 212 us max | so far 67 s drawing, 94 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:54.664 yKeePassDX[22888:69938] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.0 ms, runtime work 80 us avg, 165 us max | so far 68 s drawing, 94 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:55.665 yKeePassDX[22888:69938] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.1 ms, runtime work 65 us avg, 116 us max | so far 69 s drawing, 94 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:05:36.275 Df yKeePassDX[22888:11132] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.9 ms, runtime work 91 us avg, 417 us max | so far 50 s drawing, 77 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:37.275 Df yKeePassDX[22888:11132] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.9 ms, runtime work 94 us avg, 577 us max | so far 51 s drawing, 78 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:38.276 Df yKeePassDX[22888:11132] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.7 ms, runtime work 78 us avg, 256 us max | so far 52 s drawing, 78 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:39.288 Df yKeePassDX[22888:11132] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.6 ms, runtime work 73 us avg, 139 us max | so far 53 s drawing, 78 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:40.292 Df yKeePassDX[22888:11132] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.4 ms, runtime work 94 us avg, 565 us max | so far 54 s drawing, 78 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:41.299 Df yKeePassDX[22888:11132] perf: 58 frames, main thread stalls 5 over 16.7 ms, 0 over 50 ms, longest 23.9 ms, runtime work 89 us avg, 348 us max | so far 55 s drawing, 83 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:42.300 Df yKeePassDX[22888:11132] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.2 ms, runtime work 86 us avg, 213 us max | so far 56 s drawing, 84 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:43.304 Df yKeePassDX[22888:11132] perf: 57 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 37.5 ms, runtime work 77 us avg, 155 us max | so far 57 s drawing, 86 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:44.308 Df yKeePassDX[22888:11132] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.5 ms, runtime work 101 us avg, 661 us max | so far 58 s drawing, 87 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:45.308 Df yKeePassDX[22888:11132] perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 17.7 ms, runtime work 121 us avg, 1221 us max | so far 59 s drawing, 89 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:46.308 Df yKeePassDX[22888:11132] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.0 ms, runtime work 89 us avg, 210 us max | so far 60 s drawing, 89 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:47.309 Df yKeePassDX[22888:11132] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.3 ms, runtime work 87 us avg, 248 us max | so far 61 s drawing, 89 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:48.314 Df yKeePassDX[22888:11132] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.9 ms, runtime work 95 us avg, 226 us max | so far 62 s drawing, 90 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:49.322 Df yKeePassDX[22888:11132] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.4 ms, runtime work 81 us avg, 156 us max | so far 63 s drawing, 90 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:50.325 Df yKeePassDX[22888:11132] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 23.3 ms, runtime work 94 us avg, 286 us max | so far 64 s drawing, 91 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:51.337 Df yKeePassDX[22888:11132] perf: 56 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 45.5 ms, runtime work 81 us avg, 169 us max | so far 65 s drawing, 92 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:52.339 Df yKeePassDX[22888:11132] perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 42.2 ms, runtime work 92 us avg, 448 us max | so far 66 s drawing, 93 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:53.342 Df yKeePassDX[22888:11132] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.2 ms, runtime work 98 us avg, 212 us max | so far 67 s drawing, 94 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:54.348 Df yKeePassDX[22888:11132] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.0 ms, runtime work 80 us avg, 165 us max | so far 68 s drawing, 94 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
2026-12-29 12:05:55.348 Df yKeePassDX[22888:11132] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.1 ms, runtime work 65 us avg, 116 us max | so far 69 s drawing, 94 stalls, 5 over 50 ms, longest 587.7 ms, work max 1988 us
## where the time went
+0s start
+15s signed
+23s booted, home screen up
+25s installed
+28s launched
+69s watched 15s
+69s input tool ready
+97s steps done
+165s recording turned into GIF and contact sheet
+174s logs read, done
