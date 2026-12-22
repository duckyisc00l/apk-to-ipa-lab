SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.openchess (App)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
[x86_64:Mach-O 64-bit executable x86_64] [arm64:Mach-O 64-bit executable arm64]
/tmp/simx/Payload/App.app/App (for architecture x86_64):	Mach-O 64-bit executable x86_64
/tmp/simx/Payload/App.app/App (for architecture arm64):	Mach-O 64-bit executable arm64
com.duckyisc00l.openchess: 4484
launched (try 1)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-applog.log:13: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:78: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:91: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:221: [com.apple.extensionkit:default] Failed to resolve host network app id to config: bundleID: com.apple.WebKit.Networking instance ID: Optional([_EXExtensionInstanceIdentifier: 5A09CCB7-5C4E-405C-B9DE-98AC4C72B526])
sim-applog.log:237: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:238: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:383: [com.apple.xpc:connection] [0x133044780] Re-initialization successful; calling out to event handler with XPC_ERROR_CONNECTION_INTERRUPTED   [x3 similar]
sim-applog.log:410: [com.apple.AppSSO:SOClient] configurationWithCompletion: success = YES, error = (null)
sim-applog.log:412: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access quirks from WebPrivacy.
sim-applog.log:413: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access user agent string quirks from WebPrivacy.
sim-applog.log:414: [com.apple.WebKit:ResourceLoadStatistics] Failed to request query parameters from WebPrivacy.
sim-applog.log:417: [com.apple.WebKit:ResourceLoadStatistics] Failed to request known fingerprinting scripts from WebPrivacy: Error Domain=WebPrivacyErrorDomain Code=1001 "List data not found" UserInfo={NSLocalizedDescription=List data not found}
sim-applog.log:433: [com.apple.WebKit:ResourceLoadStatistics] WebContent[4487] Unable to filter tracking query parameters (missing data)
sim-applog.log:457: [com.apple.WebKit:ResourceLoadStatistics] WebContent[4487] Unable to hide query parameters from script (missing data)
sim-applog.log:462: [com.apple.WebKit:ResourceLoadStatistics] Failed to request allowed query parameters from WebPrivacy.
sim-applog.log:505: [com.apple.WebKit:ResourceLoadStatistics] Failed to request restricted opener domains from WebPrivacy
sim-applog.log:603: [com.apple.runningboard:assertion] Error acquiring assertion: <Error Domain=RBSAssertionErrorDomain Code=2 "Specified target process 4492 does not exist" UserInfo={NSLocalizedFailureReason=Specified target process 4492 does not exist}>   [x2 similar]
sim-applog.log:608: [com.apple.WebKit:ProcessSuspension] 0x10e1543c0 - ProcessAssertion() Failed to grant capability Background   [x2 similar]
sim-applog.log:609: [com.apple.WebKit:ProcessSuspension] 0x10e1543c0 - ProcessAssertion::acquireSync Failed to acquire RBS assertion 'XPCConnectionTerminationWatchdog' for process with PID=4492, error: (null)   [x2 similar]
sim-applog.log:614: [com.apple.WebKit:Media] WebContent[4487] MediaSessionManageriOS::maybeActivateAudioSession(0) failed to activate AudioSession   [x12 similar]
sim-applog.log:615: [com.apple.WebKit:Media] WebContent[4487] MediaSessionManageriOS::sessionWillBeginPlayback(0) 13969281922061507620 returning false, failed to activate AudioSession   [x12 similar]
sim-applog.log:799: [com.apple.WebKit:RemoteLayerBuffers] WebContent[4487] [renderingBackend=11] RemoteRenderingBackendProxy::connection() - waitForAndDispatchImmediately returned error: AttemptingToWaitOnClosedConnection   [x2 similar]
sim-applog.log:1033: [com.apple.browserEngineKit:general] Failed to terminate process: Error Domain=com.apple.extensionKit.errorDomain Code=18 "(null)" UserInfo={NSUnderlyingError=0x1037ff930 {Error Domain=RBSRequestErrorDomain Code=3 "No such process found" UserInfo={NSLocalizedFailureReason=No such process found}}}
## last lines of the app's output
## app's system log (last lines, full in sim-applog.log)
2026-12-22 07:59:50.612 Df App[4484:48f1] [com.apple.WebKit:Network] WebContent[4487]: [pageID=0, frameID=8589934595, isMainFrame=1] DocumentLoader::startLoadingMainResource: Returning empty document
2026-12-22 07:59:50.612 Df App[4484:48f1] [com.apple.WebKit:ResourceLoading] WebContent[4487]: [pageID=0 frameID=8589934595 isMainFrame=1] FrameLoader::setPolicyDocumentLoader: Setting policy document loader to 0 (was 4627288064)
2026-12-22 07:59:50.612 Df App[4484:48f1] [com.apple.WebKit:ResourceLoading] WebContent[4487]: [pageID=0 frameID=8589934595 isMainFrame=1] FrameLoader::setState: main frame load completed
2026-12-22 07:59:50.613 Df App[4484:48f1] [com.apple.WebKit:ResourceLoading] WebContent[4487]: [pageID=9, frameID=4294967297, resourceID=274 SubResourceLoader::didFinishLoading
2026-12-22 07:59:50.613 Df App[4484:48f1] [com.apple.WebKit:ResourceLoading] WebContent[4487]: [pageID=0 frameID=8589934596 isMainFrame=1] FrameLoader::setPolicyDocumentLoader: Setting policy document loader to 4627300352 (was 0)
2026-12-22 07:59:50.613 Df App[4484:48f1] [com.apple.WebKit:Network] WebContent[4487]: [pageID=0, frameID=8589934596, isMainFrame=1] DocumentLoader::attachToFrame
2026-12-22 07:59:50.613 Df App[4484:48f1] [com.apple.WebKit:ResourceLoading] WebContent[4487]: [pageID=0 frameID=8589934596 isMainFrame=1] FrameLoader::setProvisionalDocumentLoader: Setting provisional document loader to 4627300352 (was 0)
2026-12-22 07:59:50.613 Df App[4484:48f1] [com.apple.WebKit:ResourceLoading] WebContent[4487]: [pageID=0 frameID=8589934596 isMainFrame=1] FrameLoader::setDocumentLoader: Setting document loader to 4627300352 (was 0)
2026-12-22 07:59:50.613 Df App[4484:48f1] [com.apple.WebKit:ResourceLoading] WebContent[4487]: [pageID=0 frameID=8589934596 isMainFrame=1] FrameLoader::transitionToCommitted: Clearing provisional document loader (m_provisionalDocumentLoader=4627300352)
2026-12-22 07:59:50.613 Df App[4484:48f1] [com.apple.WebKit:ResourceLoading] WebContent[4487]: [pageID=0 frameID=8589934596 isMainFrame=1] FrameLoader::setProvisionalDocumentLoader: Setting provisional document loader to 0 (was 4627300352)
2026-12-22 07:59:50.613 Df App[4484:48f1] [com.apple.WebKit:Network] WebContent[4487]: [pageID=0, frameID=8589934596, isMainFrame=1] DocumentLoader::startLoadingMainResource: Returning empty document
2026-12-22 07:59:50.613 Df App[4484:48f1] [com.apple.WebKit:ResourceLoading] WebContent[4487]: [pageID=0 frameID=8589934596 isMainFrame=1] FrameLoader::setPolicyDocumentLoader: Setting policy document loader to 0 (was 4627300352)
2026-12-22 07:59:50.613 Df App[4484:48f1] [com.apple.WebKit:ResourceLoading] WebContent[4487]: [pageID=0 frameID=8589934596 isMainFrame=1] FrameLoader::setState: main frame load completed
2026-12-22 07:59:50.613 Df App[4484:48f1] [com.apple.WebKit:ResourceLoading] WebContent[4487]: [pageID=9, frameID=4294967297, resourceID=278 SubResourceLoader::didFinishLoading
2026-12-22 07:59:50.613 Df App[4484:48f1] [com.apple.WebKit:ResourceLoading] WebContent[4487]: [pageID=0 frameID=8589934597 isMainFrame=1] FrameLoader::setPolicyDocumentLoader: Setting policy document loader to 4627304448 (was 0)
2026-12-22 07:59:50.613 Df App[4484:48f1] [com.apple.WebKit:Network] WebContent[4487]: [pageID=0, frameID=8589934597, isMainFrame=1] DocumentLoader::attachToFrame
2026-12-22 07:59:50.613 Df App[4484:48f1] [com.apple.WebKit:ResourceLoading] WebContent[4487]: [pageID=0 frameID=8589934597 isMainFrame=1] FrameLoader::setProvisionalDocumentLoader: Setting provisional document loader to 4627304448 (was 0)
2026-12-22 07:59:50.613 Df App[4484:48f1] [com.apple.WebKit:ResourceLoading] WebContent[4487]: [pageID=0 frameID=8589934597 isMainFrame=1] FrameLoader::setDocumentLoader: Setting document loader to 4627304448 (was 0)
2026-12-22 07:59:50.614 Df App[4484:48f1] [com.apple.WebKit:ResourceLoading] WebContent[4487]: [pageID=0 frameID=8589934597 isMainFrame=1] FrameLoader::transitionToCommitted: Clearing provisional document loader (m_provisionalDocumentLoader=4627304448)
2026-12-22 07:59:50.614 Df App[4484:48f1] [com.apple.WebKit:ResourceLoading] WebContent[4487]: [pageID=0 frameID=8589934597 isMainFrame=1] FrameLoader::setProvisionalDocumentLoader: Setting provisional document loader to 0 (was 4627304448)
2026-12-22 07:59:50.614 Df App[4484:48f1] [com.apple.WebKit:Network] WebContent[4487]: [pageID=0, frameID=8589934597, isMainFrame=1] DocumentLoader::startLoadingMainResource: Returning empty document
2026-12-22 07:59:50.614 Df App[4484:48f1] [com.apple.WebKit:ResourceLoading] WebContent[4487]: [pageID=0 frameID=8589934597 isMainFrame=1] FrameLoader::setPolicyDocumentLoader: Setting policy document loader to 0 (was 4627304448)
2026-12-22 07:59:50.614 Df App[4484:48f1] [com.apple.WebKit:ResourceLoading] WebContent[4487]: [pageID=0 frameID=8589934597 isMainFrame=1] FrameLoader::setState: main frame load completed
2026-12-22 07:59:54.208 E  App[4484:4873] [com.apple.browserEngineKit:general] Failed to terminate process: Error Domain=com.apple.extensionKit.errorDomain Code=18 "(null)" UserInfo={NSUnderlyingError=0x1037ff930 {Error Domain=RBSRequestErrorDomain Code=3 "No such process found" UserInfo={NSLocalizedFailureReason=No such process found}}}
2026-12-22 07:59:54.208 Df App[4484:4873] [com.apple.WebKit:ProcessSuspension] 0x10e1543c0 - ~ProcessAssertion: Releasing process assertion 'XPCConnectionTerminationWatchdog' for process with PID=4492
## where the time went
+0s start
+128s simulator booted by prep.sh
+130s signed
+143s booted, home screen up
+156s installed
+188s launched
+230s watched 30s
+234s logs read, done
### prep.sh (background, from job start)
[+5s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+5s] AXe ready: v2.3.0
[+49s] Pillow ready
[+134s] simulator booted
[+146s] frames.swift compiled
[+146s] all ready
