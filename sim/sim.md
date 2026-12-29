SUMMARY: FAIL. launched, still running, crash reports 0, steps 4 ok / 0 failed, expects 0 passed / 1 failed

app: com.duckyisc00l.capybaraadventureapple (CapybaraAdventureApple)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.capybaraadventureapple: 20092
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 874x402 points (steps may give X and Y in points or as 50%)
landscape: the screen was measured sideways already (874x402 points), taps go as they are
landscape: AXe takes 874x402 points here, so taps go as they are
area app: 750x382 points at 62,0
shot 0-start
tap 69% 80% (try 3)
shot 1-after-play
tap 50% 50% (input stopped part way: may have gone through)
tap 50% 50% (try 8)
tap 50% 50% (input stopped part way: may have gone through)
shot 2-jumping
moving: FAIL (0.0% of the picture changed in 3 s: it stands still)
shot 3-later
after the steps: still running
fps: median 5, p10 3, best 5 over 7 seconds of motion (377 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:53: lx-jni: Java exception seen by native code: java.io.FileNotFoundException: /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/FB5BDF20-36D4-4AE9-A802-BCF927BA9BF4/Documents/droid-data/external/Android/obb/com.Revenko.org.CapybaraAdventure/main.10.com.Revenko.org.CapybaraAdventure.obb: open failed: ENOENT (No such file or dire
sim-console.log:89: objc[20092]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x1137ac310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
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
sim-console.log:567: I/Unity: Ad's load error: TIMEOUT - [UnityAds] Timeout while loading Rewarded_Android
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:84: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:98: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:144: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:145: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:148: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:196: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
sim-applog.log:252: [com.apple.avfaudio:avae]      AVAudioIONodeImpl.mm:235   Engine@0x10e117e40: associating with audio session (0x0), error -10879
sim-applog.log:254: [com.apple.locationd.Core:Core] {"msg":"file does not exist... clearing", "file":/Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/private/var/Managed Preferences/kCFPreferencesCurrentUser/com.apple.CoreMotion.plist, "error":Error Domain=NSCocoaErrorDomain Code=260 "The file “com.apple.CoreMotion.
sim-applog.log:280: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1461  Could not load preset file, invalid model/product name!
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 1.7 s (loading the program; ps gives whole seconds)
perf: probe on
perf: warmed the main font in 110 ms (background, from main())
perf: first frame 3068 ms after launch, 914 ms after main()
perf: startup (ms after main): app delegate 105, didFinishLaunching 272, native libraries 325, droid start 533, Application made 533, providers 533, Application.onCreate 545, window 566, UnityPlayerActivity resumed 876, UnityPlayerActivity.onCreate 877, first frame 914
perf: stall 66 ms = app code (taps, posts) 20 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 52 ms (7 views), other 0 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 55 ms
perf: stall 230 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 230 ms
perf: stall 82 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 82 ms
perf: 10 frames, main thread stalls 6 over 16.7 ms, 4 over 50 ms, longest 230.3 ms, runtime work 200 us avg, 1428 us max | so far 1 s drawing, 6 stalls, 4 over 50 ms, longest 230.3 ms, work max 1428 us
perf: stall 113 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 113 ms
perf: audio session ready in 307 ms (off the main thread)
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 26.7 ms, runtime work 581 us avg, 581 us max | so far 2 s drawing, 10 stalls, 5 over 50 ms, longest 230.3 ms, work max 1428 us
perf: warmed fallback fonts in 698 ms (background), each ms: 101 65 13 9 3 12 0 34 25 11 1 0 7 5 0 0 2 0
perf: text input warmed in 29 ms
perf: 52 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 35.2 ms, runtime work 250 us avg, 10136 us max | so far 3 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 48 us avg, 109 us max | so far 4 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 52 us avg, 126 us max | so far 5 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 50 us avg, 125 us max | so far 6 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.7 ms, runtime work 67 us avg, 702 us max | so far 7 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 52 us avg, 125 us max | so far 8 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 54 us avg, 232 us max | so far 9 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 49 us avg, 133 us max | so far 10 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 52 us avg, 99 us max | so far 11 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 69 us avg, 339 us max | so far 12 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: startup at 15 s (ms after main): app delegate 105, didFinishLaunching 272, native libraries 325, droid start 533, Application made 533, providers 533, Application.onCreate 545, window 566, UnityPlayerActivity resumed 876, UnityPlayerActivity.onCreate 877, text input warmed 5607
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 45 us avg, 95 us max | so far 13 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 49 us avg, 101 us max | so far 14 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 57 us avg, 159 us max | so far 15 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 49 us avg, 95 us max | so far 16 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 47 us avg, 89 us max | so far 17 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 50 us avg, 107 us max | so far 18 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 55 us avg, 625 us max | so far 19 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 57 us avg, 513 us max | so far 20 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 50 us avg, 137 us max | so far 21 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 50 us avg, 90 us max | so far 22 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 55 us avg, 105 us max | so far 23 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 53 us avg, 114 us max | so far 24 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 53 us avg, 206 us max | so far 25 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 57 us avg, 221 us max | so far 26 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 54 us avg, 114 us max | so far 27 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 52 us avg, 141 us max | so far 28 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 50 us avg, 139 us max | so far 29 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 60 us avg, 782 us max | so far 30 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 48 us avg, 96 us max | so far 31 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 50 us avg, 131 us max | so far 32 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 47 us avg, 82 us max | so far 33 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 58 us avg, 103 us max | so far 34 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 57 us avg, 167 us max | so far 35 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 48 us avg, 113 us max | so far 36 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 57 us avg, 188 us max | so far 37 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 48 us avg, 93 us max | so far 38 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 52 us avg, 95 us max | so far 39 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 50 us avg, 168 us max | so far 40 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 50 us avg, 186 us max | so far 41 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 51 us avg, 157 us max | so far 42 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 48 us avg, 117 us max | so far 43 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 49 us avg, 89 us max | so far 44 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 56 us avg, 116 us max | so far 45 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 55 us avg, 334 us max | so far 46 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 49 us avg, 117 us max | so far 47 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 51 us avg, 126 us max | so far 48 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 56 us avg, 111 us max | so far 49 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 51 us avg, 108 us max | so far 50 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 49 us avg, 108 us max | so far 51 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 57 us avg, 291 us max | so far 52 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 53 us avg, 107 us max | so far 53 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 52 us avg, 114 us max | so far 54 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 55 us avg, 158 us max | so far 55 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 59 us avg, 144 us max | so far 56 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 53 us avg, 98 us max | so far 57 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 57 us avg, 107 us max | so far 58 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 57 us avg, 103 us max | so far 59 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 52 us avg, 114 us max | so far 60 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 50 us avg, 91 us max | so far 61 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 50 us avg, 110 us max | so far 62 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 48 us avg, 117 us max | so far 63 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 47 us avg, 90 us max | so far 64 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 52 us avg, 110 us max | so far 65 s drawing, 11 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
## last lines of the app's output
2026-12-29 10:04:24.261 CapybaraAdventureApple[20092:60749] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 61 us avg, 118 us max | so far 278 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:25.263 CapybaraAdventureApple[20092:60749] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.2 ms, runtime work 66 us avg, 145 us max | so far 279 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:26.263 CapybaraAdventureApple[20092:60749] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 70 us avg, 298 us max | so far 280 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:27.264 CapybaraAdventureApple[20092:60749] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 62 us avg, 151 us max | so far 281 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:28.267 CapybaraAdventureApple[20092:60749] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 65 us avg, 216 us max | so far 282 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
I/lx: EGL: 31 frames in 5.2 s (6.0 fps) on Apple's OpenGL ES, longest gap 222 ms
2026-12-29 10:04:29.270 CapybaraAdventureApple[20092:60749] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 66 us avg, 131 us max | so far 283 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:30.271 CapybaraAdventureApple[20092:60749] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 71 us avg, 208 us max | so far 284 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:30.656 CapybaraAdventureApple[20092:60749] perf: touch on com.unity3d.player.UnityPlayer, which took it
2026-12-29 10:04:30.797 CapybaraAdventureApple[20092:60749] perf: tap to frame 3.0 ms (#ffffffff)
2026-12-29 10:04:31.276 CapybaraAdventureApple[20092:60749] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 70 us avg, 303 us max | so far 285 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:32.276 CapybaraAdventureApple[20092:60749] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 73 us avg, 434 us max | so far 286 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:33.278 CapybaraAdventureApple[20092:60749] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 113 us avg, 2284 us max | so far 287 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
I/lx: EGL: 28 frames in 5.1 s (5.5 fps) on Apple's OpenGL ES, longest gap 314 ms
2026-12-29 10:04:34.279 CapybaraAdventureApple[20092:60749] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 61 us avg, 112 us max | so far 288 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:35.281 CapybaraAdventureApple[20092:60749] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 68 us avg, 213 us max | so far 289 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:36.284 CapybaraAdventureApple[20092:60749] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 79 us avg, 409 us max | so far 290 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:37.288 CapybaraAdventureApple[20092:60749] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 85 us avg, 263 us max | so far 291 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:38.289 CapybaraAdventureApple[20092:60749] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 67 us avg, 348 us max | so far 292 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
I/lx: EGL: 18 frames in 5.2 s (3.5 fps) on Apple's OpenGL ES, longest gap 430 ms
2026-12-29 10:04:39.291 CapybaraAdventureApple[20092:60749] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 69 us avg, 170 us max | so far 293 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:40.296 CapybaraAdventureApple[20092:60749] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 66 us avg, 157 us max | so far 294 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:41.298 CapybaraAdventureApple[20092:60749] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 67 us avg, 131 us max | so far 295 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:42.302 CapybaraAdventureApple[20092:60749] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 60 us avg, 132 us max | so far 296 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:43.306 CapybaraAdventureApple[20092:60749] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 61 us avg, 116 us max | so far 297 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
I/lx: EGL: 20 frames in 5.1 s (3.9 fps) on Apple's OpenGL ES, longest gap 299 ms
2026-12-29 10:04:44.306 CapybaraAdventureApple[20092:60749] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 59 us avg, 111 us max | so far 298 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:45.308 CapybaraAdventureApple[20092:60749] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 63 us avg, 147 us max | so far 299 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:46.311 CapybaraAdventureApple[20092:60749] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 59 us avg, 122 us max | so far 300 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:47.315 CapybaraAdventureApple[20092:60749] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 60 us avg, 120 us max | so far 301 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:48.318 CapybaraAdventureApple[20092:60749] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.8 ms, runtime work 64 us avg, 169 us max | so far 302 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
I/lx: EGL: 21 frames in 5.2 s (4.1 fps) on Apple's OpenGL ES, longest gap 293 ms
2026-12-29 10:04:49.319 CapybaraAdventureApple[20092:60749] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 63 us avg, 283 us max | so far 303 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:50.320 CapybaraAdventureApple[20092:60749] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.4 ms, runtime work 87 us avg, 1595 us max | so far 304 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:51.325 CapybaraAdventureApple[20092:60749] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 60 us avg, 155 us max | so far 305 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:52.328 CapybaraAdventureApple[20092:60749] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 63 us avg, 388 us max | so far 306 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:53.331 CapybaraAdventureApple[20092:60749] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 57 us avg, 139 us max | so far 307 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
I/lx: EGL: 20 frames in 5.2 s (3.9 fps) on Apple's OpenGL ES, longest gap 406 ms
2026-12-29 10:04:54.335 CapybaraAdventureApple[20092:60749] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 66 us avg, 131 us max | so far 308 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:55.335 CapybaraAdventureApple[20092:60749] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 81 us avg, 369 us max | so far 309 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
## app's system log (last lines, full in sim-applog.log)
2026-12-29 10:04:31.275 Df CapybaraAdventureApple[20092:ed4d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 70 us avg, 303 us max | so far 285 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:32.276 Df CapybaraAdventureApple[20092:ed4d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 73 us avg, 434 us max | so far 286 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:33.278 Df CapybaraAdventureApple[20092:ed4d] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 113 us avg, 2284 us max | so far 287 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:34.279 Df CapybaraAdventureApple[20092:ed4d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 61 us avg, 112 us max | so far 288 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:35.281 Df CapybaraAdventureApple[20092:ed4d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 68 us avg, 213 us max | so far 289 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:36.284 Df CapybaraAdventureApple[20092:ed4d] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 79 us avg, 409 us max | so far 290 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:37.288 Df CapybaraAdventureApple[20092:ed4d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 85 us avg, 263 us max | so far 291 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:38.289 Df CapybaraAdventureApple[20092:ed4d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 67 us avg, 348 us max | so far 292 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:39.291 Df CapybaraAdventureApple[20092:ed4d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 69 us avg, 170 us max | so far 293 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:40.296 Df CapybaraAdventureApple[20092:ed4d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 66 us avg, 157 us max | so far 294 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:41.298 Df CapybaraAdventureApple[20092:ed4d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 67 us avg, 131 us max | so far 295 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:42.302 Df CapybaraAdventureApple[20092:ed4d] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 60 us avg, 132 us max | so far 296 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:43.306 Df CapybaraAdventureApple[20092:ed4d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 61 us avg, 116 us max | so far 297 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:44.306 Df CapybaraAdventureApple[20092:ed4d] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 59 us avg, 111 us max | so far 298 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:45.308 Df CapybaraAdventureApple[20092:ed4d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 63 us avg, 147 us max | so far 299 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:46.311 Df CapybaraAdventureApple[20092:ed4d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 59 us avg, 122 us max | so far 300 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:47.314 Df CapybaraAdventureApple[20092:ed4d] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 60 us avg, 120 us max | so far 301 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:48.318 Df CapybaraAdventureApple[20092:ed4d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.8 ms, runtime work 64 us avg, 169 us max | so far 302 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:49.319 Df CapybaraAdventureApple[20092:ed4d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 63 us avg, 283 us max | so far 303 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:50.320 Df CapybaraAdventureApple[20092:ed4d] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.4 ms, runtime work 87 us avg, 1595 us max | so far 304 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:51.325 Df CapybaraAdventureApple[20092:ed4d] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 60 us avg, 155 us max | so far 305 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:52.328 Df CapybaraAdventureApple[20092:ed4d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 63 us avg, 388 us max | so far 306 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:53.331 Df CapybaraAdventureApple[20092:ed4d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 57 us avg, 139 us max | so far 307 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:54.335 Df CapybaraAdventureApple[20092:ed4d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 66 us avg, 131 us max | so far 308 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
2026-12-29 10:04:55.335 Df CapybaraAdventureApple[20092:ed4d] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 81 us avg, 369 us max | so far 309 s drawing, 13 stalls, 5 over 50 ms, longest 230.3 ms, work max 10136 us
## where the time went
+0s start
+0s simulator booted by prep.sh
+1s signed
+2s booted, home screen up
+4s installed
+6s launched
+84s watched 45s
+85s input tool ready
+318s steps done
+352s recording turned into GIF and contact sheet
+359s logs read, done
### prep.sh (background, from job start)
[+5s] AXe ready: v2.4.1
[+11s] Pillow ready
[+24s] frames.swift compiled
[+28s] fps.swift compiled
[+123s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+289s] simulator booted
[+289s] all ready
