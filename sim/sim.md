SUMMARY: PASS. launched, still running, crash reports 0, steps 13 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.flappybird (FlappyBird)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.flappybird: 3695
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
area app: 402x778 points at 0,62
shot 0-start
tap 27% 79% (try 2)
shot 1-started
tap 80% 30%
tap 80% 30%
tap 80% 30%
tap 80% 30%
tap 80% 30%
tap 80% 30%
shot 2-flapping
tap 80% 30%
tap 80% 30%
tap 80% 30%
tap 80% 30%
tap 80% 30%
tap 80% 30%
shot 3-flapping-more
shot 4-later
after the steps: still running
fps: median 51, p10 21, best 53 over 8 seconds of motion (379 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 22 from recording)
RESULT: still running after 30s
memory over 3 min: 516 MB at the end, peak 588 MB (too short a run to see a trend)
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:95: a32: dlsym(vkGetInstanceProcAddr): not found   [x2 similar]
sim-console.log:101: a32: dlsym(ATrace_beginSection): not found
sim-console.log:102: I/Trace: Unable to load NDK tracing APIs
sim-console.log:103: a32: dlsym(glFramebufferTexture3D): not found
sim-console.log:104: a32: dlsym(glGetTexLevelParameterfv): not found
sim-console.log:105: a32: dlsym(glGetTexLevelParameteriv): not found
sim-console.log:106: a32: dlsym(glTexImage2DMultisample): not found
sim-console.log:107: a32: dlsym(glFramebufferTexture): not found
sim-console.log:108: a32: dlsym(glProgramUniform1fv): not found   [x4 similar]
sim-console.log:109: a32: dlsym(glProgramUniform1iv): not found   [x4 similar]
sim-console.log:116: a32: dlsym(glProgramUniformMatrix2fv): not found   [x3 similar]
sim-console.log:119: a32: dlsym(glProgramUniformMatrix2x3fv): not found   [x6 similar]
sim-console.log:125: a32: dlsym(glProgramUniform1uiv): not found   [x4 similar]
sim-console.log:129: a32: dlsym(glBindImageTexture): not found
sim-console.log:130: a32: dlsym(glDispatchCompute): not found
sim-console.log:131: a32: dlsym(glDispatchComputeIndirect): not found
sim-console.log:132: a32: dlsym(glGetProgramInterfaceiv): not found
sim-console.log:133: a32: dlsym(glGetProgramResourceName): not found
sim-console.log:134: a32: dlsym(glGetProgramResourceiv): not found
sim-console.log:135: a32: dlsym(glGetProgramResourceIndex): not found
sim-console.log:136: a32: dlsym(glDrawArraysIndirect): not found
sim-console.log:137: a32: dlsym(glDrawElementsIndirect): not found
sim-console.log:138: a32: dlsym(glMemoryBarrier): not found
... and 83 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 5 s, process start to main() 5.4 s (loading the program; ps gives whole seconds)
perf: probe on
perf: warmed the main font in 77 ms (background, from main())
perf: first frame 11540 ms after launch, 793 ms after main()
perf: startup (ms after main): app delegate 60, didFinishLaunching 134, native libraries 337, droid start 446, Application made 447, providers 447, Application.onCreate 560, window 569, UnityPlayerActivity resumed 750, UnityPlayerActivity.onCreate 753, first frame 793
perf: stall 131 ms = app code (taps, posts) 53 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 47 ms (7 views), other 31 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 11 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 131.3 ms, runtime work 81 us avg, 659 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 131.3 ms, work max 659 us
perf: audio session ready in 236 ms (off the main thread)
perf: flat views 4, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.7 ms, runtime work 156 us avg, 285 us max | so far 2 s drawing, 1 stalls, 1 over 50 ms, longest 131.3 ms, work max 659 us
perf: warmed fallback fonts in 663 ms (background), each ms: 105 83 8 9 5 25 0 8 10 8 0 8 2 0 0 0 0 0
perf: text input warmed in 25 ms
perf: 53 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.9 ms, runtime work 275 us avg, 10167 us max | so far 3 s drawing, 2 stalls, 1 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 65 us avg, 125 us max | so far 4 s drawing, 2 stalls, 1 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 102 us avg, 495 us max | so far 5 s drawing, 2 stalls, 1 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 95 us avg, 355 us max | so far 6 s drawing, 2 stalls, 1 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 101 us avg, 245 us max | so far 7 s drawing, 2 stalls, 1 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 101 us avg, 313 us max | so far 8 s drawing, 2 stalls, 1 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 101 us avg, 217 us max | so far 9 s drawing, 2 stalls, 1 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 120 us avg, 351 us max | so far 10 s drawing, 2 stalls, 1 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 112 us avg, 428 us max | so far 11 s drawing, 2 stalls, 1 over 50 ms, longest 131.3 ms, work max 10167 us
perf: startup at 15 s (ms after main): app delegate 60, didFinishLaunching 134, native libraries 337, droid start 446, Application made 447, providers 447, Application.onCreate 560, window 569, UnityPlayerActivity resumed 750, UnityPlayerActivity.onCreate 753, text input warmed 5603
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 107 us avg, 330 us max | so far 12 s drawing, 2 stalls, 1 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 111 us avg, 376 us max | so far 13 s drawing, 2 stalls, 1 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 103 us avg, 254 us max | so far 14 s drawing, 2 stalls, 1 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 89 us avg, 197 us max | so far 15 s drawing, 2 stalls, 1 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.5 ms, runtime work 137 us avg, 462 us max | so far 16 s drawing, 2 stalls, 1 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.8 ms, runtime work 127 us avg, 346 us max | so far 17 s drawing, 2 stalls, 1 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 123 us avg, 430 us max | so far 18 s drawing, 2 stalls, 1 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 104 us avg, 289 us max | so far 19 s drawing, 2 stalls, 1 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.6 ms, runtime work 108 us avg, 248 us max | so far 20 s drawing, 2 stalls, 1 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 118 us avg, 497 us max | so far 21 s drawing, 2 stalls, 1 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 110 us avg, 510 us max | so far 22 s drawing, 2 stalls, 1 over 50 ms, longest 131.3 ms, work max 10167 us
perf: stall 97 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 97 ms
perf: 54 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 97.8 ms, runtime work 133 us avg, 1168 us max | so far 23 s drawing, 3 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.9 ms, runtime work 124 us avg, 425 us max | so far 24 s drawing, 3 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.8 ms, runtime work 120 us avg, 304 us max | so far 25 s drawing, 3 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 116 us avg, 471 us max | so far 26 s drawing, 3 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.2 ms, runtime work 98 us avg, 287 us max | so far 27 s drawing, 3 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.6 ms, runtime work 118 us avg, 286 us max | so far 28 s drawing, 3 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 189 us avg, 3258 us max | so far 29 s drawing, 3 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 125 us avg, 1130 us max | so far 30 s drawing, 3 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.9 ms, runtime work 105 us avg, 328 us max | so far 31 s drawing, 3 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 110 us avg, 392 us max | so far 32 s drawing, 3 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 116 us avg, 375 us max | so far 33 s drawing, 3 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 109 us avg, 211 us max | so far 34 s drawing, 3 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 117 us avg, 393 us max | so far 35 s drawing, 3 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 112 us avg, 413 us max | so far 36 s drawing, 3 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.8 ms, runtime work 115 us avg, 401 us max | so far 37 s drawing, 3 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 114 us avg, 258 us max | so far 38 s drawing, 3 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 116 us avg, 374 us max | so far 39 s drawing, 3 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 142 us avg, 595 us max | so far 40 s drawing, 3 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.4 ms, runtime work 128 us avg, 740 us max | so far 41 s drawing, 3 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.5 ms, runtime work 141 us avg, 950 us max | so far 42 s drawing, 3 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.5 ms, runtime work 122 us avg, 660 us max | so far 43 s drawing, 4 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.2 ms, runtime work 121 us avg, 546 us max | so far 44 s drawing, 4 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 167 us avg, 1010 us max | so far 45 s drawing, 4 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.4 ms, runtime work 141 us avg, 656 us max | so far 46 s drawing, 4 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 23.3 ms, runtime work 163 us avg, 1276 us max | so far 47 s drawing, 5 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.7 ms, runtime work 153 us avg, 964 us max | so far 48 s drawing, 5 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 148 us avg, 591 us max | so far 49 s drawing, 5 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.8 ms, runtime work 120 us avg, 349 us max | so far 50 s drawing, 5 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 32.9 ms, runtime work 106 us avg, 474 us max | so far 51 s drawing, 6 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.1 ms, runtime work 110 us avg, 427 us max | so far 52 s drawing, 6 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 117 us avg, 665 us max | so far 53 s drawing, 6 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 113 us avg, 691 us max | so far 54 s drawing, 6 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 102 us avg, 245 us max | so far 55 s drawing, 6 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 118 us avg, 280 us max | so far 56 s drawing, 6 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.3 ms, runtime work 104 us avg, 243 us max | so far 57 s drawing, 6 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 94 us avg, 233 us max | so far 58 s drawing, 6 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 101 us avg, 253 us max | so far 59 s drawing, 6 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 128 us avg, 970 us max | so far 60 s drawing, 6 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.6 ms, runtime work 131 us avg, 1586 us max | so far 61 s drawing, 6 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 121 us avg, 244 us max | so far 62 s drawing, 6 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 93 us avg, 194 us max | so far 63 s drawing, 6 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.9 ms, runtime work 108 us avg, 351 us max | so far 64 s drawing, 6 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 116 us avg, 837 us max | so far 65 s drawing, 6 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 105 us avg, 330 us max | so far 66 s drawing, 6 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.5 ms, runtime work 112 us avg, 250 us max | so far 67 s drawing, 6 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 105 us avg, 412 us max | so far 68 s drawing, 6 stalls, 2 over 50 ms, longest 131.3 ms, work max 10167 us
## last lines of the app's output
2026-12-30 07:02:29.767 FlappyBird[3695:17079] perf: touch on com.unity3d.player.UnityPlayer, which took it
2026-12-30 07:02:29.829 FlappyBird[3695:17079] perf: tap to frame 6.5 ms (#ffffffff)
2026-12-30 07:02:29.878 FlappyBird[3695:17079] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.2 ms, runtime work 136 us avg, 484 us max | so far 184 s drawing, 37 stalls, 7 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:30.879 FlappyBird[3695:17079] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.2 ms, runtime work 136 us avg, 487 us max | so far 185 s drawing, 37 stalls, 7 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:31.226 FlappyBird[3695:17079] perf: touch on com.unity3d.player.UnityPlayer, which took it
2026-12-30 07:02:31.287 FlappyBird[3695:17079] perf: tap to frame 6.7 ms (#ffffffff)
2026-12-30 07:02:31.882 FlappyBird[3695:17079] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.5 ms, runtime work 151 us avg, 1734 us max | so far 186 s drawing, 38 stalls, 7 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:32.887 FlappyBird[3695:17079] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.8 ms, runtime work 175 us avg, 1113 us max | so far 187 s drawing, 38 stalls, 7 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:33.441 FlappyBird[3695:17079] perf: touch on com.unity3d.player.UnityPlayer, which took it
2026-12-30 07:02:33.662 FlappyBird[3695:17079] perf: tap to frame 16.9 ms (#ffffffff)
2026-12-30 07:02:33.887 FlappyBird[3695:17079] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 143 us avg, 622 us max | so far 188 s drawing, 38 stalls, 7 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:34.891 FlappyBird[3695:17079] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.3 ms, runtime work 161 us avg, 1277 us max | so far 189 s drawing, 38 stalls, 7 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:34.992 FlappyBird[3695:17079] perf: touch on com.unity3d.player.UnityPlayer, which took it
2026-12-30 07:02:35.051 FlappyBird[3695:17079] perf: tap to frame 14.3 ms (#ffffffff)
2026-12-30 07:02:35.895 FlappyBird[3695:17079] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 113 us avg, 1130 us max | so far 190 s drawing, 38 stalls, 7 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:35.976 FlappyBird[3695:17079] perf: touch on com.unity3d.player.UnityPlayer, which took it
2026-12-30 07:02:36.135 FlappyBird[3695:17079] perf: tap to frame 13.0 ms (#ffffffff)
2026-12-30 07:02:36.899 FlappyBird[3695:17079] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.2 ms, runtime work 99 us avg, 310 us max | so far 191 s drawing, 38 stalls, 7 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:37.174 FlappyBird[3695:17079] perf: touch on com.unity3d.player.UnityPlayer, which took it
2026-12-30 07:02:37.252 FlappyBird[3695:17079] perf: tap to frame 7.8 ms (#ffffffff)
2026-12-30 07:02:37.901 FlappyBird[3695:17079] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 112 us avg, 490 us max | so far 192 s drawing, 38 stalls, 7 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:38.904 FlappyBird[3695:17079] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 103 us avg, 699 us max | so far 193 s drawing, 38 stalls, 7 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:39.909 FlappyBird[3695:17079] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 104 us avg, 445 us max | so far 194 s drawing, 38 stalls, 7 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:40.911 FlappyBird[3695:17079] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 103 us avg, 213 us max | so far 195 s drawing, 38 stalls, 7 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:41.915 FlappyBird[3695:17079] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 155 us avg, 3174 us max | so far 196 s drawing, 38 stalls, 7 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:42.918 FlappyBird[3695:17079] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 112 us avg, 315 us max | so far 197 s drawing, 38 stalls, 7 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:43.922 FlappyBird[3695:17079] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.3 ms, runtime work 96 us avg, 400 us max | so far 198 s drawing, 38 stalls, 7 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:44.855 FlappyBird[3695:17079] perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 51 ms
2026-12-30 07:02:44.926 FlappyBird[3695:17079] perf: 56 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 51.0 ms, runtime work 87 us avg, 142 us max | so far 199 s drawing, 40 stalls, 8 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:45.928 FlappyBird[3695:17079] perf: 55 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 30.6 ms, runtime work 94 us avg, 386 us max | so far 200 s drawing, 42 stalls, 8 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:46.928 FlappyBird[3695:17079] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 100 us avg, 225 us max | so far 201 s drawing, 42 stalls, 8 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:47.930 FlappyBird[3695:17079] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 110 us avg, 297 us max | so far 202 s drawing, 42 stalls, 8 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:48.929 FlappyBird[3695:17079] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.5 ms, runtime work 108 us avg, 575 us max | so far 203 s drawing, 43 stalls, 8 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:49.934 FlappyBird[3695:17079] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.0 ms, runtime work 114 us avg, 584 us max | so far 204 s drawing, 43 stalls, 8 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:50.938 FlappyBird[3695:17079] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 143 us avg, 1191 us max | so far 205 s drawing, 43 stalls, 8 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:51.939 FlappyBird[3695:17079] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 22.0 ms, runtime work 129 us avg, 1421 us max | so far 206 s drawing, 44 stalls, 8 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:52.941 FlappyBird[3695:17079] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.1 ms, runtime work 133 us avg, 1357 us max | so far 207 s drawing, 44 stalls, 8 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:53.942 FlappyBird[3695:17079] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 108 us avg, 424 us max | so far 208 s drawing, 44 stalls, 8 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:54.946 FlappyBird[3695:17079] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 120 us avg, 992 us max | so far 209 s drawing, 44 stalls, 8 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:55.951 FlappyBird[3695:17079] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.2 ms, runtime work 128 us avg, 990 us max | so far 210 s drawing, 45 stalls, 8 over 50 ms, longest 492.4 ms, work max 10167 us
## app's system log (last lines, full in sim-applog.log)
2026-12-30 07:02:37.251 Df FlappyBird[3695:42b7] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-30 07:02:37.252 Df FlappyBird[3695:42b7] perf: tap to frame 7.8 ms (#ffffffff)
2026-12-30 07:02:37.275 Df FlappyBird[3695:42b7] [com.apple.UIKit:KeyboardFocusAssistant] <compose failure [shared UUID]>
2026-12-30 07:02:37.901 Df FlappyBird[3695:42b7] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 112 us avg, 490 us max | so far 192 s drawing, 38 stalls, 7 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:38.904 Df FlappyBird[3695:42b7] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 103 us avg, 699 us max | so far 193 s drawing, 38 stalls, 7 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:39.909 Df FlappyBird[3695:42b7] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 104 us avg, 445 us max | so far 194 s drawing, 38 stalls, 7 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:40.911 Df FlappyBird[3695:42b7] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 103 us avg, 213 us max | so far 195 s drawing, 38 stalls, 7 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:41.915 Df FlappyBird[3695:42b7] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 155 us avg, 3174 us max | so far 196 s drawing, 38 stalls, 7 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:42.918 Df FlappyBird[3695:42b7] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 112 us avg, 315 us max | so far 197 s drawing, 38 stalls, 7 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:43.922 Df FlappyBird[3695:42b7] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.3 ms, runtime work 96 us avg, 400 us max | so far 198 s drawing, 38 stalls, 7 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:44.855 Df FlappyBird[3695:42b7] perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 51 ms
2026-12-30 07:02:44.885 E  FlappyBird[3695:4314] [com.apple.coreaudio:AMCP] <compose failure [shared UUID]>
2026-12-30 07:02:44.926 Df FlappyBird[3695:42b7] perf: 56 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 51.0 ms, runtime work 87 us avg, 142 us max | so far 199 s drawing, 40 stalls, 8 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:45.108 E  FlappyBird[3695:4314] [com.apple.coreaudio:AMCP] <compose failure [shared UUID]>
2026-12-30 07:02:45.928 Df FlappyBird[3695:42b7] perf: 55 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 30.6 ms, runtime work 94 us avg, 386 us max | so far 200 s drawing, 42 stalls, 8 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:46.928 Df FlappyBird[3695:42b7] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 100 us avg, 225 us max | so far 201 s drawing, 42 stalls, 8 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:47.929 Df FlappyBird[3695:42b7] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 110 us avg, 297 us max | so far 202 s drawing, 42 stalls, 8 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:48.929 Df FlappyBird[3695:42b7] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.5 ms, runtime work 108 us avg, 575 us max | so far 203 s drawing, 43 stalls, 8 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:49.933 Df FlappyBird[3695:42b7] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.0 ms, runtime work 114 us avg, 584 us max | so far 204 s drawing, 43 stalls, 8 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:50.938 Df FlappyBird[3695:42b7] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 143 us avg, 1191 us max | so far 205 s drawing, 43 stalls, 8 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:51.939 Df FlappyBird[3695:42b7] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 22.0 ms, runtime work 129 us avg, 1421 us max | so far 206 s drawing, 44 stalls, 8 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:52.941 Df FlappyBird[3695:42b7] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.1 ms, runtime work 133 us avg, 1357 us max | so far 207 s drawing, 44 stalls, 8 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:53.942 Df FlappyBird[3695:42b7] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 108 us avg, 424 us max | so far 208 s drawing, 44 stalls, 8 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:54.946 Df FlappyBird[3695:42b7] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 120 us avg, 992 us max | so far 209 s drawing, 44 stalls, 8 over 50 ms, longest 492.4 ms, work max 10167 us
2026-12-30 07:02:55.950 Df FlappyBird[3695:42b7] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.2 ms, runtime work 128 us avg, 990 us max | so far 210 s drawing, 45 stalls, 8 over 50 ms, longest 492.4 ms, work max 10167 us
## where the time went
+0s start
+2s simulator booted by prep.sh
+5s signed
+18s booted, home screen up
+42s installed
+50s launched
+134s watched 30s
+134s input tool ready
+267s steps done
+595s recording turned into GIF and contact sheet
+603s logs read, done
### prep.sh (background, from job start)
[+6s] AXe ready: v2.4.1
[+7s] simulator F852F897-E237-4900-A00E-504F5C61EED1: booting
[+281s] Pillow ready
[+286s] simulator booted
[+307s] frames.swift compile failed (run.sh uses 'swift' instead)
[+359s] fps.swift compiled
[+360s] all ready
