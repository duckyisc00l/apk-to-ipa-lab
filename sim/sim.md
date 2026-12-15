SUMMARY: PASS. launched, still running, crash reports 0, steps 2 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.diceroller (DiceRoller)
simulator: iPhone 17 7A654C94-4A1D-4F23-8C91-662448C37039
Mach-O 64-bit executable arm64
com.duckyisc00l.diceroller: 21068
launched (try 1)
## input steps
input tool: axe 1.6.0
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot home
sample idle (8s), busiest stack tops:
tap 8% 24%
shot rolling
sample rolling (8s), busiest stack tops:
shot rolled
tap 8% 57%
shot quick-roll
fps: median 4, p10 4, best 4 over 1 seconds of motion (129 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-console.log:3: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:4: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:63: E/godot: ERROR: Couldn't open directory at path "user://dicesets_v1/".
sim-console.log:72: objc[21068]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x12179c310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:79: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:93: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:134: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:174: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:175: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:208: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
sim-applog.log:272: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1461  Could not load preset file, invalid model/product name!
sim-applog.log:284: [com.apple.coreaudio:AQ]        LoudnessManager.mm:1755  ReadPListFile: unable to open stream for LoudnessManager plist
## smoothness (perf probe)
perf: probe on
perf: first frame 4862 ms after launch, 820 ms after main()
perf: stall 284 ms = app code (taps, posts) 256 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 42 ms (13 views), other 0 ms
perf: flat views 7, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 126 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 115 ms), drawing 0 ms (8 views), other 126 ms
perf:   by view class (own ms x calls): FrameLayout 115 ms (measure 0.0 x12, layout 115.7 x8)
perf: 2 frames, main thread stalls 3 over 16.7 ms, 2 over 50 ms, longest 284.8 ms, runtime work 2 us avg, 2 us max | so far 1 s drawing, 3 stalls, 2 over 50 ms, longest 284.8 ms, work max 2 us
perf: warmed 9 view classes in 750 ms (background)
perf: text input warmed in 63 ms
perf: stall 66 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 66 ms
perf: GL frames shown 1, first one (2250x1146)
perf: GL frames shown 1, first one (2250x1146)
perf: stall 453 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 453 ms
perf: stall 209 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 209 ms
perf: stall 156 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 156 ms
perf: stall 78 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 78 ms
perf: stall 69 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 69 ms
perf: stall 63 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 63 ms
perf: GL frames shown 10, 0.0 fps since the first (2250x1146)
perf: stall 23324 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 23324 ms
perf: main thread busy 711 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: main thread busy 805 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: stall 3242 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 3242 ms
perf: main thread busy 716 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: stall 15383 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 15383 ms
perf: main thread busy 734 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: main thread busy 8442 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: main thread busy 9458 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: main thread busy 10697 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: stall 11355 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 11355 ms
perf: touch on org.godotengine.godot.GodotGLRenderView, which took it
perf: stall 218 ms = app code (taps, posts) 4 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 3 ms (1 views), other 210 ms
perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
perf: stall 74 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 74 ms
perf: stall 84 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 84 ms
perf: touch on org.godotengine.godot.GodotGLRenderView, which took it
perf: stall 115 ms = app code (taps, posts) 3 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (1 views), other 108 ms
perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
## last lines of the app's output

E/godot:    at: push_warning (core/variant/variant_utility.cpp:1118)

2026-12-15 10:20:59.239 DiceRoller[21068:58783] V/Godot: OnGodotSetupCompleted
E/godot: ERROR: Couldn't open directory at path "user://dicesets_v1/".

E/godot:    at: get_files_at (core/io/dir_access.cpp:571)

2026-12-15 10:20:59.289 DiceRoller[21068:58783] V/Godot: OnGodotMainLoopStarted
2026-12-15 10:21:00.729 DiceRoller[21068:58978] D/ProfileInstaller: Installing profile for net.canvoki.godot_dice_roller
2026-12-15 10:21:25.238 DiceRoller[21068:58684] ax: check ok, 0 views hold painted text, 0 elements
2026-12-15 10:23:29.709 DiceRoller[21068:58684] perf: stall 453 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 453 ms
2026-12-15 10:23:29.918 DiceRoller[21068:58684] perf: stall 209 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 209 ms
objc[21068]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x12179c310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebKit.axbundle/WebKit (0x11eb8c398). This may cause spurious casting failures and mysterious crashes. One of the duplicates must be removed or renamed.
2026-12-15 10:23:31.603 DiceRoller[21068:58684] perf: stall 156 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 156 ms
2026-12-15 10:23:31.761 DiceRoller[21068:58684] perf: stall 78 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 78 ms
2026-12-15 10:23:33.084 DiceRoller[21068:58684] perf: stall 69 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 69 ms
2026-12-15 10:24:51.105 DiceRoller[21068:58684] perf: stall 63 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 63 ms
2026-12-15 10:24:58.378 DiceRoller[21068:58783] perf: GL frames shown 10, 0.0 fps since the first (2250x1146)
2026-12-15 10:25:18.132 DiceRoller[21068:58684] perf: stall 23324 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 23324 ms
2026-12-15 10:25:18.141 DiceRoller[21068:58759] perf: main thread busy 711 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
2026-12-15 10:25:21.876 DiceRoller[21068:58759] perf: main thread busy 805 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
2026-12-15 10:25:21.878 DiceRoller[21068:58684] perf: stall 3242 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 3242 ms
2026-12-15 10:25:37.249 DiceRoller[21068:58759] perf: main thread busy 716 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
2026-12-15 10:25:37.262 DiceRoller[21068:58684] perf: stall 15383 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 15383 ms
2026-12-15 10:25:46.096 DiceRoller[21068:58759] perf: main thread busy 734 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
2026-12-15 10:25:47.112 DiceRoller[21068:58759] perf: main thread busy 8442 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
2026-12-15 10:25:48.347 DiceRoller[21068:58759] perf: main thread busy 9458 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
2026-12-15 10:25:48.960 DiceRoller[21068:58759] perf: main thread busy 10697 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
2026-12-15 10:25:49.112 DiceRoller[21068:58684] perf: stall 11355 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 11355 ms
I/lx-jni: native first called: Java_org_godotengine_godot_GodotLib_shouldDispatchInputToRenderThread
2026-12-15 10:26:15.506 DiceRoller[21068:58684] perf: touch on org.godotengine.godot.GodotGLRenderView, which took it
2026-12-15 10:26:15.526 DiceRoller[21068:58684] perf: stall 218 ms = app code (taps, posts) 4 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 3 ms (1 views), other 210 ms
2026-12-15 10:26:15.814 DiceRoller[21068:58684] perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
I/lx-jni: native first called: Java_org_godotengine_godot_GodotLib_dispatchTouchEvent
2026-12-15 10:26:18.683 DiceRoller[21068:58684] perf: stall 74 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 74 ms
2026-12-15 10:26:51.985 DiceRoller[21068:58684] perf: stall 84 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 84 ms
2026-12-15 10:27:48.581 DiceRoller[21068:58684] perf: touch on org.godotengine.godot.GodotGLRenderView, which took it
2026-12-15 10:27:48.598 DiceRoller[21068:58684] perf: stall 115 ms = app code (taps, posts) 3 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (1 views), other 108 ms
2026-12-15 10:27:48.889 DiceRoller[21068:58684] perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
## app's system log (last lines, full in sim-applog.log)
2026-12-15 10:26:15.413 Df DiceRoller[21068:e53c] perf: touch on org.godotengine.godot.GodotGLRenderView, which took it
2026-12-15 10:26:15.416 Df DiceRoller[21068:e53c] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x1109a0a00; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-15 10:26:15.416 Df DiceRoller[21068:e53c] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-15 10:26:15.416 Df DiceRoller[21068:e53c] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x110a4c000>; contextId: 0x54F4F9EB
2026-12-15 10:26:15.433 Df DiceRoller[21068:e53c] perf: stall 218 ms = app code (taps, posts) 4 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 3 ms (1 views), other 210 ms
2026-12-15 10:26:15.722 Df DiceRoller[21068:e53c] perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
2026-12-15 10:26:16.063 E  DiceRoller[21068:e53c] [com.apple.UIKit:SystemGestureGate] <0x110a2a080> Gesture: System gesture gate timed out.
2026-12-15 10:26:16.127 Df DiceRoller[21068:e53c] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x1109a0a00; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-15 10:26:18.590 Df DiceRoller[21068:e53c] perf: stall 74 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 74 ms
2026-12-15 10:26:18.614 E  DiceRoller[21068:e5ac] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-15 10:26:18.776 E  DiceRoller[21068:e5ac] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-15 10:26:18.927 E  DiceRoller[21068:e5ac] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-15 10:26:51.892 Df DiceRoller[21068:e53c] perf: stall 84 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 84 ms
2026-12-15 10:26:52.428 E  DiceRoller[21068:e5ac] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-15 10:27:48.453 Df DiceRoller[21068:e53c] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.duckyisc00l.diceroller-default
2026-12-15 10:27:48.457 Df DiceRoller[21068:e53c] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x1109a0a00; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-15 10:27:48.457 Df DiceRoller[21068:e53c] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-15 10:27:48.458 Df DiceRoller[21068:e53c] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x110a4c000>; contextId: 0x54F4F9EB
2026-12-15 10:27:48.488 Df DiceRoller[21068:e53c] perf: touch on org.godotengine.godot.GodotGLRenderView, which took it
2026-12-15 10:27:48.492 Df DiceRoller[21068:e53c] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x1109a0a00; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-15 10:27:48.492 Df DiceRoller[21068:e53c] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-15 10:27:48.492 Df DiceRoller[21068:e53c] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x110a4c000>; contextId: 0x54F4F9EB
2026-12-15 10:27:48.506 Df DiceRoller[21068:e53c] perf: stall 115 ms = app code (taps, posts) 3 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (1 views), other 108 ms
2026-12-15 10:27:48.560 Df DiceRoller[21068:e53c] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x1109a0a00; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-15 10:27:48.797 Df DiceRoller[21068:e53c] perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
## where the time went
+0s start
+7s signed
+179s booted, home screen up
+207s installed
+216s launched
+306s watched 30s
+334s input tool ready
+640s steps done
+684s recording turned into GIF and contact sheet
+690s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+3s] AXe ready: v2.3.0
[+11s] Pillow ready
[+22s] frames.swift compiled
[+22s] all ready
