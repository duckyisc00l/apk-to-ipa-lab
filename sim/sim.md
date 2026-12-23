SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.turfquakel (TurfquakeL)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.turfquakel: 41794
launched (try 1)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:31: D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found   [x2 similar]
sim-console.log:34: D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.   [x2 similar]
sim-console.log:35: D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...   [x2 similar]
sim-console.log:50: droid-missing: android.view.View.setOnCapturedPointerListener()   [x2 similar]
sim-console.log:124: lx: dlsym glFramebufferTexture3D: not found
sim-console.log:125: lx: dlsym glGetTexLevelParameterfv: not found
sim-console.log:126: lx: dlsym glGetTexLevelParameteriv: not found
sim-console.log:127: lx: dlsym glTexImage2DMultisample: not found
sim-console.log:128: lx: dlsym glFramebufferTexture: not found
sim-console.log:129: lx: dlsym glProgramUniform1fv: not found   [x4 similar]
sim-console.log:130: lx: dlsym glProgramUniform1iv: not found   [x4 similar]
sim-console.log:137: lx: dlsym glProgramUniformMatrix2fv: not found   [x3 similar]
sim-console.log:140: lx: dlsym glProgramUniformMatrix2x3fv: not found   [x6 similar]
sim-console.log:146: lx: dlsym glProgramUniform1uiv: not found   [x2 similar]
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:83: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:97: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:148: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:149: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:266: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1459  Could not load preset file, invalid model/product name!
sim-applog.log:273: [com.apple.coreaudio:AQ]        LoudnessManager.mm:1755  ReadPListFile: unable to open stream for LoudnessManager plist
sim-applog.log:286: [com.apple.locationd.Legacy:Generic_deprecated] could not read user kCFPreferencesCurrentUser uid/gid
sim-applog.log:296: [com.apple.locationd.Core:Core] {"msg":"file does not exist... clearing", "file":/Library/Developer/CoreSimulator/Volumes/iOS_23C54/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.2.simruntime/Contents/Resources/RuntimeRoot/private/var/Managed Preferences/kCFPreferencesCurrentUser/com.apple.CoreMotion.plist, "error":Error Domain=NSCocoaErrorDomain Code=260 "The file “com.apple.CoreMotion.
## smoothness (perf probe)
perf: probe on
perf: warmed the main font in 191 ms (background, from main())
perf: first frame 5586 ms after launch, 1594 ms after main()
perf: stall 130 ms = app code (taps, posts) 73 ms (inflating 4 ms, 1 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 73 ms (9 views), other 0 ms
perf: flat views 5, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 0, used directly 0
perf: stall 56 ms = app code (taps, posts) 51 ms (inflating 0 ms, 0 layouts), frame pass 51 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 0 ms
perf: 7 frames, main thread stalls 5 over 16.7 ms, 2 over 50 ms, longest 130.5 ms, runtime work 8676 us avg, 51351 us max | so far 1 s drawing, 5 stalls, 2 over 50 ms, longest 130.5 ms, work max 51351 us
perf: warmed 33 view classes in 8 ms (background)
perf: text input warmed in 165 ms
perf: stall 170 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 170 ms
perf: stall 101 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 101 ms
perf: flat views 5, turned real: children 2, touches 0, fade or turn 0, moving 0, overlap 1, used directly 0
perf: warmed fallback fonts in 1332 ms (background), each ms: 258 421 64 7 20 48 0 6 53 10 5 1 4 1 20 0 1 0
perf: 1 frames, main thread stalls 0 over 16.7 ms, 0 over 50 ms, longest 5.4 ms, runtime work 247 us avg, 247 us max | so far 2 s drawing, 9 stalls, 4 over 50 ms, longest 130.5 ms, work max 51351 us
perf: stall 705 ms = app code (taps, posts) 0 ms (inflating 0 ms, 0 layouts), frame pass 0 ms (measure+layout 0 ms), drawing 0 ms (0 views), other 705 ms
## last lines of the app's output
    at java.lang.Thread.run(Thread.java:2)
2026-12-23 02:45:32.285 TurfquakeL[41794:111243] ax: check ok, 0 views hold painted text, 0 elements
I/lx: EGL: frame 300 shown (1334x750), middle pixel 106,55,41,237
2026-12-23 02:45:52.298 TurfquakeL[41794:111611] droid-thread: FinalizerWatchdogDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.Daemons$FinalizerWatchdogDaemon.waitForObject(Daemons.java:227)
    at java.lang.Daemons$FinalizerWatchdogDaemon.run(Daemons.java:737866096)
    at java.lang.Thread.run(Thread.java:2)
2026-12-23 02:45:52.298 TurfquakeL[41794:111611] droid-thread: Thread-11 RUNNABLE
2026-12-23 02:45:52.298 TurfquakeL[41794:111611] droid-thread: ReferenceQueueDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:85)
    at java.lang.Daemons$ReferenceQueueDaemon.run(Daemons.java:129)
    at java.lang.Thread.run(Thread.java:2)
2026-12-23 02:45:52.299 TurfquakeL[41794:111611] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15168)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java:2)
2026-12-23 02:45:52.300 TurfquakeL[41794:111611] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:113)
2026-12-23 02:45:52.300 TurfquakeL[41794:111611] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:53)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:2)
2026-12-23 02:45:52.300 TurfquakeL[41794:111611] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java:2)
## app's system log (last lines, full in sim-applog.log)
2026-12-23 02:45:52.255 Df TurfquakeL[41794:1b3fb] droid-thread: lab-threads RUNNABLE
    at java.lang.Thread.internalGetStackTrace(Native Method)
    at java.lang.Thread.getStackTrace(Thread.java:15168)
    at java.lang.Thread.getAllStackTraces(Thread.java:513)
    at lab.droid.Droid$1.run(Droid.java:84)
    at java.lang.Thread.run(Thread.java:2)
2026-12-23 02:45:52.256 Df TurfquakeL[41794:1b3fb] droid-thread: main RUNNABLE
    at org.robovm.apple.uikit.UIApplication.main(Native Method)
    at org.robovm.apple.uikit.UIApplication.main(UIApplication.java:437)
    at lab.droid.ios.Main.main(Main.java:113)
2026-12-23 02:45:52.256 Df TurfquakeL[41794:1b3fb] droid-thread: droid-perf-watchdog TIMED_WAITING
    at java.lang.Thread.internalSleep(Native Method)
    at java.lang.Thread.sleep(Thread.java:1009)
    at java.lang.Thread.sleep(Thread.java)
    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)
    at lab.droid.ios.IosPerf.access$100(IosPerf.java:53)
    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)
    at java.lang.Thread.run(Thread.java:2)
2026-12-23 02:45:52.257 Df TurfquakeL[41794:1b3fb] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:37)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
    at java.lang.Thread.run(Thread.java:2)
## where the time went
+0s start
+0s simulator booted by prep.sh
+8s signed
+8s booted, home screen up
+11s installed
+15s launched
+86s watched 45s
+99s logs read, done
### prep.sh (background, from job start)
[+3s] AXe ready: v2.3.0
[+10s] Pillow ready
[+24s] frames.swift compiled
[+27s] fps.swift compiled
[+93s] simulator 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F: booting
[+288s] simulator booted
[+288s] all ready
