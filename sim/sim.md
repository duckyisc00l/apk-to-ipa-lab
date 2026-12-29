SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.antiminel (AntimineL)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.antiminel: 8794
launched (try 1)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:6: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:7: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:24: W/AppLocalesStorageHelper: Reading app Locales : Locales record file not found: androidx.appcompat.app.AppCompatDelegate.application_locales_record_file   [x2 similar]
sim-console.log:25: D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.   [x2 similar]
sim-console.log:28: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:79: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:93: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:148: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:149: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 3 s, process start to main() 2.3 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image AppCompatImageView#7f08019c -> new_icon.png
perf: image AppCompatImageView#7f0801dd -> offer.png
perf: first text measure on the main thread 2 ms
perf: image image -> remove_ads.png
perf: image image -> mine.png
perf: image image -> play.png
perf: image image -> more.png
perf: image image -> themes.png
perf: image image -> controls.png
perf: image image -> settings.png
perf: image image -> stats.png
perf: image image -> old_games.png
perf: image image -> tutorial.png
perf: image image -> translate.png
perf: image image -> info.png
perf: warmed the main font in 69 ms (background, from main())
perf: first frame 6100 ms after launch, 880 ms after main()
perf: startup (ms after main): app delegate 119, didFinishLaunching 141, native libraries 150, droid start 362, Application made 367, providers 382, Application.onCreate 482, window 507, MainActivity resumed 716, MainActivity.onCreate 716, first frame 880
perf: stall 283 ms = app code (taps, posts) 125 ms (inflating 83 ms, 2 layouts), frame pass 0 ms (measure+layout 4 ms), drawing 126 ms (55 views), other 31 ms
perf:   by view class (own ms x calls): MaterialButton 44 ms (measure 0.2 x22, layout 1.3 x11, create 40.8 x20, attach 1.6 x20); ScrollView 10 ms (measure 0.0 x2, layout 0.0 x1, create 0.1 x1, attach 10.2 x1); MaterialTextView 7 ms (measure 0.6 x2, layout 0.4 x1, create 5.6 x9, attach 0.4 x9); MaterialCardView 6 ms (measure 0.0 x8, layout 0.0 x4, create 6.6 x5, attach 0.1 x5); LinearLayout 2 ms (measure 0.0 x12, layout 0.2 x6, create 0.1 x6, attach 2.5 x6); AppCompatImageView 2 ms (measure 0.0 x2, layout 0.0 x1, create 1.8 x2, attach 0.7 x2)
perf: flat views 24, turned real: children 3, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 3 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 283.5 ms, runtime work 197 us avg, 353 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 283.5 ms, work max 353 us
perf: warmed 83 view classes in 14 ms (background)
perf: text input warmed in 247 ms
perf: stall 255 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 255 ms
perf: warmed fallback fonts in 2767 ms (background), each ms: 332 54 9 6 4 7 0 8 8 123 123 883 535 10 261 0 1 0
perf: startup at 15 s (ms after main): app delegate 119, didFinishLaunching 141, native libraries 150, droid start 362, Application made 367, providers 382, Application.onCreate 482, window 507, MainActivity resumed 716, MainActivity.onCreate 716, text input warmed 5761
## last lines of the app's output
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at n5.a.run(Unknown Source)
2026-12-29 08:09:33.777 AntimineL[8794:30605] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:0)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:94)
    at java.lang.Thread.run(Thread.java:4)
2026-12-29 08:09:33.778 AntimineL[8794:30605] droid-thread: DefaultDispatcher-worker-3 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at n5.a.run(Unknown Source)
2026-12-29 08:09:33.778 AntimineL[8794:30605] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:53)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java:4)
2026-12-29 08:09:33.778 AntimineL[8794:30605] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:213)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:65636)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:65707)
    at java.lang.Thread.run(Thread.java:4)
2026-12-29 08:09:33.778 AntimineL[8794:30605] droid-thread: DefaultDispatcher-worker-1 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at n5.a.run(Unknown Source)
2026-12-29 08:09:33.778 AntimineL[8794:30605] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at n5.a.run(Unknown Source)
## app's system log (last lines, full in sim-applog.log)
    at n5.a.run(Unknown Source)
2026-12-29 08:09:33.768 Df AntimineL[8794:778d] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:53)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java:4)
2026-12-29 08:09:33.768 Df AntimineL[8794:778d] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:213)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:65636)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:65707)
    at java.lang.Thread.run(Thread.java:4)
2026-12-29 08:09:33.769 Df AntimineL[8794:778d] droid-thread: DefaultDispatcher-worker-1 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at n5.a.run(Unknown Source)
2026-12-29 08:09:33.769 Df AntimineL[8794:778d] droid-thread: DefaultDispatcher-worker-2 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:3391)
    at n5.a.run(Unknown Source)
## where the time went
+0s start
+0s simulator booted by prep.sh
+4s signed
+4s booted, home screen up
+22s installed
+27s launched
+80s watched 45s
+83s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.4.1
[+11s] Pillow ready
[+22s] frames.swift compiled
[+30s] fps.swift compiled
[+63s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+246s] simulator booted
[+246s] all ready
