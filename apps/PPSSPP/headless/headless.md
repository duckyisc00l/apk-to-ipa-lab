SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: 149 in NativeSurfaceView 1170x2289, 64 or more colours on screen

## Missing Android features hit
- android.view.Window.isStatusBarContrastEnforced()
- android.view.Window.isNavigationBarContrastEnforced()
- android.view.View.requestUnbufferedDispatch()

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 7 views measured
- one-view relayout: 0.02 ms, 7 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.ppsspp.ppsspp density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/PpssppActivity: Activity #1 created
I/PpssppActivity: onCreate begin
I/PpssppActivity: Sensors (accelerometer:gyro): 1:1
I/TextRenderer: initializing TextDrawerAndroid java side
I/PpssppActivity: Ext storage: mounted /tmp/wide/PPSSPP/out/headless/data/external
I/PpssppActivity: Ext files dir: /tmp/wide/PPSSPP/out/headless/data/external/files
W/PPSSPPUriGrants: Don't have the user's config, not touching our URI grants.
I/PpssppActivity: SD card found: /
I/PpssppActivity: SD card: /
I/PpssppActivity: Changing requested rotation to 0 ('0') (Initialize)
I/PpssppActivity: Rotation already set.
I/PpssppActivity: Taking audio focus
droid-missing: android.view.Window.isStatusBarContrastEnforced()
droid-missing: android.view.Window.isNavigationBarContrastEnforced()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/PpssppActivity: onCreate end
I/PpssppActivity: onStart begin
I/PpssppActivity: Displays:
#0 "iPhone" 1170x2289 60.00Hz type=? flags=0x3 product=none: ours

I/PpssppActivity: Activity #1: not starting the render loop yet, no surface
I/PpssppActivity: onStart end
I/PpssppActivity: onResume begin
I/PpssppActivity: Rotation already set.
I/PpssppActivity: onResume end
droid-missing: android.view.View.requestUnbufferedDispatch()
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
I/PpssppActivity: onWindowFocusChanged
droid: SurfaceView surface held 2003 ms for the app's threads
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
D/PPSSPPSurfaceManager: Surface created. pixelWidth=1170, pixelHeight=2289 holder: android.view.SurfaceView$3@415b0b49 60.0Hz
D/PPSSPPSurfaceManager: Setting auto surface size (not fixed)
V/PPSSPPSurfaceManager: surfaceChanged: isCreating:true holder: android.view.SurfaceView$3@415b0b49
I/PPSSPPSurfaceManager: Surface changed. Resolution: 0x0 Format: 1
I/PpssppActivity: notifySurface: got surface, starting thread.
I/PpssppActivity: Activity #1: starting the render loop
I/PpssppActivity: applyFramerate
I/PpssppActivity: Setting desired framerate to 60.0 Hz method=1
V/PPSSPPSurfaceManager: surfaceChanged: isCreating:true holder: android.view.SurfaceView$3@415b0b49
I/PPSSPPSurfaceManager: Surface changed. Resolution: 1170x2289 Format: 1
I/PpssppActivity: notifySurface: got surface, starting thread.
I/PpssppActivity: Activity #1: render loop already running, surface changed in place
I/TextRenderer: Successfully loaded typeface from Roboto_Condensed-Regular.ttf
D/ProfileInstaller: Installing profile for org.ppsspp.ppsspp
```
