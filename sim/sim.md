SUMMARY: PASS. launched, still running, crash reports 0, steps 5 ok / 0 failed, expects 5 passed / 0 failed

app: com.duckyisc00l.adscheckmin (AdsCheckMin)
simulator: iPhone SE E72ADCE3-924A-4B15-95BB-653A8DB412F5
Mach-O 64-bit executable x86_64
com.duckyisc00l.adscheckmin: 24496
launched (try 1)
## input steps
input tool: axe v2.4.1-dirty
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot start
ui start: (no text in the accessibility tree: a game view, or not loaded yet)
expect "Banner loaded": PASS
tapon "Interstitial" (at 77 107)
shot interstitial
ui interstitial: Ads Check | Vertical scroll bar, 1 page | 0% | Horizontal scroll bar, 1 page | Test mode | Close Advertisement
trytap "Close Advertisement" (at 349 26)
trytap "Close Advertisement": not there
shot after-interstitial
ui after-interstitial: Ads Check | Interstitial closed | INTERSTITIAL | REWARDED | Coins: 0 | NATIVE | Vertical scroll bar, 1 page | 0% | Horizontal scroll bar, 1 page | Test mode
expect "Interstitial closed": PASS
tapon "Rewarded" (at 68 155)
shot rewarded
ui rewarded: Ads Check | Close Advertisement | Vertical scroll bar, 1 page | 0% | Horizontal scroll bar, 1 page | Test mode
trytap "Close Advertisement": tapped
trytap "Close Advertisement": not there
tap 350 44
shot after-rewarded
ui end: Ads Check | Rewarded closed | INTERSTITIAL | REWARDED | Coins: 10 | NATIVE | Vertical scroll bar, 1 page | 0% | Horizontal scroll bar, 1 page | Test mode
expect "Coins: 10": PASS
tapon "Native" (at 56 220)
shot native
ui native: Ads Check | Native: Test mode: Google Ads | INTERSTITIAL | REWARDED | Coins: 10 | NATIVE | Native impression | Test mode: Google Ads | The Google Ads mobile app helps you stay connected to your c | INSTALL | Vertical scroll bar, 1 page | 0% | Horizontal scroll bar, 1 page | Test mode | nativeValidator | overlayWebView
expect "Native: Test": PASS
expect "Native impression": PASS
after the steps: still running
fps: median 23, p10 5, best 27 over 12 seconds of motion (1518 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 40s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:11: droid: provider com.google.android.gms.ads.MobileAdsInitProvider not created: java.lang.ClassNotFoundException: com.google.android.gms.ads.MobileAdsInitProvider   [x2 similar]
sim-console.log:49: W/Ads: Could not get remote AdPreloaderCreator.   [x6 similar]
sim-console.log:50: m2.c: Could not load creator class.   [x6 similar]
sim-console.log:64: Caused by: java.lang.ClassNotFoundException: com.google.android.gms.ads.AdPreloaderRemoteCreatorImpl   [x6 similar]
sim-console.log:243: E/UserMessagingPlatform: Failed to load and cache a form, error=Web view timed out.   [x2 similar]
sim-applog.log:40: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:142: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:144: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:145: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:170: [com.apple.xpc:connection] [0x10f00c360] failed to do a bootstrap look-up: xpc_error=[3: No such process]   [x6 similar]
sim-applog.log:171: [com.apple.xpc:connection] [0x10f00c360] invalidated after a failed init   [x6 similar]
sim-applog.log:178: [com.apple.CoreTelephony:Client] Updating selectors failed with: Error Domain=NSCocoaErrorDomain Code=4099 "The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: failed at lookup with error 3 - No such process." UserInfo={NSDebugDescription=The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: failed at lookup with error 3 - No su   [x3 similar]
sim-applog.log:179: [com.apple.CoreTelephony:Client] Synchronous remote object proxy returned error: Error Domain=NSCocoaErrorDomain Code=4099 "The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: failed at lookup with error 3 - No such process." UserInfo={NSDebugDescription=The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: failed at lookup with   [x2 similar]
sim-applog.log:202: [com.apple.CoreTelephony:Client] Updating selectors after delegate addition failed with: Error Domain=NSCocoaErrorDomain Code=4099 "The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: failed at lookup with error 3 - No such process." UserInfo={NSDebugDescription=The connection to service named com.apple.commcenter.coretelephony.xpc was invalidated: failed at loo
sim-applog.log:225: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
sim-applog.log:471: [com.apple.extensionkit:default] Failed to resolve host network app id to config: bundleID: com.apple.WebKit.Networking instance ID: Optional([_EXExtensionInstanceIdentifier: DC6D454E-A867-47D7-86AF-65083AFFA40E])
sim-applog.log:515: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access quirks from WebPrivacy.
sim-applog.log:516: [com.apple.WebKit:ResourceLoadStatistics] Failed to request storage access user agent string quirks from WebPrivacy.
sim-applog.log:519: [com.apple.xpc:connection] [0x10d644540] Re-initialization successful; calling out to event handler with XPC_ERROR_CONNECTION_INTERRUPTED   [x17 similar]
sim-applog.log:652: [com.apple.AppSSO:SOClient] configurationWithCompletion: success = YES, error = (null)
sim-applog.log:656: [com.apple.WebKit:ResourceLoadStatistics] Failed to request query parameters from WebPrivacy.
sim-applog.log:713: [com.apple.WebKit:ResourceLoadStatistics] Failed to request allowed query parameters from WebPrivacy.
sim-applog.log:797: [com.apple.WebKit:ResourceLoadStatistics] Failed to request restricted opener domains from WebPrivacy
... and 25 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 4 s, process start to main() 2.7 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 77 ms (background, from main())
perf: flat views 8, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 7929 ms after launch, 1038 ms after main()
perf: startup (ms after main): app delegate 182, didFinishLaunching 207, native libraries 242, droid start 419, Application made 420, providers 451, Application.onCreate 491, window 664, MainActivity resumed 728, MainActivity.onCreate 734, first frame 1038
perf: stall 321 ms = app code (taps, posts) 20 ms (inflating 6 ms, 1 layouts), frame pass 0 ms (measure+layout 3 ms), drawing 18 ms (9 views), other 282 ms
perf: stall 354 ms = app code (taps, posts) 350 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 3 ms
perf: 21 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 354.1 ms, runtime work 88 us avg, 243 us max | so far 1 s drawing, 2 stalls, 2 over 50 ms, longest 354.1 ms, work max 243 us
perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
perf: stall 87 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (2 views), other 84 ms
perf: 2 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 87.0 ms, runtime work 238 us avg, 249 us max | so far 2 s drawing, 4 stalls, 4 over 50 ms, longest 354.1 ms, work max 249 us
perf: warmed 18 view classes in 312 ms (background)
perf: main thread busy 772 ms, at: IWeb$2$$BlockMarshaler0.invoke < IWeb$2$$BlockMarshaler0.invoke < IWeb$2.decidePolicyForNavigationAction:51 < IWeb$2.$cb$webView$decidePolicyForNavigationAction$decisionHandler$ < UIApplication.main < UIApplication.main:442 < Main.main:118
perf: main thread busy 1477 ms, at: IWeb$2$$BlockMarshaler0.invoke < IWeb$2$$BlockMarshaler0.invoke < IWeb$2.decidePolicyForNavigationAction:51 < IWeb$2.$cb$webView$decidePolicyForNavigationAction$decisionHandler$ < UIApplication.main < UIApplication.main:442 < Main.main:118
perf: warmed fallback fonts in 2064 ms (background), each ms: 1228 206 35 24 4 49 0 2 0 44 5 5 63 2 13 0 1 0
perf: main thread busy 2189 ms, at: IWeb$2$$BlockMarshaler0.invoke < IWeb$2$$BlockMarshaler0.invoke < IWeb$2.decidePolicyForNavigationAction:51 < IWeb$2.$cb$webView$decidePolicyForNavigationAction$decisionHandler$ < UIApplication.main < UIApplication.main:442 < Main.main:118
perf: main thread busy 2903 ms, at: IWeb$2$$BlockMarshaler0.invoke < IWeb$2$$BlockMarshaler0.invoke < IWeb$2.decidePolicyForNavigationAction:51 < IWeb$2.$cb$webView$decidePolicyForNavigationAction$decisionHandler$ < UIApplication.main < UIApplication.main:442 < Main.main:118
perf: main thread busy 3609 ms, at: IWeb$2$$BlockMarshaler0.invoke < IWeb$2$$BlockMarshaler0.invoke < IWeb$2.decidePolicyForNavigationAction:51 < IWeb$2.$cb$webView$decidePolicyForNavigationAction$decisionHandler$ < UIApplication.main < UIApplication.main:442 < Main.main:118
perf: main thread busy 4315 ms, at: IWeb$2$$BlockMarshaler0.invoke < IWeb$2$$BlockMarshaler0.invoke < IWeb$2.decidePolicyForNavigationAction:51 < IWeb$2.$cb$webView$decidePolicyForNavigationAction$decisionHandler$ < UIApplication.main < UIApplication.main:442 < Main.main:118
perf: startup at 15 s (ms after main): app delegate 182, didFinishLaunching 207, native libraries 242, droid start 419, Application made 420, providers 451, Application.onCreate 491, window 664, MainActivity resumed 728, MainActivity.onCreate 734
perf: stall 42004 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 42004 ms
perf: text input warmed in 15 ms
perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (2 views), other 55 ms
perf: stall 60 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 60 ms
perf: stall 279 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 279 ms
perf: stall 1740 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1740 ms
perf: main thread busy 773 ms, at: Foundation.log < IosBackend.log:146 < Droid.log:52 < IosPerf.check:121 < IosPerf.beat:95 < IosPerf.access$000:18 < IosPerf$1.run:28 < RunnableAsObjCBlockMarshaler.invoked:136 < UIApplication.main < UIApplication.main:442 < Main.main:118
perf: stall 154 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 154 ms
perf: flat views 9, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 1
perf: 1 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 37.3 ms, runtime work 998 us avg, 998 us max | so far 3 s drawing, 20 stalls, 10 over 50 ms, longest 354.1 ms, work max 998 us
perf: stall 127 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 127 ms
perf: stall 87 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 87 ms
perf: stall 82 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 82 ms
perf: stall 123 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 123 ms
perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 51 ms
perf: main thread busy 755 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:118
perf: stall 1335 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1335 ms
perf: stall 614 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 614 ms
perf: stall 162 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 162 ms
perf: stall 256 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 256 ms
perf: stall 70 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 70 ms
perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 55 ms
perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
perf: stall 60 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 60 ms
perf: stall 63 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 63 ms
perf: stall 221 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 221 ms
perf: 1 frames, main thread stalls 7 over 16.7 ms, 2 over 50 ms, longest 221.7 ms, runtime work 464 us avg, 464 us max | so far 4 s drawing, 88 stalls, 25 over 50 ms, longest 354.1 ms, work max 998 us
perf: stall 94 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 94 ms
perf: main thread busy 737 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:118
perf: main thread busy 5076 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:118
perf: stall 6080 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 6080 ms
perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
perf: stall 108 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 108 ms
perf: stall 64 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 64 ms
perf: stall 68 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 68 ms
perf: main thread busy 752 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:118
perf: stall 1348 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 1348 ms
perf: main thread busy 794 ms, at: Posix.access < LabBlockGuardOs.access:57 < BlockGuardOs.access < File.doAccess:283 < File.exists:363 < Runtime.getHandle:267 < Runtime.loadLibrary:195 < Bro.bind:60 < Health.<clinit>:27 < INode.began:479 < INode.began:457 < INode$Paint.touchesBegan:642 < INode$Paint.$cb$touchesBegan$withEvent$ < UIApplication.main < UIApplication.main:442 < Main.main:118
perf: touch on android.widget.Button, which has no touch handler
perf: stall 1320 ms = app code (taps, posts) 10 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 1 ms (6 views), other 1308 ms
perf: tap redrew nothing in the runtime within 300 ms (Interstitial: a native control, or nothing to change)
perf: stall 61 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 61 ms
perf: main thread busy 789 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:118
perf: main thread busy 3976 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:118
perf: main thread busy 4748 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:118
perf: main thread busy 6679 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:118
perf: main thread busy 7412 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:118
perf: main thread busy 8150 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:118
perf: stall 15666 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 15666 ms
perf: stall 68 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (5 views), other 66 ms
perf: stall 494 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 494 ms
perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 43.7 ms, runtime work 61 us avg, 61 us max | so far 5 s drawing, 136 stalls, 37 over 50 ms, longest 354.1 ms, work max 998 us
perf: touch on android.widget.Button, which has no touch handler
perf: tap redrew nothing in the runtime within 300 ms (Rewarded: a native control, or nothing to change)
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 232 us avg, 232 us max | so far 6 s drawing, 140 stalls, 37 over 50 ms, longest 354.1 ms, work max 998 us
perf: 1 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 19.6 ms, runtime work 90 us avg, 90 us max | so far 7 s drawing, 143 stalls, 37 over 50 ms, longest 354.1 ms, work max 998 us
perf: stall 74 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 21 ms), drawing 12 ms (5 views), other 61 ms
perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
perf: main thread busy 708 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:118
## last lines of the app's output
2026-12-29 10:09:31.271 AdsCheckMin[24496:69908] perf: stall 74 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 21 ms), drawing 12 ms (5 views), other 61 ms
2026-12-29 10:09:31.302 AdsCheckMin[24496:69908] I/adscheck: banner impression
2026-12-29 10:09:31.409 AdsCheckMin[24496:69908] perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
2026-12-29 10:09:31.777 AdsCheckMin[24496:69908] I/adscheck: Rewarded closed
2026-12-29 10:09:31.803 AdsCheckMin[24496:70134] E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
2026-12-29 10:09:32.557 AdsCheckMin[24496:70051] perf: main thread busy 708 ms, at: UIApplication.main < UIApplication.main:442 < Main.main:118
2026-12-29 10:09:32.562 AdsCheckMin[24496:69908] perf: stall 762 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 762 ms
2026-12-29 10:09:32.562 AdsCheckMin[24496:69908] perf: 1 frames, main thread stalls 5 over 16.7 ms, 2 over 50 ms, longest 762.3 ms, runtime work 158 us avg, 158 us max | so far 8 s drawing, 152 stalls, 40 over 50 ms, longest 762.3 ms, work max 998 us
2026-12-29 10:09:32.562 AdsCheckMin[24496:69908] droid-ads: engine rewarded ca-app-pub-3940256099942544/5224354917 -> ca-app-pub-3940256099942544/1712485313
2026-12-29 10:09:36.404 AdsCheckMin[24496:69908] I/adscheck: rewarded loaded
2026-12-29 10:10:02.765 AdsCheckMin[24496:69908] perf: touch on android.widget.Button, which has no touch handler
2026-12-29 10:10:02.848 AdsCheckMin[24496:69908] I/adscheck: Native loading
2026-12-29 10:10:02.851 AdsCheckMin[24496:69908] E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
2026-12-29 10:10:02.937 AdsCheckMin[24496:69908] perf: tap to frame 88.6 ms (Native)
2026-12-29 10:10:02.937 AdsCheckMin[24496:69908] perf: stall 90 ms = app code (taps, posts) 80 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (2 views), other 9 ms
2026-12-29 10:10:02.937 AdsCheckMin[24496:69908] droid-ads: engine native ca-app-pub-3940256099942544/2247696110 -> ca-app-pub-3940256099942544/3986624511 (1)
2026-12-29 10:10:03.003 AdsCheckMin[24496:69908] perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
2026-12-29 10:10:03.655 AdsCheckMin[24496:69908] perf: 1 frames, main thread stalls 3 over 16.7 ms, 2 over 50 ms, longest 90.9 ms, runtime work 249 us avg, 249 us max | so far 9 s drawing, 162 stalls, 42 over 50 ms, longest 762.3 ms, work max 998 us
2026-12-29 10:10:05.023 AdsCheckMin[24496:69908] droid-ads: native ad loaded: Test mode: Google Ads
2026-12-29 10:10:05.082 AdsCheckMin[24496:69908] E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
2026-12-29 10:10:05.088 AdsCheckMin[24496:69908] perf: image ImageView#7f060029 -> b1-1987166301198
2026-12-29 10:10:05.095 AdsCheckMin[24496:69908] I/adscheck: Native: Test mode: Google Ads
2026-12-29 10:10:05.107 AdsCheckMin[24496:69908] perf: stall 90 ms = app code (taps, posts) 0 ms (inflating 7 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 1 ms (5 views), other 88 ms
2026-12-29 10:10:05.109 AdsCheckMin[24496:69908] perf: flat views 15, turned real: children 3, touches 0, fade or turn 0, moving 0, overlap 0, used directly 2
2026-12-29 10:10:05.361 AdsCheckMin[24496:69908] perf: stall 189 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 189 ms
2026-12-29 10:10:05.573 AdsCheckMin[24496:69908] perf: stall 211 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 211 ms
2026-12-29 10:10:05.575 AdsCheckMin[24496:69908] I/adscheck: native impression
2026-12-29 10:10:05.659 AdsCheckMin[24496:69908] perf: 2 frames, main thread stalls 5 over 16.7 ms, 3 over 50 ms, longest 211.5 ms, runtime work 3225 us avg, 6167 us max | so far 10 s drawing, 171 stalls, 45 over 50 ms, longest 762.3 ms, work max 6167 us
2026-12-29 10:10:06.472 AdsCheckMin[24496:69908] perf: stall 130 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 130 ms
2026-12-29 10:10:23.955 AdsCheckMin[24496:69908] perf: stall 61 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 61 ms
2026-12-29 10:10:23.988 AdsCheckMin[24496:69908] perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 51 ms
2026-12-29 10:10:24.423 AdsCheckMin[24496:69908] perf: stall 62 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 62 ms
2026-12-29 10:10:25.316 AdsCheckMin[24496:69908] perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
2026-12-29 10:10:29.958 AdsCheckMin[24496:69908] perf: stall 62 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 62 ms
2026-12-29 10:10:34.608 AdsCheckMin[24496:69908] perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
2026-12-29 10:10:43.508 AdsCheckMin[24496:69908] I/adscheck: banner refreshed
2026-12-29 10:10:43.512 AdsCheckMin[24496:69908] perf: stall 117 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 117 ms
2026-12-29 10:10:43.644 AdsCheckMin[24496:69908] perf: stall 131 ms = app code (taps, posts) 4 ms (inflating 0 ms, 0 layouts), frame pass 4 ms (measure+layout 4 ms), drawing 0 ms (0 views), other 122 ms
2026-12-29 10:10:43.654 AdsCheckMin[24496:69908] I/adscheck: banner impression
2026-12-29 10:10:43.748 AdsCheckMin[24496:69908] perf: 1 frames, main thread stalls 10 over 16.7 ms, 2 over 50 ms, longest 131.8 ms, runtime work 4537 us avg, 4537 us max | so far 11 s drawing, 229 stalls, 54 over 50 ms, longest 762.3 ms, work max 6167 us
## app's system log (last lines, full in sim-applog.log)
2026-12-29 10:11:00.169 Df AdsCheckMin[24496:11114] [com.apple.WebKit:ProcessSuspension] 0x1170016d0 - [PID=39285, throttler=0x11701a090] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-29 10:11:00.366 Df AdsCheckMin[24496:11114] [com.apple.WebKit:ProcessSuspension] 0x117006bd0 - [PID=36323, throttler=0x1170269a0] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-29 10:11:00.367 Df AdsCheckMin[24496:11114] [com.apple.WebKit:ProcessSuspension] 0x117001640 - [PID=32609, throttler=0x1170155b0] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-29 10:11:00.367 Df AdsCheckMin[24496:11114] [com.apple.WebKit:ProcessSuspension] 0x117006bd0 - [PID=36323, throttler=0x1170269a0] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-29 10:11:00.367 Df AdsCheckMin[24496:11114] [com.apple.WebKit:ProcessSuspension] 0x117003670 - [PID=37699, throttler=0x1170297d0] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-29 10:11:00.368 Df AdsCheckMin[24496:11114] [com.apple.WebKit:ProcessSuspension] 0x1170036d0 - [PID=39285, throttler=0x11701a090] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-29 10:11:00.368 Df AdsCheckMin[24496:11114] [com.apple.WebKit:ProcessSuspension] 0x117001640 - [PID=32609, throttler=0x1170155b0] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-29 10:11:00.368 Df AdsCheckMin[24496:11114] [com.apple.WebKit:ProcessSuspension] 0x117003670 - [PID=37699, throttler=0x1170297d0] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-29 10:11:00.369 Df AdsCheckMin[24496:11114] [com.apple.WebKit:ProcessSuspension] 0x1170036d0 - [PID=39285, throttler=0x11701a090] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-29 10:11:00.568 Df AdsCheckMin[24496:11114] [com.apple.WebKit:ProcessSuspension] 0x117001640 - [PID=36323, throttler=0x1170269a0] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-29 10:11:00.568 Df AdsCheckMin[24496:11114] [com.apple.WebKit:ProcessSuspension] 0x117003670 - [PID=32609, throttler=0x1170155b0] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-29 10:11:00.568 Df AdsCheckMin[24496:11114] [com.apple.WebKit:ProcessSuspension] 0x117001640 - [PID=36323, throttler=0x1170269a0] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-29 10:11:00.569 Df AdsCheckMin[24496:11114] [com.apple.WebKit:ProcessSuspension] 0x1170036d0 - [PID=37699, throttler=0x1170297d0] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-29 10:11:00.569 Df AdsCheckMin[24496:11114] [com.apple.WebKit:ProcessSuspension] 0x1170016d0 - [PID=39285, throttler=0x11701a090] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-29 10:11:00.569 Df AdsCheckMin[24496:11114] [com.apple.WebKit:ProcessSuspension] 0x117003670 - [PID=32609, throttler=0x1170155b0] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-29 10:11:00.570 Df AdsCheckMin[24496:11114] [com.apple.WebKit:ProcessSuspension] 0x1170036d0 - [PID=37699, throttler=0x1170297d0] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-29 10:11:00.570 Df AdsCheckMin[24496:11114] [com.apple.WebKit:ProcessSuspension] 0x1170016d0 - [PID=39285, throttler=0x11701a090] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-29 10:11:00.767 Df AdsCheckMin[24496:11114] [com.apple.WebKit:ProcessSuspension] 0x117006bd0 - [PID=36323, throttler=0x1170269a0] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-29 10:11:00.767 Df AdsCheckMin[24496:11114] [com.apple.WebKit:ProcessSuspension] 0x117001640 - [PID=32609, throttler=0x1170155b0] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-29 10:11:00.768 Df AdsCheckMin[24496:11114] [com.apple.WebKit:ProcessSuspension] 0x117003670 - [PID=37699, throttler=0x1170297d0] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-29 10:11:00.768 Df AdsCheckMin[24496:11114] [com.apple.WebKit:ProcessSuspension] 0x1170036d0 - [PID=39285, throttler=0x11701a090] ProcessThrottler::Activity::Activity: Starting foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-29 10:11:00.768 Df AdsCheckMin[24496:11114] [com.apple.WebKit:ProcessSuspension] 0x117006bd0 - [PID=36323, throttler=0x1170269a0] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-29 10:11:00.769 Df AdsCheckMin[24496:11114] [com.apple.WebKit:ProcessSuspension] 0x117001640 - [PID=32609, throttler=0x1170155b0] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-29 10:11:00.769 Df AdsCheckMin[24496:11114] [com.apple.WebKit:ProcessSuspension] 0x117003670 - [PID=37699, throttler=0x1170297d0] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
2026-12-29 10:11:00.769 Df AdsCheckMin[24496:11114] [com.apple.WebKit:ProcessSuspension] 0x1170036d0 - [PID=39285, throttler=0x11701a090] ProcessThrottler::Activity::invalidate: Ending foreground activity / 'WebPageProxy::runJavaScriptInFrameInScriptWorld'
## where the time went
+0s start
+72s signed
+356s booted, home screen up
+380s installed
+387s launched
+475s watched 40s
+475s input tool ready
+811s steps done
+960s recording turned into GIF and contact sheet
+984s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+5s] AXe ready: v2.4.1-dirty
[+21s] Pillow ready
[+44s] frames.swift compiled
[+48s] fps.swift compiled
[+48s] all ready
