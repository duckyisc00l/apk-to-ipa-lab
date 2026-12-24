SUMMARY: PASS. launched, still running, crash reports 0, steps 2 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.ueuspsamatchl (UEUSPSAMatchL)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.ueuspsamatchl: 9401
launched (try 1)
## input steps
input tool: axe v2.3.0
screen: 874x402 points (steps may give X and Y in points or as 50%)
landscape: the screen was measured sideways already (874x402 points), taps go as they are
area app: 750x382 points at 62,0
shot 0-start
tap 50% 57%
shot 1-started
tap 60% 40%
shot 2-fired
after the steps: still running
fps: no motion seen (378 frames decoded)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:3: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:4: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:8: perfetto: client_api_factory_standalone.cc:85 Failed to get cmdline.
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
sim-console.log:71: W/ConnectionStatusConfig: Dynamic lookup for intent failed for action: com.google.android.gms.games.internal.connect.service.START   [x2 similar]
sim-console.log:72: E/PermissionHelper: GVRTransition2DActivity.getActivity() failed. Trying to get GameActivity.   [x4 similar]
sim-console.log:96: V/UE: [NetworkChangedManager] Unable to connect to: https://example.com/   [x2 similar]
sim-console.log:99: D/UE: [GameActivity] failed to get bytes from asset java.io.FileNotFoundException: configrules.bin.png   [x4 similar]
sim-console.log:167: droid-gms: Play services API 1 (com.google.android.gms.games.internal.connect.service.START): not available on iPhone, the app's call fails cleanly   [x2 similar]
sim-console.log:174: D/UE: Project file not found: ../../../Shooter3D/Shooter3D.uproject
sim-console.log:612: D/UE: LogInit: Display: Project file not found: ../../../Shooter3D/Shooter3D.uproject
sim-console.log:815: D/UE: LogOnline: OSS: Unable to create OnlineSubsystem instance GOOGLEPLAY
sim-console.log:1265: D/UE: [2026.12.24-23.28.15:173][  0]LogObj: Display: Attempting to load config data for Default__SlateThemeManager before the Class has been constructed/registered/linked (likely during module loading or early startup). This will result in the load silently failing and should be fixed.
... and 80 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: stall 66 ms = app code (taps, posts) 17 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 59 ms (1 views), other 0 ms
perf: flat views 8, turned real: children 1, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 127 ms (background, from main())
perf: first frame 9023 ms after launch, 2489 ms after main()
perf: stall 443 ms = app code (taps, posts) 389 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 6 ms (8 views), other 46 ms
perf: 12 frames, main thread stalls 3 over 16.7 ms, 2 over 50 ms, longest 443.4 ms, runtime work 2039 us avg, 21405 us max | so far 1 s drawing, 3 stalls, 2 over 50 ms, longest 443.4 ms, work max 21405 us
perf: warmed 37 view classes in 2 ms (background)
perf: text input warmed in 91 ms
perf: stall 93 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 93 ms
perf: warmed fallback fonts in 889 ms (background), each ms: 188 123 32 10 4 44 3 1 14 31 2 16 2 0 1 1 0 8
perf: flat views 8, turned real: children 1, touches 1, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.4 ms, runtime work 212 us avg, 212 us max | so far 2 s drawing, 4 stalls, 3 over 50 ms, longest 443.4 ms, work max 21405 us
perf: stall 789 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 789 ms
perf: stall 98 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 98 ms
perf: stall 155 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 155 ms
perf: stall 79 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 79 ms
perf: touch on android.widget.FrameLayout, which took it
perf: stall 112 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 112 ms
perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
perf: touch on android.widget.FrameLayout, which took it
perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
## last lines of the app's output
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
D/UE: [2026.12.24-23.30.48:509][ 44]LogAudioMixer: Display: Audio Buffer Underrun (starvation) detected. InstanceID=1
2026-12-24 23:30:49.280 UEUSPSAMatchL[9401:37443] perf: stall 789 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 789 ms
2026-12-24 23:30:49.969 UEUSPSAMatchL[9401:37443] perf: stall 98 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 98 ms
objc[9401]: Class UIAccessibilityLoaderWebShared is implemented in both /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.CsY7b8/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x15e338310) and /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.CsY7b8/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebKit.axbundle/WebKit (0x15d6a0398). This may cause spurious casting failures and mysterious crashes. One of the duplicates must be removed or renamed.
lx: open /proc/self/smaps: No such file or directory
2026-12-24 23:30:55.234 UEUSPSAMatchL[9401:37443] perf: stall 155 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 155 ms
2026-12-24 23:30:55.673 UEUSPSAMatchL[9401:37443] perf: stall 79 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 79 ms
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
D/UE: [2026.12.24-23.32.55:058][991]LogAudioMixer: Display: Audio Buffer Underrun (starvation) detected. InstanceID=1
2026-12-24 23:33:05.451 UEUSPSAMatchL[9401:37443] perf: touch on android.widget.FrameLayout, which took it
2026-12-24 23:33:05.453 UEUSPSAMatchL[9401:37443] perf: stall 112 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 112 ms
I/lx: input: the app's native code read its first touch (1125, 651)
D/UE: ***** RequestedContentScaleFactor different 1.000000 != 1.000000, not using res cache (1)
D/UE: ***** RequestedMobileResX different 0 != 0, not using res cache (1)
D/UE: ***** RequestedMobileResY different 0 != 0, not using res cache (1)
D/UE: ***** Window different, not using res cache (1)
D/UE: ***** WindowDPI is 0, not using res cache (1)
D/UE: ***** SceneMaxDesiredPixelCount is 0, not using res cache (1)
D/UE: ***** SceneMinDPI is 0, not using res cache (1)
D/UE: ***** WindowWidth is -1, not using res cache (1)
D/UE: [2026.12.24-23.33.05:456][423]LogAndroid: Mobile HDR: no
D/UE: [2026.12.24-23.33.05:459][423]LogAndroidWindowUtils: Setting Width=1408 and Height=720 (requested scale = 1.000000)
D/UE: [2026.12.24-23.33.05:463][423]LogAndroid: ***** Cached WindowRect 1408, 720 (1)
2026-12-24 23:33:05.772 UEUSPSAMatchL[9401:37443] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
D/UE: [2026.12.24-23.33.50:779][369]LogWorldCollision: ResetAsyncTrace has exceeded budget [Time:0.001778 (s) Budget: 0.001500 (s) Over: 0.000278] - Dumping Trace Delegates
2026-12-24 23:34:02.786 UEUSPSAMatchL[9401:37443] perf: touch on android.widget.FrameLayout, which took it
2026-12-24 23:34:03.089 UEUSPSAMatchL[9401:37443] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
## app's system log (last lines, full in sim-applog.log)
2026-12-24 23:30:55.673 Df UEUSPSAMatchL[9401:9243] perf: stall 79 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 79 ms
2026-12-24 23:33:05.039 E  UEUSPSAMatchL[9401:96bd] [com.apple.coreaudio:AMCP] <compose failure [shared UUID]>
2026-12-24 23:33:05.339 Df UEUSPSAMatchL[9401:9243] [com.apple.UIKit:EventBus] <compose failure [shared UUID]>
2026-12-24 23:33:05.383 Df UEUSPSAMatchL[9401:9243] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:33:05.401 Df UEUSPSAMatchL[9401:9243] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:33:05.401 Df UEUSPSAMatchL[9401:9243] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:33:05.451 Df UEUSPSAMatchL[9401:9243] perf: touch on android.widget.FrameLayout, which took it
2026-12-24 23:33:05.452 Df UEUSPSAMatchL[9401:9243] perf: stall 112 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 112 ms
2026-12-24 23:33:05.456 Df UEUSPSAMatchL[9401:9243] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:33:05.456 Df UEUSPSAMatchL[9401:9243] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:33:05.456 Df UEUSPSAMatchL[9401:9243] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:33:05.482 Df UEUSPSAMatchL[9401:9243] [com.apple.UIKit:KeyboardFocusAssistant] <compose failure [shared UUID]>
2026-12-24 23:33:05.628 Df UEUSPSAMatchL[9401:9243] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:33:05.772 Df UEUSPSAMatchL[9401:9243] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-24 23:33:31.472 E  UEUSPSAMatchL[9401:9289] [com.apple.coreaudio:AMCP] <compose failure [shared UUID]>
2026-12-24 23:34:02.782 Df UEUSPSAMatchL[9401:9243] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:34:02.783 Df UEUSPSAMatchL[9401:9243] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:34:02.783 Df UEUSPSAMatchL[9401:9243] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:34:02.786 Df UEUSPSAMatchL[9401:9243] perf: touch on android.widget.FrameLayout, which took it
2026-12-24 23:34:02.787 Df UEUSPSAMatchL[9401:9243] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:34:02.787 Df UEUSPSAMatchL[9401:9243] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:34:02.787 Df UEUSPSAMatchL[9401:9243] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:34:02.794 Df UEUSPSAMatchL[9401:9243] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:34:02.883 Df UEUSPSAMatchL[9401:9243] [com.apple.UIKit:KeyboardFocusAssistant] <compose failure [shared UUID]>
2026-12-24 23:34:03.089 Df UEUSPSAMatchL[9401:9243] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
## where the time went
+0s start
+0s simulator booted by prep.sh
+8s signed
+8s booted, home screen up
+25s installed
+28s launched
+176s watched 45s
+177s input tool ready
+401s steps done
+579s recording turned into GIF and contact sheet
+620s logs read, done
### prep.sh (background, from job start)
[+5s] AXe ready: v2.3.0
[+7s] simulator 76F23A9A-4125-41F1-BB30-303F85A79E46: booting
[+309s] frames.swift compile failed (run.sh uses 'swift' instead)
[+311s] Pillow install failed
[+345s] simulator booted
[+370s] fps.swift compiled
[+370s] all ready
