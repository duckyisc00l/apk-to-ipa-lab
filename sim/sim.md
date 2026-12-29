SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.labcheckxapk (LabCheckXAPK)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.labcheckxapk: 5206
launched (try 1)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-console.log:3: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:4: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-applog.log:12: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:79: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:93: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:149: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:166: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:167: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:195: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
sim-applog.log:244: [com.apple.avfaudio:avae]      AVAudioIONodeImpl.mm:235   Engine@0x10dc36ac0: associating with audio session (0x0), error -10879
sim-applog.log:271: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1461  Could not load preset file, invalid model/product name!
sim-applog.log:364: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke_2: currentItem KVO: P/HR will willChange AVPlayer.currentItem
sim-applog.log:365: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/HR did willChange AVPlayer.currentItem
sim-applog.log:367: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/HR setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:368: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/HR will didChange AVPlayer.currentItem
sim-applog.log:369: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/HR did didChange AVPlayer.currentItem
## smoothness (perf probe)
perf: before main(): launch command to process start 4 s, process start to main() 3.2 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image ImageView#7f050005 -> ic_dot.png
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 183 ms (background, from main())
perf: flat views 14, turned real: children 2, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 8357 ms after launch, 931 ms after main()
perf: startup (ms after main): app delegate 136, didFinishLaunching 173, native libraries 275, droid start 470, Application made 471, providers 471, Application.onCreate 494, window 533, MainActivity resumed 721, MainActivity.onCreate 725, first frame 931
perf: stall 264 ms = app code (taps, posts) 93 ms (inflating 31 ms, 1 layouts), frame pass 0 ms (measure+layout 23 ms), drawing 109 ms (35 views), other 61 ms
perf:   by view class (own ms x calls): TextView 21 ms (measure 20.7 x20, layout 0.0 x9, create 0.8 x5, attach 0.4 x5); LinearLayout 5 ms (measure 0.0 x14, layout 0.8 x7, create 0.5 x4, attach 3.7 x4); Button 2 ms (measure 0.8 x20, layout 0.0 x8, create 0.5 x8, attach 1.2 x8); Spinner 2 ms (measure 0.0 x2, layout 0.0 x1, create 2.0 x1, attach 0.0 x1); ImageView 1 ms (measure 0.0 x2, layout 0.0 x1, create 0.4 x1, attach 0.8 x1)
perf: 40 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 264.2 ms, runtime work 85 us avg, 239 us max | so far 1 s drawing, 3 stalls, 1 over 50 ms, longest 264.2 ms, work max 239 us
perf: audio session ready in 676 ms (off the main thread)
perf: 43 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.2 ms, runtime work 113 us avg, 811 us max | so far 2 s drawing, 4 stalls, 1 over 50 ms, longest 264.2 ms, work max 811 us
perf: stall 150 ms = app code (taps, posts) 146 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 4 ms
perf: warmed 13 view classes in 109 ms (background)
perf: warmed fallback fonts in 994 ms (background), each ms: 230 160 45 15 9 43 1 3 38 15 1 2 14 3 1 0 10 0
perf: text input warmed in 55 ms
perf: stall 62 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 62 ms
perf: startup at 15 s (ms after main): app delegate 136, didFinishLaunching 173, native libraries 275, droid start 470, Application made 471, providers 471, Application.onCreate 494, window 533, MainActivity resumed 721, MainActivity.onCreate 725, text input warmed 5599
perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 59 ms
perf: stall 99 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 99 ms
perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
perf: stall 90 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 90 ms
perf: stall 97 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 97 ms
## last lines of the app's output
    at java.lang.Object.wait(Object.java:165)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:16)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:161)
    at java.lang.Thread.run(Thread.java)
2026-12-29 19:53:51.709 LabCheckXAPK[5206:20611] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:165)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 19:53:51.710 LabCheckXAPK[5206:20611] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:65973)
    at lab.droid.ios.Main.main(Main.java:65652)
2026-12-29 19:53:51.710 LabCheckXAPK[5206:20611] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-29 19:53:51.711 LabCheckXAPK[5206:20611] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:53)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 19:53:51.711 LabCheckXAPK[5206:20611] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15304)
    at java.lang.Thread.getAllStackTraces(Thread.java)
    at lab.droid.Droid$1.run(Droid.java:94)
    at java.lang.Thread.run(Thread.java)
2026-12-29 19:54:18.570 LabCheckXAPK[5206:20514] perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 59 ms
2026-12-29 19:54:18.579 LabCheckXAPK[5206:20514] perf: stall 99 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 99 ms
2026-12-29 19:54:33.978 LabCheckXAPK[5206:20514] perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
2026-12-29 19:54:33.990 LabCheckXAPK[5206:20514] perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
2026-12-29 19:55:14.731 LabCheckXAPK[5206:20514] perf: stall 90 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 90 ms
2026-12-29 19:55:17.811 LabCheckXAPK[5206:20514] perf: stall 97 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 97 ms
## app's system log (last lines, full in sim-applog.log)
2026-12-29 19:55:17.933 E  LabCheckXAPK[5206:6a6b] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> signalled err=-12864 at <>:10127
2026-12-29 19:55:17.943 Df LabCheckXAPK[5206:6a6b] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_gracefullyRemoveItemFromPlayQueue: [0x10de9c500] P/HR play queue now: []
2026-12-29 19:55:17.944 Df LabCheckXAPK[5206:6a6b] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_stopResetDisturbReprepareAndResumeWithTransaction: [0x10de9c500] P/HR called for reason: playerfig_RemoveFromPlayQueue
2026-12-29 19:55:17.951 Df LabCheckXAPK[5206:6a6b] [com.apple.coremedia:] <<<< FAQ TIMING SHIM >>>> FigAudioQueueTimingShimStop: [0x10dedd4a0] Calling AudioQueueStop(0x145600b, immediate:1)
2026-12-29 19:55:17.961 Df LabCheckXAPK[5206:5078] [com.apple.coremedia:] <<<< FAQ >>>> subaq_startStopListener: [0x145600b] AudioQueue signaled 'IsRunning' change for token: 1364e52f0.
2026-12-29 19:55:17.961 Df LabCheckXAPK[5206:5078] [com.apple.coremedia:] <<<< FAQ >>>> subaq_startStopListener: [0x10dc81880:0x10dc81c00:0x145600b] RP/HR.01 AudioQueue has stopped
2026-12-29 19:55:17.962 Df LabCheckXAPK[5206:6a6b] [com.apple.coremedia:] <<<< FAQ TIMING SHIM >>>> FigAudioQueueTimingShimStop: [0x10dedd4a0] Calling AudioQueueStop(0x145600b, immediate:1)
2026-12-29 19:55:17.962 Df LabCheckXAPK[5206:6a6b] [com.apple.coremedia:] <<<< FAQ >>>> subaq_disposeCAAudioQueue: [0x10dc81880:0x10dc81c00] RP/HR.01 FigAudioQueueTimingShimDispose 0x10dedd4a0
2026-12-29 19:55:17.962 Df LabCheckXAPK[5206:6a6b] [com.apple.coremedia:] <<<< FAQ TIMING SHIM >>>> FigAudioQueueTimingShimDispose: [0x10dedd4a0] Calling AudioQueueDispose(0x145600b, immediate:1)
2026-12-29 19:55:17.962 Df LabCheckXAPK[5206:6a6b] [com.apple.coreaudio:AQ]      AudioQueueObject.cpp:618   ~AudioQueueObject: aq@0x109d9c000: Deleting
2026-12-29 19:55:17.995 Df LabCheckXAPK[5206:6a6b] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_getNextPlaybackState: [0x10de9c500] P/HR new playback state: Paused (Player) (playerRate: 0.000), WILL NOT update boss rate (nan), previous state: Paused, change reason: CurrentItemChanged, playthrough prediction: unknown, options: None
2026-12-29 19:55:17.995 E  LabCheckXAPK[5206:6a6b] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> signalled err=-12864 at <>:10127
2026-12-29 19:55:18.004 Df LabCheckXAPK[5206:6a6b] [com.apple.coremedia:player] <<<< FigPlayerSurrogate >>>> surrogatePlaybackItem_invalidateInternalOnPlayerQ: [0x109da5380] P/HR play queue now: []
2026-12-29 19:55:18.006 Df LabCheckXAPK[5206:6a6b] [com.apple.coremedia:player] <<<< FigPlayerSurrogate >>>> surrogatePlaybackItem_Invalidate: [0x109c56500] I/VNY.01 called
2026-12-29 19:55:18.006 Df LabCheckXAPK[5206:6a6b] [com.apple.coremedia:player] <<<< FigPlayerSurrogate >>>> surrogatePlaybackItem_Invalidate: [0x109c56500] I/VNY.01 called
2026-12-29 19:55:18.006 Df LabCheckXAPK[5206:6a6b] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> itemfig_Finalize: <0x10df38a00|I/VNY.01> called
2026-12-29 19:55:18.026 Df LabCheckXAPK[5206:6a6b] [com.apple.coremedia:] <<< URLAsset >>> URLAssetFinalize: Called for asset 0x10deed580
2026-12-29 19:55:18.032 Df LabCheckXAPK[5206:6a6b] [com.apple.coremedia:] <<<< FigCustomURLHandling >>>> curll_invalidate: 0x10de942a0 called
2026-12-29 19:55:18.050 Df LabCheckXAPK[5206:6a6b] [com.apple.coremedia:player] <<<< FigPlayerSurrogate >>>> surrogatePlayer_Invalidate: [0x109da5380] P/HR called
2026-12-29 19:55:18.051 Df LabCheckXAPK[5206:6a6b] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_Invalidate: [0x10de9c500|P/HR]
2026-12-29 19:55:18.051 Df LabCheckXAPK[5206:6a6b] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_RemoveFromPlayQueue: [0x10de9c500] P/HR item 0x0
2026-12-29 19:55:18.054 Df LabCheckXAPK[5206:6a6b] [com.apple.coremedia:] <<<< FigPlayerResourceArbiter >>>> FigPlayerResourceArbiterUnregisterConsumer: 0x10df02760: Unregistered consumer: 1
2026-12-29 19:55:18.054 Df LabCheckXAPK[5206:6a6b] [com.apple.coremedia:player] <<<< FigPlayerSurrogate >>>> surrogatePlayer_Finalize: [0x109da5380] P/HR called
2026-12-29 19:55:18.054 Df LabCheckXAPK[5206:6a6b] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_Invalidate: [0x10de9c500|P/HR]
2026-12-29 19:55:21.532 E  LabCheckXAPK[5206:509e] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
## where the time went
+0s start
+273s simulator booted by prep.sh
+276s signed
+287s booted, home screen up
+310s installed
+317s launched
+437s watched 30s
+473s logs read, done
### prep.sh (background, from job start)
[+6s] AXe ready: v2.4.1
[+14s] Pillow ready
[+34s] frames.swift compiled
[+38s] fps.swift compiled
[+41s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+285s] simulator booted
[+285s] all ready
