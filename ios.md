data file: pcgame/primaryincident/data.win (700K)
fix_vm: negative array index throws instead of crashing (2 places); variable_clone copies deeply
fix_pc_builtins: added built-ins, font_get_info glyph data, buffer u64
patch_engine: CMakeLists.txt patched, 8 GLES checks extended to PLATFORM_IOS
engine build (device) exit 0
build-device/libbutterscotch_box2d.a
build-device/libbutterscotch.a
build-device/libbzip2.a
build-device/libsha1.a
engine build (sim) exit 0
build-sim/libbutterscotch_box2d.a
build-sim/libbutterscotch.a
build-sim/libbzip2.a
build-sim/libsha1.a
game window in the data file: 640 x 480
orientation: landscape (manifest: none)
link (device) exit 0
touch layout: ci/pc/touch/primaryincident.json
link (sim) exit 0
touch layout: ci/pc/touch/primaryincident.json
-rw-r--r--  1 runner  staff  1512429 Nov 30 21:02 out/primaryincident-unsigned.ipa
app-device/Payload/App.app/App: Mach-O 64-bit executable arm64
app-sim/Payload/App.app/App:    Mach-O 64-bit executable x86_64
# axe: v1.6.0
# Primary Incident RPG (PC GameMaker game -> route-pc -> route-gamemaker, Butterscotch) with the touch overlay (ci/touch,
# layout ci/pc/touch/primaryincident.json). TOUCH ONLY: no AXe key presses. tapov / joy find the on-screen controls
# by name through the overlay's "TC: control" log lines (ci/sim/ov.py).
tap 50% 50%
wait 2
tap 50% 50%
wait 6
shot 0-boot-menu
holdov Space 0.4
wait 3
shot 1-after-space
holdov OK 0.4
wait 1
holdov OK 0.4
wait 2
shot 2-in-game
joy Joystick right 1.5
joy Joystick down 1.5
wait 1
shot 3-after-move
holdov Menu 0.4
wait 2
shot 4-menu-open
holdov Back 0.4
wait 2
shot 5-menu-closed
sim exit 0
