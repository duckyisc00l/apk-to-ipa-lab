SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 15000` -> ok
- `shot home` -> saved home.png
- `tapxy 8% 24%` -> ok
- `wait 2000` -> ok
- `shot rolling` -> saved rolling.png
- `wait 5000` -> ok
- `shot rolled` -> saved rolled.png
- `tapxy 8% 57%` -> ok
- `wait 4000` -> ok
- `shot quick-roll` -> saved quick-roll.png
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: 176 in GodotGLRenderView 1170x2289, 64 or more colours on screen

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
droid: start net.canvoki.godot_dice_roller density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/GodotActivity: Starting intent Intent { act=android.intent.action.MAIN cmp=net.canvoki.godot_dice_roller/com.godot.game.GodotApp } with parameters null
V/GodotActivity: Creating new Godot fragment instance.
V/Godot: OnCreate: GodotFragment{1e683a3e} (2876d48b-318c-4439-8f16-5943df5246e6 id=0x7f070033)
V/Godot: Initializing Godot plugin registry
I/GodotPluginRegistry: Registering runtime plugin AndroidRuntime
V/Godot: OnInitNativeLayer: GodotFragment{1e683a3e} (2876d48b-318c-4439-8f16-5943df5246e6 id=0x7f070033)
V/Godot: Godot native layer initialization completed: true
V/Godot: Godot native layer setup completed
V/Godot: OnInitRenderView: GodotFragment{1e683a3e} (2876d48b-318c-4439-8f16-5943df5246e6 id=0x7f070033)
D/Godot: usesVulkan(): false
			renderingDevice: opengl3 (ProjectSettings)
			renderer: gl_compatibility (ProjectSettings)
V/Godot: OnStart: GodotFragment{1e683a3e} (2876d48b-318c-4439-8f16-5943df5246e6 id=0x7f070033)
V/Godot: OnResume: GodotFragment{1e683a3e} (2876d48b-318c-4439-8f16-5943df5246e6 id=0x7f070033)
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
D/ProfileInstaller: Installing profile for net.canvoki.godot_dice_roller
```
