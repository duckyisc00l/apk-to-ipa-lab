SUMMARY: FAIL. launched, still running, crash reports 0, steps 12 ok / 1 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.featcheckintel (FeatCheckIntel)
simulator: iPhone SE E72ADCE3-924A-4B15-95BB-653A8DB412F5
Mach-O 64-bit executable x86_64
com.duckyisc00l.featcheckintel: 34703
launched (try 1)
## input steps
input tool: axe v2.4.1-dirty
screen: 375x667 points (steps may give X and Y in points or as 50%)
grant contacts
grant calendar
grant microphone
face enroll
relaunch
trytap "Allow" (at 255 401)
trytap "Allow Full Access": not there
trytap "Allow" (at 120 393)
face match
shot faceid
trytap "Allow": tapped
face match
shot sheets-1
trytap "Allow": not there
trytap "Cancel": not there
shot sheets-2
trytap "Allow": not there
trytap "Cancel": not there
shot sheets-3
trytap "Allow": not there
trytap "Cancel": not there
shot sheets-4
trytap "Allow": not there
trytap "Cancel": not there
shot later
trytap "Allow": not there
shot live-activity
open com.duckyisc00l.featcheckintel://lab-tile?n=0
  answered Open (at 255 364)
groupfiles tiles: 0 widget picture(s) from Containers/Shared/AppGroup/2A316132-6CCC-425E-9EB4-9D5F1344C2E8; [{"label":"Feat tile","sub":null,"state":1}]
shot tile
tapon "Unlock again" FAILED: not on screen. On screen: (no text in the accessibility tree: a game view, or not loaded yet)
face match
shot unlock-again
after the steps: still running
fps: median 6, p10 3, best 14 over 15 seconds of motion (403 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
## input errors (last lines)
Error: No accessibility element matched --label 'Cancel'. Make sure the app is on the expected screen, then run `axe describe-ui --udid <SIMULATOR_UDID>` and prefer --id when available.
Error: No accessibility element matched --label 'Allow'. Make sure the app is on the expected screen, then run `axe describe-ui --udid <SIMULATOR_UDID>` and prefer --id when available.
Error: No accessibility element matched --label 'Cancel'. Make sure the app is on the expected screen, then run `axe describe-ui --udid <SIMULATOR_UDID>` and prefer --id when available.
Error: No accessibility element matched --label 'Allow'. Make sure the app is on the expected screen, then run `axe describe-ui --udid <SIMULATOR_UDID>` and prefer --id when available.
Error: No accessibility element matched --label 'Cancel'. Make sure the app is on the expected screen, then run `axe describe-ui --udid <SIMULATOR_UDID>` and prefer --id when available.
Error: No accessibility element matched --label 'Allow'. Make sure the app is on the expected screen, then run `axe describe-ui --udid <SIMULATOR_UDID>` and prefer --id when available.
✓ Tap at (255.0, 364.0) completed successfully
Error: No accessibility element matched --label 'Unlock again'. Make sure the app is on the expected screen, then run `axe describe-ui --udid <SIMULATOR_UDID>` and prefer --id when available.
RESULT: still running after 40s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x3 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x3 similar]
sim-console.log:42: I/FeatCheck: FAIL biometric: 11 Biometry is not enrolled.   [x2 similar]
sim-console.log:49: droid: text could not be sent (no Messages)   [x3 similar]
sim-console.log:50: I/FeatCheck: FAIL contacts query: 0 numbers:
sim-console.log:80: I/FeatCheck: FAIL bluetooth scan: failed 3   [x3 similar]
sim-applog.log:38: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d   [x2 similar]
sim-applog.log:147: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"   [x2 similar]
sim-applog.log:148: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"   [x2 similar]
sim-applog.log:168: (libMobileGestalt.dylib) Could not retrieve region info   [x2 similar]
sim-applog.log:270: [com.apple.xpc:connection] [0x600003d000f0] failed to do a bootstrap look-up: xpc_error=[3: No such process]   [x4 similar]
sim-applog.log:271: [com.apple.xpc:connection] [0x600003d000f0] invalidated after a failed init   [x4 similar]
sim-applog.log:274: [com.apple.coreaudio:AudioConverter]     AudioConverterOOP.cpp:858   Failed to prepare AudioConverterService: -302   [x2 similar]
sim-applog.log:277: [com.apple.LocalAuthentication:Client,Biometry] canEvaluatePolicy:1 on LAContext[1:1:0] cid:2 returned Error Domain=com.apple.LocalAuthentication Code=-7 "No identities are enrolled." UserInfo={NSDebugDescription=No identities are enrolled., NSLocalizedDescription=Biometry is not enrolled.}
sim-applog.log:307: [com.apple.LocalAuthentication:Client,Interactive] evaluatePolicy on LAContext[2:2:0] cid:6 returned Error Domain=com.apple.LocalAuthentication Code=-7 "No identities are enrolled." UserInfo={NSDebugDescription=No identities are enrolled., BiometryType=1}
sim-applog.log:337: I/FeatCheck: FAIL contacts query: 0 numbers:
sim-applog.log:368: [com.apple.eventkit:EventKit] Error getting defaultTimedAlarmOffset: Error Domain=EKCADErrorDomain Code=1013 "Access denied" UserInfo={NSLocalizedDescription=Access denied}   [x2 similar]
sim-applog.log:391: [com.apple.xpc:connection] [0x10e32a640] Channel could not return listener port.   [x2 similar]
sim-applog.log:493: [com.apple.UIKit:PPT] Error creating the CFMessagePort needed to communicate with PPT.   [x2 similar]
sim-applog.log:987: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:1056: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
sim-applog.log:1168: [com.apple.contacts:api-triage] 0000 Entry point: unifiedContactsMatchingPredicate:keysToFetch:error:
sim-applog.log:1577: [com.apple.UserNotifications:Connections] [com.duckyisc00l.featcheckintel] Requested authorization [ didGrant: 0 hasError: 0 hasCompletionHandler: 1 ]
sim-applog.log:1713: perf: main thread busy 2410 ms, at: AVAudioSession.$m$setCategory$withOptions$error$ < AVAudioSession.setCategory < AVAudioSession.setCategory:290 < IosFeatures.start:276 < IosFeatures.access$600:26 < IosFeatures$7$1.run:266 < RunnableAsObjCBlockMarshaler.invoked:136 < UIApplication.main < UIApplication.main:442 < Main.main:120
sim-applog.log:1725: [com.apple.avfaudio:avae]      AVAudioIONodeImpl.mm:235   Engine@0x60000374e7c0: associating with audio session (0x0), error -10879   [x2 similar]
... and 4 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 8 s, process start to main() 3.0 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: flat views 2, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 13824 ms after launch, 3189 ms after main()
perf: startup (ms after main): app delegate 253, didFinishLaunching 408, native libraries 462, droid start 1909, Application made 1910, providers 2034, Application.onCreate 2595, window 2675, MainActivity resumed 3151, MainActivity.onCreate 3151, first frame 3189
perf: stall 357 ms = app code (taps, posts) 272 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 2 ms), drawing 54 ms (7 views), other 29 ms
perf: warmed the main font in 98 ms (background, from main())
perf: stall 241 ms = app code (taps, posts) 237 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 3 ms
perf: stall 86 ms = app code (taps, posts) 85 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 0 ms
perf: stall 620 ms = app code (taps, posts) 607 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 13 ms
perf: 7 frames, main thread stalls 5 over 16.7 ms, 4 over 50 ms, longest 620.8 ms, runtime work 550 us avg, 1542 us max | so far 1 s drawing, 5 stalls, 4 over 50 ms, longest 620.8 ms, work max 1542 us
perf: 5 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.5 ms, runtime work 339 us avg, 453 us max | so far 2 s drawing, 5 stalls, 4 over 50 ms, longest 620.8 ms, work max 1542 us
perf: stall 146 ms = app code (taps, posts) 141 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 4 ms
perf: 1 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 146.5 ms, runtime work 491 us avg, 491 us max | so far 3 s drawing, 7 stalls, 5 over 50 ms, longest 620.8 ms, work max 1542 us
perf: text input warmed in 502 ms
perf: main thread busy 766 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:120
perf: stall 784 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 784 ms
perf: stall 549 ms = app code (taps, posts) 547 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 2 ms
perf: 1 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 549.8 ms, runtime work 851 us avg, 851 us max | so far 4 s drawing, 11 stalls, 7 over 50 ms, longest 620.8 ms, work max 1542 us
perf: stall 114 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 13 ms (1 views), other 100 ms
perf: stall 124 ms = app code (taps, posts) 11 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 112 ms
perf: main thread busy 734 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:120
perf: main thread busy 2112 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:120
perf: stall 2710 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 2710 ms
perf: 1 frames, main thread stalls 5 over 16.7 ms, 3 over 50 ms, longest 2710.3 ms, runtime work 327 us avg, 327 us max | so far 5 s drawing, 18 stalls, 10 over 50 ms, longest 2710.3 ms, work max 1542 us
perf: startup at 15 s (ms after main): app delegate 253, didFinishLaunching 408, native libraries 462, droid start 1909, Application made 1910, providers 2034, Application.onCreate 2595, window 2675, MainActivity resumed 3151, MainActivity.onCreate 3151, text input warmed 8200
perf: stall 718 ms = app code (taps, posts) 598 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 120 ms
perf: main thread busy 721 ms, at: UIPrintInteractionController.$m$presentAnimated$completionHandler$ < UIPrintInteractionController.present < IosFeatures$13.run:362 < IosFeatures.main:32 < IosFeatures.print:357 < PrintManager$2$1.onWriteFinished:54 < PrintHelper$1.onPostExecute < PrintHelper$1.onPostExecute < AsyncTask$2$1$1.run:26 < Droid.guard:470 < AsyncTask$2$1.run:26 < IosBackend.guard:175 < IosBackend$5.run:100 < RunnableAsObjCBlockMarshaler.invoked:136 < UIApplication.main < UIApplication.main:442 < Main.main:120
perf: warmed fallback fonts in 10429 ms (background), each ms: 218 3556 321 33 1004 3530 2 351 1 44 677 256 12 4 6 1 25 0
perf: main thread busy 1432 ms, at: UIPrintInteractionController.$m$presentAnimated$completionHandler$ < UIPrintInteractionController.present < IosFeatures$13.run:362 < IosFeatures.main:32 < IosFeatures.print:357 < PrintManager$2$1.onWriteFinished:54 < PrintHelper$1.onPostExecute < PrintHelper$1.onPostExecute < AsyncTask$2$1$1.run:26 < Droid.guard:470 < AsyncTask$2$1.run:26 < IosBackend.guard:175 < IosBackend$5.run:100 < RunnableAsObjCBlockMarshaler.invoked:136 < UIApplication.main < UIApplication.main:442 < Main.main:120
perf: stall 1705 ms = app code (taps, posts) 1702 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 3 ms
perf: stall 102 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 102 ms
perf: stall 547 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 547 ms
perf: 1 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 547.0 ms, runtime work 890 us avg, 890 us max | so far 6 s drawing, 22 stalls, 14 over 50 ms, longest 2710.3 ms, work max 1542 us
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 557 us avg, 557 us max | so far 7 s drawing, 22 stalls, 14 over 50 ms, longest 2710.3 ms, work max 1542 us
perf: stall 62 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 62 ms
perf: stall 62 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 62 ms
perf: stall 65 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 65 ms
perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 55 ms
perf: stall 65 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 65 ms
perf: stall 83 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 83 ms
perf: stall 58 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 58 ms
perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
perf: main thread busy 768 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:120
perf: main thread busy 1566 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:120
perf: main thread busy 2834 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:120
perf: main thread busy 3545 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:120
perf: main thread busy 4961 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:120
perf: main thread busy 5668 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:120
perf: stall 12110 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 12110 ms
perf: stall 460 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 460 ms
perf: stall 105 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 105 ms
perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 51 ms
perf: stall 474 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 474 ms
## last lines of the app's output
    at java.lang.Object.wait(Object.java:364)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:131)
    at java.lang.Thread.run(Thread.java:837)
2026-12-29 22:31:15.675 FeatCheckIntel[34703:93196] droid-thread: pool-3-thread-1 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1201)
    at sun.misc.Unsafe.park(Unsafe.java:397)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1037)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1097)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:587)
    at java.lang.Thread.run(Thread.java:837)
2026-12-29 22:31:15.677 FeatCheckIntel[34703:93196] droid-thread: WM.task-3 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1201)
    at sun.misc.Unsafe.park(Unsafe.java:397)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1037)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1097)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:587)
    at java.lang.Thread.run(Thread.java:837)
2026-12-29 22:31:18.643 FeatCheckIntel[34703:93063] perf: stall 65 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 65 ms
2026-12-29 22:31:18.733 FeatCheckIntel[34703:93063] perf: stall 83 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 83 ms
2026-12-29 22:31:23.713 FeatCheckIntel[34703:93063] perf: stall 58 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 58 ms
2026-12-29 22:31:51.645 FeatCheckIntel[34703:93063] perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
2026-12-29 22:31:55.773 FeatCheckIntel[34703:93167] perf: main thread busy 768 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:120
2026-12-29 22:31:57.340 FeatCheckIntel[34703:93167] perf: main thread busy 1566 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:120
2026-12-29 22:31:58.052 FeatCheckIntel[34703:93167] perf: main thread busy 2834 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:120
2026-12-29 22:31:59.468 FeatCheckIntel[34703:93167] perf: main thread busy 3545 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:120
2026-12-29 22:31:59.973 FeatCheckIntel[34703:93167] perf: main thread busy 4961 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:120
2026-12-29 22:32:02.405 FeatCheckIntel[34703:93167] perf: main thread busy 5668 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:120
2026-12-29 22:32:06.718 FeatCheckIntel[34703:93063] perf: stall 12110 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 12110 ms
2026-12-29 22:32:07.178 FeatCheckIntel[34703:93063] perf: stall 460 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 460 ms
2026-12-29 22:32:10.405 FeatCheckIntel[34703:93063] perf: stall 105 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 105 ms
2026-12-29 22:32:11.759 FeatCheckIntel[34703:93063] perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 51 ms
2026-12-29 22:32:21.497 FeatCheckIntel[34703:93063] perf: stall 474 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 474 ms
## app's system log (last lines, full in sim-applog.log)
2026-12-29 22:40:20.213 E  FeatCheckIntel[39516:1c105] [com.apple.coreaudio:AMCP] 129035          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 22:40:22.797 E  FeatCheckIntel[39516:1c105] [com.apple.coreaudio:AMCP] 129035          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 22:40:23.143 E  FeatCheckIntel[39516:1c105] [com.apple.coreaudio:AMCP] 129035          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 22:40:40.222 E  FeatCheckIntel[39516:1c105] [com.apple.coreaudio:AMCP] 129035          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 22:40:40.887 E  FeatCheckIntel[39516:1c105] [com.apple.coreaudio:AMCP] 129035          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 22:40:40.914 E  FeatCheckIntel[39516:1c105] [com.apple.coreaudio:AMCP] 129035          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 22:41:00.318 E  FeatCheckIntel[39516:1c105] [com.apple.coreaudio:AMCP] 129035          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 22:41:01.482 E  FeatCheckIntel[39516:1c105] [com.apple.coreaudio:AMCP] 129035          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 22:41:16.011 E  FeatCheckIntel[39516:1c105] [com.apple.coreaudio:AMCP] 129035          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 22:41:16.316 E  FeatCheckIntel[39516:1c105] [com.apple.coreaudio:AMCP] 129035          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 22:41:16.684 E  FeatCheckIntel[39516:1c105] [com.apple.coreaudio:AMCP] 129035          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 22:41:16.875 E  FeatCheckIntel[39516:1c105] [com.apple.coreaudio:AMCP] 129035          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 22:41:30.127 E  FeatCheckIntel[39516:1c105] [com.apple.coreaudio:AMCP] 129035          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 22:41:35.161 E  FeatCheckIntel[39516:1c105] [com.apple.coreaudio:AMCP] 129035          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 22:41:40.485 E  FeatCheckIntel[39516:1c105] [com.apple.coreaudio:AMCP] 129035          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 22:41:45.345 E  FeatCheckIntel[39516:1c105] [com.apple.coreaudio:AMCP] 129035          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 22:41:52.621 E  FeatCheckIntel[39516:1c105] [com.apple.coreaudio:AMCP] 129035          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 22:41:55.857 E  FeatCheckIntel[39516:1c105] [com.apple.coreaudio:AMCP] 129035          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 22:41:55.936 E  FeatCheckIntel[39516:1c105] [com.apple.coreaudio:AMCP] 129035          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 22:41:56.320 E  FeatCheckIntel[39516:1c105] [com.apple.coreaudio:AMCP] 129035          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 22:41:56.507 E  FeatCheckIntel[39516:1c105] [com.apple.coreaudio:AMCP] 129035          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 22:41:58.819 E  FeatCheckIntel[39516:1c105] [com.apple.coreaudio:AMCP] 129035          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 22:41:58.846 E  FeatCheckIntel[39516:1c105] [com.apple.coreaudio:AMCP] 129035          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 22:41:59.046 E  FeatCheckIntel[39516:1c105] [com.apple.coreaudio:AMCP] 129035          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 22:41:59.219 E  FeatCheckIntel[39516:1c105] [com.apple.coreaudio:AMCP] 129035          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
## where the time went
+0s start
+23s signed
+424s booted, home screen up
+479s installed
+493s launched
+583s watched 40s
+583s input tool ready
+1186s steps done
+1299s recording turned into GIF and contact sheet
+1314s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+4s] AXe ready: v2.4.1-dirty
[+19s] Pillow ready
[+38s] frames.swift compiled
[+42s] fps.swift compiled
[+42s] all ready
