SUMMARY: PASS. launched, still running, crash reports 0, steps 1 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.ueindianrunner (UEIndianRunner)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.ueindianrunner: 15760
launched (try 1)
## input steps
input tool: axe v2.3.0
screen: 375x667 points (steps may give X and Y in points or as 50%)
area app: 375x647 points at 0,20
shot 0-start
shot 1-later
tap 50% 50%
shot 2-after-tap
after the steps: still running
fps: no motion seen (5 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:33: W/Utils: Failed to read /proc/meminfo   [x2 similar]
sim-console.log:34: W/Utils: Failed to read /proc/4242/status   [x2 similar]
sim-console.log:44: droid-missing: android.view.Window.takeSurface()   [x2 similar]
sim-console.log:45: droid-missing: android.os.PowerManager.addThermalStatusListener()   [x2 similar]
sim-console.log:133: droid-missing: android.app.ActivityManager.getProcessMemoryInfo()   [x2 similar]
sim-console.log:134: droid-crash: Handler: java.lang.NullPointerException   [x2 similar]
sim-console.log:282: perf: tap to frame 4.3 ms (The app hit an error (Handler):   [x2 similar]
sim-console.log:284: java.lang.NullPointerException   [x2 similar]
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:85: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:98: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:157: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:158: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:178: [com.apple.xpc:connection] [0x118230470] failed to do a bootstrap look-up: xpc_error=[3: No such process]   [x4 similar]
sim-applog.log:179: [com.apple.xpc:connection] [0x118230470] invalidated after a failed init   [x4 similar]
sim-applog.log:186: [com.apple.CoreTelephony:Client] Updating selectors failed with: Error Domain=NSCocoaErrorDomain Code=4099 "The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: Connection init failed at lookup with error 3 - No such process." UserInfo={NSDebugDescription=The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: Connection init faile   [x3 similar]
sim-applog.log:187: [com.apple.CoreTelephony:Client] Synchronous remote object proxy returned error: Error Domain=NSCocoaErrorDomain Code=4099 "The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: Connection init failed at lookup with error 3 - No such process." UserInfo={NSDebugDescription=The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: Conne   [x2 similar]
sim-applog.log:210: [com.apple.CoreTelephony:Client] Updating selectors after delegate addition failed with: Error Domain=NSCocoaErrorDomain Code=4099 "The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: Connection init failed at lookup with error 3 - No such process." UserInfo={NSDebugDescription=The connection to service named com.apple.commcenter.coretelephony.xpc was invalidate
sim-applog.log:223: [com.apple.locationd.Legacy:Generic_deprecated] could not read user kCFPreferencesCurrentUser uid/gid
sim-applog.log:225: [com.apple.locationd.Core:Core] {"msg":"file does not exist... clearing", "file":/Library/Developer/CoreSimulator/Volumes/iOS_23C54/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.2.simruntime/Contents/Resources/RuntimeRoot/private/var/Managed Preferences/kCFPreferencesCurrentUser/com.apple.CoreMotion.plist, "error":Error Domain=NSCocoaErrorDomain Code=260 "The file “com.apple.CoreMotion.
sim-applog.log:259: 0   UIKitCore                           0x000000018691fcfc -[UIView(UIKitManual) _raiseExceptionForBackgroundThreadLayerPropertyModification] + 652   [x18 similar]
## smoothness (perf probe)
perf: probe on
perf: stall 173 ms = app code (taps, posts) 6 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 20 ms (1 views), other 146 ms
perf: warmed the main font in 130 ms (background, from main())
perf: flat views 8, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 4750 ms after launch, 1633 ms after main()
perf: stall 315 ms = app code (taps, posts) 267 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 13 ms (9 views), other 34 ms
perf: stall 63 ms = app code (taps, posts) 13 ms (inflating 0 ms, 0 layouts), frame pass 13 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 37 ms
perf: stall 126 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 126 ms
perf: 3 frames, main thread stalls 6 over 16.7 ms, 4 over 50 ms, longest 315.1 ms, runtime work 6562 us avg, 13116 us max | so far 1 s drawing, 6 stalls, 4 over 50 ms, longest 315.1 ms, work max 13116 us
perf: warmed 10 view classes in 0 ms (background)
perf: first text measure on the main thread 0 ms
perf: flat views 10, turned real: children 3, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: text input warmed in 52 ms
perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
perf: 1 frames, main thread stalls 4 over 16.7 ms, 1 over 50 ms, longest 57.7 ms, runtime work 939 us avg, 939 us max | so far 2 s drawing, 10 stalls, 5 over 50 ms, longest 315.1 ms, work max 13116 us
perf: warmed fallback fonts in 638 ms (background), each ms: 99 72 10 9 4 12 0 5 8 8 1 4 4 1 0 0 1 0
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.1 ms, runtime work 339 us avg, 339 us max | so far 3 s drawing, 10 stalls, 5 over 50 ms, longest 315.1 ms, work max 13116 us
perf: touch on android.widget.TextView, which has no touch handler
perf: tap to frame 4.3 ms (The app hit an error (Handler):
perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 31.3 ms, runtime work 503 us avg, 503 us max | so far 4 s drawing, 11 stalls, 5 over 50 ms, longest 315.1 ms, work max 13116 us
## last lines of the app's output
    at java.lang.Thread.run(Thread.java:837)
2026-12-22 10:23:23.592 UEIndianRunner[15760:277041] droid-thread: Thread-15 RUNNABLE
2026-12-22 10:23:23.592 UEIndianRunner[15760:277041] droid-thread: GameThread TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:991)
    at com.epicgames.ue4.MessageBox01.show(Unknown Source)
2026-12-22 10:23:23.592 UEIndianRunner[15760:277041] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:442)
    at lab.droid.ios.Main.main(Main.java:113)
2026-12-22 10:23:23.592 UEIndianRunner[15760:277041] droid-thread: OkHttp ConnectionPool TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1201)
    at sun.misc.Unsafe.park(Unsafe.java:397)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:197)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.awaitNanos(AbstractQueuedSynchronizer.java:2056)
    at java.util.concurrent.LinkedBlockingQueue.poll(LinkedBlockingQueue.java:435)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1036)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1097)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:587)
    at java.lang.Thread.run(Thread.java:837)
2026-12-22 10:23:23.593 UEIndianRunner[15760:277041] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:364)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:231)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:208)
    at java.lang.Thread.run(Thread.java:837)
2026-12-22 10:24:05.767 UEIndianRunner[15760:276645] perf: touch on android.widget.TextView, which has no touch handler
2026-12-22 10:24:05.783 UEIndianRunner[15760:276645] perf: tap to frame 4.3 ms (The app hit an error (Handler):

java.lang.NullPointerException
	at com.epicgames.ue4.GameActivity$8.run(Unknown Source)
	at android.os.Handler$Task.run(Handler.java:38)
	at android.os.Looper.loop(Looper.java:39)
	at android.os.HandlerThread.run(HandlerThread.java:14)


Tap to dismiss.)
2026-12-22 10:24:05.991 UEIndianRunner[15760:276645] perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 31.3 ms, runtime work 503 us avg, 503 us max | so far 4 s drawing, 11 stalls, 5 over 50 ms, longest 315.1 ms, work max 13116 us
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:364)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:231)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:208)
    at java.lang.Thread.run(Thread.java:837)
2026-12-22 10:24:05.341 Df UEIndianRunner[15760:438a5] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.duckyisc00l.ueindianrunner-default
2026-12-22 10:24:05.342 Df UEIndianRunner[15760:438a5] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d14870; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-22 10:24:05.343 Df UEIndianRunner[15760:438a5] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-22 10:24:05.343 Df UEIndianRunner[15760:438a5] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x118409eb0>; contextId: 0xAB8F1C26
2026-12-22 10:24:05.348 Df UEIndianRunner[15760:438a5] perf: touch on android.widget.TextView, which has no touch handler
2026-12-22 10:24:05.359 Df UEIndianRunner[15760:438a5] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d14870; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-22 10:24:05.359 Df UEIndianRunner[15760:438a5] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-22 10:24:05.359 Df UEIndianRunner[15760:438a5] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x118409eb0>; contextId: 0xAB8F1C26
2026-12-22 10:24:05.360 Df UEIndianRunner[15760:438a5] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d14870; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-22 10:24:05.364 Df UEIndianRunner[15760:438a5] perf: tap to frame 4.3 ms (The app hit an error (Handler):

java.lang.NullPointerException
	at com.epicgames.ue4.GameActivity$8.run(Unknown Source)
	at android.os.Handler$Task.run(Handler.java:38)
	at android.os.Looper.loop(Looper.java:39)
	at android.os.HandlerThread.run(HandlerThread.java:14)


Tap to dismiss.)
2026-12-22 10:24:05.572 Df UEIndianRunner[15760:438a5] perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 31.3 ms, runtime work 503 us avg, 503 us max | so far 4 s drawing, 11 stalls, 5 over 50 ms, longest 315.1 ms, work max 13116 us
## where the time went
+0s start
+5s signed
+8s booted, home screen up
+10s installed
+12s launched
+63s watched 45s
+63s input tool ready
+116s steps done
+124s recording turned into GIF and contact sheet
+126s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+3s] AXe ready: v2.3.0
[+10s] Pillow ready
[+26s] frames.swift compiled
[+26s] all ready
