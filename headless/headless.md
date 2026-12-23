SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 15000` -> ok
- `shot 01-later` -> saved 01-later.png
- `tapxy 50% 50%` -> ok
- `wait 5000` -> ok
- `shot 02-after-tap` -> saved 02-after-tap.png
- `wait 10000` -> ok
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: 1501 in SDLSurface 1170x2289, 64 or more colours on screen

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.love2d.android density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/GameActivity: started
D/GameActivity: new gamePath: 
V/SDL: Device: iphone
V/SDL: Model: iPhone
V/SDL: onCreate()
V/SDL: onStart()
V/SDL: onResume()
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
V/SDL: onConfigurationChanged()
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
V/SDL: surfaceCreated()
V/SDL: surfaceChanged()
V/SDL: Window size: 2289x1170
V/SDL: Device size: 2289x1170
V/SDL: Running main function SDL_main from library liblove.so
D/GameActivity: called getGamePath(), game path = 
D/GameActivity: fallback to lovegame folder
D/GameActivity: lovegame directory: 
V/SDL: onWindowFocusChanged(): true
V/SDL: setOrientation() requestedOrientation=10 width=800 height=600 resizable=true hint=
V/SDL: surfaceChanged()
V/SDL: Window size: 1170x2289
V/SDL: Device size: 1170x2289
V/SDL: onConfigurationChanged()
V/SDL: setOrientation() requestedOrientation=10 width=800 height=600 resizable=true hint=
```
