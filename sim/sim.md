SUMMARY: FAIL. launched, still running, crash reports 0, steps 1 ok / 3 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.opencamy (OpenCamY)
simulator: iPhone SE D4A45A9C-542C-41D1-95B4-4C3985FCF877
Mach-O 64-bit executable x86_64
com.duckyisc00l.opencamy: 29417
launched (try 1)
## input steps
input tool: axe v2.3.0-dirty
screen: 375x667 points (steps may give X and Y in points or as 50%)
trytap "OK": not there
shot 1-preview
tap 50% 92%
shot 2-after-photo
tap 28% 95% FAILED: Error: The input was refused. No input was sent.
shot 3-video-mode
tap 50% 92% FAILED: ci/sim/run.sh: line 14: 42605 Alarm clock: 14         perl -e 'alarm shift; exec @ARGV or exit 127' "$s" "$@"
shot 4-recording
tap 50% 92% FAILED: ci/sim/run.sh: line 14: 51196 Alarm clock: 14         perl -e 'alarm shift; exec @ARGV or exit 127' "$s" "$@"
shot 5-stopped
fps: median 5, p10 4, best 9 over 5 seconds of motion (261 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
## input errors (last lines)
Error: No translation object returned for simulator. This means you have likely specified a point onscreen that is invalid or invisible due to a fullscreen dialog
Error: No translation object returned for simulator. This means you have likely specified a point onscreen that is invalid or invisible due to a fullscreen dialog
ci/sim/run.sh: line 14: 34841 Alarm clock: 14         perl -e 'alarm shift; exec @ARGV or exit 127' "$s" "$@"
✓ Tap at (187.0, 613.0) completed successfully
Error: The input was refused. No input was sent.
ci/sim/run.sh: line 14: 42605 Alarm clock: 14         perl -e 'alarm shift; exec @ARGV or exit 127' "$s" "$@"
ci/sim/run.sh: line 14: 51196 Alarm clock: 14         perl -e 'alarm shift; exec @ARGV or exit 127' "$s" "$@"
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:9: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:10: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:41: droid-missing: system service location   [x2 similar]
sim-console.log:42: droid-missing: android.app.Activity.setRecentsScreenshotEnabled()   [x2 similar]
sim-applog.log:38: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:186: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/KA will willChange AVPlayer.currentItem
sim-applog.log:187: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/KA did willChange AVPlayer.currentItem
sim-applog.log:189: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/KA setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:190: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/KA will didChange AVPlayer.currentItem
sim-applog.log:191: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/KA did didChange AVPlayer.currentItem
sim-applog.log:210: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/UW will willChange AVPlayer.currentItem
sim-applog.log:211: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/UW did willChange AVPlayer.currentItem
sim-applog.log:213: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/UW setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:214: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/UW will didChange AVPlayer.currentItem
sim-applog.log:215: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/UW did didChange AVPlayer.currentItem
sim-applog.log:265: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:266: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:408: [com.apple.coremedia:] <<<< AVError >>>> AVLocalizedErrorWithUnderlyingOSStatus: Returning error (AVFoundationErrorDomain / -11800) status (-12784)   [x16 similar]
sim-applog.log:492: [com.apple.ttsasset:asset] Failed to get sandbox extensions
sim-applog.log:514: [com.apple.coremedia:player] <<<< FigFilePlayer >>>> itemfig_assetPropertyFailedToLoad: [0x11641a490] P/KA item 0x11706a600 I/CKI.01 failed to become ready for inspection while in play queue   [x6 similar]
sim-applog.log:516: [com.apple.coremedia:player] <<<< FigFilePlayer >>>> itemfig_assetPropertyFailedToLoad: [0x11651e8a0] P/UW item 0x11785bc00 I/RYC.01 failed to become ready for inspection while in play queue   [x6 similar]
sim-applog.log:555: [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_prepareWorkingItem2: [0x11641a490|P/KA] <0x11706a600|I/CKI.01> itemfig_rebuildRenderPipelinesAndBoss() failed with err=-12873
sim-applog.log:557: [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_prepareWorkingItem2: [0x11641a490|P/KA] <0x11706a600|I/CKI.01> posting FailedToBecomeReadyForPlayback due to error -12873
... and 6 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: image AppCompatImageButton#7f0900d8 -> switch_camera.png
perf: image AppCompatImageButton#7f0900d9 -> baseline_add_a_photo_white_48.png
perf: image AppCompatImageButton#7f0900a8 -> ic_pause_circle_outline_white_48dp.png
perf: image AppCompatImageButton#7f09004e -> baseline_close_white_48.png
perf: image AppCompatImageButton#7f0900da -> take_video.png
perf: image AppCompatImageButton#7f09007d -> baseline_photo_library_white_48.png
perf: image AppCompatImageButton#7f0900c5 -> settings.png
perf: image AppCompatImageButton#7f0900a9 -> popup.png
perf: image AppCompatImageButton#7f09006d -> ic_exposure_white_48dp.png
perf: image AppCompatImageButton#7f09006f -> exposure_unlocked.png
perf: image AppCompatImageButton#7f090101 -> white_balance_unlocked.png
perf: image AppCompatImageButton#7f09005f -> raw_off_icon.png
perf: image AppCompatImageButton#7f0900d5 -> ic_gps_fixed_white_48dp.png
perf: image AppCompatImageButton#7f0900ef -> baseline_text_fields_white_48.png
perf: image AppCompatImageButton#7f0900d2 -> ic_text_format_white_48dp.png
perf: image AppCompatImageButton#7f090079 -> key_visualizer.png
perf: image AppCompatImageButton#7f090045 -> auto_stabilise_icon.png
perf: image AppCompatImageButton#7f09005d -> flash_off.png
perf: image AppCompatImageButton#7f090074 -> ic_face_white_48dp.png
perf: image AppCompatImageButton#7f090044 -> ic_mic_white_48dp.png
perf: image AppCompatImageButton#7f09005e -> mobile_unlock_48px.png
perf: image AppCompatImageButton#7f0900ae -> motion_photos_on_48px.png
perf: image AppCompatImageView#7f09008e -> baseline_bluetooth_white_48.png
perf: image AppCompatImageButton#7f0900f7 -> baseline_delete_white_48.png
perf: image AppCompatImageButton#7f0900c6 -> share.png
perf: image AppCompatImageView#7f090070 -> ic_exposure_white_48dp.png
perf: image AppCompatImageView#7f09008b -> iso_icon.png
perf: image AppCompatImageView#7f090071 -> baseline_shutter_speed_white_48.png
perf: image AppCompatImageView#7f090102 -> ic_colorize_white_48dp.png
perf: media query images/media 0 rows in 17 ms
perf: media query images/media 0 rows in 1 ms
perf: media query video/media 0 rows in 0 ms
perf: media query video/media 0 rows in 0 ms
perf: image AppCompatImageButton#7f09007d -> baseline_photo_library_white_48.png
perf: first frame 21733 ms after launch, 2247 ms after main()
perf: stall 98 ms = app code (taps, posts) 43 ms (inflating 189 ms, 2 layouts), frame pass 8 ms (measure+layout 8 ms), drawing 106 ms (30 views), other 0 ms
perf:   by view class (own ms x calls): ScrollView 131 ms (measure 0.0 x4, layout 0.1 x2, create 0.9 x2, attach 130.1 x2); AppCompatImageButton 18 ms (measure 0.0 x12, layout 0.0 x6, create 8.0 x26, attach 10.3 x26); TextView 4 ms (measure 4.0 x4, layout 0.0 x2); FrameLayout 3 ms (measure 0.0 x12, layout 2.1 x6, create 0.3 x2, attach 1.1 x2); HorizontalWheelView 3 ms (create 2.7 x4, attach 0.8 x4); AppCompatImageView 3 ms (create 0.4 x5, attach 2.9 x5); RelativeLayout 1 ms (measure 0.1 x2, layout 0.4 x1, create 0.1 x5, attach 0.4 x5); AppCompatSeekBar 1 ms (measure 0.0 x2, layout 0.0 x1, create 0.8 x3, attach 0.3 x3)
perf: stall 488 ms = app code (taps, posts) 66 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 110 ms (27 views), other 311 ms
perf: stall 142 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 141 ms
perf: stall 295 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 294 ms
perf: 3 frames, main thread stalls 5 over 16.7 ms, 4 over 50 ms, longest 488.9 ms, runtime work 2873 us avg, 8390 us max | so far 1 s drawing, 5 stalls, 4 over 50 ms, longest 488.9 ms, work max 8390 us
perf: stall 80 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (1 views), other 79 ms
perf: stall 130 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 130 ms
perf: stall 65 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 65 ms
perf: stall 76 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 76 ms
perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 58 ms
perf: text input warmed in 160 ms
perf: stall 161 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 161 ms
perf: stall 160 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 159 ms
perf: stall 61 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 61 ms
perf: stall 128 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 128 ms
perf: warmed 39 view classes in 5348 ms (background)
perf: stall 143 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 143 ms
perf: stall 112 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 4 ms (1 views), other 107 ms
perf: stall 112 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (1 views), other 110 ms
perf: stall 306 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 306 ms
perf: slow draw 115 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
perf: stall 118 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 115 ms (1 views), other 2 ms
perf: stall 183 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 183 ms
perf: stall 79 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 79 ms
perf: stall 103 ms = app code (taps, posts) 100 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 3 ms
perf: stall 78 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 78 ms
perf: stall 93 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 93 ms
perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 52 ms
perf: stall 125 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 125 ms
perf: stall 66 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 66 ms
perf: slow draw 118 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
perf: stall 123 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 118 ms (1 views), other 4 ms
perf: stall 105 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 105 ms
perf: stall 81 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 81 ms
perf: stall 524 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 11 ms (1 views), other 512 ms
perf: stall 121 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 121 ms
perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 51 ms
perf: stall 64 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 64 ms
perf: stall 79 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 76 ms (1 views), other 2 ms
perf: stall 75 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 74 ms
perf: stall 72 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 72 ms
perf: stall 77 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 77 ms
perf: stall 138 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 137 ms
## last lines of the app's output
2026-12-14 21:00:29.172 OpenCamY[29417:80193] perf: stall 281 ms = app code (taps, posts) 251 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 29 ms
2026-12-14 21:00:30.710 OpenCamY[29417:80193] perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
2026-12-14 21:00:33.192 OpenCamY[29417:80193] perf: stall 68 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 68 ms
2026-12-14 21:00:33.439 OpenCamY[29417:80193] perf: stall 73 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (1 views), other 72 ms
2026-12-14 21:00:33.529 OpenCamY[29417:80193] perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 51 ms
2026-12-14 21:00:37.021 OpenCamY[29417:80193] perf: slow draw 128 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 21:00:57.770 OpenCamY[29417:80193] perf: slow draw 140 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 21:01:46.662 OpenCamY[29417:80193] av: surface showed 3000 frames
2026-12-14 21:01:48.207 OpenCamY[29417:80193] perf: slow draw 113 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 21:01:49.462 OpenCamY[29417:80193] perf: slow draw 118 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 21:03:33.843 OpenCamY[29417:80193] perf: slow draw 110 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 21:03:37.691 OpenCamY[29417:80438] perf: main thread busy 799 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:92
2026-12-14 21:03:38.323 OpenCamY[29417:80438] perf: main thread busy 1526 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:92
2026-12-14 21:03:39.096 OpenCamY[29417:80438] perf: main thread busy 2284 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:92
2026-12-14 21:03:39.896 OpenCamY[29417:80438] perf: main thread busy 3082 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:92
2026-12-14 21:03:41.187 OpenCamY[29417:80438] perf: main thread busy 750 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:92
2026-12-14 21:04:46.384 OpenCamY[29417:80193] perf: slow draw 104 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 21:04:56.795 OpenCamY[29417:80193] perf: slow draw 129 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 21:05:27.647 OpenCamY[29417:80438] perf: main thread busy 792 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:92
2026-12-14 21:06:18.818 OpenCamY[29417:80193] perf: slow draw 103 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 21:07:27.142 OpenCamY[29417:80193] perf: slow draw 125 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 21:07:44.722 OpenCamY[29417:80193] perf: tap to frame 29.1 ms (#ffffffff)
2026-12-14 21:07:44.750 OpenCamY[29417:80193] perf: 1 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 120.4 ms, runtime work 245 us avg, 245 us max | so far 2 s drawing, 1653 stalls, 333 over 50 ms, longest 488.9 ms, work max 8390 us
2026-12-14 21:08:29.010 OpenCamY[29417:80193] perf: slow draw 109 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 21:08:30.155 OpenCamY[29417:80193] perf: slow draw 307 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 21:08:45.663 OpenCamY[29417:80193] perf: slow draw 132 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 21:09:09.339 OpenCamY[29417:80193] perf: slow draw 102 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 21:09:56.728 OpenCamY[29417:80193] perf: slow draw 115 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 21:10:09.060 OpenCamY[29417:80438] perf: main thread busy 2236 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:92
2026-12-14 21:10:12.406 OpenCamY[29417:80438] perf: main thread busy 2263 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:92
2026-12-14 21:10:22.520 OpenCamY[29417:80438] perf: main thread busy 751 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:92
2026-12-14 21:10:25.807 OpenCamY[29417:80438] perf: main thread busy 806 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:92
2026-12-14 21:16:11.494 OpenCamY[29417:80438] perf: main thread busy 751 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:92
2026-12-14 21:16:15.022 OpenCamY[29417:80438] perf: main thread busy 3559 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:92
2026-12-14 21:30:51.012 OpenCamY[29417:80193] perf: slow draw 149 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 21:33:10.608 OpenCamY[29417:80193] perf: slow draw 128 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 21:33:12.051 OpenCamY[29417:80193] perf: slow draw 324 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 21:34:46.929 OpenCamY[29417:80193] perf: slow draw 634 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 21:36:57.271 OpenCamY[29417:80193] perf: slow draw 136 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 21:37:42.784 OpenCamY[29417:80193] perf: slow draw 116 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
## app's system log (last lines, full in sim-applog.log)
2026-12-14 21:27:55.456 Df OpenCamY[29417:20feb] [com.apple.ttsasset:catalog] Listing asset types: '[com.apple.MobileAsset.VoiceServices.CustomVoice]', filter: '[Available: true, Technology: custom]'
2026-12-14 21:27:55.474 Df OpenCamY[29417:20feb] [com.apple.ttsasset:catalog] #FactoryInstall listing assets for types: [com.apple.MobileAsset.VoiceServices.CustomVoice], filter: [Available: true, Technology: custom]
2026-12-14 21:27:55.474 Df OpenCamY[29417:20feb] [com.apple.ttsasset:catalog] #Local listing voices for types: [com.apple.MobileAsset.VoiceServices.CustomVoice], filter: [Available: true, Technology: custom]
2026-12-14 21:27:55.475 Df OpenCamY[29417:20feb] [com.apple.ttsasset:asset] Found '[com.apple.MobileAsset.VoiceServices.CustomVoice]' assets []
2026-12-14 21:27:55.477 Df OpenCamY[29417:20feb] [com.apple.Accessibility:AXAssetLoader] AXAssetsService being deallocated: <AXAssetsService: 0x6000002e5100>
2026-12-14 21:30:51.011 Df OpenCamY[29417:13941] perf: slow draw 149 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 21:33:10.607 Df OpenCamY[29417:13941] perf: slow draw 128 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 21:33:12.051 Df OpenCamY[29417:13941] perf: slow draw 324 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 21:34:46.929 Df OpenCamY[29417:13941] perf: slow draw 634 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 21:34:52.189 Df OpenCamY[29417:20feb] [com.apple.ttsasset:catalog] Listing asset types: '[com.apple.MobileAsset.VoiceServicesVocalizerVoice]', filter: '[Available: true, Technology: vocalizer]'
2026-12-14 21:34:52.224 E  OpenCamY[29417:20feb] [com.apple.ttsasset:catalog] Query for com.apple.MobileAsset.VoiceServicesVocalizerVoice failed: 2
2026-12-14 21:34:52.225 Df OpenCamY[29417:20feb] [com.apple.ttsasset:catalog] #FactoryInstall listing assets for types: [com.apple.MobileAsset.VoiceServicesVocalizerVoice], filter: [Available: true, Technology: vocalizer]
2026-12-14 21:34:52.226 Df OpenCamY[29417:20feb] [com.apple.ttsasset:catalog] #Local listing voices for types: [com.apple.MobileAsset.VoiceServicesVocalizerVoice], filter: [Available: true, Technology: vocalizer]
2026-12-14 21:34:52.227 Df OpenCamY[29417:20feb] [com.apple.ttsasset:asset] Found '[com.apple.MobileAsset.VoiceServicesVocalizerVoice]' assets []
2026-12-14 21:34:52.232 Df OpenCamY[29417:20feb] [com.apple.ttsasset:catalog] Listing asset types: '[com.apple.MobileAsset.VoiceServices.GryphonVoice]', filter: '[Available: true, Technology: gryphon]'
2026-12-14 21:34:52.238 E  OpenCamY[29417:20feb] [com.apple.ttsasset:catalog] Query for com.apple.MobileAsset.VoiceServices.GryphonVoice failed: 2
2026-12-14 21:34:52.239 Df OpenCamY[29417:20feb] [com.apple.ttsasset:catalog] #FactoryInstall listing assets for types: [com.apple.MobileAsset.VoiceServices.GryphonVoice], filter: [Available: true, Technology: gryphon]
2026-12-14 21:34:52.240 Df OpenCamY[29417:20feb] [com.apple.ttsasset:catalog] #Local listing voices for types: [com.apple.MobileAsset.VoiceServices.GryphonVoice], filter: [Available: true, Technology: gryphon]
2026-12-14 21:34:52.241 Df OpenCamY[29417:20feb] [com.apple.ttsasset:asset] Found '[com.apple.MobileAsset.VoiceServices.GryphonVoice]' assets []
2026-12-14 21:34:52.241 Df OpenCamY[29417:20feb] [com.apple.ttsasset:catalog] Listing asset types: '[com.apple.MobileAsset.VoiceServices.CustomVoice]', filter: '[Available: true, Technology: custom]'
2026-12-14 21:34:52.255 Df OpenCamY[29417:20feb] [com.apple.ttsasset:catalog] #FactoryInstall listing assets for types: [com.apple.MobileAsset.VoiceServices.CustomVoice], filter: [Available: true, Technology: custom]
2026-12-14 21:34:52.256 Df OpenCamY[29417:20feb] [com.apple.ttsasset:catalog] #Local listing voices for types: [com.apple.MobileAsset.VoiceServices.CustomVoice], filter: [Available: true, Technology: custom]
2026-12-14 21:34:52.256 Df OpenCamY[29417:20feb] [com.apple.ttsasset:asset] Found '[com.apple.MobileAsset.VoiceServices.CustomVoice]' assets []
2026-12-14 21:34:52.257 Df OpenCamY[29417:20feb] [com.apple.Accessibility:AXAssetLoader] AXAssetsService being deallocated: <AXAssetsService: 0x6000002de7c0>
2026-12-14 21:36:57.271 Df OpenCamY[29417:13941] perf: slow draw 136 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
## where the time went
+0s start
+6s signed
+221s booted, home screen up
+316s installed
+339s launched
+561s watched 30s
+562s input tool ready
+2232s steps done
+2589s recording turned into GIF and contact sheet
+2625s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+3s] AXe ready: v2.3.0-dirty
[+19s] Pillow ready
[+52s] frames.swift compiled
[+52s] all ready
