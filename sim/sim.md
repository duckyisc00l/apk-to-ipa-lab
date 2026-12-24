SUMMARY: PASS. launched, still running, crash reports 0, steps 4 ok / 0 failed, expects 1 passed / 0 failed

app: com.duckyisc00l.beltzl (BeltzL)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.beltzl: 4196
launched (try 1)
## input steps
input tool: axe v2.3.0
screen: 402x874 points (steps may give X and Y in points or as 50%)
area app: 402x778 points at 0,62
shot 0-start
tap 50% 59% (try 8)
shot 1-how-to
tap 50% 96% (try 3)
shot 2-level
tap 30% 37% (try 2)
shot 3-belt-tapped
tap 70% 37% (input stopped part way: may have gone through)
shot 4-later
health: PASS the phone check answers: Played 6 min;Heat: normal now, normal at most (normal at the start);Battery: not known here;Processor: 85% of one core (typical), 100% at busy times;Frames: 62 a second (typical), 60 at slow times;Touch reaches the app after 47 ms (typical), 294 ms at worst, 4 touches;   10s  battery -100%  heat normal   processor 108%   34 frames/s  room left 0 MB;   20s  battery -100%  heat normal   processor  91%   62 frames/s  room left 0 MB;
after the steps: still running
fps: no motion seen (378 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:3: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:4: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:56: E/Unity: java.lang.ClassNotFoundException: com.google.android.play.core.assetpacks.AssetPackManager   [x2 similar]
sim-console.log:101: lx: dlsym glFramebufferTexture3D: not found
sim-console.log:102: lx: dlsym glGetTexLevelParameterfv: not found
sim-console.log:103: lx: dlsym glGetTexLevelParameteriv: not found
sim-console.log:104: lx: dlsym glTexImage2DMultisample: not found
sim-console.log:105: lx: dlsym glFramebufferTexture: not found
sim-console.log:106: lx: dlsym glProgramUniform1fv: not found   [x4 similar]
sim-console.log:107: lx: dlsym glProgramUniform1iv: not found   [x4 similar]
sim-console.log:114: lx: dlsym glProgramUniformMatrix2fv: not found   [x3 similar]
sim-console.log:117: lx: dlsym glProgramUniformMatrix2x3fv: not found   [x6 similar]
sim-console.log:123: lx: dlsym glProgramUniform1uiv: not found   [x2 similar]
sim-console.log:485: objc[4196]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x11ffb4310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runti
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:79: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:93: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:161: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:162: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:251: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1461  Could not load preset file, invalid model/product name!
sim-applog.log:263: [com.apple.coreaudio:AQ]        LoudnessManager.mm:1755  ReadPListFile: unable to open stream for LoudnessManager plist
sim-applog.log:275: [com.apple.locationd.Core:Core] {"msg":"file does not exist... clearing", "file":/Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/private/var/Managed Preferences/kCFPreferencesCurrentUser/com.apple.CoreMotion.plist, "error":Error Domain=NSCocoaErrorDomain Code=260 "The file “com.apple.CoreMotion.
sim-applog.log:867: [com.apple.UIKit:UIFocus] Failed to update focus with context <UIFocusUpdateContext: 0x10f0f6800; previouslyFocusedItem: (nil); nextFocusedItem: (nil); focusHeading: None>. No additional info available.
## smoothness (perf probe)
perf: probe on
perf: first frame 5228 ms after launch, 649 ms after main()
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 138 ms (background, from main())
perf: 7 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 35.6 ms, runtime work 233 us avg, 757 us max | so far 1 s drawing, 4 stalls, 0 over 50 ms, longest 35.6 ms, work max 757 us
perf: text input warmed in 61 ms
perf: stall 67 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 67 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: warmed fallback fonts in 849 ms (background), each ms: 138 143 13 25 7 17 0 5 45 12 1 3 4 2 7 0 1 0
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 273 us avg, 273 us max | so far 2 s drawing, 5 stalls, 1 over 50 ms, longest 35.6 ms, work max 757 us
perf: 22 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.7 ms, runtime work 525 us avg, 10309 us max | so far 3 s drawing, 5 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 70 us avg, 214 us max | so far 4 s drawing, 5 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 69 us avg, 219 us max | so far 5 s drawing, 5 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 80 us avg, 851 us max | so far 6 s drawing, 5 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 126 us avg, 2067 us max | so far 7 s drawing, 5 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 90 us avg, 654 us max | so far 8 s drawing, 5 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 87 us avg, 228 us max | so far 9 s drawing, 5 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 99 us avg, 599 us max | so far 10 s drawing, 5 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 90 us avg, 357 us max | so far 11 s drawing, 5 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 85 us avg, 470 us max | so far 12 s drawing, 5 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 24.7 ms, runtime work 111 us avg, 926 us max | so far 13 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 126 us avg, 2615 us max | so far 14 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 74 us avg, 176 us max | so far 15 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 87 us avg, 487 us max | so far 16 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.2 ms, runtime work 79 us avg, 424 us max | so far 17 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.3 ms, runtime work 107 us avg, 1755 us max | so far 18 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 61 us avg, 148 us max | so far 19 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 74 us avg, 279 us max | so far 20 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 70 us avg, 306 us max | so far 21 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 79 us avg, 351 us max | so far 22 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 89 us avg, 616 us max | so far 23 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.4 ms, runtime work 76 us avg, 227 us max | so far 24 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.7 ms, runtime work 74 us avg, 151 us max | so far 25 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 73 us avg, 262 us max | so far 26 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 71 us avg, 179 us max | so far 27 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.1 ms, runtime work 81 us avg, 426 us max | so far 28 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 83 us avg, 338 us max | so far 29 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 72 us avg, 126 us max | so far 30 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.9 ms, runtime work 71 us avg, 273 us max | so far 31 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 81 us avg, 244 us max | so far 32 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.7 ms, runtime work 69 us avg, 254 us max | so far 33 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 68 us avg, 190 us max | so far 34 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.4 ms, runtime work 78 us avg, 370 us max | so far 35 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 91 us avg, 765 us max | so far 36 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.0 ms, runtime work 74 us avg, 214 us max | so far 37 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 87 us avg, 551 us max | so far 38 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.1 ms, runtime work 70 us avg, 208 us max | so far 39 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 85 us avg, 571 us max | so far 40 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.2 ms, runtime work 72 us avg, 181 us max | so far 41 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 76 us avg, 171 us max | so far 42 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 78 us avg, 131 us max | so far 43 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.8 ms, runtime work 80 us avg, 207 us max | so far 44 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.3 ms, runtime work 74 us avg, 229 us max | so far 45 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 86 us avg, 525 us max | so far 46 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.5 ms, runtime work 80 us avg, 305 us max | so far 47 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 75 us avg, 203 us max | so far 48 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 68 us avg, 155 us max | so far 49 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 71 us avg, 345 us max | so far 50 s drawing, 6 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 30.3 ms, runtime work 80 us avg, 207 us max | so far 51 s drawing, 7 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 92 us avg, 341 us max | so far 52 s drawing, 7 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 97 us avg, 520 us max | so far 53 s drawing, 7 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.9 ms, runtime work 85 us avg, 283 us max | so far 54 s drawing, 7 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 100 us avg, 555 us max | so far 55 s drawing, 7 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 90 us avg, 1001 us max | so far 56 s drawing, 7 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 79 us avg, 847 us max | so far 57 s drawing, 7 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.4 ms, runtime work 87 us avg, 270 us max | so far 58 s drawing, 7 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 74 us avg, 174 us max | so far 59 s drawing, 7 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 91 us avg, 541 us max | so far 60 s drawing, 7 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 79 us avg, 189 us max | so far 61 s drawing, 7 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 80 us avg, 248 us max | so far 62 s drawing, 7 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.4 ms, runtime work 74 us avg, 191 us max | so far 63 s drawing, 7 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 94 us avg, 357 us max | so far 64 s drawing, 7 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 78 us avg, 301 us max | so far 65 s drawing, 7 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 82 us avg, 183 us max | so far 66 s drawing, 7 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 102 us avg, 542 us max | so far 67 s drawing, 7 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.3 ms, runtime work 107 us avg, 477 us max | so far 68 s drawing, 7 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.9 ms, runtime work 83 us avg, 230 us max | so far 69 s drawing, 7 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 89 us avg, 419 us max | so far 70 s drawing, 7 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.3 ms, runtime work 68 us avg, 293 us max | so far 71 s drawing, 7 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.8 ms, runtime work 66 us avg, 199 us max | so far 72 s drawing, 7 stalls, 1 over 50 ms, longest 35.6 ms, work max 10309 us
## last lines of the app's output
2026-12-24 23:08:15.941 BeltzL[4196:18227] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 78 us avg, 120 us max | so far 382 s drawing, 35 stalls, 7 over 50 ms, longest 348.1 ms, work max 27537 us
2026-12-24 23:08:16.942 BeltzL[4196:18227] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 81 us avg, 147 us max | so far 383 s drawing, 35 stalls, 7 over 50 ms, longest 348.1 ms, work max 27537 us
2026-12-24 23:08:17.942 BeltzL[4196:18227] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 66 us avg, 119 us max | so far 384 s drawing, 35 stalls, 7 over 50 ms, longest 348.1 ms, work max 27537 us
2026-12-24 23:08:18.943 BeltzL[4196:18227] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 68 us avg, 239 us max | so far 385 s drawing, 35 stalls, 7 over 50 ms, longest 348.1 ms, work max 27537 us
2026-12-24 23:08:19.948 BeltzL[4196:18227] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.8 ms, runtime work 74 us avg, 171 us max | so far 386 s drawing, 35 stalls, 7 over 50 ms, longest 348.1 ms, work max 27537 us
2026-12-24 23:08:20.948 BeltzL[4196:18227] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 89 us avg, 723 us max | so far 387 s drawing, 35 stalls, 7 over 50 ms, longest 348.1 ms, work max 27537 us
2026-12-24 23:08:21.951 BeltzL[4196:18227] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 88 us avg, 901 us max | so far 388 s drawing, 35 stalls, 7 over 50 ms, longest 348.1 ms, work max 27537 us
2026-12-24 23:08:22.955 BeltzL[4196:18227] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 68 us avg, 134 us max | so far 389 s drawing, 35 stalls, 7 over 50 ms, longest 348.1 ms, work max 27537 us
2026-12-24 23:08:23.957 BeltzL[4196:18227] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.9 ms, runtime work 72 us avg, 155 us max | so far 390 s drawing, 35 stalls, 7 over 50 ms, longest 348.1 ms, work max 27537 us
2026-12-24 23:08:24.961 BeltzL[4196:18227] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 78 us avg, 315 us max | so far 391 s drawing, 35 stalls, 7 over 50 ms, longest 348.1 ms, work max 27537 us
2026-12-24 23:08:25.962 BeltzL[4196:18227] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 84 us avg, 560 us max | so far 392 s drawing, 35 stalls, 7 over 50 ms, longest 348.1 ms, work max 27537 us
2026-12-24 23:08:26.648 BeltzL[4196:18227] perf: touch on com.unity3d.player.a.d, which turned it down
2026-12-24 23:08:26.662 BeltzL[4196:18227] perf: touch on com.unity3d.player.a.m, which took it
2026-12-24 23:08:26.677 BeltzL[4196:18227] perf: tap to frame 8.9 ms (#ffffffff)
2026-12-24 23:08:26.964 BeltzL[4196:18227] perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 36.1 ms, runtime work 83 us avg, 242 us max | so far 393 s drawing, 36 stalls, 7 over 50 ms, longest 348.1 ms, work max 27537 us
2026-12-24 23:08:27.967 BeltzL[4196:18227] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.4 ms, runtime work 80 us avg, 355 us max | so far 394 s drawing, 36 stalls, 7 over 50 ms, longest 348.1 ms, work max 27537 us
2026-12-24 23:08:28.972 BeltzL[4196:18227] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 73 us avg, 190 us max | so far 395 s drawing, 36 stalls, 7 over 50 ms, longest 348.1 ms, work max 27537 us
2026-12-24 23:08:29.976 BeltzL[4196:18227] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 80 us avg, 205 us max | so far 396 s drawing, 36 stalls, 7 over 50 ms, longest 348.1 ms, work max 27537 us
2026-12-24 23:08:30.980 BeltzL[4196:18227] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 66 us avg, 216 us max | so far 397 s drawing, 36 stalls, 7 over 50 ms, longest 348.1 ms, work max 27537 us
2026-12-24 23:08:31.983 BeltzL[4196:18227] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 67 us avg, 156 us max | so far 398 s drawing, 36 stalls, 7 over 50 ms, longest 348.1 ms, work max 27537 us
2026-12-24 23:08:32.986 BeltzL[4196:18227] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.9 ms, runtime work 104 us avg, 1332 us max | so far 399 s drawing, 36 stalls, 7 over 50 ms, longest 348.1 ms, work max 27537 us
2026-12-24 23:08:33.989 BeltzL[4196:18227] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 80 us avg, 329 us max | so far 400 s drawing, 36 stalls, 7 over 50 ms, longest 348.1 ms, work max 27537 us
2026-12-24 23:08:34.989 BeltzL[4196:18227] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 73 us avg, 182 us max | so far 401 s drawing, 36 stalls, 7 over 50 ms, longest 348.1 ms, work max 27537 us
2026-12-24 23:08:35.989 BeltzL[4196:18227] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 129 us avg, 3161 us max | so far 402 s drawing, 36 stalls, 7 over 50 ms, longest 348.1 ms, work max 27537 us
2026-12-24 23:08:36.993 BeltzL[4196:18227] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 82 us avg, 665 us max | so far 403 s drawing, 36 stalls, 7 over 50 ms, longest 348.1 ms, work max 27537 us
2026-12-24 23:08:37.997 BeltzL[4196:18227] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 92 us avg, 1316 us max | so far 404 s drawing, 36 stalls, 7 over 50 ms, longest 348.1 ms, work max 27537 us
2026-12-24 23:08:38.999 BeltzL[4196:18227] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 67 us avg, 135 us max | so far 405 s drawing, 36 stalls, 7 over 50 ms, longest 348.1 ms, work max 27537 us
2026-12-24 23:08:40.002 BeltzL[4196:18227] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 78 us avg, 170 us max | so far 406 s drawing, 36 stalls, 7 over 50 ms, longest 348.1 ms, work max 27537 us
2026-12-24 23:08:41.775 BeltzL[4196:18336] perf: main thread busy 757 ms, at: UIAlertController.$m$alertControllerWithTitle$message$preferredStyle$ < UIAlertController.create < UIAlertController.<init>:85 < Health.show:106 < Health.sample:418487952 < Health.access$200:69 < Health$3.run:48 < IosBackend.guard:137 < IosBackend$3.run:85 < RunnableAsObjCBlockMarshaler.invoked:6 < UIApplication.main < UIApplication.main:437 < Main.main:113
2026-12-24 23:08:42.674 BeltzL[4196:18336] perf: main thread busy 1493 ms, at: UIViewController.$m$super$presentViewController$animated$completion$ < UIViewController.presentViewController < Health.show:109 < Health.sample:418487952 < Health.access$200:69 < Health$3.run:48 < IosBackend.guard:137 < IosBackend$3.run:85 < RunnableAsObjCBlockMarshaler.invoked:6 < UIApplication.main < UIApplication.main:437 < Main.main:113
2026-12-24 23:08:43.642 BeltzL[4196:18336] perf: main thread busy 2289 ms, at: UIViewController.$m$super$presentViewController$animated$completion$ < UIViewController.presentViewController < Health.show:109 < Health.sample:418487952 < Health.access$200:69 < Health$3.run:48 < IosBackend.guard:137 < IosBackend$3.run:85 < RunnableAsObjCBlockMarshaler.invoked:6 < UIApplication.main < UIApplication.main:437 < Main.main:113
2026-12-24 23:08:43.685 BeltzL[4196:18227] perf: stall 2686 ms = app code (taps, posts) 2681 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 5 ms
2026-12-24 23:08:43.685 BeltzL[4196:18227] perf: 59 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 2686.9 ms, runtime work 77 us avg, 281 us max | so far 407 s drawing, 37 stalls, 8 over 50 ms, longest 2686.9 ms, work max 27537 us
2026-12-24 23:08:44.478 BeltzL[4196:18336] perf: main thread busy 776 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
2026-12-24 23:08:44.715 BeltzL[4196:18227] perf: stall 1030 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1030 ms
2026-12-24 23:08:44.716 BeltzL[4196:18227] perf: 1 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 1030.6 ms, runtime work 114 us avg, 114 us max | so far 408 s drawing, 38 stalls, 9 over 50 ms, longest 2686.9 ms, work max 27537 us
2026-12-24 23:08:45.468 BeltzL[4196:18227] perf: stall 167 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 167 ms
2026-12-24 23:08:45.720 BeltzL[4196:18227] perf: 49 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 167.1 ms, runtime work 121 us avg, 619 us max | so far 409 s drawing, 39 stalls, 10 over 50 ms, longest 2686.9 ms, work max 27537 us
2026-12-24 23:08:46.724 BeltzL[4196:18227] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.2 ms, runtime work 78 us avg, 232 us max | so far 410 s drawing, 39 stalls, 10 over 50 ms, longest 2686.9 ms, work max 27537 us
2026-12-24 23:08:47.729 BeltzL[4196:18227] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 79 us avg, 438 us max | so far 411 s drawing, 39 stalls, 10 over 50 ms, longest 2686.9 ms, work max 27537 us
## app's system log (last lines, full in sim-applog.log)
2026-12-24 23:08:37.997 Df BeltzL[4196:4733] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 92 us avg, 1316 us max | so far 404 s drawing, 36 stalls, 7 over 50 ms, longest 348.1 ms, work max 27537 us
2026-12-24 23:08:38.999 Df BeltzL[4196:4733] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 67 us avg, 135 us max | so far 405 s drawing, 36 stalls, 7 over 50 ms, longest 348.1 ms, work max 27537 us
2026-12-24 23:08:40.001 Df BeltzL[4196:4733] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 78 us avg, 170 us max | so far 406 s drawing, 36 stalls, 7 over 50 ms, longest 348.1 ms, work max 27537 us
2026-12-24 23:08:41.774 Df BeltzL[4196:47a0] perf: main thread busy 757 ms, at: UIAlertController.$m$alertControllerWithTitle$message$preferredStyle$ < UIAlertController.create < UIAlertController.<init>:85 < Health.show:106 < Health.sample:418487952 < Health.access$200:69 < Health$3.run:48 < IosBackend.guard:137 < IosBackend$3.run:85 < RunnableAsObjCBlockMarshaler.invoked:6 < UIApplication.main < UIApplication.main:437 < Main.main:113
2026-12-24 23:08:42.189 Df BeltzL[4196:4733] [PrototypeTools:domain] Not observing PTDefaults on customer install.
2026-12-24 23:08:42.673 Df BeltzL[4196:47a0] perf: main thread busy 1493 ms, at: UIViewController.$m$super$presentViewController$animated$completion$ < UIViewController.presentViewController < Health.show:109 < Health.sample:418487952 < Health.access$200:69 < Health$3.run:48 < IosBackend.guard:137 < IosBackend$3.run:85 < RunnableAsObjCBlockMarshaler.invoked:6 < UIApplication.main < UIApplication.main:437 < Main.main:113
2026-12-24 23:08:43.642 Df BeltzL[4196:47a0] perf: main thread busy 2289 ms, at: UIViewController.$m$super$presentViewController$animated$completion$ < UIViewController.presentViewController < Health.show:109 < Health.sample:418487952 < Health.access$200:69 < Health$3.run:48 < IosBackend.guard:137 < IosBackend$3.run:85 < RunnableAsObjCBlockMarshaler.invoked:6 < UIApplication.main < UIApplication.main:437 < Main.main:113
2026-12-24 23:08:43.685 Df BeltzL[4196:4733] perf: stall 2686 ms = app code (taps, posts) 2681 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 5 ms
2026-12-24 23:08:43.685 Df BeltzL[4196:4733] perf: 59 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 2686.9 ms, runtime work 77 us avg, 281 us max | so far 407 s drawing, 37 stalls, 8 over 50 ms, longest 2686.9 ms, work max 27537 us
2026-12-24 23:08:44.062 Df BeltzL[4196:4733] [com.apple.UIKit:UIFocusSystemSceneComponent] Override focusSystemState: (ENABLED) for reason(s): {(
    "<_UIAlertControllerPhoneTVMacView 0x10f209400>"
)}
2026-12-24 23:08:44.083 Df BeltzL[4196:4733] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x10e8d73e0> (05720615-385B-4216-A31C-8B484240E2A0)
2026-12-24 23:08:44.132 Df BeltzL[4196:4733] [com.apple.UIKit:UIFocus] Failed to update focus with context <UIFocusUpdateContext: 0x10f0f6800; previouslyFocusedItem: (nil); nextFocusedItem: (nil); focusHeading: None>. No additional info available.
2026-12-24 23:08:44.478 Df BeltzL[4196:47a0] perf: main thread busy 776 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:113
2026-12-24 23:08:44.589 Df BeltzL[4196:4733] [com.apple.UIKit:UIAlertControllerStackManager] _willShowAlertController: <UIAlertController: 0x10f20c000>
2026-12-24 23:08:44.591 Df BeltzL[4196:4733] [com.apple.UIKit:UIAlertControllerStackManager] _addAlertControllerToStack: Adding Alert to stack : <UIAlertController: 0x10f20c000>
2026-12-24 23:08:44.704 Df BeltzL[4196:4733] [com.apple.UIKit:UIFocus] Deferring focus update to item <_UIInterfaceActionCustomViewRepresentationView: 0x164335200>. No additional info available.
2026-12-24 23:08:44.715 Df BeltzL[4196:4733] perf: stall 1030 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1030 ms
2026-12-24 23:08:44.716 Df BeltzL[4196:4733] perf: 1 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 1030.6 ms, runtime work 114 us avg, 114 us max | so far 408 s drawing, 38 stalls, 9 over 50 ms, longest 2686.9 ms, work max 27537 us
2026-12-24 23:08:45.104 Df BeltzL[4196:4733] [com.apple.UIKit:UIFocus] Deferring focus update to item <_UIInterfaceActionCustomViewRepresentationView: 0x164335200>. No additional info available.
2026-12-24 23:08:45.468 Df BeltzL[4196:4733] perf: stall 167 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 167 ms
2026-12-24 23:08:45.720 Df BeltzL[4196:4733] perf: 49 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 167.1 ms, runtime work 121 us avg, 619 us max | so far 409 s drawing, 39 stalls, 10 over 50 ms, longest 2686.9 ms, work max 27537 us
2026-12-24 23:08:46.724 Df BeltzL[4196:4733] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.2 ms, runtime work 78 us avg, 232 us max | so far 410 s drawing, 39 stalls, 10 over 50 ms, longest 2686.9 ms, work max 27537 us
2026-12-24 23:08:47.729 Df BeltzL[4196:4733] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 79 us avg, 438 us max | so far 411 s drawing, 39 stalls, 10 over 50 ms, longest 2686.9 ms, work max 27537 us
## where the time went
+0s start
+5s simulator booted by prep.sh
+22s signed
+22s booted, home screen up
+43s installed
+49s launched
+176s watched 45s
+179s input tool ready
+467s steps done
+499s recording turned into GIF and contact sheet
+506s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.3.0
[+7s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+204s] Pillow ready
[+207s] simulator booted
[+285s] frames.swift compiled
[+317s] fps.swift compiled
[+317s] all ready
