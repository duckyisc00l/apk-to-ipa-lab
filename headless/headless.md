SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 42000` -> ok
- `shot 0-menu` -> saved 0-menu.png
- `tapxy 50% 44%` -> ok
- `wait 5000` -> ok
- `shot 1-after-play` -> saved 1-after-play.png
- `swipe 25% 75% 25% 75% 1000` -> ok
- `wait 1000` -> ok
- `swipe 75% 75% 75% 75% 1000` -> ok
- `wait 1000` -> ok
- `tapxy 50% 30%` -> ok
- `wait 3000` -> ok
- `shot 2-moved` -> saved 2-moved.png
- `wait 8000` -> ok
- `shot 3-later` -> saved 3-later.png
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: 704 in GodotGLRenderView 1170x2289, 64 or more colours on screen

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 8 views measured
- one-view relayout: 0.04 ms, 7 views measured

## Notes (system actions)
- GL context ES 3
- GL surface in GodotGLRenderView (depth 24, stencil 0)
- GL surface released after 1 frames
- GL surface in GodotGLRenderView (depth 24, stencil 0)

## Log (last 200 lines)
```
droid: start org.ilyasyoy.stackattack density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/GodotActivity: Project command line parameters: [--xr_mode_regular, --xr-mode, off, --background_color, #000000]
D/GodotActivity: Launch intent Intent { act=android.intent.action.MAIN cmp=org.ilyasyoy.stackattack/com.godot.game.GodotApp } with parameters []
V/GodotActivity: Creating new Godot fragment instance.
V/Godot: Initializing Godot plugin registry
I/GodotPluginRegistry: Registering runtime plugin AndroidRuntime
V/Godot: InitEngine with params: [--xr_mode_regular, --xr-mode, off, --background_color, #000000]
V/Godot: Godot native layer initialization completed: true
V/Godot: Setting up native layer with params: [--xr-mode, off]
V/Godot: Godot native layer setup completed
V/Godot: OnInitRenderView: GodotFragment{273e7444} (a86164eb-d684-4c43-a784-1fa69d9c7f1d id=0x7f07002c)
D/Godot: Render view should be transparent: false
D/Godot: renderingDevice: opengl3 (ProjectSettings)
			renderer: gl_compatibility (ProjectSettings)
V/Godot: OnStart: GodotFragment{273e7444} (a86164eb-d684-4c43-a784-1fa69d9c7f1d id=0x7f07002c)
V/Godot: OnResume: GodotFragment{273e7444} (a86164eb-d684-4c43-a784-1fa69d9c7f1d id=0x7f07002c)
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
W/RegularContextFactory: creating OpenGL ES 3.0 context :
headless: GL context ES 3
headless: GL surface in GodotGLRenderView (depth 24, stencil 0)
headless: GL frame 1, 2289x1170
headless: GL surface released after 1 frames
headless: GL surface in GodotGLRenderView (depth 24, stencil 0)
headless: GL frame 1, 1170x2289
V/Godot: OnGodotSetupCompleted
V/Godot: OnGodotMainLoopStarted
D/ProfileInstaller: Installing profile for org.ilyasyoy.stackattack
```
