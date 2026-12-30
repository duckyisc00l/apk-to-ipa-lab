SUMMARY: PASS. launched, still running, crash reports 0, steps 4 ok / 0 failed, expects 1 passed / 0 failed

app: com.duckyisc00l.pendulum (Pendulum)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.pendulum: 4113
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
area app: 402x874 points at 0,0
shot 0-start
tap 50% 85%
tap 50% 85%
shot 1-after-play
tap 50% 50%
tap 50% 50% (try 3)
shot 2-playing
moving: PASS (7.5% of the picture changed in 3 s)
shot 3-later
after the steps: still running
fps: median 27, p10 17, best 29 over 14 seconds of motion (377 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
memory over 4 min: 214 MB at the end, peak 320 MB (too short a run to see a trend)
## first distinct errors (app output, then system log)
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:79: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:93: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:159: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:160: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:193: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-applog.log:197: D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.   [x2 similar]
sim-applog.log:199: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-applog.log:253: Loading class 'java.util.logging.ConsoleHandler' failed
sim-applog.log:254: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-applog.log:360: [com.apple.coreaudio:AQ]        LoudnessManager.mm:1755  ReadPListFile: unable to open stream for LoudnessManager plist
sim-applog.log:363: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1461  Could not load preset file, invalid model/product name!
sim-applog.log:377: (libCoreFSCache.dylib) fopen failed for data file: errno = 2 (No such file or directory)   [x2 similar]
sim-applog.log:382: [com.apple.locationd.Core:Core] {"msg":"file does not exist... clearing", "file":/Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/private/var/Managed Preferences/kCFPreferencesCurrentUser/com.apple.CoreMotion.plist, "error":Error Domain=NSCocoaErrorDomain Code=260 "The file “com.apple.CoreMotion.
sim-applog.log:569: [com.apple.UIKit:SystemGestureGate] <0x113a09f40> Gesture: Failed to receive system gesture state notification before next touch
## smoothness (perf probe)
perf: before main(): launch command to process start 4 s, process start to main() 9.5 s (loading the program; ps gives whole seconds)
perf: probe on
## last lines of the app's output
2026-12-30 15:47:54.461 Pendulum[4113:19444] perf: probe on
2026-12-30 15:47:54.595 Pendulum[4113:19444] You've implemented -[<UIApplicationDelegate> application:didReceiveRemoteNotification:fetchCompletionHandler:], but you still need to add "remote-notification" to the list of your supported UIBackgroundModes in your Info.plist.
I/IL2CPP: JNI_OnLoad
lx: JNI_OnLoad libil2cpp.so -> 0x10006
lx: JNI_OnLoad libmain.so -> 0x10006
I/lx: ALooper: main thread loop runs on the iOS main queue
lx: JNI_OnLoad libunity.so -> 0x10006
lx: 7 translated libraries started
lx: lib_burst_generated.so code at 0x106774000, data at 0x10c0d4000
lx: libc++_shared.so code at 0x1067c0000, data at 0x10c0e0000
lx: libgame.so code at 0x1068b8000, data at 0x10c0f4000
lx: libil2cpp.so code at 0x1068e0000, data at 0x10c0fc000
lx: libmain.so code at 0x109500000, data at 0x10c674000
lx: libswappywrapper.so code at 0x109504000, data at 0x10c678000
lx: libunity.so code at 0x10953c000, data at 0x10c680000
2026-12-30 15:47:54.860 Pendulum[4113:19444] droid: data in this app's own folder
## app's system log (last lines, full in sim-applog.log)
2026-12-30 15:51:26.525 Df Pendulum[4113:4bf4] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-30 15:51:26.525 Df Pendulum[4113:4bf4] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x113a5c000>; contextId: 0x615EFF28
2026-12-30 15:51:26.526 Df Pendulum[4113:4bf4] perf: touch on android.view.Window$1, which took it
2026-12-30 15:51:26.527 Df Pendulum[4113:4bf4] perf: touch on android.view.Window$1, which took it
2026-12-30 15:51:26.608 Df Pendulum[4113:4bf4] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x113995200; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-30 15:51:26.634 Df Pendulum[4113:4bf4] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x113995200; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-30 15:51:26.634 Df Pendulum[4113:4bf4] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-30 15:51:26.634 Df Pendulum[4113:4bf4] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x113a5c000>; contextId: 0x615EFF28
2026-12-30 15:51:26.937 Df Pendulum[4113:4bf4] perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
2026-12-30 15:51:26.937 Df Pendulum[4113:4bf4] perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
2026-12-30 15:51:37.039 E  Pendulum[4113:4ddf] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-30 15:51:58.991 E  Pendulum[4113:4ddf] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-30 15:52:10.584 E  Pendulum[4113:4ddf] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-30 15:52:26.061 Df Pendulum[4113:4bf4] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.duckyisc00l.pendulum-default
2026-12-30 15:52:26.062 Df Pendulum[4113:4bf4] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x113995200; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-30 15:52:26.062 Df Pendulum[4113:4bf4] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-30 15:52:26.062 Df Pendulum[4113:4bf4] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x113a5c000>; contextId: 0x615EFF28
2026-12-30 15:52:26.067 Df Pendulum[4113:4bf4] perf: touch on android.view.Window$1, which took it
2026-12-30 15:52:26.068 Df Pendulum[4113:4bf4] perf: touch on android.view.Window$1, which took it
2026-12-30 15:52:26.155 Df Pendulum[4113:4bf4] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x113995200; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-30 15:52:26.231 Df Pendulum[4113:4bf4] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x113995200; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-30 15:52:26.231 Df Pendulum[4113:4bf4] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-30 15:52:26.231 Df Pendulum[4113:4bf4] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x113a5c000>; contextId: 0x615EFF28
2026-12-30 15:52:26.537 Df Pendulum[4113:4bf4] perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
2026-12-30 15:52:26.537 Df Pendulum[4113:4bf4] perf: tap redrew nothing in the runtime within 300 ms (#1020012: a native control, or nothing to change)
## where the time went
+0s start
+217s simulator booted by prep.sh
+235s signed
+235s booted, home screen up
+255s installed
+270s launched
+384s watched 45s
+385s input tool ready
+568s steps done
+606s recording turned into GIF and contact sheet
+614s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.4.1
[+11s] Pillow ready
[+28s] frames.swift compiled
[+31s] fps.swift compiled
[+39s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+231s] simulator booted
[+231s] all ready
