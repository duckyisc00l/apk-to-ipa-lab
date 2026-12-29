# Android-lite: Amethyst

android.jar: /tmp/android-34.jar
assets: 192 files in the APK, 0 under names that start with a dot
own APK kept for native code: 7.4M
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
native methods given Java bodies: 22; library loads routed: 6; threads given Android's stack size: 1; native methods with no stand-in: 285
compat: 55 missing methods rewritten, 2 without helper, 2 classes absent from the rt
java resources: 137 files from the APK added to app.jar
coverage: 97.4% (42422 of 43537 framework uses), 226 missing classes, 138 missing members
type limit: already in MobiVM's compiler
lab: older type assigner for <mkg: smg f(java.lang.String)> (642 statements, 333 locals; newer one ran over 4000 ms)
lab: older type assigner for <z7c: gnf a0(byte[])> (489 statements, 287 locals; newer one ran over 4000 ms)
sootcheck: 29087 classes, 130409 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.health.connect.datatypes.NutritionRecord (86)
- android.health.connect.datatypes.NutritionRecord$Builder (45)
- android.media.MediaMuxer (39)
- android.media.MediaDrm (37)
- android.opengl.GLException (19)
- android.graphics.Movie (18)
- android.media.EncoderProfiles$VideoProfile (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.AudioRecordingConfiguration (16)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.media.ImageWriter (13)
- android.os.SharedMemory (13)
- android.app.RemoteAction (12)
- android.media.EncoderProfiles$AudioProfile (12)
- android.view.textclassifier.TextClassification (12)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (10)
- android.widget.Magnifier (10)
- android.health.connect.datatypes.ExerciseSessionRecord (9)
- android.hardware.biometrics.BiometricPrompt$Builder (8)
- android.health.connect.datatypes.Metadata$Builder (8)
- android.media.EncoderProfiles (8)
- android.media.projection.MediaProjection (8)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 130409 app methods have code the JVM cannot map
lx: translated and assembled on Linux (45M for both iPhone and Simulator)
autostub: 278 classes generated (246 overrides inherited from the runtime), 144 members added, 0 filled in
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

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Amethyst' -> nothing changed
- tap 'or' -> nothing changed
- tap 'nsec, npub or bunker://' -> nothing changed; keyboard came up, typed text didn't show
- tap 'Tor Settings' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 8 views measured
- one-view relayout: 0.04 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 31.7 ms, worst 55.5 ms over 4 taps
- frame rate after taps: 59.5 fps (3 of 360 frames dropped)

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

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
