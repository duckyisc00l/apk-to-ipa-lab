SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.mediacheck (MediaCheck)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.mediacheck: 3588
launched (try 1)
RESULT: still running after 60s
## first distinct errors (app output, then system log)
sim-console.log:3: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:4: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:28: droid-missing: android.media.AudioManager.getAudioDevicesForAttributes()   [x2 similar]
sim-console.log:32: droid-missing: android.media.AudioManager.getPlaybackOffloadSupport()   [x2 similar]
sim-console.log:42: av: video sample: org.robovm.apple.corefoundation.OSStatusException: -12705   [x4 similar]
sim-console.log:53: droid-missing: android.media.AudioTrack.addOnRoutingChangedListener()   [x2 similar]
sim-console.log:63: droid-missing: android.media.AudioTrack.removeOnRoutingChangedListener()   [x2 similar]
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:79: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:93: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:138: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:143: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:144: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:193: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
sim-applog.log:324: [com.apple.avfaudio:avae]      AVAudioIONodeImpl.mm:235   Engine@0x10c883b40: associating with audio session (0x0), error -10879   [x4 similar]
sim-applog.log:351: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1461  Could not load preset file, invalid model/product name!
sim-applog.log:506: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke_2: currentItem KVO: P/AU will willChange AVPlayer.currentItem
sim-applog.log:507: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/AU did willChange AVPlayer.currentItem
sim-applog.log:509: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/AU setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:510: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/AU will didChange AVPlayer.currentItem
sim-applog.log:511: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/AU did didChange AVPlayer.currentItem
sim-applog.log:645: [com.apple.coremedia:] <<<< VMC >>>> vmc2BuildDecompressionSession: [0x118560a00:P/AU:I/LJA.01.t1a] decompression session 0x11841a700 (error 0)
sim-applog.log:885: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke_2: currentItem KVO: P/XP will willChange AVPlayer.currentItem
sim-applog.log:886: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/XP did willChange AVPlayer.currentItem
sim-applog.log:894: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/XP setting timeControlStatus=0, reasonForWaitingToPlay=(null)
... and 28 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 23 s, process start to main() 2.7 s (loading the program; ps gives whole seconds)
perf: probe on
perf: warmed the main font in 611 ms (background, from main())
perf: first text measure on the main thread 347 ms
perf: flat views 3, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 26645 ms after launch, 787 ms after main()
perf: startup (ms after main): app delegate 82, didFinishLaunching 110, native libraries 138, droid start 253, Application made 253, providers 253, Application.onCreate 279, window 315, MainActivity resumed 383, MainActivity.onCreate 385, first frame 787
perf: stall 418 ms = app code (taps, posts) 366 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 348 ms), drawing 25 ms (7 views), other 25 ms
perf:   by view class (own ms x calls): TextView 347 ms (measure 347.7 x4, layout 0.0 x2)
perf: stall 50 ms = app code (taps, posts) 43 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (3 views), other 6 ms
perf: 21 frames, main thread stalls 4 over 16.7 ms, 2 over 50 ms, longest 418.3 ms, runtime work 115 us avg, 595 us max | so far 1 s drawing, 4 stalls, 2 over 50 ms, longest 418.3 ms, work max 595 us
perf: flat views 3, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first video frame shown 2289 ms after the codec was made
perf: 3 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.4 ms, runtime work 504 us avg, 889 us max | so far 2 s drawing, 4 stalls, 2 over 50 ms, longest 418.3 ms, work max 889 us
perf: audio session ready in 1520 ms (off the main thread)
perf: text input warmed in 36 ms
perf: 2 frames, main thread stalls 5 over 16.7 ms, 0 over 50 ms, longest 44.7 ms, runtime work 44 us avg, 49 us max | so far 3 s drawing, 9 stalls, 2 over 50 ms, longest 418.3 ms, work max 889 us
perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.1 ms, runtime work 32 us avg, 40 us max | so far 4 s drawing, 9 stalls, 2 over 50 ms, longest 418.3 ms, work max 889 us
perf: 2 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 28.6 ms, runtime work 14 us avg, 18 us max | so far 5 s drawing, 10 stalls, 2 over 50 ms, longest 418.3 ms, work max 889 us
perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.8 ms, runtime work 36 us avg, 46 us max | so far 6 s drawing, 10 stalls, 2 over 50 ms, longest 418.3 ms, work max 889 us
perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.1 ms, runtime work 66 us avg, 104 us max | so far 7 s drawing, 10 stalls, 2 over 50 ms, longest 418.3 ms, work max 889 us
perf: stall 121 ms = app code (taps, posts) 116 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 5 ms
perf: warmed fallback fonts in 6185 ms (background), each ms: 1563 96 9 12 8 48 0 1 312 2046 167 13 19 16 51 47 1 7
perf: stall 65 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 62 ms (10 views), other 3 ms
perf: 20 frames, main thread stalls 5 over 16.7 ms, 2 over 50 ms, longest 121.5 ms, runtime work 152 us avg, 1341 us max | so far 8 s drawing, 15 stalls, 4 over 50 ms, longest 418.3 ms, work max 1341 us
perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.3 ms, runtime work 423 us avg, 458 us max | so far 9 s drawing, 15 stalls, 4 over 50 ms, longest 418.3 ms, work max 1341 us
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.0 ms, runtime work 44 us avg, 44 us max | so far 10 s drawing, 15 stalls, 4 over 50 ms, longest 418.3 ms, work max 1341 us
perf: 3 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 20.2 ms, runtime work 523 us avg, 1285 us max | so far 11 s drawing, 17 stalls, 4 over 50 ms, longest 418.3 ms, work max 1341 us
perf: 2 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 22.1 ms, runtime work 4944 us avg, 9613 us max | so far 12 s drawing, 18 stalls, 4 over 50 ms, longest 418.3 ms, work max 9613 us
perf: startup at 15 s (ms after main): app delegate 82, didFinishLaunching 110, native libraries 138, droid start 253, Application made 253, providers 253, Application.onCreate 279, window 315, MainActivity resumed 383, MainActivity.onCreate 385, text input warmed 5377
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.3 ms, runtime work 872 us avg, 872 us max | so far 13 s drawing, 18 stalls, 4 over 50 ms, longest 418.3 ms, work max 9613 us
perf: stall 195 ms = app code (taps, posts) 194 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 0 ms
perf: stall 171 ms = app code (taps, posts) 168 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 2 ms
perf: 2 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 195.1 ms, runtime work 809 us avg, 980 us max | so far 14 s drawing, 20 stalls, 6 over 50 ms, longest 418.3 ms, work max 9613 us
perf: stall 82 ms = app code (taps, posts) 78 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 4 ms
perf: 1 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 82.5 ms, runtime work 368 us avg, 368 us max | so far 15 s drawing, 23 stalls, 7 over 50 ms, longest 418.3 ms, work max 9613 us
perf: camera2 photo 1920x1080 in 115 ms
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.1 ms, runtime work 372 us avg, 372 us max | so far 16 s drawing, 23 stalls, 7 over 50 ms, longest 418.3 ms, work max 9613 us
perf: 7 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 291 us avg, 1516 us max | so far 17 s drawing, 23 stalls, 7 over 50 ms, longest 418.3 ms, work max 9613 us
perf: 11 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 34.6 ms, runtime work 3064 us avg, 32928 us max | so far 18 s drawing, 24 stalls, 7 over 50 ms, longest 418.3 ms, work max 32928 us
perf: camera photo 4032x3024 in 98 ms
perf: 2 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 25.9 ms, runtime work 301 us avg, 313 us max | so far 19 s drawing, 25 stalls, 7 over 50 ms, longest 418.3 ms, work max 32928 us
perf: stall 94 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 94 ms
perf: 5 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 94.9 ms, runtime work 531 us avg, 2553 us max | so far 20 s drawing, 27 stalls, 8 over 50 ms, longest 418.3 ms, work max 32928 us
perf: first video frame shown 124 ms after the codec was made
perf: 13 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 40.0 ms, runtime work 738 us avg, 7056 us max | so far 21 s drawing, 29 stalls, 8 over 50 ms, longest 418.3 ms, work max 32928 us
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 649 us avg, 649 us max | so far 22 s drawing, 29 stalls, 8 over 50 ms, longest 418.3 ms, work max 32928 us
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.2 ms, runtime work 52 us avg, 52 us max | so far 23 s drawing, 29 stalls, 8 over 50 ms, longest 418.3 ms, work max 32928 us
perf: 2 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 29.7 ms, runtime work 876 us avg, 1033 us max | so far 24 s drawing, 30 stalls, 8 over 50 ms, longest 418.3 ms, work max 32928 us
perf: 3 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 269 us avg, 459 us max | so far 25 s drawing, 30 stalls, 8 over 50 ms, longest 418.3 ms, work max 32928 us
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.7 ms, runtime work 992 us avg, 992 us max | so far 26 s drawing, 30 stalls, 8 over 50 ms, longest 418.3 ms, work max 32928 us
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 48 us avg, 48 us max | so far 27 s drawing, 30 stalls, 8 over 50 ms, longest 418.3 ms, work max 32928 us
perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.5 ms, runtime work 2801 us avg, 4443 us max | so far 28 s drawing, 30 stalls, 8 over 50 ms, longest 418.3 ms, work max 32928 us
perf: 2 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 22.6 ms, runtime work 957 us avg, 1145 us max | so far 29 s drawing, 31 stalls, 8 over 50 ms, longest 418.3 ms, work max 32928 us
perf: image ImageView#ffffffff -> b0-336816796375
perf: stall 66 ms = app code (taps, posts) 64 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1 ms
perf: 4 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 66.5 ms, runtime work 492 us avg, 669 us max | so far 30 s drawing, 33 stalls, 9 over 50 ms, longest 418.3 ms, work max 32928 us
perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.0 ms, runtime work 2015 us avg, 2015 us max | so far 31 s drawing, 34 stalls, 9 over 50 ms, longest 418.3 ms, work max 32928 us
perf: stall 217 ms = app code (taps, posts) 216 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 0 ms
perf: 4 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 217.4 ms, runtime work 571 us avg, 1050 us max | so far 32 s drawing, 36 stalls, 10 over 50 ms, longest 418.3 ms, work max 32928 us
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.5 ms, runtime work 2439 us avg, 2439 us max | so far 33 s drawing, 36 stalls, 10 over 50 ms, longest 418.3 ms, work max 32928 us
perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.7 ms, runtime work 990 us avg, 1934 us max | so far 34 s drawing, 36 stalls, 10 over 50 ms, longest 418.3 ms, work max 32928 us
perf: stall 60 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 60 ms
## last lines of the app's output
2026-12-29 15:32:25.835 MediaCheck[3588:16508] I/mediacheck: soundpool: loaded in 1194 ms, status 0
2026-12-29 15:32:25.840 MediaCheck[3588:16508] I/mediacheck: soundpool: two plays started in 6 ms, streams true true
2026-12-29 15:32:26.237 MediaCheck[3588:16508] perf: 2 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 29.7 ms, runtime work 876 us avg, 1033 us max | so far 24 s drawing, 30 stalls, 8 over 50 ms, longest 418.3 ms, work max 32928 us
2026-12-29 15:32:26.461 MediaCheck[3588:16508] I/mediacheck: mediaplayer: ogg played to the end 705 ms after start, duration 600 ms
2026-12-29 15:32:27.157 MediaCheck[3588:19042] I/mediacheck: audiofx: session 6, preset Heavy Metal, bass 600, enabled true
2026-12-29 15:32:27.243 MediaCheck[3588:16508] perf: 3 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 269 us avg, 459 us max | so far 25 s drawing, 30 stalls, 8 over 50 ms, longest 418.3 ms, work max 32928 us
2026-12-29 15:32:28.217 MediaCheck[3588:19042] I/mediacheck: audiofx: a second of tone through four effects, 88200 samples taken in 1023 ms
2026-12-29 15:32:28.248 MediaCheck[3588:16508] perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.7 ms, runtime work 992 us avg, 992 us max | so far 26 s drawing, 30 stalls, 8 over 50 ms, longest 418.3 ms, work max 32928 us
2026-12-29 15:32:29.251 MediaCheck[3588:16508] perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 48 us avg, 48 us max | so far 27 s drawing, 30 stalls, 8 over 50 ms, longest 418.3 ms, work max 32928 us
2026-12-29 15:32:30.355 MediaCheck[3588:19109] I/mediacheck: audiorecord: state 1, recording true, buffer 1280 bytes
2026-12-29 15:32:30.366 MediaCheck[3588:19109] I/mediacheck: audiorecord: 0 samples in 1 s (first after -1 ms), peak 0
2026-12-29 15:32:31.256 MediaCheck[3588:16508] perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.5 ms, runtime work 2801 us avg, 4443 us max | so far 28 s drawing, 30 stalls, 8 over 50 ms, longest 418.3 ms, work max 32928 us
2026-12-29 15:32:32.072 MediaCheck[3588:19109] I/mediacheck: mediarecorder: file 57620 bytes, amplitude 0
2026-12-29 15:32:32.146 MediaCheck[3588:19109] I/mediacheck: mediarecorder: recording is 1554 ms
2026-12-29 15:32:32.261 MediaCheck[3588:16508] perf: 2 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 22.6 ms, runtime work 957 us avg, 1145 us max | so far 29 s drawing, 31 stalls, 8 over 50 ms, longest 418.3 ms, work max 32928 us
2026-12-29 15:32:32.418 MediaCheck[3588:16508] I/mediacheck: thumbnail: 320x180 in 62 ms, video 1280x720, 180 frames
2026-12-29 15:32:32.420 MediaCheck[3588:16508] perf: image ImageView#ffffffff -> b0-336816796375
2026-12-29 15:32:32.420 MediaCheck[3588:16508] av: camera 0 opened (test pattern, no camera here)
2026-12-29 15:32:32.421 MediaCheck[3588:16508] perf: stall 66 ms = app code (taps, posts) 64 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1 ms
2026-12-29 15:32:32.422 MediaCheck[3588:16508] camera: camera 0 (test pattern) opened (old camera API)
2026-12-29 15:32:32.422 MediaCheck[3588:16508] camera: preview 1440x1080 (no display)
2026-12-29 15:32:32.983 MediaCheck[3588:19306] I/mediacheck: videorecord: 720p profile true
2026-12-29 15:32:32.994 MediaCheck[3588:19306] MediaRecorder: recording its camera to /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/3F3C41AF-D7F0-4B17-9488-70C7ACD93FD0/Documents/droid-data/cache/clip.mp4
2026-12-29 15:32:32.995 MediaCheck[3588:19306] I/mediacheck: videorecord: started in 10 ms
2026-12-29 15:32:33.266 MediaCheck[3588:16508] perf: 4 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 66.5 ms, runtime work 492 us avg, 669 us max | so far 30 s drawing, 33 stalls, 9 over 50 ms, longest 418.3 ms, work max 32928 us
2026-12-29 15:32:33.855 MediaCheck[3588:19307] av: recording 1440x1080 at 30 fps with sound
2026-12-29 15:32:35.161 MediaCheck[3588:16558] av: recorded 17 frames in 1094 ms
2026-12-29 15:32:35.162 MediaCheck[3588:19306] I/mediacheck: videorecord: file 16227 bytes, stop took 161 ms
2026-12-29 15:32:35.268 MediaCheck[3588:16508] perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.0 ms, runtime work 2015 us avg, 2015 us max | so far 31 s drawing, 34 stalls, 9 over 50 ms, longest 418.3 ms, work max 32928 us
2026-12-29 15:32:35.269 MediaCheck[3588:19306] I/mediacheck: videorecord: clip 1440x1080, 1158 ms
2026-12-29 15:32:35.702 MediaCheck[3588:16508] I/mediacheck: tts: ready 0 in 19 ms, English 1
2026-12-29 15:32:35.711 MediaCheck[3588:16508] perf: stall 217 ms = app code (taps, posts) 216 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 0 ms
2026-12-29 15:32:35.907 MediaCheck[3588:16508] I/mediacheck: tts: speaking after 205 ms
2026-12-29 15:32:36.273 MediaCheck[3588:16508] perf: 4 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 217.4 ms, runtime work 571 us avg, 1050 us max | so far 32 s drawing, 36 stalls, 10 over 50 ms, longest 418.3 ms, work max 32928 us
2026-12-29 15:32:40.183 MediaCheck[3588:16508] I/mediacheck: tts: finished after 4479 ms
2026-12-29 15:32:40.285 MediaCheck[3588:16508] perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.5 ms, runtime work 2439 us avg, 2439 us max | so far 33 s drawing, 36 stalls, 10 over 50 ms, longest 418.3 ms, work max 32928 us
2026-12-29 15:32:40.386 MediaCheck[3588:16508] I/mediacheck: all checks done
2026-12-29 15:32:41.285 MediaCheck[3588:16508] perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.7 ms, runtime work 990 us avg, 1934 us max | so far 34 s drawing, 36 stalls, 10 over 50 ms, longest 418.3 ms, work max 32928 us
2026-12-29 15:32:48.394 MediaCheck[3588:17029] av: sound put with the video in 13216 ms after stop
2026-12-29 15:34:24.394 MediaCheck[3588:16508] perf: stall 60 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 60 ms
## app's system log (last lines, full in sim-applog.log)
2026-12-29 15:32:48.259 Df MediaCheck[3588:4285] [com.apple.coremedia:] <<<< FigExportCommmon >>>> FigAssetReaderTrackFinalize: (0x110838380)
2026-12-29 15:32:48.259 Df MediaCheck[3588:4285] [com.apple.coremedia:] <<<< FigExportCommmon >>>> assetReaderTrack_Invalidate: (0x110838380)
2026-12-29 15:32:48.271 Df MediaCheck[3588:4285] av: sound put with the video in 13216 ms after stop
2026-12-29 15:32:51.837 A  MediaCheck[3588:40a6] (CoreFoundation) Loading Preferences From User Session CFPrefsD
2026-12-29 15:32:51.851 A  MediaCheck[3588:40a6] (CoreFoundation) Loading Preferences From User Session CFPrefsD
2026-12-29 15:32:51.851 A  MediaCheck[3588:40a6] (CoreFoundation) Loading Preferences From User Session CFPrefsD
2026-12-29 15:32:51.901 A  MediaCheck[3588:40a6] (CoreFoundation) Loading Preferences From User Session CFPrefsD
2026-12-29 15:32:52.869 A  MediaCheck[3588:4c36] (CoreFoundation) Loading Preferences From User Session CFPrefsD
2026-12-29 15:32:52.881 A  MediaCheck[3588:4c36] (CoreFoundation) Loading Preferences From User Session CFPrefsD
2026-12-29 15:32:52.886 A  MediaCheck[3588:4c36] (CoreFoundation) Loading Preferences From User Session CFPrefsD
2026-12-29 15:32:52.901 A  MediaCheck[3588:4c36] (CoreFoundation) Loading Preferences From User Session CFPrefsD
2026-12-29 15:34:24.222 Df MediaCheck[3588:407c] perf: stall 60 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 60 ms
2026-12-29 15:34:24.280 E  MediaCheck[3588:416d] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-29 15:34:24.283 Df MediaCheck[3588:409e] [com.apple.coremedia:] <<<< FigAssetExportSession >>>> FigAssetExportSession_Finalize: 0x110a51000
2026-12-29 15:34:24.291 Df MediaCheck[3588:409e] [com.apple.coremedia:] <<< URLAsset >>> URLAssetFinalize: Called for asset 0x1186346c0
2026-12-29 15:34:24.299 Df MediaCheck[3588:409e] [com.apple.coremedia:] <<< URLAsset >>> URLAssetFinalize: Called for asset 0x118637300
2026-12-29 15:34:24.301 Df MediaCheck[3588:409e] [com.apple.coremedia:] <<<< FigCustomURLHandling >>>> curll_invalidate: 0x11862e920 called
2026-12-29 15:34:24.310 Df MediaCheck[3588:409e] [com.apple.coremedia:] <<<< FigExportCommmon >>>> remakerFamily_Finalize: (0x1187a0400) state invalidated
2026-12-29 15:34:24.311 Df MediaCheck[3588:409e] [com.apple.coremedia:] <<<< FigExportCommmon >>>> FigAssetReaderTrackFinalize: (0x11083b2c0)
2026-12-29 15:34:24.311 Df MediaCheck[3588:409e] [com.apple.coremedia:] <<<< FigExportCommmon >>>> assetReaderTrack_Invalidate: (0x11083b2c0)
2026-12-29 15:34:24.321 Df MediaCheck[3588:409e] (CoreVideo) pool 0x118689d40 being deallocated [17 in use, 0 free] _targetBufferCountsBitfield 0x0
2026-12-29 15:34:24.328 Df MediaCheck[3588:409e] [com.apple.coremedia:] <<< URLAsset >>> URLAssetFinalize: Called for asset 0x118634e80
2026-12-29 15:34:24.328 Df MediaCheck[3588:409e] [com.apple.coremedia:] <<<< FigCustomURLHandling >>>> curll_invalidate: 0x11862c2a0 called
2026-12-29 15:34:24.329 Df MediaCheck[3588:409e] [com.apple.coremedia:] <<< URLAsset >>> URLAssetFinalize: Called for asset 0x118634840
2026-12-29 15:34:24.330 Df MediaCheck[3588:409e] [com.apple.coremedia:] <<<< FigCustomURLHandling >>>> curll_invalidate: 0x11862e8b0 called
## where the time went
+0s start
+11s signed
+148s booted, home screen up
+173s installed
+203s launched
+362s watched 60s
+367s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+2s] AXe ready: v2.4.1
[+7s] Pillow ready
[+163s] frames.swift compiled
[+190s] fps.swift compiled
[+190s] all ready
