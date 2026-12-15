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
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: start com.nextcloud.talk.activities.MainActivity: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.nextcloud.talk2 density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/NextcloudTalkApplication: onCreate
D/NextcloudTalkApplication: onCreate: processName=com.nextcloud.talk2
W/NextcloudTalkApplication: 
java.lang.UnsatisfiedLinkError: no jingle_peerconnection_so in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at org.webrtc.NativeLibrary$DefaultLoader.load(Unknown Source)
	at org.webrtc.NativeLibrary.initialize(Unknown Source)
	at org.webrtc.PeerConnectionFactory.initialize(Unknown Source)
	at com.nextcloud.talk.application.NextcloudTalkApplication.initializeWebRtc(Unknown Source)
	at com.nextcloud.talk.application.NextcloudTalkApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:83)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.start(Droid.java:83)
	at lab.droid.headless.Main.main(Main.java:45)

droid: Conscrypt replaced by the platform TLS
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at com.nextcloud.talk.data.source.local.TalkDatabase$Companion.build(Unknown Source)
	at com.nextcloud.talk.data.source.local.TalkDatabase$Companion.build$default(Unknown Source)
	at com.nextcloud.talk.data.source.local.TalkDatabase$Companion.getInstance(Unknown Source)
	at com.nextcloud.talk.data.source.local.TalkDatabase.getInstance(Unknown Source)
	at com.nextcloud.talk.dagger.modules.DatabaseModule.provideTalkDatabase(Unknown Source)
	at com.nextcloud.talk.dagger.modules.DatabaseModule_ProvideTalkDatabaseFactory.provideTalkDatabase(Unknown Source)
	at com.nextcloud.talk.dagger.modules.DatabaseModule_ProvideTalkDatabaseFactory.get(Unknown Source)
	at com.nextcloud.talk.dagger.modules.DatabaseModule_ProvideTalkDatabaseFactory.get(Unknown Source)
	at dagger.internal.DoubleCheck.getSynchronized(Unknown Source)
	at dagger.internal.DoubleCheck.get(Unknown Source)
	at com.nextcloud.talk.dagger.modules.RepositoryModule_ProvideUsersRepositoryFactory.get(Unknown Source)
	at com.nextcloud.talk.dagger.modules.RepositoryModule_ProvideUsersRepositoryFactory.get(Unknown Source)
	at com.nextcloud.talk.utils.database.user.UserModule_Companion_ProvideUserManagerFactory.get(Unknown Source)
	at com.nextcloud.talk.utils.database.user.UserModule_Companion_ProvideUserManagerFactory.get(Unknown Source)
	at dagger.internal.DoubleCheck.getSynchronized(Unknown Source)
	at dagger.internal.DoubleCheck.get(Unknown Source)
	at com.nextcloud.talk.dagger.modules.RestModule_ProvideKeyManagerFactory.get(Unknown Source)
	at com.nextcloud.talk.dagger.modules.RestModule_ProvideKeyManagerFactory.get(Unknown Source)
	at dagger.internal.DoubleCheck.getSynchronized(Unknown Source)
	at dagger.internal.DoubleCheck.get(Unknown Source)
	at com.nextcloud.talk.dagger.modules.RestModule_ProvideSslSocketFactoryCompatFactory.get(Unknown Source)
	at com.nextcloud.talk.dagger.modules.RestModule_ProvideSslSocketFactoryCompatFactory.get(Unknown Source)
	at dagger.internal.DoubleCheck.getSynchronized(Unknown Source)
	at dagger.internal.DoubleCheck.get(Unknown Source)
	at com.nextcloud.talk.dagger.modules.RestModule_ProvideHttpClientFactory.get(Unknown Source)
	at com.nextcloud.talk.dagger.modules.RestModule_ProvideHttpClientFactory.get(Unknown Source)
	at dagger.internal.DoubleCheck.getSynchronized(Unknown Source)
	at dagger.internal.DoubleCheck.get(Unknown Source)
	at com.nextcloud.talk.application.DaggerNextcloudTalkApplicationComponent$NextcloudTalkApplicationComponentImpl.injectNextcloudTalkApplication(Unknown Source)
	at com.nextcloud.talk.application.DaggerNextcloudTalkApplicationComponent$NextcloudTalkApplicationComponentImpl.inject(Unknown Source)
	at com.nextcloud.talk.application.NextcloudTalkApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:83)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.start(Droid.java:83)
	at lab.droid.headless.Main.main(Main.java:45)

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/MainActivity: onCreate: Activity: 478139423
droid-crash: start com.nextcloud.talk.activities.MainActivity: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at com.nextcloud.talk.data.source.local.TalkDatabase$Companion.build(Unknown Source)
	at com.nextcloud.talk.data.source.local.TalkDatabase$Companion.build$default(Unknown Source)
	at com.nextcloud.talk.data.source.local.TalkDatabase$Companion.getInstance(Unknown Source)
	at com.nextcloud.talk.data.source.local.TalkDatabase.getInstance(Unknown Source)
	at com.nextcloud.talk.dagger.modules.DatabaseModule.provideTalkDatabase(Unknown Source)
	at com.nextcloud.talk.dagger.modules.DatabaseModule_ProvideTalkDatabaseFactory.provideTalkDatabase(Unknown Source)
	at com.nextcloud.talk.dagger.modules.DatabaseModule_ProvideTalkDatabaseFactory.get(Unknown Source)
	at com.nextcloud.talk.dagger.modules.DatabaseModule_ProvideTalkDatabaseFactory.get(Unknown Source)
	at dagger.internal.DoubleCheck.getSynchronized(Unknown Source)
	at dagger.internal.DoubleCheck.get(Unknown Source)
	at com.nextcloud.talk.dagger.modules.RepositoryModule_ProvideUsersRepositoryFactory.get(Unknown Source)
	at com.nextcloud.talk.dagger.modules.RepositoryModule_ProvideUsersRepositoryFactory.get(Unknown Source)
	at com.nextcloud.talk.utils.database.user.UserModule_Companion_ProvideUserManagerFactory.get(Unknown Source)
	at com.nextcloud.talk.utils.database.user.UserModule_Companion_ProvideUserManagerFactory.get(Unknown Source)
	at dagger.internal.DoubleCheck.getSynchronized(Unknown Source)
	at dagger.internal.DoubleCheck.get(Unknown Source)
	at com.nextcloud.talk.users.DefaultAccountProvider_Factory.get(Unknown Source)
	at com.nextcloud.talk.users.DefaultAccountProvider_Factory.get(Unknown Source)
	at com.nextcloud.talk.ui.theme.MaterialSchemesProviderImpl_Factory.get(Unknown Source)
	at com.nextcloud.talk.ui.theme.MaterialSchemesProviderImpl_Factory.get(Unknown Source)
	at dagger.internal.SingleCheck.get(Unknown Source)
	at com.nextcloud.talk.application.DaggerNextcloudTalkApplicationComponent$NextcloudTalkApplicationComponentImpl.materialSchemes(Unknown Source)
	at com.nextcloud.talk.application.DaggerNextcloudTalkApplicationComponent$NextcloudTalkApplicationComponentImpl.viewThemeUtils(Unknown Source)
	at com.nextcloud.talk.application.DaggerNextcloudTalkApplicationComponent$NextcloudTalkApplicationComponentImpl.injectBaseActivity(Unknown Source)
	at com.nextcloud.talk.application.DaggerNextcloudTalkApplicationComponent$NextcloudTalkApplicationComponentImpl.inject(Unknown Source)
	at com.nextcloud.talk.activities.BaseActivity.onCreate(Unknown Source)
	at com.nextcloud.talk.activities.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$10.run(Droid.java:177)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.create(Droid.java:161)
	at lab.droid.Droid$9.run(Droid.java:155)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)

D/ProfileInstaller: Installing profile for com.nextcloud.talk2
```
