SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.flappybirdb (FlappyBirdB)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.flappybirdb: 3787
launched (try 1)
RESULT: still running after 60s
## first distinct errors (app output, then system log)
sim-console.log:20: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:21: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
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
... and 29 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: first frame 15438 ms after launch, 597 ms after main()
perf: stall 64 ms = app code (taps, posts) 30 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 35 ms (7 views), other 0 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 107 ms (background, from main())
perf: 11 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 64.3 ms, runtime work 107 us avg, 861 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 64.3 ms, work max 861 us
perf: audio session ready in 323 ms (off the main thread)
perf: text input warmed in 41 ms
perf: flat views 4, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.3 ms, runtime work 127 us avg, 130 us max | so far 2 s drawing, 4 stalls, 1 over 50 ms, longest 64.3 ms, work max 861 us
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 146 us avg, 146 us max | so far 3 s drawing, 4 stalls, 1 over 50 ms, longest 64.3 ms, work max 861 us
perf: warmed fallback fonts in 3135 ms (background), each ms: 139 2264 19 30 22 71 0 18 21 13 2 17 23 33 8 0 1 2
perf: 21 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 80 us avg, 149 us max | so far 4 s drawing, 4 stalls, 1 over 50 ms, longest 64.3 ms, work max 861 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 74 us avg, 153 us max | so far 5 s drawing, 4 stalls, 1 over 50 ms, longest 64.3 ms, work max 861 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.4 ms, runtime work 91 us avg, 1045 us max | so far 6 s drawing, 4 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 64 us avg, 135 us max | so far 7 s drawing, 4 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 75 us avg, 165 us max | so far 8 s drawing, 4 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 74 us avg, 231 us max | so far 9 s drawing, 4 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 68 us avg, 162 us max | so far 10 s drawing, 4 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 87 us avg, 260 us max | so far 11 s drawing, 4 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 87 us avg, 330 us max | so far 12 s drawing, 4 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 87 us avg, 166 us max | so far 13 s drawing, 4 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 72 us avg, 154 us max | so far 14 s drawing, 4 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 71 us avg, 163 us max | so far 15 s drawing, 4 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 73 us avg, 222 us max | so far 16 s drawing, 4 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 70 us avg, 171 us max | so far 17 s drawing, 4 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 64 us avg, 133 us max | so far 18 s drawing, 4 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.8 ms, runtime work 80 us avg, 209 us max | so far 19 s drawing, 4 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 81 us avg, 219 us max | so far 20 s drawing, 4 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 47.8 ms, runtime work 77 us avg, 162 us max | so far 21 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 76 us avg, 128 us max | so far 22 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 68 us avg, 137 us max | so far 23 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 78 us avg, 198 us max | so far 24 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 66 us avg, 140 us max | so far 25 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 62 us avg, 141 us max | so far 26 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 74 us avg, 134 us max | so far 27 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 69 us avg, 144 us max | so far 28 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 70 us avg, 163 us max | so far 29 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 63 us avg, 125 us max | so far 30 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 67 us avg, 181 us max | so far 31 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 66 us avg, 129 us max | so far 32 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 64 us avg, 104 us max | so far 33 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 64 us avg, 176 us max | so far 34 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 80 us avg, 173 us max | so far 35 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 67 us avg, 163 us max | so far 36 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 69 us avg, 191 us max | so far 37 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 61 us avg, 117 us max | so far 38 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 61 us avg, 154 us max | so far 39 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 62 us avg, 123 us max | so far 40 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 62 us avg, 127 us max | so far 41 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 66 us avg, 250 us max | so far 42 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 67 us avg, 227 us max | so far 43 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 62 us avg, 120 us max | so far 44 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 66 us avg, 157 us max | so far 45 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 78 us avg, 156 us max | so far 46 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 68 us avg, 142 us max | so far 47 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 66 us avg, 128 us max | so far 48 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 73 us avg, 131 us max | so far 49 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 68 us avg, 109 us max | so far 50 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 60 us avg, 83 us max | so far 51 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 60 us avg, 82 us max | so far 52 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 73 us avg, 181 us max | so far 53 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 72 us avg, 161 us max | so far 54 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 73 us avg, 188 us max | so far 55 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 66 us avg, 117 us max | so far 56 s drawing, 5 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.3 ms, runtime work 77 us avg, 154 us max | so far 57 s drawing, 6 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 69 us avg, 139 us max | so far 58 s drawing, 6 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 87 us avg, 245 us max | so far 59 s drawing, 6 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 77 us avg, 175 us max | so far 60 s drawing, 6 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 83 us avg, 180 us max | so far 61 s drawing, 6 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 85 us avg, 257 us max | so far 62 s drawing, 6 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 84 us avg, 196 us max | so far 63 s drawing, 6 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 80 us avg, 202 us max | so far 64 s drawing, 6 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 71 us avg, 154 us max | so far 65 s drawing, 6 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 79 us avg, 194 us max | so far 66 s drawing, 6 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 70 us avg, 136 us max | so far 67 s drawing, 6 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 86 us avg, 154 us max | so far 68 s drawing, 6 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 79 us avg, 152 us max | so far 69 s drawing, 6 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.0 ms, runtime work 86 us avg, 299 us max | so far 70 s drawing, 6 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.1 ms, runtime work 86 us avg, 300 us max | so far 71 s drawing, 6 stalls, 1 over 50 ms, longest 64.3 ms, work max 1045 us
## last lines of the app's output
2026-12-28 15:32:08.082 FlappyBirdB[3787:17343] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 80 us avg, 164 us max | so far 102 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:09.085 FlappyBirdB[3787:17343] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 73 us avg, 181 us max | so far 103 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:10.087 FlappyBirdB[3787:17343] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 81 us avg, 385 us max | so far 104 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
a32 frames: 38 in 5.1 s, 190 draw calls, 5586 vertices, longest frame 216 ms
2026-12-28 15:32:11.090 FlappyBirdB[3787:17343] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 74 us avg, 210 us max | so far 105 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:12.092 FlappyBirdB[3787:17343] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 71 us avg, 151 us max | so far 106 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:13.094 FlappyBirdB[3787:17343] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 80 us avg, 152 us max | so far 107 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:14.095 FlappyBirdB[3787:17343] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 72 us avg, 133 us max | so far 108 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:15.097 FlappyBirdB[3787:17343] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 72 us avg, 158 us max | so far 109 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
a32 frames: 39 in 5.0 s, 195 draw calls, 5733 vertices, longest frame 179 ms
2026-12-28 15:32:16.097 FlappyBirdB[3787:17343] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 77 us avg, 164 us max | so far 110 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:17.101 FlappyBirdB[3787:17343] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 74 us avg, 173 us max | so far 111 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:18.107 FlappyBirdB[3787:17343] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 75 us avg, 162 us max | so far 112 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:19.109 FlappyBirdB[3787:17343] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 78 us avg, 159 us max | so far 113 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:20.111 FlappyBirdB[3787:17343] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 76 us avg, 152 us max | so far 114 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:21.115 FlappyBirdB[3787:17343] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 80 us avg, 198 us max | so far 115 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
a32 frames: 38 in 5.1 s, 190 draw calls, 5586 vertices, longest frame 217 ms
2026-12-28 15:32:22.115 FlappyBirdB[3787:17343] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 78 us avg, 199 us max | so far 116 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:23.116 FlappyBirdB[3787:17343] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 72 us avg, 120 us max | so far 117 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:24.121 FlappyBirdB[3787:17343] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 70 us avg, 199 us max | so far 118 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:25.125 FlappyBirdB[3787:17343] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 71 us avg, 157 us max | so far 119 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:26.128 FlappyBirdB[3787:17343] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 77 us avg, 191 us max | so far 120 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
a32 frames: 37 in 5.1 s, 185 draw calls, 5439 vertices, longest frame 206 ms
2026-12-28 15:32:27.133 FlappyBirdB[3787:17343] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 78 us avg, 203 us max | so far 121 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:28.134 FlappyBirdB[3787:17343] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 71 us avg, 143 us max | so far 122 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:29.138 FlappyBirdB[3787:17343] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 75 us avg, 157 us max | so far 123 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:30.142 FlappyBirdB[3787:17343] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 82 us avg, 172 us max | so far 124 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:31.144 FlappyBirdB[3787:17343] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 81 us avg, 222 us max | so far 125 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
a32 frames: 34 in 5.0 s, 170 draw calls, 4998 vertices, longest frame 196 ms
2026-12-28 15:32:32.147 FlappyBirdB[3787:17343] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 74 us avg, 152 us max | so far 126 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:33.152 FlappyBirdB[3787:17343] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 76 us avg, 168 us max | so far 127 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:34.153 FlappyBirdB[3787:17343] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 74 us avg, 195 us max | so far 128 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:35.154 FlappyBirdB[3787:17343] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 74 us avg, 187 us max | so far 129 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:36.156 FlappyBirdB[3787:17343] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 78 us avg, 213 us max | so far 130 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
a32 frames: 39 in 5.1 s, 195 draw calls, 5733 vertices, longest frame 185 ms
2026-12-28 15:32:37.160 FlappyBirdB[3787:17343] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 73 us avg, 121 us max | so far 131 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:38.164 FlappyBirdB[3787:17343] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 77 us avg, 211 us max | so far 132 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:39.167 FlappyBirdB[3787:17343] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 71 us avg, 147 us max | so far 133 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:40.170 FlappyBirdB[3787:17343] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 76 us avg, 131 us max | so far 134 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:41.171 FlappyBirdB[3787:17343] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 83 us avg, 156 us max | so far 135 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
## app's system log (last lines, full in sim-applog.log)
2026-12-28 15:32:13.946 Df FlappyBirdB[3787:43bf] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 72 us avg, 133 us max | so far 108 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:14.948 Df FlappyBirdB[3787:43bf] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 72 us avg, 158 us max | so far 109 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:15.948 Df FlappyBirdB[3787:43bf] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 77 us avg, 164 us max | so far 110 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:16.952 Df FlappyBirdB[3787:43bf] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 74 us avg, 173 us max | so far 111 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:17.956 Df FlappyBirdB[3787:43bf] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 75 us avg, 162 us max | so far 112 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:18.959 Df FlappyBirdB[3787:43bf] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 78 us avg, 159 us max | so far 113 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:19.959 Df FlappyBirdB[3787:43bf] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 76 us avg, 152 us max | so far 114 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:20.963 Df FlappyBirdB[3787:43bf] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 80 us avg, 198 us max | so far 115 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:21.963 Df FlappyBirdB[3787:43bf] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 78 us avg, 199 us max | so far 116 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:22.964 Df FlappyBirdB[3787:43bf] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 72 us avg, 120 us max | so far 117 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:23.968 Df FlappyBirdB[3787:43bf] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 70 us avg, 199 us max | so far 118 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:24.971 Df FlappyBirdB[3787:43bf] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 71 us avg, 157 us max | so far 119 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:25.974 Df FlappyBirdB[3787:43bf] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 77 us avg, 191 us max | so far 120 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:26.978 Df FlappyBirdB[3787:43bf] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 78 us avg, 203 us max | so far 121 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:27.979 Df FlappyBirdB[3787:43bf] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 71 us avg, 143 us max | so far 122 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:28.983 Df FlappyBirdB[3787:43bf] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 75 us avg, 157 us max | so far 123 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:29.986 Df FlappyBirdB[3787:43bf] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 82 us avg, 172 us max | so far 124 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:30.987 Df FlappyBirdB[3787:43bf] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 81 us avg, 222 us max | so far 125 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:31.989 Df FlappyBirdB[3787:43bf] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 74 us avg, 152 us max | so far 126 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:32.994 Df FlappyBirdB[3787:43bf] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 76 us avg, 168 us max | so far 127 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:33.995 Df FlappyBirdB[3787:43bf] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 74 us avg, 195 us max | so far 128 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:34.996 Df FlappyBirdB[3787:43bf] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 74 us avg, 187 us max | so far 129 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:35.997 Df FlappyBirdB[3787:43bf] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 78 us avg, 213 us max | so far 130 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:37.000 Df FlappyBirdB[3787:43bf] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 73 us avg, 121 us max | so far 131 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
2026-12-28 15:32:38.004 Df FlappyBirdB[3787:43bf] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 77 us avg, 211 us max | so far 132 s drawing, 10 stalls, 1 over 50 ms, longest 64.3 ms, work max 12884 us
## where the time went
+0s start
+53s simulator booted by prep.sh
+59s signed
+68s booted, home screen up
+96s installed
+126s launched
+254s watched 60s
+266s logs read, done
### prep.sh (background, from job start)
[+5s] AXe ready: v2.4.1
[+6s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+70s] Pillow ready
[+123s] simulator booted
[+140s] frames.swift compiled
[+146s] fps.swift compiled
[+146s] all ready
