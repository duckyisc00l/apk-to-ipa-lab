SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.liko12 (love)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
[x86_64:Mach-O 64-bit executable x86_64] [arm64]
/tmp/simx/Payload/love.app/love (for architecture x86_64):	Mach-O 64-bit executable x86_64
/tmp/simx/Payload/love.app/love (for architecture arm64):	Mach-O 64-bit executable arm64
com.duckyisc00l.liko12: 4608
launched (try 1)
RESULT: still running after 30s
## first distinct errors (app output, then system log)
sim-applog.log:13: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:79: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:87: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:121: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:122: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:216: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1461  Could not load preset file, invalid model/product name!
sim-applog.log:261: [com.apple.locationd.Core:Core] {"msg":"file does not exist... clearing", "file":/Library/Developer/CoreSimulator/Volumes/iOS_23F77/Library/Developer/CoreSimulator/Profiles/Runtimes/iOS 26.5.simruntime/Contents/Resources/RuntimeRoot/private/var/Managed Preferences/kCFPreferencesCurrentUser/com.apple.CoreMotion.plist, "error":Error Domain=NSCocoaErrorDomain Code=260 "The file “com.apple.CoreMotion.
sim-applog.log:370: [com.apple.coreaudio:AUSpatialMixerV2] [0x10204e300|UpdateAlignmentDelayLines] Could not find active HRTF in cache. Alignment delay remains unchanged.
sim-applog.log:374: [com.apple.xpc:connection] [0x1021512c0] failed to do a bootstrap look-up: xpc_error=[3: No such process]   [x2 similar]
sim-applog.log:375: [com.apple.xpc:connection] [0x1021512c0] invalidated after a failed init   [x2 similar]
sim-applog.log:535: [com.apple.BoardServices:XPCErrors] [C:3] Alloc com.apple.inputservice.input-ui-host
sim-applog.log:578: (CoreHaptics)        CHHapticPattern.mm:487   +[CHHapticPattern patternForKey:error:]: Failed to read pattern library data: Error Domain=NSCocoaErrorDomain Code=260 "The file “hapticpatternlibrary.plist” couldn’t be opened because there is no such file." UserInfo={NSFilePath=/Library/Audio/Tunings/Generic/Haptics/Library/hapticpatternlibrary.plist, NSURL=file:///Library/Audio/Tunings/Generic/Hapti   [x8 similar]
sim-applog.log:579: [com.apple.UIKit:UIKBFeedbackGenerator] <_UIKBFeedbackGenerator: 0x1023946c0>: Error creating CHHapticPattern: Error Domain=NSCocoaErrorDomain Code=260 "The file “hapticpatternlibrary.plist” couldn’t be opened because there is no such file." UserInfo={NSFilePath=/Library/Audio/Tunings/Generic/Haptics/Library/hapticpatternlibrary.plist, NSURL=file:///Library/Audio/Tunings/Generic/Haptics/Library/ha   [x8 similar]
sim-applog.log:594: [com.apple.coremedia:] -AVSystemController- +[AVSystemController sharedInstance]: Failed to allocate AVSystemController, numberOfAttempts=1   [x3 similar]
## last lines of the app's output
2026-12-22 07:51:54.971 love[4608:20102] lab: offline (airplane mode): no network for this app
2026-12-22 07:51:56.012 love[4608:20102] You need UIApplicationSupportsIndirectInputEvents in your Info.plist for mouse support
Layout [1]: 0x0 -> 0x2FFF
Layout [2]: 0x3000 -> 0x5FFF
Layout [3]: 0x6000 -> 0x15FFF
Joystick Connected ! Gamepad: true, ID: 1, GUID: 0500a5d0ac05000001000000cf076d01, Name: Gamepad
------------------------------
- libcurl is not available
- luasec is not available
- https is not available
------------------------------
2026-12-22 07:51:56.668 love[4608:20102] Unbalanced calls to begin/end appearance transitions for <SDL_uikitviewcontroller: 0x10214c500>.
2026-12-22 07:51:56.669 love[4608:20102] Unbalanced calls to begin/end appearance transitions for <SDL_uikitviewcontroller: 0x10214c500>.
Creating LIKO-12_Source.love
## app's system log (last lines, full in sim-applog.log)
2026-12-22 07:52:58.205 Df love[4608:4e86] [com.apple.TextInputUI:KeyboardTrackingCoordinator] Posted notification willShow with {
    UIKeyboardAnimationCurveUserInfoKey = 7;
    UIKeyboardAnimationDurationUserInfoKey = "0.3833";
    UIKeyboardBoundsUserInfoKey = "NSRect: {{0, 0}, {402, 336}}";
    UIKeyboardCenterBeginUserInfoKey = "NSPoint: {201, 874}";
    UIKeyboardCenterEndUserInfoKey = "NSPoint: {201, 706}";
    UIKeyboardFrameBeginUserInfoKey = "NSRect: {{0, 874}, {402, 0}}";
    UIKeyboardFrameEndUserInfoKey = "NSRect: {{0, 538}, {402, 336}}";
    UIKeyboardIsLocalUserInfoKey = 1;
} (null)
2026-12-22 07:52:58.427 Df love[4608:4e86] [com.apple.KeyboardArbiter:Client] RX keyboardArbiterClientHandle:Y
2026-12-22 07:52:58.428 Df love[4608:4e86] [com.apple.KeyboardArbiter:Client] RX keyboardArbiterClientHandle:Y
2026-12-22 07:52:58.816 Df love[4608:4e86] [com.apple.KeyboardArbiter:Client] TX setWindowContextID:274653931 windowState:Enabled level:5.0
    focusContext:<contextID:3092230385 sceneID:com.duckyisc00l.liko12-default>
2026-12-22 07:52:58.823 Df love[4608:4e86] [com.apple.TextInputUI:KeyboardTrackingCoordinator] Posted notification didShow with {
    UIKeyboardAnimationCurveUserInfoKey = 7;
    UIKeyboardAnimationDurationUserInfoKey = "0.3833";
    UIKeyboardBoundsUserInfoKey = "NSRect: {{0, 0}, {402, 336}}";
    UIKeyboardCenterBeginUserInfoKey = "NSPoint: {201, 874}";
    UIKeyboardCenterEndUserInfoKey = "NSPoint: {201, 706}";
    UIKeyboardFrameBeginUserInfoKey = "NSRect: {{0, 874}, {402, 0}}";
    UIKeyboardFrameEndUserInfoKey = "NSRect: {{0, 538}, {402, 336}}";
    UIKeyboardIsLocalUserInfoKey = 1;
} (null)
2026-12-22 07:52:59.141 A  love[4608:6719] (RunningBoardServices) didChangeInheritances
## where the time went
+0s start
+230s simulator booted by prep.sh
+234s signed
+244s booted, home screen up
+259s installed
+266s launched
+309s watched 30s
+337s logs read, done
### prep.sh (background, from job start)
[+2s] AXe ready: v2.3.0
[+5s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+57s] Pillow ready
[+139s] frames.swift compiled
[+232s] simulator booted
[+233s] all ready
