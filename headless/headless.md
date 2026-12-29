SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- ContentResolver.query content://com.google.android.gsf.gservices
- android.net.wifi.WifiManager.isP2pSupported()
- android.net.wifi.WifiManager.is24GHzBandSupported()
- android.net.wifi.WifiManager.is6GHzBandSupported()
- android.net.wifi.WifiManager.is60GHzBandSupported()
- system service consumer_ir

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
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.05 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 101.0 ms, worst 105.4 ms over 8 taps
- frame rate after taps: 58.4 fps (19 of 720 frames dropped)

## Notes (system actions)
- GL context ES 1

## Log (last 200 lines)
```
droid: start com.kgurgul.cpuinfo density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
D/ProfileInstaller: Installing profile for com.kgurgul.cpuinfo
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 1170x1761 attached, 1 callbacks: surface created
droid: SurfaceView 1170x1761 attached, 1 callbacks: surface created
headless: GL context ES 1
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
droid: SurfaceView 1170x1761 not attached, 1 callbacks: surface not yet
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
droid-gl: no GL context (EGL_BAD_MATCH)
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
E/CpuInfo: getMinMaxFreq() - cannot read file
E/CpuInfo: getCurrentFreq() - cannot read file
droid-missing: ContentResolver.query content://com.google.android.gsf.gservices
E/CpuInfo: Cannot read battery capacity
java.lang.ClassNotFoundException: com.android.internal.os.PowerProfile
	at java.base/java.net.URLClassLoader.findClass(URLClassLoader.java:445)
	at lab.droid.headless.BenchLoader.findClass(BenchLoader.java:26)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:592)
	at lab.droid.headless.BenchLoader.loadClass(BenchLoader.java:23)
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
E/CpuInfo: Cannot read battery capacity
java.lang.ClassNotFoundException: com.android.internal.os.PowerProfile
	at java.base/java.net.URLClassLoader.findClass(URLClassLoader.java:445)
	at lab.droid.headless.BenchLoader.findClass(BenchLoader.java:26)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:592)
	at lab.droid.headless.BenchLoader.loadClass(BenchLoader.java:23)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at qt0.b(Unknown Source)
	at qt0.d(Unknown Source)
	at gi.r(Unknown Source)
	at sj.h(Unknown Source)
	at x80.run(Unknown Source)
	at xo.run(Unknown Source)
	at z13.run(Unknown Source)
	at b00.run(Unknown Source)

```
