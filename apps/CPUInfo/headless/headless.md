SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- ContentResolver.query content://com.google.android.gsf.gservices
- android.net.wifi.WifiManager.isP2pSupported()
- android.net.wifi.WifiManager.is24GHzBandSupported()
- android.net.wifi.WifiManager.is6GHzBandSupported()
- android.net.wifi.WifiManager.is60GHzBandSupported()
- system service consumer_ir

## App errors (first line of each)
- droid-crash: Application.onCreate: eu: Could not find 'libcpuinfo-libs.so'. Looked for: [arm64-v8a], but only found: [].
- droid-crash: uncaught on main: java.lang.UnsatisfiedLinkError: 'java.lang.String com.kgurgul.cpuinfo.data.provider.CpuDataNativeProvider.getCpuName()'

## Exploring (taps on the app's screens)
- tap 'CPU' -> the screen changed
- tap 'GPU' -> the screen changed
- tap 'RAM' -> the screen changed
- tap 'Storage' -> the screen changed
- tap 'Screen' -> the screen changed
- tap 'OS' -> nothing changed
- tap 'Hardware' -> the screen changed
- tap 'Sensors' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.07 ms, 6 views measured

## Notes (system actions)
- GL context ES 1
- GL surface in GLSurfaceView (depth 16, stencil 0)
- GL surface released after 57 frames

## Log (last 200 lines)
```
droid: start com.kgurgul.cpuinfo density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: eu: Could not find 'libcpuinfo-libs.so'. Looked for: [arm64-v8a], but only found: [].
	at com.kgurgul.cpuinfo.CpuInfoApp.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:83)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.start(Droid.java:83)
	at lab.droid.headless.Main.main(Main.java:45)

droid-crash: uncaught on main: java.lang.UnsatisfiedLinkError: 'java.lang.String com.kgurgul.cpuinfo.data.provider.CpuDataNativeProvider.getCpuName()'
	at com.kgurgul.cpuinfo.data.provider.CpuDataNativeProvider.getCpuName(Native Method)
	at p00.r(Unknown Source)
	at p00.g(Unknown Source)
	at i30.a(Unknown Source)
	at wp.i(Unknown Source)
	at wp.e(Unknown Source)
	at g.r(Unknown Source)
	at sj.h(Unknown Source)
	at x80.run(Unknown Source)
	at xo.run(Unknown Source)
	at z13.run(Unknown Source)
	at b00.run(Unknown Source)
	Suppressed: x70: [tu2{Cancelling}@5d5b5fa7, Dispatchers.Main.immediate]

D/ProfileInstaller: Installing profile for com.kgurgul.cpuinfo
headless: GL context ES 1
headless: GL surface in GLSurfaceView (depth 16, stencil 0)
headless: GL frame 1 (0 GL calls so far)
headless: GL surface released after 57 frames
droid-missing: ContentResolver.query content://com.google.android.gsf.gservices
E/CpuInfo: Cannot read battery capacity
java.lang.ClassNotFoundException: com.android.internal.os.PowerProfile
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:641)
	at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at qt0.b(Unknown Source)
	at qt0.d(Unknown Source)
	at gi.r(Unknown Source)
	at gi.g(Unknown Source)
	at i30.a(Unknown Source)
	at wp.i(Unknown Source)
	at wp.e(Unknown Source)
	at g.r(Unknown Source)
	at sj.h(Unknown Source)
	at x80.run(Unknown Source)
	at xo.run(Unknown Source)
	at z13.run(Unknown Source)
	at b00.run(Unknown Source)

droid-missing: android.net.wifi.WifiManager.isP2pSupported()
droid-missing: android.net.wifi.WifiManager.is24GHzBandSupported()
droid-missing: android.net.wifi.WifiManager.is6GHzBandSupported()
droid-missing: android.net.wifi.WifiManager.is60GHzBandSupported()
droid-missing: system service consumer_ir
```
