# Android-lite: openHAB

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 2 dex files -> 9953 classes
ctorfix: 147 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 147 constructors put back in 130 classes
app classes: 9984 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 9 missing methods rewritten, 2 without helper, 93 classes absent from the rt
java resources: 103 files from the APK added to app.jar
coverage: 98.5% (60404 of 61293 framework uses), 118 missing classes, 306 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.SearchableInfo (31)
- android.transition.Transition (22)
- android.media.MediaDrm (17)
- android.transition.TransitionSet (17)
- android.media.metrics.TrackChangeEvent$Builder (16)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.service.controls.Control$StatefulBuilder (11)
- android.view.accessibility.CaptioningManager$CaptionStyle (11)
- android.nfc.NfcAdapter (10)
- android.graphics.SurfaceTexture (9)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.service.dreams.DreamService (9)
- android.system.Os (9)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.nfc.tech.Ndef (7)
- android.view.TextureView (7)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.app.AppComponentFactory (6)
- android.hardware.display.DisplayManager (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.nfc.tech.NdefFormatable (6)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 179 classes generated (163 overrides inherited from the runtime), 280 members added

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.app.AppOpsManager$OnOpNotedCallback.<init>
- system service android.app.AppOpsManager
- android.speech.SpeechRecognizer.isRecognitionAvailable()
- android.nfc.NfcAdapter.getDefaultAdapter()
- android.view.View.saveHierarchyState()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.9 ms, 30 views measured
- one-view relayout: 0.49 ms, 10 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.openhab.habdroid density 3.0 screen 1170x2289
I/MultiDex: VM with version 17.0.21.1+2 has multidex support
I/MultiDex: Installing application
I/MultiDex: VM has multidex support, MultiDex support library is disabled.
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
	at org.openhab.habdroid.core.OpenHabApplication.getSecretPrefs(Unknown Source)
	at org.openhab.habdroid.core.OpenHabApplication.connectionFactory_delegate$lambda$1(Unknown Source)
	at org.openhab.habdroid.core.OpenHabApplication.$r8$lambda$bzz4ZUJ6NR6_FpNeVzSykbJyvtM(Unknown Source)
	at org.openhab.habdroid.core.OpenHabApplication$$ExternalSyntheticLambda5.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.openhab.habdroid.core.OpenHabApplication.getConnectionFactory(Unknown Source)
	at org.openhab.habdroid.core.OpenHabApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)

## Not covered yet: Android parts the app called while running (calls)
- system service android.app.AppOpsManager (1)
- android.view.View.saveHierarchyState() (1)
- android.speech.SpeechRecognizer.isRecognitionAvailable() (1)
- android.nfc.NfcAdapter.getDefaultAdapter() (1)
- android.app.AppOpsManager$OnOpNotedCallback.<init> (1)

## Errors the runtime caught (the app kept going)
- Application.onCreate: java.lang.NullPointerException: null cannot be cast to non-null type android.app.AppOpsManager (1)
