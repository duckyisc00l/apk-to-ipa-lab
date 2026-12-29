SUMMARY: PASS. launched, still running, crash reports 0, steps 2 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dreadme (dReadMe)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.dreadme: 75531
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot up
ui up: Read Me Offline | Read Me | archive | settings | In any app, tap Share and pick Read Me Offline to add a link | Vertical scroll bar, 1 page | 0% | The app hit an error (uncaught on DefaultDispatcher-worker-1
rotate left
shot left
ui left: Read Me Offline | Read Me | archive | settings | In any app, tap Share and pick Read Me Offline to add a link | Vertical scroll bar, 1 page | 0% | The app hit an error (uncaught on DefaultDispatcher-worker-1
rotate portrait
shot back
ui back: Read Me Offline | Read Me | archive | settings | In any app, tap Share and pick Read Me Offline to add a link | Vertical scroll bar, 1 page | 0% | The app hit an error (uncaught on DefaultDispatcher-worker-1
after the steps: still running
fps: median 15, p10 5, best 34 over 5 seconds of motion (115 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:29: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:30: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:78: droid-crash: uncaught on DefaultDispatcher-worker-1: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:87: droid-crash: uncaught on DefaultDispatcher-worker-1 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:97: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:133: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:143: I/lx-jni: native first called: initHybrid(Lcom/facebook/react/runtime/JSRuntimeFactory;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/modules/core/JavaTimerManager;Lcom/facebook/react/runtime/JSTimerExecutor;Lcom/facebook/react/interfaces/exceptionmana
sim-console.log:190: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaViewManager   [x2 similar]
sim-console.log:191: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class rz0   [x2 similar]
sim-console.log:192: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaProviderManager   [x2 similar]
sim-console.log:193: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class n90   [x2 similar]
sim-console.log:203: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager   [x2 similar]
sim-console.log:204: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.virtual.view.ReactVirtualViewManager   [x2 similar]
sim-console.log:205: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.ReactTextInputManager   [x2 similar]
sim-console.log:207: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollViewManager   [x2 similar]
sim-console.log:208: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager   [x2 similar]
sim-console.log:210: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactScrollViewManager   [x2 similar]
sim-console.log:215: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactTextViewManager   [x2 similar]
sim-console.log:216: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.image.ReactImageManager   [x2 similar]
sim-console.log:217: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.safeareaview.ReactSafeAreaViewManager   [x2 similar]
sim-console.log:218: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager   [x2 similar]
sim-console.log:219: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.ReactProgressBarViewManager   [x2 similar]
sim-console.log:220: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.drawer.ReactDrawerLayoutManager   [x2 similar]
... and 14 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start -0 s, process start to main() 2.6 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 119 ms (background, from main())
perf: flat views 3, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 3504 ms after launch, 1192 ms after main()
perf: startup (ms after main): app delegate 106, didFinishLaunching 405, native libraries 453, droid start 666, Application made 670, providers 739, Application.onCreate 765, window 809, MainActivity resumed 1126, MainActivity.onCreate 1126, first frame 1192
perf: stall 99 ms = app code (taps, posts) 46 ms (inflating 2 ms, 1 layouts), frame pass 0 ms (measure+layout 11 ms), drawing 68 ms (9 views), other 0 ms
perf: stall 74 ms = app code (taps, posts) 33 ms (inflating 0 ms, 0 layouts), frame pass 32 ms (measure+layout 0 ms), drawing 0 ms (7 views), other 7 ms
perf: 49 frames, main thread stalls 6 over 16.7 ms, 2 over 50 ms, longest 99.5 ms, runtime work 968 us avg, 32963 us max | so far 1 s drawing, 6 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: warmed 38 view classes in 2 ms (background)
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 23.1 ms, runtime work 83 us avg, 151 us max | so far 2 s drawing, 7 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 84 us avg, 161 us max | so far 3 s drawing, 7 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: warmed fallback fonts in 543 ms (background), each ms: 57 39 11 6 2 8 0 1 1 11 5 0 1 0 0 0 1 0
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 97 us avg, 266 us max | so far 4 s drawing, 7 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: text input warmed in 26 ms
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 31.2 ms, runtime work 85 us avg, 234 us max | so far 5 s drawing, 8 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 87 us avg, 150 us max | so far 6 s drawing, 8 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 85 us avg, 159 us max | so far 7 s drawing, 8 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 79 us avg, 128 us max | so far 8 s drawing, 8 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 82 us avg, 229 us max | so far 9 s drawing, 8 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 83 us avg, 202 us max | so far 10 s drawing, 8 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 91 us avg, 203 us max | so far 11 s drawing, 8 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 105 us avg, 333 us max | so far 12 s drawing, 8 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.5 ms, runtime work 112 us avg, 300 us max | so far 13 s drawing, 8 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: startup at 15 s (ms after main): app delegate 106, didFinishLaunching 405, native libraries 453, droid start 666, Application made 670, providers 739, Application.onCreate 765, window 809, MainActivity resumed 1126, MainActivity.onCreate 1126, text input warmed 5842
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 94 us avg, 261 us max | so far 14 s drawing, 8 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 80 us avg, 142 us max | so far 15 s drawing, 8 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 94 us avg, 147 us max | so far 16 s drawing, 8 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.6 ms, runtime work 89 us avg, 147 us max | so far 17 s drawing, 8 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 86 us avg, 190 us max | so far 18 s drawing, 8 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 109 us avg, 681 us max | so far 19 s drawing, 8 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 98 us avg, 204 us max | so far 20 s drawing, 8 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 84 us avg, 142 us max | so far 21 s drawing, 8 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 82 us avg, 152 us max | so far 22 s drawing, 8 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 83 us avg, 149 us max | so far 23 s drawing, 8 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 33.5 ms, runtime work 81 us avg, 174 us max | so far 24 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 97 us avg, 714 us max | so far 25 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 91 us avg, 159 us max | so far 26 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 120 us avg, 618 us max | so far 27 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 111 us avg, 1041 us max | so far 28 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 80 us avg, 175 us max | so far 29 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 98 us avg, 179 us max | so far 30 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 98 us avg, 178 us max | so far 31 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.8 ms, runtime work 101 us avg, 250 us max | so far 32 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.8 ms, runtime work 158 us avg, 3459 us max | so far 33 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 100 us avg, 170 us max | so far 34 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 97 us avg, 192 us max | so far 35 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 78 us avg, 118 us max | so far 36 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 82 us avg, 156 us max | so far 37 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 81 us avg, 164 us max | so far 38 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 78 us avg, 258 us max | so far 39 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 97 us avg, 216 us max | so far 40 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
## last lines of the app's output
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:42:53.377 dReadMe[75531:204626] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:55598)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:42:53.377 dReadMe[75531:204626] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 08:42:53.722 dReadMe[75531:204439] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 98 us avg, 204 us max | so far 20 s drawing, 8 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:42:54.724 dReadMe[75531:204439] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 84 us avg, 142 us max | so far 21 s drawing, 8 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:42:55.724 dReadMe[75531:204439] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 82 us avg, 152 us max | so far 22 s drawing, 8 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:42:56.727 dReadMe[75531:204439] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 83 us avg, 149 us max | so far 23 s drawing, 8 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:42:57.491 dReadMe[75531:204439] lab-rotate: asked for 1 left
I/lx-jni: native first called: overrideBySynchronousMountPropsAtMountingAndroid()Z
2026-12-29 08:42:57.547 dReadMe[75531:204439] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.uimanager.RootViewManager
2026-12-29 08:42:57.554 dReadMe[75531:204439] droid: content frame 62,0 750x382 of 874x402 points
2026-12-29 08:42:57.729 dReadMe[75531:204439] perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 33.5 ms, runtime work 81 us avg, 174 us max | so far 24 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:42:58.733 dReadMe[75531:204439] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 97 us avg, 714 us max | so far 25 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:42:59.738 dReadMe[75531:204439] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 91 us avg, 159 us max | so far 26 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:43:00.739 dReadMe[75531:204439] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 120 us avg, 618 us max | so far 27 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:43:01.741 dReadMe[75531:204439] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 111 us avg, 1041 us max | so far 28 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:43:02.745 dReadMe[75531:204439] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 80 us avg, 175 us max | so far 29 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:43:03.748 dReadMe[75531:204439] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 98 us avg, 179 us max | so far 30 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:43:04.751 dReadMe[75531:204439] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 98 us avg, 178 us max | so far 31 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:43:05.487 dReadMe[75531:204439] lab-rotate: asked for 2 portrait
2026-12-29 08:43:05.509 dReadMe[75531:204439] droid: content frame 0,62 402x778 of 402x874 points
2026-12-29 08:43:05.751 dReadMe[75531:204439] perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.8 ms, runtime work 101 us avg, 250 us max | so far 32 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:43:06.751 dReadMe[75531:204439] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.8 ms, runtime work 158 us avg, 3459 us max | so far 33 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:43:07.753 dReadMe[75531:204439] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 100 us avg, 170 us max | so far 34 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:43:08.756 dReadMe[75531:204439] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 97 us avg, 192 us max | so far 35 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:43:09.757 dReadMe[75531:204439] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 78 us avg, 118 us max | so far 36 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:43:10.761 dReadMe[75531:204439] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 82 us avg, 156 us max | so far 37 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:43:11.761 dReadMe[75531:204439] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 81 us avg, 164 us max | so far 38 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:43:12.764 dReadMe[75531:204439] perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 78 us avg, 258 us max | so far 39 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:43:13.768 dReadMe[75531:204439] perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 97 us avg, 216 us max | so far 40 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
## app's system log (last lines, full in sim-applog.log)
2026-12-29 08:42:57.729 Df dReadMe[75531:31e97] perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 33.5 ms, runtime work 81 us avg, 174 us max | so far 24 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:42:58.733 Df dReadMe[75531:31e97] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 97 us avg, 714 us max | so far 25 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:42:59.738 Df dReadMe[75531:31e97] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 91 us avg, 159 us max | so far 26 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:43:00.739 Df dReadMe[75531:31e97] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 120 us avg, 618 us max | so far 27 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:43:01.741 Df dReadMe[75531:31e97] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 111 us avg, 1041 us max | so far 28 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:43:02.745 Df dReadMe[75531:31e97] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 80 us avg, 175 us max | so far 29 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:43:03.748 Df dReadMe[75531:31e97] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 98 us avg, 179 us max | so far 30 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:43:04.751 Df dReadMe[75531:31e97] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 98 us avg, 178 us max | so far 31 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:43:05.487 Df dReadMe[75531:31e97] (labrotate.dylib) lab-rotate: asked for 2 portrait
2026-12-29 08:43:05.487 Df dReadMe[75531:31e97] [com.apple.FrontBoard:SceneClient] [(FBSceneManager):sceneID:com.duckyisc00l.dreadme-default] Sending action(s) in update: <_UIOrientationRequestAction: 0x1270b0001>
2026-12-29 08:43:05.505 Df dReadMe[75531:31e97] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.dreadme-default  persistentID: 94BC4081-4A72-4B1A-A8DE-3E9F285B3551
2026-12-29 08:43:05.505 Df dReadMe[75531:31e97] [com.apple.UIKit:Orientation] <UIWindowScene: 0x10e82ae00> (94BC4081-4A72-4B1A-A8DE-3E9F285B3551) Scene will change interface orientation: portrait (1)
2026-12-29 08:43:05.505 Df dReadMe[75531:31e97] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x10e82ae00> (94BC4081-4A72-4B1A-A8DE-3E9F285B3551)
2026-12-29 08:43:05.509 Df dReadMe[75531:31e97] droid: content frame 0,62 402x778 of 402x874 points
2026-12-29 08:43:05.511 Df dReadMe[75531:31e97] [com.apple.UIKit:InterfaceStyle] Should send trait collection or coordinate space update, interface style 1 -> 1, <UIWindowScene: 0x10e82ae00> (94BC4081-4A72-4B1A-A8DE-3E9F285B3551)
2026-12-29 08:43:05.544 Df dReadMe[75531:31e97] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.dreadme-default  persistentID: 94BC4081-4A72-4B1A-A8DE-3E9F285B3551
2026-12-29 08:43:05.751 Df dReadMe[75531:31e97] perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.8 ms, runtime work 101 us avg, 250 us max | so far 32 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:43:06.751 Df dReadMe[75531:31e97] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.8 ms, runtime work 158 us avg, 3459 us max | so far 33 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:43:07.753 Df dReadMe[75531:31e97] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 100 us avg, 170 us max | so far 34 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:43:08.756 Df dReadMe[75531:31e97] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 97 us avg, 192 us max | so far 35 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:43:09.757 Df dReadMe[75531:31e97] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 78 us avg, 118 us max | so far 36 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:43:10.760 Df dReadMe[75531:31e97] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 82 us avg, 156 us max | so far 37 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:43:11.761 Df dReadMe[75531:31e97] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 81 us avg, 164 us max | so far 38 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:43:12.764 Df dReadMe[75531:31e97] perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 78 us avg, 258 us max | so far 39 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
2026-12-29 08:43:13.768 Df dReadMe[75531:31e97] perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 97 us avg, 216 us max | so far 40 s drawing, 10 stalls, 2 over 50 ms, longest 99.5 ms, work max 32963 us
## where the time went
+0s start
+2s signed
+7s booted, home screen up
+9s installed
+10s launched
+28s watched 15s
+28s input tool ready
+52s steps done
+69s recording turned into GIF and contact sheet
+72s logs read, done
