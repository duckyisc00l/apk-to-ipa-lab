SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.mediacheck (MediaCheck)
simulator: iPhone 17 7A654C94-4A1D-4F23-8C91-662448C37039
Mach-O 64-bit executable arm64
com.duckyisc00l.mediacheck: 8781
launched (try 1)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-console.log:3: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:4: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:17: droid-missing: android.media.AudioManager.getAudioDevicesForAttributes()   [x2 similar]
sim-console.log:21: droid-missing: android.media.AudioManager.getPlaybackOffloadSupport()   [x2 similar]
sim-console.log:26: av: video sample: org.robovm.apple.corefoundation.OSStatusException: -12705   [x4 similar]
sim-console.log:35: droid-missing: android.media.AudioTrack.addOnRoutingChangedListener()   [x2 similar]
sim-console.log:54: droid-missing: android.media.AudioTrack.removeOnRoutingChangedListener()   [x2 similar]
sim-console.log:111: droid-missing: audio effects (Equalizer): AudioTrack sound is filtered; MediaPlayer (AVPlayer) sound is not changed yet   [x2 similar]
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:79: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:93: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:139: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:140: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:301: [com.apple.avfaudio:avae]      AVAudioIONodeImpl.mm:235   Engine@0x10e4f9380: associating with audio session (0x0), error -10879   [x3 similar]
sim-applog.log:326: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1461  Could not load preset file, invalid model/product name!
sim-applog.log:577: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke_2: currentItem KVO: P/RX will willChange AVPlayer.currentItem   [x2 similar]
sim-applog.log:578: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/RX did willChange AVPlayer.currentItem   [x2 similar]
sim-applog.log:580: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/RX setting timeControlStatus=0, reasonForWaitingToPlay=(null)   [x2 similar]
sim-applog.log:581: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/RX will didChange AVPlayer.currentItem   [x2 similar]
sim-applog.log:582: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/RX did didChange AVPlayer.currentItem   [x2 similar]
sim-applog.log:715: [com.apple.coremedia:] <<<< VMC >>>> vmc2BuildDecompressionSession: [0x1250c5400:P/RX:I/ZGB.01.t1a] decompression session 0x10e4faf40 (error 0)
sim-applog.log:949: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke_2: currentItem KVO: P/OS will willChange AVPlayer.currentItem
sim-applog.log:950: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/OS did willChange AVPlayer.currentItem
sim-applog.log:952: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/OS setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:953: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/OS will didChange AVPlayer.currentItem
... and 14 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 4388 ms after launch, 614 ms after main()
perf: warmed the main font in 121 ms (background, from main())
perf: stall 71 ms = app code (taps, posts) 66 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (3 views), other 4 ms
perf: first video frame shown 229 ms after the codec was made
perf: 6 frames, main thread stalls 4 over 16.7 ms, 1 over 50 ms, longest 71.2 ms, runtime work 175 us avg, 379 us max | so far 1 s drawing, 4 stalls, 1 over 50 ms, longest 71.2 ms, work max 379 us
perf: flat views 3, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: audio session ready in 495 ms (off the main thread)
perf: 2 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.6 ms, runtime work 563 us avg, 1043 us max | so far 2 s drawing, 5 stalls, 1 over 50 ms, longest 71.2 ms, work max 1043 us
perf: text input warmed in 63 ms
perf: stall 66 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 66 ms
perf: 2 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 66.4 ms, runtime work 31 us avg, 48 us max | so far 3 s drawing, 7 stalls, 2 over 50 ms, longest 71.2 ms, work max 1043 us
perf: warmed fallback fonts in 652 ms (background), each ms: 87 76 11 9 7 19 0 10 12 13 2 2 2 1 0 0 1 0
perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 24 us avg, 30 us max | so far 4 s drawing, 7 stalls, 2 over 50 ms, longest 71.2 ms, work max 1043 us
perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.0 ms, runtime work 26 us avg, 27 us max | so far 5 s drawing, 7 stalls, 2 over 50 ms, longest 71.2 ms, work max 1043 us
perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 15 us avg, 20 us max | so far 6 s drawing, 7 stalls, 2 over 50 ms, longest 71.2 ms, work max 1043 us
perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 13 us avg, 13 us max | so far 7 s drawing, 7 stalls, 2 over 50 ms, longest 71.2 ms, work max 1043 us
perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 17 us avg, 17 us max | so far 8 s drawing, 7 stalls, 2 over 50 ms, longest 71.2 ms, work max 1043 us
perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.5 ms, runtime work 323 us avg, 612 us max | so far 9 s drawing, 7 stalls, 2 over 50 ms, longest 71.2 ms, work max 1043 us
perf: stall 98 ms = app code (taps, posts) 97 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1 ms
perf: 2 frames, main thread stalls 4 over 16.7 ms, 1 over 50 ms, longest 98.6 ms, runtime work 326 us avg, 511 us max | so far 10 s drawing, 11 stalls, 3 over 50 ms, longest 98.6 ms, work max 1043 us
perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 586 us avg, 905 us max | so far 11 s drawing, 11 stalls, 3 over 50 ms, longest 98.6 ms, work max 1043 us
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 81 us avg, 81 us max | so far 12 s drawing, 11 stalls, 3 over 50 ms, longest 98.6 ms, work max 1043 us
perf: 3 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 245 us avg, 593 us max | so far 13 s drawing, 11 stalls, 3 over 50 ms, longest 98.6 ms, work max 1043 us
perf: 2 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 38.1 ms, runtime work 3409 us avg, 6212 us max | so far 14 s drawing, 12 stalls, 3 over 50 ms, longest 98.6 ms, work max 6212 us
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.1 ms, runtime work 3398 us avg, 3398 us max | so far 15 s drawing, 12 stalls, 3 over 50 ms, longest 98.6 ms, work max 6212 us
perf: stall 91 ms = app code (taps, posts) 86 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 5 ms
perf: 3 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 91.5 ms, runtime work 6737 us avg, 17809 us max | so far 16 s drawing, 14 stalls, 4 over 50 ms, longest 98.6 ms, work max 17809 us
perf: camera2 photo 1920x1080 in 44 ms
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 582 us avg, 582 us max | so far 17 s drawing, 14 stalls, 4 over 50 ms, longest 98.6 ms, work max 17809 us
perf: 3 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.9 ms, runtime work 1034 us avg, 2318 us max | so far 18 s drawing, 15 stalls, 4 over 50 ms, longest 98.6 ms, work max 17809 us
perf: camera photo 4032x3024 in 109 ms
perf: 2 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 24.5 ms, runtime work 651 us avg, 754 us max | so far 19 s drawing, 18 stalls, 4 over 50 ms, longest 98.6 ms, work max 17809 us
perf: 1 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 46.8 ms, runtime work 45002 us avg, 45002 us max | so far 20 s drawing, 20 stalls, 4 over 50 ms, longest 98.6 ms, work max 45002 us
perf: first video frame shown 233 ms after the codec was made
perf: 3 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.4 ms, runtime work 814 us avg, 1378 us max | so far 21 s drawing, 21 stalls, 4 over 50 ms, longest 98.6 ms, work max 45002 us
perf: 1 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 23.3 ms, runtime work 163 us avg, 163 us max | so far 22 s drawing, 24 stalls, 4 over 50 ms, longest 98.6 ms, work max 45002 us
perf: 2 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 27.2 ms, runtime work 975 us avg, 1323 us max | so far 23 s drawing, 27 stalls, 4 over 50 ms, longest 98.6 ms, work max 45002 us
perf: 2 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 27.2 ms, runtime work 854 us avg, 1634 us max | so far 24 s drawing, 28 stalls, 4 over 50 ms, longest 98.6 ms, work max 45002 us
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.7 ms, runtime work 1718 us avg, 1718 us max | so far 25 s drawing, 28 stalls, 4 over 50 ms, longest 98.6 ms, work max 45002 us
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.1 ms, runtime work 41 us avg, 41 us max | so far 26 s drawing, 28 stalls, 4 over 50 ms, longest 98.6 ms, work max 45002 us
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.2 ms, runtime work 1131 us avg, 1131 us max | so far 27 s drawing, 28 stalls, 4 over 50 ms, longest 98.6 ms, work max 45002 us
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.8 ms, runtime work 616 us avg, 616 us max | so far 28 s drawing, 29 stalls, 4 over 50 ms, longest 98.6 ms, work max 45002 us
perf: image ImageView#ffffffff -> b0-735062015291
perf: stall 170 ms = app code (taps, posts) 170 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 0 ms
perf: stall 66 ms = app code (taps, posts) 17 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 5 ms (2 views), other 43 ms
perf: 4 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 170.2 ms, runtime work 894 us avg, 2049 us max | so far 29 s drawing, 32 stalls, 6 over 50 ms, longest 170.2 ms, work max 45002 us
perf: 2 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.4 ms, runtime work 1054 us avg, 1119 us max | so far 30 s drawing, 33 stalls, 6 over 50 ms, longest 170.2 ms, work max 45002 us
perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.6 ms, runtime work 3046 us avg, 3046 us max | so far 31 s drawing, 34 stalls, 6 over 50 ms, longest 170.2 ms, work max 45002 us
perf: stall 112 ms = app code (taps, posts) 103 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 8 ms
perf: stall 753 ms = app code (taps, posts) 753 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 0 ms
perf: 2 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 753.7 ms, runtime work 324 us avg, 603 us max | so far 32 s drawing, 36 stalls, 8 over 50 ms, longest 753.7 ms, work max 45002 us
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 3201 us avg, 3201 us max | so far 33 s drawing, 36 stalls, 8 over 50 ms, longest 753.7 ms, work max 45002 us
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.9 ms, runtime work 1686 us avg, 1686 us max | so far 34 s drawing, 36 stalls, 8 over 50 ms, longest 753.7 ms, work max 45002 us
perf: 3 frames, main thread stalls 6 over 16.7 ms, 0 over 50 ms, longest 49.4 ms, runtime work 1294 us avg, 3274 us max | so far 35 s drawing, 42 stalls, 8 over 50 ms, longest 753.7 ms, work max 45002 us
perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
## last lines of the app's output
2026-12-15 15:31:39.444 MediaCheck[8781:34272] I/mediacheck: audiofx: session 3, preset Heavy Metal, bass 600, enabled true
2026-12-15 15:31:39.572 MediaCheck[8781:30688] perf: 2 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 27.2 ms, runtime work 854 us avg, 1634 us max | so far 24 s drawing, 28 stalls, 4 over 50 ms, longest 98.6 ms, work max 45002 us
2026-12-15 15:31:40.545 MediaCheck[8781:34272] I/mediacheck: audiofx: a second of tone through four effects, 88200 samples taken in 1022 ms
2026-12-15 15:31:40.576 MediaCheck[8781:30688] perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.7 ms, runtime work 1718 us avg, 1718 us max | so far 25 s drawing, 28 stalls, 4 over 50 ms, longest 98.6 ms, work max 45002 us
2026-12-15 15:31:41.579 MediaCheck[8781:30688] perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.1 ms, runtime work 41 us avg, 41 us max | so far 26 s drawing, 28 stalls, 4 over 50 ms, longest 98.6 ms, work max 45002 us
2026-12-15 15:31:42.105 MediaCheck[8781:34438] I/mediacheck: audiorecord: state 1, recording true, buffer 1280 bytes
2026-12-15 15:31:42.580 MediaCheck[8781:30688] perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.2 ms, runtime work 1131 us avg, 1131 us max | so far 27 s drawing, 28 stalls, 4 over 50 ms, longest 98.6 ms, work max 45002 us
2026-12-15 15:31:43.755 MediaCheck[8781:34438] I/mediacheck: audiorecord: 1600 samples in 1 s (first after 1528 ms), peak 0
2026-12-15 15:31:44.587 MediaCheck[8781:30688] perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.8 ms, runtime work 616 us avg, 616 us max | so far 28 s drawing, 29 stalls, 4 over 50 ms, longest 98.6 ms, work max 45002 us
2026-12-15 15:31:46.986 MediaCheck[8781:34438] I/mediacheck: mediarecorder: file 57832 bytes, amplitude 0
2026-12-15 15:31:47.149 MediaCheck[8781:34438] I/mediacheck: mediarecorder: recording is 2785 ms
2026-12-15 15:31:47.489 MediaCheck[8781:30688] I/mediacheck: thumbnail: 320x180 in 137 ms, video 1280x720, 180 frames
2026-12-15 15:31:47.493 MediaCheck[8781:30688] perf: image ImageView#ffffffff -> b0-735062015291
2026-12-15 15:31:47.493 MediaCheck[8781:30688] av: camera 0 opened (test pattern, no camera here)
2026-12-15 15:31:47.522 MediaCheck[8781:30688] perf: stall 170 ms = app code (taps, posts) 170 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 0 ms
2026-12-15 15:31:47.522 MediaCheck[8781:30688] camera: camera 0 (test pattern) opened (old camera API)
2026-12-15 15:31:47.522 MediaCheck[8781:30688] camera: preview 1440x1080 (no display)
2026-12-15 15:31:47.588 MediaCheck[8781:30688] perf: stall 66 ms = app code (taps, posts) 17 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 5 ms (2 views), other 43 ms
2026-12-15 15:31:47.595 MediaCheck[8781:30688] perf: 4 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 170.2 ms, runtime work 894 us avg, 2049 us max | so far 29 s drawing, 32 stalls, 6 over 50 ms, longest 170.2 ms, work max 45002 us
2026-12-15 15:31:48.135 MediaCheck[8781:34790] I/mediacheck: videorecord: 720p profile true
2026-12-15 15:31:48.162 MediaCheck[8781:34790] MediaRecorder: recording its camera to /Users/runner/Library/Developer/CoreSimulator/Devices/7A654C94-4A1D-4F23-8C91-662448C37039/data/Containers/Data/Application/21C150A2-41C3-49BA-89B6-157E3BC2B904/Documents/droid-data/cache/clip.mp4
2026-12-15 15:31:48.169 MediaCheck[8781:34790] I/mediacheck: videorecord: started in 31 ms
2026-12-15 15:31:48.600 MediaCheck[8781:30688] perf: 2 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.4 ms, runtime work 1054 us avg, 1119 us max | so far 30 s drawing, 33 stalls, 6 over 50 ms, longest 170.2 ms, work max 45002 us
2026-12-15 15:31:52.016 MediaCheck[8781:34791] av: recording 1440x1080 at 30 fps with sound
2026-12-15 15:31:53.535 MediaCheck[8781:31152] av: recorded 1 frames in 1231 ms
2026-12-15 15:31:53.543 MediaCheck[8781:34790] I/mediacheck: videorecord: file 3348 bytes, stop took 3059 ms
2026-12-15 15:31:53.616 MediaCheck[8781:30688] perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.6 ms, runtime work 3046 us avg, 3046 us max | so far 31 s drawing, 34 stalls, 6 over 50 ms, longest 170.2 ms, work max 45002 us
2026-12-15 15:31:53.552 MediaCheck[8781:34790] I/mediacheck: videorecord: clip 1440x1080, 1297 ms
2026-12-15 15:31:53.943 MediaCheck[8781:30688] perf: stall 112 ms = app code (taps, posts) 103 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 8 ms
2026-12-15 15:31:54.545 MediaCheck[8781:30688] I/mediacheck: tts: ready 0 in 112 ms, English 1
2026-12-15 15:31:54.697 MediaCheck[8781:30688] perf: stall 753 ms = app code (taps, posts) 753 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 0 ms
2026-12-15 15:31:54.697 MediaCheck[8781:30688] perf: 2 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 753.7 ms, runtime work 324 us avg, 603 us max | so far 32 s drawing, 36 stalls, 8 over 50 ms, longest 753.7 ms, work max 45002 us
2026-12-15 15:31:55.703 MediaCheck[8781:30688] perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 3201 us avg, 3201 us max | so far 33 s drawing, 36 stalls, 8 over 50 ms, longest 753.7 ms, work max 45002 us
2026-12-15 15:31:56.824 MediaCheck[8781:30688] I/mediacheck: tts: speaking after 2278 ms
2026-12-15 15:31:57.707 MediaCheck[8781:30688] perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.9 ms, runtime work 1686 us avg, 1686 us max | so far 34 s drawing, 36 stalls, 8 over 50 ms, longest 753.7 ms, work max 45002 us
2026-12-15 15:32:04.333 MediaCheck[8781:30688] I/mediacheck: tts: finished after 9773 ms
2026-12-15 15:32:04.550 MediaCheck[8781:30688] I/mediacheck: all checks done
2026-12-15 15:32:04.730 MediaCheck[8781:30688] perf: 3 frames, main thread stalls 6 over 16.7 ms, 0 over 50 ms, longest 49.4 ms, runtime work 1294 us avg, 3274 us max | so far 35 s drawing, 42 stalls, 8 over 50 ms, longest 753.7 ms, work max 45002 us
2026-12-15 15:32:13.782 MediaCheck[8781:35012] av: sound put with the video in 20213 ms after stop
2026-12-15 15:32:20.091 MediaCheck[8781:30688] perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
## app's system log (last lines, full in sim-applog.log)
2026-12-15 15:32:05.891 Df MediaCheck[8781:79b0] [com.apple.coremedia:] <<<< FigVideoQueue >>>> FigVideoQueueGMStats: (0x112428000) 0 frames enqueued in the last 6 seconds; 0 were suspended. sbuf queue contains 0 frames (0.000 sec), max PTS: 0.000; LWM: 1.000 HWM: 2.000. Timebase time 5.967, rate 0.00. (pid 8781)
2026-12-15 15:32:06.092 Df MediaCheck[8781:88ad] [com.apple.coremedia:] <<<< FigFile >>>> FigFileForkSynchronize: fsync ends   fork 0x10e85c5b0 fd 18
2026-12-15 15:32:07.224 Df MediaCheck[8781:88c4] [com.apple.coremedia:] <<<< FigExportCommmon >>>> remakerFamily_PostFailureNotificationIfError: (0x125342200) state finish writing called
2026-12-15 15:32:07.395 Df MediaCheck[8781:88c4] [com.apple.coremedia:] <<<< FigExportCommmon >>>> remakerFamily_handleLastStep: Leaving [0x125342200] err 0 state finish writing completed
2026-12-15 15:32:07.395 Df MediaCheck[8781:88c4] [com.apple.coremedia:] <<<< FigAssetExportSession >>>> figAssetExportSession_transitionToStatus: 0x125230200 newStatus 4
2026-12-15 15:32:08.457 Df MediaCheck[8781:88c4] [com.apple.coremedia:] <<<< Boss >>>> figPlaybackBossPrerollCompleted: <0x112542a00|> cleaning up for invalidation
2026-12-15 15:32:08.457 Df MediaCheck[8781:88c4] [com.apple.coremedia:] <<<< Boss >>>> figPlaybackBoss_sendBecameIdleNotificationIfNowIdle: <0x112542a00|> posting BecameIdle notification now that all mentors have finished prerolling
2026-12-15 15:32:11.885 Df MediaCheck[8781:88c5] [com.apple.coremedia:] <<<< FigVideoQueue >>>> FigVideoQueueGMStats: (0x112428000) 0 frames enqueued in the last 6 seconds; 0 were suspended. sbuf queue contains 0 frames (0.000 sec), max PTS: 0.000; LWM: 1.000 HWM: 2.000. Timebase time 5.967, rate 0.00. (pid 8781)
2026-12-15 15:32:12.616 Df MediaCheck[8781:88c4] [com.apple.coremedia:] <<<< FigExportCommmon >>>> assetReaderTrack_Invalidate: (0x12525ae60)
2026-12-15 15:32:12.617 Df MediaCheck[8781:88c4] [com.apple.coremedia:] <<<< FigExportCommmon >>>> assetReaderTrack_Invalidate: (0x125259dc0)
2026-12-15 15:32:12.638 Df MediaCheck[8781:88c4] [com.apple.coremedia:] <<<< FigExportCommmon >>>> remakerFamily_Finalize: (0x125342200) state invalidated
2026-12-15 15:32:12.640 Df MediaCheck[8781:88c4] [com.apple.coremedia:] <<< URLAsset >>> URLAssetFinalize: Called for asset 0x12522a180
2026-12-15 15:32:12.647 Df MediaCheck[8781:88c4] [com.apple.coremedia:] <<<< FigExportCommmon >>>> FigAssetReaderTrackFinalize: (0x12525ae60)
2026-12-15 15:32:12.648 Df MediaCheck[8781:88c4] [com.apple.coremedia:] <<<< FigExportCommmon >>>> assetReaderTrack_Invalidate: (0x12525ae60)
2026-12-15 15:32:12.648 Df MediaCheck[8781:88c4] [com.apple.coremedia:] <<<< FigExportCommmon >>>> FigAssetReaderTrackFinalize: (0x125259dc0)
2026-12-15 15:32:12.648 Df MediaCheck[8781:88c4] [com.apple.coremedia:] <<<< FigExportCommmon >>>> assetReaderTrack_Invalidate: (0x125259dc0)
2026-12-15 15:32:12.749 E  MediaCheck[8781:7947] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-15 15:32:13.782 Df MediaCheck[8781:88c4] av: sound put with the video in 20213 ms after stop
2026-12-15 15:32:17.906 Df MediaCheck[8781:887b] [com.apple.coremedia:] <<<< FigVideoQueue >>>> FigVideoQueueGMStats: (0x112428000) 0 frames enqueued in the last 6 seconds; 0 were suspended. sbuf queue contains 0 frames (0.000 sec), max PTS: 0.000; LWM: 1.000 HWM: 2.000. Timebase time 5.967, rate 0.00. (pid 8781)
2026-12-15 15:32:20.091 Df MediaCheck[8781:77e0] perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
2026-12-15 15:32:20.950 E  MediaCheck[8781:7947] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-15 15:32:23.885 Df MediaCheck[8781:88c5] [com.apple.coremedia:] <<<< FigVideoQueue >>>> FigVideoQueueGMStats: (0x112428000) 0 frames enqueued in the last 6 seconds; 0 were suspended. sbuf queue contains 0 frames (0.000 sec), max PTS: 0.000; LWM: 1.000 HWM: 2.000. Timebase time 5.967, rate 0.00. (pid 8781)
2026-12-15 15:32:29.885 Df MediaCheck[8781:88c4] [com.apple.coremedia:] <<<< FigVideoQueue >>>> FigVideoQueueGMStats: (0x112428000) 0 frames enqueued in the last 6 seconds; 0 were suspended. sbuf queue contains 0 frames (0.000 sec), max PTS: 0.000; LWM: 1.000 HWM: 2.000. Timebase time 5.967, rate 0.00. (pid 8781)
2026-12-15 15:32:33.275 Df MediaCheck[8781:789f] (libAudioDSP.dylib) cannot migrate AudioUnit assets for current process
2026-12-15 15:32:35.886 Df MediaCheck[8781:88c4] [com.apple.coremedia:] <<<< FigVideoQueue >>>> FigVideoQueueGMStats: (0x112428000) 0 frames enqueued in the last 6 seconds; 0 were suspended. sbuf queue contains 0 frames (0.000 sec), max PTS: 0.000; LWM: 1.000 HWM: 2.000. Timebase time 5.967, rate 0.00. (pid 8781)
## where the time went
+0s start
+8s signed
+200s booted, home screen up
+220s installed
+224s launched
+315s watched 30s
+329s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+3s] AXe ready: v2.3.0
[+9s] Pillow ready
[+27s] frames.swift compiled
[+27s] all ready
