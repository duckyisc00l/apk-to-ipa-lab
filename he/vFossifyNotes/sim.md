SUMMARY: FAIL. launched, NOT running, crash reports 0

app: com.duckyisc00l.vfossifynotes (vFossifyNotes)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
app launched with: -AppleLanguages (he) -AppleLocale he_IL
com.duckyisc00l.vfossifynotes: 79670
launched (try 1)
the app was gone within 12s of its launch: not watched further
input steps skipped: the app isn't running
RESULT: NOT running after 15s (crashed or quit)
how it ended: 2026-12-29 11:08:59.308 Df runningboardd[3532:32b08] [com.apple.runningboard:ttl] [app<com.duckyisc00l.vfossifynotes((null))>:79670] termination reported by launchd (0, 0, 512)
how it ended: 2026-12-29 11:08:59.314 Df SpringBoard[3529:326c3] [com.apple.FrontBoard:Process] [app<com.duckyisc00l.vfossifynotes>:79670] Process exited: <RBSProcessExitContext| voluntary>.
how it ended: 2026-12-29 11:08:59.517 Df SpringBoard[3529:3862] [com.apple.SpringBoard:Workspace] Process exited: <FBApplicationProcess: 0x109dbeac0; app<com.duckyisc00l.vfossifynotes>:79670(v26DA0)> -> <RBSProcessExitContext| voluntary>
## first distinct errors (app output, then system log)
sim-console.log:2: Loading class 'java.util.logging.ConsoleHandler' failed   [x2 similar]
sim-console.log:3: java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler   [x2 similar]
sim-console.log:7: lx-jni: field mNativePath J: not found
sim-console.log:9: lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
sim-console.log:10: Exception occurred: java/lang/NoSuchFieldError
sim-console.log:16: [ERROR] android.System: org.robovm.apple.uikit.UIPanGestureRecognizer.finalize() timed out after 10 seconds
sim-console.log:17: [ERROR] android.System: java.util.concurrent.TimeoutException: org.robovm.apple.uikit.UIPanGestureRecognizer.finalize() timed out after 10 seconds
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:83: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:97: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
## smoothness (perf probe)
perf: before main(): launch command to process start 0 s, process start to main() 2.0 s (loading the program; ps gives whole seconds)
perf: probe on
## last lines of the app's output
2026-12-29 11:08:48.968 vFossifyNotes[79670:206930] perf: probe on
2026-12-29 11:08:49.098 vFossifyNotes[79670:207100] Loading class 'java.util.logging.ConsoleHandler' failed
2026-12-29 11:08:49.099 vFossifyNotes[79670:207100] java.lang.ClassNotFoundException: java.util.logging.ConsoleHandler
2026-12-29 11:08:49.105 vFossifyNotes[79670:207100] netcheck: CertPathValidator PKIX ok (java.security.cert.CertPathValidator@fc787b0)
2026-12-29 11:08:49.105 vFossifyNotes[79670:207100] netcheck: CertificateFactory X509 ok (java.security.cert.CertificateFactory@fc78390)
2026-12-29 11:08:49.193 vFossifyNotes[79670:206930] You've implemented -[<UIApplicationDelegate> application:didReceiveRemoteNotification:fetchCompletionHandler:], but you still need to add "remote-notification" to the list of your supported UIBackgroundModes in your Info.plist.
lx-jni: field mNativePath J: not found
lx: JNI_OnLoad libandroidx.graphics.path.so -> 0xffffffff
lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
Exception occurred: java/lang/NoSuchFieldError
lx: 1 translated libraries started
lx: libandroidx.graphics.path.so code at 0x1068f4000, data at 0x107d14000
2026-12-29 11:08:49.207 vFossifyNotes[79670:207100] netcheck: KeyStore AndroidCAStore ok (161 entries)
2026-12-29 11:08:49.218 vFossifyNotes[79670:207100] netcheck: KeyStore BKS ok (0 entries)
2026-12-29 11:08:49.390 vFossifyNotes[79670:207100] netcheck: trust manager com.android.org.conscrypt.TrustManagerImpl issuers=161
[ERROR] android.System: org.robovm.apple.uikit.UIPanGestureRecognizer.finalize() timed out after 10 seconds
[ERROR] android.System: java.util.concurrent.TimeoutException: org.robovm.apple.uikit.UIPanGestureRecognizer.finalize() timed out after 10 seconds
	at org.robovm.objc.ObjCObject.removePeerObject(ObjCObject.java:212)
	at org.robovm.objc.ObjCObject.dispose(ObjCObject.java:146)
	at org.robovm.objc.ObjCObject.finalize(ObjCObject.java:1)
	at java.lang.Daemons$FinalizerDaemon.doFinalize(Daemons.java:186)
	at java.lang.Daemons$FinalizerDaemon.run(Daemons.java:171)
	at java.lang.Thread.run(Thread.java)

lx: the app is exiting (exit() was called)
## app's system log (last lines, full in sim-applog.log)
2026-12-29 11:08:49.031 Df vFossifyNotes[79670:32852] [com.apple.UIKit:KeyWindow] Setting default evaluation strategy for UIUserInterfaceIdiomPhone to SystemShellManaged
2026-12-29 11:08:49.031 Df vFossifyNotes[79670:32852] [com.apple.UIKit:KeyWindow] Key window needs update: 0; currentKeyWindowScene: 0x0; evaluatedKeyWindowScene: 0x10d111330; currentApplicationKeyWindow: 0x0; evaluatedApplicationKeyWindow: 0x0; reason: UIWindowScene: 0x10d111330: Window scene became target of keyboard environment
2026-12-29 11:08:49.032 Df vFossifyNotes[79670:32852] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x10d111330> (5A07EE0E-2318-4923-9B7E-89E0754404BE)
2026-12-29 11:08:49.032 Df vFossifyNotes[79670:32852] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x10d111330> (5A07EE0E-2318-4923-9B7E-89E0754404BE)
2026-12-29 11:08:49.090 Df vFossifyNotes[79670:32852] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x10d111330> (5A07EE0E-2318-4923-9B7E-89E0754404BE)
2026-12-29 11:08:49.090 F  vFossifyNotes[79670:32852] [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
2026-12-29 11:08:49.090 A  vFossifyNotes[79670:32852] (libsystem_trace.dylib) Activity for state dumps
2026-12-29 11:08:49.090 Df vFossifyNotes[79670:32852] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x10d111330> (5A07EE0E-2318-4923-9B7E-89E0754404BE)
2026-12-29 11:08:49.090 Df vFossifyNotes[79670:32852] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.vfossifynotes-default  persistentID: 5A07EE0E-2318-4923-9B7E-89E0754404BE
2026-12-29 11:08:49.091 Df vFossifyNotes[79670:32852] [com.apple.UIKit:Application] Ignoring already applied deactivation reason: 5; deactivation reasons: 1056
2026-12-29 11:08:49.091 Df vFossifyNotes[79670:32852] [com.apple.UIKit:Application] Deactivation reason added: 11; deactivation reasons: 1056 -> 3104; animating application lifecycle event: 1
2026-12-29 11:08:49.091 Df vFossifyNotes[79670:32852] [com.apple.KeyboardArbiter:Client] startConnection
2026-12-29 11:08:49.092 Df vFossifyNotes[79670:32852] [com.apple.xpc:connection] [0x10d124b40] activating connection: mach=true listener=false peer=false name=com.apple.UIKit.KeyboardManagement.hosted
2026-12-29 11:08:49.092 Df vFossifyNotes[79670:32852] (UIKitCore) You've implemented -[<UIApplicationDelegate> application:didReceiveRemoteNotification:fetchCompletionHandler:], but you still need to add "remote-notification" to the list of your supported UIBackgroundModes in your Info.plist.
2026-12-29 11:08:49.106 Df vFossifyNotes[79670:328fc] netcheck: KeyStore AndroidCAStore ok (161 entries)
2026-12-29 11:08:49.112 Df vFossifyNotes[79670:328fc] netcheck: KeyStore BKS ok (0 entries)
2026-12-29 11:08:49.290 Df vFossifyNotes[79670:328fc] netcheck: trust manager com.android.org.conscrypt.TrustManagerImpl issuers=161
2026-12-29 11:08:49.538 Df vFossifyNotes[79670:32902] [com.apple.UIKit:BackgroundTask] Ending background task with UIBackgroundTaskIdentifier: 2
2026-12-29 11:08:49.538 Df vFossifyNotes[79670:32902] [com.apple.UIKit:BackgroundTask] Ending task with identifier 2 and description: <_UIBackgroundTaskInfo: 0x60000171b740>: taskID = 2, taskName = Persistent SceneSession Map Update, creationTime = 1761 (elapsed = 1), _expireHandler: <__NSGlobalBlock__: 0x1e61729e0>
2026-12-29 11:08:49.538 Df vFossifyNotes[79670:32902] [com.apple.UIKit:BackgroundTask] Decrementing reference count for assertion <BKSProcessAssertion: 0x60000210e3f0> (used by background task with identifier 2: <_UIBackgroundTaskInfo: 0x60000171b740>: taskID = 2, taskName = Persistent SceneSession Map Update, creationTime = 1761 (elapsed = 1))
2026-12-29 11:08:49.938 Df vFossifyNotes[79670:32902] [com.apple.UIKit:BackgroundTask] Ending background task with UIBackgroundTaskIdentifier: 1
2026-12-29 11:08:49.938 Df vFossifyNotes[79670:32902] [com.apple.UIKit:BackgroundTask] Ending task with identifier 1 and description: <_UIBackgroundTaskInfo: 0x600001705f00>: taskID = 1, taskName = Launch Background Task for Coalescing, creationTime = 1761 (elapsed = 1), _expireHandler: (null)
2026-12-29 11:08:49.939 Df vFossifyNotes[79670:32902] [com.apple.UIKit:BackgroundTask] Decrementing reference count for assertion <BKSProcessAssertion: 0x60000210e3f0> (used by background task with identifier 1: <_UIBackgroundTaskInfo: 0x600001705f00>: taskID = 1, taskName = Launch Background Task for Coalescing, creationTime = 1761 (elapsed = 1))
2026-12-29 11:08:49.939 Df vFossifyNotes[79670:32902] [com.apple.UIKit:BackgroundTask] Will invalidate assertion: <BKSProcessAssertion: 0x60000210e3f0> for task identifier: 1
2026-12-29 11:08:50.046 A  vFossifyNotes[79670:32902] (RunningBoardServices) didChangeInheritances
## where the time went
+0s start
+3s signed
+7s booted, home screen up
+9s installed
+11s launched
+30s watched 12s
+131s logs read, done
