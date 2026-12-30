SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.sandwired (Sandwired)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.sandwired: 6018
launched (try 1)
RESULT: still running after 30s
memory over 2 min: 203 MB at the end, peak 372 MB (too short a run to see a trend)
## first distinct errors (app output, then system log)
sim-console.log:15: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:16: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:128: lx: dlsym glFramebufferTexture3D: not found
sim-console.log:129: lx: dlsym glGetTexLevelParameterfv: not found
sim-console.log:130: lx: dlsym glGetTexLevelParameteriv: not found
sim-console.log:131: lx: dlsym glTexImage2DMultisample: not found
sim-console.log:132: lx: dlsym glFramebufferTexture: not found
sim-console.log:133: lx: dlsym glProgramUniform1fv: not found   [x4 similar]
sim-console.log:134: lx: dlsym glProgramUniform1iv: not found   [x4 similar]
sim-console.log:141: lx: dlsym glProgramUniformMatrix2fv: not found   [x3 similar]
sim-console.log:144: lx: dlsym glProgramUniformMatrix2x3fv: not found   [x6 similar]
sim-console.log:150: lx: dlsym glProgramUniform1uiv: not found   [x2 similar]
sim-applog.log:10: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:79: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:93: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:162: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:163: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:313: [com.apple.coreaudio:AQ]        LoudnessManager.mm:1755  ReadPListFile: unable to open stream for LoudnessManager plist
sim-applog.log:322: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1461  Could not load preset file, invalid model/product name!
sim-applog.log:331: (libCoreFSCache.dylib) fopen failed for data file: errno = 2 (No such file or directory)   [x2 similar]
sim-applog.log:337: [com.apple.locationd.Core:Core] {"msg":"file does not exist... clearing", "file":/Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/private/var/Managed Preferences/kCFPreferencesCurrentUser/com.apple.CoreMotion.plist, "error":Error Domain=NSCocoaErrorDomain Code=260 "The file “com.apple.CoreMotion.
## smoothness (perf probe)
perf: before main(): launch command to process start 48 s, process start to main() 2.2 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first frame 51664 ms after launch, 1146 ms after main()
perf: startup (ms after main): app delegate 73, didFinishLaunching 108, native libraries 244, droid start 780, Application made 780, providers 780, Application.onCreate 877, window 908, UnityPlayerActivity resumed 1112, UnityPlayerActivity.onCreate 1117, first frame 1146
perf: stall 117 ms = app code (taps, posts) 42 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 92 ms (8 views), other 0 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 531 ms (background, from main())
perf: 43 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 117.4 ms, runtime work 74 us avg, 995 us max | so far 1 s drawing, 3 stalls, 1 over 50 ms, longest 117.4 ms, work max 995 us
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: stall 448 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 448 ms
perf: 7 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 448.8 ms, runtime work 62 us avg, 354 us max | so far 2 s drawing, 4 stalls, 2 over 50 ms, longest 448.8 ms, work max 995 us
perf: text input warmed in 26 ms
perf: startup at 15 s (ms after main): app delegate 73, didFinishLaunching 108, native libraries 244, droid start 780, Application made 780, providers 780, Application.onCreate 877, window 908, UnityPlayerActivity resumed 1112, UnityPlayerActivity.onCreate 1117, text input warmed 5951
perf: warmed fallback fonts in 14426 ms (background), each ms: 7661 4211 307 223 133 264 0 55 0 383 33 55 123 60 305 3 0 0
perf: 4 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.1 ms, runtime work 89 us avg, 147 us max | so far 3 s drawing, 8 stalls, 2 over 50 ms, longest 448.8 ms, work max 995 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 81 us avg, 201 us max | so far 4 s drawing, 8 stalls, 2 over 50 ms, longest 448.8 ms, work max 995 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 60 us avg, 113 us max | so far 5 s drawing, 8 stalls, 2 over 50 ms, longest 448.8 ms, work max 995 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 64 us avg, 162 us max | so far 6 s drawing, 8 stalls, 2 over 50 ms, longest 448.8 ms, work max 995 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.1 ms, runtime work 64 us avg, 183 us max | so far 7 s drawing, 8 stalls, 2 over 50 ms, longest 448.8 ms, work max 995 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 55 us avg, 116 us max | so far 8 s drawing, 8 stalls, 2 over 50 ms, longest 448.8 ms, work max 995 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.3 ms, runtime work 170 us avg, 4557 us max | so far 9 s drawing, 8 stalls, 2 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.9 ms, runtime work 77 us avg, 780 us max | so far 10 s drawing, 8 stalls, 2 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.8 ms, runtime work 89 us avg, 1244 us max | so far 11 s drawing, 8 stalls, 2 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 72 us avg, 157 us max | so far 12 s drawing, 8 stalls, 2 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 70 us avg, 189 us max | so far 13 s drawing, 8 stalls, 2 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.7 ms, runtime work 67 us avg, 126 us max | so far 14 s drawing, 8 stalls, 2 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 21.6 ms, runtime work 138 us avg, 2758 us max | so far 15 s drawing, 9 stalls, 2 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 57 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 30.5 ms, runtime work 80 us avg, 277 us max | so far 16 s drawing, 11 stalls, 2 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 22.0 ms, runtime work 95 us avg, 369 us max | so far 17 s drawing, 12 stalls, 2 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 83 us avg, 278 us max | so far 18 s drawing, 12 stalls, 2 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 63 us avg, 126 us max | so far 19 s drawing, 12 stalls, 2 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 57 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 24.5 ms, runtime work 105 us avg, 502 us max | so far 20 s drawing, 15 stalls, 2 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.5 ms, runtime work 105 us avg, 734 us max | so far 21 s drawing, 15 stalls, 2 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 56 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 17.6 ms, runtime work 117 us avg, 2245 us max | so far 22 s drawing, 17 stalls, 2 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.1 ms, runtime work 91 us avg, 301 us max | so far 23 s drawing, 17 stalls, 2 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.6 ms, runtime work 87 us avg, 484 us max | so far 24 s drawing, 17 stalls, 2 over 50 ms, longest 448.8 ms, work max 4557 us
perf: stall 119 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 119 ms
perf: 53 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 119.6 ms, runtime work 90 us avg, 268 us max | so far 25 s drawing, 18 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 84 us avg, 163 us max | so far 26 s drawing, 18 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.2 ms, runtime work 101 us avg, 930 us max | so far 27 s drawing, 18 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.7 ms, runtime work 103 us avg, 308 us max | so far 28 s drawing, 18 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 97 us avg, 678 us max | so far 29 s drawing, 18 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.6 ms, runtime work 111 us avg, 308 us max | so far 30 s drawing, 18 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 23.3 ms, runtime work 104 us avg, 355 us max | so far 31 s drawing, 19 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 83 us avg, 230 us max | so far 32 s drawing, 19 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 91 us avg, 523 us max | so far 33 s drawing, 19 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 128 us avg, 2567 us max | so far 34 s drawing, 19 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 22.3 ms, runtime work 107 us avg, 780 us max | so far 35 s drawing, 20 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 83 us avg, 271 us max | so far 36 s drawing, 20 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.9 ms, runtime work 88 us avg, 247 us max | so far 37 s drawing, 21 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 86 us avg, 251 us max | so far 38 s drawing, 21 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.9 ms, runtime work 100 us avg, 952 us max | so far 39 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 91 us avg, 333 us max | so far 40 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.8 ms, runtime work 77 us avg, 295 us max | so far 41 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 85 us avg, 341 us max | so far 42 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 74 us avg, 219 us max | so far 43 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 70 us avg, 132 us max | so far 44 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.7 ms, runtime work 109 us avg, 1034 us max | so far 45 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 105 us avg, 411 us max | so far 46 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 77 us avg, 131 us max | so far 47 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 72 us avg, 153 us max | so far 48 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 87 us avg, 428 us max | so far 49 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.3 ms, runtime work 86 us avg, 177 us max | so far 50 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 76 us avg, 191 us max | so far 51 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.3 ms, runtime work 78 us avg, 256 us max | so far 52 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 73 us avg, 178 us max | so far 53 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 89 us avg, 771 us max | so far 54 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 86 us avg, 616 us max | so far 55 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 78 us avg, 241 us max | so far 56 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 81 us avg, 339 us max | so far 57 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.4 ms, runtime work 75 us avg, 146 us max | so far 58 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 79 us avg, 259 us max | so far 59 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 79 us avg, 188 us max | so far 60 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.5 ms, runtime work 84 us avg, 193 us max | so far 61 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 85 us avg, 244 us max | so far 62 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 76 us avg, 157 us max | so far 63 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 72 us avg, 187 us max | so far 64 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 76 us avg, 137 us max | so far 65 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 78 us avg, 178 us max | so far 66 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 92 us avg, 619 us max | so far 67 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 90 us avg, 283 us max | so far 68 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
## last lines of the app's output
2026-12-30 06:11:58.625 Sandwired[6018:22172] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.3 ms, runtime work 74 us avg, 283 us max | so far 99 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:11:59.629 Sandwired[6018:22172] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.1 ms, runtime work 88 us avg, 493 us max | so far 100 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:00.634 Sandwired[6018:22172] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 77 us avg, 227 us max | so far 101 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
I/lx: EGL: 263 frames in 5.0 s (52.6 fps) through Metal, longest gap 42 ms
2026-12-30 06:12:01.637 Sandwired[6018:22172] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.6 ms, runtime work 86 us avg, 382 us max | so far 102 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:02.640 Sandwired[6018:22172] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 99 us avg, 780 us max | so far 103 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:03.643 Sandwired[6018:22172] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.5 ms, runtime work 83 us avg, 428 us max | so far 104 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:04.645 Sandwired[6018:22172] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 84 us avg, 212 us max | so far 105 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:05.646 Sandwired[6018:22172] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 74 us avg, 246 us max | so far 106 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
I/lx: EGL: 274 frames in 5.0 s (54.7 fps) through Metal, longest gap 42 ms
2026-12-30 06:12:06.649 Sandwired[6018:22172] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 88 us avg, 211 us max | so far 107 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:07.652 Sandwired[6018:22172] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 74 us avg, 229 us max | so far 108 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:08.654 Sandwired[6018:22172] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 72 us avg, 205 us max | so far 109 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:09.656 Sandwired[6018:22172] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.1 ms, runtime work 72 us avg, 196 us max | so far 110 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:10.661 Sandwired[6018:22172] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.9 ms, runtime work 75 us avg, 255 us max | so far 111 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
I/lx: EGL: 275 frames in 5.0 s (54.9 fps) through Metal, longest gap 39 ms
2026-12-30 06:12:11.662 Sandwired[6018:22172] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 70 us avg, 192 us max | so far 112 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:12.668 Sandwired[6018:22172] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 80 us avg, 199 us max | so far 113 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:13.673 Sandwired[6018:22172] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 86 us avg, 347 us max | so far 114 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:14.674 Sandwired[6018:22172] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 87 us avg, 234 us max | so far 115 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:15.680 Sandwired[6018:22172] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 90 us avg, 234 us max | so far 116 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
I/lx: EGL: 265 frames in 5.0 s (52.8 fps) through Metal, longest gap 52 ms
2026-12-30 06:12:16.682 Sandwired[6018:22172] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 80 us avg, 185 us max | so far 117 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:17.683 Sandwired[6018:22172] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 74 us avg, 142 us max | so far 118 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:18.686 Sandwired[6018:22172] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 103 us avg, 685 us max | so far 119 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:19.689 Sandwired[6018:22172] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 78 us avg, 192 us max | so far 120 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:20.694 Sandwired[6018:22172] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.4 ms, runtime work 96 us avg, 311 us max | so far 121 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
I/lx: EGL: 280 frames in 5.0 s (56.0 fps) through Metal, longest gap 74 ms
2026-12-30 06:12:21.697 Sandwired[6018:22172] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 89 us avg, 187 us max | so far 122 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:22.699 Sandwired[6018:22172] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.5 ms, runtime work 119 us avg, 2211 us max | so far 123 s drawing, 23 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:23.703 Sandwired[6018:22172] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 82 us avg, 488 us max | so far 124 s drawing, 23 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:24.706 Sandwired[6018:22172] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 90 us avg, 232 us max | so far 125 s drawing, 23 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:25.707 Sandwired[6018:22172] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 84 us avg, 201 us max | so far 126 s drawing, 23 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
I/lx: EGL: 287 frames in 5.0 s (57.2 fps) through Metal, longest gap 48 ms
2026-12-30 06:12:26.712 Sandwired[6018:22172] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.7 ms, runtime work 82 us avg, 275 us max | so far 127 s drawing, 23 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:27.715 Sandwired[6018:22172] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 86 us avg, 610 us max | so far 128 s drawing, 23 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:28.718 Sandwired[6018:22172] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 75 us avg, 176 us max | so far 129 s drawing, 23 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:29.722 Sandwired[6018:22172] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.4 ms, runtime work 91 us avg, 444 us max | so far 130 s drawing, 23 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:30.723 Sandwired[6018:22172] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.7 ms, runtime work 76 us avg, 191 us max | so far 131 s drawing, 23 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
I/lx: EGL: 272 frames in 5.0 s (54.4 fps) through Metal, longest gap 43 ms
## app's system log (last lines, full in sim-applog.log)
2026-12-30 06:12:05.477 Df Sandwired[6018:569c] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 74 us avg, 246 us max | so far 106 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:06.479 Df Sandwired[6018:569c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 88 us avg, 211 us max | so far 107 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:07.482 Df Sandwired[6018:569c] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.2 ms, runtime work 74 us avg, 229 us max | so far 108 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:07.564 E  Sandwired[6018:57e8] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-30 06:12:08.483 Df Sandwired[6018:569c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 72 us avg, 205 us max | so far 109 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:09.484 Df Sandwired[6018:569c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.1 ms, runtime work 72 us avg, 196 us max | so far 110 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:10.489 Df Sandwired[6018:569c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.9 ms, runtime work 75 us avg, 255 us max | so far 111 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:11.490 Df Sandwired[6018:569c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 70 us avg, 192 us max | so far 112 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:12.495 Df Sandwired[6018:569c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 80 us avg, 199 us max | so far 113 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:13.499 Df Sandwired[6018:569c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 86 us avg, 347 us max | so far 114 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:14.500 Df Sandwired[6018:569c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 87 us avg, 234 us max | so far 115 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:15.505 Df Sandwired[6018:569c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 90 us avg, 234 us max | so far 116 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:16.507 Df Sandwired[6018:569c] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 80 us avg, 185 us max | so far 117 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:17.508 Df Sandwired[6018:569c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 74 us avg, 142 us max | so far 118 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:18.510 Df Sandwired[6018:569c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 103 us avg, 685 us max | so far 119 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:19.512 Df Sandwired[6018:569c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 78 us avg, 192 us max | so far 120 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:20.517 Df Sandwired[6018:569c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.4 ms, runtime work 96 us avg, 311 us max | so far 121 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:21.520 Df Sandwired[6018:569c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 89 us avg, 187 us max | so far 122 s drawing, 22 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:22.521 Df Sandwired[6018:569c] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.5 ms, runtime work 119 us avg, 2211 us max | so far 123 s drawing, 23 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:23.525 Df Sandwired[6018:569c] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 82 us avg, 488 us max | so far 124 s drawing, 23 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:24.527 Df Sandwired[6018:569c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 90 us avg, 232 us max | so far 125 s drawing, 23 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:25.528 Df Sandwired[6018:569c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 84 us avg, 201 us max | so far 126 s drawing, 23 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:26.532 Df Sandwired[6018:569c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.7 ms, runtime work 82 us avg, 275 us max | so far 127 s drawing, 23 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:27.535 Df Sandwired[6018:569c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 86 us avg, 610 us max | so far 128 s drawing, 23 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
2026-12-30 06:12:28.537 Df Sandwired[6018:569c] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 75 us avg, 176 us max | so far 129 s drawing, 23 stalls, 3 over 50 ms, longest 448.8 ms, work max 4557 us
## where the time went
+0s start
+150s simulator booted by prep.sh
+154s signed
+165s booted, home screen up
+181s installed
+240s launched
+386s watched 30s
+389s logs read, done
### prep.sh (background, from job start)
[+5s] AXe ready: v2.4.1
[+11s] Pillow ready
[+26s] frames.swift compiled
[+29s] fps.swift compiled
[+32s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+166s] simulator booted
[+166s] all ready
