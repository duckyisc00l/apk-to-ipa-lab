SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dcatima (dCatima)
simulator: iPhone SE lab 43454E9B-C064-466D-ACB2-BBE7772C7C4F
Mach-O 64-bit executable arm64
com.duckyisc00l.dcatima: 22536
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: Catima | Horizontal scroll bar, 1 page | 0% | Welcome to Catima | Click the + plus button to add a card, or import from the ⋮  | Add | The app hit an error (Application.onCreate): java.lang.refle
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:8: lx-jni: field mNativePath J: not found
sim-console.log:10: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:11: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:17: droid-crash: Application.onCreate: java.lang.reflect.InvocationTargetException   [x2 similar]
sim-console.log:36: Caused by: java.lang.NullPointerException
sim-console.log:42: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:45: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:50: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:68: droid: widget drawing (no widget placed yet) protect.card_locker.ListWidget: java.lang.ArithmeticException   [x2 similar]
sim-console.log:69: objc[22536]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x1153a4310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:84: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:98: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:170: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:171: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 2.5 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: slow draw 131 ms in android.widget.TextView#ffffffff 0x0
perf: image FloatingActionButton#7f090124 -> ic_add_white_24dp.png
perf: image AppCompatImageView#7f0902ed -> ic_launcher_foreground.png
perf: image AppCompatImageView#7f09024b -> abc_ic_search_api_material.png
perf: image AppCompatImageView#7f09024e -> abc_ic_go_search_api_material.png
perf: image AppCompatImageView#7f09024c -> abc_ic_clear_material.png
perf: image AppCompatImageView#7f090252 -> abc_ic_voice_search_api_material.png
perf: image AppCompatImageView#7f09024f -> abc_ic_search_api_material.png
perf: first frame 4581 ms after launch, 1327 ms after main()
perf: startup (ms after main): app delegate 91, didFinishLaunching 358, native libraries 366, droid start 615, Application made 616, providers 648, Application.onCreate 668, window 704, MainActivity resumed 1277, MainActivity.onCreate 1277, first frame 1327
perf: stall 186 ms = app code (taps, posts) 176 ms (inflating 99 ms, 3 layouts), frame pass 0 ms (measure+layout 19 ms), drawing 211 ms (2 views), other 0 ms
perf:   by view class (own ms x calls): TabLayout 46 ms (create 9.9 x1, attach 36.3 x1); MaterialTextView 24 ms (measure 16.2 x4, layout 0.0 x2, create 7.2 x5, attach 0.6 x5); FloatingActionButton 9 ms (measure 0.0 x2, layout 0.0 x1, create 7.8 x1, attach 1.1 x1); RecyclerView 5 ms (create 5.3 x1, attach 0.3 x1); MaterialToolbar 5 ms (measure 0.0 x2, layout 0.0 x1, create 4.9 x1, attach 0.5 x1); AppBarLayout 3 ms (measure 0.7 x2, layout 0.0 x1, create 2.7 x1, attach 0.1 x1); AppCompatImageView 2 ms (measure 0.0 x2, layout 0.0 x1, create 1.7 x6, attach 0.7 x6); SearchAutoComplete 2 ms (create 1.8 x1, attach 0.2 x1)
perf: flat views 16, turned real: children 2, touches 4, fade or turn 0, moving 0, overlap 0, used directly 0
perf: warmed the main font in 124 ms (background, from main())
perf: stall 112 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 63 ms (15 views), other 47 ms
perf: 3 frames, main thread stalls 4 over 16.7 ms, 2 over 50 ms, longest 186.1 ms, runtime work 192 us avg, 266 us max | so far 1 s drawing, 4 stalls, 2 over 50 ms, longest 186.1 ms, work max 266 us
perf: stall 213 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 213 ms
perf: warmed 95 view classes in 5 ms (background)
perf: stall 68 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 68 ms
perf: stall 89 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 89 ms
perf: text input warmed in 75 ms
perf: stall 80 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 80 ms
perf: warmed fallback fonts in 2313 ms (background), each ms: 1526 110 83 17 2 29 1 16 42 14 2 1 5 23 1 0 2 0
perf: startup at 15 s (ms after main): app delegate 91, didFinishLaunching 358, native libraries 366, droid start 615, Application made 616, providers 648, Application.onCreate 668, window 704, MainActivity resumed 1277, MainActivity.onCreate 1277, text input warmed 5791
perf: stall 85 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 85 ms
perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
## last lines of the app's output
2026-12-29 08:58:52.454 dCatima[22536:321151] perf: startup at 15 s (ms after main): app delegate 91, didFinishLaunching 358, native libraries 366, droid start 615, Application made 616, providers 648, Application.onCreate 668, window 704, MainActivity resumed 1277, MainActivity.onCreate 1277, text input warmed 5791
2026-12-29 08:58:58.147 dCatima[22536:321236] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:1875537592)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:58:58.156 dCatima[22536:321236] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:165)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:58:58.157 dCatima[22536:321236] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java)
2026-12-29 08:58:58.157 dCatima[22536:321236] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:197)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:58:58.157 dCatima[22536:321236] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:197)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:1743)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:58:58.158 dCatima[22536:321236] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:69)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:59:08.932 dCatima[22536:321151] perf: stall 85 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 85 ms
2026-12-29 08:59:09.152 dCatima[22536:321151] perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
2026-12-29 08:59:09.343 dCatima[22536:321151] ax: first ask from accessibility, 2 elements
## app's system log (last lines, full in sim-applog.log)
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java)
2026-12-29 08:58:58.157 Df dCatima[22536:4e6d4] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:197)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:58:58.157 Df dCatima[22536:4e6d4] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:197)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:1743)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:58:58.157 Df dCatima[22536:4e6d4] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:69)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:59:08.932 Df dCatima[22536:4e67f] perf: stall 85 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 85 ms
2026-12-29 08:59:09.152 Df dCatima[22536:4e67f] perf: stall 52 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 52 ms
2026-12-29 08:59:09.343 Df dCatima[22536:4e67f] ax: first ask from accessibility, 2 elements
## where the time went
+0s start
+7s signed
+17s booted, home screen up
+21s installed
+24s launched
+53s watched 15s
+53s input tool ready
+68s steps done
+86s recording turned into GIF and contact sheet
+91s logs read, done
