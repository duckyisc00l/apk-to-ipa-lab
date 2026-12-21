SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.libreofficeviewer (LibreOfficeViewer)
simulator: iPhone SE E72ADCE3-924A-4B15-95BB-653A8DB412F5
Mach-O 64-bit executable x86_64
com.duckyisc00l.libreofficeviewer: 41541
launched (try 1)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:13: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:14: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:22: droid-missing: ContentResolver.query null://null   [x2 similar]
sim-applog.log:33: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:129: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:130: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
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
perf: warmed the main font in 654 ms (background, from main())
perf: image image -> ic_folder_48dp.png
perf: first frame 15140 ms after launch, 4228 ms after main()
perf: stall 402 ms = app code (taps, posts) 307 ms (inflating 81 ms, 3 layouts), frame pass 1 ms (measure+layout 9 ms), drawing 105 ms (22 views), other 0 ms
perf:   by view class (own ms x calls): FloatingActionButton 13 ms (measure 0.2 x10, layout 0.0 x5, create 8.6 x10, attach 4.6 x10); AppCompatTextView 10 ms (measure 2.6 x14, layout 0.0 x7, create 6.4 x12, attach 1.6 x12); MaterialToolbar 8 ms (measure 0.0 x2, layout 0.1 x1, create 7.2 x2, attach 1.1 x2); RecyclerView 7 ms (measure 2.7 x2, layout 0.0 x1, create 3.9 x2, attach 0.6 x2); LinearLayout 2 ms (measure 0.0 x12, layout 0.1 x6, create 0.6 x10, attach 1.5 x10); ConstraintLayout 2 ms (measure 2.1 x2, layout 0.2 x1); AppCompatButton 1 ms (measure 0.0 x2, layout 0.3 x1, create 0.9 x2, attach 0.3 x2); DrawerLayout 1 ms (measure 0.0 x2, layout 0.0 x1, create 1.2 x2, attach 0.3 x2)
perf: flat views 20, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 3 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 402.1 ms, runtime work 717 us avg, 1432 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 402.1 ms, work max 1432 us
perf: warmed 82 view classes in 11 ms (background)
perf: text input warmed in 41 ms
perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 59 ms
perf: stall 74 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 74 ms
perf: warmed fallback fonts in 12242 ms (background), each ms: 10820 390 76 14 24 47 0 4 2 266 49 66 27 18 4 0 22 0
perf: stall 74 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 74 ms
perf: stall 67 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 67 ms
perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
perf: stall 123 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 123 ms
perf: stall 62 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 62 ms
perf: stall 72 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 72 ms
## last lines of the app's output
2026-12-21 15:36:51.007 LibreOfficeViewer[41541:108329] D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
2026-12-21 15:36:51.049 LibreOfficeViewer[41541:108329] D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
2026-12-21 15:36:51.086 LibreOfficeViewer[41541:108329] I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
2026-12-21 15:36:51.112 LibreOfficeViewer[41541:108329] perf: image FloatingActionButton#7f090107 -> ic_add_24dp.png
2026-12-21 15:36:51.113 LibreOfficeViewer[41541:108329] perf: image FloatingActionButton#7f0901bc -> writer.png
2026-12-21 15:36:51.115 LibreOfficeViewer[41541:108329] perf: image FloatingActionButton#7f0901ba -> impress.png
2026-12-21 15:36:51.116 LibreOfficeViewer[41541:108329] perf: image FloatingActionButton#7f0901b6 -> calc.png
2026-12-21 15:36:51.117 LibreOfficeViewer[41541:108329] perf: image FloatingActionButton#7f0901b8 -> draw.png
2026-12-21 15:36:51.118 LibreOfficeViewer[41541:108329] perf: image AppCompatImageView#ffffffff -> ic_launcher.png
2026-12-21 15:36:51.120 LibreOfficeViewer[41541:108329] droid-missing: ContentResolver.query null://null
2026-12-21 15:36:51.124 LibreOfficeViewer[41541:108329] D/LibreOfficeUIActivity: onResume
2026-12-21 15:36:51.125 LibreOfficeViewer[41541:108329] I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
2026-12-21 15:36:51.129 LibreOfficeViewer[41541:108329] perf: image FloatingActionButton#7f090107 -> ic_add_24dp.png
2026-12-21 15:36:51.130 LibreOfficeViewer[41541:108329] perf: image FloatingActionButton#7f0901bc -> writer.png
2026-12-21 15:36:51.132 LibreOfficeViewer[41541:108329] perf: image FloatingActionButton#7f0901ba -> impress.png
2026-12-21 15:36:51.134 LibreOfficeViewer[41541:108329] perf: image FloatingActionButton#7f0901b6 -> calc.png
2026-12-21 15:36:51.135 LibreOfficeViewer[41541:108329] perf: image FloatingActionButton#7f0901b8 -> draw.png
2026-12-21 15:36:51.136 LibreOfficeViewer[41541:108329] perf: image AppCompatImageView#ffffffff -> ic_launcher.png
2026-12-21 15:36:51.285 LibreOfficeViewer[41541:108329] perf: first text measure on the main thread 0 ms
2026-12-21 15:36:51.286 LibreOfficeViewer[41541:108502] perf: warmed the main font in 654 ms (background, from main())
2026-12-21 15:36:51.292 LibreOfficeViewer[41541:108329] perf: image image -> ic_folder_48dp.png
2026-12-21 15:36:51.384 LibreOfficeViewer[41541:108329] perf: first frame 15140 ms after launch, 4228 ms after main()
2026-12-21 15:36:51.384 LibreOfficeViewer[41541:108329] perf: stall 402 ms = app code (taps, posts) 307 ms (inflating 81 ms, 3 layouts), frame pass 1 ms (measure+layout 9 ms), drawing 105 ms (22 views), other 0 ms
2026-12-21 15:36:51.386 LibreOfficeViewer[41541:108329] perf:   by view class (own ms x calls): FloatingActionButton 13 ms (measure 0.2 x10, layout 0.0 x5, create 8.6 x10, attach 4.6 x10); AppCompatTextView 10 ms (measure 2.6 x14, layout 0.0 x7, create 6.4 x12, attach 1.6 x12); MaterialToolbar 8 ms (measure 0.0 x2, layout 0.1 x1, create 7.2 x2, attach 1.1 x2); RecyclerView 7 ms (measure 2.7 x2, layout 0.0 x1, create 3.9 x2, attach 0.6 x2); LinearLayout 2 ms (measure 0.0 x12, layout 0.1 x6, create 0.6 x10, attach 1.5 x10); ConstraintLayout 2 ms (measure 2.1 x2, layout 0.2 x1); AppCompatButton 1 ms (measure 0.0 x2, layout 0.3 x1, create 0.9 x2, attach 0.3 x2); DrawerLayout 1 ms (measure 0.0 x2, layout 0.0 x1, create 1.2 x2, attach 0.3 x2)
2026-12-21 15:36:51.386 LibreOfficeViewer[41541:108329] perf: flat views 20, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
2026-12-21 15:36:51.387 LibreOfficeViewer[41541:108329] frames: display link silent, using timers at 60 Hz
2026-12-21 15:36:51.985 LibreOfficeViewer[41541:108329] perf: 3 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 402.1 ms, runtime work 717 us avg, 1432 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 402.1 ms, work max 1432 us
2026-12-21 15:36:52.748 LibreOfficeViewer[41541:108516] perf: warmed 82 view classes in 11 ms (background)
2026-12-21 15:36:53.352 LibreOfficeViewer[41541:108329] ax: check ok, 6 views hold painted text, 14 elements
2026-12-21 15:36:53.905 LibreOfficeViewer[41541:108329] perf: text input warmed in 41 ms
2026-12-21 15:36:56.076 LibreOfficeViewer[41541:109659] D/ProfileInstaller: Installing profile for org.documentfoundation.libreoffice
2026-12-21 15:36:56.278 LibreOfficeViewer[41541:108329] perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 59 ms
2026-12-21 15:37:03.720 LibreOfficeViewer[41541:108329] perf: stall 74 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 74 ms
2026-12-21 15:37:06.530 LibreOfficeViewer[41541:108502] perf: warmed fallback fonts in 12242 ms (background), each ms: 10820 390 76 14 24 47 0 4 2 266 49 66 27 18 4 0 22 0
2026-12-21 15:37:21.561 LibreOfficeViewer[41541:108329] perf: stall 74 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 74 ms
2026-12-21 15:37:23.626 LibreOfficeViewer[41541:108329] perf: stall 67 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 67 ms
2026-12-21 15:37:39.143 LibreOfficeViewer[41541:108329] perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
2026-12-21 15:37:45.265 LibreOfficeViewer[41541:108329] perf: stall 123 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 123 ms
2026-12-21 15:37:55.044 LibreOfficeViewer[41541:108329] perf: stall 62 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 62 ms
2026-12-21 15:38:10.967 LibreOfficeViewer[41541:108329] perf: stall 72 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 72 ms
## app's system log (last lines, full in sim-applog.log)
2026-12-21 15:36:51.387 Df LibreOfficeViewer[41541:1a729] [com.apple.KeyboardArbiter:Client] startConnection
2026-12-21 15:36:51.388 Df LibreOfficeViewer[41541:1a729] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.libreofficeviewer-default  persistentID: 28856476-EB71-4758-AA58-025C62BAAF61
2026-12-21 15:36:51.389 Df LibreOfficeViewer[41541:1a729] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.libreofficeviewer-default  persistentID: 28856476-EB71-4758-AA58-025C62BAAF61
2026-12-21 15:36:51.389 Df LibreOfficeViewer[41541:1a729] [com.apple.KeyboardArbiter:Client] handleKeyboardChange: set currentKeyboard:N (wasKeyboard:N)
2026-12-21 15:36:51.389 Df LibreOfficeViewer[41541:1a729] [com.apple.UIKit:KeyboardSceneDelegate] forceReloadInputViews
2026-12-21 15:36:51.389 Df LibreOfficeViewer[41541:1a729] [com.apple.UIKit:KeyboardSceneDelegate] Reloading input views for: <(null): 0x0; > force: 1
2026-12-21 15:36:51.391 Df LibreOfficeViewer[41541:1a729] [com.apple.UIKit:KeyboardArbiterClientLog] isWritingToolsHandlingKeyboardTracking:Y (WT ready:Y, Arbiter ready:Y)
2026-12-21 15:36:51.428 Df LibreOfficeViewer[41541:1a729] [com.apple.network:activity] <nw_activity 50:1 [A2A6FEAA-DADB-4DF4-958A-A042477793A9] (global parent) (reporting strategy default) complete (reason success)> complete with reason 2 (success), duration 7067ms
2026-12-21 15:36:51.429 Df LibreOfficeViewer[41541:1a729] [com.apple.network:activity] <nw_activity 50:2 [81B15D97-6A5B-4AEF-BAD2-EB8A903F236A] (reporting strategy default) complete (reason success)> complete with reason 2 (success), duration 7067ms
2026-12-21 15:36:51.429 Df LibreOfficeViewer[41541:1a729] [com.apple.network:activity] Unsetting the global parent activity <nw_activity 50:1 [A2A6FEAA-DADB-4DF4-958A-A042477793A9] (global parent) (reporting strategy default) complete (reason success)>
2026-12-21 15:36:51.429 Df LibreOfficeViewer[41541:1a729] [com.apple.network:activity] Unset the global parent activity
2026-12-21 15:36:51.985 Df LibreOfficeViewer[41541:1a729] perf: 3 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 402.1 ms, runtime work 717 us avg, 1432 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 402.1 ms, work max 1432 us
2026-12-21 15:36:52.748 Df LibreOfficeViewer[41541:1a7e4] perf: warmed 82 view classes in 11 ms (background)
2026-12-21 15:36:53.352 Df LibreOfficeViewer[41541:1a729] ax: check ok, 6 views hold painted text, 14 elements
2026-12-21 15:36:53.905 Df LibreOfficeViewer[41541:1a729] perf: text input warmed in 41 ms
2026-12-21 15:36:56.076 Df LibreOfficeViewer[41541:1ac5b] D/ProfileInstaller: Installing profile for org.documentfoundation.libreoffice
2026-12-21 15:36:56.278 Df LibreOfficeViewer[41541:1a729] perf: stall 59 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 59 ms
2026-12-21 15:37:03.720 Df LibreOfficeViewer[41541:1a729] perf: stall 74 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 74 ms
2026-12-21 15:37:06.530 Df LibreOfficeViewer[41541:1a7d6] perf: warmed fallback fonts in 12242 ms (background), each ms: 10820 390 76 14 24 47 0 4 2 266 49 66 27 18 4 0 22 0
2026-12-21 15:37:21.560 Df LibreOfficeViewer[41541:1a729] perf: stall 74 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 74 ms
2026-12-21 15:37:23.625 Df LibreOfficeViewer[41541:1a729] perf: stall 67 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 67 ms
2026-12-21 15:37:39.143 Df LibreOfficeViewer[41541:1a729] perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
2026-12-21 15:37:45.265 Df LibreOfficeViewer[41541:1a729] perf: stall 123 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 123 ms
2026-12-21 15:37:55.044 Df LibreOfficeViewer[41541:1a729] perf: stall 62 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 62 ms
2026-12-21 15:38:10.966 Df LibreOfficeViewer[41541:1a729] perf: stall 72 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 72 ms
## where the time went
+0s start
+8s signed
+308s booted, home screen up
+345s installed
+362s launched
+441s watched 45s
+450s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+6s] AXe ready: v2.3.0-dirty
[+26s] Pillow ready
[+79s] frames.swift compiled
[+79s] all ready
