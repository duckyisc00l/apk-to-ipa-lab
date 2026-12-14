SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.siggen (SigGen)
simulator: iPhone SE D4A45A9C-542C-41D1-95B4-4C3985FCF877
Mach-O 64-bit executable x86_64
com.duckyisc00l.siggen: 15514
launched (try 1)
RESULT: still running after 10s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:18: droid-missing: android.telephony.PhoneStateListener.<init>   [x2 similar]
sim-console.log:19: droid-missing: system service phone   [x2 similar]
sim-console.log:26: droid-missing: BitmapShader   [x2 similar]
sim-applog.log:16: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:186: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:187: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:229: [com.apple.avfaudio:avae]      AVAudioIONodeImpl.mm:235   Engine@0x60000370c3c0: associating with audio session (0x0), error -10879
sim-applog.log:241: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1433  Could not load preset file, invalid model/product name!
## smoothness (perf probe)
perf: probe on
perf: image ImageButton#7f04001b -> ic_chevron_left_black_24dp.png
perf: image ImageButton#7f04001a -> ic_chevron_right_black_24dp.png
perf: image ImageButton#7f040001 -> ic_arrow_back_black_24dp.png
perf: image ImageButton#7f04000d -> ic_arrow_forward_black_24dp.png
perf: image ImageButton#7f040016 -> ic_chevron_left_black_24dp.png
perf: image ImageButton#7f040013 -> ic_expand_more_black_24dp.png
perf: image ImageButton#7f040017 -> ic_expand_less_black_24dp.png
perf: image ImageButton#7f040010 -> ic_chevron_right_black_24dp.png
perf: image ImageView#ffffffff -> ic_menu_white_24dp.png
perf: image image -> ic_radio_button_checked_black_24dp.png
perf: image image -> ic_radio_button_unchecked_black_24dp.png
perf: image image -> ic_radio_button_unchecked_black_24dp.png
perf: image ImageView#ffffffff -> ic_crop_landscape_white_24dp.png
perf: image ImageView#ffffffff -> ic_add_white_24dp.png
perf: image image -> ic_check_box_outline_blank_black_24dp.png
perf: first frame 7033 ms after launch, 1113 ms after main()
perf: stall 115 ms = app code (taps, posts) 109 ms (inflating 62 ms, 2 layouts), frame pass 109 ms (measure+layout 109 ms), drawing 121 ms (36 views), other 0 ms
perf:   by view class (own ms x calls): Button 88 ms (measure 2.6 x11, layout 80.9 x4, create 4.2 x4, attach 0.6 x4); ImageButton 52 ms (measure 0.0 x16, layout 0.0 x8, create 48.2 x8, attach 4.6 x8); TextView 14 ms (measure 14.0 x4, layout 0.0 x2); RelativeLayout 7 ms (measure 0.9 x2, layout 7.0 x1); LinearLayout 3 ms (measure 0.0 x8, layout 2.8 x4, create 0.1 x1, attach 0.0 x1)
perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 10 ms (33 views), other 40 ms
perf: 1 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 115.9 ms, runtime work 109204 us avg, 109204 us max | so far 1 s drawing, 2 stalls, 2 over 50 ms, longest 115.9 ms, work max 109204 us
perf: text input warmed in 39 ms
perf: warmed 15 view classes in 0 ms (background)
perf: warmed fallback fonts in 1546 ms (background), each ms: 820 294 49 14 28 102 0 1 0 23 61 14 11 64 57 0 1 0
perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
## last lines of the app's output
2026-12-14 16:20:47.491 SigGen[15514:47798] perf: probe on
2026-12-14 16:20:47.712 SigGen[15514:47830] Loading class 'java.util.logging.ConsoleHandler' failed
2026-12-14 16:20:47.715 SigGen[15514:47830] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
2026-12-14 16:20:47.720 SigGen[15514:47830] netcheck: CertPathValidator PKIX ok (java.security.cert.CertPathValidator@1686f2d0)
2026-12-14 16:20:47.721 SigGen[15514:47830] netcheck: CertificateFactory X509 ok (java.security.cert.CertificateFactory@16877ea0)
2026-12-14 16:20:47.850 SigGen[15514:47830] netcheck: KeyStore AndroidCAStore ok (161 entries)
2026-12-14 16:20:47.851 SigGen[15514:47830] netcheck: KeyStore BKS ok (0 entries)
2026-12-14 16:20:48.014 SigGen[15514:47798] droid: start org.billthefarmer.siggen density 2.0 screen 1334x750
2026-12-14 16:20:48.073 SigGen[15514:47798] perf: image ImageButton#7f04001b -> ic_chevron_left_black_24dp.png
2026-12-14 16:20:48.075 SigGen[15514:47798] perf: image ImageButton#7f04001a -> ic_chevron_right_black_24dp.png
2026-12-14 16:20:48.078 SigGen[15514:47798] perf: image ImageButton#7f040001 -> ic_arrow_back_black_24dp.png
2026-12-14 16:20:48.080 SigGen[15514:47798] perf: image ImageButton#7f04000d -> ic_arrow_forward_black_24dp.png
2026-12-14 16:20:48.084 SigGen[15514:47798] perf: image ImageButton#7f040016 -> ic_chevron_left_black_24dp.png
2026-12-14 16:20:48.087 SigGen[15514:47798] perf: image ImageButton#7f040013 -> ic_expand_more_black_24dp.png
2026-12-14 16:20:48.089 SigGen[15514:47798] perf: image ImageButton#7f040017 -> ic_expand_less_black_24dp.png
2026-12-14 16:20:48.090 SigGen[15514:47798] perf: image ImageButton#7f040010 -> ic_chevron_right_black_24dp.png
2026-12-14 16:20:48.099 SigGen[15514:47798] perf: image ImageView#ffffffff -> ic_menu_white_24dp.png
2026-12-14 16:20:48.107 SigGen[15514:47798] droid-missing: android.telephony.PhoneStateListener.<init>
2026-12-14 16:20:48.108 SigGen[15514:47798] droid-missing: system service phone
2026-12-14 16:20:48.108 SigGen[15514:47798] perf: image image -> ic_radio_button_checked_black_24dp.png
2026-12-14 16:20:48.109 SigGen[15514:47798] perf: image image -> ic_radio_button_unchecked_black_24dp.png
2026-12-14 16:20:48.109 SigGen[15514:47798] perf: image image -> ic_radio_button_unchecked_black_24dp.png
2026-12-14 16:20:48.116 SigGen[15514:47798] perf: image ImageView#ffffffff -> ic_crop_landscape_white_24dp.png
2026-12-14 16:20:48.117 SigGen[15514:47798] perf: image ImageView#ffffffff -> ic_add_white_24dp.png
2026-12-14 16:20:48.363 SigGen[15514:47798] frames: display link silent, using timers at 60 Hz
2026-12-14 16:20:48.389 SigGen[15514:47798] droid-missing: BitmapShader
2026-12-14 16:20:48.463 SigGen[15514:47798] perf: image image -> ic_check_box_outline_blank_black_24dp.png
2026-12-14 16:20:48.479 SigGen[15514:47798] perf: first frame 7033 ms after launch, 1113 ms after main()
2026-12-14 16:20:48.481 SigGen[15514:47798] perf: stall 115 ms = app code (taps, posts) 109 ms (inflating 62 ms, 2 layouts), frame pass 109 ms (measure+layout 109 ms), drawing 121 ms (36 views), other 0 ms
2026-12-14 16:20:48.483 SigGen[15514:47798] perf:   by view class (own ms x calls): Button 88 ms (measure 2.6 x11, layout 80.9 x4, create 4.2 x4, attach 0.6 x4); ImageButton 52 ms (measure 0.0 x16, layout 0.0 x8, create 48.2 x8, attach 4.6 x8); TextView 14 ms (measure 14.0 x4, layout 0.0 x2); RelativeLayout 7 ms (measure 0.9 x2, layout 7.0 x1); LinearLayout 3 ms (measure 0.0 x8, layout 2.8 x4, create 0.1 x1, attach 0.0 x1)
2026-12-14 16:20:48.530 SigGen[15514:47798] perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 10 ms (33 views), other 40 ms
2026-12-14 16:20:49.089 SigGen[15514:47830] netcheck: trust manager com.android.org.conscrypt.TrustManagerImpl issuers=161
2026-12-14 16:20:49.364 SigGen[15514:47798] perf: 1 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 115.9 ms, runtime work 109204 us avg, 109204 us max | so far 1 s drawing, 2 stalls, 2 over 50 ms, longest 115.9 ms, work max 109204 us
2026-12-14 16:20:50.895 SigGen[15514:47798] perf: text input warmed in 39 ms
2026-12-14 16:20:50.917 SigGen[15514:47849] perf: warmed 15 view classes in 0 ms (background)
2026-12-14 16:20:53.399 SigGen[15514:47846] perf: warmed fallback fonts in 1546 ms (background), each ms: 820 294 49 14 28 102 0 1 0 23 61 14 11 64 57 0 1 0
2026-12-14 16:22:26.865 SigGen[15514:47798] perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
## app's system log (last lines, full in sim-applog.log)
input client:   2 ch,      0 Hz, Int16, interleaved, input HW:   2 ch,      0 Hz, Int16, interleaved
2026-12-14 16:20:49.259 Df SigGen[15514:bacf] [com.apple.coreaudio:aqme]            AQMEIO_HAL.cpp:1064  fetched workgroup 0x600001721740
2026-12-14 16:20:49.259 Df SigGen[15514:baec] [com.apple.coreaudio:aurioc]            AURemoteIO.cpp:1683  workgroup port 0x14e03
2026-12-14 16:20:49.262 Df SigGen[15514:bacf] [com.apple.coreaudio:aqme]              AQIONode.cpp:625   client <RemoteIOClient@0x117864a00(@0x117864ca0); output; [15514]> is NOT Now Playing eligible
2026-12-14 16:20:49.262 Df SigGen[15514:bacf] [com.apple.coreaudio:aqme]  MEDeviceStreamClient.cpp:227   AQME Default-InputOutput: client starting: <RemoteIOClient@0x117864a00(@0x117864ca0); output; [15514]>; running count now 2
2026-12-14 16:20:49.269 E  SigGen[15514:bb15] [com.apple.coreaudio:AMCP]  67595          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 16:20:49.364 Df SigGen[15514:bab6] perf: 1 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 115.9 ms, runtime work 109204 us avg, 109204 us max | so far 1 s drawing, 2 stalls, 2 over 50 ms, longest 115.9 ms, work max 109204 us
2026-12-14 16:20:50.895 Df SigGen[15514:bab6] perf: text input warmed in 39 ms
2026-12-14 16:20:50.917 Df SigGen[15514:bae9] perf: warmed 15 view classes in 0 ms (background)
2026-12-14 16:20:53.399 Df SigGen[15514:bae6] perf: warmed fallback fonts in 1546 ms (background), each ms: 820 294 49 14 28 102 0 1 0 23 61 14 11 64 57 0 1 0
2026-12-14 16:21:32.779 E  SigGen[15514:bb15] [com.apple.coreaudio:AMCP]  67595          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 16:21:53.165 E  SigGen[15514:bb15] [com.apple.coreaudio:AMCP]  67595          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 16:21:53.165 E  SigGen[15514:bb15] [com.apple.coreaudio:AMCP]  67595          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 16:21:53.347 E  SigGen[15514:bb15] [com.apple.coreaudio:AMCP]  67595          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 16:21:54.549 E  SigGen[15514:bb15] [com.apple.coreaudio:AMCP]  67595          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 16:22:04.146 E  SigGen[15514:bb15] [com.apple.coreaudio:AMCP]  67595          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 16:22:11.821 E  SigGen[15514:bb15] [com.apple.coreaudio:AMCP]  67595          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 16:22:26.047 E  SigGen[15514:bb15] [com.apple.coreaudio:AMCP]  67595          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 16:22:26.864 Df SigGen[15514:bab6] perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
2026-12-14 16:22:26.878 E  SigGen[15514:bb15] [com.apple.coreaudio:AMCP]  67595          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 16:22:33.175 A  SigGen[15514:d5b3] (CoreFoundation) Loading Preferences From User Session CFPrefsD
2026-12-14 16:22:33.256 A  SigGen[15514:d5b3] (CoreFoundation) Loading Preferences From User Session CFPrefsD
2026-12-14 16:22:33.462 A  SigGen[15514:d5b3] (CoreFoundation) Loading Preferences From User Session CFPrefsD
2026-12-14 16:22:33.468 A  SigGen[15514:d5b3] (CoreFoundation) Loading Preferences From User Session CFPrefsD
2026-12-14 16:22:33.483 A  SigGen[15514:d5b3] (CoreFoundation) Loading Preferences From User Session CFPrefsD
## where the time went
+0s start
+109s signed
+370s booted, home screen up
+391s installed
+399s launched
+442s watched 10s
+515s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+3s] AXe ready: v2.3.0-dirty
[+17s] Pillow ready
[+44s] frames.swift compiled
[+44s] all ready
