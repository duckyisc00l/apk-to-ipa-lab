SUMMARY: PASS. launched, still running, crash reports 0, steps 26 ok / 0 failed, expects 16 passed / 0 failed

app: com.duckyisc00l.labcheck (LabCheck)
simulator: iPhone SE E72ADCE3-924A-4B15-95BB-653A8DB412F5
Mach-O 64-bit executable x86_64
com.duckyisc00l.labcheck: 35277
launched (try 1)
## input steps
input tool: axe v2.4.1-dirty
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
type "Milk and bread"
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
fps: median 6, p10 3, best 33 over 74 seconds of motion (907 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-applog.log:29: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:125: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:126: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:196: [com.apple.avfaudio:avae]      AVAudioIONodeImpl.mm:235   Engine@0x60000370a7c0: associating with audio session (0x0), error -10879
sim-applog.log:237: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1433  Could not load preset file, invalid model/product name!
sim-applog.log:290: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/NC will willChange AVPlayer.currentItem
sim-applog.log:291: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/NC did willChange AVPlayer.currentItem
sim-applog.log:293: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/NC setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:294: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/NC will didChange AVPlayer.currentItem
sim-applog.log:295: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/NC did didChange AVPlayer.currentItem
sim-applog.log:324: [com.apple.coremedia:] <<<< AVError >>>> AVLocalizedErrorWithUnderlyingOSStatus: Returning error (AVFoundationErrorDomain / -11800) status (-12784)
sim-applog.log:1250: [com.apple.xpc:connection] [0x11086c8b0] failed to do a bootstrap look-up: xpc_error=[3: No such process]   [x3 similar]
sim-applog.log:1251: [com.apple.xpc:connection] [0x11086c8b0] invalidated after a failed init   [x3 similar]
sim-applog.log:1409: Last Exception Backtrace:
## smoothness (perf probe)
perf: before main(): launch command to process start 5 s, process start to main() 2.8 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image ImageView#7f050005 -> ic_dot.png
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 170 ms (background, from main())
perf: slow draw 130 ms in android.widget.LinearLayout#ffffffff 686x80
perf: flat views 14, turned real: children 2, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 8855 ms after launch, 1118 ms after main()
perf: startup (ms after main): app delegate 190, didFinishLaunching 238, native libraries 326, droid start 605, Application made 606, providers 606, Application.onCreate 619, window 641, MainActivity resumed 876, MainActivity.onCreate 882, first frame 1118
perf: stall 405 ms = app code (taps, posts) 202 ms (inflating 67 ms, 1 layouts), frame pass 0 ms (measure+layout 21 ms), drawing 168 ms (35 views), other 34 ms
perf:   by view class (own ms x calls): TextView 23 ms (measure 19.1 x20, layout 0.0 x9, create 1.9 x5, attach 1.9 x5); LinearLayout 14 ms (measure 0.1 x14, layout 0.6 x7, create 3.5 x4, attach 10.4 x4); Button 6 ms (measure 0.5 x20, layout 0.0 x8, create 2.0 x8, attach 3.7 x8); RadioButton 3 ms (measure 0.1 x6, layout 0.0 x3, create 0.5 x3, attach 3.0 x3); Spinner 3 ms (measure 0.0 x2, layout 0.0 x1, create 3.0 x1, attach 0.0 x1); ImageView 2 ms (measure 0.0 x2, layout 0.0 x1, create 0.8 x1, attach 1.4 x1); SeekBar 1 ms (measure 0.0 x2, layout 0.0 x1, create 1.3 x1, attach 0.5 x1); EditText 1 ms (measure 0.1 x2, layout 0.0 x1, create 0.6 x1, attach 0.3 x1)
perf: audio session ready in 396 ms (off the main thread)
perf: 33 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 405.6 ms, runtime work 117 us avg, 472 us max | so far 1 s drawing, 3 stalls, 1 over 50 ms, longest 405.6 ms, work max 472 us
perf: warmed 13 view classes in 1 ms (background)
perf: stall 66 ms = app code (taps, posts) 63 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 2 ms
perf: 7 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 66.0 ms, runtime work 183 us avg, 644 us max | so far 2 s drawing, 4 stalls, 2 over 50 ms, longest 405.6 ms, work max 644 us
perf: stall 187 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 187 ms
perf: text input warmed in 28 ms
perf: warmed fallback fonts in 5165 ms (background), each ms: 4348 175 37 32 80 32 0 3 1 11 5 4 4 8 26 0 10 0
perf: startup at 15 s (ms after main): app delegate 190, didFinishLaunching 238, native libraries 326, droid start 605, Application made 606, providers 606, Application.onCreate 619, window 641, MainActivity resumed 876, MainActivity.onCreate 882, text input warmed 5677
perf: stall 73 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 73 ms
perf: main thread busy 770 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:119
perf: main thread busy 2955 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:119
perf: main thread busy 3948 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:119
perf: main thread busy 4734 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:119
perf: main thread busy 5496 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:119
perf: stall 5809 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 5809 ms
perf: stall 186 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 186 ms
perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
perf: stall 170 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 170 ms
perf: stall 62 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 62 ms
perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 51 ms
perf: main thread busy 754 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:119
perf: main thread busy 2614 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:119
perf: stall 4643 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 4643 ms
perf: main thread busy 753 ms, at: Posix.access < LabBlockGuardOs.access:57 < BlockGuardOs.access < File.doAccess:283 < File.exists:363 < Runtime.getHandle:267 < Runtime.loadLibrary:195 < Bro.bind:60 < Health.<clinit>:27 < INode.began:545 < INode.began:523 < INode$Paint.touchesBegan:737 < INode$Paint.$cb$touchesBegan$withEvent$ < UIApplication.main < UIApplication.main:442 < Main.main:119
perf: main thread busy 1818 ms, at: Posix.access < LabBlockGuardOs.access:57 < BlockGuardOs.access < File.doAccess:283 < File.exists:363 < Runtime.getHandle:267 < Runtime.loadLibrary:195 < Bro.bind:60 < Health.<clinit>:27 < INode.began:545 < INode.began:523 < INode$Paint.touchesBegan:737 < INode$Paint.$cb$touchesBegan$withEvent$ < UIApplication.main < UIApplication.main:442 < Main.main:119
perf: main thread busy 2573 ms, at: Posix.access < LabBlockGuardOs.access:57 < BlockGuardOs.access < File.doAccess:283 < File.exists:363 < Runtime.getHandle:267 < Runtime.loadLibrary:195 < Bro.bind:60 < Health.<clinit>:27 < INode.began:545 < INode.began:523 < INode$Paint.touchesBegan:737 < INode$Paint.$cb$touchesBegan$withEvent$ < UIApplication.main < UIApplication.main:442 < Main.main:119
perf: touch on android.widget.Button, which has no touch handler
perf: stall 3801 ms = app code (taps, posts) 9 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (2 views), other 3791 ms
perf: touch on android.widget.Button, which has no touch handler
perf: touch on android.widget.Button, which has no touch handler
perf: tap to frame 8.1 ms (+1)
perf: 2 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.8 ms, runtime work 256 us avg, 323 us max | so far 3 s drawing, 33 stalls, 12 over 50 ms, longest 405.6 ms, work max 644 us
perf: touch on android.widget.CheckBox, which has no touch handler
perf: tap redrew nothing in the runtime within 300 ms (Dark card: a native control, or nothing to change)
perf: touch on android.widget.Button, which has no touch handler
perf: flat views 16, turned real: children 3, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
perf: tap to frame 40.5 ms (Reset)
perf: 1 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 28.4 ms, runtime work 1026 us avg, 1026 us max | so far 4 s drawing, 37 stalls, 12 over 50 ms, longest 405.6 ms, work max 1026 us
perf: touch on android.widget.Button, which has no touch handler
perf: tap to frame 8.6 ms (OK)
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 352 us avg, 352 us max | so far 5 s drawing, 37 stalls, 12 over 50 ms, longest 405.6 ms, work max 1026 us
perf: touch on android.widget.RadioButton, which has no touch handler
perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
perf: stall 76 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 76 ms
perf: touch on android.widget.Button, which has no touch handler
perf: tap to frame 30.2 ms (Open list)
perf: flat views 29, turned real: children 4, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 10 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 32.0 ms, runtime work 95 us avg, 405 us max | so far 6 s drawing, 57 stalls, 14 over 50 ms, longest 405.6 ms, work max 1026 us
perf: stall 89 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 89 ms
perf: stall 78 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 78 ms
perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
perf: touch on android.widget.FrameLayout, which has no touch handler
perf: tap to frame 6.1 ms (Banana)
perf: 10 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.0 ms, runtime work 143 us avg, 544 us max | so far 7 s drawing, 76 stalls, 17 over 50 ms, longest 405.6 ms, work max 1026 us
perf: touch on android.widget.Button, which has no touch handler
perf: tap to frame 186.8 ms (Draw dots)
perf: stall 154 ms = app code (taps, posts) 117 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 2 ms), drawing 13 ms (9 views), other 24 ms
perf: flat views 35, turned real: children 5, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 8 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 154.9 ms, runtime work 251 us avg, 1110 us max | so far 8 s drawing, 87 stalls, 18 over 50 ms, longest 405.6 ms, work max 1110 us
perf: touch on lab.droid.check.DrawActivity$DotView, which took it
perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
perf: tap redrew nothing in the runtime within 300 ms (‹: a native control, or nothing to change)
perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 59 ms
perf: touch on lab.droid.check.DrawActivity$DotView, which took it
perf: 10 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 105 us avg, 430 us max | so far 9 s drawing, 105 stalls, 21 over 50 ms, longest 405.6 ms, work max 1110 us
perf: touch on android.widget.Button, which has no touch handler
perf: touch on android.widget.Button, which has no touch handler
perf: main thread busy 796 ms, at: Posix.access < LabBlockGuardOs.access:57 < BlockGuardOs.access < File.doAccess:283 < File.exists:363 < Runtime.getHandle:267 < Runtime.loadLibrary:195 < Bro.bind:60 < NativeSql.<clinit>:18 < IosBackend.sql:242 < SQLiteDatabase.sql:49 < SQLiteDatabase.open:54 < SQLiteDatabase.openDatabase:60 < SQLiteOpenHelper.getDatabaseLocked:52 < SQLiteOpenHelper.getReadableDatabase:37 < NotesActivity.onCreate < Activity.performCreate:104 < Droid$13.run:312 < Droid.guard:467 < Droid.create:296 < Droid$12.run:290 < IosBackend.guard:175 < IosBackend$5.run:100 < RunnableAsObjCBlockMarshaler.invoked:136 < UIApplication.main < UIApplication.main:442 < Main.main:119
## last lines of the app's output
2026-12-29 21:28:31.760 LabCheck[35277:95593] perf: 10 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 91 us avg, 388 us max | so far 17 s drawing, 182 stalls, 36 over 50 ms, longest 2339.0 ms, work max 12907 us
2026-12-29 21:28:47.496 LabCheck[35277:95593] perf: touch on android.widget.Button, which has no touch handler
2026-12-29 21:28:47.610 LabCheck[35277:95593] droid: pause lab.droid.check.MainActivity (focus off)
2026-12-29 21:28:47.615 LabCheck[35277:95593] droid: resume lab.droid.check.TypingActivity
2026-12-29 21:28:47.636 LabCheck[35277:95593] perf: flat views 67, turned real: children 8, touches 1, fade or turn 0, moving 0, overlap 0, used directly 1
2026-12-29 21:28:47.637 LabCheck[35277:95593] perf: tap to frame 27.4 ms (Typing)
2026-12-29 21:28:47.771 LabCheck[35277:95593] droid: window focus -> android.app.Activity$1
2026-12-29 21:28:47.792 LabCheck[35277:95593] perf: 10 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 29.6 ms, runtime work 102 us avg, 512 us max | so far 18 s drawing, 186 stalls, 36 over 50 ms, longest 2339.0 ms, work max 12907 us
2026-12-29 21:28:56.346 LabCheck[35277:95593] perf: touch on android.widget.Button, which has no touch handler
2026-12-29 21:28:57.880 LabCheck[35277:95841] perf: main thread busy 731 ms, at: $M.boolean_objc_msgSendSuper < $M.boolean_objc_msgSend_instance:244 < UIResponder.becomeFirstResponder < IosBackend.startTextInput:206 < TextInput.start:64 < TextInput.show:38 < InputMethodManager.showSoftInput:8 < TypingActivity$1.onClick < View$17.run:741 < Droid.guard:467 < View.performClick:741 < View$14.run:241 < IosBackend.guard:175 < INode.ended0:640 < INode.ended:624 < INode$Paint.touchesEnded:739 < INode$Paint.$cb$touchesEnded$withEvent$ < UIApplication.main < UIApplication.main:442 < Main.main:119
2026-12-29 21:28:57.928 LabCheck[35277:95593] perf: keyboard focus took 1489 ms
2026-12-29 21:28:57.931 LabCheck[35277:95593] perf: tap redrew nothing in the runtime within 300 ms (Open terminal: a native control, or nothing to change)
2026-12-29 21:28:57.932 LabCheck[35277:95593] perf: stall 1506 ms = app code (taps, posts) 1499 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 5 ms
2026-12-29 21:28:58.003 LabCheck[35277:95593] droid: content frame 0,20 375x431 of 375x667 points
2026-12-29 21:28:58.048 LabCheck[35277:95593] perf: stall 109 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (5 views), other 108 ms
2026-12-29 21:29:15.249 LabCheck[35277:95593] perf: stall 573 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 573 ms
2026-12-29 21:29:15.336 LabCheck[35277:95593] perf: stall 87 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 87 ms
2026-12-29 21:29:16.251 LabCheck[35277:95593] perf: 1 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 87.1 ms, runtime work 153 us avg, 153 us max | so far 19 s drawing, 196 stalls, 40 over 50 ms, longest 2339.0 ms, work max 12907 us
2026-12-29 21:29:18.257 LabCheck[35277:95593] perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.0 ms, runtime work 233 us avg, 233 us max | so far 20 s drawing, 197 stalls, 40 over 50 ms, longest 2339.0 ms, work max 12907 us
2026-12-29 21:29:19.260 LabCheck[35277:95593] perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.4 ms, runtime work 169 us avg, 169 us max | so far 21 s drawing, 197 stalls, 40 over 50 ms, longest 2339.0 ms, work max 12907 us
2026-12-29 21:29:33.010 LabCheck[35277:95593] perf: touch on android.widget.Button, which has no touch handler
2026-12-29 21:29:33.101 LabCheck[35277:95593] droid: content frame 0,20 375x647 of 375x667 points
2026-12-29 21:29:33.164 LabCheck[35277:95593] perf: keyboard focus took 60 ms
2026-12-29 21:29:33.204 LabCheck[35277:95593] perf: stall 154 ms = app code (taps, posts) 112 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 1 ms (6 views), other 41 ms
2026-12-29 21:29:33.352 LabCheck[35277:95593] perf: tap redrew nothing in the runtime within 300 ms (Open search: a native control, or nothing to change)
2026-12-29 21:29:33.479 LabCheck[35277:95593] droid: content frame 0,20 375x431 of 375x667 points
2026-12-29 21:29:33.481 LabCheck[35277:95593] perf: stall 65 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 0 ms (0 views), other 65 ms
2026-12-29 21:29:38.308 LabCheck[35277:95593] perf: 1 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 49.8 ms, runtime work 212 us avg, 212 us max | so far 22 s drawing, 208 stalls, 42 over 50 ms, longest 2339.0 ms, work max 12907 us
2026-12-29 21:29:40.315 LabCheck[35277:95593] perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.3 ms, runtime work 231 us avg, 231 us max | so far 23 s drawing, 209 stalls, 42 over 50 ms, longest 2339.0 ms, work max 12907 us
2026-12-29 21:29:46.330 LabCheck[35277:95593] perf: 3 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 30.4 ms, runtime work 309 us avg, 438 us max | so far 24 s drawing, 213 stalls, 42 over 50 ms, longest 2339.0 ms, work max 12907 us
2026-12-29 21:29:48.462 LabCheck[35277:95593] perf: stall 75 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 75 ms
2026-12-29 21:29:48.655 LabCheck[35277:95593] droid: content frame 0,20 375x647 of 375x667 points
2026-12-29 21:29:48.685 LabCheck[35277:95593] perf: stall 75 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 1 ms (5 views), other 74 ms
2026-12-29 21:29:49.337 LabCheck[35277:95593] perf: 1 frames, main thread stalls 6 over 16.7 ms, 2 over 50 ms, longest 75.8 ms, runtime work 66 us avg, 66 us max | so far 25 s drawing, 222 stalls, 44 over 50 ms, longest 2339.0 ms, work max 12907 us
2026-12-29 21:29:54.995 LabCheck[35277:95593] perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
2026-12-29 21:29:55.128 LabCheck[35277:95593] perf: stall 140 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 140 ms
2026-12-29 21:29:55.270 LabCheck[35277:95593] perf: stall 64 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 64 ms
2026-12-29 21:29:56.812 LabCheck[35277:95593] perf: stall 62 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 62 ms
2026-12-29 21:30:03.374 LabCheck[35277:95593] perf: stall 82 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 82 ms
2026-12-29 21:30:03.411 LabCheck[35277:95593] perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
## app's system log (last lines, full in sim-applog.log)
2026-12-29 21:29:49.029 Df LabCheck[35277:17569] [com.apple.UIKit:KeyboardArbiterClientLog] -[_UIRemoteKeyboardPlaceholderView refreshPlaceholder]  refreshPlaceholder: size={375, 0} [previous size={375, 0}]
2026-12-29 21:29:49.166 Df LabCheck[35277:17569] perf: 1 frames, main thread stalls 6 over 16.7 ms, 2 over 50 ms, longest 75.8 ms, runtime work 66 us avg, 66 us max | so far 25 s drawing, 222 stalls, 44 over 50 ms, longest 2339.0 ms, work max 12907 us
2026-12-29 21:29:50.619 E  LabCheck[35277:176a0] [com.apple.coreaudio:AMCP]   9991          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 21:29:50.789 E  LabCheck[35277:176a0] [com.apple.coreaudio:AMCP]   9991          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 21:29:50.830 E  LabCheck[35277:176a0] [com.apple.coreaudio:AMCP]   9991          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 21:29:52.598 E  LabCheck[35277:176a0] [com.apple.coreaudio:AMCP]   9991          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 21:29:52.963 E  LabCheck[35277:176a0] [com.apple.coreaudio:AMCP]   9991          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 21:29:54.648 E  LabCheck[35277:176a0] [com.apple.coreaudio:AMCP]   9991          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 21:29:54.823 Df LabCheck[35277:17569] perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
2026-12-29 21:29:54.861 E  LabCheck[35277:176a0] [com.apple.coreaudio:AMCP]   9991          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 21:29:54.916 E  LabCheck[35277:176a0] [com.apple.coreaudio:AMCP]   9991          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 21:29:54.956 Df LabCheck[35277:17569] perf: stall 140 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 140 ms
2026-12-29 21:29:55.098 Df LabCheck[35277:17569] perf: stall 64 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 64 ms
2026-12-29 21:29:55.100 E  LabCheck[35277:176a0] [com.apple.coreaudio:AMCP]   9991          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 21:29:56.150 E  LabCheck[35277:176a0] [com.apple.coreaudio:AMCP]   9991          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 21:29:56.637 E  LabCheck[35277:176a0] [com.apple.coreaudio:AMCP]   9991          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 21:29:56.641 Df LabCheck[35277:17569] perf: stall 62 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 62 ms
2026-12-29 21:30:00.286 E  LabCheck[35277:176a0] [com.apple.coreaudio:AMCP]   9991          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 21:30:03.161 E  LabCheck[35277:176a0] [com.apple.coreaudio:AMCP]   9991          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 21:30:03.202 Df LabCheck[35277:17569] perf: stall 82 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 82 ms
2026-12-29 21:30:03.239 Df LabCheck[35277:17569] perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
2026-12-29 21:30:03.305 E  LabCheck[35277:176a0] [com.apple.coreaudio:AMCP]   9991          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 21:30:03.306 E  LabCheck[35277:176a0] [com.apple.coreaudio:AMCP]   9991          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 21:30:04.582 E  LabCheck[35277:176a0] [com.apple.coreaudio:AMCP]   9991          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 21:30:04.582 E  LabCheck[35277:176a0] [com.apple.coreaudio:AMCP]   9991          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
## where the time went
+0s start
+10s signed
+530s booted, home screen up
+577s installed
+586s launched
+635s watched 30s
+635s input tool ready
+1104s steps done
+1286s recording turned into GIF and contact sheet
+1310s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+6s] AXe ready: v2.4.1-dirty
[+29s] Pillow ready
[+62s] frames.swift compiled
[+68s] fps.swift compiled
[+68s] all ready
