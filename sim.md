SUMMARY: PASS. launched, still running, crash reports 0

app: com.duckyisc00l.rota (Game)
simulator: iPhone 17 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE
Mach-O 64-bit executable x86_64
com.duckyisc00l.rota: 3582
launched (try 1)
RESULT: still running after 40s
## first distinct errors (app output, then system log)
sim-console.log:12: failed to make complete framebuffer object 8cd6
sim-console.log:13: Failed to create frame buffer!
## last lines of the app's output
2026-12-22 09:21:56.288 Game[3582:17888] lab: offline (airplane mode): no network for this app
*********** main.m
running app main
2026-12-22 09:21:57.990 Game[3582:17888] Warning: Unable to create restoration in progress marker file
Path: /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Bundle/Application/64004273-A50E-4D2E-9EBD-EDEBB4F175D4/Game.app
godot_iphone /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Bundle/Application/64004273-A50E-4D2E-9EBD-EDEBB4F175D4/Game.app/Game
cwd /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Bundle/Application/64004273-A50E-4D2E-9EBD-EDEBB4F175D4/Game.app
os created
setting data dir to /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/C0846100-D516-419E-B5E4-61582C2E3BC0/Documents from /Users/runner/Library/Developer/CoreSimulator/Devices/2842ADE0-EA39-4B18-B79F-3874B9EB5ECE/data/Containers/Data/Application/C0846100-D516-419E-B5E4-61582C2E3BC0/Documents
setup 0
2026-12-22 09:21:58.725 Game[3582:17888] Setting up an OpenGL ES 3.0 context. Based on Project Settings "rendering/quality/driver/driver_name"
2026-12-22 09:21:58.736 Game[3582:17888] failed to make complete framebuffer object 8cd6
2026-12-22 09:21:58.737 Game[3582:17888] Failed to create frame buffer!
******** setting up keyboard input view
******** adding observer for keyboard show/hide
start animation!
## app's system log (last lines, full in sim-applog.log)
## where the time went
+0s start
+218s simulator booted by prep.sh
+220s signed
+234s booted, home screen up
+281s installed
+285s launched
+363s watched 40s
+391s logs read, done
### prep.sh (background, from job start)
[+3s] AXe ready: v2.3.0
[+13s] Pillow ready
[+30s] frames.swift compiled
[+32s] simulator 2842ADE0-EA39-4B18-B79F-3874B9EB5ECE: booting
[+226s] simulator booted
[+226s] all ready
