SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.tictactoe (App)
simulator: iPhone SE 9D39DA08-3FFF-4766-BBDA-E978A907991C
[x86_64:Mach-O 64-bit executable x86_64] [arm64:Mach-O 64-bit executable arm64]
/tmp/simx/Payload/App.app/App (for architecture x86_64):	Mach-O 64-bit executable x86_64
/tmp/simx/Payload/App.app/App (for architecture arm64):	Mach-O 64-bit executable arm64
com.duckyisc00l.tictactoe: 7021
launched (try 1)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-applog.log:3: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:78: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:86: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:179: [com.apple.extensionkit:default] Failed to resolve host network app id to config: bundleID: com.apple.WebKit.Networking instance ID: Optional([_EXExtensionInstanceIdentifier: 680FE5C5-250E-452C-9FD4-A41D31AA2787])
sim-applog.log:255: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:256: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:377: [com.apple.xpc:connection] [0x102e1f9a0] Re-initialization successful; calling out to event handler with XPC_ERROR_CONNECTION_INTERRUPTED
sim-applog.log:403: [com.apple.AppSSO:SOClient] configurationWithCompletion: success = YES, error = (null)
sim-applog.log:405: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access quirks from WebPrivacy.
sim-applog.log:406: [com.apple.WebKit:ResourceLoadStatistics] Failed to request query parameters from WebPrivacy.
sim-applog.log:409: [com.apple.WebKit:ResourceLoadStatistics] Failed to request known fingerprinting scripts from WebPrivacy: Error Domain=WebPrivacyErrorDomain Code=1001 "List data not found" UserInfo={NSLocalizedDescription=List data not found}
sim-applog.log:410: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access user agent string quirks from WebPrivacy.
sim-applog.log:426: [com.apple.WebKit:ResourceLoadStatistics] WebContent[7046] Unable to filter tracking query parameters (missing data)
sim-applog.log:449: [com.apple.WebKit:ResourceLoadStatistics] WebContent[7046] Unable to hide query parameters from script (missing data)   [x2 similar]
sim-applog.log:454: [com.apple.WebKit:ResourceLoadStatistics] Failed to request allowed query parameters from WebPrivacy.
sim-applog.log:516: [com.apple.WebKit:ResourceLoadStatistics] Failed to request restricted opener domains from WebPrivacy
## last lines of the app's output
## app's system log (last lines, full in sim-applog.log)
2026-12-14 20:17:29.662 Df App[7021:6615] [com.apple.WebKit:Network] WebContent[7046] [schemeHandler=1, webPageID=8, frameID=4294967297, taskID=63] WebURLSchemeTaskProxy::startLoading
2026-12-14 20:17:29.662 Df App[7021:6615] [com.apple.WebKit:Network] WebContent[7046]: [pageID=8, frameID=4294967297, resourceID=64] ResourceLoader::willSendRequestInternal: calling completion handler
2026-12-14 20:17:29.662 Df App[7021:6615] [com.apple.WebKit:ResourceLoading] WebContent[7046]: [pageID=8, frameID=4294967297, resourceID=64 SubResourceLoader::willSendRequestInternal: resource load finished; calling completion handler
2026-12-14 20:17:29.662 Df App[7021:6615] [com.apple.WebKit:Network] WebContent[7046] 0x10e0680e0 - [resourceLoader=0x11026a800, frameLoader=0x10e19c100, frame=0x10e08f260, webPageID=8, frameID=8, resourceID=8] WebLoaderStrategy::tryLoadingUsingURLSchemeHandler: URL will be handled by a UIProcess URL scheme handler
2026-12-14 20:17:29.662 Df App[7021:6615] [com.apple.WebKit:Network] WebContent[7046] [schemeHandler=1, webPageID=8, frameID=4294967297, taskID=64] WebURLSchemeTaskProxy::startLoading
2026-12-14 20:17:29.679 Df App[7021:6615] [com.apple.WebKit:Network] WebContent[7046]: [pageID=8, frameID=4294967297, resourceID=65] ResourceLoader::willSendRequestInternal: calling completion handler
2026-12-14 20:17:29.679 Df App[7021:6615] [com.apple.WebKit:ResourceLoading] WebContent[7046]: [pageID=8, frameID=4294967297, resourceID=65 SubResourceLoader::willSendRequestInternal: resource load finished; calling completion handler
2026-12-14 20:17:29.679 Df App[7021:6615] [com.apple.WebKit:Network] WebContent[7046] 0x10e0680e0 - [resourceLoader=0x11026a000, frameLoader=0x10e19c100, frame=0x10e08f260, webPageID=8, frameID=8, resourceID=8] WebLoaderStrategy::tryLoadingUsingURLSchemeHandler: URL will be handled by a UIProcess URL scheme handler
2026-12-14 20:17:29.679 Df App[7021:6615] [com.apple.WebKit:Network] WebContent[7046] [schemeHandler=1, webPageID=8, frameID=4294967297, taskID=65] WebURLSchemeTaskProxy::startLoading
2026-12-14 20:17:29.710 Df App[7021:6615] [com.apple.WebKit:Network] WebContent[7046] [schemeHandler=1, webPageID=8, frameID=4294967297, taskID=60] WebURLSchemeTaskProxy::didComplete
2026-12-14 20:17:29.710 Df App[7021:6615] [com.apple.WebKit:ResourceLoading] WebContent[7046]: [pageID=8, frameID=4294967297, resourceID=60 SubResourceLoader::didFinishLoading
2026-12-14 20:17:29.710 Df App[7021:6615] [com.apple.WebKit:Network] WebContent[7046] [schemeHandler=1, webPageID=8, frameID=4294967297, taskID=61] WebURLSchemeTaskProxy::didComplete
2026-12-14 20:17:29.710 Df App[7021:6615] [com.apple.WebKit:ResourceLoading] WebContent[7046]: [pageID=8, frameID=4294967297, resourceID=61 SubResourceLoader::didFinishLoading
2026-12-14 20:17:29.710 Df App[7021:6615] [com.apple.WebKit:Network] WebContent[7046] [schemeHandler=1, webPageID=8, frameID=4294967297, taskID=62] WebURLSchemeTaskProxy::didComplete
2026-12-14 20:17:29.710 Df App[7021:6615] [com.apple.WebKit:ResourceLoading] WebContent[7046]: [pageID=8, frameID=4294967297, resourceID=62 SubResourceLoader::didFinishLoading
2026-12-14 20:17:29.710 Df App[7021:6615] [com.apple.WebKit:Network] WebContent[7046] [schemeHandler=1, webPageID=8, frameID=4294967297, taskID=63] WebURLSchemeTaskProxy::didComplete
2026-12-14 20:17:29.710 Df App[7021:6615] [com.apple.WebKit:ResourceLoading] WebContent[7046]: [pageID=8, frameID=4294967297, resourceID=63 SubResourceLoader::didFinishLoading
2026-12-14 20:17:29.710 Df App[7021:6615] [com.apple.WebKit:Network] WebContent[7046] [schemeHandler=1, webPageID=8, frameID=4294967297, taskID=64] WebURLSchemeTaskProxy::didComplete
2026-12-14 20:17:29.710 Df App[7021:6615] [com.apple.WebKit:ResourceLoading] WebContent[7046]: [pageID=8, frameID=4294967297, resourceID=64 SubResourceLoader::didFinishLoading
2026-12-14 20:17:29.710 Df App[7021:6615] [com.apple.WebKit:Network] WebContent[7046] [schemeHandler=1, webPageID=8, frameID=4294967297, taskID=65] WebURLSchemeTaskProxy::didComplete
2026-12-14 20:17:29.710 Df App[7021:6615] [com.apple.WebKit:ResourceLoading] WebContent[7046]: [pageID=8, frameID=4294967297, resourceID=65 SubResourceLoader::didFinishLoading
2026-12-14 20:17:32.118 Df App[7021:65b4] [com.apple.WebKit:ProcessSuspension] 0x110128100 NavigationState is releasing background process assertion because a page load completed
2026-12-14 20:17:32.118 Df App[7021:65b4] [com.apple.WebKit:ProcessSuspension] 0x1100dc240 - [PID=7046, throttler=0x1100cc150] ProcessThrottler::Activity::invalidate: Ending background activity / 'Page Load'
2026-12-14 20:17:39.116 Df App[7021:6615] [com.apple.WebKit:PerformanceLogging] WebContent[7046]: PerformanceMonitor::measurePostLoadMemoryUsage: Process was using 49471104 bytes of memory after the page load.
2026-12-14 20:17:44.118 Df App[7021:6615] [com.apple.WebKit:PerformanceLogging] WebContent[7046]: PerformanceMonitor::measurePostLoadCPUUsage: Process was using 0.1% CPU after the page load.
## where the time went
+0s start
+333s simulator booted by prep.sh
+336s signed
+347s booted, home screen up
+368s installed
+380s launched
+419s watched 30s
+439s logs read, done
### prep.sh (background, from job start)
[+2s] AXe ready: v2.3.0
[+10s] Pillow ready
[+24s] frames.swift compiled
[+81s] simulator 9D39DA08-3FFF-4766-BBDA-E978A907991C: booting
[+336s] simulator booted
[+336s] all ready
