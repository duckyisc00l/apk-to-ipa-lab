SUMMARY: FAIL. launched, still running, crash reports 0, steps 4 ok / 0 failed, expects 0 passed / 1 failed

app: com.duckyisc00l.capybaraadventure (CapybaraAdventure)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.capybaraadventure: 43764
launched (try 1)
## input steps
input tool: axe v2.3.0
screen: 874x402 points (steps may give X and Y in points or as 50%)
landscape: the screen was measured sideways already (874x402 points), taps go as they are
area app: 750x382 points at 62,0
shot 0-start
tap 69% 80% (input stopped part way: may have gone through)
shot 1-after-play
tap 50% 50% (try 8)
tap 50% 50% (try 4)
tap 50% 50% (try 8)
shot 2-jumping
moving: FAIL (0.2% of the picture changed in 3 s: it stands still)
shot 3-later
after the steps: still running
fps: median 5, p10 5, best 6 over 10 seconds of motion (379 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:49: lx-jni: Java exception seen by native code: java.io.FileNotFoundException: /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/533889D7-EBEE-4989-820A-1CA1F24171A8/Documents/droid-data/external/Android/obb/com.Revenko.org.CapybaraAdventure/main.10.com.Revenko.org.CapybaraAdventure.obb: open failed: ENOENT (No such file or dire
sim-console.log:85: objc[43764]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x11584c310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-console.log:104: lx: dlsym glFramebufferTexture3D: not found
sim-console.log:105: lx: dlsym glGetTexLevelParameterfv: not found
sim-console.log:106: lx: dlsym glGetTexLevelParameteriv: not found
sim-console.log:107: lx: dlsym glTexImage2DMultisample: not found
sim-console.log:108: lx: dlsym glFramebufferTexture: not found
sim-console.log:109: lx: dlsym glProgramUniform1fv: not found   [x4 similar]
sim-console.log:110: lx: dlsym glProgramUniform1iv: not found   [x4 similar]
sim-console.log:117: lx: dlsym glProgramUniformMatrix2fv: not found   [x3 similar]
sim-console.log:120: lx: dlsym glProgramUniformMatrix2x3fv: not found   [x6 similar]
sim-console.log:126: lx: dlsym glProgramUniform1uiv: not found   [x2 similar]
sim-console.log:528: I/Unity: Ad's load error: TIMEOUT - [UnityAds] Timeout while loading Rewarded_Android   [x2 similar]
sim-console.log:641: I/Unity: Ad's load error: TIMEOUT - [UnityAds] Timeout while loading Interstitial_Android   [x2 similar]
sim-applog.log:9: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:84: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:98: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:147: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:148: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:243: [com.apple.avfaudio:avae]      AVAudioIONodeImpl.mm:235   Engine@0x10f91b0c0: associating with audio session (0x0), error -10879
sim-applog.log:275: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1461  Could not load preset file, invalid model/product name!
sim-applog.log:326: [com.apple.locationd.Core:Core] {"msg":"file does not exist... clearing", "file":/Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/private/var/Managed Preferences/kCFPreferencesCurrentUser/com.apple.CoreMotion.plist, "error":Error Domain=NSCocoaErrorDomain Code=260 "The file “com.apple.CoreMotion.
## smoothness (perf probe)
perf: probe on
perf: warmed the main font in 500 ms (background, from main())
perf: first frame 3548 ms after launch, 1057 ms after main()
perf: stall 99 ms = app code (taps, posts) 26 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 54 ms (7 views), other 17 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 6 frames, main thread stalls 8 over 16.7 ms, 1 over 50 ms, longest 99.1 ms, runtime work 276 us avg, 847 us max | so far 1 s drawing, 8 stalls, 1 over 50 ms, longest 99.1 ms, work max 847 us
perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
perf: audio session ready in 194 ms (off the main thread)
perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
perf: text input warmed in 55 ms
perf: stall 61 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 61 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: warmed fallback fonts in 695 ms (background), each ms: 59 2 1 3 3 4 0 16 2 7 2 2 1 2 1 8 1 0
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 451 us avg, 451 us max | so far 2 s drawing, 13 stalls, 4 over 50 ms, longest 99.1 ms, work max 847 us
perf: 37 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.9 ms, runtime work 355 us avg, 10208 us max | so far 3 s drawing, 14 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 80 us avg, 152 us max | so far 4 s drawing, 14 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 77 us avg, 156 us max | so far 5 s drawing, 14 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 94 us avg, 1128 us max | so far 6 s drawing, 14 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 63 us avg, 119 us max | so far 7 s drawing, 14 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 61 us avg, 123 us max | so far 8 s drawing, 14 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 63 us avg, 145 us max | so far 9 s drawing, 14 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 102 us avg, 1656 us max | so far 10 s drawing, 14 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 73 us avg, 178 us max | so far 11 s drawing, 14 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 81 us avg, 257 us max | so far 12 s drawing, 14 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 78 us avg, 167 us max | so far 13 s drawing, 14 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.8 ms, runtime work 74 us avg, 947 us max | so far 14 s drawing, 14 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 57 us avg, 134 us max | so far 15 s drawing, 14 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 85 us avg, 629 us max | so far 16 s drawing, 14 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 104 us avg, 551 us max | so far 17 s drawing, 14 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 76 us avg, 161 us max | so far 18 s drawing, 14 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 75 us avg, 180 us max | so far 19 s drawing, 14 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 57 us avg, 109 us max | so far 20 s drawing, 14 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 59 us avg, 200 us max | so far 21 s drawing, 14 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 60 us avg, 194 us max | so far 22 s drawing, 14 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 64 us avg, 141 us max | so far 23 s drawing, 14 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 65 us avg, 206 us max | so far 24 s drawing, 14 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 67 us avg, 145 us max | so far 25 s drawing, 14 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 66 us avg, 252 us max | so far 26 s drawing, 14 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 88 us avg, 252 us max | so far 27 s drawing, 14 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.7 ms, runtime work 139 us avg, 3265 us max | so far 28 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 76 us avg, 260 us max | so far 29 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.8 ms, runtime work 81 us avg, 256 us max | so far 30 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 65 us avg, 112 us max | so far 31 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 73 us avg, 247 us max | so far 32 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 69 us avg, 161 us max | so far 33 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 83 us avg, 259 us max | so far 34 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 69 us avg, 131 us max | so far 35 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 62 us avg, 137 us max | so far 36 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 61 us avg, 195 us max | so far 37 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 62 us avg, 143 us max | so far 38 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 65 us avg, 226 us max | so far 39 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 57 us avg, 96 us max | so far 40 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 65 us avg, 142 us max | so far 41 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 66 us avg, 131 us max | so far 42 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.9 ms, runtime work 148 us avg, 4124 us max | so far 43 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 64 us avg, 120 us max | so far 44 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 66 us avg, 326 us max | so far 45 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 64 us avg, 142 us max | so far 46 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 57 us avg, 130 us max | so far 47 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 60 us avg, 122 us max | so far 48 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 61 us avg, 319 us max | so far 49 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 60 us avg, 146 us max | so far 50 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 55 us avg, 96 us max | so far 51 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 62 us avg, 122 us max | so far 52 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 57 us avg, 125 us max | so far 53 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 65 us avg, 186 us max | so far 54 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.8 ms, runtime work 76 us avg, 676 us max | so far 55 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 66 us avg, 148 us max | so far 56 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.9 ms, runtime work 70 us avg, 232 us max | so far 57 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 64 us avg, 110 us max | so far 58 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 68 us avg, 189 us max | so far 59 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 71 us avg, 518 us max | so far 60 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 71 us avg, 177 us max | so far 61 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 66 us avg, 197 us max | so far 62 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 76 us avg, 276 us max | so far 63 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 65 us avg, 184 us max | so far 64 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 63 us avg, 139 us max | so far 65 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 59 us avg, 129 us max | so far 66 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 60 us avg, 142 us max | so far 67 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 69 us avg, 330 us max | so far 68 s drawing, 15 stalls, 4 over 50 ms, longest 99.1 ms, work max 10208 us
## last lines of the app's output
2026-12-25 00:16:25.201 CapybaraAdventure[43764:118926] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 66 us avg, 137 us max | so far 291 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:26.203 CapybaraAdventure[43764:118926] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 68 us avg, 161 us max | so far 292 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:27.208 CapybaraAdventure[43764:118926] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 66 us avg, 211 us max | so far 293 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:28.212 CapybaraAdventure[43764:118926] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 63 us avg, 128 us max | so far 294 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:29.214 CapybaraAdventure[43764:118926] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 75 us avg, 377 us max | so far 295 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:30.216 CapybaraAdventure[43764:118926] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 86 us avg, 211 us max | so far 296 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:31.219 CapybaraAdventure[43764:118926] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 85 us avg, 422 us max | so far 297 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:32.224 CapybaraAdventure[43764:118926] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 97 us avg, 466 us max | so far 298 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:33.226 CapybaraAdventure[43764:118926] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 70 us avg, 200 us max | so far 299 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:34.230 CapybaraAdventure[43764:118926] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 71 us avg, 299 us max | so far 300 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:35.231 CapybaraAdventure[43764:118926] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 74 us avg, 293 us max | so far 301 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:36.233 CapybaraAdventure[43764:118926] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.5 ms, runtime work 87 us avg, 1282 us max | so far 302 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:37.237 CapybaraAdventure[43764:118926] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 59 us avg, 100 us max | so far 303 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:38.241 CapybaraAdventure[43764:118926] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 60 us avg, 121 us max | so far 304 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:39.243 CapybaraAdventure[43764:118926] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 69 us avg, 132 us max | so far 305 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:39.889 CapybaraAdventure[43764:118926] perf: touch on com.unity3d.player.UnityPlayer, which took it
2026-12-25 00:16:39.944 CapybaraAdventure[43764:118926] perf: tap to frame 16.5 ms (#ffffffff)
2026-12-25 00:16:40.247 CapybaraAdventure[43764:118926] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.4 ms, runtime work 62 us avg, 199 us max | so far 306 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:41.252 CapybaraAdventure[43764:118926] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 64 us avg, 151 us max | so far 307 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:42.257 CapybaraAdventure[43764:118926] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 69 us avg, 174 us max | so far 308 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:43.260 CapybaraAdventure[43764:118926] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 79 us avg, 223 us max | so far 309 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:44.260 CapybaraAdventure[43764:118926] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 85 us avg, 158 us max | so far 310 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
I/Unity: Ad's load error: TIMEOUT - [UnityAds] Timeout while loading Interstitial_Android

2026-12-25 00:16:45.261 CapybaraAdventure[43764:118926] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 74 us avg, 210 us max | so far 311 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:46.261 CapybaraAdventure[43764:118926] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 75 us avg, 207 us max | so far 312 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:47.262 CapybaraAdventure[43764:118926] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 67 us avg, 168 us max | so far 313 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:48.266 CapybaraAdventure[43764:118926] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 72 us avg, 151 us max | so far 314 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:49.267 CapybaraAdventure[43764:118926] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 63 us avg, 174 us max | so far 315 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:50.267 CapybaraAdventure[43764:118926] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.2 ms, runtime work 118 us avg, 2891 us max | so far 316 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:51.269 CapybaraAdventure[43764:118926] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 76 us avg, 225 us max | so far 317 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:52.273 CapybaraAdventure[43764:118926] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 84 us avg, 201 us max | so far 318 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:53.276 CapybaraAdventure[43764:118926] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 73 us avg, 160 us max | so far 319 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:54.280 CapybaraAdventure[43764:118926] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 70 us avg, 133 us max | so far 320 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:55.284 CapybaraAdventure[43764:118926] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 76 us avg, 153 us max | so far 321 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:56.285 CapybaraAdventure[43764:118926] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 97 us avg, 1440 us max | so far 322 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:57.289 CapybaraAdventure[43764:118926] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 65 us avg, 122 us max | so far 323 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:58.290 CapybaraAdventure[43764:118926] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 67 us avg, 153 us max | so far 324 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:59.292 CapybaraAdventure[43764:118926] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 73 us avg, 197 us max | so far 325 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:17:00.295 CapybaraAdventure[43764:118926] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 78 us avg, 494 us max | so far 326 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
## app's system log (last lines, full in sim-applog.log)
2026-12-25 00:16:39.927 Df CapybaraAdventure[43764:1d08e] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x10fa30400>; contextId: 0x4251188D
2026-12-25 00:16:39.931 Df CapybaraAdventure[43764:1d08e] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x10f998b00; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-25 00:16:39.944 Df CapybaraAdventure[43764:1d08e] perf: tap to frame 16.5 ms (#ffffffff)
2026-12-25 00:16:40.247 Df CapybaraAdventure[43764:1d08e] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.4 ms, runtime work 62 us avg, 199 us max | so far 306 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:41.252 Df CapybaraAdventure[43764:1d08e] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 64 us avg, 151 us max | so far 307 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:42.257 Df CapybaraAdventure[43764:1d08e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 69 us avg, 174 us max | so far 308 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:43.260 Df CapybaraAdventure[43764:1d08e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 79 us avg, 223 us max | so far 309 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:44.260 Df CapybaraAdventure[43764:1d08e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 85 us avg, 158 us max | so far 310 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:45.261 Df CapybaraAdventure[43764:1d08e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 74 us avg, 210 us max | so far 311 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:45.817 A  CapybaraAdventure[43764:1d0fb] (CoreFoundation) Loading Preferences From User Session CFPrefsD
2026-12-25 00:16:46.261 Df CapybaraAdventure[43764:1d08e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 75 us avg, 207 us max | so far 312 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:47.262 Df CapybaraAdventure[43764:1d08e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 67 us avg, 168 us max | so far 313 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:48.266 Df CapybaraAdventure[43764:1d08e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 72 us avg, 151 us max | so far 314 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:49.266 Df CapybaraAdventure[43764:1d08e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 63 us avg, 174 us max | so far 315 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:50.266 Df CapybaraAdventure[43764:1d08e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.2 ms, runtime work 118 us avg, 2891 us max | so far 316 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:51.269 Df CapybaraAdventure[43764:1d08e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 76 us avg, 225 us max | so far 317 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:52.273 Df CapybaraAdventure[43764:1d08e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 84 us avg, 201 us max | so far 318 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:53.276 Df CapybaraAdventure[43764:1d08e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 73 us avg, 160 us max | so far 319 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:54.280 Df CapybaraAdventure[43764:1d08e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 70 us avg, 133 us max | so far 320 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:55.284 Df CapybaraAdventure[43764:1d08e] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 76 us avg, 153 us max | so far 321 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:56.285 Df CapybaraAdventure[43764:1d08e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 97 us avg, 1440 us max | so far 322 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:57.289 Df CapybaraAdventure[43764:1d08e] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 65 us avg, 122 us max | so far 323 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:58.290 Df CapybaraAdventure[43764:1d08e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 67 us avg, 153 us max | so far 324 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:16:59.292 Df CapybaraAdventure[43764:1d08e] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 73 us avg, 197 us max | so far 325 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
2026-12-25 00:17:00.295 Df CapybaraAdventure[43764:1d08e] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 78 us avg, 494 us max | so far 326 s drawing, 22 stalls, 5 over 50 ms, longest 99.1 ms, work max 10208 us
## where the time went
+0s start
+0s simulator booted by prep.sh
+1s signed
+1s booted, home screen up
+3s installed
+5s launched
+82s watched 45s
+83s input tool ready
+336s steps done
+368s recording turned into GIF and contact sheet
+373s logs read, done
### prep.sh (background, from job start)
[+5s] AXe ready: v2.3.0
[+6s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+55s] Pillow ready
[+162s] simulator booted
[+179s] frames.swift compiled
[+189s] fps.swift compiled
[+189s] all ready
