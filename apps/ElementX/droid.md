# Android-lite: ElementX

android.jar: /tmp/android-34.jar
assets: 288 files in the APK, 0 under names that start with a dot
own APK kept for native code: 18M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 4 dex files -> 26282 classes
ctorfix: 450 interface-method calls fixed in 246 classes
ctorfix: 42 super calls on indirect superinterfaces routed through a direct one in 38 classes
ctorfix: 5763 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 13282 shared return tails copied onto their paths in 2441 methods
ctorfix: 2 methods with mixed-up value kinds repaired, 789 with too small a max stack, 1188 new arrays given a slot of their own
ctorfix: 5775 constructors put back in 5740 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 26513 (dropped 12 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 19; native methods with no stand-in: 2207
compat: 59 missing methods rewritten, 4 without helper, 7 classes absent from the rt
java resources: 197 files from the APK added to app.jar
coverage: 97.9% (46074 of 47048 framework uses), 122 missing classes, 154 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 27157 classes, 126194 methods read, 2 MobiVM can't read (first: io.sentry.android.core.DefaultAndroidEventProcessor void processNonCachedEvent(io.sentry.SentryBaseEvent,io.sentry.Hint): soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.content.pm.PackageInfo doesn't have field requestedPermissionsFlags : int[]; failed to resolve in superclasses and interfacesLooking in android.content.pm.PackageInfo which has fields [<android.content.pm.PackageInfo: android.os.Parcelable$Creator CREATOR>, <android.content.pm.PackageInfo: java.lang.String packageName>, <android.content.pm.PackageInfo: java.lang.String versionName>, <android.content.pm.PackageInfo: java.lang.String sharedUserId>, <android.content.pm.PackageInfo: int versionCode>, <android.content.pm.PackageInfo: int baseRevisionCode>, <android.content.pm.PackageInfo: long firstInstallTime>, <android.content.pm.PackageInfo: long lastUpdateTime>, <android.content.pm.PackageInfo: android.content.pm.ApplicationInfo applicationInfo>, <android.content.pm.PackageInfo: android.content.pm.ActivityInfo[] activities>, <android.content.pm.PackageInfo: java.lang.String[] requestedPermissions>, <android.content.pm.PackageInfo: android.content.pm.Signature[] signatures>, <android.content.pm.PackageInfo: android.content.pm.SigningInfo signingInfo>]
Looking in java.lang.Object which has fields []
)
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.hardware.HardwareBuffer (70)
- android.media.MediaDrm (41)
- android.graphics.Gainmap (32)
- android.media.ImageWriter (27)
- android.media.MediaParser (27)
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
- android.media.EncoderProfiles$AudioProfile (12)
- android.hardware.SyncFence (11)
- android.media.ImageWriter$Builder (11)
- android.opengl.EGL15 (11)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (10)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 4 classes
stack sizes recomputed in 4 classes; verify: 0 of 126194 app methods have code the JVM cannot map
lx: translated and assembled on Linux (194M for both iPhone and Simulator)
autostub: 176 classes generated (120 overrides inherited from the runtime), 160 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 4 (java.lang.ClassValue, javax.inject.Provider, java.lang.StackWalker, java.lang.StackWalker$Option)
