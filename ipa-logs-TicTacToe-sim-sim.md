SUMMARY: FAIL. launched, still running, crash reports 0, steps 2 ok / 9 failed, expects 2 passed / 0 failed

app: com.duckyisc00l.tictactoe (App)
simulator: iPhone 17 7A654C94-4A1D-4F23-8C91-662448C37039
[x86_64:Mach-O 64-bit executable x86_64] [arm64:Mach-O 64-bit executable arm64]
proj/simdd/Build/Products/Release-iphonesimulator/App.app/App (for architecture x86_64):	Mach-O 64-bit executable x86_64
proj/simdd/Build/Products/Release-iphonesimulator/App.app/App (for architecture arm64):	Mach-O 64-bit executable arm64
com.duckyisc00l.tictactoe: 14302
launched (try 1)
## input steps
input tool: axe v2.3.0
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot 0-start
tapon "Start" (at 301 846) FAILED: Error: Input stopped. Some input may have been sent; it was not repeated. Read the screen before trying again.
expect "Restart Game": PASS
tap 50% 50% FAILED: Error: The input was refused. No input was sent.
shot 1-centre
tap 31% 41%
tap 69% 59% FAILED: Error: The input was refused. No input was sent.
tap 69% 41% FAILED: Error: The input was refused. No input was sent.
tap 31% 59% FAILED: Error: The input was refused. No input was sent.
tap 50% 41% FAILED: Error: The input was refused. No input was sent.
tap 31% 50% FAILED: Error: The input was refused. No input was sent.
tap 69% 50%
tap 50% 59% FAILED: Error: The input was refused. No input was sent.
shot 2-end
tap 50% 20% FAILED: Error: The input was refused. No input was sent.
shot 3-score
ui score: Tic-Tac-Toe | Vertical scroll bar, 1 page | 0% | Horizontal scroll bar, 1 page
expect "Restart Game": PASS
fps: no motion seen (31 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
## input errors (last lines)
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
✓ Tap at (277.0, 437.0) completed successfully
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-console.log:1: objc[14302]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x136548310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:18: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:78: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:92: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:170: [com.apple.extensionkit:default] Failed to resolve host network app id to config: bundleID: com.apple.WebKit.Networking instance ID: Optional([_EXExtensionInstanceIdentifier: 4155B719-AE92-4062-9F0D-A2D8BA6663D6])
sim-applog.log:233: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:234: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:380: [com.apple.xpc:connection] [0x13343c000] Re-initialization successful; calling out to event handler with XPC_ERROR_CONNECTION_INTERRUPTED
sim-applog.log:401: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access quirks from WebPrivacy.
sim-applog.log:402: [com.apple.WebKit:ResourceLoadStatistics] Failed to request query parameters from WebPrivacy.
sim-applog.log:403: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access user agent string quirks from WebPrivacy.
sim-applog.log:404: [com.apple.WebKit:ResourceLoadStatistics] Failed to request known fingerprinting scripts from WebPrivacy: Error Domain=WebPrivacyErrorDomain Code=1001 "List data not found" UserInfo={NSLocalizedDescription=List data not found}
sim-applog.log:411: [com.apple.AppSSO:SOClient] configurationWithCompletion: success = YES, error = (null)
sim-applog.log:430: [com.apple.WebKit:ResourceLoadStatistics] WebContent[14312] Unable to filter tracking query parameters (missing data)
sim-applog.log:454: [com.apple.WebKit:ResourceLoadStatistics] WebContent[14312] Unable to hide query parameters from script (missing data)   [x2 similar]
sim-applog.log:459: [com.apple.WebKit:ResourceLoadStatistics] Failed to request allowed query parameters from WebPrivacy.
sim-applog.log:521: [com.apple.WebKit:ResourceLoadStatistics] Failed to request restricted opener domains from WebPrivacy
sim-applog.log:697: [com.apple.BoardServices:XPCErrors] WebContent[14312] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:726: [com.apple.DataDeliveryServices:Query] WebContent[14312] Error for queryMetaDataSync: 2
sim-applog.log:880: [com.apple.BoardServices:XPCErrors] [C:3] Alloc com.apple.inputservice.input-ui-host
sim-applog.log:884: [com.apple.xpc:connection] [0x103bb7ac0] failed to do a bootstrap look-up: xpc_error=[3: No such process]   [x2 similar]
sim-applog.log:885: [com.apple.xpc:connection] [0x103bb7ac0] invalidated after a failed init   [x2 similar]
sim-applog.log:920: [com.apple.TextInputUI:CandidateGeneration] Attempted to update accumulator from source type: 0, after completion has already been called for token:[D7937A38]. This is an error and will be ignored.
## last lines of the app's output
objc[14302]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x136548310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebKit.axbundle/WebKit (0x13644c398). This may cause spurious casting failures and mysterious crashes. One of the duplicates must be removed or renamed.
## app's system log (last lines, full in sim-applog.log)
2026-12-14 20:41:41.882 A  App[14302:b053] (UIKitCore) send gesture actions
2026-12-14 20:41:41.883 Df App[14302:b053] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x1038ece00; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-14 20:41:41.883 Df App[14302:b053] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-14 20:41:41.883 Df App[14302:b053] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x103980000>; contextId: 0xC869006F
2026-12-14 20:41:41.888 Df App[14302:b053] [com.apple.WebKit:ViewGestures] Single tap identified. Request details on potential zoom. (0x103a35400, pageProxyID=7)
2026-12-14 20:41:41.892 Df App[14302:b053] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x1038ece00; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-14 20:41:42.039 A  App[14302:b053] (UIKitCore) send gesture actions
2026-12-14 20:41:42.039 Df App[14302:b053] [com.apple.WebKit:ViewGestures] Ending potential tap. (0x103a35400, pageProxyID=7)
2026-12-14 20:41:42.039 Df App[14302:b053] [com.apple.WebKit:ViewGestures] Single tap recognized - commit potential tap (0x103a35400, pageProxyID=7)
2026-12-14 20:41:42.081 Df App[14302:b053] [com.apple.WebKit:ViewGestures] Synthetic click completed. (0x103a35400, pageProxyID=7)
2026-12-14 20:42:18.344 Df App[14302:b053] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.duckyisc00l.tictactoe-default
2026-12-14 20:42:18.345 Df App[14302:b053] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x1038ece00; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-14 20:42:18.345 Df App[14302:b053] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-14 20:42:18.345 Df App[14302:b053] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x103980000>; contextId: 0xC869006F
2026-12-14 20:42:18.356 A  App[14302:b053] (UIKitCore) send gesture actions
2026-12-14 20:42:18.357 Df App[14302:b053] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x1038ece00; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-14 20:42:18.357 Df App[14302:b053] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-14 20:42:18.357 Df App[14302:b053] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x103980000>; contextId: 0xC869006F
2026-12-14 20:42:18.360 Df App[14302:b053] [com.apple.WebKit:ViewGestures] Single tap identified. Request details on potential zoom. (0x103a35400, pageProxyID=7)
2026-12-14 20:42:18.362 Df App[14302:b053] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x1038ece00; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-14 20:42:18.374 Df App[14302:b053] [com.apple.WebKit:ViewGestures] Potential tap would not cause a significant zoom. Trigger click. (0x103a35400, pageProxyID=7)
2026-12-14 20:42:18.374 A  App[14302:b053] (UIKitCore) send gesture actions
2026-12-14 20:42:18.375 Df App[14302:b053] [com.apple.WebKit:ViewGestures] Ending potential tap. (0x103a35400, pageProxyID=7)
2026-12-14 20:42:18.375 Df App[14302:b053] [com.apple.WebKit:ViewGestures] Single tap recognized - commit potential tap (0x103a35400, pageProxyID=7)
2026-12-14 20:42:18.414 Df App[14302:b053] [com.apple.WebKit:ViewGestures] Synthetic click completed. (0x103a35400, pageProxyID=7)
## where the time went
+0s start
+6s signed
+440s booted, home screen up
+459s installed
+464s launched
+538s watched 30s
+538s input tool ready
+712s steps done
+755s recording turned into GIF and contact sheet
+764s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+4s] AXe ready: v2.3.0
[+10s] Pillow ready
[+37s] frames.swift compiled
[+37s] all ready
