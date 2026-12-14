SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.opencamt (OpenCamT)
simulator: iPhone SE D4A45A9C-542C-41D1-95B4-4C3985FCF877
Mach-O 64-bit executable x86_64
com.duckyisc00l.opencamt: 18931
launched (try 1)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-console.log:9: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:10: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:40: droid-missing: system service location   [x2 similar]
sim-console.log:41: droid-missing: android.app.Activity.setRecentsScreenshotEnabled()   [x2 similar]
sim-console.log:42: droid-missing: android.speech.tts.TextToSpeech.<init>   [x2 similar]
sim-console.log:43: droid-missing: system service display   [x2 similar]
sim-console.log:44: droid-crash: start net.sourceforge.opencamera.MainActivity: java.lang.NullPointerException   [x2 similar]
sim-console.log:68: droid-crash: onResume: java.lang.NullPointerException   [x2 similar]
sim-applog.log:36: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:205: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:206: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:207: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:347: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
## smoothness (perf probe)
perf: probe on
perf: image AppCompatImageButton#7f0900d8 -> switch_camera.png
perf: image AppCompatImageButton#7f0900d9 -> baseline_add_a_photo_white_48.png
perf: image AppCompatImageButton#7f0900a8 -> ic_pause_circle_outline_white_48dp.png
perf: image AppCompatImageButton#7f09004e -> baseline_close_white_48.png
perf: image AppCompatImageButton#7f0900da -> take_video.png
perf: image AppCompatImageButton#7f09007d -> baseline_photo_library_white_48.png
perf: image AppCompatImageButton#7f0900c5 -> settings.png
perf: image AppCompatImageButton#7f0900a9 -> popup.png
perf: image AppCompatImageButton#7f09006d -> ic_exposure_white_48dp.png
perf: image AppCompatImageButton#7f09006f -> exposure_unlocked.png
perf: image AppCompatImageButton#7f090101 -> white_balance_unlocked.png
perf: image AppCompatImageButton#7f09005f -> raw_off_icon.png
perf: image AppCompatImageButton#7f0900d5 -> ic_gps_fixed_white_48dp.png
perf: image AppCompatImageButton#7f0900ef -> baseline_text_fields_white_48.png
perf: image AppCompatImageButton#7f0900d2 -> ic_text_format_white_48dp.png
perf: image AppCompatImageButton#7f090079 -> key_visualizer.png
perf: image AppCompatImageButton#7f090045 -> auto_stabilise_icon.png
perf: image AppCompatImageButton#7f09005d -> flash_off.png
perf: image AppCompatImageButton#7f090074 -> ic_face_white_48dp.png
perf: image AppCompatImageButton#7f090044 -> ic_mic_white_48dp.png
perf: image AppCompatImageButton#7f09005e -> mobile_unlock_48px.png
perf: image AppCompatImageButton#7f0900ae -> motion_photos_on_48px.png
perf: image AppCompatImageView#7f09008e -> baseline_bluetooth_white_48.png
perf: image AppCompatImageButton#7f0900f7 -> baseline_delete_white_48.png
perf: image AppCompatImageButton#7f0900c6 -> share.png
perf: image AppCompatImageView#7f090070 -> ic_exposure_white_48dp.png
perf: image AppCompatImageView#7f09008b -> iso_icon.png
perf: image AppCompatImageView#7f090071 -> baseline_shutter_speed_white_48.png
perf: image AppCompatImageView#7f090102 -> ic_colorize_white_48dp.png
perf: slow draw 556 ms in android.widget.TextView#ffffffff 0x0
perf: slow draw 209 ms in androidx.appcompat.widget.AppCompatImageView#7f090102 0x0
perf: first frame 14488 ms after launch, 2583 ms after main()
perf: stall 100 ms = app code (taps, posts) 27 ms (inflating 98 ms, 2 layouts), frame pass 26 ms (measure+layout 25 ms), drawing 853 ms (34 views), other 0 ms
perf:   by view class (own ms x calls): ScrollView 57 ms (measure 0.0 x4, layout 0.1 x2, create 0.3 x2, attach 56.8 x2); TextView 23 ms (measure 23.8 x8, layout 0.0 x4); AppCompatImageButton 18 ms (measure 0.0 x12, layout 0.0 x6, create 6.4 x26, attach 12.4 x26); AppCompatImageView 8 ms (create 0.6 x5, attach 7.9 x5); HorizontalWheelView 3 ms (create 2.0 x4, attach 0.9 x4); AppCompatSeekBar 1 ms (measure 0.0 x2, layout 0.0 x1, create 0.8 x3, attach 0.4 x3); FrameLayout 1 ms (measure 0.0 x12, layout 0.5 x6, create 0.1 x2, attach 0.4 x2); RelativeLayout 1 ms (measure 0.0 x2, layout 0.2 x1, create 0.1 x5, attach 0.5 x5)
perf: stall 218 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 18 ms (29 views), other 200 ms
perf: stall 66 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 66 ms
perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
perf: warmed 39 view classes in 49 ms (background)
perf: 1 frames, main thread stalls 5 over 16.7 ms, 4 over 50 ms, longest 218.9 ms, runtime work 26145 us avg, 26145 us max | so far 1 s drawing, 5 stalls, 4 over 50 ms, longest 218.9 ms, work max 26145 us
perf: text input warmed in 65 ms
perf: stall 70 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 70 ms
perf: warmed fallback fonts in 2084 ms (background), each ms: 390 1145 77 53 26 327 1 0 0 11 6 8 6 4 8 1 14 0
perf: stall 61 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 61 ms
perf: stall 71 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 71 ms
perf: stall 138 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 138 ms
perf: stall 115 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 115 ms
perf: stall 66 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 66 ms
perf: stall 65 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 65 ms
perf: stall 69 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 69 ms
perf: stall 86 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 86 ms
## last lines of the app's output
	at lab.droid.ios.Main.$cb$application$didFinishLaunchingWithOptions$(Main.java)
	at org.robovm.apple.uikit.UIApplication.main(Native Method)
	at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:442)
	at lab.droid.ios.Main.main(Main.java:91)
2026-12-14 17:56:14.534 OpenCamT[18931:57156] netcheck: trust manager com.android.org.conscrypt.TrustManagerImpl issuers=161
2026-12-14 17:56:15.118 OpenCamT[18931:57069] perf: slow draw 556 ms in android.widget.TextView#ffffffff 0x0
2026-12-14 17:56:15.360 OpenCamT[18931:57069] perf: slow draw 209 ms in androidx.appcompat.widget.AppCompatImageView#7f090102 0x0
2026-12-14 17:56:15.417 OpenCamT[18931:57069] frames: display link silent, using timers at 60 Hz
2026-12-14 17:56:15.487 OpenCamT[18931:57069] droid-crash: onResume: java.lang.NullPointerException
	at net.sourceforge.opencamera.MainActivity.registerDisplayListener(Unknown Source)
	at net.sourceforge.opencamera.MainActivity.onResume(Unknown Source)
	at android.app.Activity.performResume(Activity.java:99)
	at lab.droid.Droid$13.run(Droid.java:257)
	at lab.droid.Droid.guard(Droid.java:248)
	at lab.droid.Droid.lifecycle(Droid.java:258)
	at lab.droid.ios.Main.didBecomeActive(Main.java:40)
	at lab.droid.ios.Main.$cb$applicationDidBecomeActive$(Main.java)
	at org.robovm.apple.uikit.UIApplication.main(Native Method)
	at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:442)
	at lab.droid.ios.Main.main(Main.java:91)
2026-12-14 17:56:15.517 OpenCamT[18931:57069] perf: first frame 14488 ms after launch, 2583 ms after main()
2026-12-14 17:56:15.518 OpenCamT[18931:57069] perf: stall 100 ms = app code (taps, posts) 27 ms (inflating 98 ms, 2 layouts), frame pass 26 ms (measure+layout 25 ms), drawing 853 ms (34 views), other 0 ms
2026-12-14 17:56:15.518 OpenCamT[18931:57069] perf:   by view class (own ms x calls): ScrollView 57 ms (measure 0.0 x4, layout 0.1 x2, create 0.3 x2, attach 56.8 x2); TextView 23 ms (measure 23.8 x8, layout 0.0 x4); AppCompatImageButton 18 ms (measure 0.0 x12, layout 0.0 x6, create 6.4 x26, attach 12.4 x26); AppCompatImageView 8 ms (create 0.6 x5, attach 7.9 x5); HorizontalWheelView 3 ms (create 2.0 x4, attach 0.9 x4); AppCompatSeekBar 1 ms (measure 0.0 x2, layout 0.0 x1, create 0.8 x3, attach 0.4 x3); FrameLayout 1 ms (measure 0.0 x12, layout 0.5 x6, create 0.1 x2, attach 0.4 x2); RelativeLayout 1 ms (measure 0.0 x2, layout 0.2 x1, create 0.1 x5, attach 0.5 x5)
2026-12-14 17:56:15.736 OpenCamT[18931:57069] perf: stall 218 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 18 ms (29 views), other 200 ms
2026-12-14 17:56:15.803 OpenCamT[18931:57069] perf: stall 66 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 66 ms
2026-12-14 17:56:15.873 OpenCamT[18931:57069] perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
2026-12-14 17:56:16.247 OpenCamT[18931:57208] perf: warmed 39 view classes in 49 ms (background)
2026-12-14 17:56:16.417 OpenCamT[18931:57069] perf: 1 frames, main thread stalls 5 over 16.7 ms, 4 over 50 ms, longest 218.9 ms, runtime work 26145 us avg, 26145 us max | so far 1 s drawing, 5 stalls, 4 over 50 ms, longest 218.9 ms, work max 26145 us
2026-12-14 17:56:17.586 OpenCamT[18931:57069] perf: text input warmed in 65 ms
2026-12-14 17:56:17.586 OpenCamT[18931:57069] perf: stall 70 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 70 ms
2026-12-14 17:56:20.607 OpenCamT[18931:57268] perf: warmed fallback fonts in 2084 ms (background), each ms: 390 1145 77 53 26 327 1 0 0 11 6 8 6 4 8 1 14 0
2026-12-14 17:56:21.447 OpenCamT[18931:57784] D/ProfileInstaller: Installing profile for net.sourceforge.opencamera
2026-12-14 17:56:29.140 OpenCamT[18931:57069] perf: stall 61 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 61 ms
2026-12-14 17:56:32.604 OpenCamT[18931:57069] perf: stall 71 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 71 ms
2026-12-14 17:56:58.987 OpenCamT[18931:57069] perf: stall 138 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 138 ms
2026-12-14 17:57:38.250 OpenCamT[18931:57069] perf: stall 115 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 115 ms
2026-12-14 17:57:45.172 OpenCamT[18931:57069] perf: stall 66 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 66 ms
2026-12-14 17:57:45.195 OpenCamT[18931:57069] perf: stall 65 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 65 ms
2026-12-14 17:58:00.356 OpenCamT[18931:57069] perf: stall 69 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 69 ms
2026-12-14 17:58:00.379 OpenCamT[18931:57069] perf: stall 86 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 86 ms
## app's system log (last lines, full in sim-applog.log)
2026-12-14 17:56:15.506 Df OpenCamT[18931:deed] [com.apple.KeyboardArbiter:Client] handleKeyboardChange: set currentKeyboard:N (wasKeyboard:N)
2026-12-14 17:56:15.507 Df OpenCamT[18931:deed] [com.apple.UIKit:KeyboardSceneDelegate] forceReloadInputViews
2026-12-14 17:56:15.508 Df OpenCamT[18931:deed] [com.apple.UIKit:KeyboardSceneDelegate] Reloading input views for: <(null): 0x0; > force: 1
2026-12-14 17:56:15.570 Df OpenCamT[18931:deed] [com.apple.UIKit:KeyboardArbiterClientLog] isWritingToolsHandlingKeyboardTracking:Y (WT ready:Y, Arbiter ready:Y)
2026-12-14 17:56:15.570 Df OpenCamT[18931:deed] perf: stall 66 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 66 ms
2026-12-14 17:56:15.640 Df OpenCamT[18931:deed] perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
2026-12-14 17:56:15.708 Df OpenCamT[18931:deed] [com.apple.network:activity] <nw_activity 50:1 [50B6B183-F6F3-452B-8394-B5AD791154EC] (global parent) (reporting strategy default) complete (reason success)> complete with reason 2 (success), duration 4854ms
2026-12-14 17:56:15.708 Df OpenCamT[18931:deed] [com.apple.network:activity] <nw_activity 50:2 [FA52D79B-2FC4-4D24-9B44-1E298915C021] (reporting strategy default) complete (reason success)> complete with reason 2 (success), duration 4854ms
2026-12-14 17:56:15.708 Df OpenCamT[18931:deed] [com.apple.network:activity] Unsetting the global parent activity <nw_activity 50:1 [50B6B183-F6F3-452B-8394-B5AD791154EC] (global parent) (reporting strategy default) complete (reason success)>
2026-12-14 17:56:15.709 Df OpenCamT[18931:deed] [com.apple.network:activity] Unset the global parent activity
2026-12-14 17:56:15.709 E  OpenCamT[18931:df34] [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
2026-12-14 17:56:16.015 Df OpenCamT[18931:df78] perf: warmed 39 view classes in 49 ms (background)
2026-12-14 17:56:16.185 Df OpenCamT[18931:deed] perf: 1 frames, main thread stalls 5 over 16.7 ms, 4 over 50 ms, longest 218.9 ms, runtime work 26145 us avg, 26145 us max | so far 1 s drawing, 5 stalls, 4 over 50 ms, longest 218.9 ms, work max 26145 us
2026-12-14 17:56:17.353 Df OpenCamT[18931:deed] perf: text input warmed in 65 ms
2026-12-14 17:56:17.353 Df OpenCamT[18931:deed] perf: stall 70 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 70 ms
2026-12-14 17:56:20.373 Df OpenCamT[18931:dfb4] perf: warmed fallback fonts in 2084 ms (background), each ms: 390 1145 77 53 26 327 1 0 0 11 6 8 6 4 8 1 14 0
2026-12-14 17:56:21.212 Df OpenCamT[18931:e1b8] D/ProfileInstaller: Installing profile for net.sourceforge.opencamera
2026-12-14 17:56:28.900 Df OpenCamT[18931:deed] perf: stall 61 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 61 ms
2026-12-14 17:56:32.363 Df OpenCamT[18931:deed] perf: stall 71 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 71 ms
2026-12-14 17:56:58.733 Df OpenCamT[18931:deed] perf: stall 138 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 138 ms
2026-12-14 17:57:37.976 Df OpenCamT[18931:deed] perf: stall 115 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 115 ms
2026-12-14 17:57:44.888 Df OpenCamT[18931:deed] perf: stall 66 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 66 ms
2026-12-14 17:57:44.918 Df OpenCamT[18931:deed] perf: stall 65 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 65 ms
2026-12-14 17:58:00.069 Df OpenCamT[18931:deed] perf: stall 69 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 69 ms
2026-12-14 17:58:00.097 Df OpenCamT[18931:deed] perf: stall 86 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 86 ms
## where the time went
+0s start
+29s signed
+413s booted, home screen up
+493s installed
+506s launched
+617s watched 30s
+634s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+2s] AXe ready: v2.3.0-dirty
[+12s] Pillow ready
[+34s] frames.swift compiled
[+34s] all ready
