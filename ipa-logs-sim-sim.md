SUMMARY: PASS. launched, still running, crash reports 0, steps 7 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.rota (ROTA)
simulator: iPhone SE E72ADCE3-924A-4B15-95BB-653A8DB412F5
Mach-O 64-bit executable x86_64
com.duckyisc00l.rota: 16003
launched (try 1)
## input steps
input tool: axe 1.6.0
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot 0-title
tap 50% 50%
tap 50% 50%
shot 1-touch-controls
tap 86% 7%
shot 2-tap-x
hold 86% 7% 0.5s
shot 3-main-menu
tap 10% 10%
tap 90% 90%
tap 25% 75%
shot 4-corners
after the steps: still running
fps: median 3, p10 3, best 3 over 2 seconds of motion (199 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 60s
## first distinct errors (app output, then system log)
sim-console.log:11: failed to make complete framebuffer object 8cd6   [x2 similar]
sim-console.log:12: Failed to create frame buffer!   [x2 similar]
sim-applog.log:21: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:129: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:130: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:132: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:144: ERROR: AudioOutputUnitStart failed, code: -50
sim-applog.log:145: at: start (drivers/coreaudio/audio_driver_coreaudio.cpp:249) - AudioOutputUnitStart failed, code: -50
sim-applog.log:211: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1433  Could not load preset file, invalid model/product name!
sim-applog.log:230: ERROR:  does not have a library for the current platform.   [x5 similar]
sim-applog.log:240: ERROR: Failed to init steam api. Is Steam running? Is the plugin activated? Did you do the setup in ProjectSettings > SteamAPI
sim-applog.log:241: at: call (modules/gdscript/gdscript_functions.cpp:775) - Failed to init steam api. Is Steam running? Is the plugin activated? Did you do the setup in ProjectSettings > SteamAPI
sim-applog.log:242: ERROR: You're running an exported build. Steam integration will only work if the game is launched by Steam. Either upload this build to Steam or create a file in the same directory as your exported build named 'steamapp_id.txt' with just your steam app id in it.
sim-applog.log:308: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
sim-applog.log:379: [com.apple.UIKit:SystemGestureGate] <0x109909270> Gesture: Failed to receive system gesture state notification before next touch   [x3 similar]
sim-applog.log:396: [com.apple.network:activity] <nw_activity 50:1 [6B41FFCF-0DBF-4BBB-8E2E-E5C159C12BD2] (global parent) (reporting strategy default) complete (reason failure)> complete with reason 3 (failure), duration 301544ms
sim-applog.log:397: [com.apple.network:activity] <nw_activity 50:2 [2425EF45-6BB0-4E38-8134-29848FCA276A] (reporting strategy default) complete (reason failure)> complete with reason 3 (failure), duration 301543ms
sim-applog.log:398: [com.apple.network:activity] Unsetting the global parent activity <nw_activity 50:1 [6B41FFCF-0DBF-4BBB-8E2E-E5C159C12BD2] (global parent) (reporting strategy default) complete (reason failure)>
## last lines of the app's output
*********** main.m
running app main
2026-12-29 18:29:02.159 ROTA[16003:49089] Warning: Unable to create restoration in progress marker file
Path: /Users/runner/Library/Developer/CoreSimulator/Devices/E72ADCE3-924A-4B15-95BB-653A8DB412F5/data/Containers/Bundle/Application/91B8E39C-7E47-43AC-943F-F82BAA196893/ROTA.app
godot_iphone /Users/runner/Library/Developer/CoreSimulator/Devices/E72ADCE3-924A-4B15-95BB-653A8DB412F5/data/Containers/Bundle/Application/91B8E39C-7E47-43AC-943F-F82BAA196893/ROTA.app/ROTA
cwd /Users/runner/Library/Developer/CoreSimulator/Devices/E72ADCE3-924A-4B15-95BB-653A8DB412F5/data/Containers/Bundle/Application/91B8E39C-7E47-43AC-943F-F82BAA196893/ROTA.app
os created
setting data dir to /Users/runner/Library/Developer/CoreSimulator/Devices/E72ADCE3-924A-4B15-95BB-653A8DB412F5/data/Containers/Data/Application/FD7852A8-9660-4F2C-A28B-DE2FCAD7D2B1/Documents from /Users/runner/Library/Developer/CoreSimulator/Devices/E72ADCE3-924A-4B15-95BB-653A8DB412F5/data/Containers/Data/Application/FD7852A8-9660-4F2C-A28B-DE2FCAD7D2B1/Documents
setup 0
2026-12-29 18:29:05.971 ROTA[16003:49089] Setting up an OpenGL ES 3.0 context. Based on Project Settings "rendering/quality/driver/driver_name"
2026-12-29 18:29:05.972 ROTA[16003:49089] failed to make complete framebuffer object 8cd6
2026-12-29 18:29:05.972 ROTA[16003:49089] Failed to create frame buffer!
******** setting up keyboard input view
******** adding observer for keyboard show/hide
start animation!
## app's system log (last lines, full in sim-applog.log)
2026-12-29 18:34:17.493 Df ROTA[16003:bfc1] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003b43800; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-29 18:34:21.360 Df ROTA[16003:bfc1] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.duckyisc00l.rota-default
2026-12-29 18:34:21.365 Df ROTA[16003:bfc1] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003b43800; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-29 18:34:21.365 Df ROTA[16003:bfc1] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-29 18:34:21.366 Df ROTA[16003:bfc1] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x109909a60>; contextId: 0x95A972C2
2026-12-29 18:34:21.368 Df ROTA[16003:bfc1] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003b43800; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-29 18:34:21.368 Df ROTA[16003:bfc1] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-29 18:34:21.369 Df ROTA[16003:bfc1] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x109909a60>; contextId: 0x95A972C2
2026-12-29 18:34:21.370 Df ROTA[16003:bfc1] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003b43800; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-29 18:34:23.543 Df ROTA[16003:bfc1] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.duckyisc00l.rota-default
2026-12-29 18:34:23.545 Df ROTA[16003:bfc1] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003b43800; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-29 18:34:23.546 Df ROTA[16003:bfc1] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-29 18:34:23.546 Df ROTA[16003:bfc1] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x109909a60>; contextId: 0x95A972C2
2026-12-29 18:34:23.547 Df ROTA[16003:bfc1] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003b43800; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-29 18:34:23.552 Df ROTA[16003:bfc1] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-29 18:34:23.553 Df ROTA[16003:bfc1] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x109909a60>; contextId: 0x95A972C2
2026-12-29 18:34:23.587 Df ROTA[16003:bfc1] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003b43800; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-29 18:34:29.291 E  ROTA[16003:c207] [com.apple.coreaudio:AMCP]  49163          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 18:34:29.291 E  ROTA[16003:c207] [com.apple.coreaudio:AMCP]  49163          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 18:34:29.498 E  ROTA[16003:c207] [com.apple.coreaudio:AMCP]  49163          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 18:34:29.602 E  ROTA[16003:c207] [com.apple.coreaudio:AMCP]  49163          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 18:34:32.950 E  ROTA[16003:c207] [com.apple.coreaudio:AMCP]  49163          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 18:34:33.140 E  ROTA[16003:c207] [com.apple.coreaudio:AMCP]  49163          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 18:34:33.274 E  ROTA[16003:c207] [com.apple.coreaudio:AMCP]  49163          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 18:34:40.715 E  ROTA[16003:c207] [com.apple.coreaudio:AMCP]  49163          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
## where the time went
+0s start
+3s signed
+257s booted, home screen up
+296s installed
+309s launched
+483s watched 60s
+486s input tool ready
+660s steps done
+693s recording turned into GIF and contact sheet
+706s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+4s] AXe ready: v2.4.1-dirty
[+17s] Pillow ready
[+53s] frames.swift compiled
[+62s] fps.swift compiled
[+62s] all ready
