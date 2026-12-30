SUMMARY: PASS. launched, still running, crash reports 0, steps 0 ok / 0 failed, expects 0 passed / 0 failed

app: com.duckyisc00l.capybaraa (CapybaraA)
simulator: iPhone SE 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F
Mach-O 64-bit executable arm64
ci/sim/run.sh: line 23:  4921 Alarm clock: 14         perl -e 'alarm shift; exec @ARGV or exit 127' "$s" "$@"
launch refused (try 1)
ci/sim/run.sh: line 23: 11599 Alarm clock: 14         perl -e 'alarm shift; exec @ARGV or exit 127' "$s" "$@"
launch refused (try 2)
com.duckyisc00l.capybaraa: 18832
launched (try 3)
## input steps
input tool: axe v2.4.1
screen: 375x667 points (steps may give X and Y in points or as 50%)
landscape: 667x375 points on the sideways game (turned to upright points for taps)
landscape: AXe takes 375x667 points here, so taps go turned upright
area app: 667x375 points at 0,0
shot 0-start
after the steps: still running
fps: no motion seen (1 frames decoded)
recording: sim-steps.mp4, sim-steps.gif, sim-sheet.png (contact sheet; frames: 24 from recording)
RESULT: still running after 45s
memory over 3 min: 115 MB at the end, peak 243 MB (too short a run to see a trend)
## first distinct errors (app output, then system log)
sim-applog.log:12: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:78: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:92: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
## smoothness (perf probe)
perf: before main(): launch command to process start 15 s, process start to main() 2.0 s (loading the program; ps gives whole seconds)
perf: probe on
## last lines of the app's output
## app's system log (last lines, full in sim-applog.log)
2026-12-30 14:04:46.116 Df CapybaraA[18832:d11d] [com.apple.UIKit:Application] Ignoring already applied deactivation reason: 5; deactivation reasons: 1056
2026-12-30 14:04:46.117 Df CapybaraA[18832:d11d] [com.apple.UIKit:Application] Deactivation reason added: 11; deactivation reasons: 1056 -> 3104; animating application lifecycle event: 1
2026-12-30 14:04:46.117 Df CapybaraA[18832:d11d] [com.apple.KeyboardArbiter:Client] startConnection
2026-12-30 14:04:46.118 Df CapybaraA[18832:d11d] [com.apple.xpc:connection] [0x10dd0fec0] activating connection: mach=true listener=false peer=false name=com.apple.UIKit.KeyboardManagement.hosted
2026-12-30 14:04:46.119 Df CapybaraA[18832:d11d] (UIKitCore) You've implemented -[<UIApplicationDelegate> application:didReceiveRemoteNotification:fetchCompletionHandler:], but you still need to add "remote-notification" to the list of your supported UIBackgroundModes in your Info.plist.
2026-12-30 14:04:46.346 Df CapybaraA[18832:d11d] [com.apple.UIKit:Orientation] <UIWindowScene: 0x10de0a000> (ED5C13AC-5869-4293-A943-BEFDDAA001F8) Scene updated orientation preferences: none -> ( Ll Lr )
2026-12-30 14:04:46.349 Df CapybaraA[18832:d11d] [com.apple.UIKit:KeyWindow] Key window API is scene-level: YES
2026-12-30 14:04:46.349 Df CapybaraA[18832:d11d] [com.apple.UIKit:KeyWindow] UIWindowScene: 0x10de0a000: Window became key in scene: UIWindow: 0x10de0abd0; contextId: 0xA58FD85C: reason: UIWindowScene: 0x10de0a000: Window requested to become key in scene: 0x10de0abd0
2026-12-30 14:04:46.349 Df CapybaraA[18832:d11d] [com.apple.UIKit:KeyWindow] Key window needs update: 1; currentKeyWindowScene: 0x0; evaluatedKeyWindowScene: 0x10de0a000; currentApplicationKeyWindow: 0x0; evaluatedApplicationKeyWindow: 0x10de0abd0; reason: UIWindowScene: 0x10de0a000: Window requested to become key in scene: 0x10de0abd0
2026-12-30 14:04:46.349 Df CapybaraA[18832:d11d] [com.apple.UIKit:KeyWindow] Window did become application key: UIWindow: 0x10de0abd0; contextId: 0xA58FD85C; scene identity: com.apple.frontboard.systemappservices/FBSceneManager:sceneID%3Acom.duckyisc00l.capybaraa-default
2026-12-30 14:04:46.349 Df CapybaraA[18832:d11d] [com.apple.UIKit:EventDeferring] [0x600002905f10] Begin local event deferring requested for token: 0x60000260e0a0; environments: 1; reason: UIWindowScene: 0x10de0a000: Begin event deferring in keyboardFocus for window: 0x10de0abd0
2026-12-30 14:04:46.350 Df CapybaraA[18832:d191] [com.apple.BackBoard:EventDelivery] BKSHIDEventDeliveryManager - connection activation
2026-12-30 14:04:46.354 Df CapybaraA[18832:d191] [com.apple.BackBoard:EventDelivery] policyStatus:<BKSHIDEventDeliveryPolicyObserver: 0x60000260c7e0; token: com.apple.frontboard.systemappservices/FBSceneManager:sceneID%3Acom.duckyisc00l.capybaraa-default; status: ancestor> was:target
2026-12-30 14:04:46.357 Df CapybaraA[18832:d11d] [com.apple.UserNotifications:Connections] [com.duckyisc00l.capybaraa] Creating a user notification center
2026-12-30 14:04:46.357 Df CapybaraA[18832:d11d] [com.apple.UserNotifications:Connections] [com.duckyisc00l.capybaraa] Getting notification settings (async)
2026-12-30 14:04:46.360 Df CapybaraA[18832:d191] [com.apple.xpc:connection] [0x1102074e0] activating connection: mach=true listener=false peer=false name=com.apple.usernotifications.listener
2026-12-30 14:04:46.370 Df CapybaraA[18832:d191] [com.apple.UserNotifications:Connections] [com.duckyisc00l.capybaraa] Got notification settings [ hasResult: 1 hasCompletionHandler: 1 ]
2026-12-30 14:04:46.614 Df CapybaraA[18832:d195] [com.apple.UIKit:BackgroundTask] Ending background task with UIBackgroundTaskIdentifier: 2
2026-12-30 14:04:46.614 Df CapybaraA[18832:d195] [com.apple.UIKit:BackgroundTask] Ending task with identifier 2 and description: <_UIBackgroundTaskInfo: 0x600001718080>: taskID = 2, taskName = Persistent SceneSession Map Update, creationTime = 624 (elapsed = 1), _expireHandler: <__NSGlobalBlock__: 0x1e61729e0>
2026-12-30 14:04:46.614 Df CapybaraA[18832:d195] [com.apple.UIKit:BackgroundTask] Decrementing reference count for assertion <BKSProcessAssertion: 0x6000021060d0> (used by background task with identifier 2: <_UIBackgroundTaskInfo: 0x600001718080>: taskID = 2, taskName = Persistent SceneSession Map Update, creationTime = 624 (elapsed = 1))
2026-12-30 14:04:47.110 Df CapybaraA[18832:d154] [com.apple.UIKit:BackgroundTask] Ending background task with UIBackgroundTaskIdentifier: 1
2026-12-30 14:04:47.111 Df CapybaraA[18832:d154] [com.apple.UIKit:BackgroundTask] Ending task with identifier 1 and description: <_UIBackgroundTaskInfo: 0x60000170b240>: taskID = 1, taskName = Launch Background Task for Coalescing, creationTime = 624 (elapsed = 1), _expireHandler: (null)
2026-12-30 14:04:47.111 Df CapybaraA[18832:d154] [com.apple.UIKit:BackgroundTask] Decrementing reference count for assertion <BKSProcessAssertion: 0x6000021060d0> (used by background task with identifier 1: <_UIBackgroundTaskInfo: 0x60000170b240>: taskID = 1, taskName = Launch Background Task for Coalescing, creationTime = 624 (elapsed = 1))
2026-12-30 14:04:47.111 Df CapybaraA[18832:d154] [com.apple.UIKit:BackgroundTask] Will invalidate assertion: <BKSProcessAssertion: 0x6000021060d0> for task identifier: 1
2026-12-30 14:04:47.220 A  CapybaraA[18832:d193] (RunningBoardServices) didChangeInheritances
## where the time went
+0s start
+146s simulator booted by prep.sh
+168s signed
+169s booted, home screen up
+188s installed
+542s launched
+609s watched 45s
+609s input tool ready
+731s steps done
+742s recording turned into GIF and contact sheet
+746s logs read, done
### prep.sh (background, from job start)
[+3s] AXe ready: v2.4.1
[+10s] Pillow ready
[+23s] simulator 223EC9CF-EABB-42DE-BEB3-C4F77EDC478F: booting
[+25s] frames.swift compiled
[+46s] fps.swift compiled
[+162s] simulator booted
[+162s] all ready
