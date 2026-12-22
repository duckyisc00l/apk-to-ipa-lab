SUMMARY: PASS. launched, still running, crash reports 0, steps 4 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.pixelwheels (PixelWheels)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.pixelwheels: 35977
launched (try 1)
## input steps
input tool: axe 1.6.0
screen: 402x874 points (steps may give X and Y in points or as 50%)
landscape: 874x402 points on the sideways game (turned to upright points for taps)
area app: 750x382 points at 62,0
shot 0-menu
tap 50% 35%
shot 1-after-quick-race
tap 95% 84%
shot 2-after-next
tap 95% 84%
shot 3-race-loading
shot 4-race
key up
shot 5-driving
after the steps: still running
fps: no motion seen (377 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:108: objc[35977]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x12a9f0310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:86: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:100: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:141: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:142: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:154: [com.apple.locationd.Core:Core] {"msg":"file does not exist... clearing", "file":/Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/private/var/Managed Preferences/kCFPreferencesCurrentUser/com.apple.CoreMotion.plist, "error":Error Domain=NSCocoaErrorDomain Code=260 "The file “com.apple.CoreMotion.
sim-applog.log:225: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke_2: currentItem KVO: P/GA will willChange AVPlayer.currentItem
sim-applog.log:226: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/GA did willChange AVPlayer.currentItem
sim-applog.log:228: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/GA setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:229: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/GA will didChange AVPlayer.currentItem
sim-applog.log:230: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/GA did didChange AVPlayer.currentItem
sim-applog.log:249: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke_2: currentItem KVO: P/JE will willChange AVPlayer.currentItem
sim-applog.log:250: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/JE did willChange AVPlayer.currentItem
sim-applog.log:252: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/JE setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:253: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/JE will didChange AVPlayer.currentItem
sim-applog.log:254: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/JE did didChange AVPlayer.currentItem
sim-applog.log:273: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke_2: currentItem KVO: P/DS will willChange AVPlayer.currentItem
sim-applog.log:274: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/DS did willChange AVPlayer.currentItem
sim-applog.log:276: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/DS setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:277: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/DS will didChange AVPlayer.currentItem
sim-applog.log:278: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/DS did didChange AVPlayer.currentItem
sim-applog.log:312: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke_2: currentItem KVO: P/PE will willChange AVPlayer.currentItem
... and 82 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: flat views 1, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 5762 ms after launch, 615 ms after main()
perf: stall 86 ms = app code (taps, posts) 56 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 39 ms (6 views), other 0 ms
perf: warmed the main font in 74 ms (background, from main())
perf: audio session ready in 378 ms (off the main thread)
perf: 2 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 86.3 ms, runtime work 125 us avg, 125 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 86.3 ms, work max 125 us
perf: GL frames shown 1, first one (2250x1146)
perf: GL frames shown 10, 14.4 fps since the first (2250x1146)
perf: text input warmed in 45 ms
perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
perf: warmed fallback fonts in 861 ms (background), each ms: 131 84 12 10 5 23 0 37 12 15 69 8 4 3 2 0 0 0
perf: GL frames shown 100, 15.4 fps since the first (2250x1146)
perf: stall 202 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 202 ms
perf: stall 150 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 150 ms
perf: stall 163 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 163 ms
perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
perf: GL frames shown 1000, 12.3 fps since the first (2250x1146)
perf: touch on com.badlogic.gdx.backends.android.surfaceview.GLSurfaceView20, which took it
perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
perf: touch on com.badlogic.gdx.backends.android.surfaceview.GLSurfaceView20, which took it
perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
perf: touch on com.badlogic.gdx.backends.android.surfaceview.GLSurfaceView20, which took it
perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
perf: main thread busy 724 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: stall 1276 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1276 ms
perf: GL frames shown 2000, 11.0 fps since the first (2250x1146)
perf: stall 81 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 81 ms
perf: stall 91 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 91 ms
## last lines of the app's output
I/lx-jni: native first called: Java_com_badlogic_gdx_graphics_g2d_freetype_FreeType_00024Face_doneFace
I/lx-jni: native first called: Java_com_badlogic_gdx_graphics_g2d_freetype_FreeType_00024Library_doneFreeType
2026-12-22 00:11:00.596 PixelWheels[35977:92719] perf: audio session ready in 378 ms (off the main thread)
I/lx-jni: native first called: Java_com_badlogic_gdx_graphics_g2d_freetype_FreeType_00024Library_strokerNew
I/lx-jni: native first called: Java_com_badlogic_gdx_graphics_g2d_freetype_FreeType_00024Stroker_set
I/lx-jni: native first called: Java_com_badlogic_gdx_graphics_g2d_freetype_FreeType_00024Glyph_strokeBorder
I/lx-jni: native first called: Java_com_badlogic_gdx_graphics_g2d_freetype_FreeType_00024Stroker_done
2026-12-22 00:11:00.970 PixelWheels[35977:92632] perf: 2 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 86.3 ms, runtime work 125 us avg, 125 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 86.3 ms, work max 125 us
I/lx-jni: native first called: Java_com_badlogic_gdx_utils_BufferUtils_newDisposableByteBuffer
I/lx-jni: native first called: Java_com_badlogic_gdx_math_Matrix4_prj
2026-12-22 00:11:01.083 PixelWheels[35977:92714] I/ScreenStack.setScreen: screen=MainMenuScreen
I/lx-jni: native first called: Java_com_badlogic_gdx_utils_BufferUtils_copyJni___3FLjava_nio_Buffer_2II
2026-12-22 00:11:01.363 PixelWheels[35977:92714] perf: GL frames shown 1, first one (2250x1146)
2026-12-22 00:11:01.473 PixelWheels[35977:92714] frames: display link gave no tick in 100 ms, render threads use their own timer
2026-12-22 00:11:01.988 PixelWheels[35977:92714] perf: GL frames shown 10, 14.4 fps since the first (2250x1146)
2026-12-22 00:11:02.947 PixelWheels[35977:92632] perf: text input warmed in 45 ms
2026-12-22 00:11:02.948 PixelWheels[35977:92632] perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
2026-12-22 00:11:03.949 PixelWheels[35977:92710] perf: warmed fallback fonts in 861 ms (background), each ms: 131 84 12 10 5 23 0 37 12 15 69 8 4 3 2 0 0 0
2026-12-22 00:11:05.301 PixelWheels[35977:93372] D/ProfileInstaller: Installing profile for com.agateau.tinywheels.android
2026-12-22 00:11:07.778 PixelWheels[35977:92714] perf: GL frames shown 100, 15.4 fps since the first (2250x1146)
2026-12-22 00:11:29.902 PixelWheels[35977:92632] ax: check ok, 0 views hold painted text, 0 elements
2026-12-22 00:11:51.596 PixelWheels[35977:92632] perf: stall 202 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 202 ms
2026-12-22 00:11:51.746 PixelWheels[35977:92632] perf: stall 150 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 150 ms
objc[35977]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x12a9f0310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebKit.axbundle/WebKit (0x12a918398). This may cause spurious casting failures and mysterious crashes. One of the duplicates must be removed or renamed.
2026-12-22 00:11:52.945 PixelWheels[35977:92632] perf: stall 163 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 163 ms
2026-12-22 00:11:53.001 PixelWheels[35977:92632] perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
2026-12-22 00:12:22.909 PixelWheels[35977:92714] perf: GL frames shown 1000, 12.3 fps since the first (2250x1146)
2026-12-22 00:12:24.459 PixelWheels[35977:92632] perf: touch on com.badlogic.gdx.backends.android.surfaceview.GLSurfaceView20, which took it
I/lx-jni: native first called: Java_com_badlogic_gdx_utils_BufferUtils_freeMemory
2026-12-22 00:12:24.587 PixelWheels[35977:92714] I/ScreenStack.setScreen: screen=SelectTrackScreen
2026-12-22 00:12:24.764 PixelWheels[35977:92632] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-22 00:12:30.959 PixelWheels[35977:92632] perf: touch on com.badlogic.gdx.backends.android.surfaceview.GLSurfaceView20, which took it
2026-12-22 00:12:31.261 PixelWheels[35977:92632] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-22 00:12:37.600 PixelWheels[35977:92632] perf: touch on com.badlogic.gdx.backends.android.surfaceview.GLSurfaceView20, which took it
2026-12-22 00:12:37.910 PixelWheels[35977:92632] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-22 00:13:04.941 PixelWheels[35977:92712] perf: main thread busy 724 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
2026-12-22 00:13:05.090 PixelWheels[35977:92632] perf: stall 1276 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1276 ms
2026-12-22 00:14:03.884 PixelWheels[35977:92714] perf: GL frames shown 2000, 11.0 fps since the first (2250x1146)
2026-12-22 00:14:13.041 PixelWheels[35977:92632] perf: stall 81 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 81 ms
2026-12-22 00:14:13.232 PixelWheels[35977:92632] perf: stall 91 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 91 ms
## app's system log (last lines, full in sim-applog.log)
2026-12-22 00:13:45.037 Df PixelWheels[35977:16b3c] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x10f4dc000:0x10f4dc380:0x113fac5a0] RP/FX.01 enqueueing #85 from 26.136 to 28.147 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1170.086)
2026-12-22 00:13:47.106 Df PixelWheels[35977:16b3c] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x10f4dc000:0x10f4dc380:0x113fac5a0] RP/FX.01 enqueueing #86 from 28.147 to 30.158 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1172.100)
2026-12-22 00:13:49.154 Df PixelWheels[35977:16b3c] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x10f4dc000:0x10f4dc380:0x113fac5a0] RP/FX.01 enqueueing #87 from 30.158 to 32.170 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1174.116)
2026-12-22 00:13:51.033 Df PixelWheels[35977:16b3c] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x10f4dc000:0x10f4dc380:0x113fac5a0] RP/FX.01 enqueueing #88 from 32.170 to 34.181 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1176.124)
2026-12-22 00:13:53.101 Df PixelWheels[35977:16b3c] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x10f4dc000:0x10f4dc380:0x113fac5a0] RP/FX.01 enqueueing #89 from 34.181 to 36.193 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1178.138)
2026-12-22 00:13:53.437 E  PixelWheels[35977:16a30] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 00:13:55.148 Df PixelWheels[35977:16b3c] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x10f4dc000:0x10f4dc380:0x113fac5a0] RP/FX.01 enqueueing #90 from 36.193 to 38.204 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1180.147)
2026-12-22 00:13:57.237 Df PixelWheels[35977:16b3c] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x10f4dc000:0x10f4dc380:0x113fac5a0] RP/FX.01 enqueueing #91 from 38.204 to 40.216 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1182.159)
2026-12-22 00:13:59.105 Df PixelWheels[35977:16b3c] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x10f4dc000:0x10f4dc380:0x113fac5a0] RP/FX.01 enqueueing #92 from 40.216 to 42.227 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1184.168)
2026-12-22 00:14:01.151 Df PixelWheels[35977:16b3c] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x10f4dc000:0x10f4dc380:0x113fac5a0] RP/FX.01 enqueueing #93 from 42.227 to 44.238 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1186.184)
2026-12-22 00:14:03.231 Df PixelWheels[35977:16b3c] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x10f4dc000:0x10f4dc380:0x113fac5a0] RP/FX.01 enqueueing #94 from 44.238 to 46.250 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1188.197)
2026-12-22 00:14:03.883 Df PixelWheels[35977:16a2a] perf: GL frames shown 2000, 11.0 fps since the first (2250x1146)
2026-12-22 00:14:05.110 Df PixelWheels[35977:16b3c] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x10f4dc000:0x10f4dc380:0x113fac5a0] RP/FX.01 enqueueing #95 from 46.250 to 48.261 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1190.205)
2026-12-22 00:14:07.157 Df PixelWheels[35977:16b3c] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x10f4dc000:0x10f4dc380:0x113fac5a0] RP/FX.01 enqueueing #96 from 48.261 to 50.273 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1192.221)
2026-12-22 00:14:09.226 Df PixelWheels[35977:16b3c] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x10f4dc000:0x10f4dc380:0x113fac5a0] RP/FX.01 enqueueing #97 from 50.273 to 52.284 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1194.224)
2026-12-22 00:14:11.274 Df PixelWheels[35977:16b3c] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x10f4dc000:0x10f4dc380:0x113fac5a0] RP/FX.01 enqueueing #98 from 52.284 to 54.296 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1196.240)
2026-12-22 00:14:13.041 Df PixelWheels[35977:169d8] perf: stall 81 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 81 ms
2026-12-22 00:14:13.056 E  PixelWheels[35977:16a30] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-22 00:14:13.147 Df PixelWheels[35977:16b3c] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x10f4dc000:0x10f4dc380:0x113fac5a0] RP/FX.01 enqueueing #99 from 54.296 to 56.307 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1198.253)
2026-12-22 00:14:13.232 Df PixelWheels[35977:169d8] perf: stall 91 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 91 ms
2026-12-22 00:14:15.238 Df PixelWheels[35977:16b3c] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x10f4dc000:0x10f4dc380:0x113fac5a0] RP/FX.01 enqueueing #100 from 56.307 to 58.318 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1200.266)
2026-12-22 00:14:17.296 Df PixelWheels[35977:16b3c] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x10f4dc000:0x10f4dc380:0x113fac5a0] RP/FX.01 enqueueing #101 from 58.318 to 60.330 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1202.269)
2026-12-22 00:14:19.334 Df PixelWheels[35977:16b3c] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x10f4dc000:0x10f4dc380:0x113fac5a0] RP/FX.01 enqueueing #102 from 60.330 to 62.341 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1204.286)
2026-12-22 00:14:21.222 Df PixelWheels[35977:16b3c] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x10f4dc000:0x10f4dc380:0x113fac5a0] RP/FX.01 enqueueing #103 from 62.341 to 64.353 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1206.293)
2026-12-22 00:14:23.303 Df PixelWheels[35977:16b3c] [com.apple.coremedia:] <<<< FAQ >>>> subaq_enqueueAQBufferIntoAudioQueue: [0x10f4dc000:0x10f4dc380:0x113fac5a0] RP/FX.01 enqueueing #104 from 64.353 to 66.364 (duration: 2.011429, total: 4.022857) start time:(requested media: nan, actual host: 1208.306)
## where the time went
+0s start
+5s signed
+9s booted, home screen up
+11s installed
+14s launched
+64s watched 45s
+65s input tool ready
+147s steps done
+210s recording turned into GIF and contact sheet
+224s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+2s] AXe ready: v2.3.0
[+8s] Pillow ready
[+19s] frames.swift compiled
[+19s] all ready
