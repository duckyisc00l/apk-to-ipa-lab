SUMMARY: PASS. launched, still running, crash reports 0, steps 16 ok / 0 failed, expects 12 passed / 0 failed

app: com.duckyisc00l.labcheck (LabCheck)
simulator: iPhone SE 8D5449CF-92D0-4211-A0C8-55CFF17BD35E
Mach-O 64-bit executable x86_64
com.duckyisc00l.labcheck: 14385
launched (try 1)
## input steps
input tool: axe v2.2.0-dirty
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot start
expect "Translated from Android": PASS
expect "Count: 0": PASS
tapon "+1"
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
tapon "Open list" (at 66 685)
expect "Banana": PASS
shot list
tapon "Banana"
expect "Picked: Banana": PASS
tapon "Draw dots" (at 303 685)
tap 50% 60%
shot draw
swipe 3,300 -> 250,300
expect "Picked: Banana": PASS
shot back
swipe 50%,80% -> 50%,25%
shot scrolled
tapon "Notes" (at 187 627)
expect "First note from SQLite": PASS
expect "1 note, version 2": PASS
tapon "New note"
type "Milk and bread"
tapon "Add note" (at 187 164)
expect "Milk and bread": PASS
expect "2 notes, version 2": PASS
shot notes
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-applog.log:36: [com.apple.os_debug_log:] assertion failed: 24G830 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:173: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:174: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:208: [com.apple.avfaudio:avae]      AVAudioIONodeImpl.mm:235   Engine@0x600003743780: associating with audio session (0x0), error -10879
sim-applog.log:219: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1433  Could not load preset file, invalid model/product name!
sim-applog.log:272: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/MY will willChange AVPlayer.currentItem
sim-applog.log:273: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/MY did willChange AVPlayer.currentItem
sim-applog.log:275: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/MY setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:276: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/MY will didChange AVPlayer.currentItem
sim-applog.log:277: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/MY did didChange AVPlayer.currentItem
sim-applog.log:305: [com.apple.coremedia:] <<<< AVError >>>> AVLocalizedErrorWithUnderlyingOSStatus: Returning error (AVFoundationErrorDomain / -11800) status (-12784)
sim-applog.log:987: [com.apple.xpc:connection] [0x105c77760] failed to do a bootstrap look-up: xpc_error=[3: No such process]
sim-applog.log:988: [com.apple.xpc:connection] [0x105c77760] invalidated after a failed init
sim-applog.log:997: Last Exception Backtrace:
sim-applog.log:1137: [com.apple.DataDeliveryServices:Query] Error for queryMetaDataSync: 2   [x3 similar]
## smoothness (perf probe)
perf: probe on
perf: image ImageView#7f050005 -> ic_dot.png
perf: native text field made in 193 ms
perf: first frame 9869 ms after launch, 1175 ms after main()
perf: 1 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 45.5 ms, runtime work 4678 us avg, 4678 us max | so far 1 s drawing, 3 stalls, 0 over 50 ms, longest 45.5 ms, work max 4678 us
perf: warmed 13 view classes in 0 ms (background)
perf: stall 186 ms = app code (taps, posts) 182 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 4 ms
perf: warmed fallback fonts in 885 ms (background), each ms: 433 235 61 39 7 25 0 1 1 56 5 9 4 2 0 0 0 0
perf: main thread busy 760 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:73
perf: main thread busy 3845 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:73
perf: main thread busy 13805 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:73
perf: main thread busy 14550 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:73
perf: main thread busy 15261 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:73
perf: main thread busy 15982 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:73
perf: stall 16499 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 16499 ms
perf: stall 651 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 651 ms
perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
perf: stall 85 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 85 ms
perf: main thread busy 757 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:73
perf: stall 3405 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 3405 ms
perf: stall 67 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 67 ms
perf: main thread busy 756 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:73
perf: main thread busy 1482 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:73
perf: main thread busy 2564 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:73
perf: stall 2585 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 2585 ms
perf: tap to frame 12.9 ms (+1)
perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 38.4 ms, runtime work 285 us avg, 285 us max | so far 2 s drawing, 47 stalls, 8 over 50 ms, longest 45.5 ms, work max 4678 us
perf: stall 60 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 60 ms
perf: tap to frame 3.2 ms (+1)
perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.3 ms, runtime work 329 us avg, 329 us max | so far 3 s drawing, 53 stalls, 9 over 50 ms, longest 45.5 ms, work max 4678 us
perf: tap to frame 6.9 ms (+1)
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 129 us avg, 129 us max | so far 4 s drawing, 53 stalls, 9 over 50 ms, longest 45.5 ms, work max 4678 us
perf: tap redrew nothing in the runtime within 300 ms (Dark card: a native control, or nothing to change)
perf: stall 110 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 110 ms
perf: tap to frame 25.1 ms (Reset)
perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 24.1 ms, runtime work 820 us avg, 820 us max | so far 5 s drawing, 55 stalls, 10 over 50 ms, longest 45.5 ms, work max 4678 us
perf: stall 64 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 64 ms
perf: stall 63 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 63 ms
perf: tap to frame 8.5 ms (OK)
perf: stall 78 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 78 ms
perf: 1 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 78.0 ms, runtime work 148 us avg, 148 us max | so far 6 s drawing, 62 stalls, 13 over 50 ms, longest 78.0 ms, work max 4678 us
perf: stall 151 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 151 ms
perf: tap to frame 87.9 ms (Open list)
perf: stall 64 ms = app code (taps, posts) 1 ms (inflating 0 ms, 0 layouts), frame pass 1 ms (measure+layout 1 ms), drawing 1 ms (17 views), other 59 ms
perf: 1 frames, main thread stalls 4 over 16.7 ms, 1 over 50 ms, longest 64.5 ms, runtime work 1748 us avg, 1748 us max | so far 7 s drawing, 75 stalls, 15 over 50 ms, longest 78.0 ms, work max 4678 us
perf: stall 86 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 86 ms
perf: stall 77 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 77 ms
perf: stall 62 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 62 ms
perf: stall 54 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 54 ms
perf: stall 143 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 143 ms
perf: stall 102 ms = app code (taps, posts) 98 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (2 views), other 4 ms
perf: tap to frame 105.2 ms (Banana)
perf: 1 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 102.7 ms, runtime work 485 us avg, 485 us max | so far 8 s drawing, 104 stalls, 21 over 50 ms, longest 102.7 ms, work max 4678 us
perf: tap to frame 14.6 ms (Draw dots)
perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 29.3 ms, runtime work 835 us avg, 835 us max | so far 9 s drawing, 107 stalls, 21 over 50 ms, longest 102.7 ms, work max 4678 us
perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
perf: stall 54 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 54 ms
perf: 1 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 22.8 ms, runtime work 36 us avg, 36 us max | so far 10 s drawing, 117 stalls, 22 over 50 ms, longest 102.7 ms, work max 4678 us
perf: stall 63 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 63 ms
perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
perf: stall 337 ms = app code (taps, posts) 178 ms (inflating 4 ms, 2 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 23 ms (17 views), other 135 ms
perf: tap to frame 293.9 ms (Notes)
perf: 1 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 33.5 ms, runtime work 3184 us avg, 3184 us max | so far 11 s drawing, 143 stalls, 25 over 50 ms, longest 102.7 ms, work max 4678 us
perf: main thread busy 747 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:73
perf: main thread busy 1458 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:73
perf: main thread busy 2163 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:73
perf: main thread busy 2872 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:73
perf: main thread busy 3590 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:73
perf: stall 3689 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 3689 ms
perf: stall 601 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 2 ms), drawing 0 ms (5 views), other 600 ms
perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
perf: stall 79 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 79 ms
perf: stall 299 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 2 ms), drawing 0 ms (5 views), other 299 ms
perf: stall 169 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 168 ms
perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
perf: stall 95 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 95 ms
perf: stall 210 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 209 ms
perf: stall 129 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 128 ms
perf: 5 frames, main thread stalls 8 over 16.7 ms, 6 over 50 ms, longest 299.9 ms, runtime work 219 us avg, 269 us max | so far 12 s drawing, 172 stalls, 35 over 50 ms, longest 299.9 ms, work max 4678 us
perf: 3 frames, main thread stalls 7 over 16.7 ms, 0 over 50 ms, longest 39.6 ms, runtime work 394 us avg, 725 us max | so far 13 s drawing, 179 stalls, 35 over 50 ms, longest 299.9 ms, work max 4678 us
## last lines of the app's output
2026-12-09 19:00:44.264 LabCheck[14385:45993] perf: main thread busy 1458 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:73
2026-12-09 19:00:44.969 LabCheck[14385:45993] perf: main thread busy 2163 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:73
2026-12-09 19:00:45.678 LabCheck[14385:45993] perf: main thread busy 2872 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:73
2026-12-09 19:00:46.403 LabCheck[14385:45993] perf: main thread busy 3590 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:73
2026-12-09 19:00:46.494 LabCheck[14385:45932] perf: stall 3689 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 3689 ms
2026-12-09 19:00:47.095 LabCheck[14385:45932] perf: stall 601 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 2 ms), drawing 0 ms (5 views), other 600 ms
2026-12-09 19:00:47.258 LabCheck[14385:45932] perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
2026-12-09 19:00:50.554 LabCheck[14385:45932] perf: stall 79 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 79 ms
2026-12-09 19:00:50.854 LabCheck[14385:45932] perf: stall 299 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 2 ms), drawing 0 ms (5 views), other 299 ms
2026-12-09 19:00:51.023 LabCheck[14385:45932] perf: stall 169 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 168 ms
2026-12-09 19:00:51.073 LabCheck[14385:45932] perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
2026-12-09 19:00:51.193 LabCheck[14385:45932] perf: stall 95 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 95 ms
2026-12-09 19:00:51.404 LabCheck[14385:45932] perf: stall 210 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 209 ms
2026-12-09 19:00:51.532 LabCheck[14385:45932] perf: stall 129 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 128 ms
2026-12-09 19:00:51.559 LabCheck[14385:45932] perf: 5 frames, main thread stalls 8 over 16.7 ms, 6 over 50 ms, longest 299.9 ms, runtime work 219 us avg, 269 us max | so far 12 s drawing, 172 stalls, 35 over 50 ms, longest 299.9 ms, work max 4678 us
2026-12-09 19:00:52.563 LabCheck[14385:45932] perf: 3 frames, main thread stalls 7 over 16.7 ms, 0 over 50 ms, longest 39.6 ms, runtime work 394 us avg, 725 us max | so far 13 s drawing, 179 stalls, 35 over 50 ms, longest 299.9 ms, work max 4678 us
2026-12-09 19:00:57.948 LabCheck[14385:45932] perf: stall 67 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 67 ms
2026-12-09 19:01:04.039 LabCheck[14385:45932] perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 55 ms
2026-12-09 19:01:04.541 LabCheck[14385:45932] perf: stall 62 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 62 ms
2026-12-09 19:01:05.630 LabCheck[14385:45932] perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
2026-12-09 19:01:06.646 LabCheck[14385:45932] perf: stall 68 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 68 ms
2026-12-09 19:01:06.982 LabCheck[14385:45932] perf: stall 54 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 54 ms
2026-12-09 19:01:11.290 LabCheck[14385:45932] perf: stall 63 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 63 ms
2026-12-09 19:01:19.493 LabCheck[14385:45932] perf: stall 68 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 68 ms
2026-12-09 19:01:27.902 LabCheck[14385:45932] perf: stall 112 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 112 ms
2026-12-09 19:01:29.613 LabCheck[14385:45932] perf: stall 64 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 64 ms
2026-12-09 19:01:29.739 LabCheck[14385:45932] perf: stall 92 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 92 ms
2026-12-09 19:01:29.756 LabCheck[14385:45932] perf: stall 82 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 82 ms
2026-12-09 19:01:29.837 LabCheck[14385:45932] perf: stall 88 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 88 ms
2026-12-09 19:02:53.104 LabCheck[14385:45932] perf: stall 100 ms = app code (taps, posts) 74 ms (inflating 1 ms, 2 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 5 ms (12 views), other 19 ms
2026-12-09 19:02:53.211 LabCheck[14385:45932] perf: tap to frame 197.9 ms (Add note)
2026-12-09 19:02:53.211 LabCheck[14385:45932] perf: stall 106 ms = app code (taps, posts) 1 ms (inflating 0 ms, 0 layouts), frame pass 1 ms (measure+layout 1 ms), drawing 0 ms (9 views), other 103 ms
2026-12-09 19:02:53.975 LabCheck[14385:45932] perf: 1 frames, main thread stalls 3 over 16.7 ms, 2 over 50 ms, longest 106.3 ms, runtime work 1159 us avg, 1159 us max | so far 14 s drawing, 287 stalls, 50 over 50 ms, longest 299.9 ms, work max 4678 us
2026-12-09 19:03:50.254 LabCheck[14385:45932] perf: stall 103 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 103 ms
2026-12-09 19:03:50.328 LabCheck[14385:45932] perf: stall 74 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 74 ms
2026-12-09 19:03:54.146 LabCheck[14385:45932] perf: stall 61 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 61 ms
2026-12-09 19:04:08.182 LabCheck[14385:45932] perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
2026-12-09 19:04:08.457 LabCheck[14385:45932] perf: stall 110 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 110 ms
2026-12-09 19:04:28.072 LabCheck[14385:45932] perf: stall 60 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 60 ms
2026-12-09 19:04:28.359 LabCheck[14385:45932] perf: stall 82 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 82 ms
## app's system log (last lines, full in sim-applog.log)
2026-12-09 19:03:32.212 E  LabCheck[14385:b3d5] [com.apple.coreaudio:AMCP]  86019          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:03:38.221 E  LabCheck[14385:b3d5] [com.apple.coreaudio:AMCP]  86019          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:03:39.376 E  LabCheck[14385:b3d5] [com.apple.coreaudio:AMCP]  86019          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:03:39.377 E  LabCheck[14385:b3d5] [com.apple.coreaudio:AMCP]  86019          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:03:39.377 E  LabCheck[14385:b3d5] [com.apple.coreaudio:AMCP]  86019          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:03:39.835 E  LabCheck[14385:b3d5] [com.apple.coreaudio:AMCP]  86019          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:03:46.767 E  LabCheck[14385:b3d5] [com.apple.coreaudio:AMCP]  86019          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:03:50.176 Df LabCheck[14385:b36c] perf: stall 103 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 103 ms
2026-12-09 19:03:50.178 E  LabCheck[14385:b3d5] [com.apple.coreaudio:AMCP]  86019          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:03:50.250 Df LabCheck[14385:b36c] perf: stall 74 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 74 ms
2026-12-09 19:03:53.480 E  LabCheck[14385:b3d5] [com.apple.coreaudio:AMCP]  86019          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:03:54.068 Df LabCheck[14385:b36c] perf: stall 61 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 61 ms
2026-12-09 19:03:54.071 E  LabCheck[14385:b3d5] [com.apple.coreaudio:AMCP]  86019          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:04:01.293 E  LabCheck[14385:b3d5] [com.apple.coreaudio:AMCP]  86019          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:04:06.185 E  LabCheck[14385:b3d5] [com.apple.coreaudio:AMCP]  86019          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:04:06.243 E  LabCheck[14385:b3d5] [com.apple.coreaudio:AMCP]  86019          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:04:08.105 Df LabCheck[14385:b36c] perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
2026-12-09 19:04:08.380 Df LabCheck[14385:b36c] perf: stall 110 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 110 ms
2026-12-09 19:04:24.919 E  LabCheck[14385:b3d5] [com.apple.coreaudio:AMCP]  86019          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:04:27.596 E  LabCheck[14385:b3d5] [com.apple.coreaudio:AMCP]  86019          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:04:27.783 E  LabCheck[14385:b3d5] [com.apple.coreaudio:AMCP]  86019          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:04:27.993 Df LabCheck[14385:b36c] perf: stall 60 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 60 ms
2026-12-09 19:04:28.033 E  LabCheck[14385:b3d5] [com.apple.coreaudio:AMCP]  86019          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-09 19:04:28.274 Df LabCheck[14385:b36c] perf: stall 82 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 82 ms
2026-12-09 19:04:28.397 E  LabCheck[14385:b3d5] [com.apple.coreaudio:AMCP]  86019          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
## where the time went
+0s start
+63s signed
+475s booted, home screen up
+527s installed
+540s launched
+613s watched 30s
+613s input tool ready
+995s steps done
+1142s recording turned into GIF and contact sheet
+1160s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+3s] AXe ready: v2.2.0-dirty
[+17s] Pillow ready
[+47s] frames.swift compiled
[+47s] all ready
