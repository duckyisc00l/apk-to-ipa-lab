SUMMARY: PASS. launched, still running, crash reports 0, steps 5 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.beltz (Beltz)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.beltz: 4072
launched (try 1)
## input steps
input tool: axe v2.3.0
screen: 402x874 points (steps may give X and Y in points or as 50%)
area app: 402x778 points at 0,62
shot 0-start
tap 50% 59%
shot 1-how-to
tap 50% 95%
tap 50% 95%
shot 2-level
tap 45% 60%
shot 3-belt-tapped
tap 56% 45%
shot 4-later
after the steps: still running
fps: no motion seen (378 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:3: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:4: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:56: E/Unity: java.lang.ClassNotFoundException: com.google.android.play.core.assetpacks.AssetPackManager   [x2 similar]
sim-console.log:103: lx: dlsym glFramebufferTexture3D: not found
sim-console.log:104: lx: dlsym glGetTexLevelParameterfv: not found
sim-console.log:105: lx: dlsym glGetTexLevelParameteriv: not found
sim-console.log:106: lx: dlsym glTexImage2DMultisample: not found
sim-console.log:107: lx: dlsym glFramebufferTexture: not found
sim-console.log:108: lx: dlsym glProgramUniform1fv: not found   [x4 similar]
sim-console.log:109: lx: dlsym glProgramUniform1iv: not found   [x4 similar]
sim-console.log:116: lx: dlsym glProgramUniformMatrix2fv: not found   [x3 similar]
sim-console.log:119: lx: dlsym glProgramUniformMatrix2x3fv: not found   [x6 similar]
sim-console.log:125: lx: dlsym glProgramUniform1uiv: not found   [x2 similar]
sim-console.log:481: objc[4072]: Class UIAccessibilityLoaderWebShared is implemented in both /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.O0R9W3/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x1160a8310) and /private/var/run/com.apple.security.cryptex
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x13 similar]
sim-applog.log:4: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:7: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x6 similar]
sim-applog.log:9: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:10: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x5 similar]
sim-applog.log:11: [com.apple.runningboard:process] <compose failure [shared UUID]>
sim-applog.log:12: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:15: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:25: [com.apple.FrontBoard:SceneExtension] <compose failure [shared UUID]>   [x43 similar]
sim-applog.log:26: [com.apple.FrontBoard:Common] <compose failure [shared UUID]>   [x8 similar]
sim-applog.log:33: [com.apple.runningboard:general] <compose failure [shared UUID]>
... and 48 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: warmed the main font in 147 ms (background, from main())
perf: first frame 23996 ms after launch, 917 ms after main()
perf: stall 191 ms = app code (taps, posts) 17 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 77 ms (8 views), other 97 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 5 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 191.6 ms, runtime work 319 us avg, 837 us max | so far 1 s drawing, 3 stalls, 1 over 50 ms, longest 191.6 ms, work max 837 us
perf: text input warmed in 59 ms
perf: stall 65 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 65 ms
perf: warmed fallback fonts in 1022 ms (background), each ms: 145 155 22 174 8 37 19 13 16 12 2 3 3 1 0 0 1 0
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 11 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.1 ms, runtime work 1093 us avg, 10768 us max | so far 2 s drawing, 4 stalls, 2 over 50 ms, longest 191.6 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 66 us avg, 168 us max | so far 3 s drawing, 4 stalls, 2 over 50 ms, longest 191.6 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 67 us avg, 120 us max | so far 4 s drawing, 4 stalls, 2 over 50 ms, longest 191.6 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 60 us avg, 112 us max | so far 5 s drawing, 4 stalls, 2 over 50 ms, longest 191.6 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 58 us avg, 187 us max | so far 6 s drawing, 4 stalls, 2 over 50 ms, longest 191.6 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 84 us avg, 510 us max | so far 7 s drawing, 4 stalls, 2 over 50 ms, longest 191.6 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.3 ms, runtime work 105 us avg, 678 us max | so far 8 s drawing, 4 stalls, 2 over 50 ms, longest 191.6 ms, work max 10768 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 76 us avg, 157 us max | so far 9 s drawing, 4 stalls, 2 over 50 ms, longest 191.6 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 95 us avg, 566 us max | so far 10 s drawing, 4 stalls, 2 over 50 ms, longest 191.6 ms, work max 10768 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.8 ms, runtime work 127 us avg, 2331 us max | so far 11 s drawing, 4 stalls, 2 over 50 ms, longest 191.6 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 106 us avg, 462 us max | so far 12 s drawing, 4 stalls, 2 over 50 ms, longest 191.6 ms, work max 10768 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.4 ms, runtime work 92 us avg, 323 us max | so far 13 s drawing, 4 stalls, 2 over 50 ms, longest 191.6 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.5 ms, runtime work 86 us avg, 366 us max | so far 14 s drawing, 4 stalls, 2 over 50 ms, longest 191.6 ms, work max 10768 us
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 33.4 ms, runtime work 98 us avg, 627 us max | so far 15 s drawing, 5 stalls, 2 over 50 ms, longest 191.6 ms, work max 10768 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 88 us avg, 468 us max | so far 16 s drawing, 5 stalls, 2 over 50 ms, longest 191.6 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.8 ms, runtime work 84 us avg, 233 us max | so far 17 s drawing, 5 stalls, 2 over 50 ms, longest 191.6 ms, work max 10768 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.5 ms, runtime work 95 us avg, 271 us max | so far 18 s drawing, 5 stalls, 2 over 50 ms, longest 191.6 ms, work max 10768 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.3 ms, runtime work 103 us avg, 826 us max | so far 19 s drawing, 5 stalls, 2 over 50 ms, longest 191.6 ms, work max 10768 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 24.6 ms, runtime work 135 us avg, 1003 us max | so far 20 s drawing, 6 stalls, 2 over 50 ms, longest 191.6 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 99 us avg, 738 us max | so far 21 s drawing, 6 stalls, 2 over 50 ms, longest 191.6 ms, work max 10768 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 89 us avg, 680 us max | so far 22 s drawing, 6 stalls, 2 over 50 ms, longest 191.6 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 81 us avg, 166 us max | so far 23 s drawing, 6 stalls, 2 over 50 ms, longest 191.6 ms, work max 10768 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 92 us avg, 474 us max | so far 24 s drawing, 6 stalls, 2 over 50 ms, longest 191.6 ms, work max 10768 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.2 ms, runtime work 89 us avg, 219 us max | so far 25 s drawing, 6 stalls, 2 over 50 ms, longest 191.6 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 106 us avg, 257 us max | so far 26 s drawing, 6 stalls, 2 over 50 ms, longest 191.6 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 97 us avg, 709 us max | so far 27 s drawing, 6 stalls, 2 over 50 ms, longest 191.6 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 87 us avg, 228 us max | so far 28 s drawing, 6 stalls, 2 over 50 ms, longest 191.6 ms, work max 10768 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 90 us avg, 197 us max | so far 29 s drawing, 6 stalls, 2 over 50 ms, longest 191.6 ms, work max 10768 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 110 us avg, 431 us max | so far 30 s drawing, 6 stalls, 2 over 50 ms, longest 191.6 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.5 ms, runtime work 87 us avg, 199 us max | so far 31 s drawing, 6 stalls, 2 over 50 ms, longest 191.6 ms, work max 10768 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 106 us avg, 867 us max | so far 32 s drawing, 6 stalls, 2 over 50 ms, longest 191.6 ms, work max 10768 us
perf: stall 261 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 261 ms
perf: 54 frames, main thread stalls 4 over 16.7 ms, 1 over 50 ms, longest 261.9 ms, runtime work 196 us avg, 4226 us max | so far 33 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.5 ms, runtime work 105 us avg, 687 us max | so far 34 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 97 us avg, 237 us max | so far 35 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.2 ms, runtime work 93 us avg, 314 us max | so far 36 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 111 us avg, 726 us max | so far 37 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 115 us avg, 453 us max | so far 38 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.1 ms, runtime work 116 us avg, 401 us max | so far 39 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.1 ms, runtime work 149 us avg, 2495 us max | so far 40 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 113 us avg, 355 us max | so far 41 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 102 us avg, 303 us max | so far 42 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 87 us avg, 340 us max | so far 43 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 87 us avg, 271 us max | so far 44 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 87 us avg, 264 us max | so far 45 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 85 us avg, 206 us max | so far 46 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 73 us avg, 254 us max | so far 47 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 73 us avg, 185 us max | so far 48 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 78 us avg, 163 us max | so far 49 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 100 us avg, 379 us max | so far 50 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 100 us avg, 376 us max | so far 51 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.4 ms, runtime work 84 us avg, 152 us max | so far 52 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 87 us avg, 493 us max | so far 53 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 84 us avg, 161 us max | so far 54 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 93 us avg, 204 us max | so far 55 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 93 us avg, 199 us max | so far 56 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 93 us avg, 201 us max | so far 57 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 95 us avg, 203 us max | so far 58 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 90 us avg, 224 us max | so far 59 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 84 us avg, 195 us max | so far 60 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 92 us avg, 388 us max | so far 61 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 91 us avg, 196 us max | so far 62 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 93 us avg, 195 us max | so far 63 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 89 us avg, 156 us max | so far 64 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 94 us avg, 277 us max | so far 65 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 99 us avg, 219 us max | so far 66 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 87 us avg, 186 us max | so far 67 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 83 us avg, 166 us max | so far 68 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 82 us avg, 169 us max | so far 69 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 89 us avg, 181 us max | so far 70 s drawing, 10 stalls, 3 over 50 ms, longest 261.9 ms, work max 10768 us
## last lines of the app's output
2026-12-25 01:36:39.084 Beltz[4072:19070] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 110 us avg, 612 us max | so far 393 s drawing, 44 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:36:40.085 Beltz[4072:19070] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.8 ms, runtime work 87 us avg, 195 us max | so far 394 s drawing, 44 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:36:41.090 Beltz[4072:19070] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.1 ms, runtime work 101 us avg, 491 us max | so far 395 s drawing, 44 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:36:42.094 Beltz[4072:19070] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 89 us avg, 342 us max | so far 396 s drawing, 44 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:36:43.135 Beltz[4072:19070] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 23.7 ms, runtime work 108 us avg, 615 us max | so far 397 s drawing, 45 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:36:44.096 Beltz[4072:19070] perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 44.5 ms, runtime work 81 us avg, 343 us max | so far 398 s drawing, 46 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:36:45.097 Beltz[4072:19070] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 83 us avg, 192 us max | so far 399 s drawing, 46 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:36:46.102 Beltz[4072:19070] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 112 us avg, 872 us max | so far 400 s drawing, 46 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:36:47.106 Beltz[4072:19070] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 91 us avg, 302 us max | so far 401 s drawing, 46 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:36:48.109 Beltz[4072:19070] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 87 us avg, 323 us max | so far 402 s drawing, 46 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:36:49.109 Beltz[4072:19070] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 80 us avg, 251 us max | so far 403 s drawing, 46 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:36:50.111 Beltz[4072:19070] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 76 us avg, 224 us max | so far 404 s drawing, 46 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:36:51.114 Beltz[4072:19070] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 92 us avg, 432 us max | so far 405 s drawing, 46 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:36:52.117 Beltz[4072:19070] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 154 us avg, 2781 us max | so far 406 s drawing, 46 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:36:53.118 Beltz[4072:19070] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 25.1 ms, runtime work 101 us avg, 534 us max | so far 407 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:36:54.121 Beltz[4072:19070] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 197 us avg, 1953 us max | so far 408 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:36:55.122 Beltz[4072:19070] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.9 ms, runtime work 99 us avg, 540 us max | so far 409 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:36:56.123 Beltz[4072:19070] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 84 us avg, 350 us max | so far 410 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:36:57.128 Beltz[4072:19070] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 81 us avg, 263 us max | so far 411 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:36:58.132 Beltz[4072:19070] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 99 us avg, 410 us max | so far 412 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:36:59.134 Beltz[4072:19070] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 105 us avg, 614 us max | so far 413 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:00.138 Beltz[4072:19070] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.4 ms, runtime work 110 us avg, 559 us max | so far 414 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:01.142 Beltz[4072:19070] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 96 us avg, 410 us max | so far 415 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:02.147 Beltz[4072:19070] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 95 us avg, 646 us max | so far 416 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:03.149 Beltz[4072:19070] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 73 us avg, 200 us max | so far 417 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:04.149 Beltz[4072:19070] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.9 ms, runtime work 77 us avg, 169 us max | so far 418 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:05.154 Beltz[4072:19070] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 76 us avg, 260 us max | so far 419 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:06.156 Beltz[4072:19070] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 87 us avg, 496 us max | so far 420 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:07.157 Beltz[4072:19070] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 86 us avg, 418 us max | so far 421 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:08.158 Beltz[4072:19070] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 86 us avg, 210 us max | so far 422 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:09.161 Beltz[4072:19070] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 92 us avg, 748 us max | so far 423 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:10.165 Beltz[4072:19070] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 83 us avg, 260 us max | so far 424 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:11.164 Beltz[4072:19070] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.6 ms, runtime work 80 us avg, 304 us max | so far 425 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:12.165 Beltz[4072:19070] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 80 us avg, 310 us max | so far 426 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:13.168 Beltz[4072:19070] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 95 us avg, 589 us max | so far 427 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:14.172 Beltz[4072:19070] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 96 us avg, 345 us max | so far 428 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:15.173 Beltz[4072:19070] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 71 us avg, 162 us max | so far 429 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:16.175 Beltz[4072:19070] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 84 us avg, 276 us max | so far 430 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:17.176 Beltz[4072:19070] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 86 us avg, 379 us max | so far 431 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:18.180 Beltz[4072:19070] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 91 us avg, 244 us max | so far 432 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
## app's system log (last lines, full in sim-applog.log)
2026-12-25 01:36:54.121 Df Beltz[4072:4a7e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 197 us avg, 1953 us max | so far 408 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:36:55.122 Df Beltz[4072:4a7e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.9 ms, runtime work 99 us avg, 540 us max | so far 409 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:36:56.123 Df Beltz[4072:4a7e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 84 us avg, 350 us max | so far 410 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:36:57.128 Df Beltz[4072:4a7e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 81 us avg, 263 us max | so far 411 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:36:58.132 Df Beltz[4072:4a7e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 99 us avg, 410 us max | so far 412 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:36:59.134 Df Beltz[4072:4a7e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 105 us avg, 614 us max | so far 413 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:00.138 Df Beltz[4072:4a7e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.4 ms, runtime work 110 us avg, 559 us max | so far 414 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:01.142 Df Beltz[4072:4a7e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 96 us avg, 410 us max | so far 415 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:02.147 Df Beltz[4072:4a7e] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 95 us avg, 646 us max | so far 416 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:03.149 Df Beltz[4072:4a7e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 73 us avg, 200 us max | so far 417 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:04.149 Df Beltz[4072:4a7e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.9 ms, runtime work 77 us avg, 169 us max | so far 418 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:05.154 Df Beltz[4072:4a7e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 76 us avg, 260 us max | so far 419 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:06.156 Df Beltz[4072:4a7e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 87 us avg, 496 us max | so far 420 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:07.157 Df Beltz[4072:4a7e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 86 us avg, 418 us max | so far 421 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:08.158 Df Beltz[4072:4a7e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 86 us avg, 210 us max | so far 422 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:09.161 Df Beltz[4072:4a7e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 92 us avg, 748 us max | so far 423 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:10.164 Df Beltz[4072:4a7e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 83 us avg, 260 us max | so far 424 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:11.164 Df Beltz[4072:4a7e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.6 ms, runtime work 80 us avg, 304 us max | so far 425 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:12.165 Df Beltz[4072:4a7e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 80 us avg, 310 us max | so far 426 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:13.168 Df Beltz[4072:4a7e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 95 us avg, 589 us max | so far 427 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:14.172 Df Beltz[4072:4a7e] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 96 us avg, 345 us max | so far 428 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:15.173 Df Beltz[4072:4a7e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 71 us avg, 162 us max | so far 429 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:16.174 Df Beltz[4072:4a7e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 84 us avg, 276 us max | so far 430 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:17.176 Df Beltz[4072:4a7e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 86 us avg, 379 us max | so far 431 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
2026-12-25 01:37:18.180 Df Beltz[4072:4a7e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 91 us avg, 244 us max | so far 432 s drawing, 47 stalls, 12 over 50 ms, longest 658.7 ms, work max 10768 us
## where the time went
+0s start
+1s simulator booted by prep.sh
+2s signed
+14s booted, home screen up
+87s installed
+118s launched
+273s watched 45s
+273s input tool ready
+553s steps done
+793s recording turned into GIF and contact sheet
+800s logs read, done
### prep.sh (background, from job start)
[+5s] AXe ready: v2.3.0
[+7s] simulator F852F897-E237-4900-A00E-504F5C61EED1: booting
[+295s] Pillow ready
[+299s] simulator booted
[+312s] frames.swift compile failed (run.sh uses 'swift' instead)
[+572s] fps.swift compiled
[+572s] all ready
