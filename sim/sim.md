SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.mediachecku (MediaCheckU)
simulator: iPhone SE D4A45A9C-542C-41D1-95B4-4C3985FCF877
Mach-O 64-bit executable x86_64
com.duckyisc00l.mediachecku: 18150
launched (try 1)
RESULT: still running after 55s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-console.log:13: droid-missing: android.media.AudioAttributes$Builder.setAllowedCapturePolicy()   [x2 similar]
sim-console.log:14: droid-missing: android.media.AudioAttributes$Builder.setSpatializationBehavior()   [x2 similar]
sim-console.log:15: droid-missing: android.media.AudioManager.getAudioDevicesForAttributes()   [x2 similar]
sim-console.log:16: droid-missing: system service captioning   [x2 similar]
sim-console.log:17: droid-missing: system service phone   [x2 similar]
sim-console.log:18: droid-missing: system service media_metrics   [x2 similar]
sim-console.log:20: droid-missing: android.media.AudioManager.getPlaybackOffloadSupport()   [x2 similar]
sim-console.log:25: av: video sample: org.robovm.apple.corefoundation.OSStatusException: -12705   [x4 similar]
sim-console.log:35: droid-missing: android.media.AudioTrack.addOnRoutingChangedListener()   [x2 similar]
sim-console.log:50: droid-missing: android.media.AudioTrack.removeOnRoutingChangedListener()   [x2 similar]
sim-applog.log:36: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:123: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:124: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:244: [com.apple.avfaudio:avae]      AVAudioIONodeImpl.mm:235   Engine@0x60000374a700: associating with audio session (0x0), error -10879
sim-applog.log:253: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1433  Could not load preset file, invalid model/product name!
sim-applog.log:309: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/IK will willChange AVPlayer.currentItem
sim-applog.log:310: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/IK did willChange AVPlayer.currentItem
sim-applog.log:312: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/IK setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:313: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/IK will didChange AVPlayer.currentItem
sim-applog.log:314: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/IK did didChange AVPlayer.currentItem
sim-applog.log:345: [com.apple.coremedia:] <<<< AVError >>>> AVLocalizedErrorWithUnderlyingOSStatus: Returning error (AVFoundationErrorDomain / -11800) status (-12784)   [x2 similar]
sim-applog.log:403: [com.apple.coreaudio:aqme]        LoudnessManager.mm:721   unable to open stream for LoudnessManager plist
sim-applog.log:667: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/MN will willChange AVPlayer.currentItem
... and 4 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: first frame 10010 ms after launch, 854 ms after main()
perf: 2 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 47.5 ms, runtime work 1215 us avg, 2151 us max | so far 1 s drawing, 2 stalls, 0 over 50 ms, longest 47.5 ms, work max 2151 us
perf: first video frame shown 673 ms after the codec was made
perf: 3 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.4 ms, runtime work 697 us avg, 1330 us max | so far 2 s drawing, 2 stalls, 0 over 50 ms, longest 47.5 ms, work max 2151 us
perf: text input warmed in 54 ms
perf: stall 65 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 65 ms
perf: 2 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 65.9 ms, runtime work 39 us avg, 46 us max | so far 3 s drawing, 3 stalls, 1 over 50 ms, longest 65.9 ms, work max 2151 us
perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.5 ms, runtime work 44 us avg, 55 us max | so far 4 s drawing, 3 stalls, 1 over 50 ms, longest 65.9 ms, work max 2151 us
perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 61 us avg, 90 us max | so far 5 s drawing, 3 stalls, 1 over 50 ms, longest 65.9 ms, work max 2151 us
perf: stall 100 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 100 ms
perf: warmed fallback fonts in 1871 ms (background), each ms: 843 652 47 27 7 43 0 4 1 43 5 34 2 0 0 23 132 0
perf: 2 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 100.2 ms, runtime work 37 us avg, 40 us max | so far 6 s drawing, 4 stalls, 2 over 50 ms, longest 100.2 ms, work max 2151 us
perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 31 us avg, 35 us max | so far 7 s drawing, 4 stalls, 2 over 50 ms, longest 100.2 ms, work max 2151 us
perf: 3 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.3 ms, runtime work 122 us avg, 286 us max | so far 8 s drawing, 5 stalls, 2 over 50 ms, longest 100.2 ms, work max 2151 us
perf: stall 88 ms = app code (taps, posts) 84 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 4 ms
perf: 2 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 88.9 ms, runtime work 106 us avg, 208 us max | so far 9 s drawing, 6 stalls, 3 over 50 ms, longest 100.2 ms, work max 2151 us
perf: 3 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 34.0 ms, runtime work 581 us avg, 736 us max | so far 10 s drawing, 8 stalls, 3 over 50 ms, longest 100.2 ms, work max 2151 us
perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.3 ms, runtime work 326 us avg, 424 us max | so far 11 s drawing, 8 stalls, 3 over 50 ms, longest 100.2 ms, work max 2151 us
perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 82 us avg, 132 us max | so far 12 s drawing, 8 stalls, 3 over 50 ms, longest 100.2 ms, work max 2151 us
perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 14.0 ms, runtime work 5113 us avg, 9709 us max | so far 13 s drawing, 8 stalls, 3 over 50 ms, longest 100.2 ms, work max 9709 us
perf: stall 107 ms = app code (taps, posts) 102 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 4 ms
perf: 1 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 107.5 ms, runtime work 900 us avg, 900 us max | so far 14 s drawing, 9 stalls, 4 over 50 ms, longest 107.5 ms, work max 9709 us
perf: 4 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 34.3 ms, runtime work 868 us avg, 1462 us max | so far 15 s drawing, 11 stalls, 4 over 50 ms, longest 107.5 ms, work max 9709 us
perf: camera2 photo 1920x1080 in 47 ms
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.5 ms, runtime work 649 us avg, 649 us max | so far 16 s drawing, 11 stalls, 4 over 50 ms, longest 107.5 ms, work max 9709 us
perf: 3 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 1060 us avg, 1370 us max | so far 17 s drawing, 11 stalls, 4 over 50 ms, longest 107.5 ms, work max 9709 us
perf: camera photo 4032x3024 in 374 ms
perf: 2 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 49.0 ms, runtime work 681 us avg, 684 us max | so far 18 s drawing, 13 stalls, 4 over 50 ms, longest 107.5 ms, work max 9709 us
perf: first video frame shown 48 ms after the codec was made
perf: 3 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 1306 us avg, 2261 us max | so far 19 s drawing, 13 stalls, 4 over 50 ms, longest 107.5 ms, work max 9709 us
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 861 us avg, 861 us max | so far 20 s drawing, 13 stalls, 4 over 50 ms, longest 107.5 ms, work max 9709 us
perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 746 us avg, 1314 us max | so far 21 s drawing, 13 stalls, 4 over 50 ms, longest 107.5 ms, work max 9709 us
perf: stall 60 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 60 ms
perf: stall 91 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 91 ms
## last lines of the app's output
2026-12-14 18:28:42.944 MediaCheckU[18150:54597] camera2: camera 0 (test pattern) opened
2026-12-14 18:28:42.948 MediaCheckU[18150:54597] I/mediacheck: camera2: opened in 139 ms
2026-12-14 18:28:42.949 MediaCheckU[18150:54597] camera2: session with preview, reader 640x480 format 0x23, reader 1920x1080 format 0x100
2026-12-14 18:28:42.950 MediaCheckU[18150:54597] camera2: camera 0 streaming 1280x720 to 1 preview(s)
2026-12-14 18:28:42.999 MediaCheckU[18150:54597] I/mediacheck: camera2: first frame 640x480 in 190 ms, 3 planes
2026-12-14 18:28:43.050 MediaCheckU[18150:54597] av: surface showed 1 frames
2026-12-14 18:28:43.914 MediaCheckU[18150:54597] perf: 4 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 34.3 ms, runtime work 868 us avg, 1462 us max | so far 15 s drawing, 11 stalls, 4 over 50 ms, longest 107.5 ms, work max 9709 us
2026-12-14 18:28:44.499 MediaCheckU[18150:54651] perf: camera2 photo 1920x1080 in 47 ms
2026-12-14 18:28:44.500 MediaCheckU[18150:54597] I/mediacheck: camera2: photo 1920x1080, 40789 bytes
2026-12-14 18:28:44.918 MediaCheckU[18150:54597] perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.5 ms, runtime work 649 us avg, 649 us max | so far 16 s drawing, 11 stalls, 4 over 50 ms, longest 107.5 ms, work max 9709 us
2026-12-14 18:28:47.414 MediaCheckU[18150:54597] I/mediacheck: camera2: preview frames in 4 s: 53
2026-12-14 18:28:47.415 MediaCheckU[18150:54597] I/mediacheck: old camera: 2 cameras
2026-12-14 18:28:47.416 MediaCheckU[18150:54597] av: camera 0 opened (test pattern, no camera here)
2026-12-14 18:28:47.419 MediaCheckU[18150:54597] camera: camera 0 (test pattern) opened (old camera API)
2026-12-14 18:28:47.420 MediaCheckU[18150:54597] camera: preview 1280x720 on screen
2026-12-14 18:28:47.448 MediaCheckU[18150:54597] I/mediacheck: old camera: first frame 1382400 bytes in 34 ms
2026-12-14 18:28:47.450 MediaCheckU[18150:54597] av: surface showed 1 frames
2026-12-14 18:28:47.926 MediaCheckU[18150:54597] perf: 3 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 1060 us avg, 1370 us max | so far 17 s drawing, 11 stalls, 4 over 50 ms, longest 107.5 ms, work max 9709 us
2026-12-14 18:28:49.423 MediaCheckU[18150:54597] I/mediacheck: old camera: preview frames in 2 s: 29
2026-12-14 18:28:49.797 MediaCheckU[18150:55354] perf: camera photo 4032x3024 in 374 ms
2026-12-14 18:28:49.798 MediaCheckU[18150:54597] I/mediacheck: old camera: photo 228648 bytes
2026-12-14 18:28:49.931 MediaCheckU[18150:54597] perf: 2 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 49.0 ms, runtime work 681 us avg, 684 us max | so far 18 s drawing, 13 stalls, 4 over 50 ms, longest 107.5 ms, work max 9709 us
2026-12-14 18:28:52.424 MediaCheckU[18150:56498] extractor: 2 track(s): video/avc x180 audio/mp4a-latm x260
2026-12-14 18:28:52.424 MediaCheckU[18150:56498] I/mediacheck: extractor: track 0 video/avc
2026-12-14 18:28:52.425 MediaCheckU[18150:56498] I/mediacheck: extractor: track 1 audio/mp4a-latm
2026-12-14 18:28:52.435 MediaCheckU[18150:56498] av: H.264 video 1280x720
2026-12-14 18:28:52.436 MediaCheckU[18150:56498] MediaCodec: video/avc decoder 1280x720 to the screen
2026-12-14 18:28:52.437 MediaCheckU[18150:56498] av: H.264 video 1280x720
2026-12-14 18:28:52.439 MediaCheckU[18150:56498] av: video sample: org.robovm.apple.corefoundation.OSStatusException: -12705
2026-12-14 18:28:52.471 MediaCheckU[18150:56498] I/mediacheck: extractor: first frame in 51 ms
2026-12-14 18:28:52.472 MediaCheckU[18150:56498] av: first video frame 37 ms after the decoder opened
2026-12-14 18:28:52.473 MediaCheckU[18150:56498] av: surface showed 1 frames
2026-12-14 18:28:52.474 MediaCheckU[18150:56498] perf: first video frame shown 48 ms after the codec was made
2026-12-14 18:28:52.938 MediaCheckU[18150:54597] perf: 3 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 1306 us avg, 2261 us max | so far 19 s drawing, 13 stalls, 4 over 50 ms, longest 107.5 ms, work max 9709 us
2026-12-14 18:28:58.441 MediaCheckU[18150:56498] I/mediacheck: extractor: decoded 180 frames in 5967 ms, 30.2 fps
2026-12-14 18:28:58.952 MediaCheckU[18150:54597] perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.2 ms, runtime work 861 us avg, 861 us max | so far 20 s drawing, 13 stalls, 4 over 50 ms, longest 107.5 ms, work max 9709 us
2026-12-14 18:28:59.926 MediaCheckU[18150:54597] I/mediacheck: all checks done
2026-12-14 18:28:59.955 MediaCheckU[18150:54597] perf: 2 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 746 us avg, 1314 us max | so far 21 s drawing, 13 stalls, 4 over 50 ms, longest 107.5 ms, work max 9709 us
2026-12-14 18:29:26.589 MediaCheckU[18150:54597] perf: stall 60 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 60 ms
2026-12-14 18:29:26.714 MediaCheckU[18150:54597] perf: stall 91 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 91 ms
## app's system log (last lines, full in sim-applog.log)
2026-12-14 18:29:16.261 Df MediaCheckU[18150:d839] [com.apple.coremedia:] <<<< FigVideoQueue >>>> FigVideoQueueGMStats: (0x112d2c010) 0 frames enqueued in the last 6 seconds; 0 were suspended. sbuf queue contains 0 frames (0.000 sec), max PTS: 0.000; LWM: 1.000 HWM: 2.000. Timebase time 5.967, rate 0.00. (pid 18150)
2026-12-14 18:29:18.358 E  MediaCheckU[18150:d5db] [com.apple.coreaudio:AMCP]  66827          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 18:29:22.260 Df MediaCheckU[18150:e364] [com.apple.coremedia:] <<<< FigVideoQueue >>>> FigVideoQueueGMStats: (0x112d2c010) 0 frames enqueued in the last 6 seconds; 0 were suspended. sbuf queue contains 0 frames (0.000 sec), max PTS: 0.000; LWM: 1.000 HWM: 2.000. Timebase time 5.967, rate 0.00. (pid 18150)
2026-12-14 18:29:25.258 E  MediaCheckU[18150:d5db] [com.apple.coreaudio:AMCP]  66827          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 18:29:25.432 E  MediaCheckU[18150:d5db] [com.apple.coreaudio:AMCP]  66827          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 18:29:25.591 E  MediaCheckU[18150:d5db] [com.apple.coreaudio:AMCP]  66827          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 18:29:26.121 E  MediaCheckU[18150:d5db] [com.apple.coreaudio:AMCP]  66827          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 18:29:26.398 Df MediaCheckU[18150:d545] perf: stall 60 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 60 ms
2026-12-14 18:29:26.523 Df MediaCheckU[18150:d545] perf: stall 91 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 91 ms
2026-12-14 18:29:26.538 E  MediaCheckU[18150:d5db] [com.apple.coreaudio:AMCP]  66827          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 18:29:26.538 E  MediaCheckU[18150:d5db] [com.apple.coreaudio:AMCP]  66827          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 18:29:26.638 E  MediaCheckU[18150:d5db] [com.apple.coreaudio:AMCP]  66827          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 18:29:26.900 E  MediaCheckU[18150:d5db] [com.apple.coreaudio:AMCP]  66827          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 18:29:28.260 Df MediaCheckU[18150:e518] [com.apple.coremedia:] <<<< FigVideoQueue >>>> FigVideoQueueGMStats: (0x112d2c010) 0 frames enqueued in the last 6 seconds; 0 were suspended. sbuf queue contains 0 frames (0.000 sec), max PTS: 0.000; LWM: 1.000 HWM: 2.000. Timebase time 5.967, rate 0.00. (pid 18150)
2026-12-14 18:29:34.260 Df MediaCheckU[18150:e844] [com.apple.coremedia:] <<<< FigVideoQueue >>>> FigVideoQueueGMStats: (0x112d2c010) 0 frames enqueued in the last 6 seconds; 0 were suspended. sbuf queue contains 0 frames (0.000 sec), max PTS: 0.000; LWM: 1.000 HWM: 2.000. Timebase time 5.967, rate 0.00. (pid 18150)
2026-12-14 18:29:40.261 Df MediaCheckU[18150:e90b] [com.apple.coremedia:] <<<< FigVideoQueue >>>> FigVideoQueueGMStats: (0x112d2c010) 0 frames enqueued in the last 6 seconds; 0 were suspended. sbuf queue contains 0 frames (0.000 sec), max PTS: 0.000; LWM: 1.000 HWM: 2.000. Timebase time 5.967, rate 0.00. (pid 18150)
2026-12-14 18:29:46.261 Df MediaCheckU[18150:e90b] [com.apple.coremedia:] <<<< FigVideoQueue >>>> FigVideoQueueGMStats: (0x112d2c010) 0 frames enqueued in the last 6 seconds; 0 were suspended. sbuf queue contains 0 frames (0.000 sec), max PTS: 0.000; LWM: 1.000 HWM: 2.000. Timebase time 5.967, rate 0.00. (pid 18150)
2026-12-14 18:29:47.876 E  MediaCheckU[18150:d5db] [com.apple.coreaudio:AMCP]  66827          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 18:29:52.260 Df MediaCheckU[18150:d57b] [com.apple.coremedia:] <<<< FigVideoQueue >>>> FigVideoQueueGMStats: (0x112d2c010) 0 frames enqueued in the last 6 seconds; 0 were suspended. sbuf queue contains 0 frames (0.000 sec), max PTS: 0.000; LWM: 1.000 HWM: 2.000. Timebase time 5.967, rate 0.00. (pid 18150)
2026-12-14 18:29:58.260 Df MediaCheckU[18150:eff6] [com.apple.coremedia:] <<<< FigVideoQueue >>>> FigVideoQueueGMStats: (0x112d2c010) 0 frames enqueued in the last 6 seconds; 0 were suspended. sbuf queue contains 0 frames (0.000 sec), max PTS: 0.000; LWM: 1.000 HWM: 2.000. Timebase time 5.967, rate 0.00. (pid 18150)
2026-12-14 18:30:04.261 Df MediaCheckU[18150:f15a] [com.apple.coremedia:] <<<< FigVideoQueue >>>> FigVideoQueueGMStats: (0x112d2c010) 0 frames enqueued in the last 6 seconds; 0 were suspended. sbuf queue contains 0 frames (0.000 sec), max PTS: 0.000; LWM: 1.000 HWM: 2.000. Timebase time 5.967, rate 0.00. (pid 18150)
2026-12-14 18:30:10.260 Df MediaCheckU[18150:d57e] [com.apple.coremedia:] <<<< FigVideoQueue >>>> FigVideoQueueGMStats: (0x112d2c010) 0 frames enqueued in the last 6 seconds; 0 were suspended. sbuf queue contains 0 frames (0.000 sec), max PTS: 0.000; LWM: 1.000 HWM: 2.000. Timebase time 5.967, rate 0.00. (pid 18150)
2026-12-14 18:30:16.260 Df MediaCheckU[18150:f63c] [com.apple.coremedia:] <<<< FigVideoQueue >>>> FigVideoQueueGMStats: (0x112d2c010) 0 frames enqueued in the last 6 seconds; 0 were suspended. sbuf queue contains 0 frames (0.000 sec), max PTS: 0.000; LWM: 1.000 HWM: 2.000. Timebase time 5.967, rate 0.00. (pid 18150)
2026-12-14 18:30:22.260 Df MediaCheckU[18150:d57e] [com.apple.coremedia:] <<<< FigVideoQueue >>>> FigVideoQueueGMStats: (0x112d2c010) 0 frames enqueued in the last 6 seconds; 0 were suspended. sbuf queue contains 0 frames (0.000 sec), max PTS: 0.000; LWM: 1.000 HWM: 2.000. Timebase time 5.967, rate 0.00. (pid 18150)
2026-12-14 18:30:28.260 Df MediaCheckU[18150:f9ab] [com.apple.coremedia:] <<<< FigVideoQueue >>>> FigVideoQueueGMStats: (0x112d2c010) 0 frames enqueued in the last 6 seconds; 0 were suspended. sbuf queue contains 0 frames (0.000 sec), max PTS: 0.000; LWM: 1.000 HWM: 2.000. Timebase time 5.967, rate 0.00. (pid 18150)
## where the time went
+0s start
+114s signed
+402s booted, home screen up
+431s installed
+442s launched
+551s watched 55s
+579s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+3s] AXe ready: v2.3.0-dirty
[+15s] Pillow ready
[+37s] frames.swift compiled
[+37s] all ready
