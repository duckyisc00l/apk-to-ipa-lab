SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.fossifycalendarflat (FossifyCalendarFlat)
simulator: iPhone SE D4A45A9C-542C-41D1-95B4-4C3985FCF877
Mach-O 64-bit executable x86_64
com.duckyisc00l.fossifycalendarflat: 17912
launched (try 1)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:14: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:16: droid-missing: android.app.ActivityManager.getHistoricalProcessExitReasons()   [x2 similar]
sim-console.log:17: E/WM-SerialExecutorImpl: Delegate executor failed to execute   [x2 similar]
sim-console.log:18: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;   [x2 similar]
sim-console.log:26: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;	at s80.e(Unknown Source)	at s80.i(Unknown Source)	at s80.execute(Unknown Source)	at bq2.a(Unknown Source)	at l3.run(Unknown Source)	at q23.run(Unknown Source)	at q80.run(Unknown Source)   [x2 similar]
sim-console.log:27: java.lang.NoSuchMethodError: sun.misc.Unsafe.getAndSetObject(Ljava/lang/Object;JLjava/lang/Object;)Ljava/lang/Object;	at q80.a(Unknown Source)	at q80.run(Unknown Source)   [x2 similar]
sim-console.log:32: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-applog.log:25: [com.apple.os_debug_log:] assertion failed: 24H241 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:154: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:155: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: probe on
perf: warmed the main font in 142 ms (background)
perf: image AppCompatImageView#7f09052b -> ic_search_vector.png
perf: image AppCompatImageView#7f090243 -> ic_task_vector.png
perf: image MyFloatingActionButton#7f0900a5 -> ic_plus_vector.png
perf: image image -> ic_today_vector.png
perf: image image -> ic_change_view_vector.png
perf: image image -> ic_change_view_vector.png
perf: image image -> ic_repeat_outline_vector.png
perf: image image -> ic_settings_cog_vector.png
perf: image m3#ffffffff -> ic_three_dots_vector.png
perf: flat views 11, turned real: children 3, touches 1, fade or turn 0, moving 0, overlap 0, used directly 0
perf: image AppCompatImageView#7f090526 -> ic_chevron_left_vector.png
perf: image AppCompatImageView#7f090528 -> ic_chevron_right_vector.png
perf: image AppCompatImageView#7f090526 -> ic_chevron_left_vector.png
perf: image AppCompatImageView#7f090528 -> ic_chevron_right_vector.png
perf: image AppCompatImageView#7f090526 -> ic_chevron_left_vector.png
perf: image AppCompatImageView#7f090528 -> ic_chevron_right_vector.png
perf: first frame 7280 ms after launch, 1208 ms after main()
perf: stall 196 ms = app code (taps, posts) 192 ms (inflating 110 ms, 147 layouts), frame pass 191 ms (measure+layout 191 ms), drawing 65 ms (27 views), other 0 ms
perf:   by view class (own ms x calls): MaterialToolbar 15 ms (measure 0.0 x2, layout 0.0 x1, create 15.3 x1, attach 0.4 x1); MySearchMenu 11 ms (measure 0.1 x2, layout 0.0 x1, create 10.6 x1, attach 0.5 x1); ConstraintLayout 8 ms (measure 0.5 x2, layout 0.0 x1, create 7.9 x1, attach 0.1 x1); MyViewPager 7 ms (measure 7.8 x2, layout 0.0 x1); AppCompatImageView 5 ms (measure 0.0 x14, layout 0.0 x7, create 2.2 x8, attach 3.3 x8); MyTextView 5 ms (measure 2.2 x6, layout 0.0 x3, create 1.5 x7, attach 1.2 x7); MyFloatingActionButton 4 ms (measure 0.1 x2, layout 0.0 x1, create 3.0 x1, attach 0.7 x1); wg 3 ms (measure 0.1 x2, layout 0.0 x1, create 3.5 x1, attach 0.2 x1)
perf: flat views 20, turned real: children 3, touches 10, fade or turn 0, moving 0, overlap 0, used directly 0
perf: 49 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 196.7 ms, runtime work 4282 us avg, 191754 us max | so far 1 s drawing, 2 stalls, 1 over 50 ms, longest 196.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 262 us avg, 508 us max | so far 2 s drawing, 2 stalls, 1 over 50 ms, longest 196.7 ms, work max 191754 us
perf: text input warmed in 45 ms
perf: 57 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 49.0 ms, runtime work 328 us avg, 611 us max | so far 3 s drawing, 3 stalls, 1 over 50 ms, longest 196.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 358 us avg, 535 us max | so far 4 s drawing, 3 stalls, 1 over 50 ms, longest 196.7 ms, work max 191754 us
perf: warmed fallback fonts in 1355 ms (background), each ms: 596 372 64 9 12 230 0 2 0 37 5 8 3 5 5 0 0 0
perf: stall 371 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 2 ms (2 views), other 369 ms
perf: 38 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 371.7 ms, runtime work 361 us avg, 582 us max | so far 5 s drawing, 4 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: warmed 91 view classes in 716 ms (background)
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 402 us avg, 1038 us max | so far 6 s drawing, 4 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 432 us avg, 904 us max | so far 7 s drawing, 4 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 331 us avg, 529 us max | so far 8 s drawing, 4 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 61 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 366 us avg, 893 us max | so far 9 s drawing, 4 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 331 us avg, 461 us max | so far 10 s drawing, 4 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 357 us avg, 507 us max | so far 11 s drawing, 4 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 345 us avg, 681 us max | so far 12 s drawing, 4 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 400 us avg, 1189 us max | so far 13 s drawing, 4 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 378 us avg, 729 us max | so far 14 s drawing, 4 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 339 us avg, 539 us max | so far 15 s drawing, 4 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 24.1 ms, runtime work 366 us avg, 873 us max | so far 16 s drawing, 5 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 334 us avg, 653 us max | so far 17 s drawing, 5 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 351 us avg, 619 us max | so far 18 s drawing, 5 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 348 us avg, 857 us max | so far 19 s drawing, 5 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.4 ms, runtime work 440 us avg, 1112 us max | so far 20 s drawing, 5 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 430 us avg, 877 us max | so far 21 s drawing, 5 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 448 us avg, 1358 us max | so far 22 s drawing, 5 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 339 us avg, 488 us max | so far 23 s drawing, 5 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 20.8 ms, runtime work 382 us avg, 1925 us max | so far 24 s drawing, 6 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 365 us avg, 1309 us max | so far 25 s drawing, 6 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 363 us avg, 632 us max | so far 26 s drawing, 6 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 340 us avg, 761 us max | so far 27 s drawing, 6 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.9 ms, runtime work 364 us avg, 689 us max | so far 28 s drawing, 6 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.8 ms, runtime work 449 us avg, 1020 us max | so far 29 s drawing, 6 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 360 us avg, 566 us max | so far 30 s drawing, 6 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 333 us avg, 520 us max | so far 31 s drawing, 6 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 355 us avg, 838 us max | so far 32 s drawing, 6 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.6 ms, runtime work 326 us avg, 575 us max | so far 33 s drawing, 6 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 363 us avg, 617 us max | so far 34 s drawing, 6 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 377 us avg, 819 us max | so far 35 s drawing, 6 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 405 us avg, 859 us max | so far 36 s drawing, 6 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 356 us avg, 638 us max | so far 37 s drawing, 6 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 373 us avg, 568 us max | so far 38 s drawing, 6 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 355 us avg, 729 us max | so far 39 s drawing, 6 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 359 us avg, 558 us max | so far 40 s drawing, 6 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 354 us avg, 494 us max | so far 41 s drawing, 6 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 24.3 ms, runtime work 354 us avg, 590 us max | so far 42 s drawing, 7 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 61 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 366 us avg, 599 us max | so far 43 s drawing, 7 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 459 us avg, 1166 us max | so far 44 s drawing, 7 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.3 ms, runtime work 356 us avg, 614 us max | so far 45 s drawing, 7 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 371 us avg, 571 us max | so far 46 s drawing, 7 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 355 us avg, 761 us max | so far 47 s drawing, 7 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 354 us avg, 732 us max | so far 48 s drawing, 7 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 61 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 355 us avg, 552 us max | so far 49 s drawing, 7 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.4 ms, runtime work 359 us avg, 817 us max | so far 50 s drawing, 7 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 339 us avg, 1041 us max | so far 51 s drawing, 7 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 324 us avg, 701 us max | so far 52 s drawing, 7 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 316 us avg, 421 us max | so far 53 s drawing, 7 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 320 us avg, 515 us max | so far 54 s drawing, 7 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
## last lines of the app's output
2026-12-14 21:17:06.508 FossifyCalendarFlat[17912:54184] perf: 61 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 355 us avg, 596 us max | so far 74 s drawing, 8 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:07.508 FossifyCalendarFlat[17912:54184] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 356 us avg, 775 us max | so far 75 s drawing, 8 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:08.513 FossifyCalendarFlat[17912:54184] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 353 us avg, 478 us max | so far 76 s drawing, 8 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:09.518 FossifyCalendarFlat[17912:54184] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 323 us avg, 468 us max | so far 77 s drawing, 8 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:10.519 FossifyCalendarFlat[17912:54184] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 341 us avg, 466 us max | so far 78 s drawing, 8 stalls, 2 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:10.770 FossifyCalendarFlat[17912:54184] perf: stall 65 ms = app code (taps, posts) 62 ms (inflating 0 ms, 0 layouts), frame pass 62 ms (measure+layout 62 ms), drawing 0 ms (2 views), other 0 ms
2026-12-14 21:17:10.770 FossifyCalendarFlat[17912:54184] perf:   by view class (own ms x calls): ConstraintLayout 71 ms (measure 71.6 x78, layout 0.1 x78); CoordinatorLayout 5 ms (measure 3.8 x156, layout 1.2 x156); MyFloatingActionButton 4 ms (measure 4.2 x78, layout 0.0 x78)
2026-12-14 21:17:11.522 FossifyCalendarFlat[17912:54184] perf: 57 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 65.9 ms, runtime work 1602 us avg, 62764 us max | so far 79 s drawing, 9 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:12.523 FossifyCalendarFlat[17912:54184] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 346 us avg, 871 us max | so far 80 s drawing, 9 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:13.526 FossifyCalendarFlat[17912:54184] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 323 us avg, 733 us max | so far 81 s drawing, 9 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:14.527 FossifyCalendarFlat[17912:54184] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 312 us avg, 549 us max | so far 82 s drawing, 9 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:15.530 FossifyCalendarFlat[17912:54184] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 332 us avg, 768 us max | so far 83 s drawing, 9 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:16.532 FossifyCalendarFlat[17912:54184] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 351 us avg, 715 us max | so far 84 s drawing, 9 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:17.536 FossifyCalendarFlat[17912:54184] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 307 us avg, 424 us max | so far 85 s drawing, 9 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:18.539 FossifyCalendarFlat[17912:54184] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 35.6 ms, runtime work 317 us avg, 506 us max | so far 86 s drawing, 10 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:19.539 FossifyCalendarFlat[17912:54184] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 370 us avg, 623 us max | so far 87 s drawing, 10 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:20.542 FossifyCalendarFlat[17912:54184] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 438 us avg, 692 us max | so far 88 s drawing, 10 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:21.543 FossifyCalendarFlat[17912:54184] perf: 61 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 445 us avg, 684 us max | so far 89 s drawing, 10 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:22.559 FossifyCalendarFlat[17912:54184] perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 38.0 ms, runtime work 507 us avg, 5609 us max | so far 90 s drawing, 12 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:23.564 FossifyCalendarFlat[17912:54184] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 351 us avg, 779 us max | so far 91 s drawing, 12 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:24.565 FossifyCalendarFlat[17912:54184] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 330 us avg, 489 us max | so far 92 s drawing, 12 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:25.568 FossifyCalendarFlat[17912:54184] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 284 us avg, 430 us max | so far 93 s drawing, 12 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:26.570 FossifyCalendarFlat[17912:54184] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 389 us avg, 892 us max | so far 94 s drawing, 12 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:27.572 FossifyCalendarFlat[17912:54184] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 392 us avg, 827 us max | so far 95 s drawing, 12 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:28.577 FossifyCalendarFlat[17912:54184] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 360 us avg, 681 us max | so far 96 s drawing, 12 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:29.337 FossifyCalendarFlat[17912:54184] perf: slow draw 100 ms in org.fossify.commons.views.MyFloatingActionButton#7f0900a5 112x112
2026-12-14 21:17:29.337 FossifyCalendarFlat[17912:54184] perf: stall 101 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 100 ms (2 views), other 0 ms
2026-12-14 21:17:29.579 FossifyCalendarFlat[17912:54184] perf: 54 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 101.1 ms, runtime work 296 us avg, 608 us max | so far 97 s drawing, 14 stalls, 4 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:30.580 FossifyCalendarFlat[17912:54184] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 300 us avg, 504 us max | so far 98 s drawing, 14 stalls, 4 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:31.582 FossifyCalendarFlat[17912:54184] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 292 us avg, 487 us max | so far 99 s drawing, 14 stalls, 4 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:32.583 FossifyCalendarFlat[17912:54184] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 298 us avg, 655 us max | so far 100 s drawing, 14 stalls, 4 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:33.588 FossifyCalendarFlat[17912:54184] perf: 61 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.5 ms, runtime work 323 us avg, 540 us max | so far 101 s drawing, 14 stalls, 4 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:34.591 FossifyCalendarFlat[17912:54184] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 308 us avg, 521 us max | so far 102 s drawing, 14 stalls, 4 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:35.592 FossifyCalendarFlat[17912:54184] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 282 us avg, 485 us max | so far 103 s drawing, 14 stalls, 4 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:36.616 FossifyCalendarFlat[17912:54184] perf: 58 frames, main thread stalls 3 over 16.7 ms, 0 over 50 ms, longest 30.6 ms, runtime work 484 us avg, 4453 us max | so far 104 s drawing, 17 stalls, 4 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:36.745 FossifyCalendarFlat[17912:54184] perf: stall 62 ms = app code (taps, posts) 5 ms (inflating 0 ms, 0 layouts), frame pass 5 ms (measure+layout 5 ms), drawing 1 ms (2 views), other 50 ms
2026-12-14 21:17:37.624 FossifyCalendarFlat[17912:54184] perf: 49 frames, main thread stalls 10 over 16.7 ms, 1 over 50 ms, longest 62.2 ms, runtime work 1371 us avg, 7075 us max | so far 105 s drawing, 27 stalls, 5 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:38.066 FossifyCalendarFlat[17912:54184] perf: stall 131 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (2 views), other 130 ms
2026-12-14 21:17:38.618 FossifyCalendarFlat[17912:54184] perf: 51 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 131.0 ms, runtime work 1022 us avg, 3406 us max | so far 106 s drawing, 28 stalls, 6 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:38.965 FossifyCalendarFlat[17912:54184] perf: stall 103 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 103 ms
## app's system log (last lines, full in sim-applog.log)
2026-12-14 21:17:11.178 A  FossifyCalendarFlat[17912:d3de] (CoreFoundation) Loading Preferences From User Session CFPrefsD
2026-12-14 21:17:11.521 Df FossifyCalendarFlat[17912:d3a8] perf: 57 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 65.9 ms, runtime work 1602 us avg, 62764 us max | so far 79 s drawing, 9 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:12.523 Df FossifyCalendarFlat[17912:d3a8] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 346 us avg, 871 us max | so far 80 s drawing, 9 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:13.526 Df FossifyCalendarFlat[17912:d3a8] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 323 us avg, 733 us max | so far 81 s drawing, 9 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:14.527 Df FossifyCalendarFlat[17912:d3a8] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 312 us avg, 549 us max | so far 82 s drawing, 9 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:15.530 Df FossifyCalendarFlat[17912:d3a8] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 332 us avg, 768 us max | so far 83 s drawing, 9 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:16.532 Df FossifyCalendarFlat[17912:d3a8] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 7.1 ms, runtime work 351 us avg, 715 us max | so far 84 s drawing, 9 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:17.536 Df FossifyCalendarFlat[17912:d3a8] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 307 us avg, 424 us max | so far 85 s drawing, 9 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:18.539 Df FossifyCalendarFlat[17912:d3a8] perf: 59 frames, main thread stalls 1 over 16.7 ms, 0 over 50 ms, longest 35.6 ms, runtime work 317 us avg, 506 us max | so far 86 s drawing, 10 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:19.539 Df FossifyCalendarFlat[17912:d3a8] perf: 59 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 370 us avg, 623 us max | so far 87 s drawing, 10 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:20.541 Df FossifyCalendarFlat[17912:d3a8] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.2 ms, runtime work 438 us avg, 692 us max | so far 88 s drawing, 10 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:21.543 Df FossifyCalendarFlat[17912:d3a8] perf: 61 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 445 us avg, 684 us max | so far 89 s drawing, 10 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:22.559 Df FossifyCalendarFlat[17912:d3a8] perf: 58 frames, main thread stalls 2 over 16.7 ms, 0 over 50 ms, longest 38.0 ms, runtime work 507 us avg, 5609 us max | so far 90 s drawing, 12 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:23.563 Df FossifyCalendarFlat[17912:d3a8] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.9 ms, runtime work 351 us avg, 779 us max | so far 91 s drawing, 12 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:24.565 Df FossifyCalendarFlat[17912:d3a8] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 330 us avg, 489 us max | so far 92 s drawing, 12 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:25.568 Df FossifyCalendarFlat[17912:d3a8] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 284 us avg, 430 us max | so far 93 s drawing, 12 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:26.569 Df FossifyCalendarFlat[17912:d3a8] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.7 ms, runtime work 389 us avg, 892 us max | so far 94 s drawing, 12 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:27.572 Df FossifyCalendarFlat[17912:d3a8] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.6 ms, runtime work 392 us avg, 827 us max | so far 95 s drawing, 12 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:28.577 Df FossifyCalendarFlat[17912:d3a8] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 360 us avg, 681 us max | so far 96 s drawing, 12 stalls, 3 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:29.337 Df FossifyCalendarFlat[17912:d3a8] perf: slow draw 100 ms in org.fossify.commons.views.MyFloatingActionButton#7f0900a5 112x112
2026-12-14 21:17:29.337 Df FossifyCalendarFlat[17912:d3a8] perf: stall 101 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 100 ms (2 views), other 0 ms
2026-12-14 21:17:29.579 Df FossifyCalendarFlat[17912:d3a8] perf: 54 frames, main thread stalls 2 over 16.7 ms, 1 over 50 ms, longest 101.1 ms, runtime work 296 us avg, 608 us max | so far 97 s drawing, 14 stalls, 4 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:30.580 Df FossifyCalendarFlat[17912:d3a8] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.0 ms, runtime work 300 us avg, 504 us max | so far 98 s drawing, 14 stalls, 4 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:31.582 Df FossifyCalendarFlat[17912:d3a8] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.8 ms, runtime work 292 us avg, 487 us max | so far 99 s drawing, 14 stalls, 4 over 50 ms, longest 371.7 ms, work max 191754 us
2026-12-14 21:17:32.583 Df FossifyCalendarFlat[17912:d3a8] perf: 60 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 6.1 ms, runtime work 298 us avg, 655 us max | so far 100 s drawing, 14 stalls, 4 over 50 ms, longest 371.7 ms, work max 191754 us
## where the time went
+0s start
+113s signed
+388s booted, home screen up
+422s installed
+429s launched
+502s watched 30s
+537s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+3s] AXe ready: v2.3.0-dirty
[+11s] Pillow ready
[+42s] frames.swift compiled
[+42s] all ready
