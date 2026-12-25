SUMMARY: FAIL. launched, still running, crash reports 0, steps 5 ok / 0 failed, expects 0 passed / 1 failed

app: com.duckyisc00l.bouncingorb (BouncingOrb)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.bouncingorb: 25168
launched (try 1)
## input steps
input tool: axe v2.3.0
screen: 874x402 points (steps may give X and Y in points or as 50%)
landscape: the screen was measured sideways already (874x402 points), taps go as they are
area app: 750x382 points at 62,0
shot 0-start
tap 50% 71% (try 7)
shot 1-levels
tap 25% 38% (try 7)
shot 1b-level-1
tap 90% 85% (try 4)
tap 90% 85%
shot 2-playing
moving: FAIL (0.0% of the picture changed in 3 s: it stands still)
tap 10% 85% (try 8)
shot 3-later
after the steps: still running
fps: no motion seen (377 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:32: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:35: D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.   [x2 similar]
sim-console.log:36: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:50: droid-missing: android.view.View.setOnCapturedPointerListener()   [x2 similar]
sim-console.log:85: E/Unity: java.lang.ClassNotFoundException: com.google.android.play.core.assetpacks.AssetPackManager   [x2 similar]
sim-console.log:141: lx: dlsym glFramebufferTexture3D: not found
sim-console.log:142: lx: dlsym glGetTexLevelParameterfv: not found
sim-console.log:143: lx: dlsym glGetTexLevelParameteriv: not found
sim-console.log:144: lx: dlsym glTexImage2DMultisample: not found
sim-console.log:145: lx: dlsym glFramebufferTexture: not found
sim-console.log:146: lx: dlsym glProgramUniform1fv: not found   [x4 similar]
sim-console.log:147: lx: dlsym glProgramUniform1iv: not found   [x4 similar]
sim-console.log:154: lx: dlsym glProgramUniformMatrix2fv: not found   [x3 similar]
sim-console.log:157: lx: dlsym glProgramUniformMatrix2x3fv: not found   [x6 similar]
sim-console.log:163: lx: dlsym glProgramUniform1uiv: not found   [x2 similar]
sim-console.log:188: objc[25168]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x1199b8310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:84: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:98: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:144: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:145: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:268: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1461  Could not load preset file, invalid model/product name!
sim-applog.log:280: [com.apple.coreaudio:AQ]        LoudnessManager.mm:1755  ReadPListFile: unable to open stream for LoudnessManager plist
... and 1 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: warmed the main font in 156 ms (background, from main())
perf: first frame 3534 ms after launch, 908 ms after main()
perf: stall 102 ms = app code (taps, posts) 46 ms (inflating 2 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 54 ms (9 views), other 1 ms
perf: flat views 5, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 55 ms = app code (taps, posts) 51 ms (inflating 0 ms, 0 layouts), frame pass 51 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 0 ms
perf: stall 209 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 209 ms
perf: 6 frames, main thread stalls 8 over 16.7 ms, 3 over 50 ms, longest 209.6 ms, runtime work 10439 us avg, 51764 us max | so far 1 s drawing, 8 stalls, 3 over 50 ms, longest 209.6 ms, work max 51764 us
perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
perf: warmed 33 view classes in 28 ms (background)
perf: text input warmed in 75 ms
perf: stall 81 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 81 ms
perf: warmed fallback fonts in 803 ms (background), each ms: 182 88 17 23 4 10 0 10 9 43 3 1 4 6 0 0 0 0
perf: flat views 5, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 168 us avg, 168 us max | so far 2 s drawing, 14 stalls, 5 over 50 ms, longest 209.6 ms, work max 51764 us
perf: touch on com.unity3d.player.UnityPlayerGameActivity$GameActivitySurfaceView, which took it
perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 52 ms
perf: tap redrew nothing in the runtime within 300 ms (#7f080125: a native control, or nothing to change)
perf: touch on com.unity3d.player.UnityPlayerGameActivity$GameActivitySurfaceView, which took it
perf: tap redrew nothing in the runtime within 300 ms (#7f080125: a native control, or nothing to change)
perf: touch on com.unity3d.player.UnityPlayerGameActivity$GameActivitySurfaceView, which took it
perf: tap redrew nothing in the runtime within 300 ms (#7f080125: a native control, or nothing to change)
perf: touch on com.unity3d.player.UnityPlayerGameActivity$GameActivitySurfaceView, which took it
perf: tap redrew nothing in the runtime within 300 ms (#7f080125: a native control, or nothing to change)
perf: touch on com.unity3d.player.UnityPlayerGameActivity$GameActivitySurfaceView, which took it
perf: tap redrew nothing in the runtime within 300 ms (#7f080125: a native control, or nothing to change)
## last lines of the app's output
    at java.lang.Thread.run(Thread.java)
2026-12-25 00:41:30.109 BouncingOrb[25168:72939] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:9964)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:69)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-25 00:41:30.111 BouncingOrb[25168:72939] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:113)
2026-12-25 00:41:30.112 BouncingOrb[25168:72939] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:213)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-25 00:41:30.112 BouncingOrb[25168:72939] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15192)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-25 00:41:30.112 BouncingOrb[25168:72939] droid-thread: Thread-11 RUNNABLE
I/lx: EGL: frame 300 shown (2250x1146), middle pixel 50,80,97,255
I/lx-jni: native first called: onTouchEventNative(JLandroid/view/MotionEvent;IIIIIJJIIIIIIFF)Z
2026-12-25 00:42:51.647 BouncingOrb[25168:72684] perf: touch on com.unity3d.player.UnityPlayerGameActivity$GameActivitySurfaceView, which took it
2026-12-25 00:42:51.651 BouncingOrb[25168:72684] perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 52 ms
2026-12-25 00:42:51.949 BouncingOrb[25168:72684] perf: tap redrew nothing in the runtime within 300 ms (#7f080125: a native control, or nothing to change)
2026-12-25 00:43:49.801 BouncingOrb[25168:72684] perf: touch on com.unity3d.player.UnityPlayerGameActivity$GameActivitySurfaceView, which took it
2026-12-25 00:43:50.116 BouncingOrb[25168:72684] perf: tap redrew nothing in the runtime within 300 ms (#7f080125: a native control, or nothing to change)
2026-12-25 00:44:30.363 BouncingOrb[25168:72684] perf: touch on com.unity3d.player.UnityPlayerGameActivity$GameActivitySurfaceView, which took it
2026-12-25 00:44:30.674 BouncingOrb[25168:72684] perf: tap redrew nothing in the runtime within 300 ms (#7f080125: a native control, or nothing to change)
2026-12-25 00:44:38.957 BouncingOrb[25168:72684] perf: touch on com.unity3d.player.UnityPlayerGameActivity$GameActivitySurfaceView, which took it
2026-12-25 00:44:39.271 BouncingOrb[25168:72684] perf: tap redrew nothing in the runtime within 300 ms (#7f080125: a native control, or nothing to change)
2026-12-25 00:45:33.084 BouncingOrb[25168:72684] perf: touch on com.unity3d.player.UnityPlayerGameActivity$GameActivitySurfaceView, which took it
2026-12-25 00:45:33.393 BouncingOrb[25168:72684] perf: tap redrew nothing in the runtime within 300 ms (#7f080125: a native control, or nothing to change)
## app's system log (last lines, full in sim-applog.log)
2026-12-25 00:44:30.373 Df BouncingOrb[25168:11bec] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x110580900; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-25 00:44:30.373 Df BouncingOrb[25168:11bec] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-25 00:44:30.373 Df BouncingOrb[25168:11bec] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x110650400>; contextId: 0xBA642681
2026-12-25 00:44:30.385 Df BouncingOrb[25168:11bec] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x110580900; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-25 00:44:30.674 Df BouncingOrb[25168:11bec] perf: tap redrew nothing in the runtime within 300 ms (#7f080125: a native control, or nothing to change)
2026-12-25 00:44:38.956 Df BouncingOrb[25168:11bec] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.duckyisc00l.bouncingorb-default
2026-12-25 00:44:38.957 Df BouncingOrb[25168:11bec] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x110580900; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-25 00:44:38.957 Df BouncingOrb[25168:11bec] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-25 00:44:38.957 Df BouncingOrb[25168:11bec] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x110650400>; contextId: 0xBA642681
2026-12-25 00:44:38.957 Df BouncingOrb[25168:11bec] perf: touch on com.unity3d.player.UnityPlayerGameActivity$GameActivitySurfaceView, which took it
2026-12-25 00:44:38.968 Df BouncingOrb[25168:11bec] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x110580900; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-25 00:44:38.968 Df BouncingOrb[25168:11bec] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-25 00:44:38.968 Df BouncingOrb[25168:11bec] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x110650400>; contextId: 0xBA642681
2026-12-25 00:44:38.968 Df BouncingOrb[25168:11bec] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x110580900; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-25 00:44:39.271 Df BouncingOrb[25168:11bec] perf: tap redrew nothing in the runtime within 300 ms (#7f080125: a native control, or nothing to change)
2026-12-25 00:45:33.081 Df BouncingOrb[25168:11bec] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.duckyisc00l.bouncingorb-default
2026-12-25 00:45:33.082 Df BouncingOrb[25168:11bec] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x110580900; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-25 00:45:33.082 Df BouncingOrb[25168:11bec] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-25 00:45:33.082 Df BouncingOrb[25168:11bec] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x110650400>; contextId: 0xBA642681
2026-12-25 00:45:33.084 Df BouncingOrb[25168:11bec] perf: touch on com.unity3d.player.UnityPlayerGameActivity$GameActivitySurfaceView, which took it
2026-12-25 00:45:33.090 Df BouncingOrb[25168:11bec] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x110580900; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-25 00:45:33.090 Df BouncingOrb[25168:11bec] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-25 00:45:33.090 Df BouncingOrb[25168:11bec] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x110650400>; contextId: 0xBA642681
2026-12-25 00:45:33.101 Df BouncingOrb[25168:11bec] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x110580900; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-25 00:45:33.393 Df BouncingOrb[25168:11bec] perf: tap redrew nothing in the runtime within 300 ms (#7f080125: a native control, or nothing to change)
## where the time went
+0s start
+0s simulator booted by prep.sh
+1s signed
+1s booted, home screen up
+14s installed
+17s launched
+73s watched 45s
+73s input tool ready
+326s steps done
+356s recording turned into GIF and contact sheet
+362s logs read, done
### prep.sh (background, from job start)
[+3s] AXe ready: v2.3.0
[+6s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+77s] Pillow ready
[+210s] simulator booted
[+307s] frames.swift compile failed (run.sh uses 'swift' instead)
[+360s] fps.swift compiled
[+360s] all ready
