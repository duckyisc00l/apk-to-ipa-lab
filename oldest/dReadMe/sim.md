SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dreadme (dReadMe)
simulator: iPhone 16e 9BCEBB3C-0C28-41F3-AB47-A863C2F4A483
Mach-O 64-bit executable arm64
com.duckyisc00l.dreadme: 22524
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 390x844 points (steps may give X and Y in points or as 50%)
shot main
ui main: Read Me Offline | Read Me | archive | settings | In any app, tap Share and pick Read Me Offline to add a link | Vertical scroll bar, 1 page | 0% | The app hit an error (uncaught on DefaultDispatcher-worker-1
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:30: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:31: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:40: droid-crash: uncaught on DefaultDispatcher-worker-1: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:50: droid-crash: uncaught on DefaultDispatcher-worker-1 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:97: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:136: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:142: I/lx-jni: native first called: initHybrid(Lcom/facebook/react/runtime/JSRuntimeFactory;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/modules/core/JavaTimerManager;Lcom/facebook/react/runtime/JSTimerExecutor;Lcom/facebook/react/interfaces/exceptionmana
sim-console.log:190: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaViewManager   [x2 similar]
sim-console.log:191: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class rz0   [x2 similar]
sim-console.log:192: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaProviderManager   [x2 similar]
sim-console.log:193: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class n90   [x2 similar]
sim-console.log:203: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager   [x2 similar]
sim-console.log:204: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.virtual.view.ReactVirtualViewManager   [x2 similar]
sim-console.log:205: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.ReactTextInputManager   [x2 similar]
sim-console.log:208: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollViewManager   [x2 similar]
sim-console.log:209: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager   [x2 similar]
sim-console.log:211: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactScrollViewManager   [x2 similar]
sim-console.log:215: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactTextViewManager   [x2 similar]
sim-console.log:216: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.image.ReactImageManager   [x2 similar]
sim-console.log:217: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.safeareaview.ReactSafeAreaViewManager   [x2 similar]
sim-console.log:218: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager   [x2 similar]
sim-console.log:219: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.ReactProgressBarViewManager   [x2 similar]
sim-console.log:220: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.drawer.ReactDrawerLayoutManager   [x2 similar]
... and 12 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 1.7 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: flat views 3, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 51 ms (background, from main())
perf: first frame 2375 ms after launch, 647 ms after main()
perf: startup (ms after main): app delegate 54, didFinishLaunching 199, native libraries 225, droid start 340, Application made 341, providers 370, Application.onCreate 386, window 394, MainActivity resumed 600, MainActivity.onCreate 600, first frame 647
perf: stall 83 ms = app code (taps, posts) 47 ms (inflating 11 ms, 1 layouts), frame pass 0 ms (measure+layout 10 ms), drawing 34 ms (9 views), other 1 ms
perf: stall 55 ms = app code (taps, posts) 16 ms (inflating 0 ms, 0 layouts), frame pass 16 ms (measure+layout 0 ms), drawing 0 ms (7 views), other 23 ms
perf: 52 frames, main thread stalls 4 over 16.7 ms, 2 over 50 ms, longest 83.7 ms, runtime work 503 us avg, 16004 us max | so far 1 s drawing, 4 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
perf: warmed 38 view classes in 10 ms (background)
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 76 us avg, 237 us max | so far 2 s drawing, 4 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 74 us avg, 127 us max | so far 3 s drawing, 4 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
perf: warmed fallback fonts in 432 ms (background), each ms: 4 1 2 4 1 1 0 0 0 3 1 2 0 1 0 0 0 0
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 82 us avg, 235 us max | so far 4 s drawing, 4 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
perf: text input warmed in 14 ms
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.1 ms, runtime work 71 us avg, 125 us max | so far 5 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 68 us avg, 146 us max | so far 6 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 64 us avg, 91 us max | so far 7 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 66 us avg, 109 us max | so far 8 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 70 us avg, 113 us max | so far 9 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 76 us avg, 127 us max | so far 10 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 67 us avg, 130 us max | so far 11 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 65 us avg, 123 us max | so far 12 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.2 ms, runtime work 75 us avg, 276 us max | so far 13 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 72 us avg, 219 us max | so far 14 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
perf: startup at 15 s (ms after main): app delegate 54, didFinishLaunching 199, native libraries 225, droid start 340, Application made 341, providers 370, Application.onCreate 386, window 394, MainActivity resumed 600, MainActivity.onCreate 600, text input warmed 5420
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 64 us avg, 129 us max | so far 15 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 65 us avg, 123 us max | so far 16 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 66 us avg, 136 us max | so far 17 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 64 us avg, 115 us max | so far 18 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 64 us avg, 139 us max | so far 19 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 72 us avg, 212 us max | so far 20 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 77 us avg, 116 us max | so far 21 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 67 us avg, 120 us max | so far 22 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 69 us avg, 140 us max | so far 23 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 69 us avg, 135 us max | so far 24 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 74 us avg, 159 us max | so far 25 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 73 us avg, 135 us max | so far 26 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 72 us avg, 117 us max | so far 27 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 68 us avg, 139 us max | so far 28 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 65 us avg, 136 us max | so far 29 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
## last lines of the app's output
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:34:48.054 dReadMe[22524:577013] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 09:34:48.055 dReadMe[22524:577013] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:55598)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:34:48.055 dReadMe[22524:577013] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:11)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:0)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:181)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:34:48.055 dReadMe[22524:577013] droid-thread: pool-1-thread-1 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:34:48.269 dReadMe[22524:576942] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 72 us avg, 212 us max | so far 20 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
2026-12-29 09:34:49.271 dReadMe[22524:576942] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 77 us avg, 116 us max | so far 21 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
2026-12-29 09:34:50.271 dReadMe[22524:576942] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 67 us avg, 120 us max | so far 22 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
2026-12-29 09:34:51.272 dReadMe[22524:576942] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 69 us avg, 140 us max | so far 23 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
2026-12-29 09:34:52.277 dReadMe[22524:576942] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 69 us avg, 135 us max | so far 24 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
2026-12-29 09:34:53.277 dReadMe[22524:576942] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 74 us avg, 159 us max | so far 25 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
2026-12-29 09:34:54.281 dReadMe[22524:576942] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 73 us avg, 135 us max | so far 26 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
2026-12-29 09:34:55.284 dReadMe[22524:576942] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 72 us avg, 117 us max | so far 27 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
2026-12-29 09:34:56.287 dReadMe[22524:576942] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 68 us avg, 139 us max | so far 28 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
2026-12-29 09:34:57.291 dReadMe[22524:576942] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 65 us avg, 136 us max | so far 29 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
## app's system log (last lines, full in sim-applog.log)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:0)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:181)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:34:48.055 Df dReadMe[22524:8cdf5] droid-thread: pool-1-thread-1 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:34:48.269 Df dReadMe[22524:8cdae] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 72 us avg, 212 us max | so far 20 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
2026-12-29 09:34:49.271 Df dReadMe[22524:8cdae] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 77 us avg, 116 us max | so far 21 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
2026-12-29 09:34:50.271 Df dReadMe[22524:8cdae] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 67 us avg, 120 us max | so far 22 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
2026-12-29 09:34:51.272 Df dReadMe[22524:8cdae] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 69 us avg, 140 us max | so far 23 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
2026-12-29 09:34:52.277 Df dReadMe[22524:8cdae] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 69 us avg, 135 us max | so far 24 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
2026-12-29 09:34:53.277 Df dReadMe[22524:8cdae] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 74 us avg, 159 us max | so far 25 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
2026-12-29 09:34:54.281 Df dReadMe[22524:8cdae] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 73 us avg, 135 us max | so far 26 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
2026-12-29 09:34:55.284 Df dReadMe[22524:8cdae] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 72 us avg, 117 us max | so far 27 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
2026-12-29 09:34:56.287 Df dReadMe[22524:8cdae] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 68 us avg, 139 us max | so far 28 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
2026-12-29 09:34:57.290 Df dReadMe[22524:8cdae] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 65 us avg, 136 us max | so far 29 s drawing, 5 stalls, 2 over 50 ms, longest 83.7 ms, work max 16004 us
## where the time went
+0s start
+3s signed
+6s booted, home screen up
+7s installed
+8s launched
+26s watched 15s
+26s input tool ready
+39s steps done
+49s recording turned into GIF and contact sheet
+51s logs read, done
