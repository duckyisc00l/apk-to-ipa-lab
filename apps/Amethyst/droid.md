# Android-lite: Amethyst

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 207 files in the APK, 0 under names that start with a dot
own APK kept for native code: 7.7M
dex2jar: 3 dex files -> 24508 classes
ctorfix: 310 interface-method calls fixed in 153 classes
ctorfix: static initialiser taken out of 1 annotation types (0 reads of their fields redirected)
ctorfix: 4313 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1 methods with mixed-up value kinds repaired, 809 with too small a max stack
ctorfix: 4321 constructors put back in 4281 classes
app classes: 24741 (dropped 9 that the runtime provides)
native methods given Java bodies: 22; library loads routed: 6; native methods with no stand-in: 284
compat: 52 missing methods rewritten, 3 without helper, 2 classes absent from the rt
java resources: 136 files from the APK added to app.jar
coverage: 97.0% (41957 of 43274 framework uses), 274 missing classes, 181 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.health.connect.datatypes.NutritionRecord (87)
- android.health.connect.datatypes.NutritionRecord$Builder (45)
- android.media.MediaMuxer (39)
- android.media.MediaDrm (36)
- android.opengl.GLException (19)
- android.graphics.Movie (18)
- android.media.EncoderProfiles$VideoProfile (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.AudioRecordingConfiguration (16)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.os.SharedMemory (13)
- android.app.RemoteAction (12)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (12)
- android.media.EncoderProfiles$AudioProfile (12)
- android.view.textclassifier.TextClassification (12)
- android.app.Notification$ProgressStyle (11)
- android.health.connect.datatypes.BloodPressureRecord (11)
- android.media.ImageWriter (11)
- android.health.connect.datatypes.ExerciseSessionRecord (10)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (8)
- android.health.connect.datatypes.Metadata$Builder (8)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 115364 app methods have code the JVM cannot map
autostub: 337 classes generated (333 overrides inherited from the runtime), 187 members added, 0 filled in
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
- `explore 8` -> 4 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Amethyst' -> nothing changed
- tap 'or' -> nothing changed
- tap 'nsec, npub or bunker://' -> nothing changed; keyboard came up, typed text showed
- tap 'Tor Settings' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.09 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.vitorpamplona.amethyst density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/TorSettingsStore: Error reading DataStore preferences: lateinit property instance has not been initialized
E/UiSettingsStore: Error reading DataStore preferences: lateinit property instance has not been initialized
W/PrivacyLockSettings: Could not read the privacy lock settings
n05: lateinit property instance has not been initialized
	at w50.Z(Unknown Source)
	at i6c.f(Unknown Source)
	at v9.w(Unknown Source)
	at v9.c(Unknown Source)
	at f0l.w(Unknown Source)
	at f0l.n(Unknown Source)
	at sca.q0(Unknown Source)
	at snl.q0(Unknown Source)
	at f0l.w(Unknown Source)
	at f0l.n(Unknown Source)
	at ts5.a(Unknown Source)
	at oi1.w(Unknown Source)
	at oi1.n(Unknown Source)
	at sf6.a(Unknown Source)
	at g53.G(Unknown Source)
	at a16.w(Unknown Source)
	at a16.n(Unknown Source)
	at tf6.w(Unknown Source)
	at tf6.c(Unknown Source)
	at xpk.b(Unknown Source)
	at sv1.w(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
