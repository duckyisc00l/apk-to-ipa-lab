SUMMARY: PASS. launched, still running, crash reports 0, steps 6 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.opencamw (OpenCamW)
simulator: iPhone 17 7A654C94-4A1D-4F23-8C91-662448C37039
Mach-O 64-bit executable arm64
com.duckyisc00l.opencamw: 9166
launched (try 1)
## input steps
input tool: axe v2.3.0
screen: 402x874 points (steps may give X and Y in points or as 50%)
trytap "OK" (at 334 550)
tap 82% 68%
shot 1-preview
tap 50% 92%
shot 2-after-photo
tap 28% 95% (try 2)
shot 3-video-mode
tap 50% 92%
shot 4-recording
tap 50% 92% (try 2)
shot 5-stopped
fps: median 7, p10 4, best 10 over 7 seconds of motion (377 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-console.log:5: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:6: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:36: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:37: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:40: perf: main thread busy 714 ms, at: AVAudioSession.$m$setCategory$error$ < AVAudioSession.setCategory < AVAudioSession.setCategory:282 < IosAudio.session:31 < IosAudio$IPlayer.<init>:320 < IosAudio.openPlayer:50 < SoundPool.load:67 < SoundPool.load:51 < SoundPoolManager.loadSound < MainActivity.onResume < Activity.performResume:104 < Activity.performCreate:88 < Droid$10.run:176 < Droid.guard:320 <    [x2 similar]
sim-console.log:75: objc[9166]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x17bb08310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runti
sim-applog.log:14: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:79: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:92: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:135: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:136: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:180: [com.apple.locationd.Core:Core] {"msg":"file does not exist... clearing", "file":/Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/private/var/Managed Preferences/kCFPreferencesCurrentUser/com.apple.CoreMotion.plist, "error":Error Domain=NSCocoaErrorDomain Code=260 "The file “com.apple.CoreMotion.
sim-applog.log:245: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke_2: currentItem KVO: P/UI will willChange AVPlayer.currentItem
sim-applog.log:246: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/UI did willChange AVPlayer.currentItem
sim-applog.log:248: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/UI setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:249: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/UI will didChange AVPlayer.currentItem
sim-applog.log:250: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/UI did didChange AVPlayer.currentItem
sim-applog.log:269: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke_2: currentItem KVO: P/AE will willChange AVPlayer.currentItem
sim-applog.log:270: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/AE did willChange AVPlayer.currentItem
sim-applog.log:272: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/AE setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:273: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/AE will didChange AVPlayer.currentItem
sim-applog.log:274: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/AE did didChange AVPlayer.currentItem
sim-applog.log:560: [com.apple.coremedia:player] <<<< FigFilePlayer >>>> itemfig_assetPropertyFailedToLoad: [0x10f20de00] P/UI item 0x10f2c5400 I/ALB.01 failed to become ready for inspection while in play queue   [x6 similar]
sim-applog.log:561: [com.apple.coremedia:player] <<<< FigFilePlayer >>>> itemfig_assetPropertyFailedToLoad: [0x10f20e300] P/AE item 0x10f37c000 I/GYR.01 failed to become ready for inspection while in play queue   [x6 similar]
sim-applog.log:567: [com.apple.coremedia:] <<<< AVError >>>> AVLocalizedErrorWithUnderlyingOSStatus: Returning error (AVFoundationErrorDomain / -11849) status (-12873)   [x14 similar]
... and 9 more distinct errors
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
perf: main thread busy 714 ms, at: AVAudioSession.$m$setCategory$error$ < AVAudioSession.setCategory < AVAudioSession.setCategory:282 < IosAudio.session:31 < IosAudio$IPlayer.<init>:320 < IosAudio.openPlayer:50 < SoundPool.load:67 < SoundPool.load:51 < SoundPoolManager.loadSound < MainActivity.onResume < Activity.performResume:104 < Activity.performCreate:88 < Droid$10.run:176 < Droid.guard:320 < Droid.create:160 < Droid$9.run:154 < IosBackend.guard:119 < IosBackend$1.run:44 < RunnableAsObjCBlockMarshaler.invoked:136 < UIApplication.main < UIApplication.main:442 < Main.main:105
perf: media query images/media 0 rows in 10 ms
perf: media query images/media 0 rows in 187 ms
perf: media query video/media 0 rows in 6 ms
perf: warmed the main font in 1854 ms (background)
perf: media query video/media 0 rows in 0 ms
perf: main thread busy 1416 ms, at: UIImage.$m$imageWithContentsOfFile$ < UIImage.getImageWithContentsOfFile < UIImage.getImage:659 < IosBackend.image:172 < IosBackend.image:177 < CgCanvas.image:237 < Painter.image:97 < Painter.paint:47 < INode$Paint.draw0:252 < INode$Paint.draw:242 < INode$Paint.$cb$drawRect$ < UIApplication.main < UIApplication.main:442 < Main.main:105
perf: first frame 21557 ms after launch, 2652 ms after main()
perf: stall 1498 ms = app code (taps, posts) 1264 ms (inflating 113 ms, 2 layouts), frame pass 0 ms (measure+layout 323 ms), drawing 202 ms (37 views), other 31 ms
perf:   by view class (own ms x calls): TextView 313 ms (measure 313.9 x4, layout 0.0 x2); ScrollView 42 ms (measure 0.0 x4, layout 0.0 x2, create 0.4 x2, attach 42.3 x2); AppCompatImageButton 23 ms (measure 0.0 x12, layout 0.0 x6, create 9.7 x26, attach 13.9 x26); FrameLayout 9 ms (measure 0.0 x12, layout 8.5 x6, create 0.1 x2, attach 0.5 x2); HorizontalWheelView 3 ms (create 3.3 x4, attach 0.5 x4); AppCompatImageView 2 ms (create 0.2 x5, attach 2.6 x5); AppCompatSeekBar 1 ms (measure 0.0 x2, layout 0.0 x1, create 1.5 x3, attach 0.3 x3)
perf: 1 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 1498.1 ms, runtime work 0 us avg, 0 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 1498.1 ms, work max 0 us
perf: image AppCompatImageButton#7f09007d -> baseline_photo_library_white_48.png
perf: stall 97 ms = app code (taps, posts) 22 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (4 views), other 73 ms
perf: 2 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 97.6 ms, runtime work 337 us avg, 399 us max | so far 2 s drawing, 3 stalls, 2 over 50 ms, longest 1498.1 ms, work max 399 us
perf: text input warmed in 92 ms
perf: stall 102 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 102 ms
perf: 1 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 102.6 ms, runtime work 79 us avg, 79 us max | so far 3 s drawing, 4 stalls, 3 over 50 ms, longest 1498.1 ms, work max 399 us
perf: warmed fallback fonts in 707 ms (background), each ms: 480 154 13 6 6 8 0 4 7 16 1 1 1 1 0 0 0 0
perf: warmed 39 view classes in 36 ms (background)
perf: stall 459 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 459 ms
perf: stall 173 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 173 ms
perf: stall 147 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 147 ms
perf: main thread busy 759 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: main thread busy 2301 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: stall 3080 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 3079 ms
perf: main thread busy 3020 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: stall 58 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 54 ms (1 views), other 3 ms
perf: stall 73 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 72 ms
perf: main thread busy 701 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: stall 1014 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1014 ms
perf: stall 2066 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 2066 ms
perf: main thread busy 750 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: stall 1145 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1145 ms
perf: main thread busy 785 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: main thread busy 727 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: stall 895 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 895 ms
perf: stall 638 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 638 ms
perf: stall 1104 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1104 ms
perf: main thread busy 736 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: main thread busy 748 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: stall 1795 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1795 ms
perf: main thread busy 700 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: stall 4380 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 4380 ms
perf: stall 175 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (1 views), other 173 ms
perf: tap to frame 20.9 ms (OK)
perf: 1 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 175.7 ms, runtime work 1371 us avg, 1371 us max | so far 4 s drawing, 58 stalls, 18 over 50 ms, longest 1498.1 ms, work max 1371 us
perf: tap to frame 19.9 ms (#ffffffff)
perf: 2 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 31.3 ms, runtime work 158 us avg, 227 us max | so far 5 s drawing, 59 stalls, 18 over 50 ms, longest 1498.1 ms, work max 1371 us
perf: tap to frame 44.6 ms (Take Photo)
perf: camera photo 4032x3024 in 136 ms
## last lines of the app's output
2026-12-15 00:28:37.187 OpenCamW[9166:32031] perf: 2 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 31.3 ms, runtime work 158 us avg, 227 us max | so far 5 s drawing, 59 stalls, 18 over 50 ms, longest 1498.1 ms, work max 1371 us
2026-12-15 00:28:40.088 OpenCamW[9166:32031] camera: preview 1440x1080 on screen
2026-12-15 00:28:54.591 OpenCamW[9166:32031] perf: tap to frame 44.6 ms (Take Photo)
2026-12-15 00:28:54.880 OpenCamW[9166:32031] camera: preview 1440x1080 on screen
2026-12-15 00:28:54.880 OpenCamW[9166:32031] camera: preview 1440x1080 on screen
2026-12-15 00:28:55.017 OpenCamW[9166:38629] perf: camera photo 4032x3024 in 136 ms
2026-12-15 00:28:55.041 OpenCamW[9166:32031] camera: preview 1440x1080 on screen
2026-12-15 00:28:55.227 OpenCamW[9166:32031] perf: 12 frames, main thread stalls 6 over 16.7 ms, 0 over 50 ms, longest 40.2 ms, runtime work 167 us avg, 729 us max | so far 6 s drawing, 67 stalls, 18 over 50 ms, longest 1498.1 ms, work max 1371 us
2026-12-15 00:28:55.332 OpenCamW[9166:32031] perf: image AppCompatImageButton#7f09007d -> b0-846818716125
2026-12-15 00:28:55.405 OpenCamW[9166:32031] perf: stall 75 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (2 views), other 72 ms
2026-12-15 00:28:56.228 OpenCamW[9166:32031] perf: 8 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 75.7 ms, runtime work 89 us avg, 230 us max | so far 7 s drawing, 68 stalls, 19 over 50 ms, longest 1498.1 ms, work max 1371 us
2026-12-15 00:29:12.281 OpenCamW[9166:32031] camera: preview 1440x1080 on screen
2026-12-15 00:29:12.283 OpenCamW[9166:32031] camera: preview 1440x1080 on screen
2026-12-15 00:29:12.294 OpenCamW[9166:32031] perf: image AppCompatImageButton#7f0900da -> take_photo.png
2026-12-15 00:29:12.306 OpenCamW[9166:32031] perf: tap to frame 28.5 ms (Switch to video mode)
2026-12-15 00:29:12.307 OpenCamW[9166:32183] av: camera 0 opened (test pattern, no camera here)
2026-12-15 00:29:12.307 OpenCamW[9166:32031] camera: camera 0 (test pattern) opened (old camera API)
2026-12-15 00:29:12.311 OpenCamW[9166:32031] camera: preview 1920x1080 on screen
2026-12-15 00:29:12.311 OpenCamW[9166:32031] camera: preview 1920x1080 on screen
2026-12-15 00:29:12.312 OpenCamW[9166:32031] camera: preview 1920x1080 on screen
2026-12-15 00:29:13.303 OpenCamW[9166:32031] perf: 2 frames, main thread stalls 6 over 16.7 ms, 0 over 50 ms, longest 31.8 ms, runtime work 290 us avg, 472 us max | so far 8 s drawing, 76 stalls, 19 over 50 ms, longest 1498.1 ms, work max 1371 us
2026-12-15 00:29:14.305 OpenCamW[9166:32031] perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 533 us avg, 533 us max | so far 9 s drawing, 76 stalls, 19 over 50 ms, longest 1498.1 ms, work max 1371 us
2026-12-15 00:29:21.243 OpenCamW[9166:32031] camera: streaming again for the recording (the app stopped its preview before recording)
2026-12-15 00:29:21.243 OpenCamW[9166:32031] camera: preview 1920x1080 on screen
2026-12-15 00:29:21.246 OpenCamW[9166:32031] MediaRecorder: recording its camera to /Users/runner/Library/Developer/CoreSimulator/Devices/7A654C94-4A1D-4F23-8C91-662448C37039/data/Containers/Data/Application/9AD26280-6A41-4ED6-AC9B-37485EA2908F/Documents/droid-data/external/DCIM/OpenCamera/VID_20261215_002921.mp4
2026-12-15 00:29:21.264 OpenCamW[9166:32031] perf: tap to frame 33.5 ms (Start recording video)
2026-12-15 00:29:21.437 OpenCamW[9166:32031] perf: stall 142 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 141 ms
2026-12-15 00:29:21.437 OpenCamW[9166:32031] perf: 1 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 142.4 ms, runtime work 302 us avg, 302 us max | so far 10 s drawing, 78 stalls, 20 over 50 ms, longest 1498.1 ms, work max 1371 us
2026-12-15 00:29:21.931 OpenCamW[9166:50492] av: recording 1920x1080 at 30 fps with sound
2026-12-15 00:29:45.092 OpenCamW[9166:50513] av: recorded 711 frames in 22999 ms
2026-12-15 00:29:45.100 OpenCamW[9166:32031] perf: stall 131 ms = app code (taps, posts) 122 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (2 views), other 8 ms
2026-12-15 00:29:45.109 OpenCamW[9166:32031] perf: tap to frame 136.8 ms (Stop recording video)
2026-12-15 00:29:45.504 OpenCamW[9166:32031] perf: 1 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 131.1 ms, runtime work 502 us avg, 502 us max | so far 11 s drawing, 82 stalls, 21 over 50 ms, longest 1498.1 ms, work max 1371 us
2026-12-15 00:29:45.664 OpenCamW[9166:32031] perf: image AppCompatImageButton#7f09007d -> b1-897233051083
2026-12-15 00:29:45.745 OpenCamW[9166:52624] av: sound put with the video in 651 ms after stop
2026-12-15 00:29:46.505 OpenCamW[9166:32031] perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 24.5 ms, runtime work 132 us avg, 132 us max | so far 12 s drawing, 83 stalls, 21 over 50 ms, longest 1498.1 ms, work max 1371 us
2026-12-15 00:30:29.377 OpenCamW[9166:32099] perf: main thread busy 788 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
2026-12-15 00:30:29.410 OpenCamW[9166:32031] perf: stall 7297 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 7296 ms
2026-12-15 00:30:29.634 OpenCamW[9166:32031] perf: slow draw 200 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 1206x2144
2026-12-15 00:30:29.637 OpenCamW[9166:32031] perf: stall 231 ms = app code (taps, posts) 3 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 200 ms (1 views), other 27 ms
## app's system log (last lines, full in sim-applog.log)
2026-12-15 00:29:45.744 Df OpenCamW[9166:cd90] [com.apple.coremedia:] <<<< FigExportCommmon >>>> FigAssetReaderTrackFinalize: (0x34e661a40)
2026-12-15 00:29:45.744 Df OpenCamW[9166:cd90] [com.apple.coremedia:] <<<< FigExportCommmon >>>> assetReaderTrack_Invalidate: (0x34e661a40)
2026-12-15 00:29:45.744 Df OpenCamW[9166:cd90] [com.apple.coremedia:] <<<< FigExportCommmon >>>> FigAssetReaderTrackFinalize: (0x34e660d20)
2026-12-15 00:29:45.744 Df OpenCamW[9166:cd90] [com.apple.coremedia:] <<<< FigExportCommmon >>>> assetReaderTrack_Invalidate: (0x34e660d20)
2026-12-15 00:29:45.745 Df OpenCamW[9166:cd90] av: sound put with the video in 651 ms after stop
2026-12-15 00:29:46.505 Df OpenCamW[9166:7d1f] perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 24.5 ms, runtime work 132 us avg, 132 us max | so far 12 s drawing, 83 stalls, 21 over 50 ms, longest 1498.1 ms, work max 1371 us
2026-12-15 00:29:47.220 Df OpenCamW[9166:7d4a] [com.apple.coremedia:] <<<< FigExportCommmon >>>> remakerFamily_Finalize: (0x118082800) state invalidated
2026-12-15 00:29:47.221 Df OpenCamW[9166:7d4a] [com.apple.coremedia:] <<<< FigExportCommmon >>>> FigAssetReaderTrackFinalize: (0x118253f00)
2026-12-15 00:29:47.221 Df OpenCamW[9166:7d4a] [com.apple.coremedia:] <<<< FigExportCommmon >>>> assetReaderTrack_Invalidate: (0x118253f00)
2026-12-15 00:29:47.221 Df OpenCamW[9166:7d4a] [com.apple.coremedia:] <<<< FigAssetExportSession >>>> FigAssetExportSession_Finalize: 0x118082e00
2026-12-15 00:29:47.222 Df OpenCamW[9166:7d4a] [com.apple.coremedia:] <<< URLAsset >>> URLAssetFinalize: Called for asset 0x179567900
2026-12-15 00:29:47.222 Df OpenCamW[9166:7d4a] [com.apple.coremedia:] <<< URLAsset >>> URLAssetFinalize: Called for asset 0x179566fc0
2026-12-15 00:29:47.222 Df OpenCamW[9166:cd8f] [com.apple.coremedia:] <<<< FigCustomURLHandling >>>> curll_invalidate: 0x34e6f0850 called
2026-12-15 00:29:47.223 Df OpenCamW[9166:7d4a] [com.apple.coremedia:] <<< URLAsset >>> URLAssetFinalize: Called for asset 0x179566440
2026-12-15 00:29:47.223 Df OpenCamW[9166:7d4a] [com.apple.coremedia:] <<<< FigCustomURLHandling >>>> curll_invalidate: 0x34e6f1030 called
2026-12-15 00:29:47.223 Df OpenCamW[9166:7d4a] [com.apple.coremedia:] <<< URLAsset >>> URLAssetFinalize: Called for asset 0x179567480
2026-12-15 00:29:47.224 Df OpenCamW[9166:cd8f] [com.apple.coremedia:] <<<< FigCustomURLHandling >>>> curll_invalidate: 0x34e6f0690 called
2026-12-15 00:29:47.224 Df OpenCamW[9166:7d4a] (CoreVideo) pool 0x0 being deallocated [0 in use, 0 free] _targetBufferCountsBitfield 0x0
2026-12-15 00:29:47.225 Df OpenCamW[9166:7d4a] (CoreVideo) pool 0x10f356a00 being deallocated [711 in use, 0 free] _targetBufferCountsBitfield 0x0
2026-12-15 00:30:23.901 E  OpenCamW[9166:7d1f] [com.apple.coreanimation:API] long update sync wait 1 : 7010:eeb6a930
2026-12-15 00:30:29.372 Df OpenCamW[9166:7d63] perf: main thread busy 788 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
2026-12-15 00:30:29.410 Df OpenCamW[9166:7d1f] perf: stall 7297 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 7296 ms
2026-12-15 00:30:29.633 Df OpenCamW[9166:7d1f] perf: slow draw 200 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 1206x2144
2026-12-15 00:30:29.637 Df OpenCamW[9166:7d1f] perf: stall 231 ms = app code (taps, posts) 3 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 200 ms (1 views), other 27 ms
2026-12-15 00:30:32.084 E  OpenCamW[9166:7d77] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
## where the time went
+0s start
+5s signed
+169s booted, home screen up
+197s installed
+216s launched
+286s watched 30s
+286s input tool ready
+489s steps done
+543s recording turned into GIF and contact sheet
+549s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+2s] AXe ready: v2.3.0
[+5s] Pillow ready
[+16s] frames.swift compiled
[+16s] all ready
