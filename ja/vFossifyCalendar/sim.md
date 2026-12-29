SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.vfossifycalendar (vFossifyCalendar)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
app launched with: -AppleLanguages (ja) -AppleLocale ja_JP
com.duckyisc00l.vfossifycalendar: 9430
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
shot main
ui main: Calendar | 検索 | ビューの変更 | 設定 | 何も見つかりませんでした。 | 検索を開始するには少なくとも2文字以上の入力が必要です。 | 予定 | タスク | 先月に戻る | 12月 | 来月に進む | 29 11月 | 30 11月 | 1 12月 | 2 12月 | 3 12月 | 4 12月 | 5 12月 | 6 12月 | 7 12月 | 8 12月 | 9 12月 | 10 12月 | 11 12月 | 12 12月 | 13 12月 | 14 12月 | 15 12月 | 16 12月 | 17 12月 | 18 12月 | 19 12月 | 20 12月 | 21 12月 | 22 12月 | 23 12月 | 24 12月 | 25 12月 | 26 12月 | 27 12月 | 28 12月 | 29 12月 | 30 12月 | 31 12月 | 1 1月 | 2 1月 | 3 1月 | 4 1月 | 5 1月 | 6 1月 | 7 1月 | 8 1月 | 9 1月 | 新しい予定 | The app hit an error (uncaught on DefaultDispatcher-worker-2
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 15s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:7: lx-jni: field mNativePath J: not found
sim-console.log:9: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:10: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:28: droid: widgets: WidgetKit can't be told to reload (java.lang.UnsatisfiedLinkError: Library 'LabWidgets' not found); iPhone widgets refresh every 15 minutes   [x2 similar]
sim-console.log:29: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:30: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:38: droid-crash: uncaught on DefaultDispatcher-worker-2: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:46: droid-crash: uncaught on DefaultDispatcher-worker-2 (again, x2): java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:48: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:58: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:83: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:97: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:177: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:178: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 1.9 s (loading the program; ps gives whole seconds)
perf: probe on
perf: first text measure on the main thread 0 ms
perf: first frame 2922 ms after launch, 875 ms after main()
perf: startup (ms after main): app delegate 91, didFinishLaunching 206, native libraries 215, droid start 505, Application made 507, providers 596, Application.onCreate 610, window 624, SplashActivity.onCreate 865, first frame 875
perf: image AppCompatImageView#7f09052b -> ic_search_vector.png
perf: warmed the main font in 224 ms (background, from main())
perf: image AppCompatImageView#7f090243 -> ic_task_vector.png
perf: image MyFloatingActionButton#7f0900a5 -> ic_plus_vector.png
perf: image image -> ic_today_vector.png
perf: image image -> ic_change_view_vector.png
perf: image image -> ic_change_view_vector.png
perf: image image -> ic_repeat_outline_vector.png
perf: image image -> ic_settings_cog_vector.png
perf: image m3#ffffffff -> ic_three_dots_vector.png
perf: image AppCompatImageView#7f090526 -> ic_chevron_left_vector.png
perf: image AppCompatImageView#7f090528 -> ic_chevron_right_vector.png
perf: image AppCompatImageView#7f090526 -> ic_chevron_left_vector.png
perf: image AppCompatImageView#7f090528 -> ic_chevron_right_vector.png
perf: image AppCompatImageView#7f090526 -> ic_chevron_left_vector.png
perf: image AppCompatImageView#7f090528 -> ic_chevron_right_vector.png
perf: flat views 20, turned real: children 3, touches 10, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 405 ms = app code (taps, posts) 261 ms (inflating 99 ms, 147 layouts), frame pass 0 ms (measure+layout 116 ms), drawing 123 ms (176 views), other 20 ms
perf:   by view class (own ms x calls): wg 53 ms (measure 50.4 x2, layout 0.0 x1, create 2.7 x1, attach 0.2 x1); AppCompatImageView 13 ms (measure 0.0 x14, layout 0.0 x7, create 11.8 x8, attach 1.8 x8); MySearchMenu 12 ms (measure 0.0 x2, layout 0.0 x1, create 11.9 x1, attach 0.5 x1); MaterialToolbar 11 ms (measure 0.0 x2, layout 0.0 x1, create 11.6 x1, attach 0.3 x1); MyViewPager 7 ms (measure 7.7 x2, layout 0.1 x1); ConstraintLayout 6 ms (measure 0.2 x2, layout 0.0 x1, create 5.8 x1, attach 0.0 x1); MyFloatingActionButton 3 ms (measure 0.0 x2, layout 0.0 x1, create 3.2 x1, attach 0.3 x1); MyRecyclerView 3 ms (measure 0.0 x2, layout 0.2 x1, create 3.0 x2, attach 0.3 x2)
perf: stall 67 ms = app code (taps, posts) 3 ms (inflating 0 ms, 0 layouts), frame pass 2 ms (measure+layout 2 ms), drawing 0 ms (0 views), other 61 ms
perf: stall 82 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 7 ms (136 views), other 73 ms
perf: 5 frames, main thread stalls 5 over 16.7 ms, 3 over 50 ms, longest 405.5 ms, runtime work 2458 us avg, 6503 us max | so far 1 s drawing, 5 stalls, 3 over 50 ms, longest 405.5 ms, work max 6503 us
perf: warmed 91 view classes in 6 ms (background)
perf: flat views 23, turned real: children 3, touches 10, fade or turn 1, moving 0, overlap 0, used directly 0
perf: stall 58 ms = app code (taps, posts) 53 ms (inflating 1 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 4 ms
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 106 ms = app code (taps, posts) 103 ms (inflating 36 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 2 ms
perf:   by view class (own ms x calls): ListView 34 ms (create 0.2 x1, attach 33.7 x1); ImageView 2 ms (measure 0.0 x4, layout 0.0 x4, create 0.8 x6, attach 1.8 x6); MonthViewWrapper 1 ms (measure 0.1 x3, layout 1.7 x3); TextClock 1 ms (measure 0.5 x12, layout 0.0 x6, create 0.4 x7, attach 0.2 x7)
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 50 ms = app code (taps, posts) 44 ms (inflating 2 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 5 ms
perf: image ImageView#7f09057b -> ic_today_vector.png
perf: image ImageView#7f090581 -> ic_plus_vector.png
perf: stall 63 ms = app code (taps, posts) 58 ms (inflating 2 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (4 views), other 4 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 68 ms = app code (taps, posts) 63 ms (inflating 8 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (97 views), other 2 ms
perf: 6 frames, main thread stalls 7 over 16.7 ms, 5 over 50 ms, longest 106.3 ms, runtime work 54 us avg, 77 us max | so far 2 s drawing, 12 stalls, 8 over 50 ms, longest 405.5 ms, work max 6503 us
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 55 ms = app code (taps, posts) 52 ms (inflating 7 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (97 views), other 0 ms
perf: image ImageView#7f090526 -> ic_chevron_left_vector.png
perf: image ImageView#7f090525 -> ic_today_vector.png
perf: image ImageView#7f090528 -> ic_chevron_right_vector.png
perf: image ImageView#7f090527 -> ic_plus_vector.png
perf: stall 75 ms = app code (taps, posts) 69 ms (inflating 8 ms, 43 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (97 views), other 3 ms
perf: warmed fallback fonts in 645 ms (background), each ms: 0 75 10 17 12 19 0 2 2 9 26 1 1 0 0 1 5 0
perf: text input warmed in 20 ms
perf: startup at 15 s (ms after main): app delegate 91, didFinishLaunching 206, native libraries 215, droid start 505, Application made 507, providers 596, Application.onCreate 610, window 624, SplashActivity.onCreate 865, MainActivity resumed 1017, MainActivity.onCreate 1017, text input warmed 5660
perf: stall 57 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 57 ms
## last lines of the app's output
2026-12-29 11:17:32.528 vFossifyCalendar[9430:276928] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:197)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:65636)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:17:32.528 vFossifyCalendar[9430:276928] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:69)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:17:32.529 vFossifyCalendar[9430:276928] droid-thread: DefaultDispatcher-worker-1 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:66735)
    at sun.misc.Unsafe.park(Unsafe.java)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:0)
    at q80.run(Unknown Source)
2026-12-29 11:17:32.529 vFossifyCalendar[9430:276928] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 11:17:32.529 vFossifyCalendar[9430:276928] droid-thread: FinalizerWatchdogDaemon TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.sleepFor(Daemons.java:1)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForFinalization(Daemons.java:0)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:17:32.529 vFossifyCalendar[9430:276928] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15168)
    at java.lang.Thread.getAllStackTraces(Thread.java)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:17:42.504 vFossifyCalendar[9430:276848] ax: check ok, 0 views hold painted text, 0 elements
## app's system log (last lines, full in sim-applog.log)
2026-12-29 11:17:32.428 Df vFossifyCalendar[9430:439c0] droid-thread: DefaultDispatcher-worker-1 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:66735)
    at sun.misc.Unsafe.park(Unsafe.java)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:0)
    at q80.run(Unknown Source)
2026-12-29 11:17:32.429 Df vFossifyCalendar[9430:439c0] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:117)
2026-12-29 11:17:32.429 Df vFossifyCalendar[9430:439c0] droid-thread: FinalizerWatchdogDaemon TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at java.lang.Daemons$FinalizerWatchdogDaemon.sleepFor(Daemons.java:1)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForFinalization(Daemons.java:0)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:0)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:17:32.429 Df vFossifyCalendar[9430:439c0] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15168)
    at java.lang.Thread.getAllStackTraces(Thread.java)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java)
2026-12-29 11:17:42.404 Df vFossifyCalendar[9430:43970] ax: check ok, 0 views hold painted text, 0 elements
## where the time went
+0s start
+3s signed
+8s booted, home screen up
+10s installed
+12s launched
+32s watched 15s
+32s input tool ready
+43s steps done
+56s recording turned into GIF and contact sheet
+58s logs read, done
