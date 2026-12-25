SUMMARY: PASS. launched, still running, crash reports 0, steps 3 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.ueuspsamatcht (UEUSPSAMatchT)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.ueuspsamatcht: 6105
launched (try 1)
## input steps
input tool: axe v2.3.0
screen: 402x874 points (steps may give X and Y in points or as 50%)
landscape: 874x402 points on the sideways game (turned to upright points for taps)
area app: 750x382 points at 62,0
shot 0-start
tap 50% 57% FAILED: Error: The point is outside the 874x402 screen. No input was sent.
  (the screen is now 874x402 points: taps from here on go that way)
tap 50% 57% (try 3)
shot 1-started
tap 60% 40%
shot 2-fired
two 13% 73% and 87% 73% 9s (took over 60 s: may have gone through)
after the steps: still running
fps: no motion seen (376 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:4: perfetto: client_api_factory_standalone.cc:85 Failed to get cmdline.
sim-console.log:9: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:10: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:17: lx-jni: Java exception seen by native code: java.lang.ClassNotFoundException: com.epicgames.unreal.GooglePlayGamesWrapper
sim-console.log:18: lx-jni: Java exception seen by native code: java.lang.ClassNotFoundException: com.epicgames.unreal.GooglePlayStoreHelper
sim-console.log:19: lx-jni: method AndroidThunkJava_IsOculusMobileApplication ()Z: not found
sim-console.log:20: lx-jni: method AndroidThunkJava_ShowAdBanner (Ljava/lang/String;Z)V: not found
sim-console.log:21: lx-jni: method AndroidThunkJava_HideAdBanner ()V: not found
sim-console.log:22: lx-jni: method AndroidThunkJava_CloseAdBanner ()V: not found
sim-console.log:23: lx-jni: method AndroidThunkJava_LoadInterstitialAd (Ljava/lang/String;)V: not found
sim-console.log:24: lx-jni: method AndroidThunkJava_IsInterstitialAdAvailable ()Z: not found
sim-console.log:25: lx-jni: method AndroidThunkJava_IsInterstitialAdRequested ()Z: not found
sim-console.log:26: lx-jni: method AndroidThunkJava_ShowInterstitialAd ()V: not found
sim-console.log:27: lx-jni: method AndroidThunkJava_GetAdvertisingId ()Ljava/lang/String;: not found
sim-console.log:28: D/UE: [JNI] - Failed to determine if app purchasing is enabled!
sim-console.log:29: lx-jni: method AndroidThunkJava_IapBeginPurchase ([Ljava/lang/String;Ljava/lang/String;)Z: not found
sim-console.log:64: E/PermissionHelper: GVRTransition2DActivity.getActivity() failed. Trying to get GameActivity.   [x4 similar]
sim-console.log:89: W/ConnectionStatusConfig: Dynamic lookup for intent failed for action: com.google.android.gms.games.internal.connect.service.START   [x2 similar]
sim-console.log:98: V/UE: [NetworkChangedManager] Unable to connect to: https://example.com/   [x2 similar]
sim-console.log:101: D/UE: [GameActivity] failed to get bytes from asset java.io.FileNotFoundException: configrules.bin.png   [x4 similar]
sim-console.log:167: droid-crash: onItemSelected: java.lang.IncompatibleClassChangeError: Class com.epicgames.unreal.GameActivity$3 does not implement the requested interface android.widget.Adapter   [x2 similar]
sim-console.log:184: droid-gms: Play services API 1 (com.google.android.gms.games.internal.connect.service.START): not available on iPhone, the app's call fails cleanly   [x2 similar]
sim-console.log:194: D/UE: Project file not found: ../../../Shooter3D/Shooter3D.uproject
sim-console.log:631: D/UE: LogInit: Display: Project file not found: ../../../Shooter3D/Shooter3D.uproject
sim-console.log:836: D/UE: LogOnline: OSS: Unable to create OnlineSubsystem instance GOOGLEPLAY
... and 33 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: stall 332 ms = app code (taps, posts) 308 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 52 ms (1 views), other 0 ms
perf: main thread busy 710 ms, at: Object.wait < Object.wait:69 < GameActivity.onCreateBody < GameActivity.onCreate < Activity.performCreate:89 < Droid$11.run:221 < Droid.guard < Droid.create:210 < Droid$10.run:204 < IosBackend.guard:137 < IosBackend$3.run:37 < RunnableAsObjCBlockMarshaler.invoked:6 < UIApplication.main < UIApplication.main:437 < Main.main
perf: flat views 8, turned real: children 1, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 62586 ms after launch, 3857 ms after main()
perf: stall 1258 ms = app code (taps, posts) 1253 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 4 ms
perf: 2 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 1258.2 ms, runtime work 695 us avg, 695 us max | so far 1 s drawing, 2 stalls, 2 over 50 ms, longest 1258.2 ms, work max 695 us
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 737 ms (background, from main())
perf: stall 87 ms = app code (taps, posts) 1 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 75 ms (9 views), other 10 ms
perf: 7 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 87.4 ms, runtime work 6564 us avg, 43501 us max | so far 2 s drawing, 5 stalls, 3 over 50 ms, longest 1258.2 ms, work max 43501 us
perf: text input warmed in 78 ms
perf: stall 84 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 84 ms
perf: warmed 37 view classes in 61 ms (background)
perf: warmed fallback fonts in 2735 ms (background), each ms: 1154 178 11 29 515 19 0 122 20 96 1 2 5 2 1 2 111 0
perf: flat views 8, turned real: children 1, touches 1, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 719 us avg, 719 us max | so far 3 s drawing, 6 stalls, 4 over 50 ms, longest 1258.2 ms, work max 43501 us
perf: stall 54 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 54 ms
perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 55 ms
perf: stall 360 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 360 ms
perf: stall 220 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 220 ms
perf: stall 121 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 121 ms
perf: touch on android.widget.TextView, which has no touch handler
perf: stall 173 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 20 ms (1 views), other 152 ms
perf: tap to frame 16.4 ms (The app hit an error (onItemSelected):
perf: 1 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 173.5 ms, runtime work 4244 us avg, 4244 us max | so far 4 s drawing, 29 stalls, 10 over 50 ms, longest 1258.2 ms, work max 43501 us
perf: touch on android.widget.FrameLayout, which took it
perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
perf: touch on android.widget.FrameLayout, which took it
perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
## last lines of the app's output
D/UE: [2026.12.25-00.27.23:509][388]LogAudioMixer: Display: Audio Buffer Underrun (starvation) detected. InstanceID=1
D/UE: [2026.12.25-00.28.05:587][640]LogAudioMixer: Display: Audio Buffer Underrun (starvation) detected. InstanceID=1
2026-12-25 00:31:48.977 UEUSPSAMatchT[6105:23525] perf: touch on android.widget.TextView, which has no touch handler
2026-12-25 00:31:49.034 UEUSPSAMatchT[6105:23525] perf: stall 173 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 20 ms (1 views), other 152 ms
2026-12-25 00:31:49.056 UEUSPSAMatchT[6105:23525] perf: tap to frame 16.4 ms (The app hit an error (onItemSelected):

java.lang.IncompatibleClassChangeError: Class com.epicgames.unreal.GameActivity$3 does not implement the requested interface android.widget.Adapter
	at android.widget.AbsSpinner$3.run(AbsSpinner.java:712)
	at lab.droid.Droid.guard(Droid.java)
	at android.widget.AbsSpinner.lab$report(AbsSpinner.java:4405)
	at android.widget.AbsSpinner$2.run(AbsSpinner.java:47)
	at lab.droid.Droid.guard(Droid.java)
	at android.view.View$26.run(View.java:1030)
	at lab.droid.ios.IosBackend.guard(IosBackend.java:137)
	at lab.droid.ios.IosBackend$3.run(IosBackend.java:37)
	at org.robovm.objc.RunnableAsObjCBlockMarshaler.invoked(RunnableAsObjCBlockMarshaler.java:6)
	at org.robovm.apple.uikit.UIApplication.main(Native Method)
	at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
	at lab.droid.ios.Main.main(Main.java:0)


Tap to dismiss.)
2026-12-25 00:31:49.653 UEUSPSAMatchT[6105:23525] perf: 1 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 173.5 ms, runtime work 4244 us avg, 4244 us max | so far 4 s drawing, 29 stalls, 10 over 50 ms, longest 1258.2 ms, work max 43501 us
2026-12-25 00:32:14.053 UEUSPSAMatchT[6105:23525] perf: touch on android.widget.FrameLayout, which took it
I/lx: input: the app's native code read its first touch (1350, 456)
D/UE: ***** RequestedContentScaleFactor different 1.000000 != 1.000000, not using res cache (1)
D/UE: ***** RequestedMobileResX different 0 != 0, not using res cache (1)
D/UE: ***** RequestedMobileResY different 0 != 0, not using res cache (1)
D/UE: ***** Window different, not using res cache (1)
D/UE: ***** WindowDPI is 0, not using res cache (1)
D/UE: ***** SceneMaxDesiredPixelCount is 0, not using res cache (1)
D/UE: ***** SceneMinDPI is 0, not using res cache (1)
D/UE: ***** WindowWidth is -1, not using res cache (1)
D/UE: [2026.12.25-00.32.14:072][199]LogAndroid: Mobile HDR: no
D/UE: [2026.12.25-00.32.14:081][199]LogAndroidWindowUtils: Setting Width=1408 and Height=720 (requested scale = 1.000000)
D/UE: [2026.12.25-00.32.14:089][200]LogAndroid: ***** Cached WindowRect 1408, 720 (1)
2026-12-25 00:32:14.356 UEUSPSAMatchT[6105:23525] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-25 00:32:29.626 UEUSPSAMatchT[6105:23525] perf: touch on android.widget.FrameLayout, which took it
D/UE: [2026.12.25-00.32.32:343][277]LogAudioMixer: Display: Audio Buffer Underrun (starvation) detected. InstanceID=1
2026-12-25 00:32:34.954 UEUSPSAMatchT[6105:23525] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
## app's system log (last lines, full in sim-applog.log)


Tap to dismiss.)
2026-12-25 00:31:49.239 Df UEUSPSAMatchT[6105:5be5] perf: 1 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 173.5 ms, runtime work 4244 us avg, 4244 us max | so far 4 s drawing, 29 stalls, 10 over 50 ms, longest 1258.2 ms, work max 43501 us
2026-12-25 00:32:13.617 Df UEUSPSAMatchT[6105:5be5] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.duckyisc00l.ueuspsamatcht-default
2026-12-25 00:32:13.619 Df UEUSPSAMatchT[6105:5be5] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x157e56700; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-25 00:32:13.619 Df UEUSPSAMatchT[6105:5be5] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-25 00:32:13.619 Df UEUSPSAMatchT[6105:5be5] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x11ba64000>; contextId: 0xC5F93106
2026-12-25 00:32:13.626 Df UEUSPSAMatchT[6105:5be5] perf: touch on android.widget.FrameLayout, which took it
2026-12-25 00:32:13.627 Df UEUSPSAMatchT[6105:5be5] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x157e56700; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-25 00:32:13.627 Df UEUSPSAMatchT[6105:5be5] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-25 00:32:13.627 Df UEUSPSAMatchT[6105:5be5] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x11ba64000>; contextId: 0xC5F93106
2026-12-25 00:32:13.630 Df UEUSPSAMatchT[6105:5be5] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x157e56700; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-25 00:32:13.929 Df UEUSPSAMatchT[6105:5be5] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-25 00:32:29.190 Df UEUSPSAMatchT[6105:5be5] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.duckyisc00l.ueuspsamatcht-default
2026-12-25 00:32:29.191 Df UEUSPSAMatchT[6105:5be5] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x157e56700; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-25 00:32:29.191 Df UEUSPSAMatchT[6105:5be5] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-25 00:32:29.191 Df UEUSPSAMatchT[6105:5be5] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x11ba64000>; contextId: 0xC5F93106
2026-12-25 00:32:29.192 Df UEUSPSAMatchT[6105:5be5] perf: touch on android.widget.FrameLayout, which took it
2026-12-25 00:32:29.274 Df UEUSPSAMatchT[6105:5be5] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x157e56700; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-25 00:32:34.215 Df UEUSPSAMatchT[6105:5be5] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x157e56700; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-25 00:32:34.216 Df UEUSPSAMatchT[6105:5be5] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-25 00:32:34.216 Df UEUSPSAMatchT[6105:5be5] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x11ba64000>; contextId: 0xC5F93106
2026-12-25 00:32:34.517 Df UEUSPSAMatchT[6105:5be5] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-25 00:32:39.713 Df UEUSPSAMatchT[6105:5e1e] (libAudioDSP.dylib) cannot migrate AudioUnit assets for current process
## where the time went
+0s start
+58s simulator booted by prep.sh
+100s signed
+100s booted, home screen up
+119s installed
+186s launched
+368s watched 45s
+373s input tool ready
+835s steps done
+917s recording turned into GIF and contact sheet
+921s logs read, done
### prep.sh (background, from job start)
[+3s] AXe ready: v2.3.0
[+8s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+116s] Pillow ready
[+174s] simulator booted
[+267s] frames.swift compiled
[+277s] fps.swift compiled
[+277s] all ready
