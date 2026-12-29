SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dreadme (dReadMe)
simulator: iPad B162E23C-3E15-4C71-AEEE-BEE2161DE1D6
Mach-O 64-bit executable arm64
com.duckyisc00l.dreadme: 84911
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 546x786 points (steps may give X and Y in points or as 50%)
shot main
ui main: Read Me Offline | Read Me | archive | settings | In any app, tap Share and pick Read Me Offline to add a link | Vertical scroll bar, 1 page | 0% | The app hit an error (uncaught on DefaultDispatcher-worker-1
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:71: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:72: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:84: droid-crash: uncaught on DefaultDispatcher-worker-1: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:93: droid-crash: uncaught on DefaultDispatcher-worker-1 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:97: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:136: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:140: I/lx-jni: native first called: initHybrid(Lcom/facebook/react/runtime/JSRuntimeFactory;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/modules/core/JavaTimerManager;Lcom/facebook/react/runtime/JSTimerExecutor;Lcom/facebook/react/interfaces/exceptionmana
sim-console.log:178: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaViewManager   [x2 similar]
sim-console.log:179: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class rz0   [x2 similar]
sim-console.log:180: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaProviderManager   [x2 similar]
sim-console.log:181: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class n90   [x2 similar]
sim-console.log:203: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager   [x2 similar]
sim-console.log:204: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.virtual.view.ReactVirtualViewManager   [x2 similar]
sim-console.log:205: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.ReactTextInputManager   [x2 similar]
sim-console.log:207: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollViewManager   [x2 similar]
sim-console.log:208: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager   [x2 similar]
sim-console.log:210: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactScrollViewManager   [x2 similar]
sim-console.log:214: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactTextViewManager   [x2 similar]
sim-console.log:216: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.image.ReactImageManager   [x2 similar]
sim-console.log:217: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.safeareaview.ReactSafeAreaViewManager   [x2 similar]
sim-console.log:218: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager   [x2 similar]
sim-console.log:219: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.ReactProgressBarViewManager   [x2 similar]
sim-console.log:220: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.drawer.ReactDrawerLayoutManager   [x2 similar]
... and 15 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 1.2 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: flat views 3, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 2113 ms after launch, 620 ms after main()
perf: startup (ms after main): app delegate 55, didFinishLaunching 211, native libraries 230, droid start 332, Application made 334, providers 360, Application.onCreate 377, window 383, MainActivity resumed 579, MainActivity.onCreate 579, first frame 620
perf: stall 65 ms = app code (taps, posts) 30 ms (inflating 5 ms, 1 layouts), frame pass 0 ms (measure+layout 4 ms), drawing 34 ms (9 views), other 0 ms
perf: warmed the main font in 38 ms (background, from main())
perf: stall 87 ms = app code (taps, posts) 26 ms (inflating 0 ms, 0 layouts), frame pass 25 ms (measure+layout 0 ms), drawing 0 ms (7 views), other 35 ms
perf: 50 frames, main thread stalls 5 over 16.7 ms, 2 over 50 ms, longest 87.9 ms, runtime work 690 us avg, 25887 us max | so far 1 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
perf: warmed 38 view classes in 0 ms (background)
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.0 ms, runtime work 63 us avg, 127 us max | so far 2 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 64 us avg, 118 us max | so far 3 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
perf: warmed fallback fonts in 427 ms (background), each ms: 2 1 0 1 0 1 0 1 0 1 1 0 0 10 0 0 0 0
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 57 us avg, 133 us max | so far 4 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
perf: text input warmed in 8 ms
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.1 ms, runtime work 64 us avg, 128 us max | so far 5 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 64 us avg, 113 us max | so far 6 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 63 us avg, 124 us max | so far 7 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 58 us avg, 86 us max | so far 8 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 57 us avg, 74 us max | so far 9 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 58 us avg, 126 us max | so far 10 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 56 us avg, 79 us max | so far 11 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 57 us avg, 81 us max | so far 12 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 64 us avg, 130 us max | so far 13 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 66 us avg, 113 us max | so far 14 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
perf: startup at 15 s (ms after main): app delegate 55, didFinishLaunching 211, native libraries 230, droid start 332, Application made 334, providers 360, Application.onCreate 377, window 383, MainActivity resumed 579, MainActivity.onCreate 579, text input warmed 5404
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 65 us avg, 86 us max | so far 15 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 66 us avg, 153 us max | so far 16 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.0 ms, runtime work 65 us avg, 110 us max | so far 17 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 67 us avg, 190 us max | so far 18 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 62 us avg, 93 us max | so far 19 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 59 us avg, 84 us max | so far 20 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 60 us avg, 98 us max | so far 21 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 58 us avg, 93 us max | so far 22 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 60 us avg, 85 us max | so far 23 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 60 us avg, 113 us max | so far 24 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 58 us avg, 85 us max | so far 25 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
## last lines of the app's output
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:20:07.575 dReadMe[84911:481065] droid-thread: HybridData DestructorThread WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at com.facebook.jni.DestructorThread$1.run(Unknown Source)
2026-12-29 09:20:07.575 dReadMe[84911:481065] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at yj.run(Unknown Source)
2026-12-29 09:20:07.575 dReadMe[84911:481065] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:11)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:0)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:181)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:20:07.575 dReadMe[84911:481065] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15232)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:20:07.575 dReadMe[84911:481065] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:20:07.797 dReadMe[84911:480899] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 59 us avg, 84 us max | so far 20 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
2026-12-29 09:20:08.800 dReadMe[84911:480899] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 60 us avg, 98 us max | so far 21 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
2026-12-29 09:20:09.801 dReadMe[84911:480899] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 58 us avg, 93 us max | so far 22 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
2026-12-29 09:20:10.804 dReadMe[84911:480899] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 60 us avg, 85 us max | so far 23 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
2026-12-29 09:20:11.806 dReadMe[84911:480899] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 60 us avg, 113 us max | so far 24 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
2026-12-29 09:20:12.810 dReadMe[84911:480899] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 58 us avg, 85 us max | so far 25 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
## app's system log (last lines, full in sim-applog.log)
2026-12-29 09:20:07.575 Df dReadMe[84911:75729] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:11)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:0)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:181)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:20:07.575 Df dReadMe[84911:75729] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15232)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:20:07.575 Df dReadMe[84911:75729] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:20:07.797 Df dReadMe[84911:75683] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 59 us avg, 84 us max | so far 20 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
2026-12-29 09:20:08.800 Df dReadMe[84911:75683] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 60 us avg, 98 us max | so far 21 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
2026-12-29 09:20:09.800 Df dReadMe[84911:75683] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 58 us avg, 93 us max | so far 22 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
2026-12-29 09:20:10.804 Df dReadMe[84911:75683] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 60 us avg, 85 us max | so far 23 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
2026-12-29 09:20:11.806 Df dReadMe[84911:75683] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 60 us avg, 113 us max | so far 24 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
2026-12-29 09:20:12.810 Df dReadMe[84911:75683] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 58 us avg, 85 us max | so far 25 s drawing, 5 stalls, 2 over 50 ms, longest 87.9 ms, work max 25887 us
## where the time went
+0s start
+2s signed
+4s booted, home screen up
+5s installed
+6s launched
+24s watched 15s
+24s input tool ready
+32s steps done
+41s recording turned into GIF and contact sheet
+43s logs read, done
