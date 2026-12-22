# Android-lite: openHAB

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 9953 classes
ctorfix: 147 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 940 shared return tails copied onto their paths in 673 methods
ctorfix: 3 methods with mixed-up value kinds repaired, 0 with too small a max stack, 398 new arrays given a slot of their own
ctorfix: 147 constructors put back in 130 classes
app classes: 9983 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 16 missing methods rewritten, 0 without helper, 92 classes absent from the rt
java resources: 103 files from the APK added to app.jar
coverage: 99.4% (60916 of 61265 framework uses), 80 missing classes, 93 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 10420 classes, 61287 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (17)
- android.media.metrics.TrackChangeEvent$Builder (16)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.service.controls.Control$StatefulBuilder (11)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.service.dreams.DreamService (9)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.nfc.tech.Ndef (7)
- android.app.AppComponentFactory (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.nfc.tech.NdefFormatable (6)
- android.security.KeyChain (6)
- android.service.quicksettings.TileService (6)
- android.service.quicksettings.Tile (5)
- android.webkit.ClientCertRequest (5)
- android.media.LoudnessCodecController (4)
- android.media.MediaRouter2 (4)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.app.AsyncNotedAppOp (3)
- android.media.MediaDrm$KeyRequest (3)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 61287 app methods have code the JVM cannot map
autostub: 122 classes generated (111 overrides inherited from the runtime), 97 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 56 (javax.jmdns.ServiceListener, javax.jmdns.JmDNS, javax.jmdns.impl.DNSStatefulObject, javax.jmdns.impl.DNSTaskStarter, javax.jmdns.impl.JmDNSImpl, javax.jmdns.impl.util.NamedThreadFactory ...)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.speech.SpeechRecognizer.isRecognitionAvailable()

## Exploring (taps on the app's screens)
- tap 'Welcome to openHAB' -> nothing changed
- tap 'graphics' -> nothing changed
- tap 'Voice recognition' -> nothing changed
- tap 'Control your home with your voice' -> nothing changed
- tap 'NEXT' -> the screen changed
- tap 'NFC' -> nothing changed
- tap 'A vendor and technology agnost' -> nothing changed
- tap 'automation software for your h' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.8 ms, 29 views measured
- one-view relayout: 0.45 ms, 10 views measured

## Speed on the bench (taps)
- tap response: median 0.6 ms, worst 13.3 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.openhab.habdroid density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/CrashReportingHelper: ACRA status: isOutdated true
W/AndroidKeysetManager: keyset not found, will generate a new one
java.io.FileNotFoundException: can't read keyset; the pref value __androidx_security_crypto_encrypted_prefs_key_keyset__ does not exist
	at com.google.crypto.tink.integration.android.SharedPrefKeysetReader.readPref(Unknown Source)
	at com.google.crypto.tink.integration.android.SharedPrefKeysetReader.readEncrypted(Unknown Source)
	at com.google.crypto.tink.KeysetHandle.read(Unknown Source)
	at com.google.crypto.tink.integration.android.AndroidKeysetManager$Builder.read(Unknown Source)
	at com.google.crypto.tink.integration.android.AndroidKeysetManager$Builder.readOrGenerateNewKeyset(Unknown Source)
	at com.google.crypto.tink.integration.android.AndroidKeysetManager$Builder.build(Unknown Source)
	at androidx.security.crypto.EncryptedSharedPreferences.create(Unknown Source)
	at org.openhab.habdroid.core.OpenHabApplication.getEncryptedSharedPrefs(Unknown Source)
	at org.openhab.habdroid.core.OpenHabApplication.secretPrefs_delegate$lambda$0(Unknown Source)
	at org.openhab.habdroid.core.OpenHabApplication.$r8$lambda$ua8Ipw3Mw_4y7MGpgkn2yZRaXkA(Unknown Source)
	at org.openhab.habdroid.core.OpenHabApplication$$ExternalSyntheticLambda4.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- android.speech.SpeechRecognizer.isRecognitionAvailable() (1)
