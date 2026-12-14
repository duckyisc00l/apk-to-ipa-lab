SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.legendarychess (App)
simulator: iPhone SE 9D39DA08-3FFF-4766-BBDA-E978A907991C
[x86_64:Mach-O 64-bit executable x86_64] [arm64]
/tmp/simx/Payload/App.app/App (for architecture x86_64):	Mach-O 64-bit executable x86_64
/tmp/simx/Payload/App.app/App (for architecture arm64):	Mach-O 64-bit executable arm64
com.duckyisc00l.legendarychess: 7276
launched (try 1)
RESULT: still running after 20s
## first distinct errors (app output, then system log)
sim-applog.log:3: [com.apple.BoardServices:XPCErrors] [C:1] Alloc com.apple.frontboard.systemappservices
sim-applog.log:77: [com.apple.BoardServices:XPCErrors] [C:2] Alloc com.apple.backboard.hid-services.xpc
sim-applog.log:90: [com.apple.runtime-issues:UIKit App Config] `UIScene` lifecycle will soon be required. Failure to adopt will result in an assert in the future.
sim-applog.log:139: [com.apple.UIKit:EventBus] Event Timing Profile for Touch: not found, path="/System/Library/EventTimingProfiles/Sim.Touch.plist"
sim-applog.log:140: [com.apple.UIKit:EventBus] Event Timing Profile for Pencil: not found, path="/System/Library/EventTimingProfiles/Sim.Pencil.plist"
sim-applog.log:211: [com.apple.coreaudio:SpatialMgr] SpatializationManager.cpp:1459  Could not load preset file, invalid model/product name!
sim-applog.log:247: [com.apple.network:activity] <nw_activity 50:1 [1C55BC50-92A2-492B-9AA2-50186E1FB6FA] (global parent) (reporting strategy default) complete (reason failure)> complete with reason 3 (failure), duration 17121ms
sim-applog.log:248: [com.apple.network:activity] <nw_activity 50:2 [7FE93C7F-BC54-49AF-BED6-40921E85CF80] (reporting strategy default) complete (reason failure)> complete with reason 3 (failure), duration 17121ms
sim-applog.log:249: [com.apple.network:activity] Unsetting the global parent activity <nw_activity 50:1 [1C55BC50-92A2-492B-9AA2-50186E1FB6FA] (global parent) (reporting strategy default) complete (reason failure)>
## last lines of the app's output
2026-12-14 20:26:05.716 App[7276:26278] GameView: drawable 750x1334 px, view 375x667 pt
Unknown chunk: PSEM (length 8 at offset 0x3320)
Unknown chunk: PSYS (length 8 at offset 0x3330)
Unknown chunk: FEAT (length 72 at offset 0x7EF0)
VM: Initialized with 60 functions mapped
VM: Reset complete
VM: Reset complete
GL: Compiling default vertex shader
GL: Compiling default fragment shader
GL: Shader default succesfully linked!
GL: 3 Shaders Found
GL: Compiling __yy_sdf_shader
GL: Compiling __yy_sdf_shader vertex shader
GL: Compiling __yy_sdf_shader fragment shader
GL: Shader __yy_sdf_shader succesfully linked!
GL: Compiling __yy_sdf_effect_shader
GL: Compiling __yy_sdf_effect_shader vertex shader
GL: Compiling __yy_sdf_effect_shader fragment shader
GL: Shader __yy_sdf_effect_shader succesfully linked!
GL: Compiling __yy_sdf_blur_shader
GL: Compiling __yy_sdf_blur_shader vertex shader
GL: Compiling __yy_sdf_blur_shader fragment shader
GL: Shader __yy_sdf_blur_shader succesfully linked!
GL: Renderer initialized (2 texture pages)
Audio: miniaudio engine initialized
Runner: Executing global init script: gml_GlobalScript_scr_game_rules
Runner: Executing global init script: gml_GlobalScript_scr_seq_end
Runner: Room loaded: Starter (room 0) with 1 instances
IOSRunner: started, game size 100x100
GL: Created surface 0 with size (100x100)
Room changed: Starter (room 0) -> Splash (room 1)
GL: Resized Surface 0 Size (1080x2260)
Runner: Room loaded: Splash (room 1) with 2 instances
GL: Loaded TXTR page 1 (1024x1024)
Room changed: Splash (room 1) -> GamePortrait (room 2)
GL: Resized Surface 0 Size (1080x2160)
Runner: Room loaded: GamePortrait (room 2) with 69 instances
IOSRunner: frame 300 room GamePortrait
## app's system log (last lines, full in sim-applog.log)
2026-12-14 20:26:05.943 Df App[7276:66b3] [com.apple.coreaudio:auext]        AUOOPWorkgroups.mm:66    AUOOPWorkgroupManager: mutating workgroups.
2026-12-14 20:26:05.943 Df App[7276:66a6] [com.apple.coreaudio:aurioc]            AURemoteIO.cpp:1727  workgroup port 0xd107
2026-12-14 20:26:05.943 Df App[7276:6706] [com.apple.coreaudio:auext]        AUOOPWorkgroups.mm:30    AUOOPWorkgroupManager: AddRemoteIOWorkgroup called with token 29802498.
2026-12-14 20:26:05.944 Df App[7276:6706] [com.apple.coreaudio:auext]        AUOOPWorkgroups.mm:66    AUOOPWorkgroupManager: mutating workgroups.
2026-12-14 20:26:05.944 Df App[7276:66b8] [com.apple.coreaudio:aqme]              AQIONode.cpp:693   client <RemoteIOClient@0x102859200(@0x102859418); output; [7276]> is NOT Now Playing eligible
2026-12-14 20:26:05.944 Df App[7276:66b8] [com.apple.coreaudio:aqme]  MEDeviceStreamClient.cpp:245   AQME Default-InputOutput: client starting: <RemoteIOClient@0x102859200(@0x102859418); output; [7276]>; running count now 2
2026-12-14 20:26:05.947 Df App[7276:66a6] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.legendarychess-default  persistentID: 240EFFB6-7241-4E49-8A25-1439064C60E2
2026-12-14 20:26:05.948 Df App[7276:66a6] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x101911f80> (240EFFB6-7241-4E49-8A25-1439064C60E2)
2026-12-14 20:26:05.949 Df App[7276:66a6] [com.apple.UIKit:InterfaceStyle] Not push traits update to screen for new style 1, <UIWindowScene: 0x101911f80> (240EFFB6-7241-4E49-8A25-1439064C60E2)
2026-12-14 20:26:05.949 Df App[7276:66a6] [com.apple.UIKit:AppLifecycle] sceneOfRecord: sceneID: sceneID:com.duckyisc00l.legendarychess-default  persistentID: 240EFFB6-7241-4E49-8A25-1439064C60E2
2026-12-14 20:26:05.949 Df App[7276:66a6] [com.apple.UIKit:Application] Deactivation reason removed: 12; deactivation reasons: 4128 -> 32; animating application lifecycle event: 1
2026-12-14 20:26:05.949 Df App[7276:66a6] [com.apple.KeyboardArbiter:Client] Send setDeactivating: N (-DeactivationReason:SuspendedEventsOnly)
2026-12-14 20:26:05.950 Df App[7276:66a6] [com.apple.UIKit:Application] Deactivation reason removed: 5; deactivation reasons: 32 -> 0; animating application lifecycle event: 0
2026-12-14 20:26:05.950 Df App[7276:66a6] [com.apple.coreaudio:ddagg]        AggregateDevice.mm:1008  PrimarySessionActiveWithInputEnabled 0 -> 0
2026-12-14 20:26:05.954 Df App[7276:66a6] [com.apple.KeyboardArbiter:Client] startConnection
2026-12-14 20:26:05.954 Df App[7276:66a6] [com.apple.KeyboardArbiter:Client] handleKeyboardChange: set currentKeyboard:N (wasKeyboard:N)
2026-12-14 20:26:05.957 Df App[7276:66a6] [com.apple.UIKit:KeyboardArbiterClientLog] isWritingToolsHandlingKeyboardTracking:Y (WT ready:Y, Arbiter ready:Y)
2026-12-14 20:26:06.144 A  App[7276:66b3] (RunningBoardServices) didChangeInheritances
2026-12-14 20:26:20.530 Df App[7276:66b3] (libAudioDSP.dylib) cannot migrate AudioUnit assets for current process
2026-12-14 20:26:21.644 Df App[7276:66a6] [com.apple.app_launch_measurement:General] Bailing responsive launch check as reached maximum count
2026-12-14 20:26:21.645 Df App[7276:66a6] [com.apple.network:activity] <nw_activity 50:1 [1C55BC50-92A2-492B-9AA2-50186E1FB6FA] (global parent) (reporting strategy default) complete (reason failure)> complete with reason 3 (failure), duration 17121ms
2026-12-14 20:26:21.645 Df App[7276:66a6] [com.apple.network:activity] <nw_activity 50:2 [7FE93C7F-BC54-49AF-BED6-40921E85CF80] (reporting strategy default) complete (reason failure)> complete with reason 3 (failure), duration 17121ms
2026-12-14 20:26:21.645 Df App[7276:66a6] [com.apple.network:activity] Unsetting the global parent activity <nw_activity 50:1 [1C55BC50-92A2-492B-9AA2-50186E1FB6FA] (global parent) (reporting strategy default) complete (reason failure)>
2026-12-14 20:26:21.645 Df App[7276:66a6] [com.apple.network:activity] Unset the global parent activity
2026-12-14 20:26:21.645 Df App[7276:66a6] [com.apple.app_launch_measurement:General] Bailing responsive launch check as reached maximum count
## where the time went
+0s start
+283s simulator booted by prep.sh
+286s signed
+298s booted, home screen up
+317s installed
+320s launched
+349s watched 20s
+354s logs read, done
### prep.sh (background, from job start)
[+1s] AXe ready: v2.3.0
[+6s] Pillow ready
[+17s] frames.swift compiled
[+93s] simulator 9D39DA08-3FFF-4766-BBDA-E978A907991C: booting
[+285s] simulator booted
[+285s] all ready
