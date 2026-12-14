SUMMARY: FAIL. launched, still running, crash reports 0, steps 4 ok / 1 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.opencamz (OpenCamZ)
simulator: iPhone SE D4A45A9C-542C-41D1-95B4-4C3985FCF877
Mach-O 64-bit executable x86_64
com.duckyisc00l.opencamz: 39149
launched (try 1)
## input steps
input tool: axe v2.3.0-dirty
screen: 375x667 points (steps may give X and Y in points or as 50%)
trytap "OK": not there
tap 82% 68%
shot 1-preview
tap 50% 92% FAILED: ci/sim/run.sh: line 14: 45537 Alarm clock: 14         perl -e 'alarm shift; exec @ARGV or exit 127' "$s" "$@"
shot 2-after-photo
tap 28% 95%
shot 3-video-mode
tap 50% 92%
shot 4-recording
tap 50% 92%
shot 5-stopped
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
## input errors (last lines)
Error: No translation object returned for simulator. This means you have likely specified a point onscreen that is invalid or invisible due to a fullscreen dialog
ci/sim/run.sh: line 14: 43224 Alarm clock: 14         perl -e 'alarm shift; exec @ARGV or exit 127' "$s" "$@"
ci/sim/run.sh: line 14: 43850 Alarm clock: 14         perl -e 'alarm shift; exec @ARGV or exit 127' "$s" "$@"
✓ Tap at (307.0, 453.0) completed successfully
ci/sim/run.sh: line 14: 45537 Alarm clock: 14         perl -e 'alarm shift; exec @ARGV or exit 127' "$s" "$@"
✓ Tap at (105.0, 633.0) completed successfully
✓ Tap at (187.0, 613.0) completed successfully
✓ Tap at (187.0, 613.0) completed successfully
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:9: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:10: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:40: droid-missing: system service location   [x2 similar]
sim-console.log:42: droid-missing: android.app.Activity.setRecentsScreenshotEnabled()   [x2 similar]
sim-console.log:181: droid-toast: Error, video file may be corrupted   [x2 similar]
sim-applog.log:38: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:190: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/MC will willChange AVPlayer.currentItem
sim-applog.log:191: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/MC did willChange AVPlayer.currentItem
sim-applog.log:193: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/MC setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:194: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/MC will didChange AVPlayer.currentItem
sim-applog.log:195: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/MC did didChange AVPlayer.currentItem
sim-applog.log:217: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/JL will willChange AVPlayer.currentItem
sim-applog.log:219: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/JL did willChange AVPlayer.currentItem
sim-applog.log:222: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/JL setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:223: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/JL will didChange AVPlayer.currentItem
sim-applog.log:224: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/JL did didChange AVPlayer.currentItem
sim-applog.log:263: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:267: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:268: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:397: [com.apple.ttsasset:asset] Failed to get sandbox extensions
sim-applog.log:408: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
sim-applog.log:409: [com.apple.ttsasset:catalog] Query for com.apple.MobileAsset.VoiceServicesVocalizerVoice failed: 2   [x7 similar]
sim-applog.log:411: [com.apple.ttsasset:asset] #FactoryInstall Unable to query results, error: 5
... and 10 more distinct errors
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
perf: media query images/media 0 rows in 24 ms
perf: media query images/media 0 rows in 1 ms
perf: media query video/media 0 rows in 1 ms
perf: media query video/media 0 rows in 1 ms
perf: image AppCompatImageButton#7f09007d -> baseline_photo_library_white_48.png
perf: first frame 15222 ms after launch, 2238 ms after main()
perf: stall 81 ms = app code (taps, posts) 12 ms (inflating 81 ms, 2 layouts), frame pass 9 ms (measure+layout 8 ms), drawing 131 ms (29 views), other 0 ms
perf:   by view class (own ms x calls): ScrollView 32 ms (measure 0.0 x4, layout 0.1 x2, create 0.2 x2, attach 31.6 x2); AppCompatImageButton 20 ms (measure 0.0 x12, layout 0.0 x6, create 7.4 x26, attach 13.2 x26); HorizontalWheelView 10 ms (create 9.3 x4, attach 0.6 x4); TextView 4 ms (measure 4.1 x4, layout 0.0 x2); AppCompatImageView 3 ms (create 0.4 x5, attach 2.7 x5); FrameLayout 3 ms (measure 0.0 x12, layout 2.3 x6, create 0.1 x2, attach 0.5 x2); AppCompatSeekBar 1 ms (measure 0.0 x2, layout 0.0 x1, create 1.0 x3, attach 0.6 x3); RelativeLayout 1 ms (measure 0.0 x2, layout 0.4 x1, create 0.1 x5, attach 0.4 x5)
perf: warmed 39 view classes in 257 ms (background)
perf: stall 284 ms = app code (taps, posts) 210 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 29 ms (27 views), other 44 ms
perf: 2 frames, main thread stalls 7 over 16.7 ms, 2 over 50 ms, longest 284.7 ms, runtime work 5022 us avg, 9654 us max | so far 1 s drawing, 7 stalls, 2 over 50 ms, longest 284.7 ms, work max 9654 us
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.8 ms, runtime work 1181 us avg, 1181 us max | so far 2 s drawing, 7 stalls, 2 over 50 ms, longest 284.7 ms, work max 9654 us
perf: text input warmed in 63 ms
perf: stall 64 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 64 ms
perf: stall 65 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 64 ms (1 views), other 0 ms
perf: stall 106 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 106 ms
perf: stall 70 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 70 ms
perf: stall 125 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 125 ms
perf: stall 269 ms = app code (taps, posts) 20 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (1 views), other 247 ms
perf: stall 104 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 104 ms
perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
perf: stall 90 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 90 ms
perf: stall 61 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 57 ms (1 views), other 4 ms
perf: stall 64 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 64 ms
perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
perf: stall 83 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 82 ms (1 views), other 0 ms
perf: stall 65 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 65 ms
perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 57 ms
perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
perf: stall 345 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 5 ms (1 views), other 339 ms
perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 55 ms
perf: stall 70 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 66 ms (1 views), other 4 ms
perf: stall 88 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 87 ms
perf: stall 115 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 115 ms
perf: stall 91 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 90 ms
perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 58 ms
perf: stall 125 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 125 ms
perf: stall 113 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 113 ms
perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
perf: stall 75 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 75 ms
perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 59 ms
perf: stall 64 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 64 ms
perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (1 views), other 57 ms
perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (1 views), other 51 ms
perf: stall 80 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 80 ms
perf: slow draw 135 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
perf: stall 176 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 135 ms (1 views), other 40 ms
perf: stall 254 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 254 ms
perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
perf: stall 154 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 153 ms
## last lines of the app's output
2026-12-14 22:22:26.233 OpenCamZ[39149:103483] perf: slow draw 123 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 22:24:11.965 OpenCamZ[39149:103483] perf: slow draw 144 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 22:24:34.859 OpenCamZ[39149:103483] perf: slow draw 343 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 22:24:50.406 OpenCamZ[39149:103483] perf: slow draw 142 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 22:25:08.707 OpenCamZ[39149:103483] perf: slow draw 186 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 22:25:16.120 OpenCamZ[39149:103483] perf: slow draw 127 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 22:25:21.209 OpenCamZ[39149:103483] perf: slow draw 171 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 22:25:26.638 OpenCamZ[39149:103483] perf: slow draw 154 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 22:25:27.040 OpenCamZ[39149:103483] perf: slow draw 106 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
2026-12-14 22:25:39.946 OpenCamZ[39149:103483] camera: preview 640x480 on screen
2026-12-14 22:25:39.948 OpenCamZ[39149:103483] camera: preview 640x480 on screen
2026-12-14 22:25:39.975 OpenCamZ[39149:103483] perf: image AppCompatImageButton#7f0900da -> take_photo.png
2026-12-14 22:25:40.018 OpenCamZ[39149:103483] perf: tap to frame 208.9 ms (Switch to video mode)
2026-12-14 22:25:40.018 OpenCamZ[39149:103763] av: camera 0 opened (test pattern, no camera here)
2026-12-14 22:25:40.019 OpenCamZ[39149:103483] camera: camera 0 (test pattern) opened (old camera API)
2026-12-14 22:25:40.051 OpenCamZ[39149:103483] camera: preview 1280x720 on screen
2026-12-14 22:25:40.082 OpenCamZ[39149:103483] camera: preview 1280x720 on screen
2026-12-14 22:25:40.085 OpenCamZ[39149:103483] camera: preview 1280x720 on screen
2026-12-14 22:25:41.015 OpenCamZ[39149:103483] perf: 3 frames, main thread stalls 6 over 16.7 ms, 3 over 50 ms, longest 126.9 ms, runtime work 2663 us avg, 7705 us max | so far 4 s drawing, 1683 stalls, 404 over 50 ms, longest 284.7 ms, work max 9654 us
2026-12-14 22:25:53.132 OpenCamZ[39149:103659] perf: main thread busy 10239 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:92
2026-12-14 22:25:55.328 OpenCamZ[39149:103659] perf: main thread busy 752 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:92
2026-12-14 22:26:02.783 OpenCamZ[39149:103659] perf: main thread busy 796 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:92
2026-12-14 22:26:03.837 OpenCamZ[39149:103483] perf: slow draw 149 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 727x1294
2026-12-14 22:26:04.092 OpenCamZ[39149:103483] perf: slow draw 145 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 727x1294
2026-12-14 22:27:35.491 OpenCamZ[39149:103483] MediaRecorder: recording its camera to /Users/runner/Library/Developer/CoreSimulator/Devices/D4A45A9C-542C-41D1-95B4-4C3985FCF877/data/Containers/Data/Application/EE60CDD0-8E3D-46F8-8D54-253721057050/Documents/droid-data/external/DCIM/OpenCamera/VID_20261214_222735.mp4
2026-12-14 22:27:35.525 OpenCamZ[39149:103483] perf: tap to frame 58.0 ms (Start recording video)
2026-12-14 22:27:36.023 OpenCamZ[39149:103483] perf: 1 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 39.0 ms, runtime work 317 us avg, 317 us max | so far 5 s drawing, 1921 stalls, 480 over 50 ms, longest 284.7 ms, work max 9654 us
2026-12-14 22:27:52.707 OpenCamZ[39149:103659] perf: main thread busy 798 ms, at: Object.wait < IosAv$IWriter.mic:224 < IosAv$IWriter.finish:310 < MediaRecorder.stop:172 < Preview.stopVideo < Preview.takePicturePressed < MainActivity.takePicturePressed < MainActivity.takePicture < MainActivity.clickedTakePhoto < Method.internalInvoke < Method.invoke:591 < AppCompatViewInflater$DeclaredOnClickListener.onClick < View$5.run:418 < Droid.guard:248 < View.performClick:418 < View$2.run:185 < IosBackend.guard:119 < INode.ended0:211 < INode.ended:199 < INode$Paint.touchesEnded:266 < INode$Paint.$cb$touchesEnded$withEvent$ < UIApplication.main < UIApplication.main:442 < Main.main:92
2026-12-14 22:27:53.412 OpenCamZ[39149:103659] perf: main thread busy 1507 ms, at: Object.wait < IosAv$IWriter.mic:224 < IosAv$IWriter.finish:310 < MediaRecorder.stop:172 < Preview.stopVideo < Preview.takePicturePressed < MainActivity.takePicturePressed < MainActivity.takePicture < MainActivity.clickedTakePhoto < Method.internalInvoke < Method.invoke:591 < AppCompatViewInflater$DeclaredOnClickListener.onClick < View$5.run:418 < Droid.guard:248 < View.performClick:418 < View$2.run:185 < IosBackend.guard:119 < INode.ended0:211 < INode.ended:199 < INode$Paint.touchesEnded:266 < INode$Paint.$cb$touchesEnded$withEvent$ < UIApplication.main < UIApplication.main:442 < Main.main:92
2026-12-14 22:27:54.119 OpenCamZ[39149:103659] perf: main thread busy 2213 ms, at: Object.wait < IosAv$IWriter.mic:224 < IosAv$IWriter.finish:310 < MediaRecorder.stop:172 < Preview.stopVideo < Preview.takePicturePressed < MainActivity.takePicturePressed < MainActivity.takePicture < MainActivity.clickedTakePhoto < Method.internalInvoke < Method.invoke:591 < AppCompatViewInflater$DeclaredOnClickListener.onClick < View$5.run:418 < Droid.guard:248 < View.performClick:418 < View$2.run:185 < IosBackend.guard:119 < INode.ended0:211 < INode.ended:199 < INode$Paint.touchesEnded:266 < INode$Paint.$cb$touchesEnded$withEvent$ < UIApplication.main < UIApplication.main:442 < Main.main:92
2026-12-14 22:27:54.826 OpenCamZ[39149:103659] perf: main thread busy 2920 ms, at: Object.wait < IosAv$IWriter.mic:224 < IosAv$IWriter.finish:310 < MediaRecorder.stop:172 < Preview.stopVideo < Preview.takePicturePressed < MainActivity.takePicturePressed < MainActivity.takePicture < MainActivity.clickedTakePhoto < Method.internalInvoke < Method.invoke:591 < AppCompatViewInflater$DeclaredOnClickListener.onClick < View$5.run:418 < Droid.guard:248 < View.performClick:418 < View$2.run:185 < IosBackend.guard:119 < INode.ended0:211 < INode.ended:199 < INode$Paint.touchesEnded:266 < INode$Paint.$cb$touchesEnded$withEvent$ < UIApplication.main < UIApplication.main:442 < Main.main:92
2026-12-14 22:27:55.539 OpenCamZ[39149:103659] perf: main thread busy 3633 ms, at: Object.wait < IosAv$IWriter.mic:224 < IosAv$IWriter.finish:310 < MediaRecorder.stop:172 < Preview.stopVideo < Preview.takePicturePressed < MainActivity.takePicturePressed < MainActivity.takePicture < MainActivity.clickedTakePhoto < Method.internalInvoke < Method.invoke:591 < AppCompatViewInflater$DeclaredOnClickListener.onClick < View$5.run:418 < Droid.guard:248 < View.performClick:418 < View$2.run:185 < IosBackend.guard:119 < INode.ended0:211 < INode.ended:199 < INode$Paint.touchesEnded:266 < INode$Paint.$cb$touchesEnded$withEvent$ < UIApplication.main < UIApplication.main:442 < Main.main:92
2026-12-14 22:27:56.247 OpenCamZ[39149:103659] perf: main thread busy 4341 ms, at: Object.wait < IosAv$IWriter.mic:224 < IosAv$IWriter.finish:310 < MediaRecorder.stop:172 < Preview.stopVideo < Preview.takePicturePressed < MainActivity.takePicturePressed < MainActivity.takePicture < MainActivity.clickedTakePhoto < Method.internalInvoke < Method.invoke:591 < AppCompatViewInflater$DeclaredOnClickListener.onClick < View$5.run:418 < Droid.guard:248 < View.performClick:418 < View$2.run:185 < IosBackend.guard:119 < INode.ended0:211 < INode.ended:199 < INode$Paint.touchesEnded:266 < INode$Paint.$cb$touchesEnded$withEvent$ < UIApplication.main < UIApplication.main:442 < Main.main:92
2026-12-14 22:27:56.773 OpenCamZ[39149:103483] MediaRecorder: no camera frames were recorded
2026-12-14 22:27:56.776 OpenCamZ[39149:103483] droid-toast: Error, video file may be corrupted
2026-12-14 22:27:56.792 OpenCamZ[39149:103483] perf: tap redrew nothing in the runtime within 300 ms (Stop recording video: a native control, or nothing to change)
2026-12-14 22:27:57.793 OpenCamZ[39149:103483] perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 16.4 ms, runtime work 1263 us avg, 1263 us max | so far 6 s drawing, 1928 stalls, 481 over 50 ms, longest 284.7 ms, work max 9654 us
2026-12-14 22:27:58.795 OpenCamZ[39149:103483] perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.9 ms, runtime work 127 us avg, 127 us max | so far 7 s drawing, 1928 stalls, 481 over 50 ms, longest 284.7 ms, work max 9654 us
2026-12-14 22:29:45.800 OpenCamZ[39149:103483] perf: slow draw 169 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 727x1294
2026-12-14 22:30:44.118 OpenCamZ[39149:103659] perf: main thread busy 746 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:92
## app's system log (last lines, full in sim-applog.log)
2026-12-14 22:34:04.401 E  OpenCamZ[39149:19529] [com.apple.coreaudio:AMCP] 3456783          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 22:34:04.478 E  OpenCamZ[39149:19529] [com.apple.coreaudio:AMCP] 3456783          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 22:34:05.404 E  OpenCamZ[39149:19529] [com.apple.coreaudio:AMCP] 3456783          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 22:34:06.655 E  OpenCamZ[39149:19529] [com.apple.coreaudio:AMCP] 3456783          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 22:34:07.547 Df OpenCamZ[39149:1ea57] [com.apple.ttsasset:catalog] Listing asset types: '[com.apple.MobileAsset.VoiceServicesVocalizerVoice]', filter: '[Technology: vocalizer, Available: true]'
2026-12-14 22:34:07.575 E  OpenCamZ[39149:1ea57] [com.apple.ttsasset:catalog] Query for com.apple.MobileAsset.VoiceServicesVocalizerVoice failed: 2
2026-12-14 22:34:07.576 Df OpenCamZ[39149:1ea57] [com.apple.ttsasset:catalog] #FactoryInstall listing assets for types: [com.apple.MobileAsset.VoiceServicesVocalizerVoice], filter: [Technology: vocalizer, Available: true]
2026-12-14 22:34:07.577 Df OpenCamZ[39149:1ea57] [com.apple.ttsasset:catalog] #Local listing voices for types: [com.apple.MobileAsset.VoiceServicesVocalizerVoice], filter: [Technology: vocalizer, Available: true]
2026-12-14 22:34:07.577 Df OpenCamZ[39149:1ea57] [com.apple.ttsasset:asset] Found '[com.apple.MobileAsset.VoiceServicesVocalizerVoice]' assets []
2026-12-14 22:34:07.598 Df OpenCamZ[39149:1ea57] [com.apple.ttsasset:catalog] Listing asset types: '[com.apple.MobileAsset.VoiceServices.GryphonVoice]', filter: '[Technology: gryphon, Available: true]'
2026-12-14 22:34:07.630 E  OpenCamZ[39149:1ea57] [com.apple.ttsasset:catalog] Query for com.apple.MobileAsset.VoiceServices.GryphonVoice failed: 2
2026-12-14 22:34:07.631 Df OpenCamZ[39149:1ea57] [com.apple.ttsasset:catalog] #FactoryInstall listing assets for types: [com.apple.MobileAsset.VoiceServices.GryphonVoice], filter: [Technology: gryphon, Available: true]
2026-12-14 22:34:07.632 Df OpenCamZ[39149:1ea57] [com.apple.ttsasset:catalog] #Local listing voices for types: [com.apple.MobileAsset.VoiceServices.GryphonVoice], filter: [Technology: gryphon, Available: true]
2026-12-14 22:34:07.632 Df OpenCamZ[39149:1ea57] [com.apple.ttsasset:asset] Found '[com.apple.MobileAsset.VoiceServices.GryphonVoice]' assets []
2026-12-14 22:34:07.633 Df OpenCamZ[39149:1ea57] [com.apple.ttsasset:catalog] Listing asset types: '[com.apple.MobileAsset.VoiceServices.CustomVoice]', filter: '[Available: true, Technology: custom]'
2026-12-14 22:34:07.671 Df OpenCamZ[39149:1ea57] [com.apple.ttsasset:catalog] #FactoryInstall listing assets for types: [com.apple.MobileAsset.VoiceServices.CustomVoice], filter: [Available: true, Technology: custom]
2026-12-14 22:34:07.672 Df OpenCamZ[39149:1ea57] [com.apple.ttsasset:catalog] #Local listing voices for types: [com.apple.MobileAsset.VoiceServices.CustomVoice], filter: [Available: true, Technology: custom]
2026-12-14 22:34:07.672 Df OpenCamZ[39149:1ea57] [com.apple.ttsasset:asset] Found '[com.apple.MobileAsset.VoiceServices.CustomVoice]' assets []
2026-12-14 22:34:07.673 Df OpenCamZ[39149:1ea57] [com.apple.Accessibility:AXAssetLoader] AXAssetsService being deallocated: <AXAssetsService: 0x6000002ebd40>
2026-12-14 22:34:12.252 E  OpenCamZ[39149:19529] [com.apple.coreaudio:AMCP] 3456783          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 22:34:12.311 E  OpenCamZ[39149:19529] [com.apple.coreaudio:AMCP] 3456783          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 22:34:36.502 E  OpenCamZ[39149:19529] [com.apple.coreaudio:AMCP] 3456783          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 22:35:10.054 E  OpenCamZ[39149:19529] [com.apple.coreaudio:AMCP] 3456783          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 22:35:13.420 E  OpenCamZ[39149:19529] [com.apple.coreaudio:AMCP] 3456783          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 22:35:13.421 E  OpenCamZ[39149:19529] [com.apple.coreaudio:AMCP] 3456783          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
## where the time went
+0s start
+15s signed
+405s booted, home screen up
+537s installed
+552s launched
+700s watched 30s
+700s input tool ready
+1281s steps done
+1700s recording turned into GIF and contact sheet
+1731s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+3s] AXe ready: v2.3.0-dirty
[+12s] Pillow ready
[+32s] frames.swift compiled
[+32s] all ready
