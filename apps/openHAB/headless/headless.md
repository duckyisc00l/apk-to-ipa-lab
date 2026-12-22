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
	at org.openhab.habdroid.core.OpenHabApplication.getSecretPrefs(Unknown Source)
	at org.openhab.habdroid.core.OpenHabApplication.connectionFactory_delegate$lambda$1(Unknown Source)
	at org.openhab.habdroid.core.OpenHabApplication.$r8$lambda$bzz4ZUJ6NR6_FpNeVzSykbJyvtM(Unknown Source)
	at org.openhab.habdroid.core.OpenHabApplication$$ExternalSyntheticLambda5.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.openhab.habdroid.core.OpenHabApplication.getConnectionFactory(Unknown Source)
	at org.openhab.habdroid.core.OpenHabApplication.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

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
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/MainActivity: onCreate()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ContentController: Update to connection null (message null)
D/PageConnectionHolderFragment: updateActiveConnections: URL list [], connection null
D/MainActivity: Got intent: Intent { act=android.intent.action.MAIN cmp=org.openhab.habdroid/.ui.MainActivity }
D/MainActivity: Start intro
droid-missing: android.speech.SpeechRecognizer.isRecognitionAvailable()
D/MainActivity: onPostCreate()
D/MainActivity: onStart()
D/PageConnectionHolderFragment: onStart(), started false
D/MainActivity: Cannot auto select server: No server with configured wifi
D/MainActivity: onResume()
D/MainActivity: onPause()
D/MainActivity: onSaveInstanceState()
D/ContentController: onSaveInstanceState()
D/MainActivity: onStop()
D/PageConnectionHolderFragment: onStop()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/IntroActivity: Show regular intro
D/IntroActivity: Starting discovery
D/Log: AppIntroBaseFragm: Slide null has been selected.
D/MainActivity: onCreateOptionsMenu()
D/MainActivity: onPrepareOptionsMenu()
D/ConnectionFactory: checkAvailableConnection: found types [ConnectionType(type = Wifi, network=100)]
I/AsyncServiceResolver: Discovering service _openhab-server-ssl._tcp.local.
D/Log: AppIntroBaseFragm: Slide Welcome to openHAB has been selected.
I/AsyncServiceResolver: IP: 172.17.0.1
I/AsyncServiceResolver: Selected 172.17.0.1
D/ConnectionFactory: checkAvailableConnection: found types [ConnectionType(type = Wifi, network=100)]
droid: 3 widget provider(s) drawing their iPhone widgets
D/ItemUpdateWidget: onReceive() Intent { act=android.appwidget.action.APPWIDGET_ENABLED cmp=org.openhab.habdroid/.ui.homescreenwidget.ItemUpdateWidget }
D/VoiceWidget: Build voice recognition intent
D/VoiceWidget: Build voice recognition intent
D/VoiceWidget: Build voice recognition intent
D/VoiceWidget: Build voice recognition intent
D/VoiceWidget: Build voice recognition intent
D/VoiceWidget: Build voice recognition intent
D/ItemUpdateWidget: onReceive() Intent { act=android.appwidget.action.APPWIDGET_UPDATE cmp=org.openhab.habdroid/.ui.homescreenwidget.ItemUpdateWidget (has extras) }
D/ItemUpdateWidget: onUpdate()
D/ItemUpdateWidget: id: 30
D/ItemUpdateWidget: id: 31
D/ItemUpdateWidget: id: 32
droid: widget org_openhab_habdroid_ui_homescreenwidget_VoiceWidget-small drawn 510x510 px, 1 place(s) to tap, in 107 ms
droid: widget org_openhab_habdroid_ui_homescreenwidget_VoiceWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 24 ms
droid: widget org_openhab_habdroid_ui_homescreenwidget_VoiceWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 42 ms
droid: widget org_openhab_habdroid_ui_homescreenwidget_VoiceWidgetWithIcon-small drawn 510x510 px, 2 place(s) to tap, in 7 ms
droid: widget org_openhab_habdroid_ui_homescreenwidget_VoiceWidgetWithIcon-medium drawn 1092x510 px, 2 place(s) to tap, in 13 ms
droid: widget org_openhab_habdroid_ui_homescreenwidget_VoiceWidgetWithIcon-large drawn 1092x1146 px, 2 place(s) to tap, in 26 ms
droid: widget org_openhab_habdroid_ui_homescreenwidget_ItemUpdateWidget-small drawn 510x510 px, 1 place(s) to tap, in 10 ms
droid: widget org_openhab_habdroid_ui_homescreenwidget_ItemUpdateWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 35 ms
droid: widget org_openhab_habdroid_ui_homescreenwidget_ItemUpdateWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 15 ms
D/ProfileInstaller: Installing profile for org.openhab.habdroid
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBaseFragm: Slide Welcome to openHAB has been deselected.
D/Log: AppIntroBaseFragm: Slide Voice recognition has been selected.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
```
