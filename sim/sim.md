SUMMARY: PASS. launched, still running, crash reports 0, steps 4 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.stackattack (StackAttack)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable arm64
com.duckyisc00l.stackattack: 16472
launched (try 1)
## input steps
input tool: axe v2.4.1
screen: 402x874 points (steps may give X and Y in points or as 50%)
area app: 402x874 points at 0,0
shot 0-menu
tap 50% 44%
shot 1-after-play
hold 25% 75% 1.0s (try 2)
hold 75% 75% 1.0s (try 2)
tap 50% 30% (input stopped part way: may have gone through)
shot 2-moved
shot 3-later
after the steps: still running
fps: no motion seen (8 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
## first distinct errors (app output, then system log)
sim-applog.log:4: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:80: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:94: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
## smoothness (perf probe)
perf: probe on
## last lines of the app's output
2026-12-28 18:19:23.471 StackAttack[16472:51336] perf: probe on
2026-12-28 18:19:23.729 StackAttack[16472:51336] You've implemented -[<UIApplicationDelegate> application:didReceiveRemoteNotification:fetchCompletionHandler:], but you still need to add "remote-notification" to the list of your supported UIBackgroundModes in your Info.plist.
lx: 2 translated libraries started
lx: libc++_shared.so code at 0x107238000, data at 0x10cf0c000
lx: libgodot_android.so code at 0x107380000, data at 0x10cf24000
## app's system log (last lines, full in sim-applog.log)
2026-12-28 18:19:23.718 Df StackAttack[16472:c888] [com.apple.UIKit:KeyWindow] Setting default evaluation strategy for UIUserInterfaceIdiomPhone to SystemShellManaged
2026-12-28 18:19:23.718 Df StackAttack[16472:c888] [com.apple.UIKit:KeyWindow] Key window needs update: 0; currentKeyWindowScene: 0x0; evaluatedKeyWindowScene: 0x117c83c00; currentApplicationKeyWindow: 0x0; evaluatedApplicationKeyWindow: 0x0; reason: UIWindowScene: 0x117c83c00: Window scene became target of keyboard environment
2026-12-28 18:19:23.718 Df StackAttack[16472:c888] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x117c83c00> (6F2A6F41-778F-44D7-BC6F-236D2C7FA0BB)
2026-12-28 18:19:23.719 Df StackAttack[16472:c888] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x117c83c00> (6F2A6F41-778F-44D7-BC6F-236D2C7FA0BB)
2026-12-28 18:19:23.720 Df StackAttack[16472:c888] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x117c83c00> (6F2A6F41-778F-44D7-BC6F-236D2C7FA0BB)
2026-12-28 18:19:23.721 Df StackAttack[16472:c8f8] [com.apple.BackBoard:EventDelivery] BKSHIDEventObserver - connection activation
2026-12-28 18:19:23.721 F  StackAttack[16472:c888] [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
2026-12-28 18:19:23.721 A  StackAttack[16472:c888] (libsystem_trace.dylib) Activity for state dumps
2026-12-28 18:19:23.722 Df StackAttack[16472:c888] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x117c83c00> (6F2A6F41-778F-44D7-BC6F-236D2C7FA0BB)
2026-12-28 18:19:23.724 Df StackAttack[16472:c888] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.stackattack-default  persistentID: 6F2A6F41-778F-44D7-BC6F-236D2C7FA0BB
2026-12-28 18:19:23.725 Df StackAttack[16472:c888] [com.apple.UIKit:Application] Ignoring already applied deactivation reason: 5; deactivation reasons: 1056
2026-12-28 18:19:23.725 Df StackAttack[16472:c888] [com.apple.UIKit:Application] Deactivation reason added: 11; deactivation reasons: 1056 -> 3104; animating application lifecycle event: 1
2026-12-28 18:19:23.726 Df StackAttack[16472:c888] [com.apple.KeyboardArbiter:Client] startConnection
2026-12-28 18:19:23.728 Df StackAttack[16472:c888] [com.apple.xpc:connection] [0x113df1540] activating connection: mach=true listener=false peer=false name=com.apple.UIKit.KeyboardManagement.hosted
2026-12-28 18:19:23.728 Df StackAttack[16472:c888] (UIKitCore) You've implemented -[<UIApplicationDelegate> application:didReceiveRemoteNotification:fetchCompletionHandler:], but you still need to add "remote-notification" to the list of your supported UIBackgroundModes in your Info.plist.
2026-12-28 18:19:24.207 Df StackAttack[16472:c8fb] [com.apple.UIKit:BackgroundTask] Ending background task with UIBackgroundTaskIdentifier: 2
2026-12-28 18:19:24.207 Df StackAttack[16472:c8fb] [com.apple.UIKit:BackgroundTask] Ending task with identifier 2 and description: <_UIBackgroundTaskInfo: 0x117c50c40>: taskID = 2, taskName = Persistent SceneSession Map Update, creationTime = 787 (elapsed = 0), _expireHandler: <__NSGlobalBlock__: 0x1e78c84e8>
2026-12-28 18:19:24.207 Df StackAttack[16472:c8fb] [com.apple.UIKit:BackgroundTask] Decrementing reference count for assertion <BKSProcessAssertion: 0x113e480a0> (used by background task with identifier 2: <_UIBackgroundTaskInfo: 0x117c50c40>: taskID = 2, taskName = Persistent SceneSession Map Update, creationTime = 787 (elapsed = 0))
2026-12-28 18:19:24.576 Df StackAttack[16472:c8fb] [com.apple.UIKit:BackgroundTask] Ending background task with UIBackgroundTaskIdentifier: 1
2026-12-28 18:19:24.576 Df StackAttack[16472:c8fb] [com.apple.UIKit:BackgroundTask] Ending task with identifier 1 and description: <_UIBackgroundTaskInfo: 0x113ce50c0>: taskID = 1, taskName = Launch Background Task for Coalescing, creationTime = 787 (elapsed = 1), _expireHandler: (null)
2026-12-28 18:19:24.576 Df StackAttack[16472:c8fb] [com.apple.UIKit:BackgroundTask] Decrementing reference count for assertion <BKSProcessAssertion: 0x113e480a0> (used by background task with identifier 1: <_UIBackgroundTaskInfo: 0x113ce50c0>: taskID = 1, taskName = Launch Background Task for Coalescing, creationTime = 787 (elapsed = 1))
2026-12-28 18:19:24.576 Df StackAttack[16472:c8fb] [com.apple.UIKit:BackgroundTask] Will invalidate assertion: <BKSProcessAssertion: 0x113e480a0> for task identifier: 1
2026-12-28 18:19:24.639 A  StackAttack[16472:c8fb] (RunningBoardServices) didChangeInheritances
2026-12-28 18:20:31.348 A  StackAttack[16472:ebd5] (CoreFoundation) Loading Preferences From User Session CFPrefsD
2026-12-28 18:20:31.358 A  StackAttack[16472:ebd5] (CoreFoundation) Loading Preferences From User Session CFPrefsD
## where the time went
+0s start
+0s simulator booted by prep.sh
+5s signed
+5s booted, home screen up
+9s installed
+15s launched
+73s watched 45s
+73s input tool ready
+241s steps done
+254s recording turned into GIF and contact sheet
+258s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.4.1
[+10s] Pillow ready
[+24s] frames.swift compiled
[+27s] fps.swift compiled
[+53s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+232s] simulator booted
[+232s] all ready
