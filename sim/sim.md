SUMMARY: PASS. launched, still running, crash reports 0, steps 3 ok / 0 failed, expects 1 passed / 0 failed

app: com.duckyisc00l.jumpball (JumpBall)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
com.duckyisc00l.jumpball: 11298
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
area app: 375x667 points at 0,0
shot 0-start
tap 50% 61% (input stopped part way: may have gone through)
tap 50% 45%
tap 50% 45% (took over 60 s: may have gone through)
shot 2-playing
moving: PASS (1.0% of the picture changed in 3 s)
shot 3-later
after the steps: still running
fps: no motion seen (1224 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
memory over 8 min: 315 MB at the end, peak 427 MB (too short a run to see a trend)
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-applog.log:5: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:84: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:98: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:170: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:171: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:252: droid-missing: android.media.AudioManager.startBluetoothSco()   [x2 similar]
sim-applog.log:256: (libCoreFSCache.dylib) fopen failed for data file: errno = 2 (No such file or directory)   [x2 similar]
sim-applog.log:257: (libCoreFSCache.dylib) Errors found! Invalidating cache...   [x2 similar]
sim-applog.log:306: [com.apple.locationd.Legacy:Generic_deprecated] could not read user kCFPreferencesCurrentUser uid/gid
sim-applog.log:322: [com.apple.avfaudio:avae]      AVAudioIONodeImpl.mm:235   Engine@0x600003758b40: associating with audio session (0x0), error -10879
sim-applog.log:324: [com.apple.locationd.Core:Core] {"msg":"file does not exist... clearing", "file":/Library/Developer/CoreSimulator/Volumes/iOS_23C54/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.2.simruntime/Contents/Resources/RuntimeRoot/private/var/Managed Preferences/kCFPreferencesCurrentUser/com.apple.CoreMotion.plist, "error":Error Domain=NSCocoaErrorDomain Code=260 "The file “com.apple.CoreMotion.
sim-applog.log:356: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1459  Could not load preset file, invalid model/product name!
sim-applog.log:433: droid-ads: interstitial failed: Google's iPhone ads kit isn't in this build   [x2 similar]
sim-applog.log:435: droid-ads: rewarded failed: Google's iPhone ads kit isn't in this build   [x2 similar]
## smoothness (perf probe)
perf: before main(): launch command to process start 2 s, process start to main() 2.1 s (loading the program; ps gives whole seconds)
perf: probe on
## last lines of the app's output
2026-12-30 15:39:21.122 JumpBall[11298:36354] perf: probe on
2026-12-30 15:39:21.250 JumpBall[11298:36407] Loading class 'java.util.logging.ConsoleHandler' failed
2026-12-30 15:39:21.251 JumpBall[11298:36407] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
2026-12-30 15:39:21.253 JumpBall[11298:36407] netcheck: CertPathValidator PKIX ok (java.security.cert.CertPathValidator@dd0e7e0)
2026-12-30 15:39:21.253 JumpBall[11298:36407] netcheck: CertificateFactory X509 ok (java.security.cert.CertificateFactory@dd0e3c0)
2026-12-30 15:39:21.426 JumpBall[11298:36407] netcheck: KeyStore AndroidCAStore ok (161 entries)
2026-12-30 15:39:21.427 JumpBall[11298:36407] netcheck: KeyStore BKS ok (0 entries)
2026-12-30 15:39:21.569 JumpBall[11298:36354] You've implemented -[<UIApplicationDelegate> application:didReceiveRemoteNotification:fetchCompletionHandler:], but you still need to add "remote-notification" to the list of your supported UIBackgroundModes in your Info.plist.
2026-12-30 15:39:21.587 JumpBall[11298:36407] netcheck: trust manager com.android.org.conscrypt.TrustManagerImpl issuers=161
I/IL2CPP: JNI_OnLoad
lx: JNI_OnLoad libil2cpp.so -> 0x10006
lx: JNI_OnLoad libmain.so -> 0x10006
lx: JNI_OnLoad libunity.so -> 0x10006
lx: 3 translated libraries started
lx: libil2cpp.so code at 0x102b3c000, data at 0x105ce4000
lx: libmain.so code at 0x1038ac000, data at 0x106000000
lx: libunity.so code at 0x1038b0000, data at 0x106004000
2026-12-30 15:39:21.735 JumpBall[11298:36354] droid: data in this app's own folder
## app's system log (last lines, full in sim-applog.log)
2026-12-30 15:52:56.368 Df JumpBall[11298:8e02] perf: 72 frames, main thread stalls 8 over 16.7 ms, 8 over 50 ms, longest 170.6 ms, runtime work 52 us avg, 86 us max | so far 782 s drawing, 12165 stalls, 5486 over 50 ms, longest 574.7 ms, work max 10170 us
2026-12-30 15:52:57.473 Df JumpBall[11298:8e02] perf: 69 frames, main thread stalls 8 over 16.7 ms, 8 over 50 ms, longest 166.3 ms, runtime work 48 us avg, 120 us max | so far 783 s drawing, 12173 stalls, 5494 over 50 ms, longest 574.7 ms, work max 10170 us
2026-12-30 15:52:57.474 Df JumpBall[11298:8e02] perf: 69 frames, main thread stalls 8 over 16.7 ms, 8 over 50 ms, longest 166.3 ms, runtime work 48 us avg, 120 us max | so far 783 s drawing, 12173 stalls, 5494 over 50 ms, longest 574.7 ms, work max 10170 us
2026-12-30 15:52:58.572 Df JumpBall[11298:8e02] perf: 70 frames, main thread stalls 8 over 16.7 ms, 8 over 50 ms, longest 158.4 ms, runtime work 47 us avg, 113 us max | so far 784 s drawing, 12181 stalls, 5502 over 50 ms, longest 574.7 ms, work max 10170 us
2026-12-30 15:52:58.572 Df JumpBall[11298:8e02] perf: 70 frames, main thread stalls 8 over 16.7 ms, 8 over 50 ms, longest 158.4 ms, runtime work 47 us avg, 113 us max | so far 784 s drawing, 12181 stalls, 5502 over 50 ms, longest 574.7 ms, work max 10170 us
2026-12-30 15:52:59.750 Df JumpBall[11298:8e02] perf: 59 frames, main thread stalls 7 over 16.7 ms, 7 over 50 ms, longest 413.8 ms, runtime work 57 us avg, 884 us max | so far 785 s drawing, 12188 stalls, 5509 over 50 ms, longest 574.7 ms, work max 10170 us
2026-12-30 15:52:59.750 Df JumpBall[11298:8e02] perf: 59 frames, main thread stalls 7 over 16.7 ms, 7 over 50 ms, longest 413.8 ms, runtime work 57 us avg, 884 us max | so far 785 s drawing, 12188 stalls, 5509 over 50 ms, longest 574.7 ms, work max 10170 us
2026-12-30 15:53:00.782 Df JumpBall[11298:8e02] perf: 65 frames, main thread stalls 7 over 16.7 ms, 7 over 50 ms, longest 185.5 ms, runtime work 51 us avg, 149 us max | so far 786 s drawing, 12195 stalls, 5516 over 50 ms, longest 574.7 ms, work max 10170 us
2026-12-30 15:53:00.782 Df JumpBall[11298:8e02] perf: 65 frames, main thread stalls 7 over 16.7 ms, 7 over 50 ms, longest 185.5 ms, runtime work 51 us avg, 149 us max | so far 786 s drawing, 12195 stalls, 5516 over 50 ms, longest 574.7 ms, work max 10170 us
2026-12-30 15:53:01.864 Df JumpBall[11298:8e02] perf: 69 frames, main thread stalls 8 over 16.7 ms, 8 over 50 ms, longest 158.6 ms, runtime work 45 us avg, 113 us max | so far 787 s drawing, 12203 stalls, 5524 over 50 ms, longest 574.7 ms, work max 10170 us
2026-12-30 15:53:01.864 Df JumpBall[11298:8e02] perf: 69 frames, main thread stalls 8 over 16.7 ms, 8 over 50 ms, longest 158.6 ms, runtime work 45 us avg, 113 us max | so far 787 s drawing, 12203 stalls, 5524 over 50 ms, longest 574.7 ms, work max 10170 us
2026-12-30 15:53:02.998 Df JumpBall[11298:8e02] perf: 72 frames, main thread stalls 9 over 16.7 ms, 9 over 50 ms, longest 138.0 ms, runtime work 43 us avg, 105 us max | so far 788 s drawing, 12212 stalls, 5533 over 50 ms, longest 574.7 ms, work max 10170 us
2026-12-30 15:53:02.998 Df JumpBall[11298:8e02] perf: 72 frames, main thread stalls 9 over 16.7 ms, 9 over 50 ms, longest 138.0 ms, runtime work 43 us avg, 105 us max | so far 788 s drawing, 12212 stalls, 5533 over 50 ms, longest 574.7 ms, work max 10170 us
2026-12-30 15:53:04.048 Df JumpBall[11298:8e02] perf: 67 frames, main thread stalls 8 over 16.7 ms, 8 over 50 ms, longest 142.6 ms, runtime work 46 us avg, 103 us max | so far 789 s drawing, 12220 stalls, 5541 over 50 ms, longest 574.7 ms, work max 10170 us
2026-12-30 15:53:04.049 Df JumpBall[11298:8e02] perf: 67 frames, main thread stalls 8 over 16.7 ms, 8 over 50 ms, longest 142.6 ms, runtime work 46 us avg, 103 us max | so far 789 s drawing, 12220 stalls, 5541 over 50 ms, longest 574.7 ms, work max 10170 us
2026-12-30 15:53:05.178 Df JumpBall[11298:8e02] perf: 72 frames, main thread stalls 8 over 16.7 ms, 8 over 50 ms, longest 155.4 ms, runtime work 49 us avg, 152 us max | so far 790 s drawing, 12228 stalls, 5549 over 50 ms, longest 574.7 ms, work max 10170 us
2026-12-30 15:53:05.178 Df JumpBall[11298:8e02] perf: 72 frames, main thread stalls 8 over 16.7 ms, 8 over 50 ms, longest 155.4 ms, runtime work 49 us avg, 152 us max | so far 790 s drawing, 12228 stalls, 5549 over 50 ms, longest 574.7 ms, work max 10170 us
2026-12-30 15:53:06.314 Df JumpBall[11298:8e02] perf: 72 frames, main thread stalls 8 over 16.7 ms, 8 over 50 ms, longest 174.2 ms, runtime work 48 us avg, 113 us max | so far 791 s drawing, 12236 stalls, 5557 over 50 ms, longest 574.7 ms, work max 10170 us
2026-12-30 15:53:06.315 Df JumpBall[11298:8e02] perf: 72 frames, main thread stalls 8 over 16.7 ms, 8 over 50 ms, longest 174.2 ms, runtime work 48 us avg, 113 us max | so far 791 s drawing, 12236 stalls, 5557 over 50 ms, longest 574.7 ms, work max 10170 us
2026-12-30 15:53:07.354 Df JumpBall[11298:8e02] perf: 67 frames, main thread stalls 8 over 16.7 ms, 8 over 50 ms, longest 158.2 ms, runtime work 49 us avg, 145 us max | so far 792 s drawing, 12244 stalls, 5565 over 50 ms, longest 574.7 ms, work max 10170 us
2026-12-30 15:53:07.354 Df JumpBall[11298:8e02] perf: 67 frames, main thread stalls 8 over 16.7 ms, 8 over 50 ms, longest 158.2 ms, runtime work 49 us avg, 145 us max | so far 792 s drawing, 12244 stalls, 5565 over 50 ms, longest 574.7 ms, work max 10170 us
2026-12-30 15:53:08.425 Df JumpBall[11298:8e02] perf: 57 frames, main thread stalls 7 over 16.7 ms, 7 over 50 ms, longest 273.7 ms, runtime work 48 us avg, 114 us max | so far 793 s drawing, 12251 stalls, 5572 over 50 ms, longest 574.7 ms, work max 10170 us
2026-12-30 15:53:08.425 Df JumpBall[11298:8e02] perf: 57 frames, main thread stalls 7 over 16.7 ms, 7 over 50 ms, longest 273.7 ms, runtime work 48 us avg, 114 us max | so far 793 s drawing, 12251 stalls, 5572 over 50 ms, longest 574.7 ms, work max 10170 us
2026-12-30 15:53:09.521 Df JumpBall[11298:8e02] perf: 70 frames, main thread stalls 8 over 16.7 ms, 8 over 50 ms, longest 157.4 ms, runtime work 51 us avg, 132 us max | so far 794 s drawing, 12259 stalls, 5580 over 50 ms, longest 574.7 ms, work max 10170 us
2026-12-30 15:53:09.521 Df JumpBall[11298:8e02] perf: 70 frames, main thread stalls 8 over 16.7 ms, 8 over 50 ms, longest 157.4 ms, runtime work 51 us avg, 132 us max | so far 794 s drawing, 12259 stalls, 5580 over 50 ms, longest 574.7 ms, work max 10170 us
## where the time went
+0s start
+0s simulator booted by prep.sh
+11s signed
+11s booted, home screen up
+15s installed
+19s launched
+80s watched 45s
+80s input tool ready
+749s steps done
+914s recording turned into GIF and contact sheet
+921s logs read, done
### prep.sh (background, from job start)
[+5s] AXe ready: v2.4.1
[+12s] Pillow ready
[+30s] frames.swift compiled
[+37s] fps.swift compiled
[+70s] simulator 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F: booting
[+312s] simulator booted
[+312s] all ready
