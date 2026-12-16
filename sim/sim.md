SUMMARY: PASS. launched, still running, crash reports 0, steps 4 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.pixelwheels (PixelWheels)
simulator: iPhone 17 7A654C94-4A1D-4F23-8C91-662448C37039
Mach-O 64-bit executable arm64
com.duckyisc00l.pixelwheels: 17446
launched (try 1)
## input steps
input tool: axe 1.6.0
screen: 402x874 points (steps may give X and Y in points or as 50%)
landscape: 874x402 points on the sideways game (turned to upright points for taps)
area app: 750x382 points at 62,0
shot 0-menu
tap 50% 35%
shot 1-after-quick-race
tap 91% 91%
shot 2-after-next
tap 91% 91%
shot 3-race-loading
shot 4-race
key up
shot 5-driving
after the steps: still running
fps: median 4, p10 3, best 11 over 4 seconds of motion (377 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:4: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:5: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:107: objc[17446]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x12e90c310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:79: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:93: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:140: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:141: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:153: [com.apple.locationd.Core:Core] {"msg":"file does not exist... clearing", "file":/Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/private/var/Managed Preferences/kCFPreferencesCurrentUser/com.apple.CoreMotion.plist, "error":Error Domain=NSCocoaErrorDomain Code=260 "The file “com.apple.CoreMotion.
sim-applog.log:224: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke_2: currentItem KVO: P/ZQ will willChange AVPlayer.currentItem
sim-applog.log:225: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/ZQ did willChange AVPlayer.currentItem
sim-applog.log:227: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/ZQ setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:228: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/ZQ will didChange AVPlayer.currentItem
sim-applog.log:229: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/ZQ did didChange AVPlayer.currentItem
sim-applog.log:248: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke_2: currentItem KVO: P/WF will willChange AVPlayer.currentItem
sim-applog.log:249: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/WF did willChange AVPlayer.currentItem
sim-applog.log:251: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/WF setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:252: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/WF will didChange AVPlayer.currentItem
sim-applog.log:253: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/WF did didChange AVPlayer.currentItem
sim-applog.log:272: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke_2: currentItem KVO: P/KM will willChange AVPlayer.currentItem
sim-applog.log:273: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/KM did willChange AVPlayer.currentItem
sim-applog.log:275: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/KM setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:276: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/KM will didChange AVPlayer.currentItem
sim-applog.log:277: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/KM did didChange AVPlayer.currentItem
sim-applog.log:296: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke_2: currentItem KVO: P/FX will willChange AVPlayer.currentItem
... and 83 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: flat views 1, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 2753 ms after launch, 342 ms after main()
perf: stall 50 ms = app code (taps, posts) 32 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 33 ms (6 views), other 0 ms
perf: warmed the main font in 93 ms (background, from main())
perf: 2 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 50.9 ms, runtime work 108 us avg, 108 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 50.9 ms, work max 108 us
perf: audio session ready in 837 ms (off the main thread)
perf: GL frames shown 1, first one (2250x1146)
perf: text input warmed in 36 ms
perf: GL frames shown 10, 8.5 fps since the first (2250x1146)
perf: warmed fallback fonts in 839 ms (background), each ms: 132 119 30 24 22 10 0 1 25 27 2 2 20 12 3 1 1 0
perf: GL frames shown 100, 8.4 fps since the first (2250x1146)
perf: stall 357 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 357 ms
perf: stall 141 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 141 ms
perf: stall 225 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 225 ms
perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
perf: stall 78 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 78 ms
perf: stall 95 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 95 ms
perf: GL frames shown 1000, 6.3 fps since the first (2250x1146)
perf: stall 103 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 103 ms
perf: stall 96 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 96 ms
perf: stall 3268 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 3268 ms
perf: main thread busy 758 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: main thread busy 726 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: stall 3536 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 3536 ms
perf: main thread busy 708 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: main thread busy 1420 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: main thread busy 2132 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: main thread busy 2850 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: stall 3067 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 3067 ms
perf: main thread busy 700 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: stall 1640 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1640 ms
perf: main thread busy 1423 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: touch on com.badlogic.gdx.backends.android.surfaceview.GLSurfaceView20, which took it
perf: stall 214 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 6 ms (1 views), other 208 ms
perf: touch on com.badlogic.gdx.backends.android.surfaceview.GLSurfaceView20, which took it
perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
perf: touch on com.badlogic.gdx.backends.android.surfaceview.GLSurfaceView20, which took it
perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
perf: stall 383 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 383 ms
perf: GL frames shown 2000, 5.6 fps since the first (2250x1146)
## last lines of the app's output
2026-12-16 05:30:29.663 PixelWheels[17446:50123] frames: display link gave no tick in 100 ms, render threads use their own timer
2026-12-16 05:30:30.346 PixelWheels[17446:50076] perf: text input warmed in 36 ms
2026-12-16 05:30:30.608 PixelWheels[17446:50123] perf: GL frames shown 10, 8.5 fps since the first (2250x1146)
2026-12-16 05:30:31.263 PixelWheels[17446:50120] perf: warmed fallback fonts in 839 ms (background), each ms: 132 119 30 24 22 10 0 1 25 27 2 2 20 12 3 1 1 0
2026-12-16 05:30:33.228 PixelWheels[17446:50858] D/ProfileInstaller: Installing profile for com.agateau.tinywheels.android
2026-12-16 05:30:41.307 PixelWheels[17446:50123] perf: GL frames shown 100, 8.4 fps since the first (2250x1146)
2026-12-16 05:30:57.307 PixelWheels[17446:50076] ax: check ok, 0 views hold painted text, 0 elements
2026-12-16 05:31:56.064 PixelWheels[17446:50076] perf: stall 357 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 357 ms
2026-12-16 05:31:56.204 PixelWheels[17446:50076] perf: stall 141 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 141 ms
objc[17446]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x12e90c310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebKit.axbundle/WebKit (0x11d3b0398). This may cause spurious casting failures and mysterious crashes. One of the duplicates must be removed or renamed.
2026-12-16 05:31:58.110 PixelWheels[17446:50076] perf: stall 225 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 225 ms
2026-12-16 05:31:58.239 PixelWheels[17446:50076] perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
2026-12-16 05:31:59.606 PixelWheels[17446:50076] perf: stall 78 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 78 ms
2026-12-16 05:32:50.532 PixelWheels[17446:50076] perf: stall 95 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 95 ms
2026-12-16 05:33:08.554 PixelWheels[17446:50123] perf: GL frames shown 1000, 6.3 fps since the first (2250x1146)
2026-12-16 05:34:18.316 PixelWheels[17446:50076] perf: stall 103 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 103 ms
2026-12-16 05:34:18.511 PixelWheels[17446:50076] perf: stall 96 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 96 ms
2026-12-16 05:34:27.828 PixelWheels[17446:50076] perf: stall 3268 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 3268 ms
2026-12-16 05:34:27.833 PixelWheels[17446:50121] perf: main thread busy 758 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
2026-12-16 05:34:31.362 PixelWheels[17446:50121] perf: main thread busy 726 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
2026-12-16 05:34:31.365 PixelWheels[17446:50076] perf: stall 3536 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 3536 ms
2026-12-16 05:34:32.074 PixelWheels[17446:50121] perf: main thread busy 708 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
2026-12-16 05:34:32.785 PixelWheels[17446:50121] perf: main thread busy 1420 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
2026-12-16 05:34:33.497 PixelWheels[17446:50121] perf: main thread busy 2132 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
2026-12-16 05:34:34.215 PixelWheels[17446:50121] perf: main thread busy 2850 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
2026-12-16 05:34:34.432 PixelWheels[17446:50076] perf: stall 3067 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 3067 ms
2026-12-16 05:34:35.751 PixelWheels[17446:50121] perf: main thread busy 700 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
2026-12-16 05:34:36.072 PixelWheels[17446:50076] perf: stall 1640 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1640 ms
2026-12-16 05:34:36.271 PixelWheels[17446:50121] perf: main thread busy 1423 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
2026-12-16 05:34:36.354 PixelWheels[17446:50076] perf: touch on com.badlogic.gdx.backends.android.surfaceview.GLSurfaceView20, which took it
2026-12-16 05:34:36.363 PixelWheels[17446:50076] perf: stall 214 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 6 ms (1 views), other 208 ms
2026-12-16 05:34:36.373 PixelWheels[17446:50076] perf: touch on com.badlogic.gdx.backends.android.surfaceview.GLSurfaceView20, which took it
2026-12-16 05:34:36.679 PixelWheels[17446:50076] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
I/lx-jni: native first called: Java_com_badlogic_gdx_utils_BufferUtils_freeMemory
2026-12-16 05:34:37.255 PixelWheels[17446:50123] I/ScreenStack.setScreen: screen=SelectTrackScreen
2026-12-16 05:34:42.104 PixelWheels[17446:50076] perf: touch on com.badlogic.gdx.backends.android.surfaceview.GLSurfaceView20, which took it
2026-12-16 05:34:42.298 PixelWheels[17446:50123] I/ScreenStack.setScreen: screen=SelectVehicleScreen
2026-12-16 05:34:42.410 PixelWheels[17446:50076] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-16 05:35:36.133 PixelWheels[17446:50076] perf: stall 383 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 383 ms
2026-12-16 05:36:29.193 PixelWheels[17446:50123] perf: GL frames shown 2000, 5.6 fps since the first (2250x1146)
## app's system log (last lines, full in sim-applog.log)
2026-12-16 05:36:48.998 Df PixelWheels[17446:c4b8] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x11738dc00:0x11738df80:0x1171033e0] RP/PQ.01 enqueueing #193 from 100.558 to 102.570 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1212.878)
2026-12-16 05:36:51.049 Df PixelWheels[17446:c4b8] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x11738dc00:0x11738df80:0x1171033e0] RP/PQ.01 enqueueing #194 from 102.570 to 104.581 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1214.883)
2026-12-16 05:36:53.118 Df PixelWheels[17446:c4b8] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x11738dc00:0x11738df80:0x1171033e0] RP/PQ.01 enqueueing #195 from 104.581 to 106.593 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1216.897)
2026-12-16 05:36:55.154 Df PixelWheels[17446:c4b8] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x11738dc00:0x11738df80:0x1171033e0] RP/PQ.01 enqueueing #196 from 106.593 to 108.604 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1218.914)
2026-12-16 05:36:57.030 Df PixelWheels[17446:c4b8] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x11738dc00:0x11738df80:0x1171033e0] RP/PQ.01 enqueueing #197 from 108.604 to 110.616 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1220.922)
2026-12-16 05:36:59.087 Df PixelWheels[17446:c4b8] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x11738dc00:0x11738df80:0x1171033e0] RP/PQ.01 enqueueing #198 from 110.616 to 112.627 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1222.926)
2026-12-16 05:37:01.136 Df PixelWheels[17446:c4b8] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x11738dc00:0x11738df80:0x1171033e0] RP/PQ.01 enqueueing #199 from 112.627 to 114.638 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1224.941)
2026-12-16 05:37:03.184 Df PixelWheels[17446:c4b8] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x11738dc00:0x11738df80:0x1171033e0] RP/PQ.01 enqueueing #200 from 114.638 to 116.650 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1226.957)
2026-12-16 05:37:05.232 Df PixelWheels[17446:c4b8] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x11738dc00:0x11738df80:0x1171033e0] RP/PQ.01 enqueueing #201 from 116.650 to 118.661 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1228.962)
2026-12-16 05:37:07.110 Df PixelWheels[17446:c4b8] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x11738dc00:0x11738df80:0x1171033e0] RP/PQ.01 enqueueing #202 from 118.661 to 120.673 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1230.981)
2026-12-16 05:37:09.146 Df PixelWheels[17446:c4b8] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x11738dc00:0x11738df80:0x1171033e0] RP/PQ.01 enqueueing #203 from 120.673 to 122.684 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1232.987)
2026-12-16 05:37:11.226 Df PixelWheels[17446:c4b8] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x11738dc00:0x11738df80:0x1171033e0] RP/PQ.01 enqueueing #204 from 122.684 to 124.696 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1235.000)
2026-12-16 05:37:13.253 Df PixelWheels[17446:c4b8] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x11738dc00:0x11738df80:0x1171033e0] RP/PQ.01 enqueueing #205 from 124.696 to 126.707 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1237.006)
2026-12-16 05:37:15.131 Df PixelWheels[17446:c4b8] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x11738dc00:0x11738df80:0x1171033e0] RP/PQ.01 enqueueing #206 from 126.707 to 128.718 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1239.026)
2026-12-16 05:37:17.190 Df PixelWheels[17446:c4b8] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x11738dc00:0x11738df80:0x1171033e0] RP/PQ.01 enqueueing #207 from 128.718 to 130.730 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1241.030)
2026-12-16 05:37:19.238 Df PixelWheels[17446:c4b8] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x11738dc00:0x11738df80:0x1171033e0] RP/PQ.01 enqueueing #208 from 130.730 to 132.741 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1243.046)
2026-12-16 05:37:21.306 Df PixelWheels[17446:c4b8] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x11738dc00:0x11738df80:0x1171033e0] RP/PQ.01 enqueueing #209 from 132.741 to 134.753 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1245.060)
2026-12-16 05:37:23.344 Df PixelWheels[17446:c4b8] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x11738dc00:0x11738df80:0x1171033e0] RP/PQ.01 enqueueing #210 from 134.753 to 136.764 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1247.065)
2026-12-16 05:37:25.222 Df PixelWheels[17446:c4b8] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x11738dc00:0x11738df80:0x1171033e0] RP/PQ.01 enqueueing #211 from 136.764 to 138.776 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1249.085)
2026-12-16 05:37:25.236 Df PixelWheels[17446:10330] [com.apple.coremedia:] <<<< Boss >>>> figPlaybackBoss_MentorStopping: <0x11738e680|I/EUD.01> all mentors are now idle
2026-12-16 05:37:25.236 Df PixelWheels[17446:10330] [com.apple.coremedia:] <<<< Boss >>>> bossScheduleReachedEndCallbackUsingRenderPipelineQueueEndPTS: <0x11738e680|I/EUD.01> scheduling reachedEnd timer using overall end time 141.074.
2026-12-16 05:37:25.236 Df PixelWheels[17446:10330] [com.apple.coremedia:] <<<< Boss >>>> bossScheduleReachedEndCallbackForTime: <0x11738e680|I/EUD.01> called, endTime = 141.074
2026-12-16 05:37:25.243 Df PixelWheels[17446:10330] [com.apple.coremedia:] <<<< Boss >>>> figPlaybackBoss_sendBecameIdleNotificationIfNowIdle: <0x11738e680|I/EUD.01> posting BecameIdle notification now that all mentors have finished prerolling
2026-12-16 05:37:25.246 Df PixelWheels[17446:1032f] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_prepareNextItemForTransition: [0x117364f00|P/PQ] <0x10eb50a00|I/EUD.01> called
2026-12-16 05:37:25.247 Df PixelWheels[17446:1032f] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_doingGapless: P/PQ NO, because actionAtEnd (1) is not kFigPlayerActionCode_Advance
## where the time went
+0s start
+6s signed
+209s booted, home screen up
+225s installed
+229s launched
+311s watched 45s
+313s input tool ready
+559s steps done
+637s recording turned into GIF and contact sheet
+654s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+4s] AXe ready: v2.3.0
[+11s] Pillow ready
[+30s] frames.swift compiled
[+30s] all ready
