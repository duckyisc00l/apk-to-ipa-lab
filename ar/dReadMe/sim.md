SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dreadme (dReadMe)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
app launched with: -AppleLanguages (ar) -AppleLocale ar_SA
com.duckyisc00l.dreadme: 10445
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot main
ui main: Read Me Offline | Read Me | archive | settings | In any app, tap Share and pick Read Me Offline to add a link | Vertical scroll bar, 1 page | 0% | The app hit an error (uncaught on DefaultDispatcher-worker-1
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:77: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:78: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:87: droid-crash: uncaught on DefaultDispatcher-worker-1: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:96: droid-crash: uncaught on DefaultDispatcher-worker-1 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:97: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:129: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:147: I/lx-jni: native first called: initHybrid(Lcom/facebook/react/runtime/JSRuntimeFactory;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/modules/core/JavaTimerManager;Lcom/facebook/react/runtime/JSTimerExecutor;Lcom/facebook/react/interfaces/exceptionmana
sim-console.log:183: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaViewManager   [x2 similar]
sim-console.log:184: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class rz0   [x2 similar]
sim-console.log:191: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaProviderManager   [x2 similar]
sim-console.log:192: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class n90   [x2 similar]
sim-console.log:202: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager   [x2 similar]
sim-console.log:203: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.virtual.view.ReactVirtualViewManager   [x2 similar]
sim-console.log:204: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.ReactTextInputManager   [x2 similar]
sim-console.log:206: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollViewManager   [x2 similar]
sim-console.log:207: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager   [x2 similar]
sim-console.log:209: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactScrollViewManager   [x2 similar]
sim-console.log:213: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactTextViewManager   [x2 similar]
sim-console.log:214: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.image.ReactImageManager   [x2 similar]
sim-console.log:215: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.safeareaview.ReactSafeAreaViewManager   [x2 similar]
sim-console.log:216: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager   [x2 similar]
sim-console.log:217: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.ReactProgressBarViewManager   [x2 similar]
sim-console.log:218: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.drawer.ReactDrawerLayoutManager   [x2 similar]
... and 13 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start -1 s, process start to main() 2.1 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: flat views 3, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 2212 ms after launch, 665 ms after main()
perf: startup (ms after main): app delegate 77, didFinishLaunching 237, native libraries 252, droid start 367, Application made 369, providers 391, Application.onCreate 403, window 420, MainActivity resumed 652, MainActivity.onCreate 652, first frame 665
perf: warmed the main font in 75 ms (background, from main())
perf: stall 80 ms = app code (taps, posts) 44 ms (inflating 0 ms, 0 layouts), frame pass 44 ms (measure+layout 0 ms), drawing 1 ms (7 views), other 0 ms
perf: 50 frames, main thread stalls 7 over 16.7 ms, 1 over 50 ms, longest 80.9 ms, runtime work 1615 us avg, 44231 us max | so far 1 s drawing, 7 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
perf: warmed 38 view classes in 2 ms (background)
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.2 ms, runtime work 74 us avg, 327 us max | so far 2 s drawing, 8 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
perf: 56 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.3 ms, runtime work 79 us avg, 167 us max | so far 3 s drawing, 8 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
perf: warmed fallback fonts in 543 ms (background), each ms: 56 29 11 5 2 6 0 0 0 6 7 0 1 0 1 0 0 0
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 66 us avg, 116 us max | so far 4 s drawing, 8 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
perf: text input warmed in 10 ms
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.0 ms, runtime work 65 us avg, 123 us max | so far 5 s drawing, 8 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 66 us avg, 177 us max | so far 6 s drawing, 8 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 64 us avg, 113 us max | so far 7 s drawing, 8 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 73 us avg, 128 us max | so far 8 s drawing, 8 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 86 us avg, 498 us max | so far 9 s drawing, 8 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.3 ms, runtime work 102 us avg, 1341 us max | so far 10 s drawing, 8 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 73 us avg, 146 us max | so far 11 s drawing, 8 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 81 us avg, 158 us max | so far 12 s drawing, 8 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 80 us avg, 159 us max | so far 13 s drawing, 8 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 97 us avg, 1142 us max | so far 14 s drawing, 8 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
perf: startup at 15 s (ms after main): app delegate 77, didFinishLaunching 237, native libraries 252, droid start 367, Application made 369, providers 391, Application.onCreate 403, window 420, MainActivity resumed 652, MainActivity.onCreate 652, text input warmed 5448
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 71 us avg, 108 us max | so far 15 s drawing, 8 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 68 us avg, 99 us max | so far 16 s drawing, 8 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.4 ms, runtime work 68 us avg, 189 us max | so far 17 s drawing, 8 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 72 us avg, 166 us max | so far 18 s drawing, 8 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
perf: 56 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 88 us avg, 726 us max | so far 19 s drawing, 8 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 77 us avg, 128 us max | so far 20 s drawing, 8 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 78 us avg, 142 us max | so far 21 s drawing, 8 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 75 us avg, 126 us max | so far 22 s drawing, 8 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 66 us avg, 110 us max | so far 23 s drawing, 8 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 78 us avg, 139 us max | so far 24 s drawing, 8 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
## last lines of the app's output
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:52:34.500 dReadMe[10445:287755] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:52:34.500 dReadMe[10445:287755] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at yj.run(Unknown Source)
2026-12-29 08:52:34.501 dReadMe[10445:287755] droid-thread: mqt_v_native WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java)
    at java.util.concurrent.DelayQueue.take(DelayQueue.java:188)
    at android.os.Looper.loop(Looper.java)
    at com.facebook.react.bridge.queue.MessageQueueThreadImpl$Companion.startNewBackgroundThread$lambda$0(Unknown Source)
    at com.facebook.react.bridge.queue.MessageQueueThreadImpl$Companion.a(Unknown Source)
    at e2.run(Unknown Source)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:52:34.501 dReadMe[10445:287755] droid-thread: HybridData DestructorThread WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at com.facebook.jni.DestructorThread$1.run(Unknown Source)
2026-12-29 08:52:34.769 dReadMe[10445:287569] perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 77 us avg, 128 us max | so far 20 s drawing, 8 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
2026-12-29 08:52:35.769 dReadMe[10445:287569] perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 78 us avg, 142 us max | so far 21 s drawing, 8 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
2026-12-29 08:52:36.773 dReadMe[10445:287569] perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 75 us avg, 126 us max | so far 22 s drawing, 8 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
2026-12-29 08:52:37.779 dReadMe[10445:287569] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 66 us avg, 110 us max | so far 23 s drawing, 8 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
2026-12-29 08:52:38.785 dReadMe[10445:287569] perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 78 us avg, 139 us max | so far 24 s drawing, 8 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
## app's system log (last lines, full in sim-applog.log)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at yj.run(Unknown Source)
2026-12-29 08:52:34.501 Df dReadMe[10445:4640b] droid-thread: mqt_v_native WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java)
    at java.util.concurrent.DelayQueue.take(DelayQueue.java:188)
    at android.os.Looper.loop(Looper.java)
    at com.facebook.react.bridge.queue.MessageQueueThreadImpl$Companion.startNewBackgroundThread$lambda$0(Unknown Source)
    at com.facebook.react.bridge.queue.MessageQueueThreadImpl$Companion.a(Unknown Source)
    at e2.run(Unknown Source)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:52:34.501 Df dReadMe[10445:4640b] droid-thread: HybridData DestructorThread WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at com.facebook.jni.DestructorThread$1.run(Unknown Source)
2026-12-29 08:52:34.769 Df dReadMe[10445:46351] perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 77 us avg, 128 us max | so far 20 s drawing, 8 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
2026-12-29 08:52:35.769 Df dReadMe[10445:46351] perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 78 us avg, 142 us max | so far 21 s drawing, 8 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
2026-12-29 08:52:36.773 Df dReadMe[10445:46351] perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 75 us avg, 126 us max | so far 22 s drawing, 8 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
2026-12-29 08:52:37.779 Df dReadMe[10445:46351] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 66 us avg, 110 us max | so far 23 s drawing, 8 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
2026-12-29 08:52:38.785 Df dReadMe[10445:46351] perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 78 us avg, 139 us max | so far 24 s drawing, 8 stalls, 1 over 50 ms, longest 80.9 ms, work max 44231 us
## where the time went
+0s start
+1s signed
+4s booted, home screen up
+5s installed
+6s launched
+23s watched 15s
+23s input tool ready
+31s steps done
+42s recording turned into GIF and contact sheet
+43s logs read, done
