SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.flappybirdb (FlappyBirdB)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.flappybirdb: 5230
launched (try 1)
RESULT: still running after 60s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:92: a32: dlsym(vkGetInstanceProcAddr): not found   [x2 similar]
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
... and 28 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: first frame 5257 ms after launch, 1379 ms after main()
perf: stall 50 ms = app code (taps, posts) 23 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 57 ms (7 views), other 0 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 289 ms (background, from main())
perf: 11 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 50.9 ms, runtime work 178 us avg, 1485 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 50.9 ms, work max 1485 us
perf: audio session ready in 268 ms (off the main thread)
perf: flat views 4, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: text input warmed in 98 ms
perf: stall 101 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 101 ms
perf: 3 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 101.8 ms, runtime work 149 us avg, 323 us max | so far 2 s drawing, 4 stalls, 2 over 50 ms, longest 101.8 ms, work max 1485 us
perf: warmed fallback fonts in 773 ms (background), each ms: 123 71 10 11 4 16 0 4 27 9 62 4 28 1 0 0 1 0
perf: 44 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 90 us avg, 214 us max | so far 3 s drawing, 4 stalls, 2 over 50 ms, longest 101.8 ms, work max 1485 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 81 us avg, 327 us max | so far 4 s drawing, 4 stalls, 2 over 50 ms, longest 101.8 ms, work max 1485 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 83 us avg, 229 us max | so far 5 s drawing, 4 stalls, 2 over 50 ms, longest 101.8 ms, work max 1485 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 132 us avg, 1729 us max | so far 6 s drawing, 4 stalls, 2 over 50 ms, longest 101.8 ms, work max 1729 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.6 ms, runtime work 84 us avg, 265 us max | so far 7 s drawing, 4 stalls, 2 over 50 ms, longest 101.8 ms, work max 1729 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 90 us avg, 219 us max | so far 8 s drawing, 4 stalls, 2 over 50 ms, longest 101.8 ms, work max 1729 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 99 us avg, 226 us max | so far 9 s drawing, 4 stalls, 2 over 50 ms, longest 101.8 ms, work max 1729 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.0 ms, runtime work 84 us avg, 180 us max | so far 10 s drawing, 4 stalls, 2 over 50 ms, longest 101.8 ms, work max 1729 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 80 us avg, 148 us max | so far 11 s drawing, 4 stalls, 2 over 50 ms, longest 101.8 ms, work max 1729 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 83 us avg, 167 us max | so far 12 s drawing, 4 stalls, 2 over 50 ms, longest 101.8 ms, work max 1729 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 82 us avg, 314 us max | so far 13 s drawing, 4 stalls, 2 over 50 ms, longest 101.8 ms, work max 1729 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 75 us avg, 135 us max | so far 14 s drawing, 4 stalls, 2 over 50 ms, longest 101.8 ms, work max 1729 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 74 us avg, 163 us max | so far 15 s drawing, 4 stalls, 2 over 50 ms, longest 101.8 ms, work max 1729 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 78 us avg, 172 us max | so far 16 s drawing, 4 stalls, 2 over 50 ms, longest 101.8 ms, work max 1729 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 77 us avg, 160 us max | so far 17 s drawing, 4 stalls, 2 over 50 ms, longest 101.8 ms, work max 1729 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.5 ms, runtime work 77 us avg, 232 us max | so far 18 s drawing, 4 stalls, 2 over 50 ms, longest 101.8 ms, work max 1729 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 65 us avg, 137 us max | so far 19 s drawing, 4 stalls, 2 over 50 ms, longest 101.8 ms, work max 1729 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 67 us avg, 165 us max | so far 20 s drawing, 4 stalls, 2 over 50 ms, longest 101.8 ms, work max 1729 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 70 us avg, 155 us max | so far 21 s drawing, 4 stalls, 2 over 50 ms, longest 101.8 ms, work max 1729 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 80 us avg, 234 us max | so far 22 s drawing, 4 stalls, 2 over 50 ms, longest 101.8 ms, work max 1729 us
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 40.9 ms, runtime work 79 us avg, 147 us max | so far 23 s drawing, 5 stalls, 2 over 50 ms, longest 101.8 ms, work max 1729 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.9 ms, runtime work 90 us avg, 421 us max | so far 24 s drawing, 5 stalls, 2 over 50 ms, longest 101.8 ms, work max 1729 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 90 us avg, 203 us max | so far 25 s drawing, 5 stalls, 2 over 50 ms, longest 101.8 ms, work max 1729 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.1 ms, runtime work 276 us avg, 10118 us max | so far 26 s drawing, 5 stalls, 2 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 114 us avg, 370 us max | so far 27 s drawing, 5 stalls, 2 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 95 us avg, 252 us max | so far 28 s drawing, 5 stalls, 2 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 84 us avg, 210 us max | so far 29 s drawing, 5 stalls, 2 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 78 us avg, 193 us max | so far 30 s drawing, 5 stalls, 2 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 84 us avg, 199 us max | so far 31 s drawing, 5 stalls, 2 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 95 us avg, 207 us max | so far 32 s drawing, 5 stalls, 2 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 103 us avg, 283 us max | so far 33 s drawing, 5 stalls, 2 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 95 us avg, 214 us max | so far 34 s drawing, 5 stalls, 2 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 111 us avg, 349 us max | so far 35 s drawing, 5 stalls, 2 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 93 us avg, 227 us max | so far 36 s drawing, 5 stalls, 2 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 76 us avg, 208 us max | so far 37 s drawing, 5 stalls, 2 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 86 us avg, 238 us max | so far 38 s drawing, 5 stalls, 2 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 25.7 ms, runtime work 123 us avg, 2250 us max | so far 39 s drawing, 6 stalls, 2 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 89 us avg, 185 us max | so far 40 s drawing, 6 stalls, 2 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 104 us avg, 508 us max | so far 41 s drawing, 6 stalls, 2 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 106 us avg, 256 us max | so far 42 s drawing, 6 stalls, 2 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 78 us avg, 145 us max | so far 43 s drawing, 6 stalls, 2 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 84 us avg, 242 us max | so far 44 s drawing, 6 stalls, 2 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 90 us avg, 218 us max | so far 45 s drawing, 6 stalls, 2 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 93 us avg, 249 us max | so far 46 s drawing, 6 stalls, 2 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 91 us avg, 242 us max | so far 47 s drawing, 6 stalls, 2 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 107 us avg, 286 us max | so far 48 s drawing, 6 stalls, 2 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 81 us avg, 186 us max | so far 49 s drawing, 6 stalls, 2 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.7 ms, runtime work 88 us avg, 325 us max | so far 50 s drawing, 6 stalls, 2 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.0 ms, runtime work 95 us avg, 361 us max | so far 51 s drawing, 6 stalls, 2 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 88 us avg, 223 us max | so far 52 s drawing, 6 stalls, 2 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 94 us avg, 224 us max | so far 53 s drawing, 6 stalls, 2 over 50 ms, longest 101.8 ms, work max 10118 us
perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 51 ms
perf: 58 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 51.8 ms, runtime work 88 us avg, 244 us max | so far 54 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 96 us avg, 221 us max | so far 55 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 107 us avg, 957 us max | so far 56 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 120 us avg, 563 us max | so far 57 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 88 us avg, 183 us max | so far 58 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 79 us avg, 285 us max | so far 59 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 83 us avg, 163 us max | so far 60 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 83 us avg, 313 us max | so far 61 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 77 us avg, 163 us max | so far 62 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 84 us avg, 159 us max | so far 63 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 88 us avg, 260 us max | so far 64 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 92 us avg, 217 us max | so far 65 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 103 us avg, 312 us max | so far 66 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 105 us avg, 950 us max | so far 67 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 102 us avg, 275 us max | so far 68 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10118 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.6 ms, runtime work 86 us avg, 533 us max | so far 69 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10118 us
## last lines of the app's output
2026-12-26 01:29:00.017 FlappyBirdB[5230:20529] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 105 us avg, 1066 us max | so far 116 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:01.020 FlappyBirdB[5230:20529] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 78 us avg, 630 us max | so far 117 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:02.021 FlappyBirdB[5230:20529] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 65 us avg, 94 us max | so far 118 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:03.023 FlappyBirdB[5230:20529] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 69 us avg, 142 us max | so far 119 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
a32 frames: 128 in 5.0 s, 640 draw calls, 18816 vertices, longest frame 79 ms
2026-12-26 01:29:04.024 FlappyBirdB[5230:20529] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 69 us avg, 169 us max | so far 120 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:05.027 FlappyBirdB[5230:20529] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.4 ms, runtime work 68 us avg, 237 us max | so far 121 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:06.032 FlappyBirdB[5230:20529] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 74 us avg, 184 us max | so far 122 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:07.036 FlappyBirdB[5230:20529] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 71 us avg, 163 us max | so far 123 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:08.039 FlappyBirdB[5230:20529] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 74 us avg, 151 us max | so far 124 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
a32 frames: 126 in 5.0 s, 630 draw calls, 18522 vertices, longest frame 66 ms
2026-12-26 01:29:09.042 FlappyBirdB[5230:20529] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 73 us avg, 264 us max | so far 125 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:10.046 FlappyBirdB[5230:20529] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 67 us avg, 152 us max | so far 126 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:11.048 FlappyBirdB[5230:20529] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 69 us avg, 154 us max | so far 127 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:12.052 FlappyBirdB[5230:20529] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 68 us avg, 142 us max | so far 128 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:13.054 FlappyBirdB[5230:20529] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.1 ms, runtime work 66 us avg, 157 us max | so far 129 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
a32 frames: 128 in 5.0 s, 640 draw calls, 18816 vertices, longest frame 69 ms
2026-12-26 01:29:14.057 FlappyBirdB[5230:20529] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 68 us avg, 160 us max | so far 130 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:15.062 FlappyBirdB[5230:20529] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.9 ms, runtime work 72 us avg, 221 us max | so far 131 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:16.067 FlappyBirdB[5230:20529] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 65 us avg, 134 us max | so far 132 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:17.068 FlappyBirdB[5230:20529] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 68 us avg, 157 us max | so far 133 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:18.069 FlappyBirdB[5230:20529] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 65 us avg, 128 us max | so far 134 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
a32 frames: 125 in 5.0 s, 625 draw calls, 18375 vertices, longest frame 79 ms
2026-12-26 01:29:19.073 FlappyBirdB[5230:20529] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 77 us avg, 200 us max | so far 135 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:20.077 FlappyBirdB[5230:20529] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 71 us avg, 146 us max | so far 136 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:21.078 FlappyBirdB[5230:20529] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 73 us avg, 201 us max | so far 137 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
I/lx: EGL: frame 3000 shown (375x647), middle pixel 87,201,111,255
2026-12-26 01:29:22.083 FlappyBirdB[5230:20529] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 70 us avg, 150 us max | so far 138 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:23.088 FlappyBirdB[5230:20529] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 73 us avg, 184 us max | so far 139 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
a32 frames: 118 in 5.0 s, 590 draw calls, 17346 vertices, longest frame 352 ms
2026-12-26 01:29:24.090 FlappyBirdB[5230:20529] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 73 us avg, 158 us max | so far 140 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:25.092 FlappyBirdB[5230:20529] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 85 us avg, 564 us max | so far 141 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:26.096 FlappyBirdB[5230:20529] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 79 us avg, 216 us max | so far 142 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:27.099 FlappyBirdB[5230:20529] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 74 us avg, 239 us max | so far 143 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:28.100 FlappyBirdB[5230:20529] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.8 ms, runtime work 100 us avg, 1112 us max | so far 144 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
a32 frames: 116 in 5.0 s, 580 draw calls, 17052 vertices, longest frame 139 ms
2026-12-26 01:29:29.102 FlappyBirdB[5230:20529] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 75 us avg, 182 us max | so far 145 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:30.105 FlappyBirdB[5230:20529] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 95 us avg, 278 us max | so far 146 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:31.108 FlappyBirdB[5230:20529] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 85 us avg, 240 us max | so far 147 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:32.112 FlappyBirdB[5230:20529] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 93 us avg, 190 us max | so far 148 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
## app's system log (last lines, full in sim-applog.log)
2026-12-26 01:29:07.840 Df FlappyBirdB[5230:5031] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 74 us avg, 151 us max | so far 124 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:08.843 Df FlappyBirdB[5230:5031] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 73 us avg, 264 us max | so far 125 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:09.847 Df FlappyBirdB[5230:5031] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 67 us avg, 152 us max | so far 126 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:10.848 Df FlappyBirdB[5230:5031] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 69 us avg, 154 us max | so far 127 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:11.852 Df FlappyBirdB[5230:5031] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 68 us avg, 142 us max | so far 128 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:12.852 Df FlappyBirdB[5230:5031] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.1 ms, runtime work 66 us avg, 157 us max | so far 129 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:13.855 Df FlappyBirdB[5230:5031] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 68 us avg, 160 us max | so far 130 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:14.860 Df FlappyBirdB[5230:5031] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.9 ms, runtime work 72 us avg, 221 us max | so far 131 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:15.864 Df FlappyBirdB[5230:5031] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 65 us avg, 134 us max | so far 132 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:16.865 Df FlappyBirdB[5230:5031] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 68 us avg, 157 us max | so far 133 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:17.865 Df FlappyBirdB[5230:5031] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 65 us avg, 128 us max | so far 134 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:18.869 Df FlappyBirdB[5230:5031] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 77 us avg, 200 us max | so far 135 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:19.873 Df FlappyBirdB[5230:5031] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 71 us avg, 146 us max | so far 136 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:20.873 Df FlappyBirdB[5230:5031] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 73 us avg, 201 us max | so far 137 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:21.877 Df FlappyBirdB[5230:5031] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 70 us avg, 150 us max | so far 138 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:22.882 Df FlappyBirdB[5230:5031] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 73 us avg, 184 us max | so far 139 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:23.883 Df FlappyBirdB[5230:5031] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 73 us avg, 158 us max | so far 140 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:24.205 Df FlappyBirdB[5230:5088] (libAudioDSP.dylib) cannot migrate AudioUnit assets for current process
2026-12-26 01:29:24.885 Df FlappyBirdB[5230:5031] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 85 us avg, 564 us max | so far 141 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:25.889 Df FlappyBirdB[5230:5031] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 79 us avg, 216 us max | so far 142 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:26.891 Df FlappyBirdB[5230:5031] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 74 us avg, 239 us max | so far 143 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:27.892 Df FlappyBirdB[5230:5031] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.8 ms, runtime work 100 us avg, 1112 us max | so far 144 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:28.893 Df FlappyBirdB[5230:5031] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 75 us avg, 182 us max | so far 145 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:29.895 Df FlappyBirdB[5230:5031] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 95 us avg, 278 us max | so far 146 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
2026-12-26 01:29:30.898 Df FlappyBirdB[5230:5031] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 85 us avg, 240 us max | so far 147 s drawing, 7 stalls, 3 over 50 ms, longest 101.8 ms, work max 10143 us
## where the time went
+0s start
+19s simulator booted by prep.sh
+26s signed
+33s booted, home screen up
+56s installed
+62s launched
+152s watched 60s
+215s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.3.0
[+7s] simulator 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F: booting
[+12s] Pillow ready
[+239s] simulator booted
[+258s] frames.swift compiled
[+266s] fps.swift compiled
[+266s] all ready
