SUMMARY: PASS. launched, still running, crash reports 0, steps 3 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.rreadme (rReadMe)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.rreadme: 3804
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot 0-start
swipe 50%,75% -> 50%,30%
swipe 50%,30% -> 50%,75% (input stopped part way: may have gone through)
shot 1-after-scroll
tap 50% 50%
shot 2-after-tap
after the steps: still running
fps: median 3, p10 3, best 3 over 1 seconds of motion (20 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:3: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:4: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:74: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:75: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x4 similar]
sim-console.log:84: droid-crash: uncaught on DefaultDispatcher-worker-1: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:93: droid-crash: uncaught on DefaultDispatcher-worker-1 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:96: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:127: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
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
sim-console.log:211: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactScrollViewManager   [x2 similar]
sim-console.log:215: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactTextViewManager   [x2 similar]
sim-console.log:216: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.image.ReactImageManager   [x2 similar]
sim-console.log:217: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.safeareaview.ReactSafeAreaViewManager   [x2 similar]
sim-console.log:218: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager   [x2 similar]
sim-console.log:219: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.ReactProgressBarViewManager   [x2 similar]
sim-console.log:220: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.drawer.ReactDrawerLayoutManager   [x2 similar]
... and 53 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 2 s, process start to main() 6.3 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 225 ms (background, from main())
perf: first frame 9078 ms after launch, 1179 ms after main()
perf: startup (ms after main): app delegate 97, didFinishLaunching 281, native libraries 332, droid start 595, Application made 598, providers 671, Application.onCreate 736, window 748, MainActivity resumed 1078, MainActivity.onCreate 1078, first frame 1179
perf: stall 221 ms = app code (taps, posts) 82 ms (inflating 2 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 120 ms (9 views), other 18 ms
perf: flat views 3, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 73 ms = app code (taps, posts) 2 ms (inflating 0 ms, 0 layouts), frame pass 2 ms (measure+layout 2 ms), drawing 1 ms (1 views), other 66 ms
perf: 39 frames, main thread stalls 5 over 16.7 ms, 2 over 50 ms, longest 221.4 ms, runtime work 1555 us avg, 37294 us max | so far 1 s drawing, 5 stalls, 2 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 124 us avg, 470 us max | so far 2 s drawing, 5 stalls, 2 over 50 ms, longest 221.4 ms, work max 37294 us
perf: warmed 38 view classes in 5 ms (background)
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 25.0 ms, runtime work 116 us avg, 545 us max | so far 3 s drawing, 6 stalls, 2 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 132 us avg, 1315 us max | so far 4 s drawing, 6 stalls, 2 over 50 ms, longest 221.4 ms, work max 37294 us
perf: warmed fallback fonts in 821 ms (background), each ms: 167 113 18 14 20 40 1 11 4 14 3 4 2 0 8 1 0 0
perf: text input warmed in 51 ms
perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 55 ms
perf: 56 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 55.8 ms, runtime work 119 us avg, 434 us max | so far 5 s drawing, 7 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 94 us avg, 250 us max | so far 6 s drawing, 7 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.9 ms, runtime work 112 us avg, 344 us max | so far 7 s drawing, 7 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 56 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 29.9 ms, runtime work 143 us avg, 1475 us max | so far 8 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.4 ms, runtime work 152 us avg, 2170 us max | so far 9 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 115 us avg, 510 us max | so far 10 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.3 ms, runtime work 111 us avg, 235 us max | so far 11 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 110 us avg, 404 us max | so far 12 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 88 us avg, 198 us max | so far 13 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: startup at 15 s (ms after main): app delegate 97, didFinishLaunching 281, native libraries 332, droid start 595, Application made 598, providers 671, Application.onCreate 736, window 748, MainActivity resumed 1078, MainActivity.onCreate 1078, text input warmed 5813
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.4 ms, runtime work 120 us avg, 729 us max | so far 14 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.8 ms, runtime work 177 us avg, 1946 us max | so far 15 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 102 us avg, 336 us max | so far 16 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 130 us avg, 871 us max | so far 17 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 178 us avg, 4519 us max | so far 18 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 116 us avg, 277 us max | so far 19 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 98 us avg, 161 us max | so far 20 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.6 ms, runtime work 142 us avg, 1697 us max | so far 21 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 127 us avg, 1379 us max | so far 22 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 95 us avg, 393 us max | so far 23 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 105 us avg, 291 us max | so far 24 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 118 us avg, 1303 us max | so far 25 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 198 us avg, 4881 us max | so far 26 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 131 us avg, 537 us max | so far 27 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.7 ms, runtime work 112 us avg, 369 us max | so far 28 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.1 ms, runtime work 153 us avg, 1064 us max | so far 29 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.4 ms, runtime work 114 us avg, 249 us max | so far 30 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 117 us avg, 478 us max | so far 31 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 108 us avg, 218 us max | so far 32 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 177 us avg, 4988 us max | so far 33 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.3 ms, runtime work 127 us avg, 961 us max | so far 34 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 105 us avg, 553 us max | so far 35 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 101 us avg, 267 us max | so far 36 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 94 us avg, 331 us max | so far 37 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 130 us avg, 735 us max | so far 38 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 115 us avg, 719 us max | so far 39 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 100 us avg, 337 us max | so far 40 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 175 us avg, 2426 us max | so far 41 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 107 us avg, 252 us max | so far 42 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 127 us avg, 1413 us max | so far 43 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 109 us avg, 272 us max | so far 44 s drawing, 10 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 60 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 35.0 ms, runtime work 116 us avg, 845 us max | so far 45 s drawing, 11 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.3 ms, runtime work 102 us avg, 390 us max | so far 46 s drawing, 11 stalls, 3 over 50 ms, longest 221.4 ms, work max 37294 us
perf: stall 58 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 58 ms
perf: 57 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 58.0 ms, runtime work 87 us avg, 179 us max | so far 47 s drawing, 12 stalls, 4 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.3 ms, runtime work 82 us avg, 152 us max | so far 48 s drawing, 12 stalls, 4 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 100 us avg, 252 us max | so far 49 s drawing, 12 stalls, 4 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 100 us avg, 239 us max | so far 50 s drawing, 12 stalls, 4 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 95 us avg, 181 us max | so far 51 s drawing, 12 stalls, 4 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 85 us avg, 171 us max | so far 52 s drawing, 12 stalls, 4 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 94 us avg, 346 us max | so far 53 s drawing, 12 stalls, 4 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 85 us avg, 243 us max | so far 54 s drawing, 12 stalls, 4 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 77 us avg, 136 us max | so far 55 s drawing, 12 stalls, 4 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.9 ms, runtime work 93 us avg, 304 us max | so far 56 s drawing, 12 stalls, 4 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 101 us avg, 232 us max | so far 57 s drawing, 12 stalls, 4 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 104 us avg, 307 us max | so far 58 s drawing, 12 stalls, 4 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.6 ms, runtime work 95 us avg, 288 us max | so far 59 s drawing, 12 stalls, 4 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 89 us avg, 315 us max | so far 60 s drawing, 12 stalls, 4 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.8 ms, runtime work 98 us avg, 446 us max | so far 61 s drawing, 12 stalls, 4 over 50 ms, longest 221.4 ms, work max 37294 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 125 us avg, 718 us max | so far 62 s drawing, 12 stalls, 4 over 50 ms, longest 221.4 ms, work max 37294 us
perf: stall 681 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 681 ms
perf: 57 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 681.9 ms, runtime work 94 us avg, 275 us max | so far 63 s drawing, 13 stalls, 5 over 50 ms, longest 681.9 ms, work max 37294 us
perf: 56 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 33.0 ms, runtime work 92 us avg, 270 us max | so far 64 s drawing, 17 stalls, 5 over 50 ms, longest 681.9 ms, work max 37294 us
perf: 55 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 46.3 ms, runtime work 86 us avg, 236 us max | so far 65 s drawing, 19 stalls, 5 over 50 ms, longest 681.9 ms, work max 37294 us
## last lines of the app's output
	at yj.run(Unknown Source)


Tap to dismiss.)
2026-12-28 19:12:29.299 rReadMe[3804:17104] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.4 ms, runtime work 283 us avg, 11281 us max | so far 103 s drawing, 31 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:30.301 rReadMe[3804:17104] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 110 us avg, 969 us max | so far 104 s drawing, 31 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:31.305 rReadMe[3804:17104] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 151 us avg, 1053 us max | so far 105 s drawing, 31 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:32.308 rReadMe[3804:17104] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 110 us avg, 377 us max | so far 106 s drawing, 31 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:33.312 rReadMe[3804:17104] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 121 us avg, 608 us max | so far 107 s drawing, 31 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:34.316 rReadMe[3804:17104] perf: 55 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 46.1 ms, runtime work 104 us avg, 286 us max | so far 108 s drawing, 33 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:35.319 rReadMe[3804:17104] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.8 ms, runtime work 99 us avg, 434 us max | so far 109 s drawing, 33 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:36.323 rReadMe[3804:17104] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 110 us avg, 481 us max | so far 110 s drawing, 33 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:37.325 rReadMe[3804:17104] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 73 us avg, 127 us max | so far 111 s drawing, 33 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:38.326 rReadMe[3804:17104] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 80 us avg, 149 us max | so far 112 s drawing, 33 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:39.331 rReadMe[3804:17104] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 87 us avg, 170 us max | so far 113 s drawing, 33 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:40.334 rReadMe[3804:17104] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 176 us avg, 2079 us max | so far 114 s drawing, 33 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:41.337 rReadMe[3804:17104] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 101 us avg, 238 us max | so far 115 s drawing, 33 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:42.340 rReadMe[3804:17104] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.5 ms, runtime work 90 us avg, 195 us max | so far 116 s drawing, 33 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:43.344 rReadMe[3804:17104] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 90 us avg, 163 us max | so far 117 s drawing, 33 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:44.349 rReadMe[3804:17104] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 110 us avg, 587 us max | so far 118 s drawing, 33 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:45.351 rReadMe[3804:17104] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 93 us avg, 314 us max | so far 119 s drawing, 33 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:46.354 rReadMe[3804:17104] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.4 ms, runtime work 84 us avg, 266 us max | so far 120 s drawing, 33 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:47.357 rReadMe[3804:17104] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 79 us avg, 209 us max | so far 121 s drawing, 33 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:48.363 rReadMe[3804:17104] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 77 us avg, 205 us max | so far 122 s drawing, 33 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:49.368 rReadMe[3804:17104] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.5 ms, runtime work 120 us avg, 393 us max | so far 123 s drawing, 33 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:50.369 rReadMe[3804:17104] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.6 ms, runtime work 91 us avg, 266 us max | so far 124 s drawing, 34 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:51.373 rReadMe[3804:17104] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 88 us avg, 185 us max | so far 125 s drawing, 34 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:52.375 rReadMe[3804:17104] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 100 us avg, 1077 us max | so far 126 s drawing, 34 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:53.379 rReadMe[3804:17104] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 76 us avg, 121 us max | so far 127 s drawing, 34 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:54.380 rReadMe[3804:17104] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 93 us avg, 304 us max | so far 128 s drawing, 34 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:55.381 rReadMe[3804:17104] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 87 us avg, 526 us max | so far 129 s drawing, 34 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:56.385 rReadMe[3804:17104] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 89 us avg, 255 us max | so far 130 s drawing, 34 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:57.386 rReadMe[3804:17104] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 99 us avg, 354 us max | so far 131 s drawing, 34 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:57.775 rReadMe[3804:17104] perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 59 ms
2026-12-28 19:12:58.390 rReadMe[3804:17104] perf: 56 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 59.8 ms, runtime work 110 us avg, 578 us max | so far 132 s drawing, 35 stalls, 10 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:59.397 rReadMe[3804:17104] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 111 us avg, 427 us max | so far 133 s drawing, 35 stalls, 10 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:13:00.396 rReadMe[3804:17104] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.4 ms, runtime work 107 us avg, 293 us max | so far 134 s drawing, 35 stalls, 10 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:13:01.400 rReadMe[3804:17104] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 93 us avg, 254 us max | so far 135 s drawing, 35 stalls, 10 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:13:02.402 rReadMe[3804:17104] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 101 us avg, 312 us max | so far 136 s drawing, 35 stalls, 10 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:13:03.407 rReadMe[3804:17104] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 95 us avg, 186 us max | so far 137 s drawing, 35 stalls, 10 over 50 ms, longest 681.9 ms, work max 37294 us
## app's system log (last lines, full in sim-applog.log)
2026-12-28 19:12:50.034 Df rReadMe[3804:42d0] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 19:12:50.034 Df rReadMe[3804:42d0] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 19:12:50.039 Df rReadMe[3804:42d0] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 19:12:50.057 Df rReadMe[3804:42d0] [com.apple.UIKit:KeyboardFocusAssistant] <compose failure [shared UUID]>
2026-12-28 19:12:50.146 Df rReadMe[3804:42d0] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.6 ms, runtime work 91 us avg, 266 us max | so far 124 s drawing, 34 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:51.150 Df rReadMe[3804:42d0] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 88 us avg, 185 us max | so far 125 s drawing, 34 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:52.151 Df rReadMe[3804:42d0] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 100 us avg, 1077 us max | so far 126 s drawing, 34 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:53.155 Df rReadMe[3804:42d0] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 76 us avg, 121 us max | so far 127 s drawing, 34 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:54.155 Df rReadMe[3804:42d0] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 93 us avg, 304 us max | so far 128 s drawing, 34 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:55.156 Df rReadMe[3804:42d0] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 87 us avg, 526 us max | so far 129 s drawing, 34 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:56.159 Df rReadMe[3804:42d0] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 89 us avg, 255 us max | so far 130 s drawing, 34 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:57.160 Df rReadMe[3804:42d0] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 99 us avg, 354 us max | so far 131 s drawing, 34 stalls, 9 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:57.492 Df rReadMe[3804:42d0] [com.apple.GenerativeModels:availability] <compose failure [shared UUID]>
2026-12-28 19:12:57.492 Df rReadMe[3804:42d0] [com.apple.GenerativeModels:availability] <compose failure [shared UUID]>
2026-12-28 19:12:57.548 Df rReadMe[3804:42d0] perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 59 ms
2026-12-28 19:12:57.777 Df rReadMe[3804:42d0] [com.apple.GenerativeModels:availability] <compose failure [shared UUID]>
2026-12-28 19:12:57.777 Df rReadMe[3804:42d0] [com.apple.GenerativeModels:availability] <compose failure [shared UUID]>
2026-12-28 19:12:58.163 Df rReadMe[3804:42d0] perf: 56 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 59.8 ms, runtime work 110 us avg, 578 us max | so far 132 s drawing, 35 stalls, 10 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:12:59.170 Df rReadMe[3804:42d0] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 111 us avg, 427 us max | so far 133 s drawing, 35 stalls, 10 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:13:00.168 Df rReadMe[3804:42d0] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.4 ms, runtime work 107 us avg, 293 us max | so far 134 s drawing, 35 stalls, 10 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:13:01.171 Df rReadMe[3804:42d0] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 93 us avg, 254 us max | so far 135 s drawing, 35 stalls, 10 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:13:01.764 Df rReadMe[3804:42d0] [com.apple.GenerativeModels:availability] <compose failure [shared UUID]>
2026-12-28 19:13:01.764 Df rReadMe[3804:42d0] [com.apple.GenerativeModels:availability] <compose failure [shared UUID]>
2026-12-28 19:13:02.173 Df rReadMe[3804:42d0] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 101 us avg, 312 us max | so far 136 s drawing, 35 stalls, 10 over 50 ms, longest 681.9 ms, work max 37294 us
2026-12-28 19:13:03.178 Df rReadMe[3804:42d0] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 95 us avg, 186 us max | so far 137 s drawing, 35 stalls, 10 over 50 ms, longest 681.9 ms, work max 37294 us
## where the time went
+1s start
+30s simulator booted by prep.sh
+34s signed
+44s booted, home screen up
+67s installed
+73s launched
+138s watched 45s
+138s input tool ready
+215s steps done
+432s recording turned into GIF and contact sheet
+437s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.4.1
[+6s] simulator F852F897-E237-4900-A00E-504F5C61EED1: booting
[+284s] Pillow ready
[+289s] simulator booted
[+306s] frames.swift compile failed (run.sh uses 'swift' instead)
[+349s] fps.swift compiled
[+349s] all ready
