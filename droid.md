# Android-lite: Bulwark

android.jar: /tmp/android-34.jar
assets: 237 files in the APK, 60 under names that start with a dot (e.g. assets/.godot/imported/battle.ogg-576bf3ec901858044b48cc31e9617e45.oggvorbisstr)
  game data files: assets/.godot/exported/133200997/export-ee3a0a5dd0b19ae67d226988a1a78394-achievements_screen.scn, assets/.godot/exported/133200997/export-027fdc25cc10591bbf2918ec8428eb49-credits_screen.scn, assets/.godot/exported/133200997/export-c2a7af834e91ff64325daddf58e45dc0-game.scn
own APK kept for native code: 2.9M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 3882 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 1906 shared return tails copied onto their paths in 1030 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 146 with too small a max stack, 62 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 3882 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 68
compat: 17 missing methods rewritten, 0 without helper, 3 classes absent from the rt
java resources: 10 files from the APK added to app.jar
coverage: 98.4% (12995 of 13209 framework uses), 25 missing classes, 89 missing members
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
verify: 0 of 30742 app methods have code the JVM cannot map
autostub: 36 classes generated (17 overrides inherited from the runtime), 90 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 4 (javax.microedition.khronos.egl.EGLContext, javax.microedition.khronos.egl.EGL10, javax.microedition.khronos.egl.EGLConfig, javax.microedition.khronos.opengles.GL10)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 30000` -> ok
- `shot 0-menu` -> saved 0-menu.png
- `tapxy 35% 65.6%` -> ok
- `wait 5000` -> ok
- `shot 1-after-play` -> saved 1-after-play.png
- `tapxy 50% 50%` -> ok
- `wait 3000` -> ok
- `shot 2-tapped` -> saved 2-tapped.png
- `wait 8000` -> ok
- `shot 3-later` -> saved 3-later.png
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: 549 in GodotGLRenderView 2289x1170, 64 or more colours on screen

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 8 views measured
- one-view relayout: 0.03 ms, 7 views measured

## Notes (system actions)
- GL context ES 3
- GL surface in GodotGLRenderView (depth 24, stencil 0)

## Log (last 200 lines)
```
droid: start org.bulwark.game density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/GodotActivity: Project command line parameters: [--xr_mode_regular, --xr-mode, off, --fullscreen, --background_color, #000000]
D/GodotActivity: Launch intent Intent { act=android.intent.action.MAIN cmp=org.bulwark.game/com.godot.game.GodotApp } with parameters []
V/GodotActivity: Creating new Godot fragment instance.
V/Godot: Initializing Godot plugin registry
I/GodotPluginRegistry: Registering runtime plugin AndroidRuntime
V/Godot: InitEngine with params: [--xr_mode_regular, --xr-mode, off, --fullscreen, --background_color, #000000]
V/Godot: Godot native layer initialization completed: true
V/Godot: Setting up native layer with params: [--xr-mode, off, --fullscreen]
V/Godot: Godot native layer setup completed
V/Godot: OnInitRenderView: GodotFragment{52b1beb6} (26004160-55fe-4d56-b80c-7fb2550085a9 id=0x7f07002c)
D/Godot: Render view should be transparent: false
D/Godot: renderingDevice: opengl3 (ProjectSettings)
			renderer: gl_compatibility (ProjectSettings)
V/Godot: OnStart: GodotFragment{52b1beb6} (26004160-55fe-4d56-b80c-7fb2550085a9 id=0x7f07002c)
V/Godot: OnResume: GodotFragment{52b1beb6} (26004160-55fe-4d56-b80c-7fb2550085a9 id=0x7f07002c)
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
W/RegularContextFactory: creating OpenGL ES 3.0 context :
headless: GL context ES 3
headless: GL surface in GodotGLRenderView (depth 24, stencil 0)
headless: GL frame 1, 2289x1170
V/Godot: OnGodotSetupCompleted
V/Godot: OnGodotMainLoopStarted

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
