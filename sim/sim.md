SUMMARY: PASS. launched, still running, crash reports 0, steps 2 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.uemethopath (UEMethopath)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.uemethopath: 72296
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 874x402 points (steps may give X and Y in points or as 50%)
landscape: the screen was measured sideways already (874x402 points), taps go as they are
landscape: AXe takes 874x402 points here, so taps go as they are
area app: 750x382 points at 62,0
shot 0-start
hold 15% 75% 3s
shot 1-walked
hold 85% 60% 2s
shot 2-looked
after the steps: still running
fps: no motion seen (16 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-console.log:12: lx-jni: Java exception seen by native code: java.lang.ClassNotFoundException: com.epicgames.unreal.GooglePlayGamesWrapper
sim-console.log:13: lx-jni: Java exception seen by native code: java.lang.ClassNotFoundException: com.epicgames.unreal.GooglePlayStoreHelper
sim-console.log:14: lx-jni: method AndroidThunkJava_IsOpenXRImmersiveHMDApplication ()Z: not found
sim-console.log:15: lx-jni: method AndroidThunkJava_IsOculusMobileApplication ()Z: not found
sim-console.log:16: lx-jni: method AndroidThunkJava_ShowAdBanner (Ljava/lang/String;Z)V: not found
sim-console.log:17: lx-jni: method AndroidThunkJava_HideAdBanner ()V: not found
sim-console.log:18: lx-jni: method AndroidThunkJava_CloseAdBanner ()V: not found
sim-console.log:19: lx-jni: method AndroidThunkJava_LoadInterstitialAd (Ljava/lang/String;)V: not found
sim-console.log:20: lx-jni: method AndroidThunkJava_IsInterstitialAdAvailable ()Z: not found
sim-console.log:21: lx-jni: method AndroidThunkJava_IsInterstitialAdRequested ()Z: not found
sim-console.log:22: lx-jni: method AndroidThunkJava_ShowInterstitialAd ()V: not found
sim-console.log:23: lx-jni: method AndroidThunkJava_GetAdvertisingId ()Ljava/lang/String;: not found
sim-console.log:24: lx-jni: method AndroidThunkJava_IapBeginPurchase ([Ljava/lang/String;Ljava/lang/String;)Z: not found
sim-console.log:45: W/ConnectionStatusConfig: Dynamic lookup for intent failed for action: com.google.android.gms.games.internal.connect.service.START   [x2 similar]
sim-console.log:57: D/UE: [GameActivity] failed to get bytes from asset java.io.FileNotFoundException: configrules.bin.png   [x4 similar]
sim-console.log:65: droid-missing: android.net.LocalServerSocket.<init>   [x2 similar]
sim-console.log:66: droid-missing: android.net.LocalServerSocket.accept()   [x2 similar]
sim-console.log:67: D/UE: [GameActivity] EarlyConfigrulesSetup: exception while waiting for socket accept: null   [x2 similar]
sim-console.log:68: droid-missing: android.net.LocalServerSocket.close()   [x2 similar]
sim-console.log:69: E/PermissionHelper: GVRTransition2DActivity.getActivity() failed. Trying to get GameActivity.   [x2 similar]
sim-console.log:86: droid-missing: android.view.WindowInsets.getRoundedCorner()   [x2 similar]
sim-console.log:91: droid-gms: Play services API 1 (com.google.android.gms.games.internal.connect.service.START): not available on iPhone, the app's call fails cleanly   [x2 similar]
sim-console.log:94: objc[72296]: Class UIAccessibilityLoaderWebShared is implemented in both /private/var/run/com.apple.security.cryptexd/mnt/com.apple.iPhoneOS.SimulatorRuntime-v24.2.8117.0.loVXx0/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 27.2.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x1405ac310) and /private/var/run/com.apple.security.crypte
... and 71 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: stall 233 ms = app code (taps, posts) 114 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 96 ms (1 views), other 22 ms
perf: flat views 8, turned real: children 1, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 184 ms (background, from main())
perf: first frame 10090 ms after launch, 3650 ms after main()
perf: stall 701 ms = app code (taps, posts) 447 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 1 ms), drawing 0 ms (0 views), other 253 ms
perf: stall 215 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 43 ms (8 views), other 171 ms
perf: 3 frames, main thread stalls 3 over 16.7 ms, 3 over 50 ms, longest 701.1 ms, runtime work 165 us avg, 270 us max | so far 1 s drawing, 3 stalls, 3 over 50 ms, longest 701.1 ms, work max 270 us
perf: stall 66 ms = app code (taps, posts) 2 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 63 ms
perf: flat views 8, turned real: children 1, touches 1, fade or turn 0, moving 0, overlap 1, used directly 0
perf: stall 358 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 358 ms
perf: 45 frames, main thread stalls 6 over 16.7 ms, 2 over 50 ms, longest 358.6 ms, runtime work 105 us avg, 549 us max | so far 2 s drawing, 9 stalls, 5 over 50 ms, longest 701.1 ms, work max 549 us
perf: stall 180 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 180 ms
perf: stall 73 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 73 ms
perf: stall 59 ms = app code (taps, posts) 55 ms (inflating 0 ms, 0 layouts), frame pass 55 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 0 ms
perf: text input warmed in 274 ms
perf: stall 277 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 276 ms
perf: stall 115 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 115 ms
perf: warmed 37 view classes in 39 ms (background)
perf: 10 frames, main thread stalls 7 over 16.7 ms, 5 over 50 ms, longest 277.1 ms, runtime work 5593 us avg, 55142 us max | so far 3 s drawing, 16 stalls, 10 over 50 ms, longest 701.1 ms, work max 55142 us
perf: warmed fallback fonts in 1057 ms (background), each ms: 405 69 23 5 3 29 4 10 6 26 0 0 0 1 2 0 0 0
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 224 us avg, 224 us max | so far 4 s drawing, 16 stalls, 10 over 50 ms, longest 701.1 ms, work max 55142 us
perf: touch on android.widget.FrameLayout, which took it
perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
perf: touch on android.widget.FrameLayout, which took it
perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
## last lines of the app's output
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:165)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-28 17:50:57.414 UEMethopath[72296:200468] droid-thread: Background Worker #0 RUNNABLE
2026-12-28 17:50:57.414 UEMethopath[72296:200468] droid-thread: GameThread RUNNABLE
2026-12-28 17:50:57.415 UEMethopath[72296:200468] droid-thread: IoDispatcher RUNNABLE
2026-12-28 17:50:57.415 UEMethopath[72296:200468] droid-thread: OkHttp ConnectionPool TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:196)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.awaitNanos(AbstractQueuedSynchronizer.java:2051)
    at java.util.concurrent.LinkedBlockingQueue.poll(LinkedBlockingQueue.java:433)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:4)
    at java.lang.Thread.run(Thread.java)
2026-12-28 17:50:57.415 UEMethopath[72296:200468] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-28 17:50:57.415 UEMethopath[72296:200468] droid-thread: Background Worker (Standby #0) RUNNABLE
2026-12-28 17:50:57.415 UEMethopath[72296:200468] droid-thread: AudioMixerRenderThread(1) RUNNABLE
2026-12-28 17:50:57.415 UEMethopath[72296:200468] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:293)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-28 17:52:13.171 UEMethopath[72296:199559] perf: touch on android.widget.FrameLayout, which took it
I/lx: input: the app's native code read its first touch (336, 858)
2026-12-28 17:52:16.484 UEMethopath[72296:199559] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-28 17:52:21.550 UEMethopath[72296:199559] perf: touch on android.widget.FrameLayout, which took it
2026-12-28 17:52:23.918 UEMethopath[72296:199559] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
## app's system log (last lines, full in sim-applog.log)
2026-12-28 17:51:08.060 Df UEMethopath[72296:30b87] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:51:08.060 Df UEMethopath[72296:30b87] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:51:08.060 Df UEMethopath[72296:30b87] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:51:08.063 E  UEMethopath[72296:30b87] [com.apple.BoardServices:XPCErrors] <compose failure [shared UUID]>
2026-12-28 17:52:13.125 Df UEMethopath[72296:30b87] [com.apple.UIKit:EventBus] <compose failure [shared UUID]>
2026-12-28 17:52:13.148 Df UEMethopath[72296:30b87] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:52:13.148 Df UEMethopath[72296:30b87] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:52:13.148 Df UEMethopath[72296:30b87] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:52:13.171 Df UEMethopath[72296:30b87] perf: touch on android.widget.FrameLayout, which took it
2026-12-28 17:52:13.248 Df UEMethopath[72296:30b87] [com.apple.UIKit:KeyboardFocusAssistant] <compose failure [shared UUID]>
2026-12-28 17:52:13.281 Df UEMethopath[72296:30b87] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:52:16.177 Df UEMethopath[72296:30b87] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:52:16.177 Df UEMethopath[72296:30b87] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:52:16.178 Df UEMethopath[72296:30b87] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:52:16.484 Df UEMethopath[72296:30b87] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-28 17:52:21.540 Df UEMethopath[72296:30b87] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:52:21.541 Df UEMethopath[72296:30b87] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:52:21.541 Df UEMethopath[72296:30b87] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:52:21.550 Df UEMethopath[72296:30b87] perf: touch on android.widget.FrameLayout, which took it
2026-12-28 17:52:21.638 Df UEMethopath[72296:30b87] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:52:21.643 Df UEMethopath[72296:30b87] [com.apple.UIKit:KeyboardFocusAssistant] <compose failure [shared UUID]>
2026-12-28 17:52:23.615 Df UEMethopath[72296:30b87] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:52:23.615 Df UEMethopath[72296:30b87] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:52:23.615 Df UEMethopath[72296:30b87] [com.apple.UIKit:EventDispatch] <compose failure [shared UUID]>
2026-12-28 17:52:23.918 Df UEMethopath[72296:30b87] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
## where the time went
+0s start
+0s simulator booted by prep.sh
+6s signed
+6s booted, home screen up
+9s installed
+12s launched
+70s watched 45s
+70s input tool ready
+159s steps done
+174s recording turned into GIF and contact sheet
+178s logs read, done
### prep.sh (background, from job start)
[+6s] simulator F852F897-E237-4900-A00E-504F5C61EED1: booting
[+6s] AXe ready: v2.4.1
[+295s] Pillow ready
[+306s] simulator booted
[+307s] frames.swift compile failed (run.sh uses 'swift' instead)
[+350s] fps.swift compiled
[+350s] all ready
