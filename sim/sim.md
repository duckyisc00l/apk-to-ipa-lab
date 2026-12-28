SUMMARY: PASS. launched, still running, crash reports 0, steps 3 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.felements (fElements)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.felements: 18702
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
fps: no motion seen (16 frames decoded)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-console.log:29: lx: dlsym kDartVmSnapshotData: not found
sim-console.log:30: lx: dlsym kDartVmSnapshotInstructions: not found
sim-console.log:31: lx: dlsym kDartIsolateSnapshotData: not found
sim-console.log:32: lx: dlsym kDartIsolateSnapshotInstructions: not found
sim-console.log:46: droid-missing: system service textservices   [x2 similar]
sim-console.log:70: objc[18702]: Class UIAccessibilityLoaderWebShared is implemented in both /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.VeP1Pr/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x10e6d0310) and /private/var/run/com.apple.security.crypte
sim-console.log:225: droid-missing: android.view.View.requestUnbufferedDispatch()   [x2 similar]
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x7 similar]
sim-applog.log:6: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:8: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x3 similar]
sim-applog.log:11: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:12: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x5 similar]
sim-applog.log:13: [com.apple.runningboard:process] <compose failure [shared UUID]>
sim-applog.log:17: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:19: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:27: [com.apple.FrontBoard:Common] <compose failure [shared UUID]>   [x8 similar]
sim-applog.log:28: [com.apple.FrontBoard:SceneExtension] <compose failure [shared UUID]>   [x41 similar]
sim-applog.log:32: [com.apple.runningboard:general] <compose failure [shared UUID]>
sim-applog.log:70: [com.apple.dt.xctest:Default] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:75: [com.apple.app_launch_measurement:ApplicationLaunch] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:76: [com.apple.UIKit:UIScreen] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:78: [com.apple.Accessibility:AXSupportCommon] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:85: [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>   [x45 similar]
... and 26 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 6.8 s (loading the program; ps gives whole seconds)
perf: probe on
perf: slow draw 124 ms in android.widget.FrameLayout#ffffffff 0x0
perf: warmed the main font in 445 ms (background, from main())
perf: main thread busy 718 ms, at: UIApplication.main < UIApplication.main:437 < Main.main
perf: first frame 10021 ms after launch, 2618 ms after main()
perf: startup (ms after main): app delegate 372, didFinishLaunching 1115, native libraries 1184, droid start 1533, Application made 1533, providers 1533, Application.onCreate 1554, window 1576, MainActivity resumed 2348, MainActivity.onCreate 2348, first frame 2618
perf: stall 791 ms = app code (taps, posts) 479 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 3 ms), drawing 124 ms (1 views), other 187 ms
perf: flat views 1, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 100 ms = app code (taps, posts) 1 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 99 ms
perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 48 ms (6 views), other 4 ms
perf: 5 frames, main thread stalls 4 over 16.7 ms, 3 over 50 ms, longest 791.2 ms, runtime work 60 us avg, 111 us max | so far 1 s drawing, 4 stalls, 3 over 50 ms, longest 791.2 ms, work max 111 us
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 30.4 ms, runtime work 114 us avg, 908 us max | so far 2 s drawing, 5 stalls, 3 over 50 ms, longest 791.2 ms, work max 908 us
perf: stall 152 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 152 ms
perf: stall 89 ms = app code (taps, posts) 86 ms (inflating 0 ms, 0 layouts), frame pass 86 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 0 ms
perf: 27 frames, main thread stalls 3 over 16.7 ms, 2 over 50 ms, longest 152.5 ms, runtime work 3258 us avg, 86192 us max | so far 3 s drawing, 8 stalls, 5 over 50 ms, longest 791.2 ms, work max 86192 us
perf: warmed fallback fonts in 796 ms (background), each ms: 179 92 23 15 5 20 0 18 11 13 1 0 9 1 1 3 3 0
perf: text input warmed in 218 ms
perf: stall 222 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 222 ms
perf: startup at 15 s (ms after main): app delegate 372, didFinishLaunching 1115, native libraries 1184, droid start 1533, Application made 1533, providers 1533, Application.onCreate 1554, window 1576, MainActivity resumed 2348, MainActivity.onCreate 2348, text input warmed 6824
perf: touch on n.r, which took it
perf: stall 69 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 69 ms
perf: tap redrew nothing in the runtime within 300 ms (#100000: a native control, or nothing to change)
perf: touch on n.r, which took it
perf: tap redrew nothing in the runtime within 300 ms (#100000: a native control, or nothing to change)
perf: touch on n.r, which took it
perf: tap redrew nothing in the runtime within 300 ms (#100000: a native control, or nothing to change)
## last lines of the app's output
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-28 20:03:59.446 fElements[18702:59964] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:66545)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:37)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-28 20:03:59.446 fElements[18702:59964] droid-thread: 1.ui RUNNABLE
2026-12-28 20:03:59.446 fElements[18702:59964] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java)
2026-12-28 20:03:59.446 fElements[18702:59964] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-28 20:03:59.447 fElements[18702:59964] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:85)
    at java.lang.Thread.run(Thread.java)
2026-12-28 20:04:29.247 fElements[18702:59644] droid-missing: android.view.View.requestUnbufferedDispatch()
I/lx-jni: native first called: nativeDispatchPointerDataPacket(JLjava/nio/ByteBuffer;I)V
2026-12-28 20:04:29.249 fElements[18702:59644] perf: touch on n.r, which took it
2026-12-28 20:04:29.251 fElements[18702:59644] perf: stall 69 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 69 ms
2026-12-28 20:04:30.437 fElements[18702:59644] perf: tap redrew nothing in the runtime within 300 ms (#100000: a native control, or nothing to change)
2026-12-28 20:04:33.196 fElements[18702:59644] perf: touch on n.r, which took it
2026-12-28 20:04:34.417 fElements[18702:59644] perf: tap redrew nothing in the runtime within 300 ms (#100000: a native control, or nothing to change)
2026-12-28 20:04:39.283 fElements[18702:59644] perf: touch on n.r, which took it
2026-12-28 20:04:39.723 fElements[18702:59644] perf: tap redrew nothing in the runtime within 300 ms (#100000: a native control, or nothing to change)
## app's system log (last lines, full in sim-applog.log)
2026-12-28 20:04:33.050 Df fElements[18702:e8fc] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:04:33.122 Df fElements[18702:e8fc] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:04:33.122 Df fElements[18702:e8fc] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:04:33.122 Df fElements[18702:e8fc] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:04:33.253 Df fElements[18702:e8fc] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:04:33.253 Df fElements[18702:e8fc] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:04:33.253 Df fElements[18702:e8fc] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:04:33.360 Df fElements[18702:e8fc] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:04:33.360 Df fElements[18702:e8fc] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:04:33.360 Df fElements[18702:e8fc] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:04:33.483 Df fElements[18702:e8fc] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:04:33.507 Df fElements[18702:e8fc] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:04:33.507 Df fElements[18702:e8fc] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:04:33.507 Df fElements[18702:e8fc] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:04:33.811 Df fElements[18702:e8fc] perf: tap redrew nothing in the runtime within 300 ms (#100000: a native control, or nothing to change)
2026-12-28 20:04:38.671 Df fElements[18702:e8fc] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:04:38.672 Df fElements[18702:e8fc] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:04:38.672 Df fElements[18702:e8fc] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:04:38.676 Df fElements[18702:e8fc] perf: touch on n.r, which took it
2026-12-28 20:04:38.754 Df fElements[18702:e8fc] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:04:38.772 Df fElements[18702:e8fc] [com.apple.UIKit:KeyboardFocusAssistant] <compose failure [shared UUID]>
2026-12-28 20:04:38.814 Df fElements[18702:e8fc] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:04:38.814 Df fElements[18702:e8fc] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:04:38.814 Df fElements[18702:e8fc] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:04:39.115 Df fElements[18702:e8fc] perf: tap redrew nothing in the runtime within 300 ms (#100000: a native control, or nothing to change)
## where the time went
+0s start
+0s simulator booted by prep.sh
+4s signed
+4s booted, home screen up
+7s installed
+11s launched
+72s watched 45s
+72s input tool ready
+114s steps done
+137s recording turned into GIF and contact sheet
+142s logs read, done
### prep.sh (background, from job start)
[+6s] AXe ready: v2.4.1
[+6s] simulator F852F897-E237-4900-A00E-504F5C61EED1: booting
[+312s] frames.swift compile failed (run.sh uses 'swift' instead)
[+313s] Pillow install failed
[+339s] simulator booted
[+497s] fps.swift compiled
[+497s] all ready
