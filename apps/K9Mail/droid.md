# Android-lite: K9Mail

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 12280 classes
ctorfix: 181 interface-method calls fixed in 96 classes
ctorfix: 10 super calls on indirect superinterfaces routed through a direct one in 8 classes
ctorfix: 2256 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 730 with too small a max stack
ctorfix: 2262 constructors put back in 2211 classes
app classes: 12498 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 15
compat: 30 missing methods rewritten, 13 without helper, 31 classes absent from the rt
java resources: 27 files from the APK added to app.jar
coverage: 97.7% (60349 of 61785 framework uses), 137 missing classes, 316 missing members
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

## Hung: where the main thread was stuck
    droid-watch: step 'start' running 30 s, heap 2046 of 2048 MB; main thread RUNNABLE
    	at app//android.view.View.requestLayout(View.java:532)
    	at app//android.view.View.requestLayout(View.java:532)
    	at app//android.view.View.requestLayout(View.java:532)
    	at app//android.view.ViewGroup.lab$addViewInner(ViewGroup.java:93)
    	at app//android.view.ViewGroup.addView(ViewGroup.java:79)
    	at app//android.view.ViewGroup.addView(ViewGroup.java:78)
    	at app//android.view.Window.setContentView(Window.java:214)
    	at app//android.view.Window.setContentView(Window.java:213)
    	at app//androidx.appcompat.app.AppCompatDelegateImpl.ensureSubDecor(Unknown Source)
    	at app//androidx.appcompat.app.AppCompatActivity.findViewById(Unknown Source)
    	at app//androidx.core.splashscreen.SplashScreen$Impl31.setKeepOnScreenCondition(Unknown Source)
    	at app//net.thunderbird.app.common.MainActivity.onCreate(Unknown Source)
    	at app//android.app.Activity.performCreate(Activity.java:80)
    	at app//lab.droid.Droid$9.run(Droid.java:147)
    	at app//lab.droid.Droid.guard(Droid.java:270)
    	at app//lab.droid.Droid.launch(Droid.java:134)
    	at app//lab.droid.Droid.finished(Droid.java:161)
    	at app//android.app.Activity$2.run(Activity.java:252)
    	at app//lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
    	at app//lab.droid.headless.Main.main(Main.java:24)

## Linux test run (headless Android-lite)
exit 1
	at net.thunderbird.app.common.MainActivity$onCreate$1.invokeSuspend(Unknown Source)
	at net.thunderbird.app.common.MainActivity$onCreate$1.invoke(Unknown Source)
	at kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapConcat$$inlined$map$1$2.emit(Unknown Source)
	at kotlinx.coroutines.flow.StateFlowImpl.collect(Unknown Source)
	at kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapConcat$$inlined$map$1.collect(Unknown Source)
	at kotlinx.coroutines.flow.FlowKt.collect(Unknown Source)
	at androidx.lifecycle.BlockRunner$cancel$1.invokeSuspend(Unknown Source)
	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.resumeWith(Unknown Source)
	at kotlinx.coroutines.internal.InlineList.resumeCancellableWithInternal(Unknown Source)
	at kotlinx.coroutines.AbstractCoroutine.start(Unknown Source)
	at kotlinx.coroutines.JobKt.launch(Unknown Source)
	at kotlinx.coroutines.JobKt.launch$default(Unknown Source)
	at kotlinx.coroutines.flow.FlowKt.launchIn(Unknown Source)
	at net.thunderbird.app.common.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.finished(Droid.java:161)
	at android.app.Activity$2.run(Activity.java:252)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at lab.droid.headless.Main.main(Main.java:24)

D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...

Exception: java.lang.OutOfMemoryError thrown from the UncaughtExceptionHandler in thread "droid-watch"

Exception: java.lang.OutOfMemoryError thrown from the UncaughtExceptionHandler in thread "main"

Exception: java.lang.OutOfMemoryError thrown from the UncaughtExceptionHandler in thread "process reaper"

Exception: java.lang.OutOfMemoryError thrown from the UncaughtExceptionHandler in thread "DefaultDispatcher-worker-5"

Exception: java.lang.OutOfMemoryError thrown from the UncaughtExceptionHandler in thread "DefaultDispatcher-worker-2"

Exception: java.lang.OutOfMemoryError thrown from the UncaughtExceptionHandler in thread "DefaultDispatcher-worker-3"

Exception: java.lang.OutOfMemoryError thrown from the UncaughtExceptionHandler in thread "DefaultDispatcher-worker-4"

Exception: java.lang.OutOfMemoryError thrown from the UncaughtExceptionHandler in thread "DefaultDispatcher-worker-1"

## Not covered yet: Android parts the app called while running (calls)
- android.content.IntentFilter.match() (1)

## Errors the runtime caught (the app kept going)
- start app.k9mail.feature.launcher.FeatureLauncherActivity: java.lang.IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component net.thunderbird.app.common.MainActi (112700)
- start app.k9mail.feature.launcher.FeatureLauncherActivity (again, x2): java.lang.IllegalStateException: State must be at least 'CREATED' to be moved to 'DESTROYED' in component net.thunderbird.app.com (2)
- start app.k9mail.feature.launcher.FeatureLauncherActivity: java.lang.RuntimeException: can't create activity app.k9mail.feature.launcher.FeatureLauncherActivity (1)
