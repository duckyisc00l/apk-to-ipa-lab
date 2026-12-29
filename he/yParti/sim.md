SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.yparti (yParti)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
app launched with: -AppleLanguages (he) -AppleLocale he_IL
com.duckyisc00l.yparti: 55309
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: Parti
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:30: lx: dlsym kDartVmSnapshotData: not found
sim-console.log:31: lx: dlsym kDartVmSnapshotInstructions: not found
sim-console.log:32: lx: dlsym kDartIsolateSnapshotData: not found
sim-console.log:33: lx: dlsym kDartIsolateSnapshotInstructions: not found
sim-console.log:46: droid-missing: system service textservices   [x2 similar]
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:81: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:97: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:150: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:151: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 2 s, process start to main() 3.8 s (loading the program; ps gives whole seconds)
perf: probe on
perf: slow draw 102 ms in android.widget.FrameLayout#ffffffff 0x0
perf: first frame 7800 ms after launch, 2265 ms after main()
perf: startup (ms after main): app delegate 248, didFinishLaunching 699, native libraries 770, droid start 1073, Application made 1075, providers 1075, Application.onCreate 1098, window 1148, MainActivity resumed 2221, MainActivity.onCreate 2221, first frame 2265
perf: stall 530 ms = app code (taps, posts) 494 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 114 ms (7 views), other 0 ms
perf: flat views 1, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 52 ms = app code (taps, posts) 1 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 51 ms
perf: warmed the main font in 671 ms (background, from main())
perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
perf: stall 51 ms = app code (taps, posts) 49 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1 ms
perf: stall 239 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 239 ms
perf: 5 frames, main thread stalls 5 over 16.7 ms, 5 over 50 ms, longest 530.4 ms, runtime work 43 us avg, 65 us max | so far 1 s drawing, 5 stalls, 5 over 50 ms, longest 530.4 ms, work max 65 us
perf: 56 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 31.2 ms, runtime work 100 us avg, 842 us max | so far 2 s drawing, 9 stalls, 5 over 50 ms, longest 530.4 ms, work max 842 us
perf: 34 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 47.2 ms, runtime work 1370 us avg, 43915 us max | so far 3 s drawing, 11 stalls, 5 over 50 ms, longest 530.4 ms, work max 43915 us
perf: warmed fallback fonts in 709 ms (background), each ms: 100 63 29 6 4 50 4 4 18 8 3 7 0 0 1 0 9 0
perf: text input warmed in 59 ms
perf: stall 67 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 67 ms
perf: startup at 15 s (ms after main): app delegate 248, didFinishLaunching 699, native libraries 770, droid start 1073, Application made 1075, providers 1075, Application.onCreate 1098, window 1148, MainActivity resumed 2221, MainActivity.onCreate 2221, text input warmed 6221
## last lines of the app's output
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:35:49.893 yParti[55309:151103] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:35:49.893 yParti[55309:151103] droid-thread: flutter-worker-0 TIMED_WAITING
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
2026-12-29 13:35:49.893 yParti[55309:151103] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:35:49.894 yParti[55309:151103] droid-thread: flutter-worker-1 TIMED_WAITING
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
2026-12-29 13:35:49.894 yParti[55309:151103] droid-thread: 1.ui RUNNABLE
2026-12-29 13:35:59.899 yParti[55309:150916] ax: check ok, 0 views hold painted text, 0 elements
## app's system log (last lines, full in sim-applog.log)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:35:49.893 Df yParti[55309:24e3f] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:35:49.894 Df yParti[55309:24e3f] droid-thread: flutter-worker-1 TIMED_WAITING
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
2026-12-29 13:35:49.894 Df yParti[55309:24e3f] droid-thread: 1.ui RUNNABLE
2026-12-29 13:35:59.899 Df yParti[55309:24d84] ax: check ok, 0 views hold painted text, 0 elements
## where the time went
+0s start
+6s signed
+17s booted, home screen up
+20s installed
+26s launched
+52s watched 15s
+52s input tool ready
+67s steps done
+96s recording turned into GIF and contact sheet
+102s logs read, done
