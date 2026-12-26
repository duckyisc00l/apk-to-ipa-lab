SUMMARY: PASS. launched, still running, crash reports 0, steps 8 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.flappybird (FlappyBird)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.flappybird: 3578
launched (try 1)
## input steps
input tool: axe v2.3.0
screen: 402x874 points (steps may give X and Y in points or as 50%)
area app: 402x778 points at 0,62
shot 0-start
tap 27% 79%
shot 1-started
tap 50% 50%
tap 50% 50%
tap 50% 50%
tap 50% 50%
shot 2-flapping
tap 50% 50%
tap 50% 50%
tap 50% 50%
shot 3-flapping-more
shot 4-later
after the steps: still running
fps: median 3, p10 3, best 5 over 48 seconds of motion (374 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 60s
## first distinct errors (app output, then system log)
sim-console.log:4: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:5: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:93: a32: dlsym(vkGetInstanceProcAddr): not found   [x2 similar]
sim-console.log:95: a32: dlsym(ATrace_beginSection): not found
sim-console.log:96: I/Trace: Unable to load NDK tracing APIs
sim-console.log:98: a32: dlsym(glFramebufferTexture3D): not found
sim-console.log:99: a32: dlsym(glGetTexLevelParameterfv): not found
sim-console.log:100: a32: dlsym(glGetTexLevelParameteriv): not found
sim-console.log:101: a32: dlsym(glTexImage2DMultisample): not found
sim-console.log:102: a32: dlsym(glFramebufferTexture): not found
sim-console.log:103: a32: dlsym(glProgramUniform1fv): not found   [x4 similar]
sim-console.log:104: a32: dlsym(glProgramUniform1iv): not found   [x4 similar]
sim-console.log:111: a32: dlsym(glProgramUniformMatrix2fv): not found   [x3 similar]
sim-console.log:114: a32: dlsym(glProgramUniformMatrix2x3fv): not found   [x6 similar]
sim-console.log:120: a32: dlsym(glProgramUniform1uiv): not found   [x4 similar]
sim-console.log:124: a32: dlsym(glBindImageTexture): not found
sim-console.log:125: a32: dlsym(glDispatchCompute): not found
sim-console.log:126: a32: dlsym(glDispatchComputeIndirect): not found
sim-console.log:127: a32: dlsym(glGetProgramInterfaceiv): not found
sim-console.log:128: a32: dlsym(glGetProgramResourceName): not found
sim-console.log:129: a32: dlsym(glGetProgramResourceiv): not found
sim-console.log:130: a32: dlsym(glGetProgramResourceIndex): not found
sim-console.log:131: a32: dlsym(glDrawArraysIndirect): not found
sim-console.log:132: a32: dlsym(glDrawElementsIndirect): not found
sim-console.log:133: a32: dlsym(glMemoryBarrier): not found
... and 77 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: warmed the main font in 302 ms (background, from main())
perf: first frame 12659 ms after launch, 1919 ms after main()
perf: stall 360 ms = app code (taps, posts) 76 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 69 ms (7 views), other 214 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 7 frames, main thread stalls 4 over 16.7 ms, 1 over 50 ms, longest 360.4 ms, runtime work 230 us avg, 1261 us max | so far 1 s drawing, 4 stalls, 1 over 50 ms, longest 360.4 ms, work max 1261 us
perf: text input warmed in 200 ms
perf: stall 206 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 206 ms
perf: audio session ready in 560 ms (off the main thread)
perf: warmed fallback fonts in 1139 ms (background), each ms: 370 137 29 15 30 74 1 13 1 23 11 5 4 1 0 2 1 0
perf: flat views 4, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 2 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.3 ms, runtime work 113 us avg, 169 us max | so far 2 s drawing, 8 stalls, 2 over 50 ms, longest 360.4 ms, work max 1261 us
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 116 us avg, 116 us max | so far 3 s drawing, 8 stalls, 2 over 50 ms, longest 360.4 ms, work max 1261 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.1 ms, runtime work 286 us avg, 10165 us max | so far 4 s drawing, 8 stalls, 2 over 50 ms, longest 360.4 ms, work max 10165 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 101 us avg, 546 us max | so far 5 s drawing, 8 stalls, 2 over 50 ms, longest 360.4 ms, work max 10165 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.2 ms, runtime work 102 us avg, 275 us max | so far 6 s drawing, 8 stalls, 2 over 50 ms, longest 360.4 ms, work max 10165 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 112 us avg, 937 us max | so far 7 s drawing, 8 stalls, 2 over 50 ms, longest 360.4 ms, work max 10165 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.8 ms, runtime work 89 us avg, 228 us max | so far 8 s drawing, 8 stalls, 2 over 50 ms, longest 360.4 ms, work max 10165 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.5 ms, runtime work 93 us avg, 260 us max | so far 9 s drawing, 9 stalls, 2 over 50 ms, longest 360.4 ms, work max 10165 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 82 us avg, 161 us max | so far 10 s drawing, 9 stalls, 2 over 50 ms, longest 360.4 ms, work max 10165 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 84 us avg, 250 us max | so far 11 s drawing, 9 stalls, 2 over 50 ms, longest 360.4 ms, work max 10165 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 144 us avg, 3795 us max | so far 12 s drawing, 9 stalls, 2 over 50 ms, longest 360.4 ms, work max 10165 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.9 ms, runtime work 103 us avg, 472 us max | so far 13 s drawing, 9 stalls, 2 over 50 ms, longest 360.4 ms, work max 10165 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 86 us avg, 380 us max | so far 14 s drawing, 9 stalls, 2 over 50 ms, longest 360.4 ms, work max 10165 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 129 us avg, 640 us max | so far 15 s drawing, 9 stalls, 2 over 50 ms, longest 360.4 ms, work max 10165 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 105 us avg, 987 us max | so far 16 s drawing, 9 stalls, 2 over 50 ms, longest 360.4 ms, work max 10165 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 79 us avg, 153 us max | so far 17 s drawing, 9 stalls, 2 over 50 ms, longest 360.4 ms, work max 10165 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.6 ms, runtime work 87 us avg, 187 us max | so far 18 s drawing, 9 stalls, 2 over 50 ms, longest 360.4 ms, work max 10165 us
perf: stall 73 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 73 ms
perf: 57 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 73.2 ms, runtime work 94 us avg, 275 us max | so far 19 s drawing, 10 stalls, 3 over 50 ms, longest 360.4 ms, work max 10165 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 90 us avg, 240 us max | so far 20 s drawing, 10 stalls, 3 over 50 ms, longest 360.4 ms, work max 10165 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.1 ms, runtime work 112 us avg, 248 us max | so far 21 s drawing, 10 stalls, 3 over 50 ms, longest 360.4 ms, work max 10165 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 125 us avg, 869 us max | so far 22 s drawing, 10 stalls, 3 over 50 ms, longest 360.4 ms, work max 10165 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 86 us avg, 170 us max | so far 23 s drawing, 10 stalls, 3 over 50 ms, longest 360.4 ms, work max 10165 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 21.7 ms, runtime work 394 us avg, 18011 us max | so far 24 s drawing, 11 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 113 us avg, 1596 us max | so far 25 s drawing, 11 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 105 us avg, 685 us max | so far 26 s drawing, 11 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 115 us avg, 304 us max | so far 27 s drawing, 11 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.5 ms, runtime work 89 us avg, 243 us max | so far 28 s drawing, 11 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 95 us avg, 262 us max | so far 29 s drawing, 11 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 124 us avg, 401 us max | so far 30 s drawing, 11 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 115 us avg, 358 us max | so far 31 s drawing, 11 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 100 us avg, 242 us max | so far 32 s drawing, 11 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 117 us avg, 417 us max | so far 33 s drawing, 11 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 93 us avg, 270 us max | so far 34 s drawing, 11 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 92 us avg, 362 us max | so far 35 s drawing, 11 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 83 us avg, 178 us max | so far 36 s drawing, 11 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 94 us avg, 233 us max | so far 37 s drawing, 11 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 99 us avg, 274 us max | so far 38 s drawing, 11 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 116 us avg, 300 us max | so far 39 s drawing, 11 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.3 ms, runtime work 367 us avg, 15622 us max | so far 40 s drawing, 12 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.5 ms, runtime work 103 us avg, 288 us max | so far 41 s drawing, 12 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 89 us avg, 164 us max | so far 42 s drawing, 12 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 102 us avg, 351 us max | so far 43 s drawing, 12 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 127 us avg, 720 us max | so far 44 s drawing, 12 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 104 us avg, 821 us max | so far 45 s drawing, 12 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.7 ms, runtime work 86 us avg, 272 us max | so far 46 s drawing, 12 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 28.8 ms, runtime work 106 us avg, 302 us max | so far 47 s drawing, 13 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 104 us avg, 301 us max | so far 48 s drawing, 13 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 22.9 ms, runtime work 117 us avg, 304 us max | so far 49 s drawing, 14 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 108 us avg, 382 us max | so far 50 s drawing, 14 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.4 ms, runtime work 103 us avg, 351 us max | so far 51 s drawing, 14 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 93 us avg, 212 us max | so far 52 s drawing, 14 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 109 us avg, 267 us max | so far 53 s drawing, 14 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 104 us avg, 531 us max | so far 54 s drawing, 14 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 22.8 ms, runtime work 92 us avg, 203 us max | so far 55 s drawing, 15 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.7 ms, runtime work 104 us avg, 247 us max | so far 56 s drawing, 15 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.1 ms, runtime work 146 us avg, 1215 us max | so far 57 s drawing, 15 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 115 us avg, 464 us max | so far 58 s drawing, 15 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 95 us avg, 184 us max | so far 59 s drawing, 15 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 111 us avg, 358 us max | so far 60 s drawing, 15 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 88 us avg, 183 us max | so far 61 s drawing, 15 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 91 us avg, 178 us max | so far 62 s drawing, 15 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 91 us avg, 198 us max | so far 63 s drawing, 15 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.5 ms, runtime work 88 us avg, 161 us max | so far 64 s drawing, 15 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 97 us avg, 271 us max | so far 65 s drawing, 15 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 88 us avg, 239 us max | so far 66 s drawing, 15 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 90 us avg, 175 us max | so far 67 s drawing, 15 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 86 us avg, 195 us max | so far 68 s drawing, 15 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 96 us avg, 186 us max | so far 69 s drawing, 15 stalls, 3 over 50 ms, longest 360.4 ms, work max 18011 us
## last lines of the app's output
2026-12-26 01:32:25.105 FlappyBird[3578:17387] perf: touch on com.unity3d.player.UnityPlayer, which took it
2026-12-26 01:32:25.122 FlappyBird[3578:17387] perf: tap to frame 3.6 ms (#ffffffff)
2026-12-26 01:32:25.495 FlappyBird[3578:17387] perf: 53 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 120.3 ms, runtime work 97 us avg, 292 us max | so far 248 s drawing, 41 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:26.488 FlappyBird[3578:17387] perf: touch on com.unity3d.player.UnityPlayer, which took it
2026-12-26 01:32:26.499 FlappyBird[3578:17387] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 85 us avg, 242 us max | so far 249 s drawing, 41 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:26.510 FlappyBird[3578:17387] perf: tap to frame 9.6 ms (#ffffffff)
2026-12-26 01:32:27.503 FlappyBird[3578:17387] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 87 us avg, 184 us max | so far 250 s drawing, 41 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:28.506 FlappyBird[3578:17387] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 94 us avg, 226 us max | so far 251 s drawing, 41 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:29.508 FlappyBird[3578:17387] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 114 us avg, 515 us max | so far 252 s drawing, 41 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:30.512 FlappyBird[3578:17387] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 108 us avg, 347 us max | so far 253 s drawing, 41 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:31.514 FlappyBird[3578:17387] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.4 ms, runtime work 110 us avg, 309 us max | so far 254 s drawing, 41 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:31.928 FlappyBird[3578:17387] perf: touch on com.unity3d.player.UnityPlayer, which took it
2026-12-26 01:32:31.931 FlappyBird[3578:17387] perf: tap to frame 1.7 ms (#ffffffff)
2026-12-26 01:32:32.519 FlappyBird[3578:17387] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.2 ms, runtime work 117 us avg, 354 us max | so far 255 s drawing, 41 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:33.521 FlappyBird[3578:17387] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 103 us avg, 421 us max | so far 256 s drawing, 41 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:33.857 FlappyBird[3578:17387] perf: touch on com.unity3d.player.UnityPlayer, which took it
2026-12-26 01:32:33.878 FlappyBird[3578:17387] perf: tap to frame 19.4 ms (#ffffffff)
2026-12-26 01:32:34.523 FlappyBird[3578:17387] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 25.3 ms, runtime work 102 us avg, 266 us max | so far 257 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:35.525 FlappyBird[3578:17387] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 113 us avg, 446 us max | so far 258 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:35.992 FlappyBird[3578:17387] perf: touch on com.unity3d.player.UnityPlayer, which took it
2026-12-26 01:32:36.017 FlappyBird[3578:17387] perf: tap to frame 12.0 ms (#ffffffff)
2026-12-26 01:32:36.525 FlappyBird[3578:17387] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.7 ms, runtime work 135 us avg, 509 us max | so far 259 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:37.529 FlappyBird[3578:17387] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.7 ms, runtime work 104 us avg, 344 us max | so far 260 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:38.533 FlappyBird[3578:17387] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 92 us avg, 247 us max | so far 261 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:39.535 FlappyBird[3578:17387] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.0 ms, runtime work 160 us avg, 2276 us max | so far 262 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:40.537 FlappyBird[3578:17387] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 111 us avg, 244 us max | so far 263 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:41.539 FlappyBird[3578:17387] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 98 us avg, 231 us max | so far 264 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:42.543 FlappyBird[3578:17387] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 110 us avg, 487 us max | so far 265 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:43.545 FlappyBird[3578:17387] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 100 us avg, 435 us max | so far 266 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:44.550 FlappyBird[3578:17387] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 103 us avg, 225 us max | so far 267 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:45.553 FlappyBird[3578:17387] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 95 us avg, 194 us max | so far 268 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:46.556 FlappyBird[3578:17387] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 94 us avg, 197 us max | so far 269 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:47.560 FlappyBird[3578:17387] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 103 us avg, 322 us max | so far 270 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:48.566 FlappyBird[3578:17387] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.6 ms, runtime work 104 us avg, 405 us max | so far 271 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:49.567 FlappyBird[3578:17387] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.9 ms, runtime work 156 us avg, 3576 us max | so far 272 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:50.568 FlappyBird[3578:17387] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 113 us avg, 215 us max | so far 273 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:51.570 FlappyBird[3578:17387] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 129 us avg, 1614 us max | so far 274 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:52.572 FlappyBird[3578:17387] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 104 us avg, 333 us max | so far 275 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:53.576 FlappyBird[3578:17387] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 105 us avg, 245 us max | so far 276 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:54.579 FlappyBird[3578:17387] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 105 us avg, 822 us max | so far 277 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
## app's system log (last lines, full in sim-applog.log)
2026-12-26 01:32:36.001 Df FlappyBird[3578:43eb] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-26 01:32:36.001 Df FlappyBird[3578:43eb] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-26 01:32:36.001 Df FlappyBird[3578:43eb] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-26 01:32:36.002 Df FlappyBird[3578:43eb] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-26 01:32:36.017 Df FlappyBird[3578:43eb] perf: tap to frame 12.0 ms (#ffffffff)
2026-12-26 01:32:36.089 Df FlappyBird[3578:43eb] [com.apple.UIKit:KeyboardFocusAssistant] <compose failure [shared UUID]>
2026-12-26 01:32:36.525 Df FlappyBird[3578:43eb] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.7 ms, runtime work 135 us avg, 509 us max | so far 259 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:37.529 Df FlappyBird[3578:43eb] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.7 ms, runtime work 104 us avg, 344 us max | so far 260 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:38.533 Df FlappyBird[3578:43eb] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 92 us avg, 247 us max | so far 261 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:39.535 Df FlappyBird[3578:43eb] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.0 ms, runtime work 160 us avg, 2276 us max | so far 262 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:40.537 Df FlappyBird[3578:43eb] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 111 us avg, 244 us max | so far 263 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:41.539 Df FlappyBird[3578:43eb] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 98 us avg, 231 us max | so far 264 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:42.543 Df FlappyBird[3578:43eb] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 110 us avg, 487 us max | so far 265 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:43.545 Df FlappyBird[3578:43eb] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 100 us avg, 435 us max | so far 266 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:44.550 Df FlappyBird[3578:43eb] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 103 us avg, 225 us max | so far 267 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:45.553 Df FlappyBird[3578:43eb] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 95 us avg, 194 us max | so far 268 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:46.556 Df FlappyBird[3578:43eb] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 94 us avg, 197 us max | so far 269 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:47.560 Df FlappyBird[3578:43eb] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 103 us avg, 322 us max | so far 270 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:48.566 Df FlappyBird[3578:43eb] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.6 ms, runtime work 104 us avg, 405 us max | so far 271 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:49.567 Df FlappyBird[3578:43eb] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.9 ms, runtime work 156 us avg, 3576 us max | so far 272 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:50.568 Df FlappyBird[3578:43eb] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 113 us avg, 215 us max | so far 273 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:51.570 Df FlappyBird[3578:43eb] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 129 us avg, 1614 us max | so far 274 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:52.572 Df FlappyBird[3578:43eb] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 104 us avg, 333 us max | so far 275 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:53.575 Df FlappyBird[3578:43eb] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 105 us avg, 245 us max | so far 276 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
2026-12-26 01:32:54.579 Df FlappyBird[3578:43eb] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 105 us avg, 822 us max | so far 277 s drawing, 42 stalls, 9 over 50 ms, longest 592.1 ms, work max 18011 us
## where the time went
+0s start
+4s simulator booted by prep.sh
+7s signed
+19s booted, home screen up
+48s installed
+60s launched
+193s watched 60s
+193s input tool ready
+349s steps done
+537s recording turned into GIF and contact sheet
+545s logs read, done
### prep.sh (background, from job start)
[+2s] AXe ready: v2.3.0
[+6s] simulator F852F897-E237-4900-A00E-504F5C61EED1: booting
[+308s] frames.swift compile failed (run.sh uses 'swift' instead)
[+308s] Pillow install failed
[+322s] simulator booted
[+464s] fps.swift compiled
[+464s] all ready
