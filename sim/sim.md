SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.cachecheckarm (CacheCheckArm)
simulator: iPhone 17 7A654C94-4A1D-4F23-8C91-662448C37039
Mach-O 64-bit executable arm64
com.duckyisc00l.cachecheckarm: 10046
launched (try 1)
RESULT: still running after 20s
## first distinct errors (app output, then system log)
sim-console.log:7: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:9: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-applog.log:11: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:79: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:92: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:145: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:158: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:159: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:186: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
sim-applog.log:249: [com.apple.avfaudio:avae]      AVAudioIONodeImpl.mm:235   Engine@0x107919e00: associating with audio session (0x0), error -10879
sim-applog.log:256: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1461  Could not load preset file, invalid model/product name!
sim-applog.log:351: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke_2: currentItem KVO: P/SV will willChange AVPlayer.currentItem
sim-applog.log:352: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/SV did willChange AVPlayer.currentItem
sim-applog.log:354: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/SV setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:355: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/SV will didChange AVPlayer.currentItem
sim-applog.log:356: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/SV did didChange AVPlayer.currentItem
## smoothness (perf probe)
perf: probe on
perf: image ImageView#7f050005 -> ic_dot.png
perf: main thread busy 762 ms, at: CgCanvas.str:210 < CgCanvas.width:217 < IosBackend$7.width:124 < Painter.measure0:193 < Painter.measure:186 < IosBackend.measureText:123 < TextView.lab$measure:414 < TextView.onMeasure:580 < View.measure:675 < ViewGroup.measureChildWithMargins:288 < LinearLayout.measureHorizontal:149 < LinearLayout.onMeasure:75 < View.measure:675 < ViewGroup.measureChildWithMargins:288 < LinearLayout.measureHorizontal:149 < LinearLayout.onMeasure:75 < View.measure:675 < ViewGroup.measureChildWithMargins:288 < LinearLayout.measureVertical:91 < LinearLayout.onMeasure:75 < View.measure:675 < ViewGroup.measureChildWithMargins:288 < FrameLayout.onMeasure:50 < View.measure:675 < ViewGroup.measureChildWithMargins:288 < FrameLayout.onMeasure:50 < View.measure:675 < Droid.layoutNow0:302
perf: main thread busy 1478 ms, at: CgCanvas.str:210 < CgCanvas.width:217 < IosBackend$7.width:124 < Painter.measure0:193 < Painter.measure:186 < IosBackend.measureText:123 < TextView.lab$measure:414 < TextView.onMeasure:580 < View.measure:675 < ViewGroup.measureChildWithMargins:288 < LinearLayout.measureHorizontal:149 < LinearLayout.onMeasure:75 < View.measure:675 < ViewGroup.measureChildWithMargins:288 < LinearLayout.measureHorizontal:149 < LinearLayout.onMeasure:75 < View.measure:675 < ViewGroup.measureChildWithMargins:288 < LinearLayout.measureVertical:91 < LinearLayout.onMeasure:75 < View.measure:675 < ViewGroup.measureChildWithMargins:288 < FrameLayout.onMeasure:50 < View.measure:675 < ViewGroup.measureChildWithMargins:288 < FrameLayout.onMeasure:50 < View.measure:675 < Droid.layoutNow0:302
perf: first frame 61861 ms after launch, 3055 ms after main()
perf: stall 2296 ms = app code (taps, posts) 2093 ms (inflating 24 ms, 1 layouts), frame pass 0 ms (measure+layout 1969 ms), drawing 183 ms (40 views), other 19 ms
perf:   by view class (own ms x calls): TextView 1967 ms (measure 1966.4 x20, layout 0.0 x9, create 0.5 x5, attach 0.3 x5); LinearLayout 17 ms (measure 0.2 x14, layout 0.6 x7, create 0.2 x4, attach 16.0 x4); ImageView 1 ms (measure 0.0 x2, layout 0.0 x1, create 0.3 x1, attach 0.7 x1); Spinner 1 ms (measure 0.0 x2, layout 0.0 x1, create 0.9 x1, attach 0.0 x1)
perf: 1 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 2296.7 ms, runtime work 0 us avg, 0 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 2296.7 ms, work max 0 us
perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 51 ms
perf: warmed the main font in 2410 ms (background)
perf: text input warmed in 108 ms
perf: stall 113 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 113 ms
perf: stall 570 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 570 ms
perf: 1 frames, main thread stalls 3 over 16.7 ms, 3 over 50 ms, longest 570.7 ms, runtime work 3 us avg, 3 us max | so far 2 s drawing, 4 stalls, 4 over 50 ms, longest 2296.7 ms, work max 3 us
perf: stall 69 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 69 ms
perf: stall 90 ms = app code (taps, posts) 87 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 2 ms
perf: warmed fallback fonts in 6138 ms (background), each ms: 3701 258 110 659 927 396 0 24 16 11 3 5 4 5 8 0 0 0
perf: warmed 13 view classes in 250 ms (background)
## last lines of the app's output
2026-12-14 23:45:25.694 CacheCheckArm[10046:34274] perf: probe on
2026-12-14 23:45:25.926 CacheCheckArm[10046:34274] You've implemented -[<UIApplicationDelegate> application:didReceiveRemoteNotification:fetchCompletionHandler:], but you still need to add "remote-notification" to the list of your supported UIBackgroundModes in your Info.plist.
2026-12-14 23:45:26.257 CacheCheckArm[10046:34274] droid: start lab.droid.check density 3.0 screen 1206x2334
2026-12-14 23:45:26.267 CacheCheckArm[10046:34274] droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
2026-12-14 23:45:26.455 CacheCheckArm[10046:34274] perf: image ImageView#7f050005 -> ic_dot.png
2026-12-14 23:45:26.478 CacheCheckArm[10046:34274] I/LabCheck: obb dir /Users/runner/Library/Developer/CoreSimulator/Devices/7A654C94-4A1D-4F23-8C91-662448C37039/data/Containers/Data/Application/5A090620-37BE-47D6-98F3-0A7FA9B8E3FE/Documents/droid-data/external/Android/obb/lab.droid.check: []
2026-12-14 23:45:27.580 CacheCheckArm[10046:34331] Loading class 'java.util.logging.ConsoleHandler' failed
2026-12-14 23:45:27.581 CacheCheckArm[10046:34341] perf: main thread busy 762 ms, at: CgCanvas.str:210 < CgCanvas.width:217 < IosBackend$7.width:124 < Painter.measure0:193 < Painter.measure:186 < IosBackend.measureText:123 < TextView.lab$measure:414 < TextView.onMeasure:580 < View.measure:675 < ViewGroup.measureChildWithMargins:288 < LinearLayout.measureHorizontal:149 < LinearLayout.onMeasure:75 < View.measure:675 < ViewGroup.measureChildWithMargins:288 < LinearLayout.measureHorizontal:149 < LinearLayout.onMeasure:75 < View.measure:675 < ViewGroup.measureChildWithMargins:288 < LinearLayout.measureVertical:91 < LinearLayout.onMeasure:75 < View.measure:675 < ViewGroup.measureChildWithMargins:288 < FrameLayout.onMeasure:50 < View.measure:675 < ViewGroup.measureChildWithMargins:288 < FrameLayout.onMeasure:50 < View.measure:675 < Droid.layoutNow0:302
2026-12-14 23:45:27.674 CacheCheckArm[10046:34331] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
2026-12-14 23:45:27.763 CacheCheckArm[10046:34331] netcheck: CertPathValidator PKIX ok (java.security.cert.CertPathValidator@895a300)
2026-12-14 23:45:27.764 CacheCheckArm[10046:34331] netcheck: CertificateFactory X509 ok (java.security.cert.CertificateFactory@895dcf0)
2026-12-14 23:45:27.927 CacheCheckArm[10046:34341] perf: main thread busy 1478 ms, at: CgCanvas.str:210 < CgCanvas.width:217 < IosBackend$7.width:124 < Painter.measure0:193 < Painter.measure:186 < IosBackend.measureText:123 < TextView.lab$measure:414 < TextView.onMeasure:580 < View.measure:675 < ViewGroup.measureChildWithMargins:288 < LinearLayout.measureHorizontal:149 < LinearLayout.onMeasure:75 < View.measure:675 < ViewGroup.measureChildWithMargins:288 < LinearLayout.measureHorizontal:149 < LinearLayout.onMeasure:75 < View.measure:675 < ViewGroup.measureChildWithMargins:288 < LinearLayout.measureVertical:91 < LinearLayout.onMeasure:75 < View.measure:675 < ViewGroup.measureChildWithMargins:288 < FrameLayout.onMeasure:50 < View.measure:675 < ViewGroup.measureChildWithMargins:288 < FrameLayout.onMeasure:50 < View.measure:675 < Droid.layoutNow0:302
2026-12-14 23:45:28.741 CacheCheckArm[10046:34274] perf: first frame 61861 ms after launch, 3055 ms after main()
2026-12-14 23:45:28.742 CacheCheckArm[10046:34274] perf: stall 2296 ms = app code (taps, posts) 2093 ms (inflating 24 ms, 1 layouts), frame pass 0 ms (measure+layout 1969 ms), drawing 183 ms (40 views), other 19 ms
2026-12-14 23:45:28.744 CacheCheckArm[10046:34274] perf:   by view class (own ms x calls): TextView 1967 ms (measure 1966.4 x20, layout 0.0 x9, create 0.5 x5, attach 0.3 x5); LinearLayout 17 ms (measure 0.2 x14, layout 0.6 x7, create 0.2 x4, attach 16.0 x4); ImageView 1 ms (measure 0.0 x2, layout 0.0 x1, create 0.3 x1, attach 0.7 x1); Spinner 1 ms (measure 0.0 x2, layout 0.0 x1, create 0.9 x1, attach 0.0 x1)
2026-12-14 23:45:28.745 CacheCheckArm[10046:34274] perf: 1 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 2296.7 ms, runtime work 0 us avg, 0 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 2296.7 ms, work max 0 us
2026-12-14 23:45:28.745 CacheCheckArm[10046:34274] frames: display link silent, using timers at 60 Hz
2026-12-14 23:45:28.804 CacheCheckArm[10046:34274] perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 51 ms
2026-12-14 23:45:28.953 CacheCheckArm[10046:34337] perf: warmed the main font in 2410 ms (background)
2026-12-14 23:45:29.416 CacheCheckArm[10046:34274] perf: text input warmed in 108 ms
2026-12-14 23:45:29.416 CacheCheckArm[10046:34274] perf: stall 113 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 113 ms
2026-12-14 23:45:29.460 CacheCheckArm[10046:34331] netcheck: KeyStore AndroidCAStore ok (161 entries)
2026-12-14 23:45:29.461 CacheCheckArm[10046:34331] netcheck: KeyStore BKS ok (0 entries)
2026-12-14 23:45:30.107 CacheCheckArm[10046:34274] perf: stall 570 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 570 ms
2026-12-14 23:45:30.107 CacheCheckArm[10046:34274] perf: 1 frames, main thread stalls 3 over 16.7 ms, 3 over 50 ms, longest 570.7 ms, runtime work 3 us avg, 3 us max | so far 2 s drawing, 4 stalls, 4 over 50 ms, longest 2296.7 ms, work max 3 us
2026-12-14 23:45:32.044 CacheCheckArm[10046:34331] netcheck: trust manager com.android.org.conscrypt.TrustManagerImpl issuers=161
2026-12-14 23:45:33.552 CacheCheckArm[10046:34274] perf: stall 69 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 69 ms
2026-12-14 23:45:34.237 CacheCheckArm[10046:34364] I/LabCheck: audiotrack played 11025 of 11025 frames
2026-12-14 23:45:34.341 CacheCheckArm[10046:34274] perf: stall 90 ms = app code (taps, posts) 87 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 2 ms
2026-12-14 23:45:34.426 CacheCheckArm[10046:34364] droid: decoding audio/mpeg 44100 Hz x1 on iOS
2026-12-14 23:45:34.427 CacheCheckArm[10046:34364] I/LabCheck: mediacodec output {sample-rate=44100, channel-count=1, pcm-encoding=2, mime=audio/raw}
2026-12-14 23:45:34.429 CacheCheckArm[10046:34364] I/LabCheck: mediacodec decoded 21 mp3 frames to 23663 samples, peak 3899
2026-12-14 23:45:35.110 CacheCheckArm[10046:34274] I/LabCheck: mediaplayer ready, duration 250 ms
2026-12-14 23:45:35.468 CacheCheckArm[10046:34274] I/LabCheck: mediaplayer finished
2026-12-14 23:45:36.687 CacheCheckArm[10046:34337] perf: warmed fallback fonts in 6138 ms (background), each ms: 3701 258 110 659 927 396 0 24 16 11 3 5 4 5 8 0 0 0
2026-12-14 23:47:33.253 CacheCheckArm[10046:34356] perf: warmed 13 view classes in 250 ms (background)
## app's system log (last lines, full in sim-applog.log)
2026-12-14 23:45:35.462 Df CacheCheckArm[10046:8709] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_getNextPlaybackState: [0x107959400] P/SV new playback state: Paused (Player) (playerRate: 0.000), NEED TO update boss rate (0.000), previous state: Playing, change reason: StopAtEnd, playthrough prediction: likely, options: None
2026-12-14 23:45:35.462 Df CacheCheckArm[10046:8709] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_setBossRateWithFade: [0x107959400] P/SV called, new rate = 0.000, previous rate = 1.000, fadeDuration = nan, itemTime nan, hostClockTime nan (now 695.022 + nan)
2026-12-14 23:45:35.462 Df CacheCheckArm[10046:8709] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_applySoftwareVolume: [0x107959400] P/SV rp: [FigRenderPipeline 0x10788b640], propertyName = SoftwareVolume1, targetVolume = 0.00, rampDuration = 0.00, synchronous = YES
2026-12-14 23:45:35.463 Df CacheCheckArm[10046:8709] [com.apple.coremedia:] <<<< Boss >>>> FigPlaybackBossSetRateAndAnchorTime: <0x10ba7ce00|I/NRM.01> called, newRate = 0.000, itemTime = nan, hostClockTime = nan = now (695.023) + nan
2026-12-14 23:45:35.463 Df CacheCheckArm[10046:8709] [com.apple.coremedia:] <<<< Boss >>>> bossScheduleReachedEndCallbackForTime: <0x10ba7ce00|I/NRM.01> called, endTime = nan
2026-12-14 23:45:35.463 Df CacheCheckArm[10046:8709] [com.apple.coremedia:] <<<< Boss >>>> bossScheduleAdvanceForOverlappedPlaybackCallbackForTime: <0x10ba7ce00|I/NRM.01> called, advanceTime = nan
2026-12-14 23:45:35.464 Df CacheCheckArm[10046:8709] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_getNextPlaybackState: [0x107959400] P/SV new playback state: Paused (Player) (playerRate: 0.000), WILL NOT update boss rate (nan), previous state: Paused, change reason: CurrentItemChanged, playthrough prediction: likely, options: None
2026-12-14 23:45:35.464 Df CacheCheckArm[10046:85e2] [com.apple.coremedia:] <<<< AVPlayer >>>> avplayer_fpNotificationCallback_block_invoke_9: P/SV setting timeControlStatus=2, reasonForWaitingToPlay=(null) triggeredByNotificationName=RateDidChange
2026-12-14 23:45:35.468 Df CacheCheckArm[10046:85e2] I/LabCheck: mediaplayer finished
2026-12-14 23:45:35.468 Df CacheCheckArm[10046:85e2] [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _setRate:rateChangeReason:figPlayerSetRateHandler:]_block_invoke: P/SV setting timeControlStatus=0, reasonForWaitingToPlay=(null)
2026-12-14 23:45:35.469 Df CacheCheckArm[10046:86f6] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_getNextPlaybackState: [0x107959400] P/SV new playback state: Paused (Player) (playerRate: 0.000), WILL NOT update boss rate (nan), previous state: Paused, change reason: ClientInitiated, playthrough prediction: likely, options: None
2026-12-14 23:45:35.641 Df CacheCheckArm[10046:8709] [com.apple.coremedia:] << FigPlayMonitor >> fpm_likelyToKeepUpUsingDynamicAlgorithm: [0x107b82030] bandwidth: 0 kbps; smoothedBandwidth: 0 kbps; bwInflationFactor: 1.00; (movieDuration - durToPlayThrough): 0.25; durationAhead: 0.00; timeToLikelyToKeepUp: 0.00
2026-12-14 23:45:36.687 Df CacheCheckArm[10046:8621] perf: warmed fallback fonts in 6138 ms (background), each ms: 3701 258 110 659 927 396 0 24 16 11 3 5 4 5 8 0 0 0
2026-12-14 23:45:40.731 Df CacheCheckArm[10046:860f] [com.apple.coreaudio:aqme]            AQMEIO_HAL.cpp:2857  FetchAndLogFrameSize GetCurrentIOBufferFrameSize deviceID=110, frame size is 512
2026-12-14 23:45:40.750 Df CacheCheckArm[10046:860f] [com.apple.coreaudio:aqme]        MEMixerChannel.cpp:3273  1-channel audio content is NOT eligible for spatialization
2026-12-14 23:45:40.750 Df CacheCheckArm[10046:860f] [com.apple.coreaudio:aqme]  MEDeviceStreamClient.cpp:459   AQME Default-InputOutput: client stopping: <AudioQueueObject@0x10b98b200; Unknown FigPlayer; [10046]; play>; running count now 1
2026-12-14 23:47:29.583 E  CacheCheckArm[10046:865d] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 23:47:29.927 E  CacheCheckArm[10046:865d] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 23:47:29.927 E  CacheCheckArm[10046:865d] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 23:47:29.927 E  CacheCheckArm[10046:865d] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 23:47:29.927 E  CacheCheckArm[10046:865d] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 23:47:29.927 E  CacheCheckArm[10046:865d] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 23:47:33.252 Df CacheCheckArm[10046:8634] perf: warmed 13 view classes in 250 ms (background)
2026-12-14 23:47:41.557 E  CacheCheckArm[10046:865d] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 23:48:14.708 Df CacheCheckArm[10046:8620] (libAudioDSP.dylib) cannot migrate AudioUnit assets for current process
## where the time went
+0s start
+4s signed
+182s booted, home screen up
+203s installed
+275s launched
+434s watched 20s
+439s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+4s] AXe ready: v2.3.0
[+9s] Pillow ready
[+29s] frames.swift compiled
[+29s] all ready
