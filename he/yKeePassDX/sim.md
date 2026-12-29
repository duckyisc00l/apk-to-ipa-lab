SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.ykeepassdx (yKeePassDX)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
app launched with: -AppleLanguages (he) -AppleLocale he_IL
com.duckyisc00l.ykeepassdx: 75052
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot main
ui main: KeePassDX | אודות | העדפות | KeePass | DX | צור כספת חדשה | פתח כספת קיימת
after the steps: still running
fps: median 39, p10 11, best 40 over 7 seconds of motion (379 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:24: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:25: D/com.kunzisoft.keepass.utils.DexUtil: Failed to check for DeX mode; likely not Samsung device: java.lang.NoSuchFieldException: SEM_DESKTOP_MODE_ENABLED   [x2 similar]
sim-console.log:27: D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.   [x2 similar]
sim-console.log:28: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:48: objc[75052]: Class UIAccessibilityLoaderWebShared is implemented in both /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.vzlRps/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x11a198310) and /private/var/run/com.apple.security.crypte
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x8 similar]
sim-applog.log:4: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:7: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x3 similar]
sim-applog.log:9: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:12: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x5 similar]
sim-applog.log:13: [com.apple.runningboard:process] <compose failure [shared UUID]>
sim-applog.log:20: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:23: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:25: [com.apple.FrontBoard:SceneExtension] <compose failure [shared UUID]>   [x41 similar]
sim-applog.log:26: [com.apple.FrontBoard:Common] <compose failure [shared UUID]>   [x8 similar]
sim-applog.log:31: [com.apple.runningboard:general] <compose failure [shared UUID]>
sim-applog.log:72: [com.apple.dt.xctest:Default] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:77: [com.apple.app_launch_measurement:ApplicationLaunch] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:78: [com.apple.UIKit:UIScreen] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:80: [com.apple.Accessibility:AXSupportCommon] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:87: [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>   [x45 similar]
sim-applog.log:90: [com.apple.UIKit:HomeAffordanceObservation] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:91: [com.apple.BacklightServices:scenes] <compose failure [shared UUID]>   [x2 similar]
... and 24 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start -0 s, process start to main() 5.8 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image AppCompatImageButton#ffffffff -> ic_arrow_back_white_24dp.png
perf: image AppCompatImageButton#ffffffff -> ic_info_white_24dp.png
perf: image AppCompatImageView#ffffffff -> ic_safety_check_off_white_24dp.png
perf: first text measure on the main thread 9 ms
perf: image image -> ic_help_white_24dp.png
perf: image image -> ic_settings_white_24dp.png
perf: image image -> ic_database_plus_white_24dp.png
perf: image image -> ic_folder_white_24dp.png
perf: flat views 15, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 56 ms (background, from main())
perf: first frame 6538 ms after launch, 937 ms after main()
perf: startup (ms after main): app delegate 57, didFinishLaunching 336, native libraries 351, droid start 527, Application made 530, providers 541, Application.onCreate 551, window 562, FileDatabaseSelectActivity resumed 799, FileDatabaseSelectActivity.onCreate 800, first frame 937
perf: stall 295 ms = app code (taps, posts) 178 ms (inflating 78 ms, 6 layouts), frame pass 0 ms (measure+layout 13 ms), drawing 88 ms (24 views), other 28 ms
perf:   by view class (own ms x calls): MaterialButton 26 ms (measure 9.6 x4, layout 0.6 x2, create 15.9 x2, attach 0.4 x2); CollapsingToolbarLayout 19 ms (measure 0.1 x2, layout 0.1 x1, create 18.8 x1, attach 0.2 x1); ToolbarSpecial 18 ms (create 18.4 x1, attach 0.1 x1); ConstraintLayout 10 ms (measure 0.4 x4, layout 0.1 x2, create 10.0 x2, attach 0.0 x2); RecyclerView 3 ms (measure 0.0 x2, layout 0.0 x1, create 3.3 x1, attach 0.3 x1); AppBarLayout 2 ms (measure 0.0 x2, layout 0.0 x1, create 1.8 x1, attach 0.4 x1); CoordinatorLayout 2 ms (measure 0.0 x2, layout 1.2 x1, create 0.7 x1, attach 0.0 x1); MaterialTextView 2 ms (measure 0.1 x4, layout 0.0 x2, create 1.6 x4, attach 0.3 x4)
perf: stall 80 ms = app code (taps, posts) 11 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 68 ms
perf: 25 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 295.8 ms, runtime work 207 us avg, 2316 us max | so far 1 s drawing, 2 stalls, 2 over 50 ms, longest 295.8 ms, work max 2316 us
perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 55 ms
perf: warmed 119 view classes in 14 ms (background)
perf: 56 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 56.2 ms, runtime work 76 us avg, 208 us max | so far 2 s drawing, 4 stalls, 3 over 50 ms, longest 295.8 ms, work max 2316 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.8 ms, runtime work 64 us avg, 146 us max | so far 3 s drawing, 4 stalls, 3 over 50 ms, longest 295.8 ms, work max 2316 us
perf: warmed fallback fonts in 628 ms (background), each ms: 107 64 10 9 0 8 1 0 3 8 4 1 6 2 1 0 1 0
perf: 60 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.9 ms, runtime work 73 us avg, 180 us max | so far 4 s drawing, 5 stalls, 3 over 50 ms, longest 295.8 ms, work max 2316 us
perf: text input warmed in 87 ms
perf: stall 93 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 93 ms
perf: 53 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 93.2 ms, runtime work 70 us avg, 150 us max | so far 5 s drawing, 6 stalls, 4 over 50 ms, longest 295.8 ms, work max 2316 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.7 ms, runtime work 73 us avg, 160 us max | so far 6 s drawing, 6 stalls, 4 over 50 ms, longest 295.8 ms, work max 2316 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.9 ms, runtime work 66 us avg, 163 us max | so far 7 s drawing, 6 stalls, 4 over 50 ms, longest 295.8 ms, work max 2316 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.5 ms, runtime work 68 us avg, 196 us max | so far 8 s drawing, 6 stalls, 4 over 50 ms, longest 295.8 ms, work max 2316 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.8 ms, runtime work 71 us avg, 139 us max | so far 9 s drawing, 6 stalls, 4 over 50 ms, longest 295.8 ms, work max 2316 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.6 ms, runtime work 78 us avg, 160 us max | so far 10 s drawing, 6 stalls, 4 over 50 ms, longest 295.8 ms, work max 2316 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.9 ms, runtime work 72 us avg, 141 us max | so far 11 s drawing, 6 stalls, 4 over 50 ms, longest 295.8 ms, work max 2316 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.3 ms, runtime work 66 us avg, 180 us max | so far 12 s drawing, 6 stalls, 4 over 50 ms, longest 295.8 ms, work max 2316 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.8 ms, runtime work 72 us avg, 164 us max | so far 13 s drawing, 6 stalls, 4 over 50 ms, longest 295.8 ms, work max 2316 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.8 ms, runtime work 59 us avg, 138 us max | so far 14 s drawing, 6 stalls, 4 over 50 ms, longest 295.8 ms, work max 2316 us
perf: startup at 15 s (ms after main): app delegate 57, didFinishLaunching 336, native libraries 351, droid start 527, Application made 530, providers 541, Application.onCreate 551, window 562, FileDatabaseSelectActivity resumed 799, FileDatabaseSelectActivity.onCreate 800, text input warmed 5665
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.0 ms, runtime work 59 us avg, 151 us max | so far 15 s drawing, 6 stalls, 4 over 50 ms, longest 295.8 ms, work max 2316 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.6 ms, runtime work 56 us avg, 84 us max | so far 16 s drawing, 6 stalls, 4 over 50 ms, longest 295.8 ms, work max 2316 us
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 31.8 ms, runtime work 93 us avg, 385 us max | so far 17 s drawing, 7 stalls, 4 over 50 ms, longest 295.8 ms, work max 2316 us
perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 16.9 ms, runtime work 87 us avg, 199 us max | so far 18 s drawing, 9 stalls, 4 over 50 ms, longest 295.8 ms, work max 2316 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 20.0 ms, runtime work 78 us avg, 163 us max | so far 19 s drawing, 11 stalls, 4 over 50 ms, longest 295.8 ms, work max 2316 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.7 ms, runtime work 80 us avg, 199 us max | so far 20 s drawing, 12 stalls, 4 over 50 ms, longest 295.8 ms, work max 2316 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.9 ms, runtime work 84 us avg, 182 us max | so far 21 s drawing, 13 stalls, 4 over 50 ms, longest 295.8 ms, work max 2316 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.7 ms, runtime work 83 us avg, 181 us max | so far 22 s drawing, 13 stalls, 4 over 50 ms, longest 295.8 ms, work max 2316 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.2 ms, runtime work 93 us avg, 173 us max | so far 23 s drawing, 13 stalls, 4 over 50 ms, longest 295.8 ms, work max 2316 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.6 ms, runtime work 82 us avg, 232 us max | so far 24 s drawing, 13 stalls, 4 over 50 ms, longest 295.8 ms, work max 2316 us
perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 48 ms (1 views), other 4 ms
perf: 57 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 53.9 ms, runtime work 62 us avg, 107 us max | so far 25 s drawing, 14 stalls, 5 over 50 ms, longest 295.8 ms, work max 2316 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.6 ms, runtime work 67 us avg, 183 us max | so far 26 s drawing, 14 stalls, 5 over 50 ms, longest 295.8 ms, work max 2316 us
## last lines of the app's output
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:213)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:22:48.410 yKeePassDX[75052:202196] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:0)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.park(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.tryPark(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
2026-12-29 12:22:48.410 yKeePassDX[75052:202196] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 12:22:48.410 yKeePassDX[75052:202196] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:1446316080)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:22:48.411 yKeePassDX[75052:202196] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:213)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:2032)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:207)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:22:48.566 yKeePassDX[75052:202074] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.7 ms, runtime work 80 us avg, 199 us max | so far 20 s drawing, 12 stalls, 4 over 50 ms, longest 295.8 ms, work max 2316 us
2026-12-29 12:22:49.567 yKeePassDX[75052:202074] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.9 ms, runtime work 84 us avg, 182 us max | so far 21 s drawing, 13 stalls, 4 over 50 ms, longest 295.8 ms, work max 2316 us
2026-12-29 12:22:50.571 yKeePassDX[75052:202074] perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.7 ms, runtime work 83 us avg, 181 us max | so far 22 s drawing, 13 stalls, 4 over 50 ms, longest 295.8 ms, work max 2316 us
2026-12-29 12:22:51.572 yKeePassDX[75052:202074] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.2 ms, runtime work 93 us avg, 173 us max | so far 23 s drawing, 13 stalls, 4 over 50 ms, longest 295.8 ms, work max 2316 us
2026-12-29 12:22:52.574 yKeePassDX[75052:202074] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.6 ms, runtime work 82 us avg, 232 us max | so far 24 s drawing, 13 stalls, 4 over 50 ms, longest 295.8 ms, work max 2316 us
2026-12-29 12:22:53.097 yKeePassDX[75052:202074] perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 48 ms (1 views), other 4 ms
2026-12-29 12:22:53.583 yKeePassDX[75052:202074] perf: 57 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 53.9 ms, runtime work 62 us avg, 107 us max | so far 25 s drawing, 14 stalls, 5 over 50 ms, longest 295.8 ms, work max 2316 us
2026-12-29 12:22:54.586 yKeePassDX[75052:202074] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.6 ms, runtime work 67 us avg, 183 us max | so far 26 s drawing, 14 stalls, 5 over 50 ms, longest 295.8 ms, work max 2316 us
## app's system log (last lines, full in sim-applog.log)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
2026-12-29 12:22:48.093 Df yKeePassDX[75052:315d4] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 12:22:48.093 Df yKeePassDX[75052:315d4] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:1446316080)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:22:48.094 Df yKeePassDX[75052:315d4] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:213)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:2032)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:207)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:22:48.249 Df yKeePassDX[75052:3155a] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.7 ms, runtime work 80 us avg, 199 us max | so far 20 s drawing, 12 stalls, 4 over 50 ms, longest 295.8 ms, work max 2316 us
2026-12-29 12:22:49.251 Df yKeePassDX[75052:3155a] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.9 ms, runtime work 84 us avg, 182 us max | so far 21 s drawing, 13 stalls, 4 over 50 ms, longest 295.8 ms, work max 2316 us
2026-12-29 12:22:50.254 Df yKeePassDX[75052:3155a] perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.7 ms, runtime work 83 us avg, 181 us max | so far 22 s drawing, 13 stalls, 4 over 50 ms, longest 295.8 ms, work max 2316 us
2026-12-29 12:22:51.255 Df yKeePassDX[75052:3155a] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.2 ms, runtime work 93 us avg, 173 us max | so far 23 s drawing, 13 stalls, 4 over 50 ms, longest 295.8 ms, work max 2316 us
2026-12-29 12:22:52.258 Df yKeePassDX[75052:3155a] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.6 ms, runtime work 82 us avg, 232 us max | so far 24 s drawing, 13 stalls, 4 over 50 ms, longest 295.8 ms, work max 2316 us
2026-12-29 12:22:52.781 Df yKeePassDX[75052:3155a] perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 48 ms (1 views), other 4 ms
2026-12-29 12:22:53.266 Df yKeePassDX[75052:3155a] perf: 57 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 53.9 ms, runtime work 62 us avg, 107 us max | so far 25 s drawing, 14 stalls, 5 over 50 ms, longest 295.8 ms, work max 2316 us
2026-12-29 12:22:54.269 Df yKeePassDX[75052:3155a] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.6 ms, runtime work 67 us avg, 183 us max | so far 26 s drawing, 14 stalls, 5 over 50 ms, longest 295.8 ms, work max 2316 us
## where the time went
+0s start
+4s signed
+8s booted, home screen up
+10s installed
+11s launched
+31s watched 15s
+31s input tool ready
+41s steps done
+73s recording turned into GIF and contact sheet
+78s logs read, done
