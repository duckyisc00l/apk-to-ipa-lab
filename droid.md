# Android-lite: Amethyst

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 192 files in the APK, 0 under names that start with a dot
own APK kept for native code: 7.3M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
Detail Error Information in File ./classes2-error.zip
dex2jar: 3 dex files -> 28200 classes
ctorfix: 358 interface-method calls fixed in 181 classes
ctorfix: static initialiser taken out of 1 annotation types (0 reads of their fields redirected)
ctorfix: 4855 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 36110 shared return tails copied onto their paths in 5475 methods
ctorfix: 5 methods with mixed-up value kinds repaired, 994 with too small a max stack, 1467 new arrays given a slot of their own
ctorfix: 4863 constructors put back in 4822 classes
app classes: 28443 (dropped 9 that the runtime provides)
native methods given Java bodies: 22; library loads routed: 6; native methods with no stand-in: 285
compat: 55 missing methods rewritten, 2 without helper, 2 classes absent from the rt
java resources: 137 files from the APK added to app.jar
coverage: 97.0% (42399 of 43721 framework uses), 272 missing classes, 185 missing members
sootcheck: 28246 of 29087 classes (time limit), 126598 methods read, 1 MobiVM can't read (first: yf java.lang.Object a(): soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.graphics.BitmapFactory$Options doesn't have field inPreferredColorSpace : android.graphics.ColorSpace; failed to resolve in superclasses and interfacesLooking in android.graphics.BitmapFactory$Options which has fields [<android.graphics.BitmapFactory$Options: boolean inJustDecodeBounds>, <android.graphics.BitmapFactory$Options: boolean inScaled>, <android.graphics.BitmapFactory$Options: boolean inMutable>, <android.graphics.BitmapFactory$Options: boolean inDither>, <android.graphics.BitmapFactory$Options: boolean inPurgeable>, <android.graphics.BitmapFactory$Options: boolean inInputShareable>, <android.graphics.BitmapFactory$Options: boolean inPreferQualityOverSpeed>, <android.graphics.BitmapFactory$Options: boolean inPremultiplied>, <android.graphics.BitmapFactory$Options: int inSampleSize>, <android.graphics.BitmapFactory$Options: int inDensity>, <android.graphics.BitmapFactory$Options: int inTargetDensity>, <android.graphics.BitmapFactory$Options: int inScreenDensity>, <android.graphics.BitmapFactory$Options: int outWidth>, <android.graphics.BitmapFactory$Options: int outHeight>, <android.graphics.BitmapFactory$Options: android.graphics.Bitmap$Config inPreferredConfig>, <android.graphics.BitmapFactory$Options: android.graphics.Bitmap$Config outConfig>, <android.graphics.BitmapFactory$Options: android.graphics.Bitmap inBitmap>, <android.graphics.BitmapFactory$Options: java.lang.String outMimeType>, <android.graphics.BitmapFactory$Options: byte[] inTempStorage>, <android.graphics.BitmapFactory$Options: boolean mCancel>]
Looking in java.lang.Object which has fields []
)
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.health.connect.datatypes.NutritionRecord (87)
- android.health.connect.datatypes.NutritionRecord$Builder (45)
- android.media.MediaMuxer (39)
- android.media.MediaDrm (37)
- android.opengl.GLException (19)
- android.graphics.Movie (18)
- android.media.EncoderProfiles$VideoProfile (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.AudioRecordingConfiguration (16)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (14)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.media.ImageWriter (13)
- android.os.SharedMemory (13)
- android.app.RemoteAction (12)
- android.media.EncoderProfiles$AudioProfile (12)
- android.view.textclassifier.TextClassification (12)
- android.app.Notification$ProgressStyle (11)
- android.health.connect.datatypes.BloodPressureRecord (11)
- android.health.connect.datatypes.ExerciseSessionRecord (10)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (8)
- android.health.connect.datatypes.Metadata$Builder (8)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 130409 app methods have code the JVM cannot map
lx: translated and assembled on Linux (45M for both iPhone and Simulator)
autostub: 334 classes generated (318 overrides inherited from the runtime), 191 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.nio.file.Files)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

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
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.06 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.vitorpamplona.amethyst density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/UiSettingsStore: Error reading DataStore preferences: lateinit property instance has not been initialized
W/PrivacyLockSettings: Could not read the privacy lock settings
bj5: lateinit property instance has not been initialized
	at p3h.x(Unknown Source)
	at qxd.f(Unknown Source)
	at eb.w(Unknown Source)
	at eb.c(Unknown Source)
	at tkq.w(Unknown Source)
	at tkq.n(Unknown Source)
	at itb.T(Unknown Source)
	at fob.b1(Unknown Source)
	at tkq.w(Unknown Source)
	at tkq.n(Unknown Source)
	at ff6.a(Unknown Source)
	at mt1.w(Unknown Source)
	at mt1.n(Unknown Source)
	at o67.a(Unknown Source)
	at oc5.D(Unknown Source)
	at v46.w(Unknown Source)
	at v46.n(Unknown Source)
	at p67.w(Unknown Source)
	at p67.c(Unknown Source)
	at o4o.b(Unknown Source)
	at k62.w(Unknown Source)
	at k62.c(Unknown Source)
	at oz2.i0(Unknown Source)
	at v46.w(Unknown Source)
	at v46.n(Unknown Source)
	at itb.T(Unknown Source)
	at fob.b1(Unknown Source)
	at aha.z(Unknown Source)
	at aha.k0(Unknown Source)
	at sxm.w(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
missing parts: 0 Android parts called but not translated; 9 native libraries; 97.0% of Android uses covered
