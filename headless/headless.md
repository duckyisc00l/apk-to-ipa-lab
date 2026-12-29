SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: 4 in  2289x1170, 64 or more colours on screen

## Missing Android features hit

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.01 ms, 5 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.koreader.launcher.fdroid density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/MainActivity: loading libluajit-launcher
I/MainActivity: loading libluajit
I/Assets: loading koreader-monolibtic
I/DeviceInfo: MANUFACTURER: apple
BRAND       : apple
MODEL       : iphone
DEVICE      : iphone
PRODUCT     : iphone
HARDWARE    : apple
I/Lights: Using Generic driver
V/Surface: Using Native Content implementation
V/MainActivity: native orientation: landscape
V/EventReceiver: Filtering 3 events: 
android.intent.action.ACTION_POWER_CONNECTED
android.intent.action.ACTION_POWER_DISCONNECTED
android.intent.action.DOWNLOAD_COMPLETE

V/Timeout: onResume: updating system timeout: 0
V/Timeout: onResume
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
V/Surface: surface changed {
  width:  2289
  height: 1170
  format: RGBA_8888
}
I/Assets: New install
V/Assets: Uncompressing module/koreader.7z
I/Assets: update installed in 808 milliseconds
I/MainActivity: New intent: Intent { act=android.intent.action.MAIN cmp=org.koreader.launcher.fdroid/org.koreader.launcher.MainActivity }.action
```
