SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dcatima (dCatima)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.dcatima: 11198
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot main
ui main: Catima | Horizontal scroll bar, 1 page | 0% | Welcome to Catima | Click the + plus button to add a card, or import from the ⋮  | Add | The app hit an error (Application.onCreate): java.lang.refle
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:5: lx-jni: field mNativePath J: not found
sim-console.log:7: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:8: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:16: droid-crash: Application.onCreate: java.lang.reflect.InvocationTargetException   [x2 similar]
sim-console.log:35: Caused by: java.lang.NullPointerException
sim-console.log:41: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:45: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:50: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:70: droid: widget drawing (no widget placed yet) protect.card_locker.ListWidget: java.lang.ArithmeticException   [x2 similar]
sim-console.log:72: objc[11198]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x118618310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:82: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:96: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:170: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:171: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 20 s, process start to main() 2.7 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: slow draw 127 ms in android.widget.TextView#ffffffff 0x0
perf: image FloatingActionButton#7f090124 -> ic_add_white_24dp.png
perf: image AppCompatImageView#7f0902ed -> ic_launcher_foreground.png
perf: image AppCompatImageView#7f09024b -> abc_ic_search_api_material.png
perf: image AppCompatImageView#7f09024e -> abc_ic_go_search_api_material.png
perf: image AppCompatImageView#7f09024c -> abc_ic_clear_material.png
perf: image AppCompatImageView#7f090252 -> abc_ic_voice_search_api_material.png
perf: image AppCompatImageView#7f09024f -> abc_ic_search_api_material.png
perf: warmed the main font in 621 ms (background, from main())
perf: main thread busy 797 ms, at: UIApplication.main < UIApplication.main:437 < Main.main
perf: slow draw 102 ms in com.google.android.material.floatingactionbutton.FloatingActionButton#7f090124 168x168
perf: flat views 16, turned real: children 2, touches 4, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 26041 ms after launch, 2889 ms after main()
perf: startup (ms after main): app delegate 201, didFinishLaunching 655, native libraries 682, droid start 1051, Application made 1051, providers 1079, Application.onCreate 1105, window 1141, MainActivity resumed 1794, MainActivity.onCreate 1794, first frame 2889
perf: stall 1251 ms = app code (taps, posts) 195 ms (inflating 89 ms, 3 layouts), frame pass 0 ms (measure+layout 19 ms), drawing 300 ms (17 views), other 755 ms
perf:   by view class (own ms x calls): TabLayout 45 ms (create 16.4 x1, attach 28.7 x1); MaterialTextView 23 ms (measure 16.1 x4, layout 0.0 x2, create 7.2 x5, attach 0.4 x5); FloatingActionButton 6 ms (measure 0.0 x2, layout 0.0 x1, create 5.0 x1, attach 1.3 x1); MaterialToolbar 5 ms (measure 0.0 x2, layout 0.0 x1, create 4.2 x1, attach 0.8 x1); RecyclerView 3 ms (create 3.2 x1, attach 0.5 x1); SearchAutoComplete 3 ms (create 2.8 x1, attach 0.2 x1); AppCompatImageView 2 ms (measure 0.0 x2, layout 0.0 x1, create 1.6 x6, attach 0.6 x6); AppBarLayout 1 ms (measure 0.4 x2, layout 0.0 x1, create 1.0 x1, attach 0.1 x1)
perf: 1 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 1251.6 ms, runtime work 0 us avg, 0 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 1251.6 ms, work max 0 us
perf: stall 93 ms = app code (taps, posts) 5 ms (inflating 0 ms, 0 layouts), frame pass 1 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 86 ms
perf: warmed 95 view classes in 49 ms (background)
perf: stall 236 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 236 ms
perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
perf: 1 frames, main thread stalls 7 over 16.7 ms, 3 over 50 ms, longest 236.8 ms, runtime work 1369 us avg, 1369 us max | so far 2 s drawing, 8 stalls, 4 over 50 ms, longest 1251.6 ms, work max 1369 us
perf: warmed fallback fonts in 1148 ms (background), each ms: 311 160 59 25 6 29 0 16 38 15 3 28 6 3 0 6 13 0
perf: text input warmed in 42 ms
perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
perf: startup at 15 s (ms after main): app delegate 201, didFinishLaunching 655, native libraries 682, droid start 1051, Application made 1051, providers 1079, Application.onCreate 1105, window 1141, MainActivity resumed 1794, MainActivity.onCreate 1794, text input warmed 6274
## last lines of the app's output
2026-12-29 08:19:49.017 dCatima[11198:38851] perf: stall 56 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 56 ms
2026-12-29 08:19:49.920 dCatima[11198:39410] D/ProfileInstaller: Installing profile for me.hackerchick.catima
2026-12-29 08:19:57.734 dCatima[11198:38851] perf: startup at 15 s (ms after main): app delegate 201, didFinishLaunching 655, native libraries 682, droid start 1051, Application made 1051, providers 1079, Application.onCreate 1105, window 1141, MainActivity resumed 1794, MainActivity.onCreate 1794, text input warmed 6274
2026-12-29 08:20:03.849 dCatima[11198:38965] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:165)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:20:03.850 dCatima[11198:38965] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:197)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:20:03.850 dCatima[11198:38965] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:197)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:1743)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:20:03.851 dCatima[11198:38965] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:69)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:20:03.851 dCatima[11198:38965] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:1875537592)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:20:03.851 dCatima[11198:38965] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java)
2026-12-29 08:20:14.619 dCatima[11198:38851] ax: first ask from accessibility, 2 elements
## app's system log (last lines, full in sim-applog.log)
2026-12-29 08:20:03.850 Df dCatima[11198:9835] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:197)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:1743)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:20:03.851 Df dCatima[11198:9835] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:69)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:20:03.851 Df dCatima[11198:9835] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:1875537592)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:20:03.851 Df dCatima[11198:9835] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java)
2026-12-29 08:20:14.619 Df dCatima[11198:97c3] ax: first ask from accessibility, 2 elements
## where the time went
+0s start
+3s signed
+9s booted, home screen up
+20s installed
+45s launched
+74s watched 15s
+74s input tool ready
+89s steps done
+109s recording turned into GIF and contact sheet
+120s logs read, done
