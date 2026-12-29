SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.zkeepassdx (zKeePassDX)
simulator: iPhone SE FAEF6A23-0D55-4EAC-ACE3-5FE0CA27273A
Mach-O 64-bit executable arm64
com.duckyisc00l.zkeepassdx: 32304
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: KeePassDX | About | Settings | KeePass | DX | CREATE NEW VAULT | OPEN EXISTING VAULT
after the steps: still running
fps: median 39, p10 14, best 44 over 9 seconds of motion (485 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:23: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:24: D/com.kunzisoft.keepass.utils.DexUtil: Failed to check for DeX mode; likely not Samsung device: java.lang.NoSuchFieldException: SEM_DESKTOP_MODE_ENABLED   [x2 similar]
sim-console.log:26: D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.   [x2 similar]
sim-console.log:27: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-applog.log:21: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 72720 [021C0BF8-EDD4-395A-B281-2CC7A26F742F]: 0x7d
sim-applog.log:137: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:138: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:144: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:188: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 2.8 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image AppCompatImageButton#ffffffff -> ic_arrow_back_white_24dp.png
perf: image AppCompatImageButton#ffffffff -> ic_info_white_24dp.png
perf: image AppCompatImageView#ffffffff -> ic_safety_check_off_white_24dp.png
perf: first text measure on the main thread 1 ms
perf: image image -> ic_settings_white_24dp.png
perf: image image -> ic_help_white_24dp.png
perf: image image -> ic_database_plus_white_24dp.png
perf: image image -> ic_folder_white_24dp.png
perf: first frame 5716 ms after launch, 1594 ms after main()
perf: startup (ms after main): app delegate 116, didFinishLaunching 476, native libraries 485, droid start 1166, Application made 1168, providers 1178, Application.onCreate 1191, window 1202, FileDatabaseSelectActivity resumed 1571, FileDatabaseSelectActivity.onCreate 1572, first frame 1594
perf: stall 228 ms = app code (taps, posts) 218 ms (inflating 117 ms, 6 layouts), frame pass 0 ms (measure+layout 6 ms), drawing 44 ms (1 views), other 0 ms
perf:   by view class (own ms x calls): RecyclerView 34 ms (measure 0.0 x2, layout 0.1 x1, create 8.4 x1, attach 26.1 x1); MaterialButton 27 ms (measure 1.9 x4, layout 1.0 x2, create 24.3 x2, attach 0.4 x2); ToolbarSpecial 27 ms (create 27.4 x1, attach 0.1 x1); ConstraintLayout 16 ms (measure 1.3 x4, layout 0.1 x2, create 15.1 x2, attach 0.0 x2); MaterialTextView 3 ms (measure 0.2 x4, layout 0.0 x2, create 2.4 x4, attach 0.3 x4); CollapsingToolbarLayout 2 ms (measure 0.1 x2, layout 0.2 x1, create 2.1 x1, attach 0.2 x1); AppBarLayout 1 ms (measure 0.0 x2, layout 0.0 x1, create 1.5 x1, attach 0.3 x1); MaterialToolbar 1 ms (measure 0.0 x2, layout 0.0 x1, create 1.6 x1, attach 0.0 x1)
perf: flat views 15, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 152 ms (background, from main())
perf: stall 224 ms = app code (taps, posts) 8 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 148 ms (24 views), other 66 ms
perf: 30 frames, main thread stalls 5 over 16.7 ms, 2 over 50 ms, longest 228.3 ms, runtime work 118 us avg, 592 us max | so far 1 s drawing, 5 stalls, 2 over 50 ms, longest 228.3 ms, work max 592 us
perf: warmed 119 view classes in 35 ms (background)
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.9 ms, runtime work 73 us avg, 184 us max | so far 2 s drawing, 6 stalls, 2 over 50 ms, longest 228.3 ms, work max 592 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.0 ms, runtime work 83 us avg, 252 us max | so far 3 s drawing, 6 stalls, 2 over 50 ms, longest 228.3 ms, work max 592 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.7 ms, runtime work 90 us avg, 245 us max | so far 4 s drawing, 7 stalls, 2 over 50 ms, longest 228.3 ms, work max 592 us
perf: warmed fallback fonts in 874 ms (background), each ms: 230 92 15 8 21 15 0 21 3 10 3 2 4 0 0 13 1 0
perf: text input warmed in 28 ms
perf: 56 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 34.0 ms, runtime work 90 us avg, 503 us max | so far 5 s drawing, 9 stalls, 2 over 50 ms, longest 228.3 ms, work max 592 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.5 ms, runtime work 86 us avg, 369 us max | so far 6 s drawing, 9 stalls, 2 over 50 ms, longest 228.3 ms, work max 592 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.6 ms, runtime work 83 us avg, 165 us max | so far 7 s drawing, 9 stalls, 2 over 50 ms, longest 228.3 ms, work max 592 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.4 ms, runtime work 81 us avg, 197 us max | so far 8 s drawing, 9 stalls, 2 over 50 ms, longest 228.3 ms, work max 592 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.4 ms, runtime work 82 us avg, 170 us max | so far 9 s drawing, 9 stalls, 2 over 50 ms, longest 228.3 ms, work max 592 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.7 ms, runtime work 81 us avg, 159 us max | so far 10 s drawing, 9 stalls, 2 over 50 ms, longest 228.3 ms, work max 592 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.2 ms, runtime work 88 us avg, 179 us max | so far 11 s drawing, 9 stalls, 2 over 50 ms, longest 228.3 ms, work max 592 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.3 ms, runtime work 86 us avg, 304 us max | so far 12 s drawing, 9 stalls, 2 over 50 ms, longest 228.3 ms, work max 592 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.4 ms, runtime work 92 us avg, 499 us max | so far 13 s drawing, 9 stalls, 2 over 50 ms, longest 228.3 ms, work max 592 us
perf: startup at 15 s (ms after main): app delegate 116, didFinishLaunching 476, native libraries 485, droid start 1166, Application made 1168, providers 1178, Application.onCreate 1191, window 1202, FileDatabaseSelectActivity resumed 1571, FileDatabaseSelectActivity.onCreate 1572, text input warmed 6243
perf: 58 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 23.3 ms, runtime work 156 us avg, 2451 us max | so far 14 s drawing, 13 stalls, 2 over 50 ms, longest 228.3 ms, work max 2451 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.8 ms, runtime work 84 us avg, 234 us max | so far 15 s drawing, 13 stalls, 2 over 50 ms, longest 228.3 ms, work max 2451 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.6 ms, runtime work 73 us avg, 171 us max | so far 16 s drawing, 13 stalls, 2 over 50 ms, longest 228.3 ms, work max 2451 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.1 ms, runtime work 85 us avg, 292 us max | so far 17 s drawing, 13 stalls, 2 over 50 ms, longest 228.3 ms, work max 2451 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 95 us avg, 1113 us max | so far 18 s drawing, 13 stalls, 2 over 50 ms, longest 228.3 ms, work max 2451 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.5 ms, runtime work 88 us avg, 166 us max | so far 19 s drawing, 13 stalls, 2 over 50 ms, longest 228.3 ms, work max 2451 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.4 ms, runtime work 91 us avg, 176 us max | so far 20 s drawing, 13 stalls, 2 over 50 ms, longest 228.3 ms, work max 2451 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.5 ms, runtime work 85 us avg, 174 us max | so far 21 s drawing, 13 stalls, 2 over 50 ms, longest 228.3 ms, work max 2451 us
perf: stall 79 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 76 ms (1 views), other 3 ms
perf: 55 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 79.8 ms, runtime work 87 us avg, 206 us max | so far 22 s drawing, 14 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.0 ms, runtime work 93 us avg, 296 us max | so far 23 s drawing, 14 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.5 ms, runtime work 94 us avg, 475 us max | so far 24 s drawing, 14 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.4 ms, runtime work 108 us avg, 795 us max | so far 25 s drawing, 14 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.5 ms, runtime work 103 us avg, 676 us max | so far 26 s drawing, 14 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 93 us avg, 411 us max | so far 27 s drawing, 14 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.9 ms, runtime work 91 us avg, 232 us max | so far 28 s drawing, 14 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.3 ms, runtime work 93 us avg, 768 us max | so far 29 s drawing, 14 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.1 ms, runtime work 99 us avg, 770 us max | so far 30 s drawing, 15 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.5 ms, runtime work 92 us avg, 222 us max | so far 31 s drawing, 15 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.0 ms, runtime work 103 us avg, 493 us max | so far 32 s drawing, 15 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.6 ms, runtime work 85 us avg, 417 us max | so far 33 s drawing, 16 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.9 ms, runtime work 87 us avg, 316 us max | so far 34 s drawing, 16 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 87 us avg, 262 us max | so far 35 s drawing, 16 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.0 ms, runtime work 79 us avg, 152 us max | so far 36 s drawing, 16 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.8 ms, runtime work 87 us avg, 354 us max | so far 37 s drawing, 16 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
## last lines of the app's output
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:69)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:24:06.974 zKeePassDX[32304:89685] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:634951352)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:24:06.974 zKeePassDX[32304:89685] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:10378)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:0)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.park(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.tryPark(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
2026-12-29 13:24:07.190 zKeePassDX[32304:89324] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.4 ms, runtime work 91 us avg, 176 us max | so far 20 s drawing, 13 stalls, 2 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:08.108 zKeePassDX[32304:89324] ax: first ask from accessibility, 2 elements
2026-12-29 13:24:08.192 zKeePassDX[32304:89324] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.5 ms, runtime work 85 us avg, 174 us max | so far 21 s drawing, 13 stalls, 2 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:09.146 zKeePassDX[32304:89324] perf: stall 79 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 76 ms (1 views), other 3 ms
2026-12-29 13:24:09.197 zKeePassDX[32304:89324] perf: 55 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 79.8 ms, runtime work 87 us avg, 206 us max | so far 22 s drawing, 14 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:10.204 zKeePassDX[32304:89324] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.0 ms, runtime work 93 us avg, 296 us max | so far 23 s drawing, 14 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:11.208 zKeePassDX[32304:89324] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.5 ms, runtime work 94 us avg, 475 us max | so far 24 s drawing, 14 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:12.209 zKeePassDX[32304:89324] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.4 ms, runtime work 108 us avg, 795 us max | so far 25 s drawing, 14 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:13.210 zKeePassDX[32304:89324] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.5 ms, runtime work 103 us avg, 676 us max | so far 26 s drawing, 14 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:14.210 zKeePassDX[32304:89324] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 93 us avg, 411 us max | so far 27 s drawing, 14 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:15.211 zKeePassDX[32304:89324] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.9 ms, runtime work 91 us avg, 232 us max | so far 28 s drawing, 14 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:16.212 zKeePassDX[32304:89324] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.3 ms, runtime work 93 us avg, 768 us max | so far 29 s drawing, 14 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:17.213 zKeePassDX[32304:89324] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.1 ms, runtime work 99 us avg, 770 us max | so far 30 s drawing, 15 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:18.214 zKeePassDX[32304:89324] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.5 ms, runtime work 92 us avg, 222 us max | so far 31 s drawing, 15 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:19.216 zKeePassDX[32304:89324] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.0 ms, runtime work 103 us avg, 493 us max | so far 32 s drawing, 15 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:20.221 zKeePassDX[32304:89324] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.6 ms, runtime work 85 us avg, 417 us max | so far 33 s drawing, 16 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:21.225 zKeePassDX[32304:89324] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.9 ms, runtime work 87 us avg, 316 us max | so far 34 s drawing, 16 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:22.231 zKeePassDX[32304:89324] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 87 us avg, 262 us max | so far 35 s drawing, 16 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:23.233 zKeePassDX[32304:89324] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.0 ms, runtime work 79 us avg, 152 us max | so far 36 s drawing, 16 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:24.235 zKeePassDX[32304:89324] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.8 ms, runtime work 87 us avg, 354 us max | so far 37 s drawing, 16 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
## app's system log (last lines, full in sim-applog.log)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:0)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.park(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.tryPark(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
2026-12-29 13:24:06.839 Df zKeePassDX[32304:15cec] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.4 ms, runtime work 91 us avg, 176 us max | so far 20 s drawing, 13 stalls, 2 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:07.756 Df zKeePassDX[32304:15cec] ax: first ask from accessibility, 2 elements
2026-12-29 13:24:07.840 Df zKeePassDX[32304:15cec] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.5 ms, runtime work 85 us avg, 174 us max | so far 21 s drawing, 13 stalls, 2 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:08.794 Df zKeePassDX[32304:15cec] perf: stall 79 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 76 ms (1 views), other 3 ms
2026-12-29 13:24:08.844 Df zKeePassDX[32304:15cec] perf: 55 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 79.8 ms, runtime work 87 us avg, 206 us max | so far 22 s drawing, 14 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:09.851 Df zKeePassDX[32304:15cec] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.0 ms, runtime work 93 us avg, 296 us max | so far 23 s drawing, 14 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:10.854 Df zKeePassDX[32304:15cec] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.5 ms, runtime work 94 us avg, 475 us max | so far 24 s drawing, 14 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:11.855 Df zKeePassDX[32304:15cec] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.4 ms, runtime work 108 us avg, 795 us max | so far 25 s drawing, 14 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:12.855 Df zKeePassDX[32304:15cec] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.5 ms, runtime work 103 us avg, 676 us max | so far 26 s drawing, 14 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:13.855 Df zKeePassDX[32304:15cec] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 93 us avg, 411 us max | so far 27 s drawing, 14 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:14.856 Df zKeePassDX[32304:15cec] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.9 ms, runtime work 91 us avg, 232 us max | so far 28 s drawing, 14 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:15.857 Df zKeePassDX[32304:15cec] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.3 ms, runtime work 93 us avg, 768 us max | so far 29 s drawing, 14 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:16.857 Df zKeePassDX[32304:15cec] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.1 ms, runtime work 99 us avg, 770 us max | so far 30 s drawing, 15 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:17.857 Df zKeePassDX[32304:15cec] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.5 ms, runtime work 92 us avg, 222 us max | so far 31 s drawing, 15 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:18.858 Df zKeePassDX[32304:15cec] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.0 ms, runtime work 103 us avg, 493 us max | so far 32 s drawing, 15 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:19.863 Df zKeePassDX[32304:15cec] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.6 ms, runtime work 85 us avg, 417 us max | so far 33 s drawing, 16 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:20.867 Df zKeePassDX[32304:15cec] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.9 ms, runtime work 87 us avg, 316 us max | so far 34 s drawing, 16 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:21.872 Df zKeePassDX[32304:15cec] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 87 us avg, 262 us max | so far 35 s drawing, 16 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:22.874 Df zKeePassDX[32304:15cec] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.0 ms, runtime work 79 us avg, 152 us max | so far 36 s drawing, 16 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
2026-12-29 13:24:23.875 Df zKeePassDX[32304:15cec] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.8 ms, runtime work 87 us avg, 354 us max | so far 37 s drawing, 16 stalls, 3 over 50 ms, longest 228.3 ms, work max 2451 us
## where the time went
+0s start
+9s signed
+17s booted, home screen up
+20s installed
+22s launched
+45s watched 15s
+45s input tool ready
+61s steps done
+95s recording turned into GIF and contact sheet
+99s logs read, done
