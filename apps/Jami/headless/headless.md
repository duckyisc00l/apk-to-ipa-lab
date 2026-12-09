SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.system.Os.setenv()
- system service camera
- android.hardware.camera2.CameraManager$AvailabilityCallback.<init>
- android.media.RingtoneManager.getDefaultUri()
- android.util.AtomicFile.<init>
- android.util.AtomicFile.openRead()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 13 views measured
- one-view relayout: 0.09 ms, 12 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start cx.ring density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/ny0: loadNativeLibrary
droid-missing: android.system.Os.setenv()
W/ny0: System.loadLibrary
droid-missing: system service camera
droid-missing: android.hardware.camera2.CameraManager$AvailabilityCallback.<init>
droid-missing: android.media.RingtoneManager.getDefaultUri()
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-missing: android.util.AtomicFile.<init>
droid-missing: android.util.AtomicFile.openRead()
E/a: Unable to complete device restore; runtime startup deferred
java.lang.NullPointerException: Cannot invoke "java.io.FileInputStream.getChannel()" because "<local0>" is null
	at cz2.b(Unknown Source)
	at cz2.a(Unknown Source)
	at cx.ring.application.a.j(Unknown Source)
	at cx.ring.application.a.b(Unknown Source)
	at c52.onActivityPreCreated(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:79)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

E/a: Unable to complete device restore; runtime startup deferred
java.lang.NullPointerException: Cannot invoke "java.io.FileInputStream.getChannel()" because "<local0>" is null
	at cz2.b(Unknown Source)
	at cz2.a(Unknown Source)
	at cx.ring.application.a.j(Unknown Source)
	at cx.ring.application.a.l(Unknown Source)
	at cx.ring.client.HomeActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/HomeActivity: No conversation Restored
D/HomeActivity: handleIntent: Intent { act=android.intent.action.MAIN cmp=cx.ring/.client.HomeActivity }
E/a: Unable to complete device restore; runtime startup deferred
java.lang.NullPointerException: Cannot invoke "java.io.FileInputStream.getChannel()" because "<local0>" is null
	at cz2.b(Unknown Source)
	at cz2.a(Unknown Source)
	at cx.ring.application.a.j(Unknown Source)
	at cx.ring.application.a.b(Unknown Source)
	at c52.onActivityCreated(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

D/HomeActivity: onStart
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
W/Chip: Do not set the background; Chip manages its own background drawable.
droid-crash: start cx.ring.client.HomeActivity: android.view.InflateException: Error inflating class com.google.android.material.chip.Chip: android.content.res.Resources$NotFoundException: xml color/colorOnSurface is not a bundled XML file
	at android.view.LayoutInflater.createView(LayoutInflater.java:262)
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:221)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:122)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:124)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:124)
	at android.view.LayoutInflater.lab$include(LayoutInflater.java:164)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:119)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:124)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:124)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:103)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:86)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:72)
	at gv1.t1(Unknown Source)
	at androidx.fragment.app.Fragment.I1(Unknown Source)
	at androidx.fragment.app.e.f(Unknown Source)
	at androidx.fragment.app.e.k(Unknown Source)
	at androidx.fragment.app.d.z(Unknown Source)
	at androidx.fragment.app.d.X(Unknown Source)
	at androidx.fragment.app.d.x(Unknown Source)
	at androidx.fragment.app.d.t(Unknown Source)
	at ji1.onStart(Unknown Source)
	at fd.onStart(Unknown Source)
	at cx.ring.client.HomeActivity.onStart(Unknown Source)
	at android.app.Activity.performResume(Activity.java:94)
	at android.app.Activity.performCreate(Activity.java:86)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: android.content.res.Resources$NotFoundException: xml color/colorOnSurface is not a bundled XML file
	at android.content.res.Resources.lab$parser(Resources.java:110)
	at android.content.res.Resources.getXml(Resources.java:114)
	at jl4.j(Unknown Source)
	at xn1.l(Unknown Source)
	at e04.<init>(Unknown Source)
	at com.google.android.material.chip.Chip.<init>(Unknown Source)
	at com.google.android.material.chip.Chip.<init>(Unknown Source)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.Constructor.newInstance(Constructor.java:481)
	at android.view.LayoutInflater.createView(LayoutInflater.java:258)
	... 29 more

D/ProfileInstaller: Installing profile for cx.ring
```
