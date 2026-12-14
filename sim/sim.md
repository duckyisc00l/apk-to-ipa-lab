SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.anarchre (AnarchRE)
simulator: iPhone SE 9D39DA08-3FFF-4766-BBDA-E978A907991C
Mach-O 64-bit executable arm64
com.duckyisc00l.anarchre: 20220
launched (try 1)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:5: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:6: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:57: I/SDL/APP: failed to reach target FPS! consider setting a lower value   [x170 similar]
sim-console.log:58: failed to reach target FPS! consider setting a lower value   [x170 similar]
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:78: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:91: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:137: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:138: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:296: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1459  Could not load preset file, invalid model/product name!
sim-applog.log:308: [com.apple.coreaudio:AQ]        LoudnessManager.mm:1755  ReadPListFile: unable to open stream for LoudnessManager plist
## smoothness (perf probe)
perf: probe on
perf: first frame 7033 ms after launch, 440 ms after main()
perf: warmed the main font in 493 ms (background)
perf: 1 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 33.1 ms, runtime work 1590 us avg, 1590 us max | so far 1 s drawing, 3 stalls, 0 over 50 ms, longest 33.1 ms, work max 1590 us
perf: text input warmed in 92 ms
perf: stall 102 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 102 ms
perf: warmed fallback fonts in 1336 ms (background), each ms: 1002 120 53 35 8 45 0 7 23 19 1 10 2 1 0 1 0 0
## last lines of the app's output
I/SDL/APP: failed to reach target FPS! consider setting a lower value
failed to reach target FPS! consider setting a lower value
I/SDL/APP: failed to reach target FPS! consider setting a lower value
failed to reach target FPS! consider setting a lower value
I/SDL/APP: failed to reach target FPS! consider setting a lower value
failed to reach target FPS! consider setting a lower value
I/SDL/APP: failed to reach target FPS! consider setting a lower value
failed to reach target FPS! consider setting a lower value
I/SDL/APP: failed to reach target FPS! consider setting a lower value
failed to reach target FPS! consider setting a lower value
I/SDL/APP: failed to reach target FPS! consider setting a lower value
failed to reach target FPS! consider setting a lower value
I/SDL/APP: failed to reach target FPS! consider setting a lower value
failed to reach target FPS! consider setting a lower value
I/SDL/APP: failed to reach target FPS! consider setting a lower value
failed to reach target FPS! consider setting a lower value
I/SDL/APP: failed to reach target FPS! consider setting a lower value
failed to reach target FPS! consider setting a lower value
I/SDL/APP: failed to reach target FPS! consider setting a lower value
failed to reach target FPS! consider setting a lower value
I/SDL/APP: failed to reach target FPS! consider setting a lower value
failed to reach target FPS! consider setting a lower value
I/SDL/APP: failed to reach target FPS! consider setting a lower value
failed to reach target FPS! consider setting a lower value
I/SDL/APP: failed to reach target FPS! consider setting a lower value
failed to reach target FPS! consider setting a lower value
I/SDL/APP: failed to reach target FPS! consider setting a lower value
failed to reach target FPS! consider setting a lower value
I/SDL/APP: failed to reach target FPS! consider setting a lower value
failed to reach target FPS! consider setting a lower value
I/SDL/APP: failed to reach target FPS! consider setting a lower value
failed to reach target FPS! consider setting a lower value
I/SDL/APP: failed to reach target FPS! consider setting a lower value
failed to reach target FPS! consider setting a lower value
I/SDL/APP: failed to reach target FPS! consider setting a lower value
failed to reach target FPS! consider setting a lower value
I/SDL/APP: failed to reach target FPS! consider setting a lower value
failed to reach target FPS! consider setting a lower value
I/SDL/APP: failed to reach target FPS! consider setting a lower value
failed to reach target FPS! consider setting a lower value
## app's system log (last lines, full in sim-applog.log)
2026-12-14 22:17:57.715 Df AnarchRE[20220:e1da] [com.apple.coreaudio:AQ]      AudioQueueObject.cpp:3249  CheckSpatialization: aq@0x109833200 CheckSpatialization mAutomaticSpatialization=1, mSpatializationEnabled=0 mContentRequiresAUSpatialMixer=0 mHasMetadata=0 mIsOffline=0 STSLabel valid:0 is stereo: 1
2026-12-14 22:17:57.715 Df AnarchRE[20220:e1da] [com.apple.coreaudio:AQ]      AudioQueueObject.cpp:10012 SetLoudnessFromLM: -> aq@0x109833200:
2026-12-14 22:17:57.732 Df AnarchRE[20220:e1da] [com.apple.coreaudio:AQ]      AudioQueueObject.cpp:10122 SetLoudnessFromLM: is CoreAudioServices/LoudnessManager enabled? yes
2026-12-14 22:17:57.734 Df AnarchRE[20220:e1da] [com.apple.coreaudio:AQ]      AudioQueueObject.cpp:10125 SetLoudnessFromLM: is CoreAudioServices/LoudnessManagerV2 enabled? yes
2026-12-14 22:17:57.734 Df AnarchRE[20220:e1da] [com.apple.coreaudio:AQ]      AudioQueueObject.cpp:10128 SetLoudnessFromLM: is CoreAudioServices/lm-disable-hardware-check on? no
2026-12-14 22:17:57.736 E  AnarchRE[20220:e1da] [com.apple.coreaudio:AQ]        LoudnessManager.mm:1755  ReadPListFile: unable to open stream for LoudnessManager plist
2026-12-14 22:17:57.736 E  AnarchRE[20220:e1da] [com.apple.coreaudio:AQ]        LoudnessManager.mm:1261  GetHardwarePlatformKey: cannot get acoustic ID
2026-12-14 22:17:57.736 Df AnarchRE[20220:e1da] [com.apple.coreaudio:AQ]        LoudnessManager.mm:1387  GetHardwarePlatformKey: GetHardwarePlatformKey(): hardware platform key is iPhone
2026-12-14 22:17:57.736 E  AnarchRE[20220:e1da] [com.apple.coreaudio:AQ]        LoudnessManager.mm:1215  IsHardwareSupported: no plist loaded, returning false
2026-12-14 22:17:57.736 Df AnarchRE[20220:e1da] [com.apple.coreaudio:AQ]      AudioQueueObject.cpp:10131 SetLoudnessFromLM: is hardware supported? no
2026-12-14 22:17:57.736 E  AnarchRE[20220:e1da] [com.apple.coreaudio:AQ]        LoudnessManager.mm:1215  IsHardwareSupported: no plist loaded, returning false
2026-12-14 22:17:57.736 Df AnarchRE[20220:e1da] [com.apple.coreaudio:AQ]      AudioQueueObject.cpp:10141 SetLoudnessFromLM: hardware not supported, Loudness Manager disabled
2026-12-14 22:17:57.737 Df AnarchRE[20220:e1da] [com.apple.coreaudio:AudioConverter]        AudioConverter.cpp:1067  Created a new in process converter -> 0x600000c49ad0, from  2 ch,  44100 Hz, Int16, interleaved to  2 ch,  44100 Hz, Float32, deinterleaved
2026-12-14 22:17:57.746 Df AnarchRE[20220:e1da] [com.apple.coreaudio:aqme]              AQIONode.cpp:693   client <AudioQueueObject@0x109833200; ; [20220]; play> is NOT Now Playing eligible
2026-12-14 22:17:57.747 Df AnarchRE[20220:e1da] [com.apple.coreaudio:AQ]      AudioQueueObject.cpp:5762  ApplyParameters: aq@0x109833200 volume 1.000 1.000 1.000 1.000 1.000 1.000, 1.000
2026-12-14 22:17:57.748 Df AnarchRE[20220:e1da] [com.apple.coreaudio:aqme]  MEDeviceStreamClient.cpp:245   AQME Default-InputOutput: client starting: <AudioQueueObject@0x109833200; ; [20220]; play>; running count now 2
2026-12-14 22:17:57.762 Df AnarchRE[20220:e1e5] [com.apple.coreaudio:default] AQSTL aq(0x109833200) start time resolved to: 5027 ioTS st: 5027 ht: 943.493542
2026-12-14 22:17:59.234 Df AnarchRE[20220:e1a9] perf: text input warmed in 92 ms
2026-12-14 22:17:59.240 Df AnarchRE[20220:e1a9] perf: stall 102 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 102 ms
2026-12-14 22:18:01.333 Df AnarchRE[20220:e1d6] perf: warmed fallback fonts in 1336 ms (background), each ms: 1002 120 53 35 8 45 0 7 23 19 1 10 2 1 0 1 0 0
2026-12-14 22:18:08.560 E  AnarchRE[20220:e1e6] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 22:18:27.348 E  AnarchRE[20220:e1e6] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 22:18:40.527 E  AnarchRE[20220:e1e6] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 22:19:16.473 E  AnarchRE[20220:e1e6] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 22:19:26.069 E  AnarchRE[20220:e1e6] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
## where the time went
+0s start
+8s signed
+244s booted, home screen up
+262s installed
+271s launched
+410s watched 45s
+421s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+3s] AXe ready: v2.3.0
[+8s] Pillow ready
[+26s] frames.swift compiled
[+26s] all ready
