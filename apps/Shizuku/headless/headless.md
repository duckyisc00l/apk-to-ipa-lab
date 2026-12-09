SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start moe.shizuku.privileged.api density 3.0 screen 1170x2289
E/HiddenApiBypass: Initialize error
java.lang.reflect.InvocationTargetException
	at java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke0(Native Method)
	at java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke(NativeMethodAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingMethodAccessorImpl.invoke(DelegatingMethodAccessorImpl.java:43)
	at java.base/java.lang.reflect.Method.invoke(Method.java:569)
	at rikka.shizuku.se.<clinit>(Unknown Source)
	at moe.shizuku.manager.ShizukuApplication.<clinit>(Unknown Source)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at lab.droid.Droid$1.run(Droid.java:51)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:48)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.SecurityException: Unsafe
	at jdk.unsupported/sun.misc.Unsafe.getUnsafe(Unsafe.java:99)
	... 12 more

droid: application class moe.shizuku.manager.ShizukuApplication failed: java.lang.ExceptionInInitializerError
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: start moe.shizuku.manager.MainActivity: java.lang.NullPointerException: Cannot invoke "android.content.SharedPreferences.getBoolean(String, boolean)" because "<local2>" is null
	at rikka.shizuku.Hn.f(Unknown Source)
	at rikka.shizuku.b2.r(Unknown Source)
	at rikka.shizuku.b2.onCreate(Unknown Source)
	at rikka.shizuku.d2.onCreate(Unknown Source)
	at moe.shizuku.manager.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

```
