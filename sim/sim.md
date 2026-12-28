SUMMARY: PASS. launched, still running, crash reports 0, steps 3 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.uehorsepokerfresh (UEHorsePokerFresh)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.uehorsepokerfresh: 18415
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
area app: 402x778 points at 0,62
shot 0-start
tap 47% 66.5%
shot 1-checked
tap 47% 70.5%
shot 2-checked-again
tap 71% 70.5% (try 2)
shot 3-bet
after the steps: still running
fps: no motion seen (377 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:9: perfetto: client_api_factory_standalone.cc:85 Failed to get cmdline.
sim-console.log:18: lx-jni: Java exception seen by native code: java.lang.ClassNotFoundException: com.epicgames.unreal.GooglePlayGamesWrapper
sim-console.log:19: lx-jni: Java exception seen by native code: java.lang.ClassNotFoundException: com.epicgames.unreal.GooglePlayStoreHelper
sim-console.log:20: lx-jni: method AndroidThunkJava_IsOculusMobileApplication ()Z: not found
sim-console.log:21: lx-jni: method AndroidThunkJava_ShowAdBanner (Ljava/lang/String;Z)V: not found
sim-console.log:22: lx-jni: method AndroidThunkJava_HideAdBanner ()V: not found
sim-console.log:23: lx-jni: method AndroidThunkJava_CloseAdBanner ()V: not found
sim-console.log:24: lx-jni: method AndroidThunkJava_LoadInterstitialAd (Ljava/lang/String;)V: not found
sim-console.log:25: lx-jni: method AndroidThunkJava_IsInterstitialAdAvailable ()Z: not found
sim-console.log:26: lx-jni: method AndroidThunkJava_IsInterstitialAdRequested ()Z: not found
sim-console.log:27: lx-jni: method AndroidThunkJava_ShowInterstitialAd ()V: not found
sim-console.log:28: lx-jni: method AndroidThunkJava_GetAdvertisingId ()Ljava/lang/String;: not found
sim-console.log:29: D/UE: [JNI] - Failed to determine if app purchasing is enabled!
sim-console.log:30: lx-jni: method AndroidThunkJava_IapBeginPurchase ([Ljava/lang/String;Ljava/lang/String;)Z: not found
sim-console.log:71: W/ConnectionStatusConfig: Dynamic lookup for intent failed for action: com.google.android.gms.games.internal.connect.service.START   [x2 similar]
sim-console.log:72: E/PermissionHelper: GVRTransition2DActivity.getActivity() failed. Trying to get GameActivity.   [x4 similar]
sim-console.log:96: D/UE: [GameActivity] failed to get bytes from asset java.io.FileNotFoundException: configrules.bin.png   [x4 similar]
sim-console.log:164: droid-gms: Play services API 1 (com.google.android.gms.games.internal.connect.service.START): not available on iPhone, the app's call fails cleanly   [x2 similar]
sim-console.log:166: V/UE: [NetworkChangedManager] Unable to connect to: https://example.com/   [x2 similar]
sim-console.log:182: D/UE: Project file not found: ../../../CardGame/CardGame.uproject
sim-console.log:618: D/UE: LogInit: Display: Project file not found: ../../../CardGame/CardGame.uproject
sim-console.log:821: D/UE: LogOnline: OSS: Unable to create OnlineSubsystem instance GOOGLEPLAY
sim-console.log:1270: D/UE: [2026.12.28-16.16.19:714][  0]LogObj: Display: Attempting to load config data for Default__SlateThemeManager before the Class has been constructed/registered/linked (likely during module loading or early startup). This will result in the load silently failing and should be fixed.
... and 29 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: flat views 8, turned real: children 1, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 5961 ms after launch, 1667 ms after main()
perf: stall 255 ms = app code (taps, posts) 238 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 12 ms (7 views), other 4 ms
perf: warmed the main font in 92 ms (background, from main())
perf: 44 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 255.8 ms, runtime work 58 us avg, 116 us max | so far 1 s drawing, 3 stalls, 1 over 50 ms, longest 255.8 ms, work max 116 us
perf: flat views 8, turned real: children 1, touches 1, fade or turn 0, moving 0, overlap 1, used directly 0
perf: warmed 37 view classes in 7 ms (background)
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 63 us avg, 362 us max | so far 2 s drawing, 3 stalls, 1 over 50 ms, longest 255.8 ms, work max 362 us
perf: text input warmed in 63 ms
perf: stall 68 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 68 ms
perf: 25 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 68.6 ms, runtime work 462 us avg, 10544 us max | so far 3 s drawing, 4 stalls, 2 over 50 ms, longest 255.8 ms, work max 10544 us
perf: warmed fallback fonts in 1063 ms (background), each ms: 458 78 43 15 3 12 1 9 8 7 1 7 5 1 1 0 1 0
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 89 us avg, 89 us max | so far 4 s drawing, 4 stalls, 2 over 50 ms, longest 255.8 ms, work max 10544 us
perf: stall 584 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 584 ms
perf: stall 136 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 136 ms
perf: stall 304 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 304 ms
perf: stall 87 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 87 ms
perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
perf: touch on android.widget.FrameLayout, which took it
perf: stall 179 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 3 ms (1 views), other 175 ms
perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
perf: touch on android.widget.FrameLayout, which took it
perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
perf: touch on android.widget.FrameLayout, which took it
perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
## last lines of the app's output
2026-12-28 16:17:14.211 UEHorsePokerFresh[18415:56115] perf: stall 136 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 136 ms
objc[18415]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x15bc20310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebKit.axbundle/WebKit (0x15908c398). This may cause spurious casting failures and mysterious crashes. One of the duplicates must be removed or renamed.
lx: open /proc/self/smaps: No such file or directory
2026-12-28 16:17:16.541 UEHorsePokerFresh[18415:56115] perf: stall 304 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 304 ms
2026-12-28 16:17:16.769 UEHorsePokerFresh[18415:56115] perf: stall 87 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 87 ms
2026-12-28 16:17:18.388 UEHorsePokerFresh[18415:56115] perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
2026-12-28 16:17:24.646 UEHorsePokerFresh[18415:56115] perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
D/UE: [2026.12.28-16.17.45:445][358]LogAudioMixer: Display: Audio Buffer Underrun (starvation) detected. InstanceID=1
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
2026-12-28 16:18:33.336 UEHorsePokerFresh[18415:56115] perf: touch on android.widget.FrameLayout, which took it
I/lx: input: the app's native code read its first touch (564, 1551)
D/UE: ***** RequestedContentScaleFactor different 1.000000 != 1.000000, not using res cache (1)
D/UE: ***** RequestedMobileResX different 0 != 0, not using res cache (1)
D/UE: ***** RequestedMobileResY different 0 != 0, not using res cache (1)
D/UE: ***** Window different, not using res cache (1)
D/UE: ***** WindowDPI is 0, not using res cache (1)
D/UE: ***** SceneMaxDesiredPixelCount is 0, not using res cache (1)
D/UE: ***** SceneMinDPI is 0, not using res cache (1)
D/UE: ***** WindowWidth is -1, not using res cache (1)
2026-12-28 16:18:33.345 UEHorsePokerFresh[18415:56115] perf: stall 179 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 3 ms (1 views), other 175 ms
D/UE: [2026.12.28-16.18.33:347][  7]LogAndroid: Mobile HDR: no
D/UE: [2026.12.28-16.18.33:348][  7]LogAndroidWindowUtils: Setting Width=656 and Height=1280 (requested scale = 1.000000)
D/UE: [2026.12.28-16.18.33:348][  7]LogAndroid: ***** Cached WindowRect 656, 1280 (1)
2026-12-28 16:18:33.650 UEHorsePokerFresh[18415:56115] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
2026-12-28 16:18:46.929 UEHorsePokerFresh[18415:56115] perf: touch on android.widget.FrameLayout, which took it
2026-12-28 16:18:47.304 UEHorsePokerFresh[18415:56115] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
2026-12-28 16:19:07.436 UEHorsePokerFresh[18415:56115] perf: touch on android.widget.FrameLayout, which took it
2026-12-28 16:19:07.795 UEHorsePokerFresh[18415:56115] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
D/UE: [2026.12.28-16.19.11:207][212]LogAudioMixer: Display: Audio Buffer Underrun (starvation) detected. InstanceID=1
lx: open /proc/self/smaps: No such file or directory
## app's system log (last lines, full in sim-applog.log)
2026-12-28 16:18:33.167 Df UEHorsePokerFresh[18415:db33] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-28 16:18:33.167 Df UEHorsePokerFresh[18415:db33] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x11a65c000>; contextId: 0x1FAFBFEC
2026-12-28 16:18:33.376 Df UEHorsePokerFresh[18415:db33] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x1589d8300; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-28 16:18:33.471 Df UEHorsePokerFresh[18415:db33] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-28 16:18:46.747 Df UEHorsePokerFresh[18415:db33] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.duckyisc00l.uehorsepokerfresh-default
2026-12-28 16:18:46.748 Df UEHorsePokerFresh[18415:db33] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x1589d8300; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-28 16:18:46.748 Df UEHorsePokerFresh[18415:db33] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-28 16:18:46.748 Df UEHorsePokerFresh[18415:db33] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x11a65c000>; contextId: 0x1FAFBFEC
2026-12-28 16:18:46.750 Df UEHorsePokerFresh[18415:db33] perf: touch on android.widget.FrameLayout, which took it
2026-12-28 16:18:46.821 Df UEHorsePokerFresh[18415:db33] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x1589d8300; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-28 16:18:46.822 Df UEHorsePokerFresh[18415:db33] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-28 16:18:46.822 Df UEHorsePokerFresh[18415:db33] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x11a65c000>; contextId: 0x1FAFBFEC
2026-12-28 16:18:46.833 Df UEHorsePokerFresh[18415:db33] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x1589d8300; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-28 16:18:47.124 Df UEHorsePokerFresh[18415:db33] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-28 16:19:07.254 Df UEHorsePokerFresh[18415:db33] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.duckyisc00l.uehorsepokerfresh-default
2026-12-28 16:19:07.255 Df UEHorsePokerFresh[18415:db33] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x1589d8300; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-28 16:19:07.255 Df UEHorsePokerFresh[18415:db33] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-28 16:19:07.255 Df UEHorsePokerFresh[18415:db33] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x11a65c000>; contextId: 0x1FAFBFEC
2026-12-28 16:19:07.257 Df UEHorsePokerFresh[18415:db33] perf: touch on android.widget.FrameLayout, which took it
2026-12-28 16:19:07.280 E  UEHorsePokerFresh[18415:e09a] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-28 16:19:07.313 Df UEHorsePokerFresh[18415:db33] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x1589d8300; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-28 16:19:07.313 Df UEHorsePokerFresh[18415:db33] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-28 16:19:07.313 Df UEHorsePokerFresh[18415:db33] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x11a65c000>; contextId: 0x1FAFBFEC
2026-12-28 16:19:07.317 Df UEHorsePokerFresh[18415:db33] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x1589d8300; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-28 16:19:07.615 Df UEHorsePokerFresh[18415:db33] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
## where the time went
+0s start
+0s simulator booted by prep.sh
+5s signed
+5s booted, home screen up
+21s installed
+24s launched
+80s watched 45s
+80s input tool ready
+208s steps done
+243s recording turned into GIF and contact sheet
+246s logs read, done
### prep.sh (background, from job start)
[+4s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+4s] AXe ready: v2.4.1
[+144s] Pillow ready
[+146s] simulator booted
[+178s] frames.swift compiled
[+186s] fps.swift compiled
[+186s] all ready
