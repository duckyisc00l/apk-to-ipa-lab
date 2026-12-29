SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.wreadme (wReadMe)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.wreadme: 76296
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: Read Me Offline | Read Me | archive | settings | In any app, tap Share and pick Read Me Offline to add a link | Vertical scroll bar, 1 page | 0% | The app hit an error (uncaught on DefaultDispatcher-worker-1
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:78: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:79: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:88: droid-crash: uncaught on DefaultDispatcher-worker-1: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:97: droid-crash: uncaught on DefaultDispatcher-worker-1 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:99: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:130: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:146: I/lx-jni: native first called: initHybrid(Lcom/facebook/react/runtime/JSRuntimeFactory;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/modules/core/JavaTimerManager;Lcom/facebook/react/runtime/JSTimerExecutor;Lcom/facebook/react/interfaces/exceptionmana
sim-console.log:191: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaViewManager   [x2 similar]
sim-console.log:192: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class rz0   [x2 similar]
sim-console.log:193: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaProviderManager   [x2 similar]
sim-console.log:194: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class n90   [x2 similar]
sim-console.log:204: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager   [x2 similar]
sim-console.log:205: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.virtual.view.ReactVirtualViewManager   [x2 similar]
sim-console.log:206: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.ReactTextInputManager   [x2 similar]
sim-console.log:208: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollViewManager   [x2 similar]
sim-console.log:209: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager   [x2 similar]
sim-console.log:212: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactScrollViewManager   [x2 similar]
sim-console.log:216: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactTextViewManager   [x2 similar]
sim-console.log:217: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.image.ReactImageManager   [x2 similar]
sim-console.log:218: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.safeareaview.ReactSafeAreaViewManager   [x2 similar]
sim-console.log:219: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager   [x2 similar]
sim-console.log:220: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.ReactProgressBarViewManager   [x2 similar]
sim-console.log:221: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.drawer.ReactDrawerLayoutManager   [x2 similar]
... and 12 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 2.1 s (loading the program; ps gives whole seconds)
perf: probe on
perf: flat views 3, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 110 ms (background, from main())
perf: first frame 4004 ms after launch, 1004 ms after main()
perf: startup (ms after main): app delegate 89, didFinishLaunching 328, native libraries 374, droid start 532, Application made 534, providers 609, Application.onCreate 634, window 648, MainActivity resumed 904, MainActivity.onCreate 905, first frame 1004
perf: stall 143 ms = app code (taps, posts) 42 ms (inflating 3 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 119 ms (9 views), other 0 ms
perf: stall 73 ms = app code (taps, posts) 39 ms (inflating 0 ms, 0 layouts), frame pass 39 ms (measure+layout 0 ms), drawing 0 ms (7 views), other 0 ms
perf: 47 frames, main thread stalls 8 over 16.7 ms, 2 over 50 ms, longest 143.7 ms, runtime work 1196 us avg, 39154 us max | so far 1 s drawing, 8 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
perf: warmed 38 view classes in 1 ms (background)
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 97 us avg, 304 us max | so far 2 s drawing, 8 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.5 ms, runtime work 87 us avg, 188 us max | so far 3 s drawing, 8 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
perf: warmed fallback fonts in 750 ms (background), each ms: 78 85 42 21 4 26 0 1 1 8 1 1 3 41 1 0 1 0
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 107 us avg, 307 us max | so far 4 s drawing, 8 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
perf: text input warmed in 34 ms
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 40.4 ms, runtime work 108 us avg, 399 us max | so far 5 s drawing, 9 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 108 us avg, 236 us max | so far 6 s drawing, 9 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 116 us avg, 515 us max | so far 7 s drawing, 9 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 119 us avg, 474 us max | so far 8 s drawing, 9 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 102 us avg, 593 us max | so far 9 s drawing, 9 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 112 us avg, 983 us max | so far 10 s drawing, 9 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 86 us avg, 191 us max | so far 11 s drawing, 9 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 106 us avg, 225 us max | so far 12 s drawing, 9 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 103 us avg, 211 us max | so far 13 s drawing, 9 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 100 us avg, 200 us max | so far 14 s drawing, 9 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
perf: startup at 15 s (ms after main): app delegate 89, didFinishLaunching 328, native libraries 374, droid start 532, Application made 534, providers 609, Application.onCreate 634, window 648, MainActivity resumed 904, MainActivity.onCreate 905, text input warmed 5694
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 106 us avg, 208 us max | so far 15 s drawing, 9 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 96 us avg, 185 us max | so far 16 s drawing, 9 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 96 us avg, 155 us max | so far 17 s drawing, 9 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 95 us avg, 376 us max | so far 18 s drawing, 9 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 95 us avg, 231 us max | so far 19 s drawing, 9 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.2 ms, runtime work 91 us avg, 152 us max | so far 20 s drawing, 10 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 103 us avg, 246 us max | so far 21 s drawing, 10 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 114 us avg, 421 us max | so far 22 s drawing, 10 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 99 us avg, 274 us max | so far 23 s drawing, 10 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 108 us avg, 164 us max | so far 24 s drawing, 10 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 102 us avg, 261 us max | so far 25 s drawing, 10 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 107 us avg, 302 us max | so far 26 s drawing, 10 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 93 us avg, 293 us max | so far 27 s drawing, 10 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 96 us avg, 226 us max | so far 28 s drawing, 10 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 92 us avg, 453 us max | so far 29 s drawing, 10 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
## last lines of the app's output
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:2717)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java)
    at java.util.concurrent.DelayQueue.take(DelayQueue.java:6644)
    at android.os.Looper.loop(Looper.java:65579)
    at com.facebook.react.bridge.queue.MessageQueueThreadImpl$Companion.startNewBackgroundThread$lambda$0(Unknown Source)
    at com.facebook.react.bridge.queue.MessageQueueThreadImpl$Companion.a(Unknown Source)
    at e2.run(Unknown Source)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:43:21.737 wReadMe[76296:204299] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:65665)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:43:21.737 wReadMe[76296:204299] droid-thread: mqt_v_native WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:66735)
    at sun.misc.Unsafe.park(Unsafe.java:10378)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:2717)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java)
    at java.util.concurrent.DelayQueue.take(DelayQueue.java:6644)
    at android.os.Looper.loop(Looper.java:65579)
    at com.facebook.react.bridge.queue.MessageQueueThreadImpl$Companion.startNewBackgroundThread$lambda$0(Unknown Source)
    at com.facebook.react.bridge.queue.MessageQueueThreadImpl$Companion.a(Unknown Source)
    at e2.run(Unknown Source)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:43:21.737 wReadMe[76296:204299] droid-thread: FinalizerDaemon WAITING
    at java.lang.ref.FinalizerReference.remove(FinalizerReference.java:65607)
    at java.lang.Daemons$FinalizerDaemon.doFinalize(Daemons.java:179)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:2)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:43:22.007 wReadMe[76296:204141] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.2 ms, runtime work 91 us avg, 152 us max | so far 20 s drawing, 10 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
2026-12-29 13:43:23.011 wReadMe[76296:204141] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 103 us avg, 246 us max | so far 21 s drawing, 10 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
2026-12-29 13:43:24.011 wReadMe[76296:204141] perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 114 us avg, 421 us max | so far 22 s drawing, 10 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
2026-12-29 13:43:25.015 wReadMe[76296:204141] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 99 us avg, 274 us max | so far 23 s drawing, 10 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
2026-12-29 13:43:26.018 wReadMe[76296:204141] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 108 us avg, 164 us max | so far 24 s drawing, 10 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
2026-12-29 13:43:27.021 wReadMe[76296:204141] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 102 us avg, 261 us max | so far 25 s drawing, 10 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
2026-12-29 13:43:28.026 wReadMe[76296:204141] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 107 us avg, 302 us max | so far 26 s drawing, 10 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
2026-12-29 13:43:29.029 wReadMe[76296:204141] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 93 us avg, 293 us max | so far 27 s drawing, 10 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
2026-12-29 13:43:30.034 wReadMe[76296:204141] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 96 us avg, 226 us max | so far 28 s drawing, 10 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
2026-12-29 13:43:31.036 wReadMe[76296:204141] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 92 us avg, 453 us max | so far 29 s drawing, 10 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Thread.parkFor(Thread.java:66735)
    at sun.misc.Unsafe.park(Unsafe.java:10378)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:2717)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java)
    at java.util.concurrent.DelayQueue.take(DelayQueue.java:6644)
    at android.os.Looper.loop(Looper.java:65579)
    at com.facebook.react.bridge.queue.MessageQueueThreadImpl$Companion.startNewBackgroundThread$lambda$0(Unknown Source)
    at com.facebook.react.bridge.queue.MessageQueueThreadImpl$Companion.a(Unknown Source)
    at e2.run(Unknown Source)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:43:21.737 Df wReadMe[76296:31e0b] droid-thread: FinalizerDaemon WAITING
    at java.lang.ref.FinalizerReference.remove(FinalizerReference.java:65607)
    at java.lang.Daemons$FinalizerDaemon.doFinalize(Daemons.java:179)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:2)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:43:22.007 Df wReadMe[76296:31d6d] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.2 ms, runtime work 91 us avg, 152 us max | so far 20 s drawing, 10 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
2026-12-29 13:43:23.011 Df wReadMe[76296:31d6d] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 103 us avg, 246 us max | so far 21 s drawing, 10 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
2026-12-29 13:43:24.011 Df wReadMe[76296:31d6d] perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 114 us avg, 421 us max | so far 22 s drawing, 10 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
2026-12-29 13:43:25.015 Df wReadMe[76296:31d6d] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 99 us avg, 274 us max | so far 23 s drawing, 10 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
2026-12-29 13:43:26.018 Df wReadMe[76296:31d6d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 108 us avg, 164 us max | so far 24 s drawing, 10 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
2026-12-29 13:43:27.021 Df wReadMe[76296:31d6d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 102 us avg, 261 us max | so far 25 s drawing, 10 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
2026-12-29 13:43:28.025 Df wReadMe[76296:31d6d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 107 us avg, 302 us max | so far 26 s drawing, 10 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
2026-12-29 13:43:29.029 Df wReadMe[76296:31d6d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 93 us avg, 293 us max | so far 27 s drawing, 10 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
2026-12-29 13:43:30.034 Df wReadMe[76296:31d6d] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 96 us avg, 226 us max | so far 28 s drawing, 10 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
2026-12-29 13:43:31.036 Df wReadMe[76296:31d6d] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 92 us avg, 453 us max | so far 29 s drawing, 10 stalls, 2 over 50 ms, longest 143.7 ms, work max 39154 us
## where the time went
+0s start
+6s signed
+11s booted, home screen up
+13s installed
+16s launched
+36s watched 15s
+36s input tool ready
+46s steps done
+65s recording turned into GIF and contact sheet
+68s logs read, done
