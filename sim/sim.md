SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.billthefarmer (billthefarmer)
simulator: iPhone SE 8D5449CF-92D0-4211-A0C8-55CFF17BD35E
Mach-O 64-bit executable x86_64
com.duckyisc00l.billthefarmer: 13200
launched (try 1)
RESULT: still running after 40s
## first distinct errors (app output, then system log)
sim-console.log:3: droid-missing: android.telephony.PhoneStateListener.<init>   [x2 similar]
sim-console.log:4: droid-missing: system service phone   [x2 similar]
sim-console.log:6: droid-missing: BitmapShader   [x2 similar]
sim-applog.log:29: [com.apple.os_debug_log:] assertion failed: 24G830 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:170: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:171: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:172: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:199: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
sim-applog.log:209: [com.apple.avfaudio:avae]      AVAudioIONodeImpl.mm:235   Engine@0x60000370c000: associating with audio session (0x0), error -10879
sim-applog.log:219: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1433  Could not load preset file, invalid model/product name!
## smoothness (perf probe)
perf: probe on
perf: first frame 15934 ms after launch, 1876 ms after main()
perf: 1 frames, main thread stalls 9 over 16.7 ms, 2 over 50 ms, longest 141.8 ms, runtime work 129075 us avg, 129075 us max | so far 1 s drawing, 9 stalls, 2 over 50 ms, longest 141.8 ms, work max 129075 us
## last lines of the app's output
2026-12-08 21:47:10.057 billthefarmer[13200:42305] perf: probe on
2026-12-08 21:47:11.072 billthefarmer[13200:42305] droid: start org.billthefarmer.siggen density 2.0 screen 1334x750
2026-12-08 21:47:11.308 billthefarmer[13200:42305] droid-missing: android.telephony.PhoneStateListener.<init>
2026-12-08 21:47:11.308 billthefarmer[13200:42305] droid-missing: system service phone
2026-12-08 21:47:11.783 billthefarmer[13200:42305] frames: display link silent, using timers at 60 Hz
2026-12-08 21:47:11.812 billthefarmer[13200:42305] droid-missing: BitmapShader
2026-12-08 21:47:11.925 billthefarmer[13200:42305] perf: first frame 15934 ms after launch, 1876 ms after main()
2026-12-08 21:47:12.783 billthefarmer[13200:42305] perf: 1 frames, main thread stalls 9 over 16.7 ms, 2 over 50 ms, longest 141.8 ms, runtime work 129075 us avg, 129075 us max | so far 1 s drawing, 9 stalls, 2 over 50 ms, longest 141.8 ms, work max 129075 us
## app's system log (last lines, full in sim-applog.log)
2026-12-08 21:49:14.950 E  billthefarmer[13200:a5b4] [com.apple.coreaudio:AMCP]  86539          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:49:15.025 E  billthefarmer[13200:a5b4] [com.apple.coreaudio:AMCP]  86539          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:49:15.209 E  billthefarmer[13200:a5b4] [com.apple.coreaudio:AMCP]  86539          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:49:15.301 E  billthefarmer[13200:a5b4] [com.apple.coreaudio:AMCP]  86539          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:49:16.335 E  billthefarmer[13200:a5b4] [com.apple.coreaudio:AMCP]  86539          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:49:16.381 E  billthefarmer[13200:a5b4] [com.apple.coreaudio:AMCP]  86539          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:49:17.107 E  billthefarmer[13200:a5b4] [com.apple.coreaudio:AMCP]  86539          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:49:20.002 E  billthefarmer[13200:a5b4] [com.apple.coreaudio:AMCP]  86539          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:49:20.309 E  billthefarmer[13200:a5b4] [com.apple.coreaudio:AMCP]  86539          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:49:20.368 E  billthefarmer[13200:a5b4] [com.apple.coreaudio:AMCP]  86539          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:49:25.436 E  billthefarmer[13200:a5b4] [com.apple.coreaudio:AMCP]  86539          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:49:28.578 E  billthefarmer[13200:a5b4] [com.apple.coreaudio:AMCP]  86539          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:49:28.605 E  billthefarmer[13200:a5b4] [com.apple.coreaudio:AMCP]  86539          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:49:29.798 E  billthefarmer[13200:a5b4] [com.apple.coreaudio:AMCP]  86539          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:49:29.933 E  billthefarmer[13200:a5b4] [com.apple.coreaudio:AMCP]  86539          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:49:29.933 E  billthefarmer[13200:a5b4] [com.apple.coreaudio:AMCP]  86539          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:49:30.239 E  billthefarmer[13200:a5b4] [com.apple.coreaudio:AMCP]  86539          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:49:30.933 E  billthefarmer[13200:a5b4] [com.apple.coreaudio:AMCP]  86539          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:49:31.119 E  billthefarmer[13200:a5b4] [com.apple.coreaudio:AMCP]  86539          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:49:32.140 E  billthefarmer[13200:a5b4] [com.apple.coreaudio:AMCP]  86539          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:49:32.177 E  billthefarmer[13200:a5b4] [com.apple.coreaudio:AMCP]  86539          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:49:32.204 E  billthefarmer[13200:a5b4] [com.apple.coreaudio:AMCP]  86539          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:49:34.881 E  billthefarmer[13200:a5b4] [com.apple.coreaudio:AMCP]  86539          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:49:36.226 E  billthefarmer[13200:a5b4] [com.apple.coreaudio:AMCP]  86539          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-08 21:49:38.661 E  billthefarmer[13200:a5b4] [com.apple.coreaudio:AMCP]  86539          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
## where the time went
+0s start
+116s signed
+358s booted, home screen up
+393s installed
+410s launched
+537s watched 40s
+560s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+3s] AXe ready: v2.2.0-dirty
[+12s] Pillow ready
[+37s] frames.swift compiled
[+37s] all ready
