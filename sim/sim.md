SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.fossifygalleryflat (FossifyGalleryFlat)
simulator: iPhone SE D4A45A9C-542C-41D1-95B4-4C3985FCF877
Mach-O 64-bit executable x86_64
com.duckyisc00l.fossifygalleryflat: 33255
launched (try 1)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:8: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:11: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-applog.log:20: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:143: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:144: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: probe on
perf: warmed the main font in 943 ms (background)
perf: image AppCompatImageView#7f090567 -> ic_search_vector.png
perf: image image -> ic_camera_vector.png
perf: image image -> ic_files_vector.png
perf: media query file 0 rows in 9 ms
perf: media query file 0 rows in 1 ms
perf: image w4#ffffffff -> ic_three_dots_vector.png
perf: media query file 0 rows in 0 ms
perf: media query file 0 rows in 1 ms
perf: media query file 1 rows in 1 ms
perf: media query file 1 rows in 0 ms
perf: media query file 1 rows in 0 ms
perf: media query file 0 rows in 3 ms
perf: media query file 0 rows in 3 ms
perf: slow draw 164 ms in android.widget.FrameLayout#ffffffff 0x0
perf: first frame 119712 ms after launch, 2888 ms after main()
perf: stall 54 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 15 ms (26 views), other 38 ms
perf: stall 127 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 127 ms
perf: 2 frames, main thread stalls 3 over 16.7 ms, 2 over 50 ms, longest 127.1 ms, runtime work 2596 us avg, 4967 us max | so far 1 s drawing, 3 stalls, 2 over 50 ms, longest 127.1 ms, work max 4967 us
perf: stall 112 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 112 ms
perf: text input warmed in 152 ms
perf: stall 157 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 157 ms
perf: stall 74 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 74 ms
perf: stall 83 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 83 ms
perf: warmed fallback fonts in 7136 ms (background), each ms: 4287 1501 367 20 155 73 0 3 2 524 6 101 71 14 1 0 1 0
perf: warmed 90 view classes in 17088 ms (background)
perf: stall 64 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 64 ms
perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
perf: stall 79 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 79 ms
## last lines of the app's output
2026-12-14 19:36:32.963 FossifyGalleryFlat[33255:89773] netcheck: CertPathValidator PKIX ok (java.security.cert.CertPathValidator@1a31cdb0)
2026-12-14 19:36:32.964 FossifyGalleryFlat[33255:89773] netcheck: CertificateFactory X509 ok (java.security.cert.CertificateFactory@1a31c990)
2026-12-14 19:36:33.122 FossifyGalleryFlat[33255:89672] droid: start org.fossify.gallery density 2.0 screen 750x1294
2026-12-14 19:36:33.194 FossifyGalleryFlat[33255:89780] perf: warmed the main font in 943 ms (background)
2026-12-14 19:36:33.303 FossifyGalleryFlat[33255:89672] D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
2026-12-14 19:36:33.397 FossifyGalleryFlat[33255:89672] I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
2026-12-14 19:36:33.452 FossifyGalleryFlat[33255:89672] perf: image AppCompatImageView#7f090567 -> ic_search_vector.png
2026-12-14 19:36:33.670 FossifyGalleryFlat[33255:89672] D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
2026-12-14 19:36:33.715 FossifyGalleryFlat[33255:89672] perf: image image -> ic_camera_vector.png
2026-12-14 19:36:33.716 FossifyGalleryFlat[33255:89672] perf: image image -> ic_files_vector.png
2026-12-14 19:36:33.738 FossifyGalleryFlat[33255:89819] perf: media query file 0 rows in 9 ms
2026-12-14 19:36:33.740 FossifyGalleryFlat[33255:89819] perf: media query file 0 rows in 1 ms
2026-12-14 19:36:33.745 FossifyGalleryFlat[33255:89672] perf: image w4#ffffffff -> ic_three_dots_vector.png
2026-12-14 19:36:34.121 FossifyGalleryFlat[33255:89773] netcheck: KeyStore AndroidCAStore ok (161 entries)
2026-12-14 19:36:34.137 FossifyGalleryFlat[33255:89773] netcheck: KeyStore BKS ok (0 entries)
2026-12-14 19:36:34.176 FossifyGalleryFlat[33255:89849] perf: media query file 0 rows in 0 ms
2026-12-14 19:36:34.192 FossifyGalleryFlat[33255:89849] perf: media query file 0 rows in 1 ms
2026-12-14 19:36:34.193 FossifyGalleryFlat[33255:89849] perf: media query file 1 rows in 1 ms
2026-12-14 19:36:34.195 FossifyGalleryFlat[33255:89849] perf: media query file 1 rows in 0 ms
2026-12-14 19:36:34.197 FossifyGalleryFlat[33255:89849] perf: media query file 1 rows in 0 ms
2026-12-14 19:36:34.202 FossifyGalleryFlat[33255:89849] perf: media query file 0 rows in 3 ms
2026-12-14 19:36:34.210 FossifyGalleryFlat[33255:89849] perf: media query file 0 rows in 3 ms
2026-12-14 19:36:34.527 FossifyGalleryFlat[33255:89672] perf: slow draw 164 ms in android.widget.FrameLayout#ffffffff 0x0
2026-12-14 19:36:34.884 FossifyGalleryFlat[33255:89672] frames: display link silent, using timers at 60 Hz
2026-12-14 19:36:34.904 FossifyGalleryFlat[33255:89672] perf: first frame 119712 ms after launch, 2888 ms after main()
2026-12-14 19:36:34.959 FossifyGalleryFlat[33255:89672] perf: stall 54 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 15 ms (26 views), other 38 ms
2026-12-14 19:36:35.110 FossifyGalleryFlat[33255:89773] netcheck: trust manager com.android.org.conscrypt.TrustManagerImpl issuers=161
2026-12-14 19:36:35.119 FossifyGalleryFlat[33255:89672] perf: stall 127 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 127 ms
2026-12-14 19:36:35.888 FossifyGalleryFlat[33255:89672] perf: 2 frames, main thread stalls 3 over 16.7 ms, 2 over 50 ms, longest 127.1 ms, runtime work 2596 us avg, 4967 us max | so far 1 s drawing, 3 stalls, 2 over 50 ms, longest 127.1 ms, work max 4967 us
2026-12-14 19:36:36.901 FossifyGalleryFlat[33255:89672] perf: stall 112 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 112 ms
2026-12-14 19:36:37.408 FossifyGalleryFlat[33255:89672] perf: text input warmed in 152 ms
2026-12-14 19:36:37.408 FossifyGalleryFlat[33255:89672] perf: stall 157 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 157 ms
2026-12-14 19:36:37.483 FossifyGalleryFlat[33255:89672] perf: stall 74 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 74 ms
2026-12-14 19:36:37.568 FossifyGalleryFlat[33255:89672] perf: stall 83 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 83 ms
2026-12-14 19:36:40.165 FossifyGalleryFlat[33255:90020] D/ProfileInstaller: Installing profile for org.fossify.gallery
2026-12-14 19:36:43.389 FossifyGalleryFlat[33255:89780] perf: warmed fallback fonts in 7136 ms (background), each ms: 4287 1501 367 20 155 73 0 3 2 524 6 101 71 14 1 0 1 0
2026-12-14 19:36:52.820 FossifyGalleryFlat[33255:89813] perf: warmed 90 view classes in 17088 ms (background)
2026-12-14 19:37:00.368 FossifyGalleryFlat[33255:89672] perf: stall 64 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 64 ms
2026-12-14 19:37:00.403 FossifyGalleryFlat[33255:89672] perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
2026-12-14 19:37:46.412 FossifyGalleryFlat[33255:89672] perf: stall 79 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 79 ms
## app's system log (last lines, full in sim-applog.log)
2026-12-14 19:36:34.959 Df FossifyGalleryFlat[33255:15e48] perf: stall 54 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 15 ms (26 views), other 38 ms
2026-12-14 19:36:34.960 Df FossifyGalleryFlat[33255:15e48] [com.apple.KeyboardArbiter:Client] handleKeyboardChange: set currentKeyboard:N (wasKeyboard:N)
2026-12-14 19:36:34.960 Df FossifyGalleryFlat[33255:15e48] [com.apple.UIKit:KeyboardSceneDelegate] forceReloadInputViews
2026-12-14 19:36:34.960 Df FossifyGalleryFlat[33255:15e48] [com.apple.UIKit:KeyboardSceneDelegate] Reloading input views for: <(null): 0x0; > force: 1
2026-12-14 19:36:34.967 Df FossifyGalleryFlat[33255:15e48] [com.apple.UIKit:KeyboardArbiterClientLog] isWritingToolsHandlingKeyboardTracking:Y (WT ready:Y, Arbiter ready:Y)
2026-12-14 19:36:35.109 Df FossifyGalleryFlat[33255:15ead] netcheck: trust manager com.android.org.conscrypt.TrustManagerImpl issuers=161
2026-12-14 19:36:35.119 Df FossifyGalleryFlat[33255:15e48] perf: stall 127 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 127 ms
2026-12-14 19:36:35.203 Df FossifyGalleryFlat[33255:15e48] [com.apple.network:activity] <nw_activity 50:1 [F9081E50-B99F-48D7-AC20-52FEBCD976DD] (global parent) (reporting strategy default) complete (reason success)> complete with reason 2 (success), duration 28377ms
2026-12-14 19:36:35.203 Df FossifyGalleryFlat[33255:15e48] [com.apple.network:activity] <nw_activity 50:2 [D2F27AA4-EF52-46A9-BE2E-CCEDDEE67333] (reporting strategy default) complete (reason success)> complete with reason 2 (success), duration 28376ms
2026-12-14 19:36:35.203 Df FossifyGalleryFlat[33255:15e48] [com.apple.network:activity] Unsetting the global parent activity <nw_activity 50:1 [F9081E50-B99F-48D7-AC20-52FEBCD976DD] (global parent) (reporting strategy default) complete (reason success)>
2026-12-14 19:36:35.203 Df FossifyGalleryFlat[33255:15e48] [com.apple.network:activity] Unset the global parent activity
2026-12-14 19:36:35.888 Df FossifyGalleryFlat[33255:15e48] perf: 2 frames, main thread stalls 3 over 16.7 ms, 2 over 50 ms, longest 127.1 ms, runtime work 2596 us avg, 4967 us max | so far 1 s drawing, 3 stalls, 2 over 50 ms, longest 127.1 ms, work max 4967 us
2026-12-14 19:36:36.885 Df FossifyGalleryFlat[33255:15e48] perf: stall 112 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 112 ms
2026-12-14 19:36:37.408 Df FossifyGalleryFlat[33255:15e48] perf: text input warmed in 152 ms
2026-12-14 19:36:37.408 Df FossifyGalleryFlat[33255:15e48] perf: stall 157 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 157 ms
2026-12-14 19:36:37.483 Df FossifyGalleryFlat[33255:15e48] perf: stall 74 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 74 ms
2026-12-14 19:36:37.567 Df FossifyGalleryFlat[33255:15e48] perf: stall 83 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 83 ms
2026-12-14 19:36:40.165 Df FossifyGalleryFlat[33255:15fa4] D/ProfileInstaller: Installing profile for org.fossify.gallery
2026-12-14 19:36:43.389 Df FossifyGalleryFlat[33255:15eb4] perf: warmed fallback fonts in 7136 ms (background), each ms: 4287 1501 367 20 155 73 0 3 2 524 6 101 71 14 1 0 1 0
2026-12-14 19:36:52.820 Df FossifyGalleryFlat[33255:15ed5] perf: warmed 90 view classes in 17088 ms (background)
2026-12-14 19:37:00.350 Df FossifyGalleryFlat[33255:15e48] perf: stall 64 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 64 ms
2026-12-14 19:37:00.403 Df FossifyGalleryFlat[33255:15e48] perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
2026-12-14 19:37:09.667 Df FossifyGalleryFlat[33255:15e48] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.fossifygalleryflat-default  persistentID: 0ACA3C14-CDDD-4011-8A9E-9D36FCB5E712
2026-12-14 19:37:14.585 Df FossifyGalleryFlat[33255:15e48] [com.apple.KeyboardArbiter:Client] RX sceneBecameFocused:(null)
2026-12-14 19:37:46.412 Df FossifyGalleryFlat[33255:15e48] perf: stall 79 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 79 ms
## where the time went
+0s start
+21s signed
+405s booted, home screen up
+583s installed
+703s launched
+793s watched 30s
+852s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+4s] AXe ready: v2.3.0-dirty
[+22s] Pillow ready
[+74s] frames.swift compiled
[+74s] all ready
