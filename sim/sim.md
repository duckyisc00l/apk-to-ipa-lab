SUMMARY: PASS. launched, still running, crash reports 0, steps 3 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.uehorsepoker (UEHorsePoker)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.uehorsepoker: 14336
launched (try 1)
## input steps
input tool: axe v2.3.0
screen: 375x667 points (steps may give X and Y in points or as 50%)
area app: 375x647 points at 0,20
shot 0-start
tap 47% 66.5% (try 2)
shot 1-checked
tap 47% 70.5%
shot 2-checked-again
tap 71% 70.5%
shot 3-bet
after the steps: still running
fps: no motion seen (1226 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 60s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-console.log:11: perfetto: client_api_factory_standalone.cc:85 Failed to get cmdline.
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
sim-console.log:96: D/UE: [GameActivity] failed to get bytes from asset java.io.FileNotFoundException: configrules.bin.png   [x2 similar]
sim-console.log:98: droid-crash: uncaught on ProcessSysInfo: java.lang.IncompatibleClassChangeError: Class java.lang.String does not implement the requested interface java.util.Map   [x2 similar]
sim-console.log:157: V/UE: [NetworkChangedManager] Unable to connect to: https://example.com/   [x2 similar]
sim-console.log:166: droid-gms: Play services API 1 (com.google.android.gms.games.internal.connect.service.START): not available on iPhone, the app's call fails cleanly   [x2 similar]
sim-console.log:181: D/UE: Project file not found: ../../../CardGame/CardGame.uproject
sim-console.log:617: D/UE: LogInit: Display: Project file not found: ../../../CardGame/CardGame.uproject
sim-console.log:820: D/UE: LogOnline: OSS: Unable to create OnlineSubsystem instance GOOGLEPLAY
... and 33 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: warmed the main font in 85 ms (background, from main())
perf: flat views 8, turned real: children 1, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 4304 ms after launch, 1618 ms after main()
perf: stall 389 ms = app code (taps, posts) 363 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 22 ms (7 views), other 3 ms
perf: first text measure on the main thread 0 ms
perf: 34 frames, main thread stalls 4 over 16.7 ms, 1 over 50 ms, longest 389.5 ms, runtime work 257 us avg, 3540 us max | so far 1 s drawing, 4 stalls, 1 over 50 ms, longest 389.5 ms, work max 3540 us
perf: flat views 8, turned real: children 1, touches 1, fade or turn 0, moving 0, overlap 1, used directly 0
perf: warmed 37 view classes in 4 ms (background)
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 66 us avg, 317 us max | so far 2 s drawing, 4 stalls, 1 over 50 ms, longest 389.5 ms, work max 3540 us
perf: text input warmed in 75 ms
perf: stall 80 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 80 ms
perf: 33 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 80.4 ms, runtime work 453 us avg, 13289 us max | so far 3 s drawing, 5 stalls, 2 over 50 ms, longest 389.5 ms, work max 13289 us
perf: warmed fallback fonts in 691 ms (background), each ms: 123 73 25 9 2 23 0 2 22 3 1 0 1 0 0 0 1 0
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 184 us avg, 184 us max | so far 4 s drawing, 5 stalls, 2 over 50 ms, longest 389.5 ms, work max 13289 us
perf: stall 451 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 451 ms
perf: stall 184 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 184 ms
perf: stall 72 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 72 ms
perf: stall 99 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 99 ms
perf: stall 137 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 137 ms
perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
perf: touch on android.widget.TextView, which has no touch handler
perf: stall 189 ms = app code (taps, posts) 11 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 177 ms
perf: tap to frame 29.9 ms (The app hit an error (uncaught on ProcessSysInfo):
perf: 1 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 189.3 ms, runtime work 11994 us avg, 11994 us max | so far 5 s drawing, 21 stalls, 9 over 50 ms, longest 389.5 ms, work max 13289 us
perf: touch on android.widget.FrameLayout, which took it
perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
perf: touch on android.widget.FrameLayout, which took it
perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
## last lines of the app's output
D/UE: [2026.12.26-01.33.00:123][258]LogAudioMixer: Display: Audio Buffer Underrun (starvation) detected. InstanceID=1
lx: open /proc/self/smaps: No such file or directory
2026-12-26 01:33:08.383 UEHorsePoker[14336:43485] perf: touch on android.widget.TextView, which has no touch handler
2026-12-26 01:33:08.404 UEHorsePoker[14336:43485] perf: stall 189 ms = app code (taps, posts) 11 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 177 ms
2026-12-26 01:33:08.417 UEHorsePoker[14336:43485] perf: tap to frame 29.9 ms (The app hit an error (uncaught on ProcessSysInfo):

java.lang.IncompatibleClassChangeError: Class java.lang.String does not implement the requested interface java.util.Map
	at com.epicgames.unreal.GameActivity.runConfigRules(Unknown Source)
	at com.epicgames.unreal.GameActivity$1.run(Unknown Source)
	at java.lang.Thread.run(Thread.java:1)


Tap to dismiss.)
2026-12-26 01:33:08.551 UEHorsePoker[14336:43485] perf: 1 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 189.3 ms, runtime work 11994 us avg, 11994 us max | so far 5 s drawing, 21 stalls, 9 over 50 ms, longest 389.5 ms, work max 13289 us
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
2026-12-26 01:33:26.646 UEHorsePoker[14336:43485] perf: touch on android.widget.FrameLayout, which took it
I/lx: input: the app's native code read its first touch (352, 912)
D/UE: ***** RequestedContentScaleFactor different 1.000000 != 1.000000, not using res cache (1)
D/UE: ***** RequestedMobileResX different 0 != 0, not using res cache (1)
D/UE: ***** RequestedMobileResY different 0 != 0, not using res cache (1)
D/UE: ***** Window different, not using res cache (1)
D/UE: ***** WindowDPI is 0, not using res cache (1)
D/UE: ***** SceneMaxDesiredPixelCount is 0, not using res cache (1)
D/UE: ***** SceneMinDPI is 0, not using res cache (1)
D/UE: ***** WindowWidth is -1, not using res cache (1)
D/UE: [2026.12.26-01.33.26:655][714]LogAndroid: Mobile HDR: no
D/UE: [2026.12.26-01.33.26:656][714]LogAndroidWindowUtils: Setting Width=736 and Height=1280 (requested scale = 1.000000)
D/UE: [2026.12.26-01.33.26:656][714]LogAndroid: ***** Cached WindowRect 736, 1280 (1)
2026-12-26 01:33:26.948 UEHorsePoker[14336:43485] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
2026-12-26 01:33:55.159 UEHorsePoker[14336:43485] perf: touch on android.widget.FrameLayout, which took it
2026-12-26 01:33:55.467 UEHorsePoker[14336:43485] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
## app's system log (last lines, full in sim-applog.log)

Tap to dismiss.)
2026-12-26 01:33:08.232 Df UEHorsePoker[14336:a9dd] perf: 1 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 189.3 ms, runtime work 11994 us avg, 11994 us max | so far 5 s drawing, 21 stalls, 9 over 50 ms, longest 389.5 ms, work max 13289 us
2026-12-26 01:33:08.533 Df UEHorsePoker[14336:a9dd] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d28000; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-26 01:33:26.305 Df UEHorsePoker[14336:a9dd] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.duckyisc00l.uehorsepoker-default
2026-12-26 01:33:26.311 Df UEHorsePoker[14336:a9dd] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d28000; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-26 01:33:26.311 Df UEHorsePoker[14336:a9dd] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-26 01:33:26.311 Df UEHorsePoker[14336:a9dd] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x11a90bb20>; contextId: 0x11E99DAF
2026-12-26 01:33:26.318 Df UEHorsePoker[14336:a9dd] perf: touch on android.widget.FrameLayout, which took it
2026-12-26 01:33:26.318 Df UEHorsePoker[14336:a9dd] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d28000; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-26 01:33:26.319 Df UEHorsePoker[14336:a9dd] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-26 01:33:26.319 Df UEHorsePoker[14336:a9dd] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x11a90bb20>; contextId: 0x11E99DAF
2026-12-26 01:33:26.324 Df UEHorsePoker[14336:a9dd] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d28000; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-26 01:33:26.621 Df UEHorsePoker[14336:a9dd] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-26 01:33:54.808 Df UEHorsePoker[14336:a9dd] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.duckyisc00l.uehorsepoker-default
2026-12-26 01:33:54.810 Df UEHorsePoker[14336:a9dd] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d28000; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-26 01:33:54.811 Df UEHorsePoker[14336:a9dd] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-26 01:33:54.811 Df UEHorsePoker[14336:a9dd] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x11a90bb20>; contextId: 0x11E99DAF
2026-12-26 01:33:54.816 Df UEHorsePoker[14336:a9dd] perf: touch on android.widget.FrameLayout, which took it
2026-12-26 01:33:54.821 Df UEHorsePoker[14336:a9dd] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d28000; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-26 01:33:54.821 Df UEHorsePoker[14336:a9dd] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-26 01:33:54.822 Df UEHorsePoker[14336:a9dd] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x11a90bb20>; contextId: 0x11E99DAF
2026-12-26 01:33:54.829 Df UEHorsePoker[14336:a9dd] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x600003d28000; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-26 01:33:55.125 Df UEHorsePoker[14336:a9dd] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-26 01:34:03.772 E  UEHorsePoker[14336:b2de] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
## where the time went
+0s start
+0s simulator booted by prep.sh
+12s signed
+12s booted, home screen up
+16s installed
+18s launched
+91s watched 60s
+91s input tool ready
+268s steps done
+332s recording turned into GIF and contact sheet
+338s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.3.0
[+7s] simulator 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F: booting
[+12s] Pillow ready
[+239s] simulator booted
[+258s] frames.swift compiled
[+266s] fps.swift compiled
[+266s] all ready
