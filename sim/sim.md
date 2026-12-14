SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.opencamv (OpenCamV)
simulator: iPhone SE D4A45A9C-542C-41D1-95B4-4C3985FCF877
Mach-O 64-bit executable x86_64
com.duckyisc00l.opencamv: 27281
launched (try 1)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-console.log:9: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:10: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:41: droid-missing: system service location   [x2 similar]
sim-console.log:42: droid-missing: android.app.Activity.setRecentsScreenshotEnabled()   [x2 similar]
sim-console.log:43: droid-missing: android.speech.tts.TextToSpeech.<init>   [x2 similar]
sim-applog.log:28: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:184: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/AF will willChange AVPlayer.currentItem
sim-applog.log:185: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/AF did willChange AVPlayer.currentItem
sim-applog.log:187: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/AF setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:188: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/AF will didChange AVPlayer.currentItem
sim-applog.log:189: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/AF did didChange AVPlayer.currentItem
sim-applog.log:208: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/CN will willChange AVPlayer.currentItem
sim-applog.log:209: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/CN did willChange AVPlayer.currentItem
sim-applog.log:211: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/CN setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:212: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/CN will didChange AVPlayer.currentItem
sim-applog.log:213: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/CN did didChange AVPlayer.currentItem
sim-applog.log:260: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:261: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:263: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:413: [com.apple.coremedia:] <<<< AVError >>>> AVLocalizedErrorWithUnderlyingOSStatus: Returning error (AVFoundationErrorDomain / -11800) status (-12784)   [x16 similar]
sim-applog.log:502: [com.apple.coremedia:player] <<<< FigFilePlayer >>>> itemfig_assetPropertyFailedToLoad: [0x10bd14310] P/AF item 0x10e05b200 I/OLU.01 failed to become ready for inspection while in play queue   [x6 similar]
sim-applog.log:512: [com.apple.coremedia:player] <<<< FigFilePlayer >>>> itemfig_assetPropertyFailedToLoad: [0x10bf14f70] P/CN item 0x10f843000 I/RAH.01 failed to become ready for inspection while in play queue   [x6 similar]
sim-applog.log:527: [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_prepareWorkingItem2: [0x10bf14f70|P/CN] <0x10f843000|I/RAH.01> itemfig_rebuildRenderPipelinesAndBoss() failed with err=-12873
... and 4 more distinct errors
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
perf: media query images/media 0 rows in 11 ms
perf: media query images/media 0 rows in 0 ms
perf: media query video/media 0 rows in 1 ms
perf: media query video/media 0 rows in 0 ms
perf: image AppCompatImageButton#7f09007d -> baseline_photo_library_white_48.png
perf: first frame 15777 ms after launch, 2444 ms after main()
perf: stall 219 ms = app code (taps, posts) 20 ms (inflating 141 ms, 2 layouts), frame pass 11 ms (measure+layout 10 ms), drawing 218 ms (30 views), other 0 ms
perf:   by view class (own ms x calls): ScrollView 90 ms (measure 0.0 x4, layout 0.2 x2, create 0.3 x2, attach 89.6 x2); AppCompatImageButton 25 ms (measure 0.0 x12, layout 0.0 x6, create 8.8 x26, attach 16.9 x26); AppCompatImageView 4 ms (create 1.0 x5, attach 3.8 x5); TextView 4 ms (measure 4.4 x4, layout 0.0 x2); FrameLayout 3 ms (measure 0.0 x12, layout 3.0 x6, create 0.2 x2, attach 0.6 x2); HorizontalWheelView 2 ms (create 1.6 x4, attach 0.9 x4); AppCompatSeekBar 2 ms (measure 0.0 x2, layout 0.0 x1, create 1.3 x3, attach 1.0 x3); RelativeLayout 2 ms (measure 0.0 x2, layout 1.2 x1, create 0.2 x5, attach 0.8 x5)
perf: stall 237 ms = app code (taps, posts) 163 ms (inflating 0 ms, 0 layouts), frame pass 1 ms (measure+layout 1 ms), drawing 29 ms (27 views), other 44 ms
perf: stall 260 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (2 views), other 260 ms
perf: stall 75 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 74 ms
perf: 2 frames, main thread stalls 4 over 16.7 ms, 4 over 50 ms, longest 260.8 ms, runtime work 6091 us avg, 11157 us max | so far 1 s drawing, 4 stalls, 4 over 50 ms, longest 260.8 ms, work max 11157 us
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.1 ms, runtime work 123 us avg, 123 us max | so far 2 s drawing, 4 stalls, 4 over 50 ms, longest 260.8 ms, work max 11157 us
perf: text input warmed in 52 ms
perf: stall 63 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 63 ms
perf: warmed 39 view classes in 131 ms (background)
perf: stall 152 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 152 ms
perf: stall 168 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 168 ms
perf: stall 258 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 258 ms
perf: stall 137 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 137 ms
perf: stall 139 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 139 ms
perf: stall 146 ms = app code (taps, posts) 128 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 7 ms (1 views), other 10 ms
perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 53 ms
perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 52 ms
perf: stall 126 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 126 ms
perf: stall 140 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 140 ms
perf: stall 62 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 62 ms
perf: stall 112 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 93 ms (1 views), other 19 ms
perf: stall 159 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 3 ms (1 views), other 155 ms
perf: stall 64 ms = app code (taps, posts) 1 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 61 ms (1 views), other 1 ms
perf: slow draw 123 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
perf: stall 125 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 123 ms (1 views), other 2 ms
perf: stall 134 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 134 ms
perf: stall 95 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 95 ms
perf: stall 235 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 235 ms
perf: stall 102 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (1 views), other 99 ms
perf: stall 113 ms = app code (taps, posts) 5 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 69 ms (1 views), other 38 ms
perf: stall 91 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 5 ms (1 views), other 85 ms
perf: stall 63 ms = app code (taps, posts) 1 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 22 ms (1 views), other 40 ms
perf: stall 162 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 162 ms
perf: stall 67 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 67 ms
perf: stall 64 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 5 ms (1 views), other 58 ms
## last lines of the app's output
2026-12-14 19:03:16.889 OpenCamV[27281:74995] perf: stall 237 ms = app code (taps, posts) 163 ms (inflating 0 ms, 0 layouts), frame pass 1 ms (measure+layout 1 ms), drawing 29 ms (27 views), other 44 ms
2026-12-14 19:03:16.967 OpenCamV[27281:74995] av: surface showed 1 frames
2026-12-14 19:03:17.151 OpenCamV[27281:74995] perf: stall 260 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (2 views), other 260 ms
2026-12-14 19:03:17.225 OpenCamV[27281:74995] perf: stall 75 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 74 ms
2026-12-14 19:03:17.327 OpenCamV[27281:74995] SoundPool: /Users/runner/Library/Developer/CoreSimulator/Devices/D4A45A9C-542C-41D1-95B4-4C3985FCF877/data/Containers/Bundle/Application/2ECA5A2F-F7A5-426F-9A80-6B4BAEA9993E/OpenCamV.app/droid/res/raw/mybeep.ogg: Operation Stopped
2026-12-14 19:03:17.328 OpenCamV[27281:74995] SoundPool: /Users/runner/Library/Developer/CoreSimulator/Devices/D4A45A9C-542C-41D1-95B4-4C3985FCF877/data/Containers/Bundle/Application/2ECA5A2F-F7A5-426F-9A80-6B4BAEA9993E/OpenCamV.app/droid/res/raw/mybeep_hi.ogg: Operation Stopped
2026-12-14 19:03:17.434 OpenCamV[27281:74995] perf: 2 frames, main thread stalls 4 over 16.7 ms, 4 over 50 ms, longest 260.8 ms, runtime work 6091 us avg, 11157 us max | so far 1 s drawing, 4 stalls, 4 over 50 ms, longest 260.8 ms, work max 11157 us
2026-12-14 19:03:18.437 OpenCamV[27281:74995] perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.1 ms, runtime work 123 us avg, 123 us max | so far 2 s drawing, 4 stalls, 4 over 50 ms, longest 260.8 ms, work max 11157 us
2026-12-14 19:03:19.180 OpenCamV[27281:74995] perf: text input warmed in 52 ms
2026-12-14 19:03:19.188 OpenCamV[27281:74995] perf: stall 63 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 63 ms
2026-12-14 19:03:20.565 OpenCamV[27281:75064] perf: warmed 39 view classes in 131 ms (background)
2026-12-14 19:03:22.492 OpenCamV[27281:75346] D/ProfileInstaller: Installing profile for net.sourceforge.opencamera
2026-12-14 19:03:27.078 OpenCamV[27281:74995] av: surface showed 300 frames
2026-12-14 19:03:36.686 OpenCamV[27281:74995] perf: stall 152 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 152 ms
2026-12-14 19:03:40.603 OpenCamV[27281:74995] perf: stall 168 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 168 ms
2026-12-14 19:03:44.950 OpenCamV[27281:74995] perf: stall 258 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 258 ms
2026-12-14 19:03:53.968 OpenCamV[27281:74995] perf: stall 137 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 137 ms
2026-12-14 19:03:55.096 OpenCamV[27281:74995] perf: stall 139 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 139 ms
2026-12-14 19:04:12.144 OpenCamV[27281:74995] perf: stall 146 ms = app code (taps, posts) 128 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 7 ms (1 views), other 10 ms
2026-12-14 19:04:12.535 OpenCamV[27281:74995] perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 53 ms
2026-12-14 19:04:20.500 OpenCamV[27281:74995] perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 52 ms
2026-12-14 19:04:20.653 OpenCamV[27281:74995] perf: stall 126 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 126 ms
2026-12-14 19:04:21.282 OpenCamV[27281:74995] perf: stall 140 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 140 ms
2026-12-14 19:04:25.818 OpenCamV[27281:74995] perf: stall 62 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 62 ms
2026-12-14 19:04:27.485 OpenCamV[27281:74995] perf: stall 112 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 93 ms (1 views), other 19 ms
2026-12-14 19:04:28.676 OpenCamV[27281:74995] perf: stall 159 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 3 ms (1 views), other 155 ms
2026-12-14 19:04:40.506 OpenCamV[27281:74995] perf: stall 64 ms = app code (taps, posts) 1 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 61 ms (1 views), other 1 ms
2026-12-14 19:04:52.721 OpenCamV[27281:74995] perf: slow draw 123 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 19:04:52.723 OpenCamV[27281:74995] perf: stall 125 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 123 ms (1 views), other 2 ms
2026-12-14 19:04:57.356 OpenCamV[27281:74995] perf: stall 134 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 134 ms
2026-12-14 19:05:09.994 OpenCamV[27281:74995] perf: stall 95 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 95 ms
2026-12-14 19:05:11.649 OpenCamV[27281:74995] av: surface showed 3000 frames
2026-12-14 19:05:20.356 OpenCamV[27281:74995] perf: stall 235 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 235 ms
2026-12-14 19:06:00.321 OpenCamV[27281:74995] perf: stall 102 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (1 views), other 99 ms
2026-12-14 19:06:00.429 OpenCamV[27281:74995] perf: stall 113 ms = app code (taps, posts) 5 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 69 ms (1 views), other 38 ms
2026-12-14 19:06:00.761 OpenCamV[27281:74995] perf: stall 91 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 5 ms (1 views), other 85 ms
2026-12-14 19:06:00.824 OpenCamV[27281:74995] perf: stall 63 ms = app code (taps, posts) 1 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 22 ms (1 views), other 40 ms
2026-12-14 19:06:00.987 OpenCamV[27281:74995] perf: stall 162 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 162 ms
2026-12-14 19:06:09.250 OpenCamV[27281:74995] perf: stall 67 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 67 ms
2026-12-14 19:06:20.537 OpenCamV[27281:74995] perf: stall 64 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 5 ms (1 views), other 58 ms
## app's system log (last lines, full in sim-applog.log)
2026-12-14 19:03:40.387 Df OpenCamV[27281:124f3] perf: stall 168 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 168 ms
2026-12-14 19:03:44.731 Df OpenCamV[27281:124f3] perf: stall 258 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 258 ms
2026-12-14 19:03:53.745 Df OpenCamV[27281:124f3] perf: stall 137 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 137 ms
2026-12-14 19:03:54.872 Df OpenCamV[27281:124f3] perf: stall 139 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 139 ms
2026-12-14 19:04:11.911 Df OpenCamV[27281:124f3] perf: stall 146 ms = app code (taps, posts) 128 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 7 ms (1 views), other 10 ms
2026-12-14 19:04:12.303 Df OpenCamV[27281:124f3] perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 53 ms
2026-12-14 19:04:20.263 Df OpenCamV[27281:124f3] perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 52 ms
2026-12-14 19:04:20.417 Df OpenCamV[27281:124f3] perf: stall 126 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 126 ms
2026-12-14 19:04:21.045 Df OpenCamV[27281:124f3] perf: stall 140 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 140 ms
2026-12-14 19:04:25.579 Df OpenCamV[27281:124f3] perf: stall 62 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 62 ms
2026-12-14 19:04:27.245 Df OpenCamV[27281:124f3] perf: stall 112 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 93 ms (1 views), other 19 ms
2026-12-14 19:04:28.436 Df OpenCamV[27281:124f3] perf: stall 159 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 3 ms (1 views), other 155 ms
2026-12-14 19:04:40.266 Df OpenCamV[27281:124f3] perf: stall 64 ms = app code (taps, posts) 1 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 61 ms (1 views), other 1 ms
2026-12-14 19:04:52.481 Df OpenCamV[27281:124f3] perf: slow draw 123 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 19:04:52.483 Df OpenCamV[27281:124f3] perf: stall 125 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 123 ms (1 views), other 2 ms
2026-12-14 19:04:57.116 Df OpenCamV[27281:124f3] perf: stall 134 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 134 ms
2026-12-14 19:05:09.754 Df OpenCamV[27281:124f3] perf: stall 95 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 95 ms
2026-12-14 19:05:11.409 Df OpenCamV[27281:124f3] av: surface showed 3000 frames
2026-12-14 19:05:20.116 Df OpenCamV[27281:124f3] perf: stall 235 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 235 ms
2026-12-14 19:06:00.081 Df OpenCamV[27281:124f3] perf: stall 102 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (1 views), other 99 ms
2026-12-14 19:06:00.189 Df OpenCamV[27281:124f3] perf: stall 113 ms = app code (taps, posts) 5 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 69 ms (1 views), other 38 ms
2026-12-14 19:06:00.521 Df OpenCamV[27281:124f3] perf: stall 91 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 5 ms (1 views), other 85 ms
2026-12-14 19:06:00.584 Df OpenCamV[27281:124f3] perf: stall 63 ms = app code (taps, posts) 1 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 22 ms (1 views), other 40 ms
2026-12-14 19:06:00.747 Df OpenCamV[27281:124f3] perf: stall 162 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 162 ms
2026-12-14 19:06:09.010 Df OpenCamV[27281:124f3] perf: stall 67 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 67 ms
## where the time went
+0s start
+150s signed
+515s booted, home screen up
+552s installed
+567s launched
+729s watched 30s
+757s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+4s] AXe ready: v2.3.0-dirty
[+21s] Pillow ready
[+64s] frames.swift compiled
[+64s] all ready
