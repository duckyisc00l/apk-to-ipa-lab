SUMMARY: FAIL. launched, NOT running, crash reports 0

app: com.duckyisc00l.dkeepassdx (dKeePassDX)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
app launched with: -AppleLanguages (ar) -AppleLocale ar_SA
com.duckyisc00l.dkeepassdx: 96311
launched (try 1)
the app was gone within 15s of its launch: not watched further
input steps skipped: the app isn't running
RESULT: NOT running after 15s (crashed or quit)
how it ended: 2026-12-29 08:48:42.395 Df runningboardd[1929:3eeb0] [com.apple.runningboard:ttl] [app<com.duckyisc00l.dkeepassdx((null))>:96311] termination reported by launchd (0, 0, 512)
how it ended: 2026-12-29 08:48:42.414 Df SpringBoard[1926:3eeaf] [com.apple.FrontBoard:Process] [app<com.duckyisc00l.dkeepassdx>:96311] Process exited: <RBSProcessExitContext| voluntary>.
how it ended: 2026-12-29 08:48:42.760 Df SpringBoard[1926:2463] [com.apple.SpringBoard:Workspace] Process exited: <FBApplicationProcess: 0x116071800; app<com.duckyisc00l.dkeepassdx>:96311(v2F4AA)> -> <RBSProcessExitContext| voluntary>
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:15: [ERROR] android.System: org.robovm.apple.foundation.NSOperationQueue.finalize() timed out after 10 seconds
sim-console.log:16: [ERROR] android.System: java.util.concurrent.TimeoutException: org.robovm.apple.foundation.NSOperationQueue.finalize() timed out after 10 seconds
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:84: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:98: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
## smoothness (perf probe)
perf: before main(): launch command to process start -0 s, process start to main() 2.0 s (loading the program; ps gives whole seconds)
perf: probe on
## last lines of the app's output
2026-12-29 08:48:27.026 dKeePassDX[96311:255955] perf: probe on
2026-12-29 08:48:27.247 dKeePassDX[96311:256046] Loading class 'java.util.logging.ConsoleHandler' failed
2026-12-29 08:48:27.247 dKeePassDX[96311:256046] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
2026-12-29 08:48:27.259 dKeePassDX[96311:256046] netcheck: CertPathValidator PKIX ok (java.security.cert.CertPathValidator@111526f0)
2026-12-29 08:48:27.260 dKeePassDX[96311:256046] netcheck: CertificateFactory X509 ok (java.security.cert.CertificateFactory@111522d0)
2026-12-29 08:48:27.449 dKeePassDX[96311:255955] You've implemented -[<UIApplicationDelegate> application:didReceiveRemoteNotification:fetchCompletionHandler:], but you still need to add "remote-notification" to the list of your supported UIBackgroundModes in your Info.plist.
lx: JNI_OnLoad libaes.so -> 0x10006
lx: JNI_OnLoad libargon2.so -> 0x10006
lx: 2 translated libraries started
lx: libaes.so code at 0x10365c000, data at 0x105870000
lx: libargon2.so code at 0x103670000, data at 0x105878000
2026-12-29 08:48:27.699 dKeePassDX[96311:256046] netcheck: KeyStore AndroidCAStore ok (161 entries)
2026-12-29 08:48:27.703 dKeePassDX[96311:256046] netcheck: KeyStore BKS ok (0 entries)
2026-12-29 08:48:27.900 dKeePassDX[96311:256046] netcheck: trust manager com.android.org.conscrypt.TrustManagerImpl issuers=161
[ERROR] android.System: org.robovm.apple.foundation.NSOperationQueue.finalize() timed out after 10 seconds
[ERROR] android.System: java.util.concurrent.TimeoutException: org.robovm.apple.foundation.NSOperationQueue.finalize() timed out after 10 seconds
	at org.robovm.objc.ObjCObject.removePeerObject(ObjCObject.java:212)
	at org.robovm.objc.ObjCObject.dispose(ObjCObject.java:146)
	at org.robovm.objc.ObjCObject.finalize(ObjCObject.java)
	at java.lang.Daemons$FinalizerDaemon.doFinalize(Daemons.java:186)
	at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:0)
	at java.lang.Thread.run(Thread.java)

lx: the app is exiting (exit() was called)
## app's system log (last lines, full in sim-applog.log)
2026-12-29 08:48:27.437 Df dKeePassDX[96311:3e7d3] [com.apple.UIKit:KeyWindow] Setting default evaluation strategy for UIUserInterfaceIdiomPhone to SystemShellManaged
2026-12-29 08:48:27.437 Df dKeePassDX[96311:3e7d3] [com.apple.UIKit:KeyWindow] Key window needs update: 0; currentKeyWindowScene: 0x0; evaluatedKeyWindowScene: 0x113c5ac00; currentApplicationKeyWindow: 0x0; evaluatedApplicationKeyWindow: 0x0; reason: UIWindowScene: 0x113c5ac00: Window scene became target of keyboard environment
2026-12-29 08:48:27.438 Df dKeePassDX[96311:3e7d3] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x113c5ac00> (0D7166BB-5DE6-47C9-9B71-4DD0B0C03403)
2026-12-29 08:48:27.439 Df dKeePassDX[96311:3e7d3] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x113c5ac00> (0D7166BB-5DE6-47C9-9B71-4DD0B0C03403)
2026-12-29 08:48:27.441 Df dKeePassDX[96311:3e7d3] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x113c5ac00> (0D7166BB-5DE6-47C9-9B71-4DD0B0C03403)
2026-12-29 08:48:27.442 F  dKeePassDX[96311:3e7d3] [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
2026-12-29 08:48:27.442 A  dKeePassDX[96311:3e7d3] (libsystem_trace.dylib) Activity for state dumps
2026-12-29 08:48:27.443 Df dKeePassDX[96311:3e7d3] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x113c5ac00> (0D7166BB-5DE6-47C9-9B71-4DD0B0C03403)
2026-12-29 08:48:27.443 Df dKeePassDX[96311:3e7d3] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.dkeepassdx-default  persistentID: 0D7166BB-5DE6-47C9-9B71-4DD0B0C03403
2026-12-29 08:48:27.444 Df dKeePassDX[96311:3e7d3] [com.apple.UIKit:Application] Ignoring already applied deactivation reason: 5; deactivation reasons: 1056
2026-12-29 08:48:27.445 Df dKeePassDX[96311:3e7d3] [com.apple.UIKit:Application] Deactivation reason added: 11; deactivation reasons: 1056 -> 3104; animating application lifecycle event: 1
2026-12-29 08:48:27.445 Df dKeePassDX[96311:3e7d3] [com.apple.KeyboardArbiter:Client] startConnection
2026-12-29 08:48:27.447 Df dKeePassDX[96311:3e7d3] [com.apple.xpc:connection] [0x10fe5d540] activating connection: mach=true listener=false peer=false name=com.apple.UIKit.KeyboardManagement.hosted
2026-12-29 08:48:27.448 Df dKeePassDX[96311:3e7d3] (UIKitCore) You've implemented -[<UIApplicationDelegate> application:didReceiveRemoteNotification:fetchCompletionHandler:], but you still need to add "remote-notification" to the list of your supported UIBackgroundModes in your Info.plist.
2026-12-29 08:48:27.685 Df dKeePassDX[96311:3e82e] netcheck: KeyStore AndroidCAStore ok (161 entries)
2026-12-29 08:48:27.701 Df dKeePassDX[96311:3e82e] netcheck: KeyStore BKS ok (0 entries)
2026-12-29 08:48:27.829 Df dKeePassDX[96311:3e833] [com.apple.UIKit:BackgroundTask] Ending background task with UIBackgroundTaskIdentifier: 2
2026-12-29 08:48:27.829 Df dKeePassDX[96311:3e833] [com.apple.UIKit:BackgroundTask] Ending task with identifier 2 and description: <_UIBackgroundTaskInfo: 0x10ffdf540>: taskID = 2, taskName = Persistent SceneSession Map Update, creationTime = 2307 (elapsed = 1), _expireHandler: <__NSGlobalBlock__: 0x1e78c84e8>
2026-12-29 08:48:27.829 Df dKeePassDX[96311:3e833] [com.apple.UIKit:BackgroundTask] Decrementing reference count for assertion <BKSProcessAssertion: 0x10f617790> (used by background task with identifier 2: <_UIBackgroundTaskInfo: 0x10ffdf540>: taskID = 2, taskName = Persistent SceneSession Map Update, creationTime = 2307 (elapsed = 1))
2026-12-29 08:48:27.900 Df dKeePassDX[96311:3e82e] netcheck: trust manager com.android.org.conscrypt.TrustManagerImpl issuers=161
2026-12-29 08:48:28.129 Df dKeePassDX[96311:3e833] [com.apple.UIKit:BackgroundTask] Ending background task with UIBackgroundTaskIdentifier: 1
2026-12-29 08:48:28.130 Df dKeePassDX[96311:3e833] [com.apple.UIKit:BackgroundTask] Ending task with identifier 1 and description: <_UIBackgroundTaskInfo: 0x10fce48c0>: taskID = 1, taskName = Launch Background Task for Coalescing, creationTime = 2307 (elapsed = 1), _expireHandler: (null)
2026-12-29 08:48:28.130 Df dKeePassDX[96311:3e833] [com.apple.UIKit:BackgroundTask] Decrementing reference count for assertion <BKSProcessAssertion: 0x10f617790> (used by background task with identifier 1: <_UIBackgroundTaskInfo: 0x10fce48c0>: taskID = 1, taskName = Launch Background Task for Coalescing, creationTime = 2307 (elapsed = 1))
2026-12-29 08:48:28.130 Df dKeePassDX[96311:3e833] [com.apple.UIKit:BackgroundTask] Will invalidate assertion: <BKSProcessAssertion: 0x10f617790> for task identifier: 1
2026-12-29 08:48:28.238 A  dKeePassDX[96311:3e839] (RunningBoardServices) didChangeInheritances
## where the time went
+0s start
+4s signed
+8s booted, home screen up
+9s installed
+11s launched
+30s watched 15s
+129s logs read, done
