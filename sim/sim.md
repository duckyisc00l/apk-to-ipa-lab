SUMMARY: PASS. launched, still running, crash reports 0, steps 4 ok / 0 failed, expects 1 passed / 0 failed

app: com.duckyisc00l.pendulumt (PendulumT)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.pendulumt: 8064
launched (try 1)
## input steps
input tool: axe v2.3.0
screen: 402x874 points (steps may give X and Y in points or as 50%)
area app: 402x778 points at 0,62
shot 0-start
tap 50% 85%
tap 50% 85%
shot 1-after-play
tap 50% 50%
tap 50% 50%
shot 2-playing
moving: PASS (5.3% of the picture changed in 3 s)
shot 3-later
after the steps: still running
fps: median 4, p10 3, best 5 over 57 seconds of motion (379 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 23 from recording)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:3: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:4: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:30: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:32: D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.   [x2 similar]
sim-console.log:33: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:137: lx: dlsym glFramebufferTexture3D: not found
sim-console.log:138: lx: dlsym glGetTexLevelParameterfv: not found
sim-console.log:139: lx: dlsym glGetTexLevelParameteriv: not found
sim-console.log:140: lx: dlsym glTexImage2DMultisample: not found
sim-console.log:141: lx: dlsym glFramebufferTexture: not found
sim-console.log:142: lx: dlsym glProgramUniform1fv: not found   [x4 similar]
sim-console.log:143: lx: dlsym glProgramUniform1iv: not found   [x4 similar]
sim-console.log:150: lx: dlsym glProgramUniformMatrix2fv: not found   [x3 similar]
sim-console.log:153: lx: dlsym glProgramUniformMatrix2x3fv: not found   [x6 similar]
sim-console.log:159: lx: dlsym glProgramUniform1uiv: not found   [x2 similar]
sim-console.log:287: objc[8064]: Class UIAccessibilityLoaderWebShared is implemented in both /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.n0y0Az/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x11fb50310) and /private/var/run/com.apple.security.cryptex
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x13 similar]
sim-applog.log:4: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:7: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x6 similar]
sim-applog.log:8: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:12: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x6 similar]
sim-applog.log:13: [com.apple.runningboard:process] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:22: [com.apple.FrontBoard:SceneExtension] <compose failure [shared UUID]>   [x43 similar]
sim-applog.log:23: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:25: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
... and 47 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: slow draw 143 ms in android.widget.FrameLayout#ffffffff 0x0
perf: warmed the main font in 191 ms (background, from main())
perf: first frame 9087 ms after launch, 1327 ms after main()
perf: stall 300 ms = app code (taps, posts) 142 ms (inflating 13 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 150 ms (9 views), other 7 ms
perf: flat views 5, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 6 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 300.4 ms, runtime work 8059 us avg, 34041 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 300.4 ms, work max 34041 us
perf: warmed 33 view classes in 59 ms (background)
perf: text input warmed in 97 ms
perf: stall 103 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 103 ms
perf: warmed fallback fonts in 1404 ms (background), each ms: 538 160 40 18 6 15 0 1 1 10 152 0 16 0 1 0 0 0
perf: flat views 5, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.4 ms, runtime work 943 us avg, 943 us max | so far 2 s drawing, 3 stalls, 2 over 50 ms, longest 300.4 ms, work max 34041 us
perf: stall 675 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 675 ms
perf: touch on android.view.Window$1, which took it
perf: stall 87 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 86 ms
perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
perf: touch on android.view.Window$1, which took it
perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
perf: touch on android.view.Window$1, which took it
perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
perf: touch on android.view.Window$1, which took it
perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
## last lines of the app's output
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:991)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:44)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:18)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:837)
2026-12-25 00:19:13.923 PendulumT[8064:29118] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:442)
    at lab.droid.ios.Main.main(Main.java:113)
I/lx: EGL: frame 300 shown (1206x2334), middle pixel 255,255,255,255
2026-12-25 00:19:49.766 PendulumT[8064:28766] perf: stall 675 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 675 ms
objc[8064]: Class UIAccessibilityLoaderWebShared is implemented in both /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.n0y0Az/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x11fb50310) and /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.n0y0Az/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebKit.axbundle/WebKit (0x11fb84398). This may cause spurious casting failures and mysterious crashes. One of the duplicates must be removed or renamed.
I/lx-jni: native first called: onTouchEventNative(JLandroid/view/MotionEvent;IIIIIJJIIIIIIFF)Z
2026-12-25 00:20:42.031 PendulumT[8064:28766] perf: touch on android.view.Window$1, which took it
2026-12-25 00:20:42.035 PendulumT[8064:28766] perf: stall 87 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 86 ms
I/Unity: Handle cmd APP_CMD_TOUCH_EVENT(20)
I/Unity: Handle cmd APP_CMD_TOUCH_EVENT(20)
2026-12-25 00:20:42.345 PendulumT[8064:28766] perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
lx: stat /Users/runner/Library/Developer/CoreSimulator/Devices/F852F897-E237-4900-A00E-504F5C61EED1/data/Containers/Bundle/Application/35CE380D-4C1D-4849-BAFC-A2E0E012C970/PendulumT.app/droid/base.apk/assets/bin/Data/sharedassets1.assets.resG: Not a directory
lx: stat /Users/runner/Library/Developer/CoreSimulator/Devices/F852F897-E237-4900-A00E-504F5C61EED1/data/Containers/Bundle/Application/35CE380D-4C1D-4849-BAFC-A2E0E012C970/PendulumT.app/droid/base.apk/assets/bin/Data/sharedassets1.assets.res: Not a directory
D/GameActivity: ************** mainWorkCallback *********
2026-12-25 00:20:47.389 PendulumT[8064:28766] perf: touch on android.view.Window$1, which took it
I/Unity: Handle cmd APP_CMD_TOUCH_EVENT(20)
I/Unity: Handle cmd APP_CMD_TOUCH_EVENT(20)
2026-12-25 00:20:47.694 PendulumT[8064:28766] perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
I/Unity: BallR(Clone) (UnityEngine.GameObject)

2026-12-25 00:20:56.905 PendulumT[8064:28766] perf: touch on android.view.Window$1, which took it
I/Unity: Handle cmd APP_CMD_TOUCH_EVENT(20)
I/Unity: Handle cmd APP_CMD_TOUCH_EVENT(20)
2026-12-25 00:20:57.220 PendulumT[8064:28766] perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
I/Unity: BallB(Clone) (UnityEngine.GameObject)

2026-12-25 00:21:00.479 PendulumT[8064:28766] perf: touch on android.view.Window$1, which took it
I/Unity: Handle cmd APP_CMD_TOUCH_EVENT(20)
I/Unity: Handle cmd APP_CMD_TOUCH_EVENT(20)
2026-12-25 00:21:00.794 PendulumT[8064:28766] perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
I/Unity: BallG(Clone) (UnityEngine.GameObject)

## app's system log (last lines, full in sim-applog.log)
2026-12-25 00:20:47.390 Df PendulumT[8064:705e] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-25 00:20:47.391 Df PendulumT[8064:705e] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-25 00:20:47.407 Df PendulumT[8064:705e] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-25 00:20:47.482 Df PendulumT[8064:705e] [com.apple.UIKit:KeyboardFocusAssistant] <compose failure [shared UUID]>
2026-12-25 00:20:47.694 Df PendulumT[8064:705e] perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
2026-12-25 00:20:56.896 Df PendulumT[8064:705e] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-25 00:20:56.899 Df PendulumT[8064:705e] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-25 00:20:56.899 Df PendulumT[8064:705e] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-25 00:20:56.905 Df PendulumT[8064:705e] perf: touch on android.view.Window$1, which took it
2026-12-25 00:20:56.915 Df PendulumT[8064:705e] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-25 00:20:56.915 Df PendulumT[8064:705e] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-25 00:20:56.915 Df PendulumT[8064:705e] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-25 00:20:56.923 Df PendulumT[8064:705e] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-25 00:20:56.996 Df PendulumT[8064:705e] [com.apple.UIKit:KeyboardFocusAssistant] <compose failure [shared UUID]>
2026-12-25 00:20:57.220 Df PendulumT[8064:705e] perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
2026-12-25 00:21:00.472 Df PendulumT[8064:705e] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-25 00:21:00.472 Df PendulumT[8064:705e] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-25 00:21:00.472 Df PendulumT[8064:705e] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-25 00:21:00.479 Df PendulumT[8064:705e] perf: touch on android.view.Window$1, which took it
2026-12-25 00:21:00.489 Df PendulumT[8064:705e] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-25 00:21:00.489 Df PendulumT[8064:705e] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-25 00:21:00.489 Df PendulumT[8064:705e] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-25 00:21:00.506 Df PendulumT[8064:705e] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-25 00:21:00.573 Df PendulumT[8064:705e] [com.apple.UIKit:KeyboardFocusAssistant] <compose failure [shared UUID]>
2026-12-25 00:21:00.793 Df PendulumT[8064:705e] perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
## where the time went
+0s start
+0s simulator booted by prep.sh
+8s signed
+8s booted, home screen up
+12s installed
+17s launched
+92s watched 45s
+92s input tool ready
+204s steps done
+499s recording turned into GIF and contact sheet
+530s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.3.0
[+5s] simulator F852F897-E237-4900-A00E-504F5C61EED1: booting
[+306s] frames.swift compile failed (run.sh uses 'swift' instead)
[+309s] Pillow install failed
[+331s] simulator booted
[+371s] fps.swift compiled
[+371s] all ready
