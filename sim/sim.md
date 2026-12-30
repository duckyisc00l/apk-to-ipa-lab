SUMMARY: PASS. launched, still running, crash reports 0, steps 3 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.uehorsepoker (UEHorsePoker)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.uehorsepoker: 73743
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
area app: 402x874 points at 0,0
shot 0-start
tap 47% 66.5% (try 3)
shot 1-checked
tap 47% 70.5% (input stopped part way: may have gone through)
shot 2-checked-again
tap 71% 70.5%
shot 3-bet
after the steps: still running
fps: no motion seen (377 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
memory over 3 min: 705 MB at the end, peak 705 MB (too short a run to see a trend)
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:12: perfetto: client_api_factory_standalone.cc:85 Failed to get cmdline.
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
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:87: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:101: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:171: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:172: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:175: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:238: W/ConnectionStatusConfig: Dynamic lookup for intent failed for action: com.google.android.gms.games.internal.connect.service.START   [x2 similar]
sim-applog.log:243: [com.apple.locationd.Core:Core] {"msg":"file does not exist... clearing", "file":/Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/private/var/Managed Preferences/kCFPreferencesCurrentUser/com.apple.CoreMotion.plist, "error":Error Domain=NSCocoaErrorDomain Code=260 "The file “com.apple.CoreMotion.
sim-applog.log:248: E/PermissionHelper: GVRTransition2DActivity.getActivity() failed. Trying to get GameActivity.   [x4 similar]
... and 8 more distinct errors
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 2.9 s (loading the program; ps gives whole seconds)
perf: probe on
## last lines of the app's output
2026-12-30 15:54:16.096 UEHorsePoker[73743:190858] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
2026-12-30 15:54:16.113 UEHorsePoker[73743:190858] netcheck: CertPathValidator PKIX ok (java.security.cert.CertPathValidator@1e120450)
2026-12-30 15:54:16.114 UEHorsePoker[73743:190858] netcheck: CertificateFactory X509 ok (java.security.cert.CertificateFactory@1e120030)
2026-12-30 15:54:16.420 UEHorsePoker[73743:190858] netcheck: KeyStore AndroidCAStore ok (161 entries)
2026-12-30 15:54:16.421 UEHorsePoker[73743:190858] netcheck: KeyStore BKS ok (0 entries)
2026-12-30 15:54:16.674 UEHorsePoker[73743:190858] netcheck: trust manager com.android.org.conscrypt.TrustManagerImpl issuers=161
2026-12-30 15:54:16.828 UEHorsePoker[73743:190672] You've implemented -[<UIApplicationDelegate> application:didReceiveRemoteNotification:fetchCompletionHandler:], but you still need to add "remote-notification" to the list of your supported UIBackgroundModes in your Info.plist.
lx: /proc/cpuinfo written for a 64-bit app
lx: open /proc/73743/cmdline: No such file or directory
perfetto: client_api_factory_standalone.cc:85 Failed to get cmdline.
perfetto: client_api_factory_standalone.cc:102 fork (errno: 2, No such file or directory)
D/UE: getenv("UEEnableMemoryTracing") == "nullptr"
D/UE: Used memory before allocating anything was 0.00MB
D/UE: Hardware CRC support detected!
D/UE: In the JNI_OnLoad function
lx-jni: Java exception seen by native code: java.lang.ClassNotFoundException: com.epicgames.unreal.GooglePlayGamesWrapper
lx-jni: Java exception seen by native code: java.lang.ClassNotFoundException: com.epicgames.unreal.GooglePlayStoreHelper
lx-jni: method AndroidThunkJava_IsOculusMobileApplication ()Z: not found
lx-jni: method AndroidThunkJava_ShowAdBanner (Ljava/lang/String;Z)V: not found
lx-jni: method AndroidThunkJava_HideAdBanner ()V: not found
lx-jni: method AndroidThunkJava_CloseAdBanner ()V: not found
lx-jni: method AndroidThunkJava_LoadInterstitialAd (Ljava/lang/String;)V: not found
lx-jni: method AndroidThunkJava_IsInterstitialAdAvailable ()Z: not found
lx-jni: method AndroidThunkJava_IsInterstitialAdRequested ()Z: not found
lx-jni: method AndroidThunkJava_ShowInterstitialAd ()V: not found
lx-jni: method AndroidThunkJava_GetAdvertisingId ()Ljava/lang/String;: not found
D/UE: [JNI] - Failed to determine if app purchasing is enabled!
lx-jni: method AndroidThunkJava_IapBeginPurchase ([Ljava/lang/String;Ljava/lang/String;)Z: not found
D/UE: Path found as '/Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/4D4FE2D8-C5D8-490D-B7AA-5715BC09D30C/Documents/droid-data/external'
D/UE: Font Path found as 'null/'
D/UE: In the JNI_OnLoad function 5
lx: JNI_OnLoad libUnreal.so -> 0x10006
lx: 6 translated libraries started
lx: libGPUCounters.so code at 0x105438000, data at 0x113adc000
lx: libUnreal.so code at 0x105834000, data at 0x113ae8000
lx: libheapprofd_standalone_client.so code at 0x111e04000, data at 0x114eb8000
lx: libpsoservice.so code at 0x111ed0000, data at 0x114ed4000
lx: libswappy.so code at 0x111f10000, data at 0x114ee0000
lx: libvkquality.so code at 0x111f94000, data at 0x114ef0000
2026-12-30 15:54:18.014 UEHorsePoker[73743:190672] droid: data in this app's own folder
## app's system log (last lines, full in sim-applog.log)
2026-12-30 15:57:42.920 Df UEHorsePoker[73743:2e8d0] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.duckyisc00l.uehorsepoker-default
2026-12-30 15:57:42.920 Df UEHorsePoker[73743:2e8d0] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x155a87800; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-30 15:57:42.920 Df UEHorsePoker[73743:2e8d0] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-30 15:57:42.920 Df UEHorsePoker[73743:2e8d0] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x11ce88400>; contextId: 0x7941D38A
2026-12-30 15:57:42.921 Df UEHorsePoker[73743:2e8d0] perf: touch on android.widget.FrameLayout, which took it
2026-12-30 15:57:42.921 Df UEHorsePoker[73743:2e8d0] perf: touch on android.widget.FrameLayout, which took it
2026-12-30 15:57:42.957 Df UEHorsePoker[73743:2e8d0] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x155a87800; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-30 15:57:42.958 Df UEHorsePoker[73743:2e8d0] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-30 15:57:42.958 Df UEHorsePoker[73743:2e8d0] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x11ce88400>; contextId: 0x7941D38A
2026-12-30 15:57:42.971 Df UEHorsePoker[73743:2e8d0] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x155a87800; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-30 15:57:43.261 Df UEHorsePoker[73743:2e8d0] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-30 15:57:43.262 Df UEHorsePoker[73743:2e8d0] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-30 15:58:05.463 Df UEHorsePoker[73743:2e8d0] [com.apple.KeyboardArbiter:Client] TX focusApplication (peekAppEvent) stealKB:Y scene:com.duckyisc00l.uehorsepoker-default
2026-12-30 15:58:05.463 Df UEHorsePoker[73743:2e8d0] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x155a87800; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-30 15:58:05.463 Df UEHorsePoker[73743:2e8d0] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-30 15:58:05.463 Df UEHorsePoker[73743:2e8d0] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x11ce88400>; contextId: 0x7941D38A
2026-12-30 15:58:05.466 Df UEHorsePoker[73743:2e8d0] perf: touch on android.widget.FrameLayout, which took it
2026-12-30 15:58:05.466 Df UEHorsePoker[73743:2e8d0] perf: touch on android.widget.FrameLayout, which took it
2026-12-30 15:58:05.515 Df UEHorsePoker[73743:2e8d0] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x155a87800; type: 0; subtype: 0; backing type: 11; shouldSend: 1; ignoreInteractionEvents: 0, systemGestureStateChange: 0
2026-12-30 15:58:05.515 Df UEHorsePoker[73743:2e8d0] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to windows: 1
2026-12-30 15:58:05.515 Df UEHorsePoker[73743:2e8d0] [com.apple.UIKit:EventDispatch] Sending UIEvent type: 0; subtype: 0; to window: <UIWindow: 0x11ce88400>; contextId: 0x7941D38A
2026-12-30 15:58:05.531 Df UEHorsePoker[73743:2e8d0] [com.apple.UIKit:EventDispatch] Evaluating dispatch of UIEvent: 0x155a87800; type: 0; subtype: 0; backing type: 11; shouldSend: 0; ignoreInteractionEvents: 0, systemGestureStateChange: 1
2026-12-30 15:58:05.819 Df UEHorsePoker[73743:2e8d0] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-30 15:58:05.819 Df UEHorsePoker[73743:2e8d0] perf: tap redrew nothing in the runtime within 300 ms (#ffffffff: a native control, or nothing to change)
2026-12-30 15:58:10.303 E  UEHorsePoker[73743:2ef70] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
## where the time went
+0s start
+0s simulator booted by prep.sh
+2s signed
+2s booted, home screen up
+4s installed
+7s launched
+63s watched 45s
+63s input tool ready
+249s steps done
+306s recording turned into GIF and contact sheet
+312s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.4.1
[+10s] Pillow ready
[+22s] frames.swift compiled
[+25s] fps.swift compiled
[+29s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+143s] simulator booted
[+143s] all ready
