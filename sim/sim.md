SUMMARY: PASS. launched, still running, crash reports 0, steps 26 ok / 0 failed, expects 16 passed / 0 failed

app: com.duckyisc00l.labcheck (LabCheck)
simulator: iPhone SE E72ADCE3-924A-4B15-95BB-653A8DB412F5
Mach-O 64-bit executable x86_64
com.duckyisc00l.labcheck: 23495
launched (try 1)
## input steps
input tool: axe v2.3.0-dirty
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot start
expect "Translated from Android": PASS
expect "Count: 0": PASS
tapon "+1" (at 107 219)
tapon "+1"
tapon "+1"
expect "Count: 3": PASS
tapon "Dark card"
shot dark
tapon "Reset" (at 267 219)
expect "Reset the counter?": PASS
shot dialog
tapon "OK"
expect "Count: 0": PASS
tapon "Open list" (at 66 434)
expect "Banana": PASS
shot list
tapon "Banana"
expect "Picked: Banana": PASS
tapon "Draw dots" (at 303 434)
tap 50% 60%
shot draw
swipe 3,300 -> 250,300
expect "Picked: Banana": PASS
shot back
swipe 50%,80% -> 50%,25%
shot scrolled
tapon "Notes" (at 187 515)
expect "First note from SQLite": PASS
expect "1 note, version 2": PASS
expect "REGEXP: 1": PASS
tapon "New note"
type "Milk and bread" (input stopped part way: may have gone through)
tapon "Add note" (at 187 164)
expect "Milk and bread": PASS
expect "2 notes, version 2": PASS
shot notes
swipe 3,300 -> 250,300
swipe 50%,80% -> 50%,20%
tapon "3D"
expect "3D frames: 30+": PASS
shot gl
swipe 3,300 -> 250,300
tapon "Typing" (at 187 627)
tapon "Open terminal" (at 187 281)
trytap "Continue": not there
softtype "pwd"
expect "term: pwd": PASS
shot typing-term
tapon "Open search" (at 187 329)
softtype "hello"
key return
expect "searched: hello": PASS
shot typing-search
after the steps: still running
fps: median 6, p10 3, best 17 over 35 seconds of motion (422 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-applog.log:36: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:129: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:130: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:131: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:217: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
sim-applog.log:219: [com.apple.avfaudio:avae]      AVAudioIONodeImpl.mm:235   Engine@0x60000374f840: associating with audio session (0x0), error -10879
sim-applog.log:241: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1433  Could not load preset file, invalid model/product name!
sim-applog.log:292: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/RF will willChange AVPlayer.currentItem
sim-applog.log:293: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/RF did willChange AVPlayer.currentItem
sim-applog.log:295: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/RF setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:296: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/RF will didChange AVPlayer.currentItem
sim-applog.log:297: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/RF did didChange AVPlayer.currentItem
sim-applog.log:326: [com.apple.coremedia:] <<<< AVError >>>> AVLocalizedErrorWithUnderlyingOSStatus: Returning error (AVFoundationErrorDomain / -11800) status (-12784)
sim-applog.log:1481: [com.apple.xpc:connection] [0x114463440] failed to do a bootstrap look-up: xpc_error=[3: No such process]   [x3 similar]
sim-applog.log:1482: [com.apple.xpc:connection] [0x114463440] invalidated after a failed init   [x3 similar]
sim-applog.log:1613: Last Exception Backtrace:
## smoothness (perf probe)
perf: probe on
perf: image ImageView#7f050005 -> ic_dot.png
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 521 ms (background, from main())
perf: slow draw 144 ms in android.widget.FrameLayout#ffffffff 750x1294
perf: main thread busy 777 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
perf: slow draw 194 ms in android.widget.LinearLayout#ffffffff 686x80
perf: flat views 14, turned real: children 2, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 45671 ms after launch, 2508 ms after main()
perf: stall 1184 ms = app code (taps, posts) 73 ms (inflating 18 ms, 1 layouts), frame pass 0 ms (measure+layout 29 ms), drawing 352 ms (35 views), other 758 ms
perf: 1 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 1184.4 ms, runtime work 0 us avg, 0 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 1184.4 ms, work max 0 us
perf: stall 115 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 115 ms
perf: 1 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 115.7 ms, runtime work 748 us avg, 748 us max | so far 2 s drawing, 4 stalls, 2 over 50 ms, longest 1184.4 ms, work max 748 us
perf: audio session ready in 756 ms (off the main thread)
perf: text input warmed in 238 ms
perf: stall 262 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 262 ms
perf: stall 75 ms = app code (taps, posts) 70 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 4 ms
perf: warmed 13 view classes in 1 ms (background)
perf: warmed fallback fonts in 5914 ms (background), each ms: 2889 2324 35 163 10 28 0 3 1 12 6 6 4 3 6 1 11 0
perf: stall 76 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 76 ms
perf: stall 137 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 137 ms
perf: stall 101 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 101 ms
perf: stall 62 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 62 ms
perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
perf: stall 82 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 82 ms
perf: stall 79 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 79 ms
perf: stall 83 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 83 ms
perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 59 ms
perf: stall 80 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 80 ms
perf: stall 139 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 139 ms
perf: stall 61 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 61 ms
perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 51 ms
perf: main thread busy 750 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
perf: main thread busy 1506 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
perf: stall 1812 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1812 ms
perf: stall 479 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 479 ms
perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
perf: stall 60 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 60 ms
perf: stall 63 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 63 ms
perf: stall 496 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 496 ms
perf: stall 106 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 106 ms
perf: stall 128 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 128 ms
perf: stall 72 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 72 ms
perf: stall 76 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 76 ms
perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
perf: stall 82 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 82 ms
perf: stall 81 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 81 ms
perf: stall 84 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 84 ms
perf: stall 178 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 178 ms
perf: stall 65 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 65 ms
perf: stall 54 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 54 ms
perf: stall 75 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 75 ms
perf: stall 83 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 83 ms
perf: main thread busy 701 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
perf: main thread busy 1458 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
perf: main thread busy 2165 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
perf: stall 2538 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 2538 ms
perf: main thread busy 741 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
perf: main thread busy 8274 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
perf: main thread busy 8979 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
perf: stall 12289 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 12289 ms
perf: stall 61 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 61 ms
perf: stall 128 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 128 ms
perf: stall 170 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 170 ms
perf: stall 95 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 95 ms
perf: touch on android.widget.Button, which has no touch handler
perf: stall 169 ms = app code (taps, posts) 42 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 8 ms (2 views), other 118 ms
perf: tap to frame 72.1 ms (+1)
perf: 1 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 169.5 ms, runtime work 4200 us avg, 4200 us max | so far 3 s drawing, 285 stalls, 44 over 50 ms, longest 1184.4 ms, work max 4200 us
perf: touch on android.widget.Button, which has no touch handler
perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 3 ms (1 views), other 50 ms
perf: tap to frame 27.8 ms (+1)
perf: 1 frames, main thread stalls 4 over 16.7 ms, 1 over 50 ms, longest 53.3 ms, runtime work 527 us avg, 527 us max | so far 4 s drawing, 302 stalls, 45 over 50 ms, longest 1184.4 ms, work max 4200 us
perf: touch on android.widget.Button, which has no touch handler
perf: tap to frame 8.2 ms (+1)
perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.3 ms, runtime work 211 us avg, 211 us max | so far 5 s drawing, 304 stalls, 45 over 50 ms, longest 1184.4 ms, work max 4200 us
perf: touch on android.widget.CheckBox, which has no touch handler
perf: tap redrew nothing in the runtime within 300 ms (Dark card: a native control, or nothing to change)
perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 55 ms
## last lines of the app's output
2026-12-22 13:30:07.700 LabCheck[23495:66745] droid: window focus -> android.app.Activity$1
2026-12-22 13:30:08.297 LabCheck[23495:66745] perf: 14 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 27.1 ms, runtime work 105 us avg, 462 us max | so far 16 s drawing, 441 stalls, 60 over 50 ms, longest 2022.3 ms, work max 4200 us
2026-12-22 13:30:15.670 LabCheck[23495:66745] perf: flat views 60, turned real: children 7, touches 1, fade or turn 0, moving 0, overlap 0, used directly 1
2026-12-22 13:30:15.803 LabCheck[23495:109373] perf: GL frames shown 1, first one (750x1075)
2026-12-22 13:30:15.991 LabCheck[23495:109373] frames: display link gave no tick in 100 ms, render threads use their own timer
2026-12-22 13:30:16.317 LabCheck[23495:66745] perf: 1 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 115.3 ms, runtime work 6462 us avg, 6462 us max | so far 17 s drawing, 444 stalls, 61 over 50 ms, longest 2022.3 ms, work max 6462 us
2026-12-22 13:30:18.049 LabCheck[23495:109373] perf: GL frames shown 10, 4.1 fps since the first (750x1075)
2026-12-22 13:30:21.323 LabCheck[23495:66745] perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 54 us avg, 54 us max | so far 18 s drawing, 445 stalls, 61 over 50 ms, longest 2022.3 ms, work max 6462 us
2026-12-22 13:30:29.218 LabCheck[23495:109373] perf: GL frames shown 100, 7.4 fps since the first (750x1075)
2026-12-22 13:30:57.188 LabCheck[23495:109373] perf: GL frames shown 1000, 24.1 fps since the first (750x1075)
2026-12-22 13:31:01.916 LabCheck[23495:66745] droid: pause lab.droid.check.GlActivity (focus off)
2026-12-22 13:31:01.916 LabCheck[23495:66745] droid: SurfaceView 750x1075 not attached, 1 callbacks: surface not yet
2026-12-22 13:31:01.919 LabCheck[23495:66745] droid: resume lab.droid.check.MainActivity
2026-12-22 13:31:02.071 LabCheck[23495:66745] droid: window focus -> android.app.Activity$1
2026-12-22 13:31:02.415 LabCheck[23495:66745] perf: 10 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 84 us avg, 459 us max | so far 19 s drawing, 447 stalls, 61 over 50 ms, longest 2022.3 ms, work max 6462 us
2026-12-22 13:31:10.527 LabCheck[23495:66745] perf: touch on android.widget.Button, which has no touch handler
2026-12-22 13:31:10.534 LabCheck[23495:66745] droid: pause lab.droid.check.MainActivity (focus off)
2026-12-22 13:31:10.544 LabCheck[23495:66745] droid: resume lab.droid.check.TypingActivity
2026-12-22 13:31:10.564 LabCheck[23495:66745] perf: flat views 67, turned real: children 8, touches 1, fade or turn 0, moving 0, overlap 0, used directly 1
2026-12-22 13:31:10.564 LabCheck[23495:66745] perf: tap to frame 35.0 ms (Typing)
2026-12-22 13:31:10.703 LabCheck[23495:66745] droid: window focus -> android.app.Activity$1
2026-12-22 13:31:11.444 LabCheck[23495:66745] perf: 10 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 31.1 ms, runtime work 109 us avg, 615 us max | so far 20 s drawing, 451 stalls, 61 over 50 ms, longest 2022.3 ms, work max 6462 us
2026-12-22 13:31:20.390 LabCheck[23495:66745] perf: touch on android.widget.Button, which has no touch handler
2026-12-22 13:31:20.473 LabCheck[23495:66745] perf: keyboard focus took 69 ms
2026-12-22 13:31:20.579 LabCheck[23495:66745] droid: content frame 0,20 375x431 of 375x667 points
2026-12-22 13:31:20.695 LabCheck[23495:66745] perf: tap redrew nothing in the runtime within 300 ms (Open terminal: a native control, or nothing to change)
2026-12-22 13:31:38.761 LabCheck[23495:66844] perf: main thread busy 773 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
2026-12-22 13:31:43.878 LabCheck[23495:66844] perf: main thread busy 2761 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:113
2026-12-22 13:31:44.947 LabCheck[23495:66745] perf: 3 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 43.9 ms, runtime work 95 us avg, 108 us max | so far 21 s drawing, 461 stalls, 66 over 50 ms, longest 2022.3 ms, work max 6462 us
2026-12-22 13:31:56.586 LabCheck[23495:66745] perf: touch on android.widget.Button, which has no touch handler
2026-12-22 13:31:56.643 LabCheck[23495:66745] droid: content frame 0,20 375x647 of 375x667 points
2026-12-22 13:31:56.708 LabCheck[23495:66745] perf: keyboard focus took 63 ms
2026-12-22 13:31:56.897 LabCheck[23495:66745] perf: tap redrew nothing in the runtime within 300 ms (Open search: a native control, or nothing to change)
2026-12-22 13:31:57.064 LabCheck[23495:66745] droid: content frame 0,20 375x431 of 375x667 points
2026-12-22 13:32:01.072 LabCheck[23495:66745] perf: 1 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 64.3 ms, runtime work 264 us avg, 264 us max | so far 22 s drawing, 468 stalls, 70 over 50 ms, longest 2022.3 ms, work max 6462 us
2026-12-22 13:32:04.078 LabCheck[23495:66745] perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.0 ms, runtime work 243 us avg, 243 us max | so far 23 s drawing, 469 stalls, 70 over 50 ms, longest 2022.3 ms, work max 6462 us
2026-12-22 13:32:06.081 LabCheck[23495:66745] perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.0 ms, runtime work 240 us avg, 240 us max | so far 24 s drawing, 470 stalls, 70 over 50 ms, longest 2022.3 ms, work max 6462 us
2026-12-22 13:32:10.085 LabCheck[23495:66745] perf: 2 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 32.4 ms, runtime work 379 us avg, 520 us max | so far 25 s drawing, 472 stalls, 70 over 50 ms, longest 2022.3 ms, work max 6462 us
2026-12-22 13:32:11.751 LabCheck[23495:66745] droid: content frame 0,20 375x647 of 375x667 points
2026-12-22 13:32:12.259 LabCheck[23495:66745] perf: 1 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 329.3 ms, runtime work 240 us avg, 240 us max | so far 26 s drawing, 474 stalls, 72 over 50 ms, longest 2022.3 ms, work max 6462 us
## app's system log (last lines, full in sim-applog.log)
2026-12-22 13:34:48.059 E  LabCheck[23495:1054c] [com.apple.coreaudio:AMCP]  44039          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 13:34:48.233 E  LabCheck[23495:1054c] [com.apple.coreaudio:AMCP]  44039          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 13:34:48.241 E  LabCheck[23495:1054c] [com.apple.coreaudio:AMCP]  44039          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 13:34:48.468 E  LabCheck[23495:1054c] [com.apple.coreaudio:AMCP]  44039          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 13:34:51.112 E  LabCheck[23495:1054c] [com.apple.coreaudio:AMCP]  44039          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 13:34:51.166 E  LabCheck[23495:1054c] [com.apple.coreaudio:AMCP]  44039          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 13:35:04.160 E  LabCheck[23495:1054c] [com.apple.coreaudio:AMCP]  44039          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 13:35:04.189 E  LabCheck[23495:1054c] [com.apple.coreaudio:AMCP]  44039          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 13:35:04.245 E  LabCheck[23495:1054c] [com.apple.coreaudio:AMCP]  44039          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 13:35:05.876 E  LabCheck[23495:1054c] [com.apple.coreaudio:AMCP]  44039          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 13:35:13.628 E  LabCheck[23495:1054c] [com.apple.coreaudio:AMCP]  44039          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 13:35:14.230 E  LabCheck[23495:1054c] [com.apple.coreaudio:AMCP]  44039          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 13:35:14.361 E  LabCheck[23495:1054c] [com.apple.coreaudio:AMCP]  44039          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 13:35:16.133 E  LabCheck[23495:1054c] [com.apple.coreaudio:AMCP]  44039          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 13:35:16.193 E  LabCheck[23495:1054c] [com.apple.coreaudio:AMCP]  44039          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 13:35:16.544 E  LabCheck[23495:1054c] [com.apple.coreaudio:AMCP]  44039          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 13:35:16.666 E  LabCheck[23495:1054c] [com.apple.coreaudio:AMCP]  44039          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 13:35:25.074 E  LabCheck[23495:1054c] [com.apple.coreaudio:AMCP]  44039          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 13:35:25.207 E  LabCheck[23495:1054c] [com.apple.coreaudio:AMCP]  44039          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 13:35:49.148 E  LabCheck[23495:1054c] [com.apple.coreaudio:AMCP]  44039          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 13:35:49.408 E  LabCheck[23495:1054c] [com.apple.coreaudio:AMCP]  44039          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 13:35:49.448 E  LabCheck[23495:1054c] [com.apple.coreaudio:AMCP]  44039          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 13:35:49.475 E  LabCheck[23495:1054c] [com.apple.coreaudio:AMCP]  44039          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 13:35:49.814 E  LabCheck[23495:1054c] [com.apple.coreaudio:AMCP]  44039          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 13:35:52.612 E  LabCheck[23495:1054c] [com.apple.coreaudio:AMCP]  44039          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
## where the time went
+0s start
+8s signed
+270s booted, home screen up
+351s installed
+396s launched
+530s watched 30s
+530s input tool ready
+1056s steps done
+1259s recording turned into GIF and contact sheet
+1281s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+3s] AXe ready: v2.3.0-dirty
[+18s] Pillow ready
[+40s] frames.swift compiled
[+40s] all ready
