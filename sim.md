SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.tictacoff (App)
simulator: iPhone SE E72ADCE3-924A-4B15-95BB-653A8DB412F5
[x86_64:Mach-O 64-bit executable x86_64] [arm64:Mach-O 64-bit executable arm64]
/tmp/simx/Payload/App.app/App (for architecture x86_64):	Mach-O 64-bit executable x86_64
/tmp/simx/Payload/App.app/App (for architecture arm64):	Mach-O 64-bit executable arm64
com.duckyisc00l.tictacoff: 12893
launched (try 1)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-applog.log:26: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:196: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:197: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:246: [com.apple.extensionkit:default] Failed to resolve host network app id to config: bundleID: com.apple.WebKit.Networking instance ID: Optional([_EXExtensionInstanceIdentifier: 4884FC6F-3430-40B4-96F1-71943408DB3D])
sim-applog.log:269: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access quirks from WebPrivacy.
sim-applog.log:270: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access user agent string quirks from WebPrivacy.
sim-applog.log:292: [com.apple.xpc:connection] [0x10c408b30] Re-initialization successful; calling out to event handler with XPC_ERROR_CONNECTION_INTERRUPTED
sim-applog.log:312: [com.apple.AppSSO:SOClient] configurationWithCompletion: success = YES, error = (null)
sim-applog.log:314: [com.apple.WebKit:ResourceLoadStatistics] Failed to request query parameters from WebPrivacy.
sim-applog.log:326: [com.apple.WebKit:ResourceLoadStatistics] Failed to request allowed query parameters from WebPrivacy.
sim-applog.log:330: [com.apple.WebKit:ResourceLoadStatistics] Failed to request restricted opener domains from WebPrivacy
sim-applog.log:347: [com.apple.WebPrivacy:XPC] Updated list with error: DownloadFailed   [x5 similar]
## last lines of the app's output
## app's system log (last lines, full in sim-applog.log)
2026-12-21 22:00:03.034 Df App[12893:a2a9] [com.apple.WebKit:Loading] 0x10d01b420 - [pageProxyID=10, webPageID=11, PID=12912] WebPageProxy::didNavigateWithNavigationDataShared:
2026-12-21 22:00:03.034 Df App[12893:a2a9] [com.apple.WebKit:Loading] 0x10d01b420 - [pageProxyID=10, webPageID=11, PID=12912] WebPageProxy::didSameDocumentNavigationForFrameViaJS: frameID=14, isMainFrame=1, type=2
2026-12-21 22:00:03.200 Df App[12893:a2a9] [com.apple.WebKit:Fullscreen] PlaybackSessionManagerProxy::requestHideAndExitFullscreen(E388FBA4)
2026-12-21 22:00:03.201 Df App[12893:a2a9] [com.apple.WebKit:Fullscreen] PlaybackSessionManagerProxy::requestHideAndExitFullscreen(E388FBA4)
2026-12-21 22:00:03.245 Df App[12893:a2a9] [com.apple.WebKit:Fullscreen] PlaybackSessionManagerProxy::requestHideAndExitFullscreen(E388FBA4)
2026-12-21 22:00:03.554 Df App[12893:a2a9] [com.apple.WebKit:ViewState] 0x10e024e00 (pageProxyID=10) -[WKWebView _didCommitLayerTree:] - finally received commit 6.71s after visible content rect update request; transactionID 1
2026-12-21 22:00:03.555 Df App[12893:a2a9] [com.apple.WebKit:ViewState] -[WKWebView 0x10e024e00 _scheduleVisibleContentRectUpdateAfterScrollInView]: hasScheduledVisibleRectUpdate is true but haven't updated visible content rects for 1.40s (last update was 6.27s ago) - valid 1
2026-12-21 22:00:03.555 Df App[12893:a2a9] [com.apple.WebKit:ViewState] -[WKWebView 0x10e024e00 _scheduleVisibleContentRectUpdateAfterScrollInView]: hasScheduledVisibleRectUpdate is true but haven't updated visible content rects for 1.40s (last update was 6.27s ago) - valid 1
2026-12-21 22:00:03.555 Df App[12893:a2a9] [com.apple.WebKit:ViewState] 0x10e024e00 (pageProxyID=10) -[WKWebView _updateVisibleContentRects:] - scroll view state is non-stable, bailing (shouldDeferGeometryUpdates 0, dynamicViewportUpdateMode 0, needsResetViewStateAfterCommitLoadForMainFrame 1, sizeChangedSinceLastVisibleContentRectUpdate 0, [_scrollView isZoomBouncing] 0, currentlyAdjustingScrollViewInsetsForKeyboard 0)
2026-12-21 22:00:04.187 Df App[12893:a2a9] [com.apple.WebKit:ViewState] 0x10e024e00 (pageProxyID=10) -[WKWebView _didCommitLayerTree:] - received a commit (2) while deferring visible content rect updates (dynamicViewportUpdateMode 0, needsResetViewStateAfterCommitLoadForMainFrame 1 (wants commit 2), sizeChangedSinceLastVisibleContentRectUpdate 0, [_scrollView isZoomBouncing] 0, currentlyAdjustingScrollViewInsetsForKeyboard 0)
2026-12-21 22:00:04.188 Df App[12893:a2a9] [com.apple.WebKit:ViewState] 0x10e024e00 (pageProxyID=10) -[WKWebView _updateVisibleContentRects:] - performing first visible content rect update after deferring updates
2026-12-21 22:00:05.566 Df App[12893:a2a9] [com.apple.WebKit:ProcessSuspension] 0x114004770 NavigationState is releasing background process assertion because a page load completed
2026-12-21 22:00:05.566 Df App[12893:a2a9] [com.apple.WebKit:ProcessSuspension] 0x114007e30 - [PID=12912, throttler=0x114000eb0] ProcessThrottler::Activity::invalidate: Ending background activity / 'Page Load'
2026-12-21 22:00:15.037 E  App[12893:a2bb] [com.apple.WebPrivacy:XPC] Updated list with error: DownloadFailed
2026-12-21 22:00:15.038 E  App[12893:a2bb] [com.apple.WebPrivacy:XPC] Updated list with error: DownloadFailed
2026-12-21 22:00:19.224 E  App[12893:a2bb] [com.apple.WebPrivacy:XPC] Updated list with error: DownloadFailed
2026-12-21 22:00:19.225 E  App[12893:a2bb] [com.apple.WebPrivacy:XPC] Updated list with error: DownloadFailed
2026-12-21 22:00:26.931 A  App[12893:a2a9] (libsystem_containermanager.dylib) container_system_group_path_for_identifier
2026-12-21 22:00:26.931 Df App[12893:a2a9] [com.apple.containermanager:xpc] Requesting container lookup; class = 13, identifier = com.apple.nsurlsessiond, group_identifier = systemgroup.com.apple.nsurlstoragedresources, create = 1, temp = 0, euid = 501, uid = 501
2026-12-21 22:00:26.931 A  App[12893:a2a9] (libsystem_containermanager.dylib) container_query_t
2026-12-21 22:00:26.931 Df App[12893:a2a9] [com.apple.containermanager:xpc] Query; euid = 501, uid = 501, class = 13, identifier = [com.apple.nsurlsessiond](1), flags = 900000003
2026-12-21 22:00:26.933 Df App[12893:a2a9] [com.apple.containermanager:unspecified] container_query_get_single_result: success
2026-12-21 22:00:26.933 A  App[12893:a2a9] (libsystem_containermanager.dylib) container_copy_object
2026-12-21 22:00:26.933 Df App[12893:a2a9] [com.apple.containermanager:unspecified] container_system_group_path_for_identifier: success
2026-12-21 22:00:27.967 E  App[12893:ad61] [com.apple.WebPrivacy:XPC] Updated list with error: DownloadFailed
## where the time went
+0s start
+319s simulator booted by prep.sh
+340s signed
+340s booted, home screen up
+392s installed
+399s launched
+445s watched 30s
+459s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.3.0-dirty
[+15s] simulator E72ADCE3-924A-4B15-95BB-653A8DB412F5: booting
[+86s] Pillow ready
[+311s] frames.swift compiled
[+326s] simulator booted
[+326s] all ready
