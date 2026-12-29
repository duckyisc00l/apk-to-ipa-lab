SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.materialfilesl (MaterialFilesL)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.materialfilesl: 4167
launched (try 1)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:26: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:52: droid-missing: android.system.Os.socketpair()   [x2 similar]
sim-console.log:55: droid-missing: android.system.Os.write()   [x2 similar]
sim-console.log:82: droid-missing: android.widget.TextView.isSingleLine()   [x2 similar]
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:79: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:93: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:150: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:151: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## smoothness (perf probe)
perf: before main(): launch command to process start 6 s, process start to main() 2.7 s (loading the program; ps gives whole seconds)
perf: probe on
perf: image pb#ffffffff -> menu_icon_control_normal_24dp.png
perf: image pb#ffffffff -> close_icon_control_normal_24dp.png
perf: image pb#ffffffff -> close_icon_control_normal_24dp.png
perf: image FloatingActionButton#7f09022a -> add_icon_white_24dp.png
perf: image FloatingActionButton#7f090226 -> directory_icon_white_24dp.png
perf: image FloatingActionButton#7f090226 -> file_icon_white_24dp.png
perf: image rb#7f090082 -> arrow_end_icon_white_24dp.png
perf: image rb#7f09022e -> abc_ic_search_api_material.png
perf: image rb#7f090231 -> abc_ic_go_search_api_material.png
perf: image rb#7f09022f -> abc_ic_clear_material.png
perf: image rb#7f090235 -> abc_ic_voice_search_api_material.png
perf: image rb#7f090232 -> abc_ic_search_api_material.png
perf: main thread busy 795 ms, at: CgCanvas.str:222 < CgCanvas.width:230 < IosBackend$9.width:149 < Painter.measure0:192 < Painter.measure:184 < IosBackend.measureText:197 < TextView.lab$measure:65982 < TextView.onMeasure:648 < View.measure:752 < Toolbar.s < Toolbar.onMeasure < View.measure:752 < ViewGroup.measureChildWithMargins:309 < FrameLayout.onMeasure:49 < View.measure:752 < PersistentBarLayout.onMeasure < View.measure:752 < ViewGroup.measureChildWithMargins:309 < FrameLayout.onMeasure:49 < View.measure:752 < DrawerLayout.onMeasure < View.measure:752 < ViewGroup.measureChildWithMargins:309 < FrameLayout.onMeasure:49 < View.measure:752 < ViewGroup.measureChildWithMargins:309 < FrameLayout.onMeasure:49 < ContentFrameLayout.onMeasure
perf: first text measure on the main thread 438 ms
perf: image image -> search_icon_control_normal_24dp.png
perf: image image -> sort_icon_control_normal_24dp.png
perf: image rb#7f090136 -> device_icon_white_24dp.png
perf: image rb#7f090136 -> sd_card_icon_white_24dp.png
perf: image rb#7f090136 -> add_icon_white_24dp.png
perf: image rb#7f090136 -> camera_icon_white_24dp.png
perf: image rb#7f090136 -> download_icon_white_24dp.png
perf: image rb#7f090136 -> video_icon_white_24dp.png
perf: image rb#7f090136 -> audio_icon_white_24dp.png
perf: image rb#7f090136 -> image_icon_white_24dp.png
perf: image rb#7f090136 -> directory_icon_white_24dp.png
perf: image rb#7f090136 -> shared_directory_icon_white_24dp.png
perf: image rb#7f090136 -> settings_icon_white_24dp.png
perf: image rb#7f090136 -> about_icon_white_24dp.png
perf: first frame 12507 ms after launch, 3742 ms after main()
perf: startup (ms after main): app delegate 143, didFinishLaunching 211, native libraries 445, droid start 886, Application made 887, providers 2302, Application.onCreate 2311, window 2336, FileListActivity resumed 2871, FileListActivity.onCreate 2871, first frame 3742
perf: stall 1231 ms = app code (taps, posts) 920 ms (inflating 268 ms, 26 layouts), frame pass 0 ms (measure+layout 555 ms), drawing 262 ms (66 views), other 47 ms
perf:   by view class (own ms x calls): nb 443 ms (measure 439.3 x2, layout 0.0 x1, create 2.5 x1, attach 1.5 x1); NavigationRecyclerView 102 ms (measure 0.0 x2, layout 102.7 x1); OverlayToolbar 95 ms (create 95.7 x1, attach 0.2 x1); BreadcrumbLayout 55 ms (measure 0.0 x2, layout 0.0 x1, create 27.9 x1, attach 27.5 x1); ThemedSpeedDialView 38 ms (measure 0.0 x2, layout 0.0 x1, create 37.8 x1, attach 0.2 x1); dr1 12 ms (measure 2.7 x14, layout 0.0 x13, create 8.2 x16, attach 1.1 x16); CoordinatorAppBarLayout 10 ms (measure 0.0 x2, layout 0.1 x1, create 7.9 x1, attach 2.3 x1); CrossfadeSubtitleToolbar 10 ms (measure 0.0 x2, layout 0.0 x1, create 9.6 x1, attach 0.3 x1)
perf: 1 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 1231.0 ms, runtime work 0 us avg, 0 us max | so far 1 s drawing, 1 stalls, 1 over 50 ms, longest 1231.0 ms, work max 0 us
perf: flat views 59, turned real: children 3, touches 5, fade or turn 2, moving 0, overlap 0, used directly 0
perf: image ForegroundImageButton#7f090178 -> more_vertical_icon_white_24dp.png
perf: image DisabledAlphaImageView#7f090136 -> file_directory_icon.png
perf: image ForegroundImageButton#7f090178 -> more_vertical_icon_white_24dp.png
perf: image DisabledAlphaImageView#7f090136 -> file_directory_icon.png
perf: image ForegroundImageButton#7f090178 -> more_vertical_icon_white_24dp.png
perf: image DisabledAlphaImageView#7f090136 -> file_directory_icon.png
perf: warmed the main font in 2095 ms (background, from main())
perf: image ForegroundImageButton#7f090178 -> more_vertical_icon_white_24dp.png
perf: image DisabledAlphaImageView#7f090136 -> file_directory_icon.png
perf: image ForegroundImageButton#7f090178 -> more_vertical_icon_white_24dp.png
perf: image DisabledAlphaImageView#7f090136 -> file_directory_icon.png
perf: stall 56 ms = app code (taps, posts) 52 ms (inflating 22 ms, 5 layouts), frame pass 37 ms (measure+layout 34 ms), drawing 0 ms (0 views), other 0 ms
perf:   by view class (own ms x calls): RecyclerView 11 ms (measure 0.0 x1, layout 11.5 x1); DisabledAlphaImageView 8 ms (measure 0.0 x10, layout 0.0 x10, create 5.9 x25, attach 2.5 x25); dr1 4 ms (measure 0.9 x5, layout 0.0 x5, create 3.3 x5, attach 0.6 x5); ForegroundImageButton 3 ms (measure 0.0 x5, layout 0.0 x5, create 1.1 x5, attach 2.7 x5); AutoGoneTextView 2 ms (create 1.7 x5, attach 0.3 x5); FrameLayout 1 ms (measure 0.0 x8, layout 1.1 x8, create 0.1 x5, attach 0.6 x5)
perf: 56 frames, main thread stalls 1 over 16.7 ms, 1 over 50 ms, longest 56.2 ms, runtime work 968 us avg, 37791 us max | so far 2 s drawing, 2 stalls, 2 over 50 ms, longest 1231.0 ms, work max 37791 us
perf: flat views 94, turned real: children 3, touches 5, fade or turn 3, moving 0, overlap 0, used directly 0
perf: 8 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 12.6 ms, runtime work 173 us avg, 396 us max | so far 3 s drawing, 2 stalls, 2 over 50 ms, longest 1231.0 ms, work max 37791 us
perf: text input warmed in 58 ms
perf: stall 64 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 64 ms
perf: warmed fallback fonts in 776 ms (background), each ms: 122 134 20 14 8 39 0 6 15 10 3 6 4 6 3 0 0 0
perf: warmed 88 view classes in 21 ms (background)
perf: stall 53 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 53 ms
perf: startup at 15 s (ms after main): app delegate 143, didFinishLaunching 211, native libraries 445, droid start 886, Application made 887, providers 2302, Application.onCreate 2311, window 2336, FileListActivity resumed 2871, FileListActivity.onCreate 2871, text input warmed 7414
## last lines of the app's output
    at me.zhanghai.android.files.provider.linux.LinuxPath.a(Unknown Source)
    at me.zhanghai.android.files.provider.common.ByteStringListPath.F(Unknown Source)
    at rr3.<init>(Unknown Source)
    at rm1.b(Unknown Source)
    at tk2.h(Unknown Source)
    at ud.j(Unknown Source)
    at wk2.y(Unknown Source)
    at wk2.b(Unknown Source)
    at y90.run(Unknown Source)
2026-12-29 10:58:16.062 MaterialFilesL[4167:17882] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:213)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 10:58:16.062 MaterialFilesL[4167:17882] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15328)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:94)
    at java.lang.Thread.run(Thread.java)
2026-12-29 10:58:16.062 MaterialFilesL[4167:17882] droid-thread: pool-1-thread-4 BLOCKED
    at k6.b(Unknown Source)
    at k6.run(Unknown Source)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1109)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 10:58:16.062 MaterialFilesL[4167:17882] droid-thread: pool-1-thread-1 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:196)
    at java.util.concurrent.SynchronousQueue$TransferStack.awaitFulfill(SynchronousQueue.java:426)
    at java.util.concurrent.SynchronousQueue$TransferStack.transfer(SynchronousQueue.java:348)
    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:5006)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
## app's system log (last lines, full in sim-applog.log)
2026-12-29 10:58:15.928 Df MaterialFilesL[4167:45da] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15328)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:94)
    at java.lang.Thread.run(Thread.java)
2026-12-29 10:58:15.929 Df MaterialFilesL[4167:45da] droid-thread: pool-1-thread-4 BLOCKED
    at k6.b(Unknown Source)
    at k6.run(Unknown Source)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1109)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 10:58:15.929 Df MaterialFilesL[4167:45da] droid-thread: pool-1-thread-1 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:196)
    at java.util.concurrent.SynchronousQueue$TransferStack.awaitFulfill(SynchronousQueue.java:426)
    at java.util.concurrent.SynchronousQueue$TransferStack.transfer(SynchronousQueue.java:348)
    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:5006)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-29 10:58:45.312 Df MaterialFilesL[4167:4543] [com.apple.KeyboardArbiter:Client] RX sceneBecameFocused:(null)
## where the time went
+0s start
+103s simulator booted by prep.sh
+116s signed
+117s booted, home screen up
+136s installed
+147s launched
+294s watched 45s
+303s logs read, done
### prep.sh (background, from job start)
[+5s] AXe ready: v2.4.1
[+6s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+176s] Pillow ready
[+185s] simulator booted
[+257s] frames.swift compiled
[+271s] fps.swift compiled
[+271s] all ready
