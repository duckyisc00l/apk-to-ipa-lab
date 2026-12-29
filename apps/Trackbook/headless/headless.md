SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 2 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: 93 in v30 1170x2097, 64 or more colours on screen

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Map' -> nothing changed
- tap 'Tracks' -> the screen changed
- tap 'Settings' -> the screen changed
- tap 'General' -> nothing changed
- tap 'Restrict to GPS' -> the screen changed
- tap 'Use Imperial Measurements' -> the screen changed
- tap 'App Theme' -> opened a dialog
- tap 'Current theme: Same as device' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 3 ms, 0 over 16 ms
- full relayout: 0.4 ms, 44 views measured
- one-view relayout: 0.11 ms, 14 views measured

## Speed on the bench (taps)
- tap response: median 6.3 ms, worst 102.7 ms over 8 taps
- frame rate after taps: 59.3 fps (8 of 720 frames dropped)

## Notes (system actions)
- location updates started (accuracy 0 m, every 0 ms)
- GL context ES 2
- GL surface in v30 (depth 24, stencil 8)
- location updates stopped
- location updates started (accuracy 100 m, every 0 ms)
- location updates stopped
- GL surface released after 93 frames
- location updates started (accuracy 100 m, every 0 ms)
- location updates stopped

## Log (last 200 lines)
```
droid: start org.y20k.trackbook density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
V/Trackbook: Trackbook application started.
I/sw: Theme: Follow System Mode activated.
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
E/Mbgl-FontUtils: Couldn't load fonts from Typeface
java.lang.NoSuchFieldException: sSystemFontMap
	at java.base/java.lang.Class.getDeclaredField(Class.java:2612)
	at aq.a(Unknown Source)
	at d40.a(Unknown Source)
	at org.maplibre.android.maps.MapView.<init>(Unknown Source)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.Constructor.newInstance(Constructor.java:481)
	at android.view.LayoutInflater.createView(LayoutInflater.java:272)
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:235)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:136)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:117)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:100)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:86)
	at c30.<init>(Unknown Source)
	at org.y20k.trackbook.MainFragment.w(Unknown Source)
	at mq.I(Unknown Source)
	at ur.f(Unknown Source)
	at ur.k(Unknown Source)
	at er.Q(Unknown Source)
	at er.u(Unknown Source)
	at ur.f(Unknown Source)
	at ur.k(Unknown Source)
	at er.Q(Unknown Source)
	at er.u(Unknown Source)
	at z3.o(Unknown Source)
	at z3.onStart(Unknown Source)
	at android.app.Activity.lab$start(Activity.java:118)
	at android.app.Activity.performResume(Activity.java:124)
	at android.app.Activity.performCreate(Activity.java:111)
	at lab.droid.Droid$11.run(Droid.java:236)
	at lab.droid.Droid.guard(Droid.java:391)
	at lab.droid.Droid.create(Droid.java:220)
	at lab.droid.Droid$10.run(Droid.java:214)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:158)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:133)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:70)

I/Mbgl-FontUtils: Couldn't map font family for local ideograph, using sans-serif instead
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 1170x2097 attached, 1 callbacks: surface created
headless: location updates started (accuracy 0 m, every 0 ms)
V/TrackerService: Added GPS location listener.
V/TrackerService: Added Network location listener.
droid: SurfaceView surface held 1996 ms for the app's threads
droid: SurfaceView 1170x2097 attached, 1 callbacks: surface created
I/Mbgl-EGLConfigChooser: In emulator: false
headless: GL context ES 2
headless: GL surface in v30 (depth 24, stencil 8)
I/Mbgl: {RenderThread 30}[General]: GPU Identifier: Apple GPU (test bench)
headless: GL frame 1, 1170x2097
V/Mbgl-HttpRequest: [HTTP] Request was successful (code = 200).
D/Mbgl-HttpRequest: [HTTP] This request was cancelled (https://tiles.openfreemap.org/styles/liberty). This is expected for tiles that were being prefetched but are no longer needed for the map to render.
V/Mbgl-HttpRequest: [HTTP] Request was successful (code = 200).
D/Mbgl-HttpRequest: [HTTP] This request was cancelled (https://tiles.openfreemap.org/planet). This is expected for tiles that were being prefetched but are no longer needed for the map to render.
V/Mbgl-HttpRequest: [HTTP] Request was successful (code = 200).
V/Mbgl-HttpRequest: [HTTP] Request was successful (code = 200).
D/Mbgl-HttpRequest: [HTTP] This request was cancelled (https://tiles.openfreemap.org/sprites/ofm_f384/ofm@2x.json). This is expected for tiles that were being prefetched but are no longer needed for the map to render.
V/Mbgl-HttpRequest: [HTTP] Request was successful (code = 200).
D/Mbgl-HttpRequest: [HTTP] This request was cancelled (https://tiles.openfreemap.org/sprites/ofm_f384/ofm@2x.png). This is expected for tiles that were being prefetched but are no longer needed for the map to render.
D/Mbgl-HttpRequest: [HTTP] This request was cancelled (https://tiles.openfreemap.org/planet/20261227_080001_pt/12/2046/1362.pbf). This is expected for tiles that were being prefetched but are no longer needed for the map to render.
V/Mbgl-HttpRequest: [HTTP] Request was successful (code = 200).
D/Mbgl-HttpRequest: [HTTP] This request was cancelled (https://tiles.openfreemap.org/planet/20261227_080001_pt/14/8186/5448.pbf). This is expected for tiles that were being prefetched but are no longer needed for the map to render.
V/Mbgl-HttpRequest: [HTTP] Request was successful (code = 200).
D/Mbgl-HttpRequest: [HTTP] This request was cancelled (https://tiles.openfreemap.org/fonts/Noto%20Sans%20Bold/0-255.pbf). This is expected for tiles that were being prefetched but are no longer needed for the map to render.
V/Mbgl-HttpRequest: [HTTP] Request was successful (code = 200).
D/ProfileInstaller: Installing profile for org.y20k.trackbook
V/Mbgl-HttpRequest: [HTTP] Request was successful (code = 200).
D/Mbgl-HttpRequest: [HTTP] This request was cancelled (https://tiles.openfreemap.org/fonts/Noto%20Sans%20Regular/0-255.pbf). This is expected for tiles that were being prefetched but are no longer needed for the map to render.
D/Mbgl-HttpRequest: [HTTP] This request was cancelled (https://tiles.openfreemap.org/fonts/Noto%20Sans%20Italic/0-255.pbf). This is expected for tiles that were being prefetched but are no longer needed for the map to render.
V/Mbgl-HttpRequest: [HTTP] Request was successful (code = 200).
D/Mbgl-HttpRequest: [HTTP] This request was cancelled (https://tiles.openfreemap.org/fonts/Noto%20Sans%20Italic/8192-8447.pbf). This is expected for tiles that were being prefetched but are no longer needed for the map to render.
headless: location updates stopped
headless: location updates started (accuracy 100 m, every 0 ms)
V/TrackerService: Removed GPS location listener.
headless: location updates stopped
V/TrackerService: Removed Network location listener.
V/TrackerService: Removed GPS location listener.
V/TrackerService: Removed Network location listener.
V/sw: Reading Tracklist - Thread: main
headless: GL surface released after 93 frames
droid: SurfaceView 1170x2097 not attached, 1 callbacks: surface not yet
headless: location updates started (accuracy 100 m, every 0 ms)
V/TrackerService: Added Network location listener.
headless: location updates stopped
V/TrackerService: Removed Network location listener.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```
