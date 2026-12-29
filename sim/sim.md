SUMMARY: FAIL. launched, still running, crash reports 0, steps 9 ok / 4 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.flappybirdapple (FlappyBirdApple)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.flappybirdapple: 28096
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
area app: 402x778 points at 0,62
shot 0-start
tap 27% 79%
shot 1-started
tap 80% 30% (try 2)
tap 80% 30% (input stopped part way: may have gone through)
tap 80% 30% (try 3)
tap 80% 30% FAILED: Error: The input was refused. No input was sent.
tap 80% 30% FAILED: Error: The input was refused. No input was sent.
tap 80% 30% (try 2)
shot 2-flapping
tap 80% 30% (took over 60 s: may have gone through)
tap 80% 30% FAILED: Error: The input was refused. No input was sent.
tap 80% 30% (try 6)
tap 80% 30% (input stopped part way: may have gone through)
tap 80% 30% FAILED: Error: The input was refused. No input was sent.
tap 80% 30% (try 2)
shot 3-flapping-more
shot 4-later
after the steps: still running
fps: median 5, p10 4, best 6 over 54 seconds of motion (377 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
## input errors (last lines)
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
✓ Tap at (321.0, 295.0) completed successfully
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:69: objc[28096]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x1191cc310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-console.log:99: a32: dlsym(vkGetInstanceProcAddr): not found   [x2 similar]
sim-console.log:102: a32: dlsym(ATrace_beginSection): not found
sim-console.log:103: I/Trace: Unable to load NDK tracing APIs
sim-console.log:105: a32: dlsym(glFramebufferTexture3D): not found
sim-console.log:106: a32: dlsym(glGetTexLevelParameterfv): not found
sim-console.log:107: a32: dlsym(glGetTexLevelParameteriv): not found
sim-console.log:108: a32: dlsym(glTexImage2DMultisample): not found
sim-console.log:109: a32: dlsym(glFramebufferTexture): not found
sim-console.log:110: a32: dlsym(glProgramUniform1fv): not found   [x4 similar]
sim-console.log:111: a32: dlsym(glProgramUniform1iv): not found   [x4 similar]
sim-console.log:118: a32: dlsym(glProgramUniformMatrix2fv): not found   [x3 similar]
sim-console.log:121: a32: dlsym(glProgramUniformMatrix2x3fv): not found   [x6 similar]
sim-console.log:127: a32: dlsym(glProgramUniform1uiv): not found   [x4 similar]
sim-console.log:131: a32: dlsym(glBindImageTexture): not found
sim-console.log:132: a32: dlsym(glDispatchCompute): not found
sim-console.log:133: a32: dlsym(glDispatchComputeIndirect): not found
sim-console.log:134: a32: dlsym(glGetProgramInterfaceiv): not found
sim-console.log:135: a32: dlsym(glGetProgramResourceName): not found
sim-console.log:136: a32: dlsym(glGetProgramResourceiv): not found
sim-console.log:137: a32: dlsym(glGetProgramResourceIndex): not found
sim-console.log:138: a32: dlsym(glDrawArraysIndirect): not found
sim-console.log:139: a32: dlsym(glDrawElementsIndirect): not found
... and 28 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 3.6 s (loading the program; ps gives whole seconds)
perf: probe on
perf: warmed the main font in 180 ms (background, from main())
perf: first frame 6133 ms after launch, 2065 ms after main()
perf: startup (ms after main): app delegate 385, didFinishLaunching 781, native libraries 1332, droid start 1488, Application made 1489, providers 1489, Application.onCreate 1497, window 1519, UnityPlayerActivity resumed 1956, UnityPlayerActivity.onCreate 1956, first frame 2065
perf: stall 169 ms = app code (taps, posts) 56 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 135 ms (7 views), other 0 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 71 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (2 views), other 71 ms
perf: stall 105 ms = app code (taps, posts) 53 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
perf: stall 172 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 172 ms
perf: stall 77 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 77 ms
perf: 5 frames, main thread stalls 8 over 16.7 ms, 5 over 50 ms, longest 172.7 ms, runtime work 787 us avg, 3048 us max | so far 1 s drawing, 8 stalls, 5 over 50 ms, longest 172.7 ms, work max 3048 us
perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 55 ms
perf: audio session ready in 348 ms (off the main thread)
perf: stall 54 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 54 ms
perf: flat views 4, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 2 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 54.7 ms, runtime work 175 us avg, 325 us max | so far 2 s drawing, 12 stalls, 7 over 50 ms, longest 172.7 ms, work max 3048 us
perf: warmed fallback fonts in 1487 ms (background), each ms: 338 282 27 193 6 34 0 65 19 9 2 3 3 5 0 1 2 0
perf: text input warmed in 52 ms
perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
perf: 1 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 57.7 ms, runtime work 196 us avg, 196 us max | so far 3 s drawing, 13 stalls, 8 over 50 ms, longest 172.7 ms, work max 3048 us
perf: 4 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 89 us avg, 112 us max | so far 4 s drawing, 13 stalls, 8 over 50 ms, longest 172.7 ms, work max 3048 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 120 us avg, 941 us max | so far 5 s drawing, 13 stalls, 8 over 50 ms, longest 172.7 ms, work max 3048 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 97 us avg, 230 us max | so far 6 s drawing, 13 stalls, 8 over 50 ms, longest 172.7 ms, work max 3048 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 105 us avg, 324 us max | so far 7 s drawing, 13 stalls, 8 over 50 ms, longest 172.7 ms, work max 3048 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.6 ms, runtime work 141 us avg, 2679 us max | so far 8 s drawing, 13 stalls, 8 over 50 ms, longest 172.7 ms, work max 3048 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 109 us avg, 400 us max | so far 9 s drawing, 13 stalls, 8 over 50 ms, longest 172.7 ms, work max 3048 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.0 ms, runtime work 94 us avg, 190 us max | so far 10 s drawing, 13 stalls, 8 over 50 ms, longest 172.7 ms, work max 3048 us
perf: startup at 15 s (ms after main): app delegate 385, didFinishLaunching 781, native libraries 1332, droid start 1488, Application made 1489, providers 1489, Application.onCreate 1497, window 1519, UnityPlayerActivity resumed 1956, UnityPlayerActivity.onCreate 1956, text input warmed 6588
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.4 ms, runtime work 148 us avg, 1568 us max | so far 11 s drawing, 14 stalls, 8 over 50 ms, longest 172.7 ms, work max 3048 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 111 us avg, 1021 us max | so far 12 s drawing, 14 stalls, 8 over 50 ms, longest 172.7 ms, work max 3048 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.2 ms, runtime work 108 us avg, 683 us max | so far 13 s drawing, 14 stalls, 8 over 50 ms, longest 172.7 ms, work max 3048 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.8 ms, runtime work 303 us avg, 9594 us max | so far 14 s drawing, 14 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 101 us avg, 310 us max | so far 15 s drawing, 14 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 99 us avg, 213 us max | so far 16 s drawing, 14 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 114 us avg, 433 us max | so far 17 s drawing, 14 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 95 us avg, 324 us max | so far 18 s drawing, 14 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.2 ms, runtime work 107 us avg, 443 us max | so far 19 s drawing, 14 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 108 us avg, 256 us max | so far 20 s drawing, 14 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 111 us avg, 405 us max | so far 21 s drawing, 14 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.2 ms, runtime work 125 us avg, 874 us max | so far 22 s drawing, 14 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 45.1 ms, runtime work 103 us avg, 259 us max | so far 23 s drawing, 15 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.1 ms, runtime work 104 us avg, 311 us max | so far 24 s drawing, 15 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 113 us avg, 221 us max | so far 25 s drawing, 15 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.7 ms, runtime work 95 us avg, 184 us max | so far 26 s drawing, 16 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 98 us avg, 411 us max | so far 27 s drawing, 16 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 91 us avg, 383 us max | so far 28 s drawing, 16 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 93 us avg, 243 us max | so far 29 s drawing, 16 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 98 us avg, 350 us max | so far 30 s drawing, 16 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 83 us avg, 152 us max | so far 31 s drawing, 16 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 87 us avg, 224 us max | so far 32 s drawing, 16 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 86 us avg, 179 us max | so far 33 s drawing, 16 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 123 us avg, 461 us max | so far 34 s drawing, 16 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 115 us avg, 444 us max | so far 35 s drawing, 16 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 102 us avg, 246 us max | so far 36 s drawing, 16 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 108 us avg, 868 us max | so far 37 s drawing, 16 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 103 us avg, 384 us max | so far 38 s drawing, 16 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 21.5 ms, runtime work 172 us avg, 4075 us max | so far 39 s drawing, 17 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 91 us avg, 178 us max | so far 40 s drawing, 17 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 100 us avg, 183 us max | so far 41 s drawing, 17 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 100 us avg, 337 us max | so far 42 s drawing, 17 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 99 us avg, 221 us max | so far 43 s drawing, 17 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 90 us avg, 179 us max | so far 44 s drawing, 17 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 93 us avg, 229 us max | so far 45 s drawing, 17 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.7 ms, runtime work 126 us avg, 293 us max | so far 46 s drawing, 17 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 106 us avg, 308 us max | so far 47 s drawing, 17 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 114 us avg, 728 us max | so far 48 s drawing, 17 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.2 ms, runtime work 104 us avg, 463 us max | so far 49 s drawing, 17 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.8 ms, runtime work 154 us avg, 2449 us max | so far 50 s drawing, 17 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 102 us avg, 271 us max | so far 51 s drawing, 17 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 102 us avg, 245 us max | so far 52 s drawing, 17 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.4 ms, runtime work 91 us avg, 253 us max | so far 53 s drawing, 17 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 102 us avg, 378 us max | so far 54 s drawing, 17 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.3 ms, runtime work 108 us avg, 1050 us max | so far 55 s drawing, 17 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 87 us avg, 199 us max | so far 56 s drawing, 17 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 56 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 44.2 ms, runtime work 145 us avg, 2610 us max | so far 57 s drawing, 19 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 55 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 29.9 ms, runtime work 124 us avg, 1232 us max | so far 58 s drawing, 22 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 131 us avg, 713 us max | so far 59 s drawing, 22 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.1 ms, runtime work 120 us avg, 367 us max | so far 60 s drawing, 22 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 162 us avg, 1010 us max | so far 61 s drawing, 22 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.4 ms, runtime work 150 us avg, 1927 us max | so far 62 s drawing, 22 stalls, 8 over 50 ms, longest 172.7 ms, work max 9594 us
## last lines of the app's output
2026-12-29 11:05:05.630 FlappyBirdApple[28096:81363] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 81 us avg, 147 us max | so far 786 s drawing, 39 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:06.632 FlappyBirdApple[28096:81363] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 72 us avg, 154 us max | so far 787 s drawing, 39 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:07.635 FlappyBirdApple[28096:81363] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 74 us avg, 151 us max | so far 788 s drawing, 39 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:08.639 FlappyBirdApple[28096:81363] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 80 us avg, 265 us max | so far 789 s drawing, 39 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:09.643 FlappyBirdApple[28096:81363] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 67 us avg, 152 us max | so far 790 s drawing, 39 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:10.643 FlappyBirdApple[28096:81363] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 82 us avg, 153 us max | so far 791 s drawing, 39 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:11.647 FlappyBirdApple[28096:81363] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 67 us avg, 145 us max | so far 792 s drawing, 39 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:12.649 FlappyBirdApple[28096:81363] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 74 us avg, 191 us max | so far 793 s drawing, 39 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:13.650 FlappyBirdApple[28096:81363] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.2 ms, runtime work 67 us avg, 133 us max | so far 794 s drawing, 39 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:14.651 FlappyBirdApple[28096:81363] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 70 us avg, 347 us max | so far 795 s drawing, 39 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:15.652 FlappyBirdApple[28096:81363] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 70 us avg, 269 us max | so far 796 s drawing, 39 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:16.656 FlappyBirdApple[28096:81363] perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 63 us avg, 127 us max | so far 797 s drawing, 39 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:17.656 FlappyBirdApple[28096:81363] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 59 us avg, 151 us max | so far 798 s drawing, 39 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:18.657 FlappyBirdApple[28096:81363] perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.4 ms, runtime work 73 us avg, 231 us max | so far 799 s drawing, 39 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:19.658 FlappyBirdApple[28096:81363] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 69 us avg, 138 us max | so far 800 s drawing, 39 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:20.659 FlappyBirdApple[28096:81363] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 74 us avg, 261 us max | so far 801 s drawing, 39 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:21.667 FlappyBirdApple[28096:81363] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 74 us avg, 234 us max | so far 802 s drawing, 39 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:22.668 FlappyBirdApple[28096:81363] perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 93 us avg, 1119 us max | so far 803 s drawing, 39 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:23.672 FlappyBirdApple[28096:81363] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 87 us avg, 486 us max | so far 804 s drawing, 39 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:24.674 FlappyBirdApple[28096:81363] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 88 us avg, 555 us max | so far 805 s drawing, 39 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:25.325 FlappyBirdApple[28096:81363] perf: touch on com.unity3d.player.UnityPlayer, which took it
2026-12-29 11:05:25.347 FlappyBirdApple[28096:81363] perf: tap to frame 6.1 ms (#ffffffff)
2026-12-29 11:05:25.678 FlappyBirdApple[28096:81363] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.5 ms, runtime work 79 us avg, 330 us max | so far 806 s drawing, 40 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:26.681 FlappyBirdApple[28096:81363] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 79 us avg, 141 us max | so far 807 s drawing, 40 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:27.683 FlappyBirdApple[28096:81363] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.5 ms, runtime work 82 us avg, 136 us max | so far 808 s drawing, 40 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:28.687 FlappyBirdApple[28096:81363] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 84 us avg, 347 us max | so far 809 s drawing, 40 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:29.689 FlappyBirdApple[28096:81363] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 88 us avg, 135 us max | so far 810 s drawing, 40 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:30.693 FlappyBirdApple[28096:81363] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 89 us avg, 345 us max | so far 811 s drawing, 40 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:31.697 FlappyBirdApple[28096:81363] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 86 us avg, 255 us max | so far 812 s drawing, 40 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:32.699 FlappyBirdApple[28096:81363] perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.8 ms, runtime work 78 us avg, 260 us max | so far 813 s drawing, 40 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:33.701 FlappyBirdApple[28096:81363] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.4 ms, runtime work 102 us avg, 831 us max | so far 814 s drawing, 40 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:34.703 FlappyBirdApple[28096:81363] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 66 us avg, 127 us max | so far 815 s drawing, 40 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:35.721 FlappyBirdApple[28096:81363] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 30.2 ms, runtime work 103 us avg, 410 us max | so far 816 s drawing, 41 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:36.722 FlappyBirdApple[28096:81363] perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 24.2 ms, runtime work 95 us avg, 258 us max | so far 817 s drawing, 43 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:37.722 FlappyBirdApple[28096:81363] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 91 us avg, 240 us max | so far 818 s drawing, 43 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:38.724 FlappyBirdApple[28096:81363] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.1 ms, runtime work 118 us avg, 2161 us max | so far 819 s drawing, 43 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:39.727 FlappyBirdApple[28096:81363] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 80 us avg, 146 us max | so far 820 s drawing, 43 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:40.729 FlappyBirdApple[28096:81363] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 84 us avg, 237 us max | so far 821 s drawing, 43 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:41.731 FlappyBirdApple[28096:81363] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 87 us avg, 201 us max | so far 822 s drawing, 43 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:42.731 FlappyBirdApple[28096:81363] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 73 us avg, 142 us max | so far 823 s drawing, 43 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
## app's system log (last lines, full in sim-applog.log)
2026-12-29 11:05:24.972 Df FlappyBirdApple[28096:13dd3] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-29 11:05:24.973 Df FlappyBirdApple[28096:13dd3] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x114250400>; contextId: 0x2F60E1D9
2026-12-29 11:05:24.979 Df FlappyBirdApple[28096:13dd3] perf: tap to frame 6.1 ms (#ffffffff)
2026-12-29 11:05:24.984 Df FlappyBirdApple[28096:13dd3] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x1141acb00; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-29 11:05:25.311 Df FlappyBirdApple[28096:13dd3] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.5 ms, runtime work 79 us avg, 330 us max | so far 806 s drawing, 40 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:26.313 Df FlappyBirdApple[28096:13dd3] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 79 us avg, 141 us max | so far 807 s drawing, 40 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:27.316 Df FlappyBirdApple[28096:13dd3] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.5 ms, runtime work 82 us avg, 136 us max | so far 808 s drawing, 40 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:28.320 Df FlappyBirdApple[28096:13dd3] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 84 us avg, 347 us max | so far 809 s drawing, 40 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:29.322 Df FlappyBirdApple[28096:13dd3] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 88 us avg, 135 us max | so far 810 s drawing, 40 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:30.326 Df FlappyBirdApple[28096:13dd3] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 89 us avg, 345 us max | so far 811 s drawing, 40 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:31.329 Df FlappyBirdApple[28096:13dd3] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 86 us avg, 255 us max | so far 812 s drawing, 40 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:32.332 Df FlappyBirdApple[28096:13dd3] perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.8 ms, runtime work 78 us avg, 260 us max | so far 813 s drawing, 40 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:33.334 Df FlappyBirdApple[28096:13dd3] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.4 ms, runtime work 102 us avg, 831 us max | so far 814 s drawing, 40 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:34.335 Df FlappyBirdApple[28096:13dd3] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 66 us avg, 127 us max | so far 815 s drawing, 40 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:35.353 Df FlappyBirdApple[28096:13dd3] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 30.2 ms, runtime work 103 us avg, 410 us max | so far 816 s drawing, 41 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:35.417 E  FlappyBirdApple[28096:13e71] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 11:05:35.537 E  FlappyBirdApple[28096:13e71] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 11:05:35.598 E  FlappyBirdApple[28096:13e71] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 11:05:36.354 Df FlappyBirdApple[28096:13dd3] perf: 59 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 24.2 ms, runtime work 95 us avg, 258 us max | so far 817 s drawing, 43 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:37.354 Df FlappyBirdApple[28096:13dd3] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 91 us avg, 240 us max | so far 818 s drawing, 43 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:38.356 Df FlappyBirdApple[28096:13dd3] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.1 ms, runtime work 118 us avg, 2161 us max | so far 819 s drawing, 43 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:39.359 Df FlappyBirdApple[28096:13dd3] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 80 us avg, 146 us max | so far 820 s drawing, 43 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:40.362 Df FlappyBirdApple[28096:13dd3] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 84 us avg, 237 us max | so far 821 s drawing, 43 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:41.363 Df FlappyBirdApple[28096:13dd3] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 87 us avg, 201 us max | so far 822 s drawing, 43 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
2026-12-29 11:05:42.363 Df FlappyBirdApple[28096:13dd3] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 73 us avg, 142 us max | so far 823 s drawing, 43 stalls, 9 over 50 ms, longest 172.7 ms, work max 9594 us
## where the time went
+0s start
+0s simulator booted by prep.sh
+2s signed
+2s booted, home screen up
+5s installed
+7s launched
+74s watched 45s
+74s input tool ready
+836s steps done
+871s recording turned into GIF and contact sheet
+876s logs read, done
### prep.sh (background, from job start)
[+6s] AXe ready: v2.4.1
[+8s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+178s] Pillow ready
[+193s] frames.swift compiled
[+201s] fps.swift compiled
[+250s] simulator booted
[+250s] all ready
