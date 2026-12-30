SUMMARY: FAIL. launched, NOT running, crash reports 0, steps 4 ok / 1 failed, expects 1 passed / 0 failed

app: com.duckyisc00l.capybaraadventure (CapybaraAdventure)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.capybaraadventure: 3693
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 874x402 points (steps may give X and Y in points or as 50%)
landscape: the screen was measured sideways already (874x402 points), taps go as they are
area app: 750x382 points at 62,0
shot 0-start
tap 69% 80%
shot 1-after-play
tap 50% 50%
tap 50% 50%
tap 50% 50%
shot 2-jumping
moving: PASS (96.6% of the picture changed in 3 s)
the app is gone (before: wait 5)
the steps from "wait 5" on are skipped
after the steps: NOT running
fps: no motion seen (378 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
## input errors (last lines)
Error: Simulator Accessibility preparation deadline expired after automation mode
✓ Tap at (579.0, 305.0) completed successfully
✓ Tap at (437.0, 191.0) completed successfully
✓ Tap at (437.0, 191.0) completed successfully
✓ Tap at (437.0, 191.0) completed successfully
RESULT: NOT running after 30s (crashed or quit)
memory over 4 min: 496 MB at the end, peak 554 MB (too short a run to see a trend)
how it ended: 2026-12-30 06:32:21.054 Df runningboardd[1515:660f] [com.apple.runningboard:ttl] [app<com.duckyisc00l.capybaraadventure((null))>:3693] termination reported by launchd (2, 6, 6)
how it ended: 2026-12-30 06:32:21.074 Df SpringBoard[1512:1fd1] [com.apple.SpringBoard:Workspace] Process exited: <FBApplicationProcess: 0x1183cfa80; app<com.duckyisc00l.capybaraadventure>:3693(v1ED6)> -> <RBSProcessExitContext| specific, status:<RBSProcessExitStatus| domain:signal(2) code:SIGABRT(6)>>
## first distinct errors (app output, then system log)
sim-console.log:3: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:4: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:56: lx-jni: Java exception seen by native code: java.io.FileNotFoundException: /Users/runner/Library/Developer/CoreSimulator/Devices/F852F897-E237-4900-A00E-504F5C61EED1/data/Containers/Data/Application/A3857686-B8D5-49F5-8781-7A7E0D759009/Documents/droid-data/external/Android/obb/com.Revenko.org.CapybaraAdventure/main.10.com.Revenko.org.CapybaraAdventure.obb: open failed: ENOENT (No such file or dire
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
sim-console.log:294: droid-missing: android.net.ConnectivityManager.getBackgroundDataSetting()   [x2 similar]
sim-console.log:302: droid-missing: android.webkit.WebSettings.setLightTouchEnabled()   [x2 similar]
sim-console.log:468: E/UnityAds: com.unity3d.services.core.configuration.InitializeThread$InitializeStateCreate.execute() (line:-1) :: Unity Ads WebApp creation failed   [x2 similar]
sim-console.log:469: E/UnityAds: com.unity3d.services.core.configuration.InitializeThread$InitializeStateError.execute() (line:-1) :: Unity Ads init: halting init in create_webview_timeout: Unity Ads WebApp creation failed   [x2 similar]
sim-console.log:470: E/UnityAds: com.unity3d.services.core.configuration.InitializationNotificationCenter.triggerOnSdkInitializationFailed() (line:-1) :: SDK Failed to Initialize due to Unity Ads failed to initialize due to internal error   [x2 similar]
sim-console.log:471: I/Unity: Initialization Error: INTERNAL_ERROR - Unity Ads failed to initialize due to internal error
sim-console.log:529: objc[3693]: Class UIAccessibilityLoaderWebShared is implemented in both /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.SoQfmY/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x15b8d4310) and /private/var/run/com.apple.security.cryptex
sim-console.log:683: I/Unity: Ad's load error: INITIALIZE_FAILED - [UnityAds] SDK Initialization Failed   [x1089 similar]
sim-console.log:1221: I/Unity: Ad's load error: TIMEOUT - [UnityAds] Timeout while loading Rewarded_Android
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x43 similar]
sim-applog.log:4: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:7: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x17 similar]
... and 98 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 5 s, process start to main() 5.9 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first frame 12074 ms after launch, 930 ms after main()
perf: startup (ms after main): app delegate 68, didFinishLaunching 185, native libraries 254, droid start 427, Application made 428, providers 428, Application.onCreate 551, window 564, UnityPlayerActivity resumed 905, UnityPlayerActivity.onCreate 913, first frame 930
perf: stall 190 ms = app code (taps, posts) 113 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 87 ms (7 views), other 0 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 241 ms (background, from main())
perf: stall 62 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 62 ms
perf: 9 frames, main thread stalls 4 over 16.7 ms, 2 over 50 ms, longest 190.6 ms, runtime work 109 us avg, 734 us max | so far 1 s drawing, 4 stalls, 2 over 50 ms, longest 190.6 ms, work max 734 us
perf: audio session ready in 730 ms (off the main thread)
perf: text input warmed in 65 ms
perf: stall 71 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 71 ms
perf: warmed fallback fonts in 2063 ms (background), each ms: 1252 138 44 21 16 75 0 10 4 21 6 4 3 4 5 4 1 0
perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
perf: startup at 15 s (ms after main): app delegate 68, didFinishLaunching 185, native libraries 254, droid start 427, Application made 428, providers 428, Application.onCreate 551, window 564, UnityPlayerActivity resumed 905, UnityPlayerActivity.onCreate 913, text input warmed 5645
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 39 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.6 ms, runtime work 386 us avg, 10872 us max | so far 2 s drawing, 12 stalls, 4 over 50 ms, longest 190.6 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 68 us avg, 206 us max | so far 3 s drawing, 12 stalls, 4 over 50 ms, longest 190.6 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 83 us avg, 292 us max | so far 4 s drawing, 12 stalls, 4 over 50 ms, longest 190.6 ms, work max 10872 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 26.1 ms, runtime work 83 us avg, 283 us max | so far 5 s drawing, 13 stalls, 4 over 50 ms, longest 190.6 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.2 ms, runtime work 83 us avg, 579 us max | so far 6 s drawing, 13 stalls, 4 over 50 ms, longest 190.6 ms, work max 10872 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 73 us avg, 207 us max | so far 7 s drawing, 13 stalls, 4 over 50 ms, longest 190.6 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 77 us avg, 224 us max | so far 8 s drawing, 13 stalls, 4 over 50 ms, longest 190.6 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 73 us avg, 195 us max | so far 9 s drawing, 13 stalls, 4 over 50 ms, longest 190.6 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 118 us avg, 1745 us max | so far 10 s drawing, 13 stalls, 4 over 50 ms, longest 190.6 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.1 ms, runtime work 76 us avg, 157 us max | so far 11 s drawing, 13 stalls, 4 over 50 ms, longest 190.6 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.5 ms, runtime work 92 us avg, 1293 us max | so far 12 s drawing, 13 stalls, 4 over 50 ms, longest 190.6 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 76 us avg, 172 us max | so far 13 s drawing, 13 stalls, 4 over 50 ms, longest 190.6 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 79 us avg, 458 us max | so far 14 s drawing, 13 stalls, 4 over 50 ms, longest 190.6 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.8 ms, runtime work 76 us avg, 206 us max | so far 15 s drawing, 13 stalls, 4 over 50 ms, longest 190.6 ms, work max 10872 us
perf: stall 938 ms = app code (taps, posts) 888 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
perf: 14 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 938.5 ms, runtime work 76 us avg, 176 us max | so far 16 s drawing, 14 stalls, 5 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.1 ms, runtime work 75 us avg, 157 us max | so far 17 s drawing, 15 stalls, 5 over 50 ms, longest 938.5 ms, work max 10872 us
perf: stall 152 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 152 ms
perf: 51 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 152.5 ms, runtime work 84 us avg, 243 us max | so far 18 s drawing, 17 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 54 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 44.8 ms, runtime work 77 us avg, 296 us max | so far 19 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 75 us avg, 167 us max | so far 20 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 69 us avg, 194 us max | so far 21 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.6 ms, runtime work 69 us avg, 231 us max | so far 22 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.0 ms, runtime work 77 us avg, 180 us max | so far 23 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 67 us avg, 157 us max | so far 24 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 85 us avg, 250 us max | so far 25 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.4 ms, runtime work 81 us avg, 199 us max | so far 26 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 96 us avg, 810 us max | so far 27 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 79 us avg, 198 us max | so far 28 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 81 us avg, 289 us max | so far 29 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.5 ms, runtime work 70 us avg, 160 us max | so far 30 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 79 us avg, 185 us max | so far 31 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 72 us avg, 155 us max | so far 32 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 74 us avg, 151 us max | so far 33 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 76 us avg, 177 us max | so far 34 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 66 us avg, 163 us max | so far 35 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 85 us avg, 254 us max | so far 36 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 77 us avg, 165 us max | so far 37 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 71 us avg, 143 us max | so far 38 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 73 us avg, 133 us max | so far 39 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 72 us avg, 155 us max | so far 40 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.2 ms, runtime work 73 us avg, 163 us max | so far 41 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.8 ms, runtime work 67 us avg, 144 us max | so far 42 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 71 us avg, 166 us max | so far 43 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 68 us avg, 265 us max | so far 44 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 68 us avg, 189 us max | so far 45 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 67 us avg, 171 us max | so far 46 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 74 us avg, 158 us max | so far 47 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 83 us avg, 147 us max | so far 48 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 72 us avg, 152 us max | so far 49 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 75 us avg, 225 us max | so far 50 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 75 us avg, 575 us max | so far 51 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 74 us avg, 155 us max | so far 52 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 76 us avg, 189 us max | so far 53 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 70 us avg, 114 us max | so far 54 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 73 us avg, 220 us max | so far 55 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 75 us avg, 214 us max | so far 56 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 64 us avg, 176 us max | so far 57 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 74 us avg, 132 us max | so far 58 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 86 us avg, 260 us max | so far 59 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.3 ms, runtime work 83 us avg, 212 us max | so far 60 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 74 us avg, 138 us max | so far 61 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 74 us avg, 175 us max | so far 62 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 77 us avg, 165 us max | so far 63 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 67 us avg, 151 us max | so far 64 s drawing, 19 stalls, 6 over 50 ms, longest 938.5 ms, work max 10872 us
## last lines of the app's output
I/Unity: Ad's load error: INITIALIZE_FAILED - [UnityAds] SDK Initialization Failed

I/Unity: Ad's load error: INITIALIZE_FAILED - [UnityAds] SDK Initialization Failed

I/Unity: Ad's load error: INITIALIZE_FAILED - [UnityAds] SDK Initialization Failed

I/Unity: Ad's load error: INITIALIZE_FAILED - [UnityAds] SDK Initialization Failed

I/Unity: Ad's load error: INITIALIZE_FAILED - [UnityAds] SDK Initialization Failed

I/Unity: Ad's load error: INITIALIZE_FAILED - [UnityAds] SDK Initialization Failed

I/Unity: Ad's load error: INITIALIZE_FAILED - [UnityAds] SDK Initialization Failed

I/Unity: Ad's load error: INITIALIZE_FAILED - [UnityAds] SDK Initialization Failed

I/Unity: Ad's load error: INITIALIZE_FAILED - [UnityAds] SDK Initialization Failed

I/Unity: Ad's load error: INITIALIZE_FAILED - [UnityAds] SDK Initialization Failed

I/Unity: Ad's load error: INITIALIZE_FAILED - [UnityAds] SDK Initialization Failed

I/Unity: Ad's load error: INITIALIZE_FAILED - [UnityAds] SDK Initialization Failed

I/Unity: Ad's load error: INITIALIZE_FAILED - [UnityAds] SDK Initialization Failed

I/Unity: Ad's load error: INITIALIZE_FAILED - [UnityAds] SDK Initialization Failed

I/Unity: Ad's load error: INITIALIZE_FAILED - [UnityAds] SDK Initialization Failed

I/Unity: Ad's load error: INITIALIZE_FAILED - [UnityAds] SDK Initialization Failed

I/Unity: Ad's load error: INITIALIZE_FAILED - [UnityAds] SDK Initialization Failed

I/Unity: Ad's load error: INITIALIZE_FAILED - [UnityAds] SDK Initialization Failed

I/Unity: Ad's load error: INITIALIZE_FAILED - [UnityAds] SDK Initialization Failed

Too many threads
lx: abort() was called
## app's system log (last lines, full in sim-applog.log)
2026-12-30 06:32:00.931 Df CapybaraAdventure[3693:4317] perf: tap to frame 13.9 ms (#ffffffff)
2026-12-30 06:32:01.695 Df CapybaraAdventure[3693:4317] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.0 ms, runtime work 88 us avg, 732 us max | so far 268 s drawing, 62 stalls, 15 over 50 ms, longest 938.5 ms, work max 10872 us
2026-12-30 06:32:02.696 Df CapybaraAdventure[3693:4317] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 86 us avg, 199 us max | so far 269 s drawing, 62 stalls, 15 over 50 ms, longest 938.5 ms, work max 10872 us
2026-12-30 06:32:03.700 Df CapybaraAdventure[3693:4317] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.3 ms, runtime work 73 us avg, 251 us max | so far 270 s drawing, 62 stalls, 15 over 50 ms, longest 938.5 ms, work max 10872 us
2026-12-30 06:32:04.700 Df CapybaraAdventure[3693:4317] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.2 ms, runtime work 70 us avg, 162 us max | so far 271 s drawing, 62 stalls, 15 over 50 ms, longest 938.5 ms, work max 10872 us
2026-12-30 06:32:05.704 Df CapybaraAdventure[3693:4317] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.6 ms, runtime work 81 us avg, 218 us max | so far 272 s drawing, 62 stalls, 15 over 50 ms, longest 938.5 ms, work max 10872 us
2026-12-30 06:32:06.685 E  CapybaraAdventure[3693:499f] [com.apple.coreaudio:AMCP] <compose failure [shared UUID]>
2026-12-30 06:32:06.708 Df CapybaraAdventure[3693:4317] perf: 57 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 27.3 ms, runtime work 101 us avg, 244 us max | so far 273 s drawing, 64 stalls, 15 over 50 ms, longest 938.5 ms, work max 10872 us
2026-12-30 06:32:07.710 Df CapybaraAdventure[3693:4317] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 109 us avg, 1108 us max | so far 274 s drawing, 64 stalls, 15 over 50 ms, longest 938.5 ms, work max 10872 us
2026-12-30 06:32:08.712 Df CapybaraAdventure[3693:4317] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 81 us avg, 170 us max | so far 275 s drawing, 64 stalls, 15 over 50 ms, longest 938.5 ms, work max 10872 us
2026-12-30 06:32:09.713 Df CapybaraAdventure[3693:4317] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 23.5 ms, runtime work 81 us avg, 215 us max | so far 276 s drawing, 65 stalls, 15 over 50 ms, longest 938.5 ms, work max 10872 us
2026-12-30 06:32:10.714 Df CapybaraAdventure[3693:4317] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 93 us avg, 235 us max | so far 277 s drawing, 65 stalls, 15 over 50 ms, longest 938.5 ms, work max 10872 us
2026-12-30 06:32:11.283 Df CapybaraAdventure[3693:4317] perf: stall 102 ms = app code (taps, posts) 99 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 3 ms
2026-12-30 06:32:11.715 Df CapybaraAdventure[3693:4317] perf: 54 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 102.8 ms, runtime work 99 us avg, 814 us max | so far 278 s drawing, 66 stalls, 16 over 50 ms, longest 938.5 ms, work max 10872 us
2026-12-30 06:32:12.715 Df CapybaraAdventure[3693:4317] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.8 ms, runtime work 93 us avg, 326 us max | so far 279 s drawing, 67 stalls, 16 over 50 ms, longest 938.5 ms, work max 10872 us
2026-12-30 06:32:12.958 E  CapybaraAdventure[3693:49a2] [com.apple.coreaudio:AMCP] <compose failure [shared UUID]>
2026-12-30 06:32:13.720 Df CapybaraAdventure[3693:4317] perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 41.5 ms, runtime work 90 us avg, 317 us max | so far 280 s drawing, 68 stalls, 16 over 50 ms, longest 938.5 ms, work max 10872 us
2026-12-30 06:32:14.722 Df CapybaraAdventure[3693:4317] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 84 us avg, 255 us max | so far 281 s drawing, 68 stalls, 16 over 50 ms, longest 938.5 ms, work max 10872 us
2026-12-30 06:32:15.725 Df CapybaraAdventure[3693:4317] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.9 ms, runtime work 137 us avg, 1809 us max | so far 282 s drawing, 69 stalls, 16 over 50 ms, longest 938.5 ms, work max 10872 us
2026-12-30 06:32:16.480 Df CapybaraAdventure[3693:4317] perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
2026-12-30 06:32:16.511 E  CapybaraAdventure[3693:49a2] [com.apple.coreaudio:AMCP] <compose failure [shared UUID]>
2026-12-30 06:32:16.727 Df CapybaraAdventure[3693:4317] perf: 56 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 56.9 ms, runtime work 293 us avg, 10375 us max | so far 283 s drawing, 70 stalls, 17 over 50 ms, longest 938.5 ms, work max 10872 us
2026-12-30 06:32:17.729 Df CapybaraAdventure[3693:4317] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.4 ms, runtime work 206 us avg, 6713 us max | so far 284 s drawing, 70 stalls, 17 over 50 ms, longest 938.5 ms, work max 10872 us
2026-12-30 06:32:18.734 Df CapybaraAdventure[3693:4317] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 25.2 ms, runtime work 111 us avg, 437 us max | so far 285 s drawing, 71 stalls, 17 over 50 ms, longest 938.5 ms, work max 10872 us
2026-12-30 06:32:19.738 Df CapybaraAdventure[3693:4317] perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 31.6 ms, runtime work 129 us avg, 1541 us max | so far 286 s drawing, 72 stalls, 17 over 50 ms, longest 938.5 ms, work max 10872 us
## where the time went
+0s start
+3s simulator booted by prep.sh
+5s signed
+18s booted, home screen up
+111s installed
+121s launched
+250s watched 30s
+251s input tool ready
+462s steps done
+749s recording turned into GIF and contact sheet
+892s logs read, done
### prep.sh (background, from job start)
[+6s] AXe ready: v2.4.1
[+6s] simulator F852F897-E237-4900-A00E-504F5C61EED1: booting
[+177s] Pillow ready
[+180s] simulator booted
[+308s] frames.swift compile failed (run.sh uses 'swift' instead)
[+429s] fps.swift compiled
[+429s] all ready
