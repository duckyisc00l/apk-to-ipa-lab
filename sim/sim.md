SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.capybaraweb (CapybaraWeb)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.capybaraweb: 6657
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
memory over 4 min: 313 MB at the end, peak 454 MB (too short a run to see a trend)
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-console.log:55: lx-jni: Java exception seen by native code: java.io.FileNotFoundException: /Users/runner/Library/Developer/CoreSimulator/Devices/223EC9CF-EABB-42DE-BEB3-C4F77EDC478F/data/Containers/Data/Application/A965DA86-6C2A-4FBF-9AA5-2EEE1A46B9CF/Documents/droid-data/external/Android/obb/com.Revenko.org.CapybaraAdventure/main.10.com.Revenko.org.CapybaraAdventure.obb: open failed: ENOENT (No such file or dire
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
sim-console.log:201: droid-missing: android.net.ConnectivityManager.getBackgroundDataSetting()   [x2 similar]
sim-console.log:209: droid-missing: android.webkit.WebSettings.setLightTouchEnabled()   [x2 similar]
sim-console.log:220: droid-web: webviewbridge.handleInvocation is public void com.unity3d.services.core.webview.bridge.WebViewBridgeInterface.handleInvocation(java.lang.String) throws org.json.JSONException on com.unity3d.services.core.webview.bridge.WebViewBridgeInterface   [x2 similar]
sim-console.log:480: E/UnityAds: com.unity3d.services.core.configuration.InitializeThread$InitializeStateCreate.execute() (line:-1) :: Unity Ads WebApp creation failed   [x2 similar]
sim-console.log:481: E/UnityAds: com.unity3d.services.core.configuration.InitializeThread$InitializeStateError.execute() (line:-1) :: Unity Ads init: halting init in create_webview_timeout: Unity Ads WebApp creation failed   [x2 similar]
sim-console.log:484: E/UnityAds: com.unity3d.services.core.configuration.InitializationNotificationCenter.triggerOnSdkInitializationFailed() (line:-1) :: SDK Failed to Initialize due to Unity Ads failed to initialize due to internal error   [x2 similar]
sim-console.log:485: I/Unity: Initialization Error: INTERNAL_ERROR - Unity Ads failed to initialize due to internal error
sim-applog.log:7: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:83: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:97: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:156: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:157: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
... and 17 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 2 s, process start to main() 2.6 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first frame 4927 ms after launch, 858 ms after main()
perf: startup (ms after main): app delegate 225, didFinishLaunching 285, native libraries 315, window 427, droid start 511, Application made 511, providers 511, Application.onCreate 596, UnityPlayerActivity resumed 828, UnityPlayerActivity.onCreate 828, first frame 858
perf: stall 119 ms = app code (taps, posts) 41 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 98 ms (7 views), other 0 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 93 ms (background, from main())
perf: 11 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 119.3 ms, runtime work 153 us avg, 1232 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 119.3 ms, work max 1232 us
perf: audio session ready in 304 ms (off the main thread)
perf: warmed fallback fonts in 902 ms (background), each ms: 188 94 11 42 3 16 0 7 97 4 1 2 5 0 0 0 0 0
perf: text input warmed in 46 ms
perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 51 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 50 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.1 ms, runtime work 271 us avg, 10652 us max | so far 2 s drawing, 5 stalls, 2 over 50 ms, longest 119.3 ms, work max 10652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 50 us avg, 150 us max | so far 3 s drawing, 5 stalls, 2 over 50 ms, longest 119.3 ms, work max 10652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.6 ms, runtime work 54 us avg, 141 us max | so far 4 s drawing, 5 stalls, 2 over 50 ms, longest 119.3 ms, work max 10652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 51 us avg, 281 us max | so far 5 s drawing, 5 stalls, 2 over 50 ms, longest 119.3 ms, work max 10652 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 52 us avg, 117 us max | so far 6 s drawing, 5 stalls, 2 over 50 ms, longest 119.3 ms, work max 10652 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.9 ms, runtime work 55 us avg, 139 us max | so far 7 s drawing, 6 stalls, 2 over 50 ms, longest 119.3 ms, work max 10652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.5 ms, runtime work 48 us avg, 125 us max | so far 8 s drawing, 6 stalls, 2 over 50 ms, longest 119.3 ms, work max 10652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.0 ms, runtime work 72 us avg, 1153 us max | so far 9 s drawing, 6 stalls, 2 over 50 ms, longest 119.3 ms, work max 10652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 57 us avg, 268 us max | so far 10 s drawing, 6 stalls, 2 over 50 ms, longest 119.3 ms, work max 10652 us
perf: startup at 15 s (ms after main): app delegate 225, didFinishLaunching 285, native libraries 315, window 427, droid start 511, Application made 511, providers 511, Application.onCreate 596, UnityPlayerActivity resumed 828, UnityPlayerActivity.onCreate 828, text input warmed 5488
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 65 us avg, 334 us max | so far 11 s drawing, 6 stalls, 2 over 50 ms, longest 119.3 ms, work max 10652 us
perf: stall 578 ms = app code (taps, posts) 547 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 30 ms
perf: 54 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 578.4 ms, runtime work 56 us avg, 206 us max | so far 12 s drawing, 7 stalls, 3 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.4 ms, runtime work 67 us avg, 305 us max | so far 13 s drawing, 8 stalls, 3 over 50 ms, longest 578.4 ms, work max 10652 us
perf: stall 99 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 99 ms
perf: 52 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 99.6 ms, runtime work 63 us avg, 167 us max | so far 14 s drawing, 10 stalls, 4 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.3 ms, runtime work 79 us avg, 694 us max | so far 15 s drawing, 10 stalls, 4 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.3 ms, runtime work 185 us avg, 7077 us max | so far 16 s drawing, 10 stalls, 4 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.4 ms, runtime work 62 us avg, 246 us max | so far 17 s drawing, 11 stalls, 4 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.3 ms, runtime work 62 us avg, 166 us max | so far 18 s drawing, 12 stalls, 4 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.1 ms, runtime work 62 us avg, 264 us max | so far 19 s drawing, 12 stalls, 4 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.1 ms, runtime work 57 us avg, 219 us max | so far 20 s drawing, 12 stalls, 4 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.5 ms, runtime work 59 us avg, 166 us max | so far 21 s drawing, 12 stalls, 4 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.4 ms, runtime work 60 us avg, 327 us max | so far 22 s drawing, 13 stalls, 4 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.6 ms, runtime work 50 us avg, 217 us max | so far 23 s drawing, 13 stalls, 4 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.1 ms, runtime work 56 us avg, 121 us max | so far 24 s drawing, 13 stalls, 4 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.3 ms, runtime work 53 us avg, 265 us max | so far 25 s drawing, 13 stalls, 4 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.0 ms, runtime work 62 us avg, 388 us max | so far 26 s drawing, 13 stalls, 4 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 21.0 ms, runtime work 70 us avg, 863 us max | so far 27 s drawing, 14 stalls, 4 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.2 ms, runtime work 55 us avg, 152 us max | so far 28 s drawing, 14 stalls, 4 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.3 ms, runtime work 57 us avg, 238 us max | so far 29 s drawing, 14 stalls, 4 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.7 ms, runtime work 62 us avg, 256 us max | so far 30 s drawing, 15 stalls, 4 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.1 ms, runtime work 48 us avg, 157 us max | so far 31 s drawing, 16 stalls, 4 over 50 ms, longest 578.4 ms, work max 10652 us
perf: stall 193 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 193 ms
perf: 49 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 193.7 ms, runtime work 56 us avg, 175 us max | so far 32 s drawing, 17 stalls, 5 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.6 ms, runtime work 54 us avg, 296 us max | so far 33 s drawing, 17 stalls, 5 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.5 ms, runtime work 63 us avg, 327 us max | so far 34 s drawing, 18 stalls, 5 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.4 ms, runtime work 58 us avg, 616 us max | so far 35 s drawing, 18 stalls, 5 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.8 ms, runtime work 49 us avg, 338 us max | so far 36 s drawing, 18 stalls, 5 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.6 ms, runtime work 43 us avg, 117 us max | so far 37 s drawing, 19 stalls, 5 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.4 ms, runtime work 48 us avg, 149 us max | so far 38 s drawing, 19 stalls, 5 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 40.5 ms, runtime work 43 us avg, 128 us max | so far 39 s drawing, 20 stalls, 5 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.6 ms, runtime work 48 us avg, 138 us max | so far 40 s drawing, 20 stalls, 5 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.7 ms, runtime work 39 us avg, 94 us max | so far 41 s drawing, 20 stalls, 5 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 58 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 25.5 ms, runtime work 58 us avg, 225 us max | so far 42 s drawing, 23 stalls, 5 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.3 ms, runtime work 55 us avg, 199 us max | so far 43 s drawing, 23 stalls, 5 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.8 ms, runtime work 33 us avg, 109 us max | so far 44 s drawing, 23 stalls, 5 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.7 ms, runtime work 34 us avg, 144 us max | so far 45 s drawing, 23 stalls, 5 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 39 us avg, 113 us max | so far 46 s drawing, 23 stalls, 5 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.2 ms, runtime work 46 us avg, 277 us max | so far 47 s drawing, 23 stalls, 5 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.8 ms, runtime work 35 us avg, 85 us max | so far 48 s drawing, 23 stalls, 5 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.2 ms, runtime work 37 us avg, 92 us max | so far 49 s drawing, 23 stalls, 5 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 26.2 ms, runtime work 50 us avg, 184 us max | so far 50 s drawing, 25 stalls, 5 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 60 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 18.0 ms, runtime work 47 us avg, 99 us max | so far 51 s drawing, 27 stalls, 5 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.4 ms, runtime work 48 us avg, 138 us max | so far 52 s drawing, 27 stalls, 5 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.6 ms, runtime work 48 us avg, 76 us max | so far 53 s drawing, 27 stalls, 5 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.0 ms, runtime work 52 us avg, 270 us max | so far 54 s drawing, 28 stalls, 5 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 60 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 23.8 ms, runtime work 52 us avg, 343 us max | so far 55 s drawing, 30 stalls, 5 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.5 ms, runtime work 45 us avg, 107 us max | so far 56 s drawing, 31 stalls, 5 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.0 ms, runtime work 50 us avg, 166 us max | so far 57 s drawing, 32 stalls, 5 over 50 ms, longest 578.4 ms, work max 10652 us
perf: stall 228 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 228 ms
perf: 49 frames, main thread stalls 5 over 16.7 ms, 1 over 50 ms, longest 228.1 ms, runtime work 53 us avg, 401 us max | so far 58 s drawing, 37 stalls, 6 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 60 frames, main thread stalls 5 over 16.7 ms, 0 over 50 ms, longest 29.9 ms, runtime work 59 us avg, 399 us max | so far 59 s drawing, 42 stalls, 6 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 59 frames, main thread stalls 5 over 16.7 ms, 0 over 50 ms, longest 20.0 ms, runtime work 59 us avg, 275 us max | so far 60 s drawing, 47 stalls, 6 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 61 frames, main thread stalls 10 over 16.7 ms, 0 over 50 ms, longest 22.5 ms, runtime work 62 us avg, 363 us max | so far 61 s drawing, 57 stalls, 6 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 58 frames, main thread stalls 7 over 16.7 ms, 0 over 50 ms, longest 23.7 ms, runtime work 61 us avg, 203 us max | so far 62 s drawing, 64 stalls, 6 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 61 frames, main thread stalls 9 over 16.7 ms, 0 over 50 ms, longest 23.9 ms, runtime work 61 us avg, 401 us max | so far 63 s drawing, 73 stalls, 6 over 50 ms, longest 578.4 ms, work max 10652 us
perf: 59 frames, main thread stalls 5 over 16.7 ms, 0 over 50 ms, longest 23.2 ms, runtime work 56 us avg, 301 us max | so far 64 s drawing, 78 stalls, 6 over 50 ms, longest 578.4 ms, work max 10652 us
## last lines of the app's output
2026-12-30 16:28:57.539 CapybaraWeb[6657:24384] perf: 65 frames, main thread stalls 30 over 16.7 ms, 1 over 50 ms, longest 53.9 ms, runtime work 52 us avg, 137 us max | so far 292 s drawing, 5756 stalls, 164 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:28:58.539 CapybaraWeb[6657:24384] perf: 64 frames, main thread stalls 27 over 16.7 ms, 1 over 50 ms, longest 52.6 ms, runtime work 66 us avg, 948 us max | so far 293 s drawing, 5783 stalls, 165 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:28:59.542 CapybaraWeb[6657:24384] perf: 62 frames, main thread stalls 28 over 16.7 ms, 1 over 50 ms, longest 58.1 ms, runtime work 60 us avg, 270 us max | so far 294 s drawing, 5811 stalls, 166 over 50 ms, longest 578.4 ms, work max 10652 us
I/lx: EGL: 224 frames in 5.0 s (44.4 fps) through Metal, longest gap 123 ms
2026-12-30 16:29:00.589 CapybaraWeb[6657:24384] perf: 67 frames, main thread stalls 27 over 16.7 ms, 4 over 50 ms, longest 66.4 ms, runtime work 50 us avg, 115 us max | so far 295 s drawing, 5838 stalls, 170 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:01.595 CapybaraWeb[6657:24384] perf: 64 frames, main thread stalls 28 over 16.7 ms, 1 over 50 ms, longest 55.4 ms, runtime work 65 us avg, 767 us max | so far 296 s drawing, 5866 stalls, 171 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:02.609 CapybaraWeb[6657:24384] perf: 65 frames, main thread stalls 27 over 16.7 ms, 2 over 50 ms, longest 53.8 ms, runtime work 49 us avg, 91 us max | so far 297 s drawing, 5893 stalls, 173 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:03.619 CapybaraWeb[6657:24384] perf: 65 frames, main thread stalls 27 over 16.7 ms, 1 over 50 ms, longest 52.2 ms, runtime work 56 us avg, 145 us max | so far 298 s drawing, 5920 stalls, 174 over 50 ms, longest 578.4 ms, work max 10652 us
I/lx: EGL: 210 frames in 5.0 s (42.0 fps) through Metal, longest gap 130 ms
2026-12-30 16:29:04.636 CapybaraWeb[6657:24384] perf: 64 frames, main thread stalls 24 over 16.7 ms, 5 over 50 ms, longest 80.5 ms, runtime work 57 us avg, 197 us max | so far 299 s drawing, 5944 stalls, 179 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:05.669 CapybaraWeb[6657:24384] perf: 65 frames, main thread stalls 26 over 16.7 ms, 1 over 50 ms, longest 57.4 ms, runtime work 53 us avg, 129 us max | so far 300 s drawing, 5970 stalls, 180 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:06.692 CapybaraWeb[6657:24384] perf: 66 frames, main thread stalls 24 over 16.7 ms, 6 over 50 ms, longest 68.3 ms, runtime work 55 us avg, 187 us max | so far 301 s drawing, 5994 stalls, 186 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:07.708 CapybaraWeb[6657:24384] perf: 64 frames, main thread stalls 26 over 16.7 ms, 3 over 50 ms, longest 75.3 ms, runtime work 68 us avg, 589 us max | so far 302 s drawing, 6020 stalls, 189 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:08.728 CapybaraWeb[6657:24384] perf: 65 frames, main thread stalls 24 over 16.7 ms, 5 over 50 ms, longest 75.6 ms, runtime work 56 us avg, 140 us max | so far 303 s drawing, 6044 stalls, 194 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:09.746 CapybaraWeb[6657:24384] perf: 63 frames, main thread stalls 26 over 16.7 ms, 6 over 50 ms, longest 66.3 ms, runtime work 55 us avg, 136 us max | so far 304 s drawing, 6070 stalls, 200 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:10.772 CapybaraWeb[6657:24384] perf: 66 frames, main thread stalls 28 over 16.7 ms, 3 over 50 ms, longest 63.6 ms, runtime work 49 us avg, 108 us max | so far 305 s drawing, 6098 stalls, 203 over 50 ms, longest 578.4 ms, work max 10652 us
I/lx: EGL: frame 12000 shown on Metal (1334x750), middle pixel 41,95,121,255
2026-12-30 16:29:11.774 CapybaraWeb[6657:24384] perf: 64 frames, main thread stalls 25 over 16.7 ms, 2 over 50 ms, longest 58.8 ms, runtime work 57 us avg, 148 us max | so far 306 s drawing, 6123 stalls, 205 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:12.789 CapybaraWeb[6657:24384] perf: 65 frames, main thread stalls 29 over 16.7 ms, 2 over 50 ms, longest 55.6 ms, runtime work 52 us avg, 95 us max | so far 307 s drawing, 6152 stalls, 207 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:13.810 CapybaraWeb[6657:24384] perf: 65 frames, main thread stalls 26 over 16.7 ms, 6 over 50 ms, longest 58.6 ms, runtime work 63 us avg, 457 us max | so far 308 s drawing, 6178 stalls, 213 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:14.811 CapybaraWeb[6657:24384] perf: 63 frames, main thread stalls 27 over 16.7 ms, 3 over 50 ms, longest 51.4 ms, runtime work 51 us avg, 125 us max | so far 309 s drawing, 6205 stalls, 216 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:15.829 CapybaraWeb[6657:24384] perf: 65 frames, main thread stalls 26 over 16.7 ms, 3 over 50 ms, longest 54.3 ms, runtime work 54 us avg, 99 us max | so far 310 s drawing, 6231 stalls, 219 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:16.877 CapybaraWeb[6657:24384] perf: 67 frames, main thread stalls 24 over 16.7 ms, 6 over 50 ms, longest 67.8 ms, runtime work 55 us avg, 166 us max | so far 311 s drawing, 6255 stalls, 225 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:17.389 CapybaraWeb[6657:24624] droid-threads: 16 {FMODAudioDevice=1, FinalizerDaemon=1, FinalizerWatchdogDaemon=1, ReferenceQueueDaemon=1, Thread-#=6, UnityChoreographer=1, UnityMain=1, droid-perf-watchdog=1, lab-threads=1, main=1, pool-#-thread-#=1}
2026-12-30 16:29:17.893 CapybaraWeb[6657:24384] perf: 65 frames, main thread stalls 24 over 16.7 ms, 5 over 50 ms, longest 71.5 ms, runtime work 60 us avg, 184 us max | so far 312 s drawing, 6279 stalls, 230 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:18.919 CapybaraWeb[6657:24384] perf: 65 frames, main thread stalls 24 over 16.7 ms, 5 over 50 ms, longest 64.5 ms, runtime work 55 us avg, 173 us max | so far 313 s drawing, 6303 stalls, 235 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:19.945 CapybaraWeb[6657:24384] perf: 65 frames, main thread stalls 25 over 16.7 ms, 6 over 50 ms, longest 62.2 ms, runtime work 57 us avg, 104 us max | so far 314 s drawing, 6328 stalls, 241 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:20.991 CapybaraWeb[6657:24384] perf: 67 frames, main thread stalls 27 over 16.7 ms, 3 over 50 ms, longest 63.8 ms, runtime work 54 us avg, 125 us max | so far 315 s drawing, 6355 stalls, 244 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:22.025 CapybaraWeb[6657:24384] perf: 65 frames, main thread stalls 25 over 16.7 ms, 5 over 50 ms, longest 55.9 ms, runtime work 51 us avg, 89 us max | so far 316 s drawing, 6380 stalls, 249 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:23.031 CapybaraWeb[6657:24384] perf: 64 frames, main thread stalls 25 over 16.7 ms, 3 over 50 ms, longest 52.3 ms, runtime work 49 us avg, 142 us max | so far 317 s drawing, 6405 stalls, 252 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:24.052 CapybaraWeb[6657:24384] perf: 65 frames, main thread stalls 24 over 16.7 ms, 6 over 50 ms, longest 64.8 ms, runtime work 55 us avg, 114 us max | so far 318 s drawing, 6429 stalls, 258 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:25.093 CapybaraWeb[6657:24384] perf: 66 frames, main thread stalls 24 over 16.7 ms, 8 over 50 ms, longest 67.5 ms, runtime work 53 us avg, 92 us max | so far 319 s drawing, 6453 stalls, 266 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:26.094 CapybaraWeb[6657:24384] perf: 63 frames, main thread stalls 23 over 16.7 ms, 6 over 50 ms, longest 62.1 ms, runtime work 54 us avg, 98 us max | so far 320 s drawing, 6476 stalls, 272 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:27.129 CapybaraWeb[6657:24384] perf: 67 frames, main thread stalls 22 over 16.7 ms, 7 over 50 ms, longest 62.7 ms, runtime work 66 us avg, 210 us max | so far 321 s drawing, 6498 stalls, 279 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:28.141 CapybaraWeb[6657:24384] perf: 64 frames, main thread stalls 21 over 16.7 ms, 8 over 50 ms, longest 99.5 ms, runtime work 61 us avg, 189 us max | so far 322 s drawing, 6519 stalls, 287 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:29.189 CapybaraWeb[6657:24384] perf: 67 frames, main thread stalls 25 over 16.7 ms, 6 over 50 ms, longest 68.8 ms, runtime work 53 us avg, 132 us max | so far 323 s drawing, 6544 stalls, 293 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:30.212 CapybaraWeb[6657:24384] perf: 65 frames, main thread stalls 22 over 16.7 ms, 8 over 50 ms, longest 73.8 ms, runtime work 53 us avg, 110 us max | so far 324 s drawing, 6566 stalls, 301 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:31.257 CapybaraWeb[6657:24384] perf: 66 frames, main thread stalls 23 over 16.7 ms, 7 over 50 ms, longest 62.1 ms, runtime work 56 us avg, 138 us max | so far 325 s drawing, 6589 stalls, 308 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:32.551 CapybaraWeb[6657:24384] perf: 66 frames, main thread stalls 23 over 16.7 ms, 6 over 50 ms, longest 307.7 ms, runtime work 67 us avg, 712 us max | so far 326 s drawing, 6612 stalls, 314 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:33.604 CapybaraWeb[6657:24384] perf: 66 frames, main thread stalls 23 over 16.7 ms, 10 over 50 ms, longest 67.9 ms, runtime work 58 us avg, 165 us max | so far 327 s drawing, 6635 stalls, 324 over 50 ms, longest 578.4 ms, work max 10652 us
## app's system log (last lines, full in sim-applog.log)
2026-12-30 16:29:09.746 Df CapybaraWeb[6657:5f40] perf: 63 frames, main thread stalls 26 over 16.7 ms, 6 over 50 ms, longest 66.3 ms, runtime work 55 us avg, 136 us max | so far 304 s drawing, 6070 stalls, 200 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:10.772 Df CapybaraWeb[6657:5f40] perf: 66 frames, main thread stalls 28 over 16.7 ms, 3 over 50 ms, longest 63.6 ms, runtime work 49 us avg, 108 us max | so far 305 s drawing, 6098 stalls, 203 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:11.774 Df CapybaraWeb[6657:5f40] perf: 64 frames, main thread stalls 25 over 16.7 ms, 2 over 50 ms, longest 58.8 ms, runtime work 57 us avg, 148 us max | so far 306 s drawing, 6123 stalls, 205 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:12.788 Df CapybaraWeb[6657:5f40] perf: 65 frames, main thread stalls 29 over 16.7 ms, 2 over 50 ms, longest 55.6 ms, runtime work 52 us avg, 95 us max | so far 307 s drawing, 6152 stalls, 207 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:13.810 Df CapybaraWeb[6657:5f40] perf: 65 frames, main thread stalls 26 over 16.7 ms, 6 over 50 ms, longest 58.6 ms, runtime work 63 us avg, 457 us max | so far 308 s drawing, 6178 stalls, 213 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:14.811 Df CapybaraWeb[6657:5f40] perf: 63 frames, main thread stalls 27 over 16.7 ms, 3 over 50 ms, longest 51.4 ms, runtime work 51 us avg, 125 us max | so far 309 s drawing, 6205 stalls, 216 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:15.829 Df CapybaraWeb[6657:5f40] perf: 65 frames, main thread stalls 26 over 16.7 ms, 3 over 50 ms, longest 54.3 ms, runtime work 54 us avg, 99 us max | so far 310 s drawing, 6231 stalls, 219 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:16.877 Df CapybaraWeb[6657:5f40] perf: 67 frames, main thread stalls 24 over 16.7 ms, 6 over 50 ms, longest 67.8 ms, runtime work 55 us avg, 166 us max | so far 311 s drawing, 6255 stalls, 225 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:17.389 Df CapybaraWeb[6657:6030] droid-threads: 16 {FMODAudioDevice=1, FinalizerDaemon=1, FinalizerWatchdogDaemon=1, ReferenceQueueDaemon=1, Thread-#=6, UnityChoreographer=1, UnityMain=1, droid-perf-watchdog=1, lab-threads=1, main=1, pool-#-thread-#=1}
2026-12-30 16:29:17.893 Df CapybaraWeb[6657:5f40] perf: 65 frames, main thread stalls 24 over 16.7 ms, 5 over 50 ms, longest 71.5 ms, runtime work 60 us avg, 184 us max | so far 312 s drawing, 6279 stalls, 230 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:18.919 Df CapybaraWeb[6657:5f40] perf: 65 frames, main thread stalls 24 over 16.7 ms, 5 over 50 ms, longest 64.5 ms, runtime work 55 us avg, 173 us max | so far 313 s drawing, 6303 stalls, 235 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:19.945 Df CapybaraWeb[6657:5f40] perf: 65 frames, main thread stalls 25 over 16.7 ms, 6 over 50 ms, longest 62.2 ms, runtime work 57 us avg, 104 us max | so far 314 s drawing, 6328 stalls, 241 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:20.991 Df CapybaraWeb[6657:5f40] perf: 67 frames, main thread stalls 27 over 16.7 ms, 3 over 50 ms, longest 63.8 ms, runtime work 54 us avg, 125 us max | so far 315 s drawing, 6355 stalls, 244 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:22.025 Df CapybaraWeb[6657:5f40] perf: 65 frames, main thread stalls 25 over 16.7 ms, 5 over 50 ms, longest 55.9 ms, runtime work 51 us avg, 89 us max | so far 316 s drawing, 6380 stalls, 249 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:23.031 Df CapybaraWeb[6657:5f40] perf: 64 frames, main thread stalls 25 over 16.7 ms, 3 over 50 ms, longest 52.3 ms, runtime work 49 us avg, 142 us max | so far 317 s drawing, 6405 stalls, 252 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:24.052 Df CapybaraWeb[6657:5f40] perf: 65 frames, main thread stalls 24 over 16.7 ms, 6 over 50 ms, longest 64.8 ms, runtime work 55 us avg, 114 us max | so far 318 s drawing, 6429 stalls, 258 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:25.093 Df CapybaraWeb[6657:5f40] perf: 66 frames, main thread stalls 24 over 16.7 ms, 8 over 50 ms, longest 67.5 ms, runtime work 53 us avg, 92 us max | so far 319 s drawing, 6453 stalls, 266 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:26.094 Df CapybaraWeb[6657:5f40] perf: 63 frames, main thread stalls 23 over 16.7 ms, 6 over 50 ms, longest 62.1 ms, runtime work 54 us avg, 98 us max | so far 320 s drawing, 6476 stalls, 272 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:27.129 Df CapybaraWeb[6657:5f40] perf: 67 frames, main thread stalls 22 over 16.7 ms, 7 over 50 ms, longest 62.7 ms, runtime work 66 us avg, 210 us max | so far 321 s drawing, 6498 stalls, 279 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:28.141 Df CapybaraWeb[6657:5f40] perf: 64 frames, main thread stalls 21 over 16.7 ms, 8 over 50 ms, longest 99.5 ms, runtime work 61 us avg, 189 us max | so far 322 s drawing, 6519 stalls, 287 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:29.189 Df CapybaraWeb[6657:5f40] perf: 67 frames, main thread stalls 25 over 16.7 ms, 6 over 50 ms, longest 68.8 ms, runtime work 53 us avg, 132 us max | so far 323 s drawing, 6544 stalls, 293 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:30.212 Df CapybaraWeb[6657:5f40] perf: 65 frames, main thread stalls 22 over 16.7 ms, 8 over 50 ms, longest 73.8 ms, runtime work 53 us avg, 110 us max | so far 324 s drawing, 6566 stalls, 301 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:31.257 Df CapybaraWeb[6657:5f40] perf: 66 frames, main thread stalls 23 over 16.7 ms, 7 over 50 ms, longest 62.1 ms, runtime work 56 us avg, 138 us max | so far 325 s drawing, 6589 stalls, 308 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:32.551 Df CapybaraWeb[6657:5f40] perf: 66 frames, main thread stalls 23 over 16.7 ms, 6 over 50 ms, longest 307.7 ms, runtime work 67 us avg, 712 us max | so far 326 s drawing, 6612 stalls, 314 over 50 ms, longest 578.4 ms, work max 10652 us
2026-12-30 16:29:33.604 Df CapybaraWeb[6657:5f40] perf: 66 frames, main thread stalls 23 over 16.7 ms, 10 over 50 ms, longest 67.9 ms, runtime work 58 us avg, 165 us max | so far 327 s drawing, 6635 stalls, 324 over 50 ms, longest 578.4 ms, work max 10652 us
## where the time went
+0s start
+253s simulator booted by prep.sh
+261s signed
+266s booted, home screen up
+284s installed
+290s launched
+390s watched 45s
+391s input tool ready
+615s steps done
+708s recording turned into GIF and contact sheet
+715s logs read, done
### prep.sh (background, from job start)
[+3s] AXe ready: v2.4.1
[+13s] Pillow ready
[+26s] frames.swift compiled
[+29s] fps.swift compiled
[+55s] simulator 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F: booting
[+268s] simulator booted
[+268s] all ready
