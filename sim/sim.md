SUMMARY: FAIL. launched, still running, crash reports 0, steps 3 ok / 0 failed, expects 0 passed / 1 failed

app: com.duckyisc00l.jumpballl (JumpBallL)
simulator: iPhone Duo 76F23A9A-4125-41F1-BB30-303F85A79E46
Mach-O 64-bit executable arm64
com.duckyisc00l.jumpballl: 15438
launched (try 1)
## input steps
input tool: axe v2.3.0
screen: 375x667 points (steps may give X and Y in points or as 50%)
area app: 375x631 points at 0,16
tap 50% 61%
tap 50% 45%
tap 50% 45%
moving: FAIL (0% of the picture changed in 3 s: it stands still)
after the steps: still running
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:117: lx: dlsym glFramebufferTexture3D: not found
sim-console.log:118: lx: dlsym glGetTexLevelParameterfv: not found
sim-console.log:119: lx: dlsym glGetTexLevelParameteriv: not found
sim-console.log:120: lx: dlsym glTexImage2DMultisample: not found
sim-console.log:121: lx: dlsym glFramebufferTexture: not found
sim-console.log:122: lx: dlsym glProgramUniform1fv: not found   [x4 similar]
sim-console.log:123: lx: dlsym glProgramUniform1iv: not found   [x4 similar]
sim-console.log:130: lx: dlsym glProgramUniformMatrix2fv: not found   [x3 similar]
sim-console.log:133: lx: dlsym glProgramUniformMatrix2x3fv: not found   [x6 similar]
sim-console.log:139: lx: dlsym glProgramUniform1uiv: not found   [x2 similar]
sim-console.log:156: droid-missing: android.media.AudioManager.startBluetoothSco()   [x2 similar]
sim-console.log:163: objc[15438]: Class UIAccessibilityLoaderWebShared is implemented in both /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.91016.19.KBSVFn/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x114d68310) and /private/var/run/com.apple.security.cryp
sim-console.log:177: droid-ads: interstitial failed: Google's iPhone ads kit isn't in this build   [x2 similar]
sim-console.log:180: droid-ads: rewarded failed: Google's iPhone ads kit isn't in this build   [x2 similar]
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x12 similar]
sim-applog.log:4: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:7: (AD07748C-2278-31F0-8477-83CBF21E3292) <compose failure [shared UUID]>   [x5 similar]
sim-applog.log:9: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:12: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x6 similar]
sim-applog.log:13: [com.apple.runningboard:process] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:20: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:21: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:25: [com.apple.FrontBoard:SceneExtension] <compose failure [shared UUID]>   [x46 similar]
... and 48 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: first frame 7525 ms after launch, 1062 ms after main()
perf: stall 99 ms = app code (taps, posts) 20 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 45 ms (7 views), other 33 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 343 ms (background, from main())
perf: stall 110 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 110 ms
perf: stall 78 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 78 ms
perf: 5 frames, main thread stalls 7 over 16.7 ms, 3 over 50 ms, longest 110.5 ms, runtime work 558 us avg, 2148 us max | so far 1 s drawing, 7 stalls, 3 over 50 ms, longest 110.5 ms, work max 2148 us
perf: audio session ready in 408 ms (off the main thread)
perf: text input warmed in 260 ms
perf: stall 276 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 276 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 59 ms
perf: stall 63 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 63 ms
perf: warmed fallback fonts in 1004 ms (background), each ms: 326 103 9 7 14 34 0 11 17 12 1 1 4 1 8 1 0 0
perf: 18 frames, main thread stalls 3 over 16.7 ms, 2 over 50 ms, longest 63.1 ms, runtime work 104 us avg, 244 us max | so far 2 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2148 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.1 ms, runtime work 76 us avg, 234 us max | so far 3 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2148 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.2 ms, runtime work 78 us avg, 201 us max | so far 4 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2148 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 70 us avg, 142 us max | so far 5 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2148 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 67 us avg, 206 us max | so far 6 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2148 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 97 us avg, 2372 us max | so far 7 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2372 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 63 us avg, 120 us max | so far 8 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2372 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.5 ms, runtime work 109 us avg, 2830 us max | so far 9 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 80 us avg, 208 us max | so far 10 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 66 us avg, 141 us max | so far 11 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 56 us avg, 113 us max | so far 12 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 62 us avg, 116 us max | so far 13 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 64 us avg, 186 us max | so far 14 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 74 us avg, 228 us max | so far 15 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 59 us avg, 185 us max | so far 16 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 64 us avg, 137 us max | so far 17 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 66 us avg, 167 us max | so far 18 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 69 us avg, 148 us max | so far 19 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 60 us avg, 150 us max | so far 20 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 63 us avg, 123 us max | so far 21 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.4 ms, runtime work 75 us avg, 1152 us max | so far 22 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 68 us avg, 221 us max | so far 23 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.2 ms, runtime work 61 us avg, 123 us max | so far 24 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 59 us avg, 125 us max | so far 25 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 60 us avg, 152 us max | so far 26 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 115 us avg, 1094 us max | so far 27 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 79 us avg, 349 us max | so far 28 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 72 us avg, 342 us max | so far 29 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 73 us avg, 181 us max | so far 30 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 70 us avg, 134 us max | so far 31 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 68 us avg, 156 us max | so far 32 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.0 ms, runtime work 76 us avg, 227 us max | so far 33 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 73 us avg, 162 us max | so far 34 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 91 us avg, 340 us max | so far 35 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.6 ms, runtime work 116 us avg, 2550 us max | so far 36 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 79 us avg, 142 us max | so far 37 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 78 us avg, 241 us max | so far 38 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.8 ms, runtime work 94 us avg, 1383 us max | so far 39 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 104 us avg, 1327 us max | so far 40 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 72 us avg, 184 us max | so far 41 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 75 us avg, 167 us max | so far 42 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 80 us avg, 231 us max | so far 43 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 71 us avg, 178 us max | so far 44 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 97 us avg, 1215 us max | so far 45 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 88 us avg, 320 us max | so far 46 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 68 us avg, 161 us max | so far 47 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.8 ms, runtime work 117 us avg, 1173 us max | so far 48 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 67 us avg, 159 us max | so far 49 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 78 us avg, 445 us max | so far 50 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.9 ms, runtime work 108 us avg, 2717 us max | so far 51 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.4 ms, runtime work 72 us avg, 143 us max | so far 52 s drawing, 13 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.0 ms, runtime work 66 us avg, 137 us max | so far 53 s drawing, 14 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 62 us avg, 108 us max | so far 54 s drawing, 14 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 64 us avg, 228 us max | so far 55 s drawing, 14 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 75 us avg, 521 us max | so far 56 s drawing, 14 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 62 us avg, 167 us max | so far 57 s drawing, 14 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.8 ms, runtime work 68 us avg, 122 us max | so far 58 s drawing, 14 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 61 us avg, 141 us max | so far 59 s drawing, 14 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 61 us avg, 128 us max | so far 60 s drawing, 14 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 73 us avg, 304 us max | so far 61 s drawing, 14 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 74 us avg, 155 us max | so far 62 s drawing, 14 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 106 us avg, 1180 us max | so far 63 s drawing, 14 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 74 us avg, 197 us max | so far 64 s drawing, 14 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.7 ms, runtime work 78 us avg, 225 us max | so far 65 s drawing, 14 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 64 us avg, 155 us max | so far 66 s drawing, 14 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
## last lines of the app's output
2026-12-24 23:02:53.020 JumpBallL[15438:49514] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 67 us avg, 294 us max | so far 79 s drawing, 15 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
2026-12-24 23:02:54.024 JumpBallL[15438:49514] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 79 us avg, 879 us max | so far 80 s drawing, 15 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
2026-12-24 23:02:55.029 JumpBallL[15438:49514] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.5 ms, runtime work 85 us avg, 1171 us max | so far 81 s drawing, 15 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
2026-12-24 23:02:56.032 JumpBallL[15438:49514] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.2 ms, runtime work 63 us avg, 127 us max | so far 82 s drawing, 16 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
2026-12-24 23:02:57.032 JumpBallL[15438:49514] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 60 us avg, 138 us max | so far 83 s drawing, 16 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
2026-12-24 23:02:58.034 JumpBallL[15438:49514] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.8 ms, runtime work 69 us avg, 199 us max | so far 84 s drawing, 16 stalls, 6 over 50 ms, longest 110.5 ms, work max 2830 us
I/lx-jni: native first called: nativeInjectEvent(Landroid/view/InputEvent;)Z
2026-12-24 23:02:59.018 JumpBallL[15438:49514] perf: touch on com.unity3d.player.UnityPlayer, which took it
2026-12-24 23:02:59.020 JumpBallL[15438:49514] perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 50 ms
2026-12-24 23:02:59.035 JumpBallL[15438:49514] perf: 56 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 50.8 ms, runtime work 76 us avg, 192 us max | so far 85 s drawing, 17 stalls, 7 over 50 ms, longest 110.5 ms, work max 2830 us
2026-12-24 23:02:59.041 JumpBallL[15438:49514] perf: tap to frame 17.4 ms (#ffffffff)
2026-12-24 23:03:00.036 JumpBallL[15438:49514] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 123 us avg, 1821 us max | so far 86 s drawing, 17 stalls, 7 over 50 ms, longest 110.5 ms, work max 2830 us
2026-12-24 23:03:01.036 JumpBallL[15438:49514] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.5 ms, runtime work 87 us avg, 337 us max | so far 87 s drawing, 18 stalls, 7 over 50 ms, longest 110.5 ms, work max 2830 us
2026-12-24 23:03:02.039 JumpBallL[15438:49514] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 63 us avg, 142 us max | so far 88 s drawing, 18 stalls, 7 over 50 ms, longest 110.5 ms, work max 2830 us
2026-12-24 23:03:03.043 JumpBallL[15438:49514] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.0 ms, runtime work 155 us avg, 3697 us max | so far 89 s drawing, 19 stalls, 7 over 50 ms, longest 110.5 ms, work max 3697 us
2026-12-24 23:03:04.046 JumpBallL[15438:49514] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 72 us avg, 171 us max | so far 90 s drawing, 19 stalls, 7 over 50 ms, longest 110.5 ms, work max 3697 us
2026-12-24 23:03:05.047 JumpBallL[15438:49514] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.1 ms, runtime work 94 us avg, 515 us max | so far 91 s drawing, 19 stalls, 7 over 50 ms, longest 110.5 ms, work max 3697 us
2026-12-24 23:03:05.478 JumpBallL[15438:49514] perf: touch on com.unity3d.player.UnityPlayer, which took it
2026-12-24 23:03:05.520 JumpBallL[15438:49514] perf: tap to frame 10.8 ms (#ffffffff)
2026-12-24 23:03:06.049 JumpBallL[15438:49514] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 24.1 ms, runtime work 115 us avg, 724 us max | so far 92 s drawing, 20 stalls, 7 over 50 ms, longest 110.5 ms, work max 3697 us
2026-12-24 23:03:07.050 JumpBallL[15438:49514] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.3 ms, runtime work 242 us avg, 9837 us max | so far 93 s drawing, 20 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
2026-12-24 23:03:08.051 JumpBallL[15438:49514] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 71 us avg, 174 us max | so far 94 s drawing, 20 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
2026-12-24 23:03:08.973 JumpBallL[15438:49514] perf: touch on com.unity3d.player.UnityPlayer, which took it
2026-12-24 23:03:08.998 JumpBallL[15438:49514] perf: tap to frame 14.2 ms (#ffffffff)
2026-12-24 23:03:09.052 JumpBallL[15438:49514] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 75 us avg, 193 us max | so far 95 s drawing, 20 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
2026-12-24 23:03:10.054 JumpBallL[15438:49514] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 81 us avg, 243 us max | so far 96 s drawing, 20 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
2026-12-24 23:03:11.058 JumpBallL[15438:49514] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 78 us avg, 187 us max | so far 97 s drawing, 20 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
2026-12-24 23:03:12.062 JumpBallL[15438:49514] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 75 us avg, 284 us max | so far 98 s drawing, 20 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
2026-12-24 23:03:13.063 JumpBallL[15438:49514] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 94 us avg, 713 us max | so far 99 s drawing, 20 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
2026-12-24 23:03:14.064 JumpBallL[15438:49514] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 87 us avg, 807 us max | so far 100 s drawing, 20 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
2026-12-24 23:03:15.064 JumpBallL[15438:49514] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 71 us avg, 226 us max | so far 101 s drawing, 20 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
2026-12-24 23:03:16.066 JumpBallL[15438:49514] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 81 us avg, 252 us max | so far 102 s drawing, 20 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
2026-12-24 23:03:17.068 JumpBallL[15438:49514] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 89 us avg, 984 us max | so far 103 s drawing, 20 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
2026-12-24 23:03:18.069 JumpBallL[15438:49514] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 79 us avg, 146 us max | so far 104 s drawing, 20 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
2026-12-24 23:03:19.073 JumpBallL[15438:49514] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 89 us avg, 483 us max | so far 105 s drawing, 20 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
2026-12-24 23:03:20.077 JumpBallL[15438:49514] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 79 us avg, 240 us max | so far 106 s drawing, 20 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
2026-12-24 23:03:21.079 JumpBallL[15438:49514] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 105 us avg, 2017 us max | so far 107 s drawing, 20 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
2026-12-24 23:03:22.083 JumpBallL[15438:49514] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 67 us avg, 132 us max | so far 108 s drawing, 20 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
2026-12-24 23:03:23.086 JumpBallL[15438:49514] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.3 ms, runtime work 73 us avg, 205 us max | so far 109 s drawing, 21 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
2026-12-24 23:03:24.089 JumpBallL[15438:49514] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.2 ms, runtime work 63 us avg, 241 us max | so far 110 s drawing, 21 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
## app's system log (last lines, full in sim-applog.log)
2026-12-24 23:03:08.973 Df JumpBallL[15438:c16a] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:03:08.973 Df JumpBallL[15438:c16a] perf: touch on com.unity3d.player.UnityPlayer, which took it
2026-12-24 23:03:08.983 Df JumpBallL[15438:c16a] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:03:08.983 Df JumpBallL[15438:c16a] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:03:08.983 Df JumpBallL[15438:c16a] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:03:08.997 Df JumpBallL[15438:c16a] perf: tap to frame 14.2 ms (#ffffffff)
2026-12-24 23:03:08.999 Df JumpBallL[15438:c16a] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:03:09.052 Df JumpBallL[15438:c16a] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 75 us avg, 193 us max | so far 95 s drawing, 20 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
2026-12-24 23:03:09.073 Df JumpBallL[15438:c16a] [com.apple.UIKit:KeyboardFocusAssistant] <compose failure [shared UUID]>
2026-12-24 23:03:10.054 Df JumpBallL[15438:c16a] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 81 us avg, 243 us max | so far 96 s drawing, 20 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
2026-12-24 23:03:11.058 Df JumpBallL[15438:c16a] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 78 us avg, 187 us max | so far 97 s drawing, 20 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
2026-12-24 23:03:12.062 Df JumpBallL[15438:c16a] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 75 us avg, 284 us max | so far 98 s drawing, 20 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
2026-12-24 23:03:13.063 Df JumpBallL[15438:c16a] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 94 us avg, 713 us max | so far 99 s drawing, 20 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
2026-12-24 23:03:14.064 Df JumpBallL[15438:c16a] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 87 us avg, 807 us max | so far 100 s drawing, 20 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
2026-12-24 23:03:15.064 Df JumpBallL[15438:c16a] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 71 us avg, 226 us max | so far 101 s drawing, 20 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
2026-12-24 23:03:16.066 Df JumpBallL[15438:c16a] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 81 us avg, 252 us max | so far 102 s drawing, 20 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
2026-12-24 23:03:17.068 Df JumpBallL[15438:c16a] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 89 us avg, 984 us max | so far 103 s drawing, 20 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
2026-12-24 23:03:18.069 Df JumpBallL[15438:c16a] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 79 us avg, 146 us max | so far 104 s drawing, 20 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
2026-12-24 23:03:19.073 Df JumpBallL[15438:c16a] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 89 us avg, 483 us max | so far 105 s drawing, 20 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
2026-12-24 23:03:19.130 A  JumpBallL[15438:c1ff] (AD07748C-2278-31F0-8477-83CBF21E3292) 
2026-12-24 23:03:20.077 Df JumpBallL[15438:c16a] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 79 us avg, 240 us max | so far 106 s drawing, 20 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
2026-12-24 23:03:21.079 Df JumpBallL[15438:c16a] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 105 us avg, 2017 us max | so far 107 s drawing, 20 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
2026-12-24 23:03:22.083 Df JumpBallL[15438:c16a] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 67 us avg, 132 us max | so far 108 s drawing, 20 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
2026-12-24 23:03:23.086 Df JumpBallL[15438:c16a] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.3 ms, runtime work 73 us avg, 205 us max | so far 109 s drawing, 21 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
2026-12-24 23:03:24.089 Df JumpBallL[15438:c16a] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.2 ms, runtime work 63 us avg, 241 us max | so far 110 s drawing, 21 stalls, 7 over 50 ms, longest 110.5 ms, work max 9837 us
## where the time went
+0s start
+1s simulator booted by prep.sh
+6s signed
+6s booted, home screen up
+9s installed
+11s launched
+66s watched 45s
+66s input tool ready
+128s steps done
+131s recording turned into GIF and contact sheet
+134s logs read, done
### prep.sh (background, from job start)
[+3s] AXe ready: v2.3.0
[+6s] simulator 76F23A9A-4125-41F1-BB30-303F85A79E46: booting
[+309s] Pillow install failed
[+309s] frames.swift compile failed (run.sh uses 'swift' instead)
[+397s] simulator booted
[+513s] fps.swift compiled
[+513s] all ready
