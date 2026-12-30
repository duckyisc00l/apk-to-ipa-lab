SUMMARY: PASS. launched, still running, crash reports 0, steps 4 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.adaway (AdAway)
simulator: iPhone SE E72ADCE3-924A-4B15-95BB-653A8DB412F5
Mach-O 64-bit executable x86_64
com.duckyisc00l.adaway: 38025
launched (try 1)
## input steps
input tool: axe v2.4.1-dirty
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot welcome
tap 74% 66%
shot after-vpn-pick
swipe 90%,50% -> 10%,50%
shot page-2
swipe 90%,50% -> 10%,50%
shot page-3
tap 88% 95%
shot home
shot later
memory in-app:
  pid 38025 8BB0E7E6-B724-44E2-B03E-2E49B6A3E0AC/AdAway.app/AdAway : AdAway [38025]: 64-bit Footprint: 129 MB (4096 bytes per page)
vpnlog:
  vpn: the iPhone Simulator runs no VPNs: the VPN service runs in the app, with a test flow for iOS's side
  vpn: establish {"session":"AdAway","mtu":0,"blocking":true,"addresses":["192.0.2.1/24"],"routes":["192.0.2.2/32"],"excluded":[],"dns":["192.0.2.2"],"searchDomains":[]}
  vpn: tunnel up in 3 ms
  vpn: test: DNS example.com answered in 53 ms (rcode 0, 2 answers)
  vpn: test: DNS doubleclick.net answered in 53 ms (rcode 0, 0 answers)
  vpn: test: 200 of 200 DNS queries at once answered in 238 ms
  vpn: test: 0 of 2000 pings (1400 bytes) answered in 10120 ms: 0.0 MB/s through the app's tunnel
  vpn: moved 2202 packets in (2745 KB), 202 out (206 KB), 0 dropped, in 12 s
  vpn: test: done
after the steps: still running
fps: median 13, p10 13, best 13 over 1 seconds of motion (69 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 60s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:23: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:37: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x6 similar]
sim-console.log:471: I/PropertiesLoader: [org/pcap4j/pcap4j.properties] Could not get value by org.pcap4j.dlt.raw, use default value: 12   [x2 similar]
sim-console.log:472: I/PropertiesLoader: [org/pcap4j/pcap4j.properties] Could not get value by org.pcap4j.af.inet, use default value: 2   [x2 similar]
sim-console.log:473: I/PropertiesLoader: [org/pcap4j/pcap4j.properties] Could not get value by org.pcap4j.af.inet6, use default value: 23   [x2 similar]
sim-console.log:474: I/PropertiesLoader: [org/pcap4j/pcap4j.properties] Could not get value by org.pcap4j.af.packet, use default value: 17   [x2 similar]
sim-console.log:475: I/PropertiesLoader: [org/pcap4j/pcap4j.properties] Could not get value by org.pcap4j.af.link, use default value: 18   [x2 similar]
sim-console.log:477: I/PropertiesLoader: [org/pcap4j/packet/packet.properties] Could not get value by org.pcap4j.packet.udpV4.calcChecksumAtBuild, use default value: true   [x2 similar]
sim-console.log:478: I/PropertiesLoader: [org/pcap4j/packet/packet.properties] Could not get value by org.pcap4j.packet.ipV4.calcChecksumAtBuild, use default value: true   [x2 similar]
sim-applog.log:27: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:149: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:150: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:151: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:267: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
## smoothness (perf probe)
perf: before main(): launch command to process start 14 s, process start to main() 3.6 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image AppCompatImageView#7f09014d -> icon_round.png
perf: image AppCompatImageView#7f090075 -> baseline_block_24.png
perf: image AppCompatImageView#7f090056 -> baseline_check_24.png
perf: image AppCompatImageView#7f0901cf -> baseline_compare_arrows_24.png
perf: image AppCompatImageView#7f090224 -> ic_collections_bookmark_24dp.png
perf: image AppCompatImageView#7f09008e -> ic_sync_24dp.png
perf: image AppCompatImageView#7f090289 -> ic_get_app_24dp.png
perf: image AppCompatImageView#7f09010e -> ic_outline_rule_24.png
perf: image AppCompatImageView#7f0901c6 -> ic_help_24dp.png
perf: image AppCompatImageView#7f090248 -> baseline_favorite_24.png
perf: image AppCompatImageButton#ffffffff -> ic_menu_24dp.png
perf: image FloatingActionButton#7f0900ea -> ic_pause_24dp.png
perf: flat views 32, turned real: children 2, touches 3, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 18884 ms after launch, 1712 ms after main()
perf: startup (ms after main): app delegate 83, didFinishLaunching 119, native libraries 174, droid start 450, Application made 452, providers 488, Application.onCreate 1236, window 1290, HomeActivity.onCreate 1692, first frame 1712
perf: stall 225 ms = app code (taps, posts) 158 ms (inflating 120 ms, 2 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 6 ms (1 views), other 58 ms
perf:   by view class (own ms x calls): ConstraintLayout 26 ms (create 24.2 x2, attach 1.9 x2); BottomAppBar 17 ms (create 17.0 x1, attach 0.1 x1); MaterialTextView 14 ms (create 11.5 x15, attach 2.7 x15); NavigationView 12 ms (create 12.3 x1, attach 0.3 x1); AppCompatImageView 8 ms (create 2.3 x10, attach 6.6 x10); FloatingActionButton 7 ms (create 6.5 x1, attach 0.8 x1); LinearProgressIndicator 4 ms (create 4.3 x1, attach 0.3 x1); CardView 4 ms (create 2.4 x13, attach 2.0 x13)
perf: warmed the main font in 86 ms (background, from main())
perf: image AppCompatImageView#7f09014d -> icon_round.png
perf: image AppCompatImageView#7f090075 -> baseline_block_24.png
perf: image AppCompatImageView#7f090056 -> baseline_check_24.png
perf: image AppCompatImageView#7f0901cf -> baseline_compare_arrows_24.png
perf: image AppCompatImageView#7f090224 -> ic_collections_bookmark_24dp.png
perf: image AppCompatImageView#7f09008e -> ic_sync_24dp.png
perf: image AppCompatImageView#7f090289 -> ic_get_app_24dp.png
perf: image AppCompatImageView#7f09010e -> ic_outline_rule_24.png
perf: image AppCompatImageView#7f0901c6 -> ic_help_24dp.png
perf: image AppCompatImageView#7f090248 -> baseline_favorite_24.png
perf: image AppCompatImageButton#ffffffff -> ic_menu_24dp.png
perf: image FloatingActionButton#7f0900ea -> ic_pause_24dp.png
perf: stall 199 ms = app code (taps, posts) 181 ms (inflating 125 ms, 2 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 12 ms (1 views), other 4 ms
perf:   by view class (own ms x calls): AppCompatImageView 97 ms (create 1.8 x10, attach 95.8 x10); MaterialTextView 11 ms (create 6.2 x15, attach 4.8 x15); CardView 3 ms (create 1.7 x13, attach 2.1 x13); BottomAppBar 3 ms (create 3.0 x1, attach 0.0 x1); FloatingActionButton 2 ms (create 1.5 x1, attach 0.5 x1); NavigationView 1 ms (create 1.6 x1, attach 0.2 x1)
perf: first text measure on the main thread 2 ms
perf: image AppCompatImageView#7f09010a -> icon.png
perf: image AppCompatImageView#7f0901e3 -> ic_superuser_24dp.png
perf: image AppCompatImageView#7f0901dd -> ic_add_circle_outline_24dp.png
perf: image AppCompatImageView#7f0901de -> ic_add_circle_outline_24dp.png
perf: image AppCompatImageView#7f0901df -> ic_remove_circle_outline_24dp.png
perf: image AppCompatImageView#7f0902a2 -> ic_vpn_key_24dp.png
perf: image AppCompatImageView#7f0902a0 -> ic_remove_circle_outline_24dp.png
perf: image AppCompatImageView#7f09029c -> ic_remove_circle_outline_24dp.png
perf: image AppCompatImageView#7f09029d -> ic_add_circle_outline_24dp.png
perf: stall 116 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 66 ms (20 views), other 49 ms
perf: 16 frames, main thread stalls 4 over 16.7 ms, 3 over 50 ms, longest 225.4 ms, runtime work 444 us avg, 1026 us max | so far 1 s drawing, 4 stalls, 3 over 50 ms, longest 225.4 ms, work max 1026 us
perf: stall 102 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 102 ms
perf: warmed 76 view classes in 682 ms (background)
perf: text input warmed in 27 ms
perf: warmed fallback fonts in 2319 ms (background), each ms: 1075 136 165 100 9 26 0 8 1 12 21 218 10 26 120 0 12 0
perf: startup at 15 s (ms after main): app delegate 83, didFinishLaunching 119, native libraries 174, droid start 450, Application made 452, providers 488, Application.onCreate 1236, window 1290, HomeActivity.onCreate 1692, HomeActivity resumed 1894, HomeActivity.onCreate 1894, WelcomeActivity resumed 1936, WelcomeActivity.onCreate 1936, text input warmed 6434
perf: stall 566 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 566 ms
perf: stall 323 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 323 ms
perf: stall 106 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 106 ms
perf: stall 66 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 66 ms
perf: touch on androidx.cardview.widget.CardView, which has no touch handler
perf: stall 153 ms = app code (taps, posts) 133 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (2 views), other 19 ms
perf: flat views 90, turned real: children 7, touches 8, fade or turn 1, moving 0, overlap 0, used directly 0
perf: tap to frame 148.2 ms (Welcome to AdAway!)
perf: 19 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.2 ms, runtime work 210 us avg, 3066 us max | so far 2 s drawing, 29 stalls, 9 over 50 ms, longest 225.4 ms, work max 3066 us
perf: stall 105 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 105 ms
perf: stall 101 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 101 ms
perf: touch on androidx.cardview.widget.CardView, which has no touch handler
perf: tap redrew nothing in the runtime within 300 ms (Welcome to AdAway!: a native control, or nothing to change)
perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
perf: stall 70 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 70 ms
perf: stall 61 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 61 ms
perf: touch on androidx.cardview.widget.CardView, which has no touch handler
perf: stall 94 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 94 ms
perf: tap redrew nothing in the runtime within 300 ms (Welcome to AdAway!: a native control, or nothing to change)
perf: stall 62 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 62 ms
perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
perf: touch on com.google.android.material.button.MaterialButton, which has no touch handler
perf: image AppCompatImageView#7f09024f -> baseline_check_24.png
perf: image AppCompatImageView#7f0900e4 -> ic_cloud_off_24dp.png
perf: image AppCompatImageView#7f0901d6 -> ic_sync_24dp.png
perf: image AppCompatImageView#7f09010a -> baseline_favorite_24.png
perf: image image -> paypal.png
perf: image image -> ic_github_32dp.png
perf: flat views 107, turned real: children 11, touches 12, fade or turn 1, moving 0, overlap 0, used directly 0
perf: tap to frame 55.6 ms (Next)
## last lines of the app's output
2026-12-30 03:25:25.284 AdAway[38025:100611] perf: 21 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 125 us avg, 172 us max | so far 86 s drawing, 185 stalls, 36 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:25:27.292 AdAway[38025:100611] perf: 41 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 119 us avg, 173 us max | so far 87 s drawing, 185 stalls, 36 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:25:28.294 AdAway[38025:100611] perf: 3 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 117 us avg, 127 us max | so far 88 s drawing, 185 stalls, 36 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:25:30.296 AdAway[38025:100611] perf: 41 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 37.5 ms, runtime work 191 us avg, 1970 us max | so far 89 s drawing, 187 stalls, 36 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:25:32.304 AdAway[38025:100611] perf: 14 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 172 us avg, 366 us max | so far 90 s drawing, 187 stalls, 36 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:25:33.305 AdAway[38025:100611] perf: 29 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 25.8 ms, runtime work 286 us avg, 1549 us max | so far 91 s drawing, 188 stalls, 36 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:25:33.746 AdAway[38025:100611] perf: stall 62 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 62 ms
2026-12-30 03:25:33.801 AdAway[38025:100611] perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 55 ms
2026-12-30 03:25:33.962 AdAway[38025:100611] perf: stall 61 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 61 ms
2026-12-30 03:25:35.319 AdAway[38025:100611] perf: 31 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 17.3 ms, runtime work 566 us avg, 11827 us max | so far 92 s drawing, 196 stalls, 39 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:25:36.323 AdAway[38025:100611] perf: 12 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 138 us avg, 212 us max | so far 93 s drawing, 196 stalls, 39 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:25:38.328 AdAway[38025:100611] perf: 43 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 140 us avg, 238 us max | so far 94 s drawing, 196 stalls, 39 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:25:40.337 AdAway[38025:100611] perf: 6 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.1 ms, runtime work 167 us avg, 237 us max | so far 95 s drawing, 196 stalls, 39 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:25:41.340 AdAway[38025:100611] perf: 37 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.0 ms, runtime work 197 us avg, 660 us max | so far 96 s drawing, 196 stalls, 39 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:25:43.344 AdAway[38025:100611] perf: 24 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 124 us avg, 163 us max | so far 97 s drawing, 196 stalls, 39 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:25:44.352 AdAway[38025:100611] perf: 20 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.1 ms, runtime work 104 us avg, 135 us max | so far 98 s drawing, 197 stalls, 39 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:25:46.355 AdAway[38025:100611] perf: 41 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.8 ms, runtime work 174 us avg, 981 us max | so far 99 s drawing, 198 stalls, 39 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:25:47.359 AdAway[38025:100611] perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 121 us avg, 138 us max | so far 100 s drawing, 198 stalls, 39 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:25:49.364 AdAway[38025:100611] perf: 44 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.4 ms, runtime work 114 us avg, 176 us max | so far 101 s drawing, 198 stalls, 39 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:25:51.370 AdAway[38025:100611] perf: 14 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 29.0 ms, runtime work 171 us avg, 514 us max | so far 102 s drawing, 199 stalls, 39 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:25:52.373 AdAway[38025:100611] perf: 28 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 287 us avg, 2154 us max | so far 103 s drawing, 199 stalls, 39 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:25:53.036 AdAway[38025:100611] perf: stall 74 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 74 ms
2026-12-30 03:25:54.374 AdAway[38025:100611] perf: 32 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 233 us avg, 1037 us max | so far 104 s drawing, 202 stalls, 40 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:25:55.375 AdAway[38025:100611] perf: 11 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 120 us avg, 178 us max | so far 105 s drawing, 202 stalls, 40 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:25:57.376 AdAway[38025:100611] perf: 42 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.4 ms, runtime work 462 us avg, 9267 us max | so far 106 s drawing, 203 stalls, 40 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:25:59.379 AdAway[38025:100611] perf: 6 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 115 us avg, 201 us max | so far 107 s drawing, 203 stalls, 40 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:26:00.382 AdAway[38025:100611] perf: 38 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 152 us avg, 367 us max | so far 108 s drawing, 203 stalls, 40 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:26:02.385 AdAway[38025:100611] perf: 24 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 110 us avg, 144 us max | so far 109 s drawing, 203 stalls, 40 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:26:03.388 AdAway[38025:100611] perf: 20 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 107 us avg, 132 us max | so far 110 s drawing, 203 stalls, 40 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:26:05.394 AdAway[38025:100611] perf: 40 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.9 ms, runtime work 172 us avg, 503 us max | so far 111 s drawing, 203 stalls, 40 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:26:06.396 AdAway[38025:100611] perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 114 us avg, 136 us max | so far 112 s drawing, 203 stalls, 40 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:26:08.401 AdAway[38025:100611] perf: 43 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 118 us avg, 212 us max | so far 113 s drawing, 203 stalls, 40 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:26:10.405 AdAway[38025:100611] perf: 15 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 117 us avg, 151 us max | so far 114 s drawing, 203 stalls, 40 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:26:11.405 AdAway[38025:100611] perf: 28 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 120 us avg, 198 us max | so far 115 s drawing, 203 stalls, 40 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:26:13.418 AdAway[38025:100611] perf: 29 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.1 ms, runtime work 826 us avg, 5648 us max | so far 116 s drawing, 203 stalls, 40 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:26:14.429 AdAway[38025:100611] perf: 11 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 21.1 ms, runtime work 798 us avg, 4038 us max | so far 117 s drawing, 205 stalls, 40 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:26:14.991 AdAway[38025:100611] perf: stall 126 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 126 ms
2026-12-30 03:26:16.425 AdAway[38025:100611] perf: 43 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.8 ms, runtime work 143 us avg, 305 us max | so far 118 s drawing, 207 stalls, 41 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:26:18.427 AdAway[38025:100611] perf: 6 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 103 us avg, 142 us max | so far 119 s drawing, 207 stalls, 41 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:26:19.430 AdAway[38025:100611] perf: 37 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 115 us avg, 188 us max | so far 120 s drawing, 207 stalls, 41 over 50 ms, longest 302.5 ms, work max 48448 us
## app's system log (last lines, full in sim-applog.log)
2026-12-30 03:25:44.352 Df AdAway[38025:18903] perf: 20 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.1 ms, runtime work 104 us avg, 135 us max | so far 98 s drawing, 197 stalls, 39 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:25:46.355 Df AdAway[38025:18903] perf: 41 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.8 ms, runtime work 174 us avg, 981 us max | so far 99 s drawing, 198 stalls, 39 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:25:47.359 Df AdAway[38025:18903] perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 121 us avg, 138 us max | so far 100 s drawing, 198 stalls, 39 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:25:49.364 Df AdAway[38025:18903] perf: 44 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.4 ms, runtime work 114 us avg, 176 us max | so far 101 s drawing, 198 stalls, 39 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:25:51.370 Df AdAway[38025:18903] perf: 14 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 29.0 ms, runtime work 171 us avg, 514 us max | so far 102 s drawing, 199 stalls, 39 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:25:52.373 Df AdAway[38025:18903] perf: 28 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 287 us avg, 2154 us max | so far 103 s drawing, 199 stalls, 39 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:25:53.035 Df AdAway[38025:18903] perf: stall 74 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 74 ms
2026-12-30 03:25:54.374 Df AdAway[38025:18903] perf: 32 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 233 us avg, 1037 us max | so far 104 s drawing, 202 stalls, 40 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:25:55.374 Df AdAway[38025:18903] perf: 11 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 120 us avg, 178 us max | so far 105 s drawing, 202 stalls, 40 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:25:57.376 Df AdAway[38025:18903] perf: 42 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.4 ms, runtime work 462 us avg, 9267 us max | so far 106 s drawing, 203 stalls, 40 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:25:59.379 Df AdAway[38025:18903] perf: 6 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 115 us avg, 201 us max | so far 107 s drawing, 203 stalls, 40 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:26:00.382 Df AdAway[38025:18903] perf: 38 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 152 us avg, 367 us max | so far 108 s drawing, 203 stalls, 40 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:26:02.385 Df AdAway[38025:18903] perf: 24 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 110 us avg, 144 us max | so far 109 s drawing, 203 stalls, 40 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:26:03.388 Df AdAway[38025:18903] perf: 20 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 107 us avg, 132 us max | so far 110 s drawing, 203 stalls, 40 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:26:05.394 Df AdAway[38025:18903] perf: 40 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.9 ms, runtime work 172 us avg, 503 us max | so far 111 s drawing, 203 stalls, 40 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:26:06.396 Df AdAway[38025:18903] perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 114 us avg, 136 us max | so far 112 s drawing, 203 stalls, 40 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:26:08.401 Df AdAway[38025:18903] perf: 43 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 118 us avg, 212 us max | so far 113 s drawing, 203 stalls, 40 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:26:10.405 Df AdAway[38025:18903] perf: 15 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 117 us avg, 151 us max | so far 114 s drawing, 203 stalls, 40 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:26:11.405 Df AdAway[38025:18903] perf: 28 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 120 us avg, 198 us max | so far 115 s drawing, 203 stalls, 40 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:26:13.417 Df AdAway[38025:18903] perf: 29 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.1 ms, runtime work 826 us avg, 5648 us max | so far 116 s drawing, 203 stalls, 40 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:26:14.428 Df AdAway[38025:18903] perf: 11 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 21.1 ms, runtime work 798 us avg, 4038 us max | so far 117 s drawing, 205 stalls, 40 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:26:14.991 Df AdAway[38025:18903] perf: stall 126 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 126 ms
2026-12-30 03:26:16.425 Df AdAway[38025:18903] perf: 43 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.8 ms, runtime work 143 us avg, 305 us max | so far 118 s drawing, 207 stalls, 41 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:26:18.427 Df AdAway[38025:18903] perf: 6 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 103 us avg, 142 us max | so far 119 s drawing, 207 stalls, 41 over 50 ms, longest 302.5 ms, work max 48448 us
2026-12-30 03:26:19.430 Df AdAway[38025:18903] perf: 37 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 115 us avg, 188 us max | so far 120 s drawing, 207 stalls, 41 over 50 ms, longest 302.5 ms, work max 48448 us
## where the time went
+0s start
+11s signed
+296s booted, home screen up
+325s installed
+345s launched
+442s watched 60s
+442s input tool ready
+692s steps done
+719s recording turned into GIF and contact sheet
+728s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+3s] AXe ready: v2.4.1-dirty
[+18s] Pillow ready
[+44s] frames.swift compiled
[+51s] fps.swift compiled
[+51s] all ready
