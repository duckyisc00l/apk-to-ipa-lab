SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.tokencheckwindows (TokenCheckWindows)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.tokencheckwindows: 5665
launched (try 1)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-console.log:3: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:4: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:79: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:93: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:157: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:158: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 3 s, process start to main() 1.2 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image ImageView#7f050005 -> ic_dot.png
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 97 ms (background, from main())
perf: flat views 14, turned real: children 2, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 4193 ms after launch, 451 ms after main()
perf: startup (ms after main): app delegate 57, didFinishLaunching 77, native libraries 143, droid start 232, Application made 232, providers 232, Application.onCreate 246, window 266, MainActivity resumed 337, MainActivity.onCreate 340, first frame 451
perf: stall 144 ms = app code (taps, posts) 59 ms (inflating 20 ms, 1 layouts), frame pass 0 ms (measure+layout 23 ms), drawing 51 ms (33 views), other 33 ms
perf: 40 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 144.3 ms, runtime work 62 us avg, 290 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 144.3 ms, work max 290 us
perf: warmed 13 view classes in 0 ms (background)
perf: warmed fallback fonts in 683 ms (background), each ms: 114 72 33 7 3 13 0 5 9 20 2 2 2 2 0 0 0 0
perf: text input warmed in 18 ms
perf: startup at 15 s (ms after main): app delegate 57, didFinishLaunching 77, native libraries 143, droid start 232, Application made 232, providers 232, Application.onCreate 246, window 266, MainActivity resumed 337, MainActivity.onCreate 340, text input warmed 5299
## last lines of the app's output
2026-12-29 18:23:39.450 TokenCheckWindows[5665:22806] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
2026-12-29 18:24:09.511 TokenCheckWindows[5665:22806] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:53)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java:5)
2026-12-29 18:24:09.513 TokenCheckWindows[5665:22806] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15368)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:94)
    at java.lang.Thread.run(Thread.java:5)
2026-12-29 18:24:09.514 TokenCheckWindows[5665:22806] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:53)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java:5)
2026-12-29 18:24:09.515 TokenCheckWindows[5665:22806] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:0)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:165)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:5)
2026-12-29 18:24:09.515 TokenCheckWindows[5665:22806] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:53)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:207)
    at java.lang.Thread.run(Thread.java:5)
2026-12-29 18:24:09.515 TokenCheckWindows[5665:22806] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
## app's system log (last lines, full in sim-applog.log)
    at lab.droid.Droid$1.run(Droid.java:94)
    at java.lang.Thread.run(Thread.java:5)
2026-12-29 18:24:09.379 Df TokenCheckWindows[5665:5916] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:53)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java:5)
2026-12-29 18:24:09.379 Df TokenCheckWindows[5665:5916] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:0)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:165)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:5)
2026-12-29 18:24:09.380 Df TokenCheckWindows[5665:5916] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:53)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:207)
    at java.lang.Thread.run(Thread.java:5)
2026-12-29 18:24:09.380 Df TokenCheckWindows[5665:5916] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:116)
## where the time went
+0s start
+225s simulator booted by prep.sh
+226s signed
+239s booted, home screen up
+274s installed
+280s launched
+340s watched 30s
+369s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.4.1
[+11s] Pillow ready
[+29s] frames.swift compiled
[+32s] fps.swift compiled
[+64s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+237s] simulator booted
[+237s] all ready
