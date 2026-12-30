SUMMARY: PASS. launched, still running, crash reports 0, steps 3 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.vpncheck (VpnCheck)
simulator: iPhone SE E72ADCE3-924A-4B15-95BB-653A8DB412F5
Mach-O 64-bit executable x86_64
com.duckyisc00l.vpncheck: 20054
launched (try 1)
## input steps
input tool: axe v2.4.1-dirty
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot app
tap 50% 22%
shot connected
memory in-app:
  pid 20054 6FB186F4-4AF7-48F5-9159-23D2315F29C6/VpnCheck.app/VpnCheck : VpnCheck [20054]: 64-bit Footprint: 68 MB (4096 bytes per page)
tap 50% 30%
shot disconnected
vpnlog:
  vpn: the iPhone Simulator runs no VPNs: the VPN service runs in the app, with a test flow for iOS's side
  vpn: establish {"session":"VPN Check","mtu":1500,"blocking":true,"addresses":["10.111.0.2/32"],"routes":["10.111.0.53/32"],"excluded":[],"dns":["10.111.0.53"],"searchDomains":[]}
  vpn: tunnel up in 6 ms
  vpn: test: DNS example.com answered in 110 ms (rcode 0, 2 answers)
  vpn: test: DNS doubleclick.net answered in 105 ms (rcode 0, 1 answers)
  vpn: test: 200 of 200 DNS queries at once answered in 136 ms
  vpn: test: 2000 of 2000 pings (1400 bytes) answered in 103 ms: 25.8 MB/s through the app's tunnel
  vpn: moved 2202 packets in (2745 KB), 2202 out (2751 KB), 0 dropped, in 2 s
  vpn: test: done
  vpn: the VPN service stopped
relaunch -LabVpnTunnel YES
memory as-extension:
  pid 27167 6FB186F4-4AF7-48F5-9159-23D2315F29C6/VpnCheck.app/VpnCheck -LabVpnTunnel Y : VpnCheck [27167]: 64-bit Footprint: 59 MB (4096 bytes per page)
vpnlog:
  vpn: the iPhone Simulator runs no VPNs: the VPN service runs in the app, with a test flow for iOS's side
  vpn: establish {"session":"VPN Check","mtu":1500,"blocking":true,"addresses":["10.111.0.2/32"],"routes":["10.111.0.53/32"],"excluded":[],"dns":["10.111.0.53"],"searchDomains":[]}
  vpn: tunnel up in 6 ms
  vpn: test: DNS example.com answered in 110 ms (rcode 0, 2 answers)
  vpn: test: DNS doubleclick.net answered in 105 ms (rcode 0, 1 answers)
  vpn: test: 200 of 200 DNS queries at once answered in 136 ms
  vpn: test: 2000 of 2000 pings (1400 bytes) answered in 103 ms: 25.8 MB/s through the app's tunnel
  vpn: moved 2202 packets in (2745 KB), 2202 out (2751 KB), 0 dropped, in 2 s
  vpn: test: done
  vpn: the VPN service stopped
  vpn: the app starts as its VPN extension (Simulator check)
  vpn: the iPhone Simulator runs no VPNs: the VPN service runs in the app, with a test flow for iOS's side
  perf: VPN extension: the app started in 19 ms
  vpn: tunnel start Intent { act=android.net.VpnService cmp=lab.vpncheck/.CheckVpn }
  vpn: establish {"session":"VPN Check","mtu":1500,"blocking":true,"addresses":["10.111.0.2/32"],"routes":["10.111.0.53/32"],"excluded":[],"dns":["10.111.0.53"],"searchDomains":[]}
  vpn: tunnel up in 9 ms
  perf: VPN extension memory started: 49 MB as iOS counts it (limit about 50), Java heap 8 of 20 MB
  vpn: test: DNS example.com answered in 5 ms (rcode 0, 2 answers)
  vpn: test: DNS doubleclick.net answered in 105 ms (rcode 0, 1 answers)
  vpn: test: 200 of 200 DNS queries at once answered in 54 ms
  vpn: test: 2000 of 2000 pings (1400 bytes) answered in 107 ms: 25.0 MB/s through the app's tunnel
  vpn: moved 2202 packets in (2745 KB), 2202 out (2751 KB), 0 dropped, in 2 s
  vpn: test: done
  perf: VPN extension memory near the limit, collected: 59 MB as iOS counts it (limit about 50), Java heap 8 of 21 MB
  perf: VPN extension memory near the limit, collected: 59 MB as iOS counts it (limit about 50), Java heap 7 of 21 MB
after the steps: still running
fps: median 8, p10 3, best 11 over 3 seconds of motion (119 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x3 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x3 similar]
sim-applog.log:36: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d   [x2 similar]
sim-applog.log:146: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"   [x2 similar]
sim-applog.log:147: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"   [x2 similar]
## smoothness (perf probe)
perf: before main(): launch command to process start 7 s, process start to main() 3.2 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 560 ms (background, from main())
perf: first frame 12699 ms after launch, 2223 ms after main()
perf: startup (ms after main): app delegate 714, didFinishLaunching 734, native libraries 795, droid start 858, Application made 859, providers 859, Application.onCreate 1184, window 1198, MainActivity resumed 2161, MainActivity.onCreate 2163, first frame 2223
perf: stall 303 ms = app code (taps, posts) 9 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 17 ms (13 views), other 276 ms
perf: flat views 7, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 5 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 303.1 ms, runtime work 123 us avg, 379 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 303.1 ms, work max 379 us
perf: warmed fallback fonts in 850 ms (background), each ms: 170 114 120 9 6 20 0 2 0 10 4 2 2 1 2 0 4 0
perf: text input warmed in 13 ms
perf: startup at 15 s (ms after main): app delegate 714, didFinishLaunching 734, native libraries 795, droid start 858, Application made 859, providers 859, Application.onCreate 1184, window 1198, MainActivity resumed 2161, MainActivity.onCreate 2163, text input warmed 6223
perf: stall 523 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 523 ms
perf: stall 313 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 313 ms
perf: stall 101 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 101 ms
perf: touch on android.widget.Button, which has no touch handler
perf: stall 136 ms = app code (taps, posts) 15 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (2 views), other 120 ms
perf: tap to frame 39.8 ms (Connect)
perf: 1 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 136.4 ms, runtime work 116 us avg, 116 us max | so far 2 s drawing, 11 stalls, 5 over 50 ms, longest 303.1 ms, work max 379 us
perf: touch on android.widget.Button, which has no touch handler
perf: tap to frame 7.3 ms (Disconnect)
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.1 ms, runtime work 40 us avg, 40 us max | so far 3 s drawing, 11 stalls, 5 over 50 ms, longest 303.1 ms, work max 379 us
## last lines of the app's output
    at java.lang.Thread.run(Thread.java:837)
2026-12-30 01:37:10.411 VpnCheck[20054:58956] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:401)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:102)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java:837)
2026-12-30 01:37:10.411 VpnCheck[20054:58956] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:991)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:44)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:18)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:837)
2026-12-30 01:37:24.618 VpnCheck[20054:58833] perf: stall 523 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 523 ms
2026-12-30 01:37:24.931 VpnCheck[20054:58833] perf: stall 313 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 313 ms
2026-12-30 01:37:26.083 VpnCheck[20054:58833] perf: stall 101 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 101 ms
2026-12-30 01:37:34.143 VpnCheck[20054:58833] ax: first ask from accessibility, 3 elements
2026-12-30 01:37:53.101 VpnCheck[20054:58833] perf: touch on android.widget.Button, which has no touch handler
2026-12-30 01:37:53.109 VpnCheck[20054:58833] droid-vpn: establish {"session":"VPN Check","mtu":1500,"blocking":true,"addresses":["10.111.0.2/32"],"routes":["10.111.0.53/32"],"excluded":[],"dns":["10.111.0.53"],"searchDomains":[]}
2026-12-30 01:37:53.116 VpnCheck[20054:58833] droid-vpn: tunnel up in 6 ms
2026-12-30 01:37:53.117 VpnCheck[20054:58833] I/VpnCheck: state connected
2026-12-30 01:37:53.121 VpnCheck[20054:58833] perf: stall 136 ms = app code (taps, posts) 15 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (2 views), other 120 ms
2026-12-30 01:37:53.137 VpnCheck[20054:58833] frames: display link silent, using timers at 60 Hz
2026-12-30 01:37:53.142 VpnCheck[20054:58833] perf: tap to frame 39.8 ms (Connect)
2026-12-30 01:37:53.684 VpnCheck[20054:58833] perf: 1 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 136.4 ms, runtime work 116 us avg, 116 us max | so far 2 s drawing, 11 stalls, 5 over 50 ms, longest 303.1 ms, work max 379 us
2026-12-30 01:37:55.242 VpnCheck[20054:70814] droid-vpn: test: DNS example.com answered in 110 ms (rcode 0, 2 answers)
2026-12-30 01:37:55.242 VpnCheck[20054:70814] droid-vpn: test: DNS doubleclick.net answered in 105 ms (rcode 0, 1 answers)
2026-12-30 01:37:55.390 VpnCheck[20054:70814] droid-vpn: test: 200 of 200 DNS queries at once answered in 136 ms
2026-12-30 01:37:55.493 VpnCheck[20054:70814] droid-vpn: test: 2000 of 2000 pings (1400 bytes) answered in 103 ms: 25.8 MB/s through the app's tunnel
2026-12-30 01:37:55.494 VpnCheck[20054:70814] droid-vpn: moved 2202 packets in (2745 KB), 2202 out (2751 KB), 0 dropped, in 2 s
2026-12-30 01:37:55.494 VpnCheck[20054:70814] droid-vpn: test: done
2026-12-30 01:38:32.278 VpnCheck[20054:58833] perf: touch on android.widget.Button, which has no touch handler
2026-12-30 01:38:32.378 VpnCheck[20054:58833] I/VpnCheck: state off
2026-12-30 01:38:32.378 VpnCheck[20054:70370] I/VpnCheck: loop read 2202 packets
2026-12-30 01:38:32.378 VpnCheck[20054:58833] droid-vpn: the VPN service stopped
2026-12-30 01:38:32.385 VpnCheck[20054:58833] perf: tap to frame 7.3 ms (Disconnect)
2026-12-30 01:38:32.783 VpnCheck[20054:58833] perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.1 ms, runtime work 40 us avg, 40 us max | so far 3 s drawing, 11 stalls, 5 over 50 ms, longest 303.1 ms, work max 379 us
## app's system log (last lines, full in sim-applog.log)
2026-12-30 01:38:48.134 Df VpnCheck[27167:12ea9] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.vpncheck-default  persistentID: 3274609E-2CB9-4AC7-A4D2-97BB421BD3F5
2026-12-30 01:38:48.137 Df VpnCheck[27167:12ea9] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.vpncheck-default  persistentID: 3274609E-2CB9-4AC7-A4D2-97BB421BD3F5
2026-12-30 01:38:48.138 Df VpnCheck[27167:12ea9] [com.apple.KeyboardArbiter:Client] handleKeyboardChange: set currentKeyboard:N (wasKeyboard:N)
2026-12-30 01:38:48.149 Df VpnCheck[27167:12ea9] [com.apple.UIKit:KeyboardSceneDelegate] forceReloadInputViews
2026-12-30 01:38:48.150 Df VpnCheck[27167:12ea9] [com.apple.UIKit:KeyboardSceneDelegate] Reloading input views for: <(null): 0x0; > force: 1
2026-12-30 01:38:48.159 Df VpnCheck[27167:12ea9] [com.apple.UIKit:KeyboardArbiterClientLog] isWritingToolsHandlingKeyboardTracking:Y (WT ready:Y, Arbiter ready:Y)
2026-12-30 01:38:48.239 Df VpnCheck[27167:12ea9] [com.apple.network:activity] <nw_activity 50:1 [53DE41B7-AB35-452A-996E-D65984E0941F] (global parent) (reporting strategy default) complete (reason success)> complete with reason 2 (success), duration 4156ms
2026-12-30 01:38:48.239 Df VpnCheck[27167:12ea9] [com.apple.network:activity] <nw_activity 50:2 [6749088F-CB6C-4CBD-AD32-460AB2654670] (reporting strategy default) complete (reason success)> complete with reason 2 (success), duration 4156ms
2026-12-30 01:38:48.239 Df VpnCheck[27167:12ea9] [com.apple.network:activity] Unsetting the global parent activity <nw_activity 50:1 [53DE41B7-AB35-452A-996E-D65984E0941F] (global parent) (reporting strategy default) complete (reason success)>
2026-12-30 01:38:48.239 Df VpnCheck[27167:12ea9] [com.apple.network:activity] Unset the global parent activity
2026-12-30 01:38:49.285 Df VpnCheck[27167:12ea9] perf: VPN extension memory started: 49 MB as iOS counts it (limit about 50), Java heap 8 of 20 MB
2026-12-30 01:38:49.286 Df VpnCheck[27167:12ea9] perf: stall 108 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 108 ms
2026-12-30 01:38:49.811 Df VpnCheck[27167:12f32] (Foundation) droid-vpn: test: DNS example.com answered in 5 ms (rcode 0, 2 answers)
2026-12-30 01:38:49.811 Df VpnCheck[27167:12f32] (Foundation) droid-vpn: test: DNS doubleclick.net answered in 105 ms (rcode 0, 1 answers)
2026-12-30 01:38:49.892 Df VpnCheck[27167:12f32] (Foundation) droid-vpn: test: 200 of 200 DNS queries at once answered in 54 ms
2026-12-30 01:38:49.999 Df VpnCheck[27167:12f32] (Foundation) droid-vpn: test: 2000 of 2000 pings (1400 bytes) answered in 107 ms: 25.0 MB/s through the app's tunnel
2026-12-30 01:38:49.999 Df VpnCheck[27167:12f32] (Foundation) droid-vpn: moved 2202 packets in (2745 KB), 2202 out (2751 KB), 0 dropped, in 2 s
2026-12-30 01:38:50.000 Df VpnCheck[27167:12f32] (Foundation) droid-vpn: test: done
2026-12-30 01:38:50.162 Df VpnCheck[27167:12ea9] [com.apple.BackBoard:Display] [FBSDisplaySource 1-1] silently connecting raw configuration: <FBSDisplayConfiguration: 0x600003d01e00; Main; mode: "375x667@2x 60Hz p3 SDR">
2026-12-30 01:38:51.372 Df VpnCheck[27167:12fb0] perf: warmed fallback fonts in 652 ms (background), each ms: 118 81 22 5 3 14 0 3 8 7 3 0 2 1 0 0 0 0
2026-12-30 01:38:57.686 Df VpnCheck[27167:12fd2] perf: VPN extension memory near the limit, collected: 59 MB as iOS counts it (limit about 50), Java heap 8 of 21 MB
2026-12-30 01:39:01.245 Df VpnCheck[27167:12ea9] perf: startup at 15 s (ms after main): app delegate 193, didFinishLaunching 1236, native libraries 1245, droid start 1435, Application made 1435, providers 1435, Application.onCreate 1439, window 1463
2026-12-30 01:39:07.690 Df VpnCheck[27167:12fd2] perf: VPN extension memory near the limit, collected: 59 MB as iOS counts it (limit about 50), Java heap 7 of 21 MB
2026-12-30 01:39:17.697 Df VpnCheck[27167:12fd2] perf: VPN extension memory near the limit, collected: 50 MB as iOS counts it (limit about 50), Java heap 7 of 12 MB
2026-12-30 01:39:27.702 Df VpnCheck[27167:12fd2] perf: VPN extension memory near the limit, collected: 48 MB as iOS counts it (limit about 50), Java heap 7 of 8 MB
## where the time went
+0s start
+12s signed
+228s booted, home screen up
+271s installed
+281s launched
+346s watched 30s
+346s input tool ready
+462s steps done
+491s recording turned into GIF and contact sheet
+498s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+4s] AXe ready: v2.4.1-dirty
[+17s] Pillow ready
[+35s] frames.swift compiled
[+39s] fps.swift compiled
[+39s] all ready
