SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.labcheckxapk (LabCheckXAPK)
simulator: iPhone SE 8D5449CF-92D0-4211-A0C8-55CFF17BD35E
Mach-O 64-bit executable x86_64
com.duckyisc00l.labcheckxapk: 12619
launched (try 1)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-applog.log:33: [com.apple.os_debug_log:] assertion failed: 24G830 22F77: libxpc.dylib + 65538 [E086BB89-6564-32D7-BC95-9DEFC1A6777D]: 0x7d
sim-applog.log:117: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:118: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
## last lines of the app's output
2026-12-08 18:24:25.816 LabCheckXAPK[12619:41804] droid: start lab.droid.check density 2.0 screen 750x1294
## app's system log (last lines, full in sim-applog.log)
2026-12-08 18:24:26.245 Df LabCheckXAPK[12619:a34c] [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
2026-12-08 18:24:26.245 Df LabCheckXAPK[12619:a34c] [com.apple.UIKit:UpdateScheduler] Target list changed: <CADisplay:LCD PurpleMain>
2026-12-08 18:24:26.246 Df LabCheckXAPK[12619:a34c] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.labcheckxapk-default  persistentID: 2DF67CDA-A955-4151-B80B-2E593A3F9AD2
2026-12-08 18:24:26.249 A  LabCheckXAPK[12619:a34c] (CoreFoundation) Updating Key-Value Observers Of Preferences
2026-12-08 18:24:26.273 Df LabCheckXAPK[12619:a34c] [com.apple.UIKit:EventDeferring] [0x600002907100] Scene target of event deferring environments did update: scene: 0x112b0a650; current systemShellManagesKeyboardFocus: 1; systemShellManagesKeyboardFocusForScene: 1; eligibleForRecordRemoval: 1;
2026-12-08 18:24:26.273 Df LabCheckXAPK[12619:a34c] [com.apple.UIKit:KeyWindow] Scene became target of keyboard event deferring environment: UIWindowScene: 0x112b0a650; scene identity: com.apple.frontboard.systemappservices/FBSceneManager:sceneID%3Acom.duckyisc00l.labcheckxapk-default
2026-12-08 18:24:26.293 Df LabCheckXAPK[12619:a34c] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x112b0a650> (2DF67CDA-A955-4151-B80B-2E593A3F9AD2)
2026-12-08 18:24:26.294 Df LabCheckXAPK[12619:a34c] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.labcheckxapk-default  persistentID: 2DF67CDA-A955-4151-B80B-2E593A3F9AD2
2026-12-08 18:24:26.294 Df LabCheckXAPK[12619:a34c] [com.apple.UIKit:Application] Deactivation reason removed: 12; deactivation reasons: 4128 -> 32; animating application lifecycle event: 1
2026-12-08 18:24:26.294 Df LabCheckXAPK[12619:a34c] [com.apple.KeyboardArbiter:Client] Send setDeactivating: N (-DeactivationReason:SuspendedEventsOnly)
2026-12-08 18:24:26.294 Df LabCheckXAPK[12619:a34c] [com.apple.UIKit:Application] Deactivation reason removed: 5; deactivation reasons: 32 -> 0; animating application lifecycle event: 0
2026-12-08 18:24:26.302 Df LabCheckXAPK[12619:a34c] [com.apple.KeyboardArbiter:Client] startConnection
2026-12-08 18:24:26.302 Df LabCheckXAPK[12619:a34c] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.labcheckxapk-default  persistentID: 2DF67CDA-A955-4151-B80B-2E593A3F9AD2
2026-12-08 18:24:26.304 Df LabCheckXAPK[12619:a34c] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.labcheckxapk-default  persistentID: 2DF67CDA-A955-4151-B80B-2E593A3F9AD2
2026-12-08 18:24:26.306 Df LabCheckXAPK[12619:a34c] [com.apple.KeyboardArbiter:Client] handleKeyboardChange: set currentKeyboard:N (wasKeyboard:N)
2026-12-08 18:24:26.306 Df LabCheckXAPK[12619:a34c] [com.apple.UIKit:KeyboardSceneDelegate] forceReloadInputViews
2026-12-08 18:24:26.306 Df LabCheckXAPK[12619:a34c] [com.apple.UIKit:KeyboardSceneDelegate] Reloading input views for: <(null): 0x0; > force: 1
2026-12-08 18:24:26.307 Df LabCheckXAPK[12619:a34c] [com.apple.UIKit:KeyboardArbiterClientLog] isWritingToolsHandlingKeyboardTracking:Y (WT ready:Y, Arbiter ready:Y)
2026-12-08 18:24:26.334 A  LabCheckXAPK[12619:a371] (RunningBoardServices) didChangeInheritances
2026-12-08 18:24:26.346 Df LabCheckXAPK[12619:a34c] [com.apple.network:activity] <nw_activity 50:1 [C59EFA9D-0548-43F9-9990-E7971542F395] (global parent) (reporting strategy default) complete (reason success)> complete with reason 2 (success), duration 2518ms
2026-12-08 18:24:26.346 Df LabCheckXAPK[12619:a34c] [com.apple.network:activity] <nw_activity 50:2 [1DF9DD61-34A5-46DD-8ACC-900A6858E3C3] (reporting strategy default) complete (reason success)> complete with reason 2 (success), duration 2518ms
2026-12-08 18:24:26.346 Df LabCheckXAPK[12619:a34c] [com.apple.network:activity] Unsetting the global parent activity <nw_activity 50:1 [C59EFA9D-0548-43F9-9990-E7971542F395] (global parent) (reporting strategy default) complete (reason success)>
2026-12-08 18:24:26.346 Df LabCheckXAPK[12619:a34c] [com.apple.network:activity] Unset the global parent activity
2026-12-08 18:24:26.501 A  LabCheckXAPK[12619:a367] (RunningBoardServices) didChangeInheritances
2026-12-08 18:24:26.613 A  LabCheckXAPK[12619:a367] (RunningBoardServices) didChangeInheritances
## where the time went
+0s start
+91s signed
+428s booted, home screen up
+472s installed
+482s launched
+551s watched 30s
+564s logs read, done
### prep.sh (background, from job start)
[+0s] no background boot (SIM_PREP_BOOT unset: run.sh boots it after the build)
[+3s] AXe ready: v2.2.0-dirty
[+12s] Pillow ready
[+69s] frames.swift compiled
[+69s] all ready
