# Android-lite: ElementX

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 297 files in the APK, 0 under names that start with a dot
dex2jar: 4 dex files -> 26363 classes
ctorfix: 436 interface-method calls fixed in 240 classes
ctorfix: 38 super calls on indirect superinterfaces routed through a direct one in 34 classes
ctorfix: 5746 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 15500 shared return tails copied onto their paths in 2473 methods
ctorfix: 4 methods with mixed-up value kinds repaired, 1287 with too small a max stack, 1169 new arrays given a slot of their own
ctorfix: 5758 constructors put back in 5724 classes
app classes: 26593 (dropped 10 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 19; native methods with no stand-in: 2202
compat: 59 missing methods rewritten, 4 without helper, 7 classes absent from the rt
java resources: 198 files from the APK added to app.jar
coverage: 97.5% (46171 of 47358 framework uses), 152 missing classes, 192 missing members
type limit: already in MobiVM's compiler
sootcheck: 27237 classes, 125961 methods read, 2 MobiVM can't read (first: io.element.android.libraries.matrix.impl.spaces.RustLeaveSpaceHandle$1 java.lang.Object invokeSuspend(java.lang.Object): soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.app.ActivityManager$RunningServiceInfo doesn't have field foreground : boolean; failed to resolve in superclasses and interfacesLooking in android.app.ActivityManager$RunningServiceInfo which has fields []
Looking in java.lang.Object which has fields []
)
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.hardware.HardwareBuffer (70)
- android.media.MediaDrm (41)
- android.graphics.Gainmap (32)
- android.media.metrics.MediaItemInfo$Builder (28)
- android.media.ImageWriter (27)
- android.media.MediaParser (27)
- android.media.metrics.EditingEndedEvent$Builder (24)
- android.app.ApplicationExitInfo (22)
- android.opengl.GLException (19)
- android.media.EncoderProfiles$VideoProfile (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.AudioRecordingConfiguration (16)
- android.view.FrameMetrics (16)
- android.view.textclassifier.TextClassification (16)
- android.media.MediaMuxer (15)
- android.net.http.UrlResponseInfo (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.os.SharedMemory (13)
- android.graphics.Movie (12)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (12)
- android.media.EncoderProfiles$AudioProfile (12)
- android.opengl.EGL15 (12)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 4 classes
stack sizes recomputed in 4 classes; verify: 0 of 125961 app methods have code the JVM cannot map
autostub: 216 classes generated (173 overrides inherited from the runtime), 198 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.lang.ClassValue)

## Linux test run (headless Android-lite)
exit 0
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

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start io.element.android.x.MainActivity: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
- Application.onCreate: androidx.startup.StartupException: java.lang.UnsatisfiedLinkError: no matrix_sdk_ffi in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
