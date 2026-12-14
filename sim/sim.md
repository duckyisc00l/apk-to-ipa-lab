SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.fossifycalendar (FossifyCalendar)
simulator: iPhone SE D4A45A9C-542C-41D1-95B4-4C3985FCF877
Mach-O 64-bit executable x86_64
com.duckyisc00l.fossifycalendar: 18859
launched (try 1)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
sim-console.log:14: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:16: droid-missing: android.app.ActivityManager.getHistoricalProcessExitReasons()   [x2 similar]
sim-console.log:17: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:18: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:26: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;	at s80.e(Unknown Source)	at s80.i(Unknown Source)	at s80.execute(Unknown Source)	at bq2.a(Unknown Source)	at l3.run(Unknown Source)	at q23.run(Unknown Source)	at q80.run(Unknown Source)   [x2 similar]
sim-console.log:27: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;	at q80.a(Unknown Source)	at q80.run(Unknown Source)   [x2 similar]
sim-console.log:32: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-applog.log:32: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:156: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:157: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:158: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:192: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
## smoothness (perf probe)
perf: probe on
perf: warmed the main font in 260 ms (background)
perf: image AppCompatImageView#7f09052b -> ic_search_vector.png
perf: image AppCompatImageView#7f090243 -> ic_task_vector.png
perf: image MyFloatingActionButton#7f0900a5 -> ic_plus_vector.png
perf: image image -> ic_today_vector.png
perf: image image -> ic_change_view_vector.png
perf: image image -> ic_change_view_vector.png
perf: image image -> ic_repeat_outline_vector.png
perf: image image -> ic_settings_cog_vector.png
perf: image m3#ffffffff -> ic_three_dots_vector.png
perf: slow draw 100 ms in android.widget.FrameLayout#ffffffff 0x0
perf: image AppCompatImageView#7f090526 -> ic_chevron_left_vector.png
perf: image AppCompatImageView#7f090528 -> ic_chevron_right_vector.png
perf: image AppCompatImageView#7f090526 -> ic_chevron_left_vector.png
perf: image AppCompatImageView#7f090528 -> ic_chevron_right_vector.png
perf: image AppCompatImageView#7f090526 -> ic_chevron_left_vector.png
perf: image AppCompatImageView#7f090528 -> ic_chevron_right_vector.png
perf: first frame 9330 ms after launch, 1980 ms after main()
perf: stall 472 ms = app code (taps, posts) 462 ms (inflating 386 ms, 147 layouts), frame pass 460 ms (measure+layout 460 ms), drawing 150 ms (26 views), other 0 ms
perf:   by view class (own ms x calls): AppCompatImageView 169 ms (measure 0.0 x14, layout 0.0 x7, create 163.7 x8, attach 5.3 x8); MyViewPager 110 ms (measure 110.3 x2, layout 0.0 x1); ConstraintLayout 13 ms (measure 1.3 x2, layout 0.0 x1, create 12.0 x1, attach 0.1 x1); MySearchMenu 13 ms (measure 0.3 x2, layout 0.0 x1, create 11.6 x1, attach 1.3 x1); MaterialToolbar 10 ms (measure 0.0 x2, layout 0.0 x1, create 7.7 x1, attach 2.1 x1); wg 6 ms (measure 0.1 x2, layout 0.0 x1, create 5.6 x1, attach 0.3 x1); MyRecyclerView 5 ms (measure 0.1 x2, layout 0.0 x1, create 4.6 x2, attach 0.6 x2); MyFloatingActionButton 5 ms (measure 0.2 x2, layout 0.0 x1, create 4.1 x1, attach 0.8 x1)
perf: stall 133 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (2 views), other 131 ms
perf: 23 frames, main thread stalls 7 over 16.7 ms, 2 over 50 ms, longest 472.1 ms, runtime work 21834 us avg, 460605 us max | so far 1 s drawing, 7 stalls, 2 over 50 ms, longest 472.1 ms, work max 460605 us
perf: warmed 91 view classes in 109 ms (background)
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.4 ms, runtime work 443 us avg, 3144 us max | so far 2 s drawing, 8 stalls, 2 over 50 ms, longest 472.1 ms, work max 460605 us
perf: text input warmed in 56 ms
perf: stall 60 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (2 views), other 60 ms
perf: 57 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 60.4 ms, runtime work 393 us avg, 1859 us max | so far 3 s drawing, 9 stalls, 3 over 50 ms, longest 472.1 ms, work max 460605 us
perf: warmed fallback fonts in 1128 ms (background), each ms: 391 494 30 13 5 45 0 2 0 49 31 54 3 1 1 0 1 0
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 22.0 ms, runtime work 528 us avg, 2930 us max | so far 4 s drawing, 10 stalls, 3 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 354 us avg, 543 us max | so far 5 s drawing, 10 stalls, 3 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 364 us avg, 531 us max | so far 6 s drawing, 10 stalls, 3 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 343 us avg, 693 us max | so far 7 s drawing, 10 stalls, 3 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 347 us avg, 721 us max | so far 8 s drawing, 10 stalls, 3 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 329 us avg, 445 us max | so far 9 s drawing, 10 stalls, 3 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 340 us avg, 589 us max | so far 10 s drawing, 10 stalls, 3 over 50 ms, longest 472.1 ms, work max 460605 us
perf: stall 66 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (2 views), other 66 ms
perf: 56 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 66.8 ms, runtime work 332 us avg, 545 us max | so far 11 s drawing, 11 stalls, 4 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 60 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.8 ms, runtime work 721 us avg, 18950 us max | so far 12 s drawing, 12 stalls, 4 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 390 us avg, 733 us max | so far 13 s drawing, 12 stalls, 4 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 333 us avg, 406 us max | so far 14 s drawing, 12 stalls, 4 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 340 us avg, 506 us max | so far 15 s drawing, 12 stalls, 4 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 333 us avg, 448 us max | so far 16 s drawing, 12 stalls, 4 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 414 us avg, 865 us max | so far 17 s drawing, 12 stalls, 4 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 420 us avg, 636 us max | so far 18 s drawing, 12 stalls, 4 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.9 ms, runtime work 384 us avg, 665 us max | so far 19 s drawing, 12 stalls, 4 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 24.2 ms, runtime work 724 us avg, 22143 us max | so far 20 s drawing, 13 stalls, 4 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.9 ms, runtime work 533 us avg, 8397 us max | so far 21 s drawing, 13 stalls, 4 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 430 us avg, 823 us max | so far 22 s drawing, 13 stalls, 4 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 514 us avg, 2560 us max | so far 23 s drawing, 13 stalls, 4 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 395 us avg, 725 us max | so far 24 s drawing, 13 stalls, 4 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.7 ms, runtime work 360 us avg, 631 us max | so far 25 s drawing, 13 stalls, 4 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 370 us avg, 725 us max | so far 26 s drawing, 13 stalls, 4 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 350 us avg, 511 us max | so far 27 s drawing, 13 stalls, 4 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 341 us avg, 455 us max | so far 28 s drawing, 13 stalls, 4 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 24.1 ms, runtime work 383 us avg, 1051 us max | so far 29 s drawing, 14 stalls, 4 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 363 us avg, 513 us max | so far 30 s drawing, 14 stalls, 4 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 413 us avg, 871 us max | so far 31 s drawing, 14 stalls, 4 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.2 ms, runtime work 564 us avg, 4204 us max | so far 32 s drawing, 15 stalls, 4 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.6 ms, runtime work 511 us avg, 3844 us max | so far 33 s drawing, 15 stalls, 4 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.7 ms, runtime work 448 us avg, 2980 us max | so far 34 s drawing, 15 stalls, 4 over 50 ms, longest 472.1 ms, work max 460605 us
perf: stall 63 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (2 views), other 62 ms
perf: 55 frames, main thread stalls 4 over 16.7 ms, 1 over 50 ms, longest 63.5 ms, runtime work 827 us avg, 10898 us max | so far 35 s drawing, 19 stalls, 5 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 10.3 ms, runtime work 552 us avg, 5470 us max | so far 36 s drawing, 19 stalls, 5 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 57 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 25.3 ms, runtime work 1259 us avg, 24080 us max | so far 37 s drawing, 21 stalls, 5 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.5 ms, runtime work 420 us avg, 875 us max | so far 38 s drawing, 21 stalls, 5 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 57 frames, main thread stalls 4 over 16.7 ms, 0 over 50 ms, longest 24.5 ms, runtime work 690 us avg, 5030 us max | so far 39 s drawing, 25 stalls, 5 over 50 ms, longest 472.1 ms, work max 460605 us
perf: stall 61 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 61 ms
perf: 50 frames, main thread stalls 7 over 16.7 ms, 1 over 50 ms, longest 61.6 ms, runtime work 1094 us avg, 16119 us max | so far 40 s drawing, 32 stalls, 6 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 19.7 ms, runtime work 447 us avg, 1924 us max | so far 41 s drawing, 33 stalls, 6 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 383 us avg, 742 us max | so far 42 s drawing, 33 stalls, 6 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 359 us avg, 499 us max | so far 43 s drawing, 33 stalls, 6 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 364 us avg, 641 us max | so far 44 s drawing, 33 stalls, 6 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 376 us avg, 811 us max | so far 45 s drawing, 33 stalls, 6 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 27.5 ms, runtime work 937 us avg, 23942 us max | so far 46 s drawing, 35 stalls, 6 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 60 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 20.8 ms, runtime work 542 us avg, 7389 us max | so far 47 s drawing, 37 stalls, 6 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 335 us avg, 439 us max | so far 48 s drawing, 37 stalls, 6 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.5 ms, runtime work 458 us avg, 2411 us max | so far 49 s drawing, 37 stalls, 6 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 353 us avg, 547 us max | so far 50 s drawing, 37 stalls, 6 over 50 ms, longest 472.1 ms, work max 460605 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 340 us avg, 514 us max | so far 51 s drawing, 37 stalls, 6 over 50 ms, longest 472.1 ms, work max 460605 us
## last lines of the app's output
2026-12-14 19:05:00.356 FossifyCalendar[18859:56553] perf: stall 134 ms = app code (taps, posts) 2 ms (inflating 0 ms, 0 layouts), frame pass 2 ms (measure+layout 1 ms), drawing 106 ms (2 views), other 21 ms
2026-12-14 19:05:00.579 FossifyCalendar[18859:56553] perf: stall 64 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (2 views), other 64 ms
2026-12-14 19:05:00.648 FossifyCalendar[18859:56553] perf: stall 69 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (2 views), other 68 ms
2026-12-14 19:05:01.036 FossifyCalendar[18859:56553] perf: 44 frames, main thread stalls 7 over 16.7 ms, 3 over 50 ms, longest 134.3 ms, runtime work 572 us avg, 2977 us max | so far 55 s drawing, 44 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:02.040 FossifyCalendar[18859:56553] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 362 us avg, 693 us max | so far 56 s drawing, 44 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:03.044 FossifyCalendar[18859:56553] perf: 57 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 36.3 ms, runtime work 644 us avg, 7064 us max | so far 57 s drawing, 47 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:04.046 FossifyCalendar[18859:56553] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.7 ms, runtime work 343 us avg, 669 us max | so far 58 s drawing, 47 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:05.046 FossifyCalendar[18859:56553] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.6 ms, runtime work 398 us avg, 1708 us max | so far 59 s drawing, 47 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:06.051 FossifyCalendar[18859:56553] perf: 60 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 18.7 ms, runtime work 593 us avg, 8980 us max | so far 60 s drawing, 48 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:07.052 FossifyCalendar[18859:56553] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 435 us avg, 2095 us max | so far 61 s drawing, 48 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:08.054 FossifyCalendar[18859:56553] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 373 us avg, 643 us max | so far 62 s drawing, 48 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:09.057 FossifyCalendar[18859:56553] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.0 ms, runtime work 420 us avg, 922 us max | so far 63 s drawing, 48 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:10.057 FossifyCalendar[18859:56553] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 21.1 ms, runtime work 671 us avg, 17039 us max | so far 64 s drawing, 49 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:11.060 FossifyCalendar[18859:56553] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 379 us avg, 747 us max | so far 65 s drawing, 49 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:12.063 FossifyCalendar[18859:56553] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.1 ms, runtime work 379 us avg, 1481 us max | so far 66 s drawing, 49 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:13.068 FossifyCalendar[18859:56553] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.4 ms, runtime work 523 us avg, 4796 us max | so far 67 s drawing, 49 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:14.071 FossifyCalendar[18859:56553] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 359 us avg, 590 us max | so far 68 s drawing, 49 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:15.071 FossifyCalendar[18859:56553] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.5 ms, runtime work 326 us avg, 515 us max | so far 69 s drawing, 49 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:16.073 FossifyCalendar[18859:56553] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 367 us avg, 812 us max | so far 70 s drawing, 49 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:17.076 FossifyCalendar[18859:56553] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.3 ms, runtime work 388 us avg, 1302 us max | so far 71 s drawing, 49 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:18.079 FossifyCalendar[18859:56553] perf: 60 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.8 ms, runtime work 604 us avg, 14466 us max | so far 72 s drawing, 50 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:19.081 FossifyCalendar[18859:56553] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 348 us avg, 690 us max | so far 73 s drawing, 50 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:20.085 FossifyCalendar[18859:56553] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.8 ms, runtime work 371 us avg, 821 us max | so far 74 s drawing, 50 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:21.089 FossifyCalendar[18859:56553] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 369 us avg, 647 us max | so far 75 s drawing, 50 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:22.094 FossifyCalendar[18859:56553] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 378 us avg, 730 us max | so far 76 s drawing, 50 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:23.098 FossifyCalendar[18859:56553] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 426 us avg, 891 us max | so far 77 s drawing, 50 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:24.100 FossifyCalendar[18859:56553] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.0 ms, runtime work 632 us avg, 3689 us max | so far 78 s drawing, 50 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:25.105 FossifyCalendar[18859:56553] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.7 ms, runtime work 495 us avg, 1787 us max | so far 79 s drawing, 51 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:26.108 FossifyCalendar[18859:56553] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 39.0 ms, runtime work 331 us avg, 838 us max | so far 80 s drawing, 52 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:27.110 FossifyCalendar[18859:56553] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.9 ms, runtime work 433 us avg, 3000 us max | so far 81 s drawing, 52 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:28.114 FossifyCalendar[18859:56553] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 337 us avg, 577 us max | so far 82 s drawing, 52 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:29.118 FossifyCalendar[18859:56553] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 359 us avg, 949 us max | so far 83 s drawing, 52 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:30.120 FossifyCalendar[18859:56553] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.3 ms, runtime work 367 us avg, 1353 us max | so far 84 s drawing, 52 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:31.123 FossifyCalendar[18859:56553] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 388 us avg, 1057 us max | so far 85 s drawing, 52 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:32.127 FossifyCalendar[18859:56553] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 340 us avg, 886 us max | so far 86 s drawing, 52 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:33.129 FossifyCalendar[18859:56553] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.0 ms, runtime work 405 us avg, 1506 us max | so far 87 s drawing, 52 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:34.131 FossifyCalendar[18859:56553] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 357 us avg, 668 us max | so far 88 s drawing, 52 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:35.131 FossifyCalendar[18859:56553] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 33.7 ms, runtime work 349 us avg, 711 us max | so far 89 s drawing, 53 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:36.135 FossifyCalendar[18859:56553] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 344 us avg, 685 us max | so far 90 s drawing, 53 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:37.139 FossifyCalendar[18859:56553] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 345 us avg, 480 us max | so far 91 s drawing, 53 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
## app's system log (last lines, full in sim-applog.log)
2026-12-14 19:05:08.054 Df FossifyCalendar[18859:dce9] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 373 us avg, 643 us max | so far 62 s drawing, 48 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:09.057 Df FossifyCalendar[18859:dce9] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 11.0 ms, runtime work 420 us avg, 922 us max | so far 63 s drawing, 48 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:10.057 Df FossifyCalendar[18859:dce9] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 21.1 ms, runtime work 671 us avg, 17039 us max | so far 64 s drawing, 49 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:11.059 Df FossifyCalendar[18859:dce9] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 379 us avg, 747 us max | so far 65 s drawing, 49 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:12.063 Df FossifyCalendar[18859:dce9] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 15.1 ms, runtime work 379 us avg, 1481 us max | so far 66 s drawing, 49 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:13.068 Df FossifyCalendar[18859:dce9] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 9.4 ms, runtime work 523 us avg, 4796 us max | so far 67 s drawing, 49 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:14.070 Df FossifyCalendar[18859:dce9] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 359 us avg, 590 us max | so far 68 s drawing, 49 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:15.071 Df FossifyCalendar[18859:dce9] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.5 ms, runtime work 326 us avg, 515 us max | so far 69 s drawing, 49 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:16.072 Df FossifyCalendar[18859:dce9] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 367 us avg, 812 us max | so far 70 s drawing, 49 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:17.076 Df FossifyCalendar[18859:dce9] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 13.3 ms, runtime work 388 us avg, 1302 us max | so far 71 s drawing, 49 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:18.079 Df FossifyCalendar[18859:dce9] perf: 60 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 16.8 ms, runtime work 604 us avg, 14466 us max | so far 72 s drawing, 50 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:19.081 Df FossifyCalendar[18859:dce9] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 348 us avg, 690 us max | so far 73 s drawing, 50 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:20.085 Df FossifyCalendar[18859:dce9] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.8 ms, runtime work 371 us avg, 821 us max | so far 74 s drawing, 50 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:21.089 Df FossifyCalendar[18859:dce9] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 369 us avg, 647 us max | so far 75 s drawing, 50 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:22.094 Df FossifyCalendar[18859:dce9] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 378 us avg, 730 us max | so far 76 s drawing, 50 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:23.098 Df FossifyCalendar[18859:dce9] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.8 ms, runtime work 426 us avg, 891 us max | so far 77 s drawing, 50 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:24.100 Df FossifyCalendar[18859:dce9] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.0 ms, runtime work 632 us avg, 3689 us max | so far 78 s drawing, 50 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:25.105 Df FossifyCalendar[18859:dce9] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 17.7 ms, runtime work 495 us avg, 1787 us max | so far 79 s drawing, 51 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:26.108 Df FossifyCalendar[18859:dce9] perf: 58 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 39.0 ms, runtime work 331 us avg, 838 us max | so far 80 s drawing, 52 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:27.110 Df FossifyCalendar[18859:dce9] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.9 ms, runtime work 433 us avg, 3000 us max | so far 81 s drawing, 52 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:28.114 Df FossifyCalendar[18859:dce9] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 337 us avg, 577 us max | so far 82 s drawing, 52 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:29.117 Df FossifyCalendar[18859:dce9] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 359 us avg, 949 us max | so far 83 s drawing, 52 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:30.119 Df FossifyCalendar[18859:dce9] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 8.3 ms, runtime work 367 us avg, 1353 us max | so far 84 s drawing, 52 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:31.123 Df FossifyCalendar[18859:dce9] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 388 us avg, 1057 us max | so far 85 s drawing, 52 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
2026-12-14 19:05:32.127 Df FossifyCalendar[18859:dce9] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 340 us avg, 886 us max | so far 86 s drawing, 52 stalls, 9 over 50 ms, longest 472.1 ms, work max 460605 us
## where the time went
+0s start
+130s signed
+431s booted, home screen up
+455s installed
+464s launched
+528s watched 30s
+558s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+3s] AXe ready: v2.3.0-dirty
[+18s] Pillow ready
[+58s] frames.swift compiled
[+59s] all ready
