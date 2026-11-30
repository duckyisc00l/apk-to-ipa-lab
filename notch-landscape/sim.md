SUMMARY: FAIL. launched, still running, crash reports 0, steps 0 ok / 2 failed, expects 0 passed / 0 failed

app: com.example.touchdemo (TouchDemo)
simulator: iPhone 16 Pro Max 383AFE6B-0670-4FE2-A83A-052AC9C5C34A
[x86_64:Mach-O 64-bit executable x86_64] [arm64:Mach-O 64-bit executable arm64]
ci/touch/demo/simdd/Build/Products/Release-iphonesimulator/TouchDemo.app/TouchDemo (for architecture x86_64):	Mach-O 64-bit executable x86_64
ci/touch/demo/simdd/Build/Products/Release-iphonesimulator/TouchDemo.app/TouchDemo (for architecture arm64):	Mach-O 64-bit executable arm64
com.example.touchdemo: 44288
launched (try 1)
## input steps
input tool: axe v2.2.0
screen: 956x440 points (steps may give X and Y in points or as 50%)
tap 50% 70% FAILED: Error: Unable to determine coordinate mapping because screenshot probing failed for a landscape accessibility frame.
tap 50% 70% FAILED: Error: Unable to determine coordinate mapping because screenshot probing failed for a landscape accessibility frame.
shot 00-layout
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
## input errors (last lines)
Error: Unable to determine coordinate mapping because screenshot probing failed for a landscape accessibility frame.
Error: Unable to determine coordinate mapping because screenshot probing failed for a landscape accessibility frame.
RESULT: still running after 12s
## first distinct errors (app output, then system log)
sim-applog.log:2: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:73: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:74: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:77: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:322: [com.apple.extensionkit:default] Failed to resolve host network app id to config: bundleID: com.apple.WebKit.Networking instance ID: Optional([_EXExtensionInstanceIdentifier: 14BA81C1-FC79-48CA-BA8E-634203D9C86B])
sim-applog.log:376: [com.apple.xpc:connection] [0x102913c00] Re-initialization successful; calling out to event handler with XPC_ERROR_CONNECTION_INTERRUPTED
sim-applog.log:421: [com.apple.WebKit:ResourceLoadStatistics] WebContent[44313] Unable to hide query parameters from script (missing data)
sim-applog.log:463: [com.apple.Accessibility:AXRuntimeCommon] WebContent[44313] Could not register system wide server: -25204
sim-applog.log:467: [com.apple.BoardServices:XPCErrors] WebContent[44313] [C:1] Alloc com.apple.frontboard.systemappservices
## last lines of the app's output
2026-11-30 17:58:07.668 TouchDemo[44288:123954] TCWEB viewport 832x255
## app's system log (last lines, full in sim-applog.log)
2026-11-30 17:58:07.411 Df TouchDemo[44288:1e432] [com.apple.WebKit:ProcessSuspension] 0x1110d0240 - [PID=44313, throttler=0x1110bc150] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'Client navigation'
2026-11-30 17:58:07.413 Df TouchDemo[44288:1ea30] [com.apple.WebKit:RemoteLayerBuffers] WebContent[44313]: [renderingBackend=17] Created rendering backend for pageProxyID=6, webPageID=7
2026-11-30 17:58:07.413 Df TouchDemo[44288:1ea30] [com.apple.WebKit:Process] WebContent[44313] GPUProcessConnection::create - 0x1100c5b20
2026-11-30 17:58:07.414 Df TouchDemo[44288:1e432] [com.apple.WebKit:Sandbox] Successfully created a sandbox extension for '/Users/runner/Library/Developer/CoreSimulator/Devices/383AFE6B-0670-4FE2-A83A-052AC9C5C34A/data/Containers/Data/Application/FBEF7AA0-3170-4508-BA03-61A4594E2F3C/tmp/com.example.touchdemo/WebKit/MediaCache'
2026-11-30 17:58:07.414 Df TouchDemo[44288:1e432] [com.apple.WebKit:Sandbox] Successfully created a sandbox extension for '/Users/runner/Library/Developer/CoreSimulator/Devices/383AFE6B-0670-4FE2-A83A-052AC9C5C34A/data/Containers/Data/Application/FBEF7AA0-3170-4508-BA03-61A4594E2F3C/Library/WebKit/com.example.touchdemo/WebsiteData/MediaKeys/v1'
2026-11-30 17:58:07.414 Df TouchDemo[44288:1e432] [com.apple.WebKit:ProcessSuspension] 0x1111101e0 - GPUProcessProxy is taking a background assertion because a web process is requesting a connection
2026-11-30 17:58:07.544 Df TouchDemo[44288:1e432] [com.apple.WebKit:Process] 0x1111101e0 - GPUProcessProxy::didCreateContextForVisibilityPropagation: webPageProxyID: 6, pagePID: 7, contextID: 3
2026-11-30 17:58:07.544 Df TouchDemo[44288:1e432] [com.apple.WebKit:Process] Created visibility propagation interaction <_UIVisibilityPropagationInteraction: 0x60000260b060> for process with PID=44870
2026-11-30 17:58:07.561 Df TouchDemo[44288:1ea30] [com.apple.WebKit:Layout] WebContent[44313]: [webFrameID=4294967297, webPageID=7] WebLocalFrameLoaderClient::dispatchDidReachLayoutMilestone: dispatching DidReachLayoutMilestone (milestones=DidFirstMeaningfulPaint)
2026-11-30 17:58:07.562 Df TouchDemo[44288:1ea30] [com.apple.WebKit:Process] WebContent[44313] 0x1100c5b20 - GPUProcessConnection::didInitialize
2026-11-30 17:58:07.563 Df TouchDemo[44288:1ea30] [com.apple.Accessibility:AXCommon] WebContent[44313] Read Per-App on Init: Smart invert = (null)
2026-11-30 17:58:07.563 E  TouchDemo[44288:1ea30] [com.apple.Accessibility:AXRuntimeCommon] WebContent[44313] Could not register system wide server: -25204
2026-11-30 17:58:07.563 E  TouchDemo[44288:1ea30] [com.apple.Accessibility:AXRuntimeCommon] WebContent[44313] _AXAddToElementCache was called even though the element was in the cache: <WKAccessibilityWebPageObject: 0x600002104b90>
2026-11-30 17:58:07.694 Df TouchDemo[44288:1e432] [com.apple.WebKit:RemoteLayerTree] RemoteLayerTreeDrawingAreaProxy(9) Unhiding layer tree
2026-11-30 17:58:07.697 Df TouchDemo[44288:1e432] [com.apple.WebKit:ViewState] 0x10404ea00 (pageProxyID=6) -[WKWebView _didCommitLayerTree:] - finally received commit 16.05s after visible content rect update request; transactionID 1
2026-11-30 17:58:09.762 Df TouchDemo[44288:1ea30] [com.apple.BoardServices:XPCErrors] WebContent[44313] [C:1] Alloc com.apple.frontboard.systemappservices
2026-11-30 17:58:09.813 Df TouchDemo[44288:1ea30] [com.apple.UIKit:UIScreen] WebContent[44313] Evaluated capturing state as 0 on <UIScreen: 0x105421450> for initial
2026-11-30 17:58:09.813 Df TouchDemo[44288:1ea30] [com.apple.UIKit:UIScreen] WebContent[44313] Evaluated capturing state as 0 on <UIScreen: 0x105421450> for CADisplay KVO
2026-11-30 17:58:09.816 Df TouchDemo[44288:1ea30] [com.apple.Accessibility:AXSupportCommon] WebContent[44313] Read CategoryName: per-app = 1, category name = (null)
2026-11-30 17:58:09.816 Df TouchDemo[44288:1ea30] [com.apple.Accessibility:AXSupportCommon] WebContent[44313] Read CategoryName: per-app = 0, category name = (null)
2026-11-30 17:58:09.865 Df TouchDemo[44288:1ea30] [com.apple.BackBoard:Display] WebContent[44313] [FBSDisplaySource 1-1] silently connecting raw configuration: <FBSDisplayConfiguration: 0x600003d3f480; Main; mode: "440x956@3x 60Hz p3 SDR">
2026-11-30 17:58:10.412 Df TouchDemo[44288:1e432] [com.apple.WebKit:ProcessSuspension] 0x11112c100 NavigationState is releasing background process assertion because a page load completed
2026-11-30 17:58:10.412 Df TouchDemo[44288:1e432] [com.apple.WebKit:ProcessSuspension] 0x1110d0270 - [PID=44313, throttler=0x1110bc150] ProcessThrottler::Activity::invalidate: Ending background activity / 'Page Load'
2026-11-30 17:58:17.408 Df TouchDemo[44288:1ea30] [com.apple.WebKit:PerformanceLogging] WebContent[44313]: PerformanceMonitor::measurePostLoadMemoryUsage: Process was using 35938240 bytes of memory after the page load.
2026-11-30 17:58:22.409 Df TouchDemo[44288:1ea30] [com.apple.WebKit:PerformanceLogging] WebContent[44313]: PerformanceMonitor::measurePostLoadCPUUsage: Process was using 0.1% CPU after the page load.
