SUMMARY: PASS. launched, still running, crash reports 0, steps 2 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.ykeepassdx (yKeePassDX)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.ykeepassdx: 4967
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
fps: median 39, p10 20, best 41 over 7 seconds of motion (377 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:20: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:21: D/com.kunzisoft.keepass.utils.DexUtil: Failed to check for DeX mode; likely not Samsung device: java.lang.NoSuchFieldException: SEM_DESKTOP_MODE_ENABLED   [x2 similar]
sim-console.log:23: D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.   [x2 similar]
sim-console.log:24: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:47: objc[4967]: Class UIAccessibilityLoaderWebShared is implemented in both /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.vzlRps/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x11d9b4310) and /private/var/run/com.apple.security.cryptex
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:4: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:7: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x3 similar]
sim-applog.log:8: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:11: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x6 similar]
sim-applog.log:12: [com.apple.runningboard:process] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:22: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:23: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:24: [com.apple.FrontBoard:SceneExtension] <compose failure [shared UUID]>   [x43 similar]
sim-applog.log:27: [com.apple.FrontBoard:Common] <compose failure [shared UUID]>   [x8 similar]
sim-applog.log:33: [com.apple.runningboard:general] <compose failure [shared UUID]>
sim-applog.log:70: [com.apple.dt.xctest:Default] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:75: [com.apple.app_launch_measurement:ApplicationLaunch] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:76: [com.apple.UIKit:UIScreen] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:78: [com.apple.Accessibility:AXSupportCommon] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:85: [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>   [x55 similar]
sim-applog.log:88: [com.apple.UIKit:HomeAffordanceObservation] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:89: [com.apple.BacklightServices:scenes] <compose failure [shared UUID]>   [x2 similar]
... and 26 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 4.5 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image AppCompatImageButton#ffffffff -> ic_arrow_back_white_24dp.png
perf: image AppCompatImageButton#ffffffff -> ic_info_white_24dp.png
perf: image AppCompatImageView#ffffffff -> ic_safety_check_off_white_24dp.png
perf: first text measure on the main thread 1 ms
perf: image image -> ic_settings_white_24dp.png
perf: image image -> ic_help_white_24dp.png
perf: image image -> ic_database_plus_white_24dp.png
perf: image image -> ic_folder_white_24dp.png
perf: warmed the main font in 458 ms (background, from main())
perf: first frame 6676 ms after launch, 1246 ms after main()
perf: startup (ms after main): app delegate 61, didFinishLaunching 358, native libraries 375, droid start 699, Application made 701, providers 721, Application.onCreate 738, window 755, FileDatabaseSelectActivity resumed 1048, FileDatabaseSelectActivity.onCreate 1048, first frame 1246
perf: stall 377 ms = app code (taps, posts) 191 ms (inflating 90 ms, 6 layouts), frame pass 0 ms (measure+layout 4 ms), drawing 144 ms (24 views), other 40 ms
perf:   by view class (own ms x calls): RecyclerView 22 ms (measure 0.0 x2, layout 0.0 x1, create 21.8 x1, attach 0.5 x1); MaterialButton 19 ms (measure 1.8 x4, layout 0.3 x2, create 16.6 x2, attach 0.3 x2); ToolbarSpecial 18 ms (create 18.7 x1, attach 0.1 x1); ConstraintLayout 11 ms (measure 0.5 x4, layout 0.0 x2, create 11.0 x2, attach 0.1 x2); MaterialTextView 5 ms (measure 0.1 x4, layout 0.0 x2, create 5.1 x4, attach 0.4 x4); AppBarLayout 4 ms (measure 0.0 x2, layout 0.0 x1, create 3.0 x1, attach 1.1 x1); CollapsingToolbarLayout 3 ms (measure 0.1 x2, layout 0.2 x1, create 2.4 x1, attach 0.7 x1); MaterialToolbar 2 ms (measure 0.0 x2, layout 0.0 x1, create 1.9 x1, attach 0.2 x1)
perf: flat views 15, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 85 ms = app code (taps, posts) 7 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (3 views), other 76 ms
perf: 27 frames, main thread stalls 3 over 16.7 ms, 2 over 50 ms, longest 377.1 ms, runtime work 133 us avg, 688 us max | so far 1 s drawing, 3 stalls, 2 over 50 ms, longest 377.1 ms, work max 688 us
perf: warmed 119 view classes in 84 ms (background)
perf: 58 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 33.7 ms, runtime work 79 us avg, 218 us max | so far 2 s drawing, 6 stalls, 2 over 50 ms, longest 377.1 ms, work max 688 us
perf: 56 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.4 ms, runtime work 89 us avg, 257 us max | so far 3 s drawing, 7 stalls, 2 over 50 ms, longest 377.1 ms, work max 688 us
perf: 55 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 35.6 ms, runtime work 98 us avg, 1054 us max | so far 4 s drawing, 11 stalls, 2 over 50 ms, longest 377.1 ms, work max 1054 us
perf: warmed fallback fonts in 791 ms (background), each ms: 205 119 8 17 10 10 0 2 3 8 0 1 2 1 0 0 0 0
perf: text input warmed in 128 ms
perf: stall 134 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 134 ms
perf: 51 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 134.7 ms, runtime work 76 us avg, 149 us max | so far 5 s drawing, 13 stalls, 3 over 50 ms, longest 377.1 ms, work max 1054 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.9 ms, runtime work 90 us avg, 262 us max | so far 6 s drawing, 13 stalls, 3 over 50 ms, longest 377.1 ms, work max 1054 us
perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 45 ms (1 views), other 4 ms
perf: 57 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 50.3 ms, runtime work 85 us avg, 178 us max | so far 7 s drawing, 15 stalls, 4 over 50 ms, longest 377.1 ms, work max 1054 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.2 ms, runtime work 89 us avg, 204 us max | so far 8 s drawing, 16 stalls, 4 over 50 ms, longest 377.1 ms, work max 1054 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.7 ms, runtime work 86 us avg, 172 us max | so far 9 s drawing, 16 stalls, 4 over 50 ms, longest 377.1 ms, work max 1054 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.9 ms, runtime work 92 us avg, 595 us max | so far 10 s drawing, 17 stalls, 4 over 50 ms, longest 377.1 ms, work max 1054 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.5 ms, runtime work 88 us avg, 211 us max | so far 11 s drawing, 17 stalls, 4 over 50 ms, longest 377.1 ms, work max 1054 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.7 ms, runtime work 85 us avg, 176 us max | so far 12 s drawing, 17 stalls, 4 over 50 ms, longest 377.1 ms, work max 1054 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.6 ms, runtime work 78 us avg, 181 us max | so far 13 s drawing, 17 stalls, 4 over 50 ms, longest 377.1 ms, work max 1054 us
perf: 58 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 18.3 ms, runtime work 84 us avg, 165 us max | so far 14 s drawing, 20 stalls, 4 over 50 ms, longest 377.1 ms, work max 1054 us
perf: startup at 15 s (ms after main): app delegate 61, didFinishLaunching 358, native libraries 375, droid start 699, Application made 701, providers 721, Application.onCreate 738, window 755, FileDatabaseSelectActivity resumed 1048, FileDatabaseSelectActivity.onCreate 1048, text input warmed 5893
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.8 ms, runtime work 75 us avg, 465 us max | so far 15 s drawing, 20 stalls, 4 over 50 ms, longest 377.1 ms, work max 1054 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.9 ms, runtime work 72 us avg, 190 us max | so far 16 s drawing, 20 stalls, 4 over 50 ms, longest 377.1 ms, work max 1054 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.4 ms, runtime work 89 us avg, 1349 us max | so far 17 s drawing, 20 stalls, 4 over 50 ms, longest 377.1 ms, work max 1349 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 32.0 ms, runtime work 64 us avg, 193 us max | so far 18 s drawing, 21 stalls, 4 over 50 ms, longest 377.1 ms, work max 1349 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.0 ms, runtime work 66 us avg, 117 us max | so far 19 s drawing, 21 stalls, 4 over 50 ms, longest 377.1 ms, work max 1349 us
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 36.7 ms, runtime work 75 us avg, 134 us max | so far 20 s drawing, 22 stalls, 4 over 50 ms, longest 377.1 ms, work max 1349 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 17.1 ms, runtime work 95 us avg, 236 us max | so far 21 s drawing, 24 stalls, 4 over 50 ms, longest 377.1 ms, work max 1349 us
perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 17.0 ms, runtime work 89 us avg, 214 us max | so far 22 s drawing, 26 stalls, 4 over 50 ms, longest 377.1 ms, work max 1349 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 20.1 ms, runtime work 108 us avg, 302 us max | so far 23 s drawing, 28 stalls, 4 over 50 ms, longest 377.1 ms, work max 1349 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.6 ms, runtime work 85 us avg, 227 us max | so far 24 s drawing, 29 stalls, 4 over 50 ms, longest 377.1 ms, work max 1349 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.1 ms, runtime work 87 us avg, 200 us max | so far 25 s drawing, 30 stalls, 4 over 50 ms, longest 377.1 ms, work max 1349 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.8 ms, runtime work 77 us avg, 163 us max | so far 26 s drawing, 30 stalls, 4 over 50 ms, longest 377.1 ms, work max 1349 us
perf: 57 frames, main thread stalls 6 over 16.7 ms, 0 over 50 ms, longest 36.7 ms, runtime work 78 us avg, 287 us max | so far 27 s drawing, 36 stalls, 4 over 50 ms, longest 377.1 ms, work max 1349 us
perf: 57 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 45.7 ms, runtime work 97 us avg, 252 us max | so far 28 s drawing, 39 stalls, 4 over 50 ms, longest 377.1 ms, work max 1349 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.9 ms, runtime work 89 us avg, 214 us max | so far 29 s drawing, 40 stalls, 4 over 50 ms, longest 377.1 ms, work max 1349 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.7 ms, runtime work 93 us avg, 200 us max | so far 30 s drawing, 41 stalls, 4 over 50 ms, longest 377.1 ms, work max 1349 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.9 ms, runtime work 90 us avg, 228 us max | so far 31 s drawing, 42 stalls, 4 over 50 ms, longest 377.1 ms, work max 1349 us
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 35.1 ms, runtime work 85 us avg, 157 us max | so far 32 s drawing, 43 stalls, 4 over 50 ms, longest 377.1 ms, work max 1349 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.3 ms, runtime work 91 us avg, 230 us max | so far 33 s drawing, 43 stalls, 4 over 50 ms, longest 377.1 ms, work max 1349 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.0 ms, runtime work 106 us avg, 1236 us max | so far 34 s drawing, 43 stalls, 4 over 50 ms, longest 377.1 ms, work max 1349 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.4 ms, runtime work 88 us avg, 181 us max | so far 35 s drawing, 44 stalls, 4 over 50 ms, longest 377.1 ms, work max 1349 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.1 ms, runtime work 141 us avg, 2907 us max | so far 36 s drawing, 44 stalls, 4 over 50 ms, longest 377.1 ms, work max 2907 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.4 ms, runtime work 96 us avg, 890 us max | so far 37 s drawing, 44 stalls, 4 over 50 ms, longest 377.1 ms, work max 2907 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.7 ms, runtime work 88 us avg, 227 us max | so far 38 s drawing, 44 stalls, 4 over 50 ms, longest 377.1 ms, work max 2907 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.1 ms, runtime work 88 us avg, 187 us max | so far 39 s drawing, 45 stalls, 4 over 50 ms, longest 377.1 ms, work max 2907 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.2 ms, runtime work 86 us avg, 311 us max | so far 40 s drawing, 45 stalls, 4 over 50 ms, longest 377.1 ms, work max 2907 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.1 ms, runtime work 76 us avg, 158 us max | so far 41 s drawing, 45 stalls, 4 over 50 ms, longest 377.1 ms, work max 2907 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 29.5 ms, runtime work 91 us avg, 212 us max | so far 42 s drawing, 46 stalls, 4 over 50 ms, longest 377.1 ms, work max 2907 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.4 ms, runtime work 105 us avg, 784 us max | so far 43 s drawing, 46 stalls, 4 over 50 ms, longest 377.1 ms, work max 2907 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.5 ms, runtime work 87 us avg, 262 us max | so far 44 s drawing, 46 stalls, 4 over 50 ms, longest 377.1 ms, work max 2907 us
perf: 57 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 29.9 ms, runtime work 96 us avg, 293 us max | so far 45 s drawing, 49 stalls, 4 over 50 ms, longest 377.1 ms, work max 2907 us
perf: stall 92 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 10 ms), drawing 0 ms (0 views), other 92 ms
perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 3 ms (1 views), other 48 ms
perf: 45 frames, main thread stalls 9 over 16.7 ms, 2 over 50 ms, longest 92.4 ms, runtime work 106 us avg, 282 us max | so far 46 s drawing, 58 stalls, 6 over 50 ms, longest 377.1 ms, work max 2907 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.0 ms, runtime work 89 us avg, 233 us max | so far 47 s drawing, 58 stalls, 6 over 50 ms, longest 377.1 ms, work max 2907 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.7 ms, runtime work 90 us avg, 289 us max | so far 48 s drawing, 58 stalls, 6 over 50 ms, longest 377.1 ms, work max 2907 us
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 26.9 ms, runtime work 86 us avg, 337 us max | so far 49 s drawing, 59 stalls, 6 over 50 ms, longest 377.1 ms, work max 2907 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.8 ms, runtime work 102 us avg, 488 us max | so far 50 s drawing, 59 stalls, 6 over 50 ms, longest 377.1 ms, work max 2907 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.9 ms, runtime work 85 us avg, 226 us max | so far 51 s drawing, 60 stalls, 6 over 50 ms, longest 377.1 ms, work max 2907 us
perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 17.3 ms, runtime work 92 us avg, 355 us max | so far 52 s drawing, 62 stalls, 6 over 50 ms, longest 377.1 ms, work max 2907 us
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 34.8 ms, runtime work 95 us avg, 296 us max | so far 53 s drawing, 63 stalls, 6 over 50 ms, longest 377.1 ms, work max 2907 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.4 ms, runtime work 88 us avg, 182 us max | so far 54 s drawing, 63 stalls, 6 over 50 ms, longest 377.1 ms, work max 2907 us
perf: stall 87 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 57 ms), drawing 0 ms (1 views), other 86 ms
perf:   by view class (own ms x calls): LinearLayout 53 ms (measure 0.0 x2, layout 53.3 x2); ConstraintLayout 1 ms (measure 1.1 x2, layout 0.2 x2)
## last lines of the app's output
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:213)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:33:22.262 yKeePassDX[4967:273191] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 12:33:22.608 yKeePassDX[4967:272939] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.8 ms, runtime work 102 us avg, 488 us max | so far 50 s drawing, 59 stalls, 6 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:23.614 yKeePassDX[4967:272939] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.9 ms, runtime work 85 us avg, 226 us max | so far 51 s drawing, 60 stalls, 6 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:24.620 yKeePassDX[4967:272939] perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 17.3 ms, runtime work 92 us avg, 355 us max | so far 52 s drawing, 62 stalls, 6 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:25.622 yKeePassDX[4967:272939] perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 34.8 ms, runtime work 95 us avg, 296 us max | so far 53 s drawing, 63 stalls, 6 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:26.623 yKeePassDX[4967:272939] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.4 ms, runtime work 88 us avg, 182 us max | so far 54 s drawing, 63 stalls, 6 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:27.380 yKeePassDX[4967:272939] lab-rotate: asked for 2 portrait
2026-12-29 12:33:27.494 yKeePassDX[4967:272939] droid: content frame 0,62 402x778 of 402x874 points
2026-12-29 12:33:27.512 yKeePassDX[4967:272939] perf: stall 87 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 57 ms), drawing 0 ms (1 views), other 86 ms
2026-12-29 12:33:27.513 yKeePassDX[4967:272939] perf:   by view class (own ms x calls): LinearLayout 53 ms (measure 0.0 x2, layout 53.3 x2); ConstraintLayout 1 ms (measure 1.1 x2, layout 0.2 x2)
2026-12-29 12:33:27.513 yKeePassDX[4967:272939] perf: flat views 15, turned real: children 2, touches 0, fade or turn 0, moving 2, overlap 0, used directly 0
2026-12-29 12:33:27.630 yKeePassDX[4967:272939] perf: 51 frames, main thread stalls 6 over 16.7 ms, 1 over 50 ms, longest 87.3 ms, runtime work 103 us avg, 288 us max | so far 55 s drawing, 69 stalls, 7 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:28.304 yKeePassDX[4967:272939] perf: stall 60 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 55 ms (1 views), other 5 ms
2026-12-29 12:33:28.636 yKeePassDX[4967:272939] perf: 46 frames, main thread stalls 12 over 16.7 ms, 1 over 50 ms, longest 60.9 ms, runtime work 152 us avg, 1261 us max | so far 56 s drawing, 81 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:29.636 yKeePassDX[4967:272939] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.5 ms, runtime work 101 us avg, 380 us max | so far 57 s drawing, 81 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:30.639 yKeePassDX[4967:272939] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.2 ms, runtime work 89 us avg, 222 us max | so far 58 s drawing, 81 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:31.642 yKeePassDX[4967:272939] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 21.1 ms, runtime work 102 us avg, 297 us max | so far 59 s drawing, 82 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:32.648 yKeePassDX[4967:272939] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.3 ms, runtime work 80 us avg, 155 us max | so far 60 s drawing, 82 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:33.651 yKeePassDX[4967:272939] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.2 ms, runtime work 89 us avg, 232 us max | so far 61 s drawing, 82 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:34.654 yKeePassDX[4967:272939] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.8 ms, runtime work 88 us avg, 219 us max | so far 62 s drawing, 83 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:35.654 yKeePassDX[4967:272939] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 41.9 ms, runtime work 95 us avg, 478 us max | so far 63 s drawing, 84 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:36.659 yKeePassDX[4967:272939] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.8 ms, runtime work 79 us avg, 195 us max | so far 64 s drawing, 85 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:37.659 yKeePassDX[4967:272939] perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 22.1 ms, runtime work 86 us avg, 169 us max | so far 65 s drawing, 87 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:38.674 yKeePassDX[4967:272939] perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.1 ms, runtime work 83 us avg, 298 us max | so far 66 s drawing, 88 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:39.677 yKeePassDX[4967:272939] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.4 ms, runtime work 87 us avg, 226 us max | so far 67 s drawing, 88 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:40.680 yKeePassDX[4967:272939] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.4 ms, runtime work 86 us avg, 386 us max | so far 68 s drawing, 88 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:41.688 yKeePassDX[4967:272939] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.3 ms, runtime work 101 us avg, 462 us max | so far 69 s drawing, 88 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:42.690 yKeePassDX[4967:272939] perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 36.7 ms, runtime work 94 us avg, 226 us max | so far 70 s drawing, 89 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:43.690 yKeePassDX[4967:272939] perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 17.0 ms, runtime work 106 us avg, 1394 us max | so far 71 s drawing, 91 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:44.700 yKeePassDX[4967:272939] perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 17.0 ms, runtime work 104 us avg, 374 us max | so far 72 s drawing, 93 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:45.712 yKeePassDX[4967:272939] perf: 59 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 17.7 ms, runtime work 99 us avg, 400 us max | so far 73 s drawing, 96 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:46.719 yKeePassDX[4967:272939] perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 18.0 ms, runtime work 99 us avg, 387 us max | so far 74 s drawing, 98 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:47.542 yKeePassDX[4967:272939] perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 49 ms
2026-12-29 12:33:47.725 yKeePassDX[4967:272939] perf: 56 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 50.6 ms, runtime work 98 us avg, 209 us max | so far 75 s drawing, 99 stalls, 9 over 50 ms, longest 377.1 ms, work max 2907 us
## app's system log (last lines, full in sim-applog.log)
2026-12-29 12:33:27.245 Df yKeePassDX[4967:42a2b] [com.apple.UIKit:KeyboardScene] <compose failure [shared UUID]>
2026-12-29 12:33:27.245 Df yKeePassDX[4967:42a2b] [com.apple.UIKit:AppLifecycle] <compose failure [shared UUID]>
2026-12-29 12:33:27.314 Df yKeePassDX[4967:42a2b] perf: 51 frames, main thread stalls 6 over 16.7 ms, 1 over 50 ms, longest 87.3 ms, runtime work 103 us avg, 288 us max | so far 55 s drawing, 69 stalls, 7 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:27.987 Df yKeePassDX[4967:42a2b] perf: stall 60 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 55 ms (1 views), other 5 ms
2026-12-29 12:33:28.319 Df yKeePassDX[4967:42a2b] perf: 46 frames, main thread stalls 12 over 16.7 ms, 1 over 50 ms, longest 60.9 ms, runtime work 152 us avg, 1261 us max | so far 56 s drawing, 81 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:29.319 Df yKeePassDX[4967:42a2b] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.5 ms, runtime work 101 us avg, 380 us max | so far 57 s drawing, 81 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:30.322 Df yKeePassDX[4967:42a2b] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.2 ms, runtime work 89 us avg, 222 us max | so far 58 s drawing, 81 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:31.325 Df yKeePassDX[4967:42a2b] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 21.1 ms, runtime work 102 us avg, 297 us max | so far 59 s drawing, 82 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:32.331 Df yKeePassDX[4967:42a2b] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.3 ms, runtime work 80 us avg, 155 us max | so far 60 s drawing, 82 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:33.335 Df yKeePassDX[4967:42a2b] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.2 ms, runtime work 89 us avg, 232 us max | so far 61 s drawing, 82 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:34.337 Df yKeePassDX[4967:42a2b] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.8 ms, runtime work 88 us avg, 219 us max | so far 62 s drawing, 83 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:35.337 Df yKeePassDX[4967:42a2b] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 41.9 ms, runtime work 95 us avg, 478 us max | so far 63 s drawing, 84 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:36.342 Df yKeePassDX[4967:42a2b] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.8 ms, runtime work 79 us avg, 195 us max | so far 64 s drawing, 85 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:37.342 Df yKeePassDX[4967:42a2b] perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 22.1 ms, runtime work 86 us avg, 169 us max | so far 65 s drawing, 87 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:38.357 Df yKeePassDX[4967:42a2b] perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.1 ms, runtime work 83 us avg, 298 us max | so far 66 s drawing, 88 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:39.361 Df yKeePassDX[4967:42a2b] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.4 ms, runtime work 87 us avg, 226 us max | so far 67 s drawing, 88 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:40.363 Df yKeePassDX[4967:42a2b] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.4 ms, runtime work 86 us avg, 386 us max | so far 68 s drawing, 88 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:41.371 Df yKeePassDX[4967:42a2b] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.3 ms, runtime work 101 us avg, 462 us max | so far 69 s drawing, 88 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:42.373 Df yKeePassDX[4967:42a2b] perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 36.7 ms, runtime work 94 us avg, 226 us max | so far 70 s drawing, 89 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:43.373 Df yKeePassDX[4967:42a2b] perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 17.0 ms, runtime work 106 us avg, 1394 us max | so far 71 s drawing, 91 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:44.383 Df yKeePassDX[4967:42a2b] perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 17.0 ms, runtime work 104 us avg, 374 us max | so far 72 s drawing, 93 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:45.395 Df yKeePassDX[4967:42a2b] perf: 59 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 17.7 ms, runtime work 99 us avg, 400 us max | so far 73 s drawing, 96 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:46.402 Df yKeePassDX[4967:42a2b] perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 18.0 ms, runtime work 99 us avg, 387 us max | so far 74 s drawing, 98 stalls, 8 over 50 ms, longest 377.1 ms, work max 2907 us
2026-12-29 12:33:47.225 Df yKeePassDX[4967:42a2b] perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 49 ms
2026-12-29 12:33:47.408 Df yKeePassDX[4967:42a2b] perf: 56 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 50.6 ms, runtime work 98 us avg, 209 us max | so far 75 s drawing, 99 stalls, 9 over 50 ms, longest 377.1 ms, work max 2907 us
## where the time went
+0s start
+5s signed
+11s booted, home screen up
+13s installed
+16s launched
+45s watched 15s
+45s input tool ready
+88s steps done
+163s recording turned into GIF and contact sheet
+174s logs read, done
