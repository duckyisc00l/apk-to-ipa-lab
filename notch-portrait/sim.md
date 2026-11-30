SUMMARY: PASS. launched, still running, crash reports 0, steps 2 ok / 0 failed, expects 0 passed / 0 failed

app: com.example.touchdemo (TouchDemo)
simulator: iPhone 16 Pro Max 383AFE6B-0670-4FE2-A83A-052AC9C5C34A
[x86_64:Mach-O 64-bit executable x86_64] [arm64:Mach-O 64-bit executable arm64]
ci/touch/demo/simdd/Build/Products/Release-iphonesimulator/TouchDemo.app/TouchDemo (for architecture x86_64):	Mach-O 64-bit executable x86_64
ci/touch/demo/simdd/Build/Products/Release-iphonesimulator/TouchDemo.app/TouchDemo (for architecture arm64):	Mach-O 64-bit executable arm64
com.example.touchdemo: 33016
launched (try 1)
## input steps
input tool: axe v2.2.0
screen: 440x956 points (steps may give X and Y in points or as 50%)
tap 50% 70%
tap 50% 70%
shot 00-layout
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 12s
## first distinct errors (app output, then system log)
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:66: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:67: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:70: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:230: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:277: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
sim-applog.log:322: [com.apple.extensionkit:default] Failed to resolve host network app id to config: bundleID: com.apple.WebKit.Networking instance ID: Optional([_EXExtensionInstanceIdentifier: B1FAFF05-889E-4CB7-96D9-03423D868E0B])
sim-applog.log:368: [com.apple.xpc:connection] [0x103319860] Re-initialization successful; calling out to event handler with XPC_ERROR_CONNECTION_INTERRUPTED
sim-applog.log:392: [com.apple.AppSSO:SOClient] configurationWithCompletion: success = YES, error = (null)
sim-applog.log:396: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access quirks from WebPrivacy.
sim-applog.log:397: [com.apple.WebKit:ResourceLoadStatistics] Failed to request known fingerprinting scripts from WebPrivacy: Error Domain=WebPrivacyErrorDomain Code=1001 "List data not found" UserInfo={NSLocalizedDescription=List data not found}
sim-applog.log:398: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access user agent string quirks from WebPrivacy.
sim-applog.log:399: [com.apple.WebKit:ResourceLoadStatistics] Failed to request query parameters from WebPrivacy.
sim-applog.log:417: [com.apple.WebKit:ResourceLoadStatistics] WebContent[34065] Unable to filter tracking query parameters (missing data)
sim-applog.log:425: [com.apple.WebKit:ResourceLoadStatistics] WebContent[34065] Unable to hide query parameters from script (missing data)
sim-applog.log:430: [com.apple.WebKit:ResourceLoadStatistics] Failed to request allowed query parameters from WebPrivacy.
sim-applog.log:459: [com.apple.WebKit:ResourceLoadStatistics] Failed to request restricted opener domains from WebPrivacy
sim-applog.log:484: [com.apple.BoardServices:XPCErrors] WebContent[34065] [C:1] Alloc com.apple.frontboard.systemappservices
## last lines of the app's output
2026-11-30 17:49:41.565 TouchDemo[33016:96422] TCWEB viewport 440x492
## app's system log (last lines, full in sim-applog.log)
2026-11-30 17:50:31.080 Df TouchDemo[33016:17d95] [com.apple.Accessibility:AXCommon] WebContent[34065] Read Per-App on Update: Smart invert = 0
2026-11-30 17:50:31.080 Df TouchDemo[33016:17d95] [com.apple.Accessibility:AXCommon] WebContent[34065] Smart invert status global: 0
2026-11-30 17:50:32.823 Df TouchDemo[33016:17d95] [com.apple.BoardServices:XPCErrors] WebContent[34065] [C:1] Alloc com.apple.frontboard.systemappservices
2026-11-30 17:50:32.983 Df TouchDemo[33016:17d95] [com.apple.UIKit:UIScreen] WebContent[34065] Evaluated capturing state as 0 on <UIScreen: 0x105519ab0> for initial
2026-11-30 17:50:32.989 Df TouchDemo[33016:17d95] [com.apple.UIKit:UIScreen] WebContent[34065] Evaluated capturing state as 0 on <UIScreen: 0x105519ab0> for CADisplay KVO
2026-11-30 17:50:32.989 Df TouchDemo[33016:17d95] [com.apple.Accessibility:AXSupportCommon] WebContent[34065] Read CategoryName: per-app = 1, category name = (null)
2026-11-30 17:50:32.989 Df TouchDemo[33016:17d95] [com.apple.Accessibility:AXSupportCommon] WebContent[34065] Read CategoryName: per-app = 0, category name = (null)
2026-11-30 17:50:34.654 Df TouchDemo[33016:17d95] [com.apple.BackBoard:Display] WebContent[34065] [FBSDisplaySource 1-1] silently connecting raw configuration: <FBSDisplayConfiguration: 0x600003d30690; Main; mode: "440x956@3x 60Hz p3 SDR">
2026-11-30 17:50:34.822 Df TouchDemo[33016:178a6] [com.apple.BackBoard:Display] [FBSDisplaySource 1-1] silently connecting raw configuration: <FBSDisplayConfiguration: 0x600003d38ff0; Main; mode: "440x956@3x 60Hz p3 SDR">
2026-11-30 17:51:08.634 Df TouchDemo[33016:178a6] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.example.touchdemo-default
2026-11-30 17:51:08.641 Df TouchDemo[33016:178a6] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d28960; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-11-30 17:51:08.642 Df TouchDemo[33016:178a6] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-11-30 17:51:08.643 Df TouchDemo[33016:178a6] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10310a9e0>; contextId: 0x3770D915
2026-11-30 17:51:08.648 Df TouchDemo[33016:178a6] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d28960; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-11-30 17:51:08.648 Df TouchDemo[33016:178a6] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-11-30 17:51:08.648 Df TouchDemo[33016:178a6] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10310a9e0>; contextId: 0x3770D915
2026-11-30 17:51:08.698 Df TouchDemo[33016:178a6] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d28960; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-11-30 17:51:14.870 Df TouchDemo[33016:178a6] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.example.touchdemo-default
2026-11-30 17:51:14.870 Df TouchDemo[33016:178a6] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d28960; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-11-30 17:51:14.870 Df TouchDemo[33016:178a6] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-11-30 17:51:14.870 Df TouchDemo[33016:178a6] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10310a9e0>; contextId: 0x3770D915
2026-11-30 17:51:14.885 Df TouchDemo[33016:178a6] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d28960; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-11-30 17:51:14.885 Df TouchDemo[33016:178a6] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-11-30 17:51:14.885 Df TouchDemo[33016:178a6] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10310a9e0>; contextId: 0x3770D915
2026-11-30 17:51:14.901 Df TouchDemo[33016:178a6] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d28960; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
