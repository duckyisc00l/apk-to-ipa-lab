SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.openvpn (OpenVPN)
simulator: iPhone SE D4A45A9C-542C-41D1-95B4-4C3985FCF877
Mach-O 64-bit executable x86_64
com.duckyisc00l.openvpn: 21998
launched (try 1)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-console.log:12: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:14: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-applog.log:36: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:127: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:128: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 1110 ms (background, from main())
perf: main thread busy 703 ms, at: Posix.stat < ForwardingOs.stat:131 < File.isDirectory:529 < TzDataRoboVM.readIndexMulti:178 < TzDataRoboVM.readIndex:144 < TzDataRoboVM.<clinit>:115 < ZoneInfoDB.<clinit>:52 < TimeZone.getDefault:142 < GregorianCalendar.<init>:335 < GregorianCalendar.<init>:294 < Date.getYear:338 < Date.<clinit>:50 < KeyStoreProvider$Entry.<init>:45 < KeyStoreProvider.putSecret:75 < KeyStoreProvider$SecretGen.engineGenerateKey:174 < KeyGenerator.generateKey:173 < MasterKeys.generateKey < MasterKeys.getOrCreate < MasterKey$Builder$Api23Impl.build < MasterKey$Builder.build < ProfileEncryption$Companion.initMasterCryptAlias < ProfileEncryption.initMasterCryptAlias < ProfileManager.checkInstance < ProfileManager.getInstance < VPNProfileList.getPM < VPNProfileList.populateVpnList < VPNProfileList.setListAdapter < VPNProfileList.onCreate
perf: image image -> ic_baseline_receipt_long_24.png
perf: slow draw 174 ms in androidx.appcompat.view.menu.ActionMenuItemView#7f09024a 80x64
perf: first frame 39872 ms after launch, 3135 ms after main()
perf: stall 1151 ms = app code (taps, posts) 869 ms (inflating 403 ms, 15 layouts), frame pass 0 ms (measure+layout 250 ms), drawing 278 ms (25 views), other 3 ms
perf:   by view class (own ms x calls): TabLayout 325 ms (measure 0.0 x2, layout 0.3 x1, create 60.0 x1, attach 265.1 x1); RecyclerViewImpl 231 ms (measure 0.0 x2, layout 231.4 x1); ViewPager2 28 ms (measure 0.0 x2, layout 0.0 x1, create 27.9 x1, attach 0.1 x1); AppCompatTextView 12 ms (measure 6.4 x27, layout 0.0 x11, create 3.9 x6, attach 2.5 x6); Toolbar 11 ms (measure 0.0 x2, layout 0.0 x1, create 10.7 x1, attach 0.3 x1); View 6 ms (measure 0.0 x2, layout 0.0 x1, create 6.8 x1, attach 0.1 x1); ActionBarContainer 2 ms (measure 0.0 x2, layout 0.0 x1, create 2.2 x1, attach 0.0 x1); LinearLayout 2 ms (measure 0.0 x6, layout 0.4 x4, create 0.4 x3, attach 1.3 x3)
perf: 1 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 1151.2 ms, runtime work 0 us avg, 0 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 1151.2 ms, work max 0 us
perf: flat views 26, turned real: children 3, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
perf: image image -> ic_baseline_add_circle_outline_24.png
perf: image image -> ic_baseline_archive_24.png
perf: warmed 82 view classes in 10 ms (background)
perf: 2 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 44.0 ms, runtime work 2846 us avg, 5690 us max | so far 2 s drawing, 4 stalls, 1 over 50 ms, longest 1151.2 ms, work max 5690 us
perf: text input warmed in 504 ms
perf: stall 526 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 526 ms
perf: warmed fallback fonts in 1596 ms (background), each ms: 738 233 35 35 32 53 0 8 27 9 5 3 3 2 7 2 8 0
perf: stall 67 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 67 ms
perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 55 ms
perf: stall 107 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 107 ms
perf: stall 66 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 66 ms
perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
## last lines of the app's output
Loading class 'java.util.logging.ConsoleHandler' failed
java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
2026-12-16 01:42:17.674 OpenVPN[21998:1366413] netcheck: CertPathValidator PKIX ok (java.security.cert.CertPathValidator@102bb5a0)
2026-12-16 01:42:17.675 OpenVPN[21998:1366413] netcheck: CertificateFactory X509 ok (java.security.cert.CertificateFactory@102bb180)
2026-12-16 01:42:17.837 OpenVPN[21998:1366413] netcheck: KeyStore AndroidCAStore ok (161 entries)
2026-12-16 01:42:17.837 OpenVPN[21998:1366413] netcheck: KeyStore BKS ok (0 entries)
2026-12-16 01:42:17.869 OpenVPN[21998:1365548] You've implemented -[<UIApplicationDelegate> application:didReceiveRemoteNotification:fetchCompletionHandler:], but you still need to add "remote-notification" to the list of your supported UIBackgroundModes in your Info.plist.
2026-12-16 01:42:18.907 OpenVPN[21998:1366413] netcheck: trust manager com.android.org.conscrypt.TrustManagerImpl issuers=161
2026-12-16 01:42:19.372 OpenVPN[21998:1365548] droid: start de.blinkt.openvpn density 2.0 screen 750x1294
2026-12-16 01:42:19.400 OpenVPN[21998:1365548] droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
2026-12-16 01:42:19.696 OpenVPN[21998:1365548] D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
2026-12-16 01:42:19.787 OpenVPN[21998:1365548] W/TabLayout: MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead
2026-12-16 01:42:20.110 OpenVPN[21998:1365548] D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
2026-12-16 01:42:20.195 OpenVPN[21998:1365548] perf: first text measure on the main thread 0 ms
2026-12-16 01:42:20.230 OpenVPN[21998:1366462] perf: warmed the main font in 1110 ms (background, from main())
2026-12-16 01:42:20.282 OpenVPN[21998:1366548] perf: main thread busy 703 ms, at: Posix.stat < ForwardingOs.stat:131 < File.isDirectory:529 < TzDataRoboVM.readIndexMulti:178 < TzDataRoboVM.readIndex:144 < TzDataRoboVM.<clinit>:115 < ZoneInfoDB.<clinit>:52 < TimeZone.getDefault:142 < GregorianCalendar.<init>:335 < GregorianCalendar.<init>:294 < Date.getYear:338 < Date.<clinit>:50 < KeyStoreProvider$Entry.<init>:45 < KeyStoreProvider.putSecret:75 < KeyStoreProvider$SecretGen.engineGenerateKey:174 < KeyGenerator.generateKey:173 < MasterKeys.generateKey < MasterKeys.getOrCreate < MasterKey$Builder$Api23Impl.build < MasterKey$Builder.build < ProfileEncryption$Companion.initMasterCryptAlias < ProfileEncryption.initMasterCryptAlias < ProfileManager.checkInstance < ProfileManager.getInstance < VPNProfileList.getPM < VPNProfileList.populateVpnList < VPNProfileList.setListAdapter < VPNProfileList.onCreate
2026-12-16 01:42:20.445 OpenVPN[21998:1365548] perf: image image -> ic_baseline_receipt_long_24.png
2026-12-16 01:42:20.445 OpenVPN[21998:1365548] frames: display link silent, using timers at 60 Hz
2026-12-16 01:42:20.691 OpenVPN[21998:1365548] perf: slow draw 174 ms in androidx.appcompat.view.menu.ActionMenuItemView#7f09024a 80x64
2026-12-16 01:42:20.728 OpenVPN[21998:1365548] perf: first frame 39872 ms after launch, 3135 ms after main()
2026-12-16 01:42:20.728 OpenVPN[21998:1365548] perf: stall 1151 ms = app code (taps, posts) 869 ms (inflating 403 ms, 15 layouts), frame pass 0 ms (measure+layout 250 ms), drawing 278 ms (25 views), other 3 ms
2026-12-16 01:42:20.729 OpenVPN[21998:1365548] perf:   by view class (own ms x calls): TabLayout 325 ms (measure 0.0 x2, layout 0.3 x1, create 60.0 x1, attach 265.1 x1); RecyclerViewImpl 231 ms (measure 0.0 x2, layout 231.4 x1); ViewPager2 28 ms (measure 0.0 x2, layout 0.0 x1, create 27.9 x1, attach 0.1 x1); AppCompatTextView 12 ms (measure 6.4 x27, layout 0.0 x11, create 3.9 x6, attach 2.5 x6); Toolbar 11 ms (measure 0.0 x2, layout 0.0 x1, create 10.7 x1, attach 0.3 x1); View 6 ms (measure 0.0 x2, layout 0.0 x1, create 6.8 x1, attach 0.1 x1); ActionBarContainer 2 ms (measure 0.0 x2, layout 0.0 x1, create 2.2 x1, attach 0.0 x1); LinearLayout 2 ms (measure 0.0 x6, layout 0.4 x4, create 0.4 x3, attach 1.3 x3)
2026-12-16 01:42:20.730 OpenVPN[21998:1365548] perf: 1 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 1151.2 ms, runtime work 0 us avg, 0 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 1151.2 ms, work max 0 us
2026-12-16 01:42:20.731 OpenVPN[21998:1365548] perf: flat views 26, turned real: children 3, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
2026-12-16 01:42:20.734 OpenVPN[21998:1365548] perf: image image -> ic_baseline_add_circle_outline_24.png
2026-12-16 01:42:20.737 OpenVPN[21998:1365548] perf: image image -> ic_baseline_archive_24.png
2026-12-16 01:42:21.237 OpenVPN[21998:1366625] perf: warmed 82 view classes in 10 ms (background)
2026-12-16 01:42:21.730 OpenVPN[21998:1365548] perf: 2 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 44.0 ms, runtime work 2846 us avg, 5690 us max | so far 2 s drawing, 4 stalls, 1 over 50 ms, longest 1151.2 ms, work max 5690 us
2026-12-16 01:42:21.920 OpenVPN[21998:1365548] ax: check ok, 6 views hold painted text, 7 elements
2026-12-16 01:42:22.951 OpenVPN[21998:1365548] perf: text input warmed in 504 ms
2026-12-16 01:42:22.972 OpenVPN[21998:1365548] perf: stall 526 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 526 ms
2026-12-16 01:42:24.831 OpenVPN[21998:1366462] perf: warmed fallback fonts in 1596 ms (background), each ms: 738 233 35 35 32 53 0 8 27 9 5 3 3 2 7 2 8 0
2026-12-16 01:42:25.633 OpenVPN[21998:1367373] D/ProfileInstaller: Installing profile for de.blinkt.openvpn
2026-12-16 01:42:26.632 OpenVPN[21998:1365548] perf: stall 67 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 67 ms
2026-12-16 01:42:27.643 OpenVPN[21998:1365548] perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
2026-12-16 01:42:30.924 OpenVPN[21998:1365548] perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
2026-12-16 01:42:30.989 OpenVPN[21998:1365548] perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 55 ms
2026-12-16 01:42:32.404 OpenVPN[21998:1365548] perf: stall 107 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 107 ms
2026-12-16 01:42:35.452 OpenVPN[21998:1365548] perf: stall 66 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 66 ms
2026-12-16 01:42:45.142 OpenVPN[21998:1365548] perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
## app's system log (last lines, full in sim-applog.log)
2026-12-16 01:42:20.739 Df OpenVPN[21998:14d62c] [com.apple.KeyboardArbiter:Client] startConnection
2026-12-16 01:42:20.740 Df OpenVPN[21998:14d62c] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.openvpn-default  persistentID: 4FCE0E56-65A7-4830-A622-13D9FB8E0D66
2026-12-16 01:42:20.742 Df OpenVPN[21998:14d62c] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.openvpn-default  persistentID: 4FCE0E56-65A7-4830-A622-13D9FB8E0D66
2026-12-16 01:42:20.759 Df OpenVPN[21998:14d62c] [com.apple.KeyboardArbiter:Client] handleKeyboardChange: set currentKeyboard:N (wasKeyboard:N)
2026-12-16 01:42:20.760 Df OpenVPN[21998:14d62c] [com.apple.UIKit:KeyboardSceneDelegate] forceReloadInputViews
2026-12-16 01:42:20.760 Df OpenVPN[21998:14d62c] [com.apple.UIKit:KeyboardSceneDelegate] Reloading input views for: <(null): 0x0; > force: 1
2026-12-16 01:42:20.762 Df OpenVPN[21998:14d62c] [com.apple.UIKit:KeyboardArbiterClientLog] isWritingToolsHandlingKeyboardTracking:Y (WT ready:Y, Arbiter ready:Y)
2026-12-16 01:42:20.797 Df OpenVPN[21998:14d62c] [com.apple.network:activity] <nw_activity 50:1 [B0B1A01A-4CB0-4092-BDF2-0815744FCFB7] (global parent) (reporting strategy default) complete (reason success)> complete with reason 2 (success), duration 23684ms
2026-12-16 01:42:20.798 Df OpenVPN[21998:14d62c] [com.apple.network:activity] <nw_activity 50:2 [53899F39-0F0E-4D80-82E0-C01B3D7173EC] (reporting strategy default) complete (reason success)> complete with reason 2 (success), duration 23684ms
2026-12-16 01:42:20.798 Df OpenVPN[21998:14d62c] [com.apple.network:activity] Unsetting the global parent activity <nw_activity 50:1 [B0B1A01A-4CB0-4092-BDF2-0815744FCFB7] (global parent) (reporting strategy default) complete (reason success)>
2026-12-16 01:42:20.798 Df OpenVPN[21998:14d62c] [com.apple.network:activity] Unset the global parent activity
2026-12-16 01:42:21.237 Df OpenVPN[21998:14da61] perf: warmed 82 view classes in 10 ms (background)
2026-12-16 01:42:21.730 Df OpenVPN[21998:14d62c] perf: 2 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 44.0 ms, runtime work 2846 us avg, 5690 us max | so far 2 s drawing, 4 stalls, 1 over 50 ms, longest 1151.2 ms, work max 5690 us
2026-12-16 01:42:21.919 Df OpenVPN[21998:14d62c] ax: check ok, 6 views hold painted text, 7 elements
2026-12-16 01:42:22.951 Df OpenVPN[21998:14d62c] perf: text input warmed in 504 ms
2026-12-16 01:42:22.972 Df OpenVPN[21998:14d62c] perf: stall 526 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 526 ms
2026-12-16 01:42:24.831 Df OpenVPN[21998:14d9be] perf: warmed fallback fonts in 1596 ms (background), each ms: 738 233 35 35 32 53 0 8 27 9 5 3 3 2 7 2 8 0
2026-12-16 01:42:25.633 Df OpenVPN[21998:14dd4d] D/ProfileInstaller: Installing profile for de.blinkt.openvpn
2026-12-16 01:42:26.631 Df OpenVPN[21998:14d62c] perf: stall 67 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 67 ms
2026-12-16 01:42:27.643 Df OpenVPN[21998:14d62c] perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
2026-12-16 01:42:30.921 Df OpenVPN[21998:14d62c] perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
2026-12-16 01:42:30.989 Df OpenVPN[21998:14d62c] perf: stall 55 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 55 ms
2026-12-16 01:42:32.403 Df OpenVPN[21998:14d62c] perf: stall 107 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 107 ms
2026-12-16 01:42:35.452 Df OpenVPN[21998:14d62c] perf: stall 66 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 66 ms
2026-12-16 01:42:45.142 Df OpenVPN[21998:14d62c] perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
## where the time went
+0s start
+16s signed
+33s booted, home screen up
+77s installed
+100s launched
+165s watched 45s
+169s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+2s] AXe ready: v2.3.0-dirty
[+13s] Pillow ready
[+31s] frames.swift compiled
[+31s] all ready
