# Android-lite: DiceRoller

android.jar: /tmp/android-34.jar
assets: 181 files in the APK, 65 under names that start with a dot (e.g. assets/.godot/imported/d4-blueprint.png-df9ffda498b8e44e35de7b89c4a1d89d.ctex)
  game data files: assets/.godot/imported/d4.glb-bfa689192bddbe30b9ec6d03265fbdbf.scn, assets/.godot/exported/133200997/export-99b13945eca45f3d94aec4e70d1108db-d4_dice.scn, assets/.godot/imported/d6.glb-bcb3d3fb22d839d59277a8b5973e7933.scn
own APK kept for native code: 6.6M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 3857 classes
ctorfix: 1875 shared return tails copied onto their paths in 1020 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 63 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 3857 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 59
compat: 12 missing methods rewritten, 0 without helper, 3 classes absent from the rt
java resources: 33 files from the APK added to app.jar
coverage: 98.5% (13388 of 13595 framework uses), 24 missing classes, 86 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.location.GnssStatus (15)
- android.view.WindowInsetsAnimationController (11)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.view.FrameMetrics (9)
- android.app.AppComponentFactory (7)
- android.content.pm.PermissionInfo (7)
- android.graphics.RegionIterator (5)
- android.location.GpsStatus (4)
- android.telephony.mbms.ServiceInfo (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.location.GnssStatus$Callback (2)
- android.text.method.SingleLineTransformationMethod (2)
- android.app.SharedElementCallback (1)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.content.Intent$ShortcutIconResource (1)
- android.hardware.HardwareBuffer (1)
- android.opengl.GLDebugHelper (1)
- android.opengl.GLException (1)
- android.os.NetworkOnMainThreadException (1)
- android.telephony.SubscriptionManager (1)
verify: 0 of 30936 app methods have code the JVM cannot map
autostub: 34 classes generated (16 overrides inherited from the runtime), 87 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 4 (javax.microedition.khronos.egl.EGLContext, javax.microedition.khronos.egl.EGL10, javax.microedition.khronos.egl.EGLConfig, javax.microedition.khronos.opengles.GL10)

## Linux test run (headless Android-lite)
exit 0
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

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
