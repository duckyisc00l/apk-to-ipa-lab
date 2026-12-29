SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.tokenchecklinux (TokenCheckLinux)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.tokenchecklinux: 4735
launched (try 1)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:84: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:98: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:144: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:145: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 2.0 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image ImageView#7f050005 -> ic_dot.png
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 122 ms (background, from main())
perf: flat views 14, turned real: children 2, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 3571 ms after launch, 458 ms after main()
perf: startup (ms after main): app delegate 103, didFinishLaunching 122, native libraries 220, droid start 291, Application made 292, providers 292, Application.onCreate 301, window 312, MainActivity resumed 374, MainActivity.onCreate 375, first frame 458
perf: stall 105 ms = app code (taps, posts) 38 ms (inflating 9 ms, 1 layouts), frame pass 0 ms (measure+layout 12 ms), drawing 42 ms (33 views), other 24 ms
perf: 4 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 105.0 ms, runtime work 97 us avg, 239 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 105.0 ms, work max 239 us
perf: warmed 13 view classes in 4 ms (background)
perf: warmed fallback fonts in 1071 ms (background), each ms: 73 56 35 23 139 15 0 90 7 6 1 3 3 6 0 0 18 0
perf: text input warmed in 26 ms
perf: startup at 15 s (ms after main): app delegate 103, didFinishLaunching 122, native libraries 220, droid start 291, Application made 292, providers 292, Application.onCreate 301, window 312, MainActivity resumed 374, MainActivity.onCreate 375, text input warmed 5347
## last lines of the app's output
2026-12-29 19:28:30.314 TokenCheckLinux[4735:19044] perf: text input warmed in 26 ms
2026-12-29 19:28:39.973 TokenCheckLinux[4735:19044] perf: startup at 15 s (ms after main): app delegate 103, didFinishLaunching 122, native libraries 220, droid start 291, Application made 292, providers 292, Application.onCreate 301, window 312, MainActivity resumed 374, MainActivity.onCreate 375, text input warmed 5347
2026-12-29 19:28:45.293 TokenCheckLinux[4735:19104] droid-thread: FinalizerWatchdogDaemon TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:22496)
    at java.lang.Daemons$FinalizerWatchdogDaemon.sleepFor(Daemons.java:243)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForFinalization(Daemons.java:255)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:213)
    at java.lang.Thread.run(Thread.java)
2026-12-29 19:28:45.293 TokenCheckLinux[4735:19104] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:293)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-29 19:28:45.294 TokenCheckLinux[4735:19104] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:22496)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:1061)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 19:28:45.294 TokenCheckLinux[4735:19104] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 19:28:45.294 TokenCheckLinux[4735:19104] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 19:28:45.294 TokenCheckLinux[4735:19104] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:369461944)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java)
    at java.lang.Thread.run(Thread.java)
## app's system log (last lines, full in sim-applog.log)
2026-12-29 19:28:45.207 Df TokenCheckLinux[4735:4aa0] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:22496)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:1061)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 19:28:45.207 Df TokenCheckLinux[4735:4aa0] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 19:28:45.207 Df TokenCheckLinux[4735:4aa0] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 19:28:45.208 Df TokenCheckLinux[4735:4aa0] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:369461944)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java)
    at java.lang.Thread.run(Thread.java)
## where the time went
+0s start
+141s simulator booted by prep.sh
+144s signed
+156s booted, home screen up
+178s installed
+181s launched
+218s watched 30s
+220s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.4.1
[+7s] Pillow ready
[+14s] frames.swift compiled
[+15s] fps.swift compiled
[+34s] simulator 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F: booting
[+151s] simulator booted
[+151s] all ready
