SUMMARY: PASS. launched, still running, crash reports 0, steps 3 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.rlibrestatus (rLibreStatus)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.rlibrestatus: 27316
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
fps: no motion seen (19 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-console.log:72: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:103: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:118: I/lx-jni: native first called: initHybrid(Lcom/facebook/react/runtime/JSRuntimeFactory;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/modules/core/JavaTimerManager;Lcom/facebook/react/runtime/JSTimerExecutor;Lcom/facebook/react/interfaces/exceptionmana
sim-console.log:165: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.BV.LinearGradient.LinearGradientManager   [x2 similar]
sim-console.log:166: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.uimanager.V_   [x2 similar]
sim-console.log:167: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.brentvatne.exoplayer.ReactExoplayerViewManager   [x2 similar]
sim-console.log:168: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaViewManager   [x2 similar]
sim-console.log:169: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.p   [x2 similar]
sim-console.log:170: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaProviderManager   [x2 similar]
sim-console.log:174: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager   [x2 similar]
sim-console.log:175: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.ReactTextInputManager   [x2 similar]
sim-console.log:176: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.F_   [x2 similar]
sim-console.log:178: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollViewManager   [x2 similar]
sim-console.log:179: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.frescosupport.FrescoBasedReactTextInlineImageViewManager   [x2 similar]
sim-console.log:180: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.frescosupport.a   [x2 similar]
sim-console.log:181: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager   [x2 similar]
sim-console.log:185: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.d   [x2 similar]
sim-console.log:186: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactScrollViewManager   [x2 similar]
sim-console.log:187: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactVirtualTextViewManager   [x2 similar]
sim-console.log:188: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.t   [x2 similar]
sim-console.log:192: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactTextViewManager   [x2 similar]
sim-console.log:193: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.k   [x2 similar]
sim-console.log:194: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.image.ReactImageManager   [x2 similar]
... and 53 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start -0 s, process start to main() 4.7 s (loading the program; ps gives whole seconds)
perf: probe on
perf: flat views 3, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 202 ms (background, from main())
perf: first frame 5622 ms after launch, 1406 ms after main()
perf: startup (ms after main): app delegate 207, didFinishLaunching 554, native libraries 578, droid start 751, Application made 752, providers 762, Application.onCreate 783, window 802, MainActivity resumed 987, MainActivity.onCreate 987, first frame 1406
perf: stall 486 ms = app code (taps, posts) 50 ms (inflating 3 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 109 ms (8 views), other 325 ms
perf: stall 62 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 61 ms
perf: media query file 0 rows in 24 ms
perf: media query file 0 rows in 0 ms
perf: media query file 0 rows in 1 ms
perf: first text measure on the main thread 28 ms
perf: media query file 0 rows in 1 ms
perf: stall 56 ms = app code (taps, posts) 41 ms (inflating 0 ms, 0 layouts), frame pass 41 ms (measure+layout 0 ms), drawing 5 ms (25 views), other 0 ms
perf: stall 87 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 87 ms
perf: 22 frames, main thread stalls 5 over 16.7 ms, 4 over 50 ms, longest 486.1 ms, runtime work 2931 us avg, 41694 us max | so far 1 s drawing, 5 stalls, 4 over 50 ms, longest 486.1 ms, work max 41694 us
perf: flat views 13, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 3, used directly 0
perf: stall 291 ms = app code (taps, posts) 6 ms (inflating 0 ms, 0 layouts), frame pass 6 ms (measure+layout 0 ms), drawing 2 ms (36 views), other 275 ms
perf: stall 124 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (3 views), other 123 ms
perf: 32 frames, main thread stalls 6 over 16.7 ms, 2 over 50 ms, longest 291.3 ms, runtime work 1077 us avg, 22428 us max | so far 2 s drawing, 11 stalls, 6 over 50 ms, longest 486.1 ms, work max 41694 us
perf: flat views 38, turned real: children 3, touches 0, fade or turn 0, moving 0, overlap 23, used directly 0
perf: 55 frames, main thread stalls 5 over 16.7 ms, 0 over 50 ms, longest 42.8 ms, runtime work 111 us avg, 384 us max | so far 3 s drawing, 16 stalls, 6 over 50 ms, longest 486.1 ms, work max 41694 us
perf: warmed 41 view classes in 8 ms (background)
perf: warmed fallback fonts in 734 ms (background), each ms: 86 81 29 9 8 44 0 53 3 11 0 0 5 1 2 0 0 0
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.5 ms, runtime work 111 us avg, 549 us max | so far 4 s drawing, 17 stalls, 6 over 50 ms, longest 486.1 ms, work max 41694 us
perf: text input warmed in 133 ms
perf: stall 137 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 137 ms
perf: 53 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 137.7 ms, runtime work 111 us avg, 475 us max | so far 5 s drawing, 18 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 21.0 ms, runtime work 83 us avg, 146 us max | so far 6 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 85 us avg, 242 us max | so far 7 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 78 us avg, 157 us max | so far 8 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 80 us avg, 173 us max | so far 9 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 69 us avg, 119 us max | so far 10 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 87 us avg, 646 us max | so far 11 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.6 ms, runtime work 84 us avg, 546 us max | so far 12 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 87 us avg, 311 us max | so far 13 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 80 us avg, 249 us max | so far 14 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: startup at 15 s (ms after main): app delegate 207, didFinishLaunching 554, native libraries 578, droid start 751, Application made 752, providers 762, Application.onCreate 783, window 802, MainActivity resumed 987, MainActivity.onCreate 987, text input warmed 5953
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 101 us avg, 926 us max | so far 15 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 87 us avg, 284 us max | so far 16 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 79 us avg, 151 us max | so far 17 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 85 us avg, 176 us max | so far 18 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 80 us avg, 145 us max | so far 19 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 76 us avg, 136 us max | so far 20 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 76 us avg, 172 us max | so far 21 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 71 us avg, 131 us max | so far 22 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 68 us avg, 152 us max | so far 23 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 90 us avg, 558 us max | so far 24 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 73 us avg, 134 us max | so far 25 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 88 us avg, 1177 us max | so far 26 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 80 us avg, 135 us max | so far 27 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 81 us avg, 156 us max | so far 28 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 96 us avg, 617 us max | so far 29 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 67 us avg, 109 us max | so far 30 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 70 us avg, 118 us max | so far 31 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 69 us avg, 115 us max | so far 32 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 78 us avg, 466 us max | so far 33 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 71 us avg, 146 us max | so far 34 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 69 us avg, 107 us max | so far 35 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 76 us avg, 237 us max | so far 36 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 69 us avg, 149 us max | so far 37 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 72 us avg, 140 us max | so far 38 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 72 us avg, 124 us max | so far 39 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 86 us avg, 991 us max | so far 40 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 71 us avg, 139 us max | so far 41 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 77 us avg, 145 us max | so far 42 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 73 us avg, 143 us max | so far 43 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 67 us avg, 116 us max | so far 44 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 63 us avg, 122 us max | so far 45 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 86 us avg, 1284 us max | so far 46 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 67 us avg, 128 us max | so far 47 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 62 us avg, 112 us max | so far 48 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 81 us avg, 307 us max | so far 49 s drawing, 19 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.1 ms, runtime work 74 us avg, 147 us max | so far 50 s drawing, 20 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 76 us avg, 132 us max | so far 51 s drawing, 20 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 80 us avg, 289 us max | so far 52 s drawing, 20 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 73 us avg, 171 us max | so far 53 s drawing, 20 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 65 us avg, 99 us max | so far 54 s drawing, 20 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 65 us avg, 115 us max | so far 55 s drawing, 20 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 68 us avg, 126 us max | so far 56 s drawing, 20 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 67 us avg, 120 us max | so far 57 s drawing, 20 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
## last lines of the app's output
2026-12-28 19:22:38.795 rLibreStatus[27316:81376] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 76 us avg, 132 us max | so far 51 s drawing, 20 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:22:39.798 rLibreStatus[27316:81376] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 80 us avg, 289 us max | so far 52 s drawing, 20 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:22:40.802 rLibreStatus[27316:81376] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 73 us avg, 171 us max | so far 53 s drawing, 20 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:22:41.804 rLibreStatus[27316:81376] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 65 us avg, 99 us max | so far 54 s drawing, 20 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:22:42.808 rLibreStatus[27316:81376] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 65 us avg, 115 us max | so far 55 s drawing, 20 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:22:43.810 rLibreStatus[27316:81376] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 68 us avg, 126 us max | so far 56 s drawing, 20 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:22:44.811 rLibreStatus[27316:81376] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 67 us avg, 120 us max | so far 57 s drawing, 20 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:22:45.811 rLibreStatus[27316:81376] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 74 us avg, 188 us max | so far 58 s drawing, 20 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:22:46.814 rLibreStatus[27316:81376] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 78 us avg, 177 us max | so far 59 s drawing, 20 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:22:47.815 rLibreStatus[27316:81376] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 73 us avg, 107 us max | so far 60 s drawing, 20 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:22:48.817 rLibreStatus[27316:81376] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.8 ms, runtime work 90 us avg, 325 us max | so far 61 s drawing, 20 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:22:49.818 rLibreStatus[27316:81376] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 95 us avg, 285 us max | so far 62 s drawing, 20 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:22:50.822 rLibreStatus[27316:81376] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 77 us avg, 127 us max | so far 63 s drawing, 20 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:22:51.826 rLibreStatus[27316:81376] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 69 us avg, 94 us max | so far 64 s drawing, 20 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:22:52.829 rLibreStatus[27316:81376] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 75 us avg, 166 us max | so far 65 s drawing, 20 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:22:53.830 rLibreStatus[27316:81376] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 85 us avg, 195 us max | so far 66 s drawing, 20 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:22:54.832 rLibreStatus[27316:81376] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 95 us avg, 346 us max | so far 67 s drawing, 20 stalls, 7 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:22:55.718 rLibreStatus[27316:81376] perf: touch on com.facebook.react.views.view.i, which took it
2026-12-28 19:22:55.729 rLibreStatus[27316:81376] perf: stall 61 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 4 ms (1 views), other 57 ms
2026-12-28 19:22:55.850 rLibreStatus[27316:81376] perf: stall 120 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 120 ms
2026-12-28 19:22:55.850 rLibreStatus[27316:81376] perf: 50 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 120.8 ms, runtime work 80 us avg, 228 us max | so far 68 s drawing, 22 stalls, 9 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:22:56.850 rLibreStatus[27316:81376] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 86 us avg, 293 us max | so far 69 s drawing, 22 stalls, 9 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:22:56.920 rLibreStatus[27316:81376] perf: tap to frame 28.5 ms (Allow Permission)
2026-12-28 19:22:57.853 rLibreStatus[27316:81376] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 26.9 ms, runtime work 74 us avg, 178 us max | so far 70 s drawing, 23 stalls, 9 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:22:58.855 rLibreStatus[27316:81376] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 67 us avg, 94 us max | so far 71 s drawing, 23 stalls, 9 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:22:59.486 rLibreStatus[27316:81376] perf: touch on com.facebook.react.views.view.i, which took it
2026-12-28 19:22:59.856 rLibreStatus[27316:81376] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 85 us avg, 273 us max | so far 72 s drawing, 23 stalls, 9 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:23:00.243 rLibreStatus[27316:81376] perf: tap to frame 11.8 ms (Allow Permission)
2026-12-28 19:23:00.861 rLibreStatus[27316:81376] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 93 us avg, 245 us max | so far 73 s drawing, 23 stalls, 9 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:23:01.863 rLibreStatus[27316:81376] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 78 us avg, 157 us max | so far 74 s drawing, 23 stalls, 9 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:23:02.867 rLibreStatus[27316:81376] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 70 us avg, 159 us max | so far 75 s drawing, 23 stalls, 9 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:23:03.540 rLibreStatus[27316:81376] perf: touch on com.facebook.react.views.view.i, which took it
2026-12-28 19:23:03.664 rLibreStatus[27316:81376] perf: tap to frame 12.3 ms (Internal)
2026-12-28 19:23:03.868 rLibreStatus[27316:81376] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 79 us avg, 373 us max | so far 76 s drawing, 23 stalls, 9 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:23:04.868 rLibreStatus[27316:81376] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 67 us avg, 147 us max | so far 77 s drawing, 23 stalls, 9 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:23:05.874 rLibreStatus[27316:81376] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 69 us avg, 162 us max | so far 78 s drawing, 23 stalls, 9 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:23:06.876 rLibreStatus[27316:81376] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 67 us avg, 129 us max | so far 79 s drawing, 23 stalls, 9 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:23:07.882 rLibreStatus[27316:81376] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 72 us avg, 112 us max | so far 80 s drawing, 23 stalls, 9 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:23:08.885 rLibreStatus[27316:81376] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 76 us avg, 144 us max | so far 81 s drawing, 23 stalls, 9 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:23:09.888 rLibreStatus[27316:81376] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 73 us avg, 138 us max | so far 82 s drawing, 23 stalls, 9 over 50 ms, longest 486.1 ms, work max 41694 us
## app's system log (last lines, full in sim-applog.log)
2026-12-28 19:22:59.660 Df rLibreStatus[27316:13de0] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 19:22:59.703 Df rLibreStatus[27316:13de0] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 19:22:59.703 Df rLibreStatus[27316:13de0] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 19:22:59.703 Df rLibreStatus[27316:13de0] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 19:22:59.715 Df rLibreStatus[27316:13de0] perf: tap to frame 11.8 ms (Allow Permission)
2026-12-28 19:23:00.333 Df rLibreStatus[27316:13de0] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 93 us avg, 245 us max | so far 73 s drawing, 23 stalls, 9 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:23:01.335 Df rLibreStatus[27316:13de0] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 78 us avg, 157 us max | so far 74 s drawing, 23 stalls, 9 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:23:02.339 Df rLibreStatus[27316:13de0] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 70 us avg, 159 us max | so far 75 s drawing, 23 stalls, 9 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:23:03.010 Df rLibreStatus[27316:13de0] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 19:23:03.010 Df rLibreStatus[27316:13de0] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 19:23:03.010 Df rLibreStatus[27316:13de0] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 19:23:03.011 Df rLibreStatus[27316:13de0] perf: touch on com.facebook.react.views.view.i, which took it
2026-12-28 19:23:03.107 Df rLibreStatus[27316:13de0] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 19:23:03.111 Df rLibreStatus[27316:13de0] [com.apple.UIKit:KeyboardFocusAssistant] <compose failure [shared UUID]>
2026-12-28 19:23:03.122 Df rLibreStatus[27316:13de0] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 19:23:03.122 Df rLibreStatus[27316:13de0] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 19:23:03.122 Df rLibreStatus[27316:13de0] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 19:23:03.135 Df rLibreStatus[27316:13de0] perf: tap to frame 12.3 ms (Internal)
2026-12-28 19:23:03.338 Df rLibreStatus[27316:13de0] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 79 us avg, 373 us max | so far 76 s drawing, 23 stalls, 9 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:23:04.339 Df rLibreStatus[27316:13de0] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 67 us avg, 147 us max | so far 77 s drawing, 23 stalls, 9 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:23:05.343 Df rLibreStatus[27316:13de0] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 69 us avg, 162 us max | so far 78 s drawing, 23 stalls, 9 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:23:06.345 Df rLibreStatus[27316:13de0] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 67 us avg, 129 us max | so far 79 s drawing, 23 stalls, 9 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:23:07.350 Df rLibreStatus[27316:13de0] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 72 us avg, 112 us max | so far 80 s drawing, 23 stalls, 9 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:23:08.353 Df rLibreStatus[27316:13de0] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 76 us avg, 144 us max | so far 81 s drawing, 23 stalls, 9 over 50 ms, longest 486.1 ms, work max 41694 us
2026-12-28 19:23:09.356 Df rLibreStatus[27316:13de0] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 73 us avg, 138 us max | so far 82 s drawing, 23 stalls, 9 over 50 ms, longest 486.1 ms, work max 41694 us
## where the time went
+0s start
+1s simulator booted by prep.sh
+2s signed
+2s booted, home screen up
+4s installed
+5s launched
+58s watched 45s
+58s input tool ready
+91s steps done
+105s recording turned into GIF and contact sheet
+108s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.4.1
[+6s] simulator F852F897-E237-4900-A00E-504F5C61EED1: booting
[+284s] Pillow ready
[+289s] simulator booted
[+306s] frames.swift compile failed (run.sh uses 'swift' instead)
[+349s] fps.swift compiled
[+349s] all ready
