SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.yparti (yParti)
simulator: iPhone SE FAEF6A23-0D55-4EAC-ACE3-5FE0CA27273A
Mach-O 64-bit executable arm64
com.duckyisc00l.yparti: 17649
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: Parti
after the steps: still running
fps: no motion seen (2 frames decoded)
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
sim-applog.log:20: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 72720 [021C0BF8-EDD4-395A-B281-2CC7A26F742F]: 0x7d
sim-applog.log:125: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:126: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 1.7 s (loading the program; ps gives whole seconds)
perf: probe on
perf: flat views 1, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 2593 ms after launch, 883 ms after main()
perf: startup (ms after main): app delegate 50, didFinishLaunching 368, native libraries 383, droid start 510, Application made 510, providers 510, Application.onCreate 517, window 525, MainActivity resumed 859, MainActivity.onCreate 859, first frame 883
perf: stall 248 ms = app code (taps, posts) 229 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 39 ms (7 views), other 0 ms
perf: warmed the main font in 67 ms (background, from main())
perf: 36 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 248.2 ms, runtime work 55 us avg, 113 us max | so far 1 s drawing, 3 stalls, 1 over 50 ms, longest 248.2 ms, work max 113 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.6 ms, runtime work 61 us avg, 157 us max | so far 2 s drawing, 3 stalls, 1 over 50 ms, longest 248.2 ms, work max 157 us
perf: 23 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.4 ms, runtime work 801 us avg, 17290 us max | so far 3 s drawing, 4 stalls, 1 over 50 ms, longest 248.2 ms, work max 17290 us
perf: warmed fallback fonts in 636 ms (background), each ms: 129 71 10 4 6 6 0 1 2 5 0 0 0 0 0 0 6 0
perf: text input warmed in 16 ms
perf: startup at 15 s (ms after main): app delegate 50, didFinishLaunching 368, native libraries 383, droid start 510, Application made 510, providers 510, Application.onCreate 517, window 525, MainActivity resumed 859, MainActivity.onCreate 859, text input warmed 5556
## last lines of the app's output
    at java.util.concurrent.SynchronousQueue$TransferStack.transfer(SynchronousQueue.java)
    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:910)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:19:35.289 yParti[17649:52442] droid-thread: flutter-worker-1 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:196)
    at java.util.concurrent.SynchronousQueue$TransferStack.awaitFulfill(SynchronousQueue.java)
    at java.util.concurrent.SynchronousQueue$TransferStack.transfer(SynchronousQueue.java)
    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:910)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:19:35.289 yParti[17649:52442] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:19:35.290 yParti[17649:52442] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:357)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:19:35.290 yParti[17649:52442] droid-thread: 1.ui RUNNABLE
2026-12-29 13:19:35.290 yParti[17649:52442] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:19:45.260 yParti[17649:52302] ax: check ok, 0 views hold painted text, 0 elements
## app's system log (last lines, full in sim-applog.log)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:19:35.074 Df yParti[17649:ccda] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:19:35.074 Df yParti[17649:ccda] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:357)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:19:35.074 Df yParti[17649:ccda] droid-thread: 1.ui RUNNABLE
2026-12-29 13:19:35.075 Df yParti[17649:ccda] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:19:45.039 Df yParti[17649:cc4e] ax: check ok, 0 views hold painted text, 0 elements
## where the time went
+0s start
+4s signed
+8s booted, home screen up
+9s installed
+11s launched
+32s watched 15s
+32s input tool ready
+44s steps done
+73s recording turned into GIF and contact sheet
+77s logs read, done
