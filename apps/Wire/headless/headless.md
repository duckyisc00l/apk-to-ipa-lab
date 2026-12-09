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
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.02 ms, 3 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.wire density 3.0 screen 1170x2289
W/GooglePlayServicesUtil: com.wire requires the Google Play Store, but it is missing.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/WireApplication: startup:application.onCreate.begin
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at eu1.a(Unknown Source)
	at a85.<init>(Unknown Source)
	at t70.a(Unknown Source)
	at jl6.getValue(Unknown Source)
	at jl6.a(Unknown Source)
	at h11.a(Unknown Source)
	at jl6.getValue(Unknown Source)
	at jl6.a(Unknown Source)
	at xv1.a(Unknown Source)
	at ysm.d(Unknown Source)
	at b0.a(Unknown Source)
	at jl6.getValue(Unknown Source)
	at jl6.a(Unknown Source)
	at com.wire.android.WireApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/WireActivity: startup:activity.onCreate.begin
droid-crash: start com.wire.android.ui.WireActivity: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at eu1.a(Unknown Source)
	at a85.<init>(Unknown Source)
	at t70.a(Unknown Source)
	at jl6.getValue(Unknown Source)
	at jl6.a(Unknown Source)
	at pn0.a(Unknown Source)
	at jl6.getValue(Unknown Source)
	at jl6.a(Unknown Source)
	at pn0.a(Unknown Source)
	at jl6.getValue(Unknown Source)
	at jl6.a(Unknown Source)
	at m12.a(Unknown Source)
	at jl6.getValue(Unknown Source)
	at jl6.a(Unknown Source)
	at lq6.a(Unknown Source)
	at jl6.getValue(Unknown Source)
	at jl6.a(Unknown Source)
	at com.wire.android.ui.WireActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

D/ProfileInstaller: Installing profile for com.wire
```
