SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.charades (Charades)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.charades: 6730
launched (try 1)
RESULT: still running after 60s
## first distinct errors (app output, then system log)
sim-console.log:3: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:4: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:55: lx-jni: Java exception seen by native code: java.io.FileNotFoundException: /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/11C4DD93-0552-4A6E-9156-405BE1DD4B2E/Documents/droid-data/external/Android/obb/com.feliarroyo.charades/main.1.com.feliarroyo.charades.obb: open failed: ENOENT (No such file or directory)
sim-console.log:108: lx: dlsym glFramebufferTexture3D: not found
sim-console.log:109: lx: dlsym glGetTexLevelParameterfv: not found
sim-console.log:110: lx: dlsym glGetTexLevelParameteriv: not found
sim-console.log:111: lx: dlsym glTexImage2DMultisample: not found
sim-console.log:112: lx: dlsym glFramebufferTexture: not found
sim-console.log:113: lx: dlsym glProgramUniform1fv: not found   [x4 similar]
sim-console.log:114: lx: dlsym glProgramUniform1iv: not found   [x4 similar]
sim-console.log:121: lx: dlsym glProgramUniformMatrix2fv: not found   [x3 similar]
sim-console.log:124: lx: dlsym glProgramUniformMatrix2x3fv: not found   [x6 similar]
sim-console.log:130: lx: dlsym glProgramUniform1uiv: not found   [x2 similar]
sim-console.log:161: D/Unity: Adaptive Performance unable to load function APerformanceHint_getManager
sim-console.log:162: D/Unity: Adaptive Performance unable to load function APerformanceHint_createSession
sim-console.log:163: D/Unity: Adaptive Performance unable to load function APerformanceHint_reportActualWorkDuration
sim-console.log:164: D/Unity: Adaptive Performance unable to load function APerformanceHint_updateTargetWorkDuration
sim-console.log:165: D/Unity: Adaptive Performance unable to load function APerformanceHint_closeSession
sim-console.log:166: D/Unity: Adaptive Performance unable to load function APerformanceHint_getPreferredUpdateRateNanos
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:79: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:93: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:146: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:147: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:237: [com.apple.avfaudio:avae]      AVAudioIONodeImpl.mm:235   Engine@0x114bab240: associating with audio session (0x0), error -10879
... and 2 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: first frame 2925 ms after launch, 633 ms after main()
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 160 ms (background, from main())
perf: 7 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 41.5 ms, runtime work 195 us avg, 611 us max | so far 1 s drawing, 2 stalls, 0 over 50 ms, longest 41.5 ms, work max 611 us
perf: audio session ready in 305 ms (off the main thread)
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: text input warmed in 73 ms
perf: stall 79 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 79 ms
perf: 1 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 79.0 ms, runtime work 164 us avg, 164 us max | so far 2 s drawing, 5 stalls, 1 over 50 ms, longest 79.0 ms, work max 611 us
perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 51 us avg, 68 us max | so far 3 s drawing, 5 stalls, 1 over 50 ms, longest 79.0 ms, work max 611 us
perf: warmed fallback fonts in 1280 ms (background), each ms: 264 168 31 10 11 29 0 91 11 18 43 10 47 28 37 2 0 0
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 60 us avg, 148 us max | so far 4 s drawing, 5 stalls, 1 over 50 ms, longest 79.0 ms, work max 611 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 73 us avg, 252 us max | so far 5 s drawing, 5 stalls, 1 over 50 ms, longest 79.0 ms, work max 611 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 83 us avg, 235 us max | so far 6 s drawing, 5 stalls, 1 over 50 ms, longest 79.0 ms, work max 611 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 95 us avg, 234 us max | so far 7 s drawing, 5 stalls, 1 over 50 ms, longest 79.0 ms, work max 611 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 76 us avg, 223 us max | so far 8 s drawing, 5 stalls, 1 over 50 ms, longest 79.0 ms, work max 611 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 98 us avg, 400 us max | so far 9 s drawing, 5 stalls, 1 over 50 ms, longest 79.0 ms, work max 611 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.7 ms, runtime work 93 us avg, 217 us max | so far 10 s drawing, 5 stalls, 1 over 50 ms, longest 79.0 ms, work max 611 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 64 us avg, 134 us max | so far 11 s drawing, 5 stalls, 1 over 50 ms, longest 79.0 ms, work max 611 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 67 us avg, 252 us max | so far 12 s drawing, 5 stalls, 1 over 50 ms, longest 79.0 ms, work max 611 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.4 ms, runtime work 88 us avg, 516 us max | so far 13 s drawing, 5 stalls, 1 over 50 ms, longest 79.0 ms, work max 611 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 83 us avg, 372 us max | so far 14 s drawing, 5 stalls, 1 over 50 ms, longest 79.0 ms, work max 611 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.7 ms, runtime work 83 us avg, 323 us max | so far 15 s drawing, 5 stalls, 1 over 50 ms, longest 79.0 ms, work max 611 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 72 us avg, 164 us max | so far 16 s drawing, 5 stalls, 1 over 50 ms, longest 79.0 ms, work max 611 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 74 us avg, 268 us max | so far 17 s drawing, 5 stalls, 1 over 50 ms, longest 79.0 ms, work max 611 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 74 us avg, 264 us max | so far 18 s drawing, 5 stalls, 1 over 50 ms, longest 79.0 ms, work max 611 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.7 ms, runtime work 116 us avg, 380 us max | so far 19 s drawing, 5 stalls, 1 over 50 ms, longest 79.0 ms, work max 611 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 81 us avg, 291 us max | so far 20 s drawing, 5 stalls, 1 over 50 ms, longest 79.0 ms, work max 611 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 63 us avg, 143 us max | so far 21 s drawing, 5 stalls, 1 over 50 ms, longest 79.0 ms, work max 611 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 71 us avg, 626 us max | so far 22 s drawing, 5 stalls, 1 over 50 ms, longest 79.0 ms, work max 626 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 75 us avg, 170 us max | so far 23 s drawing, 5 stalls, 1 over 50 ms, longest 79.0 ms, work max 626 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 66 us avg, 361 us max | so far 24 s drawing, 5 stalls, 1 over 50 ms, longest 79.0 ms, work max 626 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 96 us avg, 942 us max | so far 25 s drawing, 5 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 72 us avg, 290 us max | so far 26 s drawing, 5 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
perf: 60 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.7 ms, runtime work 67 us avg, 185 us max | so far 27 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 71 us avg, 197 us max | so far 28 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 55 us avg, 118 us max | so far 29 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 61 us avg, 149 us max | so far 30 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 54 us avg, 129 us max | so far 31 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 54 us avg, 126 us max | so far 32 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 54 us avg, 188 us max | so far 33 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 56 us avg, 157 us max | so far 34 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 53 us avg, 132 us max | so far 35 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 65 us avg, 159 us max | so far 36 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 67 us avg, 362 us max | so far 37 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 61 us avg, 153 us max | so far 38 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 67 us avg, 225 us max | so far 39 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.4 ms, runtime work 82 us avg, 213 us max | so far 40 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 65 us avg, 205 us max | so far 41 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 57 us avg, 138 us max | so far 42 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 48 us avg, 194 us max | so far 43 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 59 us avg, 176 us max | so far 44 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 59 us avg, 184 us max | so far 45 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 53 us avg, 134 us max | so far 46 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 60 us avg, 129 us max | so far 47 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 50 us avg, 94 us max | so far 48 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 49 us avg, 98 us max | so far 49 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.0 ms, runtime work 54 us avg, 135 us max | so far 50 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 54 us avg, 129 us max | so far 51 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 55 us avg, 154 us max | so far 52 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 53 us avg, 132 us max | so far 53 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 48 us avg, 212 us max | so far 54 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 53 us avg, 176 us max | so far 55 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 58 us avg, 245 us max | so far 56 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 77 us avg, 1314 us max | so far 57 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 77 us avg, 276 us max | so far 58 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 59 us avg, 182 us max | so far 59 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 54 us avg, 145 us max | so far 60 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 83 us avg, 301 us max | so far 61 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 58 us avg, 158 us max | so far 62 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 63 us avg, 160 us max | so far 63 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 58 us avg, 146 us max | so far 64 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 61 us avg, 206 us max | so far 65 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 55 us avg, 144 us max | so far 66 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 62 us avg, 210 us max | so far 67 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 66 us avg, 215 us max | so far 68 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 68 us avg, 154 us max | so far 69 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 63 us avg, 233 us max | so far 70 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 68 us avg, 1115 us max | so far 71 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
## last lines of the app's output
    at android.media.AudioTrack.write(AudioTrack.java:126)
    at android.media.AudioTrack.write(AudioTrack.java:116)
    at org.fmod.FMODAudioDevice.run(Unknown Source)
    at java.lang.Thread.run(Thread.java)
2026-12-26 00:21:23.595 Charades[6730:25368] droid-thread: UnityChoreographer WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:21488)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:157)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java)
    at java.util.concurrent.DelayQueue.take(DelayQueue.java:188)
    at android.os.Looper.loop(Looper.java:43)
    at android.os.HandlerThread.run(HandlerThread.java:12)
2026-12-26 00:21:23.781 Charades[6730:25288] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 49 us avg, 98 us max | so far 49 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
2026-12-26 00:21:24.785 Charades[6730:25288] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.0 ms, runtime work 54 us avg, 135 us max | so far 50 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
2026-12-26 00:21:25.788 Charades[6730:25288] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 54 us avg, 129 us max | so far 51 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
2026-12-26 00:21:26.791 Charades[6730:25288] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 55 us avg, 154 us max | so far 52 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
2026-12-26 00:21:27.794 Charades[6730:25288] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 53 us avg, 132 us max | so far 53 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
2026-12-26 00:21:28.795 Charades[6730:25288] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 48 us avg, 212 us max | so far 54 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
2026-12-26 00:21:29.798 Charades[6730:25288] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 53 us avg, 176 us max | so far 55 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
2026-12-26 00:21:30.799 Charades[6730:25288] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 58 us avg, 245 us max | so far 56 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
2026-12-26 00:21:31.800 Charades[6730:25288] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 77 us avg, 1314 us max | so far 57 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
2026-12-26 00:21:32.803 Charades[6730:25288] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 77 us avg, 276 us max | so far 58 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
I/lx: EGL: frame 3000 shown (402x778), middle pixel 44,56,108,0
2026-12-26 00:21:33.804 Charades[6730:25288] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 59 us avg, 182 us max | so far 59 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
2026-12-26 00:21:34.806 Charades[6730:25288] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 54 us avg, 145 us max | so far 60 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
2026-12-26 00:21:35.808 Charades[6730:25288] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 83 us avg, 301 us max | so far 61 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
2026-12-26 00:21:36.810 Charades[6730:25288] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 58 us avg, 158 us max | so far 62 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
2026-12-26 00:21:37.813 Charades[6730:25288] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 63 us avg, 160 us max | so far 63 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
2026-12-26 00:21:38.815 Charades[6730:25288] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 58 us avg, 146 us max | so far 64 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
2026-12-26 00:21:39.819 Charades[6730:25288] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 61 us avg, 206 us max | so far 65 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
2026-12-26 00:21:40.824 Charades[6730:25288] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 55 us avg, 144 us max | so far 66 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
2026-12-26 00:21:41.824 Charades[6730:25288] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 62 us avg, 210 us max | so far 67 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
2026-12-26 00:21:42.828 Charades[6730:25288] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 66 us avg, 215 us max | so far 68 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
2026-12-26 00:21:43.832 Charades[6730:25288] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 68 us avg, 154 us max | so far 69 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
2026-12-26 00:21:44.833 Charades[6730:25288] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 63 us avg, 233 us max | so far 70 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
2026-12-26 00:21:45.836 Charades[6730:25288] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 68 us avg, 1115 us max | so far 71 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
2026-12-26 00:21:46.839 Charades[6730:25288] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 64 us avg, 258 us max | so far 72 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
2026-12-26 00:21:47.841 Charades[6730:25288] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 57 us avg, 230 us max | so far 73 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
2026-12-26 00:21:48.842 Charades[6730:25288] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 80 us avg, 290 us max | so far 74 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
## app's system log (last lines, full in sim-applog.log)
2026-12-26 00:21:23.616 Df Charades[6730:62c8] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 49 us avg, 98 us max | so far 49 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
2026-12-26 00:21:24.620 Df Charades[6730:62c8] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.0 ms, runtime work 54 us avg, 135 us max | so far 50 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
2026-12-26 00:21:25.622 Df Charades[6730:62c8] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 54 us avg, 129 us max | so far 51 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
2026-12-26 00:21:26.625 Df Charades[6730:62c8] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 55 us avg, 154 us max | so far 52 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
2026-12-26 00:21:27.628 Df Charades[6730:62c8] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 53 us avg, 132 us max | so far 53 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
2026-12-26 00:21:28.628 Df Charades[6730:62c8] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 48 us avg, 212 us max | so far 54 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
2026-12-26 00:21:29.630 Df Charades[6730:62c8] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 53 us avg, 176 us max | so far 55 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
2026-12-26 00:21:30.631 Df Charades[6730:62c8] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 58 us avg, 245 us max | so far 56 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 942 us
2026-12-26 00:21:31.632 Df Charades[6730:62c8] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 77 us avg, 1314 us max | so far 57 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
2026-12-26 00:21:32.634 Df Charades[6730:62c8] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 77 us avg, 276 us max | so far 58 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
2026-12-26 00:21:33.635 Df Charades[6730:62c8] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 59 us avg, 182 us max | so far 59 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
2026-12-26 00:21:34.636 Df Charades[6730:62c8] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 54 us avg, 145 us max | so far 60 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
2026-12-26 00:21:35.638 Df Charades[6730:62c8] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 83 us avg, 301 us max | so far 61 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
2026-12-26 00:21:36.639 Df Charades[6730:62c8] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 58 us avg, 158 us max | so far 62 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
2026-12-26 00:21:37.642 Df Charades[6730:62c8] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 63 us avg, 160 us max | so far 63 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
2026-12-26 00:21:38.643 Df Charades[6730:62c8] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 58 us avg, 146 us max | so far 64 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
2026-12-26 00:21:39.646 Df Charades[6730:62c8] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 61 us avg, 206 us max | so far 65 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
2026-12-26 00:21:40.651 Df Charades[6730:62c8] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 55 us avg, 144 us max | so far 66 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
2026-12-26 00:21:41.651 Df Charades[6730:62c8] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 62 us avg, 210 us max | so far 67 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
2026-12-26 00:21:42.654 Df Charades[6730:62c8] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 66 us avg, 215 us max | so far 68 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
2026-12-26 00:21:43.658 Df Charades[6730:62c8] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 68 us avg, 154 us max | so far 69 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
2026-12-26 00:21:44.658 Df Charades[6730:62c8] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 63 us avg, 233 us max | so far 70 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
2026-12-26 00:21:45.661 Df Charades[6730:62c8] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 68 us avg, 1115 us max | so far 71 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
2026-12-26 00:21:46.663 Df Charades[6730:62c8] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 64 us avg, 258 us max | so far 72 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
2026-12-26 00:21:47.664 Df Charades[6730:62c8] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 57 us avg, 230 us max | so far 73 s drawing, 6 stalls, 1 over 50 ms, longest 79.0 ms, work max 1314 us
## where the time went
+0s start
+0s simulator booted by prep.sh
+6s signed
+6s booted, home screen up
+18s installed
+23s launched
+95s watched 60s
+99s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.3.0
[+8s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+79s] Pillow ready
[+169s] simulator booted
[+181s] frames.swift compiled
[+184s] fps.swift compiled
[+184s] all ready
