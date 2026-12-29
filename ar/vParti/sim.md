SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.vparti (vParti)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
app launched with: -AppleLanguages (ar) -AppleLocale ar_SA
com.duckyisc00l.vparti: 64273
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: Parti | KGV: 0 GGT: 1 #: 0 | 1 | Aktueller Divisor
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:31: lx: dlsym kDartVmSnapshotData: not found
sim-console.log:32: lx: dlsym kDartVmSnapshotInstructions: not found
sim-console.log:33: lx: dlsym kDartIsolateSnapshotData: not found
sim-console.log:34: lx: dlsym kDartIsolateSnapshotInstructions: not found
sim-console.log:47: droid-missing: system service textservices   [x2 similar]
sim-applog.log:12: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:83: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:97: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:151: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:152: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 1.3 s (loading the program; ps gives whole seconds)
perf: probe on
perf: slow draw 283 ms in android.widget.FrameLayout#ffffffff 0x0
perf: first frame 3030 ms after launch, 1034 ms after main()
perf: startup (ms after main): app delegate 106, didFinishLaunching 275, native libraries 294, droid start 421, Application made 422, providers 422, Application.onCreate 429, window 439, MainActivity resumed 1024, MainActivity.onCreate 1024, first frame 1034
perf: stall 136 ms = app code (taps, posts) 132 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 283 ms (1 views), other 0 ms
perf: flat views 1, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 91 ms (background, from main())
perf: 41 frames, main thread stalls 7 over 16.7 ms, 1 over 50 ms, longest 136.6 ms, runtime work 66 us avg, 132 us max | so far 1 s drawing, 7 stalls, 1 over 50 ms, longest 136.6 ms, work max 132 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.8 ms, runtime work 64 us avg, 147 us max | so far 2 s drawing, 8 stalls, 1 over 50 ms, longest 136.6 ms, work max 147 us
perf: 17 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.0 ms, runtime work 949 us avg, 15541 us max | so far 3 s drawing, 9 stalls, 1 over 50 ms, longest 136.6 ms, work max 15541 us
perf: warmed fallback fonts in 659 ms (background), each ms: 91 70 18 7 4 22 4 8 2 7 1 1 0 0 9 0 1 0
perf: text input warmed in 42 ms
perf: startup at 15 s (ms after main): app delegate 106, didFinishLaunching 275, native libraries 294, droid start 421, Application made 422, providers 422, Application.onCreate 429, window 439, MainActivity resumed 1024, MainActivity.onCreate 1024, text input warmed 5494
## last lines of the app's output
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 11:05:08.777 vParti[64273:170071] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 11:05:08.778 vParti[64273:170071] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:2)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:37)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 11:05:08.778 vParti[64273:170071] droid-thread: 1.raster RUNNABLE
2026-12-29 11:05:08.778 vParti[64273:170071] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:207)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 11:05:08.778 vParti[64273:170071] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:65653)
2026-12-29 11:05:08.779 vParti[64273:170071] droid-thread: 1.ui RUNNABLE
2026-12-29 11:05:08.779 vParti[64273:170071] droid-thread: flutter-worker-0 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:196)
    at java.util.concurrent.SynchronousQueue$TransferStack.awaitFulfill(SynchronousQueue.java)
    at java.util.concurrent.SynchronousQueue$TransferStack.transfer(SynchronousQueue.java:348)
    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:5006)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:66661)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java:0)
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 11:05:08.678 Df vParti[64273:29857] droid-thread: 1.raster RUNNABLE
2026-12-29 11:05:08.678 Df vParti[64273:29857] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:207)
    at java.lang.Thread.run(Thread.java:0)
2026-12-29 11:05:08.678 Df vParti[64273:29857] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:65653)
2026-12-29 11:05:08.678 Df vParti[64273:29857] droid-thread: 1.ui RUNNABLE
2026-12-29 11:05:08.679 Df vParti[64273:29857] droid-thread: flutter-worker-0 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:196)
    at java.util.concurrent.SynchronousQueue$TransferStack.awaitFulfill(SynchronousQueue.java)
    at java.util.concurrent.SynchronousQueue$TransferStack.transfer(SynchronousQueue.java:348)
    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:5006)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:66661)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java:0)
## where the time went
+0s start
+2s signed
+6s booted, home screen up
+8s installed
+9s launched
+27s watched 15s
+27s input tool ready
+35s steps done
+48s recording turned into GIF and contact sheet
+49s logs read, done
