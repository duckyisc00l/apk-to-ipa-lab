SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dcatima (dCatima)
simulator: iPhone 16e 9BCEBB3C-0C28-41F3-AB47-A863C2F4A483
Mach-O 64-bit executable arm64
com.duckyisc00l.dcatima: 96138
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 390x844 points (steps may give X and Y in points or as 50%)
shot main
ui main: Catima | Horizontal scroll bar, 1 page | 0% | Welcome to Catima | Click the + plus button to add a card, or import from the ⋮  | Add | The app hit an error (Application.onCreate): java.lang.refle
after the steps: still running
fps: no motion seen (2 frames decoded)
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
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:84: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:98: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:168: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:169: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 2.6 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: image FloatingActionButton#7f090124 -> ic_add_white_24dp.png
perf: image AppCompatImageView#7f0902ed -> ic_launcher_foreground.png
perf: image AppCompatImageView#7f09024b -> abc_ic_search_api_material.png
perf: image AppCompatImageView#7f09024e -> abc_ic_go_search_api_material.png
perf: image AppCompatImageView#7f09024c -> abc_ic_clear_material.png
perf: image AppCompatImageView#7f090252 -> abc_ic_voice_search_api_material.png
perf: image AppCompatImageView#7f09024f -> abc_ic_search_api_material.png
perf: warmed the main font in 88 ms (background, from main())
perf: slow draw 257 ms in com.google.android.material.floatingactionbutton.FloatingActionButton#7f090124 168x168
perf: flat views 16, turned real: children 2, touches 4, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 4927 ms after launch, 2088 ms after main()
perf: startup (ms after main): app delegate 499, didFinishLaunching 748, native libraries 757, droid start 993, Application made 994, providers 1018, Application.onCreate 1058, window 1070, MainActivity resumed 1595, MainActivity.onCreate 1595, first frame 2088
perf: stall 619 ms = app code (taps, posts) 177 ms (inflating 78 ms, 3 layouts), frame pass 1 ms (measure+layout 20 ms), drawing 460 ms (17 views), other 0 ms
perf:   by view class (own ms x calls): MaterialTextView 39 ms (measure 16.3 x4, layout 0.0 x2, create 22.8 x5, attach 0.6 x5); TabLayout 18 ms (create 7.2 x1, attach 11.6 x1); FloatingActionButton 9 ms (measure 0.2 x2, layout 0.0 x1, create 8.7 x1, attach 0.8 x1); RecyclerView 5 ms (create 5.7 x1, attach 0.2 x1); MaterialToolbar 3 ms (measure 0.0 x2, layout 0.2 x1, create 2.5 x1, attach 1.1 x1); AppBarLayout 2 ms (measure 1.0 x2, layout 0.6 x1, create 0.8 x1, attach 0.1 x1); AppCompatImageView 2 ms (measure 0.0 x2, layout 0.0 x1, create 1.4 x6, attach 0.6 x6); SearchAutoComplete 1 ms (create 0.9 x1, attach 0.2 x1)
perf: stall 80 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 79 ms
perf: 2 frames, main thread stalls 5 over 16.7 ms, 2 over 50 ms, longest 619.5 ms, runtime work 1505 us avg, 1505 us max | so far 1 s drawing, 5 stalls, 2 over 50 ms, longest 619.5 ms, work max 1505 us
perf: warmed 95 view classes in 5 ms (background)
perf: warmed fallback fonts in 763 ms (background), each ms: 133 109 15 7 23 20 0 1 29 6 2 3 12 3 0 0 1 2
perf: text input warmed in 36 ms
perf: startup at 15 s (ms after main): app delegate 499, didFinishLaunching 748, native libraries 757, droid start 993, Application made 994, providers 1018, Application.onCreate 1058, window 1070, MainActivity resumed 1595, MainActivity.onCreate 1595, text input warmed 6124
## last lines of the app's output
2026-12-29 09:25:43.717 dCatima[96138:511529] perf: text input warmed in 36 ms
2026-12-29 09:25:44.874 dCatima[96138:513139] D/ProfileInstaller: Installing profile for me.hackerchick.catima
2026-12-29 09:25:52.597 dCatima[96138:511529] perf: startup at 15 s (ms after main): app delegate 499, didFinishLaunching 748, native libraries 757, droid start 993, Application made 994, providers 1018, Application.onCreate 1058, window 1070, MainActivity resumed 1595, MainActivity.onCreate 1595, text input warmed 6124
2026-12-29 09:25:57.824 dCatima[96138:511529] ax: first ask from accessibility, 2 elements
2026-12-29 09:25:58.660 dCatima[96138:511926] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java)
2026-12-29 09:25:58.660 dCatima[96138:511926] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:197)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:25:58.661 dCatima[96138:511926] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:1875537592)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:25:58.661 dCatima[96138:511926] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:197)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:1743)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:25:58.661 dCatima[96138:511926] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:165)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:25:58.661 dCatima[96138:511926] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:69)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Thread.getStackTrace(Thread.java:1875537592)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:25:58.661 Df dCatima[96138:7cfb6] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:197)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:1743)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:25:58.661 Df dCatima[96138:7cfb6] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:165)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:25:58.661 Df dCatima[96138:7cfb6] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:69)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
## where the time went
+0s start
+7s signed
+13s booted, home screen up
+17s installed
+24s launched
+43s watched 15s
+43s input tool ready
+58s steps done
+75s recording turned into GIF and contact sheet
+80s logs read, done
