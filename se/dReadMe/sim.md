SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dreadme (dReadMe)
simulator: iPhone SE lab 43454E9B-C064-466D-ACB2-BBE7772C7C4F
Mach-O 64-bit executable arm64
com.duckyisc00l.dreadme: 47865
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: Read Me Offline | Read Me | archive | settings | In any app, tap Share and pick Read Me Offline to add a link | Vertical scroll bar, 1 page | 0% | The app hit an error (uncaught on DefaultDispatcher-worker-2
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:30: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:31: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:40: droid-crash: uncaught on DefaultDispatcher-worker-2: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:49: droid-crash: uncaught on DefaultDispatcher-worker-2 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:97: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:138: I/lx-jni: native first called: initHybrid(Lcom/facebook/react/runtime/JSRuntimeFactory;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/modules/core/JavaTimerManager;Lcom/facebook/react/runtime/JSTimerExecutor;Lcom/facebook/react/interfaces/exceptionmana
sim-console.log:139: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:190: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaViewManager   [x2 similar]
sim-console.log:192: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class rz0   [x2 similar]
sim-console.log:193: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaProviderManager   [x2 similar]
sim-console.log:194: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class n90   [x2 similar]
sim-console.log:204: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager   [x2 similar]
sim-console.log:205: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.virtual.view.ReactVirtualViewManager   [x2 similar]
sim-console.log:206: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.ReactTextInputManager   [x2 similar]
sim-console.log:208: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollViewManager   [x2 similar]
sim-console.log:209: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager   [x2 similar]
sim-console.log:211: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactScrollViewManager   [x2 similar]
sim-console.log:215: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactTextViewManager   [x2 similar]
sim-console.log:216: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.image.ReactImageManager   [x2 similar]
sim-console.log:217: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.safeareaview.ReactSafeAreaViewManager   [x2 similar]
sim-console.log:218: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager   [x2 similar]
sim-console.log:219: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.ReactProgressBarViewManager   [x2 similar]
sim-console.log:220: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.drawer.ReactDrawerLayoutManager   [x2 similar]
... and 13 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 1.8 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 73 ms (background, from main())
perf: first frame 3137 ms after launch, 1108 ms after main()
perf: startup (ms after main): app delegate 94, didFinishLaunching 280, native libraries 301, droid start 491, Application made 493, providers 556, Application.onCreate 587, window 611, MainActivity resumed 1047, MainActivity.onCreate 1047, first frame 1108
perf: stall 136 ms = app code (taps, posts) 88 ms (inflating 2 ms, 1 layouts), frame pass 0 ms (measure+layout 11 ms), drawing 88 ms (9 views), other 0 ms
perf: flat views 3, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 100 ms = app code (taps, posts) 44 ms (inflating 0 ms, 0 layouts), frame pass 44 ms (measure+layout 0 ms), drawing 0 ms (7 views), other 11 ms
perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
perf: 43 frames, main thread stalls 5 over 16.7 ms, 3 over 50 ms, longest 136.7 ms, runtime work 1468 us avg, 44270 us max | so far 1 s drawing, 5 stalls, 3 over 50 ms, longest 136.7 ms, work max 44270 us
perf: warmed 38 view classes in 25 ms (background)
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 78 us avg, 251 us max | so far 2 s drawing, 5 stalls, 3 over 50 ms, longest 136.7 ms, work max 44270 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 74 us avg, 133 us max | so far 3 s drawing, 5 stalls, 3 over 50 ms, longest 136.7 ms, work max 44270 us
perf: warmed fallback fonts in 595 ms (background), each ms: 77 51 6 17 3 6 0 1 1 7 10 1 0 0 0 0 0 0
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 76 us avg, 212 us max | so far 4 s drawing, 5 stalls, 3 over 50 ms, longest 136.7 ms, work max 44270 us
perf: text input warmed in 11 ms
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.0 ms, runtime work 76 us avg, 210 us max | so far 5 s drawing, 5 stalls, 3 over 50 ms, longest 136.7 ms, work max 44270 us
perf: 56 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 74 us avg, 214 us max | so far 6 s drawing, 5 stalls, 3 over 50 ms, longest 136.7 ms, work max 44270 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 62 us avg, 122 us max | so far 7 s drawing, 5 stalls, 3 over 50 ms, longest 136.7 ms, work max 44270 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 64 us avg, 139 us max | so far 8 s drawing, 5 stalls, 3 over 50 ms, longest 136.7 ms, work max 44270 us
perf: 56 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 73 us avg, 141 us max | so far 9 s drawing, 5 stalls, 3 over 50 ms, longest 136.7 ms, work max 44270 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 74 us avg, 118 us max | so far 10 s drawing, 5 stalls, 3 over 50 ms, longest 136.7 ms, work max 44270 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 67 us avg, 115 us max | so far 11 s drawing, 5 stalls, 3 over 50 ms, longest 136.7 ms, work max 44270 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 69 us avg, 134 us max | so far 12 s drawing, 5 stalls, 3 over 50 ms, longest 136.7 ms, work max 44270 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 65 us avg, 108 us max | so far 13 s drawing, 5 stalls, 3 over 50 ms, longest 136.7 ms, work max 44270 us
perf: startup at 15 s (ms after main): app delegate 94, didFinishLaunching 280, native libraries 301, droid start 491, Application made 493, providers 556, Application.onCreate 587, window 611, MainActivity resumed 1047, MainActivity.onCreate 1047, text input warmed 5629
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 70 us avg, 145 us max | so far 14 s drawing, 5 stalls, 3 over 50 ms, longest 136.7 ms, work max 44270 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 72 us avg, 156 us max | so far 15 s drawing, 5 stalls, 3 over 50 ms, longest 136.7 ms, work max 44270 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.9 ms, runtime work 64 us avg, 120 us max | so far 16 s drawing, 5 stalls, 3 over 50 ms, longest 136.7 ms, work max 44270 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 75 us avg, 196 us max | so far 17 s drawing, 5 stalls, 3 over 50 ms, longest 136.7 ms, work max 44270 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 58 us avg, 112 us max | so far 18 s drawing, 5 stalls, 3 over 50 ms, longest 136.7 ms, work max 44270 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 74 us avg, 225 us max | so far 19 s drawing, 5 stalls, 3 over 50 ms, longest 136.7 ms, work max 44270 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 83 us avg, 481 us max | so far 20 s drawing, 5 stalls, 3 over 50 ms, longest 136.7 ms, work max 44270 us
perf: 56 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 68 us avg, 168 us max | so far 21 s drawing, 5 stalls, 3 over 50 ms, longest 136.7 ms, work max 44270 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 52 us avg, 133 us max | so far 22 s drawing, 5 stalls, 3 over 50 ms, longest 136.7 ms, work max 44270 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 49 us avg, 89 us max | so far 23 s drawing, 5 stalls, 3 over 50 ms, longest 136.7 ms, work max 44270 us
## last lines of the app's output
    at com.facebook.react.bridge.queue.MessageQueueThreadImpl$Companion.a(Unknown Source)
    at e2.run(Unknown Source)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:06:31.423 dReadMe[47865:384766] droid-thread: FinalizerWatchdogDaemon TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:11)
    at java.lang.Daemons$FinalizerWatchdogDaemon.sleepFor(Daemons.java:0)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForFinalization(Daemons.java:55598)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:55598)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:06:31.423 dReadMe[47865:384766] droid-thread: DefaultDispatcher-worker-1 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at yj.run(Unknown Source)
2026-12-29 09:06:31.423 dReadMe[47865:384766] droid-thread: pool-1-thread-1 WAITING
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
2026-12-29 09:06:31.423 dReadMe[47865:384766] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:11)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:0)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:181)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:06:31.865 dReadMe[47865:384583] perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 83 us avg, 481 us max | so far 20 s drawing, 5 stalls, 3 over 50 ms, longest 136.7 ms, work max 44270 us
2026-12-29 09:06:32.867 dReadMe[47865:384583] perf: 56 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 68 us avg, 168 us max | so far 21 s drawing, 5 stalls, 3 over 50 ms, longest 136.7 ms, work max 44270 us
2026-12-29 09:06:33.871 dReadMe[47865:384583] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 52 us avg, 133 us max | so far 22 s drawing, 5 stalls, 3 over 50 ms, longest 136.7 ms, work max 44270 us
2026-12-29 09:06:34.876 dReadMe[47865:384583] perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 49 us avg, 89 us max | so far 23 s drawing, 5 stalls, 3 over 50 ms, longest 136.7 ms, work max 44270 us
## app's system log (last lines, full in sim-applog.log)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at yj.run(Unknown Source)
2026-12-29 09:06:31.423 Df dReadMe[47865:5defe] droid-thread: pool-1-thread-1 WAITING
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
2026-12-29 09:06:31.423 Df dReadMe[47865:5defe] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:11)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:0)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:181)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:06:31.865 Df dReadMe[47865:5de47] perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 83 us avg, 481 us max | so far 20 s drawing, 5 stalls, 3 over 50 ms, longest 136.7 ms, work max 44270 us
2026-12-29 09:06:32.867 Df dReadMe[47865:5de47] perf: 56 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 68 us avg, 168 us max | so far 21 s drawing, 5 stalls, 3 over 50 ms, longest 136.7 ms, work max 44270 us
2026-12-29 09:06:33.871 Df dReadMe[47865:5de47] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 52 us avg, 133 us max | so far 22 s drawing, 5 stalls, 3 over 50 ms, longest 136.7 ms, work max 44270 us
2026-12-29 09:06:34.876 Df dReadMe[47865:5de47] perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 49 us avg, 89 us max | so far 23 s drawing, 5 stalls, 3 over 50 ms, longest 136.7 ms, work max 44270 us
## where the time went
+0s start
+3s signed
+6s booted, home screen up
+7s installed
+9s launched
+25s watched 15s
+25s input tool ready
+34s steps done
+43s recording turned into GIF and contact sheet
+45s logs read, done
