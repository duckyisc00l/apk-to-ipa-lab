SUMMARY: FAIL. launched, still running, crash reports 0, steps 4 ok / 2 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.tuxrider (TuxRider)
simulator: iPhone 17 7A654C94-4A1D-4F23-8C91-662448C37039
Mach-O 64-bit executable arm64
com.duckyisc00l.tuxrider: 12659
launched (try 1)
## input steps
input tool: axe v2.3.0
screen: 874x402 points (steps may give X and Y in points or as 50%)
landscape: 874x402 points
shot 0-menu
tap 25% 44%
shot 1-training
tap 85% 88% (try 2)
shot 2-bunny-hill
hold 85% 88% 0.5s (input stopped part way: may have gone through)
shot 3-race-held
hold 82% 91% 0.5s
shot 4-race-lower
key return FAILED: Error: The input was refused. No input was sent.
shot 5-racing
hold 15% 60% 2s FAILED: Error: The input was refused. No input was sent.
shot 6-turn
shot 7-later
fps: no motion seen (371 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
## input errors (last lines)
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:5: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:6: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:24: MediaPlayer error: Operation Stopped   [x12 similar]
sim-console.log:47: objc[12659]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x1293c4310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:79: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:93: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:149: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:152: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:153: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:180: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
sim-applog.log:202: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke_2: currentItem KVO: P/ER will willChange AVPlayer.currentItem
sim-applog.log:203: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/ER did willChange AVPlayer.currentItem
sim-applog.log:205: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/ER setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:206: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/ER will didChange AVPlayer.currentItem
sim-applog.log:207: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/ER did didChange AVPlayer.currentItem
sim-applog.log:227: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke_2: currentItem KVO: P/WT will willChange AVPlayer.currentItem
sim-applog.log:228: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/WT did willChange AVPlayer.currentItem
sim-applog.log:230: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/WT setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:231: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/WT will didChange AVPlayer.currentItem
sim-applog.log:232: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/WT did didChange AVPlayer.currentItem
sim-applog.log:251: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke_2: currentItem KVO: P/QY will willChange AVPlayer.currentItem
sim-applog.log:252: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/QY did willChange AVPlayer.currentItem
sim-applog.log:254: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/QY setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:255: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/QY will didChange AVPlayer.currentItem
... and 44 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: flat views 2, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 5500 ms after launch, 501 ms after main()
perf: stall 104 ms = app code (taps, posts) 15 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 86 ms (5 views), other 2 ms
perf: warmed the main font in 458 ms (background)
perf: image ImageButton#ffffffff -> icon.png
perf: stall 131 ms = app code (taps, posts) 125 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (6 views), other 5 ms
perf: 4 frames, main thread stalls 3 over 16.7 ms, 2 over 50 ms, longest 131.2 ms, runtime work 4 us avg, 5 us max | so far 1 s drawing, 3 stalls, 2 over 50 ms, longest 131.2 ms, work max 5 us
perf: stall 51 ms = app code (taps, posts) 50 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1 ms
perf: audio session ready in 895 ms (off the main thread)
perf: stall 58 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 58 ms
perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 51 ms
perf: text input warmed in 112 ms
perf: stall 117 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 117 ms
perf: warmed fallback fonts in 351 ms (background), each ms: 140 90 18 15 9 10 0 6 7 16 1 9 18 2 1 0 0 0
perf: stall 387 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 387 ms
perf: stall 167 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 167 ms
perf: stall 281 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 281 ms
perf: stall 73 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 73 ms
perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 59 ms
perf: stall 58 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 58 ms
perf: stall 69 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 69 ms
perf: tap redrew nothing in the runtime within 300 ms (#22: a native control, or nothing to change)
perf: tap redrew nothing in the runtime within 300 ms (#22: a native control, or nothing to change)
perf: tap redrew nothing in the runtime within 300 ms (#22: a native control, or nothing to change)
perf: tap redrew nothing in the runtime within 300 ms (#22: a native control, or nothing to change)
perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
perf: stall 73 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 73 ms
## last lines of the app's output
2026-12-15 05:39:22.924 TuxRider[12659:39267] perf: stall 131 ms = app code (taps, posts) 125 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (6 views), other 5 ms
2026-12-15 05:39:22.955 TuxRider[12659:39267] frames: display link silent, using timers at 60 Hz
2026-12-15 05:39:23.131 TuxRider[12659:39267] perf: 4 frames, main thread stalls 3 over 16.7 ms, 2 over 50 ms, longest 131.2 ms, runtime work 4 us avg, 5 us max | so far 1 s drawing, 3 stalls, 2 over 50 ms, longest 131.2 ms, work max 5 us
2026-12-15 05:39:23.613 TuxRider[12659:39267] perf: stall 51 ms = app code (taps, posts) 50 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1 ms
2026-12-15 05:39:23.695 TuxRider[12659:39518] perf: audio session ready in 895 ms (off the main thread)
2026-12-15 05:39:23.763 TuxRider[12659:39267] MediaPlayer error: Operation Stopped
2026-12-15 05:39:23.763 TuxRider[12659:39267] MediaPlayer error: Operation Stopped
2026-12-15 05:39:23.763 TuxRider[12659:39267] MediaPlayer error: Operation Stopped
2026-12-15 05:39:23.763 TuxRider[12659:39267] MediaPlayer error: Operation Stopped
2026-12-15 05:39:23.763 TuxRider[12659:39267] MediaPlayer error: Operation Stopped
2026-12-15 05:39:23.763 TuxRider[12659:39267] MediaPlayer error: Operation Stopped
2026-12-15 05:39:23.984 TuxRider[12659:39267] perf: stall 58 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 58 ms
Tux Rider World Challenge -- http://www.barlow-server.com
a fork from:
Tux Racer 0.61pre -- a Sunspire Studios Production (http://www.sunspirestudios.com)
(c) 1999-2000 Jasmin F. Patry <jfpatry@sunspirestudios.com>
"Tux Racer" is a trademark of Jasmin F. Patry
Tux Rider World Challenge comes with ABSOLUTELY NO WARRANTY. This is free software,
and you are welcome to redistribute it under certain conditions.
See http://www.gnu.org/copyleft/gpl.html for details.

2026-12-15 05:39:24.391 TuxRider[12659:39267] perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 51 ms
2026-12-15 05:39:25.178 TuxRider[12659:39267] perf: text input warmed in 112 ms
2026-12-15 05:39:25.178 TuxRider[12659:39267] perf: stall 117 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 117 ms
2026-12-15 05:39:26.225 TuxRider[12659:39401] perf: warmed fallback fonts in 351 ms (background), each ms: 140 90 18 15 9 10 0 6 7 16 1 9 18 2 1 0 0 0
2026-12-15 05:39:52.081 TuxRider[12659:39267] ax: check ok, 0 views hold painted text, 0 elements
2026-12-15 05:40:45.845 TuxRider[12659:39267] perf: stall 387 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 387 ms
2026-12-15 05:40:46.012 TuxRider[12659:39267] perf: stall 167 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 167 ms
objc[12659]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x1293c4310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebKit.axbundle/WebKit (0x12944c398). This may cause spurious casting failures and mysterious crashes. One of the duplicates must be removed or renamed.
2026-12-15 05:40:47.944 TuxRider[12659:39267] perf: stall 281 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 281 ms
2026-12-15 05:40:48.017 TuxRider[12659:39267] perf: stall 73 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 73 ms
2026-12-15 05:40:48.547 TuxRider[12659:39267] perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 59 ms
2026-12-15 05:40:49.342 TuxRider[12659:39267] perf: stall 58 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 58 ms
2026-12-15 05:41:13.029 TuxRider[12659:39267] perf: stall 69 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 69 ms
2026-12-15 05:41:13.334 TuxRider[12659:39267] perf: tap redrew nothing in the runtime within 300 ms (#22: a native control, or nothing to change)
2026-12-15 05:41:48.839 TuxRider[12659:39267] perf: tap redrew nothing in the runtime within 300 ms (#22: a native control, or nothing to change)
2026-12-15 05:42:09.032 TuxRider[12659:39267] perf: tap redrew nothing in the runtime within 300 ms (#22: a native control, or nothing to change)
2026-12-15 05:42:42.832 TuxRider[12659:39267] perf: tap redrew nothing in the runtime within 300 ms (#22: a native control, or nothing to change)
2026-12-15 05:43:15.271 TuxRider[12659:39267] perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
2026-12-15 05:44:58.048 TuxRider[12659:39267] perf: stall 73 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 73 ms
## app's system log (last lines, full in sim-applog.log)
2026-12-15 05:44:53.778 Df TuxRider[12659:de07] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_applySoftwareVolume: [0x110225400] P/WT rp: NULL, propertyName = SoftwareVolume1, targetVolume = 0.04, rampDuration = 0.00, synchronous = NO
2026-12-15 05:44:53.779 Df TuxRider[12659:de07] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_applySoftwareVolume: [0x110225400] P/WT can't apply volume, no audio render pipeline
2026-12-15 05:44:53.939 Df TuxRider[12659:de07] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_applySoftwareVolume: [0x110225400] P/WT rp: NULL, propertyName = SoftwareVolume1, targetVolume = 0.02, rampDuration = 0.00, synchronous = NO
2026-12-15 05:44:53.939 Df TuxRider[12659:de07] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_applySoftwareVolume: [0x110225400] P/WT can't apply volume, no audio render pipeline
2026-12-15 05:44:54.156 Df TuxRider[12659:de07] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_applySoftwareVolume: [0x110225400] P/WT rp: NULL, propertyName = SoftwareVolume1, targetVolume = 0.02, rampDuration = 0.00, synchronous = NO
2026-12-15 05:44:54.157 Df TuxRider[12659:de07] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_applySoftwareVolume: [0x110225400] P/WT can't apply volume, no audio render pipeline
2026-12-15 05:44:54.639 Df TuxRider[12659:de07] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_applySoftwareVolume: [0x110225400] P/WT rp: NULL, propertyName = SoftwareVolume1, targetVolume = 0.04, rampDuration = 0.00, synchronous = NO
2026-12-15 05:44:54.639 Df TuxRider[12659:de07] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_applySoftwareVolume: [0x110225400] P/WT can't apply volume, no audio render pipeline
2026-12-15 05:44:55.134 Df TuxRider[12659:de07] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_applySoftwareVolume: [0x110225400] P/WT rp: NULL, propertyName = SoftwareVolume1, targetVolume = 0.02, rampDuration = 0.00, synchronous = NO
2026-12-15 05:44:55.134 Df TuxRider[12659:f5f1] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_applySoftwareVolume: [0x110226d00] P/DL rp: NULL, propertyName = SoftwareVolume1, targetVolume = 0.01, rampDuration = 0.00, synchronous = NO
2026-12-15 05:44:55.135 Df TuxRider[12659:f5f1] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_applySoftwareVolume: [0x110226d00] P/DL can't apply volume, no audio render pipeline
2026-12-15 05:44:55.135 Df TuxRider[12659:de07] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_applySoftwareVolume: [0x110225400] P/WT can't apply volume, no audio render pipeline
2026-12-15 05:44:55.137 Df TuxRider[12659:9a7e] [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _setRate:rateChangeReason:figPlayerSetRateHandler:]_block_invoke: P/DL setting timeControlStatus=1, reasonForWaitingToPlay=AVPlayerWaitingWhileEvaluatingBufferingRateReason
2026-12-15 05:44:55.139 Df TuxRider[12659:f5f1] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_getNextPlaybackState: [0x110226d00] P/DL new playback state: WaitingForPlayabilityEstimate (Player) (playerRate: 1.000), WILL NOT update boss rate (nan), previous state: Paused, change reason: ClientInitiated, playthrough prediction: unknown, options: None
2026-12-15 05:44:56.766 Df TuxRider[12659:f5f1] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_applySoftwareVolume: [0x110225400] P/WT rp: NULL, propertyName = SoftwareVolume1, targetVolume = 0.00, rampDuration = 0.00, synchronous = NO
2026-12-15 05:44:56.767 Df TuxRider[12659:de07] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_applySoftwareVolume: [0x110226d00] P/DL rp: NULL, propertyName = SoftwareVolume1, targetVolume = 0.04, rampDuration = 0.00, synchronous = NO
2026-12-15 05:44:56.775 Df TuxRider[12659:de07] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_applySoftwareVolume: [0x110226d00] P/DL can't apply volume, no audio render pipeline
2026-12-15 05:44:56.776 Df TuxRider[12659:f5f1] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_applySoftwareVolume: [0x110225400] P/WT can't apply volume, no audio render pipeline
2026-12-15 05:44:57.012 Df TuxRider[12659:9a7e] [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _setRate:rateChangeReason:figPlayerSetRateHandler:]_block_invoke: P/DL setting timeControlStatus=0, reasonForWaitingToPlay=(null)
2026-12-15 05:44:57.015 Df TuxRider[12659:de07] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_getNextPlaybackState: [0x110226d00] P/DL new playback state: Paused (Player) (playerRate: 0.000), WILL NOT update boss rate (nan), previous state: WaitingForPlayabilityEstimate, change reason: ClientInitiated, playthrough prediction: unknown, options: None
2026-12-15 05:44:57.015 Df TuxRider[12659:9a7e] [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _setRate:rateChangeReason:figPlayerSetRateHandler:]_block_invoke: P/WT setting timeControlStatus=0, reasonForWaitingToPlay=(null)
2026-12-15 05:44:57.016 Df TuxRider[12659:de07] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_getNextPlaybackState: [0x110225400] P/WT new playback state: Paused (Player) (playerRate: 0.000), WILL NOT update boss rate (nan), previous state: WaitingForPlayabilityEstimate, change reason: ClientInitiated, playthrough prediction: unknown, options: None
2026-12-15 05:44:57.785 E  TuxRider[12659:9a63] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-15 05:44:57.788 Df TuxRider[12659:9963] perf: stall 73 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 73 ms
2026-12-15 05:44:59.509 E  TuxRider[12659:9a63] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
## where the time went
+0s start
+5s signed
+222s booted, home screen up
+242s installed
+246s launched
+326s watched 45s
+326s input tool ready
+611s steps done
+762s recording turned into GIF and contact sheet
+780s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+3s] AXe ready: v2.3.0
[+8s] Pillow ready
[+30s] frames.swift compiled
[+30s] all ready
