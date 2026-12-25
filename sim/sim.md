SUMMARY: FAIL. launched, still running, crash reports 0, steps 1 ok / 2 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dunedrift (DuneDrift)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.dunedrift: 4731
launched (try 1)
## input steps
input tool: axe v2.3.0
screen: 402x874 points (steps may give X and Y in points or as 50%)
landscape: 874x402 points on the sideways game (turned to upright points for taps)
area app: 750x382 points at 62,0
shot 0-start
tap 16% 56% (try 5)
shot 1-play
tap 50% 50% FAILED: Error: The input was refused. No input was sent.
tap 50% 50% FAILED: Error: The input was refused. No input was sent.
shot 2-riding
shot 3-later
after the steps: still running
fps: median 3, p10 3, best 3 over 6 seconds of motion (377 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
## input errors (last lines)
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The point is outside the 874x402 screen. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:107: lx: dlsym glFramebufferTexture3D: not found
sim-console.log:108: lx: dlsym glGetTexLevelParameterfv: not found
sim-console.log:109: lx: dlsym glGetTexLevelParameteriv: not found
sim-console.log:110: lx: dlsym glTexImage2DMultisample: not found
sim-console.log:111: lx: dlsym glFramebufferTexture: not found
sim-console.log:112: lx: dlsym glProgramUniform1fv: not found   [x4 similar]
sim-console.log:113: lx: dlsym glProgramUniform1iv: not found   [x4 similar]
sim-console.log:120: lx: dlsym glProgramUniformMatrix2fv: not found   [x3 similar]
sim-console.log:123: lx: dlsym glProgramUniformMatrix2x3fv: not found   [x6 similar]
sim-console.log:129: lx: dlsym glProgramUniform1uiv: not found   [x2 similar]
sim-console.log:483: objc[4731]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x1553c4310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runti
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:82: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:96: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:142: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:143: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:253: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1461  Could not load preset file, invalid model/product name!
sim-applog.log:265: [com.apple.coreaudio:AQ]        LoudnessManager.mm:1755  ReadPListFile: unable to open stream for LoudnessManager plist
sim-applog.log:277: [com.apple.locationd.Core:Core] {"msg":"file does not exist... clearing", "file":/Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/private/var/Managed Preferences/kCFPreferencesCurrentUser/com.apple.CoreMotion.plist, "error":Error Domain=NSCocoaErrorDomain Code=260 "The file “com.apple.CoreMotion.
## smoothness (perf probe)
perf: probe on
perf: warmed the main font in 127 ms (background, from main())
perf: first frame 5483 ms after launch, 592 ms after main()
perf: stall 69 ms = app code (taps, posts) 15 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 51 ms (8 views), other 2 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 7 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 69.5 ms, runtime work 328 us avg, 1538 us max | so far 1 s drawing, 3 stalls, 1 over 50 ms, longest 69.5 ms, work max 1538 us
perf: text input warmed in 52 ms
perf: stall 58 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 58 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 248 us avg, 248 us max | so far 2 s drawing, 4 stalls, 2 over 50 ms, longest 69.5 ms, work max 1538 us
perf: warmed fallback fonts in 1077 ms (background), each ms: 274 103 106 8 5 17 4 46 32 13 54 2 2 1 1 0 0 0
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 70 us avg, 219 us max | so far 3 s drawing, 4 stalls, 2 over 50 ms, longest 69.5 ms, work max 1538 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 63 us avg, 174 us max | so far 4 s drawing, 4 stalls, 2 over 50 ms, longest 69.5 ms, work max 1538 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 111 us avg, 2093 us max | so far 5 s drawing, 4 stalls, 2 over 50 ms, longest 69.5 ms, work max 2093 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 76 us avg, 280 us max | so far 6 s drawing, 4 stalls, 2 over 50 ms, longest 69.5 ms, work max 2093 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 71 us avg, 211 us max | so far 7 s drawing, 4 stalls, 2 over 50 ms, longest 69.5 ms, work max 2093 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.4 ms, runtime work 74 us avg, 588 us max | so far 8 s drawing, 4 stalls, 2 over 50 ms, longest 69.5 ms, work max 2093 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 61 us avg, 180 us max | so far 9 s drawing, 4 stalls, 2 over 50 ms, longest 69.5 ms, work max 2093 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 66 us avg, 120 us max | so far 10 s drawing, 4 stalls, 2 over 50 ms, longest 69.5 ms, work max 2093 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 66 us avg, 169 us max | so far 11 s drawing, 4 stalls, 2 over 50 ms, longest 69.5 ms, work max 2093 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 67 us avg, 219 us max | so far 12 s drawing, 4 stalls, 2 over 50 ms, longest 69.5 ms, work max 2093 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.5 ms, runtime work 67 us avg, 289 us max | so far 13 s drawing, 4 stalls, 2 over 50 ms, longest 69.5 ms, work max 2093 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 71 us avg, 191 us max | so far 14 s drawing, 4 stalls, 2 over 50 ms, longest 69.5 ms, work max 2093 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 67 us avg, 150 us max | so far 15 s drawing, 4 stalls, 2 over 50 ms, longest 69.5 ms, work max 2093 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 80 us avg, 224 us max | so far 16 s drawing, 4 stalls, 2 over 50 ms, longest 69.5 ms, work max 2093 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 73 us avg, 176 us max | so far 17 s drawing, 4 stalls, 2 over 50 ms, longest 69.5 ms, work max 2093 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 75 us avg, 166 us max | so far 18 s drawing, 4 stalls, 2 over 50 ms, longest 69.5 ms, work max 2093 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 76 us avg, 600 us max | so far 19 s drawing, 4 stalls, 2 over 50 ms, longest 69.5 ms, work max 2093 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 79 us avg, 373 us max | so far 20 s drawing, 4 stalls, 2 over 50 ms, longest 69.5 ms, work max 2093 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 70 us avg, 134 us max | so far 21 s drawing, 4 stalls, 2 over 50 ms, longest 69.5 ms, work max 2093 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 71 us avg, 289 us max | so far 22 s drawing, 4 stalls, 2 over 50 ms, longest 69.5 ms, work max 2093 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 67 us avg, 136 us max | so far 23 s drawing, 4 stalls, 2 over 50 ms, longest 69.5 ms, work max 2093 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 71 us avg, 395 us max | so far 24 s drawing, 4 stalls, 2 over 50 ms, longest 69.5 ms, work max 2093 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 64 us avg, 198 us max | so far 25 s drawing, 4 stalls, 2 over 50 ms, longest 69.5 ms, work max 2093 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 71 us avg, 230 us max | so far 26 s drawing, 4 stalls, 2 over 50 ms, longest 69.5 ms, work max 2093 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 69 us avg, 176 us max | so far 27 s drawing, 4 stalls, 2 over 50 ms, longest 69.5 ms, work max 2093 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 74 us avg, 219 us max | so far 28 s drawing, 4 stalls, 2 over 50 ms, longest 69.5 ms, work max 2093 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.2 ms, runtime work 67 us avg, 182 us max | so far 29 s drawing, 4 stalls, 2 over 50 ms, longest 69.5 ms, work max 2093 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.7 ms, runtime work 89 us avg, 877 us max | so far 30 s drawing, 4 stalls, 2 over 50 ms, longest 69.5 ms, work max 2093 us
perf: 56 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.9 ms, runtime work 82 us avg, 252 us max | so far 31 s drawing, 5 stalls, 2 over 50 ms, longest 69.5 ms, work max 2093 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.4 ms, runtime work 99 us avg, 1446 us max | so far 32 s drawing, 5 stalls, 2 over 50 ms, longest 69.5 ms, work max 2093 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 172 us avg, 4990 us max | so far 33 s drawing, 5 stalls, 2 over 50 ms, longest 69.5 ms, work max 4990 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.9 ms, runtime work 131 us avg, 1428 us max | so far 34 s drawing, 5 stalls, 2 over 50 ms, longest 69.5 ms, work max 4990 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.3 ms, runtime work 77 us avg, 179 us max | so far 35 s drawing, 6 stalls, 2 over 50 ms, longest 69.5 ms, work max 4990 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 25.5 ms, runtime work 72 us avg, 221 us max | so far 36 s drawing, 7 stalls, 2 over 50 ms, longest 69.5 ms, work max 4990 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.9 ms, runtime work 123 us avg, 2038 us max | so far 37 s drawing, 7 stalls, 2 over 50 ms, longest 69.5 ms, work max 4990 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 74 us avg, 147 us max | so far 38 s drawing, 7 stalls, 2 over 50 ms, longest 69.5 ms, work max 4990 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 69 us avg, 208 us max | so far 39 s drawing, 7 stalls, 2 over 50 ms, longest 69.5 ms, work max 4990 us
perf: 54 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.7 ms, runtime work 113 us avg, 1758 us max | so far 40 s drawing, 8 stalls, 2 over 50 ms, longest 69.5 ms, work max 4990 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.1 ms, runtime work 81 us avg, 397 us max | so far 41 s drawing, 8 stalls, 2 over 50 ms, longest 69.5 ms, work max 4990 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.2 ms, runtime work 86 us avg, 349 us max | so far 42 s drawing, 8 stalls, 2 over 50 ms, longest 69.5 ms, work max 4990 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 77 us avg, 282 us max | so far 43 s drawing, 8 stalls, 2 over 50 ms, longest 69.5 ms, work max 4990 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.6 ms, runtime work 75 us avg, 192 us max | so far 44 s drawing, 8 stalls, 2 over 50 ms, longest 69.5 ms, work max 4990 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.3 ms, runtime work 73 us avg, 179 us max | so far 45 s drawing, 8 stalls, 2 over 50 ms, longest 69.5 ms, work max 4990 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 30.5 ms, runtime work 652 us avg, 27166 us max | so far 46 s drawing, 9 stalls, 2 over 50 ms, longest 69.5 ms, work max 27166 us
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.4 ms, runtime work 100 us avg, 1383 us max | so far 47 s drawing, 10 stalls, 2 over 50 ms, longest 69.5 ms, work max 27166 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.1 ms, runtime work 87 us avg, 471 us max | so far 48 s drawing, 10 stalls, 2 over 50 ms, longest 69.5 ms, work max 27166 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.8 ms, runtime work 153 us avg, 3956 us max | so far 49 s drawing, 10 stalls, 2 over 50 ms, longest 69.5 ms, work max 27166 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.4 ms, runtime work 106 us avg, 865 us max | so far 50 s drawing, 10 stalls, 2 over 50 ms, longest 69.5 ms, work max 27166 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 79 us avg, 467 us max | so far 51 s drawing, 10 stalls, 2 over 50 ms, longest 69.5 ms, work max 27166 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.5 ms, runtime work 91 us avg, 273 us max | so far 52 s drawing, 10 stalls, 2 over 50 ms, longest 69.5 ms, work max 27166 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 70 us avg, 140 us max | so far 53 s drawing, 10 stalls, 2 over 50 ms, longest 69.5 ms, work max 27166 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.6 ms, runtime work 90 us avg, 462 us max | so far 54 s drawing, 10 stalls, 2 over 50 ms, longest 69.5 ms, work max 27166 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 79 us avg, 264 us max | so far 55 s drawing, 10 stalls, 2 over 50 ms, longest 69.5 ms, work max 27166 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 67 us avg, 156 us max | so far 56 s drawing, 10 stalls, 2 over 50 ms, longest 69.5 ms, work max 27166 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.2 ms, runtime work 73 us avg, 180 us max | so far 57 s drawing, 10 stalls, 2 over 50 ms, longest 69.5 ms, work max 27166 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 78 us avg, 560 us max | so far 58 s drawing, 10 stalls, 2 over 50 ms, longest 69.5 ms, work max 27166 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 85 us avg, 313 us max | so far 59 s drawing, 10 stalls, 2 over 50 ms, longest 69.5 ms, work max 27166 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.5 ms, runtime work 91 us avg, 385 us max | so far 60 s drawing, 10 stalls, 2 over 50 ms, longest 69.5 ms, work max 27166 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 72 us avg, 164 us max | so far 61 s drawing, 10 stalls, 2 over 50 ms, longest 69.5 ms, work max 27166 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 69 us avg, 189 us max | so far 62 s drawing, 10 stalls, 2 over 50 ms, longest 69.5 ms, work max 27166 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 72 us avg, 182 us max | so far 63 s drawing, 10 stalls, 2 over 50 ms, longest 69.5 ms, work max 27166 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.3 ms, runtime work 130 us avg, 2290 us max | so far 64 s drawing, 11 stalls, 2 over 50 ms, longest 69.5 ms, work max 27166 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 148 us avg, 2699 us max | so far 65 s drawing, 11 stalls, 2 over 50 ms, longest 69.5 ms, work max 27166 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 70 us avg, 148 us max | so far 66 s drawing, 11 stalls, 2 over 50 ms, longest 69.5 ms, work max 27166 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 73 us avg, 175 us max | so far 67 s drawing, 11 stalls, 2 over 50 ms, longest 69.5 ms, work max 27166 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 69 us avg, 269 us max | so far 68 s drawing, 11 stalls, 2 over 50 ms, longest 69.5 ms, work max 27166 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 60 us avg, 123 us max | so far 69 s drawing, 11 stalls, 2 over 50 ms, longest 69.5 ms, work max 27166 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 71 us avg, 182 us max | so far 70 s drawing, 11 stalls, 2 over 50 ms, longest 69.5 ms, work max 27166 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 65 us avg, 153 us max | so far 71 s drawing, 11 stalls, 2 over 50 ms, longest 69.5 ms, work max 27166 us
## last lines of the app's output
2026-12-25 00:38:41.734 DuneDrift[4731:19270] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 69 us avg, 287 us max | so far 446 s drawing, 30 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:38:42.738 DuneDrift[4731:19270] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 70 us avg, 259 us max | so far 447 s drawing, 30 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:38:43.739 DuneDrift[4731:19270] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 90 us avg, 677 us max | so far 448 s drawing, 30 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:38:44.739 DuneDrift[4731:19270] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 80 us avg, 351 us max | so far 449 s drawing, 30 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:38:45.743 DuneDrift[4731:19270] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 78 us avg, 324 us max | so far 450 s drawing, 30 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:38:46.748 DuneDrift[4731:19270] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 77 us avg, 150 us max | so far 451 s drawing, 30 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:38:47.752 DuneDrift[4731:19270] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 76 us avg, 136 us max | so far 452 s drawing, 30 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:38:48.756 DuneDrift[4731:19270] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 74 us avg, 210 us max | so far 453 s drawing, 30 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:38:49.758 DuneDrift[4731:19270] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 75 us avg, 234 us max | so far 454 s drawing, 30 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:38:50.761 DuneDrift[4731:19270] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 71 us avg, 175 us max | so far 455 s drawing, 30 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:38:51.762 DuneDrift[4731:19270] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 73 us avg, 206 us max | so far 456 s drawing, 30 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:38:52.765 DuneDrift[4731:19270] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 69 us avg, 309 us max | so far 457 s drawing, 30 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:38:53.767 DuneDrift[4731:19270] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.3 ms, runtime work 67 us avg, 164 us max | so far 458 s drawing, 30 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:38:54.768 DuneDrift[4731:19270] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 69 us avg, 131 us max | so far 459 s drawing, 30 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:38:55.770 DuneDrift[4731:19270] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 76 us avg, 168 us max | so far 460 s drawing, 30 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:38:56.772 DuneDrift[4731:19270] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 81 us avg, 195 us max | so far 461 s drawing, 30 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:38:57.802 DuneDrift[4731:19270] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 80 us avg, 350 us max | so far 462 s drawing, 30 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:38:58.780 DuneDrift[4731:19270] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 31.1 ms, runtime work 86 us avg, 219 us max | so far 463 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:38:59.785 DuneDrift[4731:19270] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 97 us avg, 467 us max | so far 464 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:00.789 DuneDrift[4731:19270] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 85 us avg, 384 us max | so far 465 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:01.791 DuneDrift[4731:19270] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 77 us avg, 292 us max | so far 466 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:02.791 DuneDrift[4731:19270] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 69 us avg, 220 us max | so far 467 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:03.795 DuneDrift[4731:19270] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 91 us avg, 301 us max | so far 468 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:04.798 DuneDrift[4731:19270] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 67 us avg, 196 us max | so far 469 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:05.801 DuneDrift[4731:19270] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.8 ms, runtime work 64 us avg, 129 us max | so far 470 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:06.802 DuneDrift[4731:19270] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 77 us avg, 232 us max | so far 471 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:07.802 DuneDrift[4731:19270] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 78 us avg, 196 us max | so far 472 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:08.803 DuneDrift[4731:19270] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 80 us avg, 331 us max | so far 473 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:09.806 DuneDrift[4731:19270] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 76 us avg, 190 us max | so far 474 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:10.806 DuneDrift[4731:19270] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 86 us avg, 562 us max | so far 475 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:11.810 DuneDrift[4731:19270] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 86 us avg, 285 us max | so far 476 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:12.813 DuneDrift[4731:19270] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 71 us avg, 393 us max | so far 477 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:13.816 DuneDrift[4731:19270] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 73 us avg, 409 us max | so far 478 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:14.815 DuneDrift[4731:19270] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 62 us avg, 146 us max | so far 479 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:15.818 DuneDrift[4731:19270] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 69 us avg, 146 us max | so far 480 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:16.821 DuneDrift[4731:19270] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 69 us avg, 131 us max | so far 481 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:17.825 DuneDrift[4731:19270] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 69 us avg, 237 us max | so far 482 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:18.828 DuneDrift[4731:19270] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 65 us avg, 164 us max | so far 483 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:19.829 DuneDrift[4731:19270] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 61 us avg, 140 us max | so far 484 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:20.831 DuneDrift[4731:19270] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 70 us avg, 147 us max | so far 485 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
## app's system log (last lines, full in sim-applog.log)
2026-12-25 00:38:57.801 E  DuneDrift[4731:4c24] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-25 00:38:57.802 Df DuneDrift[4731:4b46] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 80 us avg, 350 us max | so far 462 s drawing, 30 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:38:58.780 Df DuneDrift[4731:4b46] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 31.1 ms, runtime work 86 us avg, 219 us max | so far 463 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:38:59.785 Df DuneDrift[4731:4b46] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 97 us avg, 467 us max | so far 464 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:00.789 Df DuneDrift[4731:4b46] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 85 us avg, 384 us max | so far 465 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:01.791 Df DuneDrift[4731:4b46] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 77 us avg, 292 us max | so far 466 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:02.791 Df DuneDrift[4731:4b46] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 69 us avg, 220 us max | so far 467 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:03.794 Df DuneDrift[4731:4b46] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 91 us avg, 301 us max | so far 468 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:04.796 Df DuneDrift[4731:4b46] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 67 us avg, 196 us max | so far 469 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:05.801 Df DuneDrift[4731:4b46] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.8 ms, runtime work 64 us avg, 129 us max | so far 470 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:06.802 Df DuneDrift[4731:4b46] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 77 us avg, 232 us max | so far 471 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:07.802 Df DuneDrift[4731:4b46] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 78 us avg, 196 us max | so far 472 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:08.802 Df DuneDrift[4731:4b46] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 80 us avg, 331 us max | so far 473 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:09.806 Df DuneDrift[4731:4b46] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 76 us avg, 190 us max | so far 474 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:10.806 Df DuneDrift[4731:4b46] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 86 us avg, 562 us max | so far 475 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:11.810 Df DuneDrift[4731:4b46] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 86 us avg, 285 us max | so far 476 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:12.813 Df DuneDrift[4731:4b46] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 71 us avg, 393 us max | so far 477 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:13.816 Df DuneDrift[4731:4b46] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 73 us avg, 409 us max | so far 478 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:14.815 Df DuneDrift[4731:4b46] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 62 us avg, 146 us max | so far 479 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:15.818 Df DuneDrift[4731:4b46] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 69 us avg, 146 us max | so far 480 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:16.821 Df DuneDrift[4731:4b46] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 69 us avg, 131 us max | so far 481 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:17.825 Df DuneDrift[4731:4b46] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 69 us avg, 237 us max | so far 482 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:18.828 Df DuneDrift[4731:4b46] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 65 us avg, 164 us max | so far 483 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:19.829 Df DuneDrift[4731:4b46] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 61 us avg, 140 us max | so far 484 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
2026-12-25 00:39:20.831 Df DuneDrift[4731:4b46] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 70 us avg, 147 us max | so far 485 s drawing, 31 stalls, 7 over 50 ms, longest 20534.6 ms, work max 30967 us
## where the time went
+0s start
+1s simulator booted by prep.sh
+8s signed
+8s booted, home screen up
+30s installed
+37s launched
+178s watched 45s
+178s input tool ready
+544s steps done
+580s recording turned into GIF and contact sheet
+584s logs read, done
### prep.sh (background, from job start)
[+3s] AXe ready: v2.3.0
[+6s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+77s] Pillow ready
[+210s] simulator booted
[+307s] frames.swift compile failed (run.sh uses 'swift' instead)
[+360s] fps.swift compiled
[+360s] all ready
