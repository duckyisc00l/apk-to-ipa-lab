SUMMARY: PASS. launched, still running, crash reports 0, steps 3 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.fshorey (fShorey)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.fshorey: 9713
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot 0-start
swipe 50%,75% -> 50%,30%
swipe 50%,30% -> 50%,75%
shot 1-after-scroll
tap 50% 50%
shot 2-after-tap
after the steps: still running
fps: median 3, p10 3, best 3 over 1 seconds of motion (100 frames decoded)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-console.log:29: lx: dlsym kDartVmSnapshotData: not found
sim-console.log:30: lx: dlsym kDartVmSnapshotInstructions: not found
sim-console.log:31: lx: dlsym kDartIsolateSnapshotData: not found
sim-console.log:32: lx: dlsym kDartIsolateSnapshotInstructions: not found
sim-console.log:61: E/flutter: [ERROR:flutter/lib/ui/ui_dart_state.cc(209)] Unhandled Exception: Location with the name "UTC" doesn't exist
sim-console.log:71: E/flutter: [ERROR:flutter/lib/ui/ui_dart_state.cc(209)] Unhandled Exception: SqliteException(3850): disk I/O error, disk I/O error (code 3850)   [x2 similar]
sim-console.log:73: #0      throwException (package:sqlite3/src/impl/exception.dart:34)   [x2 similar]
sim-console.log:309: objc[9713]: Class UIAccessibilityLoaderWebShared is implemented in both /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.VeP1Pr/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x11479c310) and /private/var/run/com.apple.security.cryptex
sim-console.log:310: droid-missing: android.view.View.requestUnbufferedDispatch()   [x2 similar]
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:6: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:9: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x3 similar]
sim-applog.log:11: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:12: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x5 similar]
sim-applog.log:13: [com.apple.runningboard:process] <compose failure [shared UUID]>
sim-applog.log:14: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:19: [com.apple.FrontBoard:Common] <compose failure [shared UUID]>   [x8 similar]
sim-applog.log:24: [com.apple.runningboard:general] <compose failure [shared UUID]>
sim-applog.log:25: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:28: [com.apple.dt.xctest:Default] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:30: [com.apple.FrontBoard:SceneExtension] <compose failure [shared UUID]>   [x41 similar]
sim-applog.log:72: [com.apple.app_launch_measurement:ApplicationLaunch] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:73: [com.apple.UIKit:UIScreen] <compose failure [shared UUID]>   [x4 similar]
... and 27 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 3 s, process start to main() 6.4 s (loading the program; ps gives whole seconds)
perf: probe on
perf: warmed the main font in 204 ms (background, from main())
perf: first frame 11018 ms after launch, 1700 ms after main()
perf: startup (ms after main): app delegate 290, didFinishLaunching 687, native libraries 713, droid start 918, Application made 919, providers 919, Application.onCreate 943, window 967, MainActivity resumed 1631, MainActivity.onCreate 1631, first frame 1700
perf: stall 451 ms = app code (taps, posts) 340 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 2 ms), drawing 71 ms (8 views), other 38 ms
perf: flat views 2, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 27 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 451.1 ms, runtime work 63 us avg, 168 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 451.1 ms, work max 168 us
perf: flat views 2, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 69 us avg, 229 us max | so far 2 s drawing, 1 stalls, 1 over 50 ms, longest 451.1 ms, work max 229 us
perf: 35 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 33.6 ms, runtime work 914 us avg, 29801 us max | so far 3 s drawing, 2 stalls, 1 over 50 ms, longest 451.1 ms, work max 29801 us
perf: 29 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 107 us avg, 278 us max | so far 4 s drawing, 2 stalls, 1 over 50 ms, longest 451.1 ms, work max 29801 us
perf: warmed fallback fonts in 908 ms (background), each ms: 170 108 18 14 26 43 0 16 25 21 2 13 13 0 3 0 8 2
perf: text input warmed in 114 ms
perf: stall 119 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 119 ms
perf: startup at 15 s (ms after main): app delegate 290, didFinishLaunching 687, native libraries 713, droid start 918, Application made 919, providers 919, Application.onCreate 943, window 967, MainActivity resumed 1631, MainActivity.onCreate 1631, text input warmed 6104
perf: stall 645 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 645 ms
perf: touch on io.flutter.embedding.android.k, which took it
perf: stall 83 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 82 ms
perf: stall 142 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 142 ms
perf: 19 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 142.5 ms, runtime work 64 us avg, 151 us max | so far 5 s drawing, 15 stalls, 5 over 50 ms, longest 451.1 ms, work max 29801 us
perf: tap to frame 15.7 ms (#100000)
perf: 56 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 58 us avg, 164 us max | so far 6 s drawing, 15 stalls, 5 over 50 ms, longest 451.1 ms, work max 29801 us
perf: 18 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 72 us avg, 196 us max | so far 7 s drawing, 15 stalls, 5 over 50 ms, longest 451.1 ms, work max 29801 us
perf: stall 54 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 54 ms
perf: touch on io.flutter.embedding.android.k, which took it
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.7 ms, runtime work 48 us avg, 48 us max | so far 8 s drawing, 17 stalls, 6 over 50 ms, longest 451.1 ms, work max 29801 us
perf: tap to frame 6.4 ms (#100000)
perf: 31 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 69 us avg, 249 us max | so far 9 s drawing, 17 stalls, 6 over 50 ms, longest 451.1 ms, work max 29801 us
perf: 35 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.2 ms, runtime work 72 us avg, 177 us max | so far 10 s drawing, 17 stalls, 6 over 50 ms, longest 451.1 ms, work max 29801 us
perf: touch on io.flutter.embedding.android.k, which took it
perf: tap to frame 3.4 ms (#100000)
perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 67 us avg, 69 us max | so far 11 s drawing, 17 stalls, 6 over 50 ms, longest 451.1 ms, work max 29801 us
## last lines of the app's output
    at java.lang.Thread.run(Thread.java)
2026-12-28 19:59:38.409 fShorey[9713:36511] droid-thread: path-provider-background-0 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:21488)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:66571)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-28 19:59:38.409 fShorey[9713:36511] droid-thread: 1.raster RUNNABLE
2026-12-28 19:59:52.531 fShorey[9713:36286] perf: stall 645 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 645 ms
objc[9713]: Class UIAccessibilityLoaderWebShared is implemented in both /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.VeP1Pr/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x11479c310) and /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.VeP1Pr/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebKit.axbundle/WebKit (0x1147d0398). This may cause spurious casting failures and mysterious crashes. One of the duplicates must be removed or renamed.
2026-12-28 20:00:32.396 fShorey[9713:36286] droid-missing: android.view.View.requestUnbufferedDispatch()
I/lx-jni: native first called: nativeDispatchPointerDataPacket(JLjava/nio/ByteBuffer;I)V
2026-12-28 20:00:32.408 fShorey[9713:36286] perf: touch on io.flutter.embedding.android.k, which took it
2026-12-28 20:00:32.412 fShorey[9713:36286] perf: stall 83 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 82 ms
2026-12-28 20:00:32.571 fShorey[9713:36286] perf: stall 142 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 142 ms
2026-12-28 20:00:32.932 fShorey[9713:36286] perf: 19 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 142.5 ms, runtime work 64 us avg, 151 us max | so far 5 s drawing, 15 stalls, 5 over 50 ms, longest 451.1 ms, work max 29801 us
lx: open 65acb612177e2eee9398abb7144cf662c31bb592: No such file or directory
lx: faccessat 65acb612177e2eee9398abb7144cf662c31bb592.temp: No such file or directory
lx: open 705add3ecd0197f2b88943a82db10f640105cfb2: No such file or directory
lx: faccessat 705add3ecd0197f2b88943a82db10f640105cfb2.temp: No such file or directory
2026-12-28 20:00:33.532 fShorey[9713:36286] perf: tap to frame 15.7 ms (#100000)
2026-12-28 20:00:33.937 fShorey[9713:36286] perf: 56 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 58 us avg, 164 us max | so far 6 s drawing, 15 stalls, 5 over 50 ms, longest 451.1 ms, work max 29801 us
2026-12-28 20:00:34.941 fShorey[9713:36286] perf: 18 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 72 us avg, 196 us max | so far 7 s drawing, 15 stalls, 5 over 50 ms, longest 451.1 ms, work max 29801 us
2026-12-28 20:00:36.830 fShorey[9713:36286] perf: stall 54 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 54 ms
2026-12-28 20:00:37.935 fShorey[9713:36286] perf: touch on io.flutter.embedding.android.k, which took it
2026-12-28 20:00:37.946 fShorey[9713:36286] perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.7 ms, runtime work 48 us avg, 48 us max | so far 8 s drawing, 17 stalls, 6 over 50 ms, longest 451.1 ms, work max 29801 us
I/lx: EGL: frame 30 shown (1206x2334), middle pixel 245,245,245,255
2026-12-28 20:00:38.892 fShorey[9713:36286] perf: tap to frame 6.4 ms (#100000)
2026-12-28 20:00:38.952 fShorey[9713:36286] perf: 31 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 69 us avg, 249 us max | so far 9 s drawing, 17 stalls, 6 over 50 ms, longest 451.1 ms, work max 29801 us
lx: open 9c5b2973883f6fe4b5d6b72988babdd7f3c99a55: No such file or directory
lx: faccessat 9c5b2973883f6fe4b5d6b72988babdd7f3c99a55.temp: No such file or directory
2026-12-28 20:00:39.949 fShorey[9713:36286] perf: 35 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.2 ms, runtime work 72 us avg, 177 us max | so far 10 s drawing, 17 stalls, 6 over 50 ms, longest 451.1 ms, work max 29801 us
2026-12-28 20:00:46.459 fShorey[9713:36286] perf: touch on io.flutter.embedding.android.k, which took it
2026-12-28 20:00:46.560 fShorey[9713:36286] perf: tap to frame 3.4 ms (#100000)
2026-12-28 20:00:46.971 fShorey[9713:36286] perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 67 us avg, 69 us max | so far 11 s drawing, 17 stalls, 6 over 50 ms, longest 451.1 ms, work max 29801 us
## app's system log (last lines, full in sim-applog.log)
2026-12-28 20:00:38.065 Df fShorey[9713:8dbe] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:00:38.127 Df fShorey[9713:8dbe] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:00:38.127 Df fShorey[9713:8dbe] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:00:38.127 Df fShorey[9713:8dbe] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:00:38.247 Df fShorey[9713:8dbe] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:00:38.247 Df fShorey[9713:8dbe] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:00:38.247 Df fShorey[9713:8dbe] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:00:38.356 Df fShorey[9713:8dbe] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:00:38.398 Df fShorey[9713:8dbe] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:00:38.398 Df fShorey[9713:8dbe] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:00:38.398 Df fShorey[9713:8dbe] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:00:38.405 Df fShorey[9713:8dbe] perf: tap to frame 6.4 ms (#100000)
2026-12-28 20:00:38.460 Df fShorey[9713:8dbe] perf: 31 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 69 us avg, 249 us max | so far 9 s drawing, 17 stalls, 6 over 50 ms, longest 451.1 ms, work max 29801 us
2026-12-28 20:00:39.461 Df fShorey[9713:8dbe] perf: 35 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.2 ms, runtime work 72 us avg, 177 us max | so far 10 s drawing, 17 stalls, 6 over 50 ms, longest 451.1 ms, work max 29801 us
2026-12-28 20:00:45.966 Df fShorey[9713:8dbe] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:00:45.966 Df fShorey[9713:8dbe] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:00:45.966 Df fShorey[9713:8dbe] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:00:45.968 Df fShorey[9713:8dbe] perf: touch on io.flutter.embedding.android.k, which took it
2026-12-28 20:00:46.051 Df fShorey[9713:8dbe] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:00:46.065 Df fShorey[9713:8dbe] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:00:46.065 Df fShorey[9713:8dbe] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:00:46.065 Df fShorey[9713:8dbe] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:00:46.066 Df fShorey[9713:8dbe] [com.apple.UIKit:KeyboardFocusAssistant] <compose failure [shared UUID]>
2026-12-28 20:00:46.069 Df fShorey[9713:8dbe] perf: tap to frame 3.4 ms (#100000)
2026-12-28 20:00:46.480 Df fShorey[9713:8dbe] perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 67 us avg, 69 us max | so far 11 s drawing, 17 stalls, 6 over 50 ms, longest 451.1 ms, work max 29801 us
## where the time went
+0s start
+0s simulator booted by prep.sh
+8s signed
+8s booted, home screen up
+15s installed
+26s launched
+92s watched 45s
+92s input tool ready
+159s steps done
+245s recording turned into GIF and contact sheet
+252s logs read, done
### prep.sh (background, from job start)
[+6s] AXe ready: v2.4.1
[+6s] simulator F852F897-E237-4900-A00E-504F5C61EED1: booting
[+312s] frames.swift compile failed (run.sh uses 'swift' instead)
[+313s] Pillow install failed
[+339s] simulator booted
[+497s] fps.swift compiled
[+497s] all ready
