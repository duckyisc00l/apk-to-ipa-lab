# Android-lite: BounceEcho

android.jar: /tmp/android-34.jar
assets: 451 files in the APK, 152 under names that start with a dot (e.g. assets/.godot/imported/world_1_clouds.svg-40354942c76ef6b280696baa1bf59780.ctex)
  game data files: assets/.godot/exported/133200997/export-30321e8e624b23b8ffa6548a20bdd439-w1_boss.scn, assets/.godot/exported/133200997/export-c600e79510d597204b603c79c8410273-w1_l1.scn, assets/.godot/exported/133200997/export-a1fc5e9de6fbb0406ceef40eaa21ec37-w1_l2.scn
own APK kept for native code: 4.0M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 13 dex files -> 3887 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 1909 shared return tails copied onto their paths in 1018 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 139 with too small a max stack, 52 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 3887 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 68
compat: 17 missing methods rewritten, 0 without helper, 3 classes absent from the rt
java resources: 9 files from the APK added to app.jar
coverage: 98.5% (13136 of 13341 framework uses), 24 missing classes, 88 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.location.GnssStatus (15)
- android.view.WindowInsetsAnimationController (11)
- android.app.RemoteAction (9)
- android.view.FrameMetrics (9)
- android.location.GpsSatellite (8)
- android.app.AppComponentFactory (7)
- android.graphics.RegionIterator (5)
- android.view.SurfaceControlViewHost (5)
- android.location.GpsStatus (4)
- android.telephony.mbms.ServiceInfo (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.location.GnssStatus$Callback (2)
- android.text.method.SingleLineTransformationMethod (2)
- android.app.SharedElementCallback (1)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.content.Intent$ShortcutIconResource (1)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (1)
- android.hardware.HardwareBuffer (1)
- android.opengl.GLDebugHelper (1)
- android.opengl.GLException (1)
- android.os.NetworkOnMainThreadException (1)
- android.telephony.SubscriptionManager (1)
verify: 0 of 30744 app methods have code the JVM cannot map
autostub: 35 classes generated (16 overrides inherited from the runtime), 89 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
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

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
