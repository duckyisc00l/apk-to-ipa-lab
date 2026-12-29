SUMMARY: PASS. launched, still running, crash reports 0, steps 6 ok / 0 failed, expects 1 passed / 0 failed

app: com.duckyisc00l.opencameralife (OpenCameraLife)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.opencameralife: 19762
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot 0-start
ui 0-start: SBSwitcherWindow:Main | AppSwitcherContentView | Open Camera | card:com.duckyisc00l.opencameralife:sceneID:com.duckyisc00l. | 8:42 AM | Cellular | No signal | SSID, 3 of 3 Wi-Fi bars | 3 of 3 Wi-Fi bars | 100% battery power | Not charging | “Open Camera” would like to access the Camera. | /Users/runner/Library/Developer/CoreSimulator/Devices/2842AD | Open Camera uses the camera to take photos and videos you ch | Vertical scroll bar, 1 page | 0% | Horizontal scroll bar, 1 page | Don’t Allow | Allow
trytap "Allow" (at 275 552) (try 4)
trytap "Allow": not there
trytap "OK": tapped
shot 1-after-prompts
ui 1-after-prompts: Open Camera | Vertical scroll bar, 1 page | 0% | Popup settings | Settings | Zoom | 30 | Take Photo | Gallery | Switch to video mode | Switch to front camera
logexpect "prompt answered": PASS
away (Settings to the front)
back
  back: the same process (19762), not restarted
shot 2-back
relaunch
shot 3-relaunched
update (version 1.57.1.1 installed over the running app)
  update: data folder MOVED: 8C530943-5D90-46BC-82BF-9E50BBBAFDC4 -> A48858C2-D69A-47FC-880C-49CE5337E55F
start after the update
shot 4-updated
after the steps: still running
fps: median 11, p10 5, best 22 over 6 seconds of motion (377 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 20s
memory over 3 min: 269 MB at the start, 447 MB after start-up, 492 MB at the end, peak 574 MB; growth +2670.0 MB per 10 min after start-up (GROWING)
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x6 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x6 similar]
sim-console.log:15: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x6 similar]
sim-console.log:16: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x6 similar]
sim-console.log:17: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x6 similar]
sim-console.log:73: objc[19762]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x10fb30310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt   [x3 similar]
sim-applog.log:10: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices   [x3 similar]
sim-applog.log:86: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc   [x3 similar]
sim-applog.log:100: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.   [x3 similar]
sim-applog.log:155: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"   [x3 similar]
sim-applog.log:156: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"   [x3 similar]
sim-applog.log:200: [com.apple.locationd.Core:Core] {"msg":"file does not exist... clearing", "file":/Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/private/var/Managed Preferences/kCFPreferencesCurrentUser/com.apple.CoreMotion.plist, "error":Error Domain=NSCocoaErrorDomain Code=260 "The file “com.apple.CoreMotion.   [x3 similar]
sim-applog.log:256: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke_2: currentItem KVO: P/GZ will willChange AVPlayer.currentItem
sim-applog.log:257: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/GZ did willChange AVPlayer.currentItem
sim-applog.log:259: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/GZ setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:260: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/GZ will didChange AVPlayer.currentItem
sim-applog.log:261: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/GZ did didChange AVPlayer.currentItem
sim-applog.log:280: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke_2: currentItem KVO: P/VW will willChange AVPlayer.currentItem
sim-applog.log:281: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/VW did willChange AVPlayer.currentItem
sim-applog.log:283: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/VW setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:284: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/VW will didChange AVPlayer.currentItem
sim-applog.log:285: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/VW did didChange AVPlayer.currentItem
sim-applog.log:571: [com.apple.coremedia:player] <<<< FigFilePlayer >>>> itemfig_assetPropertyFailedToLoad: [0x108d6a300] P/GZ item 0x108d58a00 I/CMA.01 failed to become ready for inspection while in play queue   [x6 similar]
sim-applog.log:575: [com.apple.coremedia:] <<<< AVError >>>> AVLocalizedErrorWithUnderlyingOSStatus: Returning error (AVFoundationErrorDomain / -11849) status (-12873)   [x70 similar]
sim-applog.log:577: [com.apple.coremedia:player] <<<< FigFilePlayer >>>> itemfig_assetPropertyFailedToLoad: [0x108d69e00] P/VW item 0x108d58000 I/LFT.01 failed to become ready for inspection while in play queue   [x6 similar]
... and 69 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 2.4 s (loading the program; ps gives whole seconds)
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
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 63 ms (background, from main())
perf: media query images/media 0 rows in 6 ms
perf: media query images/media 0 rows in 0 ms
perf: media query video/media 0 rows in 0 ms
perf: media query video/media 0 rows in 0 ms
perf: slow draw 120 ms in net.sourceforge.opencamera.preview.camerasurface.MySurfaceView#ffffffff 1206x2334
perf: first frame 4747 ms after launch, 1645 ms after main()
perf: startup (ms after main): app delegate 350, didFinishLaunching 501, native libraries 521, droid start 622, Application made 623, providers 636, Application.onCreate 643, window 658, MainActivity resumed 1383, MainActivity.onCreate 1384, first frame 1645
perf: stall 512 ms = app code (taps, posts) 260 ms (inflating 35 ms, 2 layouts), frame pass 0 ms (measure+layout 2 ms), drawing 219 ms (34 views), other 33 ms
perf:   by view class (own ms x calls): ScrollView 21 ms (measure 0.0 x4, layout 0.1 x2, create 0.1 x2, attach 20.9 x2); AppCompatImageButton 6 ms (measure 0.0 x12, layout 0.0 x6, create 2.2 x26, attach 4.7 x26); HorizontalWheelView 1 ms (create 1.1 x4, attach 0.1 x4); AppCompatImageView 1 ms (create 0.3 x5, attach 0.8 x5)
perf: flat views 14, turned real: children 4, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: image AppCompatImageButton#7f09007d -> baseline_photo_library_white_48.png
perf: 27 frames, main thread stalls 4 over 16.7 ms, 1 over 50 ms, longest 512.8 ms, runtime work 115 us avg, 388 us max | so far 1 s drawing, 4 stalls, 1 over 50 ms, longest 512.8 ms, work max 388 us
perf: audio session ready in 887 ms (off the main thread)
perf: warmed 40 view classes in 2 ms (background)
perf: flat views 14, turned real: children 4, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: image image -> ic_launcher_take_photo.png
perf: stall 481 ms = app code (taps, posts) 62 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 3 ms (3 views), other 415 ms
perf: image image -> ic_launcher_take_photo.png
perf: stall 62 ms = app code (taps, posts) 60 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (3 views), other 2 ms
perf: image image -> ic_launcher_take_photo.png
perf: stall 99 ms = app code (taps, posts) 94 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (3 views), other 4 ms
perf: 15 frames, main thread stalls 6 over 16.7 ms, 3 over 50 ms, longest 481.2 ms, runtime work 2263 us avg, 33241 us max | so far 2 s drawing, 10 stalls, 4 over 50 ms, longest 512.8 ms, work max 33241 us
perf: warmed fallback fonts in 656 ms (background), each ms: 125 61 24 10 2 7 0 1 17 6 1 0 3 0 0 0 0 0
perf: text input warmed in 22 ms
perf: startup at 15 s (ms after main): app delegate 350, didFinishLaunching 501, native libraries 521, droid start 622, Application made 623, providers 636, Application.onCreate 643, window 658, MainActivity resumed 1383, MainActivity.onCreate 1384, text input warmed 5963
perf: 5 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 37.8 ms, runtime work 353 us avg, 625 us max | so far 3 s drawing, 13 stalls, 4 over 50 ms, longest 512.8 ms, work max 33241 us
perf: media query images/media 0 rows in 1 ms
perf: media query images/media 0 rows in 3 ms
perf: media query video/media 0 rows in 0 ms
perf: media query video/media 0 rows in 0 ms
perf: stall 50 ms = app code (taps, posts) 47 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (2 views), other 2 ms
perf: image AppCompatImageButton#7f09007d -> baseline_photo_library_white_48.png
perf: 4 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 50.8 ms, runtime work 255 us avg, 456 us max | so far 4 s drawing, 14 stalls, 5 over 50 ms, longest 512.8 ms, work max 33241 us
perf: touch on android.widget.Button, which has no touch handler
perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 50 ms
perf: tap to frame 13.0 ms (OK)
perf: 1 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 50.7 ms, runtime work 1685 us avg, 1685 us max | so far 5 s drawing, 18 stalls, 6 over 50 ms, longest 512.8 ms, work max 33241 us
perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (1 views), other 58 ms
perf: 1 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 59.6 ms, runtime work 136 us avg, 136 us max | so far 6 s drawing, 25 stalls, 8 over 50 ms, longest 512.8 ms, work max 33241 us
perf: stall 940 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 940 ms
perf: stall 185 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 185 ms
perf: stall 135 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 135 ms
perf: stall 201 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 201 ms
perf: stall 196 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 196 ms
perf: stall 212 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 212 ms
perf: stall 141 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 141 ms
perf: stall 193 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 193 ms
## last lines of the app's output
2026-12-29 08:44:17.068 OpenCameraLife[27325:333001] perf: warmed the main font in 101 ms (background, from main())
2026-12-29 08:44:17.140 OpenCameraLife[27325:332949] perf: first text measure on the main thread 0 ms
2026-12-29 08:44:17.149 OpenCameraLife[27325:332949] droid: app resume (net.sourceforge.opencamera.MainActivity)
2026-12-29 08:44:17.153 OpenCameraLife[27325:332949] perf: first frame 171878 ms after launch, 1053 ms after main()
2026-12-29 08:44:17.153 OpenCameraLife[27325:332949] perf: startup (ms after main): app delegate 87, didFinishLaunching 286, native libraries 313, droid start 461, Application made 462, providers 487, Application.onCreate 498, window 525, MainActivity resumed 939, MainActivity.onCreate 939, first frame 1053
2026-12-29 08:44:17.154 OpenCameraLife[27325:332949] perf: stall 249 ms = app code (taps, posts) 143 ms (inflating 15 ms, 2 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 91 ms (25 views), other 15 ms
2026-12-29 08:44:17.154 OpenCameraLife[27325:332949] perf: flat views 12, turned real: children 3, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
2026-12-29 08:44:17.185 OpenCameraLife[27325:332949] perf: image AppCompatImageButton#7f09007d -> baseline_photo_library_white_48.png
2026-12-29 08:44:17.260 OpenCameraLife[27325:332949] perf: stall 65 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 65 ms
2026-12-29 08:44:17.446 OpenCameraLife[27325:333033] perf: audio session ready in 429 ms (off the main thread)
2026-12-29 08:44:17.454 OpenCameraLife[27325:332949] droid: window focus -> android.app.Activity$1 (held 415 ms for its threads)
2026-12-29 08:44:17.454 OpenCameraLife[27325:332949] droid: SurfaceView surface held 408 ms for the app's threads
2026-12-29 08:44:17.454 OpenCameraLife[27325:332949] droid: SurfaceView 1206x2334 attached, 1 callbacks: surface created
2026-12-29 08:44:17.495 OpenCameraLife[27325:332949] SoundPool: /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Bundle/Application/29472DD9-A880-49B5-9A9E-3DE1F5CFB2C6/OpenCameraLife.app/droid/res/raw/mybeep.ogg: Operation Stopped
2026-12-29 08:44:17.506 OpenCameraLife[27325:332949] SoundPool: /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Bundle/Application/29472DD9-A880-49B5-9A9E-3DE1F5CFB2C6/OpenCameraLife.app/droid/res/raw/mybeep_hi.ogg: Operation Stopped
2026-12-29 08:44:17.510 OpenCameraLife[27325:333080] av: camera 0 opened (test pattern, no camera here)
2026-12-29 08:44:17.510 OpenCameraLife[27325:332949] camera: camera 0 (test pattern) opened (old camera API)
2026-12-29 08:44:17.522 OpenCameraLife[27325:332949] camera: preview 1440x1080 on screen
2026-12-29 08:44:17.523 OpenCameraLife[27325:332949] camera: preview 1440x1080 on screen
2026-12-29 08:44:17.523 OpenCameraLife[27325:332949] camera: preview 1440x1080 on screen
2026-12-29 08:44:17.537 OpenCameraLife[27325:332949] av: surface showed 1 frames
2026-12-29 08:44:17.904 OpenCameraLife[27325:332949] perf: 22 frames, main thread stalls 7 over 16.7 ms, 2 over 50 ms, longest 249.9 ms, runtime work 1765 us avg, 34670 us max | so far 1 s drawing, 7 stalls, 2 over 50 ms, longest 249.9 ms, work max 34670 us
objc[27325]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x11454c310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebKit.axbundle/WebKit (0x112f24398). This may cause spurious casting failures and mysterious crashes. One of the duplicates must be removed or renamed.
2026-12-29 08:44:18.100 OpenCameraLife[27325:332949] droid: 1 widget provider(s) drawing their iPhone widgets
2026-12-29 08:44:18.429 OpenCameraLife[27325:332949] perf: image image -> ic_launcher_take_photo.png
2026-12-29 08:44:18.431 OpenCameraLife[27325:332949] perf: flat views 13, turned real: children 3, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
2026-12-29 08:44:18.449 OpenCameraLife[27325:333022] perf: warmed 40 view classes in 5 ms (background)
2026-12-29 08:44:18.530 OpenCameraLife[27325:332949] droid: widget net_sourceforge_opencamera_MyWidgetProviderTakePhoto-small drawn 510x510 px, 1 place(s) to tap, in 103 ms
2026-12-29 08:44:18.533 OpenCameraLife[27325:332949] perf: stall 107 ms = app code (taps, posts) 104 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (3 views), other 1 ms
2026-12-29 08:44:18.567 OpenCameraLife[27325:332949] perf: image image -> ic_launcher_take_photo.png
2026-12-29 08:44:18.636 OpenCameraLife[27325:332949] droid: widget net_sourceforge_opencamera_MyWidgetProviderTakePhoto-medium drawn 1092x510 px, 1 place(s) to tap, in 70 ms
2026-12-29 08:44:18.639 OpenCameraLife[27325:332949] perf: stall 74 ms = app code (taps, posts) 70 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (3 views), other 2 ms
2026-12-29 08:44:18.655 OpenCameraLife[27325:332949] perf: image image -> ic_launcher_take_photo.png
2026-12-29 08:44:18.744 OpenCameraLife[27325:332949] droid: widget net_sourceforge_opencamera_MyWidgetProviderTakePhoto-large drawn 1092x1146 px, 1 place(s) to tap, in 90 ms
2026-12-29 08:44:18.747 OpenCameraLife[27325:332949] perf: stall 94 ms = app code (taps, posts) 90 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (3 views), other 3 ms
2026-12-29 08:44:21.277 OpenCameraLife[27325:333001] perf: warmed fallback fonts in 1198 ms (background), each ms: 173 93 32 28 46 24 0 6 1 277 17 0 13 2 0 0 1 4
2026-12-29 08:44:21.663 OpenCameraLife[27325:332949] perf: text input warmed in 19 ms
2026-12-29 08:44:22.818 OpenCameraLife[27325:333353] D/ProfileInstaller: Installing profile for net.sourceforge.opencamera
2026-12-29 08:44:27.516 OpenCameraLife[27325:332949] av: surface showed 300 frames
2026-12-29 08:44:31.101 OpenCameraLife[27325:332949] perf: startup at 15 s (ms after main): app delegate 87, didFinishLaunching 286, native libraries 313, droid start 461, Application made 462, providers 487, Application.onCreate 498, window 525, MainActivity resumed 939, MainActivity.onCreate 939, text input warmed 5563
## app's system log (last lines, full in sim-applog.log)
2026-12-29 08:44:18.317 Df OpenCameraLife[27325:514b7] [com.apple.coremedia:player] <<<< FigPlayerSurrogate >>>> surrogatePlaybackItem_Invalidate: [0x11105aa00] I/GEV.01 called
2026-12-29 08:44:18.320 Df OpenCameraLife[27325:514b7] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> itemfig_Finalize: <0x1110de800|I/GEV.01> called
2026-12-29 08:44:18.321 Df OpenCameraLife[27325:514b7] [com.apple.coremedia:] <<< URLAsset >>> URLAssetFinalize: Called for asset 0x10b2cca80
2026-12-29 08:44:18.323 Df OpenCameraLife[27325:514b7] [com.apple.coremedia:] <<<< FigCustomURLHandling >>>> curll_invalidate: 0x10b3bce70 called
2026-12-29 08:44:18.326 Df OpenCameraLife[27325:514b7] [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer dealloc]: AVPlayer [0x10b29dba0] P/IY releasing figPlayer 0x10f1cc9a0
2026-12-29 08:44:18.339 Df OpenCameraLife[27325:514b7] [com.apple.coremedia:player] <<<< FigPlayerSurrogate >>>> surrogatePlayer_Finalize: [0x10f2ae400] P/IY called
2026-12-29 08:44:18.339 Df OpenCameraLife[27325:514b7] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_Invalidate: [0x10f164a00|P/IY]
2026-12-29 08:44:18.429 Df OpenCameraLife[27325:51495] perf: image image -> ic_launcher_take_photo.png
2026-12-29 08:44:18.431 Df OpenCameraLife[27325:51495] perf: flat views 13, turned real: children 3, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
2026-12-29 08:44:18.449 Df OpenCameraLife[27325:514de] perf: warmed 40 view classes in 5 ms (background)
2026-12-29 08:44:18.485 Df OpenCameraLife[27325:51495] [com.apple.xpc:connection] [0x10f2ca080] activating connection: mach=true listener=false peer=false name=com.apple.IOSurface.Remote
2026-12-29 08:44:18.530 Df OpenCameraLife[27325:51495] droid: widget net_sourceforge_opencamera_MyWidgetProviderTakePhoto-small drawn 510x510 px, 1 place(s) to tap, in 103 ms
2026-12-29 08:44:18.533 Df OpenCameraLife[27325:51495] perf: stall 107 ms = app code (taps, posts) 104 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (3 views), other 1 ms
2026-12-29 08:44:18.567 Df OpenCameraLife[27325:51495] perf: image image -> ic_launcher_take_photo.png
2026-12-29 08:44:18.636 Df OpenCameraLife[27325:51495] droid: widget net_sourceforge_opencamera_MyWidgetProviderTakePhoto-medium drawn 1092x510 px, 1 place(s) to tap, in 70 ms
2026-12-29 08:44:18.639 Df OpenCameraLife[27325:51495] perf: stall 74 ms = app code (taps, posts) 70 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (3 views), other 2 ms
2026-12-29 08:44:18.647 Df OpenCameraLife[27325:51495] [com.apple.BackBoard:Display] [FBSDisplaySource 1-1] silently connecting raw configuration: <FBSDisplayConfiguration: 0x10b190a00; Main; mode: "402x874@3x 60Hz p3 SDR">
2026-12-29 08:44:18.654 Df OpenCameraLife[27325:51495] perf: image image -> ic_launcher_take_photo.png
2026-12-29 08:44:18.744 Df OpenCameraLife[27325:51495] droid: widget net_sourceforge_opencamera_MyWidgetProviderTakePhoto-large drawn 1092x1146 px, 1 place(s) to tap, in 90 ms
2026-12-29 08:44:18.747 Df OpenCameraLife[27325:51495] perf: stall 94 ms = app code (taps, posts) 90 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (3 views), other 3 ms
2026-12-29 08:44:21.277 Df OpenCameraLife[27325:514c9] perf: warmed fallback fonts in 1198 ms (background), each ms: 173 93 32 28 46 24 0 6 1 277 17 0 13 2 0 0 1 4
2026-12-29 08:44:21.663 Df OpenCameraLife[27325:51495] perf: text input warmed in 19 ms
2026-12-29 08:44:22.818 Df OpenCameraLife[27325:51629] D/ProfileInstaller: Installing profile for net.sourceforge.opencamera
2026-12-29 08:44:27.516 Df OpenCameraLife[27325:51495] av: surface showed 300 frames
2026-12-29 08:44:31.101 Df OpenCameraLife[27325:51495] perf: startup at 15 s (ms after main): app delegate 87, didFinishLaunching 286, native libraries 313, droid start 461, Application made 462, providers 487, Application.onCreate 498, window 525, MainActivity resumed 939, MainActivity.onCreate 939, text input warmed 5563
## where the time went
+0s start
+0s simulator booted by prep.sh
+1s signed
+1s booted, home screen up
+14s installed
+18s launched
+44s watched 20s
+44s input tool ready
+199s steps done
+261s recording turned into GIF and contact sheet
+266s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.4.1
[+6s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+75s] Pillow ready
[+154s] frames.swift compiled
[+158s] fps.swift compiled
[+259s] simulator booted
[+259s] all ready
