SUMMARY: PASS. launched, still running, crash reports 0, steps 5 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.capybaralong (CapybaraLong)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.capybaralong: 5202
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
landscape: 667x375 points on the sideways game (turned to upright points for taps)
area app: 667x375 points at 0,0
shot 0-start
tap 69% 80% (input stopped part way: may have gone through)
shot 1-after-play
tap 50% 50% (took over 60 s: may have gone through)
tap 50% 50% (try 5)
tap 50% 50% (try 2)
tap 50% 50% (input stopped part way: may have gone through)
shot 2-game-over
shot 2b-two-minutes
shot 3-four-minutes
shot 4-six-minutes
after the steps: still running
fps: no motion seen (1227 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
memory over 14 min: 338 MB at the start, 315 MB after start-up, 312 MB at the end, peak 419 MB; growth -3.0 MB per 10 min after start-up (steady)
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:82: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:96: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:164: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:165: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:256: tlsprobe: feeds.simplecast.com FAILED javax.net.ssl.SSLHandshakeException: javax.net.ssl.SSLProtocolException: SSL handshake aborted: ssl=0x111c09c60: Failure in SSL library, usually a protocol error
sim-applog.log:257: error:14077102:SSL routines:SSL23_GET_SERVER_HELLO:unsupported protocol (/Users/runner/work/robovm/robovm/compiler/vm/rt/android/external/openssl/ssl/s23_clnt.c:714 0x106251e43:0x00000000) / javax.net.ssl.SSLProtocolException: SSL handshake aborted: ssl=0x111c09c60: Failure in SSL library, usually a protocol error
sim-applog.log:258: error:14077102:SSL routines:SSL23_GET_SERVER_HELLO:unsupported protocol (/Users/runner/work/robovm/robovm/compiler/vm/rt/android/external/openssl/ssl/s23_clnt.c:714 0x106251e43:0x00000000)
sim-applog.log:259: tlsprobe: feeds.simplecast.com FAILED javax.net.ssl.SSLHandshakeException: javax.net.ssl.SSLProtocolException: SSL handshake aborted: ssl=0x111c09c60: Failure in SSL library, usually a protocol errorerror:14077102:SSL routines:SSL23_GET_SERVER_HELLO:unsupported protocol (/Users/runner/work/robovm/robovm/compiler/vm/rt/android/external/openssl/ssl/s23_clnt.c:714 0x106251e43:0x00000000) / javax.net.
sim-applog.log:320: [com.apple.avfaudio:avae]      AVAudioIONodeImpl.mm:235   Engine@0x600003701a40: associating with audio session (0x0), error -10879
sim-applog.log:349: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1459  Could not load preset file, invalid model/product name!
sim-applog.log:403: [com.apple.locationd.Legacy:Generic_deprecated] could not read user kCFPreferencesCurrentUser uid/gid
sim-applog.log:419: [com.apple.locationd.Core:Core] {"msg":"file does not exist... clearing", "file":/Library/Developer/CoreSimulator/Volumes/iOS_23C54/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.2.simruntime/Contents/Resources/RuntimeRoot/private/var/Managed Preferences/kCFPreferencesCurrentUser/com.apple.CoreMotion.plist, "error":Error Domain=NSCocoaErrorDomain Code=260 "The file “com.apple.CoreMotion.
sim-applog.log:421: (libCoreFSCache.dylib) fopen failed for data file: errno = 2 (No such file or directory)   [x2 similar]
sim-applog.log:422: (libCoreFSCache.dylib) Errors found! Invalidating cache...   [x2 similar]
sim-applog.log:549: droid-missing: android.net.ConnectivityManager.getBackgroundDataSetting()   [x2 similar]
sim-applog.log:618: droid-missing: android.webkit.WebSettings.setLightTouchEnabled()   [x2 similar]
sim-applog.log:704: [com.apple.extensionkit:default] Failed to resolve host network app id to config: bundleID: com.apple.WebKit.Networking instance ID: Optional([_EXExtensionInstanceIdentifier: E1C0E4C8-54BC-4D02-91FD-2DD1C3C556B0])
sim-applog.log:753: [com.apple.xpc:connection] [0x119953750] Re-initialization successful; calling out to event handler with XPC_ERROR_CONNECTION_INTERRUPTED   [x2 similar]
sim-applog.log:773: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access quirks from WebPrivacy.
sim-applog.log:774: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access user agent string quirks from WebPrivacy.
sim-applog.log:775: [com.apple.WebKit:ResourceLoadStatistics] Failed to request known fingerprinting scripts from WebPrivacy: Error Domain=WebPrivacyErrorDomain Code=1001 "List data not found" UserInfo={NSLocalizedDescription=List data not found}
sim-applog.log:776: [com.apple.WebKit:ResourceLoadStatistics] Failed to request query parameters from WebPrivacy.
... and 24 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 4 s, process start to main() 2.6 s (loading the program; ps gives whole seconds)
perf: probe on
## last lines of the app's output
2026-12-30 16:54:43.561 CapybaraLong[5202:20391] perf: probe on
Loading class 'java.util.logging.ConsoleHandler' failed
java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
2026-12-30 16:54:43.655 CapybaraLong[5202:20469] netcheck: CertPathValidator PKIX ok (java.security.cert.CertPathValidator@144fd5a0)
2026-12-30 16:54:43.662 CapybaraLong[5202:20469] netcheck: CertificateFactory X509 ok (java.security.cert.CertificateFactory@144fd180)
2026-12-30 16:54:43.810 CapybaraLong[5202:20469] netcheck: KeyStore AndroidCAStore ok (161 entries)
2026-12-30 16:54:43.810 CapybaraLong[5202:20469] netcheck: KeyStore BKS ok (0 entries)
2026-12-30 16:54:43.872 CapybaraLong[5202:20391] You've implemented -[<UIApplicationDelegate> application:didReceiveRemoteNotification:fetchCompletionHandler:], but you still need to add "remote-notification" to the list of your supported UIBackgroundModes in your Info.plist.
I/IL2CPP: JNI_OnLoad
lx: JNI_OnLoad libil2cpp.so -> 0x10006
lx: JNI_OnLoad libmain.so -> 0x10006
lx: JNI_OnLoad libunity.so -> 0x10006
lx: 4 translated libraries started
lx: lib_burst_generated.so code at 0x106548000, data at 0x10c560000
lx: libil2cpp.so code at 0x106564000, data at 0x10c564000
lx: libmain.so code at 0x10a0cc000, data at 0x10cc4c000
lx: libunity.so code at 0x10a0d0000, data at 0x10cc50000
2026-12-30 16:54:43.976 CapybaraLong[5202:20469] netcheck: trust manager com.android.org.conscrypt.TrustManagerImpl issuers=161
2026-12-30 16:54:44.084 CapybaraLong[5202:20391] droid: data in this app's own folder
## app's system log (last lines, full in sim-applog.log)
2026-12-30 17:09:29.679 Df CapybaraLong[5202:4fa7] [com.apple.WebKit:ProcessSuspension] 0x16e0c00c0 - [PID=5847] WebProcessProxy::didChangeThrottleState(Background) Taking background assertion for network process
2026-12-30 17:09:29.679 Df CapybaraLong[5202:6ea0] [com.apple.WebKit:ProcessSuspension] 0x16e144240 - ProcessAssertion::acquireSync Trying to take RBS assertion 'WebProcess Background Assertion' for process with PID=5847
2026-12-30 17:09:29.679 Df CapybaraLong[5202:4fa7] [com.apple.WebKit:ProcessSuspension] 0x16e0dc0c0 - [PID=5850, throttler=0x16e134f10] ProcessThrottler::Activity::Activity: Starting background activity / 'Networking for background view(s)'
2026-12-30 17:09:29.679 Df CapybaraLong[5202:4fa7] [com.apple.WebKit:ProcessSuspension] 0x16e0dc210 - [PID=5850, throttler=0x16e134f10] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'Networking for foreground view(s)'
2026-12-30 17:09:29.679 Df CapybaraLong[5202:4fa7] [com.apple.WebKit:ProcessSuspension] 0x16e134f10 - [PID=5850] ProcessThrottler::setThrottleState: Updating process assertion type to 1 (foregroundActivities=0, backgroundActivities=1)
2026-12-30 17:09:29.679 Df CapybaraLong[5202:4fa7] [com.apple.WebKit:Process] AssertionCapability::AssertionCapability: taking assertion Background
2026-12-30 17:09:29.680 Df CapybaraLong[5202:6ea0] [com.apple.WebKit:ProcessSuspension] 0x16e144240 - ProcessAssertion() Successfully granted capability
2026-12-30 17:09:29.680 Df CapybaraLong[5202:6ea0] [com.apple.WebKit:ProcessSuspension] 0x16e144300 - ProcessAssertion::acquireSync Trying to take RBS assertion 'NetworkProcess Background Assertion' for process with PID=5850
2026-12-30 17:09:29.681 Df CapybaraLong[5202:4fa7] [com.apple.WebKit:ProcessSuspension] 0x16e0c0150 - [PID=5847] ProcessThrottler::sendPrepareToSuspendIPC: Sending PrepareToSuspend(189, isSuspensionImminent=0) IPC, remainingRunTime=0.000000s
2026-12-30 17:09:29.681 Df CapybaraLong[5202:4fa7] [com.apple.WebKit:ProcessSuspension] 0x16e0c00c0 - [PID=5847] WebProcessProxy::sendPrepareToSuspend: isSuspensionImminent=0
2026-12-30 17:09:29.682 Df CapybaraLong[5202:6ea0] [com.apple.WebKit:ProcessSuspension] 0x16e144300 - ProcessAssertion() Successfully granted capability
2026-12-30 17:09:29.684 Df CapybaraLong[5202:56cc] [com.apple.WebKit:ProcessSuspension] WebContent[5847]: [sessionID=1] WebProcess::prepareToSuspend: isSuspensionImminent=0, remainingRunTime=0.002837s
2026-12-30 17:09:29.684 Df CapybaraLong[5202:56cc] [com.apple.WebKit:Media] WebContent[5847] MediaSessionManageriOS::processWillSuspend(0)
2026-12-30 17:09:29.684 Df CapybaraLong[5202:56cc] [com.apple.WebKit:ProcessSuspension] WebContent[5847]: [sessionID=1] WebProcess::freezeAllLayerTrees: WebProcess is freezing all layer trees
2026-12-30 17:09:29.684 Df CapybaraLong[5202:56cc] [com.apple.WebKit:ProcessSuspension] WebContent[5847]: [webPageID=8] WebPage::freezeLayerTree: Adding a reason to freeze layer tree (reason=4, new=4, old=0)
2026-12-30 17:09:29.684 Df CapybaraLong[5202:56cc] [com.apple.WebKit:ProcessSuspension] WebContent[5847]: [sessionID=1] WebProcess::destroyRenderingResources: took 0.00ms
2026-12-30 17:09:29.684 E  CapybaraLong[5202:56cc] [com.apple.WebKit:ProcessSuspension] WebContent[5847] 0x10c060150 - [sessionID=1] WebProcess::updateFreezerStatus: isFreezable=1, error=-1
2026-12-30 17:09:29.684 Df CapybaraLong[5202:56cc] [com.apple.WebKit:ProcessSuspension] WebContent[5847]: [sessionID=1] WebProcess::markAllLayersVolatile:
2026-12-30 17:09:29.684 Df CapybaraLong[5202:56cc] [com.apple.WebKit:Layers] WebContent[5847]: [webPageID=8] WebPage::markLayersVolatile
2026-12-30 17:09:29.684 Df CapybaraLong[5202:56cc] [com.apple.WebKit:Layers] WebContent[5847] 0x102008e08 - [webPageID=8] WebPage::markLayersVolatile: Succeeded in marking layers as volatile
2026-12-30 17:09:29.684 Df CapybaraLong[5202:56cc] [com.apple.WebKit:ProcessSuspension] WebContent[5847] 0x10c060150 - [sessionID=1] WebProcess::markAllLayersVolatile: Successfuly marked layers as volatile for webPageID=8
2026-12-30 17:09:29.684 Df CapybaraLong[5202:56cc] [com.apple.WebKit:ProcessSuspension] WebContent[5847]: [sessionID=1] WebProcess::prepareToSuspend: Process is ready to suspend
2026-12-30 17:09:29.767 Df CapybaraLong[5202:4fa7] [com.apple.WebKit:ProcessSuspension] 0x16e0c0150 - [PID=5847] ProcessThrottler::updateThrottleStateIfNeeded: sending ProcessDidResume IPC because the WebProcess is still processing request to suspend=189 (probable wakeup reason: WebPageProxy::runJavaScriptInFrameInScriptWorld)
2026-12-30 17:09:29.768 Df CapybaraLong[5202:4fa7] [com.apple.WebKit:ProcessSuspension] 0x16e0c00c0 - [PID=5847] WebProcessProxy::sendProcessDidResume:
2026-12-30 17:09:29.768 Df CapybaraLong[5202:4fa7] [com.apple.WebKit:ProcessSuspension] 0x16e0c0150 - [PID=5847] ProcessThrottler::setThrottleState: Updating process assertion type to 3 (foregroundActivities=1, backgroundActivities=0)
## where the time went
+0s start
+72s simulator booted by prep.sh
+84s signed
+86s booted, home screen up
+105s installed
+113s launched
+283s watched 45s
+289s input tool ready
+1385s steps done
+1493s recording turned into GIF and contact sheet
+1517s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.4.1
[+8s] simulator 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F: booting
[+12s] Pillow ready
[+222s] simulator booted
[+244s] frames.swift compiled
[+252s] fps.swift compiled
[+252s] all ready
