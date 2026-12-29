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
droid-crash: uncaught: java.lang.ExceptionInInitializerError
	at m0.e.d(Unknown Source)
	at l0.b.b(Unknown Source)
	at l0.b.<init>(Unknown Source)
	at l0.b.a(Unknown Source)
	at e.j.onSurfaceChanged(Unknown Source)
	at android.opengl.GLSurfaceView$GLThread.loop(GLSurfaceView.java:166)
	at android.opengl.GLSurfaceView$GLThread.run(GLSurfaceView.java:129)
Caused by: java.util.MissingResourceException: Can't find bundle for base name assets/af, locale en
	at java.base/java.util.ResourceBundle.throwMissingResourceException(ResourceBundle.java:2045)
	at java.base/java.util.ResourceBundle.getBundleImpl(ResourceBundle.java:1683)
	at java.base/java.util.ResourceBundle.getBundleImpl(ResourceBundle.java:1586)
	at java.base/java.util.ResourceBundle.getBundleImpl(ResourceBundle.java:1549)
	at java.base/java.util.ResourceBundle.getBundle(ResourceBundle.java:858)
	at n0.b.<clinit>(Unknown Source)
	... 7 more

headless: GL surface released after 0 frames
```
