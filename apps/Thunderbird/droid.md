# Android-lite: Thunderbird

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 2 dex files -> 12295 classes
ctorfix: 181 interface-method calls fixed in 96 classes
ctorfix: 10 super calls on indirect superinterfaces routed through a direct one in 8 classes
ctorfix: 2253 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 729 with too small a max stack
ctorfix: 2259 constructors put back in 2208 classes
app classes: 12514 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 15
compat: 30 missing methods rewritten, 13 without helper, 31 classes absent from the rt
java resources: 27 files from the APK added to app.jar
coverage: 97.7% (60388 of 61824 framework uses), 137 missing classes, 316 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.hardware.camera2.CameraCharacteristics (83)
- android.hardware.camera2.CaptureResult (36)
- android.hardware.camera2.CaptureRequest (35)
- android.app.SearchableInfo (31)
- android.graphics.SurfaceTexture (31)
- android.provider.DocumentsContract (29)
- android.hardware.camera2.CameraAccessException (25)
- android.hardware.camera2.CameraDevice (23)
- android.hardware.camera2.CameraManager (17)
- android.media.EncoderProfiles$VideoProfile (17)
- android.graphics.Movie (16)
- android.view.textclassifier.TextClassification (16)
- android.media.Image (15)
- android.view.inputmethod.InputConnectionWrapper (15)
- android.media.CamcorderProfile (14)
- android.hardware.camera2.params.OutputConfiguration (13)
- android.media.MediaDrm (13)
- android.app.ActivityOptions (12)
- android.hardware.camera2.params.StreamConfigurationMap (12)
- android.media.EncoderProfiles$AudioProfile (12)
- android.media.Image$Plane (12)
- android.media.ImageReader (12)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 189 classes generated (161 overrides inherited from the runtime), 311 members added

## Linux test run (headless Android-lite)
exit 0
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
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.thunderbird.android density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.IncompatibleClassChangeError: class io.ktor.util.pipeline.PipelinePhaseRelation$Last cannot inherit from final class org.slf4j.helpers.Util
	at java.base/java.lang.ClassLoader.defineClass1(Native Method)
	at java.base/java.lang.ClassLoader.defineClass(ClassLoader.java:1017)
	at java.base/java.security.SecureClassLoader.defineClass(SecureClassLoader.java:150)
	at java.base/jdk.internal.loader.BuiltinClassLoader.defineClass(BuiltinClassLoader.java:862)
	at java.base/jdk.internal.loader.BuiltinClassLoader.findClassOnClassPathOrNull(BuiltinClassLoader.java:760)
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClassOrNull(BuiltinClassLoader.java:681)
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:639)
	at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	at io.ktor.util.pipeline.Pipeline.findPhase(Unknown Source)
	at io.ktor.util.pipeline.Pipeline.intercept(Unknown Source)
	at io.ktor.client.HttpClient.<init>(Unknown Source)
	at net.thunderbird.core.featureflag.data.RemoteFeatureFlagCatalogDataSource.<init>(Unknown Source)
	at net.thunderbird.core.common.state.debug.StateDiffer$$ExternalSyntheticLambda2.invoke(Unknown Source)
	at org.koin.core.instance.InstanceFactory.create(Unknown Source)
	at org.koin.core.instance.SingleInstanceFactory.create(Unknown Source)
	at org.koin.core.instance.SingleInstanceFactory.get(Unknown Source)
	at org.koin.core.scope.Scope.resolveFromContext(Unknown Source)
	at org.koin.core.scope.Scope.resolveInstance(Unknown Source)
	at org.koin.core.scope.Scope.resolve(Unknown Source)
	at net.thunderbird.core.common.state.debug.StateDiffer$$ExternalSyntheticLambda2.invoke(Unknown Source)
	at org.koin.core.instance.InstanceFactory.create(Unknown Source)
	at org.koin.core.instance.SingleInstanceFactory.create(Unknown Source)
	at org.koin.core.instance.SingleInstanceFactory.get(Unknown Source)
	at org.koin.core.scope.Scope.resolveFromContext(Unknown Source)
	at org.koin.core.scope.Scope.resolveInstance(Unknown Source)
	at org.koin.core.scope.Scope.resolve(Unknown Source)
	at okio.FileSystem$$ExternalSyntheticOutline3.m(Unknown Source)
	at net.thunderbird.core.common.state.debug.StateDiffer$$ExternalSyntheticLambda2.invoke(Unknown Source)
	at org.koin.core.instance.InstanceFactory.create(Unknown Source)
	at org.koin.core.instance.SingleInstanceFactory.create(Unknown Source)
	at org.koin.core.instance.SingleInstanceFactory.get(Unknown Source)
	at org.koin.core.scope.Scope.resolveFromContext(Unknown Source)
	at org.koin.core.scope.Scope.resolveInstance(Unknown Source)
	at org.koin.core.scope.Scope.resolve(Unknown Source)
	at net.thunderbird.core.common.state.debug.StateDiffer$$ExternalSyntheticLambda2.invoke(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- Application.onCreate: java.lang.IncompatibleClassChangeError: class io.ktor.util.pipeline.PipelinePhaseRelation$Last cannot inherit from final class org.slf4j.helpers.Util (2)
- start net.thunderbird.app.common.MainActivity: java.lang.IncompatibleClassChangeError: class io.ktor.util.pipeline.PipelinePhaseRelation$Last cannot inherit from final class org.slf4j.helpers.Util (1)
