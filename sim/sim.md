SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.fossifygallery (FossifyGallery)
simulator: iPhone SE D4A45A9C-542C-41D1-95B4-4C3985FCF877
Mach-O 64-bit executable x86_64
com.duckyisc00l.fossifygallery: 18484
launched (try 1)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-console.log:9: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:13: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-applog.log:36: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:142: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:143: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: probe on
perf: image AppCompatImageView#7f090567 -> ic_search_vector.png
perf: image image -> ic_camera_vector.png
perf: image image -> ic_files_vector.png
perf: media query file 0 rows in 6 ms
perf: media query file 0 rows in 0 ms
perf: image w4#ffffffff -> ic_three_dots_vector.png
perf: media query file 0 rows in 1 ms
perf: media query file 0 rows in 1 ms
perf: media query file 1 rows in 1 ms
perf: media query file 1 rows in 1 ms
perf: media query file 1 rows in 1 ms
perf: media query file 0 rows in 1 ms
perf: media query file 0 rows in 3 ms
perf: slow draw 137 ms in android.widget.FrameLayout#ffffffff 0x0
perf: first frame 8701 ms after launch, 1806 ms after main()
perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 4 ms (29 views), other 48 ms
perf: 2 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 53.2 ms, runtime work 11801 us avg, 23393 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 53.2 ms, work max 23393 us
perf: warmed 90 view classes in 819 ms (background)
perf: text input warmed in 121 ms
perf: stall 127 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 127 ms
perf: stall 121 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 121 ms
perf: stall 81 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 81 ms
## last lines of the app's output
2026-12-14 19:35:35.619 FossifyGallery[18484:55197] perf: probe on
Loading class 'java.util.logging.ConsoleHandler' failed
java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
2026-12-14 19:35:35.676 FossifyGallery[18484:55234] netcheck: CertPathValidator PKIX ok (java.security.cert.CertPathValidator@17854540)
2026-12-14 19:35:35.677 FossifyGallery[18484:55234] netcheck: CertificateFactory X509 ok (java.security.cert.CertificateFactory@17854120)
2026-12-14 19:35:36.296 FossifyGallery[18484:55234] netcheck: KeyStore AndroidCAStore ok (161 entries)
2026-12-14 19:35:36.297 FossifyGallery[18484:55234] netcheck: KeyStore BKS ok (0 entries)
2026-12-14 19:35:36.441 FossifyGallery[18484:55197] droid: start org.fossify.gallery density 2.0 screen 750x1294
2026-12-14 19:35:36.608 FossifyGallery[18484:55197] D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
2026-12-14 19:35:36.633 FossifyGallery[18484:55197] I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
2026-12-14 19:35:36.663 FossifyGallery[18484:55197] perf: image AppCompatImageView#7f090567 -> ic_search_vector.png
2026-12-14 19:35:36.823 FossifyGallery[18484:55234] netcheck: trust manager com.android.org.conscrypt.TrustManagerImpl issuers=161
2026-12-14 19:35:36.713 FossifyGallery[18484:55197] D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
2026-12-14 19:35:36.861 FossifyGallery[18484:55197] perf: image image -> ic_camera_vector.png
2026-12-14 19:35:36.862 FossifyGallery[18484:55197] perf: image image -> ic_files_vector.png
2026-12-14 19:35:36.896 FossifyGallery[18484:55260] perf: media query file 0 rows in 6 ms
2026-12-14 19:35:36.897 FossifyGallery[18484:55260] perf: media query file 0 rows in 0 ms
2026-12-14 19:35:36.904 FossifyGallery[18484:55197] perf: image w4#ffffffff -> ic_three_dots_vector.png
2026-12-14 19:35:37.167 FossifyGallery[18484:55263] perf: media query file 0 rows in 1 ms
2026-12-14 19:35:37.176 FossifyGallery[18484:55263] perf: media query file 0 rows in 1 ms
2026-12-14 19:35:37.177 FossifyGallery[18484:55263] perf: media query file 1 rows in 1 ms
2026-12-14 19:35:37.179 FossifyGallery[18484:55263] perf: media query file 1 rows in 1 ms
2026-12-14 19:35:37.182 FossifyGallery[18484:55263] perf: media query file 1 rows in 1 ms
2026-12-14 19:35:37.185 FossifyGallery[18484:55263] perf: media query file 0 rows in 1 ms
2026-12-14 19:35:37.191 FossifyGallery[18484:55263] perf: media query file 0 rows in 3 ms
2026-12-14 19:35:37.268 FossifyGallery[18484:55197] perf: slow draw 137 ms in android.widget.FrameLayout#ffffffff 0x0
2026-12-14 19:35:37.388 FossifyGallery[18484:55197] frames: display link silent, using timers at 60 Hz
2026-12-14 19:35:37.420 FossifyGallery[18484:55197] perf: first frame 8701 ms after launch, 1806 ms after main()
2026-12-14 19:35:37.473 FossifyGallery[18484:55197] perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 4 ms (29 views), other 48 ms
2026-12-14 19:35:38.388 FossifyGallery[18484:55197] perf: 2 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 53.2 ms, runtime work 11801 us avg, 23393 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 53.2 ms, work max 23393 us
2026-12-14 19:35:39.324 FossifyGallery[18484:55257] perf: warmed 90 view classes in 819 ms (background)
2026-12-14 19:35:40.245 FossifyGallery[18484:55197] perf: text input warmed in 121 ms
2026-12-14 19:35:40.246 FossifyGallery[18484:55197] perf: stall 127 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 127 ms
2026-12-14 19:35:43.025 FossifyGallery[18484:55676] D/ProfileInstaller: Installing profile for org.fossify.gallery
2026-12-14 19:36:49.864 FossifyGallery[18484:55197] perf: stall 121 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 121 ms
2026-12-14 19:36:50.711 FossifyGallery[18484:55197] perf: stall 81 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 81 ms
## app's system log (last lines, full in sim-applog.log)
2026-12-14 19:35:37.221 Df FossifyGallery[18484:d79d] [com.apple.UIKit:Application] Deactivation reason removed: 5; deactivation reasons: 32 -> 0; animating application lifecycle event: 0
2026-12-14 19:35:37.246 Df FossifyGallery[18484:d79d] perf: first frame 8701 ms after launch, 1806 ms after main()
2026-12-14 19:35:37.269 Df FossifyGallery[18484:d79d] [com.apple.KeyboardArbiter:Client] startConnection
2026-12-14 19:35:37.270 Df FossifyGallery[18484:d79d] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.fossifygallery-default  persistentID: 3944756C-1ACE-4B12-9673-5321EB026AAC
2026-12-14 19:35:37.299 Df FossifyGallery[18484:d79d] perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 4 ms (29 views), other 48 ms
2026-12-14 19:35:37.302 Df FossifyGallery[18484:d79d] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.fossifygallery-default  persistentID: 3944756C-1ACE-4B12-9673-5321EB026AAC
2026-12-14 19:35:37.305 Df FossifyGallery[18484:d79d] [com.apple.KeyboardArbiter:Client] handleKeyboardChange: set currentKeyboard:N (wasKeyboard:N)
2026-12-14 19:35:37.306 Df FossifyGallery[18484:d79d] [com.apple.UIKit:KeyboardSceneDelegate] forceReloadInputViews
2026-12-14 19:35:37.306 Df FossifyGallery[18484:d79d] [com.apple.UIKit:KeyboardSceneDelegate] Reloading input views for: <(null): 0x0; > force: 1
2026-12-14 19:35:37.310 Df FossifyGallery[18484:d79d] [com.apple.UIKit:KeyboardArbiterClientLog] isWritingToolsHandlingKeyboardTracking:Y (WT ready:Y, Arbiter ready:Y)
2026-12-14 19:35:37.343 Df FossifyGallery[18484:d79d] [com.apple.network:activity] <nw_activity 50:1 [ABAC6D95-6C0D-4A57-811A-840C35F9C196] (global parent) (reporting strategy default) complete (reason success)> complete with reason 2 (success), duration 3444ms
2026-12-14 19:35:37.343 Df FossifyGallery[18484:d79d] [com.apple.network:activity] <nw_activity 50:2 [6C57A922-101A-45D4-A76E-21E78F8BAECA] (reporting strategy default) complete (reason success)> complete with reason 2 (success), duration 3444ms
2026-12-14 19:35:37.343 Df FossifyGallery[18484:d79d] [com.apple.network:activity] Unsetting the global parent activity <nw_activity 50:1 [ABAC6D95-6C0D-4A57-811A-840C35F9C196] (global parent) (reporting strategy default) complete (reason success)>
2026-12-14 19:35:37.343 Df FossifyGallery[18484:d79d] [com.apple.network:activity] Unset the global parent activity
2026-12-14 19:35:37.412 A  FossifyGallery[18484:d7c6] (RunningBoardServices) didChangeInheritances
2026-12-14 19:35:38.214 Df FossifyGallery[18484:d79d] perf: 2 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 53.2 ms, runtime work 11801 us avg, 23393 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 53.2 ms, work max 23393 us
2026-12-14 19:35:39.148 Df FossifyGallery[18484:d7d9] perf: warmed 90 view classes in 819 ms (background)
2026-12-14 19:35:40.070 Df FossifyGallery[18484:d79d] perf: text input warmed in 121 ms
2026-12-14 19:35:40.070 Df FossifyGallery[18484:d79d] perf: stall 127 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 127 ms
2026-12-14 19:35:42.848 Df FossifyGallery[18484:d97c] D/ProfileInstaller: Installing profile for org.fossify.gallery
2026-12-14 19:36:49.651 Df FossifyGallery[18484:d79d] perf: stall 121 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 121 ms
2026-12-14 19:36:50.500 Df FossifyGallery[18484:d79d] perf: stall 81 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 81 ms
2026-12-14 19:37:06.953 A  FossifyGallery[18484:d7c4] (CoreFoundation) Loading Preferences From User Session CFPrefsD
2026-12-14 19:37:07.044 A  FossifyGallery[18484:d7c4] (CoreFoundation) Loading Preferences From User Session CFPrefsD
2026-12-14 19:37:07.123 A  FossifyGallery[18484:d7c4] (CoreFoundation) Loading Preferences From User Session CFPrefsD
## where the time went
+0s start
+101s signed
+406s booted, home screen up
+445s installed
+454s launched
+529s watched 30s
+557s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+3s] AXe ready: v2.3.0-dirty
[+15s] Pillow ready
[+36s] frames.swift compiled
[+36s] all ready
