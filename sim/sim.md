SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.sandwired (Sandwired)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.sandwired: 3449
launched (try 1)
RESULT: still running after 60s
## first distinct errors (app output, then system log)
sim-console.log:15: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:16: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:119: lx: dlsym glFramebufferTexture3D: not found
sim-console.log:120: lx: dlsym glGetTexLevelParameterfv: not found
sim-console.log:121: lx: dlsym glGetTexLevelParameteriv: not found
sim-console.log:122: lx: dlsym glTexImage2DMultisample: not found
sim-console.log:123: lx: dlsym glFramebufferTexture: not found
sim-console.log:124: lx: dlsym glProgramUniform1fv: not found   [x4 similar]
sim-console.log:125: lx: dlsym glProgramUniform1iv: not found   [x4 similar]
sim-console.log:132: lx: dlsym glProgramUniformMatrix2fv: not found   [x3 similar]
sim-console.log:135: lx: dlsym glProgramUniformMatrix2x3fv: not found   [x6 similar]
sim-console.log:141: lx: dlsym glProgramUniform1uiv: not found   [x2 similar]
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x12 similar]
sim-applog.log:4: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:6: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x6 similar]
sim-applog.log:8: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:12: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x6 similar]
sim-applog.log:13: [com.apple.runningboard:process] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:17: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:18: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:23: [com.apple.FrontBoard:Common] <compose failure [shared UUID]>   [x8 similar]
sim-applog.log:28: [com.apple.FrontBoard:SceneExtension] <compose failure [shared UUID]>   [x43 similar]
sim-applog.log:31: [com.apple.runningboard:general] <compose failure [shared UUID]>
sim-applog.log:62: [com.apple.dt.xctest:Default] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:70: [com.apple.app_launch_measurement:ApplicationLaunch] <compose failure [shared UUID]>   [x2 similar]
... and 41 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: first frame 13276 ms after launch, 795 ms after main()
perf: stall 170 ms = app code (taps, posts) 19 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 50 ms (8 views), other 101 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 64 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 64 ms
perf: warmed the main font in 948 ms (background, from main())
perf: 4 frames, main thread stalls 4 over 16.7 ms, 2 over 50 ms, longest 170.9 ms, runtime work 12314 us avg, 36667 us max | so far 1 s drawing, 4 stalls, 2 over 50 ms, longest 170.9 ms, work max 36667 us
perf: text input warmed in 141 ms
perf: stall 144 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 144 ms
perf: warmed fallback fonts in 1700 ms (background), each ms: 461 367 45 15 11 40 0 53 19 70 44 8 8 8 4 6 13 11
perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 32 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 65 us avg, 373 us max | so far 2 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 93 us avg, 642 us max | so far 3 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 52 us avg, 90 us max | so far 4 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 55 us avg, 110 us max | so far 5 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 50 us avg, 94 us max | so far 6 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 53 us avg, 127 us max | so far 7 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 52 us avg, 120 us max | so far 8 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 52 us avg, 124 us max | so far 9 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 51 us avg, 115 us max | so far 10 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 54 us avg, 123 us max | so far 11 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 48 us avg, 83 us max | so far 12 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 49 us avg, 123 us max | so far 13 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 52 us avg, 106 us max | so far 14 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 55 us avg, 129 us max | so far 15 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 57 us avg, 115 us max | so far 16 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 74 us avg, 939 us max | so far 17 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 59 us avg, 148 us max | so far 18 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 54 us avg, 125 us max | so far 19 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 56 us avg, 113 us max | so far 20 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 47 us avg, 78 us max | so far 21 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 53 us avg, 112 us max | so far 22 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 54 us avg, 109 us max | so far 23 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 55 us avg, 178 us max | so far 24 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 56 us avg, 133 us max | so far 25 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 55 us avg, 112 us max | so far 26 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 61 us avg, 484 us max | so far 27 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 53 us avg, 103 us max | so far 28 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 55 us avg, 131 us max | so far 29 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 50 us avg, 108 us max | so far 30 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 50 us avg, 95 us max | so far 31 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 53 us avg, 130 us max | so far 32 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 53 us avg, 104 us max | so far 33 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 53 us avg, 93 us max | so far 34 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 50 us avg, 92 us max | so far 35 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 51 us avg, 111 us max | so far 36 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 95 us avg, 2302 us max | so far 37 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 50 us avg, 121 us max | so far 38 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 50 us avg, 93 us max | so far 39 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 47 us avg, 95 us max | so far 40 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 49 us avg, 102 us max | so far 41 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 53 us avg, 93 us max | so far 42 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 50 us avg, 106 us max | so far 43 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 51 us avg, 105 us max | so far 44 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 49 us avg, 95 us max | so far 45 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 49 us avg, 95 us max | so far 46 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 57 us avg, 233 us max | so far 47 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 65 us avg, 664 us max | so far 48 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 52 us avg, 100 us max | so far 49 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 50 us avg, 123 us max | so far 50 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 51 us avg, 124 us max | so far 51 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 75 us avg, 1224 us max | so far 52 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 53 us avg, 101 us max | so far 53 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 51 us avg, 92 us max | so far 54 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 55 us avg, 118 us max | so far 55 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 52 us avg, 125 us max | so far 56 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 50 us avg, 85 us max | so far 57 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 52 us avg, 141 us max | so far 58 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 54 us avg, 132 us max | so far 59 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 54 us avg, 108 us max | so far 60 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 49 us avg, 99 us max | so far 61 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 54 us avg, 108 us max | so far 62 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 59 us avg, 143 us max | so far 63 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 59 us avg, 143 us max | so far 64 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 56 us avg, 103 us max | so far 65 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 88 us avg, 2012 us max | so far 66 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 49 us avg, 99 us max | so far 67 s drawing, 7 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 25.9 ms, runtime work 48 us avg, 95 us max | so far 68 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.2 ms, runtime work 57 us avg, 198 us max | so far 69 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
## last lines of the app's output
2026-12-25 21:35:44.525 Sandwired[3449:16651] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.5 ms, runtime work 57 us avg, 143 us max | so far 71 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:35:45.526 Sandwired[3449:16651] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 54 us avg, 119 us max | so far 72 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:35:46.531 Sandwired[3449:16651] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 55 us avg, 124 us max | so far 73 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:35:47.531 Sandwired[3449:16651] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 55 us avg, 268 us max | so far 74 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:35:48.535 Sandwired[3449:16651] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 54 us avg, 98 us max | so far 75 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:35:49.536 Sandwired[3449:16651] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 51 us avg, 90 us max | so far 76 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:35:50.538 Sandwired[3449:16651] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 51 us avg, 98 us max | so far 77 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:35:51.541 Sandwired[3449:16651] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 85 us avg, 2163 us max | so far 78 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:35:52.544 Sandwired[3449:16651] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 52 us avg, 133 us max | so far 79 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:35:53.548 Sandwired[3449:16651] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 51 us avg, 98 us max | so far 80 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:35:54.551 Sandwired[3449:16651] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 53 us avg, 123 us max | so far 81 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:35:55.554 Sandwired[3449:16651] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 57 us avg, 111 us max | so far 82 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:35:56.555 Sandwired[3449:16651] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 52 us avg, 107 us max | so far 83 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:35:57.557 Sandwired[3449:16651] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 54 us avg, 100 us max | so far 84 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:35:58.558 Sandwired[3449:16651] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 51 us avg, 84 us max | so far 85 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:35:59.559 Sandwired[3449:16651] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 57 us avg, 109 us max | so far 86 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:00.561 Sandwired[3449:16651] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 61 us avg, 151 us max | so far 87 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:01.566 Sandwired[3449:16651] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 57 us avg, 209 us max | so far 88 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:02.568 Sandwired[3449:16651] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 55 us avg, 107 us max | so far 89 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:03.569 Sandwired[3449:16651] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 69 us avg, 271 us max | so far 90 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:04.571 Sandwired[3449:16651] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 60 us avg, 129 us max | so far 91 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:05.574 Sandwired[3449:16651] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 51 us avg, 96 us max | so far 92 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:06.576 Sandwired[3449:16651] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 62 us avg, 277 us max | so far 93 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:07.576 Sandwired[3449:16651] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 55 us avg, 155 us max | so far 94 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:08.579 Sandwired[3449:16651] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 60 us avg, 224 us max | so far 95 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:09.581 Sandwired[3449:16651] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 51 us avg, 139 us max | so far 96 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:10.582 Sandwired[3449:16651] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.3 ms, runtime work 56 us avg, 109 us max | so far 97 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:11.585 Sandwired[3449:16651] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 54 us avg, 130 us max | so far 98 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:12.589 Sandwired[3449:16651] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 52 us avg, 95 us max | so far 99 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:13.591 Sandwired[3449:16651] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 54 us avg, 164 us max | so far 100 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:14.593 Sandwired[3449:16651] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 57 us avg, 201 us max | so far 101 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:15.593 Sandwired[3449:16651] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 54 us avg, 105 us max | so far 102 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:16.596 Sandwired[3449:16651] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 55 us avg, 105 us max | so far 103 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:17.596 Sandwired[3449:16651] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 53 us avg, 122 us max | so far 104 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:18.625 Sandwired[3449:16651] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 54 us avg, 132 us max | so far 105 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:19.600 Sandwired[3449:16651] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 31.0 ms, runtime work 64 us avg, 475 us max | so far 106 s drawing, 9 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:20.603 Sandwired[3449:16651] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 51 us avg, 119 us max | so far 107 s drawing, 9 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:21.608 Sandwired[3449:16651] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 55 us avg, 156 us max | so far 108 s drawing, 9 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:22.612 Sandwired[3449:16651] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 54 us avg, 129 us max | so far 109 s drawing, 9 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:23.616 Sandwired[3449:16651] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 54 us avg, 117 us max | so far 110 s drawing, 9 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
## app's system log (last lines, full in sim-applog.log)
2026-12-25 21:35:58.558 Df Sandwired[3449:410b] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 51 us avg, 84 us max | so far 85 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:35:59.559 Df Sandwired[3449:410b] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 57 us avg, 109 us max | so far 86 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:00.561 Df Sandwired[3449:410b] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 61 us avg, 151 us max | so far 87 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:01.566 Df Sandwired[3449:410b] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 57 us avg, 209 us max | so far 88 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:02.568 Df Sandwired[3449:410b] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 55 us avg, 107 us max | so far 89 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:03.569 Df Sandwired[3449:410b] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 69 us avg, 271 us max | so far 90 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:04.571 Df Sandwired[3449:410b] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 60 us avg, 129 us max | so far 91 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:05.574 Df Sandwired[3449:410b] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 51 us avg, 96 us max | so far 92 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:06.576 Df Sandwired[3449:410b] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 62 us avg, 277 us max | so far 93 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:07.576 Df Sandwired[3449:410b] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 55 us avg, 155 us max | so far 94 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:08.579 Df Sandwired[3449:410b] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 60 us avg, 224 us max | so far 95 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:09.581 Df Sandwired[3449:410b] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 51 us avg, 139 us max | so far 96 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:10.582 Df Sandwired[3449:410b] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.3 ms, runtime work 56 us avg, 109 us max | so far 97 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:11.585 Df Sandwired[3449:410b] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 54 us avg, 130 us max | so far 98 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:12.589 Df Sandwired[3449:410b] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 52 us avg, 95 us max | so far 99 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:13.591 Df Sandwired[3449:410b] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 54 us avg, 164 us max | so far 100 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:14.593 Df Sandwired[3449:410b] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 57 us avg, 201 us max | so far 101 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:15.593 Df Sandwired[3449:410b] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 54 us avg, 105 us max | so far 102 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:16.596 Df Sandwired[3449:410b] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 55 us avg, 105 us max | so far 103 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:17.596 Df Sandwired[3449:410b] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 53 us avg, 122 us max | so far 104 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:18.625 Df Sandwired[3449:410b] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 54 us avg, 132 us max | so far 105 s drawing, 8 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:18.633 E  Sandwired[3449:4182] [com.apple.coreaudio:AMCP] <compose failure [shared UUID]>
2026-12-25 21:36:19.600 Df Sandwired[3449:410b] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 31.0 ms, runtime work 64 us avg, 475 us max | so far 106 s drawing, 9 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:20.603 Df Sandwired[3449:410b] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 51 us avg, 119 us max | so far 107 s drawing, 9 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
2026-12-25 21:36:21.608 Df Sandwired[3449:410b] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 55 us avg, 156 us max | so far 108 s drawing, 9 stalls, 4 over 50 ms, longest 170.9 ms, work max 36667 us
## where the time went
+0s start
+0s simulator booted by prep.sh
+2s signed
+10s booted, home screen up
+29s installed
+42s launched
+158s watched 60s
+167s logs read, done
### prep.sh (background, from job start)
[+5s] AXe ready: v2.3.0
[+5s] simulator F852F897-E237-4900-A00E-504F5C61EED1: booting
[+215s] Pillow ready
[+249s] simulator booted
[+306s] frames.swift compile failed (run.sh uses 'swift' instead)
[+337s] fps.swift compiled
[+337s] all ready
