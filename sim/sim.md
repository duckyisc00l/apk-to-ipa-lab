SUMMARY: PASS. launched, still running, crash reports 0, steps 3 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.rmiroji (rMiroji)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.rmiroji: 26041
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot 0-start
swipe 50%,75% -> 50%,30%
swipe 50%,30% -> 50%,75%
shot 1-after-scroll
tap 50% 50%
shot 2-after-tap
after the steps: still running
fps: no motion seen (18 frames decoded)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:81: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:82: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:126: I/lx-jni: native first called: initHybrid(Lcom/facebook/react/runtime/JSRuntimeFactory;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/modules/core/JavaTimerManager;Lcom/facebook/react/runtime/JSTimerExecutor;Lcom/facebook/react/interfaces/exceptionmana
sim-console.log:187: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class expo.modules.kotlin.views.GroupViewManagerWrapper   [x2 similar]
sim-console.log:188: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.uimanager.V_   [x2 similar]
sim-console.log:189: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.reactnativecommunity.slider.ReactSliderManager   [x2 similar]
sim-console.log:190: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaViewManager   [x2 similar]
sim-console.log:191: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.p   [x2 similar]
sim-console.log:192: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaProviderManager   [x2 similar]
sim-console.log:197: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager   [x2 similar]
sim-console.log:198: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.ReactTextInputManager   [x2 similar]
sim-console.log:199: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.F_   [x2 similar]
sim-console.log:200: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollViewManager   [x2 similar]
sim-console.log:201: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.frescosupport.FrescoBasedReactTextInlineImageViewManager   [x2 similar]
sim-console.log:202: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.frescosupport.a   [x2 similar]
sim-console.log:203: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager   [x2 similar]
sim-console.log:204: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.d   [x2 similar]
sim-console.log:205: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactScrollViewManager   [x2 similar]
sim-console.log:206: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactVirtualTextViewManager   [x2 similar]
sim-console.log:207: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.s   [x2 similar]
sim-console.log:208: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager   [x2 similar]
sim-console.log:211: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactTextViewManager   [x2 similar]
sim-console.log:212: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.j   [x2 similar]
... and 74 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 5.3 s (loading the program; ps gives whole seconds)
perf: probe on
perf: warmed the main font in 139 ms (background, from main())
perf: first frame 6428 ms after launch, 1166 ms after main()
perf: startup (ms after main): app delegate 65, didFinishLaunching 473, native libraries 541, droid start 726, Application made 756, providers 770, Application.onCreate 812, window 828, MainActivity resumed 1063, MainActivity.onCreate 1063, first frame 1166
perf: stall 209 ms = app code (taps, posts) 79 ms (inflating 3 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 85 ms (8 views), other 44 ms
perf: flat views 3, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 55 ms = app code (taps, posts) 53 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 2 ms
perf: first text measure on the main thread 10 ms
perf: stall 198 ms = app code (taps, posts) 185 ms (inflating 0 ms, 0 layouts), frame pass 185 ms (measure+layout 0 ms), drawing 1 ms (11 views), other 0 ms
perf: stall 74 ms = app code (taps, posts) 68 ms (inflating 0 ms, 0 layouts), frame pass 55 ms (measure+layout 0 ms), drawing 0 ms (5 views), other 0 ms
perf: 26 frames, main thread stalls 7 over 16.7 ms, 4 over 50 ms, longest 209.2 ms, runtime work 10328 us avg, 185292 us max | so far 1 s drawing, 7 stalls, 4 over 50 ms, longest 209.2 ms, work max 185292 us
perf: flat views 10, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 3, used directly 0
perf: stall 67 ms = app code (taps, posts) 9 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 52 ms (1 views), other 5 ms
perf: warmed 53 view classes in 2 ms (background)
perf: 56 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 67.4 ms, runtime work 155 us avg, 3736 us max | so far 2 s drawing, 10 stalls, 5 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.9 ms, runtime work 91 us avg, 172 us max | so far 3 s drawing, 10 stalls, 5 over 50 ms, longest 209.2 ms, work max 185292 us
perf: warmed fallback fonts in 652 ms (background), each ms: 85 79 12 11 4 41 0 1 2 9 0 2 3 0 1 0 8 0
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 98 us avg, 279 us max | so far 4 s drawing, 10 stalls, 5 over 50 ms, longest 209.2 ms, work max 185292 us
perf: text input warmed in 126 ms
perf: stall 130 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 130 ms
perf: 52 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 130.6 ms, runtime work 98 us avg, 272 us max | so far 5 s drawing, 11 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: flat views 12, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 5, used directly 0
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.0 ms, runtime work 190 us avg, 4870 us max | so far 6 s drawing, 11 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.7 ms, runtime work 90 us avg, 263 us max | so far 7 s drawing, 11 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 74 us avg, 139 us max | so far 8 s drawing, 11 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 80 us avg, 191 us max | so far 9 s drawing, 11 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 32.8 ms, runtime work 87 us avg, 168 us max | so far 10 s drawing, 12 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 94 us avg, 572 us max | so far 11 s drawing, 12 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 100 us avg, 1076 us max | so far 12 s drawing, 12 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 83 us avg, 167 us max | so far 13 s drawing, 12 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: startup at 15 s (ms after main): app delegate 65, didFinishLaunching 473, native libraries 541, droid start 726, Application made 756, providers 770, Application.onCreate 812, window 828, MainActivity resumed 1063, MainActivity.onCreate 1063, text input warmed 5969
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 84 us avg, 220 us max | so far 14 s drawing, 12 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 76 us avg, 157 us max | so far 15 s drawing, 12 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 78 us avg, 156 us max | so far 16 s drawing, 12 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 82 us avg, 163 us max | so far 17 s drawing, 12 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 88 us avg, 264 us max | so far 18 s drawing, 12 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 81 us avg, 170 us max | so far 19 s drawing, 12 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 83 us avg, 244 us max | so far 20 s drawing, 12 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 85 us avg, 172 us max | so far 21 s drawing, 12 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 77 us avg, 159 us max | so far 22 s drawing, 12 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 95 us avg, 508 us max | so far 23 s drawing, 12 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 82 us avg, 216 us max | so far 24 s drawing, 12 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 85 us avg, 283 us max | so far 25 s drawing, 12 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.0 ms, runtime work 80 us avg, 369 us max | so far 26 s drawing, 12 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 86 us avg, 161 us max | so far 27 s drawing, 12 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 76 us avg, 147 us max | so far 28 s drawing, 12 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 82 us avg, 167 us max | so far 29 s drawing, 12 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 87 us avg, 514 us max | so far 30 s drawing, 12 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 83 us avg, 228 us max | so far 31 s drawing, 12 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 101 us avg, 241 us max | so far 32 s drawing, 12 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 81 us avg, 167 us max | so far 33 s drawing, 12 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.9 ms, runtime work 81 us avg, 183 us max | so far 34 s drawing, 13 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.5 ms, runtime work 98 us avg, 1056 us max | so far 35 s drawing, 13 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 84 us avg, 218 us max | so far 36 s drawing, 13 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 103 us avg, 257 us max | so far 37 s drawing, 13 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 109 us avg, 386 us max | so far 38 s drawing, 13 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 98 us avg, 771 us max | so far 39 s drawing, 13 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.7 ms, runtime work 94 us avg, 382 us max | so far 40 s drawing, 13 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.8 ms, runtime work 91 us avg, 223 us max | so far 41 s drawing, 13 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 108 us avg, 727 us max | so far 42 s drawing, 13 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.7 ms, runtime work 125 us avg, 1375 us max | so far 43 s drawing, 13 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 86 us avg, 285 us max | so far 44 s drawing, 13 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 85 us avg, 175 us max | so far 45 s drawing, 13 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.8 ms, runtime work 99 us avg, 354 us max | so far 46 s drawing, 13 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 89 us avg, 183 us max | so far 47 s drawing, 13 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 92 us avg, 283 us max | so far 48 s drawing, 13 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 103 us avg, 342 us max | so far 49 s drawing, 13 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 110 us avg, 1103 us max | so far 50 s drawing, 13 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 57 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 20.9 ms, runtime work 130 us avg, 576 us max | so far 51 s drawing, 16 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 94 us avg, 234 us max | so far 52 s drawing, 16 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 139 us avg, 2333 us max | so far 53 s drawing, 16 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.0 ms, runtime work 107 us avg, 273 us max | so far 54 s drawing, 16 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 100 us avg, 305 us max | so far 55 s drawing, 16 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 100 us avg, 270 us max | so far 56 s drawing, 16 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 109 us avg, 306 us max | so far 57 s drawing, 16 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 96 us avg, 275 us max | so far 58 s drawing, 16 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 95 us avg, 274 us max | so far 59 s drawing, 16 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.9 ms, runtime work 94 us avg, 151 us max | so far 60 s drawing, 16 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 102 us avg, 261 us max | so far 61 s drawing, 16 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 43.6 ms, runtime work 89 us avg, 196 us max | so far 62 s drawing, 17 stalls, 6 over 50 ms, longest 209.2 ms, work max 185292 us
## last lines of the app's output
	at J5.H.invoke(Unknown Source)
	at J5.a1$a.invoke(Unknown Source)
	at J5.a1$b.d(Unknown Source)
	at J5.X$a.H(Unknown Source)
	at H5.c_.c(Unknown Source)
	at Y4.N_.k(Unknown Source)
	at Y4.M_.a(Unknown Source)
	at Y4.M_.b(Unknown Source)
	at d5.a.a(Unknown Source)
	at d5.a.b(Unknown Source)
	at expo.modules.camera.ExpoCameraView.createCamera(Unknown Source)
	at expo.modules.camera.ExpoCameraView$c.t(Unknown Source)
	at q5.a.f(Unknown Source)
	at V6.P.run(Unknown Source)
	at android.os.Handler$Task.run(Handler.java:36)
	at lab.droid.ios.IosBackend.guard(IosBackend.java:139)
	at lab.droid.ios.IosBackend...

Tap to dismiss.)
2026-12-28 20:07:22.445 rMiroji[26041:78444] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 162 us avg, 4403 us max | so far 73 s drawing, 18 stalls, 7 over 50 ms, longest 209.2 ms, work max 185292 us
2026-12-28 20:07:23.448 rMiroji[26041:78444] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 101 us avg, 916 us max | so far 74 s drawing, 18 stalls, 7 over 50 ms, longest 209.2 ms, work max 185292 us
2026-12-28 20:07:24.453 rMiroji[26041:78444] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 90 us avg, 357 us max | so far 75 s drawing, 18 stalls, 7 over 50 ms, longest 209.2 ms, work max 185292 us
2026-12-28 20:07:24.602 rMiroji[26041:78444] perf: touch on androidx.camera.view.m, which turned it down
2026-12-28 20:07:24.603 rMiroji[26041:78444] perf: touch on com.facebook.react.views.view.i, which took it
2026-12-28 20:07:25.455 rMiroji[26041:78444] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.1 ms, runtime work 92 us avg, 248 us max | so far 76 s drawing, 18 stalls, 7 over 50 ms, longest 209.2 ms, work max 185292 us
2026-12-28 20:07:25.534 rMiroji[26041:78444] perf: tap to frame 17.9 ms (mirror-container)
2026-12-28 20:07:26.456 rMiroji[26041:78444] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 81 us avg, 153 us max | so far 77 s drawing, 18 stalls, 7 over 50 ms, longest 209.2 ms, work max 185292 us
2026-12-28 20:07:27.461 rMiroji[26041:78444] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 94 us avg, 197 us max | so far 78 s drawing, 18 stalls, 7 over 50 ms, longest 209.2 ms, work max 185292 us
2026-12-28 20:07:28.467 rMiroji[26041:78444] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 111 us avg, 1352 us max | so far 79 s drawing, 18 stalls, 7 over 50 ms, longest 209.2 ms, work max 185292 us
2026-12-28 20:07:29.065 rMiroji[26041:78444] perf: touch on androidx.camera.view.m, which turned it down
2026-12-28 20:07:29.066 rMiroji[26041:78444] perf: touch on com.facebook.react.views.view.i, which took it
2026-12-28 20:07:29.107 rMiroji[26041:78444] perf: tap to frame 8.8 ms (mirror-container)
2026-12-28 20:07:29.468 rMiroji[26041:78444] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 93 us avg, 357 us max | so far 80 s drawing, 18 stalls, 7 over 50 ms, longest 209.2 ms, work max 185292 us
2026-12-28 20:07:30.471 rMiroji[26041:78444] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 85 us avg, 171 us max | so far 81 s drawing, 18 stalls, 7 over 50 ms, longest 209.2 ms, work max 185292 us
2026-12-28 20:07:31.472 rMiroji[26041:78444] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 111 us avg, 1064 us max | so far 82 s drawing, 18 stalls, 7 over 50 ms, longest 209.2 ms, work max 185292 us
2026-12-28 20:07:32.475 rMiroji[26041:78444] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 83 us avg, 217 us max | so far 83 s drawing, 18 stalls, 7 over 50 ms, longest 209.2 ms, work max 185292 us
2026-12-28 20:07:33.478 rMiroji[26041:78444] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 72 us avg, 139 us max | so far 84 s drawing, 18 stalls, 7 over 50 ms, longest 209.2 ms, work max 185292 us
2026-12-28 20:07:34.479 rMiroji[26041:78444] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 116 us avg, 1002 us max | so far 85 s drawing, 18 stalls, 7 over 50 ms, longest 209.2 ms, work max 185292 us
2026-12-28 20:07:35.481 rMiroji[26041:78444] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 99 us avg, 200 us max | so far 86 s drawing, 18 stalls, 7 over 50 ms, longest 209.2 ms, work max 185292 us
2026-12-28 20:07:36.484 rMiroji[26041:78444] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 94 us avg, 1150 us max | so far 87 s drawing, 18 stalls, 7 over 50 ms, longest 209.2 ms, work max 185292 us
## app's system log (last lines, full in sim-applog.log)
2026-12-28 20:07:24.825 Df rMiroji[26041:1326c] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:07:24.825 Df rMiroji[26041:1326c] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:07:24.844 Df rMiroji[26041:1326c] perf: tap to frame 17.9 ms (mirror-container)
2026-12-28 20:07:25.764 Df rMiroji[26041:1326c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 81 us avg, 153 us max | so far 77 s drawing, 18 stalls, 7 over 50 ms, longest 209.2 ms, work max 185292 us
2026-12-28 20:07:26.769 Df rMiroji[26041:1326c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 94 us avg, 197 us max | so far 78 s drawing, 18 stalls, 7 over 50 ms, longest 209.2 ms, work max 185292 us
2026-12-28 20:07:27.775 Df rMiroji[26041:1326c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 111 us avg, 1352 us max | so far 79 s drawing, 18 stalls, 7 over 50 ms, longest 209.2 ms, work max 185292 us
2026-12-28 20:07:28.371 Df rMiroji[26041:1326c] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:07:28.371 Df rMiroji[26041:1326c] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:07:28.371 Df rMiroji[26041:1326c] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:07:28.373 Df rMiroji[26041:1326c] perf: touch on androidx.camera.view.m, which turned it down
2026-12-28 20:07:28.373 Df rMiroji[26041:1326c] perf: touch on com.facebook.react.views.view.i, which took it
2026-12-28 20:07:28.405 Df rMiroji[26041:1326c] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:07:28.405 Df rMiroji[26041:1326c] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:07:28.405 Df rMiroji[26041:1326c] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:07:28.414 Df rMiroji[26041:1326c] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 20:07:28.414 Df rMiroji[26041:1326c] perf: tap to frame 8.8 ms (mirror-container)
2026-12-28 20:07:28.472 Df rMiroji[26041:1326c] [com.apple.UIKit:KeyboardFocusAssistant] <compose failure [shared UUID]>
2026-12-28 20:07:28.775 Df rMiroji[26041:1326c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 93 us avg, 357 us max | so far 80 s drawing, 18 stalls, 7 over 50 ms, longest 209.2 ms, work max 185292 us
2026-12-28 20:07:29.778 Df rMiroji[26041:1326c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 85 us avg, 171 us max | so far 81 s drawing, 18 stalls, 7 over 50 ms, longest 209.2 ms, work max 185292 us
2026-12-28 20:07:30.778 Df rMiroji[26041:1326c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 111 us avg, 1064 us max | so far 82 s drawing, 18 stalls, 7 over 50 ms, longest 209.2 ms, work max 185292 us
2026-12-28 20:07:31.781 Df rMiroji[26041:1326c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 83 us avg, 217 us max | so far 83 s drawing, 18 stalls, 7 over 50 ms, longest 209.2 ms, work max 185292 us
2026-12-28 20:07:32.783 Df rMiroji[26041:1326c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 72 us avg, 139 us max | so far 84 s drawing, 18 stalls, 7 over 50 ms, longest 209.2 ms, work max 185292 us
2026-12-28 20:07:33.784 Df rMiroji[26041:1326c] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 116 us avg, 1002 us max | so far 85 s drawing, 18 stalls, 7 over 50 ms, longest 209.2 ms, work max 185292 us
2026-12-28 20:07:34.785 Df rMiroji[26041:1326c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 99 us avg, 200 us max | so far 86 s drawing, 18 stalls, 7 over 50 ms, longest 209.2 ms, work max 185292 us
2026-12-28 20:07:35.788 Df rMiroji[26041:1326c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 94 us avg, 1150 us max | so far 87 s drawing, 18 stalls, 7 over 50 ms, longest 209.2 ms, work max 185292 us
## where the time went
+0s start
+0s simulator booted by prep.sh
+5s signed
+5s booted, home screen up
+8s installed
+11s launched
+64s watched 45s
+64s input tool ready
+101s steps done
+115s recording turned into GIF and contact sheet
+119s logs read, done
### prep.sh (background, from job start)
[+6s] AXe ready: v2.4.1
[+6s] simulator F852F897-E237-4900-A00E-504F5C61EED1: booting
[+312s] frames.swift compile failed (run.sh uses 'swift' instead)
[+313s] Pillow install failed
[+339s] simulator booted
[+497s] fps.swift compiled
[+497s] all ready
