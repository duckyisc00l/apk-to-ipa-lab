SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.capybaraweb27 (CapybaraWeb27)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.capybaraweb27: 3853
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 874x402 points (steps may give X and Y in points or as 50%)
landscape: the screen was measured sideways already (874x402 points), taps go as they are
area app: 750x382 points at 62,0
shot 0-start
after the steps: still running
fps: no motion seen (378 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
memory over 4 min: 552 MB at the end, peak 607 MB (too short a run to see a trend)
## first distinct errors (app output, then system log)
sim-console.log:3: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:4: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:56: lx-jni: Java exception seen by native code: java.io.FileNotFoundException: /Users/runner/Library/Developer/CoreSimulator/Devices/F852F897-E237-4900-A00E-504F5C61EED1/data/Containers/Data/Application/4812B6E5-DA5D-4CF3-BC21-C5C1FF4610E8/Documents/droid-data/external/Android/obb/com.Revenko.org.CapybaraAdventure/main.10.com.Revenko.org.CapybaraAdventure.obb: open failed: ENOENT (No such file or dire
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
sim-console.log:204: droid-missing: android.net.ConnectivityManager.getBackgroundDataSetting()   [x2 similar]
sim-console.log:212: droid-missing: android.webkit.WebSettings.setLightTouchEnabled()   [x2 similar]
sim-console.log:316: droid-web: webviewbridge.handleInvocation is public void com.unity3d.services.core.webview.bridge.WebViewBridgeInterface.handleInvocation(java.lang.String) throws org.json.JSONException on com.unity3d.services.core.webview.bridge.WebViewBridgeInterface   [x104 similar]
sim-console.log:328: droid-web: evaluate javascript:window.nativebridge.handleCallback([["3","ERROR",["COULDNT_GET_VALUE","caching.pause.value"]],["4","OK",[]],["5","OK",[]],["6","ERROR",["COULDNT_GET_VALUE","user.nonbehavioral.value"]],["7"...   [x2 similar]
sim-console.log:332: droid-web: evaluate javascript:window.nativebridge.handleCallback([["31","ERROR",["COULDNT_GET_VALUE","user.nonBehavioral.value"]]]);   [x10 similar]
sim-console.log:340: droid-web: evaluate javascript:window.nativebridge.handleCallback([["53","ERROR",["COULDNT_GET_VALUE","supersonic_shared_preferen","auid"]]]);   [x6 similar]
sim-console.log:342: W/UnityAds: com.unity3d.services.core.api.Sdk.logWarning() (line:-1) :: {"message":"model: DeviceInfo key: openAdvertisingTrackingId with value: null: null is not in: string,undefined","name":"CheckValueError"}   [x2 similar]
sim-console.log:392: droid-web: evaluate javascript:window.nativebridge.handleCallback([["83","OK",["configuration.store"]],["84","OK",["privacy.spm.value"]],["85","OK",[]],["86","OK",[[]]],["87","ERROR",["COULDNT_GET_VALUE","caching.speeds"...   [x2 similar]
sim-console.log:487: droid-web: evaluate javascript:window.nativebridge.handleCallback([["165","ERROR",["COULDNT_GET_VALUE","com.Revenko.org.CapybaraAdventure_preferences","IABTCF_TCString"]],["166","ERROR",["COULDNT_GET_VALUE","com.Revenko....   [x2 similar]
sim-console.log:496: droid-web: evaluate javascript:window.nativebridge.handleCallback([["168","ERROR",["COULDNT_GET_VALUE","user.hasSentAvailabilityFeatures"]],["169","OK",[[]]],["170","OK",[]],["171","ERROR",["COULDNT_GET_VALUE","user.nonb...   [x2 similar]
sim-console.log:846: objc[3853]: Class UIAccessibilityLoaderWebShared is implemented in both /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.wxK3Sl/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x15ac90310) and /private/var/run/com.apple.security.cryptex
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x41 similar]
... and 96 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 3 s, process start to main() 5.7 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first frame 9653 ms after launch, 1107 ms after main()
perf: startup (ms after main): app delegate 78, didFinishLaunching 259, native libraries 401, droid start 562, Application made 563, providers 563, Application.onCreate 704, window 718, UnityPlayerActivity resumed 1084, UnityPlayerActivity.onCreate 1085, first frame 1107
perf: stall 209 ms = app code (taps, posts) 18 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 87 ms (7 views), other 103 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 125 ms (background, from main())
perf: stall 139 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (2 views), other 139 ms
perf: 7 frames, main thread stalls 4 over 16.7 ms, 2 over 50 ms, longest 209.9 ms, runtime work 116 us avg, 572 us max | so far 1 s drawing, 4 stalls, 2 over 50 ms, longest 209.9 ms, work max 572 us
perf: audio session ready in 422 ms (off the main thread)
perf: warmed fallback fonts in 874 ms (background), each ms: 151 137 15 11 6 64 0 13 20 13 3 3 4 2 4 0 1 0
perf: text input warmed in 91 ms
perf: stall 96 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 96 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 15 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 31.4 ms, runtime work 167 us avg, 1334 us max | so far 2 s drawing, 10 stalls, 3 over 50 ms, longest 209.9 ms, work max 1334 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 114 us avg, 2614 us max | so far 3 s drawing, 10 stalls, 3 over 50 ms, longest 209.9 ms, work max 2614 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.7 ms, runtime work 222 us avg, 8417 us max | so far 4 s drawing, 11 stalls, 3 over 50 ms, longest 209.9 ms, work max 8417 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 64 us avg, 144 us max | so far 5 s drawing, 11 stalls, 3 over 50 ms, longest 209.9 ms, work max 8417 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 76 us avg, 734 us max | so far 6 s drawing, 11 stalls, 3 over 50 ms, longest 209.9 ms, work max 8417 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.8 ms, runtime work 74 us avg, 424 us max | so far 7 s drawing, 11 stalls, 3 over 50 ms, longest 209.9 ms, work max 8417 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.5 ms, runtime work 74 us avg, 226 us max | so far 8 s drawing, 12 stalls, 3 over 50 ms, longest 209.9 ms, work max 8417 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.5 ms, runtime work 78 us avg, 235 us max | so far 9 s drawing, 12 stalls, 3 over 50 ms, longest 209.9 ms, work max 8417 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.1 ms, runtime work 75 us avg, 251 us max | so far 10 s drawing, 12 stalls, 3 over 50 ms, longest 209.9 ms, work max 8417 us
perf: startup at 15 s (ms after main): app delegate 78, didFinishLaunching 259, native libraries 401, droid start 562, Application made 563, providers 563, Application.onCreate 704, window 718, UnityPlayerActivity resumed 1084, UnityPlayerActivity.onCreate 1085, text input warmed 5825
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 66 us avg, 204 us max | so far 11 s drawing, 12 stalls, 3 over 50 ms, longest 209.9 ms, work max 8417 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.5 ms, runtime work 61 us avg, 120 us max | so far 12 s drawing, 12 stalls, 3 over 50 ms, longest 209.9 ms, work max 8417 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 59 us avg, 183 us max | so far 13 s drawing, 12 stalls, 3 over 50 ms, longest 209.9 ms, work max 8417 us
perf: stall 921 ms = app code (taps, posts) 873 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 47 ms
perf: 36 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 921.7 ms, runtime work 57 us avg, 147 us max | so far 14 s drawing, 13 stalls, 4 over 50 ms, longest 921.7 ms, work max 8417 us
perf: main thread busy 762 ms, at: WKWebView.$m$initWithFrame$configuration$ < WKWebView.init < WKWebView.<init>:85 < IWeb.<init> < INode.<init>:28 < IosBackend.create:69 < View.nv:223 < WebView.<init>:200 < WebView.<init>:37 < WebView.<init>:149 < WebView.<init>:37 < WebView.<init> < WebViewApp.<init> < WebViewApp.<init> < WebViewApp$1.run < Handler$Task.run:36 < IosBackend.guard:217 < IosBackend.runPosted:136 < IosBackend.access$300:21684 < IosBackend$6.run:879 < RunnableAsObjCBlockMarshaler.invoked:7904 < UIApplication.main < UIApplication.main:437 < Main.main:118
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.7 ms, runtime work 58 us avg, 132 us max | so far 15 s drawing, 13 stalls, 4 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.9 ms, runtime work 60 us avg, 153 us max | so far 16 s drawing, 14 stalls, 4 over 50 ms, longest 921.7 ms, work max 8417 us
perf: stall 202 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 202 ms
perf: 47 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 202.4 ms, runtime work 62 us avg, 642 us max | so far 17 s drawing, 16 stalls, 5 over 50 ms, longest 921.7 ms, work max 8417 us
perf: stall 448 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 448 ms
perf: 32 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 448.8 ms, runtime work 84 us avg, 567 us max | so far 18 s drawing, 18 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.5 ms, runtime work 58 us avg, 172 us max | so far 19 s drawing, 18 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.2 ms, runtime work 122 us avg, 2550 us max | so far 20 s drawing, 19 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 22.8 ms, runtime work 92 us avg, 1048 us max | so far 21 s drawing, 20 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.0 ms, runtime work 59 us avg, 202 us max | so far 22 s drawing, 20 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.5 ms, runtime work 60 us avg, 267 us max | so far 23 s drawing, 20 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.0 ms, runtime work 48 us avg, 113 us max | so far 24 s drawing, 20 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.1 ms, runtime work 51 us avg, 111 us max | so far 25 s drawing, 20 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.7 ms, runtime work 48 us avg, 82 us max | so far 26 s drawing, 21 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.0 ms, runtime work 48 us avg, 164 us max | so far 27 s drawing, 21 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.4 ms, runtime work 54 us avg, 139 us max | so far 28 s drawing, 21 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.6 ms, runtime work 60 us avg, 118 us max | so far 29 s drawing, 21 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.2 ms, runtime work 67 us avg, 247 us max | so far 30 s drawing, 22 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 60 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 19.6 ms, runtime work 52 us avg, 145 us max | so far 31 s drawing, 24 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.0 ms, runtime work 52 us avg, 120 us max | so far 32 s drawing, 24 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.4 ms, runtime work 58 us avg, 227 us max | so far 33 s drawing, 25 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.0 ms, runtime work 54 us avg, 125 us max | so far 34 s drawing, 25 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.7 ms, runtime work 63 us avg, 206 us max | so far 35 s drawing, 25 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.9 ms, runtime work 56 us avg, 226 us max | so far 36 s drawing, 26 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 26.9 ms, runtime work 55 us avg, 119 us max | so far 37 s drawing, 27 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.3 ms, runtime work 64 us avg, 203 us max | so far 38 s drawing, 28 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.6 ms, runtime work 54 us avg, 146 us max | so far 39 s drawing, 29 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 19.2 ms, runtime work 56 us avg, 159 us max | so far 40 s drawing, 31 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 35.4 ms, runtime work 60 us avg, 236 us max | so far 41 s drawing, 33 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 58 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 23.7 ms, runtime work 60 us avg, 139 us max | so far 42 s drawing, 36 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.1 ms, runtime work 57 us avg, 232 us max | so far 43 s drawing, 37 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 21.6 ms, runtime work 77 us avg, 470 us max | so far 44 s drawing, 38 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 5 over 16.7 ms, 0 over 50 ms, longest 23.4 ms, runtime work 59 us avg, 135 us max | so far 45 s drawing, 43 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 20.5 ms, runtime work 52 us avg, 127 us max | so far 46 s drawing, 46 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 28.5 ms, runtime work 58 us avg, 270 us max | so far 47 s drawing, 48 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 6 over 16.7 ms, 0 over 50 ms, longest 19.0 ms, runtime work 64 us avg, 341 us max | so far 48 s drawing, 54 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 6 over 16.7 ms, 0 over 50 ms, longest 24.4 ms, runtime work 77 us avg, 402 us max | so far 49 s drawing, 60 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 24.1 ms, runtime work 53 us avg, 114 us max | so far 50 s drawing, 64 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 60 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 18.7 ms, runtime work 50 us avg, 112 us max | so far 51 s drawing, 68 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 5 over 16.7 ms, 0 over 50 ms, longest 25.1 ms, runtime work 53 us avg, 216 us max | so far 52 s drawing, 73 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 21.5 ms, runtime work 54 us avg, 271 us max | so far 53 s drawing, 74 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 17.9 ms, runtime work 67 us avg, 403 us max | so far 54 s drawing, 78 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 19.9 ms, runtime work 49 us avg, 280 us max | so far 55 s drawing, 81 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 7 over 16.7 ms, 0 over 50 ms, longest 23.8 ms, runtime work 57 us avg, 179 us max | so far 56 s drawing, 88 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 8 over 16.7 ms, 0 over 50 ms, longest 22.8 ms, runtime work 59 us avg, 163 us max | so far 57 s drawing, 96 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 22.5 ms, runtime work 56 us avg, 149 us max | so far 58 s drawing, 98 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 5 over 16.7 ms, 0 over 50 ms, longest 22.9 ms, runtime work 54 us avg, 117 us max | so far 59 s drawing, 103 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 12 over 16.7 ms, 0 over 50 ms, longest 31.4 ms, runtime work 61 us avg, 179 us max | so far 60 s drawing, 115 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 9 over 16.7 ms, 0 over 50 ms, longest 23.6 ms, runtime work 54 us avg, 113 us max | so far 61 s drawing, 124 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 60 frames, main thread stalls 8 over 16.7 ms, 0 over 50 ms, longest 20.5 ms, runtime work 53 us avg, 205 us max | so far 62 s drawing, 132 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
perf: 59 frames, main thread stalls 7 over 16.7 ms, 0 over 50 ms, longest 23.2 ms, runtime work 51 us avg, 109 us max | so far 63 s drawing, 139 stalls, 6 over 50 ms, longest 921.7 ms, work max 8417 us
## last lines of the app's output
2026-12-30 15:14:18.842 CapybaraWeb27[3853:17675] perf: 67 frames, main thread stalls 14 over 16.7 ms, 14 over 50 ms, longest 109.5 ms, runtime work 75 us avg, 449 us max | so far 382 s drawing, 7308 stalls, 1705 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:19.887 CapybaraWeb27[3853:17675] perf: 66 frames, main thread stalls 13 over 16.7 ms, 12 over 50 ms, longest 117.3 ms, runtime work 69 us avg, 272 us max | so far 383 s drawing, 7321 stalls, 1717 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:20.936 CapybaraWeb27[3853:17675] perf: 66 frames, main thread stalls 11 over 16.7 ms, 11 over 50 ms, longest 140.9 ms, runtime work 68 us avg, 233 us max | so far 384 s drawing, 7332 stalls, 1728 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:21.991 CapybaraWeb27[3853:17675] perf: 65 frames, main thread stalls 12 over 16.7 ms, 12 over 50 ms, longest 113.1 ms, runtime work 79 us avg, 687 us max | so far 385 s drawing, 7344 stalls, 1740 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:23.047 CapybaraWeb27[3853:17675] perf: 67 frames, main thread stalls 16 over 16.7 ms, 15 over 50 ms, longest 84.0 ms, runtime work 58 us avg, 217 us max | so far 386 s drawing, 7360 stalls, 1755 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:24.088 CapybaraWeb27[3853:17675] perf: 66 frames, main thread stalls 17 over 16.7 ms, 13 over 50 ms, longest 86.5 ms, runtime work 60 us avg, 212 us max | so far 387 s drawing, 7377 stalls, 1768 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:25.102 CapybaraWeb27[3853:17675] perf: 64 frames, main thread stalls 14 over 16.7 ms, 14 over 50 ms, longest 91.2 ms, runtime work 67 us avg, 495 us max | so far 388 s drawing, 7391 stalls, 1782 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:26.142 CapybaraWeb27[3853:17675] perf: 66 frames, main thread stalls 15 over 16.7 ms, 14 over 50 ms, longest 101.0 ms, runtime work 57 us avg, 162 us max | so far 389 s drawing, 7406 stalls, 1796 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:27.174 CapybaraWeb27[3853:17675] perf: 66 frames, main thread stalls 16 over 16.7 ms, 16 over 50 ms, longest 80.3 ms, runtime work 66 us avg, 407 us max | so far 390 s drawing, 7422 stalls, 1812 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:28.186 CapybaraWeb27[3853:17675] perf: 64 frames, main thread stalls 15 over 16.7 ms, 15 over 50 ms, longest 86.1 ms, runtime work 57 us avg, 305 us max | so far 391 s drawing, 7437 stalls, 1827 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:29.189 CapybaraWeb27[3853:17675] perf: 64 frames, main thread stalls 13 over 16.7 ms, 13 over 50 ms, longest 141.1 ms, runtime work 61 us avg, 163 us max | so far 392 s drawing, 7450 stalls, 1840 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:30.244 CapybaraWeb27[3853:17675] perf: 67 frames, main thread stalls 13 over 16.7 ms, 13 over 50 ms, longest 109.5 ms, runtime work 62 us avg, 205 us max | so far 393 s drawing, 7463 stalls, 1853 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:31.288 CapybaraWeb27[3853:17675] perf: 66 frames, main thread stalls 16 over 16.7 ms, 13 over 50 ms, longest 110.8 ms, runtime work 55 us avg, 157 us max | so far 394 s drawing, 7479 stalls, 1866 over 50 ms, longest 921.7 ms, work max 8417 us
I/lx: EGL: frame 15000 shown on Metal (2250x1146), middle pixel 41,95,121,255
2026-12-30 15:14:32.321 CapybaraWeb27[3853:17675] perf: 66 frames, main thread stalls 16 over 16.7 ms, 15 over 50 ms, longest 86.0 ms, runtime work 49 us avg, 134 us max | so far 395 s drawing, 7495 stalls, 1881 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:33.325 CapybaraWeb27[3853:17675] perf: 64 frames, main thread stalls 14 over 16.7 ms, 13 over 50 ms, longest 91.7 ms, runtime work 70 us avg, 411 us max | so far 396 s drawing, 7509 stalls, 1894 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:34.374 CapybaraWeb27[3853:17675] perf: 67 frames, main thread stalls 14 over 16.7 ms, 13 over 50 ms, longest 124.0 ms, runtime work 68 us avg, 214 us max | so far 397 s drawing, 7523 stalls, 1907 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:35.444 CapybaraWeb27[3853:17675] perf: 67 frames, main thread stalls 15 over 16.7 ms, 14 over 50 ms, longest 98.5 ms, runtime work 59 us avg, 171 us max | so far 398 s drawing, 7538 stalls, 1921 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:36.474 CapybaraWeb27[3853:17675] perf: 65 frames, main thread stalls 13 over 16.7 ms, 13 over 50 ms, longest 117.0 ms, runtime work 68 us avg, 339 us max | so far 399 s drawing, 7551 stalls, 1934 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:36.654 CapybaraWeb27[3853:18103] droid-threads: 23 {FMODAudioDevice=1, FinalizerDaemon=1, FinalizerWatchdogDaemon=1, ReferenceQueueDaemon=1, Thread-#=6, UnityChoreographer=1, UnityMain=1, droid-perf-watchdog=1, lab-threads=1, main=1, pool-#-thread-#=8}
2026-12-30 15:14:37.487 CapybaraWeb27[3853:17675] perf: 65 frames, main thread stalls 12 over 16.7 ms, 12 over 50 ms, longest 115.5 ms, runtime work 64 us avg, 177 us max | so far 400 s drawing, 7563 stalls, 1946 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:38.490 CapybaraWeb27[3853:17675] perf: 64 frames, main thread stalls 16 over 16.7 ms, 15 over 50 ms, longest 81.2 ms, runtime work 53 us avg, 125 us max | so far 401 s drawing, 7579 stalls, 1961 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:39.533 CapybaraWeb27[3853:17675] perf: 67 frames, main thread stalls 17 over 16.7 ms, 15 over 50 ms, longest 95.4 ms, runtime work 49 us avg, 121 us max | so far 402 s drawing, 7596 stalls, 1976 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:40.541 CapybaraWeb27[3853:17675] perf: 64 frames, main thread stalls 16 over 16.7 ms, 11 over 50 ms, longest 84.1 ms, runtime work 54 us avg, 190 us max | so far 403 s drawing, 7612 stalls, 1987 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:41.559 CapybaraWeb27[3853:17675] perf: 64 frames, main thread stalls 14 over 16.7 ms, 13 over 50 ms, longest 100.1 ms, runtime work 59 us avg, 190 us max | so far 404 s drawing, 7626 stalls, 2000 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:42.585 CapybaraWeb27[3853:17675] perf: 66 frames, main thread stalls 17 over 16.7 ms, 12 over 50 ms, longest 89.8 ms, runtime work 54 us avg, 162 us max | so far 405 s drawing, 7643 stalls, 2012 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:43.641 CapybaraWeb27[3853:17675] perf: 67 frames, main thread stalls 16 over 16.7 ms, 12 over 50 ms, longest 108.0 ms, runtime work 89 us avg, 1105 us max | so far 406 s drawing, 7659 stalls, 2024 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:44.655 CapybaraWeb27[3853:17675] perf: 65 frames, main thread stalls 17 over 16.7 ms, 14 over 50 ms, longest 83.0 ms, runtime work 52 us avg, 150 us max | so far 407 s drawing, 7676 stalls, 2038 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:45.675 CapybaraWeb27[3853:17675] perf: 66 frames, main thread stalls 19 over 16.7 ms, 13 over 50 ms, longest 69.4 ms, runtime work 49 us avg, 108 us max | so far 408 s drawing, 7695 stalls, 2051 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:46.730 CapybaraWeb27[3853:17675] perf: 67 frames, main thread stalls 18 over 16.7 ms, 17 over 50 ms, longest 73.1 ms, runtime work 46 us avg, 108 us max | so far 409 s drawing, 7713 stalls, 2068 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:47.746 CapybaraWeb27[3853:17675] perf: 65 frames, main thread stalls 17 over 16.7 ms, 14 over 50 ms, longest 79.6 ms, runtime work 47 us avg, 129 us max | so far 410 s drawing, 7730 stalls, 2082 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:48.793 CapybaraWeb27[3853:17675] perf: 67 frames, main thread stalls 16 over 16.7 ms, 16 over 50 ms, longest 88.9 ms, runtime work 52 us avg, 148 us max | so far 411 s drawing, 7746 stalls, 2098 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:49.827 CapybaraWeb27[3853:17675] perf: 66 frames, main thread stalls 15 over 16.7 ms, 14 over 50 ms, longest 86.7 ms, runtime work 53 us avg, 160 us max | so far 412 s drawing, 7761 stalls, 2112 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:50.855 CapybaraWeb27[3853:17675] perf: 65 frames, main thread stalls 15 over 16.7 ms, 15 over 50 ms, longest 88.5 ms, runtime work 60 us avg, 360 us max | so far 413 s drawing, 7776 stalls, 2127 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:51.872 CapybaraWeb27[3853:17675] perf: 65 frames, main thread stalls 18 over 16.7 ms, 12 over 50 ms, longest 75.3 ms, runtime work 48 us avg, 105 us max | so far 414 s drawing, 7794 stalls, 2139 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:52.902 CapybaraWeb27[3853:17675] perf: 66 frames, main thread stalls 15 over 16.7 ms, 13 over 50 ms, longest 95.9 ms, runtime work 58 us avg, 483 us max | so far 415 s drawing, 7809 stalls, 2152 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:53.926 CapybaraWeb27[3853:17675] perf: 65 frames, main thread stalls 15 over 16.7 ms, 12 over 50 ms, longest 94.1 ms, runtime work 62 us avg, 156 us max | so far 416 s drawing, 7824 stalls, 2164 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:54.978 CapybaraWeb27[3853:17675] perf: 67 frames, main thread stalls 13 over 16.7 ms, 13 over 50 ms, longest 103.9 ms, runtime work 74 us avg, 287 us max | so far 417 s drawing, 7837 stalls, 2177 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:56.019 CapybaraWeb27[3853:17675] perf: 66 frames, main thread stalls 14 over 16.7 ms, 14 over 50 ms, longest 101.1 ms, runtime work 58 us avg, 147 us max | so far 418 s drawing, 7851 stalls, 2191 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:57.082 CapybaraWeb27[3853:17675] perf: 67 frames, main thread stalls 16 over 16.7 ms, 15 over 50 ms, longest 85.8 ms, runtime work 48 us avg, 124 us max | so far 419 s drawing, 7867 stalls, 2206 over 50 ms, longest 921.7 ms, work max 8417 us
## app's system log (last lines, full in sim-applog.log)
2026-12-30 15:14:33.325 Df CapybaraWeb27[3853:450b] perf: 64 frames, main thread stalls 14 over 16.7 ms, 13 over 50 ms, longest 91.7 ms, runtime work 70 us avg, 411 us max | so far 396 s drawing, 7509 stalls, 1894 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:34.374 Df CapybaraWeb27[3853:450b] perf: 67 frames, main thread stalls 14 over 16.7 ms, 13 over 50 ms, longest 124.0 ms, runtime work 68 us avg, 214 us max | so far 397 s drawing, 7523 stalls, 1907 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:35.444 Df CapybaraWeb27[3853:450b] perf: 67 frames, main thread stalls 15 over 16.7 ms, 14 over 50 ms, longest 98.5 ms, runtime work 59 us avg, 171 us max | so far 398 s drawing, 7538 stalls, 1921 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:36.474 Df CapybaraWeb27[3853:450b] perf: 65 frames, main thread stalls 13 over 16.7 ms, 13 over 50 ms, longest 117.0 ms, runtime work 68 us avg, 339 us max | so far 399 s drawing, 7551 stalls, 1934 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:36.653 Df CapybaraWeb27[3853:46b7] droid-threads: 23 {FMODAudioDevice=1, FinalizerDaemon=1, FinalizerWatchdogDaemon=1, ReferenceQueueDaemon=1, Thread-#=6, UnityChoreographer=1, UnityMain=1, droid-perf-watchdog=1, lab-threads=1, main=1, pool-#-thread-#=8}
2026-12-30 15:14:37.487 Df CapybaraWeb27[3853:450b] perf: 65 frames, main thread stalls 12 over 16.7 ms, 12 over 50 ms, longest 115.5 ms, runtime work 64 us avg, 177 us max | so far 400 s drawing, 7563 stalls, 1946 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:38.490 Df CapybaraWeb27[3853:450b] perf: 64 frames, main thread stalls 16 over 16.7 ms, 15 over 50 ms, longest 81.2 ms, runtime work 53 us avg, 125 us max | so far 401 s drawing, 7579 stalls, 1961 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:39.533 Df CapybaraWeb27[3853:450b] perf: 67 frames, main thread stalls 17 over 16.7 ms, 15 over 50 ms, longest 95.4 ms, runtime work 49 us avg, 121 us max | so far 402 s drawing, 7596 stalls, 1976 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:40.540 Df CapybaraWeb27[3853:450b] perf: 64 frames, main thread stalls 16 over 16.7 ms, 11 over 50 ms, longest 84.1 ms, runtime work 54 us avg, 190 us max | so far 403 s drawing, 7612 stalls, 1987 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:41.559 Df CapybaraWeb27[3853:450b] perf: 64 frames, main thread stalls 14 over 16.7 ms, 13 over 50 ms, longest 100.1 ms, runtime work 59 us avg, 190 us max | so far 404 s drawing, 7626 stalls, 2000 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:42.585 Df CapybaraWeb27[3853:450b] perf: 66 frames, main thread stalls 17 over 16.7 ms, 12 over 50 ms, longest 89.8 ms, runtime work 54 us avg, 162 us max | so far 405 s drawing, 7643 stalls, 2012 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:43.641 Df CapybaraWeb27[3853:450b] perf: 67 frames, main thread stalls 16 over 16.7 ms, 12 over 50 ms, longest 108.0 ms, runtime work 89 us avg, 1105 us max | so far 406 s drawing, 7659 stalls, 2024 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:44.655 Df CapybaraWeb27[3853:450b] perf: 65 frames, main thread stalls 17 over 16.7 ms, 14 over 50 ms, longest 83.0 ms, runtime work 52 us avg, 150 us max | so far 407 s drawing, 7676 stalls, 2038 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:45.675 Df CapybaraWeb27[3853:450b] perf: 66 frames, main thread stalls 19 over 16.7 ms, 13 over 50 ms, longest 69.4 ms, runtime work 49 us avg, 108 us max | so far 408 s drawing, 7695 stalls, 2051 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:46.730 Df CapybaraWeb27[3853:450b] perf: 67 frames, main thread stalls 18 over 16.7 ms, 17 over 50 ms, longest 73.1 ms, runtime work 46 us avg, 108 us max | so far 409 s drawing, 7713 stalls, 2068 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:47.746 Df CapybaraWeb27[3853:450b] perf: 65 frames, main thread stalls 17 over 16.7 ms, 14 over 50 ms, longest 79.6 ms, runtime work 47 us avg, 129 us max | so far 410 s drawing, 7730 stalls, 2082 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:48.793 Df CapybaraWeb27[3853:450b] perf: 67 frames, main thread stalls 16 over 16.7 ms, 16 over 50 ms, longest 88.9 ms, runtime work 52 us avg, 148 us max | so far 411 s drawing, 7746 stalls, 2098 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:49.826 Df CapybaraWeb27[3853:450b] perf: 66 frames, main thread stalls 15 over 16.7 ms, 14 over 50 ms, longest 86.7 ms, runtime work 53 us avg, 160 us max | so far 412 s drawing, 7761 stalls, 2112 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:50.855 Df CapybaraWeb27[3853:450b] perf: 65 frames, main thread stalls 15 over 16.7 ms, 15 over 50 ms, longest 88.5 ms, runtime work 60 us avg, 360 us max | so far 413 s drawing, 7776 stalls, 2127 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:51.872 Df CapybaraWeb27[3853:450b] perf: 65 frames, main thread stalls 18 over 16.7 ms, 12 over 50 ms, longest 75.3 ms, runtime work 48 us avg, 105 us max | so far 414 s drawing, 7794 stalls, 2139 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:52.902 Df CapybaraWeb27[3853:450b] perf: 66 frames, main thread stalls 15 over 16.7 ms, 13 over 50 ms, longest 95.9 ms, runtime work 58 us avg, 483 us max | so far 415 s drawing, 7809 stalls, 2152 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:53.926 Df CapybaraWeb27[3853:450b] perf: 65 frames, main thread stalls 15 over 16.7 ms, 12 over 50 ms, longest 94.1 ms, runtime work 62 us avg, 156 us max | so far 416 s drawing, 7824 stalls, 2164 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:54.978 Df CapybaraWeb27[3853:450b] perf: 67 frames, main thread stalls 13 over 16.7 ms, 13 over 50 ms, longest 103.9 ms, runtime work 74 us avg, 287 us max | so far 417 s drawing, 7837 stalls, 2177 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:56.019 Df CapybaraWeb27[3853:450b] perf: 66 frames, main thread stalls 14 over 16.7 ms, 14 over 50 ms, longest 101.1 ms, runtime work 58 us avg, 147 us max | so far 418 s drawing, 7851 stalls, 2191 over 50 ms, longest 921.7 ms, work max 8417 us
2026-12-30 15:14:57.082 Df CapybaraWeb27[3853:450b] perf: 67 frames, main thread stalls 16 over 16.7 ms, 15 over 50 ms, longest 85.8 ms, runtime work 48 us avg, 124 us max | so far 419 s drawing, 7867 stalls, 2206 over 50 ms, longest 921.7 ms, work max 8417 us
## where the time went
+0s start
+6s simulator booted by prep.sh
+13s signed
+20s booted, home screen up
+39s installed
+45s launched
+166s watched 45s
+167s input tool ready
+467s steps done
+681s recording turned into GIF and contact sheet
+814s logs read, done
### prep.sh (background, from job start)
[+6s] simulator F852F897-E237-4900-A00E-504F5C61EED1: booting
[+6s] AXe ready: v2.4.1
[+308s] frames.swift compile failed (run.sh uses 'swift' instead)
[+310s] Pillow install failed
[+320s] simulator booted
[+449s] fps.swift compiled
[+449s] all ready
