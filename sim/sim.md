SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.openvpn (OpenVPN)
simulator: iPhone SE E72ADCE3-924A-4B15-95BB-653A8DB412F5
Mach-O 64-bit executable x86_64
com.duckyisc00l.openvpn: 36066
launched (try 1)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-console.log:13: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:15: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-applog.log:38: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:127: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:128: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 217 ms (background, from main())
perf: image image -> ic_baseline_receipt_long_24.png
perf: slow draw 122 ms in androidx.appcompat.view.menu.ActionMenuItemView#7f09024a 80x64
perf: first frame 13570 ms after launch, 1737 ms after main()
perf: stall 539 ms = app code (taps, posts) 367 ms (inflating 122 ms, 15 layouts), frame pass 0 ms (measure+layout 141 ms), drawing 228 ms (25 views), other 0 ms
perf:   by view class (own ms x calls): RecyclerViewImpl 130 ms (measure 0.0 x2, layout 130.0 x1); TabLayout 80 ms (measure 0.0 x2, layout 0.2 x1, create 62.1 x1, attach 18.3 x1); View 12 ms (measure 0.0 x2, layout 0.0 x1, create 12.0 x1, attach 0.1 x1); AppCompatTextView 7 ms (measure 5.9 x27, layout 0.0 x11, create 1.5 x6, attach 0.3 x6); ViewPager2 7 ms (measure 0.0 x2, layout 0.0 x1, create 7.0 x1, attach 0.0 x1); Toolbar 6 ms (measure 0.0 x2, layout 0.0 x1, create 6.0 x1, attach 0.2 x1); ActionBarContainer 1 ms (measure 0.0 x2, layout 0.0 x1, create 1.6 x1, attach 0.0 x1)
perf: flat views 26, turned real: children 3, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
perf: image image -> ic_baseline_add_circle_outline_24.png
perf: image image -> ic_baseline_archive_24.png
perf: 3 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 539.7 ms, runtime work 3922 us avg, 7841 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 539.7 ms, work max 7841 us
perf: warmed 82 view classes in 3 ms (background)
perf: text input warmed in 141 ms
perf: stall 161 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 161 ms
perf: warmed fallback fonts in 906 ms (background), each ms: 273 156 18 8 5 23 0 6 5 7 2 1 1 2 10 0 1 0
## last lines of the app's output
2026-12-21 16:14:09.921 OpenVPN[36066:318997] perf: probe on
Loading class 'java.util.logging.ConsoleHandler' failed
java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
2026-12-21 16:14:09.985 OpenVPN[36066:319868] netcheck: CertPathValidator PKIX ok (java.security.cert.CertPathValidator@112a15a0)
2026-12-21 16:14:09.986 OpenVPN[36066:319868] netcheck: CertificateFactory X509 ok (java.security.cert.CertificateFactory@112a1180)
2026-12-21 16:14:10.089 OpenVPN[36066:319868] netcheck: KeyStore AndroidCAStore ok (161 entries)
2026-12-21 16:14:10.090 OpenVPN[36066:319868] netcheck: KeyStore BKS ok (0 entries)
2026-12-21 16:14:10.254 OpenVPN[36066:318997] You've implemented -[<UIApplicationDelegate> application:didReceiveRemoteNotification:fetchCompletionHandler:], but you still need to add "remote-notification" to the list of your supported UIBackgroundModes in your Info.plist.
2026-12-21 16:14:10.270 OpenVPN[36066:319868] netcheck: trust manager com.android.org.conscrypt.TrustManagerImpl issuers=161
2026-12-21 16:14:10.722 OpenVPN[36066:318997] droid: start de.blinkt.openvpn density 2.0 screen 750x1294
2026-12-21 16:14:10.744 OpenVPN[36066:318997] droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
2026-12-21 16:14:10.763 OpenVPN[36066:318997] droid: content frame 0,20 375x647 of 375x667 points
2026-12-21 16:14:11.156 OpenVPN[36066:318997] D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
2026-12-21 16:14:11.253 OpenVPN[36066:318997] W/TabLayout: MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead
2026-12-21 16:14:11.303 OpenVPN[36066:318997] D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
2026-12-21 16:14:11.340 OpenVPN[36066:318997] perf: first text measure on the main thread 0 ms
2026-12-21 16:14:11.348 OpenVPN[36066:319937] perf: warmed the main font in 217 ms (background, from main())
2026-12-21 16:14:11.480 OpenVPN[36066:318997] perf: image image -> ic_baseline_receipt_long_24.png
2026-12-21 16:14:11.481 OpenVPN[36066:318997] frames: display link silent, using timers at 60 Hz
2026-12-21 16:14:11.634 OpenVPN[36066:318997] perf: slow draw 122 ms in androidx.appcompat.view.menu.ActionMenuItemView#7f09024a 80x64
2026-12-21 16:14:11.654 OpenVPN[36066:318997] perf: first frame 13570 ms after launch, 1737 ms after main()
2026-12-21 16:14:11.655 OpenVPN[36066:318997] perf: stall 539 ms = app code (taps, posts) 367 ms (inflating 122 ms, 15 layouts), frame pass 0 ms (measure+layout 141 ms), drawing 228 ms (25 views), other 0 ms
2026-12-21 16:14:11.655 OpenVPN[36066:318997] perf:   by view class (own ms x calls): RecyclerViewImpl 130 ms (measure 0.0 x2, layout 130.0 x1); TabLayout 80 ms (measure 0.0 x2, layout 0.2 x1, create 62.1 x1, attach 18.3 x1); View 12 ms (measure 0.0 x2, layout 0.0 x1, create 12.0 x1, attach 0.1 x1); AppCompatTextView 7 ms (measure 5.9 x27, layout 0.0 x11, create 1.5 x6, attach 0.3 x6); ViewPager2 7 ms (measure 0.0 x2, layout 0.0 x1, create 7.0 x1, attach 0.0 x1); Toolbar 6 ms (measure 0.0 x2, layout 0.0 x1, create 6.0 x1, attach 0.2 x1); ActionBarContainer 1 ms (measure 0.0 x2, layout 0.0 x1, create 1.6 x1, attach 0.0 x1)
2026-12-21 16:14:11.655 OpenVPN[36066:318997] perf: flat views 26, turned real: children 3, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
2026-12-21 16:14:11.659 OpenVPN[36066:318997] perf: image image -> ic_baseline_add_circle_outline_24.png
2026-12-21 16:14:11.663 OpenVPN[36066:318997] perf: image image -> ic_baseline_archive_24.png
2026-12-21 16:14:12.119 OpenVPN[36066:318997] perf: 3 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 539.7 ms, runtime work 3922 us avg, 7841 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 539.7 ms, work max 7841 us
2026-12-21 16:14:12.797 OpenVPN[36066:320017] perf: warmed 82 view classes in 3 ms (background)
2026-12-21 16:14:13.260 OpenVPN[36066:318997] ax: check ok, 6 views hold painted text, 7 elements
2026-12-21 16:14:13.946 OpenVPN[36066:318997] perf: text input warmed in 141 ms
2026-12-21 16:14:13.962 OpenVPN[36066:318997] perf: stall 161 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 161 ms
2026-12-21 16:14:15.255 OpenVPN[36066:319937] perf: warmed fallback fonts in 906 ms (background), each ms: 273 156 18 8 5 23 0 6 5 7 2 1 1 2 10 0 1 0
2026-12-21 16:14:17.252 OpenVPN[36066:320145] D/ProfileInstaller: Installing profile for de.blinkt.openvpn
## app's system log (last lines, full in sim-applog.log)
2026-12-21 16:14:11.652 Df OpenVPN[36066:4de15] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.openvpn-default  persistentID: 33B8D5FF-918D-47A8-9E16-1292EE165A63
2026-12-21 16:14:11.654 Df OpenVPN[36066:4de15] perf: first frame 13570 ms after launch, 1737 ms after main()
2026-12-21 16:14:11.654 Df OpenVPN[36066:4de15] perf: stall 539 ms = app code (taps, posts) 367 ms (inflating 122 ms, 15 layouts), frame pass 0 ms (measure+layout 141 ms), drawing 228 ms (25 views), other 0 ms
2026-12-21 16:14:11.655 Df OpenVPN[36066:4de15] perf:   by view class (own ms x calls): RecyclerViewImpl 130 ms (measure 0.0 x2, layout 130.0 x1); TabLayout 80 ms (measure 0.0 x2, layout 0.2 x1, create 62.1 x1, attach 18.3 x1); View 12 ms (measure 0.0 x2, layout 0.0 x1, create 12.0 x1, attach 0.1 x1); AppCompatTextView 7 ms (measure 5.9 x27, layout 0.0 x11, create 1.5 x6, attach 0.3 x6); ViewPager2 7 ms (measure 0.0 x2, layout 0.0 x1, create 7.0 x1, attach 0.0 x1); Toolbar 6 ms (measure 0.0 x2, layout 0.0 x1, create 6.0 x1, attach 0.2 x1); ActionBarContainer 1 ms (measure 0.0 x2, layout 0.0 x1, create 1.6 x1, attach 0.0 x1)
2026-12-21 16:14:11.655 Df OpenVPN[36066:4de15] perf: flat views 26, turned real: children 3, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
2026-12-21 16:14:11.659 Df OpenVPN[36066:4de15] perf: image image -> ic_baseline_add_circle_outline_24.png
2026-12-21 16:14:11.663 Df OpenVPN[36066:4de15] perf: image image -> ic_baseline_archive_24.png
2026-12-21 16:14:11.664 Df OpenVPN[36066:4de15] [com.apple.KeyboardArbiter:Client] startConnection
2026-12-21 16:14:11.665 Df OpenVPN[36066:4de15] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.openvpn-default  persistentID: 33B8D5FF-918D-47A8-9E16-1292EE165A63
2026-12-21 16:14:11.677 Df OpenVPN[36066:4de15] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.openvpn-default  persistentID: 33B8D5FF-918D-47A8-9E16-1292EE165A63
2026-12-21 16:14:11.678 Df OpenVPN[36066:4de15] [com.apple.KeyboardArbiter:Client] handleKeyboardChange: set currentKeyboard:N (wasKeyboard:N)
2026-12-21 16:14:11.679 Df OpenVPN[36066:4de15] [com.apple.UIKit:KeyboardSceneDelegate] forceReloadInputViews
2026-12-21 16:14:11.679 Df OpenVPN[36066:4de15] [com.apple.UIKit:KeyboardSceneDelegate] Reloading input views for: <(null): 0x0; > force: 1
2026-12-21 16:14:11.683 Df OpenVPN[36066:4de15] [com.apple.UIKit:KeyboardArbiterClientLog] isWritingToolsHandlingKeyboardTracking:Y (WT ready:Y, Arbiter ready:Y)
2026-12-21 16:14:11.721 Df OpenVPN[36066:4de15] [com.apple.network:activity] <nw_activity 50:1 [2C22849C-A831-4D8E-96F8-22927709063C] (global parent) (reporting strategy default) complete (reason success)> complete with reason 2 (success), duration 9098ms
2026-12-21 16:14:11.721 Df OpenVPN[36066:4de15] [com.apple.network:activity] <nw_activity 50:2 [4FBCD36B-9B2D-4022-898E-3C3A3B8330E4] (reporting strategy default) complete (reason success)> complete with reason 2 (success), duration 9098ms
2026-12-21 16:14:11.722 Df OpenVPN[36066:4de15] [com.apple.network:activity] Unsetting the global parent activity <nw_activity 50:1 [2C22849C-A831-4D8E-96F8-22927709063C] (global parent) (reporting strategy default) complete (reason success)>
2026-12-21 16:14:11.722 Df OpenVPN[36066:4de15] [com.apple.network:activity] Unset the global parent activity
2026-12-21 16:14:12.119 Df OpenVPN[36066:4de15] perf: 3 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 539.7 ms, runtime work 3922 us avg, 7841 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 539.7 ms, work max 7841 us
2026-12-21 16:14:12.797 Df OpenVPN[36066:4e211] perf: warmed 82 view classes in 3 ms (background)
2026-12-21 16:14:13.260 Df OpenVPN[36066:4de15] ax: check ok, 6 views hold painted text, 7 elements
2026-12-21 16:14:13.945 Df OpenVPN[36066:4de15] perf: text input warmed in 141 ms
2026-12-21 16:14:13.962 Df OpenVPN[36066:4de15] perf: stall 161 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 161 ms
2026-12-21 16:14:15.255 Df OpenVPN[36066:4e1c1] perf: warmed fallback fonts in 906 ms (background), each ms: 273 156 18 8 5 23 0 6 5 7 2 1 1 2 10 0 1 0
2026-12-21 16:14:17.252 Df OpenVPN[36066:4e291] D/ProfileInstaller: Installing profile for de.blinkt.openvpn
## where the time went
+0s start
+13s signed
+26s booted, home screen up
+30s installed
+36s launched
+89s watched 45s
+98s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+6s] AXe ready: v2.3.0-dirty
[+26s] Pillow ready
[+79s] frames.swift compiled
[+79s] all ready
