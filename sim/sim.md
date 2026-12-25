SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.pfdicert (PFDicerT)
simulator: iPhone 18 Pro F852F897-E237-4900-A00E-504F5C61EED1
Mach-O 64-bit executable arm64
com.duckyisc00l.pfdicert: 4137
launched (try 1)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:18: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:22: D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.   [x2 similar]
sim-console.log:23: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-applog.log:2: [com.apple.xpc:connection] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:4: [com.apple.UIKit.tracing:UITraceManager] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:7: (C54AD6FA-9FF2-3EDB-9C8A-53A82682D342) <compose failure [shared UUID]>   [x3 similar]
sim-applog.log:8: [com.apple.UIKit:BackgroundTask] <compose failure [shared UUID]>   [x16 similar]
sim-applog.log:11: [com.apple.runningboard:connection] <compose failure [shared UUID]>   [x6 similar]
sim-applog.log:12: [com.apple.runningboard:process] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:22: [com.apple.FrontBoard:SceneExtension] <compose failure [shared UUID]>   [x43 similar]
sim-applog.log:23: [com.apple.UIKit:Application] <compose failure [shared UUID]>   [x9 similar]
sim-applog.log:24: [com.apple.BoardServices:Injection] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:31: [com.apple.FrontBoard:Common] <compose failure [shared UUID]>   [x8 similar]
sim-applog.log:38: [com.apple.runningboard:general] <compose failure [shared UUID]>
sim-applog.log:57: [com.apple.dt.xctest:Default] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:70: [com.apple.app_launch_measurement:ApplicationLaunch] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:71: [com.apple.UIKit:UIScreen] <compose failure [shared UUID]>   [x4 similar]
sim-applog.log:73: [com.apple.Accessibility:AXSupportCommon] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:80: [com.apple.UIKit:InterfaceStyle] <compose failure [shared UUID]>   [x45 similar]
sim-applog.log:83: [com.apple.UIKit:HomeAffordanceObservation] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:84: [com.apple.BacklightServices:scenes] <compose failure [shared UUID]>   [x2 similar]
sim-applog.log:86: [com.apple.UIKit:EventDeferring] <compose failure [shared UUID]>   [x7 similar]
sim-applog.log:87: [com.apple.GenerativeModels:availability] <compose failure [shared UUID]>   [x4 similar]
... and 19 more distinct errors
## smoothness (perf probe)
perf: probe on
perf: stall 99 ms = app code (taps, posts) 20 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 3 ms (1 views), other 75 ms
perf: image ImageView#ffffffff -> ic_splash.png
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 240 ms (background, from main())
perf: flat views 10, turned real: children 4, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 7506 ms after launch, 915 ms after main()
perf: stall 178 ms = app code (taps, posts) 81 ms (inflating 42 ms, 3 layouts), frame pass 0 ms (measure+layout 20 ms), drawing 40 ms (13 views), other 56 ms
perf:   by view class (own ms x calls): Button 27 ms (measure 1.0 x2, layout 0.0 x1, create 25.7 x2, attach 0.2 x2); MaterialTextView 9 ms (measure 0.0 x4, layout 0.0 x2, create 9.0 x2, attach 0.6 x2); ViewPager 7 ms (measure 6.4 x2, layout 0.0 x1, create 0.8 x1, attach 0.2 x1); GridLayout 1 ms (measure 0.0 x2, layout 0.0 x1, create 1.4 x1, attach 0.4 x1)
perf: 3 frames, main thread stalls 2 over 16.7 ms, 2 over 50 ms, longest 178.6 ms, runtime work 582 us avg, 847 us max | so far 1 s drawing, 2 stalls, 2 over 50 ms, longest 178.6 ms, work max 847 us
perf: warmed 69 view classes in 1 ms (background)
perf: text input warmed in 221 ms
perf: stall 229 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 229 ms
perf: warmed fallback fonts in 822 ms (background), each ms: 160 131 14 13 10 29 0 10 16 29 2 5 3 0 0 0 1 0
## last lines of the app's output
    at java.lang.Thread.getStackTrace(Thread.java:574)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:87)
    at java.lang.Thread.run(Thread.java:837)
2026-12-25 00:17:02.180 PFDicerT[4137:18865] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:364)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:131)
    at java.lang.Thread.run(Thread.java:837)
2026-12-25 00:17:02.182 PFDicerT[4137:18865] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:364)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:231)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:208)
    at java.lang.Thread.run(Thread.java:837)
2026-12-25 00:17:02.183 PFDicerT[4137:18865] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:442)
    at lab.droid.ios.Main.main(Main.java:113)
2026-12-25 00:17:02.185 PFDicerT[4137:18865] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:991)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:44)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:18)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:837)
2026-12-25 00:17:02.191 PFDicerT[4137:18865] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:401)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:102)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java:837)
2026-12-25 00:17:02.191 PFDicerT[4137:18865] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:574)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:87)
    at java.lang.Thread.run(Thread.java:837)
## app's system log (last lines, full in sim-applog.log)
2026-12-25 00:17:02.183 Df PFDicerT[4137:49b1] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:442)
    at lab.droid.ios.Main.main(Main.java:113)
2026-12-25 00:17:02.185 Df PFDicerT[4137:49b1] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:991)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:44)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:18)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:837)
2026-12-25 00:17:02.186 Df PFDicerT[4137:49b1] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:401)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:102)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java:837)
2026-12-25 00:17:02.191 Df PFDicerT[4137:49b1] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:574)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:87)
    at java.lang.Thread.run(Thread.java:837)
## where the time went
+0s start
+1s simulator booted by prep.sh
+3s signed
+16s booted, home screen up
+36s installed
+38s launched
+98s watched 45s
+102s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.3.0
[+5s] simulator F852F897-E237-4900-A00E-504F5C61EED1: booting
[+306s] frames.swift compile failed (run.sh uses 'swift' instead)
[+309s] Pillow install failed
[+331s] simulator booted
[+371s] fps.swift compiled
[+371s] all ready
