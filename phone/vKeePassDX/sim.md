SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.vkeepassdx (vKeePassDX)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.vkeepassdx: 77732
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: KeePassDX | About | Settings | KeePass | DX | CREATE NEW VAULT | OPEN EXISTING VAULT
after the steps: still running
fps: median 44, p10 42, best 48 over 7 seconds of motion (419 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:24: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:25: D/com.kunzisoft.keepass.utils.DexUtil: Failed to check for DeX mode; likely not Samsung device: java.lang.NoSuchFieldException: SEM_DESKTOP_MODE_ENABLED   [x2 similar]
sim-console.log:27: D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.   [x2 similar]
sim-console.log:28: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:83: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:96: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:151: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:152: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 2.2 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image AppCompatImageButton#ffffffff -> ic_arrow_back_white_24dp.png
perf: image AppCompatImageButton#ffffffff -> ic_info_white_24dp.png
perf: image AppCompatImageView#ffffffff -> ic_safety_check_off_white_24dp.png
perf: first text measure on the main thread 1 ms
perf: image image -> ic_settings_white_24dp.png
perf: image image -> ic_help_white_24dp.png
perf: image image -> ic_database_plus_white_24dp.png
perf: image image -> ic_folder_white_24dp.png
perf: warmed the main font in 48 ms (background, from main())
perf: first frame 3679 ms after launch, 1033 ms after main()
perf: startup (ms after main): app delegate 92, didFinishLaunching 293, native libraries 301, droid start 515, Application made 516, providers 527, Application.onCreate 539, window 550, FileDatabaseSelectActivity resumed 882, FileDatabaseSelectActivity.onCreate 883, first frame 1033
perf: stall 296 ms = app code (taps, posts) 162 ms (inflating 84 ms, 6 layouts), frame pass 0 ms (measure+layout 7 ms), drawing 124 ms (24 views), other 9 ms
perf:   by view class (own ms x calls): MaterialButton 24 ms (measure 2.1 x4, layout 0.5 x2, create 20.5 x2, attach 0.7 x2); ToolbarSpecial 18 ms (create 18.0 x1, attach 0.1 x1); CollapsingToolbarLayout 13 ms (measure 0.2 x2, layout 0.5 x1, create 12.9 x1, attach 0.2 x1); RecyclerView 10 ms (measure 0.0 x2, layout 0.0 x1, create 9.9 x1, attach 0.3 x1); ConstraintLayout 10 ms (measure 1.1 x4, layout 0.0 x2, create 8.9 x2, attach 0.0 x2); MaterialTextView 3 ms (measure 0.3 x4, layout 0.0 x2, create 3.0 x4, attach 0.2 x4); AppBarLayout 2 ms (measure 0.0 x2, layout 0.0 x1, create 2.1 x1, attach 0.4 x1); CoordinatorLayout 1 ms (measure 0.1 x2, layout 0.3 x1, create 0.6 x1, attach 0.0 x1)
perf: flat views 15, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 28 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 296.9 ms, runtime work 124 us avg, 774 us max | so far 1 s drawing, 3 stalls, 1 over 50 ms, longest 296.9 ms, work max 774 us
perf: warmed 119 view classes in 60 ms (background)
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.1 ms, runtime work 71 us avg, 163 us max | so far 2 s drawing, 4 stalls, 1 over 50 ms, longest 296.9 ms, work max 774 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.6 ms, runtime work 70 us avg, 168 us max | so far 3 s drawing, 4 stalls, 1 over 50 ms, longest 296.9 ms, work max 774 us
perf: warmed fallback fonts in 436 ms (background), each ms: 4 1 1 2 7 5 0 4 0 2 0 1 3 0 0 0 0 0
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.4 ms, runtime work 87 us avg, 178 us max | so far 4 s drawing, 4 stalls, 1 over 50 ms, longest 296.9 ms, work max 774 us
perf: text input warmed in 20 ms
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 26.9 ms, runtime work 87 us avg, 449 us max | so far 5 s drawing, 5 stalls, 1 over 50 ms, longest 296.9 ms, work max 774 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.8 ms, runtime work 72 us avg, 148 us max | so far 6 s drawing, 5 stalls, 1 over 50 ms, longest 296.9 ms, work max 774 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.7 ms, runtime work 75 us avg, 167 us max | so far 7 s drawing, 5 stalls, 1 over 50 ms, longest 296.9 ms, work max 774 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.4 ms, runtime work 71 us avg, 115 us max | so far 8 s drawing, 5 stalls, 1 over 50 ms, longest 296.9 ms, work max 774 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.9 ms, runtime work 88 us avg, 280 us max | so far 9 s drawing, 5 stalls, 1 over 50 ms, longest 296.9 ms, work max 774 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.8 ms, runtime work 72 us avg, 140 us max | so far 10 s drawing, 5 stalls, 1 over 50 ms, longest 296.9 ms, work max 774 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.7 ms, runtime work 71 us avg, 158 us max | so far 11 s drawing, 5 stalls, 1 over 50 ms, longest 296.9 ms, work max 774 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 64 us avg, 115 us max | so far 12 s drawing, 5 stalls, 1 over 50 ms, longest 296.9 ms, work max 774 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 66 us avg, 135 us max | so far 13 s drawing, 5 stalls, 1 over 50 ms, longest 296.9 ms, work max 774 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.9 ms, runtime work 67 us avg, 231 us max | so far 14 s drawing, 5 stalls, 1 over 50 ms, longest 296.9 ms, work max 774 us
perf: startup at 15 s (ms after main): app delegate 92, didFinishLaunching 293, native libraries 301, droid start 515, Application made 516, providers 527, Application.onCreate 539, window 550, FileDatabaseSelectActivity resumed 882, FileDatabaseSelectActivity.onCreate 883, text input warmed 5582
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 66 us avg, 152 us max | so far 15 s drawing, 5 stalls, 1 over 50 ms, longest 296.9 ms, work max 774 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 67 us avg, 176 us max | so far 16 s drawing, 5 stalls, 1 over 50 ms, longest 296.9 ms, work max 774 us
perf: 57 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 79 us avg, 318 us max | so far 17 s drawing, 5 stalls, 1 over 50 ms, longest 296.9 ms, work max 774 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.5 ms, runtime work 78 us avg, 179 us max | so far 18 s drawing, 5 stalls, 1 over 50 ms, longest 296.9 ms, work max 774 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 78 us avg, 165 us max | so far 19 s drawing, 5 stalls, 1 over 50 ms, longest 296.9 ms, work max 774 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 80 us avg, 150 us max | so far 20 s drawing, 5 stalls, 1 over 50 ms, longest 296.9 ms, work max 774 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.9 ms, runtime work 93 us avg, 341 us max | so far 21 s drawing, 6 stalls, 1 over 50 ms, longest 296.9 ms, work max 774 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.3 ms, runtime work 92 us avg, 222 us max | so far 22 s drawing, 6 stalls, 1 over 50 ms, longest 296.9 ms, work max 774 us
perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 56 ms
perf: 56 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 56.6 ms, runtime work 100 us avg, 1134 us max | so far 23 s drawing, 7 stalls, 2 over 50 ms, longest 296.9 ms, work max 1134 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.0 ms, runtime work 72 us avg, 155 us max | so far 24 s drawing, 7 stalls, 2 over 50 ms, longest 296.9 ms, work max 1134 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 79 us avg, 154 us max | so far 25 s drawing, 7 stalls, 2 over 50 ms, longest 296.9 ms, work max 1134 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 134 us avg, 2948 us max | so far 26 s drawing, 7 stalls, 2 over 50 ms, longest 296.9 ms, work max 2948 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 76 us avg, 194 us max | so far 27 s drawing, 7 stalls, 2 over 50 ms, longest 296.9 ms, work max 2948 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.1 ms, runtime work 83 us avg, 206 us max | so far 28 s drawing, 7 stalls, 2 over 50 ms, longest 296.9 ms, work max 2948 us
## last lines of the app's output
2026-12-29 11:38:03.777 vKeePassDX[77732:442875] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.park(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.tryPark(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(Unknown Source)
    at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(Unknown Source)
2026-12-29 11:38:03.777 vKeePassDX[77732:442875] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.NSAttributedStringExtensions.$m$drawAtPoint$(Native Method)
    at org.robovm.apple.uikit.NSAttributedStringExtensions.draw(NSAttributedStringExtensions.java)
    at org.robovm.apple.foundation.NSAttributedString.draw(NSAttributedString.java:0)
    at lab.droid.ios.CgCanvas.text(CgCanvas.java:246)
    at android.graphics.Canvas.drawText(Canvas.java:185)
    at android.graphics.Canvas.drawText(Canvas.java:186)
    at android.text.StaticLayout.draw(StaticLayout.java:133)
    at com.getkeepsafe.taptargetview.TapTargetView.onDraw(Unknown Source)
    at android.view.View.draw(View.java:1009)
    at android.view.View$25.run(View.java:1026)
    at lab.droid.Droid.guard(Droid.java)
    at android.view.View.lab$drawNative(View.java:1026)
    at lab.droid.ios.INode.drawOwner(INode.java:15043)
    at lab.droid.ios.INode$Paint.draw1(INode.java)
2026-12-29 11:38:03.777 vKeePassDX[77732:442875] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java:4388)
2026-12-29 11:38:04.027 vKeePassDX[77732:442691] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 80 us avg, 150 us max | so far 20 s drawing, 5 stalls, 1 over 50 ms, longest 296.9 ms, work max 774 us
2026-12-29 11:38:05.029 vKeePassDX[77732:442691] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.9 ms, runtime work 93 us avg, 341 us max | so far 21 s drawing, 6 stalls, 1 over 50 ms, longest 296.9 ms, work max 774 us
2026-12-29 11:38:06.032 vKeePassDX[77732:442691] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.3 ms, runtime work 92 us avg, 222 us max | so far 22 s drawing, 6 stalls, 1 over 50 ms, longest 296.9 ms, work max 774 us
2026-12-29 11:38:06.628 vKeePassDX[77732:442691] perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 56 ms
2026-12-29 11:38:07.037 vKeePassDX[77732:442691] perf: 56 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 56.6 ms, runtime work 100 us avg, 1134 us max | so far 23 s drawing, 7 stalls, 2 over 50 ms, longest 296.9 ms, work max 1134 us
2026-12-29 11:38:08.038 vKeePassDX[77732:442691] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.0 ms, runtime work 72 us avg, 155 us max | so far 24 s drawing, 7 stalls, 2 over 50 ms, longest 296.9 ms, work max 1134 us
2026-12-29 11:38:09.040 vKeePassDX[77732:442691] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 79 us avg, 154 us max | so far 25 s drawing, 7 stalls, 2 over 50 ms, longest 296.9 ms, work max 1134 us
2026-12-29 11:38:10.042 vKeePassDX[77732:442691] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 134 us avg, 2948 us max | so far 26 s drawing, 7 stalls, 2 over 50 ms, longest 296.9 ms, work max 2948 us
2026-12-29 11:38:11.045 vKeePassDX[77732:442691] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 76 us avg, 194 us max | so far 27 s drawing, 7 stalls, 2 over 50 ms, longest 296.9 ms, work max 2948 us
2026-12-29 11:38:12.049 vKeePassDX[77732:442691] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.1 ms, runtime work 83 us avg, 206 us max | so far 28 s drawing, 7 stalls, 2 over 50 ms, longest 296.9 ms, work max 2948 us
## app's system log (last lines, full in sim-applog.log)
    at android.graphics.Canvas.drawText(Canvas.java:186)
    at android.text.StaticLayout.draw(StaticLayout.java:133)
    at com.getkeepsafe.taptargetview.TapTargetView.onDraw(Unknown Source)
    at android.view.View.draw(View.java:1009)
    at android.view.View$25.run(View.java:1026)
    at lab.droid.Droid.guard(Droid.java)
    at android.view.View.lab$drawNative(View.java:1026)
    at lab.droid.ios.INode.drawOwner(INode.java:15043)
    at lab.droid.ios.INode$Paint.draw1(INode.java)
2026-12-29 11:38:03.677 Df vKeePassDX[77732:6c1fb] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:69)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java:4388)
2026-12-29 11:38:03.927 Df vKeePassDX[77732:6c143] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 80 us avg, 150 us max | so far 20 s drawing, 5 stalls, 1 over 50 ms, longest 296.9 ms, work max 774 us
2026-12-29 11:38:04.929 Df vKeePassDX[77732:6c143] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.9 ms, runtime work 93 us avg, 341 us max | so far 21 s drawing, 6 stalls, 1 over 50 ms, longest 296.9 ms, work max 774 us
2026-12-29 11:38:05.932 Df vKeePassDX[77732:6c143] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.3 ms, runtime work 92 us avg, 222 us max | so far 22 s drawing, 6 stalls, 1 over 50 ms, longest 296.9 ms, work max 774 us
2026-12-29 11:38:06.528 Df vKeePassDX[77732:6c143] perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 56 ms
2026-12-29 11:38:06.937 Df vKeePassDX[77732:6c143] perf: 56 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 56.6 ms, runtime work 100 us avg, 1134 us max | so far 23 s drawing, 7 stalls, 2 over 50 ms, longest 296.9 ms, work max 1134 us
2026-12-29 11:38:07.938 Df vKeePassDX[77732:6c143] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.0 ms, runtime work 72 us avg, 155 us max | so far 24 s drawing, 7 stalls, 2 over 50 ms, longest 296.9 ms, work max 1134 us
2026-12-29 11:38:08.940 Df vKeePassDX[77732:6c143] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 79 us avg, 154 us max | so far 25 s drawing, 7 stalls, 2 over 50 ms, longest 296.9 ms, work max 1134 us
2026-12-29 11:38:09.942 Df vKeePassDX[77732:6c143] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.6 ms, runtime work 134 us avg, 2948 us max | so far 26 s drawing, 7 stalls, 2 over 50 ms, longest 296.9 ms, work max 2948 us
2026-12-29 11:38:10.945 Df vKeePassDX[77732:6c143] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.2 ms, runtime work 76 us avg, 194 us max | so far 27 s drawing, 7 stalls, 2 over 50 ms, longest 296.9 ms, work max 2948 us
2026-12-29 11:38:11.949 Df vKeePassDX[77732:6c143] perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.1 ms, runtime work 83 us avg, 206 us max | so far 28 s drawing, 7 stalls, 2 over 50 ms, longest 296.9 ms, work max 2948 us
## where the time went
+0s start
+5s signed
+13s booted, home screen up
+15s installed
+17s launched
+36s watched 15s
+36s input tool ready
+46s steps done
+65s recording turned into GIF and contact sheet
+68s logs read, done
