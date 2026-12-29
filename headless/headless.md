SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 30 views measured
- one-view relayout: 0.08 ms, 7 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.sourceforge.opencamera density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/res/raw/mybeep.ogg
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/res/raw/mybeep_hi.ogg
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
av: camera 0 opened (test pattern)
camera: camera 0 (test pattern) opened (old camera API)
av: video writer /tmp/probe.mp4 30 fps, turned 0
camera: preview 1440x1080 on screen
av: surface 0 shows 1440x1080
camera: preview 1440x1080 on screen
camera: preview 1440x1080 on screen
av: surface 0 showed 1 frames
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget net_sourceforge_opencamera_MyWidgetProviderTakePhoto-small drawn 510x510 px, 1 place(s) to tap, in 54 ms
droid: widget net_sourceforge_opencamera_MyWidgetProviderTakePhoto-medium drawn 1092x510 px, 1 place(s) to tap, in 17 ms
droid: widget net_sourceforge_opencamera_MyWidgetProviderTakePhoto-large drawn 1092x1146 px, 1 place(s) to tap, in 38 ms
av: surface 0 showed 30 frames
D/ProfileInstaller: Installing profile for net.sourceforge.opencamera
```
