SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.releasecheck (ReleaseCheck)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.releasecheck: 5309
launched (try 1)
RESULT: still running after 30s
memory over 2 min: 129 MB at the end, peak 242 MB (too short a run to see a trend)
## first distinct errors (app output, then system log)
sim-console.log:27: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:28: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:79: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:92: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:148: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:149: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:278: [com.apple.avfaudio:avae]      AVAudioIONodeImpl.mm:235   Engine@0x108cfa640: associating with audio session (0x0), error -10879
sim-applog.log:300: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1461  Could not load preset file, invalid model/product name!
sim-applog.log:389: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke_2: currentItem KVO: P/EP will willChange AVPlayer.currentItem
sim-applog.log:390: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/EP did willChange AVPlayer.currentItem
sim-applog.log:392: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: P/EP setting timeControlStatus=0, reasonForWaitingToPlay=(null)
sim-applog.log:393: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/EP will didChange AVPlayer.currentItem
sim-applog.log:394: [com.apple.coremedia:] <<<< AVPlayer >>>> -[AVPlayer _runOnIvarAccessQueueOperationThatMayChangeCurrentItemWithPreflightBlock:modificationBlock:error:]_block_invoke: currentItem KVO: P/EP did didChange AVPlayer.currentItem
## smoothness (perf probe)
perf: before main(): launch command to process start 62 s, process start to main() 3.7 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image ImageView#7f050005 -> ic_dot.png
perf: first text measure on the main thread 14 ms
perf: first frame 67256 ms after launch, 1810 ms after main()
perf: startup (ms after main): app delegate 166, didFinishLaunching 219, native libraries 402, droid start 699, Application made 700, providers 700, Application.onCreate 885, window 995, MainActivity resumed 1666, MainActivity.onCreate 1668, first frame 1810
perf: stall 469 ms = app code (taps, posts) 276 ms (inflating 120 ms, 1 layouts), frame pass 0 ms (measure+layout 30 ms), drawing 64 ms (35 views), other 129 ms
perf:   by view class (own ms x calls): TextView 30 ms (measure 29.0 x20, layout 0.0 x9, create 0.7 x5, attach 0.4 x5); LinearLayout 5 ms (measure 0.0 x14, layout 0.2 x7, create 0.3 x4, attach 5.0 x4); Spinner 1 ms (measure 0.0 x2, layout 0.0 x1, create 1.0 x1, attach 0.0 x1); Button 1 ms (measure 0.1 x20, layout 0.0 x8, create 0.4 x8, attach 0.4 x8)
perf: flat views 14, turned real: children 2, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 28 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 469.8 ms, runtime work 54 us avg, 86 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 469.8 ms, work max 86 us
perf: 58 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.5 ms, runtime work 75 us avg, 177 us max | so far 2 s drawing, 2 stalls, 1 over 50 ms, longest 469.8 ms, work max 177 us
perf: warmed the main font in 0 ms (background, from main())
perf: 19 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 17.0 ms, runtime work 108 us avg, 747 us max | so far 3 s drawing, 4 stalls, 1 over 50 ms, longest 469.8 ms, work max 747 us
perf: text input warmed in 52 ms
perf: stall 62 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 62 ms
perf: audio session ready in 1350 ms (off the main thread)
perf: startup at 15 s (ms after main): app delegate 166, didFinishLaunching 219, native libraries 402, droid start 699, Application made 700, providers 700, Application.onCreate 885, window 995, MainActivity resumed 1666, MainActivity.onCreate 1668, text input warmed 6340
perf: stall 67 ms = app code (taps, posts) 62 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 4 ms
perf: stall 335 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 335 ms
perf: warmed fallback fonts in 23681 ms (background), each ms: 12913 4196 281 896 196 1320 3 573 498 600 63 60 134 126 492 1 20 1
perf: stall 82 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 82 ms
perf: stall 50 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 50 ms
perf: stall 51 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 51 ms
perf: warmed 13 view classes in 59141 ms (background)
## last lines of the app's output
2026-12-30 05:42:36.463 ReleaseCheck[5309:21432] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:118)
2026-12-30 05:42:36.464 ReleaseCheck[5309:21432] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:165)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java)
2026-12-30 05:42:36.466 ReleaseCheck[5309:21432] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:165)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:1)
    at java.lang.Thread.run(Thread.java)
2026-12-30 05:42:36.468 ReleaseCheck[5309:21432] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:53)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-30 05:42:36.468 ReleaseCheck[5309:21432] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:574)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:97)
    at java.lang.Thread.run(Thread.java)
2026-12-30 05:42:36.468 ReleaseCheck[5309:21432] droid-thread: lab-view-warm RUNNABLE
    at android.view.LayoutInflater$2.run(LayoutInflater.java:203)
    at java.lang.Thread.run(Thread.java)
2026-12-30 05:42:36.469 ReleaseCheck[5309:21432] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-30 05:42:55.579 ReleaseCheck[5309:21447] perf: warmed 13 view classes in 59141 ms (background)
## app's system log (last lines, full in sim-applog.log)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:53)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-30 05:42:36.300 Df ReleaseCheck[5309:53b8] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:574)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:97)
    at java.lang.Thread.run(Thread.java)
2026-12-30 05:42:36.300 Df ReleaseCheck[5309:53b8] droid-thread: lab-view-warm RUNNABLE
    at android.view.LayoutInflater$2.run(LayoutInflater.java:203)
    at java.lang.Thread.run(Thread.java)
2026-12-30 05:42:36.301 Df ReleaseCheck[5309:53b8] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java)
2026-12-30 05:42:53.412 E  ReleaseCheck[5309:54b3] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-30 05:42:53.412 E  ReleaseCheck[5309:54b3] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-30 05:42:55.400 Df ReleaseCheck[5309:53c7] perf: warmed 13 view classes in 59141 ms (background)
## where the time went
+0s start
+154s simulator booted by prep.sh
+168s signed
+168s booted, home screen up
+193s installed
+296s launched
+436s watched 30s
+466s logs read, done
### prep.sh (background, from job start)
[+5s] AXe ready: v2.4.1
[+8s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+80s] Pillow ready
[+171s] simulator booted
[+255s] frames.swift compiled
[+266s] fps.swift compiled
[+266s] all ready
