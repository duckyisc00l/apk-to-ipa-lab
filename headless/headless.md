SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## App errors (first line of each)
- droid-crash: Application.onCreate: com.facebook.soloader.z: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: wrong ELF class: ELFCLASS32 (Possible caus
- droid-crash: uncaught on main: java.lang.NoClassDefFoundError: Could not initialize class com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsCxxInterop
- droid-crash: uncaught on main: java.lang.NullPointerException
- droid-crash: uncaught on main (again, x2): java.lang.NullPointerException

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.07 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.rogeriodocarmo.miroji density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/SoLoader: Initializing SoLoader: 0
W/SoLoader: Recording new base apk path: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/base.apk
Previously recorded 0 base apk paths.
I/SoLoader: Preparing SO source: DirectorySoSource[root = /vendor/lib64 flags = 2]
I/SoLoader: Preparing SO source: DirectorySoSource[root = /system/lib64 flags = 2]
I/SoLoader: Preparing SO source: DirectApkSoSource[root = [/home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/base.apk!/lib/arm64-v8a]]
I/SoLoader: Preparing SO source: ApplicationSoSource[DirectorySoSource[root = /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle flags = 0]]
I/SoLoader: init finish: 4 SO sources prepared
W/SoLoader: SoLoader initialized: 8
W/SoLoader: Running a recovery step for libreactnative.so due to com.facebook.soloader.z: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: wrong ELF class: ELFCLASS32 (Possible cause: can't load ARM .so on a AMD 64 platform)
W/soloader.recovery.CheckBaseApkExists: Base apk exists: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/base.apk
W/SoLoader: Running a recovery step for libreactnative.so due to com.facebook.soloader.z: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: wrong ELF class: ELFCLASS32 (Possible cause: can't load ARM .so on a AMD 64 platform)
E/SoLoader: Checking /data/app missing libraries.
E/SoLoader: Successfully recovered from /data/app disk failure.
W/SoLoader: Running a recovery step for libreactnative.so due to com.facebook.soloader.z: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: wrong ELF class: ELFCLASS32 (Possible cause: can't load ARM .so on a AMD 64 platform)
E/SoLoader: Checking /data/data missing libraries.
E/SoLoader: No libraries missing from unpacking so paths while recovering /data/data failure
E/SoLoader: Reunpacking NonApk UnpackingSoSources due to com.facebook.soloader.z: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: wrong ELF class: ELFCLASS32 (Possible cause: can't load ARM .so on a AMD 64 platform), retrying for specific library libreactnative.so
W/SoLoader: Running a recovery step for libreactnative.so due to com.facebook.soloader.z: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: wrong ELF class: ELFCLASS32 (Possible cause: can't load ARM .so on a AMD 64 platform)
W/SoLoader: Running a recovery step for libreactnative.so due to com.facebook.soloader.z: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: wrong ELF class: ELFCLASS32 (Possible cause: can't load ARM .so on a AMD 64 platform)
W/SoLoader: Failed to recover
droid-crash: Application.onCreate: com.facebook.soloader.z: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: wrong ELF class: ELFCLASS32 (Possible cause: can't load ARM .so on a AMD 64 platform)
	at com.facebook.soloader.D.b(Unknown Source)
	at com.facebook.soloader.f.g(Unknown Source)
	at com.facebook.soloader.f.d(Unknown Source)
	at com.facebook.soloader.a.d(Unknown Source)
	at com.facebook.soloader.SoLoader.x(Unknown Source)
	at com.facebook.soloader.SoLoader.g(Unknown Source)
	at com.facebook.soloader.SoLoader.w(Unknown Source)
	at com.facebook.soloader.SoLoader.v(Unknown Source)
	at com.facebook.soloader.SoLoader.y(Unknown Source)
	at com.facebook.soloader.SoLoader.u(Unknown Source)
	at com.facebook.soloader.SoLoader.t(Unknown Source)
	at com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsCxxInterop.<clinit>(Unknown Source)
	at R2.d.a(Unknown Source)
	at R2.b.t(Unknown Source)
	at com.facebook.react.defaults.a.d(Unknown Source)
	at com.facebook.react.defaults.a.c(Unknown Source)
	at com.facebook.react.M.a(Unknown Source)
	at com.rogeriodocarmo.miroji.MainApplication.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:140)
	at lab.droid.Droid.guard(Droid.java:385)
	at lab.droid.Droid.boot(Droid.java:140)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:66)
Caused by: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: wrong ELF class: ELFCLASS32 (Possible cause: can't load ARM .so on a AMD 64 platform)
	at java.base/jdk.internal.loader.NativeLibraries.load(Native Method)
	at java.base/jdk.internal.loader.NativeLibraries$NativeLibraryImpl.open(NativeLibraries.java:388)
	at java.base/jdk.internal.loader.NativeLibraries.loadLibrary(NativeLibraries.java:232)
	at java.base/jdk.internal.loader.NativeLibraries.loadLibrary(NativeLibraries.java:174)
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2394)
	at java.base/java.lang.Runtime.load0(Runtime.java:755)
	at java.base/java.lang.System.load(System.java:1970)
	at lab.natives.Natives.load(Natives.java:39)
	at com.facebook.soloader.y.a(Unknown Source)
	at com.facebook.soloader.o.a(Unknown Source)
	... 22 more

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-crash: uncaught on main: java.lang.NoClassDefFoundError: Could not initialize class com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsCxxInterop
	at R2.d.enableBridgelessArchitecture(Unknown Source)
	at R2.b.f(Unknown Source)
	at g5.a.<clinit>(Unknown Source)
	at h4.m$h.t(Unknown Source)
	at h4.m$h.x(Unknown Source)
	at h4.m$h.u(Unknown Source)
	at h4.m$c.t(Unknown Source)
	at h4.m$c.x(Unknown Source)
	at h4.m$c.u(Unknown Source)
	at Y6.b.a(Unknown Source)
	at V6.H.d(Unknown Source)
	at V6.a.K0(Unknown Source)
	at V6.g.a(Unknown Source)
	at V6.f.a(Unknown Source)
	at V6.g.b(Unknown Source)
	at V6.f.b(Unknown Source)
	at h4.m.F(Unknown Source)
	at h4.m.onCreate(Unknown Source)
	at com.facebook.react.q.onCreate(Unknown Source)
	at com.rogeriodocarmo.miroji.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$11.run(Droid.java:230)
	at lab.droid.Droid.guard(Droid.java:385)
	at lab.droid.Droid.create(Droid.java:214)
	at lab.droid.Droid$10.run(Droid.java:208)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:137)
	at lab.droid.headless.Main.main(Main.java:66)
	Suppressed: X6.h: [z0{Cancelling}@3d1848cc, Dispatchers.Main.immediate]
Caused by: java.lang.ExceptionInInitializerError: Exception com.facebook.soloader.z: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/libreactnative.so: wrong ELF class: ELFCLASS32 (Possible cause: can't load ARM .so on a AMD 64 platform) [in thread "main"]
	at com.facebook.soloader.D.b(Unknown Source)
	at com.facebook.soloader.f.g(Unknown Source)
	at com.facebook.soloader.f.d(Unknown Source)
	at com.facebook.soloader.a.d(Unknown Source)
	at com.facebook.soloader.SoLoader.x(Unknown Source)
	at com.facebook.soloader.SoLoader.g(Unknown Source)
	at com.facebook.soloader.SoLoader.w(Unknown Source)
	at com.facebook.soloader.SoLoader.v(Unknown Source)
	at com.facebook.soloader.SoLoader.y(Unknown Source)
	at com.facebook.soloader.SoLoader.u(Unknown Source)
	at com.facebook.soloader.SoLoader.t(Unknown Source)
	at com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsCxxInterop.<clinit>(Unknown Source)
	at R2.d.a(Unknown Source)
	at R2.b.t(Unknown Source)
	at com.facebook.react.defaults.a.d(Unknown Source)
	at com.facebook.react.defaults.a.c(Unknown Source)
	at com.facebook.react.M.a(Unknown Source)
	at com.rogeriodocarmo.miroji.MainApplication.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:140)
	at lab.droid.Droid.guard(Droid.java:385)
	at lab.droid.Droid.boot(Droid.java:140)
	at lab.droid.Droid.start(Droid.java:58)
	... 1 more

droid-crash: uncaught on main: java.lang.NullPointerException
	at java.base/java.util.Objects.requireNonNull(Objects.java:209)
	at com.facebook.react.u.onResume(Unknown Source)
	at h4.m$l.t(Unknown Source)
	at h4.m$l.x(Unknown Source)
	at h4.m$l.u(Unknown Source)
	at h4.m$c.t(Unknown Source)
	at q5.a.f(Unknown Source)
	at X6.j.b(Unknown Source)
	at Y6.a.b(Unknown Source)
	at Y6.a.d(Unknown Source)
	at V6.H.d(Unknown Source)
	at V6.a.K0(Unknown Source)
	at V6.g.a(Unknown Source)
	at V6.f.a(Unknown Source)
	at V6.g.b(Unknown Source)
	at V6.f.b(Unknown Source)
	at h4.m.F(Unknown Source)
	at h4.m.G(Unknown Source)
	at h4.m.onResume(Unknown Source)
	at com.facebook.react.q.onResume(Unknown Source)
	at android.app.Activity.performResume(Activity.java:128)
	at android.app.Activity.performCreate(Activity.java:111)
	at lab.droid.Droid$11.run(Droid.java:230)
	at lab.droid.Droid.guard(Droid.java:385)
	at lab.droid.Droid.create(Droid.java:214)
	at lab.droid.Droid$10.run(Droid.java:208)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:137)
	at lab.droid.headless.Main.main(Main.java:66)
	Suppressed: X6.h: [z0{Cancelling}@16414e40, Dispatchers.Main.immediate]

droid-crash: uncaught on main (again, x2): java.lang.NullPointerException
D/ProfileInstaller: Installing profile for com.rogeriodocarmo.miroji
```
