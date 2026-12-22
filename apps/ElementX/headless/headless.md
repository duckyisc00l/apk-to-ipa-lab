SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## App errors (first line of each)
- droid-crash: Application.onCreate: androidx.startup.StartupException: java.lang.UnsatisfiedLinkError: no matrix_sdk_ffi in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: start io.element.android.x.MainActivity: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.element.android.x density 3.0 screen 1170x2289
D/Sentry: io.sentry.auto-init read: false
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: androidx.startup.StartupException: java.lang.UnsatisfiedLinkError: no matrix_sdk_ffi in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at androidx.startup.AppInitializer.doInitialize(Unknown Source)
	at androidx.startup.AppInitializer.doInitialize(Unknown Source)
	at io.element.android.x.ElementXApplication.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)
Caused by: java.lang.UnsatisfiedLinkError: no matrix_sdk_ffi in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at org.matrix.rustsdk.Android.<clinit>(Unknown Source)
	at io.element.android.x.initializer.PlatformInitializer.create(Unknown Source)
	... 8 more

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-crash: start io.element.android.x.MainActivity: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at io.element.encrypteddb.SqlCipherDriverFactory.<clinit>(Unknown Source)
	at io.element.android.x.intent.DefaultIntentProvider$MetroFactory.invoke(Unknown Source)
	at dev.zacsweers.metro.internal.DoubleCheck.getValue(Unknown Source)
	at io.element.android.libraries.sessionstorage.impl.DatabaseSessionStore$MetroFactory.invoke(Unknown Source)
	at dev.zacsweers.metro.internal.DoubleCheck.getValue(Unknown Source)
	at io.element.android.libraries.sessionstorage.impl.observer.DefaultSessionObserver$MetroFactory.invoke(Unknown Source)
	at dev.zacsweers.metro.internal.DoubleCheck.getValue(Unknown Source)
	at dev.zacsweers.metro.internal.DoubleCheck.invoke(Unknown Source)
	at io.element.android.features.ftue.impl.state.DefaultFtueService$MetroFactory.invoke(Unknown Source)
	at dev.zacsweers.metro.internal.DoubleCheck.getValue(Unknown Source)
	at io.element.android.x.di.AppGraph$Impl.lockScreenService(Unknown Source)
	at io.element.android.x.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$11.run(Droid.java:209)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)
	at lab.droid.Droid$10.run(Droid.java:187)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:63)

D/ProfileInstaller: Installing profile for io.element.android.x
```
