SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 30000` -> ok
- `shot 0-menu` -> saved 0-menu.png
- `tapxy 50% 71%` -> ok
- `wait 6000` -> ok
- `shot 1-after-play` -> saved 1-after-play.png
- `tapxy 27% 58%` -> ok
- `wait 6000` -> ok
- `shot 2-level-1` -> saved 2-level-1.png
- `swipe 85% 80% 85% 80% 1500` -> ok
- `wait 1000` -> ok
- `swipe 15% 80% 15% 80% 1000` -> ok
- `wait 2000` -> ok
- `shot 3-moved` -> saved 3-moved.png
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: 259 in GodotVulkanRenderView 2289x1170, 64 or more colours on screen

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.04 ms, 7 views measured

## Notes (system actions)
- vibrate 12
- vibrate 35

## Log (last 200 lines)
```
droid: start com.bounceecho.game density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/GodotActivity: Project command line parameters: [--xr_mode_regular, --xr-mode, off, --fullscreen, --background_color, #000000]
D/GodotActivity: Launch intent Intent { act=android.intent.action.MAIN cmp=com.bounceecho.game/com.godot.game.GodotApp } with parameters []
V/GodotActivity: Creating new Godot fragment instance.
V/Godot: Initializing Godot plugin registry
I/GodotPluginRegistry: Registering runtime plugin AndroidRuntime
V/Godot: InitEngine with params: [--xr_mode_regular, --xr-mode, off, --fullscreen, --background_color, #000000]
V/Godot: Godot native layer initialization completed: true
V/Godot: Setting up native layer with params: [--xr-mode, off, --fullscreen]
V/Godot: Godot native layer setup completed
V/Godot: OnInitRenderView: GodotFragment{52b1beb6} (2133c13c-7b98-4cef-a212-976f61a45da9 id=0x7f07002c)
D/Godot: Render view should be transparent: false
D/Godot: renderingDevice: vulkan (ProjectSettings)
			renderer: mobile (ProjectSettings)
V/Godot: OnStart: GodotFragment{52b1beb6} (2133c13c-7b98-4cef-a212-976f61a45da9 id=0x7f07002c)
V/Godot: OnResume: GodotFragment{52b1beb6} (2133c13c-7b98-4cef-a212-976f61a45da9 id=0x7f07002c)
V/VkRenderer: Renderer resumed
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
V/VkSurfaceView: On surface created
V/VkSurfaceView: On surface changed [1]: 2289 x 1170
V/VkRenderer: Initializing renderer...
V/Godot: OnGodotSetupCompleted
V/Godot: OnGodotMainLoopStarted
D/ProfileInstaller: Installing profile for com.bounceecho.game
```
