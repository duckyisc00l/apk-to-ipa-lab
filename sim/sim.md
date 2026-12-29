SUMMARY: PASS. launched, still running, crash reports 0, steps 1 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.personaldnsfilter (PersonalDNSfilter)
simulator: iPhone SE E72ADCE3-924A-4B15-95BB-653A8DB412F5
Mach-O 64-bit executable x86_64
com.duckyisc00l.personaldnsfilter: 25153
launched (try 1)
## input steps
input tool: axe v2.4.1-dirty
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot first-start
memory in-app:
  pid 25153 AF04A4B8-153B-4547-B9FA-6C2F619122D2/PersonalDNSfilter.app/PersonalDNSfilt : PersonalDNSfilter [25153]: 64-bit Footprint: 82 MB (4096 bytes per page)
relaunch 
shot second-start
memory second-start:
  pid 31235 AF04A4B8-153B-4547-B9FA-6C2F619122D2/PersonalDNSfilter.app/PersonalDNSfilt : PersonalDNSfilter [31235]: 64-bit Footprint: 74 MB (4096 bytes per page)
vpnlog:
  vpn: the iPhone Simulator runs no VPNs: the VPN service runs in the app, with a test flow for iOS's side
  vpn: establish {"session":"personalDNSFilter","mtu":3000,"blocking":true,"addresses":["10.0.2.15/24","fdc8:1095:91e1:aaaa:aaaa:aaaa:aaaa:aaa2/48"],"routes":["10.10.10.10/32","fdc8:1095:91e1:aaaa:aaaa:aaaa:aaaa:aaa1/128"],"excluded":[],"dns":["10.10.10.10","fdc8:1095:91e1:aaaa:aaaa:aaaa:aaaa:aaa1"],"searchDomains":[]}
  vpn: tunnel up in 5 ms
  vpn: test: DNS example.com answered in 27 ms (rcode 0, 2 answers)
  vpn: test: DNS doubleclick.net answered in 33 ms (rcode 0, 6 answers)
  vpn: test: 200 of 200 DNS queries at once answered in 384 ms
  vpn: test: 0 of 2000 pings (1400 bytes) answered in 10115 ms: 0.0 MB/s through the app's tunnel
  vpn: moved 2202 packets in (2745 KB), 202 out (17 KB), 0 dropped, in 13 s
  vpn: test: done
  vpn: the iPhone Simulator runs no VPNs: the VPN service runs in the app, with a test flow for iOS's side
  vpn: establish {"session":"personalDNSFilter","mtu":3000,"blocking":true,"addresses":["10.0.2.15/24","fdc8:1095:91e1:aaaa:aaaa:aaaa:aaaa:aaa2/48"],"routes":["10.10.10.10/32","fdc8:1095:91e1:aaaa:aaaa:aaaa:aaaa:aaa1/128"],"excluded":[],"dns":["10.10.10.10","fdc8:1095:91e1:aaaa:aaaa:aaaa:aaaa:aaa1"],"searchDomains":[]}
  vpn: tunnel up in 6 ms
  vpn: test: DNS example.com answered in 27 ms (rcode 0, 2 answers)
  vpn: test: DNS doubleclick.net answered in 5 ms (rcode 0, 1 answers)
  vpn: test: 200 of 200 DNS queries at once answered in 342 ms
  vpn: test: 0 of 2000 pings (1400 bytes) answered in 10156 ms: 0.0 MB/s through the app's tunnel
  vpn: moved 2202 packets in (2745 KB), 202 out (17 KB), 0 dropped, in 13 s
  vpn: test: done
after the steps: still running
fps: median 8, p10 3, best 8 over 2 seconds of motion (118 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 20s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:18: droid-missing: VPN for some apps only (addAllowedApplication): an iPhone VPN covers every app unless the phone is managed (MDM)   [x3 similar]
sim-console.log:21: droid-missing: android.service.quicksettings.TileService.requestListeningState()   [x3 similar]
sim-applog.log:29: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d   [x2 similar]
sim-applog.log:132: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"   [x2 similar]
sim-applog.log:133: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"   [x2 similar]
sim-applog.log:142: [com.apple.network.libinfo:si_destination_compare] send failed: Invalid argument   [x6 similar]
sim-applog.log:145: [com.apple.network.libinfo:si_destination_compare] send failed: No route to host   [x4 similar]
sim-applog.log:544: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:597: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
## smoothness (perf probe)
perf: before main(): launch command to process start 21 s, process start to main() 3.5 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image image -> remote_icon_outline.png
perf: first text measure on the main thread 0 ms
perf: image image -> edit_pen.png
perf: image image -> help.png
perf: image image -> done.png
perf: warmed the main font in 696 ms (background, from main())
perf: flat views 31, turned real: children 3, touches 5, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 26579 ms after launch, 1937 ms after main()
perf: startup (ms after main): app delegate 206, didFinishLaunching 243, native libraries 316, droid start 1064, Application made 1065, providers 1065, Application.onCreate 1134, window 1154, DNSProxyActivity resumed 1666, DNSProxyActivity.onCreate 1666, first frame 1937
perf: stall 588 ms = app code (taps, posts) 347 ms (inflating 65 ms, 3 layouts), frame pass 0 ms (measure+layout 22 ms), drawing 194 ms (64 views), other 46 ms
perf:   by view class (own ms x calls): TextView 28 ms (measure 9.9 x18, layout 0.7 x6, create 4.0 x20, attach 13.3 x20); Button 12 ms (measure 0.4 x12, layout 1.3 x6, create 8.1 x15, attach 2.8 x15); EditText 12 ms (measure 7.3 x2, layout 0.0 x1, create 0.9 x7, attach 3.8 x7); ScrollView 10 ms (measure 0.0 x4, layout 0.3 x2, create 0.4 x7, attach 9.3 x7); LinearLayout 9 ms (measure 0.2 x22, layout 1.2 x10, create 0.5 x16, attach 7.0 x16); PaddedCheckBox 5 ms (measure 0.2 x10, layout 0.0 x4, create 1.7 x15, attach 3.6 x15); HorizontalScrollView 1 ms (create 0.2 x3, attach 1.6 x3); TableLayout 1 ms (create 0.3 x1, attach 0.7 x1)
perf: 26 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 588.6 ms, runtime work 258 us avg, 1975 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 588.6 ms, work max 1975 us
perf: warmed 17 view classes in 2 ms (background)
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.9 ms, runtime work 134 us avg, 2267 us max | so far 2 s drawing, 1 stalls, 1 over 50 ms, longest 588.6 ms, work max 2267 us
perf: main thread busy 703 ms, at: NSAttributedStringExtensions.$m$size < NSAttributedStringExtensions.getSize < NSAttributedString.getSize:323 < CgCanvas.width:230 < IosBackend$11.width:185 < Painter.wrap:145 < Painter.measure0:200 < Painter.measure:190 < IosBackend.measureText:184 < TextView.lab$measure:469 < TextView.onMeasure:667 < View.measure:799 < ScrollView.onMeasure:25 < View.measure:799 < ViewGroup.measureChildWithMargins:327 < LinearLayout.measureVertical:91 < LinearLayout.onMeasure:75 < View.measure:799 < LinearLayout.measureVertical:111 < LinearLayout.onMeasure:75 < View.measure:799 < ViewGroup.measureChildWithMargins:327 < FrameLayout.onMeasure:50 < View.measure:799 < LinearLayout.measureVertical:111 < LinearLayout.onMeasure:75 < View.measure:799 < ViewGroup.measureChildWithMargins:327
perf: main thread busy 26423 ms, at: NSAttributedStringExtensions.$m$size < NSAttributedStringExtensions.getSize < NSAttributedString.getSize:323 < CgCanvas.width:230 < IosBackend$11.width:185 < Painter.wrap:145 < Painter.measure0:200 < Painter.measure:190 < IosBackend.measureText:184 < TextView.lab$measure:469 < TextView.onMeasure:667 < View.measure:799 < ScrollView.onMeasure:25 < View.measure:799 < ViewGroup.measureChildWithMargins:327 < LinearLayout.measureVertical:91 < LinearLayout.onMeasure:75 < View.measure:799 < LinearLayout.measureVertical:111 < LinearLayout.onMeasure:75 < View.measure:799 < ViewGroup.measureChildWithMargins:327 < FrameLayout.onMeasure:50 < View.measure:799 < LinearLayout.measureVertical:111 < LinearLayout.onMeasure:75 < View.measure:799 < ViewGroup.measureChildWithMargins:327
perf: main thread busy 33696 ms, at: NSAttributedStringExtensions.$m$size < NSAttributedStringExtensions.getSize < NSAttributedString.getSize:323 < CgCanvas.width:230 < IosBackend$11.width:185 < Painter.wrap:145 < Painter.measure0:200 < Painter.measure:190 < IosBackend.measureText:184 < TextView.lab$measure:469 < TextView.onMeasure:667 < View.measure:799 < ScrollView.onMeasure:25 < View.measure:799 < ViewGroup.measureChildWithMargins:327 < LinearLayout.measureVertical:91 < LinearLayout.onMeasure:75 < View.measure:799 < LinearLayout.measureVertical:111 < LinearLayout.onMeasure:75 < View.measure:799 < ViewGroup.measureChildWithMargins:327 < FrameLayout.onMeasure:50 < View.measure:799 < LinearLayout.measureVertical:111 < LinearLayout.onMeasure:75 < View.measure:799 < ViewGroup.measureChildWithMargins:327
perf: startup at 15 s (ms after main): app delegate 206, didFinishLaunching 243, native libraries 316, droid start 1064, Application made 1065, providers 1065, Application.onCreate 1134, window 1154, DNSProxyActivity resumed 1666, DNSProxyActivity.onCreate 1666
perf: stall 36076 ms = app code (taps, posts) 36072 ms (inflating 0 ms, 0 layouts), frame pass 36071 ms (measure+layout 36071 ms), drawing 0 ms (0 views), other 0 ms
perf:   by view class (own ms x calls): EditText 36072 ms (measure 36072.6 x3, layout 0.0 x3); TextView 1 ms (measure 1.4 x7, layout 0.0 x4)
perf: 20 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 36076.8 ms, runtime work 1803722 us avg, 36071984 us max | so far 3 s drawing, 3 stalls, 2 over 50 ms, longest 36076.8 ms, work max 36071984 us
perf: 8 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 34.3 ms, runtime work 154 us avg, 606 us max | so far 4 s drawing, 6 stalls, 2 over 50 ms, longest 36076.8 ms, work max 36071984 us
perf: 6 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.3 ms, runtime work 87 us avg, 145 us max | so far 5 s drawing, 6 stalls, 2 over 50 ms, longest 36076.8 ms, work max 36071984 us
perf: text input warmed in 673 ms
perf: stall 678 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 678 ms
perf: 4 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 678.2 ms, runtime work 130 us avg, 197 us max | so far 6 s drawing, 7 stalls, 3 over 50 ms, longest 36076.8 ms, work max 36071984 us
perf: stall 89 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 89 ms
perf: 4 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 89.9 ms, runtime work 93 us avg, 134 us max | so far 7 s drawing, 8 stalls, 4 over 50 ms, longest 36076.8 ms, work max 36071984 us
perf: 7 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.5 ms, runtime work 114 us avg, 247 us max | so far 8 s drawing, 8 stalls, 4 over 50 ms, longest 36076.8 ms, work max 36071984 us
perf: 9 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 36.8 ms, runtime work 313 us avg, 908 us max | so far 9 s drawing, 9 stalls, 4 over 50 ms, longest 36076.8 ms, work max 36071984 us
perf: stall 83 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 83 ms
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 92 us avg, 92 us max | so far 10 s drawing, 13 stalls, 5 over 50 ms, longest 36076.8 ms, work max 36071984 us
perf: stall 298 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 298 ms
perf: warmed fallback fonts in 72482 ms (background), each ms: 57644 355 42 24 7 108 4 1 3 22 8 3 8 9 3 452 13404 0
perf: main thread busy 747 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:119
perf: main thread busy 1557 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:119
perf: main thread busy 2282 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:119
perf: main thread busy 3066 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:119
perf: main thread busy 3877 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:119
perf: main thread busy 4884 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:119
perf: stall 9214 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 9214 ms
perf: stall 224 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 224 ms
perf: stall 68 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 68 ms
perf: stall 76 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 76 ms
perf: stall 248 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 248 ms
perf: main thread busy 779 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:119
perf: stall 1070 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1070 ms
perf: stall 65 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 65 ms
perf: stall 63 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 63 ms
perf: stall 54 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 54 ms
perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
perf: stall 72 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 72 ms
perf: stall 63 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 63 ms
## last lines of the app's output
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1036)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1097)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:587)
    at java.lang.Thread.run(Thread.java:837)
2026-12-29 23:09:02.646 PersonalDNSfilter[25153:72823] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:442)
    at lab.droid.ios.Main.main(Main.java:119)
2026-12-29 23:09:02.646 PersonalDNSfilter[25153:72823] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:364)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:231)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:208)
    at java.lang.Thread.run(Thread.java:837)
2026-12-29 23:09:02.647 PersonalDNSfilter[25153:72823] droid-thread: Thread-13 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:401)
    at dnsfilter.DNSFilterManager$AutoFilterUpdater.waitUntilNextFilterReload(Unknown Source)
    at dnsfilter.DNSFilterManager$AutoFilterUpdater.run(Unknown Source)
    at java.lang.Thread.run(Thread.java:837)
2026-12-29 23:09:02.686 PersonalDNSfilter[25153:72814] perf: warmed fallback fonts in 72482 ms (background), each ms: 57644 355 42 24 7 108 4 1 3 22 8 3 8 9 3 452 13404 0
2026-12-29 23:09:11.673 PersonalDNSfilter[25153:72819] perf: main thread busy 747 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:119
2026-12-29 23:09:11.896 PersonalDNSfilter[25153:72819] perf: main thread busy 1557 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:119
2026-12-29 23:09:12.783 PersonalDNSfilter[25153:72819] perf: main thread busy 2282 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:119
2026-12-29 23:09:13.996 PersonalDNSfilter[25153:72819] perf: main thread busy 3066 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:119
2026-12-29 23:09:15.003 PersonalDNSfilter[25153:72819] perf: main thread busy 3877 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:119
2026-12-29 23:09:16.639 PersonalDNSfilter[25153:72819] perf: main thread busy 4884 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:119
2026-12-29 23:09:19.437 PersonalDNSfilter[25153:72693] perf: stall 9214 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 9214 ms
2026-12-29 23:09:19.662 PersonalDNSfilter[25153:72693] perf: stall 224 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 224 ms
2026-12-29 23:09:22.045 PersonalDNSfilter[25153:72693] perf: stall 68 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 68 ms
2026-12-29 23:09:23.569 PersonalDNSfilter[25153:72693] perf: stall 76 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 76 ms
2026-12-29 23:09:24.618 PersonalDNSfilter[25153:72693] perf: stall 248 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 248 ms
2026-12-29 23:09:26.605 PersonalDNSfilter[25153:72819] perf: main thread busy 779 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:119
2026-12-29 23:09:26.781 PersonalDNSfilter[25153:72693] perf: stall 1070 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1070 ms
2026-12-29 23:09:28.916 PersonalDNSfilter[25153:72693] perf: stall 65 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 65 ms
2026-12-29 23:09:30.546 PersonalDNSfilter[25153:72693] perf: stall 63 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 63 ms
2026-12-29 23:09:34.189 PersonalDNSfilter[25153:72693] perf: stall 54 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 54 ms
2026-12-29 23:09:38.922 PersonalDNSfilter[25153:72693] perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
2026-12-29 23:10:11.379 PersonalDNSfilter[25153:72693] perf: stall 72 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 72 ms
2026-12-29 23:11:05.986 PersonalDNSfilter[25153:72693] perf: stall 63 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 63 ms
## app's system log (last lines, full in sim-applog.log)
2026-12-29 23:12:10.901 Df PersonalDNSfilter[31235:15aa4] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:574)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:97)
    at java.lang.Thread.run(Thread.java:837)
2026-12-29 23:12:10.901 Df PersonalDNSfilter[31235:15aa4] droid-thread: Thread-20 RUNNABLE
    at libcore.io.Posix.readBytes(Native Method)
    at libcore.io.Posix.read(Posix.java:128)
    at libcore.io.BlockGuardOs.read(BlockGuardOs.java:149)
    at libcore.io.IoBridge.read(IoBridge.java:425)
    at java.io.FileInputStream.read(FileInputStream.java:179)
    at java.io.InputStream.read(InputStream.java:162)
    at dnsfilter.android.DNSFilterService$VPNRunner.run(Unknown Source)
    at java.lang.Thread.run(Thread.java:837)
2026-12-29 23:12:10.902 Df PersonalDNSfilter[31235:15aa4] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:364)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:131)
    at java.lang.Thread.run(Thread.java:837)
2026-12-29 23:12:10.902 Df PersonalDNSfilter[31235:15aa4] droid-thread: Thread-12 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:364)
    at util.FileLogger.run(Unknown Source)
    at java.lang.Thread.run(Thread.java:837)
## where the time went
+0s start
+9s signed
+332s booted, home screen up
+430s installed
+470s launched
+555s watched 20s
+555s input tool ready
+746s steps done
+786s recording turned into GIF and contact sheet
+801s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+5s] AXe ready: v2.4.1-dirty
[+21s] Pillow ready
[+47s] frames.swift compiled
[+54s] fps.swift compiled
[+54s] all ready
