SUMMARY: PASS. launched, still running, crash reports 0, steps 2 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dcatima (dCatima)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.dcatima: 44602
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot up
ui up: Catima | Horizontal scroll bar, 1 page | 0% | Welcome to Catima | Click the + plus button to add a card, or import from the ⋮  | Add | The app hit an error (Application.onCreate): java.lang.refle
rotate left
shot left
ui left: Catima | Horizontal scroll bar, 1 page | 0% | Welcome to Catima | Click the + plus button to add a card, or import from the ⋮  | Add | The app hit an error (Application.onCreate): java.lang.refle
rotate portrait
shot back
ui back: Catima | Horizontal scroll bar, 1 page | 0% | Welcome to Catima | Click the + plus button to add a card, or import from the ⋮  | Add | The app hit an error (Application.onCreate): java.lang.refle
after the steps: still running
fps: median 16, p10 11, best 24 over 4 seconds of motion (115 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:4: lx-jni: field mNativePath J: not found
sim-console.log:6: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:7: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:16: droid-crash: Application.onCreate: java.lang.reflect.InvocationTargetException   [x2 similar]
sim-console.log:35: Caused by: java.lang.NullPointerException
sim-console.log:41: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:45: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:50: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:67: droid: widget drawing (no widget placed yet) protect.card_locker.ListWidget: java.lang.ArithmeticException   [x2 similar]
sim-console.log:68: objc[44602]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x117c90310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:81: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:95: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:170: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:171: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 2.3 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: slow draw 399 ms in android.widget.TextView#ffffffff 0x0
perf: image FloatingActionButton#7f090124 -> ic_add_white_24dp.png
perf: image AppCompatImageView#7f0902ed -> ic_launcher_foreground.png
perf: image AppCompatImageView#7f09024b -> abc_ic_search_api_material.png
perf: image AppCompatImageView#7f09024e -> abc_ic_go_search_api_material.png
perf: image AppCompatImageView#7f09024c -> abc_ic_clear_material.png
perf: image AppCompatImageView#7f090252 -> abc_ic_voice_search_api_material.png
perf: image AppCompatImageView#7f09024f -> abc_ic_search_api_material.png
perf: warmed the main font in 89 ms (background, from main())
perf: first frame 4614 ms after launch, 1977 ms after main()
perf: startup (ms after main): app delegate 174, didFinishLaunching 397, native libraries 424, droid start 706, Application made 707, providers 733, Application.onCreate 755, window 797, MainActivity resumed 1713, MainActivity.onCreate 1713, first frame 1977
perf: stall 475 ms = app code (taps, posts) 266 ms (inflating 138 ms, 3 layouts), frame pass 0 ms (measure+layout 38 ms), drawing 541 ms (17 views), other 0 ms
perf:   by view class (own ms x calls): TabLayout 98 ms (create 23.4 x1, attach 75.4 x1); MaterialTextView 44 ms (measure 35.9 x4, layout 0.0 x2, create 7.6 x5, attach 0.4 x5); FloatingActionButton 6 ms (measure 0.0 x2, layout 0.0 x1, create 5.6 x1, attach 0.8 x1); RecyclerView 5 ms (create 5.5 x1, attach 0.4 x1); MaterialToolbar 4 ms (measure 0.0 x2, layout 0.0 x1, create 3.2 x1, attach 1.1 x1); AppCompatImageView 2 ms (measure 0.0 x2, layout 0.0 x1, create 2.1 x6, attach 0.8 x6); AppBarLayout 1 ms (measure 0.1 x2, layout 0.0 x1, create 0.9 x1, attach 0.1 x1); TextView 1 ms (measure 1.1 x2, layout 0.0 x1)
perf: flat views 16, turned real: children 2, touches 4, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 84 ms = app code (taps, posts) 1 ms (inflating 0 ms, 0 layouts), frame pass 1 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 81 ms
perf: 2 frames, main thread stalls 6 over 16.7 ms, 2 over 50 ms, longest 475.4 ms, runtime work 1290 us avg, 1290 us max | so far 1 s drawing, 6 stalls, 2 over 50 ms, longest 475.4 ms, work max 1290 us
perf: warmed 95 view classes in 23 ms (background)
perf: stall 78 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 78 ms
perf: warmed fallback fonts in 731 ms (background), each ms: 97 61 12 14 12 13 0 13 63 14 2 0 23 1 0 1 2 0
perf: text input warmed in 47 ms
perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
perf: startup at 15 s (ms after main): app delegate 174, didFinishLaunching 397, native libraries 424, droid start 706, Application made 707, providers 733, Application.onCreate 755, window 797, MainActivity resumed 1713, MainActivity.onCreate 1713, text input warmed 5858
perf: stall 72 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 6 ms), drawing 0 ms (0 views), other 72 ms
perf: stall 72 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 20 ms (12 views), other 50 ms
perf: 1 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 72.8 ms, runtime work 74 us avg, 74 us max | so far 2 s drawing, 12 stalls, 6 over 50 ms, longest 475.4 ms, work max 1290 us
perf: 1 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 34.0 ms, runtime work 29 us avg, 29 us max | so far 3 s drawing, 14 stalls, 6 over 50 ms, longest 475.4 ms, work max 1290 us
## last lines of the app's output
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:31:48.045 dCatima[44602:125636] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:197)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:1743)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:31:48.045 dCatima[44602:125636] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java)
2026-12-29 08:31:48.045 dCatima[44602:125636] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:1875537592)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:31:48.048 dCatima[44602:125636] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:165)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:31:48.050 dCatima[44602:125636] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:69)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:31:53.575 dCatima[44602:125546] lab-rotate: asked for 1 left
2026-12-29 08:31:53.670 dCatima[44602:125546] droid: content frame 62,0 750x382 of 874x402 points
2026-12-29 08:31:53.711 dCatima[44602:125546] perf: stall 72 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 6 ms), drawing 0 ms (0 views), other 72 ms
2026-12-29 08:31:53.784 dCatima[44602:125546] perf: stall 72 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 20 ms (12 views), other 50 ms
2026-12-29 08:31:53.837 dCatima[44602:125546] perf: 1 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 72.8 ms, runtime work 74 us avg, 74 us max | so far 2 s drawing, 12 stalls, 6 over 50 ms, longest 475.4 ms, work max 1290 us
2026-12-29 08:32:03.070 dCatima[44602:125546] lab-rotate: asked for 2 portrait
2026-12-29 08:32:03.124 dCatima[44602:125546] droid: content frame 0,62 402x778 of 402x874 points
2026-12-29 08:32:03.868 dCatima[44602:125546] perf: 1 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 34.0 ms, runtime work 29 us avg, 29 us max | so far 3 s drawing, 14 stalls, 6 over 50 ms, longest 475.4 ms, work max 1290 us
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:31:53.571 Df dCatima[44602:1ea6a] [com.apple.UIKit:Orientation] <UIWindowScene: 0x10e920800> (44B8138B-B59D-42C9-8253-EF95685AB06D) Scene updated orientation preferences: ( Pu ) -> ( Pu Ll Lr )
2026-12-29 08:31:53.575 Df dCatima[44602:1ea6a] (labrotate.dylib) lab-rotate: asked for 1 left
2026-12-29 08:31:53.577 Df dCatima[44602:1ea6a] [com.apple.FrontBoard:SceneClient] [(FBSceneManager):sceneID:com.duckyisc00l.dcatima-default] Sending action(s) in update: <_UIOrientationRequestAction: 0xae3a0000>
2026-12-29 08:31:53.646 Df dCatima[44602:1ea6a] [com.apple.runningboard:connection] Creating side-channel connection to com.apple.runningboard
2026-12-29 08:31:53.646 Df dCatima[44602:1ea6a] [com.apple.xpc:connection] [0x10ea2b0c0] activating connection: mach=true listener=false peer=false name=com.apple.runningboard
2026-12-29 08:31:53.649 Df dCatima[44602:1ea6a] [com.apple.runningboard:process] Hit the server for a process handle 1ed26ff80000ae3a that resolved to: [app<com.duckyisc00l.dcatima((null))>:44602]
2026-12-29 08:31:53.650 Df dCatima[44602:1ea6a] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.dcatima-default  persistentID: 44B8138B-B59D-42C9-8253-EF95685AB06D
2026-12-29 08:31:53.650 Df dCatima[44602:1ea6a] [com.apple.UIKit:Orientation] <UIWindowScene: 0x10e920800> (44B8138B-B59D-42C9-8253-EF95685AB06D) Scene will change interface orientation: landscapeLeft (4)
2026-12-29 08:31:53.653 Df dCatima[44602:1ea6a] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x10e920800> (44B8138B-B59D-42C9-8253-EF95685AB06D)
2026-12-29 08:31:53.670 Df dCatima[44602:1ea6a] droid: content frame 62,0 750x382 of 874x402 points
2026-12-29 08:31:53.710 Df dCatima[44602:1ea6a] [com.apple.UIKit:InterfaceStyle] Should send trait collection or coordinate space update, interface style 1 -> 1, <UIWindowScene: 0x10e920800> (44B8138B-B59D-42C9-8253-EF95685AB06D)
2026-12-29 08:31:53.711 Df dCatima[44602:1ea6a] perf: stall 72 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 6 ms), drawing 0 ms (0 views), other 72 ms
2026-12-29 08:31:53.784 Df dCatima[44602:1ea6a] perf: stall 72 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 20 ms (12 views), other 50 ms
2026-12-29 08:31:53.815 Df dCatima[44602:1ea6a] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.dcatima-default  persistentID: 44B8138B-B59D-42C9-8253-EF95685AB06D
2026-12-29 08:31:53.837 Df dCatima[44602:1ea6a] perf: 1 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 72.8 ms, runtime work 74 us avg, 74 us max | so far 2 s drawing, 12 stalls, 6 over 50 ms, longest 475.4 ms, work max 1290 us
2026-12-29 08:32:03.070 Df dCatima[44602:1ea6a] (labrotate.dylib) lab-rotate: asked for 2 portrait
2026-12-29 08:32:03.071 Df dCatima[44602:1ea6a] [com.apple.FrontBoard:SceneClient] [(FBSceneManager):sceneID:com.duckyisc00l.dcatima-default] Sending action(s) in update: <_UIOrientationRequestAction: 0xae3a0001>
2026-12-29 08:32:03.114 Df dCatima[44602:1ea6a] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.dcatima-default  persistentID: 44B8138B-B59D-42C9-8253-EF95685AB06D
2026-12-29 08:32:03.114 Df dCatima[44602:1ea6a] [com.apple.UIKit:Orientation] <UIWindowScene: 0x10e920800> (44B8138B-B59D-42C9-8253-EF95685AB06D) Scene will change interface orientation: portrait (1)
2026-12-29 08:32:03.115 Df dCatima[44602:1ea6a] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x10e920800> (44B8138B-B59D-42C9-8253-EF95685AB06D)
2026-12-29 08:32:03.124 Df dCatima[44602:1ea6a] droid: content frame 0,62 402x778 of 402x874 points
2026-12-29 08:32:03.131 Df dCatima[44602:1ea6a] [com.apple.UIKit:InterfaceStyle] Should send trait collection or coordinate space update, interface style 1 -> 1, <UIWindowScene: 0x10e920800> (44B8138B-B59D-42C9-8253-EF95685AB06D)
2026-12-29 08:32:03.205 Df dCatima[44602:1ea6a] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.dcatima-default  persistentID: 44B8138B-B59D-42C9-8253-EF95685AB06D
2026-12-29 08:32:03.868 Df dCatima[44602:1ea6a] perf: 1 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 34.0 ms, runtime work 29 us avg, 29 us max | so far 3 s drawing, 14 stalls, 6 over 50 ms, longest 475.4 ms, work max 1290 us
## where the time went
+0s start
+3s signed
+7s booted, home screen up
+9s installed
+11s launched
+29s watched 15s
+29s input tool ready
+58s steps done
+80s recording turned into GIF and contact sheet
+85s logs read, done
