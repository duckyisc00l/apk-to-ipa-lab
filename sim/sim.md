SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.labcheckm (LabCheckM)
simulator: iPhone SE D4A45A9C-542C-41D1-95B4-4C3985FCF877
Mach-O 64-bit executable x86_64
com.duckyisc00l.labcheckm: 15524
launched (try 1)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-applog.log:36: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:177: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:180: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:181: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:205: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
sim-applog.log:211: [com.apple.avfaudio:avae]      AVAudioIONodeImpl.mm:235   Engine@0x6000037024c0: associating with audio session (0x0), error -10879
sim-applog.log:221: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1433  Could not load preset file, invalid model/product name!
sim-applog.log:270: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/RO will willChange AVPlayer.currentItem
sim-applog.log:271: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/RO did willChange AVPlayer.currentItem
sim-applog.log:273: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/RO setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:274: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/RO will didChange AVPlayer.currentItem
sim-applog.log:275: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/RO did didChange AVPlayer.currentItem
sim-applog.log:305: [com.apple.coremedia:] <<<< AVError >>>> AVLocalizedErrorWithUnderlyingOSStatus: Returning error (AVFoundationErrorDomain / -11800) status (-12784)
## smoothness (perf probe)
perf: probe on
perf: image ImageView#7f050005 -> ic_dot.png
perf: slow draw 126 ms in android.widget.TextView#ffffffff 0x0
perf: first frame 13880 ms after launch, 1947 ms after main()
perf: 1 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 42.6 ms, runtime work 7390 us avg, 7390 us max | so far 1 s drawing, 3 stalls, 0 over 50 ms, longest 42.6 ms, work max 7390 us
perf: stall 101 ms = app code (taps, posts) 98 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 3 ms
perf: text input warmed in 70 ms
perf: stall 76 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 76 ms
perf: warmed 13 view classes in 196 ms (background)
perf: warmed fallback fonts in 666 ms (background), each ms: 478 84 27 8 7 23 0 3 0 13 6 1 2 1 1 0 5 0
## last lines of the app's output
2026-12-14 17:56:59.599 LabCheckM[15524:47861] perf: probe on
Loading class 'java.util.logging.ConsoleHandler' failed
java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
2026-12-14 17:56:59.655 LabCheckM[15524:47911] netcheck: CertPathValidator PKIX ok (java.security.cert.CertPathValidator@1075ef90)
2026-12-14 17:56:59.655 LabCheckM[15524:47911] netcheck: CertificateFactory X509 ok (java.security.cert.CertificateFactory@1075eb70)
2026-12-14 17:57:00.383 LabCheckM[15524:47911] netcheck: KeyStore AndroidCAStore ok (161 entries)
2026-12-14 17:57:00.385 LabCheckM[15524:47911] netcheck: KeyStore BKS ok (0 entries)
2026-12-14 17:57:00.667 LabCheckM[15524:47861] droid: start lab.droid.check density 2.0 screen 750x1294
2026-12-14 17:57:00.690 LabCheckM[15524:47861] perf: image ImageView#7f050005 -> ic_dot.png
2026-12-14 17:57:00.873 LabCheckM[15524:47861] I/LabCheck: obb dir /Users/runner/Library/Developer/CoreSimulator/Devices/D4A45A9C-542C-41D1-95B4-4C3985FCF877/data/Containers/Data/Application/1316C93C-6706-4E6D-8B45-5AD638486FA0/Documents/droid-data/external/Android/obb/lab.droid.check: []
2026-12-14 17:57:01.095 LabCheckM[15524:47861] perf: slow draw 126 ms in android.widget.TextView#ffffffff 0x0
2026-12-14 17:57:01.403 LabCheckM[15524:47911] netcheck: trust manager com.android.org.conscrypt.TrustManagerImpl issuers=161
2026-12-14 17:57:01.513 LabCheckM[15524:47861] frames: display link silent, using timers at 60 Hz
2026-12-14 17:57:01.537 LabCheckM[15524:47861] perf: first frame 13880 ms after launch, 1947 ms after main()
2026-12-14 17:57:02.517 LabCheckM[15524:47861] perf: 1 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 42.6 ms, runtime work 7390 us avg, 7390 us max | so far 1 s drawing, 3 stalls, 0 over 50 ms, longest 42.6 ms, work max 7390 us
2026-12-14 17:57:02.870 LabCheckM[15524:47935] I/LabCheck: audiotrack played 11025 of 11025 frames
2026-12-14 17:57:02.942 LabCheckM[15524:47935] droid: decoding audio/mpeg 44100 Hz x1 on iOS
2026-12-14 17:57:02.943 LabCheckM[15524:47935] I/LabCheck: mediacodec output {sample-rate=44100, channel-count=1, pcm-encoding=2, mime=audio/raw}
2026-12-14 17:57:02.946 LabCheckM[15524:47935] I/LabCheck: mediacodec decoded 21 mp3 frames to 23663 samples, peak 3899
2026-12-14 17:57:02.987 LabCheckM[15524:47861] perf: stall 101 ms = app code (taps, posts) 98 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 3 ms
2026-12-14 17:57:03.545 LabCheckM[15524:47861] I/LabCheck: mediaplayer ready, duration 250 ms
2026-12-14 17:57:03.986 LabCheckM[15524:47861] perf: text input warmed in 70 ms
2026-12-14 17:57:03.986 LabCheckM[15524:47861] perf: stall 76 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 76 ms
2026-12-14 17:57:03.997 LabCheckM[15524:47861] I/LabCheck: mediaplayer finished
2026-12-14 17:57:04.996 LabCheckM[15524:47933] perf: warmed 13 view classes in 196 ms (background)
2026-12-14 17:57:05.580 LabCheckM[15524:47936] perf: warmed fallback fonts in 666 ms (background), each ms: 478 84 27 8 7 23 0 3 0 13 6 1 2 1 1 0 5 0
## app's system log (last lines, full in sim-applog.log)
2026-12-14 17:57:03.750 Df LabCheckM[15524:bbdb] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_setRateForReason: [0x10ef39bb0] P/RO called, rate = 0.000, current playback state Playing (rate = 1.000), reason: StopAtEnd
2026-12-14 17:57:03.750 Df LabCheckM[15524:bbdb] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_getNextPlaybackState: [0x10ef39bb0] P/RO new playback state: Paused (Player) (playerRate: 0.000), NEED TO update boss rate (0.000), previous state: Playing, change reason: StopAtEnd, playthrough prediction: likely, options: None
2026-12-14 17:57:03.751 Df LabCheckM[15524:bbdb] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_setBossRateWithFade: [0x10ef39bb0] P/RO called, new rate = 0.000, previous rate = 1.000, fadeDuration = nan, itemTime nan, hostClockTime nan (now 1199.729 + nan)
2026-12-14 17:57:03.751 Df LabCheckM[15524:bbdb] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_applySoftwareVolume: [0x10ef39bb0] P/RO rp: [FigRenderPipeline 0x10ec3c9f0], propertyName = SoftwareVolume1, targetVolume = 0.00, rampDuration = 0.00, synchronous = YES
2026-12-14 17:57:03.751 Df LabCheckM[15524:bbdb] [com.apple.coremedia:] <<<< Boss >>>> FigPlaybackBossSetRateAndAnchorTime: <0x111a285e0|I/BDX.01> called, newRate = 0.000, itemTime = nan, hostClockTime = nan = now (1199.729) + nan
2026-12-14 17:57:03.751 Df LabCheckM[15524:bbdb] [com.apple.coremedia:] <<<< Boss >>>> bossScheduleReachedEndCallbackForTime: <0x111a285e0|I/BDX.01> called, endTime = nan
2026-12-14 17:57:03.751 Df LabCheckM[15524:bbdb] [com.apple.coremedia:] <<<< Boss >>>> bossScheduleAdvanceForOverlappedPlaybackCallbackForTime: <0x111a285e0|I/BDX.01> called, advanceTime = nan
2026-12-14 17:57:03.751 Df LabCheckM[15524:bbdb] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_getNextPlaybackState: [0x10ef39bb0] P/RO new playback state: Paused (Player) (playerRate: 0.000), WILL NOT update boss rate (nan), previous state: Paused, change reason: CurrentItemChanged, playthrough prediction: likely, options: None
2026-12-14 17:57:03.772 Df LabCheckM[15524:bb21] [com.apple.avfaudio:avae]          AVAudioEngine.mm:1233  Engine@0x600000014830: stop, was running 0
2026-12-14 17:57:03.772 Df LabCheckM[15524:bb21] [com.apple.avfaudio:avae]          AVAudioEngine.mm:1216  Engine@0x600000014830: pause, was running 0
2026-12-14 17:57:03.773 Df LabCheckM[15524:bb21] [com.apple.coreaudio:aurioc]            AURemoteIO.cpp:1697  Stopping AURemoteIO(0x111026c40)
2026-12-14 17:57:03.816 Df LabCheckM[15524:baf5] perf: text input warmed in 70 ms
2026-12-14 17:57:03.816 Df LabCheckM[15524:baf5] perf: stall 76 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 76 ms
2026-12-14 17:57:03.819 Df LabCheckM[15524:bbdf] [com.apple.coremedia:] << FigPlayMonitor >> fpm_likelyToKeepUpUsingDynamicAlgorithm: [0x11205c030] bandwidth: 0 kbps; smoothedBandwidth: 0 kbps; bwInflationFactor: 1.00; (movieDuration - durToPlayThrough): 0.25; durationAhead: 0.00; timeToLikelyToKeepUp: 0.00
2026-12-14 17:57:03.824 Df LabCheckM[15524:baf5] [com.apple.coremedia:] <<<< AVPlayer >>>> avplayer_fpNotificationCallback_block_invoke_2: P/RO setting timeControlStatus=2, reasonForWaitingToPlay=(null)
2026-12-14 17:57:03.827 Df LabCheckM[15524:baf5] I/LabCheck: mediaplayer finished
2026-12-14 17:57:03.827 Df LabCheckM[15524:baf5] [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _setRate:rateChangeReason:figPlayerSetRateHandler:]_block_invoke: P/RO setting timeControlStatus=0, reasonForWaitingToPlay=(null)
2026-12-14 17:57:03.828 Df LabCheckM[15524:bbbc] [com.apple.coremedia:player] <<<< FigFilePlayer >>>> playerfig_getNextPlaybackState: [0x10ef39bb0] P/RO new playback state: Paused (Player) (playerRate: 0.000), WILL NOT update boss rate (nan), previous state: Paused, change reason: ClientInitiated, playthrough prediction: likely, options: None
2026-12-14 17:57:04.826 Df LabCheckM[15524:bb3d] perf: warmed 13 view classes in 196 ms (background)
2026-12-14 17:57:05.409 Df LabCheckM[15524:bb40] perf: warmed fallback fonts in 666 ms (background), each ms: 478 84 27 8 7 23 0 3 0 13 6 1 2 1 1 0 5 0
2026-12-14 17:57:08.753 Df LabCheckM[15524:bbd7] [com.apple.coreaudio:aqme]            AQMEIO_HAL.cpp:2738  FetchAndLogFrameSize GetCurrentIOBufferFrameSize deviceID=95, frame size is 512
2026-12-14 17:57:08.755 Df LabCheckM[15524:bbd7] [com.apple.coreaudio:aqme]        MEMixerChannel.cpp:2969  1-channel audio content is NOT eligible for spatialization
2026-12-14 17:57:08.755 Df LabCheckM[15524:bbd7] [com.apple.coreaudio:aqme]  MEDeviceStreamClient.cpp:491   AQME Default-InputOutput: client stopping: <AudioQueueObject@0x11103b600; Unknown FigPlayer; [15524]; play>; running count now 1
2026-12-14 17:58:00.043 E  LabCheckM[15524:bb66] [com.apple.coreaudio:AMCP]  86539          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 17:58:00.085 E  LabCheckM[15524:bb66] [com.apple.coreaudio:AMCP]  86539          HALC_ProxyIOContext.cpp:1622  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
## where the time went
+0s start
+48s signed
+347s booted, home screen up
+378s installed
+392s launched
+462s watched 30s
+479s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+4s] AXe ready: v2.3.0-dirty
[+16s] Pillow ready
[+43s] frames.swift compiled
[+43s] all ready
