SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.parti (Parti)
simulator: iPhone 17 7A654C94-4A1D-4F23-8C91-662448C37039
Mach-O 64-bit executable arm64
com.duckyisc00l.parti: 15919
launched (try 1)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:17: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:18: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:25: droid-missing: system service textservices   [x2 similar]
sim-applog.log:10: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:79: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:92: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:139: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:140: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: probe on
perf: warmed the main font in 1354 ms (background)
perf: slow draw 100 ms in android.widget.FrameLayout#ffffffff 0x0
perf: main thread busy 705 ms, at: String.compareTo:640 < String.compareTo:61 < TreeMap.find:278 < TreeMap.putInternal:240 < TreeMap.put:186 < TreeSet.add:113 < TzDataRoboVM.readIndexMulti:190 < TzDataRoboVM.readIndex:144 < TzDataRoboVM.<clinit>:115 < ZoneInfoDB.<clinit>:52 < TimeZone.getDefault:142 < GregorianCalendar.<init>:306 < SimpleDateFormat.<init>:365 < SimpleDateFormat.<init>:355 < DateFormat.getTimeInstance:511 < DateFormat.getTimeInstance:492 < DateFormat.is24HourFormat:9 < t.B < t.n < g.s < f.H < f.onCreate < Activity.performCreate:82 < Droid$10.run:177 < Droid.guard:321 < Droid.create:161 < Droid$9.run:155 < IosBackend.guard:119
perf: first frame 69143 ms after launch, 2656 ms after main()
perf: stall 864 ms = app code (taps, posts) 796 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 66 ms), drawing 138 ms (7 views), other 0 ms
perf:   by view class (own ms x calls): t 65 ms (measure 0.0 x2, layout 65.6 x1)
perf: flat views 1, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 96 ms = app code (taps, posts) 96 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 0 ms
perf: 2 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 864.7 ms, runtime work 124 us avg, 124 us max | so far 1 s drawing, 2 stalls, 2 over 50 ms, longest 864.7 ms, work max 124 us
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 22 us avg, 22 us max | so far 2 s drawing, 2 stalls, 2 over 50 ms, longest 864.7 ms, work max 124 us
perf: text input warmed in 67 ms
perf: stall 73 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 73 ms
perf: warmed fallback fonts in 3896 ms (background), each ms: 2953 747 62 9 9 21 0 14 40 15 1 5 3 3 2 0 0 0
## last lines of the app's output
2026-12-15 09:38:30.038 Parti[15919:46683] Loading class 'java.util.logging.ConsoleHandler' failed
2026-12-15 09:38:30.189 Parti[15919:46683] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
2026-12-15 09:38:30.219 Parti[15919:46683] netcheck: CertPathValidator PKIX ok (java.security.cert.CertPathValidator@c797810)
2026-12-15 09:38:30.227 Parti[15919:46683] netcheck: CertificateFactory X509 ok (java.security.cert.CertificateFactory@c7d51b0)
I/lx: EGL: offscreen surface 1x1, framebuffer complete (0x8cd5)
I/lx-jni: native first called: nativeDispatchPlatformMessage(JLjava/lang/String;Ljava/nio/ByteBuffer;II)V
I/lx-jni: native first called: nativeUpdateDisplayMetrics(J)V
I/lx-jni: native first called: nativeRunBundleAndSnapshotFromLibrary(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/res/AssetManager;Ljava/util/List;)V
2026-12-15 09:38:30.350 Parti[15919:46637] droid-missing: system service textservices
2026-12-15 09:38:30.353 Parti[15919:46637] W/AccessibilityBridge: can't invoke AccessibilityNodeInfo#getSourceNodeId with reflection
2026-12-15 09:38:30.353 Parti[15919:46637] W/AccessibilityBridge: can't invoke AccessibiiltyRecord#getSourceNodeId with reflection
2026-12-15 09:38:30.353 Parti[15919:46637] W/AccessibilityBridge: can't access childNodeIdsField with reflection
I/lx-jni: native first called: nativeSetSemanticsEnabled(JZ)V
I/lx-jni: native first called: nativeSetAccessibilityFeatures(JI)V
I/lx-jni: native first called: nativeGetIsSoftwareRenderingEnabled()Z
2026-12-15 09:38:30.554 Parti[15919:46683] netcheck: KeyStore AndroidCAStore ok (161 entries)
2026-12-15 09:38:30.575 Parti[15919:46683] netcheck: KeyStore BKS ok (0 entries)
I/lx-jni: native first called: nativeSetViewportMetrics(JFIIIIIIIIIIIIIII[I[I[I)V
I/lx-jni: native first called: nativeSurfaceCreated(JLandroid/view/Surface;)V
I/lx: ANativeWindow from a Surface: 1206x2334
I/lx: EGL: window surface 1206x2334, framebuffer complete (0x8cd5)
I/lx-jni: native first called: nativeSurfaceChanged(JII)V
2026-12-15 09:38:30.782 Parti[15919:46695] perf: main thread busy 705 ms, at: String.compareTo:640 < String.compareTo:61 < TreeMap.find:278 < TreeMap.putInternal:240 < TreeMap.put:186 < TreeSet.add:113 < TzDataRoboVM.readIndexMulti:190 < TzDataRoboVM.readIndex:144 < TzDataRoboVM.<clinit>:115 < ZoneInfoDB.<clinit>:52 < TimeZone.getDefault:142 < GregorianCalendar.<init>:306 < SimpleDateFormat.<init>:365 < SimpleDateFormat.<init>:355 < DateFormat.getTimeInstance:511 < DateFormat.getTimeInstance:492 < DateFormat.is24HourFormat:9 < t.B < t.n < g.s < f.H < f.onCreate < Activity.performCreate:82 < Droid$10.run:177 < Droid.guard:321 < Droid.create:161 < Droid$9.run:155 < IosBackend.guard:119
2026-12-15 09:38:30.814 Parti[15919:46637] perf: first frame 69143 ms after launch, 2656 ms after main()
2026-12-15 09:38:30.814 Parti[15919:46637] perf: stall 864 ms = app code (taps, posts) 796 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 66 ms), drawing 138 ms (7 views), other 0 ms
2026-12-15 09:38:30.814 Parti[15919:46637] perf:   by view class (own ms x calls): t 65 ms (measure 0.0 x2, layout 65.6 x1)
2026-12-15 09:38:30.814 Parti[15919:46637] perf: flat views 1, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
I/lx-jni: native first called: nativeOnVsync(JJJ)V
I/lx-jni: native first called: nativeCleanupMessageData(J)V
I/lx-jni: native first called: nativeInvokePlatformMessageResponseCallback(JILjava/nio/ByteBuffer;I)V
I/lx-jni: native first called: nativeInvokePlatformMessageEmptyResponseCallback(JI)V
2026-12-15 09:38:30.906 Parti[15919:46683] netcheck: trust manager com.android.org.conscrypt.TrustManagerImpl issuers=161
2026-12-15 09:38:30.962 Parti[15919:46637] perf: stall 96 ms = app code (taps, posts) 96 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 0 ms
2026-12-15 09:38:30.962 Parti[15919:46637] perf: 2 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 864.7 ms, runtime work 124 us avg, 124 us max | so far 1 s drawing, 2 stalls, 2 over 50 ms, longest 864.7 ms, work max 124 us
2026-12-15 09:38:31.968 Parti[15919:46637] perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 22 us avg, 22 us max | so far 2 s drawing, 2 stalls, 2 over 50 ms, longest 864.7 ms, work max 124 us
2026-12-15 09:38:32.878 Parti[15919:46637] perf: text input warmed in 67 ms
2026-12-15 09:38:32.878 Parti[15919:46637] perf: stall 73 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 73 ms
I/lx: EGL: frame 1 shown (1206x2334), middle pixel 239,245,234,255
2026-12-15 09:38:36.378 Parti[15919:46692] perf: warmed fallback fonts in 3896 ms (background), each ms: 2953 747 62 9 9 21 0 14 40 15 1 5 3 3 2 0 0 0
2026-12-15 09:38:59.813 Parti[15919:46637] ax: check ok, 0 views hold painted text, 0 elements
## app's system log (last lines, full in sim-applog.log)
2026-12-15 09:38:30.692 Df Parti[15919:b62d] perf: stall 864 ms = app code (taps, posts) 796 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 66 ms), drawing 138 ms (7 views), other 0 ms
2026-12-15 09:38:30.692 Df Parti[15919:b62d] perf:   by view class (own ms x calls): t 65 ms (measure 0.0 x2, layout 65.6 x1)
2026-12-15 09:38:30.692 Df Parti[15919:b62d] perf: flat views 1, turned real: children 1, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
2026-12-15 09:38:30.702 Df Parti[15919:b62d] [com.apple.KeyboardArbiter:Client] startConnection
2026-12-15 09:38:30.702 Df Parti[15919:b62d] [com.apple.KeyboardArbiter:Client] handleKeyboardChange: set currentKeyboard:N (wasKeyboard:N)
2026-12-15 09:38:30.714 Df Parti[15919:b62d] [com.apple.UIKit:KeyboardSceneDelegate] forceReloadInputViews
2026-12-15 09:38:30.715 Df Parti[15919:b62d] [com.apple.UIKit:KeyboardSceneDelegate] Reloading input views for key-window scene responder: <(null): 0x0; > force:Y
2026-12-15 09:38:30.715 Df Parti[15919:b62d] [com.apple.UIKit:KeyboardArbiterClientLog] isWritingToolsHandlingKeyboardTracking:Y (WT ready:Y, Arbiter ready:Y)
2026-12-15 09:38:30.716 Df Parti[15919:b62d] [com.apple.KeyboardArbiter:Client] RX sceneBecameFocused:(null)
2026-12-15 09:38:30.769 Df Parti[15919:b62d] [com.apple.xpc:connection] [0x10f430140] activating connection: mach=true listener=false peer=false name=com.apple.pasteboard.pasted
2026-12-15 09:38:30.770 Df Parti[15919:b62d] [com.apple.Pasteboard:Pasteboard] Retrieving pasteboard named com.apple.UIKit.pboard.general, create if needed: NO
2026-12-15 09:38:30.782 Df Parti[15919:b65b] netcheck: trust manager com.android.org.conscrypt.TrustManagerImpl issuers=161
2026-12-15 09:38:30.839 Df Parti[15919:b62d] [com.apple.Pasteboard:Pasteboard] ...retrieving pasteboard named com.apple.UIKit.pboard.general completed successfully.
2026-12-15 09:38:30.840 Df Parti[15919:b62d] perf: stall 96 ms = app code (taps, posts) 96 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 0 ms
2026-12-15 09:38:30.840 Df Parti[15919:b62d] perf: 2 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 864.7 ms, runtime work 124 us avg, 124 us max | so far 1 s drawing, 2 stalls, 2 over 50 ms, longest 864.7 ms, work max 124 us
2026-12-15 09:38:30.883 Df Parti[15919:b62d] [com.apple.network:activity] <nw_activity 50:1 [CE595A80-419E-47A4-B914-4B04B12785E2] (global parent) (reporting strategy default) complete (reason success)> complete with reason 2 (success), duration 8114ms
2026-12-15 09:38:30.883 Df Parti[15919:b62d] [com.apple.network:activity] <nw_activity 50:2 [6119DF99-DE71-48DE-B5D0-CF57A0FA6DA7] (reporting strategy default) complete (reason success)> complete with reason 2 (success), duration 8114ms
2026-12-15 09:38:30.883 Df Parti[15919:b62d] [com.apple.network:activity] Unsetting the global parent activity <nw_activity 50:1 [CE595A80-419E-47A4-B914-4B04B12785E2] (global parent) (reporting strategy default) complete (reason success)>
2026-12-15 09:38:30.883 Df Parti[15919:b62d] [com.apple.network:activity] Unset the global parent activity
2026-12-15 09:38:30.883 Df Parti[15919:b62d] [com.apple.app_launch_measurement:ApplicationLaunch] alm_release_pageins_recording_assertion: releasing pageins recording assertion
2026-12-15 09:38:31.845 Df Parti[15919:b62d] perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 22 us avg, 22 us max | so far 2 s drawing, 2 stalls, 2 over 50 ms, longest 864.7 ms, work max 124 us
2026-12-15 09:38:32.755 Df Parti[15919:b62d] perf: text input warmed in 67 ms
2026-12-15 09:38:32.755 Df Parti[15919:b62d] perf: stall 73 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 73 ms
2026-12-15 09:38:36.253 Df Parti[15919:b664] perf: warmed fallback fonts in 3896 ms (background), each ms: 2953 747 62 9 9 21 0 14 40 15 1 5 3 3 2 0 0 0
2026-12-15 09:38:59.676 Df Parti[15919:b62d] ax: check ok, 0 views hold painted text, 0 elements
## where the time went
+0s start
+6s signed
+159s booted, home screen up
+182s installed
+257s launched
+376s watched 45s
+386s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+4s] AXe ready: v2.3.0
[+11s] Pillow ready
[+30s] frames.swift compiled
[+30s] all ready
