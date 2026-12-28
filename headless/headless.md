SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 30000` -> ok
- `shot 0-start` -> saved 0-start.png
- `tapxy 50% 50%` -> ok
- `wait 3000` -> ok
- `shot 1-howto` -> saved 1-howto.png
- `tapxy 50% 93%` -> ok
- `wait 3000` -> ok
- `shot 2-menu` -> saved 2-menu.png
- `tapxy 50% 47%` -> ok
- `wait 6000` -> ok
- `shot 3-solo` -> saved 3-solo.png
- `swipe 50% 60% 75% 50%` -> ok
- `wait 1000` -> ok
- `swipe 50% 60% 25% 70%` -> ok
- `wait 3000` -> ok
- `shot 4-dragged` -> saved 4-dragged.png
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: 53 in GodotVulkanRenderView 1170x2289, 64 or more colours on screen

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 8 views measured
- one-view relayout: 0.04 ms, 7 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.openhole.game density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/GodotActivity: Project command line parameters: [--xr_mode_regular, --xr-mode, off, --fullscreen, --background_color, #000000]
D/GodotActivity: Launch intent Intent { act=android.intent.action.MAIN cmp=org.openhole.game/com.godot.game.GodotApp } with parameters []
V/GodotActivity: Creating new Godot fragment instance.
V/Godot: Initializing Godot plugin registry
I/GodotPluginRegistry: Registering runtime plugin AndroidRuntime
V/Godot: InitEngine with params: [--xr_mode_regular, --xr-mode, off, --fullscreen, --background_color, #000000]
V/Godot: Godot native layer initialization completed: true
V/Godot: Setting up native layer with params: [--xr-mode, off, --fullscreen]
V/Godot: Godot native layer setup completed
V/Godot: OnInitRenderView: GodotFragment{53aac487} (64499eb0-8fa1-4f90-8fc9-27d3c26f1571 id=0x7f07002c)
D/Godot: Render view should be transparent: false
D/Godot: renderingDevice: vulkan (ProjectSettings)
			renderer: mobile (ProjectSettings)
V/Godot: OnStart: GodotFragment{53aac487} (64499eb0-8fa1-4f90-8fc9-27d3c26f1571 id=0x7f07002c)
V/Godot: OnResume: GodotFragment{53aac487} (64499eb0-8fa1-4f90-8fc9-27d3c26f1571 id=0x7f07002c)
V/VkRenderer: Renderer resumed
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
V/VkSurfaceView: On surface created
V/VkSurfaceView: On surface changed [1]: 1170 x 2289
V/VkRenderer: Initializing renderer...
V/Godot: OnGodotSetupCompleted
D/ProfileInstaller: Installing profile for org.openhole.game
V/Godot: OnGodotMainLoopStarted
```
