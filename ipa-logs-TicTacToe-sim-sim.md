SUMMARY: PASS. launched, still running, crash reports 0, steps 11 ok / 0 failed, expects 2 passed / 0 failed

app: com.duckyisc00l.tictactoe (App)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
[x86_64:Mach-O 64-bit executable x86_64] [arm64:Mach-O 64-bit executable arm64]
proj/simdd/Build/Products/Release-iphonesimulator/App.app/App (for architecture x86_64):	Mach-O 64-bit executable x86_64
proj/simdd/Build/Products/Release-iphonesimulator/App.app/App (for architecture arm64):	Mach-O 64-bit executable arm64
/Users/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/lab/ci/sim/run.sh: line 19: 10171 Alarm clock: 14         perl -e 'alarm shift; exec @ARGV or exit 127' "$s" "$@"
launch refused (try 1)
com.duckyisc00l.tictactoe: 18165
launched (try 2)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot 0-start
tapon "Start" (at 301 846) (input stopped part way: may have gone through)
expect "Restart Game": PASS
tap 50% 50% (input stopped part way: may have gone through)
shot 1-centre
tap 31% 41% (try 4)
tap 69% 59% (try 2)
tap 69% 41% (try 8)
tap 31% 59% (input stopped part way: may have gone through)
tap 50% 41% (try 3)
tap 31% 50% (input stopped part way: may have gone through)
tap 69% 50%
tap 50% 59% (try 2)
shot 2-end
tap 50% 20% (try 2)
shot 3-score
ui score: Tic-Tac-Toe | Vertical scroll bar, 1 page | 0% | Horizontal scroll bar, 1 page
expect "Restart Game": PASS
after the steps: still running
fps: median 8, p10 3, best 8 over 2 seconds of motion (121 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-applog.log:11: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:78: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:92: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:167: [com.apple.extensionkit:default] Failed to resolve host network app id to config: bundleID: com.apple.WebKit.Networking instance ID: Optional([_EXExtensionInstanceIdentifier: 5045023D-7121-4957-90ED-5A03D4BE33FD])
sim-applog.log:233: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:234: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:354: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access quirks from WebPrivacy.
sim-applog.log:355: [com.apple.WebKit:ResourceLoadStatistics] Failed to request known fingerprinting scripts from WebPrivacy: Error Domain=WebPrivacyErrorDomain Code=1001 "List data not found" UserInfo={NSLocalizedDescription=List data not found}
sim-applog.log:356: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access user agent string quirks from WebPrivacy.
sim-applog.log:385: [com.apple.xpc:connection] [0x13143d7c0] Re-initialization successful; calling out to event handler with XPC_ERROR_CONNECTION_INTERRUPTED
sim-applog.log:394: [com.apple.WebKit:ResourceLoadStatistics] Failed to request query parameters from WebPrivacy.
sim-applog.log:421: [com.apple.AppSSO:SOClient] configurationWithCompletion: success = YES, error = (null)
sim-applog.log:455: [com.apple.WebKit:ResourceLoadStatistics] WebContent[18181] Unable to hide query parameters from script (missing data)   [x2 similar]
sim-applog.log:460: [com.apple.WebKit:ResourceLoadStatistics] Failed to request allowed query parameters from WebPrivacy.
sim-applog.log:522: [com.apple.WebKit:ResourceLoadStatistics] Failed to request restricted opener domains from WebPrivacy
sim-applog.log:692: [com.apple.Accessibility:AXRuntimeCommon] WebContent[18181] Could not register system wide server: -25204
sim-applog.log:701: [com.apple.BoardServices:XPCErrors] WebContent[18181] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:730: [com.apple.DataDeliveryServices:Query] WebContent[18181] Error for queryMetaDataSync: 2
sim-applog.log:897: [com.apple.BoardServices:XPCErrors] [C:3] Alloc com.apple.inputservice.input-ui-host
sim-applog.log:901: [com.apple.xpc:connection] [0x101be35c0] failed to do a bootstrap look-up: xpc_error=[3: No such process]
sim-applog.log:902: [com.apple.xpc:connection] [0x101be35c0] invalidated after a failed init
sim-applog.log:932: [com.apple.TextInputUI:CandidateGeneration] Attempted to update accumulator from source type: 0, after completion has already been called for token:[34A5B705]. This is an error and will be ignored.
## last lines of the app's output
## app's system log (last lines, full in sim-applog.log)
2026-12-29 18:59:15.216 Df App[18165:d322] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x101904d00; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-29 18:59:15.216 Df App[18165:d322] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-29 18:59:15.216 Df App[18165:d322] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x1019c0000>; contextId: 0x3233D999
2026-12-29 18:59:15.218 Df App[18165:d322] [com.apple.WebKit:ViewGestures] Single tap identified. Request details on potential zoom. (0x101a2d400, pageProxyID=7)
2026-12-29 18:59:15.222 Df App[18165:d322] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x101904d00; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-29 18:59:15.224 Df App[18165:d322] [com.apple.WebKit:ViewGestures] Potential tap would not cause a significant zoom. Trigger click. (0x101a2d400, pageProxyID=7)
2026-12-29 18:59:15.224 A  App[18165:d322] (UIKitCore) send gesture actions
2026-12-29 18:59:15.224 Df App[18165:d322] [com.apple.WebKit:ViewGestures] Ending potential tap. (0x101a2d400, pageProxyID=7)
2026-12-29 18:59:15.225 Df App[18165:d322] [com.apple.WebKit:ViewGestures] Single tap recognized - commit potential tap (0x101a2d400, pageProxyID=7)
2026-12-29 18:59:15.243 Df App[18165:d322] [com.apple.WebKit:ViewGestures] Synthetic click completed. (0x101a2d400, pageProxyID=7)
2026-12-29 18:59:35.040 Df App[18165:d322] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.duckyisc00l.tictactoe-default
2026-12-29 18:59:35.041 Df App[18165:d322] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x101904d00; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-29 18:59:35.041 Df App[18165:d322] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-29 18:59:35.041 Df App[18165:d322] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x1019c0000>; contextId: 0x3233D999
2026-12-29 18:59:35.054 A  App[18165:d322] (UIKitCore) send gesture actions
2026-12-29 18:59:35.058 Df App[18165:d322] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x101904d00; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-29 18:59:35.058 Df App[18165:d322] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-29 18:59:35.058 Df App[18165:d322] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x1019c0000>; contextId: 0x3233D999
2026-12-29 18:59:35.060 Df App[18165:d322] [com.apple.WebKit:ViewGestures] Single tap identified. Request details on potential zoom. (0x101a2d400, pageProxyID=7)
2026-12-29 18:59:35.066 Df App[18165:d322] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x101904d00; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-29 18:59:35.084 Df App[18165:d322] [com.apple.WebKit:ViewGestures] Potential tap would not cause a significant zoom. Trigger click. (0x101a2d400, pageProxyID=7)
2026-12-29 18:59:35.084 A  App[18165:d322] (UIKitCore) send gesture actions
2026-12-29 18:59:35.084 Df App[18165:d322] [com.apple.WebKit:ViewGestures] Ending potential tap. (0x101a2d400, pageProxyID=7)
2026-12-29 18:59:35.084 Df App[18165:d322] [com.apple.WebKit:ViewGestures] Single tap recognized - commit potential tap (0x101a2d400, pageProxyID=7)
2026-12-29 18:59:35.123 Df App[18165:d322] [com.apple.WebKit:ViewGestures] Synthetic click completed. (0x101a2d400, pageProxyID=7)
## where the time went
+0s start
+4s signed
+254s booted, home screen up
+271s installed
+463s launched
+551s watched 30s
+551s input tool ready
+939s steps done
+962s recording turned into GIF and contact sheet
+976s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+4s] AXe ready: v2.4.1
[+8s] Pillow ready
[+37s] frames.swift compiled
[+50s] fps.swift compiled
[+50s] all ready
