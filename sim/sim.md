SUMMARY: FAIL. launched, still running, crash reports 0, steps 3 ok / 1 failed, expects 1 passed / 0 failed

app: com.duckyisc00l.penduluml (PendulumL)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.penduluml: 11218
launched (try 1)
## input steps
input tool: axe v2.3.0
screen: 402x874 points (steps may give X and Y in points or as 50%)
area app: 402x778 points at 0,62
shot 0-start
tap 50% 85% FAILED: Error: The input was refused. No input was sent.
tap 50% 85% (input stopped part way: may have gone through)
shot 1-after-play
tap 50% 50% (input stopped part way: may have gone through)
tap 50% 50% (try 8)
shot 2-playing
moving: PASS (7.6% of the picture changed in 3 s)
shot 3-later
after the steps: still running
fps: median 6, p10 5, best 8 over 41 seconds of motion (374 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
## input errors (last lines)
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
✓ Tap at (201.0, 451.0) completed successfully
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:3: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:17: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:28: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:30: D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.   [x2 similar]
sim-console.log:31: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:134: lx: dlsym glFramebufferTexture3D: not found
sim-console.log:135: lx: dlsym glGetTexLevelParameterfv: not found
sim-console.log:136: lx: dlsym glGetTexLevelParameteriv: not found
sim-console.log:137: lx: dlsym glTexImage2DMultisample: not found
sim-console.log:138: lx: dlsym glFramebufferTexture: not found
sim-console.log:139: lx: dlsym glProgramUniform1fv: not found   [x4 similar]
sim-console.log:140: lx: dlsym glProgramUniform1iv: not found   [x4 similar]
sim-console.log:147: lx: dlsym glProgramUniformMatrix2fv: not found   [x3 similar]
sim-console.log:150: lx: dlsym glProgramUniformMatrix2x3fv: not found   [x6 similar]
sim-console.log:156: lx: dlsym glProgramUniform1uiv: not found   [x2 similar]
sim-console.log:292: objc[11218]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x16283c310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:79: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:93: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:142: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:143: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:263: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1461  Could not load preset file, invalid model/product name!
sim-applog.log:275: [com.apple.coreaudio:AQ]        LoudnessManager.mm:1755  ReadPListFile: unable to open stream for LoudnessManager plist
sim-applog.log:287: [com.apple.locationd.Core:Core] {"msg":"file does not exist... clearing", "file":/Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/private/var/Managed Preferences/kCFPreferencesCurrentUser/com.apple.CoreMotion.plist, "error":Error Domain=NSCocoaErrorDomain Code=260 "The file “com.apple.CoreMotion.
## smoothness (perf probe)
perf: probe on
perf: first frame 7219 ms after launch, 741 ms after main()
perf: stall 112 ms = app code (taps, posts) 53 ms (inflating 2 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 89 ms (9 views), other 0 ms
perf: flat views 5, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 142 ms (background, from main())
perf: 7 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 112.9 ms, runtime work 4648 us avg, 27471 us max | so far 1 s drawing, 3 stalls, 1 over 50 ms, longest 112.9 ms, work max 27471 us
perf: warmed 33 view classes in 5 ms (background)
perf: text input warmed in 101 ms
perf: stall 109 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 109 ms
perf: flat views 5, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: warmed fallback fonts in 1363 ms (background), each ms: 220 214 15 14 6 156 0 14 17 118 5 87 12 15 1 0 30 0
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.6 ms, runtime work 6643 us avg, 6643 us max | so far 2 s drawing, 4 stalls, 2 over 50 ms, longest 112.9 ms, work max 27471 us
perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
perf: main thread busy 768 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
perf: main thread busy 2168 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
perf: main thread busy 3834 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
perf: main thread busy 4689 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
perf: stall 5109 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 5109 ms
perf: stall 314 ms = app code (taps, posts) 12 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 301 ms
perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
perf: stall 108 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 108 ms
perf: stall 80 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 80 ms
perf: touch on android.view.Window$1, which took it
perf: stall 398 ms = app code (taps, posts) 2 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 34 ms (1 views), other 360 ms
perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
perf: touch on android.view.Window$1, which took it
perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 57 ms
perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
perf: touch on android.view.Window$1, which took it
perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
## last lines of the app's output
    at java.lang.Object.wait(Object.java:197)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:1604)
    at java.lang.Thread.run(Thread.java:2)
I/lx: EGL: frame 300 shown (1206x2334), middle pixel 255,255,255,255
2026-12-24 23:00:57.221 PendulumL[11218:38161] perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
2026-12-24 23:02:02.719 PendulumL[11218:38208] perf: main thread busy 768 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
2026-12-24 23:02:04.387 PendulumL[11218:38208] perf: main thread busy 2168 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
2026-12-24 23:02:04.593 PendulumL[11218:38208] perf: main thread busy 3834 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
2026-12-24 23:02:05.349 PendulumL[11218:38208] perf: main thread busy 4689 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
2026-12-24 23:02:05.766 PendulumL[11218:38161] perf: stall 5109 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 5109 ms
2026-12-24 23:02:06.079 PendulumL[11218:38161] perf: stall 314 ms = app code (taps, posts) 12 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 301 ms
2026-12-24 23:02:07.910 PendulumL[11218:38161] perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
objc[11218]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x16283c310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebKit.axbundle/WebKit (0x15166c398). This may cause spurious casting failures and mysterious crashes. One of the duplicates must be removed or renamed.
2026-12-24 23:02:09.177 PendulumL[11218:38161] perf: stall 108 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 108 ms
2026-12-24 23:02:09.615 PendulumL[11218:38161] perf: stall 80 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 80 ms
I/lx-jni: native first called: onTouchEventNative(JLandroid/view/MotionEvent;IIIIIJJIIIIIIFF)Z
2026-12-24 23:04:32.198 PendulumL[11218:38161] perf: touch on android.view.Window$1, which took it
2026-12-24 23:04:32.260 PendulumL[11218:38161] perf: stall 398 ms = app code (taps, posts) 2 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 34 ms (1 views), other 360 ms
I/Unity: Handle cmd APP_CMD_TOUCH_EVENT(20)
I/Unity: Handle cmd APP_CMD_TOUCH_EVENT(20)
2026-12-24 23:04:32.514 PendulumL[11218:38161] perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
lx: stat /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Bundle/Application/1B951554-8CC5-4497-8008-47A4F7C4FDA8/PendulumL.app/droid/base.apk/assets/bin/Data/sharedassets1.assets.resG: Not a directory
lx: stat /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Bundle/Application/1B951554-8CC5-4497-8008-47A4F7C4FDA8/PendulumL.app/droid/base.apk/assets/bin/Data/sharedassets1.assets.res: Not a directory
D/GameActivity: ************** mainWorkCallback *********
2026-12-24 23:05:41.458 PendulumL[11218:38161] perf: touch on android.view.Window$1, which took it
2026-12-24 23:05:41.464 PendulumL[11218:38161] perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 57 ms
I/Unity: Handle cmd APP_CMD_TOUCH_EVENT(20)
I/Unity: Handle cmd APP_CMD_TOUCH_EVENT(20)
2026-12-24 23:05:41.764 PendulumL[11218:38161] perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
I/Unity: BallR(Clone) (UnityEngine.GameObject)

2026-12-24 23:06:47.797 PendulumL[11218:38161] perf: touch on android.view.Window$1, which took it
I/Unity: Handle cmd APP_CMD_TOUCH_EVENT(20)
I/Unity: Handle cmd APP_CMD_TOUCH_EVENT(20)
2026-12-24 23:06:48.101 PendulumL[11218:38161] perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
I/Unity: BallG(Clone) (UnityEngine.GameObject)

I/lx: EGL: frame 3000 shown (1206x2334), middle pixel 255,255,255,0
## app's system log (last lines, full in sim-applog.log)
2026-12-24 23:05:14.570 E  PendulumL[11218:956e] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-24 23:05:41.438 Df PendulumL[11218:9511] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.duckyisc00l.penduluml-default
2026-12-24 23:05:41.445 Df PendulumL[11218:9511] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x113994a00; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-24 23:05:41.449 Df PendulumL[11218:9511] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-24 23:05:41.450 Df PendulumL[11218:9511] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x113a2c000>; contextId: 0xEFB2ACC5
2026-12-24 23:05:41.458 Df PendulumL[11218:9511] perf: touch on android.view.Window$1, which took it
2026-12-24 23:05:41.460 Df PendulumL[11218:9511] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x113994a00; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-24 23:05:41.460 Df PendulumL[11218:9511] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-24 23:05:41.460 Df PendulumL[11218:9511] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x113a2c000>; contextId: 0xEFB2ACC5
2026-12-24 23:05:41.464 Df PendulumL[11218:9511] perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 57 ms
2026-12-24 23:05:41.465 Df PendulumL[11218:9511] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x113994a00; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-24 23:05:41.764 Df PendulumL[11218:9511] perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
2026-12-24 23:06:08.542 E  PendulumL[11218:956e] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-24 23:06:21.257 E  PendulumL[11218:956e] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-24 23:06:47.792 Df PendulumL[11218:9511] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.duckyisc00l.penduluml-default
2026-12-24 23:06:47.793 Df PendulumL[11218:9511] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x113994a00; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-24 23:06:47.793 Df PendulumL[11218:9511] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-24 23:06:47.793 Df PendulumL[11218:9511] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x113a2c000>; contextId: 0xEFB2ACC5
2026-12-24 23:06:47.797 Df PendulumL[11218:9511] perf: touch on android.view.Window$1, which took it
2026-12-24 23:06:47.800 Df PendulumL[11218:9511] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x113994a00; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-24 23:06:47.800 Df PendulumL[11218:9511] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-24 23:06:47.800 Df PendulumL[11218:9511] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x113a2c000>; contextId: 0xEFB2ACC5
2026-12-24 23:06:47.801 Df PendulumL[11218:9511] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x113994a00; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-24 23:06:48.101 Df PendulumL[11218:9511] perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
2026-12-24 23:07:10.099 E  PendulumL[11218:956e] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
## where the time went
+0s start
+0s simulator booted by prep.sh
+18s signed
+18s booted, home screen up
+24s installed
+31s launched
+148s watched 45s
+149s input tool ready
+473s steps done
+530s recording turned into GIF and contact sheet
+538s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.3.0
[+5s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+69s] Pillow ready
[+203s] simulator booted
[+268s] frames.swift compiled
[+324s] fps.swift compiled
[+324s] all ready
