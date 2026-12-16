SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.aioffcheck (AIOffCheck)
simulator: iPhone SE D4A45A9C-542C-41D1-95B4-4C3985FCF877
Mach-O 64-bit executable x86_64
com.duckyisc00l.aioffcheck: 15160
launched (try 1)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-console.log:3: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:4: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-applog.log:18: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:124: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:125: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:203: [com.apple.avfaudio:avae]      AVAudioIONodeImpl.mm:235   Engine@0x600003751080: associating with audio session (0x0), error -10879
sim-applog.log:227: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1433  Could not load preset file, invalid model/product name!
sim-applog.log:279: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/HM will willChange AVPlayer.currentItem
sim-applog.log:280: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/HM did willChange AVPlayer.currentItem
sim-applog.log:282: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/HM setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:283: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/HM will didChange AVPlayer.currentItem
sim-applog.log:284: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/HM did didChange AVPlayer.currentItem
sim-applog.log:314: [com.apple.coremedia:] <<<< AVError >>>> AVLocalizedErrorWithUnderlyingOSStatus: Returning error (AVFoundationErrorDomain / -11800) status (-12784)
## smoothness (perf probe)
perf: probe on
perf: image ImageView#7f050005 -> ic_dot.png
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 84 ms (background, from main())
perf: flat views 14, turned real: children 2, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 3673 ms after launch, 602 ms after main()
perf: stall 170 ms = app code (taps, posts) 93 ms (inflating 41 ms, 1 layouts), frame pass 0 ms (measure+layout 22 ms), drawing 73 ms (35 views), other 2 ms
perf:   by view class (own ms x calls): TextView 21 ms (measure 20.1 x20, layout 0.0 x9, create 0.5 x5, attach 0.3 x5); LinearLayout 10 ms (measure 0.0 x14, layout 1.5 x7, create 0.4 x4, attach 8.5 x4); ImageView 6 ms (measure 0.0 x2, layout 0.0 x1, create 0.2 x1, attach 5.7 x1); Button 1 ms (measure 0.1 x20, layout 0.0 x8, create 0.4 x8, attach 0.6 x8)
perf: audio session ready in 214 ms (off the main thread)
perf: 2 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 170.5 ms, runtime work 3 us avg, 3 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 170.5 ms, work max 3 us
perf: stall 112 ms = app code (taps, posts) 108 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 3 ms
perf: warmed 13 view classes in 0 ms (background)
perf: text input warmed in 26 ms
perf: warmed fallback fonts in 577 ms (background), each ms: 91 43 16 6 4 13 0 1 0 8 3 2 2 1 2 0 3 0
## last lines of the app's output
2026-12-16 06:26:48.777 AIOffCheck[15160:47331] perf: probe on
2026-12-16 06:26:48.881 AIOffCheck[15160:47331] You've implemented -[<UIApplicationDelegate> application:didReceiveRemoteNotification:fetchCompletionHandler:], but you still need to add "remote-notification" to the list of your supported UIBackgroundModes in your Info.plist.
2026-12-16 06:26:48.891 AIOffCheck[15160:47357] Loading class 'java.util.logging.ConsoleHandler' failed
2026-12-16 06:26:48.896 AIOffCheck[15160:47357] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
2026-12-16 06:26:48.930 AIOffCheck[15160:47357] netcheck: CertPathValidator PKIX ok (java.security.cert.CertPathValidator@bc08540)
2026-12-16 06:26:48.937 AIOffCheck[15160:47357] netcheck: CertificateFactory X509 ok (java.security.cert.CertificateFactory@bc08120)
2026-12-16 06:26:49.011 AIOffCheck[15160:47357] netcheck: KeyStore AndroidCAStore ok (161 entries)
2026-12-16 06:26:49.020 AIOffCheck[15160:47357] netcheck: KeyStore BKS ok (0 entries)
2026-12-16 06:26:49.048 AIOffCheck[15160:47331] droid: start lab.droid.check density 2.0 screen 750x1294
2026-12-16 06:26:49.058 AIOffCheck[15160:47331] droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
2026-12-16 06:26:49.068 AIOffCheck[15160:47331] droid: content frame 0,20 375x647 of 375x667 points
2026-12-16 06:26:49.144 AIOffCheck[15160:47357] netcheck: trust manager com.android.org.conscrypt.TrustManagerImpl issuers=161
2026-12-16 06:26:49.215 AIOffCheck[15160:47331] perf: image ImageView#7f050005 -> ic_dot.png
2026-12-16 06:26:49.256 AIOffCheck[15160:47331] I/LabCheck: obb dir /Users/runner/Library/Developer/CoreSimulator/Devices/D4A45A9C-542C-41D1-95B4-4C3985FCF877/data/Containers/Data/Application/8A9625A0-A4CA-4F3C-B361-63D12D06CD06/Documents/droid-data/external/Android/obb/lab.droid.check: []
2026-12-16 06:26:49.279 AIOffCheck[15160:47331] perf: first text measure on the main thread 0 ms
2026-12-16 06:26:49.329 AIOffCheck[15160:47370] perf: warmed the main font in 84 ms (background, from main())
2026-12-16 06:26:49.373 AIOffCheck[15160:47331] perf: flat views 14, turned real: children 2, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
2026-12-16 06:26:49.379 AIOffCheck[15160:47331] perf: first frame 3673 ms after launch, 602 ms after main()
2026-12-16 06:26:49.384 AIOffCheck[15160:47331] perf: stall 170 ms = app code (taps, posts) 93 ms (inflating 41 ms, 1 layouts), frame pass 0 ms (measure+layout 22 ms), drawing 73 ms (35 views), other 2 ms
2026-12-16 06:26:49.390 AIOffCheck[15160:47331] perf:   by view class (own ms x calls): TextView 21 ms (measure 20.1 x20, layout 0.0 x9, create 0.5 x5, attach 0.3 x5); LinearLayout 10 ms (measure 0.0 x14, layout 1.5 x7, create 0.4 x4, attach 8.5 x4); ImageView 6 ms (measure 0.0 x2, layout 0.0 x1, create 0.2 x1, attach 5.7 x1); Button 1 ms (measure 0.1 x20, layout 0.0 x8, create 0.4 x8, attach 0.6 x8)
2026-12-16 06:26:49.606 AIOffCheck[15160:47381] perf: audio session ready in 214 ms (off the main thread)
2026-12-16 06:26:50.212 AIOffCheck[15160:47331] perf: 2 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 170.5 ms, runtime work 3 us avg, 3 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 170.5 ms, work max 3 us
2026-12-16 06:26:50.510 AIOffCheck[15160:47379] I/LabCheck: audiotrack played 11025 of 11025 frames
2026-12-16 06:26:50.544 AIOffCheck[15160:47379] droid: decoding audio/mpeg 44100 Hz x1 on iOS
2026-12-16 06:26:50.545 AIOffCheck[15160:47379] I/LabCheck: mediacodec output {sample-rate=44100, channel-count=1, pcm-encoding=2, mime=audio/raw}
2026-12-16 06:26:50.547 AIOffCheck[15160:47379] I/LabCheck: mediacodec decoded 21 mp3 frames to 23663 samples, peak 3899
2026-12-16 06:26:50.624 AIOffCheck[15160:47331] perf: stall 112 ms = app code (taps, posts) 108 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 3 ms
2026-12-16 06:26:50.715 AIOffCheck[15160:47378] perf: warmed 13 view classes in 0 ms (background)
2026-12-16 06:26:50.979 AIOffCheck[15160:47331] I/LabCheck: mediaplayer ready, duration 250 ms
2026-12-16 06:26:51.328 AIOffCheck[15160:47331] I/LabCheck: mediaplayer finished
2026-12-16 06:26:51.573 AIOffCheck[15160:47331] ax: check ok, 5 views hold painted text, 22 elements
2026-12-16 06:26:52.109 AIOffCheck[15160:47331] perf: text input warmed in 26 ms
2026-12-16 06:26:52.914 AIOffCheck[15160:47370] perf: warmed fallback fonts in 577 ms (background), each ms: 91 43 16 6 4 13 0 1 0 8 3 2 2 1 2 0 3 0
## app's system log (last lines, full in sim-applog.log)
2026-12-16 06:26:51.227 Df AIOffCheck[15160:bb20] [com.apple.coremedia:] <<<< FAQ >>>> FigAudioQueuePause: [0x10930d460:0x10930da10] RP/HM.01 calling FigAudioQueueTimingShimPause() at AQ time: 0.251
2026-12-16 06:26:51.227 Df AIOffCheck[15160:bb3b] [com.apple.coremedia:] <<<< FAQRP >>>> faqrp_stopTimebaseAndAudioQueueDispatch: (0x10921af10) stopping timebase 0x108f065a0 at 0.250
2026-12-16 06:26:51.227 Df AIOffCheck[15160:bb20] [com.apple.coremedia:] <<<< FAQ TIMING SHIM >>>> FigAudioQueueTimingShimPause: [0x60000300e250] Calling AudioQueuePause(0x3b3800a)
2026-12-16 06:26:51.228 Df AIOffCheck[15160:bb3b] [com.apple.coremedia:] <<<< FAQRP >>>> faqrp_timebaseRateChangedCallback: (0x10921af10) timebase 0x108f065a0 effective rate changed, new rate 0.000
2026-12-16 06:26:51.254 Df AIOffCheck[15160:bb20] [com.apple.coreaudio:aqme]            AQMEIO_HAL.cpp:2738  FetchAndLogFrameSize GetCurrentIOBufferFrameSize deviceID=95, frame size is 512
2026-12-16 06:26:51.256 Df AIOffCheck[15160:bb20] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> itemfig_ReachedEndGuts: [0x108f364c0|P/HM] <0x10a071400|I/ALW.01> stopping (because ActionAtEnd == Stop)
2026-12-16 06:26:51.256 Df AIOffCheck[15160:bb20] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_setRateForReason: [0x108f364c0] P/HM called, rate = 0.000, current playback state Playing (rate = 1.000), reason: StopAtEnd
2026-12-16 06:26:51.256 Df AIOffCheck[15160:bb20] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_getNextPlaybackState: [0x108f364c0] P/HM new playback state: Paused (Player) (playerRate: 0.000), NEED TO update boss rate (0.000), previous state: Playing, change reason: StopAtEnd, playthrough prediction: likely, options: None
2026-12-16 06:26:51.256 Df AIOffCheck[15160:bb20] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_setBossRateWithFade: [0x108f364c0] P/HM called, new rate = 0.000, previous rate = 1.000, fadeDuration = nan, itemTime nan, hostClockTime nan (now 770.962 + nan)
2026-12-16 06:26:51.256 Df AIOffCheck[15160:bb20] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_applySoftwareVolume: [0x108f364c0] P/HM rp: [FigRenderPipeline 0x10921af10], propertyName = SoftwareVolume1, targetVolume = 0.00, rampDuration = 0.00, synchronous = YES
2026-12-16 06:26:51.256 Df AIOffCheck[15160:bb20] [com.apple.coremedia:] <<<< Boss >>>> FigPlaybackBossSetRateAndAnchorTime: <0x109429620|I/ALW.01> called, newRate = 0.000, itemTime = nan, hostClockTime = nan = now (770.962) + nan
2026-12-16 06:26:51.256 Df AIOffCheck[15160:bb20] [com.apple.coremedia:] <<<< Boss >>>> bossScheduleReachedEndCallbackForTime: <0x109429620|I/ALW.01> called, endTime = nan
2026-12-16 06:26:51.256 Df AIOffCheck[15160:bb20] [com.apple.coremedia:] <<<< Boss >>>> bossScheduleAdvanceForOverlappedPlaybackCallbackForTime: <0x109429620|I/ALW.01> called, advanceTime = nan
2026-12-16 06:26:51.256 Df AIOffCheck[15160:bb20] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_getNextPlaybackState: [0x108f364c0] P/HM new playback state: Paused (Player) (playerRate: 0.000), WILL NOT update boss rate (nan), previous state: Paused, change reason: CurrentItemChanged, playthrough prediction: likely, options: None
2026-12-16 06:26:51.256 Df AIOffCheck[15160:b8e3] [com.apple.coremedia:] <<<< AVPlayer >>>> avplayer_fpNotificationCallback_block_invoke_2: P/HM setting timeControlStatus=2, reasonForWaitingToPlay=(null)
2026-12-16 06:26:51.257 Df AIOffCheck[15160:b8e3] I/LabCheck: mediaplayer finished
2026-12-16 06:26:51.257 Df AIOffCheck[15160:b8e3] [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _setRate:rateChangeReason:figPlayerSetRateHandler:]_block_invoke: P/HM setting timeControlStatus=0, reasonForWaitingToPlay=(null)
2026-12-16 06:26:51.257 Df AIOffCheck[15160:bab1] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_getNextPlaybackState: [0x108f364c0] P/HM new playback state: Paused (Player) (playerRate: 0.000), WILL NOT update boss rate (nan), previous state: Paused, change reason: ClientInitiated, playthrough prediction: likely, options: None
2026-12-16 06:26:51.373 Df AIOffCheck[15160:bb1a] [com.apple.coremedia:] << FigPlayMonitor >> fpm_likelyToKeepUpUsingDynamicAlgorithm: [0x10a843030] bandwidth: 0 kbps; smoothedBandwidth: 0 kbps; bwInflationFactor: 1.00; (movieDuration - durToPlayThrough): 0.25; durationAhead: 0.00; timeToLikelyToKeepUp: 0.00
2026-12-16 06:26:51.502 Df AIOffCheck[15160:b8e3] ax: check ok, 5 views hold painted text, 22 elements
2026-12-16 06:26:52.038 Df AIOffCheck[15160:b8e3] perf: text input warmed in 26 ms
2026-12-16 06:26:52.843 Df AIOffCheck[15160:b90a] perf: warmed fallback fonts in 577 ms (background), each ms: 91 43 16 6 4 13 0 1 0 8 3 2 2 1 2 0 3 0
2026-12-16 06:26:56.260 Df AIOffCheck[15160:b900] [com.apple.coreaudio:aqme]            AQMEIO_HAL.cpp:2738  FetchAndLogFrameSize GetCurrentIOBufferFrameSize deviceID=95, frame size is 512
2026-12-16 06:26:56.272 Df AIOffCheck[15160:b900] [com.apple.coreaudio:aqme]        MEMixerChannel.cpp:2969  1-channel audio content is NOT eligible for spatialization
2026-12-16 06:26:56.272 Df AIOffCheck[15160:b900] [com.apple.coreaudio:aqme]  MEDeviceStreamClient.cpp:491   AQME Default-InputOutput: client stopping: <AudioQueueObject@0x10a07b000; Unknown FigPlayer; [15160]; play>; running count now 1
## where the time went
+0s start
+4s signed
+175s booted, home screen up
+235s installed
+239s launched
+289s watched 30s
+306s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+2s] AXe ready: v2.3.0-dirty
[+10s] Pillow ready
[+25s] frames.swift compiled
[+25s] all ready
