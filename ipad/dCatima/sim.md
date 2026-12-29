SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dcatima (dCatima)
simulator: iPad B162E23C-3E15-4C71-AEEE-BEE2161DE1D6
Mach-O 64-bit executable arm64
com.duckyisc00l.dcatima: 59509
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 546x786 points (steps may give X and Y in points or as 50%)
shot main
ui main: Catima | Horizontal scroll bar, 1 page | 0% | Welcome to Catima | Click the + plus button to add a card, or import from the ⋮  | Add | The app hit an error (Application.onCreate): java.lang.refle
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:3: lx-jni: field mNativePath J: not found
sim-console.log:5: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:6: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:16: droid-crash: Application.onCreate: java.lang.reflect.InvocationTargetException   [x2 similar]
sim-console.log:35: Caused by: java.lang.NullPointerException
sim-console.log:42: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:46: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:51: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:67: droid: widget drawing (no widget placed yet) protect.card_locker.ListWidget: java.lang.ArithmeticException   [x2 similar]
sim-console.log:68: objc[59509]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x113e0c310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:80: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:86: [com.apple.UIKit:UIFocus] Failed to update focus with context <UIFocusUpdateContext: 0x10a90cd20; previouslyFocusedItem: (nil); nextFocusedItem: (nil); focusHeading: None>. No additional info available.   [x3 similar]
sim-applog.log:97: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:173: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:180: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:181: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:206: [com.apple.BoardServices:XPCErrors] [C:3] Alloc com.apple.PointerUI.pointeruid.service
sim-applog.log:239: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
## smoothness (perf probe)
perf: before main(): launch command to process start 3 s, process start to main() 3.0 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: slow draw 101 ms in android.widget.TextView#ffffffff 0x0
perf: image FloatingActionButton#7f090124 -> ic_add_white_24dp.png
perf: image AppCompatImageView#7f0902ed -> ic_launcher_foreground.png
perf: image AppCompatImageView#7f09024b -> abc_ic_search_api_material.png
perf: image AppCompatImageView#7f09024e -> abc_ic_go_search_api_material.png
perf: image AppCompatImageView#7f09024c -> abc_ic_clear_material.png
perf: image AppCompatImageView#7f090252 -> abc_ic_voice_search_api_material.png
perf: image AppCompatImageView#7f09024f -> abc_ic_search_api_material.png
perf: warmed the main font in 249 ms (background, from main())
perf: flat views 16, turned real: children 2, touches 4, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 7723 ms after launch, 1706 ms after main()
perf: startup (ms after main): app delegate 96, didFinishLaunching 439, native libraries 455, droid start 712, Application made 714, providers 734, Application.onCreate 760, window 770, MainActivity resumed 1446, MainActivity.onCreate 1447, first frame 1706
perf: stall 511 ms = app code (taps, posts) 319 ms (inflating 142 ms, 3 layouts), frame pass 0 ms (measure+layout 28 ms), drawing 244 ms (17 views), other 0 ms
perf:   by view class (own ms x calls): MaterialToolbar 43 ms (measure 0.0 x2, layout 0.0 x1, create 6.3 x1, attach 36.6 x1); RecyclerView 33 ms (create 32.9 x1, attach 0.2 x1); MaterialTextView 30 ms (measure 23.8 x4, layout 0.0 x2, create 6.0 x5, attach 0.5 x5); TabLayout 28 ms (create 19.4 x1, attach 9.2 x1); FloatingActionButton 12 ms (measure 0.1 x2, layout 0.0 x1, create 11.0 x1, attach 1.1 x1); TextView 3 ms (measure 3.5 x2, layout 0.0 x1); AppCompatImageView 3 ms (measure 0.0 x2, layout 0.0 x1, create 2.3 x6, attach 0.9 x6); SearchAutoComplete 2 ms (create 2.1 x1, attach 0.7 x1)
perf: 2 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 511.6 ms, runtime work 739 us avg, 739 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 511.6 ms, work max 739 us
perf: warmed 95 view classes in 11 ms (background)
perf: warmed fallback fonts in 786 ms (background), each ms: 77 76 30 13 10 29 0 113 11 13 2 1 5 0 0 0 2 0
perf: text input warmed in 48 ms
perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
perf: startup at 15 s (ms after main): app delegate 96, didFinishLaunching 439, native libraries 455, droid start 712, Application made 714, providers 734, Application.onCreate 760, window 770, MainActivity resumed 1446, MainActivity.onCreate 1447, text input warmed 5858
## last lines of the app's output
2026-12-29 09:12:36.899 dCatima[59509:417325] perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
2026-12-29 09:12:37.710 dCatima[59509:418297] D/ProfileInstaller: Installing profile for me.hackerchick.catima
2026-12-29 09:12:46.044 dCatima[59509:417325] perf: startup at 15 s (ms after main): app delegate 96, didFinishLaunching 439, native libraries 455, droid start 712, Application made 714, providers 734, Application.onCreate 760, window 770, MainActivity resumed 1446, MainActivity.onCreate 1447, text input warmed 5858
2026-12-29 09:12:51.809 dCatima[59509:417399] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:165)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:12:51.810 dCatima[59509:417399] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:197)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:12:51.810 dCatima[59509:417399] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:197)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:1743)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:12:51.810 dCatima[59509:417399] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java)
2026-12-29 09:12:51.810 dCatima[59509:417399] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:69)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:12:51.811 dCatima[59509:417399] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:1875537592)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:13:01.376 dCatima[59509:417325] ax: first ask from accessibility, 2 elements
## app's system log (last lines, full in sim-applog.log)
2026-12-29 09:12:51.810 Df dCatima[59509:65e77] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:197)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:1743)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:12:51.810 Df dCatima[59509:65e77] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java)
2026-12-29 09:12:51.810 Df dCatima[59509:65e77] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:69)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:12:51.811 Df dCatima[59509:65e77] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:1875537592)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:13:01.376 Df dCatima[59509:65e2d] ax: first ask from accessibility, 2 elements
## where the time went
+0s start
+4s signed
+9s booted, home screen up
+12s installed
+21s launched
+47s watched 15s
+47s input tool ready
+59s steps done
+73s recording turned into GIF and contact sheet
+77s logs read, done
