# Android-lite: TelegramX

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 28 files in the APK, 0 under names that start with a dot
own APK kept for native code: 11M
dex2jar: 3 dex files -> 12141 classes
ctorfix: 1221 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 2014 shared return tails copied onto their paths in 732 methods
ctorfix: 3 methods with mixed-up value kinds repaired, 0 with too small a max stack, 1177 new arrays given a slot of their own
ctorfix: 1229 constructors put back in 1173 classes
app classes: 12341 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 13; native methods with no stand-in: 409
compat: 12 missing methods rewritten, 3 without helper, 3 classes absent from the rt
java resources: 80 files from the APK added to app.jar
coverage: 99.4% (102984 of 103569 framework uses), 70 missing classes, 130 missing members
type limit: already in MobiVM's compiler
sootcheck: 12778 classes, 66460 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.Gainmap (30)
- android.graphics.BitmapRegionDecoder (28)
- android.media.metrics.MediaItemInfo$Builder (28)
- android.media.metrics.EditingEndedEvent$Builder (23)
- android.opengl.GLException (19)
- android.media.AudioRecordingConfiguration (18)
- android.media.EncoderProfiles$VideoProfile (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.MediaMuxer (14)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.media.EncoderProfiles$AudioProfile (12)
- android.media.ImageWriter (12)
- android.drm.DrmManagerClient (11)
- android.media.MediaDrm (11)
- android.gesture.GestureOverlayView (9)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.media.EncoderProfiles (8)
- android.hardware.biometrics.BiometricPrompt$Builder (7)
- android.hardware.camera2.CameraExtensionSession (6)
- android.media.LoudnessCodecController (6)
- android.media.audiofx.AcousticEchoCanceler (6)
- android.media.audiofx.NoiseSuppressor (6)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 66460 app methods have code the JVM cannot map
lx: translated and assembled on Linux (137M for both iPhone and Simulator)
autostub: 111 classes generated (73 overrides inherited from the runtime), 132 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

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
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no cryptox in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: start org.thunderdog.challegram.MainActivity: java.lang.UnsatisfiedLinkError: no cryptox in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.02 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.thunderdog.challegram density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no cryptox in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at org.thunderdog.challegram.N.init(Unknown Source)
	at d9.a(Unknown Source)
	at cp5.t(Unknown Source)
	at org.thunderdog.challegram.BaseApplication.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

droid-crash: start org.thunderdog.challegram.MainActivity: java.lang.UnsatisfiedLinkError: no cryptox in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at org.thunderdog.challegram.N.init(Unknown Source)
	at d9.a(Unknown Source)
	at fk.onCreate(Unknown Source)
	at org.thunderdog.challegram.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$11.run(Droid.java:209)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)
	at lab.droid.Droid$10.run(Droid.java:187)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start org.thunderdog.challegram.MainActivity: java.lang.UnsatisfiedLinkError: no cryptox in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
- Application.onCreate: java.lang.UnsatisfiedLinkError: no cryptox in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
