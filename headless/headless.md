SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 25000` -> ok
- `shot 0-menu` -> saved 0-menu.png
- `tapxy 62% 72.8%` -> ok
- `wait 4000` -> ok
- `shot 1-board` -> saved 1-board.png
- `swipe 50% 55% 15% 55%` -> ok
- `wait 1000` -> ok
- `swipe 50% 40% 50% 75%` -> ok
- `wait 1000` -> ok
- `swipe 30% 55% 85% 55%` -> ok
- `wait 1000` -> ok
- `swipe 50% 70% 50% 30%` -> ok
- `wait 3000` -> ok
- `shot 2-moved` -> saved 2-moved.png
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: 183 in GodotGLRenderView 1170x2289, 64 or more colours on screen

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 8 views measured
- one-view relayout: 0.05 ms, 7 views measured

## Notes (system actions)
- GL context ES 3
- GL surface in GodotGLRenderView (depth 24, stencil 0)
- GL surface released after 1 frames
- GL surface in GodotGLRenderView (depth 24, stencil 0)

## Log (last 200 lines)
```
droid: start com.mahiron.merge2048 density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/GodotActivity: Project command line parameters: [--xr_mode_regular, --xr-mode, off, --fullscreen, --edge_to_edge, --background_color, #121019]
D/GodotActivity: Launch intent Intent { act=android.intent.action.MAIN cmp=com.mahiron.merge2048/com.godot.game.GodotApp } with parameters []
V/GodotActivity: Creating new Godot fragment instance.
V/Godot: Initializing Godot plugin registry
I/GodotPluginRegistry: Registering runtime plugin AndroidRuntime
V/Godot: InitEngine with params: [--xr_mode_regular, --xr-mode, off, --fullscreen, --edge_to_edge, --background_color, #121019]
V/Godot: Godot native layer initialization completed: true
V/Godot: Setting up native layer with params: [--xr-mode, off, --fullscreen]
V/Godot: Godot native layer setup completed
V/Godot: OnInitRenderView: GodotFragment{5e600dd5} (22dfd6c6-40a5-4590-a0f8-27fd36bc1325 id=0x7f07002c)
D/Godot: Render view should be transparent: false
D/Godot: renderingDevice: opengl3 (ProjectSettings)
			renderer: gl_compatibility (ProjectSettings)
V/Godot: OnStart: GodotFragment{5e600dd5} (22dfd6c6-40a5-4590-a0f8-27fd36bc1325 id=0x7f07002c)
V/Godot: OnResume: GodotFragment{5e600dd5} (22dfd6c6-40a5-4590-a0f8-27fd36bc1325 id=0x7f07002c)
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
D/ProfileInstaller: Installing profile for com.mahiron.merge2048
```
