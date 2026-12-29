SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dparti (dParti)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.dparti: 33243
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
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
sim-console.log:65: objc[33243]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x112720310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:7: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:86: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:100: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:143: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:144: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start -0 s, process start to main() 1.8 s (loading the program; ps gives whole seconds)
perf: probe on
perf: warmed the main font in 126 ms (background, from main())
perf: flat views 1, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 2591 ms after launch, 897 ms after main()
perf: startup (ms after main): app delegate 50, didFinishLaunching 195, native libraries 222, droid start 483, Application made 483, providers 483, Application.onCreate 490, window 506, MainActivity resumed 859, MainActivity.onCreate 859, first frame 897
perf: stall 186 ms = app code (taps, posts) 155 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 54 ms (7 views), other 0 ms
perf: stall 108 ms = app code (taps, posts) 95 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 12 ms
perf: 38 frames, main thread stalls 3 over 16.7 ms, 2 over 50 ms, longest 186.1 ms, runtime work 52 us avg, 173 us max | so far 1 s drawing, 3 stalls, 2 over 50 ms, longest 186.1 ms, work max 173 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.7 ms, runtime work 52 us avg, 100 us max | so far 2 s drawing, 4 stalls, 2 over 50 ms, longest 186.1 ms, work max 173 us
perf: 18 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.7 ms, runtime work 931 us avg, 16175 us max | so far 3 s drawing, 5 stalls, 2 over 50 ms, longest 186.1 ms, work max 16175 us
perf: warmed fallback fonts in 616 ms (background), each ms: 87 77 11 7 3 7 0 1 4 6 1 0 10 0 1 0 0 1
perf: text input warmed in 14 ms
perf: startup at 15 s (ms after main): app delegate 50, didFinishLaunching 195, native libraries 222, droid start 483, Application made 483, providers 483, Application.onCreate 490, window 506, MainActivity resumed 859, MainActivity.onCreate 859, text input warmed 5531
## last lines of the app's output
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 08:28:23.328 dParti[33243:96335] droid-thread: 1.raster RUNNABLE
2026-12-29 08:28:23.328 dParti[33243:96335] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 08:28:23.329 dParti[33243:96335] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:85)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 08:28:23.329 dParti[33243:96335] droid-thread: flutter-worker-0 TIMED_WAITING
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
2026-12-29 08:28:23.329 dParti[33243:96335] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:1253)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 08:28:23.329 dParti[33243:96335] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:197)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java:0)
## app's system log (last lines, full in sim-applog.log)
2026-12-29 08:28:23.329 Df dParti[33243:1784f] droid-thread: flutter-worker-0 TIMED_WAITING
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
2026-12-29 08:28:23.329 Df dParti[33243:1784f] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:1253)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 08:28:23.329 Df dParti[33243:1784f] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:197)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java:0)
## where the time went
+0s start
+4s signed
+6s booted, home screen up
+7s installed
+9s launched
+27s watched 15s
+27s input tool ready
+35s steps done
+49s recording turned into GIF and contact sheet
+51s logs read, done
