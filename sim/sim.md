SUMMARY: FAIL. launched, still running, crash reports 0, steps 1 ok / 2 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.fparti (fParti)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.fparti: 19848
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot 0-start
swipe 50%,75% -> 50%,30% (input stopped part way: may have gone through)
swipe 50%,30% -> 50%,75% FAILED: Error: The input was refused. No input was sent.
shot 1-after-scroll
tap 50% 50% FAILED: Error: The input was refused. No input was sent.
shot 2-after-tap
after the steps: still running
fps: no motion seen (60 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
## input errors (last lines)
Error: The input was refused. No input was sent.
input: AXe restarted
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:28: lx: dlsym kDartVmSnapshotData: not found
sim-console.log:29: lx: dlsym kDartVmSnapshotInstructions: not found
sim-console.log:30: lx: dlsym kDartIsolateSnapshotData: not found
sim-console.log:31: lx: dlsym kDartIsolateSnapshotInstructions: not found
sim-console.log:44: droid-missing: system service textservices   [x2 similar]
sim-console.log:221: droid-missing: android.view.View.requestUnbufferedDispatch()   [x2 similar]
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:84: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:98: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:142: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:143: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: probe on
perf: first frame 2792 ms after launch, 844 ms after main()
perf: stall 221 ms = app code (taps, posts) 193 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 40 ms (7 views), other 0 ms
perf: flat views 1, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 125 ms (background, from main())
perf: 39 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 221.6 ms, runtime work 54 us avg, 173 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 221.6 ms, work max 173 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 52 us avg, 106 us max | so far 2 s drawing, 2 stalls, 1 over 50 ms, longest 221.6 ms, work max 173 us
perf: text input warmed in 87 ms
perf: stall 93 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 93 ms
perf: 21 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 93.0 ms, runtime work 1137 us avg, 23201 us max | so far 3 s drawing, 4 stalls, 2 over 50 ms, longest 221.6 ms, work max 23201 us
perf: warmed fallback fonts in 603 ms (background), each ms: 88 68 8 5 4 11 0 4 6 3 1 3 1 6 0 0 0 0
perf: stall 119 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 119 ms
perf: stall 117 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 117 ms
perf: stall 152 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 152 ms
perf: touch on io.flutter.embedding.android.t, which took it
perf: stall 105 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (1 views), other 104 ms
perf: stall 54 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 54 ms
perf: tap redrew nothing in the runtime within 300 ms (#100000: a native control, or nothing to change)
## last lines of the app's output
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:277)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-28 18:33:53.305 fParti[19848:68720] droid-thread: flutter-worker-0 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:21488)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:196)
    at java.util.concurrent.SynchronousQueue$TransferStack.awaitFulfill(SynchronousQueue.java:304)
    at java.util.concurrent.SynchronousQueue$TransferStack.transfer(SynchronousQueue.java:348)
    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:5006)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:66571)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-28 18:33:53.305 fParti[19848:68720] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-28 18:33:53.305 fParti[19848:68720] droid-thread: 1.ui RUNNABLE
2026-12-28 18:33:53.306 fParti[19848:68720] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-28 18:33:54.689 fParti[19848:68467] perf: stall 119 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 119 ms
2026-12-28 18:33:54.806 fParti[19848:68467] perf: stall 117 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 117 ms
2026-12-28 18:33:55.690 fParti[19848:68467] perf: stall 152 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 152 ms
2026-12-28 18:34:56.332 fParti[19848:68467] droid-missing: android.view.View.requestUnbufferedDispatch()
I/lx-jni: native first called: nativeDispatchPointerDataPacket(JLjava/nio/ByteBuffer;I)V
2026-12-28 18:34:56.342 fParti[19848:68467] perf: touch on io.flutter.embedding.android.t, which took it
2026-12-28 18:34:56.347 fParti[19848:68467] perf: stall 105 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (1 views), other 104 ms
2026-12-28 18:34:56.402 fParti[19848:68467] perf: stall 54 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 54 ms
2026-12-28 18:34:57.686 fParti[19848:68467] perf: tap redrew nothing in the runtime within 300 ms (#100000: a native control, or nothing to change)
I/lx: EGL: frame 30 shown (750x1294), middle pixel 239,245,234,255
## app's system log (last lines, full in sim-applog.log)
2026-12-28 18:34:56.551 Df fParti[19848:10b73] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-28 18:34:56.551 Df fParti[19848:10b73] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10a505870>; contextId: 0x646223E8
2026-12-28 18:34:56.702 Df fParti[19848:10b73] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d2d860; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-28 18:34:56.702 Df fParti[19848:10b73] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-28 18:34:56.702 Df fParti[19848:10b73] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10a505870>; contextId: 0x646223E8
2026-12-28 18:34:56.877 Df fParti[19848:10b73] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d2d860; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-28 18:34:56.877 Df fParti[19848:10b73] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-28 18:34:56.877 Df fParti[19848:10b73] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10a505870>; contextId: 0x646223E8
2026-12-28 18:34:56.903 Df fParti[19848:10b73] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d2d860; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-28 18:34:56.903 Df fParti[19848:10b73] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-28 18:34:56.904 Df fParti[19848:10b73] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10a505870>; contextId: 0x646223E8
2026-12-28 18:34:56.972 Df fParti[19848:10b73] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d2d860; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-28 18:34:56.972 Df fParti[19848:10b73] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-28 18:34:56.972 Df fParti[19848:10b73] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10a505870>; contextId: 0x646223E8
2026-12-28 18:34:57.013 Df fParti[19848:10b73] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d2d860; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-28 18:34:57.013 Df fParti[19848:10b73] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-28 18:34:57.013 Df fParti[19848:10b73] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10a505870>; contextId: 0x646223E8
2026-12-28 18:34:57.161 Df fParti[19848:10b73] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d2d860; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-28 18:34:57.161 Df fParti[19848:10b73] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-28 18:34:57.161 Df fParti[19848:10b73] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10a505870>; contextId: 0x646223E8
2026-12-28 18:34:57.310 Df fParti[19848:10b73] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d2d860; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-28 18:34:57.385 Df fParti[19848:10b73] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d2d860; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-28 18:34:57.385 Df fParti[19848:10b73] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-28 18:34:57.385 Df fParti[19848:10b73] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10a505870>; contextId: 0x646223E8
2026-12-28 18:34:57.686 Df fParti[19848:10b73] perf: tap redrew nothing in the runtime within 300 ms (#100000: a native control, or nothing to change)
## where the time went
+0s start
+0s simulator booted by prep.sh
+2s signed
+2s booted, home screen up
+4s installed
+7s launched
+57s watched 45s
+57s input tool ready
+320s steps done
+330s recording turned into GIF and contact sheet
+333s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.4.1
[+6s] simulator 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F: booting
[+15s] Pillow ready
[+152s] simulator booted
[+163s] frames.swift compiled
[+171s] fps.swift compiled
[+171s] all ready
