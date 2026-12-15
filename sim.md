SUMMARY: PASS. launched, still running, crash reports 0

app: lab.nomac.orange (IconApp)
simulator: iPhone 17 7A654C94-4A1D-4F23-8C91-662448C37039
Mach-O 64-bit executable arm64
lab.nomac.orange: 5594
launched (try 1)
RESULT: still running after 8s
## first distinct errors (app output, then system log)
sim-applog.log:3: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:79: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:87: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:127: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:128: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## last lines of the app's output
## app's system log (last lines, full in sim-applog.log)
2026-12-15 01:53:59.045 Df IconApp[5594:5c02] [com.apple.network:activity] Unset the global parent activity
2026-12-15 01:53:59.045 Df IconApp[5594:5c02] [com.apple.app_launch_measurement:ApplicationLaunch] alm_release_pageins_recording_assertion: releasing pageins recording assertion
2026-12-15 01:53:59.158 Df IconApp[5594:5c02] [com.apple.Accessibility:AXCommon] Read Per-App on Init: Smart invert = (null)
2026-12-15 01:53:59.274 Df IconApp[5594:5c02] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:lab.nomac.orange-default  persistentID: ADAF3D4C-24E5-4513-8DA8-7E297D40D8A6
2026-12-15 01:53:59.275 Df IconApp[5594:5c02] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x100dc08a0> (ADAF3D4C-24E5-4513-8DA8-7E297D40D8A6)
2026-12-15 01:53:59.290 Df IconApp[5594:5c12] [com.apple.BackBoard:EventDelivery] policyStatus:<BKSHIDEventDeliveryPolicyObserver: 0x101449020; token: com.apple.frontboard.systemappservices/FBSceneManager:sceneID%3Alab.nomac.orange-default; status: ancestor> was:none
2026-12-15 01:53:59.290 Df IconApp[5594:5c02] [com.apple.UIKit:KeyWindow] Scene target of keyboard event deferring environment did change: 1; scene: UIWindowScene: 0x100dc08a0; scene identity: com.apple.frontboard.systemappservices/FBSceneManager:sceneID%3Alab.nomac.orange-default
2026-12-15 01:53:59.291 Df IconApp[5594:5c02] [com.apple.UIKit:EventDeferring] [0x1015e0c40] Scene target of event deferring environments did update: scene: 0x100dc08a0; current systemShellManagesKeyboardFocus: 1; systemShellManagesKeyboardFocusForScene: 1; eligibleForRecordRemoval: 1;
2026-12-15 01:53:59.291 Df IconApp[5594:5c02] [com.apple.UIKit:KeyWindow] Scene became target of keyboard event deferring environment: UIWindowScene: 0x100dc08a0; scene identity: com.apple.frontboard.systemappservices/FBSceneManager:sceneID%3Alab.nomac.orange-default
2026-12-15 01:53:59.291 Df IconApp[5594:5c02] [com.apple.UIKit:KeyWindow] Stack[KeyWindow] 0x10165d650: Migrate scenes from LastOneWins -> SystemShellManaged
2026-12-15 01:53:59.291 Df IconApp[5594:5c02] [com.apple.UIKit:KeyWindow] Setting default evaluation strategy for UIUserInterfaceIdiomPhone to SystemShellManaged
2026-12-15 01:53:59.320 Df IconApp[5594:5c02] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:lab.nomac.orange-default  persistentID: ADAF3D4C-24E5-4513-8DA8-7E297D40D8A6
2026-12-15 01:53:59.326 Df IconApp[5594:5c02] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:lab.nomac.orange-default  persistentID: ADAF3D4C-24E5-4513-8DA8-7E297D40D8A6
2026-12-15 01:53:59.346 A  IconApp[5594:5c12] (RunningBoardServices) didChangeInheritances
2026-12-15 01:53:59.399 Df IconApp[5594:5c02] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:lab.nomac.orange-default  persistentID: ADAF3D4C-24E5-4513-8DA8-7E297D40D8A6
2026-12-15 01:53:59.404 Df IconApp[5594:5c02] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x100dc08a0> (ADAF3D4C-24E5-4513-8DA8-7E297D40D8A6)
2026-12-15 01:53:59.404 Df IconApp[5594:5c02] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:lab.nomac.orange-default  persistentID: ADAF3D4C-24E5-4513-8DA8-7E297D40D8A6
2026-12-15 01:53:59.404 Df IconApp[5594:5c02] [com.apple.UIKit:Application] Deactivation reason removed: 12; deactivation reasons: 4128 -> 32; animating application lifecycle event: 1
2026-12-15 01:53:59.404 Df IconApp[5594:5c02] [com.apple.KeyboardArbiter:Client] Send setDeactivating: N (-DeactivationReason:SuspendedEventsOnly)
2026-12-15 01:53:59.404 Df IconApp[5594:5c02] [com.apple.UIKit:Application] Deactivation reason removed: 5; deactivation reasons: 32 -> 0; animating application lifecycle event: 0
2026-12-15 01:53:59.415 Df IconApp[5594:5c12] [com.apple.UIKit:BackgroundTask] Ending background task with UIBackgroundTaskIdentifier: 2
2026-12-15 01:53:59.425 Df IconApp[5594:5c12] [com.apple.UIKit:BackgroundTask] Ending task with identifier 2 and description: <_UIBackgroundTaskInfo: 0x10144d540>: taskID = 2, taskName = Persistent SceneSession Map Update, creationTime = 451 (elapsed = 1), _expireHandler: <__NSGlobalBlock__: 0x1e78c84e8>
2026-12-15 01:53:59.425 Df IconApp[5594:5c12] [com.apple.UIKit:BackgroundTask] Decrementing reference count for assertion <BKSProcessAssertion: 0x100dc8e10> (used by background task with identifier 2: <_UIBackgroundTaskInfo: 0x10144d540>: taskID = 2, taskName = Persistent SceneSession Map Update, creationTime = 451 (elapsed = 1))
2026-12-15 01:53:59.425 Df IconApp[5594:5c12] [com.apple.UIKit:BackgroundTask] Will invalidate assertion: <BKSProcessAssertion: 0x100dc8e10> for task identifier: 2
2026-12-15 01:53:59.789 A  IconApp[5594:5c12] (RunningBoardServices) didChangeInheritances
## where the time went
+0s start
+0s simulator booted by prep.sh
+22s signed
+22s booted, home screen up
+85s installed
+92s launched
+124s watched 8s
+147s logs read, done
### prep.sh (background, from job start)
[+4s] AXe ready: v2.3.0
[+7s] simulator 7A654C94-4A1D-4F23-8C91-662448C37039: booting
[+124s] Pillow ready
[+246s] simulator booted
[+256s] frames.swift compiled
[+256s] all ready
