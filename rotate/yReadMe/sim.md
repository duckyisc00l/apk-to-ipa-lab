SUMMARY: PASS. launched, still running, crash reports 0, steps 2 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.yreadme (yReadMe)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.yreadme: 14617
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
fps: median 13, p10 5, best 35 over 5 seconds of motion (127 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:78: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:99: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:100: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:113: droid-crash: uncaught on DefaultDispatcher-worker-1: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:128: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:142: I/lx-jni: native first called: initHybrid(Lcom/facebook/react/runtime/JSRuntimeFactory;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/modules/core/JavaTimerManager;Lcom/facebook/react/runtime/JSTimerExecutor;Lcom/facebook/react/interfaces/exceptionmana
sim-console.log:143: droid-crash: uncaught on DefaultDispatcher-worker-1 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:188: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaViewManager   [x2 similar]
sim-console.log:189: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class rz0   [x2 similar]
sim-console.log:190: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaProviderManager   [x2 similar]
sim-console.log:191: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class n90   [x2 similar]
sim-console.log:201: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager   [x2 similar]
sim-console.log:202: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.virtual.view.ReactVirtualViewManager   [x2 similar]
sim-console.log:203: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.ReactTextInputManager   [x2 similar]
sim-console.log:205: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollViewManager   [x2 similar]
sim-console.log:206: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager   [x2 similar]
sim-console.log:208: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactScrollViewManager   [x2 similar]
sim-console.log:217: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactTextViewManager   [x2 similar]
sim-console.log:218: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.image.ReactImageManager   [x2 similar]
sim-console.log:219: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.safeareaview.ReactSafeAreaViewManager   [x2 similar]
sim-console.log:220: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager   [x2 similar]
sim-console.log:221: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.ReactProgressBarViewManager   [x2 similar]
sim-console.log:222: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.drawer.ReactDrawerLayoutManager   [x2 similar]
... and 52 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 3.6 s (loading the program; ps gives whole seconds)
perf: probe on
perf: flat views 3, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 133 ms (background, from main())
perf: first frame 4558 ms after launch, 711 ms after main()
perf: startup (ms after main): app delegate 34, didFinishLaunching 313, native libraries 332, droid start 474, Application made 476, providers 501, Application.onCreate 514, window 538, MainActivity resumed 641, MainActivity.onCreate 641, first frame 711
perf: stall 97 ms = app code (taps, posts) 22 ms (inflating 3 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 32 ms (8 views), other 41 ms
perf: first text measure on the main thread 0 ms
perf: stall 85 ms = app code (taps, posts) 9 ms (inflating 0 ms, 0 layouts), frame pass 8 ms (measure+layout 8 ms), drawing 4 ms (1 views), other 61 ms
perf: stall 60 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 59 ms
perf: stall 52 ms = app code (taps, posts) 33 ms (inflating 0 ms, 0 layouts), frame pass 33 ms (measure+layout 0 ms), drawing 0 ms (7 views), other 0 ms
perf: 46 frames, main thread stalls 5 over 16.7 ms, 4 over 50 ms, longest 97.0 ms, runtime work 1175 us avg, 33432 us max | so far 1 s drawing, 5 stalls, 4 over 50 ms, longest 97.0 ms, work max 33432 us
perf: warmed 38 view classes in 1 ms (background)
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.7 ms, runtime work 60 us avg, 104 us max | so far 2 s drawing, 6 stalls, 4 over 50 ms, longest 97.0 ms, work max 33432 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 64 us avg, 126 us max | so far 3 s drawing, 6 stalls, 4 over 50 ms, longest 97.0 ms, work max 33432 us
perf: warmed fallback fonts in 535 ms (background), each ms: 5 2 3 1 11 1 0 0 1 1 2 5 0 0 3 3 0 35
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 80 us avg, 397 us max | so far 4 s drawing, 6 stalls, 4 over 50 ms, longest 97.0 ms, work max 33432 us
perf: text input warmed in 70 ms
perf: stall 72 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 72 ms
perf: 55 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 72.7 ms, runtime work 63 us avg, 94 us max | so far 5 s drawing, 7 stalls, 5 over 50 ms, longest 97.0 ms, work max 33432 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 78 us avg, 200 us max | so far 6 s drawing, 7 stalls, 5 over 50 ms, longest 97.0 ms, work max 33432 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 57 us avg, 82 us max | so far 7 s drawing, 7 stalls, 5 over 50 ms, longest 97.0 ms, work max 33432 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 60 us avg, 152 us max | so far 8 s drawing, 7 stalls, 5 over 50 ms, longest 97.0 ms, work max 33432 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 61 us avg, 124 us max | so far 9 s drawing, 7 stalls, 5 over 50 ms, longest 97.0 ms, work max 33432 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.7 ms, runtime work 56 us avg, 81 us max | so far 10 s drawing, 7 stalls, 5 over 50 ms, longest 97.0 ms, work max 33432 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 75 us avg, 219 us max | so far 11 s drawing, 7 stalls, 5 over 50 ms, longest 97.0 ms, work max 33432 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 63 us avg, 117 us max | so far 12 s drawing, 7 stalls, 5 over 50 ms, longest 97.0 ms, work max 33432 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 60 us avg, 133 us max | so far 13 s drawing, 7 stalls, 5 over 50 ms, longest 97.0 ms, work max 33432 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 52 us avg, 100 us max | so far 14 s drawing, 7 stalls, 5 over 50 ms, longest 97.0 ms, work max 33432 us
perf: startup at 15 s (ms after main): app delegate 34, didFinishLaunching 313, native libraries 332, droid start 474, Application made 476, providers 501, Application.onCreate 514, window 538, MainActivity resumed 641, MainActivity.onCreate 641, text input warmed 5617
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 53 us avg, 107 us max | so far 15 s drawing, 7 stalls, 5 over 50 ms, longest 97.0 ms, work max 33432 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 57 us avg, 79 us max | so far 16 s drawing, 7 stalls, 5 over 50 ms, longest 97.0 ms, work max 33432 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 100 us avg, 721 us max | so far 17 s drawing, 7 stalls, 5 over 50 ms, longest 97.0 ms, work max 33432 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 99 us avg, 1073 us max | so far 18 s drawing, 7 stalls, 5 over 50 ms, longest 97.0 ms, work max 33432 us
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 44.9 ms, runtime work 82 us avg, 233 us max | so far 19 s drawing, 8 stalls, 5 over 50 ms, longest 97.0 ms, work max 33432 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 78 us avg, 267 us max | so far 20 s drawing, 8 stalls, 5 over 50 ms, longest 97.0 ms, work max 33432 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 80 us avg, 141 us max | so far 21 s drawing, 8 stalls, 5 over 50 ms, longest 97.0 ms, work max 33432 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 73 us avg, 168 us max | so far 22 s drawing, 8 stalls, 5 over 50 ms, longest 97.0 ms, work max 33432 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 73 us avg, 124 us max | so far 23 s drawing, 8 stalls, 5 over 50 ms, longest 97.0 ms, work max 33432 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 78 us avg, 149 us max | so far 24 s drawing, 8 stalls, 5 over 50 ms, longest 97.0 ms, work max 33432 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 68 us avg, 119 us max | so far 25 s drawing, 8 stalls, 5 over 50 ms, longest 97.0 ms, work max 33432 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 68 us avg, 113 us max | so far 26 s drawing, 8 stalls, 5 over 50 ms, longest 97.0 ms, work max 33432 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 58 us avg, 88 us max | so far 27 s drawing, 8 stalls, 5 over 50 ms, longest 97.0 ms, work max 33432 us
perf: stall 100 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 15 ms), drawing 0 ms (0 views), other 100 ms
perf: 52 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 100.4 ms, runtime work 64 us avg, 185 us max | so far 28 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 58 us avg, 86 us max | so far 29 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 57 us avg, 106 us max | so far 30 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 56 us avg, 95 us max | so far 31 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 59 us avg, 102 us max | so far 32 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 54 us avg, 99 us max | so far 33 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 53 us avg, 93 us max | so far 34 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.0 ms, runtime work 54 us avg, 117 us max | so far 35 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 67 us avg, 225 us max | so far 36 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 72 us avg, 122 us max | so far 37 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 67 us avg, 90 us max | so far 38 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 74 us avg, 164 us max | so far 39 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 79 us avg, 160 us max | so far 40 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 77 us avg, 201 us max | so far 41 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 88 us avg, 214 us max | so far 42 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 119 us avg, 1957 us max | so far 43 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 99 us avg, 421 us max | so far 44 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 99 us avg, 273 us max | so far 45 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 83 us avg, 205 us max | so far 46 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
## last lines of the app's output
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:1)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:85)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 12:37:17.293 yReadMe[14617:296753] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 78 us avg, 267 us max | so far 20 s drawing, 8 stalls, 5 over 50 ms, longest 97.0 ms, work max 33432 us
2026-12-29 12:37:18.296 yReadMe[14617:296753] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 80 us avg, 141 us max | so far 21 s drawing, 8 stalls, 5 over 50 ms, longest 97.0 ms, work max 33432 us
2026-12-29 12:37:19.299 yReadMe[14617:296753] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 73 us avg, 168 us max | so far 22 s drawing, 8 stalls, 5 over 50 ms, longest 97.0 ms, work max 33432 us
2026-12-29 12:37:20.302 yReadMe[14617:296753] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 73 us avg, 124 us max | so far 23 s drawing, 8 stalls, 5 over 50 ms, longest 97.0 ms, work max 33432 us
2026-12-29 12:37:21.304 yReadMe[14617:296753] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 78 us avg, 149 us max | so far 24 s drawing, 8 stalls, 5 over 50 ms, longest 97.0 ms, work max 33432 us
2026-12-29 12:37:22.308 yReadMe[14617:296753] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 68 us avg, 119 us max | so far 25 s drawing, 8 stalls, 5 over 50 ms, longest 97.0 ms, work max 33432 us
2026-12-29 12:37:23.313 yReadMe[14617:296753] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 68 us avg, 113 us max | so far 26 s drawing, 8 stalls, 5 over 50 ms, longest 97.0 ms, work max 33432 us
2026-12-29 12:37:24.314 yReadMe[14617:296753] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 58 us avg, 88 us max | so far 27 s drawing, 8 stalls, 5 over 50 ms, longest 97.0 ms, work max 33432 us
2026-12-29 12:37:24.730 yReadMe[14617:296753] lab-rotate: asked for 1 left
I/lx-jni: native first called: overrideBySynchronousMountPropsAtMountingAndroid()Z
2026-12-29 12:37:24.788 yReadMe[14617:296753] W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.uimanager.RootViewManager
2026-12-29 12:37:24.795 yReadMe[14617:296753] droid: content frame 62,0 750x382 of 874x402 points
2026-12-29 12:37:24.861 yReadMe[14617:296753] perf: stall 100 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 15 ms), drawing 0 ms (0 views), other 100 ms
2026-12-29 12:37:25.314 yReadMe[14617:296753] perf: 52 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 100.4 ms, runtime work 64 us avg, 185 us max | so far 28 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
2026-12-29 12:37:26.316 yReadMe[14617:296753] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 58 us avg, 86 us max | so far 29 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
2026-12-29 12:37:27.316 yReadMe[14617:296753] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 57 us avg, 106 us max | so far 30 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
2026-12-29 12:37:28.322 yReadMe[14617:296753] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 56 us avg, 95 us max | so far 31 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
2026-12-29 12:37:29.326 yReadMe[14617:296753] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 59 us avg, 102 us max | so far 32 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
2026-12-29 12:37:30.328 yReadMe[14617:296753] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 54 us avg, 99 us max | so far 33 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
2026-12-29 12:37:31.329 yReadMe[14617:296753] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 53 us avg, 93 us max | so far 34 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
2026-12-29 12:37:32.226 yReadMe[14617:296753] lab-rotate: asked for 2 portrait
2026-12-29 12:37:32.241 yReadMe[14617:296753] droid: content frame 0,62 402x778 of 402x874 points
2026-12-29 12:37:32.329 yReadMe[14617:296753] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.0 ms, runtime work 54 us avg, 117 us max | so far 35 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
2026-12-29 12:37:33.333 yReadMe[14617:296753] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 67 us avg, 225 us max | so far 36 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
2026-12-29 12:37:34.337 yReadMe[14617:296753] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 72 us avg, 122 us max | so far 37 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
2026-12-29 12:37:35.342 yReadMe[14617:296753] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 67 us avg, 90 us max | so far 38 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
2026-12-29 12:37:36.344 yReadMe[14617:296753] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 74 us avg, 164 us max | so far 39 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
2026-12-29 12:37:37.348 yReadMe[14617:296753] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 79 us avg, 160 us max | so far 40 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
2026-12-29 12:37:38.351 yReadMe[14617:296753] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 77 us avg, 201 us max | so far 41 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
2026-12-29 12:37:39.354 yReadMe[14617:296753] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 88 us avg, 214 us max | so far 42 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
2026-12-29 12:37:40.354 yReadMe[14617:296753] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 119 us avg, 1957 us max | so far 43 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
2026-12-29 12:37:41.356 yReadMe[14617:296753] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 99 us avg, 421 us max | so far 44 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
2026-12-29 12:37:42.358 yReadMe[14617:296753] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 99 us avg, 273 us max | so far 45 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
2026-12-29 12:37:43.361 yReadMe[14617:296753] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 83 us avg, 205 us max | so far 46 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
## app's system log (last lines, full in sim-applog.log)
2026-12-29 12:37:31.910 Df yReadMe[14617:48731] [com.apple.FrontBoard:SceneClient] <compose failure [shared UUID]>
2026-12-29 12:37:31.921 Df yReadMe[14617:48731] [com.apple.UIKit:AppLifecycle] <compose failure [shared UUID]>
2026-12-29 12:37:31.921 Df yReadMe[14617:48731] [com.apple.UIKit:Orientation] <compose failure [shared UUID]>
2026-12-29 12:37:31.922 Df yReadMe[14617:48731] [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>
2026-12-29 12:37:31.925 Df yReadMe[14617:48731] droid: content frame 0,62 402x778 of 402x874 points
2026-12-29 12:37:31.927 Df yReadMe[14617:48731] [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>
2026-12-29 12:37:31.927 Df yReadMe[14617:48731] [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>
2026-12-29 12:37:31.945 Df yReadMe[14617:48731] [com.apple.UIKit:AppLifecycle] <compose failure [shared UUID]>
2026-12-29 12:37:31.945 Df yReadMe[14617:48731] [com.apple.UIKit:Orientation] <compose failure [shared UUID]>
2026-12-29 12:37:31.945 Df yReadMe[14617:48731] [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>
2026-12-29 12:37:31.945 Df yReadMe[14617:48731] [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>
2026-12-29 12:37:31.947 Df yReadMe[14617:48731] [com.apple.UIKit:AppLifecycle] <compose failure [shared UUID]>
2026-12-29 12:37:31.949 Df yReadMe[14617:48731] [com.apple.UIKit:KeyboardScene] <compose failure [shared UUID]>
2026-12-29 12:37:32.013 Df yReadMe[14617:48731] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.0 ms, runtime work 54 us avg, 117 us max | so far 35 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
2026-12-29 12:37:33.016 Df yReadMe[14617:48731] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 67 us avg, 225 us max | so far 36 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
2026-12-29 12:37:34.021 Df yReadMe[14617:48731] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 72 us avg, 122 us max | so far 37 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
2026-12-29 12:37:35.025 Df yReadMe[14617:48731] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 67 us avg, 90 us max | so far 38 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
2026-12-29 12:37:36.027 Df yReadMe[14617:48731] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 74 us avg, 164 us max | so far 39 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
2026-12-29 12:37:37.031 Df yReadMe[14617:48731] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 79 us avg, 160 us max | so far 40 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
2026-12-29 12:37:38.035 Df yReadMe[14617:48731] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 77 us avg, 201 us max | so far 41 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
2026-12-29 12:37:39.037 Df yReadMe[14617:48731] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 88 us avg, 214 us max | so far 42 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
2026-12-29 12:37:40.037 Df yReadMe[14617:48731] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 119 us avg, 1957 us max | so far 43 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
2026-12-29 12:37:41.039 Df yReadMe[14617:48731] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 99 us avg, 421 us max | so far 44 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
2026-12-29 12:37:42.041 Df yReadMe[14617:48731] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 99 us avg, 273 us max | so far 45 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
2026-12-29 12:37:43.044 Df yReadMe[14617:48731] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 83 us avg, 205 us max | so far 46 s drawing, 9 stalls, 6 over 50 ms, longest 100.4 ms, work max 33432 us
## where the time went
+0s start
+3s signed
+6s booted, home screen up
+7s installed
+9s launched
+30s watched 15s
+30s input tool ready
+56s steps done
+75s recording turned into GIF and contact sheet
+77s logs read, done
