SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.dfossifycalendar (dFossifyCalendar)
simulator: iPad B162E23C-3E15-4C71-AEEE-BEE2161DE1D6
Mach-O 64-bit executable arm64
com.duckyisc00l.dfossifycalendar: 67373
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 546x786 points (steps may give X and Y in points or as 50%)
shot main
ui main: Calendar | Search | Change view | Settings | About | No items found. | Type in at least 2 characters to start the search. | Event | Task | Go to previous month | November | Go to next month | 1 November | 2 November | 3 November | 4 November | 5 November | 6 November | 7 November | 8 November | 9 November | 10 November | 11 November | 12 November | 13 November | 14 November | 15 November | 16 November | 17 November | 18 November | 19 November | 20 November | 21 November | 22 November | 23 November | 24 November | 25 November | 26 November | 27 November | 28 November | 29 November | 30 November | 1 December | 2 December | 3 December | 4 December | 5 December | 6 December | 7 December | 8 December | 9 December | 10 December | 11 December | 12 December | December | 13 December | 14 December | 15 December | 16 December | 17 December | 18 December | 19 December | 20 December | 21 December | 22 December | 23 December | 24 December | 25 December | 26 December | 27 December | 28 December | 29 December | 30 December | 31 December | 1 January | 2 January | 3 January | 4 January | 5 January | 6 January | 7 January | 8 January | 9 January | January 2027 | 10 January | 11 January | 12 January | 13 January | 14 January | 15 January | 16 January | 17 January | 18 January | 19 January | 20 January | 21 January | 22 January | 23 January | 24 January | 25 January | 26 January | 27 January | 28 January | 29 January | 30 January | 31 January | 1 February | 2 February | 3 February | 4 February | 
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:3: lx-jni: field mNativePath J: not found
sim-console.log:5: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:6: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:9: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:10: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:23: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:29: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:43: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:55: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:56: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:64: droid-crash: uncaught on DefaultDispatcher-worker-2: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:72: droid-crash: uncaught on DefaultDispatcher-worker-2 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:81: objc[67373]: Class UIAccessibilityLoaderWebShared is implemented in both /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/System/Library/AccessibilityBundles/WebCore.axbundle/WebCore (0x112470310) and /Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runt
sim-applog.log:13: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:80: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:87: [com.apple.UIKit:UIFocus] Failed to update focus with context <UIFocusUpdateContext: 0x109d08b40; previouslyFocusedItem: (nil); nextFocusedItem: (nil); focusHeading: None>. No additional info available.   [x11 similar]
sim-applog.log:97: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:161: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:162: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:278: [com.apple.BoardServices:XPCErrors] [C:3] Alloc com.apple.PointerUI.pointeruid.service
## smoothness (perf probe)
perf: before main(): launch command to process start 1 s, process start to main() 2.4 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image AppCompatImageView#7f09052b -> ic_search_vector.png
perf: image AppCompatImageView#7f090243 -> ic_task_vector.png
perf: image MyFloatingActionButton#7f0900a5 -> ic_plus_vector.png
perf: image image -> ic_today_vector.png
perf: image image -> ic_change_view_vector.png
perf: image image -> ic_repeat_outline_vector.png
perf: image image -> ic_settings_cog_vector.png
perf: image image -> ic_change_view_vector.png
perf: image image -> ic_repeat_outline_vector.png
perf: image image -> ic_settings_cog_vector.png
perf: image image -> ic_info_vector.png
perf: image image -> ic_settings_cog_vector.png
perf: image image -> ic_info_vector.png
perf: image image -> ic_google_play_vector.png
perf: image m3#ffffffff -> ic_three_dots_vector.png
perf: first text measure on the main thread 0 ms
perf: image AppCompatImageView#7f090526 -> ic_chevron_left_vector.png
perf: image AppCompatImageView#7f090528 -> ic_chevron_right_vector.png
perf: image AppCompatImageView#7f090526 -> ic_chevron_left_vector.png
perf: image AppCompatImageView#7f090528 -> ic_chevron_right_vector.png
perf: image AppCompatImageView#7f090526 -> ic_chevron_left_vector.png
perf: image AppCompatImageView#7f090528 -> ic_chevron_right_vector.png
perf: warmed the main font in 597 ms (background, from main())
perf: flat views 22, turned real: children 3, touches 10, fade or turn 0, moving 0, overlap 0, used directly 0
perf: first frame 5379 ms after launch, 1839 ms after main()
perf: startup (ms after main): app delegate 169, didFinishLaunching 447, native libraries 453, droid start 712, Application made 714, providers 839, Application.onCreate 863, window 892, SplashActivity.onCreate 1182, MainActivity resumed 1412, MainActivity.onCreate 1413, first frame 1839
perf: stall 650 ms = app code (taps, posts) 377 ms (inflating 128 ms, 158 layouts), frame pass 0 ms (measure+layout 148 ms), drawing 134 ms (176 views), other 139 ms
perf:   by view class (own ms x calls): MySearchMenu 14 ms (measure 0.0 x2, layout 0.0 x1, create 13.1 x1, attach 1.1 x1); ConstraintLayout 9 ms (measure 0.9 x2, layout 0.0 x1, create 8.5 x1, attach 0.0 x1); MyViewPager 8 ms (measure 8.2 x2, layout 0.0 x1); MaterialToolbar 7 ms (measure 0.0 x2, layout 0.0 x1, create 6.6 x1, attach 0.4 x1); wg 5 ms (measure 0.9 x2, layout 0.0 x1, create 3.6 x1, attach 0.4 x1); AppCompatImageView 4 ms (measure 0.0 x14, layout 0.0 x7, create 2.6 x8, attach 2.2 x8); MyRecyclerView 3 ms (measure 0.0 x2, layout 0.1 x1, create 3.3 x2, attach 0.3 x2); MyFloatingActionButton 3 ms (measure 0.1 x2, layout 0.0 x1, create 2.8 x1, attach 0.4 x1)
perf: stall 223 ms = app code (taps, posts) 2 ms (inflating 0 ms, 0 layouts), frame pass 2 ms (measure+layout 1 ms), drawing 17 ms (137 views), other 201 ms
perf: stall 115 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (1 views), other 115 ms
perf: 5 frames, main thread stalls 5 over 16.7 ms, 3 over 50 ms, longest 650.9 ms, runtime work 785 us avg, 2182 us max | so far 1 s drawing, 5 stalls, 3 over 50 ms, longest 650.9 ms, work max 2182 us
perf: stall 67 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 67 ms
perf: flat views 25, turned real: children 3, touches 10, fade or turn 1, moving 0, overlap 0, used directly 0
perf: stall 209 ms = app code (taps, posts) 139 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 69 ms
perf: stall 52 ms = app code (taps, posts) 49 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 3 ms
perf: stall 69 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 69 ms
perf: stall 55 ms = app code (taps, posts) 53 ms (inflating 0 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 1 ms
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: warmed 91 view classes in 4 ms (background)
perf: main thread busy 751 ms, at: UIApplication.main < UIApplication.main:437 < Main.main:117
perf: flat views 36, turned real: children 3, touches 10, fade or turn 4, moving 0, overlap 0, used directly 0
perf: stall 804 ms = app code (taps, posts) 680 ms (inflating 17 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 123 ms
perf: 3 frames, main thread stalls 8 over 16.7 ms, 6 over 50 ms, longest 804.6 ms, runtime work 46 us avg, 48 us max | so far 2 s drawing, 13 stalls, 9 over 50 ms, longest 804.6 ms, work max 2182 us
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 80 ms = app code (taps, posts) 58 ms (inflating 2 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 20 ms
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 99 ms = app code (taps, posts) 90 ms (inflating 3 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 8 ms
perf: stall 112 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 112 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 65 ms = app code (taps, posts) 62 ms (inflating 8 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 3 ms (97 views), other 0 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 85 ms = app code (taps, posts) 80 ms (inflating 9 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 5 ms (97 views), other 0 ms
perf: stall 97 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 97 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 120 ms = app code (taps, posts) 105 ms (inflating 11 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (97 views), other 12 ms
perf: stall 63 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 63 ms
perf: 3 frames, main thread stalls 8 over 16.7 ms, 8 over 50 ms, longest 120.1 ms, runtime work 72 us avg, 118 us max | so far 3 s drawing, 21 stalls, 17 over 50 ms, longest 804.6 ms, work max 2182 us
perf: warmed fallback fonts in 740 ms (background), each ms: 135 110 31 14 4 19 1 0 0 11 6 0 3 1 4 0 0 0
perf: text input warmed in 135 ms
perf: stall 139 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 139 ms
perf: stall 88 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 88 ms
perf: startup at 15 s (ms after main): app delegate 169, didFinishLaunching 447, native libraries 453, droid start 712, Application made 714, providers 839, Application.onCreate 863, window 892, SplashActivity.onCreate 1182, MainActivity resumed 1412, MainActivity.onCreate 1413, text input warmed 6124
## last lines of the app's output
    at java.util.concurrent.locks.AbstractQueuedSynchronizer$ConditionObject.await(AbstractQueuedSynchronizer.java:2017)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:1050)
    at java.util.concurrent.ScheduledThreadPoolExecutor$DelayedWorkQueue.take(ScheduledThreadPoolExecutor.java:778)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java:1035)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:15:06.468 dFossifyCalendar[67373:437073] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:213)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:15:06.468 dFossifyCalendar[67373:437073] droid-thread: DefaultDispatcher-worker-1 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:117)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:0)
    at q80.run(Unknown Source)
2026-12-29 09:15:06.468 dFossifyCalendar[67373:437073] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:85)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:15:06.469 dFossifyCalendar[67373:437073] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:15:06.470 dFossifyCalendar[67373:437073] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:574)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:15:16.895 dFossifyCalendar[67373:436969] ax: check ok, 0 views hold painted text, 0 elements
## app's system log (last lines, full in sim-applog.log)
    at sun.misc.Unsafe.park(Unsafe.java:117)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:0)
    at q80.run(Unknown Source)
2026-12-29 09:15:06.468 Df dFossifyCalendar[67373:6ab51] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:85)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:15:06.468 Df dFossifyCalendar[67373:6ab51] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:15:06.469 Df dFossifyCalendar[67373:6ab51] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:574)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 09:15:16.895 Df dFossifyCalendar[67373:6aae9] ax: check ok, 0 views hold painted text, 0 elements
## where the time went
+0s start
+3s signed
+6s booted, home screen up
+8s installed
+12s launched
+32s watched 15s
+32s input tool ready
+44s steps done
+60s recording turned into GIF and contact sheet
+63s logs read, done
