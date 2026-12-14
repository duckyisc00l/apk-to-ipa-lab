SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.liko12 (love)
simulator: iPhone SE 9D39DA08-3FFF-4766-BBDA-E978A907991C
[x86_64:Mach-O 64-bit executable x86_64] [arm64]
/tmp/simx/Payload/love.app/love (for architecture x86_64):	Mach-O 64-bit executable x86_64
/tmp/simx/Payload/love.app/love (for architecture arm64):	Mach-O 64-bit executable arm64
/Users/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/ci/sim/run.sh: line 14:  6454 Alarm clock: 14         perl -e 'alarm shift; exec @ARGV or exit 127' "$s" "$@"
launch refused (try 1)
com.duckyisc00l.liko12: 20082
launched (try 2)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-applog.log:8: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:75: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:89: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:111: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:112: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:200: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1459  Could not load preset file, invalid model/product name!
sim-applog.log:248: [com.apple.locationd.Legacy:Generic_deprecated] could not read user kCFPreferencesCurrentUser uid/gid
sim-applog.log:250: [com.apple.locationd.Core:Core] {"msg":"file does not exist... clearing", "file":/Library/Developer/CoreSimulator/Volumes/iOS_23C54/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.2.simruntime/Contents/Resources/RuntimeRoot/private/var/Managed Preferences/kCFPreferencesCurrentUser/com.apple.CoreMotion.plist, "error":Error Domain=NSCocoaErrorDomain Code=260 "The file “com.apple.CoreMotion.
sim-applog.log:359: [com.apple.coreaudio:AUSpatialMixerV2] [0x102015000|UpdateAlignmentDelayLines] Could not find active HRTF in cache. Alignment delay remains unchanged.
sim-applog.log:363: [com.apple.xpc:connection] [0x10162e420] failed to do a bootstrap look-up: xpc_error=[3: No such process]
sim-applog.log:364: [com.apple.xpc:connection] [0x10162e420] invalidated after a failed init
sim-applog.log:518: [com.apple.BoardServices:XPCErrors] [C:3] Alloc com.apple.inputservice.input-ui-host
## last lines of the app's output
## app's system log (last lines, full in sim-applog.log)
    UIKeyboardCenterEndUserInfoKey = "NSPoint: {187.5, 537}";
    UIKeyboardFrameBeginUserInfoKey = "NSRect: {{0, 667}, {375, 0}}";
    UIKeyboardFrameEndUserInfoKey = "NSRect: {{0, 407}, {375, 260}}";
    UIKeyboardIsLocalUserInfoKey = 1;
} (null)
2026-12-14 19:57:04.100 Df love[20082:e480] [com.apple.KeyboardArbiter:Client] RX keyboardArbiterClientHandle:Y
2026-12-14 19:57:04.101 Df love[20082:e480] [com.apple.KeyboardArbiter:Client] RX keyboardArbiterClientHandle:Y
2026-12-14 19:57:04.336 A  love[20082:e48c] (RunningBoardServices) didChangeInheritances
2026-12-14 19:57:04.492 Df love[20082:e480] [com.apple.KeyboardArbiter:Client] TX setWindowContextID:2475032786 windowState:Enabled level:5.0
    focusContext:<contextID:2327546445 sceneID:com.duckyisc00l.liko12-default>
2026-12-14 19:57:04.495 Df love[20082:e480] [com.apple.TextInputUI:KeyboardTrackingCoordinator] Posted notification didShow with {
    UIKeyboardAnimationCurveUserInfoKey = 7;
    UIKeyboardAnimationDurationUserInfoKey = "0.3833";
    UIKeyboardBoundsUserInfoKey = "NSRect: {{0, 0}, {375, 260}}";
    UIKeyboardCenterBeginUserInfoKey = "NSPoint: {187.5, 667}";
    UIKeyboardCenterEndUserInfoKey = "NSPoint: {187.5, 537}";
    UIKeyboardFrameBeginUserInfoKey = "NSRect: {{0, 667}, {375, 0}}";
    UIKeyboardFrameEndUserInfoKey = "NSRect: {{0, 407}, {375, 260}}";
    UIKeyboardIsLocalUserInfoKey = 1;
} (null)
2026-12-14 19:57:14.500 Df love[20082:e480] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.liko12-default  persistentID: 08B2F015-93B1-48B6-A232-AA99D661F25C
2026-12-14 19:57:37.377 E  love[20082:e4a0] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 19:57:40.172 E  love[20082:e4a0] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
2026-12-14 19:57:58.206 Df love[20082:e485] (libAudioDSP.dylib) cannot migrate AudioUnit assets for current process
2026-12-14 19:58:15.743 E  love[20082:e4a0] [com.apple.coreaudio:AMCP]          HALC_ProxyIOContext.cpp:1623  HALC_ProxyIOContext::IOWorkLoop: skipping cycle due to overload
## where the time went
+0s start
+222s simulator booted by prep.sh
+243s signed
+244s booted, home screen up
+278s installed
+576s launched
+673s watched 30s
+682s logs read, done
### prep.sh (background, from job start)
[+2s] AXe ready: v2.3.0
[+9s] Pillow ready
[+21s] frames.swift compiled
[+109s] simulator 9D39DA08-3FFF-4766-BBDA-E978A907991C: booting
[+226s] simulator booted
[+226s] all ready
