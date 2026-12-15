SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## App errors (first line of each)
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no jniMaplibreNativeC in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Exploring (taps on the app's screens)
- tap 'Welcome to' -> the screen changed
- tap 'OpenStreetMap' -> nothing changed
- tap 'the free wiki world map' -> nothing changed
- tap 'Next' -> the screen changed
- tap 'StreetComplete makes it easy t' -> nothing changed
- tap 'OpenStreetMap.' -> nothing changed
- tap 'It automatically looks for mis' -> nothing changed
- tap 'vicinity: bicycle lanes, house' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 7 views measured
- one-view relayout: 0.10 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.westnordost.streetcomplete density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no jniMaplibreNativeC in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at org.bytedeco.javacpp.Loader.loadLibrary(Unknown Source)
	at org.bytedeco.javacpp.Loader.load(Unknown Source)
	at org.bytedeco.javacpp.Loader.load(Unknown Source)
	at org.bytedeco.javacpp.Loader.load(Unknown Source)
	at org.maplibre.nativeffi.internal.javacpp.MaplibreNativeC.<clinit>(Unknown Source)
	at org.maplibre.nativeffi.NativeAccess.ensureLoaded(Unknown Source)
	at org.maplibre.compose.map.MapRuntimeKt.createMapRuntime$default(Unknown Source)
	at de.westnordost.streetcomplete.AndroidModuleKt.androidModule$lambda$0$13(Unknown Source)
	at de.westnordost.streetcomplete.AndroidModuleKt.$r8$lambda$l7ozxnd9FgaGDW1TZ_4XkOiYs04(Unknown Source)
	at com.charleskorn.kaml.YamlMap$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at org.koin.core.instance.InstanceFactory.create(Unknown Source)
	at org.koin.core.instance.SingleInstanceFactory.create(Unknown Source)
	at org.koin.core.instance.SingleInstanceFactory.get(Unknown Source)
	at org.koin.core.scope.Scope.resolveFromContext(Unknown Source)
	at org.koin.core.scope.Scope.resolveInstance(Unknown Source)
	at org.koin.core.scope.Scope.resolve(Unknown Source)
	at de.westnordost.streetcomplete.AndroidModuleKt.androidModule$lambda$0$21(Unknown Source)
	at de.westnordost.streetcomplete.AndroidModuleKt.$r8$lambda$7UzrEHUZIuAFF8FyNfqsDEfgPdY(Unknown Source)
	at com.charleskorn.kaml.YamlMap$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at org.koin.core.instance.InstanceFactory.create(Unknown Source)
	at org.koin.core.instance.InstanceFactory.get(Unknown Source)
	at org.koin.core.scope.Scope.resolveFromContext(Unknown Source)
	at org.koin.core.scope.Scope.resolveInstance(Unknown Source)
	at org.koin.core.scope.Scope.resolve(Unknown Source)
	at de.westnordost.streetcomplete.CommonModuleKt.commonModule$lambda$0$18(Unknown Source)
	at de.westnordost.streetcomplete.CommonModuleKt.$r8$lambda$GTCJQ_Ln6B7d6RBvCE1BnLt2p1c(Unknown Source)
	at de.westnordost.streetcomplete.CommonModuleKt$$ExternalSyntheticLambda6.invoke(Unknown Source)
	at org.koin.core.instance.InstanceFactory.create(Unknown Source)
	at org.koin.core.instance.SingleInstanceFactory.create(Unknown Source)
	at org.koin.core.instance.SingleInstanceFactory.get(Unknown Source)
	at org.koin.core.scope.Scope.resolveFromContext(Unknown Source)
	at org.koin.core.scope.Scope.resolveInstance(Unknown Source)
	at org.koin.core.scope.Scope.resolve(Unknown Source)
	at androidx.work.impl.model.WorkSpec$$ExternalSyntheticLambda0.m(Unknown Source)
	at de.westnordost.streetcomplete.CommonModuleKt.commonModule$lambda$0$19(Unknown Source)
	at de.westnordost.streetcomplete.CommonModuleKt.$r8$lambda$L5CPj37EaMuMIss18ApvdjOcEB0(Unknown Source)
	at de.westnordost.streetcomplete.CommonModuleKt$$ExternalSyntheticLambda6.invoke(Unknown Source)
	at org.koin.core.instance.InstanceFactory.create(Unknown Source)
	at org.koin.core.instance.SingleInstanceFactory.create(Unknown Source)
	at org.koin.core.instance.SingleInstanceFactory.get(Unknown Source)
	at org.koin.core.scope.Scope.resolveFromContext(Unknown Source)
	at org.koin.core.scope.Scope.resolveInstance(Unknown Source)
	at org.koin.core.scope.Scope.resolve(Unknown Source)
	at de.westnordost.streetcomplete.CommonModuleKt.commonModule$lambda$0$9(Unknown Source)
	at de.westnordost.streetcomplete.CommonModuleKt.$r8$lambda$kbjpOFvGSSDUgFSr6eIPEIW9bIM(Unknown Source)
	at de.westnordost.streetcomplete.CommonModuleKt$$ExternalSyntheticLambda1.invoke(Unknown Source)
	at org.koin.core.instance.InstanceFactory.create(Unknown Source)
	at org.koin.core.instance.SingleInstanceFactory.create(Unknown Source)
	at org.koin.core.instance.SingleInstanceFactory.get(Unknown Source)
	at org.koin.core.scope.Scope.resolveFromContext(Unknown Source)
	at org.koin.core.scope.Scope.resolveInstance(Unknown Source)
	at org.koin.core.scope.Scope.resolve(Unknown Source)
	at de.westnordost.streetcomplete.CommonModuleKt.commonModule$lambda$0$2(Unknown Source)
	at de.westnordost.streetcomplete.CommonModuleKt.$r8$lambda$ADQoA8gBpkoGZpa_pV1SrAe4jz4(Unknown Source)
	at de.westnordost.streetcomplete.CommonModuleKt$$ExternalSyntheticLambda8.invoke(Unknown Source)
	at org.koin.core.instance.InstanceFactory.create(Unknown Source)
	at org.koin.core.instance.InstanceFactory.get(Unknown Source)
	at org.koin.core.scope.Scope.resolveFromContext(Unknown Source)
	at org.koin.core.scope.Scope.resolveInstance(Unknown Source)
	at org.koin.core.scope.Scope.resolve(Unknown Source)
	at org.koin.core.scope.Scope.get(Unknown Source)
	at de.westnordost.streetcomplete.StreetCompleteApplication$special$$inlined$inject$default$3.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at de.westnordost.streetcomplete.StreetCompleteApplication.getApplicationInitializer(Unknown Source)
	at de.westnordost.streetcomplete.StreetCompleteApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:83)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.start(Droid.java:83)
	at lab.droid.headless.Main.main(Main.java:45)
Caused by: java.lang.UnsatisfiedLinkError: Could not find jniMaplibreNativeC in class, module, and library paths.
	... 69 more

D/ProfileInstaller: Installing profile for de.westnordost.streetcomplete
```
