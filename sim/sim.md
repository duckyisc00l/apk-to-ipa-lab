SUMMARY: PASS. launched, still running, crash reports 0, steps 10 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.asteroids (love)
simulator: iPhone 17 A6703320-223E-45AD-9A81-05D07BD09591
[x86_64:Mach-O 64-bit executable x86_64] [arm64]
love/platform/xcode/simdd/Build/Products/Release-iphonesimulator/love.app/love (for architecture x86_64):	Mach-O 64-bit executable x86_64
love/platform/xcode/simdd/Build/Products/Release-iphonesimulator/love.app/love (for architecture arm64):	Mach-O 64-bit executable arm64
com.duckyisc00l.asteroids: 8948
launched (try 1)
## input steps
input tool: axe v2.2.0
screen: 874x402 points (steps may give X and Y in points or as 50%)
tap 50% 50%
tap 50% 50%
shot 0-title
key return
shot 1-after-return
key space
shot 2-game
key left
key left
key up
key space
shot 3-after-keys
key space
key space
shot 4-later
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-console.log:12: objc[8948]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x1109b8310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runti
sim-applog.log:3: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:78: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:92: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:118: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:119: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:135: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:144: [com.apple.locationd.Core:Core] {"msg":"file does not exist... clearing", "file":/Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/private/var/Managed Preferences/kCFPreferencesCurrentUser/com.apple.CoreMotion.plist, "error":Error Domain=NSCocoaErrorDomain Code=260 "The file “com.apple.CoreMotion.
sim-applog.log:216: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1461  Could not load preset file, invalid model/product name!
sim-applog.log:369: [com.apple.coreaudio:AUSpatialMixerV2] [0x10683f200|UpdateAlignmentDelayLines] Could not find active HRTF in cache. Alignment delay remains unchanged.
sim-applog.log:373: [com.apple.xpc:connection] [0x106b20b40] failed to do a bootstrap look-up: xpc_error=[3: No such process]
sim-applog.log:374: [com.apple.xpc:connection] [0x106b20b40] invalidated after a failed init
sim-applog.log:444: [com.apple.network:activity] <nw_activity 50:1 [E48D6F6E-8400-477B-9FC4-CE49F4284ACD] (global parent) (reporting strategy default) complete (reason failure)> complete with reason 3 (failure), duration 7496ms
sim-applog.log:445: [com.apple.network:activity] <nw_activity 50:2 [40905330-2050-4306-A0D8-BBEEF79E2BD6] (reporting strategy default) complete (reason failure)> complete with reason 3 (failure), duration 7496ms
sim-applog.log:446: [com.apple.network:activity] Unsetting the global parent activity <nw_activity 50:1 [E48D6F6E-8400-477B-9FC4-CE49F4284ACD] (global parent) (reporting strategy default) complete (reason failure)>
sim-applog.log:449: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
## last lines of the app's output
2026-11-30 16:35:11.667 love[8948:29298] You need UIApplicationSupportsIndirectInputEvents in your Info.plist for mouse support
2026-11-30 16:35:11.952 love[8948:29298] Unbalanced calls to begin/end appearance transitions for <SDL_uikitviewcontroller: 0x106988a00>.
2026-11-30 16:35:11.953 love[8948:29298] Unbalanced calls to begin/end appearance transitions for <SDL_uikitviewcontroller: 0x106988a00>.
0.25 LOVIMG Image Functions (love2d)	/Users/runner/Library/Developer/CoreSimulator/Devices/A6703320-223E-45AD-9A81-05D07BD09591/data/Containers/Bundle/Application/F61CEAA1-0A7E-4062-A769-18F6AB3034B2/love.app/game.love
1.0 TMR Timer (lua+love2d)	/Users/runner/Library/Developer/CoreSimulator/Devices/A6703320-223E-45AD-9A81-05D07BD09591/data/Containers/Bundle/Application/F61CEAA1-0A7E-4062-A769-18F6AB3034B2/love.app/game.love
0.3 LOVFL File Function (love2d)	/Users/runner/Library/Developer/CoreSimulator/Devices/A6703320-223E-45AD-9A81-05D07BD09591/data/Containers/Bundle/Application/F61CEAA1-0A7E-4062-A769-18F6AB3034B2/love.app/game.love
0.2 LOVCMP Game Components (love2d)	/Users/runner/Library/Developer/CoreSimulator/Devices/A6703320-223E-45AD-9A81-05D07BD09591/data/Containers/Bundle/Application/F61CEAA1-0A7E-4062-A769-18F6AB3034B2/love.app/game.love
1.0 CLS OOP (lua)	/Users/runner/Library/Developer/CoreSimulator/Devices/A6703320-223E-45AD-9A81-05D07BD09591/data/Containers/Bundle/Application/F61CEAA1-0A7E-4062-A769-18F6AB3034B2/love.app/game.love
3.0 LOVUI GUI (love2d)	/Users/runner/Library/Developer/CoreSimulator/Devices/A6703320-223E-45AD-9A81-05D07BD09591/data/Containers/Bundle/Application/F61CEAA1-0A7E-4062-A769-18F6AB3034B2/love.app/game.love
3.0 LOVCTRL Controller (love2d)	/Users/runner/Library/Developer/CoreSimulator/Devices/A6703320-223E-45AD-9A81-05D07BD09591/data/Containers/Bundle/Application/F61CEAA1-0A7E-4062-A769-18F6AB3034B2/love.app/game.love
3.0	Asteroids!	Game (love2d)	/Users/runner/Library/Developer/CoreSimulator/Devices/A6703320-223E-45AD-9A81-05D07BD09591/data/Containers/Bundle/Application/F61CEAA1-0A7E-4062-A769-18F6AB3034B2/love.app/game.love
objc[8948]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x1109b8310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebKit.axbundle/WebKit (0x110a40398). This may cause spurious casting failures and mysterious crashes. One of the duplicates must be removed or renamed.
## app's system log (last lines, full in sim-applog.log)
2026-11-30 16:36:38.020 Df love[8948:7272] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10692b340; type: 4; subtype: 0; backing type: 3; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-11-30 16:36:38.475 Df love[8948:7272] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 4; subtype: 0; to windows: 1
2026-11-30 16:36:38.475 Df love[8948:7272] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 4; subtype: 0; to window: <SDL_uikitwindow: 0x1069a4800>; contextId: 0x2B2D44DA
2026-11-30 16:36:38.475 Df love[8948:7272] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10692b340; type: 4; subtype: 0; backing type: 3; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-11-30 16:36:38.475 Df love[8948:7272] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 4; subtype: 0; to windows: 1
2026-11-30 16:36:38.475 Df love[8948:7272] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 4; subtype: 0; to window: <SDL_uikitwindow: 0x1069a4800>; contextId: 0x2B2D44DA
2026-11-30 16:36:38.476 Df love[8948:7272] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10692b340; type: 4; subtype: 0; backing type: 3; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-11-30 16:36:39.111 Df love[8948:7272] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 4; subtype: 0; to windows: 1
2026-11-30 16:36:39.111 Df love[8948:7272] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 4; subtype: 0; to window: <SDL_uikitwindow: 0x1069a4800>; contextId: 0x2B2D44DA
2026-11-30 16:36:39.111 Df love[8948:7272] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10692b340; type: 4; subtype: 0; backing type: 3; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-11-30 16:36:39.111 Df love[8948:7272] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 4; subtype: 0; to windows: 1
2026-11-30 16:36:39.111 Df love[8948:7272] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 4; subtype: 0; to window: <SDL_uikitwindow: 0x1069a4800>; contextId: 0x2B2D44DA
2026-11-30 16:36:39.111 Df love[8948:7272] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10692b340; type: 4; subtype: 0; backing type: 3; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-11-30 16:36:41.950 Df love[8948:7272] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 4; subtype: 0; to windows: 1
2026-11-30 16:36:41.950 Df love[8948:7272] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 4; subtype: 0; to window: <SDL_uikitwindow: 0x1069a4800>; contextId: 0x2B2D44DA
2026-11-30 16:36:41.950 Df love[8948:7272] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10692b340; type: 4; subtype: 0; backing type: 3; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-11-30 16:36:41.950 Df love[8948:7272] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 4; subtype: 0; to windows: 1
2026-11-30 16:36:41.950 Df love[8948:7272] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 4; subtype: 0; to window: <SDL_uikitwindow: 0x1069a4800>; contextId: 0x2B2D44DA
2026-11-30 16:36:41.950 Df love[8948:7272] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10692b340; type: 4; subtype: 0; backing type: 3; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-11-30 16:36:42.383 Df love[8948:7272] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 4; subtype: 0; to windows: 1
2026-11-30 16:36:42.383 Df love[8948:7272] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 4; subtype: 0; to window: <SDL_uikitwindow: 0x1069a4800>; contextId: 0x2B2D44DA
2026-11-30 16:36:42.383 Df love[8948:7272] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10692b340; type: 4; subtype: 0; backing type: 3; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-11-30 16:36:42.384 Df love[8948:7272] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 4; subtype: 0; to windows: 1
2026-11-30 16:36:42.384 Df love[8948:7272] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 4; subtype: 0; to window: <SDL_uikitwindow: 0x1069a4800>; contextId: 0x2B2D44DA
2026-11-30 16:36:42.384 Df love[8948:7272] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10692b340; type: 4; subtype: 0; backing type: 3; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 0
