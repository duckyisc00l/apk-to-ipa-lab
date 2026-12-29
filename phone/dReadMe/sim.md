SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dreadme (dReadMe)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.dreadme: 36230
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot main
ui main: Read Me Offline | Read Me | archive | settings | In any app, tap Share and pick Read Me Offline to add a link | Vertical scroll bar, 1 page | 0% | The app hit an error (uncaught on DefaultDispatcher-worker-2
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:19: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:20: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:74: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:75: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:84: droid-crash: uncaught on DefaultDispatcher-worker-2: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:93: droid-crash: uncaught on DefaultDispatcher-worker-2 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:97: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:136: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:139: I/lx-jni: native first called: initHybrid(Lcom/facebook/react/runtime/JSRuntimeFactory;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/modules/core/JavaTimerManager;Lcom/facebook/react/runtime/JSTimerExecutor;Lcom/facebook/react/interfaces/exceptionmana
sim-console.log:197: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaViewManager   [x2 similar]
sim-console.log:198: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class rz0   [x2 similar]
sim-console.log:199: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaProviderManager   [x2 similar]
sim-console.log:200: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class n90   [x2 similar]
sim-console.log:206: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager   [x2 similar]
sim-console.log:207: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.virtual.view.ReactVirtualViewManager   [x2 similar]
sim-console.log:208: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.ReactTextInputManager   [x2 similar]
sim-console.log:210: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollViewManager   [x2 similar]
sim-console.log:211: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager   [x2 similar]
sim-console.log:213: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactScrollViewManager   [x2 similar]
sim-console.log:217: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactTextViewManager   [x2 similar]
sim-console.log:218: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.image.ReactImageManager   [x2 similar]
sim-console.log:219: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.safeareaview.ReactSafeAreaViewManager   [x2 similar]
sim-console.log:220: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager   [x2 similar]
sim-console.log:221: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.ReactProgressBarViewManager   [x2 similar]
sim-console.log:222: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.drawer.ReactDrawerLayoutManager   [x2 similar]
... and 13 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start -0 s, process start to main() 2.6 s (loading the program; ps gives whole seconds)
perf: probe on
perf: warmed the main font in 90 ms (background, from main())
perf: first text measure on the main thread 0 ms
perf: flat views 3, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 3441 ms after launch, 1069 ms after main()
perf: startup (ms after main): app delegate 104, didFinishLaunching 322, native libraries 401, droid start 667, Application made 669, providers 705, Application.onCreate 728, window 747, MainActivity resumed 964, MainActivity.onCreate 964, first frame 1069
perf: stall 129 ms = app code (taps, posts) 25 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 120 ms (9 views), other 0 ms
perf: 49 frames, main thread stalls 5 over 16.7 ms, 1 over 50 ms, longest 129.1 ms, runtime work 877 us avg, 17677 us max | so far 1 s drawing, 5 stalls, 1 over 50 ms, longest 129.1 ms, work max 17677 us
perf: warmed 38 view classes in 1 ms (background)
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 27.2 ms, runtime work 76 us avg, 143 us max | so far 2 s drawing, 6 stalls, 1 over 50 ms, longest 129.1 ms, work max 17677 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.4 ms, runtime work 71 us avg, 163 us max | so far 3 s drawing, 6 stalls, 1 over 50 ms, longest 129.1 ms, work max 17677 us
perf: warmed fallback fonts in 600 ms (background), each ms: 41 51 5 6 3 6 0 1 1 12 4 5 5 1 7 0 4 0
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 89 us avg, 182 us max | so far 4 s drawing, 6 stalls, 1 over 50 ms, longest 129.1 ms, work max 17677 us
perf: text input warmed in 42 ms
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 48.3 ms, runtime work 88 us avg, 301 us max | so far 5 s drawing, 7 stalls, 1 over 50 ms, longest 129.1 ms, work max 17677 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 73 us avg, 156 us max | so far 6 s drawing, 7 stalls, 1 over 50 ms, longest 129.1 ms, work max 17677 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 70 us avg, 158 us max | so far 7 s drawing, 7 stalls, 1 over 50 ms, longest 129.1 ms, work max 17677 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 67 us avg, 89 us max | so far 8 s drawing, 7 stalls, 1 over 50 ms, longest 129.1 ms, work max 17677 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 78 us avg, 385 us max | so far 9 s drawing, 7 stalls, 1 over 50 ms, longest 129.1 ms, work max 17677 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 76 us avg, 154 us max | so far 10 s drawing, 7 stalls, 1 over 50 ms, longest 129.1 ms, work max 17677 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 88 us avg, 216 us max | so far 11 s drawing, 7 stalls, 1 over 50 ms, longest 129.1 ms, work max 17677 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 77 us avg, 162 us max | so far 12 s drawing, 7 stalls, 1 over 50 ms, longest 129.1 ms, work max 17677 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 78 us avg, 165 us max | so far 13 s drawing, 7 stalls, 1 over 50 ms, longest 129.1 ms, work max 17677 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 93 us avg, 876 us max | so far 14 s drawing, 7 stalls, 1 over 50 ms, longest 129.1 ms, work max 17677 us
perf: startup at 15 s (ms after main): app delegate 104, didFinishLaunching 322, native libraries 401, droid start 667, Application made 669, providers 705, Application.onCreate 728, window 747, MainActivity resumed 964, MainActivity.onCreate 964, text input warmed 5794
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 105 us avg, 782 us max | so far 15 s drawing, 7 stalls, 1 over 50 ms, longest 129.1 ms, work max 17677 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 66 us avg, 120 us max | so far 16 s drawing, 7 stalls, 1 over 50 ms, longest 129.1 ms, work max 17677 us
perf: stall 274 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 274 ms
perf: 56 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 274.6 ms, runtime work 80 us avg, 380 us max | so far 17 s drawing, 8 stalls, 2 over 50 ms, longest 274.6 ms, work max 17677 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 75 us avg, 587 us max | so far 18 s drawing, 8 stalls, 2 over 50 ms, longest 274.6 ms, work max 17677 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 71 us avg, 143 us max | so far 19 s drawing, 8 stalls, 2 over 50 ms, longest 274.6 ms, work max 17677 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.5 ms, runtime work 147 us avg, 2021 us max | so far 20 s drawing, 8 stalls, 2 over 50 ms, longest 274.6 ms, work max 17677 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 100 us avg, 303 us max | so far 21 s drawing, 8 stalls, 2 over 50 ms, longest 274.6 ms, work max 17677 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 80 us avg, 152 us max | so far 22 s drawing, 8 stalls, 2 over 50 ms, longest 274.6 ms, work max 17677 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 86 us avg, 275 us max | so far 23 s drawing, 8 stalls, 2 over 50 ms, longest 274.6 ms, work max 17677 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.3 ms, runtime work 103 us avg, 304 us max | so far 24 s drawing, 8 stalls, 2 over 50 ms, longest 274.6 ms, work max 17677 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 106 us avg, 231 us max | so far 25 s drawing, 8 stalls, 2 over 50 ms, longest 274.6 ms, work max 17677 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 87 us avg, 196 us max | so far 26 s drawing, 8 stalls, 2 over 50 ms, longest 274.6 ms, work max 17677 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 80 us avg, 196 us max | so far 27 s drawing, 8 stalls, 2 over 50 ms, longest 274.6 ms, work max 17677 us
## last lines of the app's output
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:29:16.300 dReadMe[36230:104288] droid-thread: mqt_v_js WAITING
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
2026-12-29 08:29:16.300 dReadMe[36230:104288] droid-thread: HybridData DestructorThread WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at com.facebook.jni.DestructorThread$1.run(Unknown Source)
2026-12-29 08:29:16.300 dReadMe[36230:104288] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:29:16.300 dReadMe[36230:104288] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:11)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:0)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:181)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:29:16.754 dReadMe[36230:104184] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.5 ms, runtime work 147 us avg, 2021 us max | so far 20 s drawing, 8 stalls, 2 over 50 ms, longest 274.6 ms, work max 17677 us
2026-12-29 08:29:17.758 dReadMe[36230:104184] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 100 us avg, 303 us max | so far 21 s drawing, 8 stalls, 2 over 50 ms, longest 274.6 ms, work max 17677 us
2026-12-29 08:29:18.762 dReadMe[36230:104184] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 80 us avg, 152 us max | so far 22 s drawing, 8 stalls, 2 over 50 ms, longest 274.6 ms, work max 17677 us
2026-12-29 08:29:19.764 dReadMe[36230:104184] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 86 us avg, 275 us max | so far 23 s drawing, 8 stalls, 2 over 50 ms, longest 274.6 ms, work max 17677 us
2026-12-29 08:29:20.768 dReadMe[36230:104184] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.3 ms, runtime work 103 us avg, 304 us max | so far 24 s drawing, 8 stalls, 2 over 50 ms, longest 274.6 ms, work max 17677 us
2026-12-29 08:29:21.771 dReadMe[36230:104184] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 106 us avg, 231 us max | so far 25 s drawing, 8 stalls, 2 over 50 ms, longest 274.6 ms, work max 17677 us
2026-12-29 08:29:22.773 dReadMe[36230:104184] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 87 us avg, 196 us max | so far 26 s drawing, 8 stalls, 2 over 50 ms, longest 274.6 ms, work max 17677 us
2026-12-29 08:29:23.774 dReadMe[36230:104184] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 80 us avg, 196 us max | so far 27 s drawing, 8 stalls, 2 over 50 ms, longest 274.6 ms, work max 17677 us
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at com.facebook.jni.DestructorThread$1.run(Unknown Source)
2026-12-29 08:29:16.300 Df dReadMe[36230:19760] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:29:16.300 Df dReadMe[36230:19760] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:11)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:0)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:181)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:29:16.754 Df dReadMe[36230:196f8] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.5 ms, runtime work 147 us avg, 2021 us max | so far 20 s drawing, 8 stalls, 2 over 50 ms, longest 274.6 ms, work max 17677 us
2026-12-29 08:29:17.758 Df dReadMe[36230:196f8] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 100 us avg, 303 us max | so far 21 s drawing, 8 stalls, 2 over 50 ms, longest 274.6 ms, work max 17677 us
2026-12-29 08:29:18.762 Df dReadMe[36230:196f8] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 80 us avg, 152 us max | so far 22 s drawing, 8 stalls, 2 over 50 ms, longest 274.6 ms, work max 17677 us
2026-12-29 08:29:19.764 Df dReadMe[36230:196f8] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 86 us avg, 275 us max | so far 23 s drawing, 8 stalls, 2 over 50 ms, longest 274.6 ms, work max 17677 us
2026-12-29 08:29:20.768 Df dReadMe[36230:196f8] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.3 ms, runtime work 103 us avg, 304 us max | so far 24 s drawing, 8 stalls, 2 over 50 ms, longest 274.6 ms, work max 17677 us
2026-12-29 08:29:21.771 Df dReadMe[36230:196f8] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 106 us avg, 231 us max | so far 25 s drawing, 8 stalls, 2 over 50 ms, longest 274.6 ms, work max 17677 us
2026-12-29 08:29:22.773 Df dReadMe[36230:196f8] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 87 us avg, 196 us max | so far 26 s drawing, 8 stalls, 2 over 50 ms, longest 274.6 ms, work max 17677 us
2026-12-29 08:29:23.774 Df dReadMe[36230:196f8] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 80 us avg, 196 us max | so far 27 s drawing, 8 stalls, 2 over 50 ms, longest 274.6 ms, work max 17677 us
## where the time went
+0s start
+2s signed
+6s booted, home screen up
+7s installed
+9s launched
+27s watched 15s
+27s input tool ready
+38s steps done
+50s recording turned into GIF and contact sheet
+53s logs read, done
