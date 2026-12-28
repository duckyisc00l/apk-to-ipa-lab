SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## App errors (first line of each)
- droid-crash: start com.gmail.blandilyte.silverdict.MainActivity: java.lang.UnsatisfiedLinkError: no hermes in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 5 views measured
- one-view relayout: 0.04 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.gmail.blandilyte.silverdict density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
V/SoLoader: Init System Loader delegate
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-crash: start com.gmail.blandilyte.silverdict.MainActivity: java.lang.UnsatisfiedLinkError: no hermes in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:33)
	at p4.c.a(Unknown Source)
	at p4.a.e(Unknown Source)
	at p4.a.d(Unknown Source)
	at com.facebook.soloader.SoLoader.r(Unknown Source)
	at com.facebook.hermes.reactexecutor.HermesExecutor.a(Unknown Source)
	at com.facebook.hermes.reactexecutor.HermesExecutor.<clinit>(Unknown Source)
	at com.facebook.react.f0.c(Unknown Source)
	at com.facebook.react.f0.b(Unknown Source)
	at com.facebook.react.g0.a(Unknown Source)
	at com.facebook.react.g0.l(Unknown Source)
	at com.facebook.react.t.h(Unknown Source)
	at com.facebook.react.q.m(Unknown Source)
	at com.facebook.react.q.q(Unknown Source)
	at com.facebook.react.p.onCreate(Unknown Source)
	at com.gmail.blandilyte.silverdict.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$11.run(Droid.java:226)
	at lab.droid.Droid.guard(Droid.java:372)
	at lab.droid.Droid.create(Droid.java:210)
	at lab.droid.Droid$10.run(Droid.java:204)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:137)
	at lab.droid.headless.Main.main(Main.java:66)

```
