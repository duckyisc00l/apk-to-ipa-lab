SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.phoneapptest (App)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
[x86_64:Mach-O 64-bit executable x86_64] [arm64:Mach-O 64-bit executable arm64]
/tmp/simx/Payload/App.app/App (for architecture x86_64):	Mach-O 64-bit executable x86_64
/tmp/simx/Payload/App.app/App (for architecture arm64):	Mach-O 64-bit executable arm64
com.duckyisc00l.phoneapptest: 4842
launched (try 1)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-applog.log:8: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:78: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:85: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:165: [com.apple.extensionkit:default] Failed to resolve host network app id to config: bundleID: com.apple.WebKit.Networking instance ID: Optional([_EXExtensionInstanceIdentifier: 4B1274D8-C9D7-4A1D-AA05-39F4D72B399B])
sim-applog.log:231: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:232: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:305: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access quirks from WebPrivacy.
sim-applog.log:306: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access user agent string quirks from WebPrivacy.
sim-applog.log:307: [com.apple.WebKit:ResourceLoadStatistics] Failed to request known fingerprinting scripts from WebPrivacy: Error Domain=WebPrivacyErrorDomain Code=1001 "List data not found" UserInfo={NSLocalizedDescription=List data not found}
sim-applog.log:388: [com.apple.xpc:connection] [0x131c357c0] Re-initialization successful; calling out to event handler with XPC_ERROR_CONNECTION_INTERRUPTED
sim-applog.log:398: [com.apple.WebKit:ResourceLoadStatistics] Failed to request query parameters from WebPrivacy.
sim-applog.log:425: [com.apple.AppSSO:SOClient] configurationWithCompletion: success = YES, error = (null)
sim-applog.log:458: [com.apple.WebKit:ResourceLoadStatistics] WebContent[4867] Unable to hide query parameters from script (missing data)   [x2 similar]
sim-applog.log:463: [com.apple.WebKit:ResourceLoadStatistics] Failed to request allowed query parameters from WebPrivacy.
sim-applog.log:525: [com.apple.WebKit:ResourceLoadStatistics] Failed to request restricted opener domains from WebPrivacy
## last lines of the app's output
## app's system log (last lines, full in sim-applog.log)
2026-12-21 21:46:30.350 Df App[4842:4faf] [com.apple.WebKit:Network] WebContent[4867]: [pageID=8, frameID=4294967297, resourceID=70] ResourceLoader::willSendRequestInternal: calling completion handler
2026-12-21 21:46:30.350 Df App[4842:4faf] [com.apple.WebKit:ResourceLoading] WebContent[4867]: [pageID=8, frameID=4294967297, resourceID=70 SubResourceLoader::willSendRequestInternal: resource load finished; calling completion handler
2026-12-21 21:46:30.350 Df App[4842:4faf] [com.apple.WebKit:Network] WebContent[4867] 0x10d0680e0 - [resourceLoader=0x10e9b0800, frameLoader=0x10d1c4100, frame=0x10d027260, webPageID=8, frameID=4294967297, resourceID=70] WebLoaderStrategy::tryLoadingUsingURLSchemeHandler: URL will be handled by a UIProcess URL scheme handler
2026-12-21 21:46:30.350 Df App[4842:4faf] [com.apple.WebKit:Network] WebContent[4867] [schemeHandler=1, webPageID=8, frameID=4294967297, taskID=70] WebURLSchemeTaskProxy::startLoading
2026-12-21 21:46:30.366 Df App[4842:4faf] [com.apple.WebKit:Network] WebContent[4867]: [pageID=8, frameID=4294967297, resourceID=71] ResourceLoader::willSendRequestInternal: calling completion handler
2026-12-21 21:46:30.366 Df App[4842:4faf] [com.apple.WebKit:ResourceLoading] WebContent[4867]: [pageID=8, frameID=4294967297, resourceID=71 SubResourceLoader::willSendRequestInternal: resource load finished; calling completion handler
2026-12-21 21:46:30.366 Df App[4842:4faf] [com.apple.WebKit:Network] WebContent[4867] 0x10d0680e0 - [resourceLoader=0x131436000, frameLoader=0x10d1c4100, frame=0x10d027260, webPageID=8, frameID=4294967297, resourceID=71] WebLoaderStrategy::tryLoadingUsingURLSchemeHandler: URL will be handled by a UIProcess URL scheme handler
2026-12-21 21:46:30.366 Df App[4842:4faf] [com.apple.WebKit:Network] WebContent[4867] [schemeHandler=1, webPageID=8, frameID=4294967297, taskID=71] WebURLSchemeTaskProxy::startLoading
2026-12-21 21:46:30.406 Df App[4842:4faf] [com.apple.WebKit:Network] WebContent[4867] [schemeHandler=1, webPageID=8, frameID=4294967297, taskID=66] WebURLSchemeTaskProxy::didComplete
2026-12-21 21:46:30.406 Df App[4842:4faf] [com.apple.WebKit:ResourceLoading] WebContent[4867]: [pageID=8, frameID=4294967297, resourceID=66 SubResourceLoader::didFinishLoading
2026-12-21 21:46:30.406 Df App[4842:4faf] [com.apple.WebKit:Network] WebContent[4867] [schemeHandler=1, webPageID=8, frameID=4294967297, taskID=67] WebURLSchemeTaskProxy::didComplete
2026-12-21 21:46:30.406 Df App[4842:4faf] [com.apple.WebKit:ResourceLoading] WebContent[4867]: [pageID=8, frameID=4294967297, resourceID=67 SubResourceLoader::didFinishLoading
2026-12-21 21:46:30.407 Df App[4842:4faf] [com.apple.WebKit:Network] WebContent[4867] [schemeHandler=1, webPageID=8, frameID=4294967297, taskID=68] WebURLSchemeTaskProxy::didComplete
2026-12-21 21:46:30.407 Df App[4842:4faf] [com.apple.WebKit:ResourceLoading] WebContent[4867]: [pageID=8, frameID=4294967297, resourceID=68 SubResourceLoader::didFinishLoading
2026-12-21 21:46:30.407 Df App[4842:4faf] [com.apple.WebKit:Network] WebContent[4867] [schemeHandler=1, webPageID=8, frameID=4294967297, taskID=69] WebURLSchemeTaskProxy::didComplete
2026-12-21 21:46:30.407 Df App[4842:4faf] [com.apple.WebKit:ResourceLoading] WebContent[4867]: [pageID=8, frameID=4294967297, resourceID=69 SubResourceLoader::didFinishLoading
2026-12-21 21:46:30.407 Df App[4842:4faf] [com.apple.WebKit:Network] WebContent[4867] [schemeHandler=1, webPageID=8, frameID=4294967297, taskID=70] WebURLSchemeTaskProxy::didComplete
2026-12-21 21:46:30.407 Df App[4842:4faf] [com.apple.WebKit:ResourceLoading] WebContent[4867]: [pageID=8, frameID=4294967297, resourceID=70 SubResourceLoader::didFinishLoading
2026-12-21 21:46:30.407 Df App[4842:4faf] [com.apple.WebKit:Network] WebContent[4867] [schemeHandler=1, webPageID=8, frameID=4294967297, taskID=71] WebURLSchemeTaskProxy::didComplete
2026-12-21 21:46:30.407 Df App[4842:4faf] [com.apple.WebKit:ResourceLoading] WebContent[4867]: [pageID=8, frameID=4294967297, resourceID=71 SubResourceLoader::didFinishLoading
2026-12-21 21:46:30.420 Df App[4842:4eb3] [com.apple.WebKit:Loading] 0x1022b0e18 - [pageProxyID=7, webPageID=8, PID=4867] WebPageProxy::didGeneratePageLoadTiming: url=<private> firstVisualLayout=31.997 firstMeaningfulPaint=32.012 domContentLoaded=31.761 loadEvent=15.824 subresourcesFinished=15.824
2026-12-21 21:46:34.344 Df App[4842:4eb3] [com.apple.WebKit:Loading] beginSafeBrowsingCheck: no threat, completing navigationID=13
2026-12-21 21:46:40.096 Df App[4842:4faf] [com.apple.WebKit:PerformanceLogging] WebContent[4867]: PerformanceMonitor::measurePostLoadCPUUsage: Process was using 4.1% CPU after the page load.
2026-12-21 21:47:36.078 Df App[4842:538d] [com.apple.Safari.SafeBrowsing:Database] Service did finish database update with protection type 1 and provider 1
2026-12-21 21:47:36.079 Df App[4842:538d] [com.apple.Safari.SafeBrowsing:Database] Service did finish database update with protection type 1 and provider 1
## where the time went
+0s start
+149s simulator booted by prep.sh
+149s signed
+163s booted, home screen up
+184s installed
+234s launched
+363s watched 30s
+372s logs read, done
### prep.sh (background, from job start)
[+2s] AXe ready: v2.3.0
[+7s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+135s] Pillow ready
[+156s] simulator booted
[+162s] frames.swift compiled
[+162s] all ready
