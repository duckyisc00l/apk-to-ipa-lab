SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.labcheckwide (LabCheckWide)
simulator: iPhone SE D4A45A9C-542C-41D1-95B4-4C3985FCF877
Mach-O 64-bit executable x86_64
com.duckyisc00l.labcheckwide: 28106
launched (try 1)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-applog.log:33: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:128: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:129: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:130: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:195: [com.apple.avfaudio:avae]      AVAudioIONodeImpl.mm:235   Engine@0x600003751080: associating with audio session (0x0), error -10879
sim-applog.log:216: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
sim-applog.log:234: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1433  Could not load preset file, invalid model/product name!
sim-applog.log:286: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/KK will willChange AVPlayer.currentItem
sim-applog.log:287: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/KK did willChange AVPlayer.currentItem
sim-applog.log:289: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/KK setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:290: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/KK will didChange AVPlayer.currentItem
sim-applog.log:291: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/KK did didChange AVPlayer.currentItem
sim-applog.log:322: [com.apple.coremedia:] <<<< AVError >>>> AVLocalizedErrorWithUnderlyingOSStatus: Returning error (AVFoundationErrorDomain / -11800) status (-12784)
## smoothness (perf probe)
perf: probe on
perf: image ImageView#7f050005 -> ic_dot.png
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 450 ms (background, from main())
perf: slow draw 301 ms in android.widget.LinearLayout#ffffffff 686x80
perf: flat views 14, turned real: children 2, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 35672 ms after launch, 1639 ms after main()
perf: stall 706 ms = app code (taps, posts) 234 ms (inflating 52 ms, 1 layouts), frame pass 0 ms (measure+layout 24 ms), drawing 433 ms (35 views), other 38 ms
perf:   by view class (own ms x calls): TextView 23 ms (measure 21.9 x20, layout 0.0 x9, create 0.7 x5, attach 0.4 x5); LinearLayout 12 ms (measure 0.0 x14, layout 0.6 x7, create 0.5 x4, attach 11.5 x4); Button 1 ms (measure 0.3 x20, layout 0.0 x8, create 0.5 x8, attach 0.9 x8); ImageView 1 ms (measure 0.0 x2, layout 0.0 x1, create 0.4 x1, attach 0.5 x1)
perf: 2 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 706.0 ms, runtime work 6 us avg, 6 us max | so far 1 s drawing, 3 stalls, 1 over 50 ms, longest 706.0 ms, work max 6 us
perf: audio session ready in 512 ms (off the main thread)
perf: warmed 13 view classes in 0 ms (background)
perf: stall 198 ms = app code (taps, posts) 193 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 4 ms
perf: text input warmed in 70 ms
perf: stall 82 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 82 ms
perf: warmed fallback fonts in 2306 ms (background), each ms: 1017 489 92 20 12 87 0 8 3 23 54 21 55 5 6 0 28 0
perf: stall 68 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 68 ms
perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
perf: stall 63 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 63 ms
perf: stall 66 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 66 ms
perf: stall 137 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 137 ms
perf: stall 71 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 71 ms
perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
## last lines of the app's output
2026-12-15 13:39:58.212 LabCheckWide[28106:77850] netcheck: CertificateFactory X509 ok (java.security.cert.CertificateFactory@c2a74b0)
2026-12-15 13:39:58.249 LabCheckWide[28106:77764] You've implemented -[<UIApplicationDelegate> application:didReceiveRemoteNotification:fetchCompletionHandler:], but you still need to add "remote-notification" to the list of your supported UIBackgroundModes in your Info.plist.
2026-12-15 13:39:58.518 LabCheckWide[28106:77764] droid: start lab.droid.check density 2.0 screen 750x1294
2026-12-15 13:39:58.526 LabCheckWide[28106:77764] droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
2026-12-15 13:39:58.669 LabCheckWide[28106:77850] netcheck: KeyStore AndroidCAStore ok (161 entries)
2026-12-15 13:39:58.670 LabCheckWide[28106:77850] netcheck: KeyStore BKS ok (0 entries)
2026-12-15 13:39:58.980 LabCheckWide[28106:77764] perf: image ImageView#7f050005 -> ic_dot.png
2026-12-15 13:39:59.031 LabCheckWide[28106:77764] I/LabCheck: obb dir /Users/runner/Library/Developer/CoreSimulator/Devices/D4A45A9C-542C-41D1-95B4-4C3985FCF877/data/Containers/Data/Application/877C500F-CAB8-4F8C-9880-B27FD8FFA778/Documents/droid-data/external/Android/obb/lab.droid.check: []
2026-12-15 13:39:59.180 LabCheckWide[28106:77764] perf: first text measure on the main thread 0 ms
2026-12-15 13:39:59.229 LabCheckWide[28106:77867] perf: warmed the main font in 450 ms (background, from main())
2026-12-15 13:39:59.470 LabCheckWide[28106:77850] netcheck: trust manager com.android.org.conscrypt.TrustManagerImpl issuers=161
2026-12-15 13:39:59.662 LabCheckWide[28106:77764] perf: slow draw 301 ms in android.widget.LinearLayout#ffffffff 686x80
2026-12-15 13:39:59.676 LabCheckWide[28106:77764] perf: flat views 14, turned real: children 2, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
2026-12-15 13:39:59.677 LabCheckWide[28106:77764] perf: first frame 35672 ms after launch, 1639 ms after main()
2026-12-15 13:39:59.677 LabCheckWide[28106:77764] perf: stall 706 ms = app code (taps, posts) 234 ms (inflating 52 ms, 1 layouts), frame pass 0 ms (measure+layout 24 ms), drawing 433 ms (35 views), other 38 ms
2026-12-15 13:39:59.677 LabCheckWide[28106:77764] perf:   by view class (own ms x calls): TextView 23 ms (measure 21.9 x20, layout 0.0 x9, create 0.7 x5, attach 0.4 x5); LinearLayout 12 ms (measure 0.0 x14, layout 0.6 x7, create 0.5 x4, attach 11.5 x4); Button 1 ms (measure 0.3 x20, layout 0.0 x8, create 0.5 x8, attach 0.9 x8); ImageView 1 ms (measure 0.0 x2, layout 0.0 x1, create 0.4 x1, attach 0.5 x1)
2026-12-15 13:39:59.678 LabCheckWide[28106:77764] frames: display link silent, using timers at 60 Hz
2026-12-15 13:39:59.973 LabCheckWide[28106:77764] perf: 2 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 706.0 ms, runtime work 6 us avg, 6 us max | so far 1 s drawing, 3 stalls, 1 over 50 ms, longest 706.0 ms, work max 6 us
2026-12-15 13:40:00.051 LabCheckWide[28106:77897] perf: audio session ready in 512 ms (off the main thread)
2026-12-15 13:40:00.826 LabCheckWide[28106:77885] perf: warmed 13 view classes in 0 ms (background)
2026-12-15 13:40:01.040 LabCheckWide[28106:77764] ax: check ok, 5 views hold painted text, 22 elements
2026-12-15 13:40:01.112 LabCheckWide[28106:77886] I/LabCheck: audiotrack played 11025 of 11025 frames
2026-12-15 13:40:01.184 LabCheckWide[28106:77886] droid: decoding audio/mpeg 44100 Hz x1 on iOS
2026-12-15 13:40:01.184 LabCheckWide[28106:77886] I/LabCheck: mediacodec output {sample-rate=44100, channel-count=1, pcm-encoding=2, mime=audio/raw}
2026-12-15 13:40:01.189 LabCheckWide[28106:77886] I/LabCheck: mediacodec decoded 21 mp3 frames to 23663 samples, peak 3899
2026-12-15 13:40:01.323 LabCheckWide[28106:77764] perf: stall 198 ms = app code (taps, posts) 193 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 4 ms
2026-12-15 13:40:01.742 LabCheckWide[28106:77764] perf: text input warmed in 70 ms
2026-12-15 13:40:01.751 LabCheckWide[28106:77764] perf: stall 82 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 82 ms
2026-12-15 13:40:01.954 LabCheckWide[28106:77764] I/LabCheck: mediaplayer ready, duration 250 ms
2026-12-15 13:40:02.331 LabCheckWide[28106:77764] I/LabCheck: mediaplayer finished
2026-12-15 13:40:04.539 LabCheckWide[28106:77867] perf: warmed fallback fonts in 2306 ms (background), each ms: 1017 489 92 20 12 87 0 8 3 23 54 21 55 5 6 0 28 0
2026-12-15 13:40:44.071 LabCheckWide[28106:77764] perf: stall 68 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 68 ms
2026-12-15 13:41:07.463 LabCheckWide[28106:77764] perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
2026-12-15 13:41:22.020 LabCheckWide[28106:77764] perf: stall 63 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 63 ms
2026-12-15 13:41:22.500 LabCheckWide[28106:77764] perf: stall 66 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 66 ms
2026-12-15 13:41:22.838 LabCheckWide[28106:77764] perf: stall 137 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 137 ms
2026-12-15 13:41:26.810 LabCheckWide[28106:77764] perf: stall 71 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 71 ms
2026-12-15 13:41:28.019 LabCheckWide[28106:77764] perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
2026-12-15 13:41:28.169 LabCheckWide[28106:77764] perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
2026-12-15 13:41:29.422 LabCheckWide[28106:77764] perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
## app's system log (last lines, full in sim-applog.log)
2026-12-15 13:41:37.209 Df LabCheckWide[28106:15255] [com.apple.coremedia:] <<<< Boss >>>> FigPlaybackBossSetRateAndAnchorTime: <0x109c25e90|I/EAR.01> called, newRate = 0.000, itemTime = nan, hostClockTime = nan = now (1688.980) + nan
2026-12-15 13:41:37.210 Df LabCheckWide[28106:15255] [com.apple.coremedia:] <<<< Boss >>>> bossScheduleReachedEndCallbackForTime: <0x109c25e90|I/EAR.01> called, endTime = nan
2026-12-15 13:41:37.210 Df LabCheckWide[28106:15255] [com.apple.coremedia:] <<<< Boss >>>> bossScheduleAdvanceForOverlappedPlaybackCallbackForTime: <0x109c25e90|I/EAR.01> called, advanceTime = nan
2026-12-15 13:41:37.211 Df LabCheckWide[28106:15255] [com.apple.coremedia:] <<<< Boss >>>> figPlaybackBossPrerollCompleted: <0x109c25e90|I/EAR.01> cleaning up for invalidation
2026-12-15 13:41:37.213 Df LabCheckWide[28106:13013] [com.apple.coremedia:] <<<< AVPlayerItem >>>> -[AVPlayerItem dealloc]: currentItem KVO: called
2026-12-15 13:41:37.213 Df LabCheckWide[28106:13013] [com.apple.coremedia:] <<<< AVPlayerItem >>>> -[AVPlayerItem dealloc]: currentItem KVO: I/EAR.01
2026-12-15 13:41:37.214 Df LabCheckWide[28106:15255] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_gracefullyRemoveItemFromPlayQueue: [0x109819520] P/KK play queue now: []
2026-12-15 13:41:37.214 Df LabCheckWide[28106:15255] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_stopResetDisturbReprepareAndResumeWithTransaction: [0x109819520] P/KK called for reason: playerfig_RemoveFromPlayQueue
2026-12-15 13:41:37.216 Df LabCheckWide[28106:15255] [com.apple.coremedia:] <<<< FAQ TIMING SHIM >>>> FigAudioQueueTimingShimStop: [0x600003005200] Calling AudioQueueStop(0x6dca00a, immediate:1)
2026-12-15 13:41:37.216 Df LabCheckWide[28106:1456f] [com.apple.coremedia:] <<<< FAQ >>>> subaq_startStopListener: [0x109b0c460:0x109b0cac0] RP/KK.01 AudioQueue has stopped
2026-12-15 13:41:37.216 Df LabCheckWide[28106:15255] [com.apple.coremedia:] <<<< FAQ TIMING SHIM >>>> FigAudioQueueTimingShimStop: [0x600003005200] Calling AudioQueueStop(0x6dca00a, immediate:1)
2026-12-15 13:41:37.217 Df LabCheckWide[28106:15255] [com.apple.coremedia:] <<<< FAQ >>>> subaq_disposeCAAudioQueue: [0x109b0c460:0x109b0cac0] RP/KK.01 FigAudioQueueTimingShimDispose 0x600003005200
2026-12-15 13:41:37.217 Df LabCheckWide[28106:15255] [com.apple.coremedia:] <<<< FAQ TIMING SHIM >>>> FigAudioQueueTimingShimDispose: [0x600003005200] Calling AudioQueueDispose(0x6dca00a, immediate:1)
2026-12-15 13:41:37.218 Df LabCheckWide[28106:15255] [com.apple.coreaudio:AQ]      AudioQueueObject.cpp:557   ~AudioQueueObject: aq@0x10a021600: Deleting
2026-12-15 13:41:37.223 Df LabCheckWide[28106:15255] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_getNextPlaybackState: [0x109819520] P/KK new playback state: Paused (Player) (playerRate: 0.000), WILL NOT update boss rate (nan), previous state: Paused, change reason: CurrentItemChanged, playthrough prediction: unknown, options: None
2026-12-15 13:41:37.224 Df LabCheckWide[28106:15255] [com.apple.coremedia:player] <<<< FigPlayerSurrogate >>>> surrogatePlaybackItem_invalidateInternalOnPlayerQ: [0x6000035009a0] P/KK play queue now: []
2026-12-15 13:41:37.224 Df LabCheckWide[28106:15255] [com.apple.coremedia:player] <<<< FigPlayerSurrogate >>>> surrogatePlaybackItem_Invalidate: [0x6000039a8dd0] I/EAR.01 called
2026-12-15 13:41:37.225 Df LabCheckWide[28106:15255] [com.apple.coremedia:] <<< URLAsset >>> URLAssetFinalize: Called for asset 0x6000017356c0
2026-12-15 13:41:37.226 Df LabCheckWide[28106:1525f] [com.apple.coremedia:] <<<< FigCustomURLHandling >>>> curll_invalidate: 0x60000291c4d0 called
2026-12-15 13:41:37.232 Df LabCheckWide[28106:15255] [com.apple.coremedia:player] <<<< FigPlayerSurrogate >>>> surrogatePlayer_Invalidate: [0x6000035009a0] P/KK called
2026-12-15 13:41:37.232 Df LabCheckWide[28106:15255] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_Invalidate: [0x109819520] P/KK
2026-12-15 13:41:37.232 Df LabCheckWide[28106:15255] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_RemoveFromPlayQueue: [0x109819520] P/KK item 0x0
2026-12-15 13:41:37.233 Df LabCheckWide[28106:15255] [com.apple.coremedia:player] <<<< FigPlayerSurrogate >>>> surrogatePlayer_Finalize: [0x6000035009a0] P/KK called
2026-12-15 13:41:37.235 Df LabCheckWide[28106:15255] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_Invalidate: [0x109819520] P/KK
2026-12-15 13:41:37.409 E  LabCheckWide[28106:13067] [com.apple.coreaudio:AMCP]  43531          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
## where the time went
+0s start
+10s signed
+455s booted, home screen up
+602s installed
+637s launched
+712s watched 30s
+745s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+5s] AXe ready: v2.3.0-dirty
[+33s] Pillow ready
[+81s] frames.swift compiled
[+81s] all ready
