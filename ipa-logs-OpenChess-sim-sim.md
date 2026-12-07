SUMMARY: PASS. launched, still running, crash reports 0, steps 6 ok / 0 failed, expects 4 passed / 0 failed

app: com.duckyisc00l.openchess (App)
simulator: iPhone 17 C231B9E7-0AAD-424B-AE62-E5FDB90E8C57
[x86_64:Mach-O 64-bit executable x86_64] [arm64:Mach-O 64-bit executable arm64]
proj/simdd/Build/Products/Release-iphonesimulator/App.app/App (for architecture x86_64):	Mach-O 64-bit executable x86_64
proj/simdd/Build/Products/Release-iphonesimulator/App.app/App (for architecture arm64):	Mach-O 64-bit executable arm64
com.duckyisc00l.openchess: 20130
launched (try 1)
## input steps
input tool: axe v2.2.0
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot 0-home
expect "Play a bot": PASS
tapon "Solve puzzles" (at 105 452)
shot 1-puzzle
expect "White to move": PASS
tapon "Home" (at 40 824)
tapon "Play a bot" (at 169 216)
shot 2-bots
expect "Beginners": PASS
tap 42% 82%
shot 3-game
ui game: Open Chess | Vertical scroll bar, 1 page | 0% | Horizontal scroll bar, 1 page
tap 56% 50%
shot 4-e2-picked
tap 56% 38%
shot 5-e4
expect "Undo": PASS
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-console.log:1: objc[20130]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x139dc4310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:11: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:78: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:92: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:169: [com.apple.extensionkit:default] Failed to resolve host network app id to config: bundleID: com.apple.WebKit.Networking instance ID: Optional([_EXExtensionInstanceIdentifier: B1F000C1-C502-43C7-A88B-20FA2A62AD10])
sim-applog.log:234: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:235: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:368: [com.apple.xpc:connection] [0x133020000] Re-initialization successful; calling out to event handler with XPC_ERROR_CONNECTION_INTERRUPTED
sim-applog.log:387: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access quirks from WebPrivacy.
sim-applog.log:388: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access user agent string quirks from WebPrivacy.
sim-applog.log:389: [com.apple.WebKit:ResourceLoadStatistics] Failed to request query parameters from WebPrivacy.
sim-applog.log:390: [com.apple.WebKit:ResourceLoadStatistics] Failed to request known fingerprinting scripts from WebPrivacy: Error Domain=WebPrivacyErrorDomain Code=1001 "List data not found" UserInfo={NSLocalizedDescription=List data not found}
sim-applog.log:410: [com.apple.AppSSO:SOClient] configurationWithCompletion: success = YES, error = (null)
sim-applog.log:441: [com.apple.WebKit:ResourceLoadStatistics] WebContent[20134] Unable to hide query parameters from script (missing data)   [x6 similar]
sim-applog.log:446: [com.apple.WebKit:ResourceLoadStatistics] Failed to request allowed query parameters from WebPrivacy.
sim-applog.log:490: [com.apple.WebKit:ResourceLoadStatistics] Failed to request restricted opener domains from WebPrivacy
sim-applog.log:985: [com.apple.BoardServices:XPCErrors] WebContent[20134] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:1015: [com.apple.DataDeliveryServices:Query] WebContent[20134] Error for queryMetaDataSync: 2
sim-applog.log:1168: [com.apple.BoardServices:XPCErrors] [C:3] Alloc com.apple.inputservice.input-ui-host
sim-applog.log:1172: [com.apple.xpc:connection] [0x1037cb700] failed to do a bootstrap look-up: xpc_error=[3: No such process]   [x2 similar]
sim-applog.log:1173: [com.apple.xpc:connection] [0x1037cb700] invalidated after a failed init   [x2 similar]
sim-applog.log:1277: [com.apple.WebKit:ProcessSuspension] 0x10e124160 - ProcessAssertion() Failed to create capability MediaPlayback   [x7 similar]
sim-applog.log:1284: [com.apple.runningboard:assertion] Error acquiring assertion: <Error Domain=RBSServiceErrorDomain Code=1 "(originator doesn't have entitlement com.apple.runningboard.assertions.webkit AND originator doesn't have entitlement com.apple.multitasking.systemappassertions)" UserInfo={NSLocalizedFailureReason=(originator doesn't have entitlement com.apple.runningboard.assertions.webkit AND originator doe   [x7 similar]
sim-applog.log:1285: [com.apple.WebKit:ProcessSuspension] 0x10e124160 - ProcessAssertion::acquireSync Failed to acquire RBS assertion 'WebKit Media Playback' for process with PID=20134, error: Error Domain=RBSServiceErrorDomain Code=1 "(originator doesn't have entitlement com.apple.runningboard.assertions.webkit AND originator doesn't have entitlement com.apple.multitasking.systemappassertions)" UserInfo={NSLocalizedF   [x7 similar]
sim-applog.log:1318: [com.apple.TextInputUI:CandidateGeneration] Attempted to update accumulator from source type: 0, after completion has already been called for token:[DF41A31A]. This is an error and will be ignored.
... and 1 more distinct errors
## last lines of the app's output
objc[20130]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x139dc4310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebKit.axbundle/WebKit (0x1391e4398). This may cause spurious casting failures and mysterious crashes. One of the duplicates must be removed or renamed.
## app's system log (last lines, full in sim-applog.log)
2026-12-07 17:34:32.407 Df App[20130:e452] [com.apple.WebKit:Media] WebContent[20134] AudioParam::AudioParam(6600164834376613909) name = gain, value = 1, default = 1, min = -3.4028235e+38, max = 3.4028235e+38
2026-12-07 17:34:32.407 Df App[20130:e452] [com.apple.WebKit:Media] WebContent[20134] AudioNode::setChannelCount(6600164834376613897) 2
2026-12-07 17:34:32.407 Df App[20130:e452] [com.apple.WebKit:Media] WebContent[20134] AudioNode::setChannelCountMode(6600164834376613897) 0
2026-12-07 17:34:32.407 Df App[20130:e452] [com.apple.WebKit:Media] WebContent[20134] AudioNode::setChannelInterpretation(6600164834376613897) 0
2026-12-07 17:34:32.407 Df App[20130:e452] [com.apple.WebKit:Media] WebContent[20134] AudioNode::connect(6600164834376613896) NodeTypeGain, output = 0, input = 0
2026-12-07 17:34:32.407 Df App[20130:e452] [com.apple.WebKit:Media] WebContent[20134] AudioNode::connect(6600164834376613897) NodeTypeDestination, output = 0, input = 0
2026-12-07 17:34:32.407 Df App[20130:e452] [com.apple.WebKit:Media] WebContent[20134] AudioNode::startPlaying(6600164834376613896) when = 0, offset = 0, duration = 0
2026-12-07 17:34:32.426 Df App[20130:e3e6] [com.apple.WebKit:ProcessSuspension] 0x10e0d80c0 - [PID=20134] WebProcessProxy::updateAudibleMediaAssertions: Taking MediaPlayback assertion for WebProcess
2026-12-07 17:34:32.426 Df App[20130:e3e6] [com.apple.WebKit:Process] AssertionCapability::AssertionCapability: taking assertion MediaPlayback
2026-12-07 17:34:32.427 Df App[20130:e3e6] [com.apple.WebKit:ProcessSuspension] 0x10e124160 - ProcessAssertion() Failed to create capability MediaPlayback
2026-12-07 17:34:32.427 Df App[20130:16325] [com.apple.WebKit:ProcessSuspension] 0x10e124160 - ProcessAssertion::acquireSync Trying to take RBS assertion 'WebKit Media Playback' for process with PID=20134
2026-12-07 17:34:32.427 Df App[20130:e3e6] [com.apple.WebKit:ProcessSuspension] 0x1036a4e18 - [pageProxyID=8, webPageID=9, PID=20134] WebPageProxy::updateThrottleState: Cancelling timer to release foreground assertion
2026-12-07 17:34:32.428 E  App[20130:16325] [com.apple.runningboard:assertion] Error acquiring assertion: <Error Domain=RBSServiceErrorDomain Code=1 "(originator doesn't have entitlement com.apple.runningboard.assertions.webkit AND originator doesn't have entitlement com.apple.multitasking.systemappassertions)" UserInfo={NSLocalizedFailureReason=(originator doesn't have entitlement com.apple.runningboard.assertions.webkit AND originator doesn't have entitlement com.apple.multitasking.systemappassertions)}>
2026-12-07 17:34:32.428 E  App[20130:16325] [com.apple.WebKit:ProcessSuspension] 0x10e124160 - ProcessAssertion::acquireSync Failed to acquire RBS assertion 'WebKit Media Playback' for process with PID=20134, error: Error Domain=RBSServiceErrorDomain Code=1 "(originator doesn't have entitlement com.apple.runningboard.assertions.webkit AND originator doesn't have entitlement com.apple.multitasking.systemappassertions)" UserInfo={NSLocalizedFailureReason=(originator doesn't have entitlement com.apple.runningboard.assertions.webkit AND originator doesn't have entitlement com.apple.multitasking.systemappassertions)}
2026-12-07 17:34:32.428 Df App[20130:e3e6] [com.apple.WebKit:ProcessSuspension] 0x10e124160 - ProcessAssertion::processAssertionWasInvalidated() PID=20134
2026-12-07 17:34:32.482 Df App[20130:e3e6] [com.apple.WebKit:ProcessSuspension] 0x10e0d80c0 - [PID=20134] WebProcessProxy::updateAudibleMediaAssertions: Releasing MediaPlayback assertion for WebProcess
2026-12-07 17:34:32.482 Df App[20130:e3e6] [com.apple.WebKit:ProcessSuspension] 0x103588508 - WebProcessPool::updateAudibleMediaAssertions: Starting timer to clear audible activity in 5 seconds because we are no longer playing audio
2026-12-07 17:34:32.482 Df App[20130:e3e6] [com.apple.WebKit:ProcessSuspension] 0x10e124160 - ~ProcessAssertion: Releasing process assertion 'WebKit Media Playback' for process with PID=20134
2026-12-07 17:34:32.482 Df App[20130:e3e6] [com.apple.WebKit:ProcessSuspension] 0x1036a4e18 - [pageProxyID=8, webPageID=9, PID=20134] WebPageProxy::updateThrottleState: UIProcess starting timer to release a foreground assertion in 10 seconds if audio doesn't start to play
2026-12-07 17:34:37.484 Df App[20130:e3e6] [com.apple.WebKit:ProcessSuspension] 0x103588508 - WebProcessPool::clearAudibleActivity: The number of processes playing audible media is now zero. Releasing UI process assertion.
2026-12-07 17:34:37.485 Df App[20130:e3e6] [com.apple.WebKit:ProcessSuspension] 0x10e124210 - ~ProcessAssertion: Releasing process assertion 'WebKit Media Playback' for process with PID=20151
2026-12-07 17:34:42.485 Df App[20130:e3e6] [com.apple.WebKit:ProcessSuspension] 0x1036a4e18 - [pageProxyID=8, webPageID=9, PID=20134] WebPageProxy::clearAudibleActivity: UIProcess is releasing a foreground assertion because we are no longer playing audio
2026-12-07 17:34:42.485 Df App[20130:e3e6] [com.apple.WebKit:ProcessSuspension] 0x10e084120 - [PID=20134, throttler=0x10e0d8150] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'View is playing audio'
2026-12-07 17:35:12.659 Df App[20130:e452] [com.apple.WebKit:Media] WebContent[20134] AudioNode::~AudioNode(6600164834376613897)
2026-12-07 17:35:12.660 Df App[20130:e452] [com.apple.WebKit:Media] WebContent[20134] AudioNode::~AudioNode(6600164834376613896)
## where the time went
+0s start
+374s simulator booted by prep.sh
+376s signed
+390s booted, home screen up
+411s installed
+432s launched
+495s watched 30s
+495s input tool ready
+771s steps done
+782s recording turned into GIF and contact sheet
+792s logs read, done
### prep.sh (background, from job start)
[+6s] AXe ready: v2.2.0
[+20s] Pillow ready
[+41s] simulator C231B9E7-0AAD-424B-AE62-E5FDB90E8C57: booting
[+43s] frames.swift compiled
[+639s] simulator booted
[+639s] all ready
