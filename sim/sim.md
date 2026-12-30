SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.capybarab (CapybaraB)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.capybarab: 6860
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 667x375 points (steps may give X and Y in points or as 50%)
landscape: the screen was measured sideways already (667x375 points), taps go as they are
area app: 667x375 points at 0,0
shot 0-start
after the steps: still running
fps: no motion seen (1228 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
memory over 5 min: 278 MB at the end, peak 442 MB (too short a run to see a trend)
## first distinct errors (app output, then system log)
sim-console.log:3: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:4: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:55: lx-jni: Java exception seen by native code: java.io.FileNotFoundException: /Users/runner/Library/Developer/CoreSimulator/Devices/223EC9CF-EABB-42DE-BEB3-C4F77EDC478F/data/Containers/Data/Application/00210894-2C68-4C18-A43E-0E9251F5C28B/Documents/droid-data/external/Android/obb/com.Revenko.org.CapybaraAdventure/main.10.com.Revenko.org.CapybaraAdventure.obb: open failed: ENOENT (No such file or dire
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
sim-console.log:220: droid-web: webviewbridge.handleInvocation is public void com.unity3d.services.core.webview.bridge.WebViewBridgeInterface.handleInvocation(java.lang.String) throws org.json.JSONException on com.unity3d.services.core.webview.bridge.WebViewBridgeInterface   [x104 similar]
sim-console.log:221: droid-web: Unity class table [com.unity3d.services.core.api.Request, com.unity3d.services.core.api.Broadcast, com.unity3d.services.banners.api.Banner, com.unity3d.services.core.api.Storage, com.unity3d.services.core.api.ClassDetection, com.unity3d.services.store.core.api.Store, com.unity3d.services.ads.api.WebPlayer, com.unity3d.services.core.api.Resolve, com.unity3d.services.core.api.Connectivity   [x52 similar]
sim-console.log:238: droid-web: evaluate javascript:window.nativebridge.handleCallback([["3","ERROR",["COULDNT_GET_VALUE","caching.pause.value"]],["4","OK",[]],["5","OK",[]],["6","ERROR",["COULDNT_GET_VALUE","user.nonbehavioral.value"]],["7"...   [x2 similar]
sim-console.log:244: droid-web: evaluate javascript:window.nativebridge.handleCallback([["31","ERROR",["COULDNT_GET_VALUE","user.nonBehavioral.value"]]]);   [x10 similar]
sim-console.log:256: droid-web: evaluate javascript:window.nativebridge.handleCallback([["53","ERROR",["COULDNT_GET_VALUE","supersonic_shared_preferen","auid"]]]);   [x6 similar]
sim-console.log:260: W/UnityAds: com.unity3d.services.core.api.Sdk.logWarning() (line:-1) :: {"message":"model: DeviceInfo key: openAdvertisingTrackingId with value: null: null is not in: string,undefined","name":"CheckValueError"}   [x2 similar]
sim-console.log:332: droid-web: evaluate javascript:window.nativebridge.handleCallback([["83","OK",["configuration.store"]],["84","OK",["privacy.spm.value"]],["85","OK",[]],["86","OK",[[]]],["87","ERROR",["COULDNT_GET_VALUE","caching.speeds"...   [x2 similar]
sim-console.log:659: droid-web: evaluate javascript:window.nativebridge.handleCallback([["165","ERROR",["COULDNT_GET_VALUE","com.Revenko.org.CapybaraAdventure_preferences","IABTCF_TCString"]],["166","ERROR",["COULDNT_GET_VALUE","com.Revenko....   [x2 similar]
sim-console.log:672: droid-web: evaluate javascript:window.nativebridge.handleCallback([["168","ERROR",["COULDNT_GET_VALUE","user.hasSentAvailabilityFeatures"]],["169","OK",[[]]],["170","OK",[]],["171","ERROR",["COULDNT_GET_VALUE","user.nonb...   [x2 similar]
sim-applog.log:14: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
... and 23 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 3 s, process start to main() 2.0 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first frame 5221 ms after launch, 666 ms after main()
perf: startup (ms after main): app delegate 134, didFinishLaunching 182, native libraries 229, window 333, droid start 407, Application made 407, providers 407, Application.onCreate 490, UnityPlayerActivity resumed 640, UnityPlayerActivity.onCreate 640, first frame 666
perf: stall 85 ms = app code (taps, posts) 12 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 61 ms (7 views), other 11 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 123 ms (background, from main())
perf: 11 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 85.7 ms, runtime work 133 us avg, 1159 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 85.7 ms, work max 1159 us
perf: audio session ready in 306 ms (off the main thread)
perf: warmed fallback fonts in 714 ms (background), each ms: 121 80 10 7 3 14 0 27 7 6 0 3 2 0 0 39 2 0
perf: text input warmed in 54 ms
perf: stall 61 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 61 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 44 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 72 us avg, 560 us max | so far 2 s drawing, 2 stalls, 2 over 50 ms, longest 85.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 58 us avg, 189 us max | so far 3 s drawing, 2 stalls, 2 over 50 ms, longest 85.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 76 us avg, 470 us max | so far 4 s drawing, 2 stalls, 2 over 50 ms, longest 85.7 ms, work max 1159 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.7 ms, runtime work 53 us avg, 133 us max | so far 5 s drawing, 2 stalls, 2 over 50 ms, longest 85.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 55 us avg, 210 us max | so far 6 s drawing, 2 stalls, 2 over 50 ms, longest 85.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 55 us avg, 248 us max | so far 7 s drawing, 2 stalls, 2 over 50 ms, longest 85.7 ms, work max 1159 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 50 us avg, 139 us max | so far 8 s drawing, 2 stalls, 2 over 50 ms, longest 85.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 56 us avg, 119 us max | so far 9 s drawing, 2 stalls, 2 over 50 ms, longest 85.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 55 us avg, 254 us max | so far 10 s drawing, 2 stalls, 2 over 50 ms, longest 85.7 ms, work max 1159 us
perf: startup at 15 s (ms after main): app delegate 134, didFinishLaunching 182, native libraries 229, window 333, droid start 407, Application made 407, providers 407, Application.onCreate 490, UnityPlayerActivity resumed 640, UnityPlayerActivity.onCreate 640, text input warmed 5406
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.5 ms, runtime work 71 us avg, 325 us max | so far 11 s drawing, 2 stalls, 2 over 50 ms, longest 85.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 52 us avg, 222 us max | so far 12 s drawing, 2 stalls, 2 over 50 ms, longest 85.7 ms, work max 1159 us
perf: stall 416 ms = app code (taps, posts) 390 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 26 ms
perf: 35 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 416.7 ms, runtime work 46 us avg, 147 us max | so far 13 s drawing, 3 stalls, 3 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.3 ms, runtime work 64 us avg, 504 us max | so far 14 s drawing, 3 stalls, 3 over 50 ms, longest 416.7 ms, work max 1159 us
perf: stall 54 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 54 ms
perf: 57 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 54.9 ms, runtime work 62 us avg, 163 us max | so far 15 s drawing, 4 stalls, 4 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.1 ms, runtime work 55 us avg, 154 us max | so far 16 s drawing, 4 stalls, 4 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.8 ms, runtime work 50 us avg, 115 us max | so far 17 s drawing, 4 stalls, 4 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.5 ms, runtime work 61 us avg, 442 us max | so far 18 s drawing, 5 stalls, 4 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.1 ms, runtime work 55 us avg, 318 us max | so far 19 s drawing, 5 stalls, 4 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 45 us avg, 166 us max | so far 20 s drawing, 5 stalls, 4 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.3 ms, runtime work 56 us avg, 122 us max | so far 21 s drawing, 5 stalls, 4 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.0 ms, runtime work 57 us avg, 215 us max | so far 22 s drawing, 6 stalls, 4 over 50 ms, longest 416.7 ms, work max 1159 us
perf: stall 171 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 171 ms
perf: 50 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 171.2 ms, runtime work 53 us avg, 157 us max | so far 23 s drawing, 7 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.8 ms, runtime work 62 us avg, 299 us max | so far 24 s drawing, 7 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.9 ms, runtime work 52 us avg, 154 us max | so far 25 s drawing, 7 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.6 ms, runtime work 41 us avg, 102 us max | so far 26 s drawing, 7 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 41 us avg, 83 us max | so far 27 s drawing, 7 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.9 ms, runtime work 63 us avg, 790 us max | so far 28 s drawing, 7 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.3 ms, runtime work 56 us avg, 208 us max | so far 29 s drawing, 7 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.6 ms, runtime work 54 us avg, 135 us max | so far 30 s drawing, 7 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.7 ms, runtime work 55 us avg, 159 us max | so far 31 s drawing, 7 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 21.4 ms, runtime work 73 us avg, 338 us max | so far 32 s drawing, 9 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.9 ms, runtime work 47 us avg, 188 us max | so far 33 s drawing, 9 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.2 ms, runtime work 49 us avg, 137 us max | so far 34 s drawing, 10 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.2 ms, runtime work 47 us avg, 192 us max | so far 35 s drawing, 11 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.5 ms, runtime work 41 us avg, 118 us max | so far 36 s drawing, 11 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.0 ms, runtime work 44 us avg, 164 us max | so far 37 s drawing, 11 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.5 ms, runtime work 48 us avg, 134 us max | so far 38 s drawing, 11 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.7 ms, runtime work 48 us avg, 124 us max | so far 39 s drawing, 12 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.8 ms, runtime work 47 us avg, 138 us max | so far 40 s drawing, 13 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 60 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.6 ms, runtime work 40 us avg, 102 us max | so far 41 s drawing, 14 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 25.0 ms, runtime work 48 us avg, 130 us max | so far 42 s drawing, 16 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.3 ms, runtime work 44 us avg, 158 us max | so far 43 s drawing, 16 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.3 ms, runtime work 36 us avg, 111 us max | so far 44 s drawing, 16 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.5 ms, runtime work 35 us avg, 148 us max | so far 45 s drawing, 16 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.7 ms, runtime work 38 us avg, 96 us max | so far 46 s drawing, 16 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 17.5 ms, runtime work 49 us avg, 182 us max | so far 47 s drawing, 18 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.6 ms, runtime work 43 us avg, 95 us max | so far 48 s drawing, 18 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.5 ms, runtime work 52 us avg, 221 us max | so far 49 s drawing, 18 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 21.4 ms, runtime work 45 us avg, 247 us max | so far 50 s drawing, 19 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 23.0 ms, runtime work 51 us avg, 131 us max | so far 51 s drawing, 22 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.1 ms, runtime work 38 us avg, 122 us max | so far 52 s drawing, 23 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 60 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 20.5 ms, runtime work 46 us avg, 117 us max | so far 53 s drawing, 25 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.4 ms, runtime work 51 us avg, 288 us max | so far 54 s drawing, 25 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.4 ms, runtime work 41 us avg, 109 us max | so far 55 s drawing, 25 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.5 ms, runtime work 43 us avg, 170 us max | so far 56 s drawing, 25 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.6 ms, runtime work 41 us avg, 97 us max | so far 57 s drawing, 26 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 23.1 ms, runtime work 49 us avg, 131 us max | so far 58 s drawing, 27 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 25.3 ms, runtime work 47 us avg, 122 us max | so far 59 s drawing, 29 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 22.5 ms, runtime work 48 us avg, 224 us max | so far 60 s drawing, 31 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 60 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 28.7 ms, runtime work 47 us avg, 187 us max | so far 61 s drawing, 34 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.6 ms, runtime work 36 us avg, 93 us max | so far 62 s drawing, 35 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 60 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 22.7 ms, runtime work 45 us avg, 161 us max | so far 63 s drawing, 37 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 60 frames, main thread stalls 5 over 16.7 ms, 0 over 50 ms, longest 20.0 ms, runtime work 54 us avg, 156 us max | so far 64 s drawing, 42 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
perf: 59 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 19.1 ms, runtime work 45 us avg, 168 us max | so far 65 s drawing, 45 stalls, 5 over 50 ms, longest 416.7 ms, work max 1159 us
## last lines of the app's output
2026-12-30 13:41:14.915 CapybaraB[6860:25659] perf: 64 frames, main thread stalls 31 over 16.7 ms, 0 over 50 ms, longest 45.7 ms, runtime work 44 us avg, 170 us max | so far 312 s drawing, 5444 stalls, 84 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:15.780 CapybaraB[6860:25755] droid-threads: 23 {FMODAudioDevice=1, FinalizerDaemon=1, FinalizerWatchdogDaemon=1, ReferenceQueueDaemon=1, Thread-#=6, UnityChoreographer=1, UnityMain=1, droid-perf-watchdog=1, lab-threads=1, main=1, pool-#-thread-#=8}
2026-12-30 13:41:15.938 CapybaraB[6860:25659] perf: 66 frames, main thread stalls 30 over 16.7 ms, 0 over 50 ms, longest 48.8 ms, runtime work 44 us avg, 114 us max | so far 313 s drawing, 5474 stalls, 84 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:16.957 CapybaraB[6860:25659] perf: 65 frames, main thread stalls 25 over 16.7 ms, 2 over 50 ms, longest 57.0 ms, runtime work 52 us avg, 189 us max | so far 314 s drawing, 5499 stalls, 86 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:18.006 CapybaraB[6860:25659] perf: 67 frames, main thread stalls 27 over 16.7 ms, 4 over 50 ms, longest 59.0 ms, runtime work 55 us avg, 195 us max | so far 315 s drawing, 5526 stalls, 90 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:19.021 CapybaraB[6860:25659] perf: 65 frames, main thread stalls 23 over 16.7 ms, 3 over 50 ms, longest 57.7 ms, runtime work 55 us avg, 185 us max | so far 316 s drawing, 5549 stalls, 93 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:20.046 CapybaraB[6860:25659] perf: 65 frames, main thread stalls 27 over 16.7 ms, 3 over 50 ms, longest 64.8 ms, runtime work 49 us avg, 196 us max | so far 317 s drawing, 5576 stalls, 96 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:21.065 CapybaraB[6860:25659] perf: 64 frames, main thread stalls 23 over 16.7 ms, 7 over 50 ms, longest 74.5 ms, runtime work 47 us avg, 115 us max | so far 318 s drawing, 5599 stalls, 103 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:22.081 CapybaraB[6860:25659] perf: 65 frames, main thread stalls 22 over 16.7 ms, 7 over 50 ms, longest 67.0 ms, runtime work 53 us avg, 107 us max | so far 319 s drawing, 5621 stalls, 110 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:23.099 CapybaraB[6860:25659] perf: 64 frames, main thread stalls 26 over 16.7 ms, 3 over 50 ms, longest 62.6 ms, runtime work 44 us avg, 130 us max | so far 320 s drawing, 5647 stalls, 113 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:24.112 CapybaraB[6860:25659] perf: 53 frames, main thread stalls 22 over 16.7 ms, 2 over 50 ms, longest 240.1 ms, runtime work 46 us avg, 115 us max | so far 321 s drawing, 5669 stalls, 115 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:25.128 CapybaraB[6860:25659] perf: 65 frames, main thread stalls 27 over 16.7 ms, 0 over 50 ms, longest 49.9 ms, runtime work 41 us avg, 80 us max | so far 322 s drawing, 5696 stalls, 115 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:26.163 CapybaraB[6860:25659] perf: 43 frames, main thread stalls 18 over 16.7 ms, 1 over 50 ms, longest 391.0 ms, runtime work 49 us avg, 279 us max | so far 323 s drawing, 5714 stalls, 116 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:27.167 CapybaraB[6860:25659] perf: 65 frames, main thread stalls 29 over 16.7 ms, 0 over 50 ms, longest 45.9 ms, runtime work 41 us avg, 123 us max | so far 324 s drawing, 5743 stalls, 116 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:28.172 CapybaraB[6860:25659] perf: 64 frames, main thread stalls 25 over 16.7 ms, 4 over 50 ms, longest 62.0 ms, runtime work 54 us avg, 184 us max | so far 325 s drawing, 5768 stalls, 120 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:29.192 CapybaraB[6860:25659] perf: 65 frames, main thread stalls 25 over 16.7 ms, 2 over 50 ms, longest 59.1 ms, runtime work 48 us avg, 115 us max | so far 326 s drawing, 5793 stalls, 122 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:30.216 CapybaraB[6860:25659] perf: 65 frames, main thread stalls 25 over 16.7 ms, 1 over 50 ms, longest 53.4 ms, runtime work 45 us avg, 117 us max | so far 327 s drawing, 5818 stalls, 123 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:31.255 CapybaraB[6860:25659] perf: 66 frames, main thread stalls 26 over 16.7 ms, 1 over 50 ms, longest 55.3 ms, runtime work 46 us avg, 148 us max | so far 328 s drawing, 5844 stalls, 124 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:32.304 CapybaraB[6860:25659] perf: 68 frames, main thread stalls 23 over 16.7 ms, 10 over 50 ms, longest 59.7 ms, runtime work 52 us avg, 260 us max | so far 329 s drawing, 5867 stalls, 134 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:33.309 CapybaraB[6860:25659] perf: 63 frames, main thread stalls 20 over 16.7 ms, 9 over 50 ms, longest 77.3 ms, runtime work 58 us avg, 111 us max | so far 330 s drawing, 5887 stalls, 143 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:34.326 CapybaraB[6860:25659] perf: 65 frames, main thread stalls 27 over 16.7 ms, 3 over 50 ms, longest 76.2 ms, runtime work 48 us avg, 135 us max | so far 331 s drawing, 5914 stalls, 146 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:35.350 CapybaraB[6860:25659] perf: 66 frames, main thread stalls 31 over 16.7 ms, 0 over 50 ms, longest 41.5 ms, runtime work 37 us avg, 83 us max | so far 332 s drawing, 5945 stalls, 146 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:36.378 CapybaraB[6860:25659] perf: 66 frames, main thread stalls 26 over 16.7 ms, 4 over 50 ms, longest 73.0 ms, runtime work 51 us avg, 165 us max | so far 333 s drawing, 5971 stalls, 150 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:37.383 CapybaraB[6860:25659] perf: 64 frames, main thread stalls 25 over 16.7 ms, 2 over 50 ms, longest 56.8 ms, runtime work 51 us avg, 138 us max | so far 334 s drawing, 5996 stalls, 152 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:38.414 CapybaraB[6860:25659] perf: 65 frames, main thread stalls 31 over 16.7 ms, 0 over 50 ms, longest 46.5 ms, runtime work 40 us avg, 201 us max | so far 335 s drawing, 6027 stalls, 152 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:39.423 CapybaraB[6860:25659] perf: 64 frames, main thread stalls 25 over 16.7 ms, 1 over 50 ms, longest 53.0 ms, runtime work 47 us avg, 134 us max | so far 336 s drawing, 6052 stalls, 153 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:40.448 CapybaraB[6860:25659] perf: 66 frames, main thread stalls 29 over 16.7 ms, 1 over 50 ms, longest 54.2 ms, runtime work 46 us avg, 142 us max | so far 337 s drawing, 6081 stalls, 154 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:41.458 CapybaraB[6860:25659] perf: 65 frames, main thread stalls 28 over 16.7 ms, 0 over 50 ms, longest 48.1 ms, runtime work 45 us avg, 128 us max | so far 338 s drawing, 6109 stalls, 154 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:42.480 CapybaraB[6860:25659] perf: 64 frames, main thread stalls 28 over 16.7 ms, 1 over 50 ms, longest 51.6 ms, runtime work 44 us avg, 168 us max | so far 339 s drawing, 6137 stalls, 155 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:43.513 CapybaraB[6860:25659] perf: 67 frames, main thread stalls 24 over 16.7 ms, 6 over 50 ms, longest 60.7 ms, runtime work 53 us avg, 244 us max | so far 340 s drawing, 6161 stalls, 161 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:44.547 CapybaraB[6860:25659] perf: 65 frames, main thread stalls 18 over 16.7 ms, 12 over 50 ms, longest 87.3 ms, runtime work 58 us avg, 127 us max | so far 341 s drawing, 6179 stalls, 173 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:45.570 CapybaraB[6860:25659] perf: 65 frames, main thread stalls 27 over 16.7 ms, 1 over 50 ms, longest 52.8 ms, runtime work 46 us avg, 166 us max | so far 342 s drawing, 6206 stalls, 174 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:45.786 CapybaraB[6860:25755] droid-threads: 23 {FMODAudioDevice=1, FinalizerDaemon=1, FinalizerWatchdogDaemon=1, ReferenceQueueDaemon=1, Thread-#=6, UnityChoreographer=1, UnityMain=1, droid-perf-watchdog=1, lab-threads=1, main=1, pool-#-thread-#=8}
2026-12-30 13:41:46.586 CapybaraB[6860:25659] perf: 65 frames, main thread stalls 30 over 16.7 ms, 0 over 50 ms, longest 48.2 ms, runtime work 42 us avg, 183 us max | so far 343 s drawing, 6236 stalls, 174 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:47.609 CapybaraB[6860:25659] perf: 65 frames, main thread stalls 28 over 16.7 ms, 0 over 50 ms, longest 45.1 ms, runtime work 39 us avg, 148 us max | so far 344 s drawing, 6264 stalls, 174 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:48.617 CapybaraB[6860:25659] perf: 65 frames, main thread stalls 26 over 16.7 ms, 2 over 50 ms, longest 51.9 ms, runtime work 43 us avg, 141 us max | so far 345 s drawing, 6290 stalls, 176 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:49.620 CapybaraB[6860:25659] perf: 64 frames, main thread stalls 28 over 16.7 ms, 1 over 50 ms, longest 58.8 ms, runtime work 42 us avg, 135 us max | so far 346 s drawing, 6318 stalls, 177 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:50.629 CapybaraB[6860:25659] perf: 64 frames, main thread stalls 27 over 16.7 ms, 1 over 50 ms, longest 50.1 ms, runtime work 40 us avg, 129 us max | so far 347 s drawing, 6345 stalls, 178 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:51.631 CapybaraB[6860:25659] perf: 64 frames, main thread stalls 23 over 16.7 ms, 2 over 50 ms, longest 65.4 ms, runtime work 48 us avg, 187 us max | so far 348 s drawing, 6368 stalls, 180 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:52.652 CapybaraB[6860:25659] perf: 65 frames, main thread stalls 28 over 16.7 ms, 1 over 50 ms, longest 51.0 ms, runtime work 47 us avg, 191 us max | so far 349 s drawing, 6396 stalls, 181 over 50 ms, longest 416.7 ms, work max 6677 us
## app's system log (last lines, full in sim-applog.log)
2026-12-30 13:41:29.192 Df CapybaraB[6860:643b] perf: 65 frames, main thread stalls 25 over 16.7 ms, 2 over 50 ms, longest 59.1 ms, runtime work 48 us avg, 115 us max | so far 326 s drawing, 5793 stalls, 122 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:30.216 Df CapybaraB[6860:643b] perf: 65 frames, main thread stalls 25 over 16.7 ms, 1 over 50 ms, longest 53.4 ms, runtime work 45 us avg, 117 us max | so far 327 s drawing, 5818 stalls, 123 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:31.255 Df CapybaraB[6860:643b] perf: 66 frames, main thread stalls 26 over 16.7 ms, 1 over 50 ms, longest 55.3 ms, runtime work 46 us avg, 148 us max | so far 328 s drawing, 5844 stalls, 124 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:32.304 Df CapybaraB[6860:643b] perf: 68 frames, main thread stalls 23 over 16.7 ms, 10 over 50 ms, longest 59.7 ms, runtime work 52 us avg, 260 us max | so far 329 s drawing, 5867 stalls, 134 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:33.309 Df CapybaraB[6860:643b] perf: 63 frames, main thread stalls 20 over 16.7 ms, 9 over 50 ms, longest 77.3 ms, runtime work 58 us avg, 111 us max | so far 330 s drawing, 5887 stalls, 143 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:34.326 Df CapybaraB[6860:643b] perf: 65 frames, main thread stalls 27 over 16.7 ms, 3 over 50 ms, longest 76.2 ms, runtime work 48 us avg, 135 us max | so far 331 s drawing, 5914 stalls, 146 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:35.349 Df CapybaraB[6860:643b] perf: 66 frames, main thread stalls 31 over 16.7 ms, 0 over 50 ms, longest 41.5 ms, runtime work 37 us avg, 83 us max | so far 332 s drawing, 5945 stalls, 146 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:36.378 Df CapybaraB[6860:643b] perf: 66 frames, main thread stalls 26 over 16.7 ms, 4 over 50 ms, longest 73.0 ms, runtime work 51 us avg, 165 us max | so far 333 s drawing, 5971 stalls, 150 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:37.383 Df CapybaraB[6860:643b] perf: 64 frames, main thread stalls 25 over 16.7 ms, 2 over 50 ms, longest 56.8 ms, runtime work 51 us avg, 138 us max | so far 334 s drawing, 5996 stalls, 152 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:38.414 Df CapybaraB[6860:643b] perf: 65 frames, main thread stalls 31 over 16.7 ms, 0 over 50 ms, longest 46.5 ms, runtime work 40 us avg, 201 us max | so far 335 s drawing, 6027 stalls, 152 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:39.423 Df CapybaraB[6860:643b] perf: 64 frames, main thread stalls 25 over 16.7 ms, 1 over 50 ms, longest 53.0 ms, runtime work 47 us avg, 134 us max | so far 336 s drawing, 6052 stalls, 153 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:40.448 Df CapybaraB[6860:643b] perf: 66 frames, main thread stalls 29 over 16.7 ms, 1 over 50 ms, longest 54.2 ms, runtime work 46 us avg, 142 us max | so far 337 s drawing, 6081 stalls, 154 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:41.458 Df CapybaraB[6860:643b] perf: 65 frames, main thread stalls 28 over 16.7 ms, 0 over 50 ms, longest 48.1 ms, runtime work 45 us avg, 128 us max | so far 338 s drawing, 6109 stalls, 154 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:42.480 Df CapybaraB[6860:643b] perf: 64 frames, main thread stalls 28 over 16.7 ms, 1 over 50 ms, longest 51.6 ms, runtime work 44 us avg, 168 us max | so far 339 s drawing, 6137 stalls, 155 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:43.513 Df CapybaraB[6860:643b] perf: 67 frames, main thread stalls 24 over 16.7 ms, 6 over 50 ms, longest 60.7 ms, runtime work 53 us avg, 244 us max | so far 340 s drawing, 6161 stalls, 161 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:44.547 Df CapybaraB[6860:643b] perf: 65 frames, main thread stalls 18 over 16.7 ms, 12 over 50 ms, longest 87.3 ms, runtime work 58 us avg, 127 us max | so far 341 s drawing, 6179 stalls, 173 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:45.570 Df CapybaraB[6860:643b] perf: 65 frames, main thread stalls 27 over 16.7 ms, 1 over 50 ms, longest 52.8 ms, runtime work 46 us avg, 166 us max | so far 342 s drawing, 6206 stalls, 174 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:45.786 Df CapybaraB[6860:649b] droid-threads: 23 {FMODAudioDevice=1, FinalizerDaemon=1, FinalizerWatchdogDaemon=1, ReferenceQueueDaemon=1, Thread-#=6, UnityChoreographer=1, UnityMain=1, droid-perf-watchdog=1, lab-threads=1, main=1, pool-#-thread-#=8}
2026-12-30 13:41:46.586 Df CapybaraB[6860:643b] perf: 65 frames, main thread stalls 30 over 16.7 ms, 0 over 50 ms, longest 48.2 ms, runtime work 42 us avg, 183 us max | so far 343 s drawing, 6236 stalls, 174 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:47.609 Df CapybaraB[6860:643b] perf: 65 frames, main thread stalls 28 over 16.7 ms, 0 over 50 ms, longest 45.1 ms, runtime work 39 us avg, 148 us max | so far 344 s drawing, 6264 stalls, 174 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:48.617 Df CapybaraB[6860:643b] perf: 65 frames, main thread stalls 26 over 16.7 ms, 2 over 50 ms, longest 51.9 ms, runtime work 43 us avg, 141 us max | so far 345 s drawing, 6290 stalls, 176 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:49.620 Df CapybaraB[6860:643b] perf: 64 frames, main thread stalls 28 over 16.7 ms, 1 over 50 ms, longest 58.8 ms, runtime work 42 us avg, 135 us max | so far 346 s drawing, 6318 stalls, 177 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:50.629 Df CapybaraB[6860:643b] perf: 64 frames, main thread stalls 27 over 16.7 ms, 1 over 50 ms, longest 50.1 ms, runtime work 40 us avg, 129 us max | so far 347 s drawing, 6345 stalls, 178 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:51.631 Df CapybaraB[6860:643b] perf: 64 frames, main thread stalls 23 over 16.7 ms, 2 over 50 ms, longest 65.4 ms, runtime work 48 us avg, 187 us max | so far 348 s drawing, 6368 stalls, 180 over 50 ms, longest 416.7 ms, work max 6677 us
2026-12-30 13:41:52.652 Df CapybaraB[6860:643b] perf: 65 frames, main thread stalls 28 over 16.7 ms, 1 over 50 ms, longest 51.0 ms, runtime work 47 us avg, 191 us max | so far 349 s drawing, 6396 stalls, 181 over 50 ms, longest 416.7 ms, work max 6677 us
## where the time went
+0s start
+317s simulator booted by prep.sh
+323s signed
+332s booted, home screen up
+353s installed
+358s launched
+483s watched 45s
+485s input tool ready
+683s steps done
+751s recording turned into GIF and contact sheet
+757s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.4.1
[+10s] Pillow ready
[+23s] frames.swift compiled
[+25s] fps.swift compiled
[+95s] simulator 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F: booting
[+335s] simulator booted
[+335s] all ready
