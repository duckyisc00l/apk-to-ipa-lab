SUMMARY: PASS. launched, still running, crash reports 0, steps 2 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.bulwark (Bulwark)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.bulwark: 26178
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 874x402 points (steps may give X and Y in points or as 50%)
landscape: the screen was measured sideways already (874x402 points), taps go as they are
landscape: AXe takes 874x402 points here, so taps go as they are
area app: 750x382 points at 62,0
shot 0-menu
tap 35% 65.6%
shot 1-after-play
tap 50% 50%
shot 2-tapped
shot 3-later
after the steps: still running
fps: median 3, p10 3, best 3 over 4 seconds of motion (184 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-console.log:26: lx: dlsym libiconv_open: not found
sim-console.log:27: lx: dlsym libiconv: not found
sim-console.log:28: lx: dlsym libiconv_close: not found
sim-console.log:29: lx: dlsym iconv_open: not found
sim-console.log:30: lx: dlsym iconv: not found
sim-console.log:31: lx: dlsym iconv_close: not found
sim-console.log:32: lx: dlsym bsd_iconv_open: not found
sim-console.log:33: lx: dlsym bsd_iconv: not found
sim-console.log:34: lx: dlsym bsd_iconv_close: not found
sim-console.log:35: lx: dlsym rpl_iconv_open: not found
sim-console.log:36: lx: dlsym rpl_iconv: not found
sim-console.log:37: lx: dlsym rpl_iconv_close: not found
sim-console.log:40: lx: dlsym locale_charset: not found
sim-console.log:79: objc[26178]: Class UIAccessibilityLoaderWebShared is implemented in both /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.loVXx0/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x114b38310) and /private/var/run/com.apple.security.crypte
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x12 similar]
sim-applog.log:6: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:9: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x6 similar]
sim-applog.log:11: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:12: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x5 similar]
sim-applog.log:13: [com.apple.runningboard:process] <compose failure [shared UUID]>
sim-applog.log:14: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:19: [com.apple.FrontBoard:Common] <compose failure [shared UUID]>   [x8 similar]
sim-applog.log:23: [com.apple.runningboard:general] <compose failure [shared UUID]>
... and 47 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: warmed the main font in 149 ms (background, from main())
perf: first frame 7473 ms after launch, 1756 ms after main()
perf: stall 273 ms = app code (taps, posts) 202 ms (inflating 5 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 65 ms (13 views), other 5 ms
perf: flat views 7, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 178 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 178 ms
perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 58 ms
perf: stall 82 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 82 ms
perf: 7 frames, main thread stalls 5 over 16.7 ms, 4 over 50 ms, longest 273.4 ms, runtime work 92 us avg, 451 us max | so far 1 s drawing, 5 stalls, 4 over 50 ms, longest 273.4 ms, work max 451 us
perf: stall 325 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 325 ms
perf: warmed 9 view classes in 303 ms (background)
perf: stall 70 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 70 ms
perf: GL frames shown 1, first one (2250x1146)
perf: text input warmed in 355 ms
perf: stall 393 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 393 ms
perf: warmed fallback fonts in 841 ms (background), each ms: 139 110 16 9 7 14 0 6 10 17 9 13 6 1 0 0 2 0
perf: GL frames shown 10, 0.9 fps since the first (2250x1146)
perf: GL frames shown 100, 1.8 fps since the first (2250x1146)
perf: touch on org.godotengine.godot.GodotGLRenderView, which took it
perf: stall 83 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 83 ms
perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
perf: touch on org.godotengine.godot.GodotGLRenderView, which took it
perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
## last lines of the app's output
    at org.godotengine.godot.gl.GodotRenderer.onDrawFrame(Unknown Source)
    at org.godotengine.godot.gl.GLSurfaceView$GLThread.guardedRun(Unknown Source)
    at org.godotengine.godot.gl.GLSurfaceView$GLThread.run(Unknown Source)
2026-12-28 17:34:59.418 Bulwark[26178:77389] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-28 17:34:59.419 Bulwark[26178:77389] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-28 17:34:59.419 Bulwark[26178:77389] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:113)
2026-12-28 17:34:59.419 Bulwark[26178:77389] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:197)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-28 17:34:59.419 Bulwark[26178:77389] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15192)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-28 17:35:07.425 Bulwark[26178:77400] perf: GL frames shown 100, 1.8 fps since the first (2250x1146)
I/lx-jni: native first called: Java_org_godotengine_godot_GodotLib_shouldDispatchInputToRenderThread
2026-12-28 17:36:00.421 Bulwark[26178:76966] perf: touch on org.godotengine.godot.GodotGLRenderView, which took it
2026-12-28 17:36:00.422 Bulwark[26178:76966] perf: stall 83 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 83 ms
I/lx-jni: native first called: Java_org_godotengine_godot_GodotLib_dispatchTouchEvent
2026-12-28 17:36:00.755 Bulwark[26178:76966] perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
2026-12-28 17:36:09.823 Bulwark[26178:76966] perf: touch on org.godotengine.godot.GodotGLRenderView, which took it
2026-12-28 17:36:10.249 Bulwark[26178:76966] perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
## app's system log (last lines, full in sim-applog.log)
2026-12-28 17:35:24.609 Df Bulwark[26178:12ca6] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:35:24.609 Df Bulwark[26178:12ca6] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:35:24.609 Df Bulwark[26178:12ca6] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:36:00.338 Df Bulwark[26178:12ca6] [com.apple.UIKit:EventBus] <compose failure [shared UUID]>
2026-12-28 17:36:00.366 Df Bulwark[26178:12ca6] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:36:00.367 Df Bulwark[26178:12ca6] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:36:00.367 Df Bulwark[26178:12ca6] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:36:00.420 Df Bulwark[26178:12ca6] perf: touch on org.godotengine.godot.GodotGLRenderView, which took it
2026-12-28 17:36:00.422 Df Bulwark[26178:12ca6] perf: stall 83 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 83 ms
2026-12-28 17:36:00.452 Df Bulwark[26178:12ca6] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:36:00.452 Df Bulwark[26178:12ca6] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:36:00.452 Df Bulwark[26178:12ca6] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:36:00.459 Df Bulwark[26178:12ca6] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:36:00.466 Df Bulwark[26178:12ca6] [com.apple.UIKit:KeyboardFocusAssistant] <compose failure [shared UUID]>
2026-12-28 17:36:00.755 Df Bulwark[26178:12ca6] perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
2026-12-28 17:36:09.820 Df Bulwark[26178:12ca6] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:36:09.821 Df Bulwark[26178:12ca6] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:36:09.821 Df Bulwark[26178:12ca6] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:36:09.822 Df Bulwark[26178:12ca6] perf: touch on org.godotengine.godot.GodotGLRenderView, which took it
2026-12-28 17:36:09.912 Df Bulwark[26178:12ca6] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:36:09.921 Df Bulwark[26178:12ca6] [com.apple.UIKit:KeyboardFocusAssistant] <compose failure [shared UUID]>
2026-12-28 17:36:09.947 Df Bulwark[26178:12ca6] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:36:09.947 Df Bulwark[26178:12ca6] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:36:09.947 Df Bulwark[26178:12ca6] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:36:10.249 Df Bulwark[26178:12ca6] perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
## where the time went
+0s start
+0s simulator booted by prep.sh
+2s signed
+2s booted, home screen up
+5s installed
+9s launched
+76s watched 45s
+76s input tool ready
+147s steps done
+168s recording turned into GIF and contact sheet
+171s logs read, done
### prep.sh (background, from job start)
[+6s] simulator F852F897-E237-4900-A00E-504F5C61EED1: booting
[+6s] AXe ready: v2.4.1
[+295s] Pillow ready
[+306s] simulator booted
[+307s] frames.swift compile failed (run.sh uses 'swift' instead)
[+350s] fps.swift compiled
[+350s] all ready
