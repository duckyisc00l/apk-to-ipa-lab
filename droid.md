# Android-lite: HexagonShooter

android.jar: /tmp/android-34.jar
assets: 75 files in the APK, 21 under names that start with a dot (e.g. assets/.godot/imported/android_icon_192.png-58f39213ee96ca3067c9cdba1c08cbb6.ctex)
  game data files: assets/.godot/exported/133200997/export-61a238545975b5699a22eb17a5e5e73e-face.scn, assets/.godot/exported/133200997/export-33b7746b2a08c10b619ed3b0e0eaad56-hexagon.scn, assets/.godot/exported/133200997/export-21a49e14a0c58d7941d04142a5bf9ddc-main_scene.scn
own APK kept for native code: 1.6M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 3894 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 572 shared return tails copied onto their paths in 421 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 146 with too small a max stack, 64 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 3894 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 77
compat: 17 missing methods rewritten, 0 without helper, 3 classes absent from the rt
java resources: 10 files from the APK added to app.jar
coverage: 98.3% (13097 of 13321 framework uses), 27 missing classes, 93 missing members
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
- android.view.InputDevice$MotionRange (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.location.GnssStatus$Callback (2)
- android.text.method.SingleLineTransformationMethod (2)
- android.app.SharedElementCallback (1)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.content.Intent$ShortcutIconResource (1)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (1)
- android.hardware.HardwareBuffer (1)
- android.media.MediaDrm (1)
- android.opengl.GLDebugHelper (1)
verify: 0 of 30812 app methods have code the JVM cannot map
autostub: 38 classes generated (18 overrides inherited from the runtime), 94 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 4 (javax.microedition.khronos.egl.EGLContext, javax.microedition.khronos.egl.EGL10, javax.microedition.khronos.egl.EGLConfig, javax.microedition.khronos.opengles.GL10)

## Linux test run (headless Android-lite)
exit 0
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
native frames: 199 in GodotGLRenderView 1170x2289, 64 or more colours on screen

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 8 views measured
- one-view relayout: 0.04 ms, 7 views measured

## Notes (system actions)
- GL context ES 3
- GL surface in GodotGLRenderView (depth 24, stencil 0)

## Log (last 200 lines)
```
droid: start eu.nekrodomos.hexagonshooter density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/GodotActivity: Project command line parameters: [--xr_mode_regular, --xr-mode, off, --fullscreen, --background_color, #000000]
D/GodotActivity: Launch intent Intent { act=android.intent.action.MAIN cmp=eu.nekrodomos.hexagonshooter/com.godot.game.GodotApp } with parameters []
V/GodotActivity: Creating new Godot fragment instance.
V/Godot: Initializing Godot plugin registry
I/GodotPluginRegistry: Registering runtime plugin AndroidRuntime
V/Godot: InitEngine with params: [--xr_mode_regular, --xr-mode, off, --fullscreen, --background_color, #000000]
V/Godot: Godot native layer initialization completed: true
V/Godot: Setting up native layer with params: [--xr-mode, off, --fullscreen]
V/Godot: Godot native layer setup completed
V/Godot: OnInitRenderView: GodotFragment{3f6f6701} (b0a56e71-54d5-41d5-8d59-fe714b2a775b id=0x7f07002c)
D/Godot: Render view should be transparent: false
W/Godot: The vulkan hardware level does not meet the minimum requirement: 1
D/Godot: renderingDevice: opengl3 (ProjectSettings)
			renderer: gl_compatibility (ProjectSettings)
V/Godot: OnStart: GodotFragment{3f6f6701} (b0a56e71-54d5-41d5-8d59-fe714b2a775b id=0x7f07002c)
V/Godot: OnResume: GodotFragment{3f6f6701} (b0a56e71-54d5-41d5-8d59-fe714b2a775b id=0x7f07002c)
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
droid: full screen on
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
W/RegularContextFactory: creating OpenGL ES 3.0 context :
headless: GL context ES 3
headless: GL surface in GodotGLRenderView (depth 24, stencil 0)
headless: GL frame 1, 1170x2289
V/Godot: OnGodotSetupCompleted
V/Godot: OnGodotMainLoopStarted
D/ProfileInstaller: Installing profile for eu.nekrodomos.hexagonshooter
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
