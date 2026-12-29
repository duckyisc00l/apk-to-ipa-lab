SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.yreadme (yReadMe)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.yreadme: 57728
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot main
ui main: Read Me Offline | Read Me | archive | settings | In any app, tap Share and pick Read Me Offline to add a link | Vertical scroll bar, 1 page | 0% | The app hit an error (uncaught on DefaultDispatcher-worker-1
after the steps: still running
fps: no motion seen (5 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:79: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:80: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:89: droid-crash: uncaught on DefaultDispatcher-worker-1: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:98: droid-crash: uncaught on DefaultDispatcher-worker-1 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:99: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:130: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:146: I/lx-jni: native first called: initHybrid(Lcom/facebook/react/runtime/JSRuntimeFactory;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/modules/core/JavaTimerManager;Lcom/facebook/react/runtime/JSTimerExecutor;Lcom/facebook/react/interfaces/exceptionmana
sim-console.log:183: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaViewManager   [x2 similar]
sim-console.log:184: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class rz0   [x2 similar]
sim-console.log:185: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaProviderManager   [x2 similar]
sim-console.log:186: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class n90   [x2 similar]
sim-console.log:196: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager   [x2 similar]
sim-console.log:197: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.virtual.view.ReactVirtualViewManager   [x2 similar]
sim-console.log:198: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.ReactTextInputManager   [x2 similar]
sim-console.log:201: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollViewManager   [x2 similar]
sim-console.log:211: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager   [x2 similar]
sim-console.log:213: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactScrollViewManager   [x2 similar]
sim-console.log:217: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactTextViewManager   [x2 similar]
sim-console.log:218: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.image.ReactImageManager   [x2 similar]
sim-console.log:219: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.safeareaview.ReactSafeAreaViewManager   [x2 similar]
sim-console.log:220: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager   [x2 similar]
sim-console.log:221: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.ReactProgressBarViewManager   [x2 similar]
sim-console.log:222: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.drawer.ReactDrawerLayoutManager   [x2 similar]
... and 50 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 3.9 s (loading the program; ps gives whole seconds)
perf: probe on
perf: flat views 3, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 89 ms (background, from main())
perf: first frame 5028 ms after launch, 793 ms after main()
perf: startup (ms after main): app delegate 48, didFinishLaunching 269, native libraries 317, droid start 479, Application made 483, providers 527, Application.onCreate 552, window 562, MainActivity resumed 692, MainActivity.onCreate 692, first frame 793
perf: stall 128 ms = app code (taps, posts) 38 ms (inflating 2 ms, 1 layouts), frame pass 0 ms (measure+layout 7 ms), drawing 87 ms (9 views), other 2 ms
perf: stall 101 ms = app code (taps, posts) 1 ms (inflating 0 ms, 0 layouts), frame pass 1 ms (measure+layout 1 ms), drawing 0 ms (1 views), other 98 ms
perf: stall 68 ms = app code (taps, posts) 47 ms (inflating 0 ms, 0 layouts), frame pass 47 ms (measure+layout 0 ms), drawing 0 ms (7 views), other 0 ms
perf: 40 frames, main thread stalls 8 over 16.7 ms, 3 over 50 ms, longest 128.6 ms, runtime work 1562 us avg, 47220 us max | so far 1 s drawing, 8 stalls, 3 over 50 ms, longest 128.6 ms, work max 47220 us
perf: warmed 38 view classes in 1 ms (background)
perf: 57 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 22.2 ms, runtime work 78 us avg, 134 us max | so far 2 s drawing, 10 stalls, 3 over 50 ms, longest 128.6 ms, work max 47220 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 95 us avg, 1014 us max | so far 3 s drawing, 10 stalls, 3 over 50 ms, longest 128.6 ms, work max 47220 us
perf: warmed fallback fonts in 428 ms (background), each ms: 4 2 3 1 2 3 0 0 5 2 1 1 0 1 0 0 0 0
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 92 us avg, 298 us max | so far 4 s drawing, 10 stalls, 3 over 50 ms, longest 128.6 ms, work max 47220 us
perf: text input warmed in 96 ms
perf: stall 101 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 101 ms
perf: 54 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 101.9 ms, runtime work 104 us avg, 673 us max | so far 5 s drawing, 11 stalls, 4 over 50 ms, longest 128.6 ms, work max 47220 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 127 us avg, 1215 us max | so far 6 s drawing, 11 stalls, 4 over 50 ms, longest 128.6 ms, work max 47220 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 81 us avg, 179 us max | so far 7 s drawing, 11 stalls, 4 over 50 ms, longest 128.6 ms, work max 47220 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 80 us avg, 178 us max | so far 8 s drawing, 11 stalls, 4 over 50 ms, longest 128.6 ms, work max 47220 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 84 us avg, 218 us max | so far 9 s drawing, 11 stalls, 4 over 50 ms, longest 128.6 ms, work max 47220 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 69 us avg, 135 us max | so far 10 s drawing, 11 stalls, 4 over 50 ms, longest 128.6 ms, work max 47220 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 71 us avg, 131 us max | so far 11 s drawing, 11 stalls, 4 over 50 ms, longest 128.6 ms, work max 47220 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 69 us avg, 154 us max | so far 12 s drawing, 11 stalls, 4 over 50 ms, longest 128.6 ms, work max 47220 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 79 us avg, 166 us max | so far 13 s drawing, 11 stalls, 4 over 50 ms, longest 128.6 ms, work max 47220 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 79 us avg, 254 us max | so far 14 s drawing, 11 stalls, 4 over 50 ms, longest 128.6 ms, work max 47220 us
perf: startup at 15 s (ms after main): app delegate 48, didFinishLaunching 269, native libraries 317, droid start 479, Application made 483, providers 527, Application.onCreate 552, window 562, MainActivity resumed 692, MainActivity.onCreate 692, text input warmed 5674
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.4 ms, runtime work 101 us avg, 694 us max | so far 15 s drawing, 11 stalls, 4 over 50 ms, longest 128.6 ms, work max 47220 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 21.2 ms, runtime work 83 us avg, 142 us max | so far 16 s drawing, 12 stalls, 4 over 50 ms, longest 128.6 ms, work max 47220 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 90 us avg, 288 us max | so far 17 s drawing, 12 stalls, 4 over 50 ms, longest 128.6 ms, work max 47220 us
perf: 56 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 86 us avg, 180 us max | so far 18 s drawing, 12 stalls, 4 over 50 ms, longest 128.6 ms, work max 47220 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 67 us avg, 105 us max | so far 19 s drawing, 12 stalls, 4 over 50 ms, longest 128.6 ms, work max 47220 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 74 us avg, 130 us max | so far 20 s drawing, 12 stalls, 4 over 50 ms, longest 128.6 ms, work max 47220 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 72 us avg, 143 us max | so far 21 s drawing, 12 stalls, 4 over 50 ms, longest 128.6 ms, work max 47220 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 71 us avg, 148 us max | so far 22 s drawing, 12 stalls, 4 over 50 ms, longest 128.6 ms, work max 47220 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 72 us avg, 308 us max | so far 23 s drawing, 12 stalls, 4 over 50 ms, longest 128.6 ms, work max 47220 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 69 us avg, 148 us max | so far 24 s drawing, 12 stalls, 4 over 50 ms, longest 128.6 ms, work max 47220 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.0 ms, runtime work 71 us avg, 115 us max | so far 25 s drawing, 12 stalls, 4 over 50 ms, longest 128.6 ms, work max 47220 us
## last lines of the app's output
    at java.util.concurrent.DelayQueue.take(DelayQueue.java:188)
    at android.os.Looper.loop(Looper.java:43)
    at com.facebook.react.bridge.queue.MessageQueueThreadImpl$Companion.startNewBackgroundThread$lambda$0(Unknown Source)
    at com.facebook.react.bridge.queue.MessageQueueThreadImpl$Companion.a(Unknown Source)
    at e2.run(Unknown Source)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:17:51.464 yReadMe[57728:158777] droid-thread: HybridData DestructorThread WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:165)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:8292)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at com.facebook.jni.DestructorThread$1.run(Unknown Source)
2026-12-29 12:17:51.464 yReadMe[57728:158777] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:53)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:17:51.464 yReadMe[57728:158777] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3268)
    at yj.run(Unknown Source)
2026-12-29 12:17:51.464 yReadMe[57728:158777] droid-thread: pool-1-thread-1 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:0)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:17:51.620 yReadMe[57728:158625] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 74 us avg, 130 us max | so far 20 s drawing, 12 stalls, 4 over 50 ms, longest 128.6 ms, work max 47220 us
2026-12-29 12:17:52.622 yReadMe[57728:158625] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 72 us avg, 143 us max | so far 21 s drawing, 12 stalls, 4 over 50 ms, longest 128.6 ms, work max 47220 us
2026-12-29 12:17:53.626 yReadMe[57728:158625] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 71 us avg, 148 us max | so far 22 s drawing, 12 stalls, 4 over 50 ms, longest 128.6 ms, work max 47220 us
2026-12-29 12:17:54.627 yReadMe[57728:158625] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 72 us avg, 308 us max | so far 23 s drawing, 12 stalls, 4 over 50 ms, longest 128.6 ms, work max 47220 us
2026-12-29 12:17:55.630 yReadMe[57728:158625] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 69 us avg, 148 us max | so far 24 s drawing, 12 stalls, 4 over 50 ms, longest 128.6 ms, work max 47220 us
2026-12-29 12:17:56.633 yReadMe[57728:158625] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.0 ms, runtime work 71 us avg, 115 us max | so far 25 s drawing, 12 stalls, 4 over 50 ms, longest 128.6 ms, work max 47220 us
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:17:51.147 Df yReadMe[57728:26c39] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3268)
    at yj.run(Unknown Source)
2026-12-29 12:17:51.147 Df yReadMe[57728:26c39] droid-thread: pool-1-thread-1 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:0)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:17:51.304 Df yReadMe[57728:26ba1] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 74 us avg, 130 us max | so far 20 s drawing, 12 stalls, 4 over 50 ms, longest 128.6 ms, work max 47220 us
2026-12-29 12:17:52.305 Df yReadMe[57728:26ba1] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 72 us avg, 143 us max | so far 21 s drawing, 12 stalls, 4 over 50 ms, longest 128.6 ms, work max 47220 us
2026-12-29 12:17:53.310 Df yReadMe[57728:26ba1] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 71 us avg, 148 us max | so far 22 s drawing, 12 stalls, 4 over 50 ms, longest 128.6 ms, work max 47220 us
2026-12-29 12:17:54.310 Df yReadMe[57728:26ba1] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 72 us avg, 308 us max | so far 23 s drawing, 12 stalls, 4 over 50 ms, longest 128.6 ms, work max 47220 us
2026-12-29 12:17:55.314 Df yReadMe[57728:26ba1] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 69 us avg, 148 us max | so far 24 s drawing, 12 stalls, 4 over 50 ms, longest 128.6 ms, work max 47220 us
2026-12-29 12:17:56.316 Df yReadMe[57728:26ba1] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.0 ms, runtime work 71 us avg, 115 us max | so far 25 s drawing, 12 stalls, 4 over 50 ms, longest 128.6 ms, work max 47220 us
## where the time went
+0s start
+2s signed
+5s booted, home screen up
+6s installed
+7s launched
+26s watched 15s
+26s input tool ready
+35s steps done
+50s recording turned into GIF and contact sheet
+52s logs read, done
