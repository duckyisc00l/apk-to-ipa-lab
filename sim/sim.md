SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.alexvsbus (AlexVsBus)
simulator: iPhone 17 7A654C94-4A1D-4F23-8C91-662448C37039
Mach-O 64-bit executable arm64
com.duckyisc00l.alexvsbus: 1762
launched (try 1)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:15: objc[1762]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x11117c310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runti
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:87: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:101: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:141: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:142: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:243: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1461  Could not load preset file, invalid model/product name!
sim-applog.log:255: [com.apple.coreaudio:AQ]        LoudnessManager.mm:1755  ReadPListFile: unable to open stream for LoudnessManager plist
## smoothness (perf probe)
perf: probe on
perf: first frame 6461 ms after launch, 868 ms after main()
perf: stall 57 ms = app code (taps, posts) 18 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 12 ms), drawing 48 ms (6 views), other 0 ms
perf: stall 198 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 198 ms
perf: 2 frames, main thread stalls 7 over 16.7 ms, 2 over 50 ms, longest 198.9 ms, runtime work 3 us avg, 3 us max | so far 1 s drawing, 7 stalls, 2 over 50 ms, longest 198.9 ms, work max 3 us
perf: stall 75 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 75 ms
perf: text input warmed in 68 ms
perf: stall 73 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 73 ms
## last lines of the app's output
2026-12-15 02:48:42.851 AlexVsBus[1762:249163] perf: probe on
2026-12-15 02:48:42.975 AlexVsBus[1762:249332] Loading class 'java.util.logging.ConsoleHandler' failed
2026-12-15 02:48:42.975 AlexVsBus[1762:249332] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
2026-12-15 02:48:42.994 AlexVsBus[1762:249332] netcheck: CertPathValidator PKIX ok (java.security.cert.CertPathValidator@ae99450)
2026-12-15 02:48:42.995 AlexVsBus[1762:249332] netcheck: CertificateFactory X509 ok (java.security.cert.CertificateFactory@ae99030)
2026-12-15 02:48:43.068 AlexVsBus[1762:249332] netcheck: KeyStore AndroidCAStore ok (161 entries)
2026-12-15 02:48:43.069 AlexVsBus[1762:249332] netcheck: KeyStore BKS ok (0 entries)
2026-12-15 02:48:43.173 AlexVsBus[1762:249332] netcheck: trust manager com.android.org.conscrypt.TrustManagerImpl issuers=161
2026-12-15 02:48:43.271 AlexVsBus[1762:249163] You've implemented -[<UIApplicationDelegate> application:didReceiveRemoteNotification:fetchCompletionHandler:], but you still need to add "remote-notification" to the list of your supported UIBackgroundModes in your Info.plist.
lx: 1 translated libraries started
2026-12-15 02:48:43.406 AlexVsBus[1762:249163] droid: start com.github.m374lx.alexvsbus density 3.0 screen 2250x1146
2026-12-15 02:48:43.407 AlexVsBus[1762:249163] droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
2026-12-15 02:48:43.717 AlexVsBus[1762:249163] perf: first frame 6461 ms after launch, 868 ms after main()
2026-12-15 02:48:43.718 AlexVsBus[1762:249163] perf: stall 57 ms = app code (taps, posts) 18 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 12 ms), drawing 48 ms (6 views), other 0 ms
objc[1762]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x11117c310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebKit.axbundle/WebKit (0x1112a4398). This may cause spurious casting failures and mysterious crashes. One of the duplicates must be removed or renamed.
2026-12-15 02:48:44.817 AlexVsBus[1762:249163] perf: stall 198 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 198 ms
2026-12-15 02:48:44.819 AlexVsBus[1762:249163] perf: 2 frames, main thread stalls 7 over 16.7 ms, 2 over 50 ms, longest 198.9 ms, runtime work 3 us avg, 3 us max | so far 1 s drawing, 7 stalls, 2 over 50 ms, longest 198.9 ms, work max 3 us
2026-12-15 02:48:44.892 AlexVsBus[1762:249163] perf: stall 75 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 75 ms
2026-12-15 02:48:46.498 AlexVsBus[1762:249163] perf: text input warmed in 68 ms
2026-12-15 02:48:46.498 AlexVsBus[1762:249163] perf: stall 73 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 73 ms
## app's system log (last lines, full in sim-applog.log)
2026-12-15 02:48:44.394 Df AlexVsBus[1762:3ce19] [com.apple.coreaudio:AQ]      AudioQueueObject.cpp:3224  CheckSpatialization: aq@0x10df1a800 automatic spatialization check: spatialize=0
2026-12-15 02:48:44.394 Df AlexVsBus[1762:3ce19] [com.apple.coreaudio:AQ]      AudioQueueObject.cpp:3252  CheckSpatialization: aq@0x10df1a800 CheckSpatialization mAutomaticSpatialization=1, mSpatializationEnabled=0 mContentRequiresAUSpatialMixer=0 mHasMetadata=0 mIsOffline=0 STSLabel valid:0 is stereo: 1
2026-12-15 02:48:44.425 Df AlexVsBus[1762:3ce4d] [com.apple.coreaudio:aqme]            AQMEIO_HAL.cpp:2826  aqmeio@0x109dc1818, device 110 (iOSSimulatorAudioDevice-1762-0), AudioDeviceStart (err 0)
2026-12-15 02:48:44.442 Df AlexVsBus[1762:3ce19] [com.apple.coreaudio:AQ]      AudioQueueObject.cpp:10030 SetLoudnessFromLM: -> aq@0x10df1a800:
2026-12-15 02:48:44.462 Df AlexVsBus[1762:3ce19] [com.apple.coreaudio:AQ]      AudioQueueObject.cpp:10148 SetLoudnessFromLM: is CoreAudioServices/LoudnessManager enabled? yes
2026-12-15 02:48:44.462 Df AlexVsBus[1762:3ce19] [com.apple.coreaudio:AQ]      AudioQueueObject.cpp:10151 SetLoudnessFromLM: is CoreAudioServices/LoudnessManagerV2 enabled? yes
2026-12-15 02:48:44.462 Df AlexVsBus[1762:3ce19] [com.apple.coreaudio:AQ]      AudioQueueObject.cpp:10154 SetLoudnessFromLM: is CoreAudioServices/lm-disable-hardware-check on? no
2026-12-15 02:48:44.463 E  AlexVsBus[1762:3ce19] [com.apple.coreaudio:AQ]        LoudnessManager.mm:1755  ReadPListFile: unable to open stream for LoudnessManager plist
2026-12-15 02:48:44.463 E  AlexVsBus[1762:3ce19] [com.apple.coreaudio:AQ]        LoudnessManager.mm:1261  GetHardwarePlatformKey: cannot get acoustic ID
2026-12-15 02:48:44.463 Df AlexVsBus[1762:3ce19] [com.apple.coreaudio:AQ]        LoudnessManager.mm:1387  GetHardwarePlatformKey: GetHardwarePlatformKey(): hardware platform key is iPhone
2026-12-15 02:48:44.463 E  AlexVsBus[1762:3ce19] [com.apple.coreaudio:AQ]        LoudnessManager.mm:1215  IsHardwareSupported: no plist loaded, returning false
2026-12-15 02:48:44.463 Df AlexVsBus[1762:3ce19] [com.apple.coreaudio:AQ]      AudioQueueObject.cpp:10157 SetLoudnessFromLM: is hardware supported? no
2026-12-15 02:48:44.463 E  AlexVsBus[1762:3ce19] [com.apple.coreaudio:AQ]        LoudnessManager.mm:1215  IsHardwareSupported: no plist loaded, returning false
2026-12-15 02:48:44.463 Df AlexVsBus[1762:3ce19] [com.apple.coreaudio:AQ]      AudioQueueObject.cpp:10167 SetLoudnessFromLM: hardware not supported, Loudness Manager disabled
2026-12-15 02:48:44.466 Df AlexVsBus[1762:3ce19] [com.apple.coreaudio:AudioConverter]        AudioConverter.cpp:1077  Created a new in process converter -> 0x10dc3d020, from  2 ch,  48000 Hz, Float32, interleaved to  2 ch,  48000 Hz, Float32, deinterleaved
2026-12-15 02:48:44.467 Df AlexVsBus[1762:3ce19] [com.apple.coreaudio:aqme]              AQIONode.cpp:744   client <AudioQueueObject@0x10df1a800; ; [1762]; play> is NOT Now Playing eligible
2026-12-15 02:48:44.467 Df AlexVsBus[1762:3ce19] [com.apple.coreaudio:AQ]      AudioQueueObject.cpp:5764  ApplyParameters: aq@0x10df1a800 volume 1.000 1.000 1.000 1.000 1.000 1.000, 1.000
2026-12-15 02:48:44.467 Df AlexVsBus[1762:3ce19] [com.apple.coreaudio:aqme]  MEDeviceStreamClient.cpp:245   AQME Default-InputOutput: client starting: <AudioQueueObject@0x10df1a800; ; [1762]; play>; running count now 2
2026-12-15 02:48:44.478 Df AlexVsBus[1762:3ce21] [com.apple.coreaudio:default] AQSTL aq(0x10df1a800) start time resolved to: 4072 ioTS st: 4072 ht: 2774.768375
2026-12-15 02:48:44.783 Df AlexVsBus[1762:3cd4b] perf: stall 198 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 198 ms
2026-12-15 02:48:44.785 Df AlexVsBus[1762:3cd4b] perf: 2 frames, main thread stalls 7 over 16.7 ms, 2 over 50 ms, longest 198.9 ms, runtime work 3 us avg, 3 us max | so far 1 s drawing, 7 stalls, 2 over 50 ms, longest 198.9 ms, work max 3 us
2026-12-15 02:48:44.858 Df AlexVsBus[1762:3cd4b] perf: stall 75 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 75 ms
2026-12-15 02:48:45.292 Df AlexVsBus[1762:3cd4b] [com.apple.BackBoard:Display] [FBSDisplaySource 1-1] silently connecting raw configuration: <FBSDisplayConfiguration: 0x109d98900; Main; mode: "402x874@3x 60Hz p3 SDR">
2026-12-15 02:48:46.464 Df AlexVsBus[1762:3cd4b] perf: text input warmed in 68 ms
2026-12-15 02:48:46.465 Df AlexVsBus[1762:3cd4b] perf: stall 73 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 73 ms
## where the time went
+0s start
+6s signed
+12s booted, home screen up
+15s installed
+19s launched
+74s watched 45s
+79s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+2s] AXe ready: v2.3.0
[+6s] Pillow ready
[+15s] frames.swift compiled
[+15s] all ready
