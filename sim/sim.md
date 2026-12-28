SUMMARY: PASS. launched, still running, crash reports 0, steps 3 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.rwakelan (rWakeLan)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.rwakelan: 13221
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
fps: no motion seen (17 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:74: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:110: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:123: I/lx-jni: native first called: initHybrid(Lcom/facebook/react/runtime/JSRuntimeFactory;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/modules/core/JavaTimerManager;Lcom/facebook/react/runtime/JSTimerExecutor;Lcom/facebook/react/interfaces/exceptionmana
sim-console.log:158: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.swmansion.rnscreens.ModalScreenViewManager   [x2 similar]
sim-console.log:162: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.uimanager.U_   [x2 similar]
sim-console.log:166: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.swmansion.rnscreens.ScreenContentWrapperManager   [x2 similar]
sim-console.log:167: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.swmansion.rnscreens.ScreenContainerViewManager   [x2 similar]
sim-console.log:168: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.swmansion.rnscreens.SearchBarManager   [x2 similar]
sim-console.log:169: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaViewManager   [x2 similar]
sim-console.log:170: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.p   [x2 similar]
sim-console.log:171: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.th3rdwave.safeareacontext.SafeAreaProviderManager   [x2 similar]
sim-console.log:172: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.swmansion.rnscreens.ScreenFooterManager   [x2 similar]
sim-console.log:173: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.swmansion.rnscreens.ScreenStackHeaderSubviewManager   [x2 similar]
sim-console.log:174: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.swmansion.rnscreens.ScreenStackHeaderConfigViewManager   [x2 similar]
sim-console.log:175: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.swmansion.rnscreens.ScreenStackViewManager   [x2 similar]
sim-console.log:176: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.swmansion.rnscreens.ScreenViewManager   [x2 similar]
sim-console.log:186: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager   [x2 similar]
sim-console.log:187: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.ReactTextInputManager   [x2 similar]
sim-console.log:188: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.H_   [x2 similar]
sim-console.log:189: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollViewManager   [x2 similar]
sim-console.log:190: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.frescosupport.FrescoBasedReactTextInlineImageViewManager   [x2 similar]
sim-console.log:191: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.frescosupport.a   [x2 similar]
sim-console.log:192: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager   [x2 similar]
... and 63 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 3.9 s (loading the program; ps gives whole seconds)
perf: probe on
perf: flat views 3, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 5678 ms after launch, 1175 ms after main()
perf: startup (ms after main): app delegate 96, didFinishLaunching 594, native libraries 625, droid start 847, Application made 849, providers 859, Application.onCreate 875, window 887, MainActivity resumed 1090, MainActivity.onCreate 1090, first frame 1175
perf: stall 171 ms = app code (taps, posts) 59 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 49 ms (8 views), other 62 ms
perf: warmed the main font in 114 ms (background, from main())
perf: stall 87 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 87 ms
perf: stall 58 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 58 ms
perf: first text measure on the main thread 1 ms
perf: stall 75 ms = app code (taps, posts) 43 ms (inflating 0 ms, 0 layouts), frame pass 43 ms (measure+layout 0 ms), drawing 3 ms (21 views), other 0 ms
perf: stall 162 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 162 ms
perf: 34 frames, main thread stalls 12 over 16.7 ms, 5 over 50 ms, longest 171.6 ms, runtime work 1721 us avg, 43760 us max | so far 1 s drawing, 12 stalls, 5 over 50 ms, longest 171.6 ms, work max 43760 us
perf: flat views 18, turned real: children 3, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 130 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 129 ms
perf: 50 frames, main thread stalls 5 over 16.7 ms, 1 over 50 ms, longest 130.0 ms, runtime work 70 us avg, 143 us max | so far 2 s drawing, 17 stalls, 6 over 50 ms, longest 171.6 ms, work max 43760 us
perf: warmed 49 view classes in 37 ms (background)
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 68 us avg, 90 us max | so far 3 s drawing, 17 stalls, 6 over 50 ms, longest 171.6 ms, work max 43760 us
perf: warmed fallback fonts in 678 ms (background), each ms: 70 109 12 16 4 29 0 10 8 8 5 0 2 0 4 0 0 0
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 70 us avg, 144 us max | so far 4 s drawing, 17 stalls, 6 over 50 ms, longest 171.6 ms, work max 43760 us
perf: text input warmed in 122 ms
perf: stall 129 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 129 ms
perf: 52 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 129.8 ms, runtime work 79 us avg, 161 us max | so far 5 s drawing, 18 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.7 ms, runtime work 87 us avg, 184 us max | so far 6 s drawing, 18 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 86 us avg, 149 us max | so far 7 s drawing, 18 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 87 us avg, 227 us max | so far 8 s drawing, 18 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 111 us avg, 1320 us max | so far 9 s drawing, 18 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 80 us avg, 138 us max | so far 10 s drawing, 18 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 89 us avg, 236 us max | so far 11 s drawing, 18 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 83 us avg, 151 us max | so far 12 s drawing, 18 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 85 us avg, 330 us max | so far 13 s drawing, 18 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: startup at 15 s (ms after main): app delegate 96, didFinishLaunching 594, native libraries 625, droid start 847, Application made 849, providers 859, Application.onCreate 875, window 887, MainActivity resumed 1090, MainActivity.onCreate 1090, text input warmed 6022
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 89 us avg, 284 us max | so far 14 s drawing, 18 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.4 ms, runtime work 86 us avg, 220 us max | so far 15 s drawing, 18 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 85 us avg, 179 us max | so far 16 s drawing, 18 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 77 us avg, 127 us max | so far 17 s drawing, 18 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 83 us avg, 167 us max | so far 18 s drawing, 18 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 85 us avg, 200 us max | so far 19 s drawing, 18 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 77 us avg, 170 us max | so far 20 s drawing, 18 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 89 us avg, 178 us max | so far 21 s drawing, 18 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 89 us avg, 550 us max | so far 22 s drawing, 18 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 86 us avg, 219 us max | so far 23 s drawing, 18 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 98 us avg, 269 us max | so far 24 s drawing, 18 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 101 us avg, 345 us max | so far 25 s drawing, 18 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 88 us avg, 155 us max | so far 26 s drawing, 18 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 86 us avg, 244 us max | so far 27 s drawing, 18 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 90 us avg, 265 us max | so far 28 s drawing, 18 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 83 us avg, 169 us max | so far 29 s drawing, 18 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 25.9 ms, runtime work 78 us avg, 165 us max | so far 30 s drawing, 19 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 87 us avg, 233 us max | so far 31 s drawing, 19 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 82 us avg, 158 us max | so far 32 s drawing, 19 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 76 us avg, 167 us max | so far 33 s drawing, 19 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 88 us avg, 190 us max | so far 34 s drawing, 19 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.4 ms, runtime work 105 us avg, 407 us max | so far 35 s drawing, 19 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 107 us avg, 600 us max | so far 36 s drawing, 19 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 97 us avg, 256 us max | so far 37 s drawing, 19 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 95 us avg, 241 us max | so far 38 s drawing, 19 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 73 us avg, 138 us max | so far 39 s drawing, 19 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.4 ms, runtime work 85 us avg, 669 us max | so far 40 s drawing, 19 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 86 us avg, 511 us max | so far 41 s drawing, 19 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.9 ms, runtime work 87 us avg, 585 us max | so far 42 s drawing, 19 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 70 us avg, 187 us max | so far 43 s drawing, 19 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 93 us avg, 426 us max | so far 44 s drawing, 19 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 75 us avg, 216 us max | so far 45 s drawing, 19 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 81 us avg, 166 us max | so far 46 s drawing, 19 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 101 us avg, 655 us max | so far 47 s drawing, 19 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.3 ms, runtime work 89 us avg, 515 us max | so far 48 s drawing, 19 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 79 us avg, 536 us max | so far 49 s drawing, 19 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 67 us avg, 144 us max | so far 50 s drawing, 19 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 73 us avg, 210 us max | so far 51 s drawing, 19 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 65 us avg, 113 us max | so far 52 s drawing, 19 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 67 us avg, 146 us max | so far 53 s drawing, 19 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 77 us avg, 285 us max | so far 54 s drawing, 19 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 71 us avg, 154 us max | so far 55 s drawing, 19 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 19.4 ms, runtime work 75 us avg, 243 us max | so far 56 s drawing, 21 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 83 us avg, 157 us max | so far 57 s drawing, 21 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 111 us avg, 254 us max | so far 58 s drawing, 21 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 96 us avg, 680 us max | so far 59 s drawing, 21 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.9 ms, runtime work 109 us avg, 1245 us max | so far 60 s drawing, 21 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 89 us avg, 198 us max | so far 61 s drawing, 21 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 106 us avg, 786 us max | so far 62 s drawing, 21 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
## last lines of the app's output
2026-12-28 19:18:25.215 rWakeLan[13221:44260] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 94 us avg, 239 us max | so far 66 s drawing, 21 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:26.218 rWakeLan[13221:44260] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 101 us avg, 456 us max | so far 67 s drawing, 21 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:27.222 rWakeLan[13221:44260] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 95 us avg, 666 us max | so far 68 s drawing, 21 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:28.224 rWakeLan[13221:44260] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 92 us avg, 186 us max | so far 69 s drawing, 21 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:29.228 rWakeLan[13221:44260] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 150 us avg, 2382 us max | so far 70 s drawing, 21 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:30.231 rWakeLan[13221:44260] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 91 us avg, 161 us max | so far 71 s drawing, 21 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:31.235 rWakeLan[13221:44260] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 79 us avg, 136 us max | so far 72 s drawing, 21 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:32.240 rWakeLan[13221:44260] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 88 us avg, 210 us max | so far 73 s drawing, 21 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:33.243 rWakeLan[13221:44260] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 87 us avg, 249 us max | so far 74 s drawing, 21 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:34.245 rWakeLan[13221:44260] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 96 us avg, 480 us max | so far 75 s drawing, 21 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:35.247 rWakeLan[13221:44260] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 80 us avg, 367 us max | so far 76 s drawing, 21 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:36.252 rWakeLan[13221:44260] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 74 us avg, 207 us max | so far 77 s drawing, 21 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:37.255 rWakeLan[13221:44260] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 90 us avg, 832 us max | so far 78 s drawing, 21 stalls, 7 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:37.581 rWakeLan[13221:44260] perf: touch on com.facebook.react.views.view.g, which took it
2026-12-28 19:18:37.591 rWakeLan[13221:44260] perf: stall 60 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 8 ms (1 views), other 51 ms
2026-12-28 19:18:38.257 rWakeLan[13221:44260] perf: 55 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 60.2 ms, runtime work 91 us avg, 317 us max | so far 79 s drawing, 23 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:38.735 rWakeLan[13221:44260] perf: tap to frame 6.7 ms (Save)
2026-12-28 19:18:39.259 rWakeLan[13221:44260] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 73 us avg, 139 us max | so far 80 s drawing, 23 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:40.260 rWakeLan[13221:44260] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 83 us avg, 297 us max | so far 81 s drawing, 23 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:41.262 rWakeLan[13221:44260] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 74 us avg, 181 us max | so far 82 s drawing, 23 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:42.265 rWakeLan[13221:44260] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 75 us avg, 151 us max | so far 83 s drawing, 23 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:42.597 rWakeLan[13221:44260] perf: touch on com.facebook.react.views.view.g, which took it
2026-12-28 19:18:43.267 rWakeLan[13221:44260] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 68 us avg, 131 us max | so far 84 s drawing, 23 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:43.920 rWakeLan[13221:44260] perf: tap to frame 8.3 ms (Add Device)
2026-12-28 19:18:44.269 rWakeLan[13221:44260] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 110 us avg, 304 us max | so far 85 s drawing, 23 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:45.270 rWakeLan[13221:44260] perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 40.6 ms, runtime work 141 us avg, 639 us max | so far 86 s drawing, 24 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:46.275 rWakeLan[13221:44260] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 80 us avg, 148 us max | so far 87 s drawing, 24 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:47.278 rWakeLan[13221:44260] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.1 ms, runtime work 97 us avg, 283 us max | so far 88 s drawing, 24 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:48.280 rWakeLan[13221:44260] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 105 us avg, 312 us max | so far 89 s drawing, 24 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:49.280 rWakeLan[13221:44260] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 104 us avg, 296 us max | so far 90 s drawing, 24 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:49.871 rWakeLan[13221:44260] perf: touch on com.facebook.react.views.view.g, which took it
2026-12-28 19:18:49.946 rWakeLan[13221:44260] perf: tap to frame 23.1 ms (Add Device)
2026-12-28 19:18:50.281 rWakeLan[13221:44260] perf: 57 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 25.5 ms, runtime work 119 us avg, 424 us max | so far 91 s drawing, 26 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:51.284 rWakeLan[13221:44260] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 95 us avg, 320 us max | so far 92 s drawing, 26 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:52.288 rWakeLan[13221:44260] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 111 us avg, 258 us max | so far 93 s drawing, 26 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:53.292 rWakeLan[13221:44260] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 100 us avg, 762 us max | so far 94 s drawing, 26 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:54.295 rWakeLan[13221:44260] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 93 us avg, 242 us max | so far 95 s drawing, 26 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:55.298 rWakeLan[13221:44260] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 100 us avg, 349 us max | so far 96 s drawing, 26 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:56.301 rWakeLan[13221:44260] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 89 us avg, 991 us max | so far 97 s drawing, 26 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:57.307 rWakeLan[13221:44260] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 88 us avg, 997 us max | so far 98 s drawing, 26 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
## app's system log (last lines, full in sim-applog.log)
2026-12-28 19:18:43.520 Df rWakeLan[13221:ace4] perf: tap to frame 8.3 ms (Add Device)
2026-12-28 19:18:43.869 Df rWakeLan[13221:ace4] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 110 us avg, 304 us max | so far 85 s drawing, 23 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:44.870 Df rWakeLan[13221:ace4] perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 40.6 ms, runtime work 141 us avg, 639 us max | so far 86 s drawing, 24 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:45.874 Df rWakeLan[13221:ace4] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 80 us avg, 148 us max | so far 87 s drawing, 24 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:46.877 Df rWakeLan[13221:ace4] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.1 ms, runtime work 97 us avg, 283 us max | so far 88 s drawing, 24 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:47.878 Df rWakeLan[13221:ace4] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 105 us avg, 312 us max | so far 89 s drawing, 24 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:48.878 Df rWakeLan[13221:ace4] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 104 us avg, 296 us max | so far 90 s drawing, 24 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:49.466 Df rWakeLan[13221:ace4] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 19:18:49.466 Df rWakeLan[13221:ace4] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 19:18:49.466 Df rWakeLan[13221:ace4] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 19:18:49.468 Df rWakeLan[13221:ace4] perf: touch on com.facebook.react.views.view.g, which took it
2026-12-28 19:18:49.518 Df rWakeLan[13221:ace4] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 19:18:49.519 Df rWakeLan[13221:ace4] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 19:18:49.519 Df rWakeLan[13221:ace4] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 19:18:49.540 Df rWakeLan[13221:ace4] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 19:18:49.543 Df rWakeLan[13221:ace4] perf: tap to frame 23.1 ms (Add Device)
2026-12-28 19:18:49.567 Df rWakeLan[13221:ace4] [com.apple.UIKit:KeyboardFocusAssistant] <compose failure [shared UUID]>
2026-12-28 19:18:49.879 Df rWakeLan[13221:ace4] perf: 57 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 25.5 ms, runtime work 119 us avg, 424 us max | so far 91 s drawing, 26 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:50.881 Df rWakeLan[13221:ace4] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 95 us avg, 320 us max | so far 92 s drawing, 26 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:51.884 Df rWakeLan[13221:ace4] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 111 us avg, 258 us max | so far 93 s drawing, 26 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:52.888 Df rWakeLan[13221:ace4] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 100 us avg, 762 us max | so far 94 s drawing, 26 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:53.891 Df rWakeLan[13221:ace4] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 93 us avg, 242 us max | so far 95 s drawing, 26 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:54.893 Df rWakeLan[13221:ace4] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 100 us avg, 349 us max | so far 96 s drawing, 26 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:55.896 Df rWakeLan[13221:ace4] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 89 us avg, 991 us max | so far 97 s drawing, 26 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
2026-12-28 19:18:56.901 Df rWakeLan[13221:ace4] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 88 us avg, 997 us max | so far 98 s drawing, 26 stalls, 8 over 50 ms, longest 171.6 ms, work max 43760 us
## where the time went
+0s start
+0s simulator booted by prep.sh
+2s signed
+2s booted, home screen up
+4s installed
+6s launched
+65s watched 45s
+65s input tool ready
+108s steps done
+122s recording turned into GIF and contact sheet
+125s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.4.1
[+6s] simulator F852F897-E237-4900-A00E-504F5C61EED1: booting
[+284s] Pillow ready
[+289s] simulator booted
[+306s] frames.swift compile failed (run.sh uses 'swift' instead)
[+349s] fps.swift compiled
[+349s] all ready
