SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.tictactoe (App)
simulator: iPhone SE E72ADCE3-924A-4B15-95BB-653A8DB412F5
[x86_64:Mach-O 64-bit executable x86_64] [arm64:Mach-O 64-bit executable arm64]
/tmp/simx/Payload/App.app/App (for architecture x86_64):	Mach-O 64-bit executable x86_64
/tmp/simx/Payload/App.app/App (for architecture arm64):	Mach-O 64-bit executable arm64
com.duckyisc00l.tictactoe: 12756
launched (try 1)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-applog.log:33: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:202: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:205: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:206: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:245: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
sim-applog.log:250: [com.apple.extensionkit:default] Failed to resolve host network app id to config: bundleID: com.apple.WebKit.Networking instance ID: Optional([_EXExtensionInstanceIdentifier: 4D2F371C-B62A-4B36-A7B3-9A2F93A720C4])
sim-applog.log:284: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access quirks from WebPrivacy.
sim-applog.log:285: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access user agent string quirks from WebPrivacy.
sim-applog.log:298: [com.apple.xpc:connection] [0x103b07540] Re-initialization successful; calling out to event handler with XPC_ERROR_CONNECTION_INTERRUPTED
sim-applog.log:317: [com.apple.AppSSO:SOClient] configurationWithCompletion: success = YES, error = (null)
sim-applog.log:319: [com.apple.WebKit:ResourceLoadStatistics] Failed to request query parameters from WebPrivacy.
sim-applog.log:340: [com.apple.WebKit:ResourceLoadStatistics] Failed to request allowed query parameters from WebPrivacy.
sim-applog.log:345: [com.apple.WebKit:ResourceLoadStatistics] Failed to request restricted opener domains from WebPrivacy
## last lines of the app's output
## app's system log (last lines, full in sim-applog.log)
2026-12-22 08:04:21.410 Df App[12756:9ef5] [com.apple.WebKit:Loading] 0x10b000d00 - [PID=12767] WebProcessProxy::didStartProvisionalLoadForMainFrame:
2026-12-22 08:04:21.423 Df App[12756:9ef5] [com.apple.WebKit:Loading] 0x105008820 - [pageProxyID=9, webPageID=10, PID=12767] WebPageProxy::didNavigateWithNavigationDataShared:
2026-12-22 08:04:21.427 Df App[12756:9ef5] [com.apple.WebKit:Loading] 0x105008820 - [pageProxyID=9, webPageID=10, PID=12767] WebPageProxy::didCommitLoadForFrame: frameID=13, isMainFrame=1
2026-12-22 08:04:21.466 E  App[12756:9ef5] [com.apple.WebKit:ResourceLoadStatistics] Failed to request allowed query parameters from WebPrivacy.
2026-12-22 08:04:21.476 Df App[12756:9ef5] [com.apple.WebKit:Loading] 0x105008820 - [pageProxyID=9, webPageID=10, PID=12767] WebPageProxy::didFinishLoadForFrame: frameID=13, isMainFrame=1
2026-12-22 08:04:21.476 Df App[12756:9ef5] [com.apple.WebKit:ProcessSuspension] 0x10b0020d0 - NavigationState will release its process network assertion soon because the page load completed
2026-12-22 08:04:21.476 Df App[12756:9ef5] [com.apple.WebKit:ProcessSuspension] 0x10b001470 - [PID=12767, throttler=0x10b000d90] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-22 08:04:21.476 Df App[12756:9ef5] [com.apple.WebKit:ProcessSuspension] 0x10b003e30 - [PID=12767, throttler=0x10b000d90] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'Client navigation'
2026-12-22 08:04:21.477 E  App[12756:9ef5] [com.apple.WebKit:ResourceLoadStatistics] Failed to request restricted opener domains from WebPrivacy
2026-12-22 08:04:21.572 Df App[12756:9ef5] [com.apple.WebKit:Fullscreen] PlaybackSessionManagerProxy::requestHideAndExitFullscreen(C39945AA)
2026-12-22 08:04:21.576 Df App[12756:9ef5] [com.apple.WebKit:ProcessSuspension] 0x10b001470 - [PID=12767, throttler=0x10b000d90] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-22 08:04:21.664 Df App[12756:9ef5] [com.apple.WebKit:Loading] 0x105008820 - [pageProxyID=9, webPageID=10, PID=12767] WebPageProxy::didFinishDocumentLoadForFrame: frameID=13, isMainFrame=1
2026-12-22 08:04:21.803 Df App[12756:9ef5] [com.apple.WebKit:Loading] 0x105008820 - [pageProxyID=9, webPageID=10, PID=12767] WebPageProxy::didNavigateWithNavigationDataShared:
2026-12-22 08:04:21.803 Df App[12756:9ef5] [com.apple.WebKit:Loading] 0x105008820 - [pageProxyID=9, webPageID=10, PID=12767] WebPageProxy::didSameDocumentNavigationForFrameViaJS: frameID=13, isMainFrame=1, type=2
2026-12-22 08:04:21.886 Df App[12756:9ef5] [com.apple.WebKit:Fullscreen] PlaybackSessionManagerProxy::requestHideAndExitFullscreen(C39945AA)
2026-12-22 08:04:21.887 Df App[12756:9ef5] [com.apple.WebKit:Fullscreen] PlaybackSessionManagerProxy::requestHideAndExitFullscreen(C39945AA)
2026-12-22 08:04:21.902 Df App[12756:9ef5] [com.apple.WebKit:Fullscreen] PlaybackSessionManagerProxy::requestHideAndExitFullscreen(C39945AA)
2026-12-22 08:04:22.098 Df App[12756:9ef5] [com.apple.WebKit:ViewState] 0x104027400 (pageProxyID=9) -[WKWebView _updateVisibleContentRects:] - scroll view state is non-stable, bailing (shouldDeferGeometryUpdates 0, dynamicViewportUpdateMode 0, needsResetViewStateAfterCommitLoadForMainFrame 1, sizeChangedSinceLastVisibleContentRectUpdate 0, [_scrollView isZoomBouncing] 0, currentlyAdjustingScrollViewInsetsForKeyboard 0)
2026-12-22 08:04:22.697 Df App[12756:9ef5] [com.apple.WebKit:ViewState] 0x104027400 (pageProxyID=9) -[WKWebView _didCommitLayerTree:] - received a commit (2) while deferring visible content rect updates (dynamicViewportUpdateMode 0, needsResetViewStateAfterCommitLoadForMainFrame 1 (wants commit 2), sizeChangedSinceLastVisibleContentRectUpdate 0, [_scrollView isZoomBouncing] 0, currentlyAdjustingScrollViewInsetsForKeyboard 0)
2026-12-22 08:04:22.698 Df App[12756:9ef5] [com.apple.WebKit:ViewState] 0x104027400 (pageProxyID=9) -[WKWebView _updateVisibleContentRects:] - performing first visible content rect update after deferring updates
2026-12-22 08:04:24.477 Df App[12756:9ef5] [com.apple.WebKit:ProcessSuspension] 0x10b0020d0 NavigationState is releasing background process assertion because a page load completed
2026-12-22 08:04:24.477 Df App[12756:9ef5] [com.apple.WebKit:ProcessSuspension] 0x10b003ec0 - [PID=12767, throttler=0x10b000d90] ProcessThrottler::Activity::invalidate: Ending background activity / 'Page Load'
2026-12-22 08:04:49.049 A  App[12756:a9e4] (CoreFoundation) Loading Preferences From User Session CFPrefsD
2026-12-22 08:04:51.570 A  App[12756:a9e4] (CoreFoundation) Loading Preferences From User Session CFPrefsD
2026-12-22 08:04:51.975 A  App[12756:a9e4] (CoreFoundation) Loading Preferences From User Session CFPrefsD
## where the time went
+0s start
+309s simulator booted by prep.sh
+323s signed
+324s booted, home screen up
+370s installed
+374s launched
+419s watched 30s
+456s logs read, done
### prep.sh (background, from job start)
[+3s] AXe ready: v2.3.0-dirty
[+16s] simulator E72ADCE3-924A-4B15-95BB-653A8DB412F5: booting
[+74s] Pillow ready
[+317s] frames.swift compile failed (run.sh uses 'swift' instead)
[+317s] simulator booted
[+317s] all ready
