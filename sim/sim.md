SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.cachecheck (CacheCheck)
simulator: iPhone SE D4A45A9C-542C-41D1-95B4-4C3985FCF877
Mach-O 64-bit executable x86_64
com.duckyisc00l.cachecheck: 14070
launched (try 1)
RESULT: still running after 20s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-applog.log:38: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:127: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:129: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:130: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:204: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
sim-applog.log:214: [com.apple.avfaudio:avae]      AVAudioIONodeImpl.mm:235   Engine@0x600003756d00: associating with audio session (0x0), error -10879
sim-applog.log:224: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1433  Could not load preset file, invalid model/product name!
sim-applog.log:274: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/YU will willChange AVPlayer.currentItem
sim-applog.log:275: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/YU did willChange AVPlayer.currentItem
sim-applog.log:277: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/YU setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:278: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/YU will didChange AVPlayer.currentItem
sim-applog.log:279: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/YU did didChange AVPlayer.currentItem
sim-applog.log:310: [com.apple.coremedia:] <<<< AVError >>>> AVLocalizedErrorWithUnderlyingOSStatus: Returning error (AVFoundationErrorDomain / -11800) status (-12784)
## smoothness (perf probe)
perf: probe on
perf: warmed the main font in 293 ms (background)
perf: image ImageView#7f050005 -> ic_dot.png
perf: first frame 11801 ms after launch, 1105 ms after main()
perf: stall 316 ms = app code (taps, posts) 103 ms (inflating 41 ms, 1 layouts), frame pass 0 ms (measure+layout 22 ms), drawing 106 ms (40 views), other 107 ms
perf:   by view class (own ms x calls): LinearLayout 31 ms (measure 0.1 x14, layout 0.4 x7, create 1.5 x4, attach 29.3 x4); TextView 22 ms (measure 20.3 x20, layout 0.0 x9, create 1.0 x5, attach 0.8 x5); Button 2 ms (measure 0.4 x18, layout 0.0 x7, create 0.6 x7, attach 0.9 x7); ImageView 1 ms (measure 0.0 x2, layout 0.0 x1, create 0.4 x1, attach 0.5 x1)
perf: 2 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 316.6 ms, runtime work 2 us avg, 2 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 316.6 ms, work max 2 us
perf: stall 70 ms = app code (taps, posts) 68 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 2 ms
perf: warmed 13 view classes in 1 ms (background)
perf: text input warmed in 42 ms
perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
perf: warmed fallback fonts in 684 ms (background), each ms: 201 158 31 133 6 21 0 2 0 65 3 3 4 2 6 0 41 0
## last lines of the app's output
2026-12-14 23:24:56.293 CacheCheck[14070:44330] perf: probe on
Loading class 'java.util.logging.ConsoleHandler' failed
java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
2026-12-14 23:24:56.334 CacheCheck[14070:44384] netcheck: CertPathValidator PKIX ok (java.security.cert.CertPathValidator@995e8d0)
2026-12-14 23:24:56.334 CacheCheck[14070:44384] netcheck: CertificateFactory X509 ok (java.security.cert.CertificateFactory@995e4b0)
2026-12-14 23:24:56.411 CacheCheck[14070:44384] netcheck: KeyStore AndroidCAStore ok (161 entries)
2026-12-14 23:24:56.411 CacheCheck[14070:44384] netcheck: KeyStore BKS ok (0 entries)
2026-12-14 23:24:56.517 CacheCheck[14070:44330] You've implemented -[<UIApplicationDelegate> application:didReceiveRemoteNotification:fetchCompletionHandler:], but you still need to add "remote-notification" to the list of your supported UIBackgroundModes in your Info.plist.
2026-12-14 23:24:56.834 CacheCheck[14070:44407] perf: warmed the main font in 293 ms (background)
2026-12-14 23:24:56.842 CacheCheck[14070:44330] droid: start lab.droid.check density 2.0 screen 750x1294
2026-12-14 23:24:56.847 CacheCheck[14070:44330] droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
2026-12-14 23:24:57.055 CacheCheck[14070:44384] netcheck: trust manager com.android.org.conscrypt.TrustManagerImpl issuers=161
2026-12-14 23:24:57.083 CacheCheck[14070:44330] perf: image ImageView#7f050005 -> ic_dot.png
2026-12-14 23:24:57.123 CacheCheck[14070:44330] I/LabCheck: obb dir /Users/runner/Library/Developer/CoreSimulator/Devices/D4A45A9C-542C-41D1-95B4-4C3985FCF877/data/Containers/Data/Application/6446F0E6-90E7-452A-ABCC-E3B6CE71EA9E/Documents/droid-data/external/Android/obb/lab.droid.check: []
2026-12-14 23:24:57.393 CacheCheck[14070:44330] perf: first frame 11801 ms after launch, 1105 ms after main()
2026-12-14 23:24:57.394 CacheCheck[14070:44330] perf: stall 316 ms = app code (taps, posts) 103 ms (inflating 41 ms, 1 layouts), frame pass 0 ms (measure+layout 22 ms), drawing 106 ms (40 views), other 107 ms
2026-12-14 23:24:57.394 CacheCheck[14070:44330] perf:   by view class (own ms x calls): LinearLayout 31 ms (measure 0.1 x14, layout 0.4 x7, create 1.5 x4, attach 29.3 x4); TextView 22 ms (measure 20.3 x20, layout 0.0 x9, create 1.0 x5, attach 0.8 x5); Button 2 ms (measure 0.4 x18, layout 0.0 x7, create 0.6 x7, attach 0.9 x7); ImageView 1 ms (measure 0.0 x2, layout 0.0 x1, create 0.4 x1, attach 0.5 x1)
2026-12-14 23:24:58.079 CacheCheck[14070:44330] perf: 2 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 316.6 ms, runtime work 2 us avg, 2 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 316.6 ms, work max 2 us
2026-12-14 23:24:58.959 CacheCheck[14070:44416] I/LabCheck: audiotrack played 11025 of 11025 frames
2026-12-14 23:24:59.018 CacheCheck[14070:44416] droid: decoding audio/mpeg 44100 Hz x1 on iOS
2026-12-14 23:24:59.018 CacheCheck[14070:44416] I/LabCheck: mediacodec output {sample-rate=44100, channel-count=1, pcm-encoding=2, mime=audio/raw}
2026-12-14 23:24:59.023 CacheCheck[14070:44416] I/LabCheck: mediacodec decoded 21 mp3 frames to 23663 samples, peak 3899
2026-12-14 23:24:59.046 CacheCheck[14070:44330] perf: stall 70 ms = app code (taps, posts) 68 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 2 ms
2026-12-14 23:24:59.432 CacheCheck[14070:44415] perf: warmed 13 view classes in 1 ms (background)
2026-12-14 23:24:59.602 CacheCheck[14070:44330] I/LabCheck: mediaplayer ready, duration 250 ms
2026-12-14 23:24:59.915 CacheCheck[14070:44330] perf: text input warmed in 42 ms
2026-12-14 23:24:59.922 CacheCheck[14070:44330] perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
2026-12-14 23:24:59.965 CacheCheck[14070:44330] I/LabCheck: mediaplayer finished
2026-12-14 23:25:01.226 CacheCheck[14070:44407] perf: warmed fallback fonts in 684 ms (background), each ms: 201 158 31 133 6 21 0 2 0 65 3 3 4 2 6 0 41 0
## app's system log (last lines, full in sim-applog.log)
2026-12-14 23:25:19.208 Df CacheCheck[14070:b424] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_gracefullyRemoveItemFromPlayQueue: [0x106c19fb0|P/YU] <0x10703da00|I/KUN.01> posting ItemStoppedBeingCurrent
2026-12-14 23:25:19.208 Df CacheCheck[14070:b424] [com.apple.coremedia:] <<<< Boss >>>> FigPlaybackBossSetRateAndAnchorTime: <0x108029180|I/KUN.01> called, newRate = 0.000, itemTime = nan, hostClockTime = nan = now (902.929) + nan
2026-12-14 23:25:19.208 Df CacheCheck[14070:b424] [com.apple.coremedia:] <<<< Boss >>>> bossScheduleReachedEndCallbackForTime: <0x108029180|I/KUN.01> called, endTime = nan
2026-12-14 23:25:19.208 Df CacheCheck[14070:b424] [com.apple.coremedia:] <<<< Boss >>>> bossScheduleAdvanceForOverlappedPlaybackCallbackForTime: <0x108029180|I/KUN.01> called, advanceTime = nan
2026-12-14 23:25:19.209 Df CacheCheck[14070:b424] [com.apple.coremedia:] <<<< Boss >>>> figPlaybackBossPrerollCompleted: <0x108029180|I/KUN.01> cleaning up for invalidation
2026-12-14 23:25:19.210 Df CacheCheck[14070:b424] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_gracefullyRemoveItemFromPlayQueue: [0x106c19fb0] P/YU play queue now: []
2026-12-14 23:25:19.210 Df CacheCheck[14070:b424] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_stopResetDisturbReprepareAndResumeWithTransaction: [0x106c19fb0] P/YU called for reason: playerfig_RemoveFromPlayQueue
2026-12-14 23:25:19.211 Df CacheCheck[14070:b424] [com.apple.coremedia:] <<<< FAQ TIMING SHIM >>>> FigAudioQueueTimingShimStop: [0x600003004ab0] Calling AudioQueueStop(0x36f600a, immediate:1)
2026-12-14 23:25:19.211 Df CacheCheck[14070:ad69] [com.apple.coremedia:] <<<< FAQ >>>> subaq_startStopListener: [0x106c1be10:0x106c1c270] RP/YU.01 AudioQueue has stopped
2026-12-14 23:25:19.212 Df CacheCheck[14070:b424] [com.apple.coremedia:] <<<< FAQ TIMING SHIM >>>> FigAudioQueueTimingShimStop: [0x600003004ab0] Calling AudioQueueStop(0x36f600a, immediate:1)
2026-12-14 23:25:19.213 Df CacheCheck[14070:b424] [com.apple.coremedia:] <<<< FAQ >>>> subaq_disposeCAAudioQueue: [0x106c1be10:0x106c1c270] RP/YU.01 FigAudioQueueTimingShimDispose 0x600003004ab0
2026-12-14 23:25:19.213 Df CacheCheck[14070:b424] [com.apple.coremedia:] <<<< FAQ TIMING SHIM >>>> FigAudioQueueTimingShimDispose: [0x600003004ab0] Calling AudioQueueDispose(0x36f600a, immediate:1)
2026-12-14 23:25:19.214 Df CacheCheck[14070:b424] [com.apple.coreaudio:AQ]      AudioQueueObject.cpp:557   ~AudioQueueObject: aq@0x1088a0000: Deleting
2026-12-14 23:25:19.217 Df CacheCheck[14070:b424] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_getNextPlaybackState: [0x106c19fb0] P/YU new playback state: Paused (Player) (playerRate: 0.000), WILL NOT update boss rate (nan), previous state: Paused, change reason: CurrentItemChanged, playthrough prediction: unknown, options: None
2026-12-14 23:25:19.218 Df CacheCheck[14070:b424] [com.apple.coremedia:player] <<<< FigPlayerSurrogate >>>> surrogatePlaybackItem_invalidateInternalOnPlayerQ: [0x6000035013f0] P/YU play queue now: []
2026-12-14 23:25:19.218 Df CacheCheck[14070:b424] [com.apple.coremedia:player] <<<< FigPlayerSurrogate >>>> surrogatePlaybackItem_Invalidate: [0x600003959930] I/KUN.01 called
2026-12-14 23:25:19.219 Df CacheCheck[14070:b424] [com.apple.coremedia:] <<< URLAsset >>> URLAssetFinalize: Called for asset 0x600001725e80
2026-12-14 23:25:19.219 Df CacheCheck[14070:b42f] [com.apple.coremedia:] <<<< FigCustomURLHandling >>>> curll_invalidate: 0x60000290de30 called
2026-12-14 23:25:19.222 Df CacheCheck[14070:b424] [com.apple.coremedia:player] <<<< FigPlayerSurrogate >>>> surrogatePlayer_Invalidate: [0x6000035013f0] P/YU called
2026-12-14 23:25:19.222 Df CacheCheck[14070:b424] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_Invalidate: [0x106c19fb0] P/YU
2026-12-14 23:25:19.222 Df CacheCheck[14070:b424] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_RemoveFromPlayQueue: [0x106c19fb0] P/YU item 0x0
2026-12-14 23:25:19.223 Df CacheCheck[14070:b424] [com.apple.coremedia:player] <<<< FigPlayerSurrogate >>>> surrogatePlayer_Finalize: [0x6000035013f0] P/YU called
2026-12-14 23:25:19.223 Df CacheCheck[14070:b424] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_Invalidate: [0x106c19fb0] P/YU
2026-12-14 23:25:50.559 A  CacheCheck[14070:ae14] (CoreFoundation) Loading Preferences From User Session CFPrefsD
2026-12-14 23:25:50.567 A  CacheCheck[14070:ae14] (CoreFoundation) Loading Preferences From User Session CFPrefsD
## where the time went
+0s start
+7s signed
+275s booted, home screen up
+337s installed
+349s launched
+419s watched 20s
+432s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+3s] AXe ready: v2.3.0-dirty
[+16s] Pillow ready
[+40s] frames.swift compiled
[+40s] all ready
