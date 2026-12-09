SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.thoughtcrime.securesms density 3.0 screen 1170x2289
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
W/Metadata: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
I/FirebaseInitProvider: FirebaseApp initialization successful
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at org.signal.storage.database.SqlCipherLibraryLoader.load(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.lambda$onCreate$0(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.$r8$lambda$vv6743ogNBAaQNcivpzBaI7HMLg(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda0.run(Unknown Source)
	at org.thoughtcrime.securesms.util.AppStartup.execute(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-crash: start org.thoughtcrime.securesms.MainActivity: androidx.startup.StartupException: lateinit property _application has not been initialized
	at org.thoughtcrime.securesms.dependencies.AppDependencies.getApplication(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies._networkModule$lambda$0(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.$r8$lambda$pxpzBTm5PLzdm2jssFpJ9TfmhmY(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies$$ExternalSyntheticLambda10.invoke(Unknown Source)
	at org.signal.core.util.ResettableLazy.getValue(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.getNetworkModule(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.getSignalServiceNetworkAccess(Unknown Source)
	at org.thoughtcrime.securesms.PassphraseRequiredActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: uncaught on signal-bounded-0: androidx.startup.StartupException: lateinit property provider has not been initialized
	at org.thoughtcrime.securesms.dependencies.AppDependencies.deletedCallEventManager_delegate$lambda$0(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.$r8$lambda$0Nym4vCp6A8C7hx7BdfmOX1rSSk(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies$$ExternalSyntheticLambda3.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.getDeletedCallEventManager(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.lambda$onCreate$14(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.$r8$lambda$ChDn_sfh2XXcKBFjnok0YjiMceU(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda10.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-2: androidx.startup.StartupException: lateinit property provider has not been initialized
	at org.thoughtcrime.securesms.dependencies.AppDependencies.expiringMessageManager_delegate$lambda$0(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.$r8$lambda$4Sksf8Q9W1Fy4J04aVc5yl4jafU(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies$$ExternalSyntheticLambda3.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.getExpiringMessageManager(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.initializeExpiringMessageManager(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.$r8$lambda$cYBjO4U52Qpc7_6OZFKHUtmxwOk(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda0.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-3: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
	at org.thoughtcrime.securesms.keyvalue.SignalStore$Companion.svr(Unknown Source)
	at org.thoughtcrime.securesms.jobs.RefreshSvrCredentialsJob$Companion.enqueueIfNecessary(Unknown Source)
	at org.thoughtcrime.securesms.jobs.RefreshSvrCredentialsJob.enqueueIfNecessary(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda10.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-5: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
	at org.thoughtcrime.securesms.keyvalue.SignalStore$Companion.emoji(Unknown Source)
	at org.thoughtcrime.securesms.keyvalue.SignalStore.emoji(Unknown Source)
	at org.thoughtcrime.securesms.jobs.DownloadLatestEmojiDataJob.scheduleIfNecessary(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.lambda$onCreate$16(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.$r8$lambda$xOPnIHXKvXRqNAsh1doWsw6IoSc(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda0.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-7: androidx.startup.StartupException: lateinit property provider has not been initialized
	at org.thoughtcrime.securesms.dependencies.AppDependencies.jobManager_delegate$lambda$0(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.$r8$lambda$QXax6RM_kXxAjundRdQnhHUDNM0(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies$$ExternalSyntheticLambda10.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.getJobManager(Unknown Source)
	at org.thoughtcrime.securesms.jobs.MessageSendLogCleanupJob$Companion.enqueue(Unknown Source)
	at org.thoughtcrime.securesms.jobs.MessageSendLogCleanupJob.enqueue(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda10.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-6: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
	at org.thoughtcrime.securesms.keyvalue.SignalStore$Companion.emoji(Unknown Source)
	at org.thoughtcrime.securesms.keyvalue.SignalStore.emoji(Unknown Source)
	at org.thoughtcrime.securesms.jobs.EmojiSearchIndexDownloadJob.scheduleIfNecessary(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda10.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-9: androidx.startup.StartupException: lateinit property provider has not been initialized
	at org.thoughtcrime.securesms.dependencies.AppDependencies.jobManager_delegate$lambda$0(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.$r8$lambda$QXax6RM_kXxAjundRdQnhHUDNM0(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies$$ExternalSyntheticLambda10.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.getJobManager(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.lambda$onCreate$19(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.$r8$lambda$GJVtOgs04iL2OogYmL8950R_pLU(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda10.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-11: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
	at org.thoughtcrime.securesms.keyvalue.SignalStore$Companion.account(Unknown Source)
	at org.thoughtcrime.securesms.jobs.RetrieveRemoteAnnouncementsJob$Companion.enqueue(Unknown Source)
	at org.thoughtcrime.securesms.jobs.RetrieveRemoteAnnouncementsJob$Companion.enqueue$default(Unknown Source)
	at org.thoughtcrime.securesms.jobs.RetrieveRemoteAnnouncementsJob$Companion.enqueue(Unknown Source)
	at org.thoughtcrime.securesms.jobs.RetrieveRemoteAnnouncementsJob.enqueue(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda10.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-4: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
	at org.thoughtcrime.securesms.keyvalue.SignalStore$Companion.settings(Unknown Source)
	at org.thoughtcrime.securesms.keyvalue.SignalStore.settings(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.initializeTrimThreadsByDateManager(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.$r8$lambda$FZJzt353WLt28YlTmH3IXg3UtC8(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda0.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-10: java.lang.ExceptionInInitializerError
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda10.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)
Caused by: androidx.startup.StartupException: lateinit property _application has not been initialized
	at org.thoughtcrime.securesms.dependencies.AppDependencies.getApplication(Unknown Source)
	at org.thoughtcrime.securesms.service.webrtc.AndroidTelecomUtil.<clinit>(Unknown Source)
	... 5 more

droid-crash: uncaught on signal-bounded-12: androidx.startup.StartupException: lateinit property provider has not been initialized
	at org.thoughtcrime.securesms.dependencies.AppDependencies.jobManager_delegate$lambda$0(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.$r8$lambda$QXax6RM_kXxAjundRdQnhHUDNM0(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies$$ExternalSyntheticLambda10.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.getJobManager(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.lambda$onCreate$20(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.$r8$lambda$vJQILrnvhq7nONjXPvp5XU76h7M(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda10.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-13: androidx.startup.StartupException: lateinit property _application has not been initialized
	at org.thoughtcrime.securesms.dependencies.AppDependencies.getApplication(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies._networkModule$lambda$0(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.$r8$lambda$pxpzBTm5PLzdm2jssFpJ9TfmhmY(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies$$ExternalSyntheticLambda10.invoke(Unknown Source)
	at org.signal.core.util.ResettableLazy.getValue(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.getNetworkModule(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.getSignalServiceNetworkAccess(Unknown Source)
	at org.thoughtcrime.securesms.jobs.CheckServiceReachabilityJob$Companion.enqueueIfNecessary(Unknown Source)
	at org.thoughtcrime.securesms.jobs.CheckServiceReachabilityJob.enqueueIfNecessary(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda10.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-8: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
	at org.thoughtcrime.securesms.keyvalue.SignalStore$Companion.account(Unknown Source)
	at org.thoughtcrime.securesms.keyvalue.SignalStore.account(Unknown Source)
	at org.thoughtcrime.securesms.jobs.GroupV2UpdateSelfProfileKeyJob.enqueueForGroupsIfNecessary(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda10.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-17: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
	at org.thoughtcrime.securesms.keyvalue.SignalStore$Companion.account(Unknown Source)
	at org.thoughtcrime.securesms.jobs.AccountConsistencyWorkerJob$Companion.enqueueIfNecessary(Unknown Source)
	at org.thoughtcrime.securesms.jobs.AccountConsistencyWorkerJob.enqueueIfNecessary(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda10.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-15: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
	at org.thoughtcrime.securesms.keyvalue.SignalStore$Companion.story(Unknown Source)
	at org.thoughtcrime.securesms.jobs.StoryOnboardingDownloadJob$Companion.enqueueIfNeeded(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda58.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-14: androidx.startup.StartupException: lateinit property provider has not been initialized
	at org.thoughtcrime.securesms.dependencies.AppDependencies.exoPlayerPool_delegate$lambda$0(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.$r8$lambda$DKZWmY9KuWsGmh0G6L5P9Nk02bM(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies$$ExternalSyntheticLambda10.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.getExoPlayerPool(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.lambda$onCreate$21(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.$r8$lambda$ftK5CLABFY1uXUZ4uqJtd3sDdK4(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda10.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-16: androidx.startup.StartupException: lateinit property provider has not been initialized
	at org.thoughtcrime.securesms.dependencies.AppDependencies.recipientCache_delegate$lambda$0(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.$r8$lambda$6a5u_QMf5D_mHcNbSWp7Xk8uW7w(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies$$ExternalSyntheticLambda3.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.getRecipientCache(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.lambda$onCreate$22(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.$r8$lambda$9vdLg5PZfcYbYkD71EW7d3C6lbM(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda10.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-20: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
	at org.thoughtcrime.securesms.keyvalue.SignalStore$Companion.account(Unknown Source)
	at org.thoughtcrime.securesms.keyvalue.SignalStore.account(Unknown Source)
	at org.thoughtcrime.securesms.jobs.RefreshAttributesJob.enqueueIfNecessary(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda10.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-19: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
	at org.thoughtcrime.securesms.keyvalue.SignalStore$Companion.account(Unknown Source)
	at org.thoughtcrime.securesms.jobs.LinkedDeviceInactiveCheckJob$Companion.enqueueIfNecessary(Unknown Source)
	at org.thoughtcrime.securesms.jobs.LinkedDeviceInactiveCheckJob.enqueueIfNecessary(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda10.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-18: androidx.startup.StartupException: lateinit property provider has not been initialized
	at org.thoughtcrime.securesms.dependencies.AppDependencies.jobManager_delegate$lambda$0(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.$r8$lambda$QXax6RM_kXxAjundRdQnhHUDNM0(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies$$ExternalSyntheticLambda10.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.getJobManager(Unknown Source)
	at org.thoughtcrime.securesms.jobs.GroupRingCleanupJob$Companion.enqueue(Unknown Source)
	at org.thoughtcrime.securesms.jobs.GroupRingCleanupJob.enqueue(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda10.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-22: androidx.startup.StartupException: lateinit property provider has not been initialized
	at org.thoughtcrime.securesms.dependencies.AppDependencies.pinnedMessageManager_delegate$lambda$0(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.$r8$lambda$y5_Yc3uGboGhX0FIM4QgTQI2fdQ(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies$$ExternalSyntheticLambda10.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.getPinnedMessageManager(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.lambda$onCreate$24(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.$r8$lambda$7r5dVqd0SFYbPnAaKu4PJSUYatk(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda10.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-21: androidx.startup.StartupException: lateinit property provider has not been initialized
	at org.thoughtcrime.securesms.dependencies.AppDependencies.unreadReminderManager_delegate$lambda$0(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.$r8$lambda$hIXjJO9UeCBiUK_FUw3RWsDJ4VY(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies$$ExternalSyntheticLambda10.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.getUnreadReminderManager(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.lambda$onCreate$25(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.$r8$lambda$TU9lTjp0NUGv3_1e3T_DFvbMiHg(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda10.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-23: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null
	at org.thoughtcrime.securesms.keyvalue.SignalStore$Companion.account(Unknown Source)
	at org.thoughtcrime.securesms.jobs.RestoreOptimizedMediaJob$Companion.enqueueIfNecessary(Unknown Source)
	at org.thoughtcrime.securesms.jobs.RestoreOptimizedMediaJob.enqueueIfNecessary(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda10.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

droid-crash: uncaught on signal-bounded-25: androidx.startup.StartupException: lateinit property provider has not been initialized
	at org.thoughtcrime.securesms.dependencies.AppDependencies.languageSplitRepository_delegate$lambda$0(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.$r8$lambda$6lKFL9yrn3sCohimGPdwhTg27ds(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies$$ExternalSyntheticLambda10.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.getLanguageSplitRepository(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.lambda$onCreate$26(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.$r8$lambda$DWO9eS3Y6Ek5youd0qinwRuStKA(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda8.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)
	at androidx.media3.decoder.SimpleDecoder$1.run(Unknown Source)

D/ProfileInstaller: Installing profile for org.thoughtcrime.securesms
```
