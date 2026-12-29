SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.wreadme (wReadMe)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
app launched with: -AppleLanguages (he) -AppleLocale he_IL
com.duckyisc00l.wreadme: 44933
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: Read Me Offline | Read Me | archive | settings | In any app, tap Share and pick Read Me Offline to add a link | סרגל גלילה אנכי, עמוד אחד | ‏0% | The app hit an error (uncaught on DefaultDispatcher-worker-1
after the steps: still running
fps: no motion seen (2 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:3: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:4: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:79: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:80: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:89: droid-crash: uncaught on DefaultDispatcher-worker-1: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:98: droid-crash: uncaught on DefaultDispatcher-worker-1 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:102: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:143: I/lx-jni: native first called: initHybrid(Lcom/facebook/react/runtime/JSRuntimeFactory;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/modules/core/JavaTimerManager;Lcom/facebook/react/runtime/JSTimerExecutor;Lcom/facebook/react/interfaces/exceptionmana
sim-console.log:144: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:197: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaViewManager   [x2 similar]
sim-console.log:198: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class rz0   [x2 similar]
sim-console.log:199: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaProviderManager   [x2 similar]
sim-console.log:200: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class n90   [x2 similar]
sim-console.log:210: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager   [x2 similar]
sim-console.log:211: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.virtual.view.ReactVirtualViewManager   [x2 similar]
sim-console.log:212: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.ReactTextInputManager   [x2 similar]
sim-console.log:214: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollViewManager   [x2 similar]
sim-console.log:215: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager   [x2 similar]
sim-console.log:217: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactScrollViewManager   [x2 similar]
sim-console.log:221: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactTextViewManager   [x2 similar]
sim-console.log:222: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.image.ReactImageManager   [x2 similar]
sim-console.log:223: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.safeareaview.ReactSafeAreaViewManager   [x2 similar]
sim-console.log:224: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager   [x2 similar]
sim-console.log:225: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.ReactProgressBarViewManager   [x2 similar]
sim-console.log:226: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.drawer.ReactDrawerLayoutManager   [x2 similar]
... and 12 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 3 s, process start to main() 3.0 s (loading the program; ps gives whole seconds)
perf: probe on
perf: slow draw 326 ms in android.widget.FrameLayout#ffffffff 0x0
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 192 ms (background, from main())
perf: flat views 3, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 8333 ms after launch, 1984 ms after main()
perf: startup (ms after main): app delegate 153, didFinishLaunching 420, native libraries 476, droid start 1060, Application made 1065, providers 1138, Application.onCreate 1166, window 1179, MainActivity resumed 1854, MainActivity.onCreate 1854, first frame 1984
perf: stall 214 ms = app code (taps, posts) 89 ms (inflating 9 ms, 1 layouts), frame pass 1 ms (measure+layout 1 ms), drawing 407 ms (9 views), other 0 ms
perf: stall 78 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 77 ms
perf: stall 127 ms = app code (taps, posts) 122 ms (inflating 0 ms, 0 layouts), frame pass 122 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 0 ms
perf: stall 119 ms = app code (taps, posts) 57 ms (inflating 0 ms, 0 layouts), frame pass 57 ms (measure+layout 0 ms), drawing 5 ms (7 views), other 0 ms
perf: 22 frames, main thread stalls 13 over 16.7 ms, 4 over 50 ms, longest 214.8 ms, runtime work 9141 us avg, 122334 us max | so far 1 s drawing, 13 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: warmed 38 view classes in 2 ms (background)
perf: 56 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 44.1 ms, runtime work 119 us avg, 1288 us max | so far 2 s drawing, 17 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 98 us avg, 277 us max | so far 3 s drawing, 17 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: warmed fallback fonts in 614 ms (background), each ms: 69 66 29 5 3 15 3 0 8 5 3 0 7 1 2 1 1 0
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.4 ms, runtime work 108 us avg, 603 us max | so far 4 s drawing, 17 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: text input warmed in 42 ms
perf: 56 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 48.9 ms, runtime work 109 us avg, 1172 us max | so far 5 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.3 ms, runtime work 124 us avg, 312 us max | so far 6 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 111 us avg, 977 us max | so far 7 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 103 us avg, 435 us max | so far 8 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.3 ms, runtime work 111 us avg, 661 us max | so far 9 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 90 us avg, 202 us max | so far 10 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 92 us avg, 157 us max | so far 11 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 122 us avg, 600 us max | so far 12 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 113 us avg, 386 us max | so far 13 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: startup at 15 s (ms after main): app delegate 153, didFinishLaunching 420, native libraries 476, droid start 1060, Application made 1065, providers 1138, Application.onCreate 1166, window 1179, MainActivity resumed 1854, MainActivity.onCreate 1854, text input warmed 6234
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 102 us avg, 390 us max | so far 14 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 147 us avg, 1691 us max | so far 15 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 106 us avg, 308 us max | so far 16 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 119 us avg, 351 us max | so far 17 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 108 us avg, 325 us max | so far 18 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 105 us avg, 234 us max | so far 19 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 89 us avg, 172 us max | so far 20 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 94 us avg, 176 us max | so far 21 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.4 ms, runtime work 121 us avg, 1429 us max | so far 22 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.3 ms, runtime work 90 us avg, 223 us max | so far 23 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 95 us avg, 165 us max | so far 24 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 106 us avg, 626 us max | so far 25 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.6 ms, runtime work 104 us avg, 508 us max | so far 26 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 99 us avg, 272 us max | so far 27 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.6 ms, runtime work 114 us avg, 506 us max | so far 28 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.7 ms, runtime work 102 us avg, 215 us max | so far 29 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.7 ms, runtime work 130 us avg, 1857 us max | so far 30 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.5 ms, runtime work 121 us avg, 335 us max | so far 31 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 93 us avg, 213 us max | so far 32 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.6 ms, runtime work 85 us avg, 148 us max | so far 33 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 96 us avg, 201 us max | so far 34 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.8 ms, runtime work 154 us avg, 3441 us max | so far 35 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.5 ms, runtime work 105 us avg, 280 us max | so far 36 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.3 ms, runtime work 114 us avg, 276 us max | so far 37 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.6 ms, runtime work 175 us avg, 2426 us max | so far 38 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
## last lines of the app's output
    at com.facebook.react.bridge.queue.MessageQueueThreadImpl$Companion.startNewBackgroundThread$lambda$0(Unknown Source)
    at com.facebook.react.bridge.queue.MessageQueueThreadImpl$Companion.a(Unknown Source)
    at e2.run(Unknown Source)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:31:58.212 wReadMe[44933:124663] droid-thread: HybridData DestructorThread WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at com.facebook.jni.DestructorThread$1.run(Unknown Source)
2026-12-29 13:31:58.212 wReadMe[44933:124663] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:31:58.212 wReadMe[44933:124663] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:65973)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 13:31:58.846 wReadMe[44933:124560] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 89 us avg, 172 us max | so far 20 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:31:59.847 wReadMe[44933:124560] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 94 us avg, 176 us max | so far 21 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:00.852 wReadMe[44933:124560] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.4 ms, runtime work 121 us avg, 1429 us max | so far 22 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:01.340 wReadMe[44933:124560] ax: first ask from accessibility, 3 elements
2026-12-29 13:32:01.853 wReadMe[44933:124560] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.3 ms, runtime work 90 us avg, 223 us max | so far 23 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:02.853 wReadMe[44933:124560] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 95 us avg, 165 us max | so far 24 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:03.854 wReadMe[44933:124560] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 106 us avg, 626 us max | so far 25 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:04.856 wReadMe[44933:124560] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.6 ms, runtime work 104 us avg, 508 us max | so far 26 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:05.860 wReadMe[44933:124560] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 99 us avg, 272 us max | so far 27 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:06.865 wReadMe[44933:124560] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.6 ms, runtime work 114 us avg, 506 us max | so far 28 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:07.868 wReadMe[44933:124560] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.7 ms, runtime work 102 us avg, 215 us max | so far 29 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:08.872 wReadMe[44933:124560] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.7 ms, runtime work 130 us avg, 1857 us max | so far 30 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:09.872 wReadMe[44933:124560] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.5 ms, runtime work 121 us avg, 335 us max | so far 31 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:10.873 wReadMe[44933:124560] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 93 us avg, 213 us max | so far 32 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:11.877 wReadMe[44933:124560] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.6 ms, runtime work 85 us avg, 148 us max | so far 33 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:12.881 wReadMe[44933:124560] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 96 us avg, 201 us max | so far 34 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:13.885 wReadMe[44933:124560] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.8 ms, runtime work 154 us avg, 3441 us max | so far 35 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:14.885 wReadMe[44933:124560] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.5 ms, runtime work 105 us avg, 280 us max | so far 36 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:15.885 wReadMe[44933:124560] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.3 ms, runtime work 114 us avg, 276 us max | so far 37 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:16.886 wReadMe[44933:124560] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.6 ms, runtime work 175 us avg, 2426 us max | so far 38 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Thread.run(Thread.java)
2026-12-29 13:31:58.212 Df wReadMe[44933:1e6f7] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:65973)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 13:31:58.846 Df wReadMe[44933:1e690] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 89 us avg, 172 us max | so far 20 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:31:59.847 Df wReadMe[44933:1e690] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 94 us avg, 176 us max | so far 21 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:00.852 Df wReadMe[44933:1e690] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.4 ms, runtime work 121 us avg, 1429 us max | so far 22 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:01.340 Df wReadMe[44933:1e690] ax: first ask from accessibility, 3 elements
2026-12-29 13:32:01.853 Df wReadMe[44933:1e690] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.3 ms, runtime work 90 us avg, 223 us max | so far 23 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:02.853 Df wReadMe[44933:1e690] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 95 us avg, 165 us max | so far 24 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:03.854 Df wReadMe[44933:1e690] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 106 us avg, 626 us max | so far 25 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:04.856 Df wReadMe[44933:1e690] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.6 ms, runtime work 104 us avg, 508 us max | so far 26 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:05.860 Df wReadMe[44933:1e690] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 99 us avg, 272 us max | so far 27 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:06.865 Df wReadMe[44933:1e690] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.6 ms, runtime work 114 us avg, 506 us max | so far 28 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:07.868 Df wReadMe[44933:1e690] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.7 ms, runtime work 102 us avg, 215 us max | so far 29 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:08.872 Df wReadMe[44933:1e690] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.7 ms, runtime work 130 us avg, 1857 us max | so far 30 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:09.872 Df wReadMe[44933:1e690] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.5 ms, runtime work 121 us avg, 335 us max | so far 31 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:10.873 Df wReadMe[44933:1e690] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 93 us avg, 213 us max | so far 32 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:11.877 Df wReadMe[44933:1e690] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.6 ms, runtime work 85 us avg, 148 us max | so far 33 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:12.881 Df wReadMe[44933:1e690] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 96 us avg, 201 us max | so far 34 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:13.885 Df wReadMe[44933:1e690] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.8 ms, runtime work 154 us avg, 3441 us max | so far 35 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:14.885 Df wReadMe[44933:1e690] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.5 ms, runtime work 105 us avg, 280 us max | so far 36 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:15.885 Df wReadMe[44933:1e690] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.3 ms, runtime work 114 us avg, 276 us max | so far 37 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
2026-12-29 13:32:16.886 Df wReadMe[44933:1e690] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.6 ms, runtime work 175 us avg, 2426 us max | so far 38 s drawing, 18 stalls, 4 over 50 ms, longest 214.8 ms, work max 122334 us
## where the time went
+0s start
+9s signed
+19s booted, home screen up
+25s installed
+34s launched
+58s watched 15s
+58s input tool ready
+72s steps done
+102s recording turned into GIF and contact sheet
+107s logs read, done
