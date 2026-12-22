SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 3 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- intent com.android.camera.action.REVIEW content://media/external/images/media

## Exploring (taps on the app's screens)
- tap 'Take Photo' -> opened a dialog
- tap 'Switch to video mode' -> the screen changed
- tap 'Switch to photo mode' -> the screen changed
- tap 'Gallery' -> nothing changed
- tap 'Settings' -> the screen changed
- tap 'Popup settings' -> nothing changed
- tap 'Timer' -> opened a dialog
- tap 'Off' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 30 views measured
- one-view relayout: 0.07 ms, 7 views measured

## Speed on the bench (taps)
- tap response: median 5.3 ms, worst 17.1 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.sourceforge.opencamera density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
audio: player /tmp/wide/OpenCamera/out/work/bundle/res/raw/mybeep.ogg
audio: player /tmp/wide/OpenCamera/out/work/bundle/res/raw/mybeep_hi.ogg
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
droid: widget net_sourceforge_opencamera_MyWidgetProviderTakePhoto-small drawn 510x510 px, 1 place(s) to tap, in 51 ms
droid: widget net_sourceforge_opencamera_MyWidgetProviderTakePhoto-medium drawn 1092x510 px, 1 place(s) to tap, in 20 ms
droid: widget net_sourceforge_opencamera_MyWidgetProviderTakePhoto-large drawn 1092x1146 px, 1 place(s) to tap, in 39 ms
av: surface 0 showed 30 frames
D/ProfileInstaller: Installing profile for net.sourceforge.opencamera
camera: preview 1440x1080 on screen
camera: preview 1440x1080 on screen
av: camera 0 opened (test pattern)
camera: camera 0 (test pattern) opened (old camera API)
camera: preview 1920x1080 on screen
av: surface 0 shows 1920x1080
camera: preview 1920x1080 on screen
camera: preview 1920x1080 on screen
camera: preview 1920x1080 on screen
camera: preview 1920x1080 on screen
av: camera 0 opened (test pattern)
camera: camera 0 (test pattern) opened (old camera API)
camera: preview 1440x1080 on screen
av: surface 0 shows 1440x1080
camera: preview 1440x1080 on screen
camera: preview 1440x1080 on screen
droid-missing: intent com.android.camera.action.REVIEW content://media/external/images/media
```
