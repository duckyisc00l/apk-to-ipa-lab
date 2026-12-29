SUMMARY: FAIL. launched, still running, crash reports 0, steps 14 ok / 1 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.featcheck (FeatCheck)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.featcheck: 18563
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
grant contacts
grant calendar
grant microphone
face enroll
relaunch
trytap "Allow" (at 127 552)
trytap "Allow Full Access": not there
trytap "Allow" (at 275 612) FAILED: Error: The input was refused. No input was sent.
face match
shot faceid
trytap "Allow" (at 275 568) (try 2)
face match
shot sheets-1
trytap "Allow" (at 275 518)
trytap "Cancel": not there
trytap "Close": not there
shot sheets-2
trytap "Allow": not there
trytap "Cancel": not there
trytap "Close": not there
shot sheets-3
trytap "Allow": not there
trytap "Cancel": not there
trytap "Close": not there
shot sheets-4
trytap "Allow": not there
trytap "Cancel": not there
trytap "Close": not there
shot later
trytap "Allow": not there
shot live-activity
open com.duckyisc00l.featcheck://lab-tile?n=0
  answered Open (at 275 474) (try 3)
groupfiles tiles: 0 widget picture(s) from Containers/Shared/AppGroup/49CEB7C7-F45A-488E-BEB5-0A7F9343E500; [{"label":"Feat tile","sub":"On","state":2}]
shot tile
tapon "Unlock again" (at 201 127) (try 2)
face match
shot unlock-again
after the steps: still running
fps: median 8, p10 4, best 14 over 14 seconds of motion (377 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
## input errors (last lines)
Error: No accessibility element matched --label 'Close'. Make sure the app is on the expected screen, then run `axe describe-ui --udid <SIMULATOR_UDID>` and prefer --id when available.
Error: No accessibility element matched --label 'Allow'. Make sure the app is on the expected screen, then run `axe describe-ui --udid <SIMULATOR_UDID>` and prefer --id when available.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
✓ Tap at (275.0, 474.0) completed successfully
Error: No accessibility element matched --label 'Unlock again'. Make sure the app is on the expected screen, then run `axe describe-ui --udid <SIMULATOR_UDID>` and prefer --id when available.
Error: The input was refused. No input was sent.
✓ Tap at (201.0, 127.0) completed successfully
RESULT: still running after 40s
## first distinct errors (app output, then system log)
sim-console.log:3: Loading class 'java.util.logging.ConsoleHandler' failed   [x3 similar]
sim-console.log:4: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x3 similar]
sim-console.log:37: droid: iPhone alarm: Error Domain=AlarmKitCore.AuthorizationManager.AuthorizationManagerError Code=1 "(null)"
sim-console.log:46: I/FeatCheck: FAIL biometric: 11 Biometry is not enrolled.   [x2 similar]
sim-console.log:51: droid: text could not be sent (no Messages)   [x3 similar]
sim-console.log:52: I/FeatCheck: FAIL contacts query: 0 numbers:
sim-console.log:79: I/FeatCheck: FAIL bluetooth scan: failed 3   [x3 similar]
sim-console.log:279: objc[18563]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x11e0a8310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices   [x2 similar]
sim-applog.log:79: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc   [x2 similar]
sim-applog.log:93: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.   [x2 similar]
sim-applog.log:166: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"   [x2 similar]
sim-applog.log:167: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"   [x2 similar]
sim-applog.log:257: [com.apple.BoardServices:XPCErrors] [C:3] Alloc com.apple.alarmkitservices   [x2 similar]
sim-applog.log:319: [com.apple.xpc:connection] [0x10d580140] failed to do a bootstrap look-up: xpc_error=[3: No such process]   [x4 similar]
sim-applog.log:320: [com.apple.xpc:connection] [0x10d580140] invalidated after a failed init   [x4 similar]
sim-applog.log:321: [com.apple.coreaudio:AudioConverter]     AudioConverterOOP.cpp:1084  Failed to prepare AudioConverterService: -302   [x2 similar]
sim-applog.log:333: [com.apple.LocalAuthentication:Client,Biometry] canEvaluatePolicy:1 on LAContext[1:1:0] cid:2 returned Error Domain=com.apple.LocalAuthentication Code=-7 "No identities are enrolled." UserInfo={NSDebugDescription=No identities are enrolled., NSLocalizedDescription=Biometry is not enrolled.}
sim-applog.log:348: [com.apple.LocalAuthentication:Client,Interactive] evaluatePolicy on LAContext[2:2:0] cid:6 returned Error Domain=com.apple.LocalAuthentication Code=-7 "No identities are enrolled." UserInfo={NSDebugDescription=No identities are enrolled., NSLocalizedDescription=Biometry is not enrolled., BiometryType=2}
sim-applog.log:352: [com.apple.BoardServices:XPCErrors] [C:4] Alloc com.apple.chrono.controlcenter   [x2 similar]
sim-applog.log:378: I/FeatCheck: FAIL contacts query: 0 numbers:
sim-applog.log:407: [com.apple.eventkit:EventKit] Error getting defaultTimedAlarmOffset: Error Domain=EKCADErrorDomain Code=1013 "Access denied" UserInfo={NSLocalizedDescription=Access denied}   [x2 similar]
sim-applog.log:410: [com.apple.eventkit:EventKit] Error getting default calendar for new events: Error Domain=EKCADErrorDomain Code=1013 "Access denied" UserInfo={NSLocalizedDescription=Access denied}
sim-applog.log:477: [com.apple.BoardServices:XPCErrors] [S:5] Alloc 18563:FBWorkspace-com.duckyisc00l.featcheck   [x4 similar]
sim-applog.log:486: [com.apple.BoardServices:XPCErrors] [C:6] Alloc 18563:FBWorkspace-com.duckyisc00l.featcheck   [x2 similar]
... and 15 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 51 s, process start to main() 2.7 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: first frame 54748 ms after launch, 1107 ms after main()
perf: startup (ms after main): app delegate 94, didFinishLaunching 175, native libraries 229, droid start 429, Application made 430, providers 505, Application.onCreate 592, window 652, MainActivity resumed 1092, MainActivity.onCreate 1092, first frame 1107
perf: stall 385 ms = app code (taps, posts) 189 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 5 ms (1 views), other 190 ms
perf: flat views 2, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 72 ms = app code (taps, posts) 2 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 18 ms (6 views), other 51 ms
perf: stall 72 ms = app code (taps, posts) 72 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 0 ms
perf: stall 203 ms = app code (taps, posts) 196 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 7 ms
perf: warmed the main font in 163 ms (background, from main())
perf: stall 813 ms = app code (taps, posts) 808 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 5 ms
perf: 7 frames, main thread stalls 6 over 16.7 ms, 5 over 50 ms, longest 813.5 ms, runtime work 489 us avg, 811 us max | so far 1 s drawing, 6 stalls, 5 over 50 ms, longest 813.5 ms, work max 811 us
perf: 5 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 25.3 ms, runtime work 483 us avg, 691 us max | so far 2 s drawing, 7 stalls, 5 over 50 ms, longest 813.5 ms, work max 811 us
perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 24.8 ms, runtime work 1218 us avg, 1218 us max | so far 3 s drawing, 8 stalls, 5 over 50 ms, longest 813.5 ms, work max 1218 us
perf: text input warmed in 147 ms
perf: stall 153 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 153 ms
perf: stall 184 ms = app code (taps, posts) 179 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 5 ms
perf: stall 75 ms = app code (taps, posts) 41 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 33 ms
perf: 1 frames, main thread stalls 5 over 16.7 ms, 3 over 50 ms, longest 184.2 ms, runtime work 278 us avg, 278 us max | so far 4 s drawing, 14 stalls, 8 over 50 ms, longest 813.5 ms, work max 1218 us
perf: warmed fallback fonts in 3247 ms (background), each ms: 883 130 13 10 1339 320 26 15 30 9 3 4 4 6 3 2 1 0
perf: stall 75 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 75 ms
perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
perf: stall 581 ms = app code (taps, posts) 576 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 5 ms
perf: 1 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 581.5 ms, runtime work 3980 us avg, 3980 us max | so far 5 s drawing, 18 stalls, 11 over 50 ms, longest 813.5 ms, work max 3980 us
perf: stall 650 ms = app code (taps, posts) 648 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 2 ms
perf: main thread busy 738 ms, at: UIPrintInteractionController.$m$presentAnimated$completionHandler$ < UIPrintInteractionController.present < IosFeatures$13$1.run:362 < IosExtras.whenFree:58 < IosFeatures$13.run:357 < IosFeatures.main:32 < IosFeatures.print:357 < PrintManager$2$1.onWriteFinished:54 < PrintHelper$1.onPostExecute < PrintHelper$1.onPostExecute < AsyncTask$2$1$1.run:26 < Droid.guard:470 < AsyncTask$2$1.run:26 < IosBackend.guard:175 < IosBackend$5.run:100 < RunnableAsObjCBlockMarshaler.invoked:136 < UIApplication.main < UIApplication.main:442 < Main.main:120
perf: main thread busy 1461 ms, at: UIPrintInteractionController.$m$presentAnimated$completionHandler$ < UIPrintInteractionController.present < IosFeatures$13$1.run:362 < IosExtras.whenFree:58 < IosFeatures$13.run:357 < IosFeatures.main:32 < IosFeatures.print:357 < PrintManager$2$1.onWriteFinished:54 < PrintHelper$1.onPostExecute < PrintHelper$1.onPostExecute < AsyncTask$2$1$1.run:26 < Droid.guard:470 < AsyncTask$2$1.run:26 < IosBackend.guard:175 < IosBackend$5.run:100 < RunnableAsObjCBlockMarshaler.invoked:136 < UIApplication.main < UIApplication.main:442 < Main.main:120
perf: stall 1798 ms = app code (taps, posts) 1794 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 3 ms
perf: stall 151 ms = app code (taps, posts) 2 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 148 ms
perf: stall 77 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (1 views), other 74 ms
perf: 2 frames, main thread stalls 3 over 16.7 ms, 2 over 50 ms, longest 151.5 ms, runtime work 442 us avg, 538 us max | so far 6 s drawing, 23 stalls, 15 over 50 ms, longest 813.5 ms, work max 3980 us
perf: startup at 15 s (ms after main): app delegate 94, didFinishLaunching 175, native libraries 229, droid start 429, Application made 430, providers 505, Application.onCreate 592, window 652, MainActivity resumed 1092, MainActivity.onCreate 1092, text input warmed 5831
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.9 ms, runtime work 2287 us avg, 2287 us max | so far 7 s drawing, 23 stalls, 15 over 50 ms, longest 813.5 ms, work max 3980 us
perf: main thread busy 757 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:120
perf: main thread busy 2275 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:120
perf: main thread busy 3310 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:120
perf: stall 5418 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 5418 ms
perf: stall 343 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 343 ms
perf: main thread busy 4298 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:120
perf: stall 133 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 133 ms
## last lines of the app's output
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:208)
    at java.lang.Thread.run(Thread.java:837)
2026-12-29 23:05:50.463 FeatCheck[18563:56196] droid-thread: pool-3-thread-1 WAITING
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
2026-12-29 23:05:50.464 FeatCheck[18563:56196] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:991)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:44)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:18)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:837)
2026-12-29 23:05:50.464 FeatCheck[18563:56196] droid-thread: Binder:ble WAITING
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
2026-12-29 23:06:34.174 FeatCheck[18563:56190] perf: main thread busy 757 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:120
2026-12-29 23:06:35.211 FeatCheck[18563:56190] perf: main thread busy 2275 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:120
2026-12-29 23:06:36.192 FeatCheck[18563:56190] perf: main thread busy 3310 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:120
2026-12-29 23:06:37.423 FeatCheck[18563:56114] perf: stall 5418 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 5418 ms
2026-12-29 23:06:37.765 FeatCheck[18563:56114] perf: stall 343 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 343 ms
2026-12-29 23:06:37.587 FeatCheck[18563:56190] perf: main thread busy 4298 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:120
objc[18563]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x11e0a8310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebKit.axbundle/WebKit (0x115764398). This may cause spurious casting failures and mysterious crashes. One of the duplicates must be removed or renamed.
2026-12-29 23:06:41.198 FeatCheck[18563:56114] perf: stall 133 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 133 ms
## app's system log (last lines, full in sim-applog.log)
    };
}
2026-12-29 23:10:49.516 Df FeatCheck[23444:10ac9] [com.apple.UIKit:UIAlertControllerStackManager] _showHiddenStackedAlertControllers : Showing top alert : (nil)
2026-12-29 23:10:49.516 Df FeatCheck[23444:10ac9] [com.apple.UIKit:UIAlertControllerStackManager] _willShowAlertController: (nil)
2026-12-29 23:10:49.516 Df FeatCheck[23444:10ac9] [com.apple.FrontBoard:Scene] [UISceneHosting-com.duckyisc00l.featcheck:UIHostedScene-com.apple.ContactsUI.ContactsViewService-5A40F42E-6011-4D1B-A185-4D12CA338BA5] propagating 1 settings from (FBSceneManager):sceneID:com.duckyisc00l.featcheck-default
2026-12-29 23:10:49.518 Df FeatCheck[23444:10ac9] [com.apple.FrontBoard:Scene] [UISceneHosting-com.duckyisc00l.featcheck:UIHostedScene-com.apple.ContactsUI.ContactsViewService-66CEB6D8-FFAA-499A-A846-C5AA49DBE258] propagating 1 settings from (FBSceneManager):sceneID:com.duckyisc00l.featcheck-default
2026-12-29 23:10:49.535 Df FeatCheck[23444:10ac9] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.featcheck-default  persistentID: 151A1EBC-85BB-4275-9CD1-C272E2E5F6CD
2026-12-29 23:10:49.537 Df FeatCheck[23444:1719c] [com.apple.BackBoard:EventDelivery] policyStatus:<BKSHIDEventDeliveryPolicyObserver: 0x10b888840; token: com.apple.frontboard.systemappservices/FBSceneManager:sceneID%3Acom.duckyisc00l.featcheck-default; status: ancestor> was:none
2026-12-29 23:10:49.539 Df FeatCheck[23444:1719c] [com.apple.BackBoard:EventDelivery] policyStatus:<BKSHIDEventDeliveryPolicyObserver: 0x10b888c00; environment: keyboardFocus; status: ancestor> was:none
2026-12-29 23:10:49.539 Df FeatCheck[23444:10ac9] [com.apple.UIKit:KeyWindow] Scene target of keyboard event deferring environment did change: 1; scene: UIWindowScene: 0x10f80ee00; scene identity: com.apple.frontboard.systemappservices/FBSceneManager:sceneID%3Acom.duckyisc00l.featcheck-default
2026-12-29 23:10:49.539 Df FeatCheck[23444:10ac9] [com.apple.UIKit:EventDeferring] [0x10f83a610] Scene target of event deferring environments did update: scene: 0x10f80ee00; current systemShellManagesKeyboardFocus: 1; systemShellManagesKeyboardFocusForScene: 1; eligibleForRecordRemoval: 1;
2026-12-29 23:10:49.539 Df FeatCheck[23444:10ac9] [com.apple.UIKit:KeyWindow] Scene became target of keyboard event deferring environment: UIWindowScene: 0x10f80ee00; scene identity: com.apple.frontboard.systemappservices/FBSceneManager:sceneID%3Acom.duckyisc00l.featcheck-default
2026-12-29 23:10:50.050 Df FeatCheck[23444:10ac9] [com.apple.FrontBoard:SceneClient] [(FBSceneManager):sceneID:com.duckyisc00l.featcheck-default] Received action(s) in scene-update: UIOpenURLAction
2026-12-29 23:10:50.058 Df FeatCheck[23444:10ac9] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.featcheck-default  persistentID: 151A1EBC-85BB-4275-9CD1-C272E2E5F6CD
2026-12-29 23:10:50.108 Df FeatCheck[23444:10ac9] I/FeatCheck: PASS tile click: now on
2026-12-29 23:10:50.111 Df FeatCheck[23444:10ac9] perf: stall 61 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 61 ms
2026-12-29 23:10:50.235 Df FeatCheck[23444:1343e] [com.apple.chrono:widget] reloadAllTimelines() - reloaded all timelines
2026-12-29 23:10:50.242 Df FeatCheck[23444:1343e] [com.apple.chrono:widget] reloadAllTimelines() - reloaded all timelines
2026-12-29 23:10:50.242 Df FeatCheck[23444:1343e] [com.apple.chrono:widget] reloadAllTimelines() - reloaded all timelines
2026-12-29 23:10:50.565 Df FeatCheck[23444:10ac9] perf: 1 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 61.3 ms, runtime work 5119 us avg, 5119 us max | so far 14 s drawing, 51 stalls, 23 over 50 ms, longest 4123.1 ms, work max 42023 us
2026-12-29 23:11:00.902 Df FeatCheck[23444:10ac9] perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
2026-12-29 23:11:00.932 E  FeatCheck[23444:133fd] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 23:11:06.158 Df FeatCheck[23444:10ac9] [com.apple.FrontBoard:Scene] [UISceneHosting-com.duckyisc00l.featcheck:UIHostedScene-com.apple.ContactsUI.ContactsViewService-66CEB6D8-FFAA-499A-A846-C5AA49DBE258] Received action(s) for "_UISceneHostingEventDeferringExtension": _UISceneHostingEventDeferringFocusRequestActionToHost
2026-12-29 23:11:06.160 Df FeatCheck[23444:10ac9] [com.apple.FrontBoard:Scene] [UISceneHosting-com.duckyisc00l.featcheck:UIHostedScene-com.apple.ContactsUI.ContactsViewService-66CEB6D8-FFAA-499A-A846-C5AA49DBE258] Component <FBSceneObserver: 0x13000a4e0; component: <_UISceneHostingEventDeferringHostComponent: 0x10f816a00>> handled action(s): _UISceneHostingEventDeferringFocusRequestActionToHost
2026-12-29 23:11:06.165 Df FeatCheck[23444:10ac9] [com.apple.KeyboardArbiter:Client] RX sceneBecameFocused:(null)
## where the time went
+0s start
+6s signed
+159s booted, home screen up
+185s installed
+264s launched
+343s watched 40s
+343s input tool ready
+638s steps done
+665s recording turned into GIF and contact sheet
+669s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+3s] AXe ready: v2.4.1
[+8s] Pillow ready
[+26s] frames.swift compiled
[+29s] fps.swift compiled
[+29s] all ready
