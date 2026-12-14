SUMMARY: FAIL. launched, still running, crash reports 0, steps 3 ok / 1 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.opencamx (OpenCamX)
simulator: iPhone SE D4A45A9C-542C-41D1-95B4-4C3985FCF877
Mach-O 64-bit executable x86_64
com.duckyisc00l.opencamx: 26939
launched (try 1)
## input steps
input tool: axe v2.3.0-dirty
screen: 375x667 points (steps may give X and Y in points or as 50%)
trytap "OK": tapped
shot 1-preview
tap 50% 92% FAILED: Error: Input stopped. Some input may have been sent; it was not repeated. Read the screen before trying again.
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
✓ Tap at resolved tap point at (307.0, 452.5) completed successfully
Error: Input stopped. Some input may have been sent; it was not repeated. Read the screen before trying again.
✓ Tap at (105.0, 633.0) completed successfully
✓ Tap at (187.0, 613.0) completed successfully
✓ Tap at (187.0, 613.0) completed successfully
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-console.log:10: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:11: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:41: droid-missing: system service location   [x2 similar]
sim-console.log:42: droid-missing: android.app.Activity.setRecentsScreenshotEnabled()   [x2 similar]
sim-console.log:159: droid-toast: Error, video file may be corrupted   [x2 similar]
sim-applog.log:30: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:183: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/MS will willChange AVPlayer.currentItem
sim-applog.log:184: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/MS did willChange AVPlayer.currentItem
sim-applog.log:186: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/MS setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:187: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/MS will didChange AVPlayer.currentItem
sim-applog.log:188: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/MS did didChange AVPlayer.currentItem
sim-applog.log:212: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/OS will willChange AVPlayer.currentItem
sim-applog.log:213: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/OS did willChange AVPlayer.currentItem
sim-applog.log:215: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/OS setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:216: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/OS will didChange AVPlayer.currentItem
sim-applog.log:217: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/OS did didChange AVPlayer.currentItem
sim-applog.log:258: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:259: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:428: [com.apple.coremedia:] <<<< AVError >>>> AVLocalizedErrorWithUnderlyingOSStatus: Returning error (AVFoundationErrorDomain / -11800) status (-12784)   [x16 similar]
sim-applog.log:508: [com.apple.coremedia:player] <<<< FigFilePlayer >>>> itemfig_assetPropertyFailedToLoad: [0x10d71bfe0] P/OS item 0x10d851c00 I/OJF.01 failed to become ready for inspection while in play queue   [x6 similar]
sim-applog.log:509: [com.apple.coremedia:player] <<<< FigFilePlayer >>>> itemfig_assetPropertyFailedToLoad: [0x10ea0fa60] P/MS item 0x10f04ca00 I/YTC.01 failed to become ready for inspection while in play queue   [x6 similar]
sim-applog.log:537: [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_prepareWorkingItem2: [0x10d71bfe0|P/OS] <0x10d851c00|I/OJF.01> itemfig_rebuildRenderPipelinesAndBoss() failed with err=-12873
sim-applog.log:539: [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_prepareWorkingItem2: [0x10d71bfe0|P/OS] <0x10d851c00|I/OJF.01> posting FailedToBecomeReadyForPlayback due to error -12873
... and 8 more distinct errors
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
perf: media query images/media 0 rows in 3 ms
perf: media query images/media 0 rows in 0 ms
perf: media query video/media 0 rows in 1 ms
perf: media query video/media 0 rows in 0 ms
perf: image AppCompatImageButton#7f09007d -> baseline_photo_library_white_48.png
perf: first frame 21404 ms after launch, 2373 ms after main()
perf: stall 133 ms = app code (taps, posts) 14 ms (inflating 84 ms, 2 layouts), frame pass 9 ms (measure+layout 9 ms), drawing 96 ms (30 views), other 13 ms
perf:   by view class (own ms x calls): AppCompatImageButton 35 ms (measure 0.0 x12, layout 0.0 x6, create 16.7 x26, attach 18.8 x26); ScrollView 25 ms (measure 0.0 x4, layout 0.2 x2, create 0.2 x2, attach 24.7 x2); TextView 5 ms (measure 5.2 x4, layout 0.0 x2); AppCompatImageView 3 ms (create 0.6 x5, attach 2.7 x5); FrameLayout 2 ms (measure 0.0 x12, layout 1.7 x6, create 0.1 x2, attach 0.4 x2); AppCompatSeekBar 1 ms (measure 0.0 x2, layout 0.0 x1, create 1.2 x3, attach 0.7 x3); HorizontalWheelView 1 ms (create 0.8 x4, attach 0.7 x4); RelativeLayout 1 ms (measure 0.1 x2, layout 0.4 x1, create 0.1 x5, attach 0.4 x5)
perf: slow draw 165 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1294
perf: stall 297 ms = app code (taps, posts) 51 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 221 ms (27 views), other 24 ms
perf: stall 144 ms = app code (taps, posts) 2 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 42 ms (6 views), other 99 ms
perf: slow draw 441 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
perf: stall 677 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 441 ms (1 views), other 235 ms
perf: 3 frames, main thread stalls 4 over 16.7 ms, 4 over 50 ms, longest 677.7 ms, runtime work 3472 us avg, 9400 us max | so far 1 s drawing, 4 stalls, 4 over 50 ms, longest 677.7 ms, work max 9400 us
perf: stall 243 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (1 views), other 240 ms
perf: stall 277 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 276 ms
perf: stall 127 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 126 ms
perf: text input warmed in 56 ms
perf: stall 63 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 63 ms
perf: warmed 39 view classes in 783 ms (background)
perf: stall 66 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 66 ms
perf: stall 126 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 125 ms
perf: stall 109 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 109 ms
perf: stall 82 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 82 ms
perf: stall 72 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 72 ms
perf: stall 76 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 76 ms
perf: stall 75 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 75 ms
perf: slow draw 231 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
perf: stall 232 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 231 ms (1 views), other 1 ms
perf: stall 87 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 87 ms
perf: stall 76 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 76 ms
perf: stall 126 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 125 ms
perf: stall 71 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 71 ms
perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 3 ms (1 views), other 55 ms
perf: stall 83 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 83 ms
perf: slow draw 276 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 750x1000
perf: stall 277 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 276 ms (1 views), other 1 ms
perf: stall 79 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 79 ms
perf: stall 61 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 40 ms (1 views), other 20 ms
perf: stall 210 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 210 ms
perf: stall 65 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 65 ms
perf: stall 60 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 60 ms
perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
perf: stall 86 ms = app code (taps, posts) 82 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 4 ms
perf: stall 125 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 125 ms
perf: stall 119 ms = app code (taps, posts) 4 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 115 ms
perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 55 ms (1 views), other 0 ms
perf: stall 157 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 157 ms
perf: stall 66 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 66 ms
perf: stall 98 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 98 ms
## last lines of the app's output
2026-12-14 19:49:33.717 OpenCamX[26939:73925] perf: stall 77 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 76 ms
2026-12-14 19:49:37.948 OpenCamX[26939:73925] perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 51 ms
2026-12-14 19:50:28.898 OpenCamX[26939:73925] av: surface showed 3000 frames
2026-12-14 19:50:37.454 OpenCamX[26939:74008] perf: main thread busy 786 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:92
2026-12-14 19:50:38.614 OpenCamX[26939:74008] perf: main thread busy 1578 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:92
2026-12-14 19:50:38.819 OpenCamX[26939:74008] perf: main thread busy 2333 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:92
2026-12-14 19:50:39.606 OpenCamX[26939:74008] perf: main thread busy 3122 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:92
2026-12-14 19:51:41.911 OpenCamX[26939:73925] perf: tap to frame 6.5 ms (OK)
2026-12-14 19:51:42.440 OpenCamX[26939:73925] perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 32.4 ms, runtime work 87 us avg, 87 us max | so far 2 s drawing, 381 stalls, 92 over 50 ms, longest 677.7 ms, work max 9400 us
2026-12-14 19:52:14.957 OpenCamX[26939:73925] perf: tap to frame 23.6 ms (Take Photo)
2026-12-14 19:52:15.247 OpenCamX[26939:73925] camera: preview 640x480 on screen
2026-12-14 19:52:15.248 OpenCamX[26939:73925] camera: preview 640x480 on screen
2026-12-14 19:52:15.734 OpenCamX[26939:73925] perf: 1 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 466.3 ms, runtime work 110 us avg, 110 us max | so far 3 s drawing, 395 stalls, 94 over 50 ms, longest 677.7 ms, work max 9400 us
2026-12-14 19:52:16.697 OpenCamX[26939:74131] perf: camera photo 4032x3024 in 1448 ms
2026-12-14 19:52:16.722 OpenCamX[26939:73925] camera: preview 640x480 on screen
2026-12-14 19:52:16.738 OpenCamX[26939:73925] perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 29.0 ms, runtime work 116 us avg, 116 us max | so far 4 s drawing, 396 stalls, 94 over 50 ms, longest 677.7 ms, work max 9400 us
2026-12-14 19:52:16.764 OpenCamX[26939:73925] perf: image AppCompatImageButton#7f09007d -> b0-1572027025978
2026-12-14 19:52:17.739 OpenCamX[26939:73925] perf: 3 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 49.0 ms, runtime work 89 us avg, 155 us max | so far 5 s drawing, 397 stalls, 94 over 50 ms, longest 677.7 ms, work max 9400 us
2026-12-14 19:53:33.969 OpenCamX[26939:73925] camera: preview 640x480 on screen
2026-12-14 19:53:33.971 OpenCamX[26939:73925] camera: preview 640x480 on screen
2026-12-14 19:53:33.978 OpenCamX[26939:73925] perf: image AppCompatImageButton#7f0900da -> take_photo.png
2026-12-14 19:53:34.002 OpenCamX[26939:73925] perf: tap to frame 36.3 ms (Switch to video mode)
2026-12-14 19:53:34.003 OpenCamX[26939:74123] av: camera 0 opened (test pattern, no camera here)
2026-12-14 19:53:34.003 OpenCamX[26939:73925] camera: camera 0 (test pattern) opened (old camera API)
2026-12-14 19:53:34.346 OpenCamX[26939:73925] camera: preview 1280x720 on screen
2026-12-14 19:53:34.350 OpenCamX[26939:73925] camera: preview 1280x720 on screen
2026-12-14 19:53:34.350 OpenCamX[26939:73925] camera: preview 1280x720 on screen
2026-12-14 19:53:34.917 OpenCamX[26939:73925] perf: 3 frames, main thread stalls 6 over 16.7 ms, 4 over 50 ms, longest 353.6 ms, runtime work 341 us avg, 835 us max | so far 6 s drawing, 473 stalls, 106 over 50 ms, longest 677.7 ms, work max 9400 us
2026-12-14 19:54:02.653 OpenCamX[26939:74008] perf: main thread busy 777 ms, at: $M.boolean_objc_msgSend < $M.boolean_objc_msgSend_instance:246 < AVAudioRecorder.prepareToRecord < IosAudio$IRecorder.<init>:229 < IosAv$IWriter.<init>:231 < IosAv.openVideoWriter:215 < MediaRecorder.prepare:120 < Preview.startVideoRecording < Preview.takePicture < Preview.takePicturePressed < MainActivity.takePicturePressed < MainActivity.takePicture < MainActivity.clickedTakePhoto < Method.internalInvoke < Method.invoke:591 < AppCompatViewInflater$DeclaredOnClickListener.onClick < View$5.run:418 < Droid.guard:248 < View.performClick:418 < View$2.run:185 < IosBackend.guard:119 < INode.ended0:211 < INode.ended:199 < INode$Paint.touchesEnded:266 < INode$Paint.$cb$touchesEnded$withEvent$ < UIApplication.main < UIApplication.main:442 < Main.main:92
2026-12-14 19:54:02.754 OpenCamX[26939:74008] perf: main thread busy 2292 ms, at: $M.boolean_objc_msgSend < $M.boolean_objc_msgSend_instance:246 < AVAudioRecorder.prepareToRecord < IosAudio$IRecorder.<init>:229 < IosAv$IWriter.<init>:231 < IosAv.openVideoWriter:215 < MediaRecorder.prepare:120 < Preview.startVideoRecording < Preview.takePicture < Preview.takePicturePressed < MainActivity.takePicturePressed < MainActivity.takePicture < MainActivity.clickedTakePhoto < Method.internalInvoke < Method.invoke:591 < AppCompatViewInflater$DeclaredOnClickListener.onClick < View$5.run:418 < Droid.guard:248 < View.performClick:418 < View$2.run:185 < IosBackend.guard:119 < INode.ended0:211 < INode.ended:199 < INode$Paint.touchesEnded:266 < INode$Paint.$cb$touchesEnded$withEvent$ < UIApplication.main < UIApplication.main:442 < Main.main:92
2026-12-14 19:54:02.874 OpenCamX[26939:73925] perf: tap to frame 2410.6 ms (Start recording video)
2026-12-14 19:54:02.874 OpenCamX[26939:73925] perf: 1 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 2412.1 ms, runtime work 183 us avg, 183 us max | so far 7 s drawing, 483 stalls, 109 over 50 ms, longest 2412.1 ms, work max 9400 us
2026-12-14 19:54:12.406 OpenCamX[26939:73925] MediaRecorder: no camera frames were recorded
2026-12-14 19:54:12.407 OpenCamX[26939:73925] droid-toast: Error, video file may be corrupted
2026-12-14 19:54:12.419 OpenCamX[26939:73925] perf: tap to frame 21.8 ms (Stop recording video)
2026-12-14 19:54:12.892 OpenCamX[26939:73925] perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 22.3 ms, runtime work 331 us avg, 331 us max | so far 8 s drawing, 485 stalls, 109 over 50 ms, longest 2412.1 ms, work max 9400 us
2026-12-14 19:54:14.900 OpenCamX[26939:73925] perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 30 us avg, 30 us max | so far 9 s drawing, 485 stalls, 109 over 50 ms, longest 2412.1 ms, work max 9400 us
2026-12-14 19:58:41.239 OpenCamX[26939:73925] perf: slow draw 1811 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 727x1294
2026-12-14 19:58:41.261 OpenCamX[26939:74008] perf: main thread busy 1749 ms, at: Matrix.<init>:8 < Canvas.<init>:14 < View.lab$drawNative:645 < INode$Paint.draw0:238 < INode$Paint.draw:226 < INode$Paint.$cb$drawRect$ < UIApplication.main < UIApplication.main:442 < Main.main:92
2026-12-14 20:00:01.103 OpenCamX[26939:74008] perf: main thread busy 11018 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:92
## app's system log (last lines, full in sim-applog.log)
2026-12-14 20:00:13.805 E  OpenCamX[26939:12162] [com.apple.coreaudio:AMCP] 2107151          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 20:00:13.948 E  OpenCamX[26939:12162] [com.apple.coreaudio:AMCP] 2107151          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 20:00:14.083 E  OpenCamX[26939:12162] [com.apple.coreaudio:AMCP] 2107151          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 20:00:15.892 E  OpenCamX[26939:12162] [com.apple.coreaudio:AMCP] 2107151          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 20:00:23.249 E  OpenCamX[26939:12162] [com.apple.coreaudio:AMCP] 2107151          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 20:00:23.900 E  OpenCamX[26939:12162] [com.apple.coreaudio:AMCP] 2107151          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 20:01:06.752 E  OpenCamX[26939:12162] [com.apple.coreaudio:AMCP] 2107151          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 20:01:06.958 Df OpenCamX[26939:14048] [com.apple.ttsasset:catalog] Listing asset types: '[com.apple.MobileAsset.VoiceServicesVocalizerVoice]', filter: '[Technology: vocalizer, Available: true]'
2026-12-14 20:01:07.101 E  OpenCamX[26939:14048] [com.apple.ttsasset:catalog] Query for com.apple.MobileAsset.VoiceServicesVocalizerVoice failed: 2
2026-12-14 20:01:07.102 Df OpenCamX[26939:14048] [com.apple.ttsasset:catalog] #FactoryInstall listing assets for types: [com.apple.MobileAsset.VoiceServicesVocalizerVoice], filter: [Technology: vocalizer, Available: true]
2026-12-14 20:01:07.103 Df OpenCamX[26939:14048] [com.apple.ttsasset:catalog] #Local listing voices for types: [com.apple.MobileAsset.VoiceServicesVocalizerVoice], filter: [Technology: vocalizer, Available: true]
2026-12-14 20:01:07.104 Df OpenCamX[26939:14048] [com.apple.ttsasset:asset] Found '[com.apple.MobileAsset.VoiceServicesVocalizerVoice]' assets []
2026-12-14 20:01:07.177 Df OpenCamX[26939:14048] [com.apple.ttsasset:catalog] Listing asset types: '[com.apple.MobileAsset.VoiceServices.GryphonVoice]', filter: '[Available: true, Technology: gryphon]'
2026-12-14 20:01:07.194 E  OpenCamX[26939:14048] [com.apple.ttsasset:catalog] Query for com.apple.MobileAsset.VoiceServices.GryphonVoice failed: 2
2026-12-14 20:01:07.194 Df OpenCamX[26939:14048] [com.apple.ttsasset:catalog] #FactoryInstall listing assets for types: [com.apple.MobileAsset.VoiceServices.GryphonVoice], filter: [Available: true, Technology: gryphon]
2026-12-14 20:01:07.196 Df OpenCamX[26939:14048] [com.apple.ttsasset:catalog] #Local listing voices for types: [com.apple.MobileAsset.VoiceServices.GryphonVoice], filter: [Available: true, Technology: gryphon]
2026-12-14 20:01:07.197 Df OpenCamX[26939:14048] [com.apple.ttsasset:asset] Found '[com.apple.MobileAsset.VoiceServices.GryphonVoice]' assets []
2026-12-14 20:01:07.197 Df OpenCamX[26939:14048] [com.apple.ttsasset:catalog] Listing asset types: '[com.apple.MobileAsset.VoiceServices.CustomVoice]', filter: '[Technology: custom, Available: true]'
2026-12-14 20:01:07.218 Df OpenCamX[26939:14048] [com.apple.ttsasset:catalog] #FactoryInstall listing assets for types: [com.apple.MobileAsset.VoiceServices.CustomVoice], filter: [Technology: custom, Available: true]
2026-12-14 20:01:07.219 Df OpenCamX[26939:14048] [com.apple.ttsasset:catalog] #Local listing voices for types: [com.apple.MobileAsset.VoiceServices.CustomVoice], filter: [Technology: custom, Available: true]
2026-12-14 20:01:07.220 Df OpenCamX[26939:14048] [com.apple.ttsasset:asset] Found '[com.apple.MobileAsset.VoiceServices.CustomVoice]' assets []
2026-12-14 20:01:07.221 Df OpenCamX[26939:14048] [com.apple.Accessibility:AXAssetLoader] AXAssetsService being deallocated: <AXAssetsService: 0x6000002ed840>
2026-12-14 20:01:10.864 E  OpenCamX[26939:12162] [com.apple.coreaudio:AMCP] 2107151          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 20:01:14.002 E  OpenCamX[26939:12162] [com.apple.coreaudio:AMCP] 2107151          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 20:01:14.036 E  OpenCamX[26939:12162] [com.apple.coreaudio:AMCP] 2107151          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
## where the time went
+0s start
+7s signed
+274s booted, home screen up
+378s installed
+397s launched
+505s watched 30s
+505s input tool ready
+744s steps done
+1140s recording turned into GIF and contact sheet
+1163s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+3s] AXe ready: v2.3.0-dirty
[+11s] Pillow ready
[+30s] frames.swift compiled
[+30s] all ready
