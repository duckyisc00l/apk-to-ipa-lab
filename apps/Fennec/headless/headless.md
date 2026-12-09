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
- full relayout: 0.0 ms, 3 views measured
- one-view relayout: 0.02 ms, 2 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.mozilla.fennec_fdroid density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Fennec/out/work/rt-headless:/tmp/sqlite-jdbc-3.47.1.0.jar:/tmp/slf4j-api-2.0.16.jar:/tmp/wide/Fennec/out/work/app.jar)
	at com.sun.jna.Native.loadNativeDispatchLibraryFromClasspath(Unknown Source)
	at com.sun.jna.Native.loadNativeDispatchLibrary(Unknown Source)
	at com.sun.jna.Native.<clinit>(Unknown Source)
	at com.sun.jna.Memory.malloc(Unknown Source)
	at com.sun.jna.Memory.<init>(Unknown Source)
	at mozilla.appservices.remotesettings.RemoteSettingsService.<init>(Unknown Source)
	at mozilla.components.support.remotesettings.RemoteSettingsService$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at mozilla.components.support.remotesettings.RemoteSettingsService.getRemoteSettingsService(Unknown Source)
	at org.mozilla.fenix.home.HomeFragment$$ExternalSyntheticLambda37.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.mozilla.fenix.components.Components.getNimbus(Unknown Source)
	at org.mozilla.fenix.components.Components$$ExternalSyntheticLambda3.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.mozilla.fenix.components.Components.getAnalytics(Unknown Source)
	at org.mozilla.fenix.FenixApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: start org.mozilla.fenix.HomeActivity: java.lang.NoClassDefFoundError: Could not initialize class com.sun.jna.Native
	at com.sun.jna.Memory.malloc(Unknown Source)
	at com.sun.jna.Memory.<init>(Unknown Source)
	at mozilla.appservices.remotesettings.RemoteSettingsService.<init>(Unknown Source)
	at mozilla.components.support.remotesettings.RemoteSettingsService$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at mozilla.components.support.remotesettings.RemoteSettingsService.getRemoteSettingsService(Unknown Source)
	at org.mozilla.fenix.home.HomeFragment$$ExternalSyntheticLambda37.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.mozilla.fenix.components.Components.getNimbus(Unknown Source)
	at org.mozilla.fenix.components.Components$$ExternalSyntheticLambda3.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.mozilla.fenix.components.Components.getAnalytics(Unknown Source)
	at org.mozilla.fenix.components.Components$$ExternalSyntheticLambda23.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.mozilla.fenix.components.Components.getCore(Unknown Source)
	at org.mozilla.fenix.perf.StrictModeManager.allowViolation(Unknown Source)
	at org.mozilla.fenix.HomeActivity.attachBaseContext(Unknown Source)
	at android.app.Activity.attach(Activity.java:38)
	at lab.droid.Droid$9.run(Droid.java:144)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Fennec/out/work/rt-headless:/tmp/sqlite-jdbc-3.47.1.0.jar:/tmp/slf4j-api-2.0.16.jar:/tmp/wide/Fennec/out/work/app.jar) [in thread "main"]
	at com.sun.jna.Native.loadNativeDispatchLibraryFromClasspath(Unknown Source)
	at com.sun.jna.Native.loadNativeDispatchLibrary(Unknown Source)
	at com.sun.jna.Native.<clinit>(Unknown Source)
	at com.sun.jna.Memory.malloc(Unknown Source)
	at com.sun.jna.Memory.<init>(Unknown Source)
	at mozilla.appservices.remotesettings.RemoteSettingsService.<init>(Unknown Source)
	at mozilla.components.support.remotesettings.RemoteSettingsService$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at mozilla.components.support.remotesettings.RemoteSettingsService.getRemoteSettingsService(Unknown Source)
	at org.mozilla.fenix.home.HomeFragment$$ExternalSyntheticLambda37.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.mozilla.fenix.components.Components.getNimbus(Unknown Source)
	at org.mozilla.fenix.components.Components$$ExternalSyntheticLambda3.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.mozilla.fenix.components.Components.getAnalytics(Unknown Source)
	at org.mozilla.fenix.FenixApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	... 1 more

```
