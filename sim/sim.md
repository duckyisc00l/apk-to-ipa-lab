SUMMARY: PASS. launched, still running, crash reports 0, steps 2 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.ueuspsamatchl (UEUSPSAMatchL)
simulator: iPhone Duo 76F23A9A-4125-41F1-BB30-303F85A79E46
Mach-O 64-bit executable arm64
com.duckyisc00l.ueuspsamatchl: 10733
launched (try 1)
## input steps
input tool: axe v2.3.0
screen: 667x375 points (steps may give X and Y in points or as 50%)
landscape: the screen was measured sideways already (667x375 points), taps go as they are
area app: 627x355 points at 20,0
tap 50% 57%
tap 60% 40%
after the steps: still running
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:11: perfetto: client_api_factory_standalone.cc:85 Failed to get cmdline.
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
sim-console.log:70: E/PermissionHelper: GVRTransition2DActivity.getActivity() failed. Trying to get GameActivity.   [x4 similar]
sim-console.log:88: W/ConnectionStatusConfig: Dynamic lookup for intent failed for action: com.google.android.gms.games.internal.connect.service.START   [x2 similar]
sim-console.log:97: D/UE: [GameActivity] failed to get bytes from asset java.io.FileNotFoundException: configrules.bin.png   [x4 similar]
sim-console.log:164: V/UE: [NetworkChangedManager] Unable to connect to: https://example.com/   [x2 similar]
sim-console.log:166: droid-gms: Play services API 1 (com.google.android.gms.games.internal.connect.service.START): not available on iPhone, the app's call fails cleanly   [x2 similar]
sim-console.log:175: D/UE: Project file not found: ../../../Shooter3D/Shooter3D.uproject
sim-console.log:612: D/UE: LogInit: Display: Project file not found: ../../../Shooter3D/Shooter3D.uproject
sim-console.log:815: D/UE: LogOnline: OSS: Unable to create OnlineSubsystem instance GOOGLEPLAY
sim-console.log:1266: D/UE: [2026.12.24-23.36.06:017][  0]LogObj: Display: Attempting to load config data for Default__SlateThemeManager before the Class has been constructed/registered/linked (likely during module loading or early startup). This will result in the load silently failing and should be fixed.
... and 80 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: stall 149 ms = app code (taps, posts) 67 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 97 ms (1 views), other 0 ms
perf: flat views 8, turned real: children 1, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 101 ms (background, from main())
perf: first frame 10821 ms after launch, 3359 ms after main()
perf: stall 710 ms = app code (taps, posts) 644 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 65 ms
perf: stall 119 ms = app code (taps, posts) 29 ms (inflating 0 ms, 0 layouts), frame pass 28 ms (measure+layout 0 ms), drawing 8 ms (8 views), other 52 ms
perf: 5 frames, main thread stalls 3 over 16.7 ms, 3 over 50 ms, longest 710.8 ms, runtime work 7242 us avg, 28458 us max | so far 1 s drawing, 3 stalls, 3 over 50 ms, longest 710.8 ms, work max 28458 us
perf: 3 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 26.8 ms, runtime work 26 us avg, 48 us max | so far 2 s drawing, 7 stalls, 3 over 50 ms, longest 710.8 ms, work max 28458 us
perf: warmed 37 view classes in 40 ms (background)
perf: text input warmed in 179 ms
perf: stall 181 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 181 ms
perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
perf: warmed fallback fonts in 830 ms (background), each ms: 167 107 8 15 12 63 0 20 11 17 3 0 2 1 0 2 2 0
perf: flat views 8, turned real: children 1, touches 1, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.6 ms, runtime work 447 us avg, 447 us max | so far 3 s drawing, 13 stalls, 5 over 50 ms, longest 710.8 ms, work max 28458 us
perf: stall 137 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 137 ms
perf: touch on android.widget.FrameLayout, which took it
perf: stall 279 ms = app code (taps, posts) 2 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 5 ms (1 views), other 272 ms
perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
perf: touch on android.widget.FrameLayout, which took it
perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
## last lines of the app's output
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
D/UE: [2026.12.24-23.37.39:197][874]LogAudioMixer: Display: Audio Buffer Underrun (starvation) detected. InstanceID=1
2026-12-24 23:37:43.872 UEUSPSAMatchL[10733:37711] perf: stall 137 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 137 ms
lx: open /proc/self/smaps: No such file or directory
D/UE: [2026.12.24-23.37.50:994][ 97]LogAudioMixer: Display: Audio Buffer Underrun (starvation) detected. InstanceID=1
lx: open /proc/self/smaps: No such file or directory
D/UE: [2026.12.24-23.38.01:341][358]LogAudioMixer: Display: Audio Buffer Underrun (starvation) detected. InstanceID=1
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
I/lx: input: the app's native code read its first touch (923, 346)
2026-12-24 23:39:15.344 UEUSPSAMatchL[10733:37711] perf: touch on android.widget.FrameLayout, which took it
D/UE: ***** RequestedContentScaleFactor different 1.000000 != 1.000000, not using res cache (1)
D/UE: ***** RequestedMobileResX different 0 != 0, not using res cache (1)
D/UE: ***** RequestedMobileResY different 0 != 0, not using res cache (1)
D/UE: ***** Window different, not using res cache (1)
D/UE: ***** WindowDPI is 0, not using res cache (1)
D/UE: ***** SceneMaxDesiredPixelCount is 0, not using res cache (1)
D/UE: ***** SceneMinDPI is 0, not using res cache (1)
D/UE: ***** WindowWidth is -1, not using res cache (1)
D/UE: [2026.12.24-23.39.15:367][853]LogAndroid: Mobile HDR: no
D/UE: [2026.12.24-23.39.15:368][853]LogAndroidWindowUtils: Setting Width=1272 and Height=720 (requested scale = 1.000000)
D/UE: [2026.12.24-23.39.15:369][853]LogAndroid: ***** Cached WindowRect 1272, 720 (1)
2026-12-24 23:39:15.377 UEUSPSAMatchL[10733:37711] perf: stall 279 ms = app code (taps, posts) 2 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 5 ms (1 views), other 272 ms
2026-12-24 23:39:15.670 UEUSPSAMatchL[10733:37711] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
D/UE: [2026.12.24-23.39.17:436][925]LogAudioMixer: Display: Audio Buffer Underrun (starvation) detected. InstanceID=1
2026-12-24 23:39:17.441 UEUSPSAMatchL[10733:37711] perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
2026-12-24 23:39:31.090 UEUSPSAMatchL[10733:37711] perf: touch on android.widget.FrameLayout, which took it
2026-12-24 23:39:31.395 UEUSPSAMatchL[10733:37711] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
lx: open /proc/self/smaps: No such file or directory
## app's system log (last lines, full in sim-applog.log)
2026-12-24 23:37:44.304 Df UEUSPSAMatchL[10733:934f] [com.apple.GenerativeModels:availability] <compose failure [shared UUID]>
2026-12-24 23:39:15.091 Df UEUSPSAMatchL[10733:934f] [com.apple.UIKit:EventBus] <compose failure [shared UUID]>
2026-12-24 23:39:15.228 Df UEUSPSAMatchL[10733:934f] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:39:15.232 Df UEUSPSAMatchL[10733:934f] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:39:15.232 Df UEUSPSAMatchL[10733:934f] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:39:15.344 Df UEUSPSAMatchL[10733:934f] perf: touch on android.widget.FrameLayout, which took it
2026-12-24 23:39:15.351 Df UEUSPSAMatchL[10733:934f] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:39:15.352 Df UEUSPSAMatchL[10733:934f] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:39:15.352 Df UEUSPSAMatchL[10733:934f] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:39:15.377 Df UEUSPSAMatchL[10733:934f] perf: stall 279 ms = app code (taps, posts) 2 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 5 ms (1 views), other 272 ms
2026-12-24 23:39:15.380 Df UEUSPSAMatchL[10733:934f] [com.apple.UIKit:KeyboardFocusAssistant] <compose failure [shared UUID]>
2026-12-24 23:39:15.402 Df UEUSPSAMatchL[10733:934f] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:39:15.670 Df UEUSPSAMatchL[10733:934f] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-24 23:39:16.881 E  UEUSPSAMatchL[10733:942e] [com.apple.coreaudio:AMCP] <compose failure [shared UUID]>
2026-12-24 23:39:17.441 Df UEUSPSAMatchL[10733:934f] perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
2026-12-24 23:39:31.086 Df UEUSPSAMatchL[10733:934f] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:39:31.086 Df UEUSPSAMatchL[10733:934f] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:39:31.087 Df UEUSPSAMatchL[10733:934f] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:39:31.090 Df UEUSPSAMatchL[10733:934f] perf: touch on android.widget.FrameLayout, which took it
2026-12-24 23:39:31.091 Df UEUSPSAMatchL[10733:934f] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:39:31.091 Df UEUSPSAMatchL[10733:934f] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:39:31.091 Df UEUSPSAMatchL[10733:934f] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:39:31.106 Df UEUSPSAMatchL[10733:934f] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:39:31.187 Df UEUSPSAMatchL[10733:934f] [com.apple.UIKit:KeyboardFocusAssistant] <compose failure [shared UUID]>
2026-12-24 23:39:31.395 Df UEUSPSAMatchL[10733:934f] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
## where the time went
+0s start
+1s simulator booted by prep.sh
+4s signed
+5s booted, home screen up
+8s installed
+10s launched
+69s watched 45s
+69s input tool ready
+233s steps done
+240s recording turned into GIF and contact sheet
+245s logs read, done
### prep.sh (background, from job start)
[+5s] AXe ready: v2.3.0
[+7s] simulator 76F23A9A-4125-41F1-BB30-303F85A79E46: booting
[+311s] frames.swift compile failed (run.sh uses 'swift' instead)
[+313s] Pillow install failed
[+359s] simulator booted
[+449s] fps.swift compiled
[+449s] all ready
