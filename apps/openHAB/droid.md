# Android-lite: openHAB

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 9953 classes
ctorfix: 147 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 147 constructors put back in 130 classes
app classes: 9983 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 16 missing methods rewritten, 0 without helper, 92 classes absent from the rt
java resources: 103 files from the APK added to app.jar
coverage: 99.3% (60840 of 61265 framework uses), 88 missing classes, 105 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (22)
- android.media.MediaDrm (17)
- android.transition.TransitionSet (17)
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
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.webkit.ClientCertRequest (5)
- android.media.LoudnessCodecController (4)
- android.media.MediaRouter2 (4)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 61287 app methods have code the JVM cannot map
autostub: 133 classes generated (119 overrides inherited from the runtime), 109 members added, 0 filled in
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
- full relayout: 1.6 ms, 29 views measured
- one-view relayout: 0.91 ms, 10 views measured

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
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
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
	at org.openhab.habdroid.core.OpenHabApplication.getSecretPrefs(Unknown Source)
	at org.openhab.habdroid.core.OpenHabApplication.connectionFactory_delegate$lambda$1(Unknown Source)
	at org.openhab.habdroid.core.OpenHabApplication.$r8$lambda$bzz4ZUJ6NR6_FpNeVzSykbJyvtM(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- android.speech.SpeechRecognizer.isRecognitionAvailable() (1)
