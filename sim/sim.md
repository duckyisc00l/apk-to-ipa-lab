SUMMARY: PASS. launched, still running, crash reports 0, steps 7 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.antennapodnet (AntennaPodNet)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.antennapodnet: 14435
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
trytap "Allow": not there
shot home
tapon "Subscriptions" (at 83 94) (input stopped part way: may have gone through)
tapon "Add podcast" (at 358 732) (input stopped part way: may have gone through)
tapon "Add podcast by RSS address" (at 201 579) (try 5)
trytap "RSS address" (at 201 429)
type "https://feeds.simplecast.com/qm_9xx0g"
tapon "Confirm" (at 298 523) (try 9)
shot feed
ui feed: AntennaPod | Horizontal scroll bar, 1 page | 0% | Back | Restore | Subscribe | Crime Junkie | Audiochuck | Description | Does hearing about a true crime case always leave you scouri | Episodes preview | MURDERED: Cathy Swartz | Dec 28 | · | 64.4 MB | 01:07:04 | MISSING: Tristen “Buddy” Myers | Dec 21 | 66.7 MB | 01:09:26 | MURDERED: Albert & Joan Musalo | Dec 14 | 59.1 MB | 01:01:35 | MISSING: Rosa “Rosita” Camacho | Dec 7 | 49.9 MB | 00:51:59 | MURDERED: Erica Pedroza | Nov 30 | 42.5 MB | 00:44:18 | MURDERED: Toni Tedder | Nov 23 | 62.0 MB | 01:04:35
trytap "Subscribe" (at 211 260) (input stopped part way: may have gone through)
shot subscribed
ui subscribed: AntennaPod | Horizontal scroll bar, 1 page | 0% | Back | Search | Subscribe | Restore | Show information | Filter | Show podcast settings | Crime Junkie | Audiochuck | MURDERED: Cathy Swartz | Dec 28 | · | 64.4 MB | 01:07:04 | Download | MISSING: Tristen “Buddy” Myers | Dec 21 | 66.7 MB | 01:09:26 | MURDERED: Albert & Joan Musalo | Dec 14 | 59.1 MB | 01:01:35 | MISSING: Rosa “Rosita” Camacho | Dec 7 | 49.9 MB | 00:51:59 | MURDERED: Erica Pedroza | Nov 30 | 42.5 MB | 00:44:18 | MURDERED: Toni Tedder | Nov 23 | 62.0 MB | 01:04:35 | MISSING: Lisa Jameson | Nov 16 | 71.0 MB | 01:13:58 | SERIAL KILLER: Homer Jackson | Nov 9 | 56.3 MB | 00:58:41 | Home | Queue | Inbox | Subscriptions | More
after the steps: still running
fps: median 18, p10 3, best 21 over 6 seconds of motion (377 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 20s
memory over 6 min: 324 MB at the end, peak 429 MB (too short a run to see a trend)
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:79: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:95: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:175: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-applog.log:201: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:202: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:265: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-applog.log:273: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x6 similar]
sim-applog.log:410: droid-missing: android.view.Window.getNavigationBarDividerColor()   [x2 similar]
sim-applog.log:488: perf: image AppCompatImageView#7f0a023e -> ic_error.png   [x22 similar]
sim-applog.log:560: D/WM-Processor: WorkerWrapper could not be found for ac95d4f9-3058-4ea7-aaa6-167bc9a4336e   [x6 similar]
sim-applog.log:1242: W/Glide: Load failed for [] with dimensions [253x253]   [x24 similar]
sim-applog.log:1243: class com.bumptech.glide.load.engine.GlideException: Failed to load resource   [x24 similar]
sim-applog.log:1244: java.security.NoSuchAlgorithmException: SSLContext TLSv1.3 implementation not found	at org.apache.harmony.security.fortress.Engine.notFound(Engine.java:177)	at org.apache.harmony.security.fortress.Engine.getInstance(Engine.java)	at javax.net.ssl.SSLContext.getInstance(SSLContext.java:4447)	at de.danoeh.antennapod.net.ssl.AntennaPodSslSocketFactory.<init>(Unknown Source)	at de.danoeh.antennapod.net
sim-applog.log:1247: W/Glide: Load failed for [] with dimensions [253x253]class com.bumptech.glide.load.engine.GlideException: Failed to load resource   [x22 similar]
sim-applog.log:1292: perf: image CheckableImageButton#7f0a0435 -> mtrl_ic_error.png   [x2 similar]
sim-applog.log:1423: [com.apple.BoardServices:XPCErrors] [C:3] Alloc com.apple.inputservice.input-ui-host
sim-applog.log:1427: [com.apple.xpc:connection] [0x1377c3ac0] failed to do a bootstrap look-up: xpc_error=[3: No such process]
sim-applog.log:1428: [com.apple.xpc:connection] [0x1377c3ac0] invalidated after a failed init
sim-applog.log:1479: (CoreHaptics)        CHHapticPattern.mm:487   +[CHHapticPattern patternForKey:error:]: Failed to read pattern library data: Error Domain=NSCocoaErrorDomain Code=260 "The file “hapticpatternlibrary.plist” couldn’t be opened because there is no such file." UserInfo={NSFilePath=/Library/Audio/Tunings/Generic/Haptics/Library/hapticpatternlibrary.plist, NSURL=file:///Library/Audio/Tunings/Generic/Hapti   [x27 similar]
sim-applog.log:1480: [com.apple.UIKit:UIKBFeedbackGenerator] <_UIKBFeedbackGenerator: 0x1155e2100>: Error creating CHHapticPattern: Error Domain=NSCocoaErrorDomain Code=260 "The file “hapticpatternlibrary.plist” couldn’t be opened because there is no such file." UserInfo={NSFilePath=/Library/Audio/Tunings/Generic/Haptics/Library/hapticpatternlibrary.plist, NSURL=file:///Library/Audio/Tunings/Generic/Haptics/Library/ha   [x27 similar]
sim-applog.log:1497: [com.apple.coremedia:] -AVSystemController- +[AVSystemController sharedInstance]: Failed to allocate AVSystemController, numberOfAttempts=1   [x9 similar]
sim-applog.log:1624: [com.apple.TextInputUI:CandidateGeneration] Attempted to update accumulator from source type: 0, after completion has already been called for token:[4CE4620E]. This is an error and will be ignored.
... and 5 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 3 s, process start to main() 3.1 s (loading the program; ps gives whole seconds)
perf: probe on
## last lines of the app's output
2026-12-30 18:21:26.137 AntennaPodNet[14435:45727] perf: probe on
2026-12-30 18:21:26.298 AntennaPodNet[14435:45791] Loading class 'java.util.logging.ConsoleHandler' failed
2026-12-30 18:21:26.299 AntennaPodNet[14435:45791] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
2026-12-30 18:21:26.305 AntennaPodNet[14435:45791] netcheck: CertPathValidator PKIX ok (java.security.cert.CertPathValidator@1293ca80)
2026-12-30 18:21:26.306 AntennaPodNet[14435:45791] netcheck: CertificateFactory X509 ok (java.security.cert.CertificateFactory@1293c660)
2026-12-30 18:21:26.308 AntennaPodNet[14435:45727] You've implemented -[<UIApplicationDelegate> application:didReceiveRemoteNotification:fetchCompletionHandler:], but you still need to add "remote-notification" to the list of your supported UIBackgroundModes in your Info.plist.
lx: libconscrypt_jni.so: JNI_OnLoad waits for the app's System.loadLibrary
lx: 1 translated libraries started
lx: libconscrypt_jni.so code at 0x1078d4000, data at 0x109524000
2026-12-30 18:21:26.447 AntennaPodNet[14435:45791] netcheck: KeyStore AndroidCAStore ok (161 entries)
2026-12-30 18:21:26.454 AntennaPodNet[14435:45791] netcheck: KeyStore BKS ok (0 entries)
2026-12-30 18:21:26.466 AntennaPodNet[14435:45727] droid: data in the app group group.com.duckyisc00l.antennapodnet
## app's system log (last lines, full in sim-applog.log)
2026-12-30 18:26:44.200 Df AntennaPodNet[14435:b2ef] D/WM-GreedyScheduler: Cancelling work ID 7d8fa484-e32b-405c-a7f8-2ee9c77efb1a
2026-12-30 18:26:44.222 Df AntennaPodNet[14435:b2f1] D/WM-GreedyScheduler: Cancelling work ID 597aeb92-3e6d-4c85-9886-4ac3279fc6a9
2026-12-30 18:26:44.223 Df AntennaPodNet[14435:b2f1] D/WM-GreedyScheduler: Cancelling work ID 597aeb92-3e6d-4c85-9886-4ac3279fc6a9
2026-12-30 18:26:44.224 Df AntennaPodNet[14435:b2f1] D/WM-NetworkStateTracker: Unregistering network callback
2026-12-30 18:26:44.224 Df AntennaPodNet[14435:b2f1] D/WM-NetworkStateTracker: Unregistering network callback
2026-12-30 18:26:44.299 Df AntennaPodNet[14435:b29f] perf: 45 frames, main thread stalls 5 over 16.7 ms, 2 over 50 ms, longest 190.2 ms, runtime work 402 us avg, 7328 us max | so far 15 s drawing, 85 stalls, 41 over 50 ms, longest 923.3 ms, work max 96052 us
2026-12-30 18:26:44.299 Df AntennaPodNet[14435:b29f] perf: 45 frames, main thread stalls 5 over 16.7 ms, 2 over 50 ms, longest 190.2 ms, runtime work 402 us avg, 7328 us max | so far 15 s drawing, 85 stalls, 41 over 50 ms, longest 923.3 ms, work max 96052 us
2026-12-30 18:26:45.302 Df AntennaPodNet[14435:b29f] perf: 24 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 185 us avg, 2081 us max | so far 16 s drawing, 85 stalls, 41 over 50 ms, longest 923.3 ms, work max 96052 us
2026-12-30 18:26:45.302 Df AntennaPodNet[14435:b29f] perf: 24 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 185 us avg, 2081 us max | so far 16 s drawing, 85 stalls, 41 over 50 ms, longest 923.3 ms, work max 96052 us
2026-12-30 18:26:47.384 Df AntennaPodNet[14435:b2f7] droid-threads: 27 {DatabaseExecutor=1, FinalizerDaemon=1, FinalizerWatchdogDaemon=1, OkHttp Dispatcher=1, OkHttp TaskRunner=2, Okio Watchdog=1, ReferenceQueueDaemon=1, RxCachedThreadScheduler-#=2, RxCachedWorkerPoolEvictor-#=1, RxComputationThreadPool-#=3, Thread-#=1, WM.task-#=2, androidx.work-#=2, droid-perf-watchdog=1, glide-active-resources=1, glide-disk-cache-thread-#=1, glide-source-thread-#=3, lab-threads=1, main=1}
2026-12-30 18:26:47.386 Df AntennaPodNet[14435:b2f7] droid-threads: 27 {DatabaseExecutor=1, FinalizerDaemon=1, FinalizerWatchdogDaemon=1, OkHttp Dispatcher=1, OkHttp TaskRunner=2, Okio Watchdog=1, ReferenceQueueDaemon=1, RxCachedThreadScheduler-#=2, RxCachedWorkerPoolEvictor-#=1, RxComputationThreadPool-#=3, Thread-#=1, WM.task-#=2, androidx.work-#=2, droid-perf-watchdog=1, glide-active-resources=1, glide-disk-cache-thread-#=1, glide-source-thread-#=3, lab-threads=1, main=1}
2026-12-30 18:27:00.334 Df AntennaPodNet[14435:b29f] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.duckyisc00l.antennapodnet-default
2026-12-30 18:27:00.335 Df AntennaPodNet[14435:b29f] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x111598200; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-30 18:27:00.335 Df AntennaPodNet[14435:b29f] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-30 18:27:00.335 Df AntennaPodNet[14435:b29f] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x111650000>; contextId: 0xF522BA91
2026-12-30 18:27:00.338 Df AntennaPodNet[14435:b29f] perf: touch on com.google.android.material.textview.MaterialTextView, which has no touch handler
2026-12-30 18:27:00.339 Df AntennaPodNet[14435:b29f] perf: touch on com.google.android.material.textview.MaterialTextView, which has no touch handler
2026-12-30 18:27:00.376 Df AntennaPodNet[14435:b29f] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x111598200; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-30 18:27:00.376 Df AntennaPodNet[14435:b29f] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-30 18:27:00.376 Df AntennaPodNet[14435:b29f] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x111650000>; contextId: 0xF522BA91
2026-12-30 18:27:00.392 Df AntennaPodNet[14435:b29f] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x111598200; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-30 18:27:00.680 Df AntennaPodNet[14435:b29f] perf: tap redrew nothing in the runtime within 300 ms (Audiochuck: a native control, or nothing to change)
2026-12-30 18:27:00.680 Df AntennaPodNet[14435:b29f] perf: tap redrew nothing in the runtime within 300 ms (Audiochuck: a native control, or nothing to change)
2026-12-30 18:27:17.398 Df AntennaPodNet[14435:b2f7] droid-threads: 27 {DatabaseExecutor=1, FinalizerDaemon=1, FinalizerWatchdogDaemon=1, OkHttp Dispatcher=1, OkHttp TaskRunner=2, Okio Watchdog=1, ReferenceQueueDaemon=1, RxCachedThreadScheduler-#=2, RxCachedWorkerPoolEvictor-#=1, RxComputationThreadPool-#=3, Thread-#=1, WM.task-#=2, androidx.work-#=2, droid-perf-watchdog=1, glide-active-resources=1, glide-disk-cache-thread-#=1, glide-source-thread-#=3, lab-threads=1, main=1}
2026-12-30 18:27:17.406 Df AntennaPodNet[14435:b2f7] droid-threads: 27 {DatabaseExecutor=1, FinalizerDaemon=1, FinalizerWatchdogDaemon=1, OkHttp Dispatcher=1, OkHttp TaskRunner=2, Okio Watchdog=1, ReferenceQueueDaemon=1, RxCachedThreadScheduler-#=2, RxCachedWorkerPoolEvictor-#=1, RxComputationThreadPool-#=3, Thread-#=1, WM.task-#=2, androidx.work-#=2, droid-perf-watchdog=1, glide-active-resources=1, glide-disk-cache-thread-#=1, glide-source-thread-#=3, lab-threads=1, main=1}
## where the time went
+0s start
+0s simulator booted by prep.sh
+8s signed
+8s booted, home screen up
+26s installed
+33s launched
+58s watched 20s
+58s input tool ready
+386s steps done
+424s recording turned into GIF and contact sheet
+430s logs read, done
### prep.sh (background, from job start)
[+6s] AXe ready: v2.4.1
[+7s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+120s] Pillow ready
[+201s] simulator booted
[+281s] frames.swift compiled
[+289s] fps.swift compiled
[+289s] all ready
