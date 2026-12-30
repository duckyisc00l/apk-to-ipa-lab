SUMMARY: FAIL. launched, still running, crash reports 0, steps 1 ok / 1 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.ueuspsamatch (UEUSPSAMatch)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.ueuspsamatch: 3649
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 874x402 points (steps may give X and Y in points or as 50%)
landscape: the screen was measured sideways already (874x402 points), taps go as they are
landscape: AXe takes 874x402 points here, so taps go as they are
area app: 750x382 points at 62,0
shot 0-start
tap 50% 57%
shot 1-started
tap 60% 40% FAILED: Error: Display enumeration timed out
after the steps: still running
fps: no motion seen (380 frames decoded)
## input errors (last lines)
ci/sim/run.sh: line 23:  4705 Alarm clock: 14         perl -e 'alarm shift; exec @ARGV or exit 127' "$s" "$@"
✓ Tap at (437.0, 217.0) completed successfully
Error: Display enumeration timed out
RESULT: still running after 30s
memory over 5 min: 497 MB at the end, peak 690 MB (too short a run to see a trend)
## first distinct errors (app output, then system log)
sim-console.log:3: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:4: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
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
sim-console.log:57: W/ConnectionStatusConfig: Dynamic lookup for intent failed for action: com.google.android.gms.games.internal.connect.service.START   [x2 similar]
sim-console.log:58: V/UE: [NetworkChangedManager] Unable to connect to: https://example.com/   [x2 similar]
sim-console.log:60: droid-gms: Play services API 1 (com.google.android.gms.games.internal.connect.service.START): not available on iPhone, the app's call fails cleanly   [x2 similar]
sim-console.log:78: E/PermissionHelper: GVRTransition2DActivity.getActivity() failed. Trying to get GameActivity.   [x4 similar]
sim-console.log:103: D/UE: [GameActivity] failed to get bytes from asset java.io.FileNotFoundException: configrules.bin.png   [x4 similar]
sim-console.log:187: D/UE: Project file not found: ../../../Shooter3D/Shooter3D.uproject
sim-console.log:626: D/UE: LogInit: Display: Project file not found: ../../../Shooter3D/Shooter3D.uproject
sim-console.log:649: D/UE: EGL_EXT_create_context_robustness EGL_KHR_create_context EGL_KHR_image EGL_KHR_image_base EGL_KHR_get_all_proc_addresses EGL_KHR_fence_sync EGL_KHR_wait_sync EGL_ANGLE_create_context_webgl_compatibility EGL_CHROMIUM_create_context_bind_generates_resource EGL_EXT_pixel_format_float EGL_KHR_surfaceless_context EGL_ANGLE_display_texture_share_group EGL_ANGLE_display_semaphore_share_group EGL_AN
sim-console.log:830: D/UE: LogOnline: OSS: Unable to create OnlineSubsystem instance GOOGLEPLAY
... and 86 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 4 s, process start to main() 5.8 s (loading the program; ps gives whole seconds)
perf: probe on
perf: flat views 8, turned real: children 1, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 140 ms (background, from main())
perf: first frame 13152 ms after launch, 3105 ms after main()
perf: startup (ms after main): app delegate 72, didFinishLaunching 192, native libraries 1905, droid start 2107, Application made 2109, providers 2150, Application.onCreate 2294, window 2310, SplashActivity.onCreate 2891, GameActivity resumed 3079, GameActivity.onCreate 3080, first frame 3105
perf: stall 567 ms = app code (taps, posts) 494 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 96 ms (9 views), other 0 ms
perf: stall 73 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 73 ms
perf: 26 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 567.9 ms, runtime work 52 us avg, 229 us max | so far 1 s drawing, 2 stalls, 2 over 50 ms, longest 567.9 ms, work max 229 us
perf: flat views 8, turned real: children 1, touches 1, fade or turn 0, moving 0, overlap 1, used directly 0
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.0 ms, runtime work 64 us avg, 258 us max | so far 2 s drawing, 2 stalls, 2 over 50 ms, longest 567.9 ms, work max 258 us
perf: warmed 37 view classes in 8 ms (background)
perf: 41 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 36.6 ms, runtime work 826 us avg, 31873 us max | so far 3 s drawing, 3 stalls, 2 over 50 ms, longest 567.9 ms, work max 31873 us
perf: warmed fallback fonts in 994 ms (background), each ms: 124 285 11 17 7 42 0 15 26 10 6 5 2 1 8 0 1 0
perf: text input warmed in 61 ms
perf: stall 69 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 69 ms
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 311 us avg, 311 us max | so far 4 s drawing, 4 stalls, 3 over 50 ms, longest 567.9 ms, work max 31873 us
perf: startup at 15 s (ms after main): app delegate 72, didFinishLaunching 192, native libraries 1905, droid start 2107, Application made 2109, providers 2150, Application.onCreate 2294, window 2310, SplashActivity.onCreate 2891, GameActivity resumed 3079, GameActivity.onCreate 3080, text input warmed 7389
perf: stall 589 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 589 ms
perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 59 ms
perf: stall 137 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 137 ms
perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
perf: touch on android.widget.FrameLayout, which took it
perf: stall 287 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 287 ms
perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
perf: stall 60 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 60 ms
## last lines of the app's output
D/UE: [2026.12.30-06.31.25:601][404]LogAudioMixer: Display: Audio Buffer Underrun (starvation) detected. InstanceID=1
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
D/UE: [2026.12.30-06.31.50:778][620]LogAudioMixer: Display: Audio Buffer Underrun (starvation) detected. InstanceID=1
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
D/UE: [2026.12.30-06.32.14:850][683]LogAudioMixer: Display: Audio Buffer Underrun (starvation) detected. InstanceID=1
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
D/UE: [2026.12.30-06.32.50:199][250]LogAudioMixer: Display: Audio Buffer Underrun (starvation) detected. InstanceID=1
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
I/lx: input: the app's native code read its first touch (1125, 651)
2026-12-30 06:33:20.246 UEUSPSAMatch[3649:17031] perf: touch on android.widget.FrameLayout, which took it
D/UE: ***** RequestedContentScaleFactor different 1.000000 != 1.000000, not using res cache (1)
D/UE: ***** RequestedMobileResX different 0 != 0, not using res cache (1)
D/UE: ***** RequestedMobileResY different 0 != 0, not using res cache (1)
D/UE: ***** Window different, not using res cache (1)
D/UE: ***** WindowDPI is 0, not using res cache (1)
D/UE: ***** SceneMaxDesiredPixelCount is 0, not using res cache (1)
D/UE: ***** SceneMinDPI is 0, not using res cache (1)
D/UE: ***** WindowWidth is -1, not using res cache (1)
D/UE: [2026.12.30-06.33.20:246][356]LogAndroid: Mobile HDR: no
D/UE: [2026.12.30-06.33.20:246][356]LogAndroidWindowUtils: Setting Width=1408 and Height=720 (requested scale = 1.000000)
D/UE: [2026.12.30-06.33.20:246][356]LogAndroid: ***** Cached WindowRect 1408, 720 (1)
2026-12-30 06:33:20.255 UEUSPSAMatch[3649:17031] perf: stall 287 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 287 ms
2026-12-30 06:33:20.566 UEUSPSAMatch[3649:17031] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
lx: open /proc/self/smaps: No such file or directory
lx: open /proc/self/smaps: No such file or directory
2026-12-30 06:34:16.821 UEUSPSAMatch[3649:17031] perf: stall 60 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 60 ms
D/UE: [2026.12.30-06.34.17:331][644]LogAudioMixer: Display: Audio Buffer Underrun (starvation) detected. InstanceID=1
D/UE: [2026.12.30-06.34.30:783][892]LogGarbage: Warning: 1.095000 ms for acquiring GC lock
D/UE: [2026.12.30-06.35.04:429][711]LogAudioMixer: Display: Audio Buffer Underrun (starvation) detected. InstanceID=1
D/UE: [2026.12.30-06.35.16:206][868]LogAudioMixer: Display: Audio Buffer Underrun (starvation) detected. InstanceID=1
D/UE: [2026.12.30-06.35.45:602][913]LogAudioMixer: Display: Audio Buffer Underrun (starvation) detected. InstanceID=1
D/UE: [2026.12.30-06.36.00:694][314]LogWorldCollision: ResetAsyncTrace has exceeded budget [Time:0.005315 (s) Budget: 0.001500 (s) Over: 0.003815] - Dumping Trace Delegates
D/UE: [2026.12.30-06.36.15:746][837]LogAudioMixer: Display: Audio Buffer Underrun (starvation) detected. InstanceID=1
## app's system log (last lines, full in sim-applog.log)
2026-12-30 06:30:43.424 Df UEUSPSAMatch[3649:4287] perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
2026-12-30 06:32:07.470 E  UEUSPSAMatch[3649:42fc] [com.apple.coreaudio:AMCP] <compose failure [shared UUID]>
2026-12-30 06:32:17.880 E  UEUSPSAMatch[3649:42fb] [com.apple.coreaudio:AMCP] <compose failure [shared UUID]>
2026-12-30 06:33:19.962 Df UEUSPSAMatch[3649:4287] [com.apple.UIKit:EventBus] <compose failure [shared UUID]>
2026-12-30 06:33:20.061 Df UEUSPSAMatch[3649:4287] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-30 06:33:20.061 Df UEUSPSAMatch[3649:4287] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-30 06:33:20.061 Df UEUSPSAMatch[3649:4287] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-30 06:33:20.245 Df UEUSPSAMatch[3649:4287] perf: touch on android.widget.FrameLayout, which took it
2026-12-30 06:33:20.255 Df UEUSPSAMatch[3649:4287] perf: stall 287 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 287 ms
2026-12-30 06:33:20.257 Df UEUSPSAMatch[3649:4287] [com.apple.UIKit:KeyboardFocusAssistant] <compose failure [shared UUID]>
2026-12-30 06:33:20.260 Df UEUSPSAMatch[3649:4287] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-30 06:33:20.260 Df UEUSPSAMatch[3649:4287] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-30 06:33:20.260 Df UEUSPSAMatch[3649:4287] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-30 06:33:20.329 Df UEUSPSAMatch[3649:4287] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-30 06:33:20.566 Df UEUSPSAMatch[3649:4287] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-30 06:34:13.381 E  UEUSPSAMatch[3649:42fc] [com.apple.coreaudio:AMCP] <compose failure [shared UUID]>
2026-12-30 06:34:16.729 A  UEUSPSAMatch[3649:47ce] (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) 
2026-12-30 06:34:16.756 Df UEUSPSAMatch[3649:4287] [com.apple.gamecontroller:Session] <compose failure [shared UUID]>
2026-12-30 06:34:16.817 Df UEUSPSAMatch[3649:4287] [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>
2026-12-30 06:34:16.819 Df UEUSPSAMatch[3649:4287] [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>
2026-12-30 06:34:16.821 Df UEUSPSAMatch[3649:4287] perf: stall 60 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 60 ms
2026-12-30 06:34:29.183 E  UEUSPSAMatch[3649:42fd] [com.apple.coreaudio:AMCP] <compose failure [shared UUID]>
2026-12-30 06:34:33.950 E  UEUSPSAMatch[3649:47ce] [com.apple.coreaudio:AMCP] <compose failure [shared UUID]>
2026-12-30 06:35:00.408 E  UEUSPSAMatch[3649:47ce] [com.apple.coreaudio:AMCP] <compose failure [shared UUID]>
2026-12-30 06:35:55.514 E  UEUSPSAMatch[3649:42fd] [com.apple.coreaudio:AMCP] <compose failure [shared UUID]>
## where the time went
+0s start
+0s simulator booted by prep.sh
+12s signed
+13s booted, home screen up
+32s installed
+40s launched
+115s watched 30s
+116s input tool ready
+455s steps done
+680s recording turned into GIF and contact sheet
+699s logs read, done
### prep.sh (background, from job start)
[+6s] AXe ready: v2.4.1
[+7s] simulator F852F897-E237-4900-A00E-504F5C61EED1: booting
[+308s] frames.swift compile failed (run.sh uses 'swift' instead)
[+310s] Pillow install failed
[+334s] simulator booted
[+400s] fps.swift compiled
[+400s] all ready
