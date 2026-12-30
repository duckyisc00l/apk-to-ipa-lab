SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.capybaraweb26 (CapybaraWeb26)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.capybaraweb26: 4420
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
landscape: 874x402 points on the sideways game (turned to upright points for taps)
area app: 750x382 points at 62,0
shot 0-start
after the steps: still running
fps: no motion seen (378 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
memory over 4 min: 372 MB at the end, peak 525 MB (too short a run to see a trend)
## first distinct errors (app output, then system log)
sim-console.log:12: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:13: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:56: lx-jni: Java exception seen by native code: java.io.FileNotFoundException: /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/48C7B5D0-2BF1-4717-82BB-0DBF918FB29A/Documents/droid-data/external/Android/obb/com.Revenko.org.CapybaraAdventure/main.10.com.Revenko.org.CapybaraAdventure.obb: open failed: ENOENT (No such file or dire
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
sim-console.log:203: droid-missing: android.net.ConnectivityManager.getBackgroundDataSetting()   [x2 similar]
sim-console.log:211: droid-missing: android.webkit.WebSettings.setLightTouchEnabled()   [x2 similar]
sim-console.log:310: droid-web: webviewbridge.handleInvocation is public void com.unity3d.services.core.webview.bridge.WebViewBridgeInterface.handleInvocation(java.lang.String) throws org.json.JSONException on com.unity3d.services.core.webview.bridge.WebViewBridgeInterface   [x104 similar]
sim-console.log:312: droid-web: Unity class table [com.unity3d.services.core.api.Request, com.unity3d.services.core.api.Broadcast, com.unity3d.services.banners.api.Banner, com.unity3d.services.core.api.Storage, com.unity3d.services.core.api.ClassDetection, com.unity3d.services.store.core.api.Store, com.unity3d.services.ads.api.WebPlayer, com.unity3d.services.core.api.Resolve, com.unity3d.services.core.api.Connectivity   [x52 similar]
sim-console.log:331: droid-web: evaluate javascript:window.nativebridge.handleCallback([["3","ERROR",["COULDNT_GET_VALUE","caching.pause.value"]],["4","OK",[]],["5","OK",[]],["6","ERROR",["COULDNT_GET_VALUE","user.nonbehavioral.value"]],["7"...   [x2 similar]
sim-console.log:338: droid-web: evaluate javascript:window.nativebridge.handleCallback([["31","ERROR",["COULDNT_GET_VALUE","user.nonBehavioral.value"]]]);   [x10 similar]
sim-console.log:352: droid-web: evaluate javascript:window.nativebridge.handleCallback([["53","ERROR",["COULDNT_GET_VALUE","supersonic_shared_preferen","auid"]]]);   [x6 similar]
sim-console.log:357: W/UnityAds: com.unity3d.services.core.api.Sdk.logWarning() (line:-1) :: {"message":"model: DeviceInfo key: openAdvertisingTrackingId with value: null: null is not in: string,undefined","name":"CheckValueError"}   [x2 similar]
sim-console.log:440: droid-web: evaluate javascript:window.nativebridge.handleCallback([["83","OK",["configuration.store"]],["84","OK",["privacy.spm.value"]],["85","OK",[]],["86","OK",[[]]],["87","ERROR",["COULDNT_GET_VALUE","caching.speeds"...   [x2 similar]
sim-console.log:607: droid-web: evaluate javascript:window.nativebridge.handleCallback([["165","ERROR",["COULDNT_GET_VALUE","com.Revenko.org.CapybaraAdventure_preferences","IABTCF_TCString"]],["166","ERROR",["COULDNT_GET_VALUE","com.Revenko....   [x2 similar]
sim-console.log:622: droid-web: evaluate javascript:window.nativebridge.handleCallback([["168","ERROR",["COULDNT_GET_VALUE","user.hasSentAvailabilityFeatures"]],["169","OK",[[]]],["170","OK",[]],["171","ERROR",["COULDNT_GET_VALUE","user.nonb...   [x2 similar]
sim-console.log:1165: objc[4420]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x168e30310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runti
... and 21 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 58 s, process start to main() 2.9 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first frame 61648 ms after launch, 953 ms after main()
perf: startup (ms after main): app delegate 143, didFinishLaunching 243, native libraries 365, droid start 565, Application made 565, providers 565, Application.onCreate 764, window 803, UnityPlayerActivity resumed 927, UnityPlayerActivity.onCreate 928, first frame 953
perf: stall 76 ms = app code (taps, posts) 13 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 46 ms (7 views), other 16 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 242 ms (background, from main())
perf: 11 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 76.4 ms, runtime work 182 us avg, 878 us max | so far 1 s drawing, 3 stalls, 1 over 50 ms, longest 76.4 ms, work max 878 us
perf: audio session ready in 322 ms (off the main thread)
perf: warmed fallback fonts in 1141 ms (background), each ms: 214 64 10 22 10 99 0 19 124 23 7 19 15 1 22 0 1 0
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: text input warmed in 25 ms
perf: 35 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 31.1 ms, runtime work 337 us avg, 10340 us max | so far 2 s drawing, 5 stalls, 1 over 50 ms, longest 76.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 49 us avg, 111 us max | so far 3 s drawing, 5 stalls, 1 over 50 ms, longest 76.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 46 us avg, 130 us max | so far 4 s drawing, 5 stalls, 1 over 50 ms, longest 76.4 ms, work max 10340 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.3 ms, runtime work 51 us avg, 266 us max | so far 5 s drawing, 5 stalls, 1 over 50 ms, longest 76.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.3 ms, runtime work 56 us avg, 117 us max | so far 6 s drawing, 5 stalls, 1 over 50 ms, longest 76.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 61 us avg, 158 us max | so far 7 s drawing, 5 stalls, 1 over 50 ms, longest 76.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 68 us avg, 514 us max | so far 8 s drawing, 5 stalls, 1 over 50 ms, longest 76.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 58 us avg, 140 us max | so far 9 s drawing, 5 stalls, 1 over 50 ms, longest 76.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.3 ms, runtime work 64 us avg, 410 us max | so far 10 s drawing, 5 stalls, 1 over 50 ms, longest 76.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 61 us avg, 189 us max | so far 11 s drawing, 5 stalls, 1 over 50 ms, longest 76.4 ms, work max 10340 us
perf: startup at 15 s (ms after main): app delegate 143, didFinishLaunching 243, native libraries 365, droid start 565, Application made 565, providers 565, Application.onCreate 764, window 803, UnityPlayerActivity resumed 927, UnityPlayerActivity.onCreate 928, text input warmed 5845
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.4 ms, runtime work 69 us avg, 230 us max | so far 12 s drawing, 5 stalls, 1 over 50 ms, longest 76.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.9 ms, runtime work 73 us avg, 521 us max | so far 13 s drawing, 5 stalls, 1 over 50 ms, longest 76.4 ms, work max 10340 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.8 ms, runtime work 60 us avg, 139 us max | so far 14 s drawing, 5 stalls, 1 over 50 ms, longest 76.4 ms, work max 10340 us
perf: stall 386 ms = app code (taps, posts) 360 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 26 ms
perf: 36 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 386.4 ms, runtime work 71 us avg, 248 us max | so far 15 s drawing, 6 stalls, 2 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.7 ms, runtime work 54 us avg, 132 us max | so far 16 s drawing, 7 stalls, 2 over 50 ms, longest 386.4 ms, work max 10340 us
perf: stall 78 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 78 ms
perf: 55 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 78.1 ms, runtime work 65 us avg, 314 us max | so far 17 s drawing, 8 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.4 ms, runtime work 53 us avg, 131 us max | so far 18 s drawing, 8 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 55 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 31.0 ms, runtime work 55 us avg, 191 us max | so far 19 s drawing, 9 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.7 ms, runtime work 62 us avg, 326 us max | so far 20 s drawing, 9 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 26.9 ms, runtime work 104 us avg, 1983 us max | so far 21 s drawing, 10 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.1 ms, runtime work 54 us avg, 182 us max | so far 22 s drawing, 10 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 18.7 ms, runtime work 68 us avg, 536 us max | so far 23 s drawing, 12 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.1 ms, runtime work 53 us avg, 201 us max | so far 24 s drawing, 12 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.3 ms, runtime work 63 us avg, 204 us max | so far 25 s drawing, 12 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.1 ms, runtime work 77 us avg, 933 us max | so far 26 s drawing, 12 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.3 ms, runtime work 70 us avg, 376 us max | so far 27 s drawing, 12 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.6 ms, runtime work 80 us avg, 373 us max | so far 28 s drawing, 13 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 23.1 ms, runtime work 74 us avg, 395 us max | so far 29 s drawing, 14 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.4 ms, runtime work 57 us avg, 262 us max | so far 30 s drawing, 14 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.3 ms, runtime work 81 us avg, 703 us max | so far 31 s drawing, 15 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 22.1 ms, runtime work 65 us avg, 250 us max | so far 32 s drawing, 16 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 60 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 22.4 ms, runtime work 65 us avg, 333 us max | so far 33 s drawing, 18 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.0 ms, runtime work 55 us avg, 187 us max | so far 34 s drawing, 19 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.9 ms, runtime work 65 us avg, 305 us max | so far 35 s drawing, 19 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 58 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 19.8 ms, runtime work 124 us avg, 1660 us max | so far 36 s drawing, 23 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 29.1 ms, runtime work 56 us avg, 137 us max | so far 37 s drawing, 25 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 23.4 ms, runtime work 57 us avg, 164 us max | so far 38 s drawing, 27 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.1 ms, runtime work 61 us avg, 319 us max | so far 39 s drawing, 28 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 18.7 ms, runtime work 76 us avg, 427 us max | so far 40 s drawing, 30 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 20.9 ms, runtime work 53 us avg, 139 us max | so far 41 s drawing, 32 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 20.6 ms, runtime work 103 us avg, 2348 us max | so far 42 s drawing, 36 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 60 frames, main thread stalls 5 over 16.7 ms, 0 over 50 ms, longest 21.0 ms, runtime work 66 us avg, 190 us max | so far 43 s drawing, 41 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 58 frames, main thread stalls 6 over 16.7 ms, 0 over 50 ms, longest 25.8 ms, runtime work 63 us avg, 262 us max | so far 44 s drawing, 47 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 5 over 16.7 ms, 0 over 50 ms, longest 22.7 ms, runtime work 67 us avg, 428 us max | so far 45 s drawing, 52 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 20.5 ms, runtime work 75 us avg, 438 us max | so far 46 s drawing, 56 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.9 ms, runtime work 67 us avg, 284 us max | so far 47 s drawing, 57 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 7 over 16.7 ms, 0 over 50 ms, longest 28.0 ms, runtime work 66 us avg, 320 us max | so far 48 s drawing, 64 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 17.7 ms, runtime work 55 us avg, 145 us max | so far 49 s drawing, 66 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 6 over 16.7 ms, 0 over 50 ms, longest 21.0 ms, runtime work 56 us avg, 153 us max | so far 50 s drawing, 72 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 60 frames, main thread stalls 6 over 16.7 ms, 0 over 50 ms, longest 20.4 ms, runtime work 57 us avg, 199 us max | so far 51 s drawing, 78 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 58 frames, main thread stalls 5 over 16.7 ms, 0 over 50 ms, longest 24.0 ms, runtime work 87 us avg, 426 us max | so far 52 s drawing, 83 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 21.4 ms, runtime work 58 us avg, 217 us max | so far 53 s drawing, 87 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 18.2 ms, runtime work 59 us avg, 267 us max | so far 54 s drawing, 90 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 7 over 16.7 ms, 0 over 50 ms, longest 19.6 ms, runtime work 59 us avg, 175 us max | so far 55 s drawing, 97 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 19.7 ms, runtime work 58 us avg, 178 us max | so far 56 s drawing, 100 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 21.5 ms, runtime work 54 us avg, 226 us max | so far 57 s drawing, 103 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 21.3 ms, runtime work 69 us avg, 312 us max | so far 58 s drawing, 106 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 18.7 ms, runtime work 60 us avg, 255 us max | so far 59 s drawing, 110 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 10 over 16.7 ms, 0 over 50 ms, longest 23.2 ms, runtime work 54 us avg, 113 us max | so far 60 s drawing, 120 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 21.7 ms, runtime work 53 us avg, 211 us max | so far 61 s drawing, 124 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 12 over 16.7 ms, 0 over 50 ms, longest 23.9 ms, runtime work 74 us avg, 760 us max | so far 62 s drawing, 136 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 60 frames, main thread stalls 12 over 16.7 ms, 0 over 50 ms, longest 31.6 ms, runtime work 66 us avg, 258 us max | so far 63 s drawing, 148 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 14 over 16.7 ms, 0 over 50 ms, longest 23.0 ms, runtime work 58 us avg, 146 us max | so far 64 s drawing, 162 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 5 over 16.7 ms, 0 over 50 ms, longest 23.5 ms, runtime work 61 us avg, 211 us max | so far 65 s drawing, 167 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 12 over 16.7 ms, 0 over 50 ms, longest 34.9 ms, runtime work 58 us avg, 238 us max | so far 66 s drawing, 179 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
perf: 59 frames, main thread stalls 11 over 16.7 ms, 0 over 50 ms, longest 26.2 ms, runtime work 72 us avg, 355 us max | so far 67 s drawing, 190 stalls, 3 over 50 ms, longest 386.4 ms, work max 10340 us
## last lines of the app's output
2026-12-30 13:03:21.513 CapybaraWeb26[4420:20409] perf: 70 frames, main thread stalls 10 over 16.7 ms, 10 over 50 ms, longest 130.7 ms, runtime work 75 us avg, 275 us max | so far 479 s drawing, 8651 stalls, 3035 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:22.560 CapybaraWeb26[4420:20409] perf: 66 frames, main thread stalls 8 over 16.7 ms, 8 over 50 ms, longest 149.6 ms, runtime work 68 us avg, 179 us max | so far 480 s drawing, 8659 stalls, 3043 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:23.593 CapybaraWeb26[4420:20409] perf: 67 frames, main thread stalls 10 over 16.7 ms, 10 over 50 ms, longest 140.5 ms, runtime work 70 us avg, 183 us max | so far 481 s drawing, 8669 stalls, 3053 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:24.601 CapybaraWeb26[4420:20409] perf: 64 frames, main thread stalls 10 over 16.7 ms, 10 over 50 ms, longest 126.2 ms, runtime work 61 us avg, 143 us max | so far 482 s drawing, 8679 stalls, 3063 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:25.648 CapybaraWeb26[4420:20409] perf: 65 frames, main thread stalls 10 over 16.7 ms, 10 over 50 ms, longest 128.2 ms, runtime work 64 us avg, 169 us max | so far 483 s drawing, 8689 stalls, 3073 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:26.722 CapybaraWeb26[4420:20409] perf: 69 frames, main thread stalls 10 over 16.7 ms, 10 over 50 ms, longest 132.7 ms, runtime work 65 us avg, 153 us max | so far 484 s drawing, 8699 stalls, 3083 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:27.724 CapybaraWeb26[4420:20409] perf: 63 frames, main thread stalls 9 over 16.7 ms, 9 over 50 ms, longest 138.1 ms, runtime work 66 us avg, 177 us max | so far 485 s drawing, 8708 stalls, 3092 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:28.790 CapybaraWeb26[4420:20409] perf: 67 frames, main thread stalls 9 over 16.7 ms, 9 over 50 ms, longest 141.5 ms, runtime work 78 us avg, 518 us max | so far 486 s drawing, 8717 stalls, 3101 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:28.808 CapybaraWeb26[4420:20478] droid-threads: 23 {FMODAudioDevice=1, FinalizerDaemon=1, FinalizerWatchdogDaemon=1, ReferenceQueueDaemon=1, Thread-#=6, UnityChoreographer=1, UnityMain=1, droid-perf-watchdog=1, lab-threads=1, main=1, pool-#-thread-#=8}
2026-12-30 13:03:29.910 CapybaraWeb26[4420:20409] perf: 71 frames, main thread stalls 9 over 16.7 ms, 9 over 50 ms, longest 152.0 ms, runtime work 72 us avg, 349 us max | so far 487 s drawing, 8726 stalls, 3110 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:30.940 CapybaraWeb26[4420:20409] perf: 65 frames, main thread stalls 8 over 16.7 ms, 8 over 50 ms, longest 156.6 ms, runtime work 87 us avg, 886 us max | so far 488 s drawing, 8734 stalls, 3118 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:32.016 CapybaraWeb26[4420:20409] perf: 67 frames, main thread stalls 10 over 16.7 ms, 10 over 50 ms, longest 122.9 ms, runtime work 69 us avg, 263 us max | so far 489 s drawing, 8744 stalls, 3128 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:33.097 CapybaraWeb26[4420:20409] perf: 69 frames, main thread stalls 9 over 16.7 ms, 9 over 50 ms, longest 141.8 ms, runtime work 106 us avg, 2341 us max | so far 490 s drawing, 8753 stalls, 3137 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:34.165 CapybaraWeb26[4420:20409] perf: 67 frames, main thread stalls 10 over 16.7 ms, 10 over 50 ms, longest 128.5 ms, runtime work 63 us avg, 232 us max | so far 491 s drawing, 8763 stalls, 3147 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:35.237 CapybaraWeb26[4420:20409] perf: 69 frames, main thread stalls 10 over 16.7 ms, 10 over 50 ms, longest 152.1 ms, runtime work 59 us avg, 137 us max | so far 492 s drawing, 8773 stalls, 3157 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:36.378 CapybaraWeb26[4420:20409] perf: 72 frames, main thread stalls 9 over 16.7 ms, 9 over 50 ms, longest 162.1 ms, runtime work 74 us avg, 533 us max | so far 493 s drawing, 8782 stalls, 3166 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:37.415 CapybaraWeb26[4420:20409] perf: 65 frames, main thread stalls 8 over 16.7 ms, 8 over 50 ms, longest 152.7 ms, runtime work 95 us avg, 1232 us max | so far 494 s drawing, 8790 stalls, 3174 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:38.534 CapybaraWeb26[4420:20409] perf: 71 frames, main thread stalls 9 over 16.7 ms, 9 over 50 ms, longest 175.9 ms, runtime work 72 us avg, 454 us max | so far 495 s drawing, 8799 stalls, 3183 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:39.578 CapybaraWeb26[4420:20409] perf: 63 frames, main thread stalls 8 over 16.7 ms, 8 over 50 ms, longest 151.8 ms, runtime work 64 us avg, 215 us max | so far 496 s drawing, 8807 stalls, 3191 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:40.665 CapybaraWeb26[4420:20409] perf: 59 frames, main thread stalls 6 over 16.7 ms, 6 over 50 ms, longest 306.8 ms, runtime work 97 us avg, 648 us max | so far 497 s drawing, 8813 stalls, 3197 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:41.697 CapybaraWeb26[4420:20409] perf: 65 frames, main thread stalls 8 over 16.7 ms, 8 over 50 ms, longest 148.7 ms, runtime work 69 us avg, 171 us max | so far 498 s drawing, 8821 stalls, 3205 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:42.729 CapybaraWeb26[4420:20409] perf: 65 frames, main thread stalls 9 over 16.7 ms, 9 over 50 ms, longest 129.8 ms, runtime work 69 us avg, 176 us max | so far 499 s drawing, 8830 stalls, 3214 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:43.824 CapybaraWeb26[4420:20409] perf: 70 frames, main thread stalls 8 over 16.7 ms, 8 over 50 ms, longest 154.2 ms, runtime work 73 us avg, 317 us max | so far 500 s drawing, 8838 stalls, 3222 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:44.874 CapybaraWeb26[4420:20409] perf: 65 frames, main thread stalls 9 over 16.7 ms, 9 over 50 ms, longest 129.9 ms, runtime work 79 us avg, 563 us max | so far 501 s drawing, 8847 stalls, 3231 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:45.986 CapybaraWeb26[4420:20409] perf: 70 frames, main thread stalls 10 over 16.7 ms, 10 over 50 ms, longest 142.1 ms, runtime work 68 us avg, 242 us max | so far 502 s drawing, 8857 stalls, 3241 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:47.085 CapybaraWeb26[4420:20409] perf: 70 frames, main thread stalls 10 over 16.7 ms, 10 over 50 ms, longest 144.9 ms, runtime work 66 us avg, 192 us max | so far 503 s drawing, 8867 stalls, 3251 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:48.154 CapybaraWeb26[4420:20409] perf: 66 frames, main thread stalls 9 over 16.7 ms, 9 over 50 ms, longest 131.6 ms, runtime work 65 us avg, 152 us max | so far 504 s drawing, 8876 stalls, 3260 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:49.163 CapybaraWeb26[4420:20409] perf: 64 frames, main thread stalls 9 over 16.7 ms, 9 over 50 ms, longest 129.8 ms, runtime work 70 us avg, 324 us max | so far 505 s drawing, 8885 stalls, 3269 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:50.263 CapybaraWeb26[4420:20409] perf: 69 frames, main thread stalls 9 over 16.7 ms, 9 over 50 ms, longest 142.1 ms, runtime work 69 us avg, 276 us max | so far 506 s drawing, 8894 stalls, 3278 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:51.284 CapybaraWeb26[4420:20409] perf: 65 frames, main thread stalls 9 over 16.7 ms, 9 over 50 ms, longest 130.5 ms, runtime work 59 us avg, 126 us max | so far 507 s drawing, 8903 stalls, 3287 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:52.370 CapybaraWeb26[4420:20409] perf: 69 frames, main thread stalls 11 over 16.7 ms, 11 over 50 ms, longest 127.4 ms, runtime work 56 us avg, 135 us max | so far 508 s drawing, 8914 stalls, 3298 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:53.502 CapybaraWeb26[4420:20409] perf: 71 frames, main thread stalls 10 over 16.7 ms, 10 over 50 ms, longest 148.5 ms, runtime work 79 us avg, 613 us max | so far 509 s drawing, 8924 stalls, 3308 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:54.551 CapybaraWeb26[4420:20409] perf: 67 frames, main thread stalls 10 over 16.7 ms, 10 over 50 ms, longest 124.6 ms, runtime work 64 us avg, 162 us max | so far 510 s drawing, 8934 stalls, 3318 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:55.590 CapybaraWeb26[4420:20409] perf: 64 frames, main thread stalls 10 over 16.7 ms, 10 over 50 ms, longest 125.3 ms, runtime work 64 us avg, 238 us max | so far 511 s drawing, 8944 stalls, 3328 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:56.666 CapybaraWeb26[4420:20409] perf: 69 frames, main thread stalls 11 over 16.7 ms, 11 over 50 ms, longest 112.6 ms, runtime work 57 us avg, 183 us max | so far 512 s drawing, 8955 stalls, 3339 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:57.681 CapybaraWeb26[4420:20409] perf: 64 frames, main thread stalls 10 over 16.7 ms, 10 over 50 ms, longest 128.1 ms, runtime work 64 us avg, 211 us max | so far 513 s drawing, 8965 stalls, 3349 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:58.683 CapybaraWeb26[4420:20409] perf: 63 frames, main thread stalls 9 over 16.7 ms, 9 over 50 ms, longest 164.4 ms, runtime work 62 us avg, 181 us max | so far 514 s drawing, 8974 stalls, 3358 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:58.892 CapybaraWeb26[4420:20478] droid-threads: 23 {FMODAudioDevice=1, FinalizerDaemon=1, FinalizerWatchdogDaemon=1, ReferenceQueueDaemon=1, Thread-#=6, UnityChoreographer=1, UnityMain=1, droid-perf-watchdog=1, lab-threads=1, main=1, pool-#-thread-#=8}
2026-12-30 13:03:59.694 CapybaraWeb26[4420:20409] perf: 64 frames, main thread stalls 9 over 16.7 ms, 9 over 50 ms, longest 128.5 ms, runtime work 122 us avg, 2052 us max | so far 515 s drawing, 8983 stalls, 3367 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:04:00.745 CapybaraWeb26[4420:20409] perf: 67 frames, main thread stalls 10 over 16.7 ms, 10 over 50 ms, longest 147.9 ms, runtime work 62 us avg, 179 us max | so far 516 s drawing, 8993 stalls, 3377 over 50 ms, longest 386.4 ms, work max 10382 us
## app's system log (last lines, full in sim-applog.log)
2026-12-30 13:03:40.787 E  CapybaraWeb26[4420:506c] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-30 13:03:41.697 Df CapybaraWeb26[4420:4fb9] perf: 65 frames, main thread stalls 8 over 16.7 ms, 8 over 50 ms, longest 148.7 ms, runtime work 69 us avg, 171 us max | so far 498 s drawing, 8821 stalls, 3205 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:42.729 Df CapybaraWeb26[4420:4fb9] perf: 65 frames, main thread stalls 9 over 16.7 ms, 9 over 50 ms, longest 129.8 ms, runtime work 69 us avg, 176 us max | so far 499 s drawing, 8830 stalls, 3214 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:43.824 Df CapybaraWeb26[4420:4fb9] perf: 70 frames, main thread stalls 8 over 16.7 ms, 8 over 50 ms, longest 154.2 ms, runtime work 73 us avg, 317 us max | so far 500 s drawing, 8838 stalls, 3222 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:44.857 E  CapybaraWeb26[4420:506c] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-30 13:03:44.873 Df CapybaraWeb26[4420:4fb9] perf: 65 frames, main thread stalls 9 over 16.7 ms, 9 over 50 ms, longest 129.9 ms, runtime work 79 us avg, 563 us max | so far 501 s drawing, 8847 stalls, 3231 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:45.986 Df CapybaraWeb26[4420:4fb9] perf: 70 frames, main thread stalls 10 over 16.7 ms, 10 over 50 ms, longest 142.1 ms, runtime work 68 us avg, 242 us max | so far 502 s drawing, 8857 stalls, 3241 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:46.196 Df CapybaraWeb26[4420:6bbf] [com.apple.network:path] nw_path_libinfo_path_check [B3A7982F-B791-4819-A346-C8E55AFC0C2C Hostname#8c636ff9:443 tcp, legacy-socket, attribution: developer]
	libinfo check path: satisfied (Path is satisfied), interface: en0
2026-12-30 13:03:47.085 Df CapybaraWeb26[4420:4fb9] perf: 70 frames, main thread stalls 10 over 16.7 ms, 10 over 50 ms, longest 144.9 ms, runtime work 66 us avg, 192 us max | so far 503 s drawing, 8867 stalls, 3251 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:48.154 Df CapybaraWeb26[4420:4fb9] perf: 66 frames, main thread stalls 9 over 16.7 ms, 9 over 50 ms, longest 131.6 ms, runtime work 65 us avg, 152 us max | so far 504 s drawing, 8876 stalls, 3260 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:49.163 Df CapybaraWeb26[4420:4fb9] perf: 64 frames, main thread stalls 9 over 16.7 ms, 9 over 50 ms, longest 129.8 ms, runtime work 70 us avg, 324 us max | so far 505 s drawing, 8885 stalls, 3269 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:50.263 Df CapybaraWeb26[4420:4fb9] perf: 69 frames, main thread stalls 9 over 16.7 ms, 9 over 50 ms, longest 142.1 ms, runtime work 69 us avg, 276 us max | so far 506 s drawing, 8894 stalls, 3278 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:51.284 Df CapybaraWeb26[4420:4fb9] perf: 65 frames, main thread stalls 9 over 16.7 ms, 9 over 50 ms, longest 130.5 ms, runtime work 59 us avg, 126 us max | so far 507 s drawing, 8903 stalls, 3287 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:52.370 Df CapybaraWeb26[4420:4fb9] perf: 69 frames, main thread stalls 11 over 16.7 ms, 11 over 50 ms, longest 127.4 ms, runtime work 56 us avg, 135 us max | so far 508 s drawing, 8914 stalls, 3298 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:53.502 Df CapybaraWeb26[4420:4fb9] perf: 71 frames, main thread stalls 10 over 16.7 ms, 10 over 50 ms, longest 148.5 ms, runtime work 79 us avg, 613 us max | so far 509 s drawing, 8924 stalls, 3308 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:54.551 Df CapybaraWeb26[4420:4fb9] perf: 67 frames, main thread stalls 10 over 16.7 ms, 10 over 50 ms, longest 124.6 ms, runtime work 64 us avg, 162 us max | so far 510 s drawing, 8934 stalls, 3318 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:55.590 Df CapybaraWeb26[4420:4fb9] perf: 64 frames, main thread stalls 10 over 16.7 ms, 10 over 50 ms, longest 125.3 ms, runtime work 64 us avg, 238 us max | so far 511 s drawing, 8944 stalls, 3328 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:56.666 Df CapybaraWeb26[4420:4fb9] perf: 69 frames, main thread stalls 11 over 16.7 ms, 11 over 50 ms, longest 112.6 ms, runtime work 57 us avg, 183 us max | so far 512 s drawing, 8955 stalls, 3339 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:57.681 Df CapybaraWeb26[4420:4fb9] perf: 64 frames, main thread stalls 10 over 16.7 ms, 10 over 50 ms, longest 128.1 ms, runtime work 64 us avg, 211 us max | so far 513 s drawing, 8965 stalls, 3349 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:58.683 Df CapybaraWeb26[4420:4fb9] perf: 63 frames, main thread stalls 9 over 16.7 ms, 9 over 50 ms, longest 164.4 ms, runtime work 62 us avg, 181 us max | so far 514 s drawing, 8974 stalls, 3358 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:03:58.890 Df CapybaraWeb26[4420:4ffe] droid-threads: 23 {FMODAudioDevice=1, FinalizerDaemon=1, FinalizerWatchdogDaemon=1, ReferenceQueueDaemon=1, Thread-#=6, UnityChoreographer=1, UnityMain=1, droid-perf-watchdog=1, lab-threads=1, main=1, pool-#-thread-#=8}
2026-12-30 13:03:59.693 Df CapybaraWeb26[4420:4fb9] perf: 64 frames, main thread stalls 9 over 16.7 ms, 9 over 50 ms, longest 128.5 ms, runtime work 122 us avg, 2052 us max | so far 515 s drawing, 8983 stalls, 3367 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:04:00.745 Df CapybaraWeb26[4420:4fb9] perf: 67 frames, main thread stalls 10 over 16.7 ms, 10 over 50 ms, longest 147.9 ms, runtime work 62 us avg, 179 us max | so far 516 s drawing, 8993 stalls, 3377 over 50 ms, longest 386.4 ms, work max 10382 us
2026-12-30 13:04:01.611 E  CapybaraWeb26[4420:506c] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
## where the time went
+0s start
+112s simulator booted by prep.sh
+132s signed
+132s booted, home screen up
+182s installed
+256s launched
+382s watched 45s
+402s input tool ready
+756s steps done
+847s recording turned into GIF and contact sheet
+854s logs read, done
### prep.sh (background, from job start)
[+5s] AXe ready: v2.4.1
[+7s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+132s] Pillow ready
[+195s] simulator booted
[+226s] frames.swift compiled
[+236s] fps.swift compiled
[+236s] all ready
