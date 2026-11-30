SUMMARY: PASS. launched, still running, crash reports 0, steps 9 ok / 0 failed, expects 0 passed / 0 failed

app: lab.gamemaker.primaryincident (App)
simulator: iPhone SE B0784041-4057-4B9E-85B9-5C63C5C0D0B2
Mach-O 64-bit executable x86_64
lab.gamemaker.primaryincident: 15035
launched (try 1)
## input steps
input tool: axe 1.6.0
screen: 375x667 points (steps may give X and Y in points or as 50%)
tap 50% 50%
tap 50% 50%
shot 0-boot-menu
holdov "Space" 0.4s (at 89.9% 88.5%)
shot 1-after-space
holdov "OK" 0.4s (at 14.1% 86.9%)
holdov "OK" 0.4s (at 14.1% 86.9%)
shot 2-in-game
joy "Joystick" right 1.5s (touch at 22.3% 25.5%)
joy "Joystick" down 1.5s (touch at 8.5% 17.7%)
shot 3-after-move
holdov "Menu" 0.4s (at 36.9% 85.9%)
shot 4-menu-open
holdov "Back" 0.4s (at 24.1% 75.6%)
shot 5-menu-closed
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 20s
## first distinct errors (app output, then system log)
sim-console.log:189: VM: The exception handler frame stack is 0, but we have a pending exception to be dispatched! This would've technically crashed the game in the original runner... or we aren't handling exceptions correctly. We'll swallow the exception and hope for the best... (Exception: CALLV with unresolvable function reference)   [x17620 similar]
sim-applog.log:2: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:77: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:84: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:132: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:133: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:134: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:233: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1459  Could not load preset file, invalid model/product name!
sim-applog.log:295: [com.apple.network:activity] <nw_activity 50:1 [B331CAF0-5CAB-493D-B3A2-F67EBD30B5F6] (global parent) (reporting strategy default) complete (reason failure)> complete with reason 3 (failure), duration 16464ms
sim-applog.log:296: [com.apple.network:activity] <nw_activity 50:2 [8E9167EB-F278-47BB-B152-C2ACD9D45608] (reporting strategy default) complete (reason failure)> complete with reason 3 (failure), duration 16464ms
sim-applog.log:297: [com.apple.network:activity] Unsetting the global parent activity <nw_activity 50:1 [B331CAF0-5CAB-493D-B3A2-F67EBD30B5F6] (global parent) (reporting strategy default) complete (reason failure)>
sim-applog.log:299: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
sim-applog.log:325: [com.apple.UIKit:SystemGestureGate] <0x105408b10> Gesture: Failed to receive system gesture state notification before next touch   [x2 similar]
## last lines of the app's output
VM: [gml_Script_draw_text_scribble] CALLV with unresolvable function reference (type=0, codeIndex=-1)
VM: The exception handler frame stack is 0, but we have a pending exception to be dispatched! This would've technically crashed the game in the original runner... or we aren't handling exceptions correctly. We'll swallow the exception and hope for the best... (Exception: CALLV with unresolvable function reference)
VM: [gml_Script_draw_text_scribble] CALLV with unresolvable function reference (type=0, codeIndex=-1)
VM: The exception handler frame stack is 0, but we have a pending exception to be dispatched! This would've technically crashed the game in the original runner... or we aren't handling exceptions correctly. We'll swallow the exception and hope for the best... (Exception: CALLV with unresolvable function reference)
VM: [gml_Script_draw_text_scribble] CALLV with unresolvable function reference (type=0, codeIndex=-1)
VM: The exception handler frame stack is 0, but we have a pending exception to be dispatched! This would've technically crashed the game in the original runner... or we aren't handling exceptions correctly. We'll swallow the exception and hope for the best... (Exception: CALLV with unresolvable function reference)
VM: [gml_Script_draw_text_scribble] CALLV with unresolvable function reference (type=0, codeIndex=-1)
VM: The exception handler frame stack is 0, but we have a pending exception to be dispatched! This would've technically crashed the game in the original runner... or we aren't handling exceptions correctly. We'll swallow the exception and hope for the best... (Exception: CALLV with unresolvable function reference)
VM: [gml_Script_draw_text_scribble] CALLV with unresolvable function reference (type=0, codeIndex=-1)
VM: The exception handler frame stack is 0, but we have a pending exception to be dispatched! This would've technically crashed the game in the original runner... or we aren't handling exceptions correctly. We'll swallow the exception and hope for the best... (Exception: CALLV with unresolvable function reference)
VM: [gml_Script_draw_text_scribble] CALLV with unresolvable function reference (type=0, codeIndex=-1)
VM: The exception handler frame stack is 0, but we have a pending exception to be dispatched! This would've technically crashed the game in the original runner... or we aren't handling exceptions correctly. We'll swallow the exception and hope for the best... (Exception: CALLV with unresolvable function reference)
VM: [gml_Script_draw_text_scribble] CALLV with unresolvable function reference (type=0, codeIndex=-1)
VM: The exception handler frame stack is 0, but we have a pending exception to be dispatched! This would've technically crashed the game in the original runner... or we aren't handling exceptions correctly. We'll swallow the exception and hope for the best... (Exception: CALLV with unresolvable function reference)
VM: [gml_Script_draw_text_scribble] CALLV with unresolvable function reference (type=0, codeIndex=-1)
VM: The exception handler frame stack is 0, but we have a pending exception to be dispatched! This would've technically crashed the game in the original runner... or we aren't handling exceptions correctly. We'll swallow the exception and hope for the best... (Exception: CALLV with unresolvable function reference)
VM: [gml_Script_draw_text_scribble] CALLV with unresolvable function reference (type=0, codeIndex=-1)
VM: The exception handler frame stack is 0, but we have a pending exception to be dispatched! This would've technically crashed the game in the original runner... or we aren't handling exceptions correctly. We'll swallow the exception and hope for the best... (Exception: CALLV with unresolvable function reference)
VM: [gml_Script_draw_text_scribble] CALLV with unresolvable function reference (type=0, codeIndex=-1)
VM: The exception handler frame stack is 0, but we have a pending exception to be dispatched! This would've technically crashed the game in the original runner... or we aren't handling exceptions correctly. We'll swallow the exception and hope for the best... (Exception: CALLV with unresolvable function reference)
VM: [gml_Script_draw_text_scribble] CALLV with unresolvable function reference (type=0, codeIndex=-1)
VM: The exception handler frame stack is 0, but we have a pending exception to be dispatched! This would've technically crashed the game in the original runner... or we aren't handling exceptions correctly. We'll swallow the exception and hope for the best... (Exception: CALLV with unresolvable function reference)
VM: [gml_Script_draw_text_scribble] CALLV with unresolvable function reference (type=0, codeIndex=-1)
VM: The exception handler frame stack is 0, but we have a pending exception to be dispatched! This would've technically crashed the game in the original runner... or we aren't handling exceptions correctly. We'll swallow the exception and hope for the best... (Exception: CALLV with unresolvable function reference)
VM: [gml_Script_draw_text_scribble] CALLV with unresolvable function reference (type=0, codeIndex=-1)
VM: The exception handler frame stack is 0, but we have a pending exception to be dispatched! This would've technically crashed the game in the original runner... or we aren't handling exceptions correctly. We'll swallow the exception and hope for the best... (Exception: CALLV with unresolvable function reference)
VM: [gml_Script_draw_text_scribble] CALLV with unresolvable function reference (type=0, codeIndex=-1)
VM: The exception handler frame stack is 0, but we have a pending exception to be dispatched! This would've technically crashed the game in the original runner... or we aren't handling exceptions correctly. We'll swallow the exception and hope for the best... (Exception: CALLV with unresolvable function reference)
VM: [gml_Script_draw_text_scribble] CALLV with unresolvable function reference (type=0, codeIndex=-1)
VM: The exception handler frame stack is 0, but we have a pending exception to be dispatched! This would've technically crashed the game in the original runner... or we aren't handling exceptions correctly. We'll swallow the exception and hope for the best... (Exception: CALLV with unresolvable function reference)
VM: [gml_Script_draw_text_scribble] CALLV with unresolvable function reference (type=0, codeIndex=-1)
VM: The exception handler frame stack is 0, but we have a pending exception to be dispatched! This would've technically crashed the game in the original runner... or we aren't handling exceptions correctly. We'll swallow the exception and hope for the best... (Exception: CALLV with unresolvable function reference)
VM: [gml_Script_draw_text_scribble] CALLV with unresolvable function reference (type=0, codeIndex=-1)
VM: The exception handler frame stack is 0, but we have a pending exception to be dispatched! This would've technically crashed the game in the original runner... or we aren't handling exceptions correctly. We'll swallow the exception and hope for the best... (Exception: CALLV with unresolvable function reference)
VM: [gml_Script_draw_text_scribble] CALLV with unresolvable function reference (type=0, codeIndex=-1)
VM: The exception handler frame stack is 0, but we have a pending exception to be dispatched! This would've technically crashed the game in the original runner... or we aren't handling exceptions correctly. We'll swallow the exception and hope for the best... (Exception: CALLV with unresolvable function reference)
VM: [gml_Script_draw_text_scribble] CALLV with unresolvable function reference (type=0, codeIndex=-1)
VM: The exception handler frame stack is 0, but we have a pending exception to be dispatched! This would've technically crashed the game in the original runner... or we aren't handling exceptions correctly. We'll swallow the exception and hope for the best... (Exception: CALLV with unresolvable function reference)
VM: [gml_Script_draw_text_scribble] CALLV with unresolvable function reference (type=0, codeIndex=-1)
VM: The exception handler frame stack is 0, but we have a pending exception to be dispatched! This would've technically crashed the game in the original runner... or we aren't handling exceptions correctly. We'll swallow the exception and hope for the best... (Exception: CALLV with unresolvable function reference)
## app's system log (last lines, full in sim-applog.log)
2026-11-30 21:24:00.780 E  App[15035:b2c2] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-11-30 21:24:00.781 E  App[15035:b2c2] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-11-30 21:24:01.118 E  App[15035:b2c2] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-11-30 21:24:07.679 E  App[15035:b2c2] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-11-30 21:24:09.335 E  App[15035:b2c2] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-11-30 21:24:09.335 E  App[15035:b2c2] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-11-30 21:24:11.219 E  App[15035:b2c2] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-11-30 21:24:11.219 E  App[15035:b2c2] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-11-30 21:24:12.963 E  App[15035:b2c2] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-11-30 21:24:16.848 E  App[15035:b2c2] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-11-30 21:24:18.357 E  App[15035:b2c2] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-11-30 21:24:18.357 E  App[15035:b2c2] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-11-30 21:24:18.357 E  App[15035:b2c2] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-11-30 21:24:44.928 E  App[15035:b2c2] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-11-30 21:24:45.036 E  App[15035:b2c2] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-11-30 21:24:45.326 E  App[15035:b2c2] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-11-30 21:24:59.626 E  App[15035:b2c2] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-11-30 21:24:59.672 E  App[15035:b2c2] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-11-30 21:27:04.710 E  App[15035:b2c2] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-11-30 21:27:41.413 E  App[15035:b2c2] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-11-30 21:27:42.477 E  App[15035:b2c2] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-11-30 21:27:42.753 E  App[15035:b2c2] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-11-30 21:27:44.058 E  App[15035:b2c2] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-11-30 21:27:47.144 E  App[15035:b2c2] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-11-30 21:28:01.209 E  App[15035:b2c2] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
