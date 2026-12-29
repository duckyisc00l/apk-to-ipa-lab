# Android-lite: wElementX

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
app classes: 26515 (dropped 10 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 19; native methods with no stand-in: 2207
compat: 59 missing methods rewritten, 4 without helper, 7 classes absent from the rt
java resources: 197 files from the APK added to app.jar
coverage: 97.9% (46048 of 47048 framework uses), 130 missing classes, 154 missing members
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
stack sizes recomputed in 4 classes; verify: 0 of 126198 app methods have code the JVM cannot map
autostub: 189 classes generated (135 overrides inherited from the runtime), 160 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 2 (java.lang.ClassValue, javax.inject.Provider)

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

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.net.ConnectivityManager.getDefaultProxy()

## App errors (first line of each)
- droid-crash: Application.onCreate: androidx.startup.StartupException: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-aarch64/libjnidispatch.so) not found in resource path ([file:/home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/rt-headless/, file:/home/runner/work/apk-to-ip
- E/ComposeInternal: Error was captured in composition.
- droid-crash: start io.element.android.x.MainActivity: java.lang.NoClassDefFoundError: Could not initialize class com.sun.jna.Native
- droid-crash: layout: java.lang.NoClassDefFoundError: Could not initialize class com.sun.jna.Native
- droid-crash: layout (again, x2): java.lang.NoClassDefFoundError: Could not initialize class com.sun.jna.Native
- droid-crash: layout (again, x3): java.lang.NoClassDefFoundError: Could not initialize class com.sun.jna.Native

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.7 ms, 7 views measured
- one-view relayout: 0.63 ms, 7 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.element.android.x density 3.0 screen 1170x2289
D/Sentry: io.sentry.auto-init read: false
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: Conscrypt replaced by the platform TLS
droid-missing: android.net.ConnectivityManager.getDefaultProxy()
droid-crash: Application.onCreate: androidx.startup.StartupException: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-aarch64/libjnidispatch.so) not found in resource path ([file:/home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/rt-headless/, file:/home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/app.jar])
	at androidx.startup.AppInitializer.doInitialize(Unknown Source)
	at androidx.startup.AppInitializer.doInitialize(Unknown Source)
	at io.element.android.x.ElementXApplication.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:140)
	at lab.droid.Droid.guard(Droid.java:385)
	at lab.droid.Droid.boot(Droid.java:140)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:66)
Caused by: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-aarch64/libjnidispatch.so) not found in resource path ([file:/home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/rt-headless/, file:/home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/app.jar])
	at com.sun.jna.Native.loadNativeDispatchLibraryFromClasspath(Unknown Source)
	at com.sun.jna.Native.loadNativeDispatchLibrary(Unknown Source)
	at com.sun.jna.Native.<clinit>(Unknown Source)
	at com.sun.jna.Structure.setAlignType(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)
	at com.sun.jna.Structure.<init>(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- android.net.ConnectivityManager.getDefaultProxy() (2)

## Errors the runtime caught (the app kept going)
- Application.onCreate: androidx.startup.StartupException: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-aarch64/libjnidispatch.so) not found in resource path ([file:/home/runner/wor (3)
- start io.element.android.x.MainActivity: java.lang.NoClassDefFoundError: Could not initialize class com.sun.jna.Native (2)
- layout: java.lang.NoClassDefFoundError: Could not initialize class com.sun.jna.Native (2)
- layout (again, x3): java.lang.NoClassDefFoundError: Could not initialize class com.sun.jna.Native (2)
- layout (again, x2): java.lang.NoClassDefFoundError: Could not initialize class com.sun.jna.Native (2)
