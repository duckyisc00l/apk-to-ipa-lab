SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.capybaraweb15 (CapybaraWeb15)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.capybaraweb15: 6814
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 667x375 points (steps may give X and Y in points or as 50%)
landscape: the screen was measured sideways already (667x375 points), taps go as they are
area app: 667x375 points at 0,0
after the steps: still running
fps: no motion seen (1225 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
memory over 5 min: 304 MB at the end, peak 424 MB (too short a run to see a trend)
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:55: lx-jni: Java exception seen by native code: java.io.FileNotFoundException: /Users/runner/Library/Developer/CoreSimulator/Devices/223EC9CF-EABB-42DE-BEB3-C4F77EDC478F/data/Containers/Data/Application/8BBB70F7-8522-4186-A2C4-D2902017AE60/Documents/droid-data/external/Android/obb/com.Revenko.org.CapybaraAdventure/main.10.com.Revenko.org.CapybaraAdventure.obb: open failed: ENOENT (No such file or dire
sim-console.log:109: lx: dlsym glFramebufferTexture3D: not found
sim-console.log:110: lx: dlsym glGetTexLevelParameterfv: not found
sim-console.log:111: lx: dlsym glGetTexLevelParameteriv: not found
sim-console.log:112: lx: dlsym glTexImage2DMultisample: not found
sim-console.log:113: lx: dlsym glFramebufferTexture: not found
sim-console.log:114: lx: dlsym glProgramUniform1fv: not found   [x4 similar]
sim-console.log:115: lx: dlsym glProgramUniform1iv: not found   [x4 similar]
sim-console.log:122: lx: dlsym glProgramUniformMatrix2fv: not found   [x3 similar]
sim-console.log:125: lx: dlsym glProgramUniformMatrix2x3fv: not found   [x6 similar]
sim-console.log:131: lx: dlsym glProgramUniform1uiv: not found   [x2 similar]
sim-console.log:202: droid-missing: android.net.ConnectivityManager.getBackgroundDataSetting()   [x2 similar]
sim-console.log:210: droid-missing: android.webkit.WebSettings.setLightTouchEnabled()   [x2 similar]
sim-console.log:221: droid-web: webviewbridge.handleInvocation is public void com.unity3d.services.core.webview.bridge.WebViewBridgeInterface.handleInvocation(java.lang.String) throws org.json.JSONException on com.unity3d.services.core.webview.bridge.WebViewBridgeInterface   [x104 similar]
sim-console.log:233: droid-web: evaluate javascript:window.nativebridge.handleCallback([["3","ERROR",["COULDNT_GET_VALUE","caching.pause.value"]],["4","OK",[]],["5","OK",[]],["6","ERROR",["COULDNT_GET_VALUE","user.nonbehavioral.value"]],["7"...   [x2 similar]
sim-console.log:237: droid-web: evaluate javascript:window.nativebridge.handleCallback([["31","ERROR",["COULDNT_GET_VALUE","user.nonBehavioral.value"]]]);   [x10 similar]
sim-console.log:245: droid-web: evaluate javascript:window.nativebridge.handleCallback([["53","ERROR",["COULDNT_GET_VALUE","supersonic_shared_preferen","auid"]]]);   [x6 similar]
sim-console.log:247: W/UnityAds: com.unity3d.services.core.api.Sdk.logWarning() (line:-1) :: {"message":"model: DeviceInfo key: openAdvertisingTrackingId with value: null: null is not in: string,undefined","name":"CheckValueError"}   [x2 similar]
sim-console.log:297: droid-web: evaluate javascript:window.nativebridge.handleCallback([["83","OK",["configuration.store"]],["84","OK",["privacy.spm.value"]],["85","OK",[]],["86","OK",[[]]],["87","ERROR",["COULDNT_GET_VALUE","caching.speeds"...   [x2 similar]
sim-console.log:572: droid-web: evaluate javascript:window.nativebridge.handleCallback([["165","ERROR",["COULDNT_GET_VALUE","com.Revenko.org.CapybaraAdventure_preferences","IABTCF_TCString"]],["166","ERROR",["COULDNT_GET_VALUE","com.Revenko....   [x2 similar]
sim-console.log:581: droid-web: evaluate javascript:window.nativebridge.handleCallback([["168","ERROR",["COULDNT_GET_VALUE","user.hasSentAvailabilityFeatures"]],["169","OK",[[]]],["170","OK",[]],["171","ERROR",["COULDNT_GET_VALUE","user.nonb...   [x2 similar]
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:82: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
... and 20 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 2 s, process start to main() 1.7 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first frame 4298 ms after launch, 732 ms after main()
perf: startup (ms after main): app delegate 119, didFinishLaunching 169, native libraries 226, window 334, droid start 444, Application made 444, providers 444, Application.onCreate 567, UnityPlayerActivity resumed 708, UnityPlayerActivity.onCreate 708, first frame 732
perf: stall 80 ms = app code (taps, posts) 12 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 47 ms (7 views), other 20 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 333 ms (background, from main())
perf: 11 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 80.8 ms, runtime work 114 us avg, 919 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 80.8 ms, work max 919 us
perf: audio session ready in 228 ms (off the main thread)
perf: warmed fallback fonts in 982 ms (background), each ms: 178 106 27 9 3 31 0 6 7 6 43 9 1 0 0 0 11 0
perf: text input warmed in 49 ms
perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 55 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 47 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.6 ms, runtime work 69 us avg, 422 us max | so far 2 s drawing, 4 stalls, 2 over 50 ms, longest 80.8 ms, work max 919 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 99 us avg, 1059 us max | so far 3 s drawing, 4 stalls, 2 over 50 ms, longest 80.8 ms, work max 1059 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 54 us avg, 281 us max | so far 4 s drawing, 4 stalls, 2 over 50 ms, longest 80.8 ms, work max 1059 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 59 us avg, 158 us max | so far 5 s drawing, 4 stalls, 2 over 50 ms, longest 80.8 ms, work max 1059 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 55 us avg, 138 us max | so far 6 s drawing, 4 stalls, 2 over 50 ms, longest 80.8 ms, work max 1059 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 51 us avg, 257 us max | so far 7 s drawing, 4 stalls, 2 over 50 ms, longest 80.8 ms, work max 1059 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 55 us avg, 153 us max | so far 8 s drawing, 4 stalls, 2 over 50 ms, longest 80.8 ms, work max 1059 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.2 ms, runtime work 77 us avg, 1268 us max | so far 9 s drawing, 4 stalls, 2 over 50 ms, longest 80.8 ms, work max 1268 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 57 us avg, 232 us max | so far 10 s drawing, 4 stalls, 2 over 50 ms, longest 80.8 ms, work max 1268 us
perf: startup at 15 s (ms after main): app delegate 119, didFinishLaunching 169, native libraries 226, window 334, droid start 444, Application made 444, providers 444, Application.onCreate 567, UnityPlayerActivity resumed 708, UnityPlayerActivity.onCreate 708, text input warmed 5414
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 45 us avg, 193 us max | so far 11 s drawing, 4 stalls, 2 over 50 ms, longest 80.8 ms, work max 1268 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 51 us avg, 266 us max | so far 12 s drawing, 4 stalls, 2 over 50 ms, longest 80.8 ms, work max 1268 us
perf: stall 436 ms = app code (taps, posts) 406 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 29 ms
perf: 33 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 436.2 ms, runtime work 53 us avg, 140 us max | so far 13 s drawing, 5 stalls, 3 over 50 ms, longest 436.2 ms, work max 1268 us
perf: stall 63 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 63 ms
perf: 56 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 63.4 ms, runtime work 56 us avg, 270 us max | so far 14 s drawing, 6 stalls, 4 over 50 ms, longest 436.2 ms, work max 1268 us
perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
perf: 56 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 57.2 ms, runtime work 62 us avg, 201 us max | so far 15 s drawing, 7 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.0 ms, runtime work 55 us avg, 493 us max | so far 16 s drawing, 8 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.3 ms, runtime work 55 us avg, 202 us max | so far 17 s drawing, 8 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.8 ms, runtime work 59 us avg, 350 us max | so far 18 s drawing, 8 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.0 ms, runtime work 60 us avg, 207 us max | so far 19 s drawing, 8 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.3 ms, runtime work 54 us avg, 209 us max | so far 20 s drawing, 9 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.3 ms, runtime work 55 us avg, 198 us max | so far 21 s drawing, 9 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.9 ms, runtime work 47 us avg, 133 us max | so far 22 s drawing, 9 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 25.5 ms, runtime work 61 us avg, 644 us max | so far 23 s drawing, 10 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.2 ms, runtime work 75 us avg, 1189 us max | so far 24 s drawing, 10 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.6 ms, runtime work 54 us avg, 261 us max | so far 25 s drawing, 10 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.6 ms, runtime work 67 us avg, 536 us max | so far 26 s drawing, 10 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.6 ms, runtime work 47 us avg, 196 us max | so far 27 s drawing, 10 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.7 ms, runtime work 48 us avg, 108 us max | so far 28 s drawing, 10 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.0 ms, runtime work 51 us avg, 141 us max | so far 29 s drawing, 10 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.9 ms, runtime work 56 us avg, 135 us max | so far 30 s drawing, 11 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.3 ms, runtime work 60 us avg, 420 us max | so far 31 s drawing, 11 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.0 ms, runtime work 53 us avg, 232 us max | so far 32 s drawing, 11 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.7 ms, runtime work 49 us avg, 120 us max | so far 33 s drawing, 11 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.3 ms, runtime work 42 us avg, 94 us max | so far 34 s drawing, 11 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.5 ms, runtime work 48 us avg, 148 us max | so far 35 s drawing, 11 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.3 ms, runtime work 39 us avg, 75 us max | so far 36 s drawing, 12 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 21.5 ms, runtime work 50 us avg, 166 us max | so far 37 s drawing, 13 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 29.5 ms, runtime work 49 us avg, 161 us max | so far 38 s drawing, 14 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 21.3 ms, runtime work 43 us avg, 123 us max | so far 39 s drawing, 15 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 60 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 19.7 ms, runtime work 57 us avg, 725 us max | so far 40 s drawing, 17 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.1 ms, runtime work 51 us avg, 312 us max | so far 41 s drawing, 18 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.2 ms, runtime work 54 us avg, 132 us max | so far 42 s drawing, 19 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.4 ms, runtime work 52 us avg, 261 us max | so far 43 s drawing, 20 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 60 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 23.0 ms, runtime work 55 us avg, 350 us max | so far 44 s drawing, 22 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 17.2 ms, runtime work 47 us avg, 122 us max | so far 45 s drawing, 24 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.3 ms, runtime work 45 us avg, 146 us max | so far 46 s drawing, 25 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.5 ms, runtime work 40 us avg, 104 us max | so far 47 s drawing, 25 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.9 ms, runtime work 44 us avg, 160 us max | so far 48 s drawing, 25 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.8 ms, runtime work 40 us avg, 116 us max | so far 49 s drawing, 25 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 17.5 ms, runtime work 47 us avg, 104 us max | so far 50 s drawing, 27 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.1 ms, runtime work 43 us avg, 220 us max | so far 51 s drawing, 27 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.5 ms, runtime work 40 us avg, 88 us max | so far 52 s drawing, 27 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 20.6 ms, runtime work 47 us avg, 130 us max | so far 53 s drawing, 30 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.0 ms, runtime work 41 us avg, 76 us max | so far 54 s drawing, 30 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 18.9 ms, runtime work 49 us avg, 229 us max | so far 55 s drawing, 32 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.6 ms, runtime work 48 us avg, 155 us max | so far 56 s drawing, 32 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.2 ms, runtime work 51 us avg, 264 us max | so far 57 s drawing, 32 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.7 ms, runtime work 45 us avg, 186 us max | so far 58 s drawing, 33 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 22.7 ms, runtime work 51 us avg, 176 us max | so far 59 s drawing, 37 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 59 frames, main thread stalls 8 over 16.7 ms, 0 over 50 ms, longest 21.2 ms, runtime work 61 us avg, 165 us max | so far 60 s drawing, 45 stalls, 5 over 50 ms, longest 436.2 ms, work max 1268 us
perf: stall 116 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 116 ms
perf: 53 frames, main thread stalls 9 over 16.7 ms, 1 over 50 ms, longest 116.4 ms, runtime work 56 us avg, 169 us max | so far 61 s drawing, 54 stalls, 6 over 50 ms, longest 436.2 ms, work max 1268 us
perf: 61 frames, main thread stalls 8 over 16.7 ms, 0 over 50 ms, longest 27.8 ms, runtime work 64 us avg, 340 us max | so far 62 s drawing, 62 stalls, 6 over 50 ms, longest 436.2 ms, work max 1268 us
perf: stall 174 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 174 ms
perf: 49 frames, main thread stalls 8 over 16.7 ms, 1 over 50 ms, longest 174.2 ms, runtime work 56 us avg, 133 us max | so far 63 s drawing, 70 stalls, 7 over 50 ms, longest 436.2 ms, work max 1268 us
## last lines of the app's output
2026-12-30 16:29:17.316 CapybaraWeb15[6814:25021] perf: 68 frames, main thread stalls 20 over 16.7 ms, 10 over 50 ms, longest 80.8 ms, runtime work 55 us avg, 101 us max | so far 337 s drawing, 6896 stalls, 416 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:18.318 CapybaraWeb15[6814:25021] perf: 63 frames, main thread stalls 19 over 16.7 ms, 13 over 50 ms, longest 64.3 ms, runtime work 58 us avg, 199 us max | so far 338 s drawing, 6915 stalls, 429 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:19.333 CapybaraWeb15[6814:25021] perf: 65 frames, main thread stalls 20 over 16.7 ms, 10 over 50 ms, longest 63.1 ms, runtime work 60 us avg, 185 us max | so far 339 s drawing, 6935 stalls, 439 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:20.373 CapybaraWeb15[6814:25021] perf: 65 frames, main thread stalls 23 over 16.7 ms, 7 over 50 ms, longest 58.8 ms, runtime work 52 us avg, 100 us max | so far 340 s drawing, 6958 stalls, 446 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:21.402 CapybaraWeb15[6814:25021] perf: 66 frames, main thread stalls 19 over 16.7 ms, 11 over 50 ms, longest 78.9 ms, runtime work 60 us avg, 248 us max | so far 341 s drawing, 6977 stalls, 457 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:21.460 CapybaraWeb15[6814:25189] droid-threads: 23 {FMODAudioDevice=1, FinalizerDaemon=1, FinalizerWatchdogDaemon=1, ReferenceQueueDaemon=1, Thread-#=6, UnityChoreographer=1, UnityMain=1, droid-perf-watchdog=1, lab-threads=1, main=1, pool-#-thread-#=8}
2026-12-30 16:29:22.406 CapybaraWeb15[6814:25021] perf: 64 frames, main thread stalls 17 over 16.7 ms, 12 over 50 ms, longest 80.6 ms, runtime work 62 us avg, 176 us max | so far 342 s drawing, 6994 stalls, 469 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:23.431 CapybaraWeb15[6814:25021] perf: 64 frames, main thread stalls 20 over 16.7 ms, 11 over 50 ms, longest 70.6 ms, runtime work 66 us avg, 327 us max | so far 343 s drawing, 7014 stalls, 480 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:24.463 CapybaraWeb15[6814:25021] perf: 65 frames, main thread stalls 22 over 16.7 ms, 8 over 50 ms, longest 69.6 ms, runtime work 57 us avg, 261 us max | so far 344 s drawing, 7036 stalls, 488 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:25.514 CapybaraWeb15[6814:25021] perf: 67 frames, main thread stalls 22 over 16.7 ms, 9 over 50 ms, longest 63.1 ms, runtime work 54 us avg, 92 us max | so far 345 s drawing, 7058 stalls, 497 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:26.527 CapybaraWeb15[6814:25021] perf: 65 frames, main thread stalls 22 over 16.7 ms, 9 over 50 ms, longest 71.1 ms, runtime work 58 us avg, 132 us max | so far 346 s drawing, 7080 stalls, 506 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:27.527 CapybaraWeb15[6814:25021] perf: 64 frames, main thread stalls 22 over 16.7 ms, 7 over 50 ms, longest 64.4 ms, runtime work 57 us avg, 218 us max | so far 347 s drawing, 7102 stalls, 513 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:28.530 CapybaraWeb15[6814:25021] perf: 49 frames, main thread stalls 15 over 16.7 ms, 11 over 50 ms, longest 256.2 ms, runtime work 56 us avg, 134 us max | so far 348 s drawing, 7117 stalls, 524 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:29.671 CapybaraWeb15[6814:25021] perf: 53 frames, main thread stalls 19 over 16.7 ms, 6 over 50 ms, longest 332.7 ms, runtime work 50 us avg, 135 us max | so far 349 s drawing, 7136 stalls, 530 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:30.676 CapybaraWeb15[6814:25021] perf: 64 frames, main thread stalls 21 over 16.7 ms, 10 over 50 ms, longest 69.0 ms, runtime work 59 us avg, 222 us max | so far 350 s drawing, 7157 stalls, 540 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:31.683 CapybaraWeb15[6814:25021] perf: 63 frames, main thread stalls 21 over 16.7 ms, 7 over 50 ms, longest 75.7 ms, runtime work 55 us avg, 146 us max | so far 351 s drawing, 7178 stalls, 547 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:32.703 CapybaraWeb15[6814:25021] perf: 65 frames, main thread stalls 21 over 16.7 ms, 7 over 50 ms, longest 71.2 ms, runtime work 51 us avg, 175 us max | so far 352 s drawing, 7199 stalls, 554 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:33.732 CapybaraWeb15[6814:25021] perf: 65 frames, main thread stalls 21 over 16.7 ms, 8 over 50 ms, longest 63.0 ms, runtime work 53 us avg, 126 us max | so far 353 s drawing, 7220 stalls, 562 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:34.776 CapybaraWeb15[6814:25021] perf: 67 frames, main thread stalls 17 over 16.7 ms, 13 over 50 ms, longest 79.2 ms, runtime work 61 us avg, 219 us max | so far 354 s drawing, 7237 stalls, 575 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:35.792 CapybaraWeb15[6814:25021] perf: 64 frames, main thread stalls 17 over 16.7 ms, 12 over 50 ms, longest 91.3 ms, runtime work 92 us avg, 1898 us max | so far 355 s drawing, 7254 stalls, 587 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:36.843 CapybaraWeb15[6814:25021] perf: 67 frames, main thread stalls 19 over 16.7 ms, 12 over 50 ms, longest 72.9 ms, runtime work 58 us avg, 149 us max | so far 356 s drawing, 7273 stalls, 599 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:37.890 CapybaraWeb15[6814:25021] perf: 67 frames, main thread stalls 20 over 16.7 ms, 11 over 50 ms, longest 70.5 ms, runtime work 60 us avg, 164 us max | so far 357 s drawing, 7293 stalls, 610 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:38.945 CapybaraWeb15[6814:25021] perf: 67 frames, main thread stalls 20 over 16.7 ms, 12 over 50 ms, longest 70.4 ms, runtime work 63 us avg, 182 us max | so far 358 s drawing, 7313 stalls, 622 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:39.997 CapybaraWeb15[6814:25021] perf: 66 frames, main thread stalls 19 over 16.7 ms, 15 over 50 ms, longest 70.3 ms, runtime work 57 us avg, 169 us max | so far 359 s drawing, 7332 stalls, 637 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:41.018 CapybaraWeb15[6814:25021] perf: 65 frames, main thread stalls 18 over 16.7 ms, 13 over 50 ms, longest 86.2 ms, runtime work 97 us avg, 2415 us max | so far 360 s drawing, 7350 stalls, 650 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:42.021 CapybaraWeb15[6814:25021] perf: 64 frames, main thread stalls 18 over 16.7 ms, 12 over 50 ms, longest 74.1 ms, runtime work 60 us avg, 149 us max | so far 361 s drawing, 7368 stalls, 662 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:43.026 CapybaraWeb15[6814:25021] perf: 64 frames, main thread stalls 20 over 16.7 ms, 10 over 50 ms, longest 67.7 ms, runtime work 54 us avg, 132 us max | so far 362 s drawing, 7388 stalls, 672 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:44.051 CapybaraWeb15[6814:25021] perf: 66 frames, main thread stalls 19 over 16.7 ms, 11 over 50 ms, longest 69.8 ms, runtime work 52 us avg, 124 us max | so far 363 s drawing, 7407 stalls, 683 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:45.062 CapybaraWeb15[6814:25021] perf: 64 frames, main thread stalls 20 over 16.7 ms, 9 over 50 ms, longest 81.6 ms, runtime work 60 us avg, 532 us max | so far 364 s drawing, 7427 stalls, 692 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:46.105 CapybaraWeb15[6814:25021] perf: 67 frames, main thread stalls 22 over 16.7 ms, 9 over 50 ms, longest 65.6 ms, runtime work 56 us avg, 139 us max | so far 365 s drawing, 7449 stalls, 701 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:47.122 CapybaraWeb15[6814:25021] perf: 64 frames, main thread stalls 20 over 16.7 ms, 9 over 50 ms, longest 74.4 ms, runtime work 54 us avg, 115 us max | so far 366 s drawing, 7469 stalls, 710 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:48.139 CapybaraWeb15[6814:25021] perf: 65 frames, main thread stalls 21 over 16.7 ms, 7 over 50 ms, longest 69.1 ms, runtime work 49 us avg, 117 us max | so far 367 s drawing, 7490 stalls, 717 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:49.159 CapybaraWeb15[6814:25021] perf: 64 frames, main thread stalls 18 over 16.7 ms, 12 over 50 ms, longest 84.9 ms, runtime work 59 us avg, 131 us max | so far 368 s drawing, 7508 stalls, 729 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:50.173 CapybaraWeb15[6814:25021] perf: 65 frames, main thread stalls 22 over 16.7 ms, 7 over 50 ms, longest 75.8 ms, runtime work 56 us avg, 196 us max | so far 369 s drawing, 7530 stalls, 736 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:51.187 CapybaraWeb15[6814:25021] perf: 65 frames, main thread stalls 17 over 16.7 ms, 13 over 50 ms, longest 87.4 ms, runtime work 60 us avg, 115 us max | so far 370 s drawing, 7547 stalls, 749 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:51.470 CapybaraWeb15[6814:25189] droid-threads: 23 {FMODAudioDevice=1, FinalizerDaemon=1, FinalizerWatchdogDaemon=1, ReferenceQueueDaemon=1, Thread-#=6, UnityChoreographer=1, UnityMain=1, droid-perf-watchdog=1, lab-threads=1, main=1, pool-#-thread-#=8}
2026-12-30 16:29:52.213 CapybaraWeb15[6814:25021] perf: 66 frames, main thread stalls 22 over 16.7 ms, 7 over 50 ms, longest 74.3 ms, runtime work 55 us avg, 152 us max | so far 371 s drawing, 7569 stalls, 756 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:53.218 CapybaraWeb15[6814:25021] perf: 64 frames, main thread stalls 18 over 16.7 ms, 11 over 50 ms, longest 76.8 ms, runtime work 130 us avg, 4383 us max | so far 372 s drawing, 7587 stalls, 767 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:54.236 CapybaraWeb15[6814:25021] perf: 65 frames, main thread stalls 17 over 16.7 ms, 13 over 50 ms, longest 82.1 ms, runtime work 52 us avg, 101 us max | so far 373 s drawing, 7604 stalls, 780 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:55.292 CapybaraWeb15[6814:25021] perf: 67 frames, main thread stalls 17 over 16.7 ms, 16 over 50 ms, longest 82.0 ms, runtime work 61 us avg, 366 us max | so far 374 s drawing, 7621 stalls, 796 over 50 ms, longest 547.8 ms, work max 4878 us
## app's system log (last lines, full in sim-applog.log)
2026-12-30 16:29:31.683 Df CapybaraWeb15[6814:61bd] perf: 63 frames, main thread stalls 21 over 16.7 ms, 7 over 50 ms, longest 75.7 ms, runtime work 55 us avg, 146 us max | so far 351 s drawing, 7178 stalls, 547 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:32.703 Df CapybaraWeb15[6814:61bd] perf: 65 frames, main thread stalls 21 over 16.7 ms, 7 over 50 ms, longest 71.2 ms, runtime work 51 us avg, 175 us max | so far 352 s drawing, 7199 stalls, 554 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:33.732 Df CapybaraWeb15[6814:61bd] perf: 65 frames, main thread stalls 21 over 16.7 ms, 8 over 50 ms, longest 63.0 ms, runtime work 53 us avg, 126 us max | so far 353 s drawing, 7220 stalls, 562 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:34.776 Df CapybaraWeb15[6814:61bd] perf: 67 frames, main thread stalls 17 over 16.7 ms, 13 over 50 ms, longest 79.2 ms, runtime work 61 us avg, 219 us max | so far 354 s drawing, 7237 stalls, 575 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:35.792 Df CapybaraWeb15[6814:61bd] perf: 64 frames, main thread stalls 17 over 16.7 ms, 12 over 50 ms, longest 91.3 ms, runtime work 92 us avg, 1898 us max | so far 355 s drawing, 7254 stalls, 587 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:36.843 Df CapybaraWeb15[6814:61bd] perf: 67 frames, main thread stalls 19 over 16.7 ms, 12 over 50 ms, longest 72.9 ms, runtime work 58 us avg, 149 us max | so far 356 s drawing, 7273 stalls, 599 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:37.890 Df CapybaraWeb15[6814:61bd] perf: 67 frames, main thread stalls 20 over 16.7 ms, 11 over 50 ms, longest 70.5 ms, runtime work 60 us avg, 164 us max | so far 357 s drawing, 7293 stalls, 610 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:38.945 Df CapybaraWeb15[6814:61bd] perf: 67 frames, main thread stalls 20 over 16.7 ms, 12 over 50 ms, longest 70.4 ms, runtime work 63 us avg, 182 us max | so far 358 s drawing, 7313 stalls, 622 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:39.997 Df CapybaraWeb15[6814:61bd] perf: 66 frames, main thread stalls 19 over 16.7 ms, 15 over 50 ms, longest 70.3 ms, runtime work 57 us avg, 169 us max | so far 359 s drawing, 7332 stalls, 637 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:41.018 Df CapybaraWeb15[6814:61bd] perf: 65 frames, main thread stalls 18 over 16.7 ms, 13 over 50 ms, longest 86.2 ms, runtime work 97 us avg, 2415 us max | so far 360 s drawing, 7350 stalls, 650 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:42.021 Df CapybaraWeb15[6814:61bd] perf: 64 frames, main thread stalls 18 over 16.7 ms, 12 over 50 ms, longest 74.1 ms, runtime work 60 us avg, 149 us max | so far 361 s drawing, 7368 stalls, 662 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:43.026 Df CapybaraWeb15[6814:61bd] perf: 64 frames, main thread stalls 20 over 16.7 ms, 10 over 50 ms, longest 67.7 ms, runtime work 54 us avg, 132 us max | so far 362 s drawing, 7388 stalls, 672 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:44.051 Df CapybaraWeb15[6814:61bd] perf: 66 frames, main thread stalls 19 over 16.7 ms, 11 over 50 ms, longest 69.8 ms, runtime work 52 us avg, 124 us max | so far 363 s drawing, 7407 stalls, 683 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:45.062 Df CapybaraWeb15[6814:61bd] perf: 64 frames, main thread stalls 20 over 16.7 ms, 9 over 50 ms, longest 81.6 ms, runtime work 60 us avg, 532 us max | so far 364 s drawing, 7427 stalls, 692 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:46.105 Df CapybaraWeb15[6814:61bd] perf: 67 frames, main thread stalls 22 over 16.7 ms, 9 over 50 ms, longest 65.6 ms, runtime work 56 us avg, 139 us max | so far 365 s drawing, 7449 stalls, 701 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:47.122 Df CapybaraWeb15[6814:61bd] perf: 64 frames, main thread stalls 20 over 16.7 ms, 9 over 50 ms, longest 74.4 ms, runtime work 54 us avg, 115 us max | so far 366 s drawing, 7469 stalls, 710 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:48.139 Df CapybaraWeb15[6814:61bd] perf: 65 frames, main thread stalls 21 over 16.7 ms, 7 over 50 ms, longest 69.1 ms, runtime work 49 us avg, 117 us max | so far 367 s drawing, 7490 stalls, 717 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:49.158 Df CapybaraWeb15[6814:61bd] perf: 64 frames, main thread stalls 18 over 16.7 ms, 12 over 50 ms, longest 84.9 ms, runtime work 59 us avg, 131 us max | so far 368 s drawing, 7508 stalls, 729 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:50.173 Df CapybaraWeb15[6814:61bd] perf: 65 frames, main thread stalls 22 over 16.7 ms, 7 over 50 ms, longest 75.8 ms, runtime work 56 us avg, 196 us max | so far 369 s drawing, 7530 stalls, 736 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:51.187 Df CapybaraWeb15[6814:61bd] perf: 65 frames, main thread stalls 17 over 16.7 ms, 13 over 50 ms, longest 87.4 ms, runtime work 60 us avg, 115 us max | so far 370 s drawing, 7547 stalls, 749 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:51.470 Df CapybaraWeb15[6814:6265] droid-threads: 23 {FMODAudioDevice=1, FinalizerDaemon=1, FinalizerWatchdogDaemon=1, ReferenceQueueDaemon=1, Thread-#=6, UnityChoreographer=1, UnityMain=1, droid-perf-watchdog=1, lab-threads=1, main=1, pool-#-thread-#=8}
2026-12-30 16:29:52.213 Df CapybaraWeb15[6814:61bd] perf: 66 frames, main thread stalls 22 over 16.7 ms, 7 over 50 ms, longest 74.3 ms, runtime work 55 us avg, 152 us max | so far 371 s drawing, 7569 stalls, 756 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:53.218 Df CapybaraWeb15[6814:61bd] perf: 64 frames, main thread stalls 18 over 16.7 ms, 11 over 50 ms, longest 76.8 ms, runtime work 130 us avg, 4383 us max | so far 372 s drawing, 7587 stalls, 767 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:54.235 Df CapybaraWeb15[6814:61bd] perf: 65 frames, main thread stalls 17 over 16.7 ms, 13 over 50 ms, longest 82.1 ms, runtime work 52 us avg, 101 us max | so far 373 s drawing, 7604 stalls, 780 over 50 ms, longest 547.8 ms, work max 4878 us
2026-12-30 16:29:55.292 Df CapybaraWeb15[6814:61bd] perf: 67 frames, main thread stalls 17 over 16.7 ms, 16 over 50 ms, longest 82.0 ms, runtime work 61 us avg, 366 us max | so far 374 s drawing, 7621 stalls, 796 over 50 ms, longest 547.8 ms, work max 4878 us
## where the time went
+0s start
+287s simulator booted by prep.sh
+297s signed
+302s booted, home screen up
+325s installed
+331s launched
+424s watched 45s
+425s input tool ready
+671s steps done
+764s recording turned into GIF and contact sheet
+772s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.4.1
[+11s] Pillow ready
[+24s] frames.swift compiled
[+27s] fps.swift compiled
[+87s] simulator 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F: booting
[+301s] simulator booted
[+301s] all ready
