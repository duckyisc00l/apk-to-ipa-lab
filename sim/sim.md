SUMMARY: PASS. launched, still running, crash reports 0, steps 3 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.rdemodulate (rDemodulate)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.rdemodulate: 19555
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
fps: median 3, p10 3, best 3 over 1 seconds of motion (19 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-console.log:36: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:84: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:104: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.drawer.ReactDrawerLayoutManager   [x2 similar]
sim-console.log:105: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.uimanager.Q_   [x2 similar]
sim-console.log:106: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollViewManager   [x2 similar]
sim-console.log:107: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactHorizontalScrollContainerViewManager   [x2 similar]
sim-console.log:109: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.ReactProgressBarViewManager   [x2 similar]
sim-console.log:110: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.progressbar.b   [x2 similar]
sim-console.log:111: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.scroll.ReactScrollViewManager   [x2 similar]
sim-console.log:112: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.ReactSwitchManager   [x2 similar]
sim-console.log:113: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.switchview.d   [x2 similar]
sim-console.log:114: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.safeareaview.ReactSafeAreaViewManager   [x2 similar]
sim-console.log:115: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.safeareaview.c   [x2 similar]
sim-console.log:116: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager   [x2 similar]
sim-console.log:117: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.frescosupport.FrescoBasedReactTextInlineImageViewManager   [x2 similar]
sim-console.log:118: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.frescosupport.a   [x2 similar]
sim-console.log:119: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.image.ReactImageManager   [x2 similar]
sim-console.log:120: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.modal.ReactModalHostManager   [x2 similar]
sim-console.log:121: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactRawTextManager   [x2 similar]
sim-console.log:122: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.e   [x2 similar]
sim-console.log:123: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.ReactTextInputManager   [x2 similar]
sim-console.log:124: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.textinput.D_   [x2 similar]
sim-console.log:125: W/unknown:ViewManagerPropertyUpdater: Could not find generated setter for class com.facebook.react.views.text.ReactTextViewManager   [x2 similar]
... and 89 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start -0 s, process start to main() 5.9 s (loading the program; ps gives whole seconds)
perf: probe on
perf: flat views 3, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 110 ms (background, from main())
perf: first frame 7277 ms after launch, 1503 ms after main()
perf: startup (ms after main): app delegate 262, didFinishLaunching 720, native libraries 745, droid start 899, Application made 904, providers 918, Application.onCreate 934, window 948, MainActivity resumed 1162, MainActivity.onCreate 1162, first frame 1503
perf: stall 427 ms = app code (taps, posts) 56 ms (inflating 2 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 73 ms (8 views), other 297 ms
perf: stall 215 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 214 ms
perf: first text measure on the main thread 0 ms
perf: stall 119 ms = app code (taps, posts) 19 ms (inflating 0 ms, 0 layouts), frame pass 19 ms (measure+layout 0 ms), drawing 10 ms (83 views), other 69 ms
perf: 16 frames, main thread stalls 5 over 16.7 ms, 3 over 50 ms, longest 427.6 ms, runtime work 1404 us avg, 19222 us max | so far 1 s drawing, 5 stalls, 3 over 50 ms, longest 427.6 ms, work max 19222 us
perf: warmed 44 view classes in 7 ms (background)
perf: flat views 17, turned real: children 2, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 337 ms = app code (taps, posts) 68 ms (inflating 0 ms, 0 layouts), frame pass 55 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 213 ms
perf: stall 182 ms = app code (taps, posts) 2 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (12 views), other 178 ms
perf: 24 frames, main thread stalls 6 over 16.7 ms, 2 over 50 ms, longest 337.8 ms, runtime work 2589 us avg, 55860 us max | so far 2 s drawing, 11 stalls, 5 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 54 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 45.7 ms, runtime work 100 us avg, 185 us max | so far 3 s drawing, 15 stalls, 5 over 50 ms, longest 427.6 ms, work max 55860 us
perf: warmed fallback fonts in 817 ms (background), each ms: 151 92 61 11 5 49 0 11 7 10 1 1 3 0 0 7 5 0
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 96 us avg, 318 us max | so far 4 s drawing, 15 stalls, 5 over 50 ms, longest 427.6 ms, work max 55860 us
perf: text input warmed in 159 ms
perf: stall 167 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 167 ms
perf: 51 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 167.9 ms, runtime work 97 us avg, 227 us max | so far 5 s drawing, 16 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.5 ms, runtime work 106 us avg, 366 us max | so far 6 s drawing, 17 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 116 us avg, 1371 us max | so far 7 s drawing, 17 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 96 us avg, 189 us max | so far 8 s drawing, 17 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 88 us avg, 173 us max | so far 9 s drawing, 17 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.3 ms, runtime work 95 us avg, 238 us max | so far 10 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.3 ms, runtime work 89 us avg, 172 us max | so far 11 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 90 us avg, 171 us max | so far 12 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 102 us avg, 446 us max | so far 13 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: startup at 15 s (ms after main): app delegate 262, didFinishLaunching 720, native libraries 745, droid start 899, Application made 904, providers 918, Application.onCreate 934, window 948, MainActivity resumed 1162, MainActivity.onCreate 1162, text input warmed 6120
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 95 us avg, 358 us max | so far 14 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 80 us avg, 134 us max | so far 15 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 96 us avg, 264 us max | so far 16 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 95 us avg, 250 us max | so far 17 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 93 us avg, 203 us max | so far 18 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 90 us avg, 211 us max | so far 19 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 94 us avg, 205 us max | so far 20 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 91 us avg, 306 us max | so far 21 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 104 us avg, 703 us max | so far 22 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 93 us avg, 323 us max | so far 23 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 99 us avg, 248 us max | so far 24 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 103 us avg, 515 us max | so far 25 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 94 us avg, 210 us max | so far 26 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 86 us avg, 147 us max | so far 27 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 111 us avg, 1609 us max | so far 28 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 94 us avg, 509 us max | so far 29 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 88 us avg, 199 us max | so far 30 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 83 us avg, 160 us max | so far 31 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 84 us avg, 153 us max | so far 32 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 80 us avg, 165 us max | so far 33 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 85 us avg, 178 us max | so far 34 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 87 us avg, 212 us max | so far 35 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 82 us avg, 223 us max | so far 36 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 101 us avg, 800 us max | so far 37 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 100 us avg, 617 us max | so far 38 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 104 us avg, 1656 us max | so far 39 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 75 us avg, 150 us max | so far 40 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 81 us avg, 156 us max | so far 41 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 84 us avg, 337 us max | so far 42 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 79 us avg, 161 us max | so far 43 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 93 us avg, 306 us max | so far 44 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 90 us avg, 169 us max | so far 45 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 95 us avg, 208 us max | so far 46 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 91 us avg, 237 us max | so far 47 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 100 us avg, 401 us max | so far 48 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 85 us avg, 236 us max | so far 49 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.6 ms, runtime work 75 us avg, 184 us max | so far 50 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 75 us avg, 204 us max | so far 51 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 78 us avg, 212 us max | so far 52 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 75 us avg, 170 us max | so far 53 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 72 us avg, 185 us max | so far 54 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 66 us avg, 132 us max | so far 55 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 76 us avg, 576 us max | so far 56 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 74 us avg, 178 us max | so far 57 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 80 us avg, 169 us max | so far 58 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 68 us avg, 154 us max | so far 59 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 70 us avg, 158 us max | so far 60 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 71 us avg, 122 us max | so far 61 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 69 us avg, 146 us max | so far 62 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 72 us avg, 194 us max | so far 63 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
## last lines of the app's output
2026-12-28 19:20:40.150 rDemodulate[19555:61120] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 74 us avg, 178 us max | so far 57 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:20:41.154 rDemodulate[19555:61120] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 80 us avg, 169 us max | so far 58 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:20:42.159 rDemodulate[19555:61120] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 68 us avg, 154 us max | so far 59 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:20:43.161 rDemodulate[19555:61120] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 70 us avg, 158 us max | so far 60 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:20:44.162 rDemodulate[19555:61120] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 71 us avg, 122 us max | so far 61 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:20:45.163 rDemodulate[19555:61120] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 69 us avg, 146 us max | so far 62 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:20:46.163 rDemodulate[19555:61120] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 72 us avg, 194 us max | so far 63 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:20:47.166 rDemodulate[19555:61120] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 71 us avg, 225 us max | so far 64 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:20:48.170 rDemodulate[19555:61120] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 70 us avg, 127 us max | so far 65 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:20:49.174 rDemodulate[19555:61120] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 69 us avg, 119 us max | so far 66 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:20:50.177 rDemodulate[19555:61120] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 71 us avg, 323 us max | so far 67 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:20:51.183 rDemodulate[19555:61120] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 76 us avg, 160 us max | so far 68 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:20:52.185 rDemodulate[19555:61120] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 81 us avg, 212 us max | so far 69 s drawing, 18 stalls, 6 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:20:52.266 rDemodulate[19555:61120] perf: touch on com.facebook.react.views.view.g, which turned it down
2026-12-28 19:20:52.267 rDemodulate[19555:61120] perf: touch on com.facebook.react.views.view.g, which took it
2026-12-28 19:20:52.287 rDemodulate[19555:61120] perf: stall 96 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 96 ms
2026-12-28 19:20:52.362 rDemodulate[19555:61120] perf: stall 64 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 64 ms
2026-12-28 19:20:53.188 rDemodulate[19555:61120] perf: 50 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 96.8 ms, runtime work 87 us avg, 254 us max | so far 70 s drawing, 20 stalls, 8 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:20:53.230 rDemodulate[19555:61120] perf: tap to frame 7.3 ms (Close modal)
I/lx-jni: native first called: jni_YGNodeRemoveChildJNI(JJ)V
I/lx-jni: native first called: jni_YGNodeResetJNI(J)V
2026-12-28 19:20:54.193 rDemodulate[19555:61120] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.2 ms, runtime work 206 us avg, 5678 us max | so far 71 s drawing, 21 stalls, 8 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:20:55.194 rDemodulate[19555:61120] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 74 us avg, 200 us max | so far 72 s drawing, 21 stalls, 8 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:20:55.820 rDemodulate[19555:61120] perf: touch on com.facebook.react.views.view.g, which took it
2026-12-28 19:20:56.197 rDemodulate[19555:61120] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 70 us avg, 147 us max | so far 73 s drawing, 21 stalls, 8 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:20:57.047 rDemodulate[19555:61120] perf: tap to frame 13.0 ms (Favorite stations will be shown here)
2026-12-28 19:20:57.198 rDemodulate[19555:61120] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 75 us avg, 161 us max | so far 74 s drawing, 21 stalls, 8 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:20:58.202 rDemodulate[19555:61120] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 67 us avg, 143 us max | so far 75 s drawing, 21 stalls, 8 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:20:59.203 rDemodulate[19555:61120] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 67 us avg, 144 us max | so far 76 s drawing, 21 stalls, 8 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:21:00.207 rDemodulate[19555:61120] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 78 us avg, 258 us max | so far 77 s drawing, 21 stalls, 8 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:21:00.335 rDemodulate[19555:61120] perf: touch on com.facebook.react.views.view.g, which took it
2026-12-28 19:21:00.500 rDemodulate[19555:61120] perf: tap to frame 15.1 ms (Favorite stations will be shown here)
2026-12-28 19:21:01.211 rDemodulate[19555:61120] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 74 us avg, 112 us max | so far 78 s drawing, 21 stalls, 8 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:21:02.214 rDemodulate[19555:61120] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 70 us avg, 130 us max | so far 79 s drawing, 21 stalls, 8 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:21:03.216 rDemodulate[19555:61120] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 70 us avg, 127 us max | so far 80 s drawing, 21 stalls, 8 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:21:04.220 rDemodulate[19555:61120] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 77 us avg, 279 us max | so far 81 s drawing, 21 stalls, 8 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:21:05.223 rDemodulate[19555:61120] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 89 us avg, 206 us max | so far 82 s drawing, 21 stalls, 8 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:21:06.224 rDemodulate[19555:61120] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 93 us avg, 358 us max | so far 83 s drawing, 21 stalls, 8 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:21:07.229 rDemodulate[19555:61120] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.0 ms, runtime work 80 us avg, 184 us max | so far 84 s drawing, 21 stalls, 8 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:21:08.232 rDemodulate[19555:61120] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 75 us avg, 287 us max | so far 85 s drawing, 21 stalls, 8 over 50 ms, longest 427.6 ms, work max 55860 us
## app's system log (last lines, full in sim-applog.log)
2026-12-28 19:20:56.568 Df rDemodulate[19555:eec0] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 19:20:56.568 Df rDemodulate[19555:eec0] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 19:20:56.581 Df rDemodulate[19555:eec0] perf: tap to frame 13.0 ms (Favorite stations will be shown here)
2026-12-28 19:20:56.732 Df rDemodulate[19555:eec0] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 75 us avg, 161 us max | so far 74 s drawing, 21 stalls, 8 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:20:57.735 Df rDemodulate[19555:eec0] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 67 us avg, 143 us max | so far 75 s drawing, 21 stalls, 8 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:20:58.736 Df rDemodulate[19555:eec0] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 67 us avg, 144 us max | so far 76 s drawing, 21 stalls, 8 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:20:59.739 Df rDemodulate[19555:eec0] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 78 us avg, 258 us max | so far 77 s drawing, 21 stalls, 8 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:20:59.867 Df rDemodulate[19555:eec0] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 19:20:59.867 Df rDemodulate[19555:eec0] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 19:20:59.867 Df rDemodulate[19555:eec0] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 19:20:59.868 Df rDemodulate[19555:eec0] perf: touch on com.facebook.react.views.view.g, which took it
2026-12-28 19:20:59.949 Df rDemodulate[19555:eec0] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 19:20:59.967 Df rDemodulate[19555:eec0] [com.apple.UIKit:KeyboardFocusAssistant] <compose failure [shared UUID]>
2026-12-28 19:21:00.017 Df rDemodulate[19555:eec0] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 19:21:00.017 Df rDemodulate[19555:eec0] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 19:21:00.017 Df rDemodulate[19555:eec0] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 19:21:00.032 Df rDemodulate[19555:eec0] perf: tap to frame 15.1 ms (Favorite stations will be shown here)
2026-12-28 19:21:00.743 Df rDemodulate[19555:eec0] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 74 us avg, 112 us max | so far 78 s drawing, 21 stalls, 8 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:21:01.746 Df rDemodulate[19555:eec0] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 70 us avg, 130 us max | so far 79 s drawing, 21 stalls, 8 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:21:02.747 Df rDemodulate[19555:eec0] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 70 us avg, 127 us max | so far 80 s drawing, 21 stalls, 8 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:21:03.751 Df rDemodulate[19555:eec0] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 77 us avg, 279 us max | so far 81 s drawing, 21 stalls, 8 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:21:04.753 Df rDemodulate[19555:eec0] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 89 us avg, 206 us max | so far 82 s drawing, 21 stalls, 8 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:21:05.754 Df rDemodulate[19555:eec0] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 93 us avg, 358 us max | so far 83 s drawing, 21 stalls, 8 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:21:06.758 Df rDemodulate[19555:eec0] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.0 ms, runtime work 80 us avg, 184 us max | so far 84 s drawing, 21 stalls, 8 over 50 ms, longest 427.6 ms, work max 55860 us
2026-12-28 19:21:07.761 Df rDemodulate[19555:eec0] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 75 us avg, 287 us max | so far 85 s drawing, 21 stalls, 8 over 50 ms, longest 427.6 ms, work max 55860 us
## where the time went
+0s start
+0s simulator booted by prep.sh
+2s signed
+2s booted, home screen up
+4s installed
+7s launched
+61s watched 45s
+61s input tool ready
+97s steps done
+111s recording turned into GIF and contact sheet
+114s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.4.1
[+6s] simulator F852F897-E237-4900-A00E-504F5C61EED1: booting
[+284s] Pillow ready
[+289s] simulator booted
[+306s] frames.swift compile failed (run.sh uses 'swift' instead)
[+349s] fps.swift compiled
[+349s] all ready
