SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dcatima (dCatima)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
app launched with: -AppleLanguages (ar) -AppleLocale ar_SA
com.duckyisc00l.dcatima: 82882
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
shot main
ui main: Catima | Horizontal scroll bar, 1 page | 0% | Welcome to Catima | Click the + plus button to add a card, or import from the ⋮  | Add | The app hit an error (Application.onCreate): java.lang.refle
after the steps: still running
fps: no motion seen (3 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:5: lx-jni: field mNativePath J: not found
sim-console.log:7: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:8: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:17: droid-crash: Application.onCreate: java.lang.reflect.InvocationTargetException   [x2 similar]
sim-console.log:36: Caused by: java.lang.NullPointerException
sim-console.log:42: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:44: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:49: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:64: objc[82882]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x1142c0310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-console.log:67: droid: widget drawing (no widget placed yet) protect.card_locker.ListWidget: java.lang.ArithmeticException   [x2 similar]
sim-applog.log:10: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:82: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:96: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:169: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:170: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 1.9 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: image FloatingActionButton#7f090124 -> ic_add_white_24dp.png
perf: image AppCompatImageView#7f0902ed -> ic_launcher_foreground.png
perf: image AppCompatImageView#7f09024b -> abc_ic_search_api_material.png
perf: image AppCompatImageView#7f09024e -> abc_ic_go_search_api_material.png
perf: image AppCompatImageView#7f09024c -> abc_ic_clear_material.png
perf: image AppCompatImageView#7f090252 -> abc_ic_voice_search_api_material.png
perf: image AppCompatImageView#7f09024f -> abc_ic_search_api_material.png
perf: warmed the main font in 109 ms (background, from main())
perf: first frame 3551 ms after launch, 1431 ms after main()
perf: startup (ms after main): app delegate 106, didFinishLaunching 314, native libraries 332, droid start 595, Application made 597, providers 622, Application.onCreate 646, window 682, MainActivity resumed 1274, MainActivity.onCreate 1274, first frame 1431
perf: stall 340 ms = app code (taps, posts) 211 ms (inflating 125 ms, 3 layouts), frame pass 0 ms (measure+layout 9 ms), drawing 201 ms (17 views), other 0 ms
perf:   by view class (own ms x calls): TabLayout 28 ms (create 6.4 x1, attach 21.6 x1); MaterialTextView 14 ms (measure 7.8 x4, layout 0.0 x2, create 5.0 x5, attach 1.1 x5); RecyclerView 7 ms (create 7.0 x1, attach 0.4 x1); FloatingActionButton 6 ms (measure 0.1 x2, layout 0.0 x1, create 5.5 x1, attach 0.8 x1); MaterialToolbar 2 ms (measure 0.0 x2, layout 0.0 x1, create 2.3 x1, attach 0.4 x1); AppCompatImageView 2 ms (measure 0.0 x2, layout 0.0 x1, create 1.8 x6, attach 0.7 x6); SearchAutoComplete 1 ms (create 1.4 x1, attach 0.4 x1); AppBarLayout 1 ms (measure 0.0 x2, layout 0.0 x1, create 0.9 x1, attach 0.1 x1)
perf: flat views 16, turned real: children 2, touches 4, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 2 frames, main thread stalls 3 over 16.7 ms, 1 over 50 ms, longest 340.7 ms, runtime work 558 us avg, 558 us max | so far 1 s drawing, 3 stalls, 1 over 50 ms, longest 340.7 ms, work max 558 us
perf: warmed 95 view classes in 6 ms (background)
perf: warmed fallback fonts in 426 ms (background), each ms: 6 1 7 5 1 0 0 0 0 3 0 0 1 0 0 3 0 1
perf: text input warmed in 22 ms
perf: startup at 15 s (ms after main): app delegate 106, didFinishLaunching 314, native libraries 332, droid start 595, Application made 597, providers 622, Application.onCreate 646, window 682, MainActivity resumed 1274, MainActivity.onCreate 1274, text input warmed 5743
## last lines of the app's output
2026-12-29 08:44:52.886 dCatima[82882:222804] perf: startup at 15 s (ms after main): app delegate 106, didFinishLaunching 314, native libraries 332, droid start 595, Application made 597, providers 622, Application.onCreate 646, window 682, MainActivity resumed 1274, MainActivity.onCreate 1274, text input warmed 5743
2026-12-29 08:44:55.977 dCatima[82882:222804] ax: first ask from accessibility, 2 elements
2026-12-29 08:44:58.533 dCatima[82882:223024] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:165)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:44:58.533 dCatima[82882:223024] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:1875537592)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:44:58.533 dCatima[82882:223024] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:197)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:44:58.533 dCatima[82882:223024] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:69)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:44:58.534 dCatima[82882:223024] droid-thread: FinalizerWatchdogDaemon TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.sleepFor(Daemons.java:2547)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForFinalization(Daemons.java:2815)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:1749)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:44:58.534 dCatima[82882:223024] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java)
## app's system log (last lines, full in sim-applog.log)
2026-12-29 08:44:58.533 Df dCatima[82882:36730] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:197)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:44:58.533 Df dCatima[82882:36730] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:69)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:44:58.534 Df dCatima[82882:36730] droid-thread: FinalizerWatchdogDaemon TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.sleepFor(Daemons.java:2547)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForFinalization(Daemons.java:2815)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:1749)
    at java.lang.Thread.run(Thread.java)
2026-12-29 08:44:58.534 Df dCatima[82882:36730] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java)
## where the time went
+0s start
+2s signed
+5s booted, home screen up
+7s installed
+9s launched
+27s watched 15s
+27s input tool ready
+36s steps done
+50s recording turned into GIF and contact sheet
+52s logs read, done
