SUMMARY: PASS. launched, still running, crash reports 0, steps 2 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.unityhorsepoker (UnityHorsePoker)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.unityhorsepoker: 23062
launched (try 1)
## input steps
input tool: axe v2.3.0
screen: 375x667 points (steps may give X and Y in points or as 50%)
area app: 375x647 points at 0,20
shot 0-start
tap 50% 91% (try 2)
shot 1-called
tap 50% 91%
shot 2-called-again
shot 3-later
after the steps: still running
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:31: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:34: D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.   [x2 similar]
sim-console.log:35: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:51: droid-missing: android.view.View.setOnCapturedPointerListener()   [x2 similar]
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
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:83: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:97: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:147: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:148: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:258: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1459  Could not load preset file, invalid model/product name!
sim-applog.log:270: [com.apple.coreaudio:AQ]        LoudnessManager.mm:1755  ReadPListFile: unable to open stream for LoudnessManager plist
sim-applog.log:282: [com.apple.locationd.Legacy:Generic_deprecated] could not read user kCFPreferencesCurrentUser uid/gid
sim-applog.log:292: [com.apple.locationd.Core:Core] {"msg":"file does not exist... clearing", "file":/Library/Developer/CoreSimulator/Volumes/iOS_23C54/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.2.simruntime/Contents/Resources/RuntimeRoot/private/var/Managed Preferences/kCFPreferencesCurrentUser/com.apple.CoreMotion.plist, "error":Error Domain=NSCocoaErrorDomain Code=260 "The file “com.apple.CoreMotion.
## smoothness (perf probe)
perf: probe on
perf: first frame 3500 ms after launch, 1106 ms after main()
perf: stall 141 ms = app code (taps, posts) 77 ms (inflating 2 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 62 ms (9 views), other 1 ms
perf: flat views 5, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 110 ms (background, from main())
perf: 7 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 141.2 ms, runtime work 5886 us avg, 35023 us max | so far 1 s drawing, 3 stalls, 1 over 50 ms, longest 141.2 ms, work max 35023 us
perf: warmed 33 view classes in 1 ms (background)
perf: flat views 5, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: text input warmed in 80 ms
perf: stall 85 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 85 ms
perf: 1 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 85.1 ms, runtime work 355 us avg, 355 us max | so far 2 s drawing, 4 stalls, 2 over 50 ms, longest 141.2 ms, work max 35023 us
perf: warmed fallback fonts in 798 ms (background), each ms: 141 135 18 12 4 28 0 2 14 9 1 1 5 0 0 0 3 0
perf: touch on com.unity3d.player.UnityPlayerGameActivity$GameActivitySurfaceView, which took it
perf: tap redrew nothing in the runtime within 300 ms (#7f080125: a native control, or nothing to change)
perf: touch on com.unity3d.player.UnityPlayerGameActivity$GameActivitySurfaceView, which took it
perf: tap redrew nothing in the runtime within 300 ms (#7f080125: a native control, or nothing to change)
## last lines of the app's output
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:113)
2026-12-25 00:40:16.671 UnityHorsePoker[23062:65557] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-25 00:40:16.671 UnityHorsePoker[23062:65557] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:2275)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:6)
    at java.lang.Thread.run(Thread.java)
2026-12-25 00:40:16.671 UnityHorsePoker[23062:65557] droid-thread: Thread-11 RUNNABLE
2026-12-25 00:40:16.671 UnityHorsePoker[23062:65557] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-25 00:40:16.672 UnityHorsePoker[23062:65557] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:85)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-25 00:40:16.672 UnityHorsePoker[23062:65557] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:53)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
I/lx-jni: native first called: onTouchEventNative(JLandroid/view/MotionEvent;IIIIIJJIIIIIIFF)Z
2026-12-25 00:41:07.547 UnityHorsePoker[23062:65400] perf: touch on com.unity3d.player.UnityPlayerGameActivity$GameActivitySurfaceView, which took it
2026-12-25 00:41:07.852 UnityHorsePoker[23062:65400] perf: tap redrew nothing in the runtime within 300 ms (#7f080125: a native control, or nothing to change)
2026-12-25 00:41:25.375 UnityHorsePoker[23062:65400] perf: touch on com.unity3d.player.UnityPlayerGameActivity$GameActivitySurfaceView, which took it
2026-12-25 00:41:25.691 UnityHorsePoker[23062:65400] perf: tap redrew nothing in the runtime within 300 ms (#7f080125: a native control, or nothing to change)
## app's system log (last lines, full in sim-applog.log)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-25 00:40:24.985 E  UnityHorsePoker[23062:10043] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-25 00:41:07.528 Df UnityHorsePoker[23062:ff78] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.duckyisc00l.unityhorsepoker-default
2026-12-25 00:41:07.529 Df UnityHorsePoker[23062:ff78] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d3a490; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-25 00:41:07.529 Df UnityHorsePoker[23062:ff78] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-25 00:41:07.529 Df UnityHorsePoker[23062:ff78] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10b51a720>; contextId: 0xEDC6EC61
2026-12-25 00:41:07.547 Df UnityHorsePoker[23062:ff78] perf: touch on com.unity3d.player.UnityPlayerGameActivity$GameActivitySurfaceView, which took it
2026-12-25 00:41:07.549 Df UnityHorsePoker[23062:ff78] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d3a490; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-25 00:41:07.549 Df UnityHorsePoker[23062:ff78] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-25 00:41:07.549 Df UnityHorsePoker[23062:ff78] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10b51a720>; contextId: 0xEDC6EC61
2026-12-25 00:41:07.550 Df UnityHorsePoker[23062:ff78] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d3a490; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-25 00:41:07.852 Df UnityHorsePoker[23062:ff78] perf: tap redrew nothing in the runtime within 300 ms (#7f080125: a native control, or nothing to change)
2026-12-25 00:41:25.372 Df UnityHorsePoker[23062:ff78] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.duckyisc00l.unityhorsepoker-default
2026-12-25 00:41:25.373 Df UnityHorsePoker[23062:ff78] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d3a490; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-25 00:41:25.373 Df UnityHorsePoker[23062:ff78] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-25 00:41:25.373 Df UnityHorsePoker[23062:ff78] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10b51a720>; contextId: 0xEDC6EC61
2026-12-25 00:41:25.375 Df UnityHorsePoker[23062:ff78] perf: touch on com.unity3d.player.UnityPlayerGameActivity$GameActivitySurfaceView, which took it
2026-12-25 00:41:25.386 Df UnityHorsePoker[23062:ff78] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d3a490; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-25 00:41:25.386 Df UnityHorsePoker[23062:ff78] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-25 00:41:25.386 Df UnityHorsePoker[23062:ff78] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10b51a720>; contextId: 0xEDC6EC61
2026-12-25 00:41:25.402 Df UnityHorsePoker[23062:ff78] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d3a490; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-25 00:41:25.691 Df UnityHorsePoker[23062:ff78] perf: tap redrew nothing in the runtime within 300 ms (#7f080125: a native control, or nothing to change)
## where the time went
+0s start
+0s simulator booted by prep.sh
+10s signed
+10s booted, home screen up
+14s installed
+16s launched
+70s watched 45s
+70s input tool ready
+155s steps done
+485s recording turned into GIF and contact sheet
+500s logs read, done
### prep.sh (background, from job start)
[+3s] AXe ready: v2.3.0
[+11s] Pillow ready
[+22s] frames.swift compiled
[+25s] fps.swift compiled
[+31s] simulator 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F: booting
[+266s] simulator booted
[+266s] all ready
