# Android-lite: FeatPixelWheels

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 116 files in the APK, 0 under names that start with a dot
own APK kept for native code: 23M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 5147 classes
libGDX natives: libgdx-box2d.so libgdx-freetype.so libgdx.so (iOS libraries 1.9.14 linked in the iPhone build)
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 2120 shared return tails copied onto their paths in 1181 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 173 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 27 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 5146 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 370
compat: 13 missing methods rewritten, 0 without helper, 4 classes absent from the rt
java resources: 34 files from the APK added to app.jar
coverage: 97.5% (9292 of 9532 framework uses), 25 missing classes, 98 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 5790 classes, 43052 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.service.wallpaper.WallpaperService$Engine (22)
- android.location.GnssStatus (15)
- android.service.dreams.DreamService (15)
- android.view.WindowInsetsAnimationController (10)
- android.location.GpsSatellite (9)
- android.view.FrameMetrics (9)
- android.service.wallpaper.WallpaperService (8)
- android.app.AppComponentFactory (7)
- android.icu.text.DateFormat$HourCycle (7)
- android.location.GpsStatus (4)
- android.location.GnssMeasurementsEvent$Callback (3)
- android.telephony.mbms.ServiceInfo (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.GrammaticalInflectionManager (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.icu.text.DateTimePatternGenerator (2)
- android.location.GnssStatus$Callback (2)
- android.app.SharedElementCallback (1)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.content.Intent$ShortcutIconResource (1)
- android.hardware.HardwareBuffer (1)
- android.os.NetworkOnMainThreadException (1)
verify: 0 of 43052 app methods have code the JVM cannot map
lx: translated and assembled on Linux (3.7M for both iPhone and Simulator)
autostub: 35 classes generated (18 overrides inherited from the runtime), 99 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 4 (javax.microedition.khronos.egl.EGLContext, javax.microedition.khronos.egl.EGL10, javax.microedition.khronos.egl.EGLConfig, javax.microedition.khronos.opengles.GL10)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 5000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `pad connect` -> ok
- `wait 1000` -> ok
- `pad A` -> ok
- `wait 1500` -> ok
- `shot 02-after-A` -> saved 02-after-A.png
- `pad stick 0 1` -> ok
- `wait 500` -> ok
- `pad stick 0 0` -> ok
- `pad A` -> ok
- `wait 1500` -> ok
- `shot 03-after-down-A` -> saved 03-after-down-A.png
- `dump 03-after-down-A` -> saved 03-after-down-A.tree.txt

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.03 ms, 5 views measured

## Notes (system actions)
- GL context ES 2
- GL surface in GLSurfaceView20 (depth 16, stencil 0)

## Log (last 200 lines)
```
droid: start com.agateau.tinywheels.android density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/AndroidInput: sensor listener setup
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
W/GL2JNIView: creating OpenGL ES 2.0 context
headless: GL context ES 2
W/GL2JNIView: Returning a GLES 2 context
headless: GL surface in GLSurfaceView20 (depth 16, stencil 0)
I/AndroidGraphics: OGL renderer: Headless GL
I/AndroidGraphics: OGL vendor: Lab
I/AndroidGraphics: OGL version: OpenGL ES 3.0 Headless
I/AndroidGraphics: OGL extensions: 
I/AndroidGraphics: framebuffer: (8, 8, 8, 0)
I/AndroidGraphics: depthbuffer: (16)
I/AndroidGraphics: stencilbuffer: (0)
I/AndroidGraphics: samples: (0)
I/AndroidGraphics: coverage sampling: (false)
I/AndroidGraphics: Managed meshes/app: { }
I/AndroidGraphics: Managed textures/app: { }
I/AndroidGraphics: Managed cubemap/app: { }
I/AndroidGraphics: Managed shaders/app: { }
I/AndroidGraphics: Managed buffers/app: { }
I/PwGame.logStartup: -------------------------------------------
I/PwGame.logStartup: Pixel Wheels: version='1.0.1'
I/PwGame.logStartup: Java: vendor='Eclipse Adoptium' version='17.0.21.1'
I/PwGame.logStartup: OS: name='Linux' version='7.0.0-1024-azure' arch='amd64'

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
missing parts: 0 Android parts called but not translated; 3 native libraries; 97.5% of Android uses covered
