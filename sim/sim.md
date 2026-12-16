SUMMARY: FAIL. launched, still running, crash reports 0, steps 0 ok / 1 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.binaryeye (BinaryEye)
simulator: iPhone 17 7A654C94-4A1D-4F23-8C91-662448C37039
Mach-O 64-bit executable arm64
com.duckyisc00l.binaryeye: 99244
launched (try 1)
## input steps
input tool: axe v2.3.0
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot 0-first-run
tap 50% 70% FAILED: Error: The input was refused. No input was sent.
shot 1-after-advanced
shot 2-later
after the steps: still running
fps: no motion seen (3 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
## input errors (last lines)
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
Error: The input was refused. No input was sent.
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:16: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:17: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x4 similar]
sim-console.log:33: objc[99244]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x11222c310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:87: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:101: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:149: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:150: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: probe on
perf: slow draw 113 ms in android.widget.FrameLayout#ffffffff 0x0
perf: image FloatingActionButton#7f0900ea -> ic_action_flash.png
perf: slow draw 125 ms in com.google.android.material.floatingactionbutton.FloatingActionButton#7f0900ea 0x0
perf: stall 326 ms = app code (taps, posts) 140 ms (inflating 39 ms, 2 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 169 ms (8 views), other 16 ms
perf:   by view class (own ms x calls): DetectorView 11 ms (create 11.0 x1, attach 0.3 x1); FloatingActionButton 8 ms (create 7.4 x1, attach 0.8 x1); Toolbar 5 ms (create 5.0 x1, attach 0.8 x1); PreviewView 4 ms (create 4.5 x1, attach 0.2 x1); CoordinatorLayout 2 ms (create 2.5 x1, attach 0.0 x1); p7 1 ms (create 1.1 x1, attach 0.3 x1); ContentFrameLayout 1 ms (create 0.2 x1, attach 0.9 x1)
perf: flat views 6, turned real: children 2, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first text measure on the main thread 0 ms
perf: image image -> ic_action_history.png
perf: image image -> ic_action_create.png
perf: warmed the main font in 226 ms (background, from main())
perf: image image -> logo.png
perf: first frame 7861 ms after launch, 2478 ms after main()
perf: stall 295 ms = app code (taps, posts) 58 ms (inflating 25 ms, 6 layouts), frame pass 8 ms (measure+layout 3 ms), drawing 9 ms (11 views), other 217 ms
perf: stall 82 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 82 ms
perf: 4 frames, main thread stalls 6 over 16.7 ms, 3 over 50 ms, longest 326.5 ms, runtime work 3004 us avg, 8725 us max | so far 1 s drawing, 6 stalls, 3 over 50 ms, longest 326.5 ms, work max 8725 us
perf: stall 252 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 252 ms
perf: stall 160 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 160 ms
perf: stall 66 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 66 ms
perf: warmed 51 view classes in 43 ms (background)
perf: stall 67 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 67 ms
perf: text input warmed in 72 ms
perf: stall 77 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 77 ms
perf: warmed fallback fonts in 991 ms (background), each ms: 210 102 24 25 6 51 4 14 53 42 7 6 4 5 5 2 4 0
## last lines of the app's output
2026-12-16 06:03:20.577 BinaryEye[99244:240725] netcheck: KeyStore AndroidCAStore ok (161 entries)
2026-12-16 06:03:20.578 BinaryEye[99244:240725] netcheck: KeyStore BKS ok (0 entries)
2026-12-16 06:03:20.790 BinaryEye[99244:240725] netcheck: trust manager com.android.org.conscrypt.TrustManagerImpl issuers=161
2026-12-16 06:03:21.092 BinaryEye[99244:240610] You've implemented -[<UIApplicationDelegate> application:didReceiveRemoteNotification:fetchCompletionHandler:], but you still need to add "remote-notification" to the list of your supported UIBackgroundModes in your Info.plist.
lx: 3 translated libraries started
2026-12-16 06:03:21.359 BinaryEye[99244:240610] droid: start de.markusfisch.android.binaryeye density 3.0 screen 1206x2334
2026-12-16 06:03:21.400 BinaryEye[99244:240610] droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
2026-12-16 06:03:21.475 BinaryEye[99244:240610] droid: content frame 0,62 402x778 of 402x874 points
2026-12-16 06:03:21.625 BinaryEye[99244:240610] perf: slow draw 113 ms in android.widget.FrameLayout#ffffffff 0x0
2026-12-16 06:03:22.016 BinaryEye[99244:240610] frames: display link silent, using timers at 60 Hz
2026-12-16 06:03:22.080 BinaryEye[99244:240610] D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
2026-12-16 06:03:22.125 BinaryEye[99244:240610] D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
2026-12-16 06:03:22.164 BinaryEye[99244:240610] I/FloatingActionButton: Setting a custom background is not supported.
2026-12-16 06:03:22.170 BinaryEye[99244:240610] perf: image FloatingActionButton#7f0900ea -> ic_action_flash.png
2026-12-16 06:03:22.325 BinaryEye[99244:240610] perf: slow draw 125 ms in com.google.android.material.floatingactionbutton.FloatingActionButton#7f0900ea 0x0
2026-12-16 06:03:22.379 BinaryEye[99244:240610] perf: stall 326 ms = app code (taps, posts) 140 ms (inflating 39 ms, 2 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 169 ms (8 views), other 16 ms
2026-12-16 06:03:22.379 BinaryEye[99244:240610] perf:   by view class (own ms x calls): DetectorView 11 ms (create 11.0 x1, attach 0.3 x1); FloatingActionButton 8 ms (create 7.4 x1, attach 0.8 x1); Toolbar 5 ms (create 5.0 x1, attach 0.8 x1); PreviewView 4 ms (create 4.5 x1, attach 0.2 x1); CoordinatorLayout 2 ms (create 2.5 x1, attach 0.0 x1); p7 1 ms (create 1.1 x1, attach 0.3 x1); ContentFrameLayout 1 ms (create 0.2 x1, attach 0.9 x1)
2026-12-16 06:03:22.379 BinaryEye[99244:240610] perf: flat views 6, turned real: children 2, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
2026-12-16 06:03:22.387 BinaryEye[99244:240610] perf: first text measure on the main thread 0 ms
2026-12-16 06:03:22.387 BinaryEye[99244:240610] perf: image image -> ic_action_history.png
2026-12-16 06:03:22.388 BinaryEye[99244:240610] perf: image image -> ic_action_create.png
2026-12-16 06:03:22.404 BinaryEye[99244:240749] perf: warmed the main font in 226 ms (background, from main())
2026-12-16 06:03:22.405 BinaryEye[99244:240610] D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
2026-12-16 06:03:22.450 BinaryEye[99244:240610] perf: image image -> logo.png
2026-12-16 06:03:22.675 BinaryEye[99244:240610] perf: first frame 7861 ms after launch, 2478 ms after main()
2026-12-16 06:03:22.675 BinaryEye[99244:240610] perf: stall 295 ms = app code (taps, posts) 58 ms (inflating 25 ms, 6 layouts), frame pass 8 ms (measure+layout 3 ms), drawing 9 ms (11 views), other 217 ms
2026-12-16 06:03:22.757 BinaryEye[99244:240610] perf: stall 82 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 82 ms
objc[99244]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x11222c310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebKit.axbundle/WebKit (0x112018398). This may cause spurious casting failures and mysterious crashes. One of the duplicates must be removed or renamed.
2026-12-16 06:03:23.017 BinaryEye[99244:240610] perf: 4 frames, main thread stalls 6 over 16.7 ms, 3 over 50 ms, longest 326.5 ms, runtime work 3004 us avg, 8725 us max | so far 1 s drawing, 6 stalls, 3 over 50 ms, longest 326.5 ms, work max 8725 us
2026-12-16 06:03:23.285 BinaryEye[99244:240610] perf: stall 252 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 252 ms
2026-12-16 06:03:23.445 BinaryEye[99244:240610] perf: stall 160 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 160 ms
2026-12-16 06:03:23.557 BinaryEye[99244:240610] perf: stall 66 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 66 ms
2026-12-16 06:03:23.664 BinaryEye[99244:240777] perf: warmed 51 view classes in 43 ms (background)
2026-12-16 06:03:23.920 BinaryEye[99244:240610] ax: check ok, 2 views hold painted text, 4 elements
2026-12-16 06:03:24.357 BinaryEye[99244:240610] perf: stall 67 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 67 ms
2026-12-16 06:03:24.577 BinaryEye[99244:240610] perf: text input warmed in 72 ms
2026-12-16 06:03:24.577 BinaryEye[99244:240610] perf: stall 77 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 77 ms
2026-12-16 06:03:26.399 BinaryEye[99244:240749] perf: warmed fallback fonts in 991 ms (background), each ms: 210 102 24 25 6 51 4 14 53 42 7 6 4 5 5 2 4 0
2026-12-16 06:03:27.852 BinaryEye[99244:241262] D/ProfileInstaller: Installing profile for de.markusfisch.android.binaryeye
2026-12-16 06:04:10.585 BinaryEye[99244:240610] ax: first ask from accessibility, 2 elements
## app's system log (last lines, full in sim-applog.log)
2026-12-16 06:03:22.674 Df BinaryEye[99244:3abe2] perf: first frame 7861 ms after launch, 2478 ms after main()
2026-12-16 06:03:22.675 Df BinaryEye[99244:3abe2] perf: stall 295 ms = app code (taps, posts) 58 ms (inflating 25 ms, 6 layouts), frame pass 8 ms (measure+layout 3 ms), drawing 9 ms (11 views), other 217 ms
2026-12-16 06:03:22.757 Df BinaryEye[99244:3abe2] perf: stall 82 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 82 ms
2026-12-16 06:03:22.764 Df BinaryEye[99244:3abe2] [com.apple.KeyboardArbiter:Client] handleKeyboardChange: set currentKeyboard:N (wasKeyboard:N)
2026-12-16 06:03:22.789 Df BinaryEye[99244:3abe2] [com.apple.UIKit:KeyboardSceneDelegate] forceReloadInputViews
2026-12-16 06:03:22.789 Df BinaryEye[99244:3abe2] [com.apple.UIKit:KeyboardSceneDelegate] Reloading input views for key-window scene responder: <(null): 0x0; > force:Y
2026-12-16 06:03:22.793 Df BinaryEye[99244:3abe2] [com.apple.UIKit:KeyboardArbiterClientLog] isWritingToolsHandlingKeyboardTracking:Y (WT ready:Y, Arbiter ready:Y)
2026-12-16 06:03:22.871 Df BinaryEye[99244:3abe2] [com.apple.network:activity] <nw_activity 50:1 [72C3A261-7723-4E09-BD9C-CC35117A80AB] (global parent) (reporting strategy default) complete (reason success)> complete with reason 2 (success), duration 6767ms
2026-12-16 06:03:22.872 Df BinaryEye[99244:3abe2] [com.apple.network:activity] <nw_activity 50:2 [7731F91A-3D32-47FF-BDD0-F12B79617437] (reporting strategy default) complete (reason success)> complete with reason 2 (success), duration 6767ms
2026-12-16 06:03:22.872 Df BinaryEye[99244:3abe2] [com.apple.network:activity] Unsetting the global parent activity <nw_activity 50:1 [72C3A261-7723-4E09-BD9C-CC35117A80AB] (global parent) (reporting strategy default) complete (reason success)>
2026-12-16 06:03:22.872 Df BinaryEye[99244:3abe2] [com.apple.network:activity] Unset the global parent activity
2026-12-16 06:03:22.876 Df BinaryEye[99244:3abe2] [com.apple.app_launch_measurement:ApplicationLaunch] alm_release_pageins_recording_assertion: releasing pageins recording assertion
2026-12-16 06:03:23.016 Df BinaryEye[99244:3abe2] perf: 4 frames, main thread stalls 6 over 16.7 ms, 3 over 50 ms, longest 326.5 ms, runtime work 3004 us avg, 8725 us max | so far 1 s drawing, 6 stalls, 3 over 50 ms, longest 326.5 ms, work max 8725 us
2026-12-16 06:03:23.285 Df BinaryEye[99244:3abe2] perf: stall 252 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 252 ms
2026-12-16 06:03:23.445 Df BinaryEye[99244:3abe2] perf: stall 160 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 160 ms
2026-12-16 06:03:23.557 Df BinaryEye[99244:3abe2] perf: stall 66 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 66 ms
2026-12-16 06:03:23.663 Df BinaryEye[99244:3ac89] perf: warmed 51 view classes in 43 ms (background)
2026-12-16 06:03:23.865 Df BinaryEye[99244:3abe2] [com.apple.BackBoard:Display] [FBSDisplaySource 1-1] silently connecting raw configuration: <FBSDisplayConfiguration: 0x10b9b4900; Main; mode: "402x874@3x 60Hz p3 SDR">
2026-12-16 06:03:23.920 Df BinaryEye[99244:3abe2] ax: check ok, 2 views hold painted text, 4 elements
2026-12-16 06:03:24.356 Df BinaryEye[99244:3abe2] perf: stall 67 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 67 ms
2026-12-16 06:03:24.577 Df BinaryEye[99244:3abe2] perf: text input warmed in 72 ms
2026-12-16 06:03:24.577 Df BinaryEye[99244:3abe2] perf: stall 77 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 77 ms
2026-12-16 06:03:26.398 Df BinaryEye[99244:3ac6d] perf: warmed fallback fonts in 991 ms (background), each ms: 210 102 24 25 6 51 4 14 53 42 7 6 4 5 5 2 4 0
2026-12-16 06:03:27.852 Df BinaryEye[99244:3ae6e] D/ProfileInstaller: Installing profile for de.markusfisch.android.binaryeye
2026-12-16 06:04:10.585 Df BinaryEye[99244:3abe2] ax: first ask from accessibility, 2 elements
## where the time went
+0s start
+7s signed
+15s booted, home screen up
+19s installed
+23s launched
+72s watched 45s
+73s input tool ready
+148s steps done
+164s recording turned into GIF and contact sheet
+171s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+4s] AXe ready: v2.3.0
[+11s] Pillow ready
[+30s] frames.swift compiled
[+30s] all ready
