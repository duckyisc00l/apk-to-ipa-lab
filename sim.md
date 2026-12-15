SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.phoneapptest (App)
simulator: iPhone 17 7A654C94-4A1D-4F23-8C91-662448C37039
[x86_64:Mach-O 64-bit executable x86_64] [arm64:Mach-O 64-bit executable arm64]
/tmp/simx/Payload/App.app/App (for architecture x86_64):	Mach-O 64-bit executable x86_64
/tmp/simx/Payload/App.app/App (for architecture arm64):	Mach-O 64-bit executable arm64
com.duckyisc00l.phoneapptest: 5632
launched (try 1)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-applog.log:3: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:78: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:85: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:164: [com.apple.extensionkit:default] Failed to resolve host network app id to config: bundleID: com.apple.WebKit.Networking instance ID: Optional([_EXExtensionInstanceIdentifier: 30588E61-10AE-4995-A4C1-57A102E643C6])
sim-applog.log:248: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:249: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:381: [com.apple.xpc:connection] [0x13342c000] Re-initialization successful; calling out to event handler with XPC_ERROR_CONNECTION_INTERRUPTED
sim-applog.log:382: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access quirks from WebPrivacy.
sim-applog.log:383: [com.apple.WebKit:ResourceLoadStatistics] Failed to request known fingerprinting scripts from WebPrivacy: Error Domain=WebPrivacyErrorDomain Code=1001 "List data not found" UserInfo={NSLocalizedDescription=List data not found}
sim-applog.log:384: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access user agent string quirks from WebPrivacy.
sim-applog.log:393: [com.apple.WebKit:ResourceLoadStatistics] Failed to request query parameters from WebPrivacy.
sim-applog.log:412: [com.apple.AppSSO:SOClient] configurationWithCompletion: success = YES, error = (null)
sim-applog.log:429: [com.apple.WebKit:ResourceLoadStatistics] WebContent[5649] Unable to filter tracking query parameters (missing data)
sim-applog.log:456: [com.apple.WebKit:ResourceLoadStatistics] WebContent[5649] Unable to hide query parameters from script (missing data)   [x2 similar]
sim-applog.log:461: [com.apple.WebKit:ResourceLoadStatistics] Failed to request allowed query parameters from WebPrivacy.
sim-applog.log:515: [com.apple.WebKit:ResourceLoadStatistics] Failed to request restricted opener domains from WebPrivacy
## last lines of the app's output
## app's system log (last lines, full in sim-applog.log)
2026-12-15 04:59:13.819 Df App[5632:57ff] [com.apple.WebKit:Network] WebContent[5649]: [pageID=8, frameID=4294967297, resourceID=70] ResourceLoader::willSendRequestInternal: calling completion handler
2026-12-15 04:59:13.819 Df App[5632:57ff] [com.apple.WebKit:ResourceLoading] WebContent[5649]: [pageID=8, frameID=4294967297, resourceID=70 SubResourceLoader::willSendRequestInternal: resource load finished; calling completion handler
2026-12-15 04:59:13.819 Df App[5632:57ff] [com.apple.WebKit:Network] WebContent[5649] 0x1100680e0 - [resourceLoader=0x111ec8000, frameLoader=0x1101a8100, frame=0x110057400, webPageID=8, frameID=4294967297, resourceID=70] WebLoaderStrategy::tryLoadingUsingURLSchemeHandler: URL will be handled by a UIProcess URL scheme handler
2026-12-15 04:59:13.819 Df App[5632:57ff] [com.apple.WebKit:Network] WebContent[5649] [schemeHandler=1, webPageID=8, frameID=4294967297, taskID=70] WebURLSchemeTaskProxy::startLoading
2026-12-15 04:59:13.860 Df App[5632:57ff] [com.apple.WebKit:Network] WebContent[5649] [schemeHandler=1, webPageID=8, frameID=4294967297, taskID=65] WebURLSchemeTaskProxy::didComplete
2026-12-15 04:59:13.860 Df App[5632:57ff] [com.apple.WebKit:ResourceLoading] WebContent[5649]: [pageID=8, frameID=4294967297, resourceID=65 SubResourceLoader::didFinishLoading
2026-12-15 04:59:13.862 Df App[5632:57ff] [com.apple.WebKit:Network] WebContent[5649] [schemeHandler=1, webPageID=8, frameID=4294967297, taskID=66] WebURLSchemeTaskProxy::didComplete
2026-12-15 04:59:13.862 Df App[5632:57ff] [com.apple.WebKit:ResourceLoading] WebContent[5649]: [pageID=8, frameID=4294967297, resourceID=66 SubResourceLoader::didFinishLoading
2026-12-15 04:59:13.863 Df App[5632:57ff] [com.apple.WebKit:Network] WebContent[5649] [schemeHandler=1, webPageID=8, frameID=4294967297, taskID=67] WebURLSchemeTaskProxy::didComplete
2026-12-15 04:59:13.863 Df App[5632:57ff] [com.apple.WebKit:ResourceLoading] WebContent[5649]: [pageID=8, frameID=4294967297, resourceID=67 SubResourceLoader::didFinishLoading
2026-12-15 04:59:13.863 Df App[5632:57ff] [com.apple.WebKit:Network] WebContent[5649] [schemeHandler=1, webPageID=8, frameID=4294967297, taskID=68] WebURLSchemeTaskProxy::didComplete
2026-12-15 04:59:13.863 Df App[5632:57ff] [com.apple.WebKit:ResourceLoading] WebContent[5649]: [pageID=8, frameID=4294967297, resourceID=68 SubResourceLoader::didFinishLoading
2026-12-15 04:59:13.863 Df App[5632:57ff] [com.apple.WebKit:Network] WebContent[5649] [schemeHandler=1, webPageID=8, frameID=4294967297, taskID=69] WebURLSchemeTaskProxy::didComplete
2026-12-15 04:59:13.863 Df App[5632:57ff] [com.apple.WebKit:ResourceLoading] WebContent[5649]: [pageID=8, frameID=4294967297, resourceID=69 SubResourceLoader::didFinishLoading
2026-12-15 04:59:13.863 Df App[5632:57ff] [com.apple.WebKit:Network] WebContent[5649] [schemeHandler=1, webPageID=8, frameID=4294967297, taskID=70] WebURLSchemeTaskProxy::didComplete
2026-12-15 04:59:13.863 Df App[5632:57ff] [com.apple.WebKit:ResourceLoading] WebContent[5649]: [pageID=8, frameID=4294967297, resourceID=70 SubResourceLoader::didFinishLoading
2026-12-15 04:59:13.884 Df App[5632:5791] [com.apple.WebKit:Loading] 0x103a9ce18 - [pageProxyID=7, webPageID=8, PID=5649] WebPageProxy::didGeneratePageLoadTiming: url=<private> firstVisualLayout=8.215 firstMeaningfulPaint=8.224 domContentLoaded=8.020 loadEvent=7.624 subresourcesFinished=7.624
2026-12-15 04:59:16.183 Df App[5632:5791] [com.apple.WebKit:ProcessSuspension] 0x10f1280e0 NavigationState is releasing background process assertion because a page load completed
2026-12-15 04:59:16.183 Df App[5632:5791] [com.apple.WebKit:Process] Dropping network activity on WebProcess with PID 5649
2026-12-15 04:59:16.184 Df App[5632:5791] [com.apple.WebKit:ProcessSuspension] 0x10f0e0240 - [PID=5649, throttler=0x10f0c4150] ProcessThrottler::Activity::invalidate: Ending background activity / 'Page Load'
2026-12-15 04:59:23.185 Df App[5632:57ff] [com.apple.WebKit:PerformanceLogging] WebContent[5649]: PerformanceMonitor::measurePostLoadMemoryUsage: Process was using 48765440 bytes of memory after the page load.
2026-12-15 04:59:28.186 Df App[5632:57ff] [com.apple.WebKit:PerformanceLogging] WebContent[5649]: PerformanceMonitor::measurePostLoadCPUUsage: Process was using 0.1% CPU after the page load.
2026-12-15 04:59:55.621 Df App[5632:5791] [com.apple.KeyboardArbiter:Client] RX sceneBecameFocused:(null)
2026-12-15 05:00:49.012 Df App[5632:57c3] [com.apple.Safari.SafeBrowsing:Database] Service did finish database update with protection type 1 and provider 1
2026-12-15 05:00:49.013 Df App[5632:57c3] [com.apple.Safari.SafeBrowsing:Database] Service did finish database update with protection type 1 and provider 1
## where the time went
+0s start
+311s simulator booted by prep.sh
+313s signed
+326s booted, home screen up
+343s installed
+353s launched
+462s watched 30s
+482s logs read, done
### prep.sh (background, from job start)
[+2s] AXe ready: v2.3.0
[+11s] Pillow ready
[+33s] frames.swift compiled
[+125s] simulator 7A654C94-4A1D-4F23-8C91-662448C37039: booting
[+318s] simulator booted
[+318s] all ready
