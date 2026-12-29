# Android-lite: AppleFlinger

android.jar: /tmp/android-34.jar
assets: 96 files in the APK, 0 under names that start with a dot
own APK kept for native code: 8.1M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 678 classes
libGDX natives: libgdx-box2d.so libgdx-freetype.so libgdx.so (iOS libraries 1.12.1 linked in the iPhone build)
ctorfix: 125 shared return tails copied onto their paths in 73 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 38 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 27 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 678 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 85
compat: 2 missing methods rewritten, 0 without helper, 3 classes absent from the rt
java resources: 12 files from the APK added to app.jar
coverage: 100.0% (513 of 513 framework uses), 0 missing classes, 0 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 1115 classes, 4894 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)

## Missing methods and fields in classes the runtime has (uses)

## Missing uses by package
verify: 0 of 4894 app methods have code the JVM cannot map
lx: translated and assembled on Linux (3.4M for both iPhone and Simulator)
autostub: 0 classes generated (0 overrides inherited from the runtime), 0 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 4 (javax.microedition.khronos.egl.EGLContext, javax.microedition.khronos.egl.EGL10, javax.microedition.khronos.egl.EGLConfig, javax.microedition.khronos.opengles.GL10)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## App errors (first line of each)
- droid-crash: uncaught: java.lang.ExceptionInInitializerError

## Exploring (taps on the app's screens)
- tap 'The app hit an error (uncaught' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 7 views measured
- one-view relayout: 0.03 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 0.9 ms, worst 0.9 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)
- GL context ES 2
- GL surface in b (depth 16, stencil 0)
- GL surface released after 0 frames

## Log (last 200 lines)
```
droid: start com.gitlab.ardash.appleflinger.android density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/AndroidInput: sensor listener setup
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
W/GL2JNIView: creating OpenGL ES 2.0 context
headless: GL context ES 2
W/GL2JNIView: Returning a GLES 2 context
headless: GL surface in b (depth 16, stencil 0)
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

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- uncaught: java.lang.ExceptionInInitializerError (3)
