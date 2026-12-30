SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.phoneapptest (App)
simulator: iPhone SE E72ADCE3-924A-4B15-95BB-653A8DB412F5
[x86_64:Mach-O 64-bit executable x86_64] [arm64:Mach-O 64-bit executable arm64]
/tmp/simx/Payload/App.app/App (for architecture x86_64):	Mach-O 64-bit executable x86_64
/tmp/simx/Payload/App.app/App (for architecture arm64):	Mach-O 64-bit executable arm64
com.duckyisc00l.phoneapptest: 14962
launched (try 1)
RESULT: still running after 30s
memory over 1 min: 68 MB at the end, peak 68 MB (too short a run to see a trend)
## first distinct errors (app output, then system log)
sim-applog.log:32: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:214: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:215: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:274: [com.apple.extensionkit:default] Failed to resolve host network app id to config: bundleID: com.apple.WebKit.Networking instance ID: Optional([_EXExtensionInstanceIdentifier: 52F1B3D2-3F6F-4725-808A-E65997965067])
sim-applog.log:305: [com.apple.xpc:connection] [0x10df0f960] Re-initialization successful; calling out to event handler with XPC_ERROR_CONNECTION_INTERRUPTED
sim-applog.log:306: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access quirks from WebPrivacy.
sim-applog.log:307: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access user agent string quirks from WebPrivacy.
sim-applog.log:326: [com.apple.AppSSO:SOClient] configurationWithCompletion: success = YES, error = (null)
sim-applog.log:328: [com.apple.WebKit:ResourceLoadStatistics] Failed to request query parameters from WebPrivacy.
sim-applog.log:343: [com.apple.WebKit:ResourceLoadStatistics] Failed to request allowed query parameters from WebPrivacy.
sim-applog.log:349: [com.apple.WebKit:ResourceLoadStatistics] Failed to request restricted opener domains from WebPrivacy
## last lines of the app's output
## app's system log (last lines, full in sim-applog.log)
2026-12-30 08:53:37.946 Df App[14962:b1c2] [com.apple.WebKit:ProcessSuspension] 0x11e0049b0 - NavigationState will release its process network assertion soon because the page load completed
2026-12-30 08:53:37.946 Df App[14962:b1c2] [com.apple.WebKit:ProcessSuspension] 0x11e001760 - [PID=15443, throttler=0x11e000f90] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-30 08:53:37.947 Df App[14962:b1c2] [com.apple.WebKit:ProcessSuspension] 0x11e0017f0 - [PID=15443, throttler=0x11e000f90] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'Client navigation'
2026-12-30 08:53:37.949 E  App[14962:b1c2] [com.apple.WebKit:ResourceLoadStatistics] Failed to request restricted opener domains from WebPrivacy
2026-12-30 08:53:38.062 Df App[14962:b1c2] [com.apple.WebKit:Fullscreen] PlaybackSessionManagerProxy::requestHideAndExitFullscreen(C39945AA)
2026-12-30 08:53:38.066 Df App[14962:b1c2] [com.apple.WebKit:ProcessSuspension] 0x11e001760 - [PID=15443, throttler=0x11e000f90] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-30 08:53:38.152 Df App[14962:b1c2] [com.apple.WebKit:Loading] 0x11081ae20 - [pageProxyID=9, webPageID=10, PID=15443] WebPageProxy::didFinishDocumentLoadForFrame: frameID=13, isMainFrame=1
2026-12-30 08:53:38.217 A  App[14962:b1c2] (libsystem_containermanager.dylib) container_system_group_path_for_identifier
2026-12-30 08:53:38.217 Df App[14962:b1c2] [com.apple.containermanager:xpc] Requesting container lookup; class = 13, identifier = com.apple.nsurlsessiond, group_identifier = systemgroup.com.apple.nsurlstoragedresources, create = 1, temp = 0, euid = 501, uid = 501
2026-12-30 08:53:38.217 A  App[14962:b1c2] (libsystem_containermanager.dylib) container_query_t
2026-12-30 08:53:38.217 Df App[14962:b1c2] [com.apple.containermanager:xpc] Query; euid = 501, uid = 501, class = 13, identifier = [com.apple.nsurlsessiond](1), flags = 900000003
2026-12-30 08:53:38.219 Df App[14962:b1c2] [com.apple.containermanager:unspecified] container_query_get_single_result: success
2026-12-30 08:53:38.219 A  App[14962:b1c2] (libsystem_containermanager.dylib) container_copy_object
2026-12-30 08:53:38.219 Df App[14962:b1c2] [com.apple.containermanager:unspecified] container_system_group_path_for_identifier: success
2026-12-30 08:53:38.350 Df App[14962:b1c2] [com.apple.WebKit:Loading] 0x11081ae20 - [pageProxyID=9, webPageID=10, PID=15443] WebPageProxy::didNavigateWithNavigationDataShared:
2026-12-30 08:53:38.351 Df App[14962:b1c2] [com.apple.WebKit:Loading] 0x11081ae20 - [pageProxyID=9, webPageID=10, PID=15443] WebPageProxy::didSameDocumentNavigationForFrameViaJS: frameID=13, isMainFrame=1, type=2
2026-12-30 08:53:38.458 Df App[14962:b1c2] [com.apple.WebKit:Fullscreen] PlaybackSessionManagerProxy::requestHideAndExitFullscreen(C39945AA)
2026-12-30 08:53:38.459 Df App[14962:b1c2] [com.apple.WebKit:Fullscreen] PlaybackSessionManagerProxy::requestHideAndExitFullscreen(C39945AA)
2026-12-30 08:53:38.480 Df App[14962:b1c2] [com.apple.WebKit:Fullscreen] PlaybackSessionManagerProxy::requestHideAndExitFullscreen(C39945AA)
2026-12-30 08:53:38.692 Df App[14962:b1c2] [com.apple.WebKit:ViewState] 0x10f821600 (pageProxyID=9) -[WKWebView _didCommitLayerTree:] - finally received commit 25.42s after visible content rect update request; transactionID 1
2026-12-30 08:53:38.693 Df App[14962:b1c2] [com.apple.WebKit:ViewState] 0x10f821600 (pageProxyID=9) -[WKWebView _updateVisibleContentRects:] - scroll view state is non-stable, bailing (shouldDeferGeometryUpdates 0, dynamicViewportUpdateMode 0, needsResetViewStateAfterCommitLoadForMainFrame 1, sizeChangedSinceLastVisibleContentRectUpdate 0, [_scrollView isZoomBouncing] 0, currentlyAdjustingScrollViewInsetsForKeyboard 0)
2026-12-30 08:53:39.327 Df App[14962:b1c2] [com.apple.WebKit:ViewState] 0x10f821600 (pageProxyID=9) -[WKWebView _didCommitLayerTree:] - received a commit (2) while deferring visible content rect updates (dynamicViewportUpdateMode 0, needsResetViewStateAfterCommitLoadForMainFrame 1 (wants commit 2), sizeChangedSinceLastVisibleContentRectUpdate 0, [_scrollView isZoomBouncing] 0, currentlyAdjustingScrollViewInsetsForKeyboard 0)
2026-12-30 08:53:39.328 Df App[14962:b1c2] [com.apple.WebKit:ViewState] 0x10f821600 (pageProxyID=9) -[WKWebView _updateVisibleContentRects:] - performing first visible content rect update after deferring updates
2026-12-30 08:53:40.947 Df App[14962:b1c2] [com.apple.WebKit:ProcessSuspension] 0x11e0049b0 NavigationState is releasing background process assertion because a page load completed
2026-12-30 08:53:40.947 Df App[14962:b1c2] [com.apple.WebKit:ProcessSuspension] 0x11e0057b0 - [PID=15443, throttler=0x11e000f90] ProcessThrottler::Activity::invalidate: Ending background activity / 'Page Load'
## where the time went
+0s start
+337s simulator booted by prep.sh
+370s signed
+370s booted, home screen up
+415s installed
+472s launched
+527s watched 30s
+560s logs read, done
### prep.sh (background, from job start)
[+10s] AXe ready: v2.4.1-dirty
[+24s] simulator E72ADCE3-924A-4B15-95BB-653A8DB412F5: booting
[+93s] Pillow ready
[+321s] frames.swift compile failed (run.sh uses 'swift' instead)
[+349s] simulator booted
[+388s] fps.swift compiled
[+388s] all ready
