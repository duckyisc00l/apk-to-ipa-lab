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
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.zionhuang.music density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.NoSuchMethodError: 'D6.a org.slf4j.ILoggerFactory.f(java.lang.String)'
	at D6.b.d(Unknown Source)
	at T4.h.<clinit>(Unknown Source)
	at X3.a.c(Unknown Source)
	at D4.c.b(Unknown Source)
	at X3.D.<clinit>(Unknown Source)
	at com.zionhuang.music.App.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: start com.zionhuang.music.MainActivity: java.lang.NoClassDefFoundError: Could not initialize class X3.D
	at q4.f.<init>(Unknown Source)
	at i4.q.get(Unknown Source)
	at M4.a.get(Unknown Source)
	at i4.u.a(Unknown Source)
	at d.l.onCreate(Unknown Source)
	at com.zionhuang.music.MainActivity.l(Unknown Source)
	at com.zionhuang.music.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.NoSuchMethodError: 'D6.a org.slf4j.ILoggerFactory.f(java.lang.String)' [in thread "main"]
	at D6.b.d(Unknown Source)
	at T4.h.<clinit>(Unknown Source)
	at X3.a.c(Unknown Source)
	at D4.c.b(Unknown Source)
	at X3.D.<clinit>(Unknown Source)
	at com.zionhuang.music.App.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	... 1 more

D/ProfileInstaller: Installing profile for com.zionhuang.music
```
