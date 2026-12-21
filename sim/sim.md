SUMMARY: PASS. launched, still running, crash reports 0, steps 6 ok / 0 failed, expects 3 passed / 0 failed

app: com.duckyisc00l.adscheck (AdsCheck)
simulator: iPhone SE E72ADCE3-924A-4B15-95BB-653A8DB412F5
Mach-O 64-bit executable x86_64
com.duckyisc00l.adscheck: 18334
launched (try 1)
## input steps
input tool: axe v2.3.0-dirty
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot start
ui start: Ads Check | Vertical scroll bar, 1 page | 0% | Horizontal scroll bar, 1 page | Banner loaded | INTERSTITIAL | REWARDED | Coins: 0 | Test mode
expect "Banner loaded": PASS
tapon "Interstitial" (at 77 107)
shot interstitial
ui interstitial: Ads Check | Vertical scroll bar, 1 page | 0% | Horizontal scroll bar, 1 page | Test mode | Close Advertisement
trytap "Close Advertisement" (at 349 26)
trytap "Close Advertisement": not there
shot after-interstitial
ui after-interstitial: Ads Check | Vertical scroll bar, 1 page | 0% | Horizontal scroll bar, 1 page | Interstitial closed | INTERSTITIAL | REWARDED | Coins: 0 | Test mode
expect "Interstitial closed": PASS
tapon "Rewarded" (at 68 155)
shot rewarded
ui rewarded: Ads Check | Vertical scroll bar, 1 page | 0% | Horizontal scroll bar, 1 page | Close Advertisement | Test mode
trytap "Close Advertisement" (at 26 26)
trytap "Close Advertisement" (at 26 26)
tap 350 44
shot after-rewarded
ui end: Ads Check | Vertical scroll bar, 1 page | 0% | Horizontal scroll bar, 1 page | Rewarded closed | INTERSTITIAL | REWARDED | Coins: 10 | Test mode
expect "Coins: 10": PASS
after the steps: still running
fps: median 11, p10 4, best 26 over 13 seconds of motion (354 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 150s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-applog.log:24: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:139: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:140: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:155: [com.apple.xpc:connection] [0x116c20040] failed to do a bootstrap look-up: xpc_error=[3: No such process]   [x7 similar]
sim-applog.log:156: [com.apple.xpc:connection] [0x116c20040] invalidated after a failed init   [x7 similar]
sim-applog.log:163: [com.apple.CoreTelephony:Client] Updating selectors failed with: Error Domain=NSCocoaErrorDomain Code=4099 "The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: failed at lookup with error 3 - No such process." UserInfo={NSDebugDescription=The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: failed at lookup with error 3 - No su   [x3 similar]
sim-applog.log:164: [com.apple.CoreTelephony:Client] Synchronous remote object proxy returned error: Error Domain=NSCocoaErrorDomain Code=4099 "The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: failed at lookup with error 3 - No such process." UserInfo={NSDebugDescription=The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: failed at lookup with   [x2 similar]
sim-applog.log:187: [com.apple.CoreTelephony:Client] Updating selectors after delegate addition failed with: Error Domain=NSCocoaErrorDomain Code=4099 "The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: failed at lookup with error 3 - No such process." UserInfo={NSDebugDescription=The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: failed at loo
sim-applog.log:467: [com.apple.extensionkit:default] Failed to resolve host network app id to config: bundleID: com.apple.WebKit.Networking instance ID: Optional([_EXExtensionInstanceIdentifier: D44BF2F6-9890-4D0A-85A8-17D2656E6485])
sim-applog.log:516: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access quirks from WebPrivacy.
sim-applog.log:517: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access user agent string quirks from WebPrivacy.
sim-applog.log:530: [com.apple.xpc:connection] [0x1168275e0] Re-initialization successful; calling out to event handler with XPC_ERROR_CONNECTION_INTERRUPTED   [x13 similar]
sim-applog.log:557: [com.apple.AppSSO:SOClient] configurationWithCompletion: success = YES, error = (null)
sim-applog.log:560: [com.apple.WebKit:ResourceLoadStatistics] Failed to request query parameters from WebPrivacy.
sim-applog.log:588: [com.apple.WebKit:ResourceLoadStatistics] Failed to request allowed query parameters from WebPrivacy.
sim-applog.log:603: [com.apple.WebKit:ResourceLoadStatistics] Failed to request restricted opener domains from WebPrivacy
sim-applog.log:887: [com.google.GoogleMobileAds:Default] <Google> <Google:HTML> 49 required SKAdNetwork identifier(s) missing from Info.plist. See [Enable SKAdNetwork to track conversions] (https://goo.gle/enable-skadnetwork).
sim-applog.log:1771: [com.apple.coremedia:] <<<< FigCustomURLHandling >>>> curlh_finishLoadingOnQueue: AVAssetResourceLoader.0x600002cc9080: requestID: 2, error: (null) (0)   [x4 similar]
sim-applog.log:1846: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/FG will willChange AVPlayer.currentItem   [x2 similar]
sim-applog.log:1847: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/FG did willChange AVPlayer.currentItem   [x2 similar]
sim-applog.log:1849: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/FG setting timeControlStatus=0, reasonForWaitingToPlay=(null)   [x2 similar]
sim-applog.log:1850: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/FG will didChange AVPlayer.currentItem   [x2 similar]
sim-applog.log:1851: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/FG did didChange AVPlayer.currentItem   [x2 similar]
... and 17 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: slow draw 164 ms in android.widget.FrameLayout#ffffffff 0x0
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 122 ms (background, from main())
perf: flat views 6, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 11392 ms after launch, 1935 ms after main()
perf: stall 635 ms = app code (taps, posts) 29 ms (inflating 12 ms, 1 layouts), frame pass 0 ms (measure+layout 2 ms), drawing 180 ms (8 views), other 425 ms
perf: 2 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 635.5 ms, runtime work 6 us avg, 6 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 635.5 ms, work max 6 us
perf: main thread busy 730 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: stall 1281 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1281 ms
perf: stall 169 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 169 ms
perf: text input warmed in 36 ms
perf: stall 125 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 125 ms
perf: warmed 16 view classes in 404 ms (background)
perf: main thread busy 712 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: stall 946 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 946 ms
perf: main thread busy 764 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: warmed fallback fonts in 4566 ms (background), each ms: 2453 92 22 12 831 508 0 2 1 95 8 4 81 53 7 0 11 0
perf: stall 1398 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1398 ms
perf: stall 216 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 216 ms
perf: stall 162 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 162 ms
perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 51 ms
perf: stall 67 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 67 ms
perf: stall 66 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 66 ms
perf: stall 345 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 345 ms
perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 55 ms
perf: flat views 6, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 1
perf: 1 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 39.2 ms, runtime work 396 us avg, 396 us max | so far 2 s drawing, 45 stalls, 14 over 50 ms, longest 635.5 ms, work max 396 us
perf: stall 84 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 84 ms
perf: stall 92 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 92 ms
perf: stall 61 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 61 ms
perf: stall 87 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 87 ms
perf: stall 58 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 58 ms
perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 51 ms
perf: stall 79 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 79 ms
perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 51 ms
perf: stall 66 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 66 ms
perf: 1 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 22.6 ms, runtime work 603 us avg, 603 us max | so far 3 s drawing, 138 stalls, 23 over 50 ms, longest 635.5 ms, work max 603 us
perf: stall 94 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 94 ms
perf: stall 80 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 80 ms
perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 55 ms
perf: stall 123 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 123 ms
perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 51 ms
perf: stall 83 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 83 ms
perf: stall 208 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 208 ms
perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 51 ms
perf: stall 74 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 74 ms
perf: 1 frames, main thread stalls 4 over 16.7 ms, 3 over 50 ms, longest 208.6 ms, runtime work 499 us avg, 499 us max | so far 4 s drawing, 178 stalls, 35 over 50 ms, longest 635.5 ms, work max 603 us
perf: stall 102 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 102 ms
perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 59 ms
perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 59 ms
perf: stall 54 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 54 ms
perf: stall 97 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 97 ms
perf: main thread busy 982 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: stall 1092 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1092 ms
perf: main thread busy 766 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: stall 930 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 930 ms
perf: stall 70 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 70 ms
perf: stall 251 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 251 ms
perf: stall 130 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 130 ms
perf: main thread busy 899 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
perf: stall 1715 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1715 ms
perf: stall 123 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 123 ms
perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
perf: stall 72 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 72 ms
perf: stall 85 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 85 ms
perf: stall 200 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 200 ms
perf: stall 72 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 72 ms
perf: stall 82 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 82 ms
perf: stall 116 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 116 ms
perf: 1 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 116.8 ms, runtime work 706 us avg, 706 us max | so far 5 s drawing, 279 stalls, 55 over 50 ms, longest 635.5 ms, work max 706 us
perf: stall 86 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 86 ms
perf: stall 62 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 62 ms
perf: stall 143 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 143 ms
perf: stall 75 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 75 ms
## last lines of the app's output
2026-12-21 18:10:14.044 AdsCheck[18334:54812] perf: stall 72 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 72 ms
2026-12-21 18:10:14.262 AdsCheck[18334:54812] perf: stall 82 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 82 ms
2026-12-21 18:10:14.580 AdsCheck[18334:54812] I/adscheck: banner refreshed
2026-12-21 18:10:14.582 AdsCheck[18334:54812] perf: stall 116 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 116 ms
2026-12-21 18:10:14.637 AdsCheck[18334:54812] I/adscheck: banner impression
2026-12-21 18:10:15.265 AdsCheck[18334:54812] perf: 1 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 116.8 ms, runtime work 706 us avg, 706 us max | so far 5 s drawing, 279 stalls, 55 over 50 ms, longest 635.5 ms, work max 706 us
2026-12-21 18:10:15.855 AdsCheck[18334:54812] perf: stall 86 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 86 ms
2026-12-21 18:10:19.378 AdsCheck[18334:54812] perf: stall 62 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 62 ms
2026-12-21 18:10:20.774 AdsCheck[18334:54812] perf: stall 143 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 143 ms
2026-12-21 18:10:20.943 AdsCheck[18334:54812] perf: stall 75 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 75 ms
2026-12-21 18:10:21.029 AdsCheck[18334:54812] perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
2026-12-21 18:10:21.408 AdsCheck[18334:54812] ax: first ask from accessibility, 6 elements
2026-12-21 18:10:29.261 AdsCheck[18334:54812] perf: touch on android.widget.Button, which has no touch handler
2026-12-21 18:10:29.272 AdsCheck[18334:54812] I/adscheck: interstitial showing
2026-12-21 18:10:29.295 AdsCheck[18334:54812] droid: content frame 0,0 375x667 of 375x667 points
2026-12-21 18:10:29.604 AdsCheck[18334:54812] perf: tap redrew nothing in the runtime within 300 ms (Interstitial: a native control, or nothing to change)
2026-12-21 18:10:58.191 AdsCheck[18334:55026] perf: main thread busy 725 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:105
2026-12-21 18:10:59.144 AdsCheck[18334:54812] droid: content frame 0,20 375x647 of 375x667 points
2026-12-21 18:10:59.667 AdsCheck[18334:54812] I/adscheck: Interstitial closed
2026-12-21 18:10:59.669 AdsCheck[18334:54812] droid-ads: interstitial ca-app-pub-3940256099942544/1033173712 -> ca-app-pub-3940256099942544/4411468910
2026-12-21 18:10:59.960 AdsCheck[18334:54812] perf: 1 frames, main thread stalls 5 over 16.7 ms, 4 over 50 ms, longest 286.0 ms, runtime work 178 us avg, 178 us max | so far 6 s drawing, 337 stalls, 76 over 50 ms, longest 635.5 ms, work max 706 us
2026-12-21 18:11:03.201 AdsCheck[18334:54812] droid-ads: interstitial loaded
2026-12-21 18:11:03.202 AdsCheck[18334:54812] I/adscheck: interstitial loaded
2026-12-21 18:11:37.705 AdsCheck[18334:54812] perf: touch on android.widget.Button, which has no touch handler
2026-12-21 18:11:37.720 AdsCheck[18334:54812] droid: content frame 0,0 375x667 of 375x667 points
2026-12-21 18:11:38.020 AdsCheck[18334:54812] perf: tap redrew nothing in the runtime within 300 ms (Rewarded: a native control, or nothing to change)
2026-12-21 18:11:43.502 AdsCheck[18334:54812] I/adscheck: reward 10 coins
2026-12-21 18:11:44.085 AdsCheck[18334:54812] perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 24.4 ms, runtime work 186 us avg, 186 us max | so far 7 s drawing, 372 stalls, 80 over 50 ms, longest 635.5 ms, work max 706 us
2026-12-21 18:12:42.838 AdsCheck[18334:54812] droid: content frame 0,20 375x647 of 375x667 points
2026-12-21 18:12:43.399 AdsCheck[18334:54812] I/adscheck: Rewarded closed
2026-12-21 18:12:43.401 AdsCheck[18334:54812] droid-ads: rewarded ca-app-pub-3940256099942544/5224354917 -> ca-app-pub-3940256099942544/1712485313
2026-12-21 18:12:44.238 AdsCheck[18334:54812] perf: 1 frames, main thread stalls 6 over 16.7 ms, 4 over 50 ms, longest 243.8 ms, runtime work 61 us avg, 61 us max | so far 8 s drawing, 394 stalls, 88 over 50 ms, longest 635.5 ms, work max 706 us
2026-12-21 18:12:45.798 AdsCheck[18334:54812] droid-ads: rewarded loaded
2026-12-21 18:12:45.799 AdsCheck[18334:54812] I/adscheck: rewarded loaded
2026-12-21 18:13:02.035 AdsCheck[18334:54812] I/adscheck: banner refreshed
2026-12-21 18:13:02.039 AdsCheck[18334:54812] I/adscheck: banner impression
2026-12-21 18:13:02.280 AdsCheck[18334:54812] perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.7 ms, runtime work 104 us avg, 104 us max | so far 9 s drawing, 398 stalls, 88 over 50 ms, longest 635.5 ms, work max 706 us
2026-12-21 18:14:16.974 AdsCheck[18334:54812] I/adscheck: banner refreshed
2026-12-21 18:14:16.986 AdsCheck[18334:54812] I/adscheck: banner impression
2026-12-21 18:14:17.479 AdsCheck[18334:54812] perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 23.4 ms, runtime work 86 us avg, 86 us max | so far 10 s drawing, 405 stalls, 89 over 50 ms, longest 635.5 ms, work max 706 us
## app's system log (last lines, full in sim-applog.log)
2026-12-21 18:14:26.313 Df AdsCheck[18334:d61c] [com.apple.WebKit:ProcessSuspension] 0x1280014c0 - [PID=37202, throttler=0x1280263b0] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 18:14:26.511 Df AdsCheck[18334:d61c] [com.apple.WebKit:ProcessSuspension] 0x128007240 - [PID=28415, throttler=0x128014140] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 18:14:26.511 Df AdsCheck[18334:d61c] [com.apple.WebKit:ProcessSuspension] 0x128001400 - [PID=33355, throttler=0x128014cc0] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 18:14:26.511 Df AdsCheck[18334:d61c] [com.apple.WebKit:ProcessSuspension] 0x128007240 - [PID=28415, throttler=0x128014140] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 18:14:26.512 Df AdsCheck[18334:d61c] [com.apple.WebKit:ProcessSuspension] 0x128001460 - [PID=37202, throttler=0x1280263b0] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 18:14:26.512 Df AdsCheck[18334:d61c] [com.apple.WebKit:ProcessSuspension] 0x128001400 - [PID=33355, throttler=0x128014cc0] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 18:14:26.512 Df AdsCheck[18334:d61c] [com.apple.WebKit:ProcessSuspension] 0x128001460 - [PID=37202, throttler=0x1280263b0] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 18:14:26.711 Df AdsCheck[18334:d61c] [com.apple.WebKit:ProcessSuspension] 0x1280014c0 - [PID=28415, throttler=0x128014140] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 18:14:26.711 Df AdsCheck[18334:d61c] [com.apple.WebKit:ProcessSuspension] 0x128001430 - [PID=33355, throttler=0x128014cc0] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 18:14:26.711 Df AdsCheck[18334:d61c] [com.apple.WebKit:ProcessSuspension] 0x1280014c0 - [PID=28415, throttler=0x128014140] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 18:14:26.711 Df AdsCheck[18334:d61c] [com.apple.WebKit:ProcessSuspension] 0x128001490 - [PID=37202, throttler=0x1280263b0] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 18:14:26.712 Df AdsCheck[18334:d61c] [com.apple.WebKit:ProcessSuspension] 0x128001430 - [PID=33355, throttler=0x128014cc0] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 18:14:26.712 Df AdsCheck[18334:d61c] [com.apple.WebKit:ProcessSuspension] 0x128001490 - [PID=37202, throttler=0x1280263b0] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 18:14:26.911 Df AdsCheck[18334:d61c] [com.apple.WebKit:ProcessSuspension] 0x1280014c0 - [PID=28415, throttler=0x128014140] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 18:14:26.911 Df AdsCheck[18334:d61c] [com.apple.WebKit:ProcessSuspension] 0x128001430 - [PID=33355, throttler=0x128014cc0] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 18:14:26.912 Df AdsCheck[18334:d61c] [com.apple.WebKit:ProcessSuspension] 0x1280014c0 - [PID=28415, throttler=0x128014140] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 18:14:26.912 Df AdsCheck[18334:d61c] [com.apple.WebKit:ProcessSuspension] 0x128001490 - [PID=37202, throttler=0x1280263b0] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 18:14:26.912 Df AdsCheck[18334:d61c] [com.apple.WebKit:ProcessSuspension] 0x128001430 - [PID=33355, throttler=0x128014cc0] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 18:14:26.913 Df AdsCheck[18334:d61c] [com.apple.WebKit:ProcessSuspension] 0x128001490 - [PID=37202, throttler=0x1280263b0] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 18:14:27.111 Df AdsCheck[18334:d61c] [com.apple.WebKit:ProcessSuspension] 0x1280014c0 - [PID=28415, throttler=0x128014140] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 18:14:27.112 Df AdsCheck[18334:d61c] [com.apple.WebKit:ProcessSuspension] 0x128001430 - [PID=33355, throttler=0x128014cc0] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 18:14:27.112 Df AdsCheck[18334:d61c] [com.apple.WebKit:ProcessSuspension] 0x128001490 - [PID=37202, throttler=0x1280263b0] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 18:14:27.113 Df AdsCheck[18334:d61c] [com.apple.WebKit:ProcessSuspension] 0x128001430 - [PID=33355, throttler=0x128014cc0] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 18:14:27.114 Df AdsCheck[18334:d61c] [com.apple.WebKit:ProcessSuspension] 0x128001490 - [PID=37202, throttler=0x1280263b0] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-21 18:14:27.116 Df AdsCheck[18334:d61c] [com.apple.WebKit:ProcessSuspension] 0x1280014c0 - [PID=28415, throttler=0x128014140] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
## where the time went
+0s start
+92s signed
+313s booted, home screen up
+338s installed
+346s launched
+550s watched 150s
+550s input tool ready
+761s steps done
+844s recording turned into GIF and contact sheet
+878s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+5s] AXe ready: v2.3.0-dirty
[+19s] Pillow ready
[+48s] frames.swift compiled
[+48s] all ready
