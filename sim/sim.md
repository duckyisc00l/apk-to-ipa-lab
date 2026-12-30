SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.lifeleak (LifeLeak)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
env for the app: LAB_LEAKS=1
env for the app: LAB_CHURN=1
com.duckyisc00l.lifeleak: 7554
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
no screen recording (# norecord)
memory start:
  pid 7554 F1E8BB2D-03ED-478B-93CA-A634E8F70FB4/LifeLeak.app/LifeLeak : LifeLeak [7554]: 64-bit Footprint: 173 MB (16384 bytes per page)
memory end:
  pid 7554 F1E8BB2D-03ED-478B-93CA-A634E8F70FB4/LifeLeak.app/LifeLeak : LifeLeak [7554]: 64-bit Footprint: 177 MB (16384 bytes per page)
shot end
after the steps: still running
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 4 from screenshots)
RESULT: still running after 20s
memory over 9 min: 309 MB at the end, peak 544 MB (too short a run to see a trend)
## first distinct errors (app output, then system log)
sim-console.log:3: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:4: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:814: objc[7554]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x11e69c310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runti
sim-console.log:1371: droid-mem: finalizers ran for 0 of 1 sentinels; Activity 4 alive of 59; Bitmap 1 alive of 233; View 1869 alive of 35584; iPhone view 1869 alive of 35584; finished screens still in memory 3 of 58 {PageActivity=3}; oldest held: nodes 613, views still in a superview 0, views MobiVM keeps 0, released 613, scroll delegates kept 0, its top view in nothing, top node has parent false, releases 34763, rebu   [x16 similar]
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:79: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:93: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:162: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:163: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 2.1 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 79 ms (background, from main())
perf: first frame 3891 ms after launch, 963 ms after main()
perf: startup (ms after main): app delegate 77, didFinishLaunching 93, native libraries 138, droid start 713, Application made 713, providers 713, Application.onCreate 782, window 803, MainActivity resumed 905, MainActivity.onCreate 906, first frame 963
perf: stall 122 ms = app code (taps, posts) 50 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 3 ms), drawing 16 ms (16 views), other 55 ms
perf: flat views 15, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 5 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 122.4 ms, runtime work 148 us avg, 518 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 122.4 ms, work max 518 us
perf: flat views 420, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 93 ms = app code (taps, posts) 46 ms (inflating 3 ms, 200 layouts), frame pass 0 ms (measure+layout 5 ms), drawing 7 ms (208 views), other 38 ms
perf: warmed fallback fonts in 837 ms (background), each ms: 120 96 17 16 7 21 0 12 15 15 6 10 11 13 14 0 4 0
perf: 7 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 93.1 ms, runtime work 33 us avg, 48 us max | so far 2 s drawing, 2 stalls, 2 over 50 ms, longest 122.4 ms, work max 518 us
perf: flat views 825, turned real: children 3, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 116 ms = app code (taps, posts) 62 ms (inflating 3 ms, 200 layouts), frame pass 0 ms (measure+layout 27 ms), drawing 11 ms (208 views), other 41 ms
perf: text input warmed in 64 ms
perf: stall 70 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 70 ms
perf: 23 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 116.0 ms, runtime work 52 us avg, 376 us max | so far 3 s drawing, 4 stalls, 4 over 50 ms, longest 122.4 ms, work max 518 us
perf: warmed 0 view classes in 0 ms (background)
perf: flat views 1230, turned real: children 4, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 109 ms = app code (taps, posts) 35 ms (inflating 1 ms, 200 layouts), frame pass 0 ms (measure+layout 8 ms), drawing 12 ms (208 views), other 60 ms
perf: 18 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 109.0 ms, runtime work 82 us avg, 342 us max | so far 4 s drawing, 5 stalls, 5 over 50 ms, longest 122.4 ms, work max 518 us
perf: stall 91 ms = app code (taps, posts) 55 ms (inflating 1 ms, 200 layouts), frame pass 0 ms (measure+layout 5 ms), drawing 8 ms (208 views), other 28 ms
perf: flat views 1635, turned real: children 5, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 18 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 91.8 ms, runtime work 68 us avg, 430 us max | so far 5 s drawing, 6 stalls, 6 over 50 ms, longest 122.4 ms, work max 518 us
perf: stall 69 ms = app code (taps, posts) 24 ms (inflating 1 ms, 200 layouts), frame pass 0 ms (measure+layout 5 ms), drawing 8 ms (208 views), other 35 ms
perf: flat views 2040, turned real: children 6, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 20 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 69.2 ms, runtime work 96 us avg, 582 us max | so far 6 s drawing, 7 stalls, 7 over 50 ms, longest 122.4 ms, work max 582 us
perf: stall 51 ms = app code (taps, posts) 24 ms (inflating 1 ms, 200 layouts), frame pass 0 ms (measure+layout 5 ms), drawing 5 ms (208 views), other 20 ms
perf: flat views 2445, turned real: children 7, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 20 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 51.0 ms, runtime work 58 us avg, 345 us max | so far 7 s drawing, 9 stalls, 8 over 50 ms, longest 122.4 ms, work max 582 us
perf: stall 85 ms = app code (taps, posts) 53 ms (inflating 1 ms, 200 layouts), frame pass 0 ms (measure+layout 5 ms), drawing 6 ms (208 views), other 26 ms
perf: flat views 2850, turned real: children 8, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 17 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 85.7 ms, runtime work 67 us avg, 313 us max | so far 8 s drawing, 10 stalls, 9 over 50 ms, longest 122.4 ms, work max 582 us
perf: stall 81 ms = app code (taps, posts) 42 ms (inflating 1 ms, 200 layouts), frame pass 0 ms (measure+layout 7 ms), drawing 7 ms (208 views), other 31 ms
perf: flat views 3255, turned real: children 9, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 20 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 81.3 ms, runtime work 128 us avg, 1426 us max | so far 9 s drawing, 12 stalls, 10 over 50 ms, longest 122.4 ms, work max 1426 us
perf: stall 82 ms = app code (taps, posts) 39 ms (inflating 2 ms, 200 layouts), frame pass 0 ms (measure+layout 5 ms), drawing 8 ms (208 views), other 34 ms
perf: flat views 3660, turned real: children 10, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 19 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 82.7 ms, runtime work 82 us avg, 440 us max | so far 10 s drawing, 13 stalls, 11 over 50 ms, longest 122.4 ms, work max 1426 us
perf: stall 77 ms = app code (taps, posts) 44 ms (inflating 1 ms, 200 layouts), frame pass 0 ms (measure+layout 6 ms), drawing 6 ms (208 views), other 25 ms
perf: flat views 4065, turned real: children 11, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 19 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 77.0 ms, runtime work 87 us avg, 412 us max | so far 11 s drawing, 14 stalls, 12 over 50 ms, longest 122.4 ms, work max 1426 us
perf: stall 76 ms = app code (taps, posts) 45 ms (inflating 2 ms, 200 layouts), frame pass 0 ms (measure+layout 10 ms), drawing 7 ms (208 views), other 23 ms
perf: flat views 4470, turned real: children 12, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 19 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 76.5 ms, runtime work 78 us avg, 529 us max | so far 12 s drawing, 15 stalls, 13 over 50 ms, longest 122.4 ms, work max 1426 us
perf: startup at 15 s (ms after main): app delegate 77, didFinishLaunching 93, native libraries 138, droid start 713, Application made 713, providers 713, Application.onCreate 782, window 803, MainActivity resumed 905, MainActivity.onCreate 906, PageActivity resumed 4701, PageActivity.onCreate 4701, MainActivity resumed 5006, PageActivity resumed 5698, PageActivity.onCreate 5698, text input warmed 5877, MainActivity resumed 6003, PageActivity resumed 6701, PageActivity.onCreate 6701, MainActivity resumed 7007, PageActivity resumed 7740, PageActivity.onCreate 7740, MainActivity resumed 8044, PageActivity resumed 8720
perf: stall 80 ms = app code (taps, posts) 45 ms (inflating 2 ms, 200 layouts), frame pass 0 ms (measure+layout 7 ms), drawing 7 ms (208 views), other 27 ms
perf: flat views 4875, turned real: children 13, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 18 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 80.1 ms, runtime work 60 us avg, 303 us max | so far 13 s drawing, 16 stalls, 14 over 50 ms, longest 122.4 ms, work max 1426 us
perf: flat views 5280, turned real: children 14, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 114 ms = app code (taps, posts) 51 ms (inflating 1 ms, 200 layouts), frame pass 0 ms (measure+layout 6 ms), drawing 13 ms (208 views), other 48 ms
perf: 18 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 114.0 ms, runtime work 85 us avg, 517 us max | so far 14 s drawing, 18 stalls, 15 over 50 ms, longest 122.4 ms, work max 1426 us
perf: stall 83 ms = app code (taps, posts) 45 ms (inflating 1 ms, 200 layouts), frame pass 0 ms (measure+layout 10 ms), drawing 9 ms (208 views), other 28 ms
perf: flat views 5685, turned real: children 15, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 20 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 83.2 ms, runtime work 93 us avg, 432 us max | so far 15 s drawing, 19 stalls, 16 over 50 ms, longest 122.4 ms, work max 1426 us
perf: stall 52 ms = app code (taps, posts) 22 ms (inflating 1 ms, 200 layouts), frame pass 0 ms (measure+layout 5 ms), drawing 6 ms (208 views), other 23 ms
perf: flat views 6090, turned real: children 16, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 20 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 52.4 ms, runtime work 606 us avg, 10596 us max | so far 16 s drawing, 21 stalls, 17 over 50 ms, longest 122.4 ms, work max 10596 us
perf: stall 62 ms = app code (taps, posts) 26 ms (inflating 1 ms, 200 layouts), frame pass 0 ms (measure+layout 5 ms), drawing 7 ms (208 views), other 28 ms
perf: flat views 6495, turned real: children 17, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 19 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 62.1 ms, runtime work 69 us avg, 312 us max | so far 17 s drawing, 23 stalls, 18 over 50 ms, longest 122.4 ms, work max 10596 us
perf: flat views 6900, turned real: children 18, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 20 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 33.1 ms, runtime work 79 us avg, 440 us max | so far 18 s drawing, 25 stalls, 18 over 50 ms, longest 122.4 ms, work max 10596 us
perf: stall 64 ms = app code (taps, posts) 60 ms (inflating 1 ms, 200 layouts), frame pass 0 ms (measure+layout 10 ms), drawing 0 ms (0 views), other 4 ms
perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 8 ms (208 views), other 43 ms
perf: 16 frames, main thread stalls 3 over 16.7 ms, 2 over 50 ms, longest 64.7 ms, runtime work 72 us avg, 358 us max | so far 19 s drawing, 28 stalls, 20 over 50 ms, longest 122.4 ms, work max 10596 us
perf: flat views 7305, turned real: children 19, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 58 ms = app code (taps, posts) 23 ms (inflating 1 ms, 200 layouts), frame pass 0 ms (measure+layout 5 ms), drawing 7 ms (208 views), other 28 ms
perf: 21 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 58.8 ms, runtime work 70 us avg, 371 us max | so far 20 s drawing, 29 stalls, 21 over 50 ms, longest 122.4 ms, work max 10596 us
perf: flat views 7710, turned real: children 20, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
perf: 19 frames, main thread stalls 4 over 16.7 ms, 1 over 50 ms, longest 50.7 ms, runtime work 56 us avg, 318 us max | so far 21 s drawing, 33 stalls, 22 over 50 ms, longest 122.4 ms, work max 10596 us
perf: flat views 8115, turned real: children 21, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 77 ms = app code (taps, posts) 43 ms (inflating 1 ms, 200 layouts), frame pass 0 ms (measure+layout 6 ms), drawing 7 ms (208 views), other 25 ms
perf: 19 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 77.0 ms, runtime work 76 us avg, 330 us max | so far 22 s drawing, 34 stalls, 23 over 50 ms, longest 122.4 ms, work max 10596 us
perf: flat views 8520, turned real: children 22, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 20 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 46.4 ms, runtime work 70 us avg, 350 us max | so far 23 s drawing, 36 stalls, 23 over 50 ms, longest 122.4 ms, work max 10596 us
perf: flat views 8925, turned real: children 23, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 73 ms = app code (taps, posts) 24 ms (inflating 1 ms, 200 layouts), frame pass 0 ms (measure+layout 5 ms), drawing 13 ms (208 views), other 34 ms
perf: 18 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 73.4 ms, runtime work 89 us avg, 591 us max | so far 24 s drawing, 37 stalls, 24 over 50 ms, longest 122.4 ms, work max 10596 us
## last lines of the app's output
2026-12-30 05:08:17.905 LifeLeak[7554:27231] droid: pause lab.lifecheck.MainActivity (focus off)
2026-12-30 05:08:17.905 LifeLeak[7554:27231] I/lifecheck: life: paused
2026-12-30 05:08:17.907 LifeLeak[7554:27231] lifecheck: life: paused
2026-12-30 05:08:17.908 LifeLeak[7554:27231] I/lifecheck: life: state saved
2026-12-30 05:08:17.908 LifeLeak[7554:27231] lifecheck: life: state saved
2026-12-30 05:08:17.908 LifeLeak[7554:27231] I/lifecheck: life: stopped
2026-12-30 05:08:17.908 LifeLeak[7554:27231] lifecheck: life: stopped
2026-12-30 05:08:17.933 LifeLeak[7554:27231] droid: resume lab.lifecheck.PageActivity
2026-12-30 05:08:18.084 LifeLeak[7554:27231] droid: window focus -> android.app.Activity$1
2026-12-30 05:08:18.175 LifeLeak[7554:27231] perf: 16 frames, main thread stalls 9 over 16.7 ms, 2 over 50 ms, longest 134.5 ms, runtime work 99 us avg, 461 us max | so far 535 s drawing, 3290 stalls, 685 over 50 ms, longest 233.9 ms, work max 12106 us
2026-12-30 05:08:18.243 LifeLeak[7554:27231] droid: pause lab.lifecheck.PageActivity (focus off)
2026-12-30 05:08:18.245 LifeLeak[7554:27231] I/lifecheck: life: restarted
2026-12-30 05:08:18.245 LifeLeak[7554:27231] lifecheck: life: restarted
2026-12-30 05:08:18.245 LifeLeak[7554:27231] I/lifecheck: life: started
2026-12-30 05:08:18.245 LifeLeak[7554:27231] lifecheck: life: started
2026-12-30 05:08:18.246 LifeLeak[7554:27231] droid: resume lab.lifecheck.MainActivity
2026-12-30 05:08:18.246 LifeLeak[7554:27231] I/lifecheck: life: resumed
2026-12-30 05:08:18.246 LifeLeak[7554:27231] lifecheck: life: resumed
2026-12-30 05:08:18.279 LifeLeak[7554:27231] perf: flat views 215880, turned real: children 534, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
2026-12-30 05:08:18.409 LifeLeak[7554:27231] droid: window focus -> android.app.Activity$1
2026-12-30 05:08:18.911 LifeLeak[7554:27231] droid: pause lab.lifecheck.MainActivity (focus off)
2026-12-30 05:08:18.911 LifeLeak[7554:27231] I/lifecheck: life: paused
2026-12-30 05:08:18.911 LifeLeak[7554:27231] lifecheck: life: paused
2026-12-30 05:08:18.911 LifeLeak[7554:27231] I/lifecheck: life: state saved
2026-12-30 05:08:18.911 LifeLeak[7554:27231] lifecheck: life: state saved
2026-12-30 05:08:18.911 LifeLeak[7554:27231] I/lifecheck: life: stopped
2026-12-30 05:08:18.911 LifeLeak[7554:27231] lifecheck: life: stopped
2026-12-30 05:08:18.933 LifeLeak[7554:27231] droid: resume lab.lifecheck.PageActivity
2026-12-30 05:08:19.094 LifeLeak[7554:27231] droid: window focus -> android.app.Activity$1
2026-12-30 05:08:19.181 LifeLeak[7554:27231] perf: 20 frames, main thread stalls 11 over 16.7 ms, 1 over 50 ms, longest 120.9 ms, runtime work 84 us avg, 538 us max | so far 536 s drawing, 3301 stalls, 686 over 50 ms, longest 233.9 ms, work max 12106 us
2026-12-30 05:08:19.245 LifeLeak[7554:27231] droid: pause lab.lifecheck.PageActivity (focus off)
2026-12-30 05:08:19.248 LifeLeak[7554:27231] I/lifecheck: life: restarted
2026-12-30 05:08:19.248 LifeLeak[7554:27231] lifecheck: life: restarted
2026-12-30 05:08:19.248 LifeLeak[7554:27231] I/lifecheck: life: started
2026-12-30 05:08:19.248 LifeLeak[7554:27231] lifecheck: life: started
2026-12-30 05:08:19.249 LifeLeak[7554:27231] droid: resume lab.lifecheck.MainActivity
2026-12-30 05:08:19.249 LifeLeak[7554:27231] I/lifecheck: life: resumed
2026-12-30 05:08:19.249 LifeLeak[7554:27231] lifecheck: life: resumed
2026-12-30 05:08:19.281 LifeLeak[7554:27231] perf: flat views 216285, turned real: children 535, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
2026-12-30 05:08:19.413 LifeLeak[7554:27231] droid: window focus -> android.app.Activity$1
## app's system log (last lines, full in sim-applog.log)
2026-12-30 05:08:18.246 Df LifeLeak[7554:6a5f] lifecheck: life: resumed
2026-12-30 05:08:18.246 A  LifeLeak[7554:6a5f] (TCC) TCCAccessRequest() IPC
2026-12-30 05:08:18.279 Df LifeLeak[7554:6a5f] perf: flat views 215880, turned real: children 534, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
2026-12-30 05:08:18.409 Df LifeLeak[7554:6a5f] droid: window focus -> android.app.Activity$1
2026-12-30 05:08:18.910 Df LifeLeak[7554:6a5f] droid: pause lab.lifecheck.MainActivity (focus off)
2026-12-30 05:08:18.911 Df LifeLeak[7554:6a5f] I/lifecheck: life: paused
2026-12-30 05:08:18.911 Df LifeLeak[7554:6a5f] lifecheck: life: paused
2026-12-30 05:08:18.911 Df LifeLeak[7554:6a5f] I/lifecheck: life: state saved
2026-12-30 05:08:18.911 Df LifeLeak[7554:6a5f] lifecheck: life: state saved
2026-12-30 05:08:18.911 Df LifeLeak[7554:6a5f] I/lifecheck: life: stopped
2026-12-30 05:08:18.911 Df LifeLeak[7554:6a5f] lifecheck: life: stopped
2026-12-30 05:08:18.933 Df LifeLeak[7554:6a5f] droid: resume lab.lifecheck.PageActivity
2026-12-30 05:08:19.094 Df LifeLeak[7554:6a5f] droid: window focus -> android.app.Activity$1
2026-12-30 05:08:19.181 Df LifeLeak[7554:6a5f] perf: 20 frames, main thread stalls 11 over 16.7 ms, 1 over 50 ms, longest 120.9 ms, runtime work 84 us avg, 538 us max | so far 536 s drawing, 3301 stalls, 686 over 50 ms, longest 233.9 ms, work max 12106 us
2026-12-30 05:08:19.245 Df LifeLeak[7554:6a5f] droid: pause lab.lifecheck.PageActivity (focus off)
2026-12-30 05:08:19.248 Df LifeLeak[7554:6a5f] I/lifecheck: life: restarted
2026-12-30 05:08:19.248 Df LifeLeak[7554:6a5f] lifecheck: life: restarted
2026-12-30 05:08:19.248 Df LifeLeak[7554:6a5f] I/lifecheck: life: started
2026-12-30 05:08:19.248 Df LifeLeak[7554:6a5f] lifecheck: life: started
2026-12-30 05:08:19.249 Df LifeLeak[7554:6a5f] droid: resume lab.lifecheck.MainActivity
2026-12-30 05:08:19.249 Df LifeLeak[7554:6a5f] I/lifecheck: life: resumed
2026-12-30 05:08:19.249 Df LifeLeak[7554:6a5f] lifecheck: life: resumed
2026-12-30 05:08:19.249 A  LifeLeak[7554:6a5f] (TCC) TCCAccessRequest() IPC
2026-12-30 05:08:19.281 Df LifeLeak[7554:6a5f] perf: flat views 216285, turned real: children 535, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
2026-12-30 05:08:19.413 Df LifeLeak[7554:6a5f] droid: window focus -> android.app.Activity$1
## where the time went
+0s start
+0s simulator booted by prep.sh
+11s signed
+12s booted, home screen up
+25s installed
+31s launched
+61s watched 20s
+61s input tool ready
+573s steps done
+576s recording turned into GIF and contact sheet
+584s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.4.1
[+10s] Pillow ready
[+21s] frames.swift compiled
[+24s] fps.swift compiled
[+52s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+193s] simulator booted
[+193s] all ready
