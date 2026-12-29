SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dantennapod (dAntennaPod)
simulator: iPad B162E23C-3E15-4C71-AEEE-BEE2161DE1D6
Mach-O 64-bit executable arm64
com.duckyisc00l.dantennapod: 53552
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 546x786 points (steps may give X and Y in points or as 50%)
shot main
ui main: AntennaPod | Home | Search | Welcome to AntennaPod! | You are not subscribed to any podcasts yet. Open the menu to | Queue | Inbox | Subscriptions | More
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:3: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:4: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:35: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:44: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:45: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:93: droid-missing: android.view.Window.getNavigationBarDividerColor()   [x2 similar]
sim-console.log:133: perf: image AppCompatImageView#7f0a023e -> ic_error.png   [x20 similar]
sim-console.log:179: D/WM-Processor: WorkerWrapper could not be found for 10987a10-1744-4de0-84b8-7aa353b19b73   [x6 similar]
sim-console.log:597: objc[53552]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x12bef8310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:10: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:79: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:86: [com.apple.UIKit:UIFocus] Failed to update focus with context <UIFocusUpdateContext: 0x110110e60; previouslyFocusedItem: (nil); nextFocusedItem: (nil); focusHeading: None>. No additional info available.   [x9 similar]
sim-applog.log:96: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:169: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:170: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:468: [com.apple.BoardServices:XPCErrors] [C:3] Alloc com.apple.PointerUI.pointeruid.service
## smoothness (perf probe)
perf: before main(): launch command to process start 28 s, process start to main() 2.4 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: warmed the main font in 76 ms (background, from main())
perf: first frame 31052 ms after launch, 1025 ms after main()
perf: startup (ms after main): app delegate 94, didFinishLaunching 170, native libraries 252, droid start 690, Application made 691, providers 758, Application.onCreate 813, window 846, SplashActivity resumed 985, SplashActivity.onCreate 985, first frame 1025
perf: image AppCompatImageView#7f0a02b7 -> ic_home.png
perf: image AppCompatImageView#7f0a02b7 -> ic_home.png
perf: image AppCompatImageView#7f0a02b7 -> ic_playlist_play.png
perf: image AppCompatImageView#7f0a02b7 -> ic_home.png
perf: image AppCompatImageView#7f0a02b7 -> ic_playlist_play.png
perf: image AppCompatImageView#7f0a02b7 -> ic_inbox.png
perf: image AppCompatImageView#7f0a02b7 -> ic_home.png
perf: image AppCompatImageView#7f0a02b7 -> ic_playlist_play.png
perf: image AppCompatImageView#7f0a02b7 -> ic_inbox.png
perf: image AppCompatImageView#7f0a02b7 -> ic_subscriptions.png
perf: image AppCompatImageView#7f0a02b7 -> ic_home.png
perf: image AppCompatImageView#7f0a02b7 -> ic_playlist_play.png
perf: image AppCompatImageView#7f0a02b7 -> ic_inbox.png
perf: image AppCompatImageView#7f0a02b7 -> ic_subscriptions.png
perf: image AppCompatImageView#7f0a02b7 -> dots_vertical.png
perf: image AppCompatImageView#7f0a006e -> ic_curved_arrow.png
perf: image AppCompatImageView#7f0a006d -> ic_curved_arrow.png
perf: image AppCompatImageView#7f0a00f9 -> ic_cancel.png
perf: image AppCompatImageView#ffffffff -> ic_arrow_right_white.png
perf: image AppCompatImageButton#7f0a03ba -> ic_shuffle.png
perf: image AppCompatImageButton#7f0a03ba -> ic_shuffle.png
perf: image AppCompatImageButton#7f0a03ba -> ic_shuffle.png
perf: image AppCompatImageButton#7f0a03ba -> ic_shuffle.png
perf: image AppCompatImageButton#7f0a03ba -> ic_shuffle.png
perf: image AppCompatImageView#ffffffff -> ic_settings.png
perf: image AppCompatImageButton#ffffffff -> ic_arrow_down.png
perf: image PlayButton#7f0a00bc -> ic_play_48dp.png
perf: image AppCompatImageButton#7f0a00c2 -> ic_fast_rewind.png
perf: image AppCompatImageButton#7f0a00be -> ic_playback_speed.png
perf: image AppCompatImageButton#7f0a00b6 -> ic_fast_forward.png
perf: image AppCompatImageButton#7f0a00c6 -> ic_skip_48dp.png
perf: image PlayButton#7f0a00bc -> ic_play_48dp.png
perf: image AppCompatImageView#7f0a038d -> ic_play_24dp.png
perf: image AppCompatImageView#7f0a038d -> ic_play_24dp.png
perf: image AppCompatImageView#7f0a038d -> ic_play_24dp.png
perf: image AppCompatImageView#7f0a038d -> ic_play_24dp.png
perf: image AppCompatImageView#7f0a038d -> ic_play_24dp.png
perf: image AppCompatImageView#7f0a038d -> ic_play_24dp.png
perf: image AppCompatImageView#7f0a0161 -> ic_drag_lighttheme.png
perf: image AppCompatImageView#7f0a03f2 -> ic_inbox.png
perf: image AppCompatImageView#7f0a0240 -> ic_videocam.png
perf: image AppCompatImageView#7f0a023a -> ic_star.png
perf: image AppCompatImageView#7f0a023f -> ic_playlist_play.png
perf: image AppCompatImageView#7f0a0161 -> ic_drag_lighttheme.png
perf: image AppCompatImageView#7f0a03f2 -> ic_inbox.png
perf: image AppCompatImageView#7f0a0240 -> ic_videocam.png
perf: image AppCompatImageView#7f0a023a -> ic_star.png
perf: image AppCompatImageView#7f0a023f -> ic_playlist_play.png
perf: image AppCompatImageView#7f0a038d -> ic_play_24dp.png
perf: image AppCompatImageView#7f0a038d -> ic_play_24dp.png
perf: image AppCompatImageView#7f0a038d -> ic_play_24dp.png
perf: image AppCompatImageView#7f0a038d -> ic_play_24dp.png
perf: image AppCompatImageView#7f0a038d -> ic_play_24dp.png
perf: image AppCompatImageView#7f0a038d -> ic_play_24dp.png
perf: image AppCompatImageView#7f0a0161 -> ic_drag_lighttheme.png
perf: image AppCompatImageView#7f0a03f2 -> ic_inbox.png
perf: image AppCompatImageView#7f0a0240 -> ic_videocam.png
perf: image AppCompatImageView#7f0a023a -> ic_star.png
perf: image AppCompatImageView#7f0a023f -> ic_playlist_play.png
perf: image AppCompatImageView#7f0a0161 -> ic_drag_lighttheme.png
perf: image AppCompatImageView#7f0a03f2 -> ic_inbox.png
perf: image AppCompatImageView#7f0a0240 -> ic_videocam.png
perf: image AppCompatImageView#7f0a023a -> ic_star.png
perf: image AppCompatImageView#7f0a023f -> ic_playlist_play.png
perf: image image -> ic_search.png
perf: image image -> ic_arrow_right_white.png
perf: image image -> ic_arrow_right_white.png
perf: image image -> ic_arrow_right_white.png
perf: image image -> ic_arrow_right_white.png
perf: image image -> ic_arrow_right_white.png
perf: image AppCompatImageView#7f0a023e -> ic_error.png
perf: image AppCompatImageView#7f0a022b -> ic_home.png
perf: image AppCompatImageView#7f0a023e -> ic_error.png
perf: image AppCompatImageView#7f0a022b -> ic_playlist_play.png
perf: image AppCompatImageView#7f0a023e -> ic_error.png
## last lines of the app's output
    at sun.misc.Unsafe.park(Unsafe.java:18852)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:0)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:9804)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:4176)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:10:36.003 dAntennaPod[53552:401067] droid-thread: RxCachedWorkerPoolEvictor-1 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java)
    at sun.misc.Unsafe.park(Unsafe.java:18852)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.awaitNanos(AbstractQueuedSynchronizer.java:2051)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:66596)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:778)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:9804)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:4176)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:10:36.003 dAntennaPod[53552:401067] droid-thread: Thread-23 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java)
    at sun.misc.Unsafe.park(Unsafe.java:18852)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:0)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:9804)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:4176)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:11:10.921 dAntennaPod[53552:401054] perf: main thread busy 716 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:117
2026-12-29 09:11:11.711 dAntennaPod[53552:401054] perf: main thread busy 1420 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:117
2026-12-29 09:11:12.486 dAntennaPod[53552:401054] perf: main thread busy 2210 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:117
2026-12-29 09:11:12.702 dAntennaPod[53552:400997] perf: stall 2789 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 2789 ms
2026-12-29 09:11:12.852 dAntennaPod[53552:400997] perf: stall 152 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 152 ms
objc[53552]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x12bef8310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebKit.axbundle/WebKit (0x11de34398). This may cause spurious casting failures and mysterious crashes. One of the duplicates must be removed or renamed.
2026-12-29 09:11:14.118 dAntennaPod[53552:400997] perf: stall 106 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 106 ms
2026-12-29 09:11:14.222 dAntennaPod[53552:400997] perf: stall 68 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 68 ms
2026-12-29 09:11:20.131 dAntennaPod[53552:400997] ax: first ask from accessibility, 3 elements
## app's system log (last lines, full in sim-applog.log)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:9804)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:4176)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:10:36.003 Df dAntennaPod[53552:61eab] droid-thread: Thread-23 WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java)
    at sun.misc.Unsafe.park(Unsafe.java:18852)
    at java.util.concurrent.locks.LockSupport.park(LockSupport.java:0)
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.LinkedBlockingQueue.take(LinkedBlockingQueue.java:410)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:9804)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:4176)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:11:10.921 Df dAntennaPod[53552:61e9e] perf: main thread busy 716 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:117
2026-12-29 09:11:11.711 Df dAntennaPod[53552:61e9e] perf: main thread busy 1420 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:117
2026-12-29 09:11:12.486 Df dAntennaPod[53552:61e9e] perf: main thread busy 2210 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:117
2026-12-29 09:11:12.638 A  dAntennaPod[53552:637fd] (CoreFoundation) Updating Key-Value Observers Of Preferences
2026-12-29 09:11:12.702 Df dAntennaPod[53552:61e65] perf: stall 2789 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 2789 ms
2026-12-29 09:11:12.852 Df dAntennaPod[53552:61e65] perf: stall 152 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 152 ms
2026-12-29 09:11:14.117 Df dAntennaPod[53552:61e65] perf: stall 106 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 106 ms
2026-12-29 09:11:14.222 Df dAntennaPod[53552:61e65] perf: stall 68 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 68 ms
2026-12-29 09:11:14.803 Df dAntennaPod[53552:61e65] [com.apple.BackBoard:Display] [FBSDisplaySource 1-1] silently connecting raw configuration: <FBSDisplayConfiguration: 0x110184c00; Main; mode: "820x1180@2x 60Hz sRGB SDR">
2026-12-29 09:11:20.131 Df dAntennaPod[53552:61e65] ax: first ask from accessibility, 3 elements
## where the time went
+0s start
+2s signed
+112s booted, home screen up
+126s installed
+158s launched
+256s watched 15s
+256s input tool ready
+280s steps done
+304s recording turned into GIF and contact sheet
+310s logs read, done
