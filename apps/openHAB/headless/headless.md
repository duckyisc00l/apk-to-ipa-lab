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
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

W/AndroidKeysetManager: keyset not found, will generate a new one
java.io.FileNotFoundException: can't read keyset; the pref value __androidx_security_crypto_encrypted_prefs_value_keyset__ does not exist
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
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
droid-missing: android.app.AppOpsManager$OnOpNotedCallback.<init>
droid-missing: system service android.app.AppOpsManager
droid-crash: Application.onCreate: java.lang.NullPointerException: null cannot be cast to non-null type android.app.AppOpsManager
	at org.openhab.habdroid.core.OpenHabApplication.registerDataAccessAudit(Unknown Source)
	at org.openhab.habdroid.core.OpenHabApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/MainActivity: onCreate()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ContentController: Update to connection null (message null)
D/PageConnectionHolderFragment: updateActiveConnections: URL list [], connection null
D/MainActivity: Got intent: Intent { act=android.intent.action.MAIN cmp=org.openhab.habdroid/.ui.MainActivity }
D/MainActivity: Start intro
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/IntroActivity: Show regular intro
D/IntroActivity: Starting discovery
D/Log: AppIntroBaseFragm: Slide null has been selected.
droid-missing: android.speech.SpeechRecognizer.isRecognitionAvailable()
D/MainActivity: onPostCreate()
D/MainActivity: onStart()
D/PageConnectionHolderFragment: onStart(), started false
D/MainActivity: Cannot auto select server: No server with configured wifi
D/MainActivity: onResume()
droid-missing: android.nfc.NfcAdapter.getDefaultAdapter()
D/MainActivity: onCreateOptionsMenu()
D/MainActivity: onPrepareOptionsMenu()
I/AsyncServiceResolver: Discovering service _openhab-server-ssl._tcp.local.
D/Log: AppIntroBaseFragm: Slide Welcome to openHAB has been selected.
I/AsyncServiceResolver: IP: 172.17.0.1
I/AsyncServiceResolver: Selected 172.17.0.1
D/ConnectionFactory: checkAvailableConnection: found types [ConnectionType(type = Wifi, network=100)]
D/MainActivity: onActiveConnectionChanged(ConnectionResult(connection=null, failureReason=org.openhab.habdroid.core.connection.NoUrlInformationException))
D/ContentController: Indicate missing configuration (resolveAttempted false)
D/PageConnectionHolderFragment: updateActiveConnections: URL list [], connection null
droid-missing: android.view.View.saveHierarchyState()
D/MainActivity: onCreateOptionsMenu()
D/MainActivity: onPrepareOptionsMenu()
D/ConnectionFactory: checkAvailableConnection: found types [ConnectionType(type = Wifi, network=100)]
D/MainActivity: onActiveConnectionChanged(ConnectionResult(connection=null, failureReason=org.openhab.habdroid.core.connection.NoUrlInformationException))
D/ContentController: Indicate missing configuration (resolveAttempted false)
D/PageConnectionHolderFragment: updateActiveConnections: URL list [], connection null
D/MainActivity: onCreateOptionsMenu()
D/MainActivity: onPrepareOptionsMenu()
D/ProfileInstaller: Installing profile for org.openhab.habdroid
```
