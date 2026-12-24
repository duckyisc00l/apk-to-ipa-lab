SUMMARY: PASS. launched, still running, crash reports 0, steps 3 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.uehorsepokerl (UEHorsePokerL)
simulator: iPhone Duo 76F23A9A-4125-41F1-BB30-303F85A79E46
Mach-O 64-bit executable arm64
com.duckyisc00l.uehorsepokerl: 4140
launched (try 1)
## input steps
input tool: axe v2.3.0
screen: 0x0 points (steps may give X and Y in points or as 50%)
area app: 375x631 points at 0,16
tap 47% 66.5% (try 4)
tap 47% 70.5%
tap 71% 70.5%
after the steps: still running
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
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
sim-console.log:69: E/PermissionHelper: GVRTransition2DActivity.getActivity() failed. Trying to get GameActivity.   [x4 similar]
sim-console.log:87: W/ConnectionStatusConfig: Dynamic lookup for intent failed for action: com.google.android.gms.games.internal.connect.service.START   [x2 similar]
sim-console.log:96: D/UE: [GameActivity] failed to get bytes from asset java.io.FileNotFoundException: configrules.bin.png   [x4 similar]
sim-console.log:164: V/UE: [NetworkChangedManager] Unable to connect to: https://example.com/   [x2 similar]
sim-console.log:167: droid-gms: Play services API 1 (com.google.android.gms.games.internal.connect.service.START): not available on iPhone, the app's call fails cleanly   [x2 similar]
sim-console.log:173: D/UE: Project file not found: ../../../CardGame/CardGame.uproject
sim-console.log:610: D/UE: LogInit: Display: Project file not found: ../../../CardGame/CardGame.uproject
sim-console.log:816: D/UE: LogOnline: OSS: Unable to create OnlineSubsystem instance GOOGLEPLAY
sim-console.log:1266: D/UE: [2026.12.24-23.28.51:712][  0]LogObj: Display: Attempting to load config data for Default__SlateThemeManager before the Class has been constructed/registered/linked (likely during module loading or early startup). This will result in the load silently failing and should be fixed.
... and 81 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: stall 54 ms = app code (taps, posts) 14 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 42 ms (1 views), other 0 ms
perf: flat views 8, turned real: children 1, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 8739 ms after launch, 2862 ms after main()
perf: stall 479 ms = app code (taps, posts) 474 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 5 ms
perf: warmed the main font in 125 ms (background, from main())
perf: 13 frames, main thread stalls 6 over 16.7 ms, 2 over 50 ms, longest 479.1 ms, runtime work 2427 us avg, 28411 us max | so far 1 s drawing, 6 stalls, 2 over 50 ms, longest 479.1 ms, work max 28411 us
perf: warmed 37 view classes in 5 ms (background)
perf: text input warmed in 84 ms
perf: stall 89 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 89 ms
perf: warmed fallback fonts in 863 ms (background), each ms: 179 123 30 3 14 49 0 16 14 15 1 4 2 0 1 1 1 0
perf: flat views 8, turned real: children 1, touches 1, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 1 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.0 ms, runtime work 716 us avg, 716 us max | so far 2 s drawing, 9 stalls, 3 over 50 ms, longest 479.1 ms, work max 28411 us
perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
perf: stall 168 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 168 ms
perf: stall 952 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 952 ms
perf: main thread busy 853 ms, at: UIApplication.main < UIApplication.main:437 < Main.main
perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
perf: touch on android.widget.FrameLayout, which took it
perf: stall 145 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 12 ms (1 views), other 132 ms
perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
perf: touch on android.widget.FrameLayout, which took it
perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
perf: touch on android.widget.FrameLayout, which took it
perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
## last lines of the app's output
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
D/UE: [2026.12.24-23.31.27:224][214]LogAudioMixer: Display: Audio Buffer Underrun (starvation) detected. InstanceID=1
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
D/UE: [2026.12.24-23.31.46:817][897]LogAudioMixer: Display: Audio Buffer Underrun (starvation) detected. InstanceID=1
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
D/UE: [2026.12.24-23.32.05:798][452]LogAudioMixer: Display: Audio Buffer Underrun (starvation) detected. InstanceID=1
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
2026-12-24 23:32:23.593 UEHorsePokerL[4140:18485] perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
D/UE: [2026.12.24-23.32.26:364][148]LogAudioMixer: Display: Audio Buffer Underrun (starvation) detected. InstanceID=1
lx: open /proc/self/smaps: No such file or directory
D/UE: [2026.12.24-23.32.37:924][424]LogAudioMixer: Display: Audio Buffer Underrun (starvation) detected. InstanceID=1
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
D/UE: [2026.12.24-23.32.54:308][886]LogAudioMixer: Display: Audio Buffer Underrun (starvation) detected. InstanceID=1
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
I/lx: input: the app's native code read its first touch (519, 1236)
2026-12-24 23:33:16.374 UEHorsePokerL[4140:18485] perf: touch on android.widget.FrameLayout, which took it
D/UE: ***** RequestedContentScaleFactor different 1.000000 != 1.000000, not using res cache (1)
D/UE: ***** RequestedMobileResX different 0 != 0, not using res cache (1)
D/UE: ***** RequestedMobileResY different 0 != 0, not using res cache (1)
D/UE: ***** Window different, not using res cache (1)
D/UE: ***** WindowDPI is 0, not using res cache (1)
D/UE: ***** SceneMaxDesiredPixelCount is 0, not using res cache (1)
D/UE: ***** SceneMinDPI is 0, not using res cache (1)
2026-12-24 23:33:16.389 UEHorsePokerL[4140:18485] perf: stall 145 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 12 ms (1 views), other 132 ms
D/UE: ***** WindowWidth is -1, not using res cache (1)
D/UE: [2026.12.24-23.33.16:390][826]LogAndroid: Mobile HDR: no
D/UE: [2026.12.24-23.33.16:399][826]LogAndroidWindowUtils: Setting Width=752 and Height=1280 (requested scale = 1.000000)
D/UE: [2026.12.24-23.33.16:400][826]LogAndroid: ***** Cached WindowRect 752, 1280 (1)
2026-12-24 23:33:16.752 UEHorsePokerL[4140:18485] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-24 23:33:35.899 UEHorsePokerL[4140:18485] perf: touch on android.widget.FrameLayout, which took it
2026-12-24 23:33:36.208 UEHorsePokerL[4140:18485] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-24 23:33:50.395 UEHorsePokerL[4140:18485] perf: touch on android.widget.FrameLayout, which took it
2026-12-24 23:33:50.700 UEHorsePokerL[4140:18485] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
## app's system log (last lines, full in sim-applog.log)
2026-12-24 23:33:16.433 Df UEHorsePokerL[4140:4835] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:33:16.433 Df UEHorsePokerL[4140:4835] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:33:16.433 Df UEHorsePokerL[4140:4835] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:33:16.677 Df UEHorsePokerL[4140:4835] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:33:16.751 Df UEHorsePokerL[4140:4835] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-24 23:33:35.894 Df UEHorsePokerL[4140:4835] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:33:35.895 Df UEHorsePokerL[4140:4835] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:33:35.895 Df UEHorsePokerL[4140:4835] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:33:35.898 Df UEHorsePokerL[4140:4835] perf: touch on android.widget.FrameLayout, which took it
2026-12-24 23:33:35.904 Df UEHorsePokerL[4140:4835] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:33:35.904 Df UEHorsePokerL[4140:4835] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:33:35.904 Df UEHorsePokerL[4140:4835] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:33:35.928 Df UEHorsePokerL[4140:4835] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:33:35.995 Df UEHorsePokerL[4140:4835] [com.apple.UIKit:KeyboardFocusAssistant] <compose failure [shared UUID]>
2026-12-24 23:33:36.207 Df UEHorsePokerL[4140:4835] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-24 23:33:50.392 Df UEHorsePokerL[4140:4835] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:33:50.392 Df UEHorsePokerL[4140:4835] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:33:50.393 Df UEHorsePokerL[4140:4835] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:33:50.395 Df UEHorsePokerL[4140:4835] perf: touch on android.widget.FrameLayout, which took it
2026-12-24 23:33:50.396 Df UEHorsePokerL[4140:4835] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:33:50.396 Df UEHorsePokerL[4140:4835] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:33:50.396 Df UEHorsePokerL[4140:4835] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:33:50.422 Df UEHorsePokerL[4140:4835] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:33:50.494 Df UEHorsePokerL[4140:4835] [com.apple.UIKit:KeyboardFocusAssistant] <compose failure [shared UUID]>
2026-12-24 23:33:50.700 Df UEHorsePokerL[4140:4835] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
## where the time went
+0s start
+0s simulator booted by prep.sh
+6s signed
+13s booted, home screen up
+35s installed
+37s launched
+121s watched 45s
+121s input tool ready
+356s steps done
+361s recording turned into GIF and contact sheet
+369s logs read, done
### prep.sh (background, from job start)
[+5s] AXe ready: v2.3.0
[+7s] simulator 76F23A9A-4125-41F1-BB30-303F85A79E46: booting
[+311s] frames.swift compile failed (run.sh uses 'swift' instead)
[+313s] Pillow install failed
[+359s] simulator booted
[+449s] fps.swift compiled
[+449s] all ready
