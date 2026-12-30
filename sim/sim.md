SUMMARY: PASS. launched, still running, crash reports 0, steps 5 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.merge2048 (Merge2048)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.merge2048: 17395
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
area app: 402x874 points at 0,0
shot 0-menu
tap 62% 72.8% (try 3)
shot 1-board
swipe 50%,55% -> 15%,55% (try 2)
swipe 50%,40% -> 50%,75% (try 3)
swipe 30%,55% -> 85%,55% (input stopped part way: may have gone through)
swipe 50%,70% -> 50%,30% (try 3)
shot 2-moved
after the steps: still running
fps: median 20, p10 12, best 24 over 14 seconds of motion (377 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
memory over 3 min: 449 MB at the end, peak 493 MB (too short a run to see a trend)
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:85: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:99: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:167: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:174: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:175: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:352: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
sim-applog.log:353: (libCoreFSCache.dylib) fopen failed for data file: errno = 2 (No such file or directory)   [x2 similar]
sim-applog.log:457: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1461  Could not load preset file, invalid model/product name!
sim-applog.log:469: [com.apple.coreaudio:AQ]        LoudnessManager.mm:1755  ReadPListFile: unable to open stream for LoudnessManager plist
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 2.3 s (loading the program; ps gives whole seconds)
perf: probe on
## last lines of the app's output
2026-12-30 15:54:07.275 Merge2048[17395:53708] perf: probe on
2026-12-30 15:54:07.483 Merge2048[17395:53882] Loading class 'java.util.logging.ConsoleHandler' failed
2026-12-30 15:54:07.483 Merge2048[17395:53882] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
2026-12-30 15:54:07.500 Merge2048[17395:53882] netcheck: CertPathValidator PKIX ok (java.security.cert.CertPathValidator@10d12a50)
2026-12-30 15:54:07.502 Merge2048[17395:53882] netcheck: CertificateFactory X509 ok (java.security.cert.CertificateFactory@10d12630)
2026-12-30 15:54:07.681 Merge2048[17395:53882] netcheck: KeyStore AndroidCAStore ok (161 entries)
2026-12-30 15:54:07.686 Merge2048[17395:53882] netcheck: KeyStore BKS ok (0 entries)
2026-12-30 15:54:07.694 Merge2048[17395:53708] You've implemented -[<UIApplicationDelegate> application:didReceiveRemoteNotification:fetchCompletionHandler:], but you still need to add "remote-notification" to the list of your supported UIBackgroundModes in your Info.plist.
lx: 3 translated libraries started
lx: libc++_shared.so code at 0x102794000, data at 0x1086d4000
lx: libgodot_android.so code at 0x1028dc000, data at 0x1086ec000
lx: libhint_engine.so code at 0x106df8000, data at 0x108a84000
2026-12-30 15:54:07.853 Merge2048[17395:53882] netcheck: trust manager com.android.org.conscrypt.TrustManagerImpl issuers=161
2026-12-30 15:54:07.961 Merge2048[17395:53708] droid: data in this app's own folder
Initialize godot-rust (API v4.7.stable.official, runtime v4.7.2.stable.official, safeguards balanced)
## app's system log (last lines, full in sim-applog.log)
2026-12-30 15:56:59.175 Df Merge2048[17395:d1cc] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10fa38400>; contextId: 0x3A7C0CE
2026-12-30 15:56:59.206 Df Merge2048[17395:d1cc] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10f985200; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-30 15:56:59.206 Df Merge2048[17395:d1cc] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-30 15:56:59.206 Df Merge2048[17395:d1cc] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10fa38400>; contextId: 0x3A7C0CE
2026-12-30 15:56:59.358 Df Merge2048[17395:d1cc] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10f985200; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-30 15:56:59.358 Df Merge2048[17395:d1cc] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-30 15:56:59.358 Df Merge2048[17395:d1cc] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10fa38400>; contextId: 0x3A7C0CE
2026-12-30 15:56:59.466 Df Merge2048[17395:d1cc] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10f985200; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-30 15:56:59.466 Df Merge2048[17395:d1cc] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-30 15:56:59.466 Df Merge2048[17395:d1cc] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10fa38400>; contextId: 0x3A7C0CE
2026-12-30 15:56:59.592 Df Merge2048[17395:d1cc] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10f985200; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-30 15:56:59.592 Df Merge2048[17395:d1cc] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-30 15:56:59.592 Df Merge2048[17395:d1cc] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10fa38400>; contextId: 0x3A7C0CE
2026-12-30 15:56:59.612 Df Merge2048[17395:d1cc] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10f985200; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-30 15:56:59.612 Df Merge2048[17395:d1cc] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-30 15:56:59.612 Df Merge2048[17395:d1cc] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10fa38400>; contextId: 0x3A7C0CE
2026-12-30 15:56:59.650 Df Merge2048[17395:d1cc] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10f985200; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-30 15:56:59.650 Df Merge2048[17395:d1cc] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-30 15:56:59.650 Df Merge2048[17395:d1cc] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10fa38400>; contextId: 0x3A7C0CE
2026-12-30 15:56:59.724 Df Merge2048[17395:d1cc] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10f985200; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-30 15:56:59.839 Df Merge2048[17395:d1cc] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10f985200; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-30 15:56:59.840 Df Merge2048[17395:d1cc] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-30 15:56:59.840 Df Merge2048[17395:d1cc] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10fa38400>; contextId: 0x3A7C0CE
2026-12-30 15:57:00.140 Df Merge2048[17395:d1cc] perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
2026-12-30 15:57:00.141 Df Merge2048[17395:d1cc] perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
## where the time went
+0s start
+0s simulator booted by prep.sh
+2s signed
+2s booted, home screen up
+4s installed
+7s launched
+59s watched 45s
+59s input tool ready
+189s steps done
+215s recording turned into GIF and contact sheet
+220s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.4.1
[+11s] Pillow ready
[+28s] frames.swift compiled
[+31s] fps.swift compiled
[+39s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+231s] simulator booted
[+231s] all ready
