SUMMARY: PASS. launched, still running, crash reports 0, steps 16 ok / 0 failed, expects 0 passed / 0 failed

app: com.example.touchdemo (TouchDemo)
simulator: iPhone SE 1A85B48F-CECD-47A0-955A-506ACA3DE106
[x86_64:Mach-O 64-bit executable x86_64] [arm64:Mach-O 64-bit executable arm64]
ci/touch/demo/simdd/Build/Products/Release-iphonesimulator/TouchDemo.app/TouchDemo (for architecture x86_64):	Mach-O 64-bit executable x86_64
ci/touch/demo/simdd/Build/Products/Release-iphonesimulator/TouchDemo.app/TouchDemo (for architecture arm64):	Mach-O 64-bit executable arm64
com.example.touchdemo: 7114
launched (try 1)
## input steps
input tool: axe v2.2.0
screen: 375x667 points (steps may give X and Y in points or as 50%)
tap 50% 70%
tap 50% 70%
ui a11y: TouchDemo | Joystick | Jump | Run | Start | Vertical scroll bar, 2 pages | 0% | Horizontal scroll bar, 1 page | SimulatePad | pad
shot 00-start
tap 50% 25%
shot 01-tap-click
hold 30% 35% 1.0s
shot 02-longpress-rightclick
swipe 20%,15% -> 80%,45%
shot 03-drag
tap 50% 70%
shot 04-bar-tap-ignored
hold 36% 85.9% 0.6s
hold 24% 79.2% 0.6s
hold 12% 85.9% 0.6s
hold 24% 92.7% 0.6s
shot 05-joystick
tap 83.5% 90.4%
hold 65% 85.2% 0.5s
tap 50% 92.7%
shot 06-buttons
hold 32.5% 81.1% 0.6s
tap 89.3% 61%
shot 07-hidden
tap 50% 25%
shot 08-back
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 20s
## first distinct errors (app output, then system log)
sim-applog.log:3: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:66: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:67: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:70: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:233: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:275: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
sim-applog.log:313: [com.apple.extensionkit:default] Failed to resolve host network app id to config: bundleID: com.apple.WebKit.Networking instance ID: Optional([_EXExtensionInstanceIdentifier: D38731A8-4611-4F65-ADFC-FD472BCB09D5])
sim-applog.log:363: [com.apple.xpc:connection] [0x10510e1d0] Re-initialization successful; calling out to event handler with XPC_ERROR_CONNECTION_INTERRUPTED
sim-applog.log:388: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access quirks from WebPrivacy.
sim-applog.log:389: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access user agent string quirks from WebPrivacy.
sim-applog.log:390: [com.apple.WebKit:ResourceLoadStatistics] Failed to request query parameters from WebPrivacy.
sim-applog.log:391: [com.apple.WebKit:ResourceLoadStatistics] Failed to request known fingerprinting scripts from WebPrivacy: Error Domain=WebPrivacyErrorDomain Code=1001 "List data not found" UserInfo={NSLocalizedDescription=List data not found}
sim-applog.log:392: [com.apple.AppSSO:SOClient] configurationWithCompletion: success = YES, error = (null)
sim-applog.log:413: [com.apple.WebKit:ResourceLoadStatistics] WebContent[7119] Unable to filter tracking query parameters (missing data)
sim-applog.log:419: [com.apple.WebKit:ResourceLoadStatistics] WebContent[7119] Unable to hide query parameters from script (missing data)
sim-applog.log:424: [com.apple.WebKit:ResourceLoadStatistics] Failed to request allowed query parameters from WebPrivacy.
sim-applog.log:452: [com.apple.WebKit:ResourceLoadStatistics] Failed to request restricted opener domains from WebPrivacy
sim-applog.log:476: [com.apple.BoardServices:XPCErrors] WebContent[7119] [C:1] Alloc com.apple.frontboard.systemappservices
## last lines of the app's output
2026-11-30 17:34:00.650 TouchDemo[7114:25480] TCWEB viewport 375x367
2026-11-30 17:35:34.825 TouchDemo[7114:25480] TCWEB 94174ms mousedown button=0 buttons=1 x=187 y=146
2026-11-30 17:35:34.933 TouchDemo[7114:25480] TCWEB 94298ms mouseup button=0 buttons=0 x=187 y=146
2026-11-30 17:35:34.934 TouchDemo[7114:25480] TCWEB 94298ms click button=0 buttons=0 x=187 y=146
2026-11-30 17:35:38.764 TouchDemo[7114:25480] TCWEB 98126ms mousedown button=2 buttons=2 x=112 y=213
2026-11-30 17:35:39.460 TouchDemo[7114:25480] TCWEB 98822ms mouseup button=2 buttons=0 x=112 y=213
2026-11-30 17:35:39.460 TouchDemo[7114:25480] TCWEB 98823ms contextmenu button=2 buttons=0 x=112 y=213
2026-11-30 17:35:42.660 TouchDemo[7114:25480] TCWEB 102021ms mousedown button=0 buttons=1 x=75 y=80
2026-11-30 17:35:44.131 TouchDemo[7114:25480] TCWEB 103489ms mouseup button=0 buttons=0 x=300 y=280
2026-11-30 17:35:50.196 TouchDemo[7114:25480] TCWEB 109552ms keydown code=ArrowRight key="ArrowRight" keyCode=39 which=39
2026-11-30 17:35:50.948 TouchDemo[7114:25480] TCWEB 110304ms keyup code=ArrowRight key="ArrowRight" keyCode=39 which=39 held=752ms
2026-11-30 17:35:51.619 TouchDemo[7114:25480] TCWEB 110972ms keydown code=ArrowUp key="ArrowUp" keyCode=38 which=38
2026-11-30 17:35:52.482 TouchDemo[7114:25480] TCWEB 111837ms keyup code=ArrowUp key="ArrowUp" keyCode=38 which=38 held=865ms
2026-11-30 17:35:53.185 TouchDemo[7114:25480] TCWEB 112538ms keydown code=ArrowLeft key="ArrowLeft" keyCode=37 which=37
2026-11-30 17:35:54.033 TouchDemo[7114:25480] TCWEB 113387ms keyup code=ArrowLeft key="ArrowLeft" keyCode=37 which=37 held=849ms
2026-11-30 17:35:55.973 TouchDemo[7114:25480] TCWEB 115325ms keydown code=ArrowDown key="ArrowDown" keyCode=40 which=40
2026-11-30 17:35:56.757 TouchDemo[7114:25480] TCWEB 116106ms keyup code=ArrowDown key="ArrowDown" keyCode=40 which=40 held=781ms
2026-11-30 17:36:00.310 TouchDemo[7114:25480] TCWEB 119661ms keydown code=Space key=" " keyCode=32 which=32
2026-11-30 17:36:00.315 TouchDemo[7114:25480] TCWEB 119666ms keypress code=Space key=" " keyCode=32 which=32
2026-11-30 17:36:00.412 TouchDemo[7114:25480] TCWEB 119763ms keyup code=Space key=" " keyCode=32 which=32 held=102ms
2026-11-30 17:36:01.140 TouchDemo[7114:25480] TCWEB 120491ms keydown code=ShiftLeft key="Shift" keyCode=16 which=16
2026-11-30 17:36:01.795 TouchDemo[7114:25480] TCWEB 121138ms keyup code=ShiftLeft key="Shift" keyCode=16 which=16 held=647ms
2026-11-30 17:36:02.523 TouchDemo[7114:25480] TCWEB 121871ms keydown code=Enter key="Enter" keyCode=13 which=13
2026-11-30 17:36:02.523 TouchDemo[7114:25480] TCWEB 121872ms keypress code=Enter key="Enter" keyCode=13 which=13
2026-11-30 17:36:02.617 TouchDemo[7114:25480] TCWEB 121969ms keyup code=Enter key="Enter" keyCode=13 which=13 held=98ms
2026-11-30 17:36:06.796 TouchDemo[7114:25480] TCWEB 126143ms keydown code=ArrowUp key="ArrowUp" keyCode=38 which=38
2026-11-30 17:36:06.797 TouchDemo[7114:25480] TCWEB 126145ms keydown code=ArrowRight key="ArrowRight" keyCode=39 which=39
2026-11-30 17:36:07.594 TouchDemo[7114:25480] TCWEB 126937ms keyup code=ArrowUp key="ArrowUp" keyCode=38 which=38 held=794ms
2026-11-30 17:36:07.598 TouchDemo[7114:25480] TCWEB 126938ms keyup code=ArrowRight key="ArrowRight" keyCode=39 which=39 held=793ms
2026-11-30 17:36:09.503 TouchDemo[7114:25480] TCDEMO controls hidden=1
2026-11-30 17:36:14.101 TouchDemo[7114:25480] TCDEMO controls hidden=0
2026-11-30 17:36:14.176 TouchDemo[7114:25480] TCWEB 133517ms mousedown button=0 buttons=1 x=187 y=146
2026-11-30 17:36:14.275 TouchDemo[7114:25480] TCWEB 133620ms mouseup button=0 buttons=0 x=187 y=146
2026-11-30 17:36:14.275 TouchDemo[7114:25480] TCWEB 133620ms click button=0 buttons=0 x=187 y=146
## app's system log (last lines, full in sim-applog.log)
2026-11-30 17:36:13.899 Df TouchDemo[7114:6388] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x105009210>; contextId: 0x21A50279
2026-11-30 17:36:13.899 Df TouchDemo[7114:6388] (Foundation) TCDEMO controls hidden=0
2026-11-30 17:36:13.904 Df TouchDemo[7114:6388] [com.apple.WebKit:ProcessSuspension] 0x1120d40f0 - [PID=7119, throttler=0x1120b0150] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-11-30 17:36:13.906 Df TouchDemo[7114:6388] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d000f0; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-11-30 17:36:13.906 Df TouchDemo[7114:6388] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-11-30 17:36:13.906 Df TouchDemo[7114:6388] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x105009210>; contextId: 0x21A50279
2026-11-30 17:36:13.906 Df TouchDemo[7114:6388] [com.apple.WebKit:ProcessSuspension] 0x1120d4180 - [PID=7119, throttler=0x1120b0150] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-11-30 17:36:13.906 Df TouchDemo[7114:6388] [com.apple.WebKit:ProcessSuspension] 0x1120d41e0 - [PID=7119, throttler=0x1120b0150] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-11-30 17:36:13.912 Df TouchDemo[7114:63db] [com.apple.WebKit:Process] WebContent[7119] 0x100812608 - [webPageID=7] WebPage::runJavaScriptInFrameInScriptWorld: frameID=0
2026-11-30 17:36:13.926 Df TouchDemo[7114:6388] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d000f0; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-11-30 17:36:13.962 Df TouchDemo[7114:63db] [com.apple.WebKit:Process] WebContent[7119] 0x100812608 - [webPageID=7] WebPage::runJavaScriptInFrameInScriptWorld: Request to run JavaScript succeeded
2026-11-30 17:36:13.964 Df TouchDemo[7114:6388] [com.apple.WebKit:ProcessSuspension] 0x1120d40f0 - [PID=7119, throttler=0x1120b0150] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-11-30 17:36:13.966 Df TouchDemo[7114:63db] [com.apple.WebKit:Process] WebContent[7119] 0x100812608 - [webPageID=7] WebPage::runJavaScriptInFrameInScriptWorld: frameID=0
2026-11-30 17:36:13.966 Df TouchDemo[7114:63db] [com.apple.WebKit:Process] WebContent[7119] 0x100812608 - [webPageID=7] WebPage::runJavaScriptInFrameInScriptWorld: Request to run JavaScript succeeded
2026-11-30 17:36:13.966 Df TouchDemo[7114:63db] [com.apple.WebKit:Process] WebContent[7119] 0x100812608 - [webPageID=7] WebPage::runJavaScriptInFrameInScriptWorld: frameID=0
2026-11-30 17:36:13.967 Df TouchDemo[7114:6388] [com.apple.WebKit:ProcessSuspension] 0x1120d4180 - [PID=7119, throttler=0x1120b0150] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-11-30 17:36:13.971 Df TouchDemo[7114:63db] [com.apple.WebKit:Process] WebContent[7119] 0x100812608 - [webPageID=7] WebPage::runJavaScriptInFrameInScriptWorld: Request to run JavaScript succeeded
2026-11-30 17:36:13.974 Df TouchDemo[7114:6388] (Foundation) TCWEB 133517ms mousedown button=0 buttons=1 x=187 y=146
2026-11-30 17:36:13.975 Df TouchDemo[7114:6388] [com.apple.WebKit:ProcessSuspension] 0x1120d41e0 - [PID=7119, throttler=0x1120b0150] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-11-30 17:36:14.008 Df TouchDemo[7114:6388] [com.apple.WebKit:ProcessSuspension] 0x1120d4240 - [PID=7119, throttler=0x1120b0150] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-11-30 17:36:14.013 Df TouchDemo[7114:63db] [com.apple.WebKit:Process] WebContent[7119] 0x100812608 - [webPageID=7] WebPage::runJavaScriptInFrameInScriptWorld: frameID=0
2026-11-30 17:36:14.014 Df TouchDemo[7114:63db] [com.apple.WebKit:Process] WebContent[7119] 0x100812608 - [webPageID=7] WebPage::runJavaScriptInFrameInScriptWorld: Request to run JavaScript succeeded
2026-11-30 17:36:14.014 Df TouchDemo[7114:6388] [com.apple.WebKit:ProcessSuspension] 0x1120d4240 - [PID=7119, throttler=0x1120b0150] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-11-30 17:36:14.073 Df TouchDemo[7114:6388] (Foundation) TCWEB 133620ms mouseup button=0 buttons=0 x=187 y=146
2026-11-30 17:36:14.073 Df TouchDemo[7114:6388] (Foundation) TCWEB 133620ms click button=0 buttons=0 x=187 y=146
