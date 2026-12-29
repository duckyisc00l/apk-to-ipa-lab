SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## App errors (first line of each)
- droid-crash: Application moe.shizuku.manager.ShizukuApplication: java.lang.NoClassDefFoundError: dalvik/system/VMRuntime
- droid-crash: start moe.shizuku.manager.MainActivity: java.lang.NullPointerException: Cannot invoke "android.content.SharedPreferences.getBoolean(String, boolean)" because "<local2>" is null

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.01 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start moe.shizuku.privileged.api density 3.0 screen 1170x2289
droid-crash: Application moe.shizuku.manager.ShizukuApplication: java.lang.NoClassDefFoundError: dalvik/system/VMRuntime
	at rikka.shizuku.se.a(Unknown Source)
	at moe.shizuku.manager.ShizukuApplication.<clinit>(Unknown Source)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at lab.droid.Droid$2.run(Droid.java:124)
	at lab.droid.Droid.guard(Droid.java:391)
	at lab.droid.Droid.boot(Droid.java:121)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:70)
Caused by: java.lang.ClassNotFoundException: dalvik.system.VMRuntime
	at java.base/java.net.URLClassLoader.findClass(URLClassLoader.java:445)
	at lab.droid.headless.BenchLoader.findClass(BenchLoader.java:26)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:592)
	at lab.droid.headless.BenchLoader.loadClass(BenchLoader.java:23)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	... 9 more

droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: start moe.shizuku.manager.MainActivity: java.lang.NullPointerException: Cannot invoke "android.content.SharedPreferences.getBoolean(String, boolean)" because "<local2>" is null
	at rikka.shizuku.Hn.f(Unknown Source)
	at rikka.shizuku.b2.r(Unknown Source)
	at rikka.shizuku.b2.onCreate(Unknown Source)
	at rikka.shizuku.d2.onCreate(Unknown Source)
	at moe.shizuku.manager.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$11.run(Droid.java:236)
	at lab.droid.Droid.guard(Droid.java:391)
	at lab.droid.Droid.create(Droid.java:220)
	at lab.droid.Droid$10.run(Droid.java:214)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:158)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:133)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:70)

```
