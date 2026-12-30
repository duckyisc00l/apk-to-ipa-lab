SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.charades (Charades)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.charades: 4046
launched (try 1)
RESULT: still running after 30s
memory over 1 min: 482 MB at the end, peak 495 MB (too short a run to see a trend)
## first distinct errors (app output, then system log)
sim-console.log:16: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:17: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:64: lx-jni: Java exception seen by native code: java.io.FileNotFoundException: /Users/runner/Library/Developer/CoreSimulator/Devices/F852F897-E237-4900-A00E-504F5C61EED1/data/Containers/Data/Application/1F5FF3C4-F45B-436A-93DF-6AC84F58E416/Documents/droid-data/external/Android/obb/com.feliarroyo.charades/main.1.com.feliarroyo.charades.obb: open failed: ENOENT (No such file or directory)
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
sim-console.log:161: D/Unity: Adaptive Performance unable to load function APerformanceHint_getManager
sim-console.log:162: D/Unity: Adaptive Performance unable to load function APerformanceHint_createSession
sim-console.log:163: D/Unity: Adaptive Performance unable to load function APerformanceHint_reportActualWorkDuration
sim-console.log:164: D/Unity: Adaptive Performance unable to load function APerformanceHint_updateTargetWorkDuration
sim-console.log:165: D/Unity: Adaptive Performance unable to load function APerformanceHint_closeSession
sim-console.log:166: D/Unity: Adaptive Performance unable to load function APerformanceHint_getPreferredUpdateRateNanos
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x22 similar]
sim-applog.log:4: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:7: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x11 similar]
sim-applog.log:8: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:11: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x5 similar]
sim-applog.log:12: [com.apple.runningboard:process] <compose failure [shared UUID]>
... and 55 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 5 s, process start to main() 10.3 s (loading the program; ps gives whole seconds)
perf: probe on
perf: slow draw 153 ms in android.widget.FrameLayout#ffffffff 0x0
perf: warmed the main font in 549 ms (background, from main())
perf: first frame 16973 ms after launch, 1754 ms after main()
perf: startup (ms after main): app delegate 96, didFinishLaunching 283, native libraries 381, droid start 744, Application made 745, providers 746, Application.onCreate 950, window 971, UnityPlayerActivity resumed 1457, UnityPlayerActivity.onCreate 1465, first frame 1754
perf: stall 444 ms = app code (taps, posts) 66 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 167 ms (7 views), other 210 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 51 ms = app code (taps, posts) 50 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 0 ms
perf: 7 frames, main thread stalls 4 over 16.7 ms, 2 over 50 ms, longest 444.1 ms, runtime work 296 us avg, 1673 us max | so far 1 s drawing, 4 stalls, 2 over 50 ms, longest 444.1 ms, work max 1673 us
perf: audio session ready in 651 ms (off the main thread)
perf: text input warmed in 60 ms
perf: stall 64 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 64 ms
perf: warmed fallback fonts in 1621 ms (background), each ms: 673 120 21 16 46 121 0 33 1 56 2 9 52 2 8 1 2 4
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 49 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.3 ms, runtime work 96 us avg, 544 us max | so far 2 s drawing, 9 stalls, 3 over 50 ms, longest 444.1 ms, work max 1673 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.6 ms, runtime work 120 us avg, 1467 us max | so far 3 s drawing, 9 stalls, 3 over 50 ms, longest 444.1 ms, work max 1673 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 122 us avg, 860 us max | so far 4 s drawing, 9 stalls, 3 over 50 ms, longest 444.1 ms, work max 1673 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.2 ms, runtime work 104 us avg, 380 us max | so far 5 s drawing, 9 stalls, 3 over 50 ms, longest 444.1 ms, work max 1673 us
perf: startup at 15 s (ms after main): app delegate 96, didFinishLaunching 283, native libraries 381, droid start 744, Application made 745, providers 746, Application.onCreate 950, window 971, UnityPlayerActivity resumed 1457, UnityPlayerActivity.onCreate 1465, text input warmed 6048
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.1 ms, runtime work 106 us avg, 264 us max | so far 6 s drawing, 9 stalls, 3 over 50 ms, longest 444.1 ms, work max 1673 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 114 us avg, 326 us max | so far 7 s drawing, 9 stalls, 3 over 50 ms, longest 444.1 ms, work max 1673 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.5 ms, runtime work 115 us avg, 819 us max | so far 8 s drawing, 9 stalls, 3 over 50 ms, longest 444.1 ms, work max 1673 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 27.3 ms, runtime work 162 us avg, 2620 us max | so far 9 s drawing, 10 stalls, 3 over 50 ms, longest 444.1 ms, work max 2620 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 120 us avg, 865 us max | so far 10 s drawing, 10 stalls, 3 over 50 ms, longest 444.1 ms, work max 2620 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 118 us avg, 470 us max | so far 11 s drawing, 10 stalls, 3 over 50 ms, longest 444.1 ms, work max 2620 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 104 us avg, 245 us max | so far 12 s drawing, 10 stalls, 3 over 50 ms, longest 444.1 ms, work max 2620 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.7 ms, runtime work 100 us avg, 491 us max | so far 13 s drawing, 10 stalls, 3 over 50 ms, longest 444.1 ms, work max 2620 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.4 ms, runtime work 176 us avg, 4445 us max | so far 14 s drawing, 10 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.4 ms, runtime work 120 us avg, 301 us max | so far 15 s drawing, 10 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.7 ms, runtime work 119 us avg, 588 us max | so far 16 s drawing, 10 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.4 ms, runtime work 97 us avg, 266 us max | so far 17 s drawing, 10 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 117 us avg, 798 us max | so far 18 s drawing, 10 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.1 ms, runtime work 118 us avg, 452 us max | so far 19 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 100 us avg, 183 us max | so far 20 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 116 us avg, 912 us max | so far 21 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 98 us avg, 337 us max | so far 22 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.9 ms, runtime work 99 us avg, 264 us max | so far 23 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.8 ms, runtime work 106 us avg, 264 us max | so far 24 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 96 us avg, 335 us max | so far 25 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.6 ms, runtime work 95 us avg, 323 us max | so far 26 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 105 us avg, 383 us max | so far 27 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 107 us avg, 351 us max | so far 28 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 105 us avg, 272 us max | so far 29 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 124 us avg, 456 us max | so far 30 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 114 us avg, 463 us max | so far 31 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 127 us avg, 976 us max | so far 32 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.8 ms, runtime work 97 us avg, 373 us max | so far 33 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 93 us avg, 205 us max | so far 34 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 101 us avg, 204 us max | so far 35 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 108 us avg, 379 us max | so far 36 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 103 us avg, 362 us max | so far 37 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 129 us avg, 966 us max | so far 38 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.5 ms, runtime work 110 us avg, 916 us max | so far 39 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 107 us avg, 437 us max | so far 40 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 112 us avg, 480 us max | so far 41 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.1 ms, runtime work 109 us avg, 281 us max | so far 42 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 96 us avg, 247 us max | so far 43 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 101 us avg, 249 us max | so far 44 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 96 us avg, 251 us max | so far 45 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.8 ms, runtime work 100 us avg, 283 us max | so far 46 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.9 ms, runtime work 91 us avg, 240 us max | so far 47 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 92 us avg, 238 us max | so far 48 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.5 ms, runtime work 126 us avg, 493 us max | so far 49 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 105 us avg, 529 us max | so far 50 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.4 ms, runtime work 119 us avg, 503 us max | so far 51 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 120 us avg, 505 us max | so far 52 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 100 us avg, 213 us max | so far 53 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.4 ms, runtime work 119 us avg, 385 us max | so far 54 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 151 us avg, 2291 us max | so far 55 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.2 ms, runtime work 105 us avg, 307 us max | so far 56 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 139 us avg, 1946 us max | so far 57 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 110 us avg, 971 us max | so far 58 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.3 ms, runtime work 113 us avg, 263 us max | so far 59 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 104 us avg, 284 us max | so far 60 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.1 ms, runtime work 105 us avg, 560 us max | so far 61 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.0 ms, runtime work 145 us avg, 1200 us max | so far 62 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.7 ms, runtime work 160 us avg, 1781 us max | so far 63 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 110 us avg, 387 us max | so far 64 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 121 us avg, 764 us max | so far 65 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.3 ms, runtime work 102 us avg, 365 us max | so far 66 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
## last lines of the app's output
    at com.unity3d.player.y0.run(Unknown Source)
2026-12-30 06:27:48.818 Charades[4046:19196] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.1 ms, runtime work 109 us avg, 281 us max | so far 42 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:27:49.820 Charades[4046:19196] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 96 us avg, 247 us max | so far 43 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:27:50.824 Charades[4046:19196] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 101 us avg, 249 us max | so far 44 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:27:51.826 Charades[4046:19196] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 96 us avg, 251 us max | so far 45 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
I/lx: EGL: 269 frames in 5.0 s (53.7 fps) through Metal, longest gap 50 ms
2026-12-30 06:27:52.830 Charades[4046:19196] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.8 ms, runtime work 100 us avg, 283 us max | so far 46 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:27:53.836 Charades[4046:19196] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.9 ms, runtime work 91 us avg, 240 us max | so far 47 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:27:54.841 Charades[4046:19196] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 92 us avg, 238 us max | so far 48 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:27:55.842 Charades[4046:19196] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.5 ms, runtime work 126 us avg, 493 us max | so far 49 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:27:56.847 Charades[4046:19196] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 105 us avg, 529 us max | so far 50 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
I/lx: EGL: 265 frames in 5.0 s (52.9 fps) through Metal, longest gap 35 ms
2026-12-30 06:27:57.851 Charades[4046:19196] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.4 ms, runtime work 119 us avg, 503 us max | so far 51 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:27:58.854 Charades[4046:19196] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 120 us avg, 505 us max | so far 52 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:27:59.855 Charades[4046:19196] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 100 us avg, 213 us max | so far 53 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:28:00.856 Charades[4046:19196] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.4 ms, runtime work 119 us avg, 385 us max | so far 54 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:28:01.858 Charades[4046:19196] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 151 us avg, 2291 us max | so far 55 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
I/lx: EGL: 269 frames in 5.0 s (53.7 fps) through Metal, longest gap 208 ms
2026-12-30 06:28:02.859 Charades[4046:19196] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.2 ms, runtime work 105 us avg, 307 us max | so far 56 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:28:03.862 Charades[4046:19196] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 139 us avg, 1946 us max | so far 57 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:28:04.866 Charades[4046:19196] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 110 us avg, 971 us max | so far 58 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
I/lx: EGL: frame 3000 shown on Metal (1206x2334), middle pixel 123,50,0,255
2026-12-30 06:28:05.870 Charades[4046:19196] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.3 ms, runtime work 113 us avg, 263 us max | so far 59 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:28:06.870 Charades[4046:19196] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 104 us avg, 284 us max | so far 60 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
I/lx: EGL: 267 frames in 5.0 s (53.3 fps) through Metal, longest gap 31 ms
2026-12-30 06:28:07.875 Charades[4046:19196] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.1 ms, runtime work 105 us avg, 560 us max | so far 61 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:28:08.878 Charades[4046:19196] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.0 ms, runtime work 145 us avg, 1200 us max | so far 62 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:28:09.879 Charades[4046:19196] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.7 ms, runtime work 160 us avg, 1781 us max | so far 63 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:28:10.882 Charades[4046:19196] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 110 us avg, 387 us max | so far 64 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:28:11.886 Charades[4046:19196] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 121 us avg, 764 us max | so far 65 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
I/lx: EGL: 279 frames in 5.0 s (55.7 fps) through Metal, longest gap 46 ms
2026-12-30 06:28:12.890 Charades[4046:19196] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.3 ms, runtime work 102 us avg, 365 us max | so far 66 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:28:13.895 Charades[4046:19196] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.9 ms, runtime work 101 us avg, 331 us max | so far 67 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:28:14.898 Charades[4046:19196] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.6 ms, runtime work 140 us avg, 988 us max | so far 68 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:28:15.898 Charades[4046:19196] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 106 us avg, 262 us max | so far 69 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:28:16.901 Charades[4046:19196] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 110 us avg, 271 us max | so far 70 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
I/lx: EGL: 287 frames in 5.0 s (57.3 fps) through Metal, longest gap 40 ms
2026-12-30 06:28:17.901 Charades[4046:19196] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.8 ms, runtime work 135 us avg, 953 us max | so far 71 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:28:18.905 Charades[4046:19196] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.6 ms, runtime work 152 us avg, 932 us max | so far 72 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:28:19.906 Charades[4046:19196] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 129 us avg, 573 us max | so far 73 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
## app's system log (last lines, full in sim-applog.log)
2026-12-30 06:27:54.841 Df Charades[4046:4afc] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 92 us avg, 238 us max | so far 48 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:27:55.842 Df Charades[4046:4afc] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.5 ms, runtime work 126 us avg, 493 us max | so far 49 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:27:56.007 E  Charades[4046:4c71] [com.apple.coreaudio:AMCP] <compose failure [shared UUID]>
2026-12-30 06:27:56.847 Df Charades[4046:4afc] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 105 us avg, 529 us max | so far 50 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:27:57.850 Df Charades[4046:4afc] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.4 ms, runtime work 119 us avg, 503 us max | so far 51 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:27:58.854 Df Charades[4046:4afc] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 120 us avg, 505 us max | so far 52 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:27:59.532 A  Charades[4046:4d46] (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) 
2026-12-30 06:27:59.855 Df Charades[4046:4afc] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 100 us avg, 213 us max | so far 53 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:28:00.856 Df Charades[4046:4afc] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.4 ms, runtime work 119 us avg, 385 us max | so far 54 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:28:01.858 Df Charades[4046:4afc] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 151 us avg, 2291 us max | so far 55 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:28:02.859 Df Charades[4046:4afc] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.2 ms, runtime work 105 us avg, 307 us max | so far 56 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:28:03.862 Df Charades[4046:4afc] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 139 us avg, 1946 us max | so far 57 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:28:04.865 Df Charades[4046:4afc] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 110 us avg, 971 us max | so far 58 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:28:05.870 Df Charades[4046:4afc] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.3 ms, runtime work 113 us avg, 263 us max | so far 59 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:28:06.870 Df Charades[4046:4afc] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 104 us avg, 284 us max | so far 60 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:28:07.875 Df Charades[4046:4afc] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.1 ms, runtime work 105 us avg, 560 us max | so far 61 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:28:08.878 Df Charades[4046:4afc] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.0 ms, runtime work 145 us avg, 1200 us max | so far 62 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:28:09.879 Df Charades[4046:4afc] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.7 ms, runtime work 160 us avg, 1781 us max | so far 63 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:28:10.882 Df Charades[4046:4afc] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 110 us avg, 387 us max | so far 64 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:28:11.886 Df Charades[4046:4afc] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 121 us avg, 764 us max | so far 65 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:28:12.890 Df Charades[4046:4afc] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.3 ms, runtime work 102 us avg, 365 us max | so far 66 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:28:13.894 Df Charades[4046:4afc] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.9 ms, runtime work 101 us avg, 331 us max | so far 67 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:28:14.898 Df Charades[4046:4afc] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.6 ms, runtime work 140 us avg, 988 us max | so far 68 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:28:15.898 Df Charades[4046:4afc] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 106 us avg, 262 us max | so far 69 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
2026-12-30 06:28:16.901 Df Charades[4046:4afc] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 110 us avg, 271 us max | so far 70 s drawing, 11 stalls, 3 over 50 ms, longest 444.1 ms, work max 4445 us
## where the time went
+0s start
+6s simulator booted by prep.sh
+16s signed
+20s booted, home screen up
+47s installed
+58s launched
+143s watched 30s
+149s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.4.1
[+8s] simulator F852F897-E237-4900-A00E-504F5C61EED1: booting
[+315s] Pillow install failed
[+316s] frames.swift compile failed (run.sh uses 'swift' instead)
[+424s] simulator booted
