SUMMARY: PASS. launched, still running, crash reports 0, steps 3 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.turborace (TurboRace)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.turborace: 22645
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 667x375 points (steps may give X and Y in points or as 50%)
landscape: the screen was measured sideways already (667x375 points), taps go as they are
landscape: AXe takes 375x667 points here, so taps go turned upright
area app: 667x375 points at 0,0
shot 0-start
tap 42% 79%
shot 1-race
tap 85% 80%
tap 85% 80%
shot 2-driving
shot 3-later
after the steps: still running
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:121: lx: dlsym glFramebufferTexture3D: not found
sim-console.log:122: lx: dlsym glGetTexLevelParameterfv: not found
sim-console.log:123: lx: dlsym glGetTexLevelParameteriv: not found
sim-console.log:124: lx: dlsym glTexImage2DMultisample: not found
sim-console.log:125: lx: dlsym glFramebufferTexture: not found
sim-console.log:126: lx: dlsym glProgramUniform1fv: not found   [x4 similar]
sim-console.log:127: lx: dlsym glProgramUniform1iv: not found   [x4 similar]
sim-console.log:134: lx: dlsym glProgramUniformMatrix2fv: not found   [x3 similar]
sim-console.log:137: lx: dlsym glProgramUniformMatrix2x3fv: not found   [x6 similar]
sim-console.log:143: lx: dlsym glProgramUniform1uiv: not found   [x2 similar]
sim-console.log:231: W/Unity: [Authentication]: Network error detected, retrying...   [x2 similar]
sim-console.log:236: I/Unity: [Authentication]: Request failed: 0, Cannot resolve destination host
sim-console.log:238: W/Unity: Anonymous sign-in failed: Network Error: Cannot resolve destination host
sim-console.log:240: W/Unity: [Authentication]: Request completed with error: Cannot resolve destination host
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:81: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:94: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:141: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:148: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:149: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:190: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
sim-applog.log:201: (libCoreFSCache.dylib) fopen failed for data file: errno = 2 (No such file or directory)   [x2 similar]
sim-applog.log:202: (libCoreFSCache.dylib) Errors found! Invalidating cache...   [x2 similar]
... and 4 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 3 s, process start to main() 2.6 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first frame 6689 ms after launch, 1170 ms after main()
perf: startup (ms after main): app delegate 187, didFinishLaunching 393, native libraries 566, window 721, droid start 820, Application made 822, providers 822, Application.onCreate 843, UnityPlayerActivity resumed 1150, UnityPlayerActivity.onCreate 1150, first frame 1170
perf: stall 55 ms = app code (taps, posts) 30 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 53 ms (1 views), other 0 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 202 ms (background, from main())
perf: 10 frames, main thread stalls 5 over 16.7 ms, 1 over 50 ms, longest 55.9 ms, runtime work 208 us avg, 1719 us max | so far 1 s drawing, 5 stalls, 1 over 50 ms, longest 55.9 ms, work max 1719 us
perf: warmed fallback fonts in 1114 ms (background), each ms: 251 179 34 12 4 38 0 19 21 17 10 2 2 0 0 0 46 0
perf: text input warmed in 52 ms
perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 59 ms
perf: startup at 15 s (ms after main): app delegate 187, didFinishLaunching 393, native libraries 566, window 721, droid start 820, Application made 822, providers 822, Application.onCreate 843, UnityPlayerActivity resumed 1150, UnityPlayerActivity.onCreate 1150, text input warmed 5792
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 35 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 85 us avg, 613 us max | so far 2 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 88 us avg, 531 us max | so far 3 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 77 us avg, 226 us max | so far 4 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 82 us avg, 193 us max | so far 5 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 94 us avg, 708 us max | so far 6 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 72 us avg, 191 us max | so far 7 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 85 us avg, 268 us max | so far 8 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 79 us avg, 203 us max | so far 9 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 74 us avg, 159 us max | so far 10 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 91 us avg, 264 us max | so far 11 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 81 us avg, 249 us max | so far 12 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 92 us avg, 426 us max | so far 13 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 106 us avg, 279 us max | so far 14 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 111 us avg, 773 us max | so far 15 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 105 us avg, 312 us max | so far 16 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 90 us avg, 285 us max | so far 17 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 132 us avg, 579 us max | so far 18 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.9 ms, runtime work 97 us avg, 586 us max | so far 19 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 92 us avg, 473 us max | so far 20 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 90 us avg, 207 us max | so far 21 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 108 us avg, 289 us max | so far 22 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 129 us avg, 755 us max | so far 23 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.6 ms, runtime work 99 us avg, 235 us max | so far 24 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 118 us avg, 686 us max | so far 25 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 119 us avg, 389 us max | so far 26 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.4 ms, runtime work 102 us avg, 230 us max | so far 27 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.1 ms, runtime work 115 us avg, 251 us max | so far 28 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 127 us avg, 766 us max | so far 29 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 118 us avg, 771 us max | so far 30 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 120 us avg, 901 us max | so far 31 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 109 us avg, 331 us max | so far 32 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 138 us avg, 552 us max | so far 33 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 111 us avg, 355 us max | so far 34 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 120 us avg, 632 us max | so far 35 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 95 us avg, 335 us max | so far 36 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 109 us avg, 340 us max | so far 37 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 94 us avg, 283 us max | so far 38 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 101 us avg, 257 us max | so far 39 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 104 us avg, 381 us max | so far 40 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 87 us avg, 205 us max | so far 41 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 78 us avg, 253 us max | so far 42 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 71 us avg, 174 us max | so far 43 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.3 ms, runtime work 74 us avg, 227 us max | so far 44 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.0 ms, runtime work 77 us avg, 168 us max | so far 45 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 97 us avg, 245 us max | so far 46 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 134 us avg, 1371 us max | so far 47 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 85 us avg, 231 us max | so far 48 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.2 ms, runtime work 117 us avg, 359 us max | so far 49 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 107 us avg, 406 us max | so far 50 s drawing, 8 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.6 ms, runtime work 118 us avg, 730 us max | so far 51 s drawing, 9 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 98 us avg, 404 us max | so far 52 s drawing, 9 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 88 us avg, 214 us max | so far 53 s drawing, 9 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.9 ms, runtime work 125 us avg, 1228 us max | so far 54 s drawing, 9 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 113 us avg, 617 us max | so far 55 s drawing, 9 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 104 us avg, 462 us max | so far 56 s drawing, 9 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.0 ms, runtime work 110 us avg, 387 us max | so far 57 s drawing, 9 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 109 us avg, 458 us max | so far 58 s drawing, 9 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 81 us avg, 215 us max | so far 59 s drawing, 9 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.0 ms, runtime work 113 us avg, 869 us max | so far 60 s drawing, 10 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 93 us avg, 467 us max | so far 61 s drawing, 10 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 88 us avg, 365 us max | so far 62 s drawing, 10 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.2 ms, runtime work 90 us avg, 406 us max | so far 63 s drawing, 10 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.6 ms, runtime work 99 us avg, 437 us max | so far 64 s drawing, 10 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 87 us avg, 184 us max | so far 65 s drawing, 10 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 78 us avg, 262 us max | so far 66 s drawing, 10 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 94 us avg, 251 us max | so far 67 s drawing, 10 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 107 us avg, 711 us max | so far 68 s drawing, 10 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 84 us avg, 285 us max | so far 69 s drawing, 10 stalls, 2 over 50 ms, longest 55.9 ms, work max 1719 us
## last lines of the app's output
2026-12-29 13:22:34.136 TurboRace[22645:67469] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 131 us avg, 655 us max | so far 169 s drawing, 16 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:35.140 TurboRace[22645:67469] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 93 us avg, 353 us max | so far 170 s drawing, 16 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:36.142 TurboRace[22645:67469] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 135 us avg, 1311 us max | so far 171 s drawing, 16 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:37.143 TurboRace[22645:67469] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 123 us avg, 663 us max | so far 172 s drawing, 16 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
I/lx: EGL: 264 frames in 5.0 s (52.8 fps) through Metal, longest gap 201 ms
2026-12-29 13:22:38.146 TurboRace[22645:67469] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.8 ms, runtime work 137 us avg, 588 us max | so far 173 s drawing, 16 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:39.099 TurboRace[22645:67469] perf: touch on com.unity3d.player.c, which turned it down
2026-12-29 13:22:39.100 TurboRace[22645:67469] perf: touch on com.unity3d.player.w, which took it
2026-12-29 13:22:39.148 TurboRace[22645:67469] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.0 ms, runtime work 115 us avg, 521 us max | so far 174 s drawing, 16 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:39.228 TurboRace[22645:67469] perf: tap to frame 5.7 ms (#ffffffff)
2026-12-29 13:22:40.150 TurboRace[22645:67469] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.9 ms, runtime work 104 us avg, 477 us max | so far 175 s drawing, 16 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:41.151 TurboRace[22645:67469] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.0 ms, runtime work 139 us avg, 743 us max | so far 176 s drawing, 16 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:42.153 TurboRace[22645:67469] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 115 us avg, 813 us max | so far 177 s drawing, 16 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
I/lx: EGL: 284 frames in 5.0 s (56.6 fps) through Metal, longest gap 147 ms
2026-12-29 13:22:43.157 TurboRace[22645:67469] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 104 us avg, 651 us max | so far 178 s drawing, 16 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:44.162 TurboRace[22645:67469] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.5 ms, runtime work 112 us avg, 458 us max | so far 179 s drawing, 16 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:45.164 TurboRace[22645:67469] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 113 us avg, 828 us max | so far 180 s drawing, 16 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:46.177 TurboRace[22645:67469] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 119 us avg, 503 us max | so far 181 s drawing, 16 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:47.171 TurboRace[22645:67469] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.0 ms, runtime work 117 us avg, 541 us max | so far 182 s drawing, 16 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
I/lx: EGL: 289 frames in 5.0 s (57.5 fps) through Metal, longest gap 44 ms
2026-12-29 13:22:48.172 TurboRace[22645:67469] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 120 us avg, 338 us max | so far 183 s drawing, 16 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:49.175 TurboRace[22645:67469] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.8 ms, runtime work 97 us avg, 326 us max | so far 184 s drawing, 17 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
I/lx: EGL: frame 9000 shown on Metal (1334x750), middle pixel 41,53,74,255
2026-12-29 13:22:50.175 TurboRace[22645:67469] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 114 us avg, 580 us max | so far 185 s drawing, 17 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:51.176 TurboRace[22645:67469] perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 24.8 ms, runtime work 120 us avg, 602 us max | so far 186 s drawing, 18 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:52.181 TurboRace[22645:67469] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.5 ms, runtime work 111 us avg, 1318 us max | so far 187 s drawing, 18 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
I/lx: EGL: 261 frames in 5.0 s (52.1 fps) through Metal, longest gap 169 ms
2026-12-29 13:22:53.185 TurboRace[22645:67469] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 91 us avg, 266 us max | so far 188 s drawing, 18 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:54.187 TurboRace[22645:67469] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 97 us avg, 285 us max | so far 189 s drawing, 18 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:55.189 TurboRace[22645:67469] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 94 us avg, 251 us max | so far 190 s drawing, 18 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:56.192 TurboRace[22645:67469] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 84 us avg, 222 us max | so far 191 s drawing, 18 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:57.196 TurboRace[22645:67469] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 95 us avg, 242 us max | so far 192 s drawing, 18 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
I/lx: EGL: 275 frames in 5.0 s (54.8 fps) through Metal, longest gap 137 ms
2026-12-29 13:22:58.197 TurboRace[22645:67469] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 107 us avg, 1285 us max | so far 193 s drawing, 18 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:59.200 TurboRace[22645:67469] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.1 ms, runtime work 116 us avg, 759 us max | so far 194 s drawing, 18 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:23:00.203 TurboRace[22645:67469] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 125 us avg, 699 us max | so far 195 s drawing, 18 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:23:01.208 TurboRace[22645:67469] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 82 us avg, 236 us max | so far 196 s drawing, 18 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:23:02.211 TurboRace[22645:67469] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 92 us avg, 343 us max | so far 197 s drawing, 18 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
I/lx: EGL: 291 frames in 5.0 s (58.1 fps) through Metal, longest gap 87 ms
2026-12-29 13:23:03.214 TurboRace[22645:67469] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 95 us avg, 318 us max | so far 198 s drawing, 18 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
## app's system log (last lines, full in sim-applog.log)
2026-12-29 13:22:39.780 Df TurboRace[22645:1078d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.9 ms, runtime work 104 us avg, 477 us max | so far 175 s drawing, 16 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:40.780 Df TurboRace[22645:1078d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.0 ms, runtime work 139 us avg, 743 us max | so far 176 s drawing, 16 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:41.783 Df TurboRace[22645:1078d] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 115 us avg, 813 us max | so far 177 s drawing, 16 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:42.787 Df TurboRace[22645:1078d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 104 us avg, 651 us max | so far 178 s drawing, 16 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:43.792 Df TurboRace[22645:1078d] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.5 ms, runtime work 112 us avg, 458 us max | so far 179 s drawing, 16 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:44.794 Df TurboRace[22645:1078d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 113 us avg, 828 us max | so far 180 s drawing, 16 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:45.807 Df TurboRace[22645:1078d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 119 us avg, 503 us max | so far 181 s drawing, 16 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:46.801 Df TurboRace[22645:1078d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.0 ms, runtime work 117 us avg, 541 us max | so far 182 s drawing, 16 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:47.802 Df TurboRace[22645:1078d] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 120 us avg, 338 us max | so far 183 s drawing, 16 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:48.804 Df TurboRace[22645:1078d] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.8 ms, runtime work 97 us avg, 326 us max | so far 184 s drawing, 17 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:49.804 Df TurboRace[22645:1078d] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.1 ms, runtime work 114 us avg, 580 us max | so far 185 s drawing, 17 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:50.806 Df TurboRace[22645:1078d] perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 24.8 ms, runtime work 120 us avg, 602 us max | so far 186 s drawing, 18 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:50.908 E  TurboRace[22645:10d07] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 13:22:51.810 Df TurboRace[22645:1078d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.5 ms, runtime work 111 us avg, 1318 us max | so far 187 s drawing, 18 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:52.815 Df TurboRace[22645:1078d] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 91 us avg, 266 us max | so far 188 s drawing, 18 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:53.817 Df TurboRace[22645:1078d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 97 us avg, 285 us max | so far 189 s drawing, 18 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:54.819 Df TurboRace[22645:1078d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 94 us avg, 251 us max | so far 190 s drawing, 18 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:55.822 Df TurboRace[22645:1078d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 84 us avg, 222 us max | so far 191 s drawing, 18 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:56.826 Df TurboRace[22645:1078d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 95 us avg, 242 us max | so far 192 s drawing, 18 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:57.827 Df TurboRace[22645:1078d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 107 us avg, 1285 us max | so far 193 s drawing, 18 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:58.830 Df TurboRace[22645:1078d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.1 ms, runtime work 116 us avg, 759 us max | so far 194 s drawing, 18 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:22:59.833 Df TurboRace[22645:1078d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 125 us avg, 699 us max | so far 195 s drawing, 18 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:23:00.837 Df TurboRace[22645:1078d] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 82 us avg, 236 us max | so far 196 s drawing, 18 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:23:01.841 Df TurboRace[22645:1078d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 92 us avg, 343 us max | so far 197 s drawing, 18 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
2026-12-29 13:23:02.844 Df TurboRace[22645:1078d] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 95 us avg, 318 us max | so far 198 s drawing, 18 stalls, 4 over 50 ms, longest 612.7 ms, work max 4413 us
## where the time went
+0s start
+0s simulator booted by prep.sh
+5s signed
+5s booted, home screen up
+11s installed
+17s launched
+92s watched 45s
+92s input tool ready
+229s steps done
+599s recording turned into GIF and contact sheet
+606s logs read, done
### prep.sh (background, from job start)
[+3s] AXe ready: v2.4.1
[+13s] simulator 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F: booting
[+16s] Pillow ready
[+311s] frames.swift compile failed (run.sh uses 'swift' instead)
[+371s] simulator booted
[+387s] fps.swift compiled
[+387s] all ready
