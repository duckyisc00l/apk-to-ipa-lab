SUMMARY: FAIL. launched, still running, crash reports 0, steps 4 ok / 2 failed, expects 2 passed / 2 failed

app: com.duckyisc00l.openchess (App)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
[x86_64:Mach-O 64-bit executable x86_64] [arm64:Mach-O 64-bit executable arm64]
proj/simdd/Build/Products/Release-iphonesimulator/App.app/App (for architecture x86_64):	Mach-O 64-bit executable x86_64
proj/simdd/Build/Products/Release-iphonesimulator/App.app/App (for architecture arm64):	Mach-O 64-bit executable arm64
com.duckyisc00l.openchess: 5144
launched (try 1)
## input steps
input tool: axe v2.3.0
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot 0-home
expect "Play a bot": PASS
tapon "Solve puzzles" (at 105 452) (try 4)
shot 1-puzzle
expect "White to move": PASS
tapon "Home" (at 40 824) FAILED: Error: The input was refused. No input was sent.
tapon "Play a bot" FAILED: not on screen. On screen: Skip to content | 7 | 6 | g | e | Dynamic Island, Empty | 5 | 4 | 3 | c | 2 | a | 1200 | Rated puzzles | White to move | 8 | Find the best move | Show solution | Hint | Home | Play | Learn | More
shot 2-bots
expect "Beginners": FAIL. On screen: Skip to content | 7 | 6 | g | e | Dynamic Island, Empty | 5 | 4 | 3 | c | 2 | a | 1200 | Rated puzzles | White to move | 8 | Find the best move | Show solution | Hint | Home | Play | Learn | More
tap 42% 82% (try 6)
shot 3-game
ui game: Open Chess | Vertical scroll bar, 1 page | 0% | Horizontal scroll bar, 1 page
tap 56% 50%
shot 4-e2-picked
tap 56% 38%
shot 5-e4
expect "Undo": FAIL. On screen: Skip to content | 7 | 6 | g | e | Dynamic Island, Empty | 5 | 4 | 3 | c | 2 | a | 1200 | Rated puzzles | White to move | 8 | Find the best move | Show solution | Hint | Home | Play | Learn | More
after the steps: still running
fps: median 6, p10 3, best 12 over 3 seconds of motion (35 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
## input errors (last lines)
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
✓ Tap at (168.0, 716.0) completed successfully
✓ Tap at (225.0, 437.0) completed successfully
✓ Tap at (225.0, 332.0) completed successfully
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-console.log:1: objc[5144]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x137370310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runti
sim-applog.log:12: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:78: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:92: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:170: [com.apple.extensionkit:default] Failed to resolve host network app id to config: bundleID: com.apple.WebKit.Networking instance ID: Optional([_EXExtensionInstanceIdentifier: CA9D3E2D-482B-4F1C-9703-1A2DD68756BA])
sim-applog.log:245: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:246: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:290: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:304: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
sim-applog.log:340: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access quirks from WebPrivacy.
sim-applog.log:341: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access user agent string quirks from WebPrivacy.
sim-applog.log:342: [com.apple.WebKit:ResourceLoadStatistics] Failed to request known fingerprinting scripts from WebPrivacy: Error Domain=WebPrivacyErrorDomain Code=1001 "List data not found" UserInfo={NSLocalizedDescription=List data not found}
sim-applog.log:383: [com.apple.xpc:connection] [0x130488000] Re-initialization successful; calling out to event handler with XPC_ERROR_CONNECTION_INTERRUPTED
sim-applog.log:392: [com.apple.WebKit:ResourceLoadStatistics] Failed to request query parameters from WebPrivacy.
sim-applog.log:411: [com.apple.AppSSO:SOClient] configurationWithCompletion: success = YES, error = (null)
sim-applog.log:430: [com.apple.WebKit:ResourceLoadStatistics] WebContent[5151] Unable to filter tracking query parameters (missing data)
sim-applog.log:454: [com.apple.WebKit:ResourceLoadStatistics] WebContent[5151] Unable to hide query parameters from script (missing data)   [x2 similar]
sim-applog.log:459: [com.apple.WebKit:ResourceLoadStatistics] Failed to request allowed query parameters from WebPrivacy.
sim-applog.log:503: [com.apple.WebKit:ResourceLoadStatistics] Failed to request restricted opener domains from WebPrivacy
sim-applog.log:958: [com.apple.BoardServices:XPCErrors] WebContent[5151] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:987: [com.apple.DataDeliveryServices:Query] WebContent[5151] Error for queryMetaDataSync: 2
sim-applog.log:1141: [com.apple.BoardServices:XPCErrors] [C:3] Alloc com.apple.inputservice.input-ui-host
sim-applog.log:1145: [com.apple.xpc:connection] [0x101ba6e40] failed to do a bootstrap look-up: xpc_error=[3: No such process]
sim-applog.log:1146: [com.apple.xpc:connection] [0x101ba6e40] invalidated after a failed init
sim-applog.log:1291: [com.apple.WebKit:ProcessSuspension] 0x10d2280b0 - ProcessAssertion() Failed to create capability MediaPlayback   [x2 similar]
... and 3 more distinct errors
## last lines of the app's output
objc[5144]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x137370310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebKit.axbundle/WebKit (0x136794398). This may cause spurious casting failures and mysterious crashes. One of the duplicates must be removed or renamed.
## app's system log (last lines, full in sim-applog.log)
2026-12-21 21:11:03.830 Df App[5144:50e9] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-21 21:11:03.831 Df App[5144:50e9] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10199c000>; contextId: 0x1889C6B1
2026-12-21 21:11:03.833 Df App[5144:50e9] [com.apple.WebKit:ViewGestures] Single tap identified. Request details on potential zoom. (0x101a6d400, pageProxyID=8)
2026-12-21 21:11:03.860 Df App[5144:50e9] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x1018e0f00; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-21 21:11:03.907 A  App[5144:50e9] (UIKitCore) send gesture actions
2026-12-21 21:11:03.907 Df App[5144:50e9] [com.apple.WebKit:ViewGestures] Potential tap would not cause a significant zoom. Trigger click. (0x101a6d400, pageProxyID=8)
2026-12-21 21:11:03.909 A  App[5144:50e9] (UIKitCore) send gesture actions
2026-12-21 21:11:03.909 Df App[5144:50e9] [com.apple.WebKit:ViewGestures] Ending potential tap. (0x101a6d400, pageProxyID=8)
2026-12-21 21:11:03.909 Df App[5144:50e9] [com.apple.WebKit:ViewGestures] Single tap recognized - commit potential tap (0x101a6d400, pageProxyID=8)
2026-12-21 21:11:03.950 Df App[5144:50e9] [com.apple.WebKit:ViewGestures] Synthetic click completed. (0x101a6d400, pageProxyID=8)
2026-12-21 21:11:11.772 Df App[5144:50e9] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.duckyisc00l.openchess-default
2026-12-21 21:11:11.773 Df App[5144:50e9] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x1018e0f00; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-21 21:11:11.773 Df App[5144:50e9] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-21 21:11:11.773 Df App[5144:50e9] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10199c000>; contextId: 0x1889C6B1
2026-12-21 21:11:11.779 Df App[5144:50e9] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x1018e0f00; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-21 21:11:11.779 Df App[5144:50e9] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-21 21:11:11.779 Df App[5144:50e9] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10199c000>; contextId: 0x1889C6B1
2026-12-21 21:11:11.780 Df App[5144:50e9] [com.apple.WebKit:ViewGestures] Single tap identified. Request details on potential zoom. (0x101a6d400, pageProxyID=8)
2026-12-21 21:11:11.781 Df App[5144:50e9] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x1018e0f00; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-21 21:11:11.805 A  App[5144:50e9] (UIKitCore) send gesture actions
2026-12-21 21:11:11.806 Df App[5144:50e9] [com.apple.WebKit:ViewGestures] Potential tap would not cause a significant zoom. Trigger click. (0x101a6d400, pageProxyID=8)
2026-12-21 21:11:11.807 A  App[5144:50e9] (UIKitCore) send gesture actions
2026-12-21 21:11:11.807 Df App[5144:50e9] [com.apple.WebKit:ViewGestures] Ending potential tap. (0x101a6d400, pageProxyID=8)
2026-12-21 21:11:11.807 Df App[5144:50e9] [com.apple.WebKit:ViewGestures] Single tap recognized - commit potential tap (0x101a6d400, pageProxyID=8)
2026-12-21 21:11:11.845 Df App[5144:50e9] [com.apple.WebKit:ViewGestures] Synthetic click completed. (0x101a6d400, pageProxyID=8)
## where the time went
+0s start
+3s signed
+177s booted, home screen up
+194s installed
+199s launched
+266s watched 30s
+266s input tool ready
+772s steps done
+793s recording turned into GIF and contact sheet
+804s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+4s] AXe ready: v2.3.0
[+10s] Pillow ready
[+28s] frames.swift compiled
[+28s] all ready
