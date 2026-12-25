SUMMARY: FAIL. launched, still running, crash reports 0, steps 2 ok / 1 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.turborace (TurboRace)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.turborace: 5379
launched (try 1)
## input steps
input tool: axe v2.3.0
screen: 874x402 points (steps may give X and Y in points or as 50%)
landscape: the screen was measured sideways already (874x402 points), taps go as they are
area app: 750x382 points at 62,0
shot 0-start
tap 42% 79% (try 10)
shot 1-race
tap 85% 80% FAILED: Error: The input was refused. No input was sent.
tap 85% 80% (try 9)
shot 2-driving
shot 3-later
after the steps: still running
fps: no motion seen (181 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
## input errors (last lines)
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
input: AXe restarted
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
✓ Tap at (699.0, 305.0) completed successfully
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:110: lx: dlsym glFramebufferTexture3D: not found
sim-console.log:111: lx: dlsym glGetTexLevelParameterfv: not found
sim-console.log:112: lx: dlsym glGetTexLevelParameteriv: not found
sim-console.log:113: lx: dlsym glTexImage2DMultisample: not found
sim-console.log:114: lx: dlsym glFramebufferTexture: not found
sim-console.log:115: lx: dlsym glProgramUniform1fv: not found   [x4 similar]
sim-console.log:116: lx: dlsym glProgramUniform1iv: not found   [x4 similar]
sim-console.log:123: lx: dlsym glProgramUniformMatrix2fv: not found   [x3 similar]
sim-console.log:126: lx: dlsym glProgramUniformMatrix2x3fv: not found   [x6 similar]
sim-console.log:132: lx: dlsym glProgramUniform1uiv: not found   [x2 similar]
sim-console.log:242: W/Unity: [Authentication]: Network error detected, retrying...   [x2 similar]
sim-console.log:246: I/Unity: [Authentication]: Request failed: 0, Cannot resolve destination host
sim-console.log:248: W/Unity: Anonymous sign-in failed: Network Error: Cannot resolve destination host
sim-console.log:250: W/Unity: [Authentication]: Request completed with error: Cannot resolve destination host
sim-console.log:443: objc[5379]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x3e3120310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runti
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:82: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:97: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:143: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:144: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:255: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1461  Could not load preset file, invalid model/product name!
sim-applog.log:264: [com.apple.coreaudio:AQ]        LoudnessManager.mm:1755  ReadPListFile: unable to open stream for LoudnessManager plist
sim-applog.log:276: [com.apple.locationd.Core:Core] {"msg":"file does not exist... clearing", "file":/Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/private/var/Managed Preferences/kCFPreferencesCurrentUser/com.apple.CoreMotion.plist, "error":Error Domain=NSCocoaErrorDomain Code=260 "The file “com.apple.CoreMotion.
## smoothness (perf probe)
perf: probe on
perf: first frame 2337 ms after launch, 304 ms after main()
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 41 ms (background, from main())
perf: 7 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 38.3 ms, runtime work 136 us avg, 423 us max | so far 1 s drawing, 2 stalls, 0 over 50 ms, longest 38.3 ms, work max 423 us
perf: text input warmed in 36 ms
perf: warmed fallback fonts in 618 ms (background), each ms: 63 60 11 7 5 23 0 1 7 10 3 2 23 6 2 0 2 0
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 139 us avg, 139 us max | so far 2 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 423 us
perf: 55 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.8 ms, runtime work 234 us avg, 10151 us max | so far 3 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 59 us avg, 184 us max | so far 4 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 50 us avg, 107 us max | so far 5 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 49 us avg, 92 us max | so far 6 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 43 us avg, 60 us max | so far 7 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 46 us avg, 113 us max | so far 8 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 49 us avg, 106 us max | so far 9 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 44 us avg, 72 us max | so far 10 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 56 us avg, 148 us max | so far 11 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 56 us avg, 105 us max | so far 12 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 54 us avg, 106 us max | so far 13 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 45 us avg, 87 us max | so far 14 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 49 us avg, 101 us max | so far 15 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 45 us avg, 101 us max | so far 16 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 40 us avg, 130 us max | so far 17 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 70 us avg, 503 us max | so far 18 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 50 us avg, 108 us max | so far 19 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 48 us avg, 109 us max | so far 20 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 37 us avg, 84 us max | so far 21 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 41 us avg, 128 us max | so far 22 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 34 us avg, 64 us max | so far 23 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 32 us avg, 61 us max | so far 24 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 35 us avg, 103 us max | so far 25 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 36 us avg, 87 us max | so far 26 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 37 us avg, 93 us max | so far 27 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 49 us avg, 109 us max | so far 28 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 46 us avg, 131 us max | so far 29 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 47 us avg, 80 us max | so far 30 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 49 us avg, 87 us max | so far 31 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 43 us avg, 85 us max | so far 32 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 39 us avg, 78 us max | so far 33 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 47 us avg, 341 us max | so far 34 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 30 us avg, 72 us max | so far 35 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 54 us avg, 195 us max | so far 36 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 50 us avg, 93 us max | so far 37 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 48 us avg, 89 us max | so far 38 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 48 us avg, 120 us max | so far 39 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 47 us avg, 104 us max | so far 40 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 44 us avg, 91 us max | so far 41 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.0 ms, runtime work 42 us avg, 99 us max | so far 42 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 42 us avg, 111 us max | so far 43 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 36 us avg, 120 us max | so far 44 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 41 us avg, 91 us max | so far 45 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 65 us avg, 215 us max | so far 46 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 79 us avg, 470 us max | so far 47 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 66 us avg, 143 us max | so far 48 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 73 us avg, 191 us max | so far 49 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.8 ms, runtime work 77 us avg, 189 us max | so far 50 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 66 us avg, 129 us max | so far 51 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 68 us avg, 139 us max | so far 52 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 67 us avg, 129 us max | so far 53 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 60 us avg, 141 us max | so far 54 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 64 us avg, 125 us max | so far 55 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 74 us avg, 161 us max | so far 56 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 82 us avg, 195 us max | so far 57 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 70 us avg, 148 us max | so far 58 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 84 us avg, 191 us max | so far 59 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 66 us avg, 211 us max | so far 60 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.1 ms, runtime work 82 us avg, 788 us max | so far 61 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 81 us avg, 326 us max | so far 62 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 75 us avg, 323 us max | so far 63 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 61 us avg, 120 us max | so far 64 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.9 ms, runtime work 66 us avg, 310 us max | so far 65 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 67 us avg, 158 us max | so far 66 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 64 us avg, 244 us max | so far 67 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 53 us avg, 158 us max | so far 68 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 76 us avg, 355 us max | so far 69 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 90 us avg, 433 us max | so far 70 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 72 us avg, 165 us max | so far 71 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 80 us avg, 353 us max | so far 72 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 58 us avg, 126 us max | so far 73 s drawing, 3 stalls, 0 over 50 ms, longest 38.3 ms, work max 10151 us
## last lines of the app's output
2026-12-25 06:11:32.422 TurboRace[5379:21049] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 73 us avg, 161 us max | so far 622 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:33.426 TurboRace[5379:21049] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 78 us avg, 216 us max | so far 623 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:34.432 TurboRace[5379:21049] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 91 us avg, 258 us max | so far 624 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:35.434 TurboRace[5379:21049] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.0 ms, runtime work 86 us avg, 247 us max | so far 625 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:36.436 TurboRace[5379:21049] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 93 us avg, 470 us max | so far 626 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:37.437 TurboRace[5379:21049] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.5 ms, runtime work 113 us avg, 1163 us max | so far 627 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:38.439 TurboRace[5379:21049] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 76 us avg, 367 us max | so far 628 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:39.441 TurboRace[5379:21049] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 74 us avg, 180 us max | so far 629 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:40.444 TurboRace[5379:21049] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 83 us avg, 286 us max | so far 630 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:41.445 TurboRace[5379:21049] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 90 us avg, 442 us max | so far 631 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:42.446 TurboRace[5379:21049] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 72 us avg, 157 us max | so far 632 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:43.447 TurboRace[5379:21049] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 91 us avg, 202 us max | so far 633 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:44.449 TurboRace[5379:21049] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 80 us avg, 197 us max | so far 634 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:45.453 TurboRace[5379:21049] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.3 ms, runtime work 120 us avg, 2081 us max | so far 635 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:46.455 TurboRace[5379:21049] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.8 ms, runtime work 106 us avg, 1494 us max | so far 636 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:47.459 TurboRace[5379:21049] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 73 us avg, 166 us max | so far 637 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:48.464 TurboRace[5379:21049] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 84 us avg, 216 us max | so far 638 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:49.467 TurboRace[5379:21049] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 78 us avg, 354 us max | so far 639 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:50.469 TurboRace[5379:21049] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.3 ms, runtime work 75 us avg, 227 us max | so far 640 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:51.474 TurboRace[5379:21049] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 77 us avg, 171 us max | so far 641 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:52.477 TurboRace[5379:21049] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 78 us avg, 379 us max | so far 642 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:53.480 TurboRace[5379:21049] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.4 ms, runtime work 122 us avg, 1272 us max | so far 643 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:54.482 TurboRace[5379:21049] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.4 ms, runtime work 79 us avg, 328 us max | so far 644 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:55.487 TurboRace[5379:21049] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 72 us avg, 211 us max | so far 645 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:56.488 TurboRace[5379:21049] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 76 us avg, 280 us max | so far 646 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:57.491 TurboRace[5379:21049] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.2 ms, runtime work 71 us avg, 138 us max | so far 647 s drawing, 40 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:58.495 TurboRace[5379:21049] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 81 us avg, 155 us max | so far 648 s drawing, 40 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:59.498 TurboRace[5379:21049] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 84 us avg, 246 us max | so far 649 s drawing, 40 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:12:00.499 TurboRace[5379:21049] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.3 ms, runtime work 91 us avg, 320 us max | so far 650 s drawing, 40 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:12:01.503 TurboRace[5379:21049] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 82 us avg, 376 us max | so far 651 s drawing, 40 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:12:02.507 TurboRace[5379:21049] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 86 us avg, 289 us max | so far 652 s drawing, 40 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:12:03.513 TurboRace[5379:21049] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 75 us avg, 191 us max | so far 653 s drawing, 40 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:12:04.516 TurboRace[5379:21049] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 72 us avg, 210 us max | so far 654 s drawing, 40 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:12:05.517 TurboRace[5379:21049] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 71 us avg, 175 us max | so far 655 s drawing, 40 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:12:06.523 TurboRace[5379:21049] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 68 us avg, 276 us max | so far 656 s drawing, 40 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:12:07.526 TurboRace[5379:21049] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 64 us avg, 158 us max | so far 657 s drawing, 40 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:12:08.527 TurboRace[5379:21049] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.4 ms, runtime work 61 us avg, 119 us max | so far 658 s drawing, 40 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:12:09.532 TurboRace[5379:21049] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 69 us avg, 142 us max | so far 659 s drawing, 40 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:12:10.537 TurboRace[5379:21049] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.3 ms, runtime work 76 us avg, 725 us max | so far 660 s drawing, 40 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:12:11.539 TurboRace[5379:21049] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 70 us avg, 233 us max | so far 661 s drawing, 40 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
## app's system log (last lines, full in sim-applog.log)
2026-12-25 06:11:47.031 Df TurboRace[5379:5239] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 73 us avg, 166 us max | so far 637 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:48.035 Df TurboRace[5379:5239] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 84 us avg, 216 us max | so far 638 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:49.038 Df TurboRace[5379:5239] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 78 us avg, 354 us max | so far 639 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:50.040 Df TurboRace[5379:5239] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.3 ms, runtime work 75 us avg, 227 us max | so far 640 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:51.043 Df TurboRace[5379:5239] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 77 us avg, 171 us max | so far 641 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:52.046 Df TurboRace[5379:5239] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 78 us avg, 379 us max | so far 642 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:53.049 Df TurboRace[5379:5239] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.4 ms, runtime work 122 us avg, 1272 us max | so far 643 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:54.051 Df TurboRace[5379:5239] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.4 ms, runtime work 79 us avg, 328 us max | so far 644 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:55.055 Df TurboRace[5379:5239] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 72 us avg, 211 us max | so far 645 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:56.056 Df TurboRace[5379:5239] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 76 us avg, 280 us max | so far 646 s drawing, 39 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:57.058 Df TurboRace[5379:5239] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.2 ms, runtime work 71 us avg, 138 us max | so far 647 s drawing, 40 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:58.062 Df TurboRace[5379:5239] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 81 us avg, 155 us max | so far 648 s drawing, 40 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:11:59.064 Df TurboRace[5379:5239] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 84 us avg, 246 us max | so far 649 s drawing, 40 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:12:00.065 Df TurboRace[5379:5239] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.3 ms, runtime work 91 us avg, 320 us max | so far 650 s drawing, 40 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:12:01.068 Df TurboRace[5379:5239] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 82 us avg, 376 us max | so far 651 s drawing, 40 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:12:02.071 Df TurboRace[5379:5239] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 86 us avg, 289 us max | so far 652 s drawing, 40 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:12:03.076 Df TurboRace[5379:5239] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 75 us avg, 191 us max | so far 653 s drawing, 40 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:12:04.080 Df TurboRace[5379:5239] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 72 us avg, 210 us max | so far 654 s drawing, 40 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:12:05.080 Df TurboRace[5379:5239] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 71 us avg, 175 us max | so far 655 s drawing, 40 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:12:06.085 Df TurboRace[5379:5239] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 68 us avg, 276 us max | so far 656 s drawing, 40 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:12:07.088 Df TurboRace[5379:5239] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 64 us avg, 158 us max | so far 657 s drawing, 40 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:12:08.089 Df TurboRace[5379:5239] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.4 ms, runtime work 61 us avg, 119 us max | so far 658 s drawing, 40 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:12:09.093 Df TurboRace[5379:5239] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 69 us avg, 142 us max | so far 659 s drawing, 40 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:12:10.098 Df TurboRace[5379:5239] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.3 ms, runtime work 76 us avg, 725 us max | so far 660 s drawing, 40 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
2026-12-25 06:12:11.099 Df TurboRace[5379:5239] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 70 us avg, 233 us max | so far 661 s drawing, 40 stalls, 11 over 50 ms, longest 16338.5 ms, work max 23758 us
## where the time went
+0s start
+0s simulator booted by prep.sh
+5s signed
+5s booted, home screen up
+19s installed
+23s launched
+176s watched 45s
+177s input tool ready
+705s steps done
+728s recording turned into GIF and contact sheet
+735s logs read, done
### prep.sh (background, from job start)
[+2s] AXe ready: v2.3.0
[+10s] Pillow ready
[+22s] frames.swift compiled
[+25s] fps.swift compiled
[+29s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+139s] simulator booted
[+139s] all ready
