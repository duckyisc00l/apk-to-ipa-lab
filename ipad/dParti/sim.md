SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dparti (dParti)
simulator: iPad B162E23C-3E15-4C71-AEEE-BEE2161DE1D6
Mach-O 64-bit executable arm64
com.duckyisc00l.dparti: 82365
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 546x786 points (steps may give X and Y in points or as 50%)
shot main
ui main: Parti
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:27: lx: dlsym kDartVmSnapshotData: not found
sim-console.log:28: lx: dlsym kDartVmSnapshotInstructions: not found
sim-console.log:29: lx: dlsym kDartIsolateSnapshotData: not found
sim-console.log:30: lx: dlsym kDartIsolateSnapshotInstructions: not found
sim-console.log:43: droid-missing: system service textservices   [x2 similar]
sim-console.log:65: objc[82365]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x114340310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:84: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:90: [com.apple.UIKit:UIFocus] Failed to update focus with context <UIFocusUpdateContext: 0x10d510c80; previouslyFocusedItem: (nil); nextFocusedItem: (nil); focusHeading: None>. No additional info available.   [x4 similar]
sim-applog.log:100: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:152: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:153: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:218: [com.apple.BoardServices:XPCErrors] [C:3] Alloc com.apple.PointerUI.pointeruid.service
## smoothness (perf probe)
perf: before main(): launch command to process start -0 s, process start to main() 2.2 s (loading the program; ps gives whole seconds)
perf: probe on
perf: flat views 1, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 2742 ms after launch, 766 ms after main()
perf: startup (ms after main): app delegate 86, didFinishLaunching 274, native libraries 300, droid start 402, Application made 403, providers 403, Application.onCreate 410, window 416, MainActivity resumed 742, MainActivity.onCreate 742, first frame 766
perf: stall 159 ms = app code (taps, posts) 139 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 51 ms (7 views), other 0 ms
perf: warmed the main font in 62 ms (background, from main())
perf: stall 58 ms = app code (taps, posts) 56 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 2 ms
perf: stall 80 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 80 ms
perf: 33 frames, main thread stalls 10 over 16.7 ms, 3 over 50 ms, longest 159.0 ms, runtime work 61 us avg, 132 us max | so far 1 s drawing, 10 stalls, 3 over 50 ms, longest 159.0 ms, work max 132 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 28.1 ms, runtime work 58 us avg, 144 us max | so far 2 s drawing, 12 stalls, 3 over 50 ms, longest 159.0 ms, work max 144 us
perf: 17 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.8 ms, runtime work 866 us avg, 14194 us max | so far 3 s drawing, 13 stalls, 3 over 50 ms, longest 159.0 ms, work max 14194 us
perf: warmed fallback fonts in 454 ms (background), each ms: 7 1 1 2 1 1 0 2 3 1 0 0 6 0 0 6 2 0
perf: text input warmed in 15 ms
perf: startup at 15 s (ms after main): app delegate 86, didFinishLaunching 274, native libraries 300, droid start 402, Application made 403, providers 403, Application.onCreate 410, window 416, MainActivity resumed 742, MainActivity.onCreate 742, text input warmed 5440
## last lines of the app's output
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 09:19:23.598 dParti[82365:474748] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:1253)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 09:19:23.598 dParti[82365:474748] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:85)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 09:19:23.598 dParti[82365:474748] droid-thread: flutter-worker-1 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:165)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:196)
    at java.util.concurrent.SynchronousQueue$TransferStack.awaitFulfill(SynchronousQueue.java:426)
    at java.util.concurrent.SynchronousQueue$TransferStack.transfer(SynchronousQueue.java:348)
    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:910)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:6)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 09:19:23.598 dParti[82365:474748] droid-thread: 1.ui RUNNABLE
2026-12-29 09:19:23.598 dParti[82365:474748] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 09:19:23.598 dParti[82365:474748] droid-thread: 1.raster RUNNABLE
2026-12-29 09:19:23.598 dParti[82365:474748] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:197)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:2248)
    at java.lang.Thread.run(Thread.java:0)
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 09:19:23.598 Df dParti[82365:73e7c] droid-thread: flutter-worker-1 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:165)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:196)
    at java.util.concurrent.SynchronousQueue$TransferStack.awaitFulfill(SynchronousQueue.java:426)
    at java.util.concurrent.SynchronousQueue$TransferStack.transfer(SynchronousQueue.java:348)
    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:910)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:6)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 09:19:23.598 Df dParti[82365:73e7c] droid-thread: 1.ui RUNNABLE
2026-12-29 09:19:23.598 Df dParti[82365:73e7c] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 09:19:23.598 Df dParti[82365:73e7c] droid-thread: 1.raster RUNNABLE
2026-12-29 09:19:23.598 Df dParti[82365:73e7c] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:197)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:2248)
    at java.lang.Thread.run(Thread.java:0)
## where the time went
+0s start
+2s signed
+5s booted, home screen up
+6s installed
+8s launched
+26s watched 15s
+26s input tool ready
+35s steps done
+44s recording turned into GIF and contact sheet
+45s logs read, done
