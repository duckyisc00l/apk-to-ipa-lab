SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.openchess (App)
simulator: iPhone SE 9D39DA08-3FFF-4766-BBDA-E978A907991C
[x86_64:Mach-O 64-bit executable x86_64] [arm64:Mach-O 64-bit executable arm64]
/tmp/simx/Payload/App.app/App (for architecture x86_64):	Mach-O 64-bit executable x86_64
/tmp/simx/Payload/App.app/App (for architecture arm64):	Mach-O 64-bit executable arm64
com.duckyisc00l.openchess: 9831
launched (try 1)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-applog.log:3: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:77: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:91: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:170: [com.apple.extensionkit:default] Failed to resolve host network app id to config: bundleID: com.apple.WebKit.Networking instance ID: Optional([_EXExtensionInstanceIdentifier: E15C891E-705D-4BEB-A83F-3C42FC7798CD])
sim-applog.log:248: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:249: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:374: [com.apple.xpc:connection] [0x101418280] Re-initialization successful; calling out to event handler with XPC_ERROR_CONNECTION_INTERRUPTED
sim-applog.log:400: [com.apple.AppSSO:SOClient] configurationWithCompletion: success = YES, error = (null)
sim-applog.log:402: [com.apple.WebKit:ResourceLoadStatistics] Failed to request known fingerprinting scripts from WebPrivacy: Error Domain=WebPrivacyErrorDomain Code=1001 "List data not found" UserInfo={NSLocalizedDescription=List data not found}
sim-applog.log:403: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access quirks from WebPrivacy.
sim-applog.log:404: [com.apple.WebKit:ResourceLoadStatistics] Failed to request query parameters from WebPrivacy.
sim-applog.log:407: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access user agent string quirks from WebPrivacy.
sim-applog.log:423: [com.apple.WebKit:ResourceLoadStatistics] WebContent[10026] Unable to filter tracking query parameters (missing data)
sim-applog.log:446: [com.apple.WebKit:ResourceLoadStatistics] WebContent[10026] Unable to hide query parameters from script (missing data)
sim-applog.log:451: [com.apple.WebKit:ResourceLoadStatistics] Failed to request allowed query parameters from WebPrivacy.
sim-applog.log:495: [com.apple.WebKit:ResourceLoadStatistics] Failed to request restricted opener domains from WebPrivacy
## last lines of the app's output
## app's system log (last lines, full in sim-applog.log)
2026-12-14 20:28:25.690 Df App[9831:867a] [com.apple.WebKit:Network] WebContent[10026]: [pageID=0, frameID=8589934599, isMainFrame=1] DocumentLoader::attachToFrame
2026-12-14 20:28:25.690 Df App[9831:867a] [com.apple.WebKit:ResourceLoading] WebContent[10026]: [pageID=0 frameID=8589934599 isMainFrame=1] FrameLoader::setProvisionalDocumentLoader: Setting provisional document loader to 4525268992 (was 0)
2026-12-14 20:28:25.690 Df App[9831:867a] [com.apple.WebKit:ResourceLoading] WebContent[10026]: [pageID=0 frameID=8589934599 isMainFrame=1] FrameLoader::setDocumentLoader: Setting document loader to 4525268992 (was 0)
2026-12-14 20:28:25.690 Df App[9831:867a] [com.apple.WebKit:ResourceLoading] WebContent[10026]: [pageID=0 frameID=8589934599 isMainFrame=1] FrameLoader::transitionToCommitted: Clearing provisional document loader (m_provisionalDocumentLoader=4525268992)
2026-12-14 20:28:25.690 Df App[9831:867a] [com.apple.WebKit:ResourceLoading] WebContent[10026]: [pageID=0 frameID=8589934599 isMainFrame=1] FrameLoader::setProvisionalDocumentLoader: Setting provisional document loader to 0 (was 4525268992)
2026-12-14 20:28:25.690 Df App[9831:867a] [com.apple.WebKit:Network] WebContent[10026]: [pageID=0, frameID=8589934599, isMainFrame=1] DocumentLoader::startLoadingMainResource: Returning empty document
2026-12-14 20:28:25.690 Df App[9831:867a] [com.apple.WebKit:ResourceLoading] WebContent[10026]: [pageID=0 frameID=8589934599 isMainFrame=1] FrameLoader::setPolicyDocumentLoader: Setting policy document loader to 0 (was 4525268992)
2026-12-14 20:28:25.690 Df App[9831:867a] [com.apple.WebKit:ResourceLoading] WebContent[10026]: [pageID=0 frameID=8589934599 isMainFrame=1] FrameLoader::setState: main frame load completed
2026-12-14 20:28:25.690 Df App[9831:867a] [com.apple.WebKit:ResourceLoading] WebContent[10026]: [pageID=9, frameID=4294967297, resourceID=194 SubResourceLoader::didFinishLoading
2026-12-14 20:28:25.690 Df App[9831:867a] [com.apple.WebKit:ResourceLoading] WebContent[10026]: [pageID=0 frameID=8589934600 isMainFrame=1] FrameLoader::setPolicyDocumentLoader: Setting policy document loader to 4525277184 (was 0)
2026-12-14 20:28:25.690 Df App[9831:867a] [com.apple.WebKit:Network] WebContent[10026]: [pageID=0, frameID=8589934600, isMainFrame=1] DocumentLoader::attachToFrame
2026-12-14 20:28:25.690 Df App[9831:867a] [com.apple.WebKit:ResourceLoading] WebContent[10026]: [pageID=0 frameID=8589934600 isMainFrame=1] FrameLoader::setProvisionalDocumentLoader: Setting provisional document loader to 4525277184 (was 0)
2026-12-14 20:28:25.690 Df App[9831:867a] [com.apple.WebKit:ResourceLoading] WebContent[10026]: [pageID=0 frameID=8589934600 isMainFrame=1] FrameLoader::setDocumentLoader: Setting document loader to 4525277184 (was 0)
2026-12-14 20:28:25.690 Df App[9831:867a] [com.apple.WebKit:ResourceLoading] WebContent[10026]: [pageID=0 frameID=8589934600 isMainFrame=1] FrameLoader::transitionToCommitted: Clearing provisional document loader (m_provisionalDocumentLoader=4525277184)
2026-12-14 20:28:25.690 Df App[9831:867a] [com.apple.WebKit:ResourceLoading] WebContent[10026]: [pageID=0 frameID=8589934600 isMainFrame=1] FrameLoader::setProvisionalDocumentLoader: Setting provisional document loader to 0 (was 4525277184)
2026-12-14 20:28:25.690 Df App[9831:867a] [com.apple.WebKit:Network] WebContent[10026]: [pageID=0, frameID=8589934600, isMainFrame=1] DocumentLoader::startLoadingMainResource: Returning empty document
2026-12-14 20:28:25.691 Df App[9831:867a] [com.apple.WebKit:ResourceLoading] WebContent[10026]: [pageID=0 frameID=8589934600 isMainFrame=1] FrameLoader::setPolicyDocumentLoader: Setting policy document loader to 0 (was 4525277184)
2026-12-14 20:28:25.691 Df App[9831:867a] [com.apple.WebKit:ResourceLoading] WebContent[10026]: [pageID=0 frameID=8589934600 isMainFrame=1] FrameLoader::setState: main frame load completed
2026-12-14 20:28:27.117 Df App[9831:860f] [com.apple.WebKit:ProcessSuspension] 0x10f104100 NavigationState is releasing background process assertion because a page load completed
2026-12-14 20:28:27.117 Df App[9831:860f] [com.apple.WebKit:ProcessSuspension] 0x10f0802a0 - [PID=10026, throttler=0x10f0ac150] ProcessThrottler::Activity::invalidate: Ending background activity / 'Page Load'
2026-12-14 20:28:29.134 Df App[9831:867a] (WebKit) WebContent[10026] cannot migrate AudioUnit assets for current process
2026-12-14 20:28:30.023 Df App[9831:867a] [com.apple.WebKit:Media] WebContent[10026] MediaSessionManageriOS::dumpSessionStates(0)  Sessions:
(75C5BBCBBB17E25B): WebAudio, Playing
2026-12-14 20:28:34.114 Df App[9831:867a] [com.apple.WebKit:PerformanceLogging] WebContent[10026]: PerformanceMonitor::measurePostLoadMemoryUsage: Process was using 60317504 bytes of memory after the page load.
2026-12-14 20:28:39.115 Df App[9831:867a] [com.apple.WebKit:PerformanceLogging] WebContent[10026]: PerformanceMonitor::measurePostLoadCPUUsage: Process was using 0.5% CPU after the page load.
## where the time went
+0s start
+406s simulator booted by prep.sh
+410s signed
+420s booted, home screen up
+438s installed
+451s launched
+488s watched 30s
+492s logs read, done
### prep.sh (background, from job start)
[+2s] AXe ready: v2.3.0
[+12s] Pillow ready
[+28s] frames.swift compiled
[+132s] simulator 9D39DA08-3FFF-4766-BBDA-E978A907991C: booting
[+408s] simulator booted
[+408s] all ready
