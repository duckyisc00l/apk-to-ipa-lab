SUMMARY: FAIL. launched, still running, crash reports 0, steps 2 ok / 1 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.jumpball (JumpBall)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.jumpball: 23235
launched (try 1)
## input steps
input tool: axe v2.3.0
screen: 402x874 points (steps may give X and Y in points or as 50%)
area app: 402x778 points at 0,62
shot 0-start
tap 50% 61% FAILED: Error: Device input is quarantined; nothing was sent. Check the simulator, then delete /var/folders/td/609dj45d7gl546wl1mn7dsbh0000gn/T/axe-hid-501/e39a8e72c16a28c-c8f1808a8cb74f3d-v3.sock.quarantine.json to allow input again.
shot 1-menu
tap 50% 45% (try 7)
tap 50% 45% (try 4)
shot 2-playing
shot 3-later
after the steps: still running
fps: no motion seen (373 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
## input errors (last lines)
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
✓ Tap at (201.0, 412.0) completed successfully
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
✓ Tap at (201.0, 412.0) completed successfully
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:105: objc[23235]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x116404310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-console.log:112: lx: dlsym glFramebufferTexture3D: not found
sim-console.log:113: lx: dlsym glGetTexLevelParameterfv: not found
sim-console.log:114: lx: dlsym glGetTexLevelParameteriv: not found
sim-console.log:115: lx: dlsym glTexImage2DMultisample: not found
sim-console.log:116: lx: dlsym glFramebufferTexture: not found
sim-console.log:117: lx: dlsym glProgramUniform1fv: not found   [x4 similar]
sim-console.log:118: lx: dlsym glProgramUniform1iv: not found   [x4 similar]
sim-console.log:125: lx: dlsym glProgramUniformMatrix2fv: not found   [x3 similar]
sim-console.log:128: lx: dlsym glProgramUniformMatrix2x3fv: not found   [x6 similar]
sim-console.log:134: lx: dlsym glProgramUniform1uiv: not found   [x2 similar]
sim-console.log:150: droid-missing: android.media.AudioManager.startBluetoothSco()   [x2 similar]
sim-console.log:581: lx-jni: method getTouchMinor (I)F: not found
sim-console.log:582: lx-jni: Java exception seen by native code: java.lang.NoSuchMethodError: getTouchMinor
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:86: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:100: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:154: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:162: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:163: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:190: [com.apple.xpc:connection] [0x113faa080] failed to do a bootstrap look-up: xpc_error=[3: No such process]   [x4 similar]
sim-applog.log:191: [com.apple.xpc:connection] [0x113faa080] invalidated after a failed init   [x4 similar]
sim-applog.log:198: [com.apple.CoreTelephony:Client] Updating selectors failed with: Error Domain=NSCocoaErrorDomain Code=4099 "The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: Connection init failed at lookup with error 3 - No such process." UserInfo={NSDebugDescription=The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: Connection init faile   [x3 similar]
... and 34 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: warmed the main font in 200 ms (background, from main())
perf: first frame 6120 ms after launch, 1352 ms after main()
perf: stall 278 ms = app code (taps, posts) 44 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 106 ms (7 views), other 126 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 72 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (2 views), other 70 ms
perf: stall 74 ms = app code (taps, posts) 29 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 45 ms
perf: stall 224 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 224 ms
perf: 3 frames, main thread stalls 5 over 16.7 ms, 4 over 50 ms, longest 278.0 ms, runtime work 391 us avg, 775 us max | so far 1 s drawing, 5 stalls, 4 over 50 ms, longest 278.0 ms, work max 775 us
perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 55 ms
perf: audio session ready in 370 ms (off the main thread)
perf: text input warmed in 84 ms
perf: stall 86 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 86 ms
perf: stall 109 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 109 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: warmed fallback fonts in 965 ms (background), each ms: 182 214 17 23 6 15 1 10 37 11 13 4 5 4 2 1 3 0
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 752 us avg, 752 us max | so far 2 s drawing, 12 stalls, 7 over 50 ms, longest 278.0 ms, work max 775 us
perf: stall 366 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 365 ms
perf: 4 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 366.3 ms, runtime work 2596 us avg, 10111 us max | so far 3 s drawing, 14 stalls, 8 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 35.5 ms, runtime work 104 us avg, 1543 us max | so far 4 s drawing, 16 stalls, 8 over 50 ms, longest 366.3 ms, work max 10111 us
perf: stall 66 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 66 ms
perf: 58 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 66.3 ms, runtime work 94 us avg, 358 us max | so far 5 s drawing, 17 stalls, 9 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.0 ms, runtime work 79 us avg, 168 us max | so far 6 s drawing, 17 stalls, 9 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 78 us avg, 233 us max | so far 7 s drawing, 17 stalls, 9 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.7 ms, runtime work 92 us avg, 232 us max | so far 8 s drawing, 18 stalls, 9 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 80 us avg, 226 us max | so far 9 s drawing, 18 stalls, 9 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 21.9 ms, runtime work 139 us avg, 3721 us max | so far 10 s drawing, 19 stalls, 9 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 73 us avg, 141 us max | so far 11 s drawing, 19 stalls, 9 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 29.9 ms, runtime work 76 us avg, 208 us max | so far 12 s drawing, 21 stalls, 9 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 55 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 45.0 ms, runtime work 102 us avg, 898 us max | so far 13 s drawing, 24 stalls, 9 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 54 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 45.4 ms, runtime work 80 us avg, 188 us max | so far 14 s drawing, 27 stalls, 9 over 50 ms, longest 366.3 ms, work max 10111 us
perf: stall 129 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 129 ms
perf: 47 frames, main thread stalls 5 over 16.7 ms, 1 over 50 ms, longest 129.2 ms, runtime work 84 us avg, 210 us max | so far 15 s drawing, 32 stalls, 10 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 28.2 ms, runtime work 94 us avg, 321 us max | so far 16 s drawing, 33 stalls, 10 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.8 ms, runtime work 87 us avg, 426 us max | so far 17 s drawing, 33 stalls, 10 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 92 us avg, 761 us max | so far 18 s drawing, 33 stalls, 10 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 73 us avg, 155 us max | so far 19 s drawing, 33 stalls, 10 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 81 us avg, 167 us max | so far 20 s drawing, 33 stalls, 10 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 83 us avg, 184 us max | so far 21 s drawing, 33 stalls, 10 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 91 us avg, 354 us max | so far 22 s drawing, 33 stalls, 10 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 74 us avg, 161 us max | so far 23 s drawing, 33 stalls, 10 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.8 ms, runtime work 95 us avg, 1490 us max | so far 24 s drawing, 33 stalls, 10 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 72 us avg, 140 us max | so far 25 s drawing, 33 stalls, 10 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 76 us avg, 169 us max | so far 26 s drawing, 33 stalls, 10 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 92 us avg, 276 us max | so far 27 s drawing, 33 stalls, 10 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 71 us avg, 269 us max | so far 28 s drawing, 33 stalls, 10 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 62 us avg, 166 us max | so far 29 s drawing, 33 stalls, 10 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 61 us avg, 210 us max | so far 30 s drawing, 33 stalls, 10 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.1 ms, runtime work 74 us avg, 216 us max | so far 31 s drawing, 33 stalls, 10 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.1 ms, runtime work 79 us avg, 235 us max | so far 32 s drawing, 33 stalls, 10 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.8 ms, runtime work 83 us avg, 312 us max | so far 33 s drawing, 33 stalls, 10 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 91 us avg, 224 us max | so far 34 s drawing, 33 stalls, 10 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 82 us avg, 509 us max | so far 35 s drawing, 33 stalls, 10 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 73 us avg, 150 us max | so far 36 s drawing, 33 stalls, 10 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 68 us avg, 129 us max | so far 37 s drawing, 33 stalls, 10 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 79 us avg, 204 us max | so far 38 s drawing, 33 stalls, 10 over 50 ms, longest 366.3 ms, work max 10111 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.7 ms, runtime work 300 us avg, 12669 us max | so far 39 s drawing, 33 stalls, 10 over 50 ms, longest 366.3 ms, work max 12669 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 82 us avg, 436 us max | so far 40 s drawing, 33 stalls, 10 over 50 ms, longest 366.3 ms, work max 12669 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 25.8 ms, runtime work 74 us avg, 180 us max | so far 41 s drawing, 34 stalls, 10 over 50 ms, longest 366.3 ms, work max 12669 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 78 us avg, 160 us max | so far 42 s drawing, 34 stalls, 10 over 50 ms, longest 366.3 ms, work max 12669 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 88 us avg, 651 us max | so far 43 s drawing, 34 stalls, 10 over 50 ms, longest 366.3 ms, work max 12669 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 74 us avg, 306 us max | so far 44 s drawing, 34 stalls, 10 over 50 ms, longest 366.3 ms, work max 12669 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 82 us avg, 246 us max | so far 45 s drawing, 34 stalls, 10 over 50 ms, longest 366.3 ms, work max 12669 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 86 us avg, 260 us max | so far 46 s drawing, 34 stalls, 10 over 50 ms, longest 366.3 ms, work max 12669 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 119 us avg, 2153 us max | so far 47 s drawing, 34 stalls, 10 over 50 ms, longest 366.3 ms, work max 12669 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 82 us avg, 234 us max | so far 48 s drawing, 34 stalls, 10 over 50 ms, longest 366.3 ms, work max 12669 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 74 us avg, 147 us max | so far 49 s drawing, 34 stalls, 10 over 50 ms, longest 366.3 ms, work max 12669 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 72 us avg, 161 us max | so far 50 s drawing, 34 stalls, 10 over 50 ms, longest 366.3 ms, work max 12669 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 72 us avg, 163 us max | so far 51 s drawing, 34 stalls, 10 over 50 ms, longest 366.3 ms, work max 12669 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 73 us avg, 160 us max | so far 52 s drawing, 34 stalls, 10 over 50 ms, longest 366.3 ms, work max 12669 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.6 ms, runtime work 126 us avg, 2356 us max | so far 53 s drawing, 34 stalls, 10 over 50 ms, longest 366.3 ms, work max 12669 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 80 us avg, 230 us max | so far 54 s drawing, 34 stalls, 10 over 50 ms, longest 366.3 ms, work max 12669 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 83 us avg, 262 us max | so far 55 s drawing, 34 stalls, 10 over 50 ms, longest 366.3 ms, work max 12669 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 84 us avg, 210 us max | so far 56 s drawing, 34 stalls, 10 over 50 ms, longest 366.3 ms, work max 12669 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 92 us avg, 368 us max | so far 57 s drawing, 34 stalls, 10 over 50 ms, longest 366.3 ms, work max 12669 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.7 ms, runtime work 79 us avg, 255 us max | so far 58 s drawing, 34 stalls, 10 over 50 ms, longest 366.3 ms, work max 12669 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 92 us avg, 326 us max | so far 59 s drawing, 34 stalls, 10 over 50 ms, longest 366.3 ms, work max 12669 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 84 us avg, 148 us max | so far 60 s drawing, 34 stalls, 10 over 50 ms, longest 366.3 ms, work max 12669 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 66 us avg, 162 us max | so far 61 s drawing, 34 stalls, 10 over 50 ms, longest 366.3 ms, work max 12669 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 81 us avg, 179 us max | so far 62 s drawing, 34 stalls, 10 over 50 ms, longest 366.3 ms, work max 12669 us
## last lines of the app's output
2026-12-23 01:52:47.587 JumpBall[23235:295609] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.4 ms, runtime work 133 us avg, 853 us max | so far 354 s drawing, 41 stalls, 13 over 50 ms, longest 366.3 ms, work max 13859 us
2026-12-23 01:52:48.597 JumpBall[23235:295609] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.9 ms, runtime work 108 us avg, 1004 us max | so far 355 s drawing, 41 stalls, 13 over 50 ms, longest 366.3 ms, work max 13859 us
2026-12-23 01:52:49.596 JumpBall[23235:295609] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.3 ms, runtime work 106 us avg, 418 us max | so far 356 s drawing, 41 stalls, 13 over 50 ms, longest 366.3 ms, work max 13859 us
2026-12-23 01:52:50.594 JumpBall[23235:295609] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 78 us avg, 169 us max | so far 357 s drawing, 41 stalls, 13 over 50 ms, longest 366.3 ms, work max 13859 us
2026-12-23 01:52:51.006 JumpBall[23235:295609] perf: stall 399 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 399 ms
2026-12-23 01:52:51.596 JumpBall[23235:295609] perf: 36 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 399.8 ms, runtime work 89 us avg, 222 us max | so far 358 s drawing, 43 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:52:52.599 JumpBall[23235:295609] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.0 ms, runtime work 101 us avg, 1097 us max | so far 359 s drawing, 43 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:52:53.604 JumpBall[23235:295609] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 114 us avg, 786 us max | so far 360 s drawing, 43 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:52:54.611 JumpBall[23235:295609] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.2 ms, runtime work 328 us avg, 13602 us max | so far 361 s drawing, 44 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:52:55.612 JumpBall[23235:295609] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 161 us avg, 3005 us max | so far 362 s drawing, 44 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:52:56.615 JumpBall[23235:295609] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 37.2 ms, runtime work 125 us avg, 1515 us max | so far 363 s drawing, 45 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:52:57.614 JumpBall[23235:295609] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 111 us avg, 1049 us max | so far 364 s drawing, 45 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:52:58.615 JumpBall[23235:295609] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.3 ms, runtime work 74 us avg, 172 us max | so far 365 s drawing, 45 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:52:59.615 JumpBall[23235:295609] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 73 us avg, 176 us max | so far 366 s drawing, 45 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:53:00.615 JumpBall[23235:295609] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 86 us avg, 219 us max | so far 367 s drawing, 45 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:53:01.617 JumpBall[23235:295609] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 72 us avg, 159 us max | so far 368 s drawing, 45 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:53:02.620 JumpBall[23235:295609] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 76 us avg, 204 us max | so far 369 s drawing, 45 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:53:03.623 JumpBall[23235:295609] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 73 us avg, 174 us max | so far 370 s drawing, 45 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:53:04.624 JumpBall[23235:295609] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 79 us avg, 153 us max | so far 371 s drawing, 45 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:53:05.628 JumpBall[23235:295609] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 84 us avg, 336 us max | so far 372 s drawing, 45 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:53:06.630 JumpBall[23235:295609] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 27.5 ms, runtime work 74 us avg, 292 us max | so far 373 s drawing, 46 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:53:07.635 JumpBall[23235:295609] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 89 us avg, 385 us max | so far 374 s drawing, 46 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:53:08.637 JumpBall[23235:295609] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 23.7 ms, runtime work 68 us avg, 217 us max | so far 375 s drawing, 47 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:53:09.637 JumpBall[23235:295609] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 67 us avg, 152 us max | so far 376 s drawing, 47 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:53:10.641 JumpBall[23235:295609] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 71 us avg, 150 us max | so far 377 s drawing, 47 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:53:11.641 JumpBall[23235:295609] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 77 us avg, 186 us max | so far 378 s drawing, 47 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:53:12.645 JumpBall[23235:295609] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 95 us avg, 194 us max | so far 379 s drawing, 47 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:53:13.649 JumpBall[23235:295609] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 91 us avg, 599 us max | so far 380 s drawing, 47 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:53:14.652 JumpBall[23235:295609] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.3 ms, runtime work 106 us avg, 915 us max | so far 381 s drawing, 47 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:53:15.655 JumpBall[23235:295609] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 113 us avg, 1821 us max | so far 382 s drawing, 47 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:53:16.655 JumpBall[23235:295609] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 104 us avg, 814 us max | so far 383 s drawing, 47 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:53:17.658 JumpBall[23235:295609] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 106 us avg, 404 us max | so far 384 s drawing, 47 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:53:18.662 JumpBall[23235:295609] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.8 ms, runtime work 101 us avg, 347 us max | so far 385 s drawing, 47 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:53:19.663 JumpBall[23235:295609] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 93 us avg, 278 us max | so far 386 s drawing, 47 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:53:20.664 JumpBall[23235:295609] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 91 us avg, 189 us max | so far 387 s drawing, 47 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:53:21.665 JumpBall[23235:295609] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 90 us avg, 186 us max | so far 388 s drawing, 47 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:53:22.668 JumpBall[23235:295609] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 106 us avg, 1080 us max | so far 389 s drawing, 47 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:53:23.672 JumpBall[23235:295609] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.2 ms, runtime work 152 us avg, 3547 us max | so far 390 s drawing, 48 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:53:24.674 JumpBall[23235:295609] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 87 us avg, 202 us max | so far 391 s drawing, 48 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:53:25.677 JumpBall[23235:295609] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 82 us avg, 148 us max | so far 392 s drawing, 48 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
## app's system log (last lines, full in sim-applog.log)
2026-12-23 01:53:16.367 Df JumpBall[23235:482b9] [com.apple.WebKit:ProcessSuspension] 0x1640e8120 - [PID=23525, throttler=0x1640c8710] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-23 01:53:16.368 Df JumpBall[23235:482b9] [com.apple.WebKit:ProcessSuspension] 0x1640e8240 - [PID=23527, throttler=0x1640c8cd0] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-23 01:53:16.368 Df JumpBall[23235:484e1] [com.apple.WebKit:Process] WebContent[23525] 0x10924c008 - [webPageID=465] WebPage::runJavaScriptInFrameInScriptWorld: frameID=0
2026-12-23 01:53:16.368 Df JumpBall[23235:484e1] [com.apple.WebKit:Process] WebContent[23525] 0x10924c008 - [webPageID=465] WebPage::runJavaScriptInFrameInScriptWorld: Request to run JavaScript succeeded
2026-12-23 01:53:16.368 Df JumpBall[23235:484e1] [com.apple.WebKit:Process] WebContent[23527] 0x1066d4008 - [webPageID=1412] WebPage::runJavaScriptInFrameInScriptWorld: frameID=0
2026-12-23 01:53:16.368 Df JumpBall[23235:484e1] [com.apple.WebKit:Process] WebContent[23527] 0x1066d4008 - [webPageID=1412] WebPage::runJavaScriptInFrameInScriptWorld: Request to run JavaScript succeeded
2026-12-23 01:53:16.368 Df JumpBall[23235:482b9] [com.apple.WebKit:ProcessSuspension] 0x1640e8120 - [PID=23525, throttler=0x1640c8710] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-23 01:53:16.369 Df JumpBall[23235:482b9] [com.apple.WebKit:ProcessSuspension] 0x1640e8240 - [PID=23527, throttler=0x1640c8cd0] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-23 01:53:16.567 Df JumpBall[23235:482b9] [com.apple.WebKit:ProcessSuspension] 0x1640e82a0 - [PID=23525, throttler=0x1640c8710] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-23 01:53:16.567 Df JumpBall[23235:482b9] [com.apple.WebKit:ProcessSuspension] 0x1640e8360 - [PID=23527, throttler=0x1640c8cd0] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-23 01:53:16.567 Df JumpBall[23235:484e1] [com.apple.WebKit:Process] WebContent[23525] 0x10924c008 - [webPageID=465] WebPage::runJavaScriptInFrameInScriptWorld: frameID=0
2026-12-23 01:53:16.568 Df JumpBall[23235:484e1] [com.apple.WebKit:Process] WebContent[23525] 0x10924c008 - [webPageID=465] WebPage::runJavaScriptInFrameInScriptWorld: Request to run JavaScript succeeded
2026-12-23 01:53:16.568 Df JumpBall[23235:482b9] [com.apple.WebKit:ProcessSuspension] 0x1640e82a0 - [PID=23525, throttler=0x1640c8710] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-23 01:53:16.568 Df JumpBall[23235:484e1] [com.apple.WebKit:Process] WebContent[23527] 0x1066d4008 - [webPageID=1412] WebPage::runJavaScriptInFrameInScriptWorld: frameID=0
2026-12-23 01:53:16.568 Df JumpBall[23235:484e1] [com.apple.WebKit:Process] WebContent[23527] 0x1066d4008 - [webPageID=1412] WebPage::runJavaScriptInFrameInScriptWorld: Request to run JavaScript succeeded
2026-12-23 01:53:16.569 Df JumpBall[23235:482b9] [com.apple.WebKit:ProcessSuspension] 0x1640e8360 - [PID=23527, throttler=0x1640c8cd0] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-23 01:53:16.648 Df JumpBall[23235:482b9] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 104 us avg, 814 us max | so far 383 s drawing, 47 stalls, 14 over 50 ms, longest 399.8 ms, work max 13859 us
2026-12-23 01:53:16.767 Df JumpBall[23235:482b9] [com.apple.WebKit:ProcessSuspension] 0x1640e83f0 - [PID=23525, throttler=0x1640c8710] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-23 01:53:16.768 Df JumpBall[23235:482b9] [com.apple.WebKit:ProcessSuspension] 0x1640e84b0 - [PID=23527, throttler=0x1640c8cd0] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-23 01:53:16.770 Df JumpBall[23235:484e1] [com.apple.WebKit:Process] WebContent[23525] 0x10924c008 - [webPageID=465] WebPage::runJavaScriptInFrameInScriptWorld: frameID=0
2026-12-23 01:53:16.770 Df JumpBall[23235:484e1] [com.apple.WebKit:Process] WebContent[23527] 0x1066d4008 - [webPageID=1412] WebPage::runJavaScriptInFrameInScriptWorld: frameID=0
2026-12-23 01:53:16.771 Df JumpBall[23235:484e1] [com.apple.WebKit:Process] WebContent[23527] 0x1066d4008 - [webPageID=1412] WebPage::runJavaScriptInFrameInScriptWorld: Request to run JavaScript succeeded
2026-12-23 01:53:16.772 Df JumpBall[23235:482b9] [com.apple.WebKit:ProcessSuspension] 0x1640e84b0 - [PID=23527, throttler=0x1640c8cd0] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-23 01:53:16.772 Df JumpBall[23235:484e1] [com.apple.WebKit:Process] WebContent[23525] 0x10924c008 - [webPageID=465] WebPage::runJavaScriptInFrameInScriptWorld: Request to run JavaScript succeeded
2026-12-23 01:53:16.772 Df JumpBall[23235:482b9] [com.apple.WebKit:ProcessSuspension] 0x1640e83f0 - [PID=23525, throttler=0x1640c8710] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
## where the time went
+0s start
+4s signed
+11s booted, home screen up
+14s installed
+18s launched
+91s watched 45s
+92s input tool ready
+347s steps done
+398s recording turned into GIF and contact sheet
+416s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+3s] AXe ready: v2.3.0
[+8s] Pillow ready
[+28s] frames.swift compiled
[+28s] all ready
