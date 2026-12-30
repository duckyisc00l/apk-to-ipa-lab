SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.sharecheck (ShareCheck)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.sharecheck: 4879
launched (try 1)
RESULT: still running after 30s
memory over 1 min: 144 MB at the end, peak 251 MB (too short a run to see a trend)
## first distinct errors (app output, then system log)
sim-console.log:3: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:4: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-applog.log:9: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:79: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:93: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:153: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:160: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:161: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:226: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 2.8 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image ImageView#7f050005 -> ic_dot.png
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 161 ms (background, from main())
perf: first frame 4943 ms after launch, 885 ms after main()
perf: startup (ms after main): app delegate 110, didFinishLaunching 158, native libraries 216, droid start 379, Application made 379, providers 379, Application.onCreate 500, window 542, MainActivity resumed 758, MainActivity.onCreate 761, first frame 885
perf: stall 250 ms = app code (taps, posts) 105 ms (inflating 54 ms, 1 layouts), frame pass 0 ms (measure+layout 20 ms), drawing 72 ms (33 views), other 72 ms
perf:   by view class (own ms x calls): LinearLayout 39 ms (measure 0.1 x14, layout 0.6 x7, create 0.5 x4, attach 37.9 x4); TextView 19 ms (measure 18.5 x20, layout 0.0 x9, create 0.7 x5, attach 0.4 x5); Spinner 2 ms (measure 0.0 x2, layout 0.0 x1, create 2.0 x1, attach 0.0 x1); Button 1 ms (measure 0.2 x16, layout 0.0 x6, create 0.3 x6, attach 0.5 x6)
perf: flat views 14, turned real: children 2, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 39 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 250.2 ms, runtime work 43 us avg, 153 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 250.2 ms, work max 153 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.0 ms, runtime work 53 us avg, 104 us max | so far 2 s drawing, 2 stalls, 1 over 50 ms, longest 250.2 ms, work max 153 us
perf: 8 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.0 ms, runtime work 82 us avg, 228 us max | so far 3 s drawing, 2 stalls, 1 over 50 ms, longest 250.2 ms, work max 228 us
perf: warmed fallback fonts in 845 ms (background), each ms: 116 137 16 14 15 32 6 7 12 22 10 13 4 2 8 0 4 3
perf: text input warmed in 25 ms
perf: startup at 15 s (ms after main): app delegate 110, didFinishLaunching 158, native libraries 216, droid start 379, Application made 379, providers 379, Application.onCreate 500, window 542, MainActivity resumed 758, MainActivity.onCreate 761, text input warmed 5581
perf: warmed 13 view classes in 38 ms (background)
## last lines of the app's output
    at java.lang.Thread.run(Thread.java)
2026-12-30 08:15:18.921 ShareCheck[4879:19873] droid-thread: Thread-11 RUNNABLE
2026-12-30 08:15:20.901 ShareCheck[4879:19878] perf: warmed 13 view classes in 38 ms (background)
2026-12-30 08:15:48.933 ShareCheck[4879:19873] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:65654)
2026-12-30 08:15:48.934 ShareCheck[4879:19873] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:53)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-30 08:15:48.935 ShareCheck[4879:19873] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:53)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-30 08:15:48.936 ShareCheck[4879:19873] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:0)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:197)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-30 08:15:48.936 ShareCheck[4879:19873] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:65636)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-30 08:15:48.936 ShareCheck[4879:19873] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:1907147720)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:97)
    at java.lang.Thread.run(Thread.java)
2026-12-30 08:15:48.937 ShareCheck[4879:19873] droid-thread: Thread-11 RUNNABLE
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-30 08:15:48.935 Df ShareCheck[4879:4da1] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java:0)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:197)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-30 08:15:48.936 Df ShareCheck[4879:4da1] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:65636)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-30 08:15:48.936 Df ShareCheck[4879:4da1] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:1907147720)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:97)
    at java.lang.Thread.run(Thread.java)
2026-12-30 08:15:48.937 Df ShareCheck[4879:4da1] droid-thread: Thread-11 RUNNABLE
## where the time went
+0s start
+236s simulator booted by prep.sh
+241s signed
+251s booted, home screen up
+268s installed
+274s launched
+382s watched 30s
+386s logs read, done
### prep.sh (background, from job start)
[+5s] AXe ready: v2.4.1
[+10s] Pillow ready
[+22s] frames.swift compiled
[+26s] fps.swift compiled
[+31s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+249s] simulator booted
[+249s] all ready
