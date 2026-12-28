# Android-lite: OpenHole

android.jar: /tmp/android-34.jar
assets: 306 files in the APK, 110 under names that start with a dot (e.g. assets/.godot/imported/Rubik.ttf-dd823a89773b021ea57a561d07694502.fontdata)
  game data files: assets/.godot/imported/ambulance.glb-cb7c742df1625d11cb521cf9ced9a01c.scn, assets/.godot/imported/box.glb-cd261307b37faa58dc4679f3cc454fa7.scn, assets/.godot/imported/delivery.glb-78f1e9981a6385931d5c7b52a5a35b3c.scn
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
coverage: 98.4% (13127 of 13341 framework uses), 25 missing classes, 89 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.location.GnssStatus (15)
- android.view.WindowInsetsAnimationController (11)
- android.app.RemoteAction (9)
- android.view.FrameMetrics (9)
- android.content.pm.PermissionInfo (8)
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
verify: 0 of 30744 app methods have code the JVM cannot map
autostub: 36 classes generated (17 overrides inherited from the runtime), 90 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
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

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
