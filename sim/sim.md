SUMMARY: FAIL. launched, still running, crash reports 0, steps 20 ok / 2 failed, expects 1 passed / 0 failed

app: com.duckyisc00l.antennapod (AntennaPod)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.antennapod: 10379
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
serve fixtures/podcast on port 8765
trytap "Allow": not there
shot home
expect "Subscriptions": PASS
tapon "Queue" (at 47 94) FAILED: Error: The input was refused. No input was sent.
tapon "Inbox" (at 201 808) (try 6)
tapon "Subscriptions" (at 83 94) (try 7)
shot subscriptions
tapon "Home" (at 40 808)
tapon "Queue" (at 120 808) (try 7)
tapon "Inbox"
tapon "Subscriptions" (at 83 94) (try 2)
tapon "Add podcast"
ui add: AntennaPod | Add podcast | Back | Search podcast… | Vertical scroll bar, 1 page | 0% | Show suggestions | Suggestions by Apple Podcasts | Discover more » | Add podcast by RSS address | Add local folder | Search Apple Podcasts | Search fyyd | Search Podcast Index | Import podcast list (OPML) | Home | Queue | Inbox | Subscriptions | More
tapon "Add podcast by RSS address" (at 201 579)
ui rss: AntennaPod | Add podcast | Back | Search podcast… | Vertical scroll bar, 1 page | 0% | Show suggestions | Suggestions by Apple Podcasts | Discover more » | Add podcast by RSS address | Add local folder | Search Apple Podcasts | Search fyyd | Search Podcast Index | Import podcast list (OPML) | Home | Queue | Inbox | Subscriptions | More | RSS address | Cancel | Confirm
trytap "RSS address" (at 201 429) (try 4)
type "http://127.0.0.1:8765/feed.xml" (try 3)
tapon "Confirm"
shot feed
ui feed: AntennaPod | Horizontal scroll bar, 1 page | 0% | Back | Restore | Subscribe | Lab Test Cast | Lab | Description | A local feed for testing playback. | Episodes preview | Episode one: a tone | Dec 7 | · | 241 kB | 00:00:20
tapon "Subscribe"
shot subscribed
ui subscribed: AntennaPod | Horizontal scroll bar, 1 page | 0% | Back | Search | Subscribe | Restore | Show information | Filter | Show podcast settings | Lab Test Cast | Lab | Episode one: a tone | Dec 7 | · | 241 kB | 00:00:20 | Download | Home | Queue | Inbox | Subscriptions | More
trytap "Download" (at 366 321) (try 4)
shot downloaded
ui downloaded: AntennaPod | Horizontal scroll bar, 1 page | 0% | Back | Search | Subscribe | Restore | Show information | Filter | Show podcast settings | Lab Test Cast | Lab | Episode one: a tone | In the queue | · | Dec 7 | 241 kB | 00:00:20 | Play | Home | Queue | Inbox | Subscriptions | More
trytap "Play": not there
shot playing
ui playing: AntennaPod | Horizontal scroll bar, 1 page | 0% | Back | Search | Subscribe | Restore | Show information | Filter | Show podcast settings | Lab Test Cast | Lab | Episode one: a tone. Played | Dec 7 | · | 241 kB | Episode one: a tone | 00:00:20 | Play | Home | Queue | Inbox | Subscriptions | More
tapon "Home" (at 40 808)
tapon "Subscriptions" (at 323 485) (input stopped part way: may have gone through)
tapon "More" (at 361 808) FAILED: Error: The input was refused. No input was sent.
shot more
ui more: AntennaPod | Subscriptions | Back | Search | Horizontal scroll bar, 1 page | 0% | Lab Test Cast | Add podcast | Home | Queue | Inbox | More | Episodes | Downloads | Playback history | Favorites | Statistics | Customize navigation | Settings | Vertical scroll bar, 1 page
tapon "Downloads"
shot downloads
tapon "More" (at 361 808) (try 2)
tapon "Settings" (at 253 750)
shot settings
ui settings: AntennaPod | Settings | Navigate up | Search… | User interface | Appearance, subscriptions, lockscreen | Playback | Headphone controls, Skip intervals, Queue | Downloads | Update interval, Mobile data, Automatic download, Automatic  | Synchronization | Synchronize with other devices | Backup & restore | Move subscriptions and queue to another device | Notifications | Project | Documentation & support | User forum | Contribute | Report bug
swipe 50%,80% -> 50%,25% (try 2)
swipe 50%,25% -> 50%,80%
after the steps: still running
fps: median 13, p10 3, best 21 over 10 seconds of motion (376 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
## input errors (last lines)
Error: The input was refused. No input was sent.
✓ Tap at resolved tap point at (263.8333320617676, 458.8333444595337) completed successfully
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
✓ Tap at (361.0, 808.0) completed successfully
Error: The input was refused. No input was sent.
✓ Tap at (253.0, 750.0) completed successfully
Error: The input was refused. No input was sent.
RESULT: still running after 45s
memory over 12 min: 346 MB at the start, 190 MB after start-up, 252 MB at the end, peak 365 MB; growth +75.9 MB per 10 min after start-up (GROWING)
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-applog.log:9: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:87: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:95: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:186: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes
sim-applog.log:188: D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiverdroid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes
sim-applog.log:234: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:235: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:261: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-applog.log:264: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x8 similar]
sim-applog.log:380: droid-missing: android.view.Window.getNavigationBarDividerColor()
sim-applog.log:382: D/DBReader: Extracting Feedlistdroid-missing: android.view.Window.getNavigationBarDividerColor()
sim-applog.log:459: perf: image AppCompatImageView#7f0a023e -> ic_error.png   [x22 similar]
sim-applog.log:535: D/WM-Processor: WorkerWrapper could not be found for b3421a58-3ca1-49de-adb6-248442b48692   [x6 similar]
sim-applog.log:1718: W/Glide: Load failed for [] with dimensions [253x253]   [x24 similar]
sim-applog.log:1719: class com.bumptech.glide.load.engine.GlideException: Failed to load resource   [x24 similar]
sim-applog.log:1720: java.security.NoSuchAlgorithmException: SSLContext TLSv1.3 implementation not found	at org.apache.harmony.security.fortress.Engine.notFound(Engine.java:177)	at org.apache.harmony.security.fortress.Engine.getInstance(Engine.java:917541)	at javax.net.ssl.SSLContext.getInstance(SSLContext.java)	at de.danoeh.antennapod.net.ssl.AntennaPodSslSocketFactory.<init>(Unknown Source)	at de.danoeh.antennapod.n
sim-applog.log:1723: W/Glide: Load failed for [] with dimensions [253x253]class com.bumptech.glide.load.engine.GlideException: Failed to load resource   [x22 similar]
sim-applog.log:1765: perf: image CheckableImageButton#7f0a0435 -> mtrl_ic_error.png   [x2 similar]
sim-applog.log:1895: [com.apple.BoardServices:XPCErrors] [C:3] Alloc com.apple.inputservice.input-ui-host
sim-applog.log:1899: [com.apple.xpc:connection] [0x1187f08c0] failed to do a bootstrap look-up: xpc_error=[3: No such process]
sim-applog.log:1900: [com.apple.xpc:connection] [0x1187f08c0] invalidated after a failed init
sim-applog.log:1953: (CoreHaptics)        CHHapticPattern.mm:487   +[CHHapticPattern patternForKey:error:]: Failed to read pattern library data: Error Domain=NSCocoaErrorDomain Code=260 "The file “hapticpatternlibrary.plist” couldn’t be opened because there is no such file." UserInfo={NSFilePath=/Library/Audio/Tunings/Generic/Haptics/Library/hapticpatternlibrary.plist, NSURL=file:///Library/Audio/Tunings/Generic/Hapti   [x27 similar]
sim-applog.log:1954: [com.apple.UIKit:UIKBFeedbackGenerator] <_UIKBFeedbackGenerator: 0x1152f5800>: Error creating CHHapticPattern: Error Domain=NSCocoaErrorDomain Code=260 "The file “hapticpatternlibrary.plist” couldn’t be opened because there is no such file." UserInfo={NSFilePath=/Library/Audio/Tunings/Generic/Haptics/Library/hapticpatternlibrary.plist, NSURL=file:///Library/Audio/Tunings/Generic/Haptics/Library/ha   [x27 similar]
... and 40 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 1.4 s (loading the program; ps gives whole seconds)
perf: probe on
## last lines of the app's output
2026-12-30 15:35:21.429 AntennaPod[10379:35467] perf: probe on
2026-12-30 15:35:21.498 AntennaPod[10379:35808] Loading class 'java.util.logging.ConsoleHandler' failed
2026-12-30 15:35:21.499 AntennaPod[10379:35808] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
2026-12-30 15:35:21.501 AntennaPod[10379:35808] netcheck: CertPathValidator PKIX ok (java.security.cert.CertPathValidator@1253fe40)
2026-12-30 15:35:21.502 AntennaPod[10379:35808] netcheck: CertificateFactory X509 ok (java.security.cert.CertificateFactory@1253fa20)
2026-12-30 15:35:21.588 AntennaPod[10379:35808] netcheck: KeyStore AndroidCAStore ok (161 entries)
2026-12-30 15:35:21.589 AntennaPod[10379:35808] netcheck: KeyStore BKS ok (0 entries)
2026-12-30 15:35:21.661 AntennaPod[10379:35808] netcheck: trust manager com.android.org.conscrypt.TrustManagerImpl issuers=161
2026-12-30 15:35:22.385 AntennaPod[10379:35467] You've implemented -[<UIApplicationDelegate> application:didReceiveRemoteNotification:fetchCompletionHandler:], but you still need to add "remote-notification" to the list of your supported UIBackgroundModes in your Info.plist.
lx: libconscrypt_jni.so: JNI_OnLoad waits for the app's System.loadLibrary
lx: 1 translated libraries started
lx: libconscrypt_jni.so code at 0x1073fc000, data at 0x10904c000
2026-12-30 15:35:22.626 AntennaPod[10379:35467] droid: data in the app group group.com.duckyisc00l.antennapod
## app's system log (last lines, full in sim-applog.log)
2026-12-30 15:48:03.016 Df AntennaPod[10379:8a8b] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x1112ec000>; contextId: 0xA22B5538
2026-12-30 15:48:03.072 Df AntennaPod[10379:8a8b] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x111194700; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-30 15:48:03.072 Df AntennaPod[10379:8a8b] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-30 15:48:03.072 Df AntennaPod[10379:8a8b] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x1112ec000>; contextId: 0xA22B5538
2026-12-30 15:48:03.124 Df AntennaPod[10379:8a8b] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x111194700; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-30 15:48:03.124 Df AntennaPod[10379:8a8b] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-30 15:48:03.124 Df AntennaPod[10379:8a8b] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x1112ec000>; contextId: 0xA22B5538
2026-12-30 15:48:03.177 Df AntennaPod[10379:8a8b] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x111194700; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-30 15:48:03.177 Df AntennaPod[10379:8a8b] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-30 15:48:03.177 Df AntennaPod[10379:8a8b] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x1112ec000>; contextId: 0xA22B5538
2026-12-30 15:48:03.240 Df AntennaPod[10379:8a8b] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x111194700; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-30 15:48:03.240 Df AntennaPod[10379:8a8b] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-30 15:48:03.240 Df AntennaPod[10379:8a8b] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x1112ec000>; contextId: 0xA22B5538
2026-12-30 15:48:03.266 Df AntennaPod[10379:8a8b] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x111194700; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-30 15:48:03.266 Df AntennaPod[10379:8a8b] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-30 15:48:03.266 Df AntennaPod[10379:8a8b] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x1112ec000>; contextId: 0xA22B5538
2026-12-30 15:48:03.303 Df AntennaPod[10379:8a8b] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x111194700; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-30 15:48:03.303 Df AntennaPod[10379:8a8b] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-30 15:48:03.303 Df AntennaPod[10379:8a8b] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x1112ec000>; contextId: 0xA22B5538
2026-12-30 15:48:03.399 Df AntennaPod[10379:8a8b] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x111194700; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-30 15:48:03.543 Df AntennaPod[10379:8a8b] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x111194700; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-30 15:48:03.543 Df AntennaPod[10379:8a8b] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-30 15:48:03.543 Df AntennaPod[10379:8a8b] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x1112ec000>; contextId: 0xA22B5538
2026-12-30 15:48:03.844 Df AntennaPod[10379:8a8b] perf: tap redrew nothing in the runtime within 300 ms (User interface: a native control, or nothing to change)
2026-12-30 15:48:03.844 Df AntennaPod[10379:8a8b] perf: tap redrew nothing in the runtime within 300 ms (User interface: a native control, or nothing to change)
## where the time went
+0s start
+0s simulator booted by prep.sh
+4s signed
+4s booted, home screen up
+7s installed
+11s launched
+65s watched 45s
+65s input tool ready
+778s steps done
+815s recording turned into GIF and contact sheet
+822s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.4.1
[+10s] Pillow ready
[+22s] frames.swift compiled
[+25s] fps.swift compiled
[+29s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+143s] simulator booted
[+143s] all ready
