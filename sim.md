SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.tictactoe (App)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
[x86_64:Mach-O 64-bit executable x86_64] [arm64:Mach-O 64-bit executable arm64]
/tmp/simx/Payload/App.app/App (for architecture x86_64):	Mach-O 64-bit executable x86_64
/tmp/simx/Payload/App.app/App (for architecture arm64):	Mach-O 64-bit executable arm64
com.duckyisc00l.tictactoe: 5506
launched (try 1)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-applog.log:3: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:78: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:92: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:177: [com.apple.extensionkit:default] Failed to resolve host network app id to config: bundleID: com.apple.WebKit.Networking instance ID: Optional([_EXExtensionInstanceIdentifier: BCBCA5F5-9460-461E-9189-F36F1E909653])
sim-applog.log:233: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:234: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:378: [com.apple.xpc:connection] [0x131034000] Re-initialization successful; calling out to event handler with XPC_ERROR_CONNECTION_INTERRUPTED
sim-applog.log:379: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access quirks from WebPrivacy.
sim-applog.log:380: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access user agent string quirks from WebPrivacy.
sim-applog.log:381: [com.apple.WebKit:ResourceLoadStatistics] Failed to request known fingerprinting scripts from WebPrivacy: Error Domain=WebPrivacyErrorDomain Code=1001 "List data not found" UserInfo={NSLocalizedDescription=List data not found}
sim-applog.log:390: [com.apple.WebKit:ResourceLoadStatistics] Failed to request query parameters from WebPrivacy.
sim-applog.log:409: [com.apple.AppSSO:SOClient] configurationWithCompletion: success = YES, error = (null)
sim-applog.log:428: [com.apple.WebKit:ResourceLoadStatistics] WebContent[5510] Unable to filter tracking query parameters (missing data)
sim-applog.log:452: [com.apple.WebKit:ResourceLoadStatistics] WebContent[5510] Unable to hide query parameters from script (missing data)   [x2 similar]
sim-applog.log:457: [com.apple.WebKit:ResourceLoadStatistics] Failed to request allowed query parameters from WebPrivacy.
sim-applog.log:519: [com.apple.WebKit:ResourceLoadStatistics] Failed to request restricted opener domains from WebPrivacy
## last lines of the app's output
## app's system log (last lines, full in sim-applog.log)
2026-12-29 18:58:05.180 Df App[5506:584a] [com.apple.WebKit:Network] WebContent[5510] 0x1110680e0 - [resourceLoader=0x135520000, frameLoader=0x1111bc100, frame=0x111057400, webPageID=8, frameID=4294967297, resourceID=76] WebLoaderStrategy::tryLoadingUsingURLSchemeHandler: URL will be handled by a UIProcess URL scheme handler
2026-12-29 18:58:05.180 Df App[5506:584a] [com.apple.WebKit:Network] WebContent[5510] [schemeHandler=1, webPageID=8, frameID=4294967297, taskID=76] WebURLSchemeTaskProxy::startLoading
2026-12-29 18:58:05.201 Df App[5506:584a] [com.apple.WebKit:Network] WebContent[5510]: [pageID=8, frameID=4294967297, resourceID=77] ResourceLoader::willSendRequestInternal: calling completion handler
2026-12-29 18:58:05.201 Df App[5506:584a] [com.apple.WebKit:ResourceLoading] WebContent[5510]: [pageID=8, frameID=4294967297, resourceID=77 SubResourceLoader::willSendRequestInternal: resource load finished; calling completion handler
2026-12-29 18:58:05.201 Df App[5506:584a] [com.apple.WebKit:Network] WebContent[5510] 0x1110680e0 - [resourceLoader=0x135537800, frameLoader=0x1111bc100, frame=0x111057400, webPageID=8, frameID=4294967297, resourceID=77] WebLoaderStrategy::tryLoadingUsingURLSchemeHandler: URL will be handled by a UIProcess URL scheme handler
2026-12-29 18:58:05.201 Df App[5506:584a] [com.apple.WebKit:Network] WebContent[5510] [schemeHandler=1, webPageID=8, frameID=4294967297, taskID=77] WebURLSchemeTaskProxy::startLoading
2026-12-29 18:58:05.263 Df App[5506:584a] [com.apple.WebKit:Network] WebContent[5510] [schemeHandler=1, webPageID=8, frameID=4294967297, taskID=72] WebURLSchemeTaskProxy::didComplete
2026-12-29 18:58:05.263 Df App[5506:584a] [com.apple.WebKit:ResourceLoading] WebContent[5510]: [pageID=8, frameID=4294967297, resourceID=72 SubResourceLoader::didFinishLoading
2026-12-29 18:58:05.263 Df App[5506:584a] [com.apple.WebKit:Network] WebContent[5510] [schemeHandler=1, webPageID=8, frameID=4294967297, taskID=73] WebURLSchemeTaskProxy::didComplete
2026-12-29 18:58:05.263 Df App[5506:584a] [com.apple.WebKit:ResourceLoading] WebContent[5510]: [pageID=8, frameID=4294967297, resourceID=73 SubResourceLoader::didFinishLoading
2026-12-29 18:58:05.271 Df App[5506:584a] [com.apple.WebKit:Network] WebContent[5510] [schemeHandler=1, webPageID=8, frameID=4294967297, taskID=74] WebURLSchemeTaskProxy::didComplete
2026-12-29 18:58:05.271 Df App[5506:584a] [com.apple.WebKit:ResourceLoading] WebContent[5510]: [pageID=8, frameID=4294967297, resourceID=74 SubResourceLoader::didFinishLoading
2026-12-29 18:58:05.271 Df App[5506:584a] [com.apple.WebKit:Network] WebContent[5510] [schemeHandler=1, webPageID=8, frameID=4294967297, taskID=75] WebURLSchemeTaskProxy::didComplete
2026-12-29 18:58:05.271 Df App[5506:584a] [com.apple.WebKit:ResourceLoading] WebContent[5510]: [pageID=8, frameID=4294967297, resourceID=75 SubResourceLoader::didFinishLoading
2026-12-29 18:58:05.271 Df App[5506:584a] [com.apple.WebKit:Network] WebContent[5510] [schemeHandler=1, webPageID=8, frameID=4294967297, taskID=76] WebURLSchemeTaskProxy::didComplete
2026-12-29 18:58:05.271 Df App[5506:584a] [com.apple.WebKit:ResourceLoading] WebContent[5510]: [pageID=8, frameID=4294967297, resourceID=76 SubResourceLoader::didFinishLoading
2026-12-29 18:58:05.280 Df App[5506:584a] [com.apple.WebKit:Network] WebContent[5510] [schemeHandler=1, webPageID=8, frameID=4294967297, taskID=77] WebURLSchemeTaskProxy::didComplete
2026-12-29 18:58:05.280 Df App[5506:584a] [com.apple.WebKit:ResourceLoading] WebContent[5510]: [pageID=8, frameID=4294967297, resourceID=77 SubResourceLoader::didFinishLoading
2026-12-29 18:58:07.576 Df App[5506:5802] [com.apple.WebKit:ProcessSuspension] 0x10c1300e0 NavigationState is releasing background process assertion because a page load completed
2026-12-29 18:58:07.576 Df App[5506:5802] [com.apple.WebKit:Process] Dropping network activity on WebProcess with PID 5510
2026-12-29 18:58:07.576 Df App[5506:5802] [com.apple.WebKit:ProcessSuspension] 0x10c0f0270 - [PID=5510, throttler=0x10c0dc150] ProcessThrottler::Activity::invalidate: Ending background activity / 'Page Load'
2026-12-29 18:58:14.575 Df App[5506:584a] [com.apple.WebKit:PerformanceLogging] WebContent[5510]: PerformanceMonitor::measurePostLoadMemoryUsage: Process was using 48667200 bytes of memory after the page load.
2026-12-29 18:58:19.577 Df App[5506:584a] [com.apple.WebKit:PerformanceLogging] WebContent[5510]: PerformanceMonitor::measurePostLoadCPUUsage: Process was using 0.1% CPU after the page load.
2026-12-29 18:58:31.123 Df App[5506:580b] [com.apple.Safari.SafeBrowsing:Database] Service did finish database update with protection type 1 and provider 1
2026-12-29 18:58:31.124 Df App[5506:580b] [com.apple.Safari.SafeBrowsing:Database] Service did finish database update with protection type 1 and provider 1
## where the time went
+0s start
+289s simulator booted by prep.sh
+291s signed
+302s booted, home screen up
+319s installed
+330s launched
+388s watched 30s
+396s logs read, done
### prep.sh (background, from job start)
[+3s] AXe ready: v2.4.1
[+8s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+148s] Pillow ready
[+176s] frames.swift compiled
[+185s] fps.swift compiled
[+298s] simulator booted
[+298s] all ready
