SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.ricochlime (Ricochlime)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.ricochlime: 6420
launched (try 1)
RESULT: still running after 45s
memory over 1 min: 243 MB at the end, peak 295 MB (too short a run to see a trend)
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:80: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:95: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:172: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 0 event_name: com.apple.app_launch_measurement.FirstFramePresentationMetric
sim-applog.log:199: droid-missing: system service textservices   [x2 similar]
sim-applog.log:211: droid-missing: android.view.WindowInsets.getRoundedCorner()   [x2 similar]
sim-applog.log:218: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:219: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:306: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1459  Could not load preset file, invalid model/product name!
sim-applog.log:315: [com.apple.coreaudio:AQ]        LoudnessManager.mm:1755  ReadPListFile: unable to open stream for LoudnessManager plist
sim-applog.log:342: (libCoreFSCache.dylib) fopen failed for data file: errno = 2 (No such file or directory)   [x2 similar]
sim-applog.log:343: (libCoreFSCache.dylib) Errors found! Invalidating cache...   [x2 similar]
sim-applog.log:349: [com.apple.app_launch_measurement:General] Failed to send CA Event for app launch measurements for ca_event_type: 1 event_name: com.apple.app_launch_measurement.ExtendedLaunchMetrics
## smoothness (perf probe)
perf: before main(): launch command to process start 3 s, process start to main() 2.8 s (loading the program; ps gives whole seconds)
perf: probe on
## last lines of the app's output
2026-12-30 15:37:24.822 Ricochlime[6420:23982] perf: probe on
2026-12-30 15:37:24.997 Ricochlime[6420:24044] Loading class 'java.util.logging.ConsoleHandler' failed
2026-12-30 15:37:24.999 Ricochlime[6420:24044] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
2026-12-30 15:37:25.035 Ricochlime[6420:24044] netcheck: CertPathValidator PKIX ok (java.security.cert.CertPathValidator@e502540)
2026-12-30 15:37:25.037 Ricochlime[6420:24044] netcheck: CertificateFactory X509 ok (java.security.cert.CertificateFactory@e502120)
2026-12-30 15:37:25.043 Ricochlime[6420:23982] You've implemented -[<UIApplicationDelegate> application:didReceiveRemoteNotification:fetchCompletionHandler:], but you still need to add "remote-notification" to the list of your supported UIBackgroundModes in your Info.plist.
I/lx-jni: native (Landroid/content/Context;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JI)V: 1 stack arguments moved into 8-byte slots
I/lx-jni: native (JFIIIIIIIIIIIIIII[I[I[IIIIIIIII)V: 21 stack arguments moved into 8-byte slots
lx: JNI_OnLoad libflutter.so -> 0x10004
lx: 5 translated libraries started
lx: libapp.so code at 0x104af0000, data at 0x107118000
lx: libdartjni.so code at 0x10507c000, data at 0x10711c000
lx: libdatastore_shared_counter.so code at 0x10509c000, data at 0x107124000
lx: libflutter.so code at 0x1050a0000, data at 0x10712c000
lx: libflutter_soloud_plugin.so code at 0x105b60000, data at 0x1071b0000
2026-12-30 15:37:25.170 Ricochlime[6420:23982] droid: data in this app's own folder
2026-12-30 15:37:25.184 Ricochlime[6420:24044] netcheck: KeyStore AndroidCAStore ok (161 entries)
2026-12-30 15:37:25.185 Ricochlime[6420:24044] netcheck: KeyStore BKS ok (0 entries)
[Wav::testAndLoadFile] -> loadwav
[Wav::testAndLoadFile] -> loadwav
## app's system log (last lines, full in sim-applog.log)
2026-12-30 15:38:15.388 Df Ricochlime[6420:5e01] droid-thread: droid-perf-watchdog TIMED_WAITING    at java.lang.Thread.internalSleep(Native Method)    at java.lang.Thread.sleep(Thread.java:1009)    at java.lang.Thread.sleep(Thread.java)    at lab.droid.ios.IosPerf.watch(IosPerf.java:45)    at lab.droid.ios.IosPerf.access$100(IosPerf.java:149)    at lab.droid.ios.IosPerf$2.run(IosPerf.java:35)    at java.lang.Thread.run(Thread.java)
2026-12-30 15:38:15.388 Df Ricochlime[6420:5e01] droid-thread: flutter-worker-1 TIMED_WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Thread.parkFor(Thread.java:1199)
    at sun.misc.Unsafe.park(Unsafe.java:394)
    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:196)
    at java.util.concurrent.SynchronousQueue$TransferStack.awaitFulfill(SynchronousQueue.java)
    at java.util.concurrent.SynchronousQueue$TransferStack.transfer(SynchronousQueue.java:348)
    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:910)
    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java)
    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)
    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)
    at java.lang.Thread.run(Thread.java)
2026-12-30 15:38:15.388 Df Ricochlime[6420:5e01] droid-thread: flutter-worker-1 TIMED_WAITING    at java.lang.Object.wait(Native Method)    at java.lang.Thread.parkFor(Thread.java:1199)    at sun.misc.Unsafe.park(Unsafe.java:394)    at java.util.concurrent.locks.LockSupport.parkNanos(LockSupport.java:196)    at java.util.concurrent.SynchronousQueue$TransferStack.awaitFulfill(SynchronousQueue.java)    at java.util.concurrent.SynchronousQueue$TransferStack.transfer(SynchronousQueue.java:348)    at java.util.concurrent.SynchronousQueue.poll(SynchronousQueue.java:910)    at java.util.concurrent.ThreadPoolExecutor.getTask(ThreadPoolExecutor.java)    at java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1125)    at java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java)    at java.lang.Thread.run(Thread.java)
2026-12-30 15:38:15.388 Df Ricochlime[6420:5e01] droid-thread: FinalizerDaemon WAITING
    at java.lang.Object.wait(Native Method)
    at java.lang.Object.wait(Object.java:8213)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)
    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)
    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:1604)
    at java.lang.Thread.run(Thread.java)
2026-12-30 15:38:15.388 Df Ricochlime[6420:5e01] droid-thread: FinalizerDaemon WAITING    at java.lang.Object.wait(Native Method)    at java.lang.Object.wait(Object.java:8213)    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:100)    at java.lang.ref.ReferenceQueue.remove(ReferenceQueue.java:73)    at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:1604)    at java.lang.Thread.run(Thread.java)
2026-12-30 15:38:15.388 Df Ricochlime[6420:5e01] droid-thread: Thread-14 RUNNABLE
2026-12-30 15:38:15.388 Df Ricochlime[6420:5e01] droid-thread: Thread-14 RUNNABLE
2026-12-30 15:38:29.707 E  Ricochlime[6420:5e31] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
## where the time went
+0s start
+298s simulator booted by prep.sh
+301s signed
+314s booted, home screen up
+331s installed
+338s launched
+406s watched 45s
+412s logs read, done
### prep.sh (background, from job start)
[+5s] AXe ready: v2.4.1
[+12s] Pillow ready
[+30s] frames.swift compiled
[+37s] fps.swift compiled
[+70s] simulator 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F: booting
[+312s] simulator booted
[+312s] all ready
