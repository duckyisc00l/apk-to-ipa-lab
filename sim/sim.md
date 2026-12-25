SUMMARY: PASS. launched, still running, crash reports 0, steps 3 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.colorblockjam (ColorBlockJam)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.colorblockjam: 5907
launched (try 1)
## input steps
input tool: axe v2.3.0
screen: 375x667 points (steps may give X and Y in points or as 50%)
area app: 375x647 points at 0,20
shot 0-start
tap 50% 72% (input stopped part way: may have gone through)
shot 1-boosters
tap 50% 63% (input stopped part way: may have gone through)
shot 1b-level
tap 50% 50% (try 4)
shot 2-tapped
shot 3-later
after the steps: still running
fps: median 6, p10 5, best 9 over 62 seconds of motion (925 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-console.log:106: lx: dlsym glFramebufferTexture3D: not found
sim-console.log:107: lx: dlsym glGetTexLevelParameterfv: not found
sim-console.log:108: lx: dlsym glGetTexLevelParameteriv: not found
sim-console.log:109: lx: dlsym glTexImage2DMultisample: not found
sim-console.log:110: lx: dlsym glFramebufferTexture: not found
sim-console.log:111: lx: dlsym glProgramUniform1fv: not found   [x4 similar]
sim-console.log:112: lx: dlsym glProgramUniform1iv: not found   [x4 similar]
sim-console.log:119: lx: dlsym glProgramUniformMatrix2fv: not found   [x3 similar]
sim-console.log:122: lx: dlsym glProgramUniformMatrix2x3fv: not found   [x6 similar]
sim-console.log:128: lx: dlsym glProgramUniform1uiv: not found   [x2 similar]
sim-console.log:155: lx-jni: Java exception seen by native code: java.lang.UnsatisfiedLinkError: dlopen(/Users/runner/Library/Developer/CoreSimulator/Devices/223EC9CF-EABB-42DE-BEB3-C4F77EDC478F/data/Containers/Bundle/Application/617CF824-E354-4944-AFAA-E200EEF5EB88/ColorBlockJam.app/droid/liblib_burst_0_0.so, 0x0005): tried: '/Library/Developer/CoreSimulator/Volumes/iOS_23C54/Library/Developer/CoreSimulator/Profiles/
sim-applog.log:7: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:82: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:96: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:144: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:145: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:233: [com.apple.avfaudio:avae]      AVAudioIONodeImpl.mm:235   Engine@0x600003755e00: associating with audio session (0x0), error -10879
sim-applog.log:263: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1459  Could not load preset file, invalid model/product name!
sim-applog.log:315: [com.apple.locationd.Legacy:Generic_deprecated] could not read user kCFPreferencesCurrentUser uid/gid
sim-applog.log:325: [com.apple.locationd.Core:Core] {"msg":"file does not exist... clearing", "file":/Library/Developer/CoreSimulator/Volumes/iOS_23C54/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.2.simruntime/Contents/Resources/RuntimeRoot/private/var/Managed Preferences/kCFPreferencesCurrentUser/com.apple.CoreMotion.plist, "error":Error Domain=NSCocoaErrorDomain Code=260 "The file “com.apple.CoreMotion.
## smoothness (perf probe)
perf: probe on
perf: first frame 6343 ms after launch, 1033 ms after main()
perf: stall 50 ms = app code (taps, posts) 8 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 73 ms (8 views), other 0 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 251 ms (background, from main())
perf: 7 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 50.4 ms, runtime work 308 us avg, 941 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 50.4 ms, work max 941 us
perf: audio session ready in 338 ms (off the main thread)
perf: text input warmed in 90 ms
perf: stall 94 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 94 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: warmed fallback fonts in 851 ms (background), each ms: 247 117 12 8 10 23 0 5 7 6 4 3 1 0 4 0 0 0
perf: 20 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 79 us avg, 189 us max | so far 2 s drawing, 5 stalls, 2 over 50 ms, longest 50.4 ms, work max 941 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 67 us avg, 176 us max | so far 3 s drawing, 5 stalls, 2 over 50 ms, longest 50.4 ms, work max 941 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.2 ms, runtime work 71 us avg, 242 us max | so far 4 s drawing, 5 stalls, 2 over 50 ms, longest 50.4 ms, work max 941 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.4 ms, runtime work 98 us avg, 2104 us max | so far 5 s drawing, 5 stalls, 2 over 50 ms, longest 50.4 ms, work max 2104 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.0 ms, runtime work 58 us avg, 160 us max | so far 6 s drawing, 5 stalls, 2 over 50 ms, longest 50.4 ms, work max 2104 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 69 us avg, 255 us max | so far 7 s drawing, 5 stalls, 2 over 50 ms, longest 50.4 ms, work max 2104 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 70 us avg, 248 us max | so far 8 s drawing, 5 stalls, 2 over 50 ms, longest 50.4 ms, work max 2104 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 69 us avg, 324 us max | so far 9 s drawing, 5 stalls, 2 over 50 ms, longest 50.4 ms, work max 2104 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 56 us avg, 181 us max | so far 10 s drawing, 5 stalls, 2 over 50 ms, longest 50.4 ms, work max 2104 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.8 ms, runtime work 153 us avg, 4908 us max | so far 11 s drawing, 6 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 62 us avg, 144 us max | so far 12 s drawing, 6 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 27.9 ms, runtime work 60 us avg, 158 us max | so far 13 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 53 us avg, 292 us max | so far 14 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 56 us avg, 147 us max | so far 15 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 59 us avg, 164 us max | so far 16 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 68 us avg, 132 us max | so far 17 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 71 us avg, 187 us max | so far 18 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 60 us avg, 169 us max | so far 19 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 61 us avg, 202 us max | so far 20 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 54 us avg, 112 us max | so far 21 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 56 us avg, 115 us max | so far 22 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 53 us avg, 98 us max | so far 23 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 63 us avg, 219 us max | so far 24 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 63 us avg, 277 us max | so far 25 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.7 ms, runtime work 77 us avg, 287 us max | so far 26 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 71 us avg, 284 us max | so far 27 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 62 us avg, 153 us max | so far 28 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 125 us avg, 2669 us max | so far 29 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 71 us avg, 356 us max | so far 30 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 61 us avg, 118 us max | so far 31 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 59 us avg, 163 us max | so far 32 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 65 us avg, 149 us max | so far 33 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 75 us avg, 393 us max | so far 34 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 60 us avg, 166 us max | so far 35 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 61 us avg, 136 us max | so far 36 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 73 us avg, 158 us max | so far 37 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.7 ms, runtime work 68 us avg, 152 us max | so far 38 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 68 us avg, 193 us max | so far 39 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 90 us avg, 409 us max | so far 40 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 75 us avg, 331 us max | so far 41 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 63 us avg, 147 us max | so far 42 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 73 us avg, 144 us max | so far 43 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 57 us avg, 128 us max | so far 44 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 58 us avg, 139 us max | so far 45 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 65 us avg, 284 us max | so far 46 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 59 us avg, 161 us max | so far 47 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 62 us avg, 164 us max | so far 48 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 70 us avg, 529 us max | so far 49 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 73 us avg, 268 us max | so far 50 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.5 ms, runtime work 124 us avg, 3465 us max | so far 51 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 64 us avg, 311 us max | so far 52 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.7 ms, runtime work 59 us avg, 140 us max | so far 53 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 82 us avg, 326 us max | so far 54 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.5 ms, runtime work 83 us avg, 289 us max | so far 55 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 80 us avg, 202 us max | so far 56 s drawing, 7 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 29.3 ms, runtime work 80 us avg, 252 us max | so far 57 s drawing, 8 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.5 ms, runtime work 71 us avg, 159 us max | so far 58 s drawing, 9 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 56 us avg, 144 us max | so far 59 s drawing, 9 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 51 us avg, 159 us max | so far 60 s drawing, 9 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 50 us avg, 86 us max | so far 61 s drawing, 9 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 50 us avg, 107 us max | so far 62 s drawing, 9 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 50 us avg, 119 us max | so far 63 s drawing, 9 stalls, 2 over 50 ms, longest 50.4 ms, work max 4908 us
perf: stall 372 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 372 ms
perf: 43 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 372.8 ms, runtime work 48 us avg, 101 us max | so far 64 s drawing, 10 stalls, 3 over 50 ms, longest 372.8 ms, work max 4908 us
perf: stall 130 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 130 ms
perf: stall 86 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 86 ms
perf: stall 152 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 152 ms
perf: 38 frames, main thread stalls 7 over 16.7 ms, 3 over 50 ms, longest 152.5 ms, runtime work 53 us avg, 116 us max | so far 65 s drawing, 17 stalls, 6 over 50 ms, longest 372.8 ms, work max 4908 us
perf: 56 frames, main thread stalls 6 over 16.7 ms, 0 over 50 ms, longest 29.2 ms, runtime work 54 us avg, 111 us max | so far 66 s drawing, 23 stalls, 6 over 50 ms, longest 372.8 ms, work max 4908 us
## last lines of the app's output
2026-12-25 02:42:45.508 ColorBlockJam[5907:22605] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 90 us avg, 737 us max | so far 191 s drawing, 30 stalls, 7 over 50 ms, longest 372.8 ms, work max 4908 us
2026-12-25 02:42:46.510 ColorBlockJam[5907:22605] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 80 us avg, 200 us max | so far 192 s drawing, 30 stalls, 7 over 50 ms, longest 372.8 ms, work max 4908 us
2026-12-25 02:42:47.512 ColorBlockJam[5907:22605] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 76 us avg, 285 us max | so far 193 s drawing, 30 stalls, 7 over 50 ms, longest 372.8 ms, work max 4908 us
2026-12-25 02:42:48.517 ColorBlockJam[5907:22605] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 84 us avg, 512 us max | so far 194 s drawing, 30 stalls, 7 over 50 ms, longest 372.8 ms, work max 4908 us
2026-12-25 02:42:49.521 ColorBlockJam[5907:22605] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.7 ms, runtime work 72 us avg, 240 us max | so far 195 s drawing, 30 stalls, 7 over 50 ms, longest 372.8 ms, work max 4908 us
2026-12-25 02:42:50.523 ColorBlockJam[5907:22605] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 72 us avg, 175 us max | so far 196 s drawing, 30 stalls, 7 over 50 ms, longest 372.8 ms, work max 4908 us
2026-12-25 02:42:51.526 ColorBlockJam[5907:22605] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 66 us avg, 211 us max | so far 197 s drawing, 30 stalls, 7 over 50 ms, longest 372.8 ms, work max 4908 us
2026-12-25 02:42:52.528 ColorBlockJam[5907:22605] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.1 ms, runtime work 61 us avg, 129 us max | so far 198 s drawing, 30 stalls, 7 over 50 ms, longest 372.8 ms, work max 4908 us
2026-12-25 02:42:53.533 ColorBlockJam[5907:22605] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 69 us avg, 334 us max | so far 199 s drawing, 30 stalls, 7 over 50 ms, longest 372.8 ms, work max 4908 us
2026-12-25 02:42:54.536 ColorBlockJam[5907:22605] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.6 ms, runtime work 214 us avg, 9123 us max | so far 200 s drawing, 31 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:42:55.538 ColorBlockJam[5907:22605] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 74 us avg, 609 us max | so far 201 s drawing, 31 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:42:56.539 ColorBlockJam[5907:22605] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 99 us avg, 578 us max | so far 202 s drawing, 31 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:42:57.543 ColorBlockJam[5907:22605] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 65 us avg, 193 us max | so far 203 s drawing, 31 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:42:58.544 ColorBlockJam[5907:22605] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 56 us avg, 109 us max | so far 204 s drawing, 31 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:42:59.547 ColorBlockJam[5907:22605] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 58 us avg, 104 us max | so far 205 s drawing, 31 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:00.196 ColorBlockJam[5907:22605] perf: touch on com.unity3d.player.f, which turned it down
2026-12-25 02:43:00.197 ColorBlockJam[5907:22605] perf: touch on com.unity3d.player.UnityPlayer, which took it
2026-12-25 02:43:00.218 ColorBlockJam[5907:22605] perf: tap to frame 18.4 ms (#ffffffff)
2026-12-25 02:43:00.553 ColorBlockJam[5907:22605] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 23.5 ms, runtime work 69 us avg, 158 us max | so far 206 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:01.556 ColorBlockJam[5907:22605] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 68 us avg, 162 us max | so far 207 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:02.557 ColorBlockJam[5907:22605] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 70 us avg, 210 us max | so far 208 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:03.562 ColorBlockJam[5907:22605] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 69 us avg, 244 us max | so far 209 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:04.563 ColorBlockJam[5907:22605] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 67 us avg, 176 us max | so far 210 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:05.567 ColorBlockJam[5907:22605] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 55 us avg, 96 us max | so far 211 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:06.571 ColorBlockJam[5907:22605] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 65 us avg, 121 us max | so far 212 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:07.575 ColorBlockJam[5907:22605] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 63 us avg, 154 us max | so far 213 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:08.578 ColorBlockJam[5907:22605] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 72 us avg, 294 us max | so far 214 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:09.580 ColorBlockJam[5907:22605] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.4 ms, runtime work 70 us avg, 244 us max | so far 215 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:10.581 ColorBlockJam[5907:22605] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 58 us avg, 118 us max | so far 216 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:11.584 ColorBlockJam[5907:22605] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 57 us avg, 111 us max | so far 217 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:12.586 ColorBlockJam[5907:22605] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 64 us avg, 167 us max | so far 218 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:13.589 ColorBlockJam[5907:22605] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.4 ms, runtime work 70 us avg, 250 us max | so far 219 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:14.591 ColorBlockJam[5907:22605] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 63 us avg, 111 us max | so far 220 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:15.593 ColorBlockJam[5907:22605] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 55 us avg, 133 us max | so far 221 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:16.599 ColorBlockJam[5907:22605] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 72 us avg, 191 us max | so far 222 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:17.604 ColorBlockJam[5907:22605] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 92 us avg, 626 us max | so far 223 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:18.609 ColorBlockJam[5907:22605] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 72 us avg, 291 us max | so far 224 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:19.610 ColorBlockJam[5907:22605] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.7 ms, runtime work 82 us avg, 377 us max | so far 225 s drawing, 33 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:20.612 ColorBlockJam[5907:22605] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 82 us avg, 734 us max | so far 226 s drawing, 33 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:21.617 ColorBlockJam[5907:22605] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 67 us avg, 170 us max | so far 227 s drawing, 33 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
## app's system log (last lines, full in sim-applog.log)
2026-12-25 02:42:59.974 Df ColorBlockJam[5907:584d] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10e515e80>; contextId: 0x468495ED
2026-12-25 02:42:59.983 Df ColorBlockJam[5907:584d] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d2cb40; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-25 02:42:59.993 Df ColorBlockJam[5907:584d] perf: tap to frame 18.4 ms (#ffffffff)
2026-12-25 02:43:00.328 Df ColorBlockJam[5907:584d] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 23.5 ms, runtime work 69 us avg, 158 us max | so far 206 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:01.331 Df ColorBlockJam[5907:584d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 68 us avg, 162 us max | so far 207 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:02.331 Df ColorBlockJam[5907:584d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 70 us avg, 210 us max | so far 208 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:03.336 Df ColorBlockJam[5907:584d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 69 us avg, 244 us max | so far 209 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:04.336 Df ColorBlockJam[5907:584d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 67 us avg, 176 us max | so far 210 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:05.339 Df ColorBlockJam[5907:584d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 55 us avg, 96 us max | so far 211 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:06.343 Df ColorBlockJam[5907:584d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 65 us avg, 121 us max | so far 212 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:07.347 Df ColorBlockJam[5907:584d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 63 us avg, 154 us max | so far 213 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:08.349 Df ColorBlockJam[5907:584d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 72 us avg, 294 us max | so far 214 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:09.350 Df ColorBlockJam[5907:584d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.4 ms, runtime work 70 us avg, 244 us max | so far 215 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:10.351 Df ColorBlockJam[5907:584d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 58 us avg, 118 us max | so far 216 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:11.353 Df ColorBlockJam[5907:584d] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 57 us avg, 111 us max | so far 217 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:12.355 Df ColorBlockJam[5907:584d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 64 us avg, 167 us max | so far 218 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:13.358 Df ColorBlockJam[5907:584d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.4 ms, runtime work 70 us avg, 250 us max | so far 219 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:14.359 Df ColorBlockJam[5907:584d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 63 us avg, 111 us max | so far 220 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:15.361 Df ColorBlockJam[5907:584d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 55 us avg, 133 us max | so far 221 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:16.366 Df ColorBlockJam[5907:584d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 72 us avg, 191 us max | so far 222 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:17.370 Df ColorBlockJam[5907:584d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 92 us avg, 626 us max | so far 223 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:18.375 Df ColorBlockJam[5907:584d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 72 us avg, 291 us max | so far 224 s drawing, 32 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:19.376 Df ColorBlockJam[5907:584d] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.7 ms, runtime work 82 us avg, 377 us max | so far 225 s drawing, 33 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:20.377 Df ColorBlockJam[5907:584d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 82 us avg, 734 us max | so far 226 s drawing, 33 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
2026-12-25 02:43:21.382 Df ColorBlockJam[5907:584d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 67 us avg, 170 us max | so far 227 s drawing, 33 stalls, 7 over 50 ms, longest 372.8 ms, work max 9123 us
## where the time went
+0s start
+220s simulator booted by prep.sh
+224s signed
+236s booted, home screen up
+257s installed
+262s launched
+329s watched 45s
+329s input tool ready
+492s steps done
+520s recording turned into GIF and contact sheet
+525s logs read, done
### prep.sh (background, from job start)
[+3s] AXe ready: v2.3.0
[+11s] Pillow ready
[+27s] frames.swift compiled
[+30s] simulator 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F: booting
[+31s] fps.swift compiled
[+233s] simulator booted
[+233s] all ready
