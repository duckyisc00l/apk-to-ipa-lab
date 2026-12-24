SUMMARY: PASS. launched, still running, crash reports 0, steps 3 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.uehorsepokerl (UEHorsePokerL)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.uehorsepokerl: 20092
launched (try 1)
## input steps
input tool: axe v2.3.0
screen: 402x874 points (steps may give X and Y in points or as 50%)
area app: 402x778 points at 0,62
shot 0-start
tap 47% 66.5%
shot 1-checked
tap 47% 70.5%
shot 2-checked-again
tap 71% 70.5%
shot 3-bet
after the steps: still running
fps: no motion seen (361 frames decoded)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:10: perfetto: client_api_factory_standalone.cc:85 Failed to get cmdline.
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
sim-console.log:53: W/ConnectionStatusConfig: Dynamic lookup for intent failed for action: com.google.android.gms.games.internal.connect.service.START   [x2 similar]
sim-console.log:72: V/UE: [NetworkChangedManager] Unable to connect to: https://example.com/   [x2 similar]
sim-console.log:74: E/PermissionHelper: GVRTransition2DActivity.getActivity() failed. Trying to get GameActivity.   [x4 similar]
sim-console.log:98: D/UE: [GameActivity] failed to get bytes from asset java.io.FileNotFoundException: configrules.bin.png   [x4 similar]
sim-console.log:156: objc[20092]: Class UIAccessibilityLoaderWebShared is implemented in both /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.CsY7b8/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x144620310) and /private/var/run/com.apple.security.crypte
sim-console.log:162: droid-gms: Play services API 1 (com.google.android.gms.games.internal.connect.service.START): not available on iPhone, the app's call fails cleanly   [x2 similar]
sim-console.log:174: D/UE: Project file not found: ../../../CardGame/CardGame.uproject
sim-console.log:612: D/UE: LogInit: Display: Project file not found: ../../../CardGame/CardGame.uproject
sim-console.log:816: D/UE: LogOnline: OSS: Unable to create OnlineSubsystem instance GOOGLEPLAY
... and 77 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: stall 228 ms = app code (taps, posts) 60 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 29 ms (1 views), other 137 ms
perf: flat views 8, turned real: children 1, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 8377 ms after launch, 1696 ms after main()
perf: stall 246 ms = app code (taps, posts) 214 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 3 ms (7 views), other 29 ms
perf: warmed the main font in 57 ms (background, from main())
perf: stall 211 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 211 ms
perf: 13 frames, main thread stalls 6 over 16.7 ms, 3 over 50 ms, longest 246.6 ms, runtime work 1639 us avg, 19051 us max | so far 1 s drawing, 6 stalls, 3 over 50 ms, longest 246.6 ms, work max 19051 us
perf: stall 130 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 130 ms
perf: text input warmed in 119 ms
perf: stall 122 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 122 ms
perf: warmed fallback fonts in 659 ms (background), each ms: 93 68 15 9 4 22 0 8 7 8 2 1 2 0 0 0 2 0
perf: flat views 8, turned real: children 1, touches 1, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 131 us avg, 131 us max | so far 2 s drawing, 10 stalls, 5 over 50 ms, longest 246.6 ms, work max 19051 us
perf: warmed 37 view classes in 6798 ms (background)
perf: touch on android.widget.FrameLayout, which took it
perf: stall 63 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 63 ms
perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
perf: touch on android.widget.FrameLayout, which took it
perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
perf: touch on android.widget.FrameLayout, which took it
perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
## last lines of the app's output
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
D/UE: [2026.12.24-23.40.16:913][262]LogAudioMixer: Display: Audio Buffer Underrun (starvation) detected. InstanceID=1
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
D/UE: [2026.12.24-23.40.34:023][206]LogAudioMixer: Display: Audio Buffer Underrun (starvation) detected. InstanceID=1
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
D/UE: [2026.12.24-23.41.49:927][203]LogAudioMixer: Display: Audio Buffer Underrun (starvation) detected. InstanceID=1
2026-12-24 23:41:56.819 UEHorsePokerL[20092:67492] perf: touch on android.widget.FrameLayout, which took it
I/lx: input: the app's native code read its first touch (564, 1551)
D/UE: ***** RequestedContentScaleFactor different 1.000000 != 1.000000, not using res cache (1)
D/UE: ***** RequestedMobileResX different 0 != 0, not using res cache (1)
D/UE: ***** RequestedMobileResY different 0 != 0, not using res cache (1)
D/UE: ***** Window different, not using res cache (1)
D/UE: ***** WindowDPI is 0, not using res cache (1)
D/UE: ***** SceneMaxDesiredPixelCount is 0, not using res cache (1)
D/UE: ***** SceneMinDPI is 0, not using res cache (1)
D/UE: ***** WindowWidth is -1, not using res cache (1)
D/UE: [2026.12.24-23.41.56:823][554]LogAndroid: Mobile HDR: no
D/UE: [2026.12.24-23.41.56:825][554]LogAndroidWindowUtils: Setting Width=656 and Height=1280 (requested scale = 1.000000)
D/UE: [2026.12.24-23.41.56:825][554]LogAndroid: ***** Cached WindowRect 656, 1280 (1)
2026-12-24 23:41:56.826 UEHorsePokerL[20092:67492] perf: stall 63 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 63 ms
2026-12-24 23:41:57.126 UEHorsePokerL[20092:67492] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
lx: open /proc/self/smaps: No such file or directory
D/UE: [2026.12.24-23.42.05:927][ 92]LogAudioMixer: Display: Audio Buffer Underrun (starvation) detected. InstanceID=1
lx: open /proc/self/smaps: No such file or directory
2026-12-24 23:42:11.283 UEHorsePokerL[20092:67492] perf: touch on android.widget.FrameLayout, which took it
2026-12-24 23:42:11.590 UEHorsePokerL[20092:67492] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
lx: open /proc/self/smaps: No such file or directory
2026-12-24 23:42:26.558 UEHorsePokerL[20092:67492] perf: touch on android.widget.FrameLayout, which took it
2026-12-24 23:42:26.881 UEHorsePokerL[20092:67492] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
## app's system log (last lines, full in sim-applog.log)
2026-12-24 23:41:56.820 Df UEHorsePokerL[20092:107a4] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:41:56.826 Df UEHorsePokerL[20092:107a4] perf: stall 63 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 63 ms
2026-12-24 23:41:56.847 Df UEHorsePokerL[20092:107a4] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:41:56.886 Df UEHorsePokerL[20092:107a4] [com.apple.UIKit:KeyboardFocusAssistant] <compose failure [shared UUID]>
2026-12-24 23:41:57.125 Df UEHorsePokerL[20092:107a4] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-24 23:42:11.282 Df UEHorsePokerL[20092:107a4] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:42:11.282 Df UEHorsePokerL[20092:107a4] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:42:11.282 Df UEHorsePokerL[20092:107a4] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:42:11.283 Df UEHorsePokerL[20092:107a4] perf: touch on android.widget.FrameLayout, which took it
2026-12-24 23:42:11.288 Df UEHorsePokerL[20092:107a4] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:42:11.288 Df UEHorsePokerL[20092:107a4] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:42:11.288 Df UEHorsePokerL[20092:107a4] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:42:11.305 Df UEHorsePokerL[20092:107a4] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:42:11.383 Df UEHorsePokerL[20092:107a4] [com.apple.UIKit:KeyboardFocusAssistant] <compose failure [shared UUID]>
2026-12-24 23:42:11.590 Df UEHorsePokerL[20092:107a4] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-24 23:42:26.557 Df UEHorsePokerL[20092:107a4] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:42:26.558 Df UEHorsePokerL[20092:107a4] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:42:26.558 Df UEHorsePokerL[20092:107a4] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:42:26.558 Df UEHorsePokerL[20092:107a4] perf: touch on android.widget.FrameLayout, which took it
2026-12-24 23:42:26.580 Df UEHorsePokerL[20092:107a4] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:42:26.580 Df UEHorsePokerL[20092:107a4] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:42:26.580 Df UEHorsePokerL[20092:107a4] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:42:26.588 Df UEHorsePokerL[20092:107a4] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-24 23:42:26.658 Df UEHorsePokerL[20092:107a4] [com.apple.UIKit:KeyboardFocusAssistant] <compose failure [shared UUID]>
2026-12-24 23:42:26.881 Df UEHorsePokerL[20092:107a4] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
## where the time went
+0s start
+0s simulator booted by prep.sh
+6s signed
+6s booted, home screen up
+9s installed
+12s launched
+134s watched 45s
+135s input tool ready
+255s steps done
+316s recording turned into GIF and contact sheet
+323s logs read, done
### prep.sh (background, from job start)
[+5s] AXe ready: v2.3.0
[+7s] simulator 76F23A9A-4125-41F1-BB30-303F85A79E46: booting
[+309s] frames.swift compile failed (run.sh uses 'swift' instead)
[+311s] Pillow install failed
[+345s] simulator booted
[+370s] fps.swift compiled
[+370s] all ready
