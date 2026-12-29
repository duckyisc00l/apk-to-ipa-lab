SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.openchess (App)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
[x86_64:Mach-O 64-bit executable x86_64] [arm64:Mach-O 64-bit executable arm64]
/tmp/simx/Payload/App.app/App (for architecture x86_64):	Mach-O 64-bit executable x86_64
/tmp/simx/Payload/App.app/App (for architecture arm64):	Mach-O 64-bit executable arm64
com.duckyisc00l.openchess: 5911
launched (try 1)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-applog.log:3: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:78: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:85: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:169: [com.apple.extensionkit:default] Failed to resolve host network app id to config: bundleID: com.apple.WebKit.Networking instance ID: Optional([_EXExtensionInstanceIdentifier: D4063E58-51B4-4613-B9F3-E9C6782FC24C])
sim-applog.log:228: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:229: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:378: [com.apple.xpc:connection] [0x133040000] Re-initialization successful; calling out to event handler with XPC_ERROR_CONNECTION_INTERRUPTED
sim-applog.log:403: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access quirks from WebPrivacy.
sim-applog.log:404: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access user agent string quirks from WebPrivacy.
sim-applog.log:405: [com.apple.WebKit:ResourceLoadStatistics] Failed to request query parameters from WebPrivacy.
sim-applog.log:406: [com.apple.WebKit:ResourceLoadStatistics] Failed to request known fingerprinting scripts from WebPrivacy: Error Domain=WebPrivacyErrorDomain Code=1001 "List data not found" UserInfo={NSLocalizedDescription=List data not found}
sim-applog.log:409: [com.apple.AppSSO:SOClient] configurationWithCompletion: success = YES, error = (null)
sim-applog.log:428: [com.apple.WebKit:ResourceLoadStatistics] WebContent[5929] Unable to filter tracking query parameters (missing data)
sim-applog.log:450: [com.apple.WebKit:ResourceLoadStatistics] WebContent[5929] Unable to hide query parameters from script (missing data)
sim-applog.log:455: [com.apple.WebKit:ResourceLoadStatistics] Failed to request allowed query parameters from WebPrivacy.
sim-applog.log:499: [com.apple.WebKit:ResourceLoadStatistics] Failed to request restricted opener domains from WebPrivacy
## last lines of the app's output
## app's system log (last lines, full in sim-applog.log)
2026-12-29 18:54:40.396 Df App[5911:5a9f] [com.apple.coreaudio:ac] WebContent[5929]          ACMP3Decoder.cpp:153   (0x1037c0040) Input format:  1 ch,  44100 Hz, .mp3 (0x00000000) 0 bits/channel, 0 bytes/packet, 1152 frames/packet, 0 bytes/frame
2026-12-29 18:54:40.396 Df App[5911:5a9f] [com.apple.coreaudio:ac] WebContent[5929]          ACMP3Decoder.cpp:156   (0x1037c0040) Output format:  1 ch,  44100 Hz, Int16
2026-12-29 18:54:40.397 Df App[5911:5a9f] [com.apple.coreaudio:AudioConverter] WebContent[5929]        AudioConverter.cpp:1077  Created a new in process converter -> 0x133f40180, from  1 ch,  44100 Hz, .mp3 (0x00000000) 0 bits/channel, 0 bytes/packet, 1152 frames/packet, 0 bytes/frame to  1 ch,  48000 Hz, Float32 (actually:  1 ch,  48000 Hz, Float32
2026-12-29 18:54:40.398 Df App[5911:5a9f] [com.apple.coreaudio:AudioConverter] WebContent[5929] AudioConverter -> 0x133f40180: The in-process SetProperty call returned 1886547824 for property 610889331 with size 4.
2026-12-29 18:54:40.399 Df App[5911:5a9f] [com.apple.coreaudio:ac] WebContent[5929]          ACMP3Decoder.cpp:153   (0x1037c0040) Input format:  1 ch,  44100 Hz, .mp3 (0x00000000) 0 bits/channel, 0 bytes/packet, 1152 frames/packet, 0 bytes/frame
2026-12-29 18:54:40.399 Df App[5911:5a9f] [com.apple.coreaudio:ac] WebContent[5929]          ACMP3Decoder.cpp:156   (0x1037c0040) Output format:  1 ch,  44100 Hz, Int16
2026-12-29 18:54:40.400 Df App[5911:5a9f] [com.apple.coreaudio:AudioConverter] WebContent[5929]        AudioConverter.cpp:1077  Created a new in process converter -> 0x133f400f0, from  1 ch,  44100 Hz, .mp3 (0x00000000) 0 bits/channel, 0 bytes/packet, 1152 frames/packet, 0 bytes/frame to  1 ch,  48000 Hz, Float32 (actually:  1 ch,  48000 Hz, Float32
2026-12-29 18:54:40.408 Df App[5911:5a9f] [com.apple.coreaudio:AudioConverter] WebContent[5929] AudioConverter -> 0x133f400f0: The in-process SetProperty call returned 1886547824 for property 610889331 with size 4.
2026-12-29 18:54:40.409 Df App[5911:5a9f] [com.apple.coreaudio:ac] WebContent[5929]          ACMP3Decoder.cpp:153   (0x1037c0040) Input format:  2 ch,  44100 Hz, .mp3 (0x00000000) 0 bits/channel, 0 bytes/packet, 1152 frames/packet, 0 bytes/frame
2026-12-29 18:54:40.409 Df App[5911:5a9f] [com.apple.coreaudio:ac] WebContent[5929]          ACMP3Decoder.cpp:156   (0x1037c0040) Output format:  2 ch,  44100 Hz, Int16, interleaved
2026-12-29 18:54:40.409 Df App[5911:5a9f] [com.apple.coreaudio:AudioConverter] WebContent[5929]        AudioConverter.cpp:1077  Created a new in process converter -> 0x133f40210, from  2 ch,  44100 Hz, .mp3 (0x00000000) 0 bits/channel, 0 bytes/packet, 1152 frames/packet, 0 bytes/frame to  2 ch,  48000 Hz, Float32, deinterleaved
2026-12-29 18:54:40.410 Df App[5911:5a9f] [com.apple.coreaudio:AudioConverter] WebContent[5929] AudioConverter -> 0x133f40210: The in-process SetProperty call returned 1886547824 for property 610889331 with size 4.
2026-12-29 18:54:41.125 Df App[5911:5a40] [com.apple.WebKit:ProcessSuspension] 0x10e1280e0 NavigationState is releasing background process assertion because a page load completed
2026-12-29 18:54:41.125 Df App[5911:5a40] [com.apple.WebKit:Process] Dropping network activity on WebProcess with PID 5929
2026-12-29 18:54:41.125 Df App[5911:5a40] [com.apple.WebKit:ProcessSuspension] 0x10e0e8270 - [PID=5929, throttler=0x10e0dc150] ProcessThrottler::Activity::invalidate: Ending background activity / 'Page Load'
2026-12-29 18:54:44.352 Df App[5911:5a9f] [com.apple.WebKit:Media] WebContent[5929] MediaSessionManageriOS::dumpSessionStates(0)  Sessions:
(BF4B17BC17A22A67): WebAudio, Playing
2026-12-29 18:54:48.122 Df App[5911:5a9f] [com.apple.WebKit:PerformanceLogging] WebContent[5929]: PerformanceMonitor::measurePostLoadMemoryUsage: Process was using 58481408 bytes of memory after the page load.
2026-12-29 18:54:53.125 Df App[5911:5a9f] [com.apple.WebKit:PerformanceLogging] WebContent[5929]: PerformanceMonitor::measurePostLoadCPUUsage: Process was using 0.6% CPU after the page load.
2026-12-29 18:54:58.599 Df App[5911:5a9f] (WebKit) WebContent[5929] cannot migrate AudioUnit assets for current process
2026-12-29 18:55:23.154 Df App[5911:5a54] [com.apple.Safari.SafeBrowsing:Database] Service did finish database update with protection type 1 and provider 1
2026-12-29 18:55:23.163 Df App[5911:5a54] [com.apple.Safari.SafeBrowsing:Database] Service did finish database update with protection type 1 and provider 1
2026-12-29 18:55:48.125 Df App[5911:5a40] [com.apple.KeyboardArbiter:Client] RX sceneBecameFocused:(null)
2026-12-29 18:56:33.780 Df App[5911:5a54] [com.apple.Safari.SafeBrowsing:Database] Service did finish database update with protection type 1 and provider 1
2026-12-29 18:56:33.780 Df App[5911:5a54] [com.apple.Safari.SafeBrowsing:Database] Service did finish database update with protection type 1 and provider 1
## where the time went
+0s start
+280s simulator booted by prep.sh
+282s signed
+295s booted, home screen up
+326s installed
+335s launched
+464s watched 30s
+488s logs read, done
### prep.sh (background, from job start)
[+3s] AXe ready: v2.4.1
[+14s] Pillow ready
[+35s] frames.swift compiled
[+39s] fps.swift compiled
[+83s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+289s] simulator booted
[+289s] all ready
