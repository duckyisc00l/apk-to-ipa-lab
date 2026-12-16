SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.libreofficeviewer (LibreOfficeViewer)
simulator: iPhone SE D4A45A9C-542C-41D1-95B4-4C3985FCF877
Mach-O 64-bit executable x86_64
com.duckyisc00l.libreofficeviewer: 48365
launched (try 1)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:12: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:13: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:21: droid-missing: ContentResolver.query null://null   [x2 similar]
sim-applog.log:38: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:127: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:128: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: probe on
perf: image FloatingActionButton#7f090107 -> ic_add_24dp.png
perf: image FloatingActionButton#7f0901bc -> writer.png
perf: image FloatingActionButton#7f0901ba -> impress.png
perf: image FloatingActionButton#7f0901b6 -> calc.png
perf: image FloatingActionButton#7f0901b8 -> draw.png
perf: image AppCompatImageView#ffffffff -> ic_launcher.png
perf: image FloatingActionButton#7f090107 -> ic_add_24dp.png
perf: image FloatingActionButton#7f0901bc -> writer.png
perf: image FloatingActionButton#7f0901ba -> impress.png
perf: image FloatingActionButton#7f0901b6 -> calc.png
perf: image FloatingActionButton#7f0901b8 -> draw.png
perf: image AppCompatImageView#ffffffff -> ic_launcher.png
perf: first text measure on the main thread 0 ms
perf: image image -> ic_folder_48dp.png
perf: warmed the main font in 76 ms (background, from main())
perf: first frame 8075 ms after launch, 1080 ms after main()
perf: stall 347 ms = app code (taps, posts) 231 ms (inflating 175 ms, 3 layouts), frame pass 0 ms (measure+layout 5 ms), drawing 141 ms (22 views), other 0 ms
perf:   by view class (own ms x calls): MaterialToolbar 67 ms (measure 0.0 x2, layout 0.2 x1, create 8.1 x2, attach 59.3 x2); DrawerLayout 34 ms (measure 0.0 x2, layout 0.0 x1, create 4.5 x2, attach 29.5 x2); FloatingActionButton 20 ms (measure 0.3 x10, layout 0.0 x5, create 13.9 x10, attach 5.8 x10); AppCompatTextView 19 ms (measure 1.3 x14, layout 0.0 x7, create 15.1 x12, attach 2.7 x12); RecyclerView 16 ms (measure 0.3 x2, layout 0.0 x1, create 15.7 x2, attach 0.5 x2); LinearLayout 3 ms (measure 0.0 x12, layout 0.3 x6, create 1.3 x10, attach 1.8 x10); NestedScrollView 3 ms (measure 0.0 x2, layout 0.0 x1, create 1.9 x2, attach 1.0 x2); AppCompatButton 2 ms (measure 0.0 x2, layout 0.5 x1, create 1.5 x2, attach 0.8 x2)
perf: flat views 20, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 2 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 347.8 ms, runtime work 2 us avg, 2 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 347.8 ms, work max 2 us
perf: warmed 82 view classes in 25 ms (background)
perf: text input warmed in 56 ms
perf: stall 61 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 61 ms
perf: warmed fallback fonts in 682 ms (background), each ms: 147 81 20 6 5 17 0 3 1 10 4 4 3 1 1 0 1 0
## last lines of the app's output
2026-12-16 02:26:22.781 LibreOfficeViewer[48365:1643048] netcheck: CertificateFactory X509 ok (java.security.cert.CertificateFactory@1d2e5330)
2026-12-16 02:26:22.877 LibreOfficeViewer[48365:1643048] netcheck: KeyStore AndroidCAStore ok (161 entries)
2026-12-16 02:26:22.882 LibreOfficeViewer[48365:1643048] netcheck: KeyStore BKS ok (0 entries)
2026-12-16 02:26:22.899 LibreOfficeViewer[48365:1642244] You've implemented -[<UIApplicationDelegate> application:didReceiveRemoteNotification:fetchCompletionHandler:], but you still need to add "remote-notification" to the list of your supported UIBackgroundModes in your Info.plist.
2026-12-16 02:26:23.280 LibreOfficeViewer[48365:1642244] droid: start org.documentfoundation.libreoffice density 2.0 screen 750x1294
2026-12-16 02:26:23.302 LibreOfficeViewer[48365:1642244] droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
2026-12-16 02:26:23.308 LibreOfficeViewer[48365:1643048] netcheck: trust manager com.android.org.conscrypt.TrustManagerImpl issuers=161
2026-12-16 02:26:23.451 LibreOfficeViewer[48365:1642244] D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
2026-12-16 02:26:23.480 LibreOfficeViewer[48365:1642244] D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
2026-12-16 02:26:23.488 LibreOfficeViewer[48365:1642244] I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
2026-12-16 02:26:23.626 LibreOfficeViewer[48365:1642244] perf: image FloatingActionButton#7f090107 -> ic_add_24dp.png
2026-12-16 02:26:23.628 LibreOfficeViewer[48365:1642244] perf: image FloatingActionButton#7f0901bc -> writer.png
2026-12-16 02:26:23.630 LibreOfficeViewer[48365:1642244] perf: image FloatingActionButton#7f0901ba -> impress.png
2026-12-16 02:26:23.637 LibreOfficeViewer[48365:1642244] perf: image FloatingActionButton#7f0901b6 -> calc.png
2026-12-16 02:26:23.639 LibreOfficeViewer[48365:1642244] perf: image FloatingActionButton#7f0901b8 -> draw.png
2026-12-16 02:26:23.641 LibreOfficeViewer[48365:1642244] perf: image AppCompatImageView#ffffffff -> ic_launcher.png
2026-12-16 02:26:23.642 LibreOfficeViewer[48365:1642244] droid-missing: ContentResolver.query null://null
2026-12-16 02:26:23.647 LibreOfficeViewer[48365:1642244] D/LibreOfficeUIActivity: onResume
2026-12-16 02:26:23.648 LibreOfficeViewer[48365:1642244] I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
2026-12-16 02:26:23.654 LibreOfficeViewer[48365:1642244] perf: image FloatingActionButton#7f090107 -> ic_add_24dp.png
2026-12-16 02:26:23.656 LibreOfficeViewer[48365:1642244] perf: image FloatingActionButton#7f0901bc -> writer.png
2026-12-16 02:26:23.657 LibreOfficeViewer[48365:1642244] perf: image FloatingActionButton#7f0901ba -> impress.png
2026-12-16 02:26:23.659 LibreOfficeViewer[48365:1642244] perf: image FloatingActionButton#7f0901b6 -> calc.png
2026-12-16 02:26:23.662 LibreOfficeViewer[48365:1642244] perf: image FloatingActionButton#7f0901b8 -> draw.png
2026-12-16 02:26:23.663 LibreOfficeViewer[48365:1642244] perf: image AppCompatImageView#ffffffff -> ic_launcher.png
2026-12-16 02:26:23.673 LibreOfficeViewer[48365:1642244] perf: first text measure on the main thread 0 ms
2026-12-16 02:26:23.676 LibreOfficeViewer[48365:1642244] perf: image image -> ic_folder_48dp.png
2026-12-16 02:26:23.678 LibreOfficeViewer[48365:1642244] frames: display link silent, using timers at 60 Hz
2026-12-16 02:26:23.710 LibreOfficeViewer[48365:1643078] perf: warmed the main font in 76 ms (background, from main())
2026-12-16 02:26:23.794 LibreOfficeViewer[48365:1642244] perf: first frame 8075 ms after launch, 1080 ms after main()
2026-12-16 02:26:23.794 LibreOfficeViewer[48365:1642244] perf: stall 347 ms = app code (taps, posts) 231 ms (inflating 175 ms, 3 layouts), frame pass 0 ms (measure+layout 5 ms), drawing 141 ms (22 views), other 0 ms
2026-12-16 02:26:23.795 LibreOfficeViewer[48365:1642244] perf:   by view class (own ms x calls): MaterialToolbar 67 ms (measure 0.0 x2, layout 0.2 x1, create 8.1 x2, attach 59.3 x2); DrawerLayout 34 ms (measure 0.0 x2, layout 0.0 x1, create 4.5 x2, attach 29.5 x2); FloatingActionButton 20 ms (measure 0.3 x10, layout 0.0 x5, create 13.9 x10, attach 5.8 x10); AppCompatTextView 19 ms (measure 1.3 x14, layout 0.0 x7, create 15.1 x12, attach 2.7 x12); RecyclerView 16 ms (measure 0.3 x2, layout 0.0 x1, create 15.7 x2, attach 0.5 x2); LinearLayout 3 ms (measure 0.0 x12, layout 0.3 x6, create 1.3 x10, attach 1.8 x10); NestedScrollView 3 ms (measure 0.0 x2, layout 0.0 x1, create 1.9 x2, attach 1.0 x2); AppCompatButton 2 ms (measure 0.0 x2, layout 0.5 x1, create 1.5 x2, attach 0.8 x2)
2026-12-16 02:26:23.795 LibreOfficeViewer[48365:1642244] perf: flat views 20, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
2026-12-16 02:26:24.449 LibreOfficeViewer[48365:1642244] perf: 2 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 347.8 ms, runtime work 2 us avg, 2 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 347.8 ms, work max 2 us
2026-12-16 02:26:24.999 LibreOfficeViewer[48365:1643167] perf: warmed 82 view classes in 25 ms (background)
2026-12-16 02:26:25.839 LibreOfficeViewer[48365:1642244] ax: check ok, 6 views hold painted text, 14 elements
2026-12-16 02:26:26.388 LibreOfficeViewer[48365:1642244] perf: text input warmed in 56 ms
2026-12-16 02:26:26.393 LibreOfficeViewer[48365:1642244] perf: stall 61 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 61 ms
2026-12-16 02:26:27.393 LibreOfficeViewer[48365:1643078] perf: warmed fallback fonts in 682 ms (background), each ms: 147 81 20 6 5 17 0 3 1 10 4 4 3 1 1 0 1 0
2026-12-16 02:26:29.626 LibreOfficeViewer[48365:1643371] D/ProfileInstaller: Installing profile for org.documentfoundation.libreoffice
## app's system log (last lines, full in sim-applog.log)
2026-12-16 02:26:23.710 Df LibreOfficeViewer[48365:191246] perf: warmed the main font in 76 ms (background, from main())
2026-12-16 02:26:23.794 Df LibreOfficeViewer[48365:190f04] perf: first frame 8075 ms after launch, 1080 ms after main()
2026-12-16 02:26:23.794 Df LibreOfficeViewer[48365:190f04] perf: stall 347 ms = app code (taps, posts) 231 ms (inflating 175 ms, 3 layouts), frame pass 0 ms (measure+layout 5 ms), drawing 141 ms (22 views), other 0 ms
2026-12-16 02:26:23.795 Df LibreOfficeViewer[48365:190f04] perf:   by view class (own ms x calls): MaterialToolbar 67 ms (measure 0.0 x2, layout 0.2 x1, create 8.1 x2, attach 59.3 x2); DrawerLayout 34 ms (measure 0.0 x2, layout 0.0 x1, create 4.5 x2, attach 29.5 x2); FloatingActionButton 20 ms (measure 0.3 x10, layout 0.0 x5, create 13.9 x10, attach 5.8 x10); AppCompatTextView 19 ms (measure 1.3 x14, layout 0.0 x7, create 15.1 x12, attach 2.7 x12); RecyclerView 16 ms (measure 0.3 x2, layout 0.0 x1, create 15.7 x2, attach 0.5 x2); LinearLayout 3 ms (measure 0.0 x12, layout 0.3 x6, create 1.3 x10, attach 1.8 x10); NestedScrollView 3 ms (measure 0.0 x2, layout 0.0 x1, create 1.9 x2, attach 1.0 x2); AppCompatButton 2 ms (measure 0.0 x2, layout 0.5 x1, create 1.5 x2, attach 0.8 x2)
2026-12-16 02:26:23.795 Df LibreOfficeViewer[48365:190f04] perf: flat views 20, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
2026-12-16 02:26:23.797 Df LibreOfficeViewer[48365:190f04] [com.apple.KeyboardArbiter:Client] startConnection
2026-12-16 02:26:23.798 Df LibreOfficeViewer[48365:190f04] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.libreofficeviewer-default  persistentID: 66A4C3B1-E856-41E5-AAFB-A653F4F9E16F
2026-12-16 02:26:23.799 Df LibreOfficeViewer[48365:190f04] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.libreofficeviewer-default  persistentID: 66A4C3B1-E856-41E5-AAFB-A653F4F9E16F
2026-12-16 02:26:23.800 Df LibreOfficeViewer[48365:190f04] [com.apple.KeyboardArbiter:Client] handleKeyboardChange: set currentKeyboard:N (wasKeyboard:N)
2026-12-16 02:26:23.800 Df LibreOfficeViewer[48365:190f04] [com.apple.UIKit:KeyboardSceneDelegate] forceReloadInputViews
2026-12-16 02:26:23.800 Df LibreOfficeViewer[48365:190f04] [com.apple.UIKit:KeyboardSceneDelegate] Reloading input views for: <(null): 0x0; > force: 1
2026-12-16 02:26:23.803 Df LibreOfficeViewer[48365:190f04] [com.apple.UIKit:KeyboardArbiterClientLog] isWritingToolsHandlingKeyboardTracking:Y (WT ready:Y, Arbiter ready:Y)
2026-12-16 02:26:23.836 Df LibreOfficeViewer[48365:190f04] [com.apple.network:activity] <nw_activity 50:1 [C44E9FF4-F8BD-44C6-81F4-8EE4C782EF5B] (global parent) (reporting strategy default) complete (reason success)> complete with reason 2 (success), duration 6070ms
2026-12-16 02:26:23.836 Df LibreOfficeViewer[48365:190f04] [com.apple.network:activity] <nw_activity 50:2 [F580CD64-02BF-45AE-B8C8-6E6F770829BD] (reporting strategy default) complete (reason success)> complete with reason 2 (success), duration 6070ms
2026-12-16 02:26:23.836 Df LibreOfficeViewer[48365:190f04] [com.apple.network:activity] Unsetting the global parent activity <nw_activity 50:1 [C44E9FF4-F8BD-44C6-81F4-8EE4C782EF5B] (global parent) (reporting strategy default) complete (reason success)>
2026-12-16 02:26:23.836 Df LibreOfficeViewer[48365:190f04] [com.apple.network:activity] Unset the global parent activity
2026-12-16 02:26:23.884 A  LibreOfficeViewer[48365:191232] (RunningBoardServices) didChangeInheritances
2026-12-16 02:26:23.990 A  LibreOfficeViewer[48365:191234] (RunningBoardServices) didChangeInheritances
2026-12-16 02:26:24.449 Df LibreOfficeViewer[48365:190f04] perf: 2 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 347.8 ms, runtime work 2 us avg, 2 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 347.8 ms, work max 2 us
2026-12-16 02:26:24.999 Df LibreOfficeViewer[48365:19129f] perf: warmed 82 view classes in 25 ms (background)
2026-12-16 02:26:25.838 Df LibreOfficeViewer[48365:190f04] ax: check ok, 6 views hold painted text, 14 elements
2026-12-16 02:26:26.388 Df LibreOfficeViewer[48365:190f04] perf: text input warmed in 56 ms
2026-12-16 02:26:26.393 Df LibreOfficeViewer[48365:190f04] perf: stall 61 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 61 ms
2026-12-16 02:26:27.393 Df LibreOfficeViewer[48365:191246] perf: warmed fallback fonts in 682 ms (background), each ms: 147 81 20 6 5 17 0 3 1 10 4 4 3 1 1 0 1 0
2026-12-16 02:26:29.626 Df LibreOfficeViewer[48365:19136b] D/ProfileInstaller: Installing profile for org.documentfoundation.libreoffice
## where the time went
+0s start
+12s signed
+21s booted, home screen up
+24s installed
+27s launched
+77s watched 45s
+83s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+2s] AXe ready: v2.3.0-dirty
[+13s] Pillow ready
[+31s] frames.swift compiled
[+31s] all ready
