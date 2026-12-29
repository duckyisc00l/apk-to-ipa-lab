SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.yreadme (yReadMe)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
app launched with: -AppleLanguages (he) -AppleLocale he_IL
com.duckyisc00l.yreadme: 81907
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot main
ui main: Read Me Offline | Read Me | archive | settings | In any app, tap Share and pick Read Me Offline to add a link | סרגל גלילה אנכי, עמוד אחד | ‏0% | The app hit an error (uncaught on DefaultDispatcher-worker-1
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
sim-console.log:138: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:145: I/lx-jni: native first called: initHybrid(Lcom/facebook/react/runtime/JSRuntimeFactory;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/modules/core/JavaTimerManager;Lcom/facebook/react/runtime/JSTimerExecutor;Lcom/facebook/react/interfaces/exceptionmana
sim-console.log:202: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaViewManager   [x2 similar]
sim-console.log:203: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class rz0   [x2 similar]
sim-console.log:204: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaProviderManager   [x2 similar]
sim-console.log:205: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class n90   [x2 similar]
sim-console.log:211: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager   [x2 similar]
sim-console.log:212: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.virtual.view.ReactVirtualViewManager   [x2 similar]
sim-console.log:213: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.ReactTextInputManager   [x2 similar]
sim-console.log:215: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollViewManager   [x2 similar]
sim-console.log:216: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager   [x2 similar]
sim-console.log:218: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactScrollViewManager   [x2 similar]
sim-console.log:222: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactTextViewManager   [x2 similar]
sim-console.log:223: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.image.ReactImageManager   [x2 similar]
sim-console.log:224: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.safeareaview.ReactSafeAreaViewManager   [x2 similar]
sim-console.log:225: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager   [x2 similar]
sim-console.log:226: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.ReactProgressBarViewManager   [x2 similar]
sim-console.log:227: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.drawer.ReactDrawerLayoutManager   [x2 similar]
... and 50 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start -0 s, process start to main() 4.0 s (loading the program; ps gives whole seconds)
perf: probe on
perf: flat views 3, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 288 ms (background, from main())
perf: first frame 4596 ms after launch, 608 ms after main()
perf: startup (ms after main): app delegate 40, didFinishLaunching 247, native libraries 270, droid start 385, Application made 387, providers 406, Application.onCreate 416, window 446, MainActivity resumed 572, MainActivity.onCreate 572, first frame 608
perf: stall 61 ms = app code (taps, posts) 27 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 21 ms (1 views), other 12 ms
perf: first text measure on the main thread 0 ms
perf: stall 73 ms = app code (taps, posts) 5 ms (inflating 0 ms, 0 layouts), frame pass 5 ms (measure+layout 5 ms), drawing 15 ms (8 views), other 46 ms
perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
perf: stall 57 ms = app code (taps, posts) 43 ms (inflating 0 ms, 0 layouts), frame pass 43 ms (measure+layout 0 ms), drawing 0 ms (7 views), other 0 ms
perf: 48 frames, main thread stalls 6 over 16.7 ms, 4 over 50 ms, longest 73.5 ms, runtime work 1242 us avg, 43569 us max | so far 1 s drawing, 6 stalls, 4 over 50 ms, longest 73.5 ms, work max 43569 us
perf: warmed 38 view classes in 3 ms (background)
perf: 56 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 29.2 ms, runtime work 108 us avg, 835 us max | so far 2 s drawing, 10 stalls, 4 over 50 ms, longest 73.5 ms, work max 43569 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 28.0 ms, runtime work 96 us avg, 229 us max | so far 3 s drawing, 11 stalls, 4 over 50 ms, longest 73.5 ms, work max 43569 us
perf: warmed fallback fonts in 558 ms (background), each ms: 8 8 3 1 1 1 7 0 1 6 5 3 0 2 1 1 0 0
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 84 us avg, 187 us max | so far 4 s drawing, 11 stalls, 4 over 50 ms, longest 73.5 ms, work max 43569 us
perf: text input warmed in 130 ms
perf: stall 136 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 136 ms
perf: 53 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 136.0 ms, runtime work 89 us avg, 279 us max | so far 5 s drawing, 12 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.0 ms, runtime work 88 us avg, 411 us max | so far 6 s drawing, 12 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 23.4 ms, runtime work 73 us avg, 135 us max | so far 7 s drawing, 13 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 76 us avg, 161 us max | so far 8 s drawing, 13 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 85 us avg, 171 us max | so far 9 s drawing, 13 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 87 us avg, 282 us max | so far 10 s drawing, 13 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 85 us avg, 153 us max | so far 11 s drawing, 13 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 84 us avg, 187 us max | so far 12 s drawing, 13 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 78 us avg, 139 us max | so far 13 s drawing, 13 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 93 us avg, 643 us max | so far 14 s drawing, 13 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
perf: startup at 15 s (ms after main): app delegate 40, didFinishLaunching 247, native libraries 270, droid start 385, Application made 387, providers 406, Application.onCreate 416, window 446, MainActivity resumed 572, MainActivity.onCreate 572, text input warmed 5593
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 82 us avg, 212 us max | so far 15 s drawing, 13 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 95 us avg, 417 us max | so far 16 s drawing, 13 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.4 ms, runtime work 77 us avg, 151 us max | so far 17 s drawing, 13 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 29.8 ms, runtime work 136 us avg, 1778 us max | so far 18 s drawing, 14 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 87 us avg, 185 us max | so far 19 s drawing, 14 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 91 us avg, 227 us max | so far 20 s drawing, 14 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 86 us avg, 223 us max | so far 21 s drawing, 14 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 93 us avg, 194 us max | so far 22 s drawing, 14 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 100 us avg, 249 us max | so far 23 s drawing, 14 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 87 us avg, 209 us max | so far 24 s drawing, 14 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 99 us avg, 475 us max | so far 25 s drawing, 14 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 88 us avg, 348 us max | so far 26 s drawing, 14 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 76 us avg, 180 us max | so far 27 s drawing, 14 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 72 us avg, 131 us max | so far 28 s drawing, 14 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 88 us avg, 453 us max | so far 29 s drawing, 14 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
## last lines of the app's output
2026-12-29 12:25:09.456 yReadMe[81907:219075] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:53)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:25:09.456 yReadMe[81907:219075] droid-thread: mqt_v_native WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:0)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.DelayQueue.take(DelayQueue.java:188)
    at android.os.Looper.loop(Looper.java:43)
    at com.facebook.react.bridge.queue.MessageQueueThreadImpl$Companion.startNewBackgroundThread$lambda$0(Unknown Source)
    at com.facebook.react.bridge.queue.MessageQueueThreadImpl$Companion.a(Unknown Source)
    at e2.run(Unknown Source)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:25:09.457 yReadMe[81907:219075] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:165)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:8292)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:25:09.457 yReadMe[81907:219075] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:574)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:25:09.663 yReadMe[81907:218926] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 91 us avg, 227 us max | so far 20 s drawing, 14 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
2026-12-29 12:25:10.663 yReadMe[81907:218926] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 86 us avg, 223 us max | so far 21 s drawing, 14 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
2026-12-29 12:25:11.667 yReadMe[81907:218926] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 93 us avg, 194 us max | so far 22 s drawing, 14 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
2026-12-29 12:25:12.672 yReadMe[81907:218926] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 100 us avg, 249 us max | so far 23 s drawing, 14 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
2026-12-29 12:25:13.673 yReadMe[81907:218926] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 87 us avg, 209 us max | so far 24 s drawing, 14 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
2026-12-29 12:25:14.676 yReadMe[81907:218926] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 99 us avg, 475 us max | so far 25 s drawing, 14 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
2026-12-29 12:25:15.677 yReadMe[81907:218926] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 88 us avg, 348 us max | so far 26 s drawing, 14 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
2026-12-29 12:25:16.681 yReadMe[81907:218926] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 76 us avg, 180 us max | so far 27 s drawing, 14 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
2026-12-29 12:25:17.683 yReadMe[81907:218926] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 72 us avg, 131 us max | so far 28 s drawing, 14 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
2026-12-29 12:25:18.688 yReadMe[81907:218926] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 88 us avg, 453 us max | so far 29 s drawing, 14 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
## app's system log (last lines, full in sim-applog.log)
    at e2.run(Unknown Source)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:25:09.140 Df yReadMe[81907:357c3] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:165)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:8292)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:25:09.140 Df yReadMe[81907:357c3] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:574)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:25:09.346 Df yReadMe[81907:3572e] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 91 us avg, 227 us max | so far 20 s drawing, 14 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
2026-12-29 12:25:10.346 Df yReadMe[81907:3572e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 86 us avg, 223 us max | so far 21 s drawing, 14 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
2026-12-29 12:25:11.350 Df yReadMe[81907:3572e] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 93 us avg, 194 us max | so far 22 s drawing, 14 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
2026-12-29 12:25:12.355 Df yReadMe[81907:3572e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 100 us avg, 249 us max | so far 23 s drawing, 14 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
2026-12-29 12:25:13.356 Df yReadMe[81907:3572e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 87 us avg, 209 us max | so far 24 s drawing, 14 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
2026-12-29 12:25:14.359 Df yReadMe[81907:3572e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 99 us avg, 475 us max | so far 25 s drawing, 14 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
2026-12-29 12:25:15.360 Df yReadMe[81907:3572e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 88 us avg, 348 us max | so far 26 s drawing, 14 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
2026-12-29 12:25:16.364 Df yReadMe[81907:3572e] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 76 us avg, 180 us max | so far 27 s drawing, 14 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
2026-12-29 12:25:17.366 Df yReadMe[81907:3572e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 72 us avg, 131 us max | so far 28 s drawing, 14 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
2026-12-29 12:25:18.371 Df yReadMe[81907:3572e] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 88 us avg, 453 us max | so far 29 s drawing, 14 stalls, 5 over 50 ms, longest 136.0 ms, work max 43569 us
## where the time went
+0s start
+2s signed
+5s booted, home screen up
+6s installed
+8s launched
+27s watched 15s
+27s input tool ready
+39s steps done
+62s recording turned into GIF and contact sheet
+65s logs read, done
