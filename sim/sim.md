SUMMARY: PASS. launched, still running, crash reports 0, steps 4 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.pendulum (Pendulum)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.pendulum: 76674
launched (try 1)
## input steps
input tool: axe v2.3.0
screen: 402x874 points (steps may give X and Y in points or as 50%)
area app: 402x778 points at 0,62
shot 0-start
tap 50% 85% (try 4)
tap 50% 85% (try 4)
shot 1-after-play
tap 50% 50% (try 6)
tap 50% 50% (try 5)
shot 2-playing
shot 3-later
after the steps: still running
fps: median 7, p10 5, best 9 over 36 seconds of motion (377 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:28: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:30: D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.   [x2 similar]
sim-console.log:31: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:82: droid-missing: system service android.app.GameManager   [x2 similar]
sim-console.log:131: objc[76674]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x11a6e0310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-console.log:133: lx: dlsym glFramebufferTexture3D: not found
sim-console.log:134: lx: dlsym glGetTexLevelParameterfv: not found
sim-console.log:135: lx: dlsym glGetTexLevelParameteriv: not found
sim-console.log:136: lx: dlsym glTexImage2DMultisample: not found
sim-console.log:137: lx: dlsym glFramebufferTexture: not found
sim-console.log:138: lx: dlsym glProgramUniform1fv: not found   [x4 similar]
sim-console.log:139: lx: dlsym glProgramUniform1iv: not found   [x4 similar]
sim-console.log:146: lx: dlsym glProgramUniformMatrix2fv: not found   [x3 similar]
sim-console.log:149: lx: dlsym glProgramUniformMatrix2x3fv: not found   [x6 similar]
sim-console.log:155: lx: dlsym glProgramUniform1uiv: not found   [x2 similar]
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:84: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:98: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:144: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:150: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:151: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:210: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
sim-applog.log:278: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1461  Could not load preset file, invalid model/product name!
... and 2 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: warmed the main font in 225 ms (background, from main())
perf: first frame 7951 ms after launch, 1182 ms after main()
perf: stall 143 ms = app code (taps, posts) 85 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 70 ms (9 views), other 0 ms
perf: flat views 5, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 58 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (2 views), other 58 ms
perf: stall 75 ms = app code (taps, posts) 39 ms (inflating 0 ms, 0 layouts), frame pass 39 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 0 ms
perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 51 ms
perf: stall 222 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 222 ms
perf: 5 frames, main thread stalls 6 over 16.7 ms, 5 over 50 ms, longest 222.0 ms, runtime work 10031 us avg, 39882 us max | so far 1 s drawing, 6 stalls, 5 over 50 ms, longest 222.0 ms, work max 39882 us
perf: stall 107 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 107 ms
perf: warmed 33 view classes in 12 ms (background)
perf: text input warmed in 47 ms
perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
perf: flat views 5, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 861 us avg, 861 us max | so far 2 s drawing, 10 stalls, 7 over 50 ms, longest 222.0 ms, work max 39882 us
perf: warmed fallback fonts in 1208 ms (background), each ms: 219 150 40 13 6 41 17 28 52 12 30 23 118 28 5 0 1 0
perf: touch on android.view.Window$1, which took it
perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
perf: touch on android.view.Window$1, which took it
perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
perf: touch on android.view.Window$1, which took it
perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
perf: touch on android.view.Window$1, which took it
perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
perf: stall 545 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 545 ms
## last lines of the app's output
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java:837)
2026-12-23 01:29:45.737 Pendulum[76674:189686] droid-thread: Thread-11 RUNNABLE
2026-12-23 01:29:45.737 Pendulum[76674:189686] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:991)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:44)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:18)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:837)
I/lx-jni: native first called: onTouchEventNative(JLandroid/view/MotionEvent;IIIIIJJIIIIIIFF)Z
2026-12-23 01:30:55.099 Pendulum[76674:189500] perf: touch on android.view.Window$1, which took it
I/Unity: Handle cmd APP_CMD_TOUCH_EVENT(20)
I/Unity: Handle cmd APP_CMD_TOUCH_EVENT(20)
2026-12-23 01:30:55.269 Pendulum[76674:189710] E/Unity: UnityGame: GameManager not available.
lx: stat /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Bundle/Application/2AA2E591-409E-4DB3-9255-A6E8298E931E/Pendulum.app/droid/base.apk/assets/bin/Data/sharedassets1.assets.resG: Not a directory
lx: stat /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Bundle/Application/2AA2E591-409E-4DB3-9255-A6E8298E931E/Pendulum.app/droid/base.apk/assets/bin/Data/sharedassets1.assets.res: Not a directory
D/GameActivity: ************** mainWorkCallback *********
2026-12-23 01:30:55.375 Pendulum[76674:189710] E/Unity: UnityGame: GameManager not available.
2026-12-23 01:30:55.422 Pendulum[76674:189500] perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
2026-12-23 01:31:20.565 Pendulum[76674:189500] perf: touch on android.view.Window$1, which took it
I/Unity: Handle cmd APP_CMD_TOUCH_EVENT(20)
I/Unity: Handle cmd APP_CMD_TOUCH_EVENT(20)
2026-12-23 01:31:20.878 Pendulum[76674:189500] perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
I/Unity: BallR(Clone) (UnityEngine.GameObject)

2026-12-23 01:32:19.439 Pendulum[76674:189500] perf: touch on android.view.Window$1, which took it
I/Unity: Handle cmd APP_CMD_TOUCH_EVENT(20)
I/Unity: Handle cmd APP_CMD_TOUCH_EVENT(20)
2026-12-23 01:32:19.750 Pendulum[76674:189500] perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
I/Unity: BallB(Clone) (UnityEngine.GameObject)

2026-12-23 01:32:48.063 Pendulum[76674:189500] perf: touch on android.view.Window$1, which took it
I/Unity: Handle cmd APP_CMD_TOUCH_EVENT(20)
I/Unity: Handle cmd APP_CMD_TOUCH_EVENT(20)
2026-12-23 01:32:48.366 Pendulum[76674:189500] perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
I/Unity: BallG(Clone) (UnityEngine.GameObject)

2026-12-23 01:33:51.003 Pendulum[76674:189500] perf: stall 545 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 545 ms
## app's system log (last lines, full in sim-applog.log)
2026-12-23 01:31:20.567 Df Pendulum[76674:2e43c] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x114234400>; contextId: 0x9B861D61
2026-12-23 01:31:20.568 Df Pendulum[76674:2e43c] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x11417c900; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-23 01:31:20.870 Df Pendulum[76674:2e43c] perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
2026-12-23 01:32:19.429 Df Pendulum[76674:2e43c] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.duckyisc00l.pendulum-default
2026-12-23 01:32:19.429 Df Pendulum[76674:2e43c] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x11417c900; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-23 01:32:19.429 Df Pendulum[76674:2e43c] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-23 01:32:19.429 Df Pendulum[76674:2e43c] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x114234400>; contextId: 0x9B861D61
2026-12-23 01:32:19.431 Df Pendulum[76674:2e43c] perf: touch on android.view.Window$1, which took it
2026-12-23 01:32:19.439 Df Pendulum[76674:2e43c] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x11417c900; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-23 01:32:19.440 Df Pendulum[76674:2e43c] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-23 01:32:19.440 Df Pendulum[76674:2e43c] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x114234400>; contextId: 0x9B861D61
2026-12-23 01:32:19.452 Df Pendulum[76674:2e43c] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x11417c900; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-23 01:32:19.743 Df Pendulum[76674:2e43c] perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
2026-12-23 01:32:48.046 Df Pendulum[76674:2e43c] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.duckyisc00l.pendulum-default
2026-12-23 01:32:48.047 Df Pendulum[76674:2e43c] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x11417c900; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-23 01:32:48.047 Df Pendulum[76674:2e43c] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-23 01:32:48.047 Df Pendulum[76674:2e43c] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x114234400>; contextId: 0x9B861D61
2026-12-23 01:32:48.056 Df Pendulum[76674:2e43c] perf: touch on android.view.Window$1, which took it
2026-12-23 01:32:48.056 Df Pendulum[76674:2e43c] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x11417c900; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-23 01:32:48.057 Df Pendulum[76674:2e43c] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-23 01:32:48.057 Df Pendulum[76674:2e43c] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x114234400>; contextId: 0x9B861D61
2026-12-23 01:32:48.059 Df Pendulum[76674:2e43c] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x11417c900; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-23 01:32:48.359 Df Pendulum[76674:2e43c] perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
2026-12-23 01:33:25.113 E  Pendulum[76674:2e590] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-23 01:33:50.994 Df Pendulum[76674:2e43c] perf: stall 545 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 545 ms
## where the time went
+0s start
+14s signed
+22s booted, home screen up
+27s installed
+35s launched
+92s watched 45s
+92s input tool ready
+287s steps done
+392s recording turned into GIF and contact sheet
+404s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+3s] AXe ready: v2.3.0
[+8s] Pillow ready
[+28s] frames.swift compiled
[+28s] all ready
