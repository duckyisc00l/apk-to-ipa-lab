SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.capybarac (CapybaraC)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.capybarac: 10367
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
landscape: 667x375 points on the sideways game (turned to upright points for taps)
landscape: AXe takes 375x667 points here, so taps go turned upright
area app: 667x375 points at 0,0
shot 0-start
after the steps: still running
fps: no motion seen (1229 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
memory over 4 min: 313 MB at the end, peak 459 MB (too short a run to see a trend)
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:55: lx-jni: Java exception seen by native code: java.io.FileNotFoundException: /Users/runner/Library/Developer/CoreSimulator/Devices/223EC9CF-EABB-42DE-BEB3-C4F77EDC478F/data/Containers/Data/Application/E081DDA2-8A58-4639-A189-7C204FDC835C/Documents/droid-data/external/Android/obb/com.Revenko.org.CapybaraAdventure/main.10.com.Revenko.org.CapybaraAdventure.obb: open failed: ENOENT (No such file or dire
sim-console.log:108: lx: dlsym glFramebufferTexture3D: not found
sim-console.log:109: lx: dlsym glGetTexLevelParameterfv: not found
sim-console.log:110: lx: dlsym glGetTexLevelParameteriv: not found
sim-console.log:111: lx: dlsym glTexImage2DMultisample: not found
sim-console.log:112: lx: dlsym glFramebufferTexture: not found
sim-console.log:113: lx: dlsym glProgramUniform1fv: not found   [x4 similar]
sim-console.log:114: lx: dlsym glProgramUniform1iv: not found   [x4 similar]
sim-console.log:121: lx: dlsym glProgramUniformMatrix2fv: not found   [x3 similar]
sim-console.log:124: lx: dlsym glProgramUniformMatrix2x3fv: not found   [x6 similar]
sim-console.log:130: lx: dlsym glProgramUniform1uiv: not found   [x2 similar]
sim-console.log:202: droid-missing: android.net.ConnectivityManager.getBackgroundDataSetting()   [x2 similar]
sim-console.log:210: droid-missing: android.webkit.WebSettings.setLightTouchEnabled()   [x2 similar]
sim-console.log:312: droid-web: webviewbridge.handleInvocation is public void com.unity3d.services.core.webview.bridge.WebViewBridgeInterface.handleInvocation(java.lang.String) throws org.json.JSONException on com.unity3d.services.core.webview.bridge.WebViewBridgeInterface   [x104 similar]
sim-console.log:324: droid-web: evaluate javascript:window.nativebridge.handleCallback([["3","ERROR",["COULDNT_GET_VALUE","caching.pause.value"]],["4","OK",[]],["5","OK",[]],["6","ERROR",["COULDNT_GET_VALUE","user.nonbehavioral.value"]],["7"...   [x2 similar]
sim-console.log:328: droid-web: evaluate javascript:window.nativebridge.handleCallback([["31","ERROR",["COULDNT_GET_VALUE","user.nonBehavioral.value"]]]);   [x10 similar]
sim-console.log:336: droid-web: evaluate javascript:window.nativebridge.handleCallback([["53","ERROR",["COULDNT_GET_VALUE","supersonic_shared_preferen","auid"]]]);   [x6 similar]
sim-console.log:338: W/UnityAds: com.unity3d.services.core.api.Sdk.logWarning() (line:-1) :: {"message":"model: DeviceInfo key: openAdvertisingTrackingId with value: null: null is not in: string,undefined","name":"CheckValueError"}   [x2 similar]
sim-console.log:388: droid-web: evaluate javascript:window.nativebridge.handleCallback([["83","OK",["configuration.store"]],["84","OK",["privacy.spm.value"]],["85","OK",[]],["86","OK",[[]]],["87","ERROR",["COULDNT_GET_VALUE","caching.speeds"...   [x2 similar]
sim-console.log:483: droid-web: evaluate javascript:window.nativebridge.handleCallback([["165","ERROR",["COULDNT_GET_VALUE","com.Revenko.org.CapybaraAdventure_preferences","IABTCF_TCString"]],["166","ERROR",["COULDNT_GET_VALUE","com.Revenko....   [x2 similar]
sim-console.log:492: droid-web: evaluate javascript:window.nativebridge.handleCallback([["168","ERROR",["COULDNT_GET_VALUE","user.hasSentAvailabilityFeatures"]],["169","OK",[[]]],["170","OK",[]],["171","ERROR",["COULDNT_GET_VALUE","user.nonb...   [x2 similar]
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:78: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
... and 22 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 2.7 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first frame 5365 ms after launch, 1269 ms after main()
perf: startup (ms after main): app delegate 148, didFinishLaunching 186, native libraries 238, window 338, droid start 1043, Application made 1044, providers 1044, Application.onCreate 1132, UnityPlayerActivity resumed 1250, UnityPlayerActivity.onCreate 1251, first frame 1269
perf: stall 60 ms = app code (taps, posts) 9 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 44 ms (7 views), other 6 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 413 ms (background, from main())
perf: 11 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 60.0 ms, runtime work 81 us avg, 625 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 60.0 ms, work max 625 us
perf: audio session ready in 383 ms (off the main thread)
perf: warmed fallback fonts in 806 ms (background), each ms: 132 62 53 9 3 12 0 45 8 6 2 3 2 0 3 0 10 0
perf: text input warmed in 54 ms
perf: stall 62 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 62 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 54 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.6 ms, runtime work 91 us avg, 652 us max | so far 2 s drawing, 4 stalls, 2 over 50 ms, longest 60.0 ms, work max 652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 73 us avg, 196 us max | so far 3 s drawing, 4 stalls, 2 over 50 ms, longest 60.0 ms, work max 652 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.9 ms, runtime work 90 us avg, 396 us max | so far 4 s drawing, 4 stalls, 2 over 50 ms, longest 60.0 ms, work max 652 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 35.1 ms, runtime work 66 us avg, 251 us max | so far 5 s drawing, 5 stalls, 2 over 50 ms, longest 60.0 ms, work max 652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 69 us avg, 325 us max | so far 6 s drawing, 5 stalls, 2 over 50 ms, longest 60.0 ms, work max 652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 71 us avg, 265 us max | so far 7 s drawing, 5 stalls, 2 over 50 ms, longest 60.0 ms, work max 652 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.1 ms, runtime work 61 us avg, 300 us max | so far 8 s drawing, 6 stalls, 2 over 50 ms, longest 60.0 ms, work max 652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 64 us avg, 150 us max | so far 9 s drawing, 6 stalls, 2 over 50 ms, longest 60.0 ms, work max 652 us
perf: startup at 15 s (ms after main): app delegate 148, didFinishLaunching 186, native libraries 238, window 338, droid start 1043, Application made 1044, providers 1044, Application.onCreate 1132, UnityPlayerActivity resumed 1250, UnityPlayerActivity.onCreate 1251, text input warmed 5405
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 70 us avg, 433 us max | so far 10 s drawing, 6 stalls, 2 over 50 ms, longest 60.0 ms, work max 652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.4 ms, runtime work 64 us avg, 169 us max | so far 11 s drawing, 6 stalls, 2 over 50 ms, longest 60.0 ms, work max 652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 71 us avg, 248 us max | so far 12 s drawing, 6 stalls, 2 over 50 ms, longest 60.0 ms, work max 652 us
perf: stall 571 ms = app code (taps, posts) 509 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 62 ms
perf: 42 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 571.6 ms, runtime work 71 us avg, 171 us max | so far 13 s drawing, 8 stalls, 3 over 50 ms, longest 571.6 ms, work max 652 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.0 ms, runtime work 62 us avg, 147 us max | so far 14 s drawing, 9 stalls, 3 over 50 ms, longest 571.6 ms, work max 652 us
perf: stall 78 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 78 ms
perf: 56 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 78.4 ms, runtime work 84 us avg, 510 us max | so far 15 s drawing, 10 stalls, 4 over 50 ms, longest 571.6 ms, work max 652 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.4 ms, runtime work 60 us avg, 134 us max | so far 16 s drawing, 11 stalls, 4 over 50 ms, longest 571.6 ms, work max 652 us
perf: 55 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 30.1 ms, runtime work 84 us avg, 411 us max | so far 17 s drawing, 14 stalls, 4 over 50 ms, longest 571.6 ms, work max 652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.2 ms, runtime work 63 us avg, 284 us max | so far 18 s drawing, 14 stalls, 4 over 50 ms, longest 571.6 ms, work max 652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.4 ms, runtime work 68 us avg, 321 us max | so far 19 s drawing, 14 stalls, 4 over 50 ms, longest 571.6 ms, work max 652 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 25.6 ms, runtime work 65 us avg, 224 us max | so far 20 s drawing, 15 stalls, 4 over 50 ms, longest 571.6 ms, work max 652 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.9 ms, runtime work 64 us avg, 148 us max | so far 21 s drawing, 16 stalls, 4 over 50 ms, longest 571.6 ms, work max 652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.2 ms, runtime work 68 us avg, 187 us max | so far 22 s drawing, 16 stalls, 4 over 50 ms, longest 571.6 ms, work max 652 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.4 ms, runtime work 64 us avg, 144 us max | so far 23 s drawing, 17 stalls, 4 over 50 ms, longest 571.6 ms, work max 652 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.4 ms, runtime work 75 us avg, 437 us max | so far 24 s drawing, 18 stalls, 4 over 50 ms, longest 571.6 ms, work max 652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.8 ms, runtime work 54 us avg, 90 us max | so far 25 s drawing, 18 stalls, 4 over 50 ms, longest 571.6 ms, work max 652 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.5 ms, runtime work 67 us avg, 190 us max | so far 26 s drawing, 19 stalls, 4 over 50 ms, longest 571.6 ms, work max 652 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 38.0 ms, runtime work 68 us avg, 203 us max | so far 27 s drawing, 21 stalls, 4 over 50 ms, longest 571.6 ms, work max 652 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 17.5 ms, runtime work 92 us avg, 928 us max | so far 28 s drawing, 23 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 26.9 ms, runtime work 69 us avg, 336 us max | so far 29 s drawing, 24 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.6 ms, runtime work 67 us avg, 152 us max | so far 30 s drawing, 25 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 24.6 ms, runtime work 68 us avg, 189 us max | so far 31 s drawing, 26 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.1 ms, runtime work 61 us avg, 140 us max | so far 32 s drawing, 26 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.5 ms, runtime work 61 us avg, 155 us max | so far 33 s drawing, 27 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.3 ms, runtime work 56 us avg, 116 us max | so far 34 s drawing, 28 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.7 ms, runtime work 79 us avg, 357 us max | so far 35 s drawing, 29 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.0 ms, runtime work 57 us avg, 147 us max | so far 36 s drawing, 29 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 59 frames, main thread stalls 5 over 16.7 ms, 0 over 50 ms, longest 24.4 ms, runtime work 78 us avg, 877 us max | so far 37 s drawing, 34 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 23.5 ms, runtime work 58 us avg, 345 us max | so far 38 s drawing, 36 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.3 ms, runtime work 60 us avg, 126 us max | so far 39 s drawing, 37 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 37.4 ms, runtime work 57 us avg, 444 us max | so far 40 s drawing, 39 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.5 ms, runtime work 59 us avg, 133 us max | so far 41 s drawing, 40 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 21.6 ms, runtime work 72 us avg, 380 us max | so far 42 s drawing, 42 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 58 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 18.3 ms, runtime work 64 us avg, 434 us max | so far 43 s drawing, 45 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.3 ms, runtime work 61 us avg, 252 us max | so far 44 s drawing, 45 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.4 ms, runtime work 45 us avg, 119 us max | so far 45 s drawing, 46 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 17.9 ms, runtime work 55 us avg, 175 us max | so far 46 s drawing, 48 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 58 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 33.6 ms, runtime work 64 us avg, 600 us max | so far 47 s drawing, 51 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.1 ms, runtime work 60 us avg, 356 us max | so far 48 s drawing, 52 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 59 frames, main thread stalls 5 over 16.7 ms, 0 over 50 ms, longest 18.9 ms, runtime work 74 us avg, 334 us max | so far 49 s drawing, 57 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.5 ms, runtime work 51 us avg, 231 us max | so far 50 s drawing, 57 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.4 ms, runtime work 46 us avg, 145 us max | so far 51 s drawing, 58 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.1 ms, runtime work 52 us avg, 141 us max | so far 52 s drawing, 59 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.7 ms, runtime work 70 us avg, 567 us max | so far 53 s drawing, 59 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 59 frames, main thread stalls 6 over 16.7 ms, 0 over 50 ms, longest 21.9 ms, runtime work 57 us avg, 159 us max | so far 54 s drawing, 65 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.5 ms, runtime work 62 us avg, 206 us max | so far 55 s drawing, 66 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 59 frames, main thread stalls 7 over 16.7 ms, 0 over 50 ms, longest 20.1 ms, runtime work 73 us avg, 606 us max | so far 56 s drawing, 73 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 60 frames, main thread stalls 7 over 16.7 ms, 0 over 50 ms, longest 26.2 ms, runtime work 61 us avg, 184 us max | so far 57 s drawing, 80 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 59 frames, main thread stalls 5 over 16.7 ms, 0 over 50 ms, longest 21.4 ms, runtime work 60 us avg, 236 us max | so far 58 s drawing, 85 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 60 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 20.2 ms, runtime work 52 us avg, 215 us max | so far 59 s drawing, 87 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 59 frames, main thread stalls 6 over 16.7 ms, 0 over 50 ms, longest 23.5 ms, runtime work 53 us avg, 144 us max | so far 60 s drawing, 93 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 59 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 17.6 ms, runtime work 59 us avg, 306 us max | so far 61 s drawing, 96 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 60 frames, main thread stalls 6 over 16.7 ms, 0 over 50 ms, longest 21.8 ms, runtime work 46 us avg, 121 us max | so far 62 s drawing, 102 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 59 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 20.5 ms, runtime work 49 us avg, 126 us max | so far 63 s drawing, 106 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 61 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 23.5 ms, runtime work 54 us avg, 157 us max | so far 64 s drawing, 109 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 60 frames, main thread stalls 16 over 16.7 ms, 0 over 50 ms, longest 33.2 ms, runtime work 71 us avg, 213 us max | so far 65 s drawing, 125 stalls, 4 over 50 ms, longest 571.6 ms, work max 928 us
perf: 59 frames, main thread stalls 8 over 16.7 ms, 0 over 50 ms, longest 27.0 ms, runtime work 112 us avg, 1618 us max | so far 66 s drawing, 133 stalls, 4 over 50 ms, longest 571.6 ms, work max 1618 us
## last lines of the app's output
2026-12-30 14:15:55.974 CapybaraC[10367:33478] perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 51 ms
2026-12-30 14:15:56.529 CapybaraC[10367:33478] perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
2026-12-30 14:15:56.916 CapybaraC[10367:33478] perf: 63 frames, main thread stalls 28 over 16.7 ms, 2 over 50 ms, longest 51.5 ms, runtime work 62 us avg, 125 us max | so far 222 s drawing, 3918 stalls, 52 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:15:57.929 CapybaraC[10367:33478] perf: 65 frames, main thread stalls 30 over 16.7 ms, 0 over 50 ms, longest 42.0 ms, runtime work 52 us avg, 167 us max | so far 223 s drawing, 3948 stalls, 52 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:15:57.937 CapybaraC[10367:33805] droid-threads: 25 {FMODAudioDevice=1, FinalizerDaemon=1, FinalizerWatchdogDaemon=1, ReferenceQueueDaemon=1, Thread-#=8, UnityChoreographer=1, UnityMain=1, droid-perf-watchdog=1, lab-threads=1, main=1, pool-#-thread-#=8}
I/lx: EGL: 199 frames in 5.0 s (39.4 fps) through Metal, longest gap 290 ms
2026-12-30 14:15:58.942 CapybaraC[10367:33478] perf: 64 frames, main thread stalls 27 over 16.7 ms, 0 over 50 ms, longest 36.5 ms, runtime work 47 us avg, 146 us max | so far 224 s drawing, 3975 stalls, 52 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:15:59.944 CapybaraC[10367:33478] perf: 64 frames, main thread stalls 30 over 16.7 ms, 0 over 50 ms, longest 47.2 ms, runtime work 53 us avg, 127 us max | so far 225 s drawing, 4005 stalls, 52 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:00.357 CapybaraC[10367:33478] perf: stall 61 ms = app code (taps, posts) 1 ms (inflating 0 ms, 0 layouts), frame pass 1 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 58 ms
2026-12-30 14:16:00.410 CapybaraC[10367:33478] perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
2026-12-30 14:16:01.038 CapybaraC[10367:33478] perf: stall 244 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 244 ms
2026-12-30 14:16:01.038 CapybaraC[10367:33478] perf: 55 frames, main thread stalls 27 over 16.7 ms, 3 over 50 ms, longest 244.3 ms, runtime work 73 us avg, 937 us max | so far 226 s drawing, 4032 stalls, 55 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:02.049 CapybaraC[10367:33478] perf: 64 frames, main thread stalls 23 over 16.7 ms, 0 over 50 ms, longest 29.9 ms, runtime work 46 us avg, 128 us max | so far 227 s drawing, 4055 stalls, 55 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:03.052 CapybaraC[10367:33478] perf: 64 frames, main thread stalls 27 over 16.7 ms, 0 over 50 ms, longest 29.8 ms, runtime work 41 us avg, 108 us max | so far 228 s drawing, 4082 stalls, 55 over 50 ms, longest 571.6 ms, work max 1618 us
I/lx: EGL: 220 frames in 5.0 s (43.9 fps) through Metal, longest gap 256 ms
2026-12-30 14:16:04.080 CapybaraC[10367:33478] perf: 66 frames, main thread stalls 32 over 16.7 ms, 0 over 50 ms, longest 40.8 ms, runtime work 51 us avg, 140 us max | so far 229 s drawing, 4114 stalls, 55 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:04.339 CapybaraC[10367:33478] perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 54 ms
2026-12-30 14:16:05.098 CapybaraC[10367:33478] perf: 65 frames, main thread stalls 29 over 16.7 ms, 1 over 50 ms, longest 55.1 ms, runtime work 81 us avg, 1411 us max | so far 230 s drawing, 4143 stalls, 56 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:05.918 CapybaraC[10367:33478] perf: stall 359 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 359 ms
2026-12-30 14:16:05.969 CapybaraC[10367:33478] perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 51 ms
2026-12-30 14:16:06.025 CapybaraC[10367:33478] perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 54 ms
2026-12-30 14:16:06.134 CapybaraC[10367:33478] perf: 44 frames, main thread stalls 21 over 16.7 ms, 3 over 50 ms, longest 359.6 ms, runtime work 64 us avg, 115 us max | so far 231 s drawing, 4164 stalls, 59 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:07.157 CapybaraC[10367:33478] perf: 66 frames, main thread stalls 32 over 16.7 ms, 0 over 50 ms, longest 49.4 ms, runtime work 66 us avg, 722 us max | so far 232 s drawing, 4196 stalls, 59 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:08.159 CapybaraC[10367:33478] perf: 64 frames, main thread stalls 36 over 16.7 ms, 0 over 50 ms, longest 45.6 ms, runtime work 51 us avg, 127 us max | so far 233 s drawing, 4232 stalls, 59 over 50 ms, longest 571.6 ms, work max 1618 us
I/lx: EGL: 206 frames in 5.0 s (40.9 fps) through Metal, longest gap 348 ms
2026-12-30 14:16:09.163 CapybaraC[10367:33478] perf: 63 frames, main thread stalls 32 over 16.7 ms, 0 over 50 ms, longest 47.9 ms, runtime work 49 us avg, 145 us max | so far 234 s drawing, 4264 stalls, 59 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:10.178 CapybaraC[10367:33478] perf: 65 frames, main thread stalls 29 over 16.7 ms, 0 over 50 ms, longest 47.2 ms, runtime work 47 us avg, 137 us max | so far 235 s drawing, 4293 stalls, 59 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:10.418 CapybaraC[10367:33478] perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
2026-12-30 14:16:11.183 CapybaraC[10367:33478] perf: 63 frames, main thread stalls 30 over 16.7 ms, 1 over 50 ms, longest 53.1 ms, runtime work 56 us avg, 112 us max | so far 236 s drawing, 4323 stalls, 60 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:12.183 CapybaraC[10367:33478] perf: 64 frames, main thread stalls 30 over 16.7 ms, 1 over 50 ms, longest 60.9 ms, runtime work 73 us avg, 307 us max | so far 237 s drawing, 4353 stalls, 61 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:13.219 CapybaraC[10367:33478] perf: 60 frames, main thread stalls 29 over 16.7 ms, 3 over 50 ms, longest 139.8 ms, runtime work 56 us avg, 179 us max | so far 238 s drawing, 4382 stalls, 64 over 50 ms, longest 571.6 ms, work max 1618 us
I/lx: EGL: 227 frames in 5.0 s (45.4 fps) through Metal, longest gap 130 ms
2026-12-30 14:16:14.223 CapybaraC[10367:33478] perf: 64 frames, main thread stalls 31 over 16.7 ms, 0 over 50 ms, longest 44.3 ms, runtime work 46 us avg, 103 us max | so far 239 s drawing, 4413 stalls, 64 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:15.233 CapybaraC[10367:33478] perf: 65 frames, main thread stalls 33 over 16.7 ms, 0 over 50 ms, longest 28.6 ms, runtime work 47 us avg, 154 us max | so far 240 s drawing, 4446 stalls, 64 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:16.245 CapybaraC[10367:33478] perf: 54 frames, main thread stalls 25 over 16.7 ms, 1 over 50 ms, longest 192.4 ms, runtime work 47 us avg, 129 us max | so far 241 s drawing, 4471 stalls, 65 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:17.259 CapybaraC[10367:33478] perf: 65 frames, main thread stalls 34 over 16.7 ms, 0 over 50 ms, longest 26.2 ms, runtime work 44 us avg, 162 us max | so far 242 s drawing, 4505 stalls, 65 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:18.268 CapybaraC[10367:33478] perf: 65 frames, main thread stalls 29 over 16.7 ms, 0 over 50 ms, longest 36.2 ms, runtime work 45 us avg, 132 us max | so far 243 s drawing, 4534 stalls, 65 over 50 ms, longest 571.6 ms, work max 1618 us
I/lx: EGL: 212 frames in 5.0 s (42.4 fps) through Metal, longest gap 181 ms
2026-12-30 14:16:19.274 CapybaraC[10367:33478] perf: 64 frames, main thread stalls 31 over 16.7 ms, 0 over 50 ms, longest 41.2 ms, runtime work 45 us avg, 119 us max | so far 244 s drawing, 4565 stalls, 65 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:20.279 CapybaraC[10367:33478] perf: 64 frames, main thread stalls 28 over 16.7 ms, 0 over 50 ms, longest 43.4 ms, runtime work 46 us avg, 101 us max | so far 245 s drawing, 4593 stalls, 65 over 50 ms, longest 571.6 ms, work max 1618 us
## app's system log (last lines, full in sim-applog.log)
2026-12-30 14:16:01.033 Df CapybaraC[10367:82c6] perf: 55 frames, main thread stalls 27 over 16.7 ms, 3 over 50 ms, longest 244.3 ms, runtime work 73 us avg, 937 us max | so far 226 s drawing, 4032 stalls, 55 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:02.044 Df CapybaraC[10367:82c6] perf: 64 frames, main thread stalls 23 over 16.7 ms, 0 over 50 ms, longest 29.9 ms, runtime work 46 us avg, 128 us max | so far 227 s drawing, 4055 stalls, 55 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:03.047 Df CapybaraC[10367:82c6] perf: 64 frames, main thread stalls 27 over 16.7 ms, 0 over 50 ms, longest 29.8 ms, runtime work 41 us avg, 108 us max | so far 228 s drawing, 4082 stalls, 55 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:04.075 Df CapybaraC[10367:82c6] perf: 66 frames, main thread stalls 32 over 16.7 ms, 0 over 50 ms, longest 40.8 ms, runtime work 51 us avg, 140 us max | so far 229 s drawing, 4114 stalls, 55 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:04.334 Df CapybaraC[10367:82c6] perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 54 ms
2026-12-30 14:16:05.093 Df CapybaraC[10367:82c6] perf: 65 frames, main thread stalls 29 over 16.7 ms, 1 over 50 ms, longest 55.1 ms, runtime work 81 us avg, 1411 us max | so far 230 s drawing, 4143 stalls, 56 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:05.913 Df CapybaraC[10367:82c6] perf: stall 359 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 359 ms
2026-12-30 14:16:05.964 Df CapybaraC[10367:82c6] perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 51 ms
2026-12-30 14:16:06.020 Df CapybaraC[10367:82c6] perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 54 ms
2026-12-30 14:16:06.129 Df CapybaraC[10367:82c6] perf: 44 frames, main thread stalls 21 over 16.7 ms, 3 over 50 ms, longest 359.6 ms, runtime work 64 us avg, 115 us max | so far 231 s drawing, 4164 stalls, 59 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:07.152 Df CapybaraC[10367:82c6] perf: 66 frames, main thread stalls 32 over 16.7 ms, 0 over 50 ms, longest 49.4 ms, runtime work 66 us avg, 722 us max | so far 232 s drawing, 4196 stalls, 59 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:08.154 Df CapybaraC[10367:82c6] perf: 64 frames, main thread stalls 36 over 16.7 ms, 0 over 50 ms, longest 45.6 ms, runtime work 51 us avg, 127 us max | so far 233 s drawing, 4232 stalls, 59 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:09.158 Df CapybaraC[10367:82c6] perf: 63 frames, main thread stalls 32 over 16.7 ms, 0 over 50 ms, longest 47.9 ms, runtime work 49 us avg, 145 us max | so far 234 s drawing, 4264 stalls, 59 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:10.173 Df CapybaraC[10367:82c6] perf: 65 frames, main thread stalls 29 over 16.7 ms, 0 over 50 ms, longest 47.2 ms, runtime work 47 us avg, 137 us max | so far 235 s drawing, 4293 stalls, 59 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:10.413 Df CapybaraC[10367:82c6] perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
2026-12-30 14:16:11.178 Df CapybaraC[10367:82c6] perf: 63 frames, main thread stalls 30 over 16.7 ms, 1 over 50 ms, longest 53.1 ms, runtime work 56 us avg, 112 us max | so far 236 s drawing, 4323 stalls, 60 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:12.178 Df CapybaraC[10367:82c6] perf: 64 frames, main thread stalls 30 over 16.7 ms, 1 over 50 ms, longest 60.9 ms, runtime work 73 us avg, 307 us max | so far 237 s drawing, 4353 stalls, 61 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:13.214 Df CapybaraC[10367:82c6] perf: 60 frames, main thread stalls 29 over 16.7 ms, 3 over 50 ms, longest 139.8 ms, runtime work 56 us avg, 179 us max | so far 238 s drawing, 4382 stalls, 64 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:14.218 Df CapybaraC[10367:82c6] perf: 64 frames, main thread stalls 31 over 16.7 ms, 0 over 50 ms, longest 44.3 ms, runtime work 46 us avg, 103 us max | so far 239 s drawing, 4413 stalls, 64 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:15.228 Df CapybaraC[10367:82c6] perf: 65 frames, main thread stalls 33 over 16.7 ms, 0 over 50 ms, longest 28.6 ms, runtime work 47 us avg, 154 us max | so far 240 s drawing, 4446 stalls, 64 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:16.240 Df CapybaraC[10367:82c6] perf: 54 frames, main thread stalls 25 over 16.7 ms, 1 over 50 ms, longest 192.4 ms, runtime work 47 us avg, 129 us max | so far 241 s drawing, 4471 stalls, 65 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:17.254 Df CapybaraC[10367:82c6] perf: 65 frames, main thread stalls 34 over 16.7 ms, 0 over 50 ms, longest 26.2 ms, runtime work 44 us avg, 162 us max | so far 242 s drawing, 4505 stalls, 65 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:18.263 Df CapybaraC[10367:82c6] perf: 65 frames, main thread stalls 29 over 16.7 ms, 0 over 50 ms, longest 36.2 ms, runtime work 45 us avg, 132 us max | so far 243 s drawing, 4534 stalls, 65 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:19.269 Df CapybaraC[10367:82c6] perf: 64 frames, main thread stalls 31 over 16.7 ms, 0 over 50 ms, longest 41.2 ms, runtime work 45 us avg, 119 us max | so far 244 s drawing, 4565 stalls, 65 over 50 ms, longest 571.6 ms, work max 1618 us
2026-12-30 14:16:20.274 Df CapybaraC[10367:82c6] perf: 64 frames, main thread stalls 28 over 16.7 ms, 0 over 50 ms, longest 43.4 ms, runtime work 46 us avg, 101 us max | so far 245 s drawing, 4593 stalls, 65 over 50 ms, longest 571.6 ms, work max 1618 us
## where the time went
+0s start
+331s simulator booted by prep.sh
+341s signed
+345s booted, home screen up
+365s installed
+371s launched
+438s watched 45s
+439s input tool ready
+620s steps done
+664s recording turned into GIF and contact sheet
+715s logs read, done
### prep.sh (background, from job start)
[+5s] AXe ready: v2.4.1
[+11s] Pillow ready
[+24s] frames.swift compiled
[+28s] fps.swift compiled
[+55s] simulator 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F: booting
[+349s] simulator booted
[+349s] all ready
