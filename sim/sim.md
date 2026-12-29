SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.lifebisect (LifeBisect)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
env for the app: LAB_LEAKS=1
env for the app: LAB_CHURN=bisect
com.duckyisc00l.lifebisect: 4367
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
no screen recording (# norecord)
memory start:
  pid 4367 61C6B248-D487-46A0-BFE1-A656AC3611C6/LifeBisect.app/LifeBisect : LifeBisect [4367]: 64-bit Footprint: 98 MB (16384 bytes per page)
memory end:
  pid 4367 61C6B248-D487-46A0-BFE1-A656AC3611C6/LifeBisect.app/LifeBisect : LifeBisect [4367]: 64-bit Footprint: 164 MB (16384 bytes per page)
shot end
after the steps: still running
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 4 from screenshots)
RESULT: still running after 20s
memory over 9 min: 217 MB at the end, peak 471 MB (too short a run to see a trend)
## first distinct errors (app output, then system log)
sim-console.log:3: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:4: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:1343: droid-mem: finalizers ran for 0 of 1 sentinels; Activity 4 alive of 59; Bitmap 1 alive of 233; View 1269 alive of 23603; iPhone view 1269 alive of 23603; finished screens still in memory 3 of 58 {PageActivity=1, PageList=1, PagePlain=1}; oldest held: nodes 613, views still in a superview 0, views MobiVM keeps 0, released 613, scroll delegates kept 0, its top view in nothing, top node has parent fa   [x10 similar]
sim-console.log:1774: objc[4367]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x11b404310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runti
sim-console.log:4632: droid-mem: finalizers ran for 2 of 4 sentinels; Activity 4 alive of 219; Bitmap 0 alive of 874; View 1269 alive of 89936; iPhone view 1269 alive of 89936; finished screens still in memory 3 of 218 {PageList=2, PagePlain=1}; oldest held: nodes 613, views still in a superview 0, views MobiVM keeps 0, released 613, scroll delegates kept 0, its top view in nothing, top node has parent false, releases    [x4 similar]
sim-console.log:7094: droid-mem: finalizers ran for 4 of 6 sentinels; Activity 4 alive of 340; Bitmap 1 alive of 1358; View 1868 alive of 140149; iPhone view 1868 alive of 140149; finished screens still in memory 3 of 339 {PageActivity=1, PageList=2}; oldest held: nodes 613, views still in a superview 0, views MobiVM keeps 0, released 613, scroll delegates kept 0, its top view in nothing, top node has parent false, rel   [x4 similar]
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:79: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:93: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:145: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:146: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 2.0 s (loading the program; ps gives whole seconds)
perf: probe on
perf: warmed the main font in 345 ms (background, from main())
perf: first text measure on the main thread 513 ms
perf: flat views 15, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 3779 ms after launch, 979 ms after main()
perf: startup (ms after main): app delegate 61, didFinishLaunching 91, native libraries 143, droid start 233, Application made 233, providers 233, Application.onCreate 253, window 279, MainActivity resumed 407, MainActivity.onCreate 409, first frame 979
perf: stall 641 ms = app code (taps, posts) 591 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 515 ms), drawing 18 ms (15 views), other 31 ms
perf:   by view class (own ms x calls): TextView 514 ms (measure 514.6 x20, layout 0.0 x10)
perf: 2 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 641.9 ms, runtime work 569 us avg, 569 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 641.9 ms, work max 569 us
perf: warmed fallback fonts in 621 ms (background), each ms: 92 71 12 7 10 9 0 4 6 18 1 1 3 2 2 0 0 0
perf: flat views 22, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 11 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 67 us avg, 323 us max | so far 2 s drawing, 2 stalls, 1 over 50 ms, longest 641.9 ms, work max 569 us
perf: flat views 427, turned real: children 3, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 61 ms = app code (taps, posts) 30 ms (inflating 1 ms, 200 layouts), frame pass 0 ms (measure+layout 6 ms), drawing 7 ms (208 views), other 22 ms
perf: text input warmed in 19 ms
perf: 18 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 61.6 ms, runtime work 73 us avg, 444 us max | so far 3 s drawing, 4 stalls, 2 over 50 ms, longest 641.9 ms, work max 569 us
perf: flat views 832, turned real: children 4, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 79 ms = app code (taps, posts) 41 ms (inflating 1 ms, 200 layouts), frame pass 0 ms (measure+layout 18 ms), drawing 7 ms (208 views), other 31 ms
perf: 20 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 79.8 ms, runtime work 60 us avg, 390 us max | so far 4 s drawing, 5 stalls, 3 over 50 ms, longest 641.9 ms, work max 569 us
perf: warmed 0 view classes in 0 ms (background)
perf: flat views 839, turned real: children 5, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 22 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 82 us avg, 395 us max | so far 5 s drawing, 5 stalls, 3 over 50 ms, longest 641.9 ms, work max 569 us
perf: flat views 1244, turned real: children 6, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 19 ms (208 views), other 36 ms
perf: 17 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 55.9 ms, runtime work 50 us avg, 315 us max | so far 6 s drawing, 7 stalls, 4 over 50 ms, longest 641.9 ms, work max 569 us
perf: flat views 1649, turned real: children 7, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 101 ms = app code (taps, posts) 46 ms (inflating 1 ms, 200 layouts), frame pass 0 ms (measure+layout 9 ms), drawing 10 ms (208 views), other 44 ms
perf: 17 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 101.7 ms, runtime work 84 us avg, 453 us max | so far 7 s drawing, 8 stalls, 5 over 50 ms, longest 641.9 ms, work max 569 us
perf: flat views 1656, turned real: children 8, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 23 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.2 ms, runtime work 88 us avg, 415 us max | so far 8 s drawing, 9 stalls, 5 over 50 ms, longest 641.9 ms, work max 569 us
perf: stall 64 ms = app code (taps, posts) 22 ms (inflating 1 ms, 200 layouts), frame pass 0 ms (measure+layout 3 ms), drawing 7 ms (208 views), other 33 ms
perf: flat views 2061, turned real: children 9, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 17 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 64.0 ms, runtime work 131 us avg, 851 us max | so far 9 s drawing, 11 stalls, 6 over 50 ms, longest 641.9 ms, work max 851 us
perf: flat views 2466, turned real: children 10, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 110 ms = app code (taps, posts) 44 ms (inflating 17 ms, 200 layouts), frame pass 0 ms (measure+layout 6 ms), drawing 20 ms (208 views), other 44 ms
perf: 15 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 110.3 ms, runtime work 94 us avg, 397 us max | so far 10 s drawing, 12 stalls, 7 over 50 ms, longest 641.9 ms, work max 851 us
perf: flat views 2473, turned real: children 11, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 23 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.1 ms, runtime work 62 us avg, 355 us max | so far 11 s drawing, 12 stalls, 7 over 50 ms, longest 641.9 ms, work max 851 us
perf: flat views 2878, turned real: children 12, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 18 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 31.8 ms, runtime work 77 us avg, 423 us max | so far 12 s drawing, 14 stalls, 7 over 50 ms, longest 641.9 ms, work max 851 us
perf: startup at 15 s (ms after main): app delegate 61, didFinishLaunching 91, native libraries 143, droid start 233, Application made 233, providers 233, Application.onCreate 253, window 279, MainActivity resumed 407, MainActivity.onCreate 409, PagePlain resumed 4163, PagePlain.onCreate 4163, MainActivity resumed 4468, PageList resumed 5183, PageList.onCreate 5183, text input warmed 5314, MainActivity resumed 5488, PageActivity resumed 6191, PageActivity.onCreate 6191, MainActivity resumed 6495, PagePlain resumed 7186, PagePlain.onCreate 7186, MainActivity resumed 7493, PageList resumed 8212
perf: flat views 3283, turned real: children 13, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 18 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 46.9 ms, runtime work 107 us avg, 764 us max | so far 13 s drawing, 16 stalls, 7 over 50 ms, longest 641.9 ms, work max 851 us
perf: flat views 3290, turned real: children 14, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 23 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.7 ms, runtime work 83 us avg, 434 us max | so far 14 s drawing, 17 stalls, 7 over 50 ms, longest 641.9 ms, work max 851 us
perf: stall 54 ms = app code (taps, posts) 24 ms (inflating 1 ms, 200 layouts), frame pass 0 ms (measure+layout 5 ms), drawing 7 ms (208 views), other 22 ms
perf: flat views 3695, turned real: children 15, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 19 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 54.0 ms, runtime work 79 us avg, 475 us max | so far 15 s drawing, 18 stalls, 8 over 50 ms, longest 641.9 ms, work max 851 us
perf: flat views 4100, turned real: children 16, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 90 ms = app code (taps, posts) 53 ms (inflating 11 ms, 200 layouts), frame pass 0 ms (measure+layout 5 ms), drawing 7 ms (208 views), other 30 ms
perf: 17 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 90.7 ms, runtime work 74 us avg, 394 us max | so far 16 s drawing, 19 stalls, 9 over 50 ms, longest 641.9 ms, work max 851 us
perf: 22 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 34.7 ms, runtime work 64 us avg, 386 us max | so far 17 s drawing, 20 stalls, 9 over 50 ms, longest 641.9 ms, work max 851 us
perf: flat views 4107, turned real: children 17, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: flat views 4512, turned real: children 18, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 85 ms = app code (taps, posts) 47 ms (inflating 2 ms, 200 layouts), frame pass 0 ms (measure+layout 5 ms), drawing 9 ms (208 views), other 28 ms
perf: 17 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 85.7 ms, runtime work 85 us avg, 501 us max | so far 18 s drawing, 21 stalls, 10 over 50 ms, longest 641.9 ms, work max 851 us
perf: stall 54 ms = app code (taps, posts) 33 ms (inflating 1 ms, 200 layouts), frame pass 0 ms (measure+layout 6 ms), drawing 4 ms (208 views), other 16 ms
perf: flat views 4917, turned real: children 19, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 21 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 54.6 ms, runtime work 61 us avg, 338 us max | so far 19 s drawing, 22 stalls, 11 over 50 ms, longest 641.9 ms, work max 851 us
perf: 22 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.0 ms, runtime work 48 us avg, 274 us max | so far 20 s drawing, 22 stalls, 11 over 50 ms, longest 641.9 ms, work max 851 us
perf: flat views 4924, turned real: children 20, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: flat views 5329, turned real: children 21, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 68 ms = app code (taps, posts) 42 ms (inflating 2 ms, 200 layouts), frame pass 0 ms (measure+layout 3 ms), drawing 6 ms (208 views), other 19 ms
perf: 19 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 68.4 ms, runtime work 92 us avg, 586 us max | so far 21 s drawing, 23 stalls, 12 over 50 ms, longest 641.9 ms, work max 851 us
perf: flat views 5734, turned real: children 22, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 72 ms = app code (taps, posts) 49 ms (inflating 1 ms, 200 layouts), frame pass 0 ms (measure+layout 11 ms), drawing 5 ms (208 views), other 18 ms
perf: 19 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 72.9 ms, runtime work 71 us avg, 410 us max | so far 22 s drawing, 24 stalls, 13 over 50 ms, longest 641.9 ms, work max 851 us
perf: flat views 5741, turned real: children 23, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 24 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 62 us avg, 421 us max | so far 23 s drawing, 24 stalls, 13 over 50 ms, longest 641.9 ms, work max 851 us
perf: 17 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 38.8 ms, runtime work 63 us avg, 310 us max | so far 24 s drawing, 26 stalls, 13 over 50 ms, longest 641.9 ms, work max 851 us
perf: flat views 6146, turned real: children 24, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: flat views 6551, turned real: children 25, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 118 ms = app code (taps, posts) 61 ms (inflating 2 ms, 200 layouts), frame pass 0 ms (measure+layout 13 ms), drawing 13 ms (208 views), other 42 ms
perf: 19 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 118.4 ms, runtime work 67 us avg, 290 us max | so far 25 s drawing, 28 stalls, 14 over 50 ms, longest 641.9 ms, work max 851 us
perf: 22 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.3 ms, runtime work 90 us avg, 755 us max | so far 26 s drawing, 28 stalls, 14 over 50 ms, longest 641.9 ms, work max 851 us
perf: flat views 6558, turned real: children 26, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: flat views 6963, turned real: children 27, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 127 ms = app code (taps, posts) 49 ms (inflating 17 ms, 200 layouts), frame pass 0 ms (measure+layout 7 ms), drawing 21 ms (208 views), other 56 ms
perf: 17 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 127.4 ms, runtime work 110 us avg, 504 us max | so far 27 s drawing, 29 stalls, 15 over 50 ms, longest 641.9 ms, work max 851 us
perf: stall 106 ms = app code (taps, posts) 59 ms (inflating 3 ms, 200 layouts), frame pass 0 ms (measure+layout 8 ms), drawing 9 ms (208 views), other 37 ms
## last lines of the app's output
2026-12-29 18:52:34.454 LifeBisect[4367:18196] droid: pause lab.lifecheck.PageList (focus off)
2026-12-29 18:52:34.456 LifeBisect[4367:18196] I/lifecheck: life: restarted
2026-12-29 18:52:34.456 LifeBisect[4367:18196] lifecheck: life: restarted
2026-12-29 18:52:34.457 LifeBisect[4367:18196] I/lifecheck: life: started
2026-12-29 18:52:34.457 LifeBisect[4367:18196] lifecheck: life: started
2026-12-29 18:52:34.457 LifeBisect[4367:18196] droid: resume lab.lifecheck.MainActivity
2026-12-29 18:52:34.457 LifeBisect[4367:18196] I/lifecheck: life: resumed
2026-12-29 18:52:34.457 LifeBisect[4367:18196] lifecheck: life: resumed
2026-12-29 18:52:34.558 LifeBisect[4367:18196] perf: flat views 143402, turned real: children 528, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
2026-12-29 18:52:34.608 LifeBisect[4367:18196] droid: window focus -> android.app.Activity$1
2026-12-29 18:52:35.139 LifeBisect[4367:18196] droid: pause lab.lifecheck.MainActivity (focus off)
2026-12-29 18:52:35.139 LifeBisect[4367:18196] I/lifecheck: life: paused
2026-12-29 18:52:35.139 LifeBisect[4367:18196] lifecheck: life: paused
2026-12-29 18:52:35.139 LifeBisect[4367:18196] I/lifecheck: life: state saved
2026-12-29 18:52:35.139 LifeBisect[4367:18196] lifecheck: life: state saved
2026-12-29 18:52:35.139 LifeBisect[4367:18196] I/lifecheck: life: stopped
2026-12-29 18:52:35.139 LifeBisect[4367:18196] lifecheck: life: stopped
2026-12-29 18:52:35.150 LifeBisect[4367:18196] droid: resume lab.lifecheck.PageActivity
2026-12-29 18:52:35.303 LifeBisect[4367:18196] droid: window focus -> android.app.Activity$1
2026-12-29 18:52:35.325 LifeBisect[4367:18196] perf: 20 frames, main thread stalls 8 over 16.7 ms, 1 over 50 ms, longest 73.5 ms, runtime work 79 us avg, 494 us max | so far 530 s drawing, 2263 stalls, 308 over 50 ms, longest 21328.6 ms, work max 113126 us
2026-12-29 18:52:35.452 LifeBisect[4367:18196] droid: pause lab.lifecheck.PageActivity (focus off)
2026-12-29 18:52:35.454 LifeBisect[4367:18196] I/lifecheck: life: restarted
2026-12-29 18:52:35.454 LifeBisect[4367:18196] lifecheck: life: restarted
2026-12-29 18:52:35.454 LifeBisect[4367:18196] I/lifecheck: life: started
2026-12-29 18:52:35.454 LifeBisect[4367:18196] lifecheck: life: started
2026-12-29 18:52:35.454 LifeBisect[4367:18196] droid: resume lab.lifecheck.MainActivity
2026-12-29 18:52:35.454 LifeBisect[4367:18196] I/lifecheck: life: resumed
2026-12-29 18:52:35.454 LifeBisect[4367:18196] lifecheck: life: resumed
2026-12-29 18:52:35.565 LifeBisect[4367:18196] perf: flat views 143807, turned real: children 529, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
2026-12-29 18:52:35.612 LifeBisect[4367:18196] droid: window focus -> android.app.Activity$1
2026-12-29 18:52:36.154 LifeBisect[4367:18196] droid: pause lab.lifecheck.MainActivity (focus off)
2026-12-29 18:52:36.154 LifeBisect[4367:18196] I/lifecheck: life: paused
2026-12-29 18:52:36.155 LifeBisect[4367:18196] lifecheck: life: paused
2026-12-29 18:52:36.155 LifeBisect[4367:18196] I/lifecheck: life: state saved
2026-12-29 18:52:36.155 LifeBisect[4367:18196] lifecheck: life: state saved
2026-12-29 18:52:36.155 LifeBisect[4367:18196] I/lifecheck: life: stopped
2026-12-29 18:52:36.155 LifeBisect[4367:18196] lifecheck: life: stopped
2026-12-29 18:52:36.155 LifeBisect[4367:18196] droid: resume lab.lifecheck.PagePlain
2026-12-29 18:52:36.307 LifeBisect[4367:18196] droid: window focus -> android.app.Activity$1
2026-12-29 18:52:36.327 LifeBisect[4367:18196] perf: 22 frames, main thread stalls 7 over 16.7 ms, 0 over 50 ms, longest 23.6 ms, runtime work 60 us avg, 427 us max | so far 531 s drawing, 2270 stalls, 308 over 50 ms, longest 21328.6 ms, work max 113126 us
## app's system log (last lines, full in sim-applog.log)
2026-12-29 18:52:34.759 Df LifeBisect[4367:4714] lifecheck: life: stopped
2026-12-29 18:52:34.770 Df LifeBisect[4367:4714] droid: resume lab.lifecheck.PageActivity
2026-12-29 18:52:34.922 Df LifeBisect[4367:4714] droid: window focus -> android.app.Activity$1
2026-12-29 18:52:34.944 Df LifeBisect[4367:4714] perf: 20 frames, main thread stalls 8 over 16.7 ms, 1 over 50 ms, longest 73.5 ms, runtime work 79 us avg, 494 us max | so far 530 s drawing, 2263 stalls, 308 over 50 ms, longest 21328.6 ms, work max 113126 us
2026-12-29 18:52:35.071 Df LifeBisect[4367:4714] droid: pause lab.lifecheck.PageActivity (focus off)
2026-12-29 18:52:35.073 Df LifeBisect[4367:4714] I/lifecheck: life: restarted
2026-12-29 18:52:35.073 Df LifeBisect[4367:4714] lifecheck: life: restarted
2026-12-29 18:52:35.073 Df LifeBisect[4367:4714] I/lifecheck: life: started
2026-12-29 18:52:35.073 Df LifeBisect[4367:4714] lifecheck: life: started
2026-12-29 18:52:35.073 Df LifeBisect[4367:4714] droid: resume lab.lifecheck.MainActivity
2026-12-29 18:52:35.073 Df LifeBisect[4367:4714] I/lifecheck: life: resumed
2026-12-29 18:52:35.073 Df LifeBisect[4367:4714] lifecheck: life: resumed
2026-12-29 18:52:35.073 A  LifeBisect[4367:4714] (TCC) TCCAccessRequest() IPC
2026-12-29 18:52:35.184 Df LifeBisect[4367:4714] perf: flat views 143807, turned real: children 529, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
2026-12-29 18:52:35.231 Df LifeBisect[4367:4714] droid: window focus -> android.app.Activity$1
2026-12-29 18:52:35.773 Df LifeBisect[4367:4714] droid: pause lab.lifecheck.MainActivity (focus off)
2026-12-29 18:52:35.773 Df LifeBisect[4367:4714] I/lifecheck: life: paused
2026-12-29 18:52:35.773 Df LifeBisect[4367:4714] lifecheck: life: paused
2026-12-29 18:52:35.773 Df LifeBisect[4367:4714] I/lifecheck: life: state saved
2026-12-29 18:52:35.774 Df LifeBisect[4367:4714] lifecheck: life: state saved
2026-12-29 18:52:35.774 Df LifeBisect[4367:4714] I/lifecheck: life: stopped
2026-12-29 18:52:35.774 Df LifeBisect[4367:4714] lifecheck: life: stopped
2026-12-29 18:52:35.774 Df LifeBisect[4367:4714] droid: resume lab.lifecheck.PagePlain
2026-12-29 18:52:35.925 Df LifeBisect[4367:4714] droid: window focus -> android.app.Activity$1
2026-12-29 18:52:35.946 Df LifeBisect[4367:4714] perf: 22 frames, main thread stalls 7 over 16.7 ms, 0 over 50 ms, longest 23.6 ms, runtime work 60 us avg, 427 us max | so far 531 s drawing, 2270 stalls, 308 over 50 ms, longest 21328.6 ms, work max 113126 us
## where the time went
+0s start
+119s simulator booted by prep.sh
+125s signed
+133s booted, home screen up
+153s installed
+158s launched
+200s watched 20s
+201s input tool ready
+715s steps done
+718s recording turned into GIF and contact sheet
+723s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.4.1
[+6s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+72s] Pillow ready
[+178s] simulator booted
[+220s] frames.swift compiled
[+231s] fps.swift compiled
[+231s] all ready
