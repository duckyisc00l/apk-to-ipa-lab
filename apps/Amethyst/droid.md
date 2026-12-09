# Android-lite: Amethyst

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 3 dex files -> 24508 classes
ctorfix: 310 interface-method calls fixed in 153 classes
ctorfix: static initialiser taken out of 1 annotation types (0 reads of their fields redirected)
ctorfix: 4313 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 809 with too small a max stack
ctorfix: 4321 constructors put back in 4281 classes
app classes: 24742 (dropped 8 that the runtime provides)
native methods given Java bodies: 22; library loads routed: 6; native methods with no stand-in: 284
compat: 41 missing methods rewritten, 12 without helper, 32 classes absent from the rt
java resources: 136 files from the APK added to app.jar
coverage: 93.5% (40691 of 43538 framework uses), 347 missing classes, 344 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaExtractor (114)
- android.hardware.camera2.CameraCharacteristics (109)
- android.health.connect.datatypes.NutritionRecord (91)
- android.media.AudioRecord (56)
- android.health.connect.datatypes.NutritionRecord$Builder (48)
- android.graphics.SurfaceTexture (46)
- android.hardware.camera2.CaptureRequest (42)
- android.hardware.camera2.CaptureResult (41)
- android.media.MediaMuxer (39)
- android.media.MediaDrm (36)
- android.media.audiofx.AudioEffect (35)
- android.view.inputmethod.InputConnectionWrapper (34)
- android.hardware.camera2.CameraDevice (26)
- android.hardware.Camera (25)
- android.hardware.camera2.CameraAccessException (25)
- android.hardware.camera2.CameraManager (25)
- android.media.Image (21)
- android.view.TextureView (20)
- android.opengl.GLException (19)
- android.graphics.Movie (18)
- android.hardware.camera2.CaptureRequest$Builder (17)
- android.hardware.display.DisplayManager (17)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 424 classes generated (395 overrides inherited from the runtime), 347 members added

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
- android.security.NetworkSecurityPolicy.getInstance()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.07 ms, 8 views measured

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
E/TorSettingsStore: Error reading DataStore preferences: lateinit property instance has not been initialized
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
	at sv1.c(Unknown Source)
	at iog.S(Unknown Source)
	at a16.w(Unknown Source)
	at a16.n(Unknown Source)
	at sca.q0(Unknown Source)
	at snl.q0(Unknown Source)
	at yi0.E(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- android.security.NetworkSecurityPolicy.getInstance() (2)
